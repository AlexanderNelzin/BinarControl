package com.ddinform.advers.server.dragonfly;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.widget.TextView;
import android.widget.Toast;
import androidx.core.view.InputDeviceCompat;
import com.ddinform.advers.Control;
import com.ddinform.advers.R;
import com.ddinform.advers.activities.analytics.AnalyticsActivity;
import com.ddinform.advers.activities.installation.model.HeaterInfo;
import com.ddinform.advers.activities.story.DiagnosticActivity;
import com.ddinform.advers.activities.story.StoryActivity;
import com.ddinform.advers.activities.timers.DragonflyTimersSender;
import com.ddinform.advers.activities.timers.model.DragonflyTimerModel;
import com.ddinform.advers.activities.update.ble.CheckUpdateActivity;
import com.ddinform.advers.bluetooth.Devices;
import com.ddinform.advers.bluetooth.Terminal;
import com.ddinform.advers.server.api.HelperHttp;
import com.ddinform.advers.server.api.URL;
import com.ddinform.advers.server.socket.WebSocketManager;
import com.ddinform.advers.tablet.analytics.AnalyticsFragment;
import com.ddinform.advers.tablet.story.DiagnosticFragment;
import com.ddinform.advers.tablet.story.StoryFragment;
import com.ddinform.advers.utils.domain.Intents;
import com.ddinform.advers.utils.domain.Preferences;
import com.ddinform.advers.utils.managers.ExecutionManager;
import com.ddinform.advers.utils.network.JsonSorter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.Objects;
import java.util.TimeZone;
import java.util.Timer;
import java.util.TimerTask;
import kotlinx.coroutines.DebugKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class DragonflyServer {
    public static final String TAG = "DragonflyServer";
    Activity activity;
    BroadcastReceiver br;
    private int codeCommand;
    private int codeData;
    private String commandHeaterId;
    public int countLastGraph;
    public int countLastStory;
    int counterCommand;
    int counterFault;
    int counterHandler;
    private String dataHeaterId;
    Devices devices;
    long graphEndUnix;
    public long graphLastUnix;
    public String idHeater;
    public boolean isCommand;
    private boolean isData;
    boolean isGraphLastUnix;
    public boolean isStoryLastUnix;
    int lastCommand;
    Timer mTimerCommand;
    Timer mTimerData;
    long storyEndUnix;
    public long storyLastUnix;
    private WebSocketManager webSocketManager;
    boolean isFixDragonFly401 = true;
    final int COUNTER_FAULT_MAX = 20;
    final int CODE_DATA_GET_STATE = 1;
    final int CODE_DATA_SET_STATE = 2;
    final int CODE_DATA_GET_SETTINGS = 3;
    final int CODE_DATA_SET_SETTINGS = 4;
    final int CODE_DATA_GET_PHONES = 5;
    final int CODE_DATA_SET_PHONES = 6;
    final int CODE_DATA_GET_TIMERS = 7;
    final int CODE_DATA_SET_TIMERS = 8;
    final int CODE_DATA_GET_HISTORY = 9;
    final int CODE_DATA_SET_HISTORY = 10;
    final int CODE_DATA_GET_GRAPHS = 11;
    final int CODE_DATA_SET_GRAPHS = 12;
    long unix_settings = -1;
    long unix_timers = -1;

    static /* synthetic */ void lambda$parsingAssets$11() {
    }

    static /* synthetic */ void lambda$parsingPhones$2() {
    }

    public void setWebSocketManager(WebSocketManager webSocketManager) {
        this.webSocketManager = webSocketManager;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isActivityAlive() {
        Activity activity = this.activity;
        return (activity == null || activity.isFinishing() || this.activity.isDestroyed()) ? false : true;
    }

    public DragonflyServer(Activity activity, Devices devices, String str) {
        this.activity = activity;
        this.devices = devices;
        this.idHeater = str;
        Log.i(TAG, "DRAGONFLY new Server, idHeater: " + str);
        setBroadcast();
    }

    private void setHandlerData() {
        Timer timer = this.mTimerData;
        if (timer != null) {
            timer.cancel();
        }
        Timer timer2 = new Timer();
        this.mTimerData = timer2;
        timer2.schedule(new AnonymousClass1(), 5000L, 5000L);
    }

    /* JADX INFO: renamed from: com.ddinform.advers.server.dragonfly.DragonflyServer$1, reason: invalid class name */
    class AnonymousClass1 extends TimerTask {
        AnonymousClass1() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            if (!DragonflyServer.this.isActivityAlive()) {
                if (DragonflyServer.this.mTimerData != null) {
                    DragonflyServer.this.mTimerData.cancel();
                    return;
                }
                return;
            }
            if (DragonflyServer.this.devices.listDrawerPosition < 0 || DragonflyServer.this.devices.listDrawerPosition >= DragonflyServer.this.devices.listDrawer.size() || DragonflyServer.this.devices.listDrawer.get(DragonflyServer.this.devices.listDrawerPosition).isOnlineBle) {
                return;
            }
            if (DragonflyServer.this.isData && DragonflyServer.this.codeData > 0) {
                if (DragonflyServer.this.counterFault > 0) {
                    DragonflyServer.this.counterFault--;
                    switch (DragonflyServer.this.codeData) {
                        case 3:
                            if (!Control.isSuccessGetStateSettings) {
                                DragonflyServer.this.getSettings(DragonflyServer.TAG);
                            }
                            break;
                        case 4:
                            if (Control.isSettingsChanged) {
                                DragonflyServer.this.setSettings();
                            }
                            break;
                        case 5:
                            if (!Control.isSuccessGetStatePhones) {
                                DragonflyServer.this.getPhones(DragonflyServer.TAG);
                            }
                            break;
                        case 6:
                            if (Control.isPhonesChanged) {
                                DragonflyServer.this.setPhones();
                            }
                            break;
                        case 7:
                            if (!Control.isSuccessGetStateTimers) {
                                DragonflyServer.this.getTimers(DragonflyServer.TAG);
                            }
                            break;
                        case 8:
                            if (Control.isTimersChanged) {
                                DragonflyServer.this.setTimers();
                            }
                            Log.i(DragonflyServer.TAG, "TIMERS CHANGED CODE_DATA_SET_TIMERS: " + Control.isTimersChanged);
                            break;
                        case 9:
                            DragonflyServer.this.getStory();
                            if ((StoryActivity.isAction || StoryFragment.isAction || DiagnosticActivity.isAction || DiagnosticFragment.isAction) && Control.serverStoryCode == 409 && Control.showNoStoryMessageOnce) {
                                DragonflyServer.this.activity.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.server.dragonfly.DragonflyServer$1$$ExternalSyntheticLambda0
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        this.f$0.m769x38d22fc5();
                                    }
                                });
                                Control.showNoStoryMessageOnce = false;
                            }
                            break;
                        case 11:
                            DragonflyServer.this.getGraph();
                            if ((AnalyticsActivity.isAction || AnalyticsFragment.isAction) && Control.serverGraphCode == 409 && Control.showNoGraphMessageOnce) {
                                DragonflyServer.this.activity.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.server.dragonfly.DragonflyServer$1$$ExternalSyntheticLambda1
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        this.f$0.m770x3a0882a4();
                                    }
                                });
                                Control.showNoGraphMessageOnce = false;
                            }
                            break;
                    }
                    return;
                }
                DragonflyServer.this.activity.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.server.dragonfly.DragonflyServer$1$$ExternalSyntheticLambda2
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.m771x3b3ed583();
                    }
                });
                int i = DragonflyServer.this.codeData;
                if (i == 3) {
                    Control.getSettingsState = -1;
                } else if (i == 5) {
                    Control.getPhonesState = -1;
                } else if (i == 7) {
                    Control.getTimersState = -1;
                } else if (i == 9) {
                    Control.getHistoryState = -1;
                } else if (i == 11) {
                    Control.getGraphsState = -1;
                }
                DragonflyServer.this.isData = false;
                DragonflyServer.this.codeData = 0;
                return;
            }
            DragonflyServer.this.mTimerData.cancel();
        }

        /* JADX INFO: renamed from: lambda$run$0$com-ddinform-advers-server-dragonfly-DragonflyServer$1, reason: not valid java name */
        /* synthetic */ void m769x38d22fc5() {
            Toast.makeText(DragonflyServer.this.activity, R.string.toast_server_no_data, 0).show();
        }

        /* JADX INFO: renamed from: lambda$run$1$com-ddinform-advers-server-dragonfly-DragonflyServer$1, reason: not valid java name */
        /* synthetic */ void m770x3a0882a4() {
            Toast.makeText(DragonflyServer.this.activity, R.string.toast_server_no_data, 0).show();
        }

        /* JADX INFO: renamed from: lambda$run$2$com-ddinform-advers-server-dragonfly-DragonflyServer$1, reason: not valid java name */
        /* synthetic */ void m771x3b3ed583() {
            if (DragonflyServer.this.devices == null || DragonflyServer.this.devices.listDrawer == null || DragonflyServer.this.devices.listDrawerPosition < 0 || DragonflyServer.this.devices.listDrawerPosition >= DragonflyServer.this.devices.listDrawer.size()) {
                return;
            }
            boolean z = DragonflyServer.this.devices.listDrawer.get(DragonflyServer.this.devices.listDrawerPosition).isOnlineWeb;
        }
    }

    private void resetHandlerData() {
        Timer timer = this.mTimerData;
        if (timer != null) {
            timer.cancel();
        }
    }

    /* JADX INFO: renamed from: com.ddinform.advers.server.dragonfly.DragonflyServer$2, reason: invalid class name */
    class AnonymousClass2 extends BroadcastReceiver {
        AnonymousClass2() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            final Bundle extras = intent.getExtras();
            if (extras != null) {
                new Thread(new Runnable() { // from class: com.ddinform.advers.server.dragonfly.DragonflyServer$2$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.m772x5b3502ad(extras);
                    }
                }).start();
            }
        }

        /* JADX INFO: renamed from: lambda$onReceive$0$com-ddinform-advers-server-dragonfly-DragonflyServer$2, reason: not valid java name */
        /* synthetic */ void m772x5b3502ad(Bundle bundle) {
            Terminal terminal = DragonflyServer.this.devices.terminal;
            if (terminal == null || terminal.control == null) {
                return;
            }
            if (bundle.getString(Intents.INTENT_AUTH_ENDPOINT) != null) {
                Intent intent = new Intent(Intents.MAIN_BROADCAST_ACTION);
                intent.putExtra(Intents.INTENT_AUTH_ENDPOINT, "ok");
                DragonflyServer.this.activity.sendBroadcast(intent);
            }
            String string = bundle.getString(Intents.INTENT_GRAPHS_ENDPOINT);
            if (string != null) {
                DragonflyServer.this.parsingGraphs(string);
            }
            String string2 = bundle.getString(Intents.INTENT_STORY_ENDPOINT);
            if (string2 != null) {
                DragonflyServer.this.parsingHistory(string2);
            }
            String string3 = bundle.getString(Intents.INTENT_PHONES_ENDPOINT);
            if (string3 != null) {
                DragonflyServer.this.parsingPhones(string3);
            }
            String string4 = bundle.getString(Intents.INTENT_GET_DRAGONFLY_TIMERS_ENDPOINT);
            if (string4 != null) {
                DragonflyServer.this.parsingGetTimers(string4);
            }
            String string5 = bundle.getString(Intents.INTENT_ASSETS_ENDPOINT);
            if (string5 != null && string5.length() > 3) {
                DragonflyServer.this.parsingAssets(string5);
            }
            String string6 = bundle.getString(Intents.INTENT_VERSION_MODEM);
            if (string6 != null) {
                DragonflyServer.this.parsingModemVersion(string6);
            }
            String string7 = bundle.getString(Intents.INTENT_HEATER_INFO_DRAGONFLY);
            if (string7 != null) {
                DragonflyServer.this.parsingGetHeaterInfoDragonFly(string7);
            }
            String string8 = bundle.getString(Intents.INTENT_GET_SERVER_SETTINGS);
            if (string8 != null) {
                DragonflyServer.this.parsingGetSettings(string8);
            }
            String string9 = bundle.getString(Intents.INTENT_GET_ANNOTATIONS_SETTINGS);
            if (string9 != null) {
                DragonflyServer.this.parsingGetAnnotations(string9);
            }
            String string10 = bundle.getString(Intents.INTENT_401_DRAGONFLY);
            if (string10 != null) {
                DragonflyServer.this.handlerDragonFly401(string10);
            }
        }
    }

    public void setBroadcast() {
        this.br = new AnonymousClass2();
        IntentFilter intentFilter = new IntentFilter(Intents.DRAGONFLY_BROADCAST_ACTION);
        if (Build.VERSION.SDK_INT >= 34) {
            this.activity.registerReceiver(this.br, intentFilter, 2);
        } else {
            this.activity.registerReceiver(this.br, intentFilter);
        }
    }

    /* JADX WARN: Code duplicated, block: B:124:0x02da  */
    public void parsingGetHeaterInfoDragonFly(String str) {
        JSONObject jSONObject = null;
        try {
            JSONObject jSONObject2 = new JSONObject(str);
            try {
                Log.i(TAG, "parsingGetHeaterInfoDragonFly: " + str);
                HeaterInfo heaterInfo = new HeaterInfo();
                if (jSONObject2.has("product") && !jSONObject2.isNull("product")) {
                    heaterInfo.product = jSONObject2.getString("product");
                }
                if (jSONObject2.has("product_type") && !jSONObject2.isNull("product_type")) {
                    heaterInfo.productType = jSONObject2.getString("product_type");
                }
                byte b = 0;
                if (jSONObject2.has("heater_type") && !jSONObject2.isNull("heater_type")) {
                    heaterInfo.heaterType = jSONObject2.getString("heater_type");
                    Devices devices = this.devices;
                    if (devices != null && devices.terminal != null) {
                        if (jSONObject2.getString("heater_type").equals("air")) {
                            this.devices.terminal.deviceType = 0;
                            Control.isPreheater = false;
                        } else if (jSONObject2.getString("heater_type").equals("liquid")) {
                            this.devices.terminal.deviceType = 1;
                            Control.isPreheater = true;
                        }
                    }
                }
                Devices devices2 = this.devices;
                if (devices2 != null && devices2.terminal != null && this.devices.terminal.control != null) {
                    this.devices.terminal.control.setViewPreheater(Control.isPreheater);
                    Control.isSliderTime = Control.isPreheater;
                }
                Devices devices3 = this.devices;
                if (devices3 != null && devices3.terminal != null && this.devices.terminal.control != null) {
                    this.devices.terminal.control.viewAsTypeDevice(this.devices.terminal.deviceType);
                }
                Devices devices4 = this.devices;
                if (devices4 != null && devices4.terminal != null) {
                    Control.typeDevice = this.devices.terminal.deviceType;
                }
                if (jSONObject2.has("serial_number") && !jSONObject2.isNull("serial_number")) {
                    heaterInfo.serialNumber = jSONObject2.getString("serial_number");
                }
                if (jSONObject2.has("version") && !jSONObject2.isNull("version")) {
                    Control.globalVersionHeater = jSONObject2.getString("version");
                }
                if (jSONObject2.has("version_ble") && !jSONObject2.isNull("version_ble")) {
                    Control.globalVersionPanel = jSONObject2.getString("version_ble");
                }
                if (jSONObject2.has("version_modem") && !jSONObject2.isNull("version_modem")) {
                    Control.globalVersionModem = jSONObject2.getString("version_modem");
                }
                if (jSONObject2.has("update") && !jSONObject2.isNull("update")) {
                    if (jSONObject2.getString("update").equals("optional")) {
                        if (ExecutionManager.canExecute()) {
                            Intent intent = new Intent(Intents.MAIN_BROADCAST_ACTION);
                            intent.putExtra(Intents.INTENT_DRAGONFLY_UPDATE_TYPE, "optional");
                            this.activity.sendBroadcast(intent);
                        }
                    } else if (!jSONObject2.getString("update").equals("force")) {
                        jSONObject2.isNull("update");
                    } else if (ExecutionManager.canExecute()) {
                        Intent intent2 = new Intent(Intents.MAIN_BROADCAST_ACTION);
                        intent2.putExtra(Intents.INTENT_DRAGONFLY_UPDATE_TYPE, "force");
                        this.activity.sendBroadcast(intent2);
                    }
                }
                String string = this.activity.getSharedPreferences(Terminal.APP_PREFERENCES, 0).getString(Preferences.KEY_SELECTED_DEVICE, Control.globalSelectedIdDevice);
                SharedPreferences sharedPreferences = this.activity.getSharedPreferences(string, 0);
                Log.i(TAG, "parsingGetHeaterInfoDragonfly savedSelectedId:" + string);
                final String str2 = "";
                String strOptString = jSONObject2.has("installation") ? jSONObject2.optString("installation") : "";
                if (jSONObject2.has("vehicle_mark") && !jSONObject2.isNull("vehicle_mark")) {
                    heaterInfo.vehicleMark = jSONObject2.getString("vehicle_mark");
                }
                if (jSONObject2.has("vehicle_model") && !jSONObject2.isNull("vehicle_model")) {
                    heaterInfo.vehicleModel = jSONObject2.getString("vehicle_model");
                }
                Control.globalInstallationProduct = heaterInfo.product;
                Control.globalInstallationProductType = heaterInfo.productType;
                Control.globalInstallationHeaterType = heaterInfo.heaterType;
                Control.globalInstallationSerialNumber = heaterInfo.serialNumber;
                Control.globalInstallationVehicleMark = heaterInfo.vehicleMark;
                Control.globalInstallationVehicleModel = heaterInfo.vehicleModel;
                Log.i(TAG, "Control.globalInstallationProduct : " + Control.globalInstallationProduct);
                Log.i(TAG, "Control.globalInstallationProductType : " + Control.globalInstallationProductType);
                SharedPreferences sharedPreferences2 = this.activity.getSharedPreferences("user", 0);
                boolean z = sharedPreferences2.getBoolean(Preferences.KEY_HAS_SAVED_CONNECTION, false);
                boolean z2 = sharedPreferences2.getBoolean(Preferences.KEY_SET_HEATER_INSTALLATION_FORM_FINISHED, false);
                Log.i(TAG, "hasSavedConnection 333" + z);
                Log.i(TAG, "hasInstallationFormFinished 333" + z);
                if (z && z2) {
                    String string2 = sharedPreferences.getString(Preferences.KEY_SAVED_SPACE_NUMBER, "");
                    String string3 = sharedPreferences.getString(Preferences.KEY_SAVED_BOAT_NUMBER, "");
                    if (jSONObject2.isNull("installation") || strOptString == null || strOptString.isEmpty()) {
                        str2 = Control.globalInstallationProductType == null ? Control.globalInstallationProduct : Control.globalInstallationProductType;
                    } else {
                        int iHashCode = strOptString.hashCode();
                        if (iHashCode != 98260) {
                            if (iHashCode != 3029312) {
                                if (iHashCode == 109637894 && strOptString.equals("space")) {
                                    b = 2;
                                } else {
                                    b = -1;
                                }
                            } else if (strOptString.equals("boat")) {
                                b = 1;
                            } else {
                                b = -1;
                            }
                        } else if (!strOptString.equals("car")) {
                            b = -1;
                        }
                        if (b == 0) {
                            str2 = (heaterInfo.vehicleMark != null ? heaterInfo.vehicleMark : "") + " " + (heaterInfo.vehicleModel != null ? heaterInfo.vehicleModel : "");
                        } else if (b == 1) {
                            str2 = this.activity.getResources().getString(R.string.installation_type_value_boat) + " " + string3;
                        } else if (b == 2) {
                            str2 = this.activity.getResources().getString(R.string.installation_type_value_space) + " " + string2;
                        }
                    }
                    Log.i(TAG, "installationHeaterName: " + str2);
                    if (str2 != null && !str2.isEmpty()) {
                        this.activity.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.server.dragonfly.DragonflyServer$$ExternalSyntheticLambda6
                            @Override // java.lang.Runnable
                            public final void run() {
                                this.f$0.m765x757028b4(str2);
                            }
                        });
                        Devices devices5 = this.devices;
                        if (devices5 != null && devices5.listDrawer != null && this.devices.listDrawerPosition >= 0 && this.devices.listDrawerPosition < this.devices.listDrawer.size()) {
                            this.devices.listDrawer.get(this.devices.listDrawerPosition).name = str2;
                            this.devices.saveNameDevice();
                            if (this.devices.listDrawer.get(this.devices.listDrawerPosition).isOnlineBle || this.devices.listDrawer.get(this.devices.listDrawerPosition).isOnlineWeb) {
                                this.devices.setTextNameDeviceOnline();
                            }
                        }
                    }
                }
                String string4 = "----";
                if (jSONObject2.has("modem_serial_number") && !jSONObject2.isNull("modem_serial_number")) {
                    string4 = jSONObject2.getString("modem_serial_number");
                }
                SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                editorEdit.putString(Preferences.KEY_HEATER_INFO_PRODUCT, heaterInfo.product);
                editorEdit.putString(Preferences.KEY_HEATER_INFO_PRODUCT_TYPE, heaterInfo.productType);
                editorEdit.putString(Preferences.KEY_HEATER_INFO_HEATER_TYPE, heaterInfo.heaterType);
                editorEdit.putString(Preferences.KEY_HEATER_INFO_SERIAL_NUMBER, heaterInfo.serialNumber);
                editorEdit.putString(Preferences.KEY_HEATER_INFO_INSTALLATION, strOptString);
                editorEdit.putString(Preferences.KEY_HEATER_INFO_VEHICLE_MARK, heaterInfo.vehicleMark);
                editorEdit.putString(Preferences.KEY_HEATER_INFO_VEHICLE_MODEL, heaterInfo.vehicleModel);
                editorEdit.putString(Preferences.KEY_HEATER_INFO_VERSION_HEATER, Control.globalVersionHeater);
                editorEdit.putString(Preferences.KEY_HEATER_INFO_VERSION_PANEL, Control.globalVersionPanel);
                editorEdit.putString(Preferences.KEY_HEATER_INFO_VERSION_MODEM, Control.globalVersionModem);
                editorEdit.putString(Preferences.KEY_HEATER_INFO_DRAGONFLY_SERIAL_NUMBER, string4);
                editorEdit.apply();
            } catch (Exception e) {
                e = e;
                jSONObject = jSONObject2;
                e.printStackTrace();
                if (jSONObject == null) {
                    Log.i(TAG, "parsingGetHeaterInfoDragonfly, формат JSON не соответствует");
                    return;
                }
                Log.e(TAG, "parsingGetHeaterInfoDragonfly, exception: " + e);
            }
        } catch (Exception e2) {
            e = e2;
        }
    }

    /* JADX INFO: renamed from: lambda$parsingGetHeaterInfoDragonFly$0$com-ddinform-advers-server-dragonfly-DragonflyServer, reason: not valid java name */
    /* synthetic */ void m765x757028b4(String str) {
        TextView textView = (TextView) this.activity.findViewById(R.id.control_obj_name);
        if (textView != null) {
            textView.setText(str);
        }
        Log.i(TAG, "SET NAME..." + str);
    }

    public void parsingGetAnnotations(String str) {
        JSONObject jSONObject = null;
        try {
            JSONObject jSONObject2 = new JSONObject(str);
            try {
                Log.i(TAG, "parsingGetAnnotations: " + str);
                Control.annotationAirMode = jSONObject2.optString("air_mode");
                Control.annotationAirCirculationWait = jSONObject2.optString("air_circulation_wait");
                Control.annotationWorkTime = jSONObject2.optString("work_time");
                Control.annotationPreheaterTemp = jSONObject2.optString("preheater_temp");
                Control.annotationPreheaterMode = jSONObject2.optString("warmup_mode");
                Control.annotationWarmupTemp = jSONObject2.optString("warmup_temp");
                Control.annotationWarmupCirculationWait = jSONObject2.optString("warmup_circulation_wait");
                Control.annotationCirculationEngine = jSONObject2.optString("circulation_engine");
                Control.annotationFurnaceOn = jSONObject2.optString("furnace_on");
                Control.annotationFurnaceTemp = jSONObject2.optString("furnace_temp");
                Control.annotationExternalStart = jSONObject2.optString("external_start");
                Control.annotationEngineStart = jSONObject2.optString("engine_start");
                SharedPreferences.Editor editorEdit = this.activity.getSharedPreferences("user", 0).edit();
                editorEdit.putString(Preferences.KEY_ANNOTATION_AIR_MODE, Control.annotationAirMode);
                editorEdit.putString(Preferences.KEY_ANNOTATION_AIR_CIRCULATION_WAIT, Control.annotationAirCirculationWait);
                editorEdit.putString(Preferences.KEY_ANNOTATION_WORK_TIME, Control.annotationWorkTime);
                editorEdit.putString(Preferences.KEY_ANNOTATION_PREHEATER_TEMP, Control.annotationPreheaterTemp);
                editorEdit.putString(Preferences.KEY_ANNOTATION_PREHEATER_MODE, Control.annotationPreheaterMode);
                editorEdit.putString(Preferences.KEY_ANNOTATION_WARMUP_TEMP, Control.annotationWarmupTemp);
                editorEdit.putString(Preferences.KEY_ANNOTATION_CIRCULATION_WAIT, Control.annotationWarmupCirculationWait);
                editorEdit.putString(Preferences.KEY_ANNOTATION_CIRCULATION_ENGINE, Control.annotationCirculationEngine);
                editorEdit.putString(Preferences.KEY_ANNOTATION_FURNACE_ON, Control.annotationFurnaceOn);
                editorEdit.putString(Preferences.KEY_ANNOTATION_FURNACE_TEMP, Control.annotationFurnaceTemp);
                editorEdit.putString(Preferences.KEY_ANNOTATION_EXTERNAL_START, Control.annotationExternalStart);
                editorEdit.putString(Preferences.KEY_ANNOTATION_ENGINE_START, Control.annotationEngineStart);
                editorEdit.apply();
            } catch (Exception e) {
                e = e;
                jSONObject = jSONObject2;
                e.printStackTrace();
                if (jSONObject == null) {
                    Log.i(TAG, "parsingGetAnnotations, формат JSON не соответствует");
                    return;
                }
                Log.e(TAG, "parsingGetAnnotations, exception: " + e);
            }
        } catch (Exception e2) {
            e = e2;
        }
    }

    public boolean getPhones(String str) {
        String str2 = this.idHeater;
        if (str2 != null && str2.length() >= 8) {
            this.idHeater.length();
        }
        if (Control.globalIsOnlineBle) {
            return false;
        }
        new HelperHttp(this.activity, Intents.DRAGONFLY_BROADCAST_ACTION, Intents.INTENT_PHONES_ENDPOINT, "parameters", this.idHeater).getPhonesRequest(URL.PHONES);
        Log.i(TAG, "getPhones for: " + this.idHeater + " and who: " + str);
        return true;
    }

    public boolean setPhones() {
        String[] strArr = new String[7];
        Log.i(TAG, "Command12Fix: 3");
        String str = this.idHeater;
        if (str != null && str.length() >= 8) {
            this.idHeater.length();
        }
        if (Control.globalIsOnlineBle) {
            return false;
        }
        int rawOffset = (TimeZone.getDefault().getRawOffset() / 3600) / 1000;
        Long lValueOf = Long.valueOf(Calendar.getInstance().getTimeInMillis() / 1000);
        for (int i = 1; i <= 6; i++) {
            String str2 = this.devices.terminal.phones[i];
            strArr[i] = str2;
            if (str2 != null) {
                if (str2.length() >= 5) {
                    if (strArr[i].charAt(0) == '8') {
                        strArr[i] = strArr[i].substring(1);
                        strArr[i] = "7" + strArr[i];
                    } else if (strArr[i].charAt(0) == '9') {
                        strArr[i] = "7" + strArr[i];
                    } else {
                        strArr[i].charAt(0);
                    }
                }
            } else {
                strArr[i] = "----";
            }
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("unix", lValueOf);
            jSONObject.put("phone1", strArr[1]);
            jSONObject.put("phone2", strArr[2]);
            jSONObject.put("phone3", strArr[3]);
            jSONObject.put("phone4", strArr[4]);
            jSONObject.put("phone5", strArr[5]);
            jSONObject.put("phone_balance", strArr[6]);
            Log.i(TAG, "WHAT IS PHONES JSON: " + Arrays.toString(strArr));
        } catch (JSONException e) {
            Log.e(TAG, "phones, exception: " + e);
        }
        new HelperHttp(this.activity, Intents.DRAGONFLY_BROADCAST_ACTION, Intents.INTENT_PHONES_ENDPOINT, "parameters", this.idHeater).setPhonesRequest(1, URL.PHONES, jSONObject);
        Log.i(TAG, "setPhones for: " + this.idHeater + ", phones:" + strArr[1] + ", " + strArr[2] + ", " + strArr[3] + ", " + strArr[4] + ", " + strArr[5] + ", " + strArr[6]);
        return true;
    }

    public boolean dataGetPhones() {
        if ((this.isData && this.codeData != 1) || this.isCommand) {
            return false;
        }
        this.isData = true;
        this.codeData = 5;
        this.counterFault = 3;
        this.dataHeaterId = null;
        if (!Control.isSuccessGetStatePhones) {
            getPhones(TAG);
        }
        setHandlerData();
        Control.getPhonesState = 0;
        return true;
    }

    public boolean dataSetPhones() {
        if ((this.isData && this.codeData != 1) || this.isCommand) {
            return false;
        }
        this.isData = true;
        this.codeData = 6;
        this.counterFault = 3;
        this.dataHeaterId = null;
        if (Control.isPhonesChanged) {
            setPhones();
        }
        setHandlerData();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x009b A[Catch: Exception -> 0x01e2, TRY_LEAVE, TryCatch #4 {Exception -> 0x01e2, blocks: (B:27:0x0095, B:29:0x009b, B:32:0x00bd, B:34:0x00c3, B:36:0x00d4, B:38:0x00db, B:40:0x00e1, B:42:0x00f2, B:44:0x00f9, B:46:0x00ff, B:48:0x0110, B:50:0x0117, B:52:0x011d, B:54:0x012e, B:56:0x0135, B:58:0x013b, B:60:0x014c, B:62:0x0153, B:64:0x0159, B:66:0x016a, B:65:0x0162, B:59:0x0144, B:53:0x0126, B:47:0x0108, B:41:0x00ea, B:35:0x00cc), top: B:91:0x0095 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x00cc A[Catch: Exception -> 0x01e2, TryCatch #4 {Exception -> 0x01e2, blocks: (B:27:0x0095, B:29:0x009b, B:32:0x00bd, B:34:0x00c3, B:36:0x00d4, B:38:0x00db, B:40:0x00e1, B:42:0x00f2, B:44:0x00f9, B:46:0x00ff, B:48:0x0110, B:50:0x0117, B:52:0x011d, B:54:0x012e, B:56:0x0135, B:58:0x013b, B:60:0x014c, B:62:0x0153, B:64:0x0159, B:66:0x016a, B:65:0x0162, B:59:0x0144, B:53:0x0126, B:47:0x0108, B:41:0x00ea, B:35:0x00cc), top: B:91:0x0095 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x00ea A[Catch: Exception -> 0x01e2, TryCatch #4 {Exception -> 0x01e2, blocks: (B:27:0x0095, B:29:0x009b, B:32:0x00bd, B:34:0x00c3, B:36:0x00d4, B:38:0x00db, B:40:0x00e1, B:42:0x00f2, B:44:0x00f9, B:46:0x00ff, B:48:0x0110, B:50:0x0117, B:52:0x011d, B:54:0x012e, B:56:0x0135, B:58:0x013b, B:60:0x014c, B:62:0x0153, B:64:0x0159, B:66:0x016a, B:65:0x0162, B:59:0x0144, B:53:0x0126, B:47:0x0108, B:41:0x00ea, B:35:0x00cc), top: B:91:0x0095 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x0108 A[Catch: Exception -> 0x01e2, TryCatch #4 {Exception -> 0x01e2, blocks: (B:27:0x0095, B:29:0x009b, B:32:0x00bd, B:34:0x00c3, B:36:0x00d4, B:38:0x00db, B:40:0x00e1, B:42:0x00f2, B:44:0x00f9, B:46:0x00ff, B:48:0x0110, B:50:0x0117, B:52:0x011d, B:54:0x012e, B:56:0x0135, B:58:0x013b, B:60:0x014c, B:62:0x0153, B:64:0x0159, B:66:0x016a, B:65:0x0162, B:59:0x0144, B:53:0x0126, B:47:0x0108, B:41:0x00ea, B:35:0x00cc), top: B:91:0x0095 }] */
    /* JADX WARN: Code duplicated, block: B:53:0x0126 A[Catch: Exception -> 0x01e2, TryCatch #4 {Exception -> 0x01e2, blocks: (B:27:0x0095, B:29:0x009b, B:32:0x00bd, B:34:0x00c3, B:36:0x00d4, B:38:0x00db, B:40:0x00e1, B:42:0x00f2, B:44:0x00f9, B:46:0x00ff, B:48:0x0110, B:50:0x0117, B:52:0x011d, B:54:0x012e, B:56:0x0135, B:58:0x013b, B:60:0x014c, B:62:0x0153, B:64:0x0159, B:66:0x016a, B:65:0x0162, B:59:0x0144, B:53:0x0126, B:47:0x0108, B:41:0x00ea, B:35:0x00cc), top: B:91:0x0095 }] */
    /* JADX WARN: Code duplicated, block: B:59:0x0144 A[Catch: Exception -> 0x01e2, TryCatch #4 {Exception -> 0x01e2, blocks: (B:27:0x0095, B:29:0x009b, B:32:0x00bd, B:34:0x00c3, B:36:0x00d4, B:38:0x00db, B:40:0x00e1, B:42:0x00f2, B:44:0x00f9, B:46:0x00ff, B:48:0x0110, B:50:0x0117, B:52:0x011d, B:54:0x012e, B:56:0x0135, B:58:0x013b, B:60:0x014c, B:62:0x0153, B:64:0x0159, B:66:0x016a, B:65:0x0162, B:59:0x0144, B:53:0x0126, B:47:0x0108, B:41:0x00ea, B:35:0x00cc), top: B:91:0x0095 }] */
    /* JADX WARN: Code duplicated, block: B:65:0x0162 A[Catch: Exception -> 0x01e2, TryCatch #4 {Exception -> 0x01e2, blocks: (B:27:0x0095, B:29:0x009b, B:32:0x00bd, B:34:0x00c3, B:36:0x00d4, B:38:0x00db, B:40:0x00e1, B:42:0x00f2, B:44:0x00f9, B:46:0x00ff, B:48:0x0110, B:50:0x0117, B:52:0x011d, B:54:0x012e, B:56:0x0135, B:58:0x013b, B:60:0x014c, B:62:0x0153, B:64:0x0159, B:66:0x016a, B:65:0x0162, B:59:0x0144, B:53:0x0126, B:47:0x0108, B:41:0x00ea, B:35:0x00cc), top: B:91:0x0095 }] */
    /* JADX WARN: Code duplicated, block: B:76:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:77:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:87:0x0078 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:93:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:77:0x01f4, please report this as an issue */
    public void parsingPhones(String str) {
        JSONObject jSONObject;
        long jCurrentTimeMillis;
        long j;
        String string;
        String string2;
        String string3;
        String string4;
        String string5;
        String string6;
        if (str.equals("{\"message\":\"Параметры успешно записаны\"}") || str.equals("{\"message\":\"Параметры перезаписались успешно\"}")) {
            this.isData = false;
            this.codeData = 0;
            this.counterFault = 0;
            resetHandlerData();
            Control.isSuccessCommand = true;
            Log.i(TAG, "SUCCESS COMMAND PHONES SENT");
            Control.isSuccessPhonesSent = true;
            Control.isPhonesChanged = false;
            this.activity.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.server.dragonfly.DragonflyServer$$ExternalSyntheticLambda11
                @Override // java.lang.Runnable
                public final void run() {
                    DragonflyServer.lambda$parsingPhones$1();
                }
            });
            return;
        }
        if (str.equals("{\"message\":\"Ошибка записи параметров\"}") || str.equals("{\"message\":\"Ошибка перезаписи параметров\"}")) {
            this.activity.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.server.dragonfly.DragonflyServer$$ExternalSyntheticLambda12
                @Override // java.lang.Runnable
                public final void run() {
                    DragonflyServer.lambda$parsingPhones$2();
                }
            });
            return;
        }
        JSONObject jSONObject2 = null;
        try {
            JSONObject jSONObject3 = new JSONObject(str);
            try {
                this.isData = false;
                this.codeData = 0;
                this.counterFault = 0;
                resetHandlerData();
                Control.getPhonesState = 1;
                Log.i(TAG, "phones, jArray: " + jSONObject3);
                if (!jSONObject3.has("unix")) {
                    jCurrentTimeMillis = Long.parseLong(jSONObject3.getString("unix"));
                    jSONObject = jSONObject3;
                    j = jCurrentTimeMillis;
                    if (this.unix_settings != j) {
                        this.unix_settings = j;
                        string = jSONObject.getString("phone1");
                        string2 = jSONObject.getString("phone2");
                        string3 = jSONObject.getString("phone3");
                        string4 = jSONObject.getString("phone4");
                        string5 = jSONObject.getString("phone5");
                        string6 = jSONObject.getString("phone_balance");
                        if (jSONObject.has("phone1")) {
                            this.devices.terminal.phones[1] = string;
                        } else {
                            this.devices.terminal.phones[1] = string;
                        }
                        if (jSONObject.has("phone2")) {
                            this.devices.terminal.phones[2] = string2;
                        } else {
                            this.devices.terminal.phones[2] = string2;
                        }
                        if (jSONObject.has("phone3")) {
                            this.devices.terminal.phones[3] = string3;
                        } else {
                            this.devices.terminal.phones[3] = string3;
                        }
                        if (jSONObject.has("phone4")) {
                            this.devices.terminal.phones[4] = string4;
                        } else {
                            this.devices.terminal.phones[4] = string4;
                        }
                        if (jSONObject.has("phone5")) {
                            this.devices.terminal.phones[5] = string5;
                        } else {
                            this.devices.terminal.phones[5] = string5;
                        }
                        if (jSONObject.has("phone_balance")) {
                            this.devices.terminal.phones[6] = string6;
                        } else {
                            this.devices.terminal.phones[6] = string6;
                        }
                        Intent intent = new Intent(Intents.MAIN_BROADCAST_ACTION);
                        intent.putExtra("TEXT_PHONE_1", this.devices.terminal.phones[1]);
                        intent.putExtra("TEXT_PHONE_2", this.devices.terminal.phones[2]);
                        intent.putExtra("TEXT_PHONE_3", this.devices.terminal.phones[3]);
                        intent.putExtra("TEXT_PHONE_4", this.devices.terminal.phones[4]);
                        intent.putExtra("TEXT_PHONE_5", this.devices.terminal.phones[5]);
                        intent.putExtra("TEXT_PHONE_BALANCE", this.devices.terminal.phones[6]);
                        intent.putExtra("TEXT_PHONES_READ", 1);
                        Log.i(TAG, "Command12Fix: 7 and PHONE 1 " + this.devices.terminal.phones[1]);
                        this.activity.sendBroadcast(intent);
                        return;
                    }
                    return;
                }
                try {
                    if (jSONObject3.isNull("unix")) {
                        jCurrentTimeMillis = System.currentTimeMillis() / 1000;
                    } else {
                        try {
                            jCurrentTimeMillis = Long.parseLong(jSONObject3.getString("unix"));
                        } catch (NumberFormatException unused) {
                            Log.e(TAG, "phones: unix is not a valid number, using current time");
                            jCurrentTimeMillis = System.currentTimeMillis() / 1000;
                        }
                    }
                    jSONObject = jSONObject3;
                    j = jCurrentTimeMillis;
                    try {
                        if (this.unix_settings != j) {
                            this.unix_settings = j;
                            string = jSONObject.getString("phone1");
                            string2 = jSONObject.getString("phone2");
                            string3 = jSONObject.getString("phone3");
                            string4 = jSONObject.getString("phone4");
                            string5 = jSONObject.getString("phone5");
                            string6 = jSONObject.getString("phone_balance");
                            if (jSONObject.has("phone1") || !jSONObject.isNull("phone1")) {
                                this.devices.terminal.phones[1] = string;
                            } else {
                                this.devices.terminal.phones[1] = "";
                            }
                            if (jSONObject.has("phone2") || !jSONObject.isNull("phone2")) {
                                this.devices.terminal.phones[2] = string2;
                            } else {
                                this.devices.terminal.phones[2] = "";
                            }
                            if (jSONObject.has("phone3") || !jSONObject.isNull("phone3")) {
                                this.devices.terminal.phones[3] = string3;
                            } else {
                                this.devices.terminal.phones[3] = "";
                            }
                            if (jSONObject.has("phone4") || !jSONObject.isNull("phone4")) {
                                this.devices.terminal.phones[4] = string4;
                            } else {
                                this.devices.terminal.phones[4] = "";
                            }
                            if (jSONObject.has("phone5") || !jSONObject.isNull("phone5")) {
                                this.devices.terminal.phones[5] = string5;
                            } else {
                                this.devices.terminal.phones[5] = "";
                            }
                            if (jSONObject.has("phone_balance") || !jSONObject.isNull("phone_balance")) {
                                this.devices.terminal.phones[6] = string6;
                            } else {
                                this.devices.terminal.phones[6] = "";
                            }
                            Intent intent2 = new Intent(Intents.MAIN_BROADCAST_ACTION);
                            intent2.putExtra("TEXT_PHONE_1", this.devices.terminal.phones[1]);
                            intent2.putExtra("TEXT_PHONE_2", this.devices.terminal.phones[2]);
                            intent2.putExtra("TEXT_PHONE_3", this.devices.terminal.phones[3]);
                            intent2.putExtra("TEXT_PHONE_4", this.devices.terminal.phones[4]);
                            intent2.putExtra("TEXT_PHONE_5", this.devices.terminal.phones[5]);
                            intent2.putExtra("TEXT_PHONE_BALANCE", this.devices.terminal.phones[6]);
                            intent2.putExtra("TEXT_PHONES_READ", 1);
                            Log.i(TAG, "Command12Fix: 7 and PHONE 1 " + this.devices.terminal.phones[1]);
                            this.activity.sendBroadcast(intent2);
                            return;
                        }
                        return;
                    } catch (Exception e) {
                        e = e;
                        jSONObject2 = jSONObject;
                        e.printStackTrace();
                        if (jSONObject2 == null) {
                            Log.i(TAG, "phones, формат JSON не соответствует");
                            return;
                        }
                        Log.e(TAG, "phones, exception: " + e);
                    }
                } catch (Exception e2) {
                    e = e2;
                    jSONObject2 = jSONObject3;
                }
            } catch (Exception e3) {
                e = e3;
                jSONObject = jSONObject3;
                jSONObject2 = jSONObject;
                e.printStackTrace();
                if (jSONObject2 == null) {
                    Log.i(TAG, "phones, формат JSON не соответствует");
                    return;
                }
                Log.e(TAG, "phones, exception: " + e);
            }
        } catch (Exception e4) {
            e = e4;
        }
        e.printStackTrace();
        if (jSONObject2 == null) {
            Log.i(TAG, "phones, формат JSON не соответствует");
            return;
        }
        Log.e(TAG, "phones, exception: " + e);
    }

    static /* synthetic */ void lambda$parsingPhones$1() {
        if (Control.showSuccessSaved) {
            Log.i(TAG, "CHECK DUPLICATE TOAST 1");
            Control.showSuccessSaved = false;
        }
    }

    public boolean getTimers(String str) {
        String str2 = this.idHeater;
        if (str2 != null && str2.length() >= 8) {
            this.idHeater.length();
        }
        if (Control.globalIsOnlineBle) {
            return false;
        }
        Log.i(TAG, "getTimers for: " + this.idHeater + " and who: " + str);
        new HelperHttp(this.activity, Intents.DRAGONFLY_BROADCAST_ACTION, Intents.INTENT_GET_DRAGONFLY_TIMERS_ENDPOINT, "parameters", this.idHeater).getTimersRequest(URL.TIMERS);
        return true;
    }

    public boolean setTimers() {
        if (Control.globalIsOnlineBle) {
            return false;
        }
        DragonflyTimersSender.get().m537xfb40d1fa(this.activity);
        return true;
    }

    public void setFirstTimers() {
        String str;
        Control.isDragonFlyTimersEmpty = false;
        String str2 = this.idHeater;
        if (str2 != null && str2.length() >= 8) {
            this.idHeater.length();
        }
        Devices devices = this.devices;
        if (devices == null) {
            return;
        }
        if (devices.terminal == null) {
            Log.e(TAG, "setFirstTimers: terminal is null");
            return;
        }
        if (Control.globalIsOnlineBle) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("timezone", TimeZone.getDefault().getID());
            JSONArray jSONArray = new JSONArray();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("time", 0);
            JSONArray jSONArray2 = new JSONArray();
            if (Control.dragonflyTimer1Monday) {
                jSONArray2.put("mon");
            }
            if (Control.dragonflyTimer1Tuesday) {
                jSONArray2.put("tue");
            }
            if (Control.dragonflyTimer1Wednesday) {
                jSONArray2.put("wed");
            }
            if (Control.dragonflyTimer1Thursday) {
                jSONArray2.put("thu");
            }
            if (Control.dragonflyTimer1Friday) {
                jSONArray2.put("fri");
            }
            if (Control.dragonflyTimer1Saturday) {
                try {
                    jSONArray2.put("sat");
                } catch (JSONException e) {
                    e = e;
                    str = TAG;
                    Log.e(str, "timers, exception: " + e);
                }
            }
            if (Control.dragonflyTimer1Sunday) {
                jSONArray2.put("sun");
            }
            jSONObject2.put("days", jSONArray2);
            jSONObject2.put("type", this.devices.terminal.timers_unlimited == 1 ? "repeat" : "once");
            jSONObject2.put("is_active", this.devices.terminal.timer1_on == 1);
            jSONArray.put(jSONObject2);
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("time", 0);
            JSONArray jSONArray3 = new JSONArray();
            if (Control.dragonflyTimer2Monday) {
                jSONArray3.put("mon");
            }
            if (Control.dragonflyTimer2Tuesday) {
                jSONArray3.put("tue");
            }
            if (Control.dragonflyTimer2Wednesday) {
                jSONArray3.put("wed");
            }
            if (Control.dragonflyTimer2Thursday) {
                jSONArray3.put("thu");
            }
            if (Control.dragonflyTimer2Friday) {
                jSONArray3.put("fri");
            }
            if (Control.dragonflyTimer2Saturday) {
                jSONArray3.put("sat");
            }
            if (Control.dragonflyTimer2Sunday) {
                jSONArray3.put("sun");
            }
            jSONObject3.put("days", jSONArray3);
            jSONObject3.put("type", this.devices.terminal.timers_unlimited == 1 ? "repeat" : "once");
            jSONObject3.put("is_active", this.devices.terminal.timer2_on == 1);
            jSONArray.put(jSONObject3);
            JSONObject jSONObject4 = new JSONObject();
            jSONObject4.put("time", 0);
            JSONArray jSONArray4 = new JSONArray();
            if (Control.dragonflyTimer3Monday) {
                jSONArray4.put("mon");
            }
            if (Control.dragonflyTimer3Tuesday) {
                jSONArray4.put("tue");
            }
            if (Control.dragonflyTimer3Wednesday) {
                jSONArray4.put("wed");
            }
            if (Control.dragonflyTimer3Thursday) {
                jSONArray4.put("thu");
            }
            if (Control.dragonflyTimer3Friday) {
                jSONArray4.put("fri");
            }
            if (Control.dragonflyTimer3Saturday) {
                jSONArray4.put("sat");
            }
            if (Control.dragonflyTimer3Sunday) {
                jSONArray4.put("sun");
            }
            jSONObject4.put("days", jSONArray4);
            jSONObject4.put("type", this.devices.terminal.timers_unlimited == 1 ? "repeat" : "once");
            jSONObject4.put("is_active", this.devices.terminal.timer3_on == 1);
            jSONArray.put(jSONObject4);
            jSONObject.put(Intents.INTENT_TIMERS_ENDPOINT, jSONArray);
            String str3 = "SET FIRST TIMERS JSON: " + jSONObject;
            str = TAG;
            try {
                Log.i(str, str3);
                new HelperHttp(this.activity, Intents.DRAGONFLY_BROADCAST_ACTION, Intents.INTENT_TIMERS_ENDPOINT, "parameters", null).setFirstTimersRequest(1, URL.TIMERS, jSONObject);
                Control.isFirstDragonFlyTimers = true;
                new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.ddinform.advers.server.dragonfly.DragonflyServer$$ExternalSyntheticLambda10
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.m768x3eb438a();
                    }
                }, 1000L);
                Log.i(str, "setFirstTimers...");
            } catch (JSONException e2) {
                e = e2;
                Log.e(str, "timers, exception: " + e);
            }
        } catch (JSONException e3) {
            e = e3;
            str = TAG;
        }
    }

    /* JADX INFO: renamed from: lambda$setFirstTimers$3$com-ddinform-advers-server-dragonfly-DragonflyServer, reason: not valid java name */
    /* synthetic */ void m768x3eb438a() {
        getTimers(TAG);
    }

    public boolean dataGetTimers() {
        if (!Control.isSuccessGetStateTimers) {
            getTimers(TAG);
        }
        Control.getTimersState = 0;
        return true;
    }

    public boolean dataSetTimers() {
        setTimers();
        return true;
    }

    public void parsingGetTimers(String str) {
        JSONObject jSONObject;
        JSONArray jSONArraySortJsonArrayById;
        try {
            JSONObject jSONObject2 = new JSONObject(str);
            try {
                ArrayList arrayList = new ArrayList();
                Log.i(TAG, "parsingGetTimers: " + jSONObject2);
                JSONArray jSONArray = jSONObject2.getJSONArray(Intents.INTENT_TIMERS_ENDPOINT);
                Control.isDragonFlyTimersEmpty = jSONArray.length() == 0;
                if (Control.isDragonFlyTimersEmpty) {
                    Control.dragonFlyTimer1Id = 0;
                    Control.dragonFlyTimer2Id = 0;
                    Control.dragonFlyTimer3Id = 0;
                }
                Log.i(TAG, "parsingGetTimers Control.isDragonFlyTimersEmpty: " + Control.isDragonFlyTimersEmpty);
                Control.dragonflyTimer1Monday = false;
                Control.dragonflyTimer1Tuesday = false;
                Control.dragonflyTimer1Wednesday = false;
                Control.dragonflyTimer1Thursday = false;
                Control.dragonflyTimer1Friday = false;
                Control.dragonflyTimer1Saturday = false;
                Control.dragonflyTimer1Sunday = false;
                Control.dragonflyTimer2Monday = false;
                Control.dragonflyTimer2Tuesday = false;
                Control.dragonflyTimer2Wednesday = false;
                Control.dragonflyTimer2Thursday = false;
                Control.dragonflyTimer2Friday = false;
                Control.dragonflyTimer2Saturday = false;
                Control.dragonflyTimer2Sunday = false;
                Control.dragonflyTimer3Monday = false;
                Control.dragonflyTimer3Tuesday = false;
                Control.dragonflyTimer3Wednesday = false;
                Control.dragonflyTimer3Thursday = false;
                Control.dragonflyTimer3Friday = false;
                Control.dragonflyTimer3Saturday = false;
                Control.dragonflyTimer3Sunday = false;
                Control.timer1On = 0;
                Control.timer2On = 0;
                Control.timer3On = 0;
                Control.timer1Hour = 0;
                Control.timer1Minute = 0;
                Control.timer2Hour = 0;
                Control.timer2Minute = 0;
                Control.timer3Hour = 0;
                Control.timer3Minute = 0;
                Control.timer1Day = 0;
                Control.timer2Day = 0;
                Control.timer3Day = 0;
                Control.timersUnlimited = 0;
                Devices devices = this.devices;
                if (devices != null && devices.terminal != null) {
                    this.devices.terminal.timer1_on = 0;
                    this.devices.terminal.timer2_on = 0;
                    this.devices.terminal.timer3_on = 0;
                    this.devices.terminal.timer1_hour = 0;
                    this.devices.terminal.timer1_minute = 0;
                    this.devices.terminal.timer2_hour = 0;
                    this.devices.terminal.timer2_minute = 0;
                    this.devices.terminal.timer3_hour = 0;
                    this.devices.terminal.timer3_minute = 0;
                    this.devices.terminal.timer1_day = 0;
                    this.devices.terminal.timer2_day = 0;
                    this.devices.terminal.timer3_day = 0;
                    this.devices.terminal.timers_unlimited = 0;
                }
                if (jSONObject2.has("current_time") && !jSONObject2.isNull("current_time")) {
                    Log.i(TAG, "timers, currentTime: " + jSONObject2.optString("current_time"));
                }
                try {
                    jSONArraySortJsonArrayById = JsonSorter.sortJsonArrayById(new JSONArray(String.valueOf(jSONObject2.getJSONArray(Intents.INTENT_TIMERS_ENDPOINT))));
                    try {
                        Log.d("Sorted JSON", jSONArraySortJsonArrayById.toString());
                    } catch (Exception e) {
                        e = e;
                        e.printStackTrace();
                        if (jSONArraySortJsonArrayById == null) {
                            Log.i(TAG, "Sorted JSON, формат JSON не соответствует");
                        } else {
                            Log.e(TAG, "Sorted JSON, exception: " + e);
                        }
                    }
                } catch (Exception e2) {
                    e = e2;
                    jSONArraySortJsonArrayById = null;
                }
                if (jSONArraySortJsonArrayById == null) {
                    Log.e(TAG, "parsingGetTimers: sortedTimersArray is null, using unsorted");
                    jSONArraySortJsonArrayById = jSONArray;
                }
                for (int i = 0; i < jSONArray.length(); i++) {
                    JSONObject jSONObject3 = jSONArraySortJsonArrayById.getJSONObject(i);
                    DragonflyTimerModel dragonflyTimerModel = new DragonflyTimerModel();
                    dragonflyTimerModel.setId(jSONObject3.getInt("id"));
                    JSONArray jSONArray2 = jSONObject3.getJSONArray("days");
                    String[] strArr = new String[jSONArray2.length()];
                    for (int i2 = 0; i2 < jSONArray2.length(); i2++) {
                        strArr[i2] = jSONArray2.getString(i2);
                    }
                    dragonflyTimerModel.setDays(strArr);
                    dragonflyTimerModel.setTime(jSONObject3.optInt("time"));
                    dragonflyTimerModel.setIs_active(jSONObject3.optBoolean("is_active"));
                    dragonflyTimerModel.setType(jSONObject3.optString("type"));
                    arrayList.add(dragonflyTimerModel);
                }
                if (!arrayList.isEmpty()) {
                    Control.dragonFlyTimer1Id = ((DragonflyTimerModel) arrayList.get(0)).getId();
                    Log.i(TAG, "TIMERS IDEN Control.dragonFlyTimer1Id: " + Control.dragonFlyTimer1Id);
                    if (((DragonflyTimerModel) arrayList.get(0)).timerIsActive()) {
                        this.devices.terminal.timer1_on = 1;
                        Control.timer1On = 1;
                    }
                    int time = ((DragonflyTimerModel) arrayList.get(0)).getTime();
                    this.devices.terminal.timer1_hour = time / 60;
                    this.devices.terminal.timer1_minute = time % 60;
                    Control.timer1Hour = time / 60;
                    Control.timer1Minute = time % 60;
                    if (Arrays.asList(((DragonflyTimerModel) arrayList.get(0)).getDays()).contains("mon")) {
                        Control.dragonflyTimer1Monday = true;
                    }
                    if (Arrays.asList(((DragonflyTimerModel) arrayList.get(0)).getDays()).contains("tue")) {
                        Control.dragonflyTimer1Tuesday = true;
                    }
                    if (Arrays.asList(((DragonflyTimerModel) arrayList.get(0)).getDays()).contains("wed")) {
                        Control.dragonflyTimer1Wednesday = true;
                    }
                    if (Arrays.asList(((DragonflyTimerModel) arrayList.get(0)).getDays()).contains("thu")) {
                        Control.dragonflyTimer1Thursday = true;
                    }
                    if (Arrays.asList(((DragonflyTimerModel) arrayList.get(0)).getDays()).contains("fri")) {
                        Control.dragonflyTimer1Friday = true;
                    }
                    if (Arrays.asList(((DragonflyTimerModel) arrayList.get(0)).getDays()).contains("sat")) {
                        Control.dragonflyTimer1Saturday = true;
                    }
                    if (Arrays.asList(((DragonflyTimerModel) arrayList.get(0)).getDays()).contains("sun")) {
                        Control.dragonflyTimer1Sunday = true;
                    }
                    if (Objects.equals(((DragonflyTimerModel) arrayList.get(0)).getType(), "once")) {
                        this.devices.terminal.timers_unlimited = 0;
                        Control.timersUnlimited = 0;
                    } else if (Objects.equals(((DragonflyTimerModel) arrayList.get(0)).getType(), "repeat")) {
                        this.devices.terminal.timers_unlimited = 1;
                        Control.timersUnlimited = 1;
                    }
                }
                if (arrayList.size() > 1) {
                    Control.dragonFlyTimer2Id = ((DragonflyTimerModel) arrayList.get(1)).getId();
                    Log.i(TAG, "TIMERS IDEN Control.dragonFlyTimer2Id: " + Control.dragonFlyTimer2Id);
                    int i3 = 1;
                    if (((DragonflyTimerModel) arrayList.get(1)).timerIsActive()) {
                        this.devices.terminal.timer2_on = 1;
                        Control.timer2On = 1;
                        i3 = 1;
                    }
                    int time2 = ((DragonflyTimerModel) arrayList.get(i3)).getTime();
                    this.devices.terminal.timer2_hour = time2 / 60;
                    this.devices.terminal.timer2_minute = time2 % 60;
                    Control.timer2Hour = time2 / 60;
                    Control.timer2Minute = time2 % 60;
                    if (Arrays.asList(((DragonflyTimerModel) arrayList.get(1)).getDays()).contains("mon")) {
                        Control.dragonflyTimer2Monday = true;
                    }
                    if (Arrays.asList(((DragonflyTimerModel) arrayList.get(1)).getDays()).contains("tue")) {
                        Control.dragonflyTimer2Tuesday = true;
                    }
                    if (Arrays.asList(((DragonflyTimerModel) arrayList.get(1)).getDays()).contains("wed")) {
                        Control.dragonflyTimer2Wednesday = true;
                    }
                    if (Arrays.asList(((DragonflyTimerModel) arrayList.get(1)).getDays()).contains("thu")) {
                        Control.dragonflyTimer2Thursday = true;
                    }
                    if (Arrays.asList(((DragonflyTimerModel) arrayList.get(1)).getDays()).contains("fri")) {
                        Control.dragonflyTimer2Friday = true;
                    }
                    if (Arrays.asList(((DragonflyTimerModel) arrayList.get(1)).getDays()).contains("sat")) {
                        Control.dragonflyTimer2Saturday = true;
                    }
                    if (Arrays.asList(((DragonflyTimerModel) arrayList.get(1)).getDays()).contains("sun")) {
                        Control.dragonflyTimer2Sunday = true;
                    }
                    if (Objects.equals(((DragonflyTimerModel) arrayList.get(1)).getType(), "once")) {
                        this.devices.terminal.timers_unlimited = 0;
                        Control.timersUnlimited = 0;
                    } else if (Objects.equals(((DragonflyTimerModel) arrayList.get(1)).getType(), "repeat")) {
                        this.devices.terminal.timers_unlimited = 1;
                        Control.timersUnlimited = 1;
                    }
                }
                if (arrayList.size() > 2) {
                    Control.dragonFlyTimer3Id = ((DragonflyTimerModel) arrayList.get(2)).getId();
                    Log.i(TAG, "TIMERS IDEN Control.dragonFlyTimer3Id: " + Control.dragonFlyTimer3Id);
                    if (((DragonflyTimerModel) arrayList.get(2)).timerIsActive()) {
                        this.devices.terminal.timer3_on = 1;
                        Control.timer3On = 1;
                    }
                    int time3 = ((DragonflyTimerModel) arrayList.get(2)).getTime();
                    this.devices.terminal.timer3_hour = time3 / 60;
                    this.devices.terminal.timer3_minute = time3 % 60;
                    Control.timer3Hour = time3 / 60;
                    Control.timer3Minute = time3 % 60;
                    if (Arrays.asList(((DragonflyTimerModel) arrayList.get(2)).getDays()).contains("mon")) {
                        Control.dragonflyTimer3Monday = true;
                    }
                    if (Arrays.asList(((DragonflyTimerModel) arrayList.get(2)).getDays()).contains("tue")) {
                        Control.dragonflyTimer3Tuesday = true;
                    }
                    if (Arrays.asList(((DragonflyTimerModel) arrayList.get(2)).getDays()).contains("wed")) {
                        Control.dragonflyTimer3Wednesday = true;
                    }
                    if (Arrays.asList(((DragonflyTimerModel) arrayList.get(2)).getDays()).contains("thu")) {
                        Control.dragonflyTimer3Thursday = true;
                    }
                    if (Arrays.asList(((DragonflyTimerModel) arrayList.get(2)).getDays()).contains("fri")) {
                        Control.dragonflyTimer3Friday = true;
                    }
                    if (Arrays.asList(((DragonflyTimerModel) arrayList.get(2)).getDays()).contains("sat")) {
                        Control.dragonflyTimer3Saturday = true;
                    }
                    if (Arrays.asList(((DragonflyTimerModel) arrayList.get(2)).getDays()).contains("sun")) {
                        Control.dragonflyTimer3Sunday = true;
                    }
                    if (Objects.equals(((DragonflyTimerModel) arrayList.get(2)).getType(), "once")) {
                        this.devices.terminal.timers_unlimited = 0;
                        Control.timersUnlimited = 0;
                    } else if (Objects.equals(((DragonflyTimerModel) arrayList.get(2)).getType(), "repeat")) {
                        this.devices.terminal.timers_unlimited = 1;
                        Control.timersUnlimited = 1;
                    }
                }
                DragonflyTimersSender dragonflyTimersSender = DragonflyTimersSender.get();
                Activity activity = this.activity;
                Devices devices2 = this.devices;
                dragonflyTimersSender.applyPendingOver(activity, devices2 != null ? devices2.terminal : null);
                Devices devices3 = this.devices;
                devices3.addTimersActivity(Intents.INTENT_TIMER_1_ON, devices3.terminal.timer1_on, TAG);
                Devices devices4 = this.devices;
                devices4.addTimersActivity(Intents.INTENT_TIMER_1_HOUR, devices4.terminal.timer1_hour, TAG);
                Devices devices5 = this.devices;
                devices5.addTimersActivity(Intents.INTENT_TIMER_1_MINUTE, devices5.terminal.timer1_minute, TAG);
                Devices devices6 = this.devices;
                devices6.addTimersActivity(Intents.INTENT_TIMER_1_DAY, devices6.terminal.timer1_day, TAG);
                Devices devices7 = this.devices;
                devices7.addTimersActivity(Intents.INTENT_TIMER_2_ON, devices7.terminal.timer2_on, TAG);
                Devices devices8 = this.devices;
                devices8.addTimersActivity(Intents.INTENT_TIMER_2_HOUR, devices8.terminal.timer2_hour, TAG);
                Devices devices9 = this.devices;
                devices9.addTimersActivity(Intents.INTENT_TIMER_2_MINUTE, devices9.terminal.timer2_minute, TAG);
                Devices devices10 = this.devices;
                devices10.addTimersActivity(Intents.INTENT_TIMER_2_DAY, devices10.terminal.timer2_day, TAG);
                Devices devices11 = this.devices;
                devices11.addTimersActivity(Intents.INTENT_TIMER_3_ON, devices11.terminal.timer3_on, TAG);
                Devices devices12 = this.devices;
                devices12.addTimersActivity(Intents.INTENT_TIMER_3_HOUR, devices12.terminal.timer3_hour, TAG);
                Devices devices13 = this.devices;
                devices13.addTimersActivity(Intents.INTENT_TIMER_3_MINUTE, devices13.terminal.timer3_minute, TAG);
                Devices devices14 = this.devices;
                devices14.addTimersActivity(Intents.INTENT_TIMER_3_DAY, devices14.terminal.timer3_day, TAG);
                Devices devices15 = this.devices;
                devices15.addTimersActivity(Intents.INTENT_TIMERS_UNLIMITED, devices15.terminal.timers_unlimited, TAG);
                Control.getTimersState = 1;
            } catch (Exception e3) {
                e = e3;
                jSONObject = jSONObject2;
                e.printStackTrace();
                if (jSONObject == null) {
                    Log.i(TAG, "parsingGetTimers, формат JSON не соответствует");
                    return;
                }
                Log.e(TAG, "parsingGetTimers, exception: " + jSONObject);
            }
        } catch (Exception e4) {
            e = e4;
            jSONObject = null;
        }
    }

    public boolean getSettings(String str) {
        String str2 = this.idHeater;
        if (str2 != null && str2.length() >= 8) {
            this.idHeater.length();
        }
        if (Control.globalIsOnlineBle) {
            return false;
        }
        new HelperHttp(this.activity, Intents.DRAGONFLY_BROADCAST_ACTION, Intents.INTENT_SETTINGS_ENDPOINT, "parameters", this.idHeater).getSettingsRequest(URL.SETTINGS);
        Log.i(TAG, "getSettings for: " + this.idHeater + " and who: " + str);
        return true;
    }

    public boolean setSettings() {
        String str = this.idHeater;
        if (str != null && str.length() >= 8) {
            this.idHeater.length();
        }
        if (Control.globalIsOnlineBle) {
            return false;
        }
        boolean z = this.devices.terminal.furnace_on == 0;
        boolean z2 = this.devices.terminal.pump_in_standby == 0;
        boolean z3 = this.devices.terminal.signaling_on == 0;
        JSONObject jSONObject = new JSONObject();
        try {
            SharedPreferences sharedPreferences = this.activity.getSharedPreferences(this.activity.getSharedPreferences(Terminal.APP_PREFERENCES, 0).getString(Preferences.KEY_SELECTED_DEVICE, Control.globalSelectedIdDevice), 0);
            String str2 = "";
            String str3 = "sensor";
            if (sharedPreferences.getInt(Preferences.KEY_WORK_BY_HEATER, 0) != 1 && sharedPreferences.getInt(Preferences.KEY_WORK_BY_PANEL, 0) != 1 && sharedPreferences.getInt(Preferences.KEY_WORK_BY_OUTSIDE, 0) != 1) {
                str3 = sharedPreferences.getInt(Preferences.KEY_WORK_BY_POWER, 0) == 1 ? "power" : "";
            }
            Log.i(TAG, "air_mode saved: ".concat(str3));
            if (!str3.isEmpty()) {
                jSONObject.put("air_mode", str3);
            }
            jSONObject.put("air_circulation_wait", this.devices.terminal.vent_in_standby == 1);
            if (Control.isDragonflyUnlimitedWorkTime) {
                jSONObject.put("work_time", JSONObject.NULL);
            } else {
                jSONObject.put("work_time", this.devices.terminal.work_time);
            }
            jSONObject.put("preheater_temp", Terminal.valueSetpointPreheater);
            if (sharedPreferences.getBoolean(Preferences.KEY_PREHEATER_MODE, false)) {
                if (this.devices.terminal.warmup_mode == 2) {
                    str2 = DebugKt.DEBUG_PROPERTY_VALUE_AUTO;
                } else if (this.devices.terminal.warmup_mode == 3) {
                    str2 = "manual";
                }
                if (!str2.isEmpty()) {
                    jSONObject.put("warmup_mode", str2);
                }
            } else {
                jSONObject.put("warmup_mode", JSONObject.NULL);
            }
            boolean z4 = this.devices.terminal.pump_on_engine == 1;
            jSONObject.put("warmup_temp", Terminal.valueSetpointWarming);
            jSONObject.put("warmup_circulation_wait", z2);
            jSONObject.put("circulation_engine", z4);
            jSONObject.put("furnace_on", z);
            jSONObject.put("furnace_temp", this.devices.terminal.furnace_setpoint);
            jSONObject.put("external_start", z3);
            Devices devices = this.devices;
            if (devices != null && devices.terminal != null && this.devices.terminal.deviceType == 1) {
                jSONObject.put("engine_start", Control.globalStateEngine);
            }
            Log.i(TAG, "WHAT IS SETTINGS JSON: " + jSONObject);
        } catch (JSONException e) {
            Log.e(TAG, "settings, exception: " + e);
        }
        new HelperHttp(this.activity, Intents.DRAGONFLY_BROADCAST_ACTION, Intents.INTENT_SETTINGS_ENDPOINT, "parameters", this.idHeater).setSettingsRequest(1, URL.SETTINGS, jSONObject);
        Log.i(TAG, "setSettings for: " + this.idHeater);
        return true;
    }

    public boolean dataGetSettings() {
        if (!Control.isSuccessGetStateSettings) {
            getSettings(TAG);
        }
        Control.getSettingsState = 0;
        return true;
    }

    public boolean dataSetSettings() {
        if (!Control.isSettingsChanged) {
            return true;
        }
        setSettings();
        return true;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void parsingGetSettings(String str) {
        String str2;
        boolean z;
        boolean z2;
        JSONObject jSONObject = null;
        try {
            JSONObject jSONObject2 = new JSONObject(str);
            try {
                Log.i(TAG, "parsingGetSettings: " + str);
                Control.getSettingsState = 1;
                if (!jSONObject2.has("air_mode") || jSONObject2.isNull("air_mode")) {
                    str2 = "external_start";
                } else {
                    try {
                        str2 = "external_start";
                        try {
                            SharedPreferences.Editor editorEdit = this.activity.getSharedPreferences(this.activity.getSharedPreferences(Terminal.APP_PREFERENCES, 0).getString(Preferences.KEY_SELECTED_DEVICE, Control.globalSelectedIdDevice), 0).edit();
                            if (jSONObject2.getString("air_mode").equals("power")) {
                                this.devices.terminal.air_mode = 3;
                                editorEdit.putInt(Preferences.KEY_WORK_BY_HEATER, 0);
                                editorEdit.putInt(Preferences.KEY_WORK_BY_PANEL, 0);
                                editorEdit.putInt(Preferences.KEY_WORK_BY_OUTSIDE, 0);
                                editorEdit.putInt(Preferences.KEY_WORK_BY_POWER, 1);
                                editorEdit.putInt(Preferences.KEY_WORK_BY_DRAGONFLY_SELECTED_SENSOR, 0);
                                editorEdit.apply();
                            } else {
                                this.devices.terminal.air_mode = 5;
                                editorEdit.putInt(Preferences.KEY_WORK_BY_HEATER, 0);
                                editorEdit.putInt(Preferences.KEY_WORK_BY_PANEL, 0);
                                editorEdit.putInt(Preferences.KEY_WORK_BY_OUTSIDE, 0);
                                editorEdit.putInt(Preferences.KEY_WORK_BY_POWER, 0);
                                editorEdit.putInt(Preferences.KEY_WORK_BY_DRAGONFLY_SELECTED_SENSOR, 1);
                                editorEdit.apply();
                            }
                        } catch (NumberFormatException unused) {
                            Log.e(TAG, "Недопустимый формат");
                        }
                    } catch (NumberFormatException unused2) {
                        str2 = "external_start";
                    }
                    Terminal.dragonFlyAirMode = this.devices.terminal.air_mode;
                }
                if (jSONObject2.has("air_circulation_wait") && !jSONObject2.isNull("air_circulation_wait")) {
                    if (jSONObject2.getBoolean("air_circulation_wait")) {
                        this.devices.terminal.vent_in_standby = 1;
                    } else {
                        this.devices.terminal.vent_in_standby = 0;
                    }
                    Terminal.dragonFlyVentInStandby = this.devices.terminal.vent_in_standby;
                }
                if (jSONObject2.has("preheater_temp") && !jSONObject2.isNull("preheater_temp")) {
                    Terminal.valueSetpointPreheater = jSONObject2.getInt("preheater_temp");
                }
                SharedPreferences sharedPreferences = this.activity.getSharedPreferences(this.activity.getSharedPreferences(Terminal.APP_PREFERENCES, 0).getString(Preferences.KEY_SELECTED_DEVICE, Control.globalSelectedIdDevice), 0);
                if (jSONObject2.has("warmup_mode")) {
                    Object obj = jSONObject2.get("warmup_mode");
                    try {
                        if (obj.equals(DebugKt.DEBUG_PROPERTY_VALUE_AUTO)) {
                            Control.globalPreheaterMode = DebugKt.DEBUG_PROPERTY_VALUE_AUTO;
                            this.devices.terminal.warmup_mode = 2;
                            SharedPreferences.Editor editorEdit2 = sharedPreferences.edit();
                            editorEdit2.putBoolean(Preferences.KEY_PREHEATER_MODE, true);
                            editorEdit2.apply();
                        } else if (obj.equals("manual")) {
                            Control.globalPreheaterMode = "manual";
                            this.devices.terminal.warmup_mode = 3;
                            SharedPreferences.Editor editorEdit3 = sharedPreferences.edit();
                            editorEdit3.putBoolean(Preferences.KEY_PREHEATER_MODE, true);
                            editorEdit3.apply();
                        } else if (obj == JSONObject.NULL || jSONObject2.isNull("warmup_mode")) {
                            Control.globalPreheaterMode = null;
                            this.devices.terminal.warmup_mode = 0;
                            SharedPreferences.Editor editorEdit4 = sharedPreferences.edit();
                            editorEdit4.putBoolean(Preferences.KEY_PREHEATER_MODE, false);
                            editorEdit4.apply();
                        }
                    } catch (NumberFormatException unused3) {
                        Log.e(TAG, "Недопустимый формат");
                    }
                    Terminal.dragonFlyWarmupMode = this.devices.terminal.warmup_mode;
                    final String str3 = Control.globalPreheaterMode;
                    this.activity.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.server.dragonfly.DragonflyServer$$ExternalSyntheticLambda7
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f$0.m766x6d000c1c(str3);
                        }
                    });
                }
                if (jSONObject2.has("circulation_engine") && !jSONObject2.isNull("circulation_engine")) {
                    if (jSONObject2.getBoolean("circulation_engine")) {
                        this.devices.terminal.pump_on_engine = 1;
                    } else {
                        this.devices.terminal.pump_on_engine = 0;
                    }
                    Terminal.dragonFlyPumpOnEngine = this.devices.terminal.pump_on_engine;
                }
                if (jSONObject2.has("warmup_circulation_wait") && !jSONObject2.isNull("warmup_circulation_wait")) {
                    if (jSONObject2.getBoolean("warmup_circulation_wait")) {
                        this.devices.terminal.pump_in_standby = 0;
                    } else {
                        this.devices.terminal.pump_in_standby = 1;
                    }
                    Terminal.dragonFlyPumpInStandby = this.devices.terminal.pump_in_standby;
                }
                if (jSONObject2.has("furnace_on") && !jSONObject2.isNull("furnace_on")) {
                    if (jSONObject2.getBoolean("furnace_on")) {
                        this.devices.terminal.furnace_on = 0;
                    } else {
                        this.devices.terminal.furnace_on = 1;
                    }
                    Terminal.dragonFlyFurnaceOn = this.devices.terminal.furnace_on;
                }
                String str4 = str2;
                if (jSONObject2.has(str4) && !jSONObject2.isNull(str4)) {
                    if (jSONObject2.getBoolean(str4)) {
                        this.devices.terminal.signaling_on = 0;
                    } else {
                        this.devices.terminal.signaling_on = 1;
                    }
                    Terminal.dragonFlySignalingOn = this.devices.terminal.signaling_on;
                }
                if (!jSONObject2.has("engine_start") || jSONObject2.isNull("engine_start")) {
                    z = false;
                    z2 = true;
                } else {
                    if (jSONObject2.getString("engine_start").equals("lead")) {
                        Control.globalStateEngine = "lead";
                        z2 = true;
                        this.devices.terminal.engine_on = 1;
                    } else {
                        z2 = true;
                        z2 = true;
                        if (jSONObject2.getString("engine_start").equals("volt")) {
                            Control.globalStateEngine = "volt";
                            z = false;
                            this.devices.terminal.engine_on = 0;
                        }
                        Terminal.dragonFlyEngineOn = this.devices.terminal.engine_on;
                        final String str5 = Control.globalStateEngine;
                        this.activity.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.server.dragonfly.DragonflyServer$$ExternalSyntheticLambda8
                            @Override // java.lang.Runnable
                            public final void run() {
                                this.f$0.m767x871b8abb(str5);
                            }
                        });
                        Log.i(TAG, "stateEngine: " + Control.globalStateEngine);
                    }
                    z = false;
                    Terminal.dragonFlyEngineOn = this.devices.terminal.engine_on;
                    final String str6 = Control.globalStateEngine;
                    this.activity.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.server.dragonfly.DragonflyServer$$ExternalSyntheticLambda8
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f$0.m767x871b8abb(str6);
                        }
                    });
                    Log.i(TAG, "stateEngine: " + Control.globalStateEngine);
                }
                int i = 30;
                if (jSONObject2.has("work_time")) {
                    if (jSONObject2.isNull("work_time")) {
                        this.devices.terminal.work_time = 65535;
                        Control.workTime = 65535;
                        Log.i(TAG, "ТАЙМЕР: Безлимитный режим (work_time = null)");
                    } else {
                        int i2 = jSONObject2.getInt("work_time");
                        if (i2 == 65535 || i2 == 65535) {
                            this.devices.terminal.work_time = i2;
                            Control.workTime = i2;
                            Log.i(TAG, "ТАЙМЕР: Безлимитный режим (work_time = 65535)");
                        } else {
                            if (i2 > 0) {
                                this.devices.terminal.work_time = i2;
                                Control.workTime = i2;
                                Log.i(TAG, "ТАЙМЕР: Режим по времени, work_time = " + i2 + " мин");
                                i = i2;
                            }
                            z2 = z;
                        }
                    }
                    try {
                        SharedPreferences.Editor editorEdit5 = sharedPreferences.edit();
                        editorEdit5.putInt(Preferences.KEY_WORK_TIME_UNLIMITED, z2 ? 1 : 0);
                        if (!z2 && i > 0) {
                            editorEdit5.putInt(Preferences.KEY_WORK_TIME_HOURS, i / 60);
                            editorEdit5.putInt(Preferences.KEY_WORK_TIME_MINUTES, i % 60);
                        }
                        editorEdit5.apply();
                        Log.i(TAG, "ТАЙМЕР: SharedPreferences обновлены: unlimited=" + z2 + " hours=" + (i / 60) + " minutes=" + (i % 60));
                    } catch (Exception e) {
                        Log.e(TAG, "ТАЙМЕР: ошибка сохранения в prefs: " + e.getMessage());
                    }
                } else {
                    z2 = z;
                }
                WebSocketManager webSocketManager = this.webSocketManager;
                if (webSocketManager != null) {
                    webSocketManager.setUnlimitedMode(z2);
                    this.webSocketManager.setOperatingTime(i);
                    Log.i(TAG, "ТАЙМЕР: Настройки применены к WebSocketManager: unlimited=" + z2 + ", time=" + i + " мин");
                    this.webSocketManager.onSettingsUpdated();
                } else {
                    Log.e(TAG, "ТАЙМЕР: webSocketManager = null, настройки не переданы");
                }
                if (jSONObject2.has("warmup_temp") && !jSONObject2.isNull("warmup_temp")) {
                    Terminal.valueSetpointWarming = jSONObject2.getInt("warmup_temp");
                }
                if (jSONObject2.has("furnace_temp") && !jSONObject2.isNull("furnace_temp")) {
                    this.devices.terminal.furnace_setpoint = jSONObject2.getInt("furnace_temp");
                    Terminal.dragonFlyFurnaceSetpoint = this.devices.terminal.furnace_setpoint;
                }
                Devices devices = this.devices;
                devices.addSetupActivity(Intents.INTENT_WORK_TIME, devices.terminal.work_time);
                Devices devices2 = this.devices;
                devices2.addSetupActivity(Intents.INTENT_WARM_UP_MODE, devices2.terminal.warmup_mode);
                Devices devices3 = this.devices;
                devices3.addSetupActivity("AIR_MODE", devices3.terminal.air_mode);
                this.devices.addSetupActivity(Intents.INTENT_PREHEATER_SETPOINT, Terminal.valueSetpointPreheater);
                this.devices.addSetupActivity(Intents.INTENT_WARM_UP_SETPOINT, Terminal.valueSetpointWarming);
                Devices devices4 = this.devices;
                devices4.addSetupActivity(Intents.INTENT_VENT_IN_STANDBY, devices4.terminal.vent_in_standby);
                Devices devices5 = this.devices;
                devices5.addSetupActivity(Intents.INTENT_FURNACE_ON, devices5.terminal.furnace_on);
                Devices devices6 = this.devices;
                devices6.addSetupActivity(Intents.INTENT_FURNACE_SETPOINT, devices6.terminal.furnace_setpoint);
                Devices devices7 = this.devices;
                devices7.addSetupActivity(Intents.INTENT_PUMP_IN_STANDBY, devices7.terminal.pump_in_standby);
                Devices devices8 = this.devices;
                devices8.addSetupActivity(Intents.INTENT_PUMP_ON_ENGINE, devices8.terminal.pump_on_engine);
                Devices devices9 = this.devices;
                devices9.addSetupActivity(Intents.INTENT_SIGNALING_ON, devices9.terminal.signaling_on);
                Devices devices10 = this.devices;
                devices10.addSetupActivity(Intents.INTENT_ENGINE_ON, devices10.terminal.engine_on);
            } catch (Exception e2) {
                e = e2;
                jSONObject = jSONObject2;
                e.printStackTrace();
                if (jSONObject == null) {
                    Log.i(TAG, "parsingGetSettings, формат JSON не соответствует");
                    return;
                }
                Log.e(TAG, "parsingGetSettings, exception: " + e);
            }
        } catch (Exception e3) {
            e = e3;
        }
    }

    /* JADX INFO: renamed from: lambda$parsingGetSettings$4$com-ddinform-advers-server-dragonfly-DragonflyServer, reason: not valid java name */
    /* synthetic */ void m766x6d000c1c(String str) {
        try {
            Intent intent = new Intent(Intents.INTENT_HEATER_SETUP_SCREEN);
            intent.putExtra(Intents.INTENT_DRAGONFLY_PREHEATER_MODE, str);
            this.activity.sendBroadcast(intent);
        } catch (Exception e) {
            Log.e(TAG, "Ошибка отправки broadcast preheater mode: " + e);
        }
    }

    /* JADX INFO: renamed from: lambda$parsingGetSettings$5$com-ddinform-advers-server-dragonfly-DragonflyServer, reason: not valid java name */
    /* synthetic */ void m767x871b8abb(String str) {
        try {
            Intent intent = new Intent(Intents.INTENT_HEATER_SETUP_SCREEN);
            intent.putExtra(Intents.INTENT_DRAGONFLY_ENGINE_STATE, str);
            this.activity.sendBroadcast(intent);
        } catch (Exception e) {
            Log.e(TAG, "Ошибка отправки broadcast engine state: " + e);
        }
    }

    public boolean dataGetHistory() {
        if ((this.isData && this.codeData != 1) || this.isCommand) {
            return false;
        }
        this.isData = true;
        this.codeData = 9;
        this.counterFault = 3;
        this.dataHeaterId = null;
        getStory();
        if ((StoryActivity.isAction || StoryFragment.isAction || DiagnosticActivity.isAction || DiagnosticFragment.isAction) && Control.serverStoryCode == 409 && Control.showNoStoryGetMessageOnce) {
            this.activity.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.server.dragonfly.DragonflyServer$$ExternalSyntheticLambda9
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m761x2f88811b();
                }
            });
            Control.showNoStoryGetMessageOnce = false;
        }
        setHandlerData();
        Control.getHistoryState = 0;
        return true;
    }

    /* JADX INFO: renamed from: lambda$dataGetHistory$6$com-ddinform-advers-server-dragonfly-DragonflyServer, reason: not valid java name */
    /* synthetic */ void m761x2f88811b() {
        Toast.makeText(this.activity, R.string.toast_server_no_data, 0).show();
    }

    public boolean dataSetHistory(ArrayList<Terminal.StoryList> arrayList) {
        if ((this.isData && this.codeData != 1) || this.isCommand) {
            return false;
        }
        this.isData = true;
        this.codeData = 10;
        this.counterFault = 3;
        this.dataHeaterId = null;
        setStory(arrayList);
        setHandlerData();
        return true;
    }

    public boolean getStory() {
        String str = this.idHeater;
        if (str != null && str.length() >= 8) {
            this.idHeater.length();
        }
        if (Control.globalIsOnlineBle) {
            return false;
        }
        new Thread(new Runnable() { // from class: com.ddinform.advers.server.dragonfly.DragonflyServer$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m764x2ee86883();
            }
        }).start();
        return true;
    }

    /* JADX INFO: renamed from: lambda$getStory$7$com-ddinform-advers-server-dragonfly-DragonflyServer, reason: not valid java name */
    /* synthetic */ void m764x2ee86883() {
        int rawOffset = TimeZone.getDefault().getRawOffset();
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(System.currentTimeMillis());
        calendar.set(calendar.get(1), calendar.get(2), calendar.get(5), 0, 0, 0);
        long j = rawOffset;
        long timeInMillis = ((calendar.getTimeInMillis() + j) - 86400000) / 1000;
        long timeInMillis2 = ((calendar.getTimeInMillis() + j) - 259200000) / 1000;
        long timeInMillis3 = ((calendar.getTimeInMillis() + j) - 7776000000L) / 1000;
        SharedPreferences sharedPreferences = this.activity.getSharedPreferences(this.activity.getSharedPreferences(Terminal.APP_PREFERENCES, 0).getString(Preferences.KEY_SELECTED_DEVICE, Control.globalSelectedIdDevice), 0);
        for (int i = 0; i < 8192; i++) {
            long j2 = sharedPreferences.getLong(Preferences.KEY_STORY_UNIX + i, -1L);
            if (j2 > timeInMillis3) {
                timeInMillis3 = j2;
            }
        }
        long j3 = this.storyLastUnix;
        this.isStoryLastUnix = j3 > timeInMillis2;
        if (j3 != 0 && j3 < timeInMillis && timeInMillis3 < j3) {
            Log.i(TAG, "getStory(event_history), storyLastUnix:" + this.storyLastUnix);
            this.storyLastUnix = 0L;
            timeInMillis3 = j3;
        }
        String string = new Date(this.storyLastUnix * 1000).toString();
        String string2 = new Date(timeInMillis * 1000).toString();
        long j4 = timeInMillis3 * 1000;
        String string3 = new Date(j4).toString();
        Log.i(TAG, "getStory(" + this.idHeater + "), TESTER_15 storyLastUnix:" + string + ", now:" + string2);
        StringBuilder sb = new StringBuilder("getStory(");
        sb.append(this.idHeater);
        sb.append("), TESTER_15 isStoryLastUnix:");
        sb.append(this.isStoryLastUnix);
        Log.i(TAG, sb.toString());
        Log.i(TAG, "getStory(" + this.idHeater + "), TESTER_15 unixStart:" + string3);
        Log.i(TAG, "getStory(" + this.idHeater + "), unixStart:" + new Date(j4).toString());
        long j5 = 7776000 + timeInMillis3;
        this.storyEndUnix = j5;
        if (this.isStoryLastUnix) {
            j5 = 345600 + timeInMillis3;
        }
        Log.i(TAG, "getStory(" + this.idHeater + "), TESTER_15 unixEnd:" + new Date(1000 * j5).toString());
        Devices devices = this.devices;
        if (devices == null || devices.terminal == null || this.devices.terminal.idHeater == null) {
            return;
        }
        new HelperHttp(this.activity, Intents.DRAGONFLY_BROADCAST_ACTION, Intents.INTENT_STORY_ENDPOINT, "parameters", this.devices.terminal.idHeater).getStoryRequest(URL.EVENT_HISTORY + this.devices.terminal.idHeater + "/" + timeInMillis3 + "/" + j5 + "/");
        StringBuilder sb2 = new StringBuilder("getStory(event_history), unix_start:");
        sb2.append(timeInMillis3);
        sb2.append(", unix_end:");
        sb2.append(j5);
        Log.i(TAG, sb2.toString());
    }

    public boolean setStory(ArrayList<Terminal.StoryList> arrayList) {
        String str = this.idHeater;
        if (str != null && str.length() >= 8) {
            this.idHeater.length();
        }
        if (Control.globalIsOnlineBle) {
            return false;
        }
        for (int i = 0; i < arrayList.size(); i++) {
            JSONObject jSONObject = new JSONObject();
            if (arrayList.size() > i) {
                try {
                    jSONObject.put("unix", arrayList.get(i).unix);
                    jSONObject.put("code", arrayList.get(i).code);
                } catch (JSONException e) {
                    Log.e(TAG, "event_history, exception: " + e);
                }
                new HelperHttp(this.activity, Intents.DRAGONFLY_BROADCAST_ACTION, Intents.INTENT_STORY_ENDPOINT, "parameters", this.idHeater).setStoryRequest(1, URL.EVENT_HISTORY, jSONObject);
            }
        }
        return true;
    }

    public void parsingHistory(String str) {
        Log.i(TAG, "event_history: " + str);
        if (str.equals("{\"message\":\"Параметры успешно записаны\"}") || str.equals("{\"message\":\"Параметры перезаписались успешно\"}")) {
            Log.i(TAG, "setCommandEraseStory");
            Control.isSuccessCommand = true;
            Log.i(TAG, "SUCCESS COMMAND HISTORY SENT");
            Devices devices = this.devices;
            if (devices != null && devices.terminal != null) {
                this.devices.terminal.storyList.clear();
            }
            Devices devices2 = this.devices;
            if (devices2 == null || devices2.listDrawerPosition < 0 || this.devices.listDrawer == null || this.devices.listDrawerPosition >= this.devices.listDrawer.size() || this.devices.listDrawer.get(this.devices.listDrawerPosition).type != 2 || this.devices.terminal == null) {
                return;
            }
            this.devices.terminal.setCommandEraseStory();
            return;
        }
        if (str.equals("{\"message\":\"Ошибка записи параметров\"}") || str.equals("{\"message\":\"Ошибка перезаписи параметров\"}")) {
            this.isData = false;
            this.codeData = 0;
            this.counterFault = 0;
            resetHandlerData();
            Log.i(TAG, "setCommandEraseStory");
            Devices devices3 = this.devices;
            if (devices3 != null && devices3.terminal != null) {
                this.devices.terminal.storyList.clear();
            }
            Devices devices4 = this.devices;
            if (devices4 == null || devices4.listDrawerPosition < 0 || this.devices.listDrawer == null || this.devices.listDrawerPosition >= this.devices.listDrawer.size() || this.devices.listDrawer.get(this.devices.listDrawerPosition).type != 2 || this.devices.terminal == null) {
                return;
            }
            this.devices.terminal.setCommandEraseStory();
            return;
        }
        this.isData = false;
        this.codeData = 0;
        this.counterFault = 0;
        resetHandlerData();
        Control.getHistoryState = 1;
        JSONArray jSONArray = null;
        try {
            JSONArray jSONArray2 = new JSONArray(str);
            try {
                this.countLastStory = jSONArray2.length();
                Log.i(TAG, "event_history, countLastStory:" + this.countLastStory);
                this.storyLastUnix = this.storyEndUnix;
                Log.i(TAG, "ServerStory idSelectedDevice:" + this.devices.getIdSelectedDevice());
                SharedPreferences sharedPreferences = this.activity.getSharedPreferences(this.activity.getSharedPreferences(Terminal.APP_PREFERENCES, 0).getString(Preferences.KEY_SELECTED_DEVICE, Control.globalSelectedIdDevice), 0);
                for (int i = 0; i < jSONArray2.length(); i++) {
                    int i2 = jSONArray2.getJSONObject(i).getInt("unix");
                    int i3 = jSONArray2.getJSONObject(i).getInt("code");
                    long rawOffset = TimeZone.getDefault().getRawOffset();
                    int i4 = i2 - ((int) (rawOffset / 1000));
                    long j = i4;
                    long j2 = 1000 * j;
                    Log.i(TAG, "event_history, unix: " + i4 + ", code: " + i3 + ", time:" + new Date(j2).toString());
                    if (i3 > 255) {
                        i3 = (i3 & 255) + ((65280 & i3) >> 8);
                    }
                    if (i3 > 0) {
                        StoryActivity.newProtocolStoryToPreferences(sharedPreferences, j, i3);
                    }
                    Date date = new Date(j2 - rawOffset);
                    Log.i(TAG, "event_history array[" + i + "]=" + date + ":" + i3);
                    Calendar.getInstance().setTime(date);
                }
                Intent intent = new Intent(Intents.MAIN_BROADCAST_ACTION);
                intent.putExtra(Intents.INTENT_VIEW_STORY, true);
                this.activity.sendBroadcast(intent);
            } catch (Exception e) {
                e = e;
                jSONArray = jSONArray2;
                e.printStackTrace();
                if (jSONArray == null) {
                    Log.i(TAG, "event_history, формат JSON не соответствует");
                    return;
                }
                Log.e(TAG, "event_history, exception: " + jSONArray + e);
            }
        } catch (Exception e2) {
            e = e2;
        }
    }

    public boolean dataGetGraphs() {
        if ((this.isData && this.codeData != 1) || this.isCommand) {
            return false;
        }
        this.isData = true;
        this.codeData = 11;
        this.counterFault = 3;
        this.dataHeaterId = null;
        getGraph();
        if ((AnalyticsActivity.isAction || AnalyticsFragment.isAction) && Control.serverGraphCode == 409 && Control.showNoGraphGetMessageOnce) {
            this.activity.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.server.dragonfly.DragonflyServer$$ExternalSyntheticLambda3
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m760xa244ce6a();
                }
            });
            Control.showNoGraphGetMessageOnce = false;
        }
        setHandlerData();
        Control.getGraphsState = 0;
        return true;
    }

    /* JADX INFO: renamed from: lambda$dataGetGraphs$8$com-ddinform-advers-server-dragonfly-DragonflyServer, reason: not valid java name */
    /* synthetic */ void m760xa244ce6a() {
        Toast.makeText(this.activity, R.string.toast_server_no_data, 0).show();
    }

    public boolean dataSetGraphs(ArrayList<Terminal.GraphList> arrayList) {
        if ((this.isData && this.codeData != 1) || this.isCommand) {
            return false;
        }
        this.isData = true;
        this.codeData = 12;
        this.counterFault = 3;
        this.dataHeaterId = null;
        setGraphs(arrayList);
        setHandlerData();
        return true;
    }

    public boolean getGraph() {
        String str = this.idHeater;
        if (str != null && str.length() >= 8) {
            this.idHeater.length();
        }
        if (Control.globalIsOnlineBle) {
            return false;
        }
        new Thread(new Runnable() { // from class: com.ddinform.advers.server.dragonfly.DragonflyServer$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m763xe4cb6d48();
            }
        }).start();
        return true;
    }

    /* JADX INFO: renamed from: lambda$getGraph$9$com-ddinform-advers-server-dragonfly-DragonflyServer, reason: not valid java name */
    /* synthetic */ void m763xe4cb6d48() {
        int rawOffset = TimeZone.getDefault().getRawOffset();
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(System.currentTimeMillis());
        calendar.set(calendar.get(1), calendar.get(2), calendar.get(5), 0, 0, 0);
        long j = rawOffset;
        long j2 = 1000;
        long timeInMillis = ((calendar.getTimeInMillis() + j) - 86400000) / 1000;
        long timeInMillis2 = ((calendar.getTimeInMillis() + j) - 604800000) / 1000;
        long timeInMillis3 = ((calendar.getTimeInMillis() + j) - 604800000) / 1000;
        Log.i(TAG, "getGraph, unixStart1:" + new Date(timeInMillis3 * 1000).toString());
        SharedPreferences sharedPreferences = this.activity.getSharedPreferences(this.activity.getSharedPreferences(Terminal.APP_PREFERENCES, 0).getString(Preferences.KEY_SELECTED_DEVICE, Control.globalSelectedIdDevice), 0);
        int i = 0;
        while (i < 6192) {
            long j3 = j2;
            long j4 = sharedPreferences.getLong(Preferences.KEY_GRAPH_UNIX + i, -1L);
            if (j4 > timeInMillis3) {
                timeInMillis3 = j4;
            }
            i++;
            j2 = j3;
        }
        long j5 = j2;
        long j6 = this.graphLastUnix;
        this.isGraphLastUnix = j6 > timeInMillis2;
        if (j6 != 0 && j6 < timeInMillis && timeInMillis3 < j6) {
            Log.i(TAG, "getGraph(vt_graphs), graphLastUnix:" + this.graphLastUnix);
            this.graphLastUnix = 0L;
            timeInMillis3 = j6;
        }
        Log.i(TAG, "getGraph, unixStart:" + new Date(timeInMillis3 * j5).toString());
        long j7 = 604800 + timeInMillis3;
        this.graphEndUnix = j7;
        if (this.isGraphLastUnix) {
            j7 = 345600 + timeInMillis3;
        }
        Devices devices = this.devices;
        if (devices == null || devices.terminal == null || this.devices.terminal.idHeater == null) {
            return;
        }
        new HelperHttp(this.activity, Intents.DRAGONFLY_BROADCAST_ACTION, Intents.INTENT_GRAPHS_ENDPOINT, "parameters", this.devices.terminal.idHeater).getGraphRequest(URL.GRAPH + this.devices.terminal.idHeater + "/" + timeInMillis3 + "/" + j7 + "/");
        StringBuilder sb = new StringBuilder("getGraph(vt_graphs), unix_start:");
        sb.append(timeInMillis3);
        sb.append(", unix_end:");
        sb.append(j7);
        Log.i(TAG, sb.toString());
    }

    public boolean setBleDragonflyGraphs(long j, long j2, long j3, long j4) {
        String str;
        if (!isActivityAlive() || (str = this.idHeater) == null || str.isEmpty()) {
            Log.e(TAG, "setBleDragonflyGraphs: activity or idHeater is invalid");
            return false;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("unix", j);
            jSONObject.put("voltage", j2);
            jSONObject.put("temp1", j3);
            jSONObject.put("temp2", j4);
        } catch (JSONException e) {
            Log.e(TAG, "vt_graphs, exception: " + e);
        }
        new HelperHttp(this.activity, Intents.DRAGONFLY_BROADCAST_ACTION, Intents.INTENT_GRAPHS_ENDPOINT, "parameters", this.idHeater).setGraphRequest(Control.isFirstGraphPOST ? 1 : 7, URL.GRAPH + this.idHeater + "/", jSONObject);
        return true;
    }

    public boolean setGraphs(ArrayList<Terminal.GraphList> arrayList) {
        if (Control.globalIsOnlineBle || arrayList.size() <= 0) {
            return false;
        }
        Log.i(TAG, "setGraphs, idHeater:" + this.idHeater + ", voltage:" + arrayList.get(0).voltage + ", temp1:" + arrayList.get(0).temp1 + ", temp2:" + arrayList.get(0).temp2);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("unix", arrayList.get(0).unix);
            jSONObject.put("voltage", arrayList.get(0).voltage);
            jSONObject.put("temp1", arrayList.get(0).temp1);
            jSONObject.put("temp2", arrayList.get(0).temp2);
        } catch (JSONException e) {
            Log.e(TAG, "vt_graphs, exception: " + e);
        }
        new HelperHttp(this.activity, Intents.DRAGONFLY_BROADCAST_ACTION, Intents.INTENT_GRAPHS_ENDPOINT, "parameters", this.idHeater).setGraphRequest(Control.isFirstGraphPOST ? 1 : 7, URL.GRAPH + this.idHeater + "/", jSONObject);
        return true;
    }

    public void parsingGraphs(String str) {
        Log.i(TAG, "vt_graphs str: " + str);
        if (str.equals("{\"message\":\"Параметры успешно записаны\"}") || str.equals("{\"message\":\"Параметры перезаписались успешно\"}")) {
            this.isData = false;
            this.codeData = 0;
            this.counterFault = 0;
            resetHandlerData();
            Log.i(TAG, "setCommandEraseGraph");
            Control.isSuccessCommand = true;
            Log.i(TAG, "SUCCESS COMMAND GRAPHS SENT");
            Devices devices = this.devices;
            if (devices != null && devices.terminal != null) {
                this.devices.terminal.graphList.clear();
            }
            Devices devices2 = this.devices;
            if (devices2 != null && devices2.listDrawerPosition >= 0 && this.devices.listDrawer != null && this.devices.listDrawerPosition < this.devices.listDrawer.size() && this.devices.listDrawer.get(this.devices.listDrawerPosition).type == 2 && this.devices.terminal != null) {
                this.devices.terminal.setCommandEraseGraph();
            }
            Devices devices3 = this.devices;
            if (devices3 == null || devices3.terminal == null) {
                return;
            }
            this.devices.terminal.indexGraphArray = 0;
            return;
        }
        if (str.equals("{\"message\":\"Ошибка записи параметров\"}") || str.equals("{\"message\":\"Ошибка перезаписи параметров\"}")) {
            return;
        }
        this.isData = false;
        this.codeData = 0;
        this.counterFault = 0;
        resetHandlerData();
        Control.getGraphsState = 1;
        JSONArray jSONArray = null;
        try {
            JSONArray jSONArray2 = new JSONArray(str);
            try {
                Log.i(TAG, "WHAT IS JSON ARRAY SIZE: " + jSONArray2);
                this.countLastGraph = jSONArray2.length();
                Log.i(TAG, "vt_graphs, countLastGraph:" + this.countLastGraph);
                this.graphLastUnix = this.graphEndUnix;
                for (int i = 0; i < jSONArray2.length(); i++) {
                    int i2 = jSONArray2.getJSONObject(i).getInt("unix");
                    int i3 = jSONArray2.getJSONObject(i).getInt("voltage");
                    int i4 = jSONArray2.getJSONObject(i).getInt("temp1");
                    int i5 = jSONArray2.getJSONObject(i).getInt("temp2");
                    if (i4 > 127) {
                        i4 += InputDeviceCompat.SOURCE_ANY;
                    }
                    int i6 = i4;
                    if (i5 > 127) {
                        i5 += InputDeviceCompat.SOURCE_ANY;
                    }
                    Log.i(TAG, "vt_graphs, unix: " + i2 + ", voltage: " + i3 + ", temp1: " + i6 + ", temp2: " + i5);
                    long j = (long) i2;
                    Date date = new Date((1000 * j) - ((long) TimeZone.getDefault().getRawOffset()));
                    Log.i(TAG, "Read from server Graph array[" + i + "]=" + date + ":" + i3);
                    Calendar.getInstance().setTime(date);
                    AnalyticsActivity.newProtocolGraphToPreferences(this.activity.getSharedPreferences(this.activity.getSharedPreferences(Terminal.APP_PREFERENCES, 0).getString(Preferences.KEY_SELECTED_DEVICE, Control.globalSelectedIdDevice), 0), j, (float) i3, i6, i5);
                }
                Intent intent = new Intent(Intents.MAIN_BROADCAST_ACTION);
                intent.putExtra(Intents.INTENT_REVIEW_GRAPH, true);
                this.activity.sendBroadcast(intent);
            } catch (Exception e) {
                e = e;
                jSONArray = jSONArray2;
                e.printStackTrace();
                if (jSONArray == null) {
                    Log.i(TAG, "vt_graphs, формат JSON не соответствует");
                    return;
                }
                Log.e(TAG, "vt_graphs, exception: " + e);
            }
        } catch (Exception e2) {
            e = e2;
        }
    }

    public void addCommand(int i) {
        if (this.devices.listDrawerPosition < 0 || this.devices.listDrawerPosition >= this.devices.listDrawer.size()) {
            return;
        }
        this.devices.listDrawer.get(this.devices.listDrawerPosition).command |= i;
        this.lastCommand = i;
        this.counterCommand = 10;
    }

    public void addCommand(int i, int i2) {
        if (i2 < 0 || i2 >= this.devices.listDrawer.size()) {
            return;
        }
        this.devices.listDrawer.get(i2).command |= i;
        this.lastCommand = i;
        this.counterCommand = 10;
    }

    public void handlerDragonFly401(String str) {
        if (this.isFixDragonFly401) {
            headFixDragonFly401();
            this.isFixDragonFly401 = false;
        }
    }

    public void headFixDragonFly401() {
        new HelperHttp(this.activity, Intents.DRAGONFLY_BROADCAST_ACTION, Intents.INTENT_401_DRAGONFLY, Intents.INTENT_401_DRAGONFLY, null).headSessionWithFkRequest401(URL.HEAD_SESSION);
    }

    public boolean getModemVersion(String str) {
        if (str != null && str.length() >= 8 && str.length() < 13) {
            new HelperHttp(this.activity, Intents.DRAGONFLY_BROADCAST_ACTION, Intents.INTENT_MODEM_VERSION_ENDPOINT, "versions", str).getModemVersionRequest(URL.MODEM_VERSIONS + str);
            StringBuilder sb = new StringBuilder("getModemVersion for: ");
            sb.append(str);
            Log.d(TAG, sb.toString());
            return true;
        }
        Log.e(TAG, "getModemVersion fault, idHeater:" + str);
        return false;
    }

    public boolean getFirmware(final String str, final int i, final int i2) {
        String str2 = this.idHeater;
        if (str2 != null && str2.length() >= 8) {
            this.idHeater.length();
        }
        if (Control.globalIsOnlineBle) {
            return false;
        }
        new Thread(new Runnable() { // from class: com.ddinform.advers.server.dragonfly.DragonflyServer$$ExternalSyntheticLambda5
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m762xbd2beea3(str, i, i2);
            }
        }).start();
        return true;
    }

    /* JADX INFO: renamed from: lambda$getFirmware$10$com-ddinform-advers-server-dragonfly-DragonflyServer, reason: not valid java name */
    /* synthetic */ void m762xbd2beea3(String str, int i, int i2) {
        if (this.devices.terminal.idHeater != null) {
            Long.valueOf(Calendar.getInstance().getTimeInMillis() / 1000);
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("name", str);
                jSONObject.put("addr", Integer.toString(i));
                jSONObject.put("len", Integer.toString(i2));
                Log.i(TAG, "getFirmware : ");
            } catch (JSONException e) {
                Log.e(TAG, "firmware, exception: " + e);
            }
            new HelperHttp(this.activity, Intents.DRAGONFLY_BROADCAST_ACTION, Intents.INTENT_ASSETS_ENDPOINT, "firmwares", this.devices.terminal.idHeater).setFirmwareRequest(1, URL.FIRMWARES, jSONObject);
            Log.i(TAG, "getFirmware: " + str);
        }
    }

    public void parsingModemVersion(String str) {
        boolean z;
        JSONObject jSONObject = null;
        try {
            Log.i(TAG, "parsingModemVersion: " + str);
            JSONObject jSONObject2 = new JSONObject(str);
            try {
                Log.i(TAG, "PARSING OBJECT: " + jSONObject2);
                String string = jSONObject2.getString("actual_eco");
                String string2 = jSONObject2.getString("actual_dragonfly");
                Control.isForceModemUpdate = jSONObject2.getBoolean("isForce");
                String strOptString = jSONObject2.optString("current_version");
                Control.modemActualVersionECO = string;
                Control.modemActualVersionDragonFly = string2;
                Intent intent = new Intent(Intents.MAIN_BROADCAST_ACTION);
                if (!jSONObject2.has("current_version") || jSONObject2.isNull("current_version")) {
                    Control.modemCurrentVersionFromDB = "-.-.-.-";
                } else {
                    Control.modemCurrentVersionFromDB = strOptString;
                }
                Log.i(TAG, "CHECK CURRENT_VERSION: " + Control.modemCurrentVersionFromDB);
                boolean z2 = false;
                String string3 = this.activity.getSharedPreferences(this.activity.getSharedPreferences(Terminal.APP_PREFERENCES, 0).getString(Preferences.KEY_SELECTED_DEVICE, Control.globalSelectedIdDevice), 0).getString(Preferences.KEY_INFO_MODEM_SV, "-.-.-.-");
                if (!jSONObject2.has("current_version") || jSONObject2.isNull("current_version")) {
                    if (string3.equals(Control.modemActualVersionECO) || string3.equals(Control.modemActualVersionDragonFly)) {
                        Control.isShowModemMessage = false;
                        z = false;
                    } else {
                        Control.isShowModemMessage = true;
                        z = true;
                    }
                    intent.putExtra("modem_force_update_cache", z);
                }
                intent.putExtra("modem_show_update_message", Control.isShowModemMessage);
                Control.showAuth = (Control.modemCurrentVersionFromDB.equals(Control.modemActualVersionECO) || Control.modemCurrentVersionFromDB.equals(Control.modemActualVersionDragonFly)) && !Control.isShowModemMessage;
                if (!string3.equals(Control.modemActualVersionECO) && !string3.equals(Control.modemActualVersionDragonFly)) {
                    z2 = true;
                }
                intent.putExtra("show_auth", Control.showAuth);
                intent.putExtra("modem_available_new_version", z2);
                if (Control.modemCurrentVersionFromDB.equals(Control.modemActualVersionECO) || Control.modemCurrentVersionFromDB.equals(Control.modemActualVersionDragonFly) || Control.modemCurrentVersionFromDB.equals("2.0.2.15")) {
                    string3.equals("-.-.-.-");
                }
                this.activity.sendBroadcast(intent);
            } catch (Exception e) {
                e = e;
                jSONObject = jSONObject2;
                e.printStackTrace();
                if (jSONObject == null) {
                    Log.i(TAG, "modem_version, формат JSON не соответствует");
                    return;
                }
                Log.e(TAG, "modem_version, exception: " + e);
            }
        } catch (Exception e2) {
            e = e2;
        }
    }

    public void parsingAssets(String str) {
        Log.i(TAG, "assets: " + str);
        if (str.equals("ok")) {
            return;
        }
        if (str.equals("error")) {
            this.activity.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.server.dragonfly.DragonflyServer$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    DragonflyServer.lambda$parsingAssets$11();
                }
            });
            return;
        }
        Intent intent = new Intent(CheckUpdateActivity.BROADCAST_ACTION);
        intent.putExtra("firmware_json", str);
        this.activity.sendBroadcast(intent);
    }

    public void close() {
        BroadcastReceiver broadcastReceiver;
        Timer timer = this.mTimerData;
        if (timer != null) {
            timer.cancel();
            this.mTimerData = null;
        }
        Timer timer2 = this.mTimerCommand;
        if (timer2 != null) {
            timer2.cancel();
            this.mTimerCommand = null;
        }
        Activity activity = this.activity;
        if (activity == null || (broadcastReceiver = this.br) == null) {
            return;
        }
        try {
            activity.unregisterReceiver(broadcastReceiver);
        } catch (Exception e) {
            e.printStackTrace();
            Log.i(TAG, "server, close exception:" + e);
        }
    }
}

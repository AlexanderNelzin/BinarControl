package com.ddinform.advers.bluetooth;

import android.app.Activity;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.util.Log;
import com.ddinform.advers.Control;
import com.ddinform.advers.MainActivity;
import com.ddinform.advers.Slider;
import com.ddinform.advers.activities.analytics.AnalyticsActivity;
import com.ddinform.advers.activities.installation.InstallationHeaterActivity;
import com.ddinform.advers.activities.settings.DebugActivity;
import com.ddinform.advers.activities.settings.Setup14TCMiniActivity;
import com.ddinform.advers.activities.settings.SetupAirActivity;
import com.ddinform.advers.activities.settings.SetupBinar10Activity;
import com.ddinform.advers.activities.settings.SetupBinarActivity;
import com.ddinform.advers.activities.settings.SetupSpherosActivity;
import com.ddinform.advers.activities.story.DiagnosticActivity;
import com.ddinform.advers.activities.story.StoryActivity;
import com.ddinform.advers.activities.timers.DragonflyTimersSender;
import com.ddinform.advers.activities.timers.TimersActivity;
import com.ddinform.advers.activities.update.ble.CheckUpdateActivity;
import com.ddinform.advers.server.api.HelperHttp;
import com.ddinform.advers.server.api.URL;
import com.ddinform.advers.server.dragonfly.DragonflyServer;
import com.ddinform.advers.server.eco.EcoServer;
import com.ddinform.advers.server.socket.WebSocketManager;
import com.ddinform.advers.tablet.analytics.AnalyticsFragment;
import com.ddinform.advers.tablet.settings.DebugFragment;
import com.ddinform.advers.tablet.settings.Setup14TCMiniFragment;
import com.ddinform.advers.tablet.settings.SetupAirFragment;
import com.ddinform.advers.tablet.settings.SetupBinar10Fragment;
import com.ddinform.advers.tablet.settings.SetupBinarFragment;
import com.ddinform.advers.tablet.settings.SetupSpherosFragment;
import com.ddinform.advers.tablet.story.DiagnosticFragment;
import com.ddinform.advers.tablet.story.StoryFragment;
import com.ddinform.advers.tablet.timers.TimersTabletFragment;
import com.ddinform.advers.tablet.update.CheckUpdateFragment;
import com.ddinform.advers.utils.common.SerialListener;
import com.ddinform.advers.utils.common.SerialService;
import com.ddinform.advers.utils.common.SerialSocket;
import com.ddinform.advers.utils.domain.Intents;
import com.ddinform.advers.utils.domain.Preferences;
import com.ddinform.advers.utils.log.HexLogger;
import com.ddinform.advers.utils.managers.ExecutionManager;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Objects;
import java.util.Random;
import java.util.TimeZone;
import java.util.Timer;
import java.util.TimerTask;
import kotlin.UByte;
import kotlin.jvm.internal.ByteCompanionObject;

/* JADX INFO: loaded from: classes.dex */
public class Terminal implements ServiceConnection, SerialListener {
    public static final String APP_PREFERENCES = "mysettings";
    public static final String APP_PREFERENCES_ID = "ID";
    public static final String APP_PREFERENCES_ISID = "ISID";
    public static final String BROADCAST_ACTION = "com.ddinform.advers.bluetooth.Terminal";
    public static final int DEVICE_ID = 5;
    public static final String TAG = "Terminal";
    public static int dragonFlyAirMode;
    public static int dragonFlyEngineOn;
    public static int dragonFlyFurnaceOn;
    public static int dragonFlyFurnaceSetpoint;
    public static int dragonFlyPumpInStandby;
    public static int dragonFlyPumpOnEngine;
    public static int dragonFlySignalingOn;
    public static int dragonFlyVentInStandby;
    public static int dragonFlyWarmupMode;
    public static SerialService service;
    public static int valueSetpointAir;
    public static int valueSetpointPower;
    public static int valueSetpointPreheater;
    public static int valueSetpointVentilation;
    public static int valueSetpointWarming;
    public Activity activity;
    public int assemblyNumberHeater;
    public int bigDataCounter;
    BroadcastReceiver br;
    public Control control;
    private int counterSetSetupDevice;
    private int counterSetTimersDevice;
    int counterWriteSetup;
    private final String deviceAddress;
    public int deviceProtocol;
    public int deviceType;
    public Devices devices;
    public DragonflyServer dragonflyServer;
    public EcoServer ecoServer;
    int handlerCounter;
    public String idHeater;
    public int indexGraphArray;
    public int indexStoryArray;
    boolean isBLE;
    public boolean isCancelConnection;
    boolean isDragonflyModem;
    boolean isECO;
    private boolean isSavedID;
    boolean isWriteSetup;
    public int mBleAccept;
    public int mBleCancel;
    Timer mTimer;
    public int modeConnect;
    ParamArray[] paramArray;
    public String phoneModem;
    public String[] phones;
    private final SharedPreferences prefs;
    public int serialNumberHeater;
    SetupArray[] setupArray;
    public Slider slider;
    private String[] string_buffer;
    public String timezone;
    public String versionPanel;
    public WebSocketManager webSocketManager;
    public int work_time;
    public static Connected connected = Connected.False;
    private static final char[] HEX_ARRAY = "0123456789ABCDEF".toCharArray();
    public int lastRawStage = -1;
    public int lastRawMode = -1;
    private final Handler handlerCheckBleData = new Handler();
    private final Handler handler = new Handler();
    private boolean initialStart = true;
    public final int MODE_CONNECT_SET_KEY = 0;
    public final int MODE_CONNECT_GET_KEY = 1;
    public final int MODE_CONNECT_GET_VERSION = 2;
    public final int MODE_CONNECT_GET_SETUP = 3;
    public int counterTrans = 0;
    public final int COUNTER_TRANS_MAX = 10;
    public int counterFault = 0;
    public final int COUNTER_FAULT_MAX = 2;
    public boolean isReadStory = true;
    public boolean isReadGraph = true;
    public final int[] device_ID = new int[16];
    public String idDragonFly = "";
    public int handlerCount = 10;
    public int searchCount = 2;
    public boolean[] isReadFlash = new boolean[100];
    public long[] valueWriteFlash = new long[100];
    public boolean[] isReadRam = new boolean[100];
    public boolean[] isReadCommand = new boolean[255];
    public ArrayList<GraphList> graphList = new ArrayList<>();
    public ArrayList<StoryList> storyList = new ArrayList<>();
    public int stage = -1;
    public int mode = -1;
    final int RECONNECT_COUNTER_MAX = 15;
    int reconnectCounter = 0;
    int serverPositionParameters = 0;
    int serverCounterParameters = 0;
    int serverCounterSettings = 1;
    int serverCounterTimers = 2;
    public int serverCounterStory = 3;
    public int serverCounterGraph = 4;
    int serverCounterPhones = 5;
    int finishCount = 1800;
    boolean isCheckModemVersion = true;
    public int air_mode = -1;
    public int vent_in_standby = -1;
    public int warmup_mode = -1;
    public int pump_in_standby = -1;
    public int pump_on_engine = -1;
    public int furnace_on = -1;
    public int furnace_setpoint = -1;
    public int signaling_on = -1;
    public int engine_on = -1;
    public int eco_mode = -1;
    public int timers_unlimited = -1;
    public int timer1_day = -1;
    public int timer2_day = -1;
    public int timer3_day = -1;
    public int timer1_hour = -1;
    public int timer2_hour = -1;
    public int timer3_hour = -1;
    public int timer1_minute = -1;
    public int timer2_minute = -1;
    public int timer3_minute = -1;
    public int timer1_on = -1;
    public int timer2_on = -1;
    public int timer3_on = -1;

    public enum Connected {
        False,
        Pending,
        True
    }

    public static class GraphList {
        public long unix = 0;
        public long voltage = 0;
        public long temp1 = 0;
        public long temp2 = 0;
    }

    public static class StoryList {
        public long unix = 0;
        public long code = 0;
    }

    static int calcCrc8(int i, int i2) {
        for (int i3 = 1; i3 <= 8; i3++) {
            int i4 = i2 & 1;
            i2 >>= 1;
            if ((i & 1) != i4) {
                i2 ^= 161;
            }
            i >>= 1;
        }
        return i2;
    }

    public void on_stop() {
    }

    public void setCommandRefill() {
    }

    static /* synthetic */ int access$210(Terminal terminal) {
        int i = terminal.counterSetTimersDevice;
        terminal.counterSetTimersDevice = i - 1;
        return i;
    }

    static /* synthetic */ int access$310(Terminal terminal) {
        int i = terminal.counterSetSetupDevice;
        terminal.counterSetSetupDevice = i - 1;
        return i;
    }

    public void setWebSocketManager(WebSocketManager webSocketManager) {
        this.webSocketManager = webSocketManager;
    }

    private static class SetupArray {
        int counter;
        int number;
        long value;

        /* synthetic */ SetupArray(AnonymousClass1 anonymousClass1) {
            this();
        }

        private SetupArray() {
            this.number = 0;
            this.value = 0L;
            this.counter = 0;
        }
    }

    private static class ParamArray {
        int number;

        /* synthetic */ ParamArray(AnonymousClass1 anonymousClass1) {
            this();
        }

        private ParamArray() {
            this.number = 0;
        }
    }

    public Terminal(Activity activity, Devices devices, String str) {
        AnonymousClass1 anonymousClass1;
        int i;
        int i2 = 2;
        this.deviceType = -1;
        this.idHeater = "";
        this.isSavedID = false;
        int i3 = 4;
        int i4 = 5;
        this.work_time = -1;
        this.activity = activity;
        this.devices = devices;
        SharedPreferences sharedPreferences = activity.getSharedPreferences("user", 0);
        this.isDragonflyModem = sharedPreferences.getBoolean(Preferences.KEY_MODEM_DRAGONFLY, false);
        this.isECO = sharedPreferences.getBoolean(Preferences.KEY_MODEM_ECO_DEVICE, false);
        this.isBLE = sharedPreferences.getBoolean(Preferences.KEY_BLE_DEVICE, false);
        if (this.isDragonflyModem && devices != null) {
            this.webSocketManager = devices.getWebSocketManager();
            Log.i(TAG, "WebSocketManager получен из Devices: ".concat(this.webSocketManager != null ? "есть" : "нет"));
        }
        this.setupArray = new SetupArray[100];
        int i5 = 0;
        while (true) {
            anonymousClass1 = null;
            if (i5 >= 100) {
                break;
            }
            this.setupArray[i5] = new SetupArray(anonymousClass1);
            i5++;
            i4 = i4;
        }
        int i6 = i4;
        this.paramArray = new ParamArray[100];
        for (int i7 = 0; i7 < 100; i7++) {
            this.paramArray[i7] = new ParamArray(anonymousClass1);
        }
        Log.i(TAG, "CURRENT DEVICE IS ECO:" + this.isECO);
        Log.i(TAG, "CURRENT DEVICE IS BLE:" + this.isBLE);
        Log.i(TAG, "CURRENT DEVICE IS DRAGONFLY :" + this.isDragonflyModem);
        this.phones = new String[7];
        this.counterSetTimersDevice = 0;
        this.counterSetSetupDevice = 0;
        this.indexStoryArray = 0;
        this.control = new Control(activity, -1, devices.getIdSelectedDevice(), devices);
        this.deviceAddress = str;
        close();
        SharedPreferences sharedPreferences2 = activity.getSharedPreferences(APP_PREFERENCES, 0);
        this.prefs = sharedPreferences2;
        if (sharedPreferences2.contains(APP_PREFERENCES_ISID)) {
            this.isSavedID = sharedPreferences2.getBoolean(APP_PREFERENCES_ISID, false);
        }
        if (this.isSavedID) {
            loadText();
            if (sharedPreferences2.contains(APP_PREFERENCES_ID)) {
                try {
                    int iMin = Math.min(this.string_buffer.length, this.device_ID.length);
                    for (int i8 = 0; i8 < iMin; i8++) {
                        this.device_ID[i8] = (byte) Integer.parseInt(this.string_buffer[i8]);
                    }
                } catch (NumberFormatException e) {
                    Log.e(TAG, "Failed to parse device_ID from saved data: " + e.getMessage());
                    generateDeviceId();
                }
                SharedPreferences sharedPreferences3 = activity.getSharedPreferences("PU28", 0);
                int[] iArr = {Integer.parseInt(sharedPreferences3.getString(Preferences.KEY_DEVICES_PU_28_KEY_1, "9")), Integer.parseInt(sharedPreferences3.getString(Preferences.KEY_DEVICES_PU_28_KEY_2, "10")), Integer.parseInt(sharedPreferences3.getString(Preferences.KEY_DEVICES_PU_28_KEY_3, "11")), Integer.parseInt(sharedPreferences3.getString(Preferences.KEY_DEVICES_PU_28_KEY_4, "12")), Integer.parseInt(sharedPreferences3.getString(Preferences.KEY_DEVICES_PU_28_KEY_5, "13")), Integer.parseInt(sharedPreferences3.getString(Preferences.KEY_DEVICES_PU_28_KEY_6, "14")), Integer.parseInt(sharedPreferences3.getString(Preferences.KEY_DEVICES_PU_28_KEY_7, "15")), Integer.parseInt(sharedPreferences3.getString(Preferences.KEY_DEVICES_PU_28_KEY_8, "16"))};
                devices.getKeyDevice(iArr);
                int i9 = 0;
                while (i9 < 8) {
                    this.device_ID[i9 + 8] = (byte) iArr[i9];
                    Log.i(TAG, "getKeyDevice key: " + iArr[i9]);
                    i9++;
                    i3 = i3;
                }
            }
            i = i3;
        } else {
            i = 4;
            Log.i(TAG, "generateDeviceId... ");
            generateDeviceId();
        }
        String string = activity.getSharedPreferences(APP_PREFERENCES, 0).getString(Preferences.KEY_SELECTED_DEVICE, Control.globalSelectedIdDevice);
        SharedPreferences sharedPreferences4 = activity.getSharedPreferences(string, 0);
        this.phoneModem = sharedPreferences4.getString(Preferences.KEY_PHONE_MODEM_INIT, "");
        this.phones[0] = sharedPreferences4.getString(Preferences.KEY_PHONE_INIT, "----");
        this.phones[1] = sharedPreferences4.getString(Preferences.KEY_PHONE_1_INIT, "----");
        this.phones[2] = sharedPreferences4.getString(Preferences.KEY_PHONE_2_INIT, "----");
        this.phones[3] = sharedPreferences4.getString(Preferences.KEY_PHONE_3_INIT, "----");
        this.phones[i] = sharedPreferences4.getString(Preferences.KEY_PHONE_4_INIT, "----");
        this.phones[i6] = sharedPreferences4.getString(Preferences.KEY_PHONE_5_INIT, "----");
        this.phones[6] = sharedPreferences4.getString(Preferences.KEY_PHONE_BALANCE_INIT, "----");
        Slider slider = new Slider(activity, devices);
        this.slider = slider;
        slider.createCircularSeekBar();
        this.slider.handler();
        this.slider.resetScaleState();
        activity.bindService(new Intent(activity, (Class<?>) SerialService.class), this, 1);
        SerialService serialService = service;
        if (serialService != null) {
            serialService.attach(this);
        } else {
            try {
                activity.startService(new Intent(activity, (Class<?>) SerialService.class));
            } catch (Exception e2) {
                Log.w(TAG, "startService failed, relying on bindService: " + e2.getMessage());
            }
        }
        setHandler();
        if (devices != null && devices.listDrawerPosition >= 0 && devices.listDrawerPosition < devices.listDrawer.size()) {
            this.idHeater = devices.listDrawer.get(devices.listDrawerPosition).heaterId;
        }
        Log.i(TAG, "tester0, server create; old:" + this.dragonflyServer);
        if (this.isDragonflyModem) {
            DragonflyServer dragonflyServer = this.dragonflyServer;
            if (dragonflyServer != null) {
                dragonflyServer.close();
            }
            this.dragonflyServer = null;
            DragonflyServer dragonflyServer2 = new DragonflyServer(activity, devices, this.idHeater);
            this.dragonflyServer = dragonflyServer2;
            WebSocketManager webSocketManager = this.webSocketManager;
            if (webSocketManager != null) {
                dragonflyServer2.setWebSocketManager(webSocketManager);
                Log.i(TAG, "WebSocketManager передан в DragonflyServer");
            }
        } else {
            EcoServer ecoServer = this.ecoServer;
            if (ecoServer != null) {
                ecoServer.close();
            }
            this.ecoServer = null;
            if (this.isECO && Control.isChangedSavedDevice) {
                this.ecoServer = new EcoServer(activity, devices, string);
            } else {
                this.ecoServer = new EcoServer(activity, devices, this.idHeater);
            }
        }
        if (devices != null && devices.listDrawerPosition >= 0 && devices.listDrawerPosition < devices.listDrawer.size()) {
            Log.i(TAG, "Mysql get story and graph: " + devices.listDrawer.get(devices.listDrawerPosition).id);
        }
        SharedPreferences sharedPreferences5 = activity.getSharedPreferences(string, 0);
        if (sharedPreferences5.getInt(Preferences.KEY_WORK_TIME_UNLIMITED, 0) != 1) {
            this.work_time = 0;
            int i10 = sharedPreferences5.getInt(Preferences.KEY_WORK_TIME_HOURS, 0) * 60;
            this.work_time = i10;
            this.work_time = i10 + sharedPreferences5.getInt(Preferences.KEY_WORK_TIME_MINUTES, 0);
        } else {
            this.work_time = 65535;
        }
        String string2 = sharedPreferences5.getString(Preferences.KEY_INFO_HEATER_SV, Control.globalVersionHeater);
        String string3 = sharedPreferences5.getString(Preferences.KEY_HEATER_INFO_HEATER_TYPE, "liquid");
        Log.i(TAG, "dragonflyTypeDevice: " + string3);
        if (!this.isDragonflyModem) {
            this.deviceType = devices.versionToTypeDevice(string2);
            Log.i(TAG, "terminalOnCreate, type: " + this.deviceType + " version_heater: " + Control.globalVersionHeater);
        } else {
            if (string3.equals("liquid")) {
                this.deviceType = 1;
            } else {
                this.deviceType = 0;
            }
            Log.i(TAG, "terminalOnCreate, type: " + this.deviceType + " dragonflyTypeDevice: " + string3);
        }
        int i11 = this.deviceType;
        if (i11 == 0) {
            Control.isPreheater = false;
            Control.isBinar10 = false;
            Control.isCurrentTime = false;
            Control.isSliderTime = false;
            if (!this.isDragonflyModem) {
                if (sharedPreferences5.getInt(Preferences.KEY_WORK_BY_HEATER, 0) == 1) {
                    i2 = 1;
                } else if (sharedPreferences5.getInt(Preferences.KEY_WORK_BY_PANEL, 0) != 1) {
                    if (sharedPreferences5.getInt(Preferences.KEY_WORK_BY_OUTSIDE, 0) == 1) {
                        i2 = 3;
                    } else {
                        i2 = (sharedPreferences5.getInt(Preferences.KEY_WORK_BY_POWER, 0) != 1 && sharedPreferences5.getInt(Preferences.KEY_WORK_BY_DRAGONFLY_SELECTED_SENSOR, 0) == 1) ? i6 : 4;
                    }
                }
                Log.i(TAG, "air_mode saved: " + i2);
                Control.workBy = i2 - 1;
            }
            if (!this.isDragonflyModem) {
                valueSetpointPower = sharedPreferences5.getInt(Preferences.KEY_AIR_POWER, i6);
                valueSetpointAir = sharedPreferences5.getInt(Preferences.KEY_AIR_SETPOINT, 21);
                valueSetpointVentilation = sharedPreferences5.getInt(Preferences.KEY_AIR_VENT, i6);
            }
            Log.i(TAG, "terminalOnCreate, air_mode: " + this.air_mode);
            if (this.slider != null) {
                if (Control.stage == 5) {
                    Control.tempDefined = valueSetpointVentilation;
                    this.slider.setPosition(Control.tempDefined);
                    Log.i(TAG, "terminalOnCreate, setpoint_ventilation: " + Control.tempDefined);
                } else if (Control.workBy == 3) {
                    Control.tempDefined = valueSetpointPower;
                    this.slider.setPosition(Control.tempDefined);
                    Log.i(TAG, "terminalOnCreate, setpoint_power: " + Control.tempDefined);
                } else if (Control.workBy == 4) {
                    Control.tempDefined = valueSetpointAir;
                    this.slider.setPosition(Control.tempDefined);
                    Log.i(TAG, "terminalOnCreate, setpoint_air: " + Control.tempDefined);
                } else {
                    Control.tempDefined = valueSetpointAir;
                    this.slider.setPosition(Control.tempDefined);
                    Log.i(TAG, "terminalOnCreate, setpoint_air: " + Control.tempDefined);
                }
            }
        } else if (i11 != 1 && i11 != 2 && i11 != 3 && i11 == i) {
            Control.isPreheater = true;
            Control.isBinar10 = true;
        } else {
            Control.isPreheater = true;
            Control.isBinar10 = false;
        }
        if (!this.isDragonflyModem) {
            this.control.setViewPreheater(Control.isPreheater);
        }
        if (Control.isPreheater && !Control.isSliderTime) {
            Control.isSliderTime = true;
            if (!Control.isCurrentTime) {
                this.slider.setPositionTime(this.work_time, "Terminal4");
            }
        } else {
            Control.isSliderTime = Control.isPreheater;
        }
        Control.workTime = this.work_time;
        Log.i(TAG, "tester5, work_time:" + this.work_time);
    }

    private void setHandler() {
        Timer timer = this.mTimer;
        if (timer != null) {
            timer.cancel();
        }
        Timer timer2 = new Timer();
        this.mTimer = timer2;
        timer2.schedule(new AnonymousClass1(), 100L, 100L);
    }

    /* JADX INFO: renamed from: com.ddinform.advers.bluetooth.Terminal$1, reason: invalid class name */
    class AnonymousClass1 extends TimerTask {
        static /* synthetic */ void lambda$run$2() {
        }

        static /* synthetic */ void lambda$run$4() {
        }

        static /* synthetic */ void lambda$run$6() {
        }

        AnonymousClass1() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r13v2, types: [boolean] */
        /* JADX WARN: Type inference failed for: r18v0 */
        /* JADX WARN: Type inference failed for: r18v1 */
        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            boolean z;
            long j;
            if (!Terminal.this.isDragonflyModem ? Terminal.this.ecoServer != null : Terminal.this.dragonflyServer != null) {
                if (Terminal.this.idHeater != null && Terminal.this.idHeater.length() >= 8) {
                    if (Terminal.this.isDragonflyModem) {
                        if (Terminal.this.dragonflyServer.idHeater != null && Terminal.this.dragonflyServer.idHeater.length() == 0) {
                            Log.i(Terminal.TAG, "tester1, server create");
                            if (Terminal.this.dragonflyServer != null) {
                                Terminal.this.dragonflyServer.close();
                            }
                            Terminal.this.dragonflyServer = null;
                            Terminal.this.dragonflyServer = new DragonflyServer(Terminal.this.activity, Terminal.this.devices, Terminal.this.idHeater);
                            if (Terminal.this.webSocketManager != null) {
                                Terminal.this.dragonflyServer.setWebSocketManager(Terminal.this.webSocketManager);
                                Log.i(Terminal.TAG, "WebSocketManager передан в DragonflyServer из Terminal");
                            }
                        }
                    } else if (Terminal.this.ecoServer.idHeater != null && Terminal.this.ecoServer.idHeater.length() == 0) {
                        Log.i(Terminal.TAG, "tester1, server create");
                        if (Terminal.this.ecoServer != null) {
                            Terminal.this.ecoServer.close();
                        }
                        Terminal.this.ecoServer = null;
                        Terminal.this.ecoServer = new EcoServer(Terminal.this.activity, Terminal.this.devices, Terminal.this.idHeater);
                    }
                }
            }
            boolean z2 = true;
            if (Terminal.this.devices != null && (!Terminal.this.isDragonflyModem ? Terminal.this.ecoServer != null : Terminal.this.dragonflyServer != null)) {
                if (MainActivity.isAction) {
                    if (Terminal.this.serverCounterParameters > 0) {
                        Terminal.this.serverCounterParameters--;
                    } else {
                        Terminal.this.serverCounterParameters = 50;
                        SharedPreferences sharedPreferences = Terminal.this.activity.getSharedPreferences("user", 0);
                        boolean z3 = sharedPreferences.getBoolean(Preferences.KEY_MODEM_DRAGONFLY, false);
                        boolean z4 = sharedPreferences.getBoolean(Preferences.KEY_MODEM_ECO_DEVICE, false);
                        sharedPreferences.getBoolean(Preferences.KEY_BLE_DEVICE, false);
                        if (Terminal.this.devices.listDrawer.size() > 0) {
                            if (Terminal.this.serverPositionParameters < Terminal.this.devices.listDrawer.size()) {
                                String str = Terminal.this.devices.listDrawer.get(Terminal.this.serverPositionParameters).heaterId;
                                Log.i(Terminal.TAG, "server_class.getParameters[" + Terminal.this.serverPositionParameters + "], id:" + str);
                                Control.isSettingsSuccessOpen = false;
                                Control.isTimersSuccessOpen = false;
                                Control.isProfileSuccessOpen = false;
                                if (Terminal.this.devices != null && Terminal.this.devices.listDrawerPosition >= 0 && Terminal.this.devices.listDrawerPosition < Terminal.this.devices.listDrawer.size() && Control.isGetHeaterDragonFlyInfo) {
                                    if (z3) {
                                        new HelperHttp(Terminal.this.activity, Intents.DRAGONFLY_BROADCAST_ACTION, Intents.INTENT_HEAD_SESSION_ENDPOINT, Intents.INTENT_HEAD_SESSION_ENDPOINT, null).headSessionWithFkRequest(URL.HEAD_SESSION);
                                        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.ddinform.advers.bluetooth.Terminal$1$$ExternalSyntheticLambda0
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                this.f$0.m667lambda$run$1$comddinformadversbluetoothTerminal$1();
                                            }
                                        }, 50L);
                                    }
                                    Control.isGetHeaterDragonFlyInfo = false;
                                }
                                if (!Control.globalIsOnlineBle && z4) {
                                    if (Terminal.this.ecoServer != null) {
                                        Terminal.this.ecoServer.dataGetStateId(str);
                                    }
                                    if (str != null && !str.isEmpty() && Control.firstLoadSettings) {
                                        if (Terminal.this.ecoServer != null) {
                                            Terminal.this.ecoServer.loadSettings();
                                        }
                                        Log.i(Terminal.TAG, "GET SETTINGS ON START SERVER");
                                    }
                                }
                                Terminal.this.serverPositionParameters++;
                            } else {
                                Terminal.this.serverCounterParameters = 50;
                                Terminal.this.serverPositionParameters = 0;
                            }
                        }
                    }
                } else if (AnalyticsActivity.isAction || AnalyticsFragment.isAction) {
                    if (Terminal.this.serverCounterParameters > 0) {
                        Terminal.this.serverCounterParameters--;
                    } else {
                        Terminal.this.serverCounterParameters = 50;
                        if (Terminal.this.isDragonflyModem) {
                            Terminal.this.dragonflyServer.dataGetGraphs();
                        } else if (Terminal.this.isECO) {
                            Terminal.this.ecoServer.dataGetGraphs();
                        }
                    }
                } else if (StoryActivity.isAction || StoryFragment.isAction) {
                    if (Terminal.this.serverCounterParameters > 0) {
                        Terminal.this.serverCounterParameters--;
                    } else {
                        Terminal.this.serverCounterParameters = 50;
                        if (Terminal.this.isDragonflyModem) {
                            Terminal.this.dragonflyServer.dataGetHistory();
                        } else if (Terminal.this.isECO) {
                            Terminal.this.ecoServer.dataGetHistory();
                        }
                    }
                } else if (DiagnosticActivity.isAction || DiagnosticFragment.isAction) {
                    if (Terminal.this.serverCounterParameters > 0) {
                        Terminal.this.serverCounterParameters--;
                    } else {
                        Terminal.this.serverCounterParameters = 50;
                        if (Terminal.this.isDragonflyModem) {
                            Terminal.this.dragonflyServer.dataGetHistory();
                        } else if (Terminal.this.isECO) {
                            Terminal.this.ecoServer.dataGetHistory();
                        }
                    }
                }
            }
            if (Terminal.this.counterSetTimersDevice > 0) {
                Terminal.access$210(Terminal.this);
                if (Terminal.this.counterSetTimersDevice == 0 && ExecutionManager.canExecute()) {
                    Terminal.this.setTimersDevice();
                }
            }
            if (Terminal.this.counterSetSetupDevice > 0) {
                Terminal.access$310(Terminal.this);
                if (Terminal.this.counterSetSetupDevice == 0 && ExecutionManager.canExecute()) {
                    Terminal.this.setSetupDevice();
                }
            }
            if (Terminal.this.handlerCounter > 0) {
                Terminal.this.handlerCounter--;
                return;
            }
            Terminal.this.handlerCounter = 10;
            if (Terminal.connected != Connected.True) {
                if (Terminal.this.handlerCount > 0) {
                    Terminal.this.handlerCount--;
                }
                if (Terminal.this.handlerCount == 0) {
                    Terminal.this.mBleAccept = 0;
                    Terminal.this.counterTrans = 10;
                    Terminal.this.modeConnect = 0;
                    Terminal.this.handlerCount = 10;
                    if (Control.isPu28Protocol1) {
                        if (!SetupBinarActivity.isAction && !SetupBinar10Activity.isAction && !SetupSpherosActivity.isAction && !SetupAirActivity.isAction && !Setup14TCMiniActivity.isAction && !TimersActivity.isAction) {
                            Terminal.this.finishCount = 1800;
                            if (Terminal.this.searchCount > 0) {
                                Terminal.this.searchCount--;
                                Log.i(Terminal.TAG, "try to connect...");
                                Terminal.this.connect();
                                return;
                            }
                            Terminal.this.searchCount = 5;
                            Terminal.this.activity.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.bluetooth.Terminal$1$$ExternalSyntheticLambda1
                                @Override // java.lang.Runnable
                                public final void run() {
                                    Terminal.AnonymousClass1.lambda$run$2();
                                }
                            });
                            Log.i(Terminal.TAG, "start scan");
                            return;
                        }
                        if (Terminal.this.finishCount > 0) {
                            Terminal.this.finishCount--;
                            return;
                        } else {
                            Terminal.this.activity.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.bluetooth.Terminal$1$$ExternalSyntheticLambda2
                                @Override // java.lang.Runnable
                                public final void run() {
                                    this.f$0.m668lambda$run$3$comddinformadversbluetoothTerminal$1();
                                }
                            });
                            Log.e(Terminal.TAG, "Finished main activity...");
                            return;
                        }
                    }
                    if (MainActivity.isAction || SetupBinarActivity.isAction || SetupBinar10Activity.isAction || SetupSpherosActivity.isAction || StoryActivity.isAction || DiagnosticActivity.isAction || AnalyticsActivity.isAction || SetupAirActivity.isAction || Setup14TCMiniActivity.isAction || TimersActivity.isAction || CheckUpdateActivity.isAction || InstallationHeaterActivity.isAction || DebugActivity.isAction || SetupBinarFragment.isAction || SetupBinar10Fragment.isAction || SetupSpherosFragment.isAction || StoryFragment.isAction || AnalyticsFragment.isAction || SetupAirFragment.isAction || Setup14TCMiniFragment.isAction || TimersTabletFragment.isAction || CheckUpdateFragment.isAction || DebugFragment.isAction) {
                        Terminal.this.finishCount = 1800;
                        if (Terminal.this.searchCount > 0) {
                            Terminal.this.searchCount--;
                            Log.i(Terminal.TAG, "try to connect...");
                            Terminal.this.connect();
                            return;
                        }
                        Terminal.this.searchCount = 5;
                        Terminal.this.activity.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.bluetooth.Terminal$1$$ExternalSyntheticLambda3
                            @Override // java.lang.Runnable
                            public final void run() {
                                Terminal.AnonymousClass1.lambda$run$4();
                            }
                        });
                        Log.i(Terminal.TAG, "start scan");
                        return;
                    }
                    if (Terminal.this.finishCount > 0) {
                        Terminal.this.finishCount--;
                        return;
                    } else {
                        Terminal.this.activity.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.bluetooth.Terminal$1$$ExternalSyntheticLambda4
                            @Override // java.lang.Runnable
                            public final void run() {
                                this.f$0.m669lambda$run$5$comddinformadversbluetoothTerminal$1();
                            }
                        });
                        Log.e(Terminal.TAG, "Finished main activity...");
                        return;
                    }
                }
                return;
            }
            if (Terminal.this.handlerCount > 0) {
                Terminal.this.handlerCount = 10;
                Terminal.this.searchCount = 2;
            }
            if (Terminal.this.deviceProtocol == 2) {
                boolean[] zArr = {false, false, false};
                int[] iArr = {0, 0, 0};
                int[] iArr2 = {0, 0, 0};
                long j2 = 0;
                long[] jArr = {0, 0, 0};
                int i = 0;
                int i2 = 0;
                boolean z5 = false;
                boolean z6 = false;
                while (true) {
                    if (i >= 100) {
                        z = z2;
                        break;
                    }
                    if (Terminal.this.setupArray[i].number > 0) {
                        z = z2;
                        if (Terminal.this.valueWriteFlash[Terminal.this.setupArray[i].number] == Terminal.this.setupArray[i].value) {
                            Log.i(Terminal.TAG, "setSetup is ok: " + Terminal.this.setupArray[i].number);
                            Terminal.this.setupArray[i].number = 0;
                            Terminal.this.setupArray[i].value = 0L;
                            Terminal.this.setupArray[i].counter = 0;
                            z6 = z ? 1 : 0;
                        } else {
                            Log.i(Terminal.TAG, "setupArray[i].number: " + Terminal.this.setupArray[i].number);
                            zArr[i2] = z;
                            iArr[i2] = z ? 1 : 0;
                            iArr2[i2] = Terminal.this.setupArray[i].number;
                            jArr[i2] = Terminal.this.setupArray[i].value;
                            Terminal.this.setupArray[i].counter++;
                            if (Terminal.this.setupArray[i].counter > 10) {
                                Log.i(Terminal.TAG, "setSetup is clear: " + Terminal.this.setupArray[i].number);
                                Terminal.this.setupArray[i].number = 0;
                                Terminal.this.setupArray[i].value = 0L;
                                Terminal.this.setupArray[i].counter = 0;
                            }
                            i2++;
                            z5 = z ? 1 : 0;
                            if (i2 >= 3) {
                                break;
                            }
                        }
                    } else {
                        z = z2;
                    }
                    i++;
                    z2 = z;
                    z5 = z5;
                    z6 = z6;
                }
                if (z5) {
                    NewProtocol newProtocol = new NewProtocol(zArr, iArr, iArr2, jArr);
                    newProtocol.valToPacket();
                    if (Terminal.service != null) {
                        try {
                            Terminal.service.write(newProtocol.packet);
                        } catch (IOException unused) {
                        }
                        Log.i(Terminal.TAG, "setSetup: " + iArr2[0] + "=" + jArr[0] + ", " + iArr2[z] + "=" + jArr[z] + ", " + iArr2[2] + "=" + jArr[2]);
                    }
                    Terminal.this.valueWriteFlash[iArr2[0]] = -1;
                    Terminal.this.valueWriteFlash[iArr2[z]] = -1;
                    Terminal.this.valueWriteFlash[iArr2[2]] = -1;
                } else if (z6) {
                    Log.i(Terminal.TAG, "isWriteSetup: true");
                    Terminal.this.isWriteSetup = z;
                }
                if (Terminal.this.isWriteSetup) {
                    Log.i(Terminal.TAG, "Slider.isPush: " + Slider.isPush);
                    if (!Slider.isPush && MainActivity.isAction) {
                        Terminal.this.setCommandWriteSetup();
                        Terminal.this.counterWriteSetup++;
                        if (Terminal.this.counterWriteSetup > 15) {
                            Terminal.this.isWriteSetup = false;
                            Terminal.this.activity.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.bluetooth.Terminal$1$$ExternalSyntheticLambda5
                                @Override // java.lang.Runnable
                                public final void run() {
                                    Terminal.AnonymousClass1.lambda$run$6();
                                }
                            });
                        }
                        Terminal.this.control.viewTemperatureFix();
                    }
                }
                zArr[0] = false;
                zArr[1] = false;
                zArr[2] = false;
                iArr[0] = 0;
                iArr[1] = 0;
                iArr[2] = 0;
                iArr2[0] = 0;
                iArr2[1] = 0;
                iArr2[2] = 0;
                jArr[0] = 0;
                jArr[1] = 0;
                jArr[2] = 0;
                boolean z7 = false;
                int i3 = 0;
                int i4 = 0;
                while (true) {
                    j = j2;
                    if (i3 >= 100) {
                        break;
                    }
                    if (Terminal.this.paramArray[i3].number > 0) {
                        if (Terminal.this.isReadRam[Terminal.this.paramArray[i3].number]) {
                            Log.i(Terminal.TAG, "paramArray is ok: " + Terminal.this.paramArray[i3].number);
                            Terminal.this.paramArray[i3].number = 0;
                        } else {
                            Log.i(Terminal.TAG, "paramArray[i].number: " + Terminal.this.paramArray[i3].number);
                            zArr[i4] = false;
                            iArr[i4] = 2;
                            iArr2[i4] = Terminal.this.paramArray[i3].number;
                            jArr[i4] = j;
                            i4++;
                            z7 = true;
                            if (i4 >= 3) {
                                break;
                            }
                        }
                    }
                    i3++;
                    j2 = j;
                }
                if (z7) {
                    NewProtocol newProtocol2 = new NewProtocol(zArr, iArr, iArr2, jArr);
                    newProtocol2.valToPacket();
                    if (Terminal.service != null) {
                        try {
                            Terminal.service.write(newProtocol2.packet);
                        } catch (IOException unused2) {
                        }
                        Log.i(Terminal.TAG, "paramArray: " + iArr2[0] + "=" + jArr[0] + ", " + iArr2[1] + "=" + jArr[1] + ", " + iArr2[2] + "=" + jArr[2]);
                    }
                }
                zArr[0] = false;
                zArr[1] = false;
                zArr[2] = false;
                iArr[0] = 0;
                iArr[1] = 0;
                iArr[2] = 0;
                iArr2[0] = 0;
                iArr2[1] = 0;
                iArr2[2] = 0;
                jArr[0] = j;
                jArr[1] = j;
                jArr[2] = j;
                int i5 = 0;
                boolean z8 = false;
                for (int i6 = 0; i6 < 255; i6++) {
                    if (Terminal.this.isReadCommand[i6]) {
                        Log.i(Terminal.TAG, "send command: " + i6);
                        zArr[i5] = true;
                        iArr[i5] = 4;
                        iArr2[i5] = i6;
                        jArr[i5] = j;
                        i5++;
                        z8 = true;
                        if (i5 >= 3) {
                            break;
                        }
                    }
                }
                if (z8) {
                    NewProtocol newProtocol3 = new NewProtocol(zArr, iArr, iArr2, jArr);
                    newProtocol3.valToPacket();
                    if (Terminal.service != null) {
                        try {
                            Terminal.service.write(newProtocol3.packet);
                        } catch (IOException unused3) {
                        }
                        Log.i(Terminal.TAG, "send command: " + iArr2[0] + "=" + jArr[0] + ", " + iArr2[1] + "=" + jArr[1] + ", " + iArr2[2] + "=" + jArr[2]);
                    }
                }
            }
        }

        /* JADX INFO: renamed from: lambda$run$1$com-ddinform-advers-bluetooth-Terminal$1, reason: not valid java name */
        /* synthetic */ void m667lambda$run$1$comddinformadversbluetoothTerminal$1() {
            new HelperHttp(Terminal.this.activity, "", Intents.INTENT_HEATER_INFO_DRAGONFLY, Intents.INTENT_HEATER_INFO_DRAGONFLY, null).getHeaterInfo(URL.HEATER_INFO, Terminal.TAG);
            Log.i(Terminal.TAG, "setHandler getHeaterInfo...");
            new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.ddinform.advers.bluetooth.Terminal$1$$ExternalSyntheticLambda6
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m666lambda$run$0$comddinformadversbluetoothTerminal$1();
                }
            }, 1500L);
        }

        /* JADX INFO: renamed from: lambda$run$0$com-ddinform-advers-bluetooth-Terminal$1, reason: not valid java name */
        /* synthetic */ void m666lambda$run$0$comddinformadversbluetoothTerminal$1() {
            if (Terminal.this.dragonflyServer != null) {
                Log.i(Terminal.TAG, "Запрос настроек DragonFly после getHeaterInfo");
                Terminal.this.dragonflyServer.getSettings("Terminal-setHandler-after-heater-info");
            } else {
                Log.e(Terminal.TAG, "dragonflyServer = null, не могу запросить настройки");
            }
        }

        /* JADX INFO: renamed from: lambda$run$3$com-ddinform-advers-bluetooth-Terminal$1, reason: not valid java name */
        /* synthetic */ void m668lambda$run$3$comddinformadversbluetoothTerminal$1() {
            Terminal.this.activity.finish();
        }

        /* JADX INFO: renamed from: lambda$run$5$com-ddinform-advers-bluetooth-Terminal$1, reason: not valid java name */
        /* synthetic */ void m669lambda$run$5$comddinformadversbluetoothTerminal$1() {
            Terminal.this.activity.finish();
        }
    }

    public boolean isWriteSetupNow() {
        if (this.isWriteSetup) {
            return true;
        }
        for (int i = 0; i < 100; i++) {
            if (this.setupArray[i].number > 0) {
                return true;
            }
        }
        return false;
    }

    public void setSetupDevice() {
        Log.i(TAG, "tester1 setSetupDevice, server:" + this.dragonflyServer);
        boolean z = this.isDragonflyModem;
        if (z) {
            if (this.dragonflyServer == null) {
                return;
            }
        } else if (this.ecoServer == null) {
            return;
        }
        if (z) {
            this.dragonflyServer.dataSetSettings();
        } else if (this.isECO) {
            this.ecoServer.dataSetSettings();
        }
        Log.i(TAG, "tester1 setSetupDevice ok");
    }

    public void setTimersDevice() {
        boolean z = this.isDragonflyModem;
        if (z) {
            if (this.dragonflyServer == null) {
                return;
            }
        } else if (this.ecoServer == null) {
            return;
        }
        if (z) {
            this.dragonflyServer.dataSetTimers();
        } else if (this.isECO) {
            this.ecoServer.dataSetTimers();
        }
        Log.i(TAG, "tester1 setTimersDevice");
    }

    public void close() {
        DragonflyServer dragonflyServer = this.dragonflyServer;
        if (dragonflyServer != null) {
            dragonflyServer.close();
        }
        EcoServer ecoServer = this.ecoServer;
        if (ecoServer != null) {
            ecoServer.close();
        }
        Timer timer = this.mTimer;
        if (timer != null) {
            timer.cancel();
        }
        Devices devices = this.devices;
        if (devices != null && devices.webSocketManager != null) {
            this.devices.webSocketManager.cleanup();
            Log.i(TAG, "WebSocketManager таймер остановлен в Terminal.close()");
        }
        this.activity.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.bluetooth.Terminal$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m663lambda$close$0$comddinformadversbluetoothTerminal();
            }
        });
        BroadcastReceiver broadcastReceiver = this.br;
        if (broadcastReceiver != null) {
            try {
                this.activity.unregisterReceiver(broadcastReceiver);
            } catch (IllegalArgumentException e) {
                Log.w(TAG, "BroadcastReceiver already unregistered: " + e.getMessage());
            }
        }
        SharedPreferences.Editor editorEdit = this.activity.getSharedPreferences(this.activity.getSharedPreferences(APP_PREFERENCES, 0).getString(Preferences.KEY_SELECTED_DEVICE, Control.globalSelectedIdDevice), 0).edit();
        editorEdit.putString(Preferences.KEY_PHONE_MODEM_INIT, this.phoneModem);
        editorEdit.putString(Preferences.KEY_PHONE_INIT, this.phones[0]);
        editorEdit.putString(Preferences.KEY_PHONE_1_INIT, this.phones[1]);
        editorEdit.putString(Preferences.KEY_PHONE_2_INIT, this.phones[2]);
        editorEdit.putString(Preferences.KEY_PHONE_3_INIT, this.phones[3]);
        editorEdit.putString(Preferences.KEY_PHONE_4_INIT, this.phones[4]);
        editorEdit.putString(Preferences.KEY_PHONE_5_INIT, this.phones[5]);
        editorEdit.putString(Preferences.KEY_PHONE_BALANCE_INIT, this.phones[6]);
        editorEdit.apply();
    }

    /* JADX INFO: renamed from: lambda$close$0$com-ddinform-advers-bluetooth-Terminal, reason: not valid java name */
    /* synthetic */ void m663lambda$close$0$comddinformadversbluetoothTerminal() {
        disconnect();
        this.activity.stopService(new Intent(this.activity, (Class<?>) SerialService.class));
    }

    public void on_start() {
        SerialService serialService = service;
        if (serialService != null) {
            serialService.attach(this);
        } else {
            Activity activity = this.activity;
            if (activity != null) {
                try {
                    activity.startService(new Intent(this.activity, (Class<?>) SerialService.class));
                } catch (Exception e) {
                    Log.w(TAG, "startService failed in on_start: " + e.getMessage());
                }
            }
        }
        setHandler();
    }

    public void on_resume() {
        if (this.initialStart && service != null) {
            this.initialStart = false;
            Log.i(TAG, "run connect");
            Activity activity = this.activity;
            if (activity != null) {
                activity.runOnUiThread(new Terminal$$ExternalSyntheticLambda7(this));
            }
        }
        setHandler();
    }

    public void on_pause() {
        Timer timer = this.mTimer;
        if (timer != null) {
            timer.cancel();
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        SerialService service2 = ((SerialService.SerialBinder) iBinder).getService();
        service = service2;
        service2.attach(this);
        if (this.initialStart) {
            this.initialStart = false;
            this.activity.runOnUiThread(new Terminal$$ExternalSyntheticLambda7(this));
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        service = null;
    }

    public void connect() {
        String str = this.deviceAddress;
        if (str == null || str.isEmpty()) {
            Log.w(TAG, "connect: deviceAddress is null or empty");
            return;
        }
        try {
            BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
            if (defaultAdapter == null) {
                Log.w(TAG, "connect: BluetoothAdapter is null");
                return;
            }
            BluetoothDevice remoteDevice = defaultAdapter.getRemoteDevice(this.deviceAddress);
            connected = Connected.Pending;
            Log.i(TAG, "connect to device: " + remoteDevice);
            service.connect(new SerialSocket(this.activity.getApplicationContext(), remoteDevice));
        } catch (Exception e) {
            onSerialConnectError(e);
        }
    }

    public static void disconnect() {
        Log.i(TAG, "device disconnected...");
        connected = Connected.False;
        SerialService serialService = service;
        if (serialService != null) {
            serialService.disconnect();
        }
    }

    private void receive(byte[] bArr) {
        if (bArr == null || bArr.length == 0) {
            Log.w(TAG, "receive: data is null or empty");
            return;
        }
        int[] iArr = new int[bArr.length];
        for (int i = 0; i < bArr.length; i++) {
            byte b = bArr[i];
            iArr[i] = b;
            if (b < 0) {
                iArr[i] = b + UByte.MIN_VALUE;
            }
        }
        Log.i(TAG, "receive DATA");
        readData(iArr);
        Devices devices = this.devices;
        if (devices == null || devices.listDrawer == null || this.devices.listDrawerPosition < 0 || this.devices.listDrawerPosition >= this.devices.listDrawer.size()) {
            return;
        }
        this.reconnectCounter = 0;
        if (this.devices.listDrawerPosition >= 0 && this.devices.listDrawerPosition < this.devices.listDrawer.size() && this.devices.listDrawer.get(this.devices.listDrawerPosition).isOnlineWeb) {
            this.devices.changeOnlineDeviceList(true, true);
        } else {
            this.devices.changeOnlineDeviceList(true, false);
        }
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0315  */
    /* JADX WARN: Code duplicated, block: B:38:0x031e  */
    /* JADX WARN: Code duplicated, block: B:43:0x0346  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v27 */
    /* JADX WARN: Type inference failed for: r4v28 */
    /* JADX WARN: Type inference failed for: r4v29 */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v30 */
    /* JADX WARN: Type inference failed for: r4v31 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    @Override // com.ddinform.advers.utils.common.SerialListener
    public void onSerialConnect() {
        byte[] bArr;
        boolean z;
        Devices devices;
        connected = Connected.True;
        ?? r6 = TAG;
        Log.i(TAG, "onSerialConnect 1");
        try {
            if (this.deviceProtocol == 2) {
                Log.i(TAG, "onSerialConnect 2");
                bArr = TAG;
                z = true;
                r6 = r6;
            } else {
                Log.i(TAG, "onSerialConnect 3");
                boolean z2 = this.activity.getSharedPreferences("user", 0).getBoolean(Preferences.KEY_USER_SAVED_PU_28, false);
                Log.i(TAG, "onSerialConnect isSavedPu28: " + z2);
                bArr = new byte[20];
                bArr[0] = 5;
                try {
                    if (z2) {
                        try {
                            SharedPreferences sharedPreferences = this.activity.getSharedPreferences("PU28", 0);
                            byte b = Byte.parseByte(sharedPreferences.getString(Preferences.KEY_DEVICES_PU_28_ID_1, "1"));
                            byte b2 = Byte.parseByte(sharedPreferences.getString(Preferences.KEY_DEVICES_PU_28_ID_2, "2"));
                            byte b3 = Byte.parseByte(sharedPreferences.getString(Preferences.KEY_DEVICES_PU_28_ID_3, "3"));
                            byte b4 = Byte.parseByte(sharedPreferences.getString(Preferences.KEY_DEVICES_PU_28_ID_4, "4"));
                            byte b5 = Byte.parseByte(sharedPreferences.getString(Preferences.KEY_DEVICES_PU_28_ID_5, "5"));
                            byte b6 = Byte.parseByte(sharedPreferences.getString(Preferences.KEY_DEVICES_PU_28_ID_6, "6"));
                            byte b7 = Byte.parseByte(sharedPreferences.getString(Preferences.KEY_DEVICES_PU_28_ID_7, "7"));
                            z = true;
                            try {
                                byte b8 = Byte.parseByte(sharedPreferences.getString(Preferences.KEY_DEVICES_PU_28_ID_8, "8"));
                                try {
                                    byte b9 = Byte.parseByte(sharedPreferences.getString(Preferences.KEY_DEVICES_PU_28_KEY_1, "9"));
                                    try {
                                        byte b10 = Byte.parseByte(sharedPreferences.getString(Preferences.KEY_DEVICES_PU_28_KEY_2, "10"));
                                        byte b11 = Byte.parseByte(sharedPreferences.getString(Preferences.KEY_DEVICES_PU_28_KEY_3, "11"));
                                        byte b12 = Byte.parseByte(sharedPreferences.getString(Preferences.KEY_DEVICES_PU_28_KEY_4, "12"));
                                        byte b13 = Byte.parseByte(sharedPreferences.getString(Preferences.KEY_DEVICES_PU_28_KEY_5, "13"));
                                        byte b14 = Byte.parseByte(sharedPreferences.getString(Preferences.KEY_DEVICES_PU_28_KEY_6, "14"));
                                        byte b15 = Byte.parseByte(sharedPreferences.getString(Preferences.KEY_DEVICES_PU_28_KEY_7, "15"));
                                        byte b16 = Byte.parseByte(sharedPreferences.getString(Preferences.KEY_DEVICES_PU_28_KEY_8, "16"));
                                        int[] iArr = this.device_ID;
                                        int i = iArr[8];
                                        int i2 = iArr[9];
                                        int i3 = iArr[10];
                                        int i4 = iArr[11];
                                        int i5 = iArr[12];
                                        int i6 = iArr[13];
                                        int i7 = iArr[14];
                                        int i8 = iArr[15];
                                        Log.d("onSerialConnect PU28_AUTO_CONNECT", ((int) b) + "," + ((int) b2) + "," + ((int) b3) + "," + ((int) b4) + "," + ((int) b5) + "," + ((int) b6) + "," + ((int) b7) + "," + ((int) b8) + "," + ((int) b9) + "," + ((int) b10) + "," + ((int) b11) + "," + ((int) b12) + "," + ((int) b13) + "," + ((int) b14) + "," + ((int) b15) + "," + ((int) b16));
                                        bArr[1] = b;
                                        bArr[2] = b2;
                                        bArr[3] = b3;
                                        bArr[4] = b4;
                                        bArr[5] = b5;
                                        bArr[6] = b6;
                                        bArr[7] = b7;
                                        bArr[8] = b8;
                                        bArr[9] = b9;
                                        bArr[10] = b10;
                                        bArr[11] = b11;
                                        bArr[12] = b12;
                                        bArr[13] = b13;
                                        bArr[14] = b14;
                                        bArr[15] = b15;
                                        bArr[16] = b16;
                                        HexLogger.logHex(bArr);
                                        service.write(bArr);
                                        StringBuilder sb = new StringBuilder("onSerialConnect SENT CONNECT AUTO DATA onSerialConnect: ");
                                        sb.append(Arrays.toString(bArr));
                                        String string = sb.toString();
                                        String str = TAG;
                                        Log.i(str, string);
                                        bArr = str;
                                        r6 = b10;
                                    } catch (Exception e) {
                                        e = e;
                                        bArr = TAG;
                                        onSerialIoError(e);
                                    }
                                } catch (Exception e2) {
                                    e = e2;
                                    bArr = TAG;
                                    onSerialIoError(e);
                                    devices = this.devices;
                                    if (devices != null) {
                                        devices.setTextNameDeviceOnline();
                                        if (this.devices.listDrawerPosition >= 0) {
                                            this.devices.changeOnlineDeviceList(z, false);
                                        } else {
                                            this.devices.changeOnlineDeviceList(z, false);
                                        }
                                    }
                                    Log.i(bArr, "onSerialConnect...");
                                }
                            } catch (Exception e3) {
                                e = e3;
                            }
                        } catch (Exception e4) {
                            e = e4;
                            bArr = r6;
                            z = true;
                            onSerialIoError(e);
                            devices = this.devices;
                            if (devices != null) {
                                devices.setTextNameDeviceOnline();
                                if (this.devices.listDrawerPosition >= 0) {
                                    this.devices.changeOnlineDeviceList(z, false);
                                } else {
                                    this.devices.changeOnlineDeviceList(z, false);
                                }
                            }
                            Log.i(bArr, "onSerialConnect...");
                        }
                    } else {
                        String str2 = TAG;
                        z = true;
                        int[] iArr2 = this.device_ID;
                        bArr[1] = (byte) iArr2[0];
                        bArr[2] = (byte) iArr2[1];
                        bArr[3] = (byte) iArr2[2];
                        bArr[4] = (byte) iArr2[3];
                        bArr[5] = (byte) iArr2[4];
                        bArr[6] = (byte) iArr2[5];
                        bArr[7] = (byte) iArr2[6];
                        bArr[8] = (byte) iArr2[7];
                        bArr[9] = (byte) iArr2[8];
                        bArr[10] = (byte) iArr2[9];
                        bArr[11] = (byte) iArr2[10];
                        bArr[12] = (byte) iArr2[11];
                        bArr[13] = (byte) iArr2[12];
                        bArr[14] = (byte) iArr2[13];
                        bArr[15] = (byte) iArr2[14];
                        bArr[16] = (byte) iArr2[15];
                        HexLogger.logHex(bArr);
                        Log.i(str2, "onSerialConnect SENT CONNECT DATA onSerialConnect: " + Arrays.toString(bArr));
                        service.write(bArr);
                        SharedPreferences.Editor editorEdit = this.activity.getSharedPreferences("PU28", 0).edit();
                        editorEdit.putString(Preferences.KEY_DEVICES_PU_28_ID_1, String.valueOf(bArr[1]));
                        editorEdit.putString(Preferences.KEY_DEVICES_PU_28_ID_2, String.valueOf(bArr[2]));
                        editorEdit.putString(Preferences.KEY_DEVICES_PU_28_ID_3, String.valueOf(bArr[3]));
                        editorEdit.putString(Preferences.KEY_DEVICES_PU_28_ID_4, String.valueOf(bArr[4]));
                        editorEdit.putString(Preferences.KEY_DEVICES_PU_28_ID_5, String.valueOf(bArr[5]));
                        editorEdit.putString(Preferences.KEY_DEVICES_PU_28_ID_6, String.valueOf(bArr[6]));
                        editorEdit.putString(Preferences.KEY_DEVICES_PU_28_ID_7, String.valueOf(bArr[7]));
                        editorEdit.putString(Preferences.KEY_DEVICES_PU_28_ID_8, String.valueOf(bArr[8]));
                        editorEdit.apply();
                        bArr = str2;
                        r6 = r6;
                    }
                } catch (Exception e5) {
                    e = e5;
                }
            }
        } catch (Exception e6) {
            e = e6;
        }
        devices = this.devices;
        if (devices != null) {
            devices.setTextNameDeviceOnline();
            if (this.devices.listDrawerPosition >= 0 || this.devices.listDrawerPosition >= this.devices.listDrawer.size() || !this.devices.listDrawer.get(this.devices.listDrawerPosition).isOnlineWeb) {
                this.devices.changeOnlineDeviceList(z, false);
            } else {
                boolean z3 = z;
                this.devices.changeOnlineDeviceList(z3, z3);
            }
        }
        Log.i(bArr, "onSerialConnect...");
    }

    @Override // com.ddinform.advers.utils.common.SerialListener
    public void onSerialConnectError(Exception exc) {
        Log.e(TAG, "onSerialConnectError, reconnectCounter: " + this.reconnectCounter + ", Exception:" + exc.toString());
        int i = this.reconnectCounter;
        if (i < 15) {
            this.reconnectCounter = i + 1;
            disconnect();
            connect();
        }
        this.mBleAccept = 0;
        this.counterTrans = 10;
        this.modeConnect = 0;
        this.activity.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.bluetooth.Terminal$$ExternalSyntheticLambda10
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m664xfd30566();
            }
        });
    }

    /* JADX INFO: renamed from: lambda$onSerialConnectError$1$com-ddinform-advers-bluetooth-Terminal, reason: not valid java name */
    /* synthetic */ void m664xfd30566() {
        if (this.devices.listDrawerPosition >= 0 && this.devices.listDrawerPosition < this.devices.listDrawer.size() && this.devices.listDrawer.get(this.devices.listDrawerPosition).isOnlineWeb) {
            this.devices.changeOnlineDeviceList(false, true);
        } else {
            this.devices.setTextNameDeviceOffline(-1);
            this.devices.changeOnlineDeviceList(false, false);
        }
    }

    @Override // com.ddinform.advers.utils.common.SerialListener
    public void onSerialRead(byte[] bArr) {
        receive(bArr);
    }

    @Override // com.ddinform.advers.utils.common.SerialListener
    public void onSerialIoError(Exception exc) {
        Log.e(TAG, "onSerialIoError, reconnectCounter: " + this.reconnectCounter);
        int i = this.reconnectCounter;
        if (i < 15) {
            this.reconnectCounter = i + 1;
            disconnect();
            connect();
        }
        this.mBleAccept = 0;
        this.counterTrans = 10;
        this.modeConnect = 0;
        this.activity.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.bluetooth.Terminal$$ExternalSyntheticLambda9
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m665lambda$onSerialIoError$2$comddinformadversbluetoothTerminal();
            }
        });
    }

    /* JADX INFO: renamed from: lambda$onSerialIoError$2$com-ddinform-advers-bluetooth-Terminal, reason: not valid java name */
    /* synthetic */ void m665lambda$onSerialIoError$2$comddinformadversbluetoothTerminal() {
        if (this.devices.listDrawerPosition >= 0 && this.devices.listDrawerPosition < this.devices.listDrawer.size() && this.devices.listDrawer.get(this.devices.listDrawerPosition).isOnlineWeb) {
            this.devices.changeOnlineDeviceList(false, true);
        } else {
            this.devices.setTextNameDeviceOffline(-1);
            this.devices.changeOnlineDeviceList(false, false);
        }
    }

    public boolean isAccept() {
        return this.mBleAccept == 1;
    }

    public void getSerialNumberHeater() {
        NewProtocol newProtocol = new NewProtocol(new boolean[]{false, false, false}, new int[]{1, 1, 1}, new int[]{59, 60, 61}, new long[]{0, 0, 0});
        newProtocol.valToPacket();
        SerialService serialService = service;
        if (serialService != null) {
            try {
                serialService.write(newProtocol.packet);
            } catch (IOException unused) {
            }
            Log.i(TAG, "getSerialNumberHeater");
        }
    }

    public void getSerialNumberAdapter() {
        NewProtocol newProtocol = new NewProtocol(new boolean[]{false, false, false}, new int[]{1, 1, 0}, new int[]{57, 58, 0}, new long[]{0, 0, 0});
        newProtocol.valToPacket();
        SerialService serialService = service;
        if (serialService != null) {
            try {
                serialService.write(newProtocol.packet);
            } catch (IOException unused) {
            }
            Log.i(TAG, "getSerialNumberAdapter");
        }
    }

    public void setKey() {
        int[] iArr = this.device_ID;
        NewProtocol newProtocol = new NewProtocol(new boolean[]{true, true, false}, new int[]{1, 1, 0}, new int[]{8, 9, 0}, new long[]{(((long) (iArr[8] & 255)) << 24) + (((long) (iArr[9] & 255)) << 16) + (((long) (iArr[10] & 255)) << 8) + ((long) (iArr[11] & 255)), (((long) (iArr[12] & 255)) << 24) + (((long) (iArr[13] & 255)) << 16) + (((long) (iArr[14] & 255)) << 8) + ((long) (iArr[15] & 255)), 0});
        newProtocol.valToPacket();
        SerialService serialService = service;
        if (serialService != null) {
            try {
                serialService.write(newProtocol.packet);
            } catch (IOException unused) {
            }
            String str = "setKey: ";
            for (int i = 8; i < 16; i++) {
                str = str + ":" + Integer.toHexString(((byte) this.device_ID[i]) & UByte.MAX_VALUE);
            }
            Log.i(TAG, str);
        }
    }

    public void getKey() {
        NewProtocol newProtocol = new NewProtocol(new boolean[]{false, false, false}, new int[]{1, 1, 0}, new int[]{3, 4, 0}, new long[]{0, 0, 0});
        newProtocol.valToPacket();
        SerialService serialService = service;
        if (serialService != null) {
            try {
                serialService.write(newProtocol.packet);
            } catch (IOException unused) {
            }
            Log.i(TAG, "getKey...");
        }
    }

    public void getVersion() {
        NewProtocol newProtocol = new NewProtocol(new boolean[]{false, false, false}, new int[]{1, 1, 1}, new int[]{41, 42, 43}, new long[]{0, 0, 0});
        newProtocol.valToPacket();
        SerialService serialService = service;
        if (serialService != null) {
            try {
                serialService.write(newProtocol.packet);
            } catch (IOException unused) {
            }
            Log.i(TAG, "getVersion...");
        }
    }

    public void getSetup(int i, int i2, int i3) {
        boolean[] zArr = {false, false, false};
        int[] iArr = {1, 1, 1};
        int[] iArr2 = {i, i2, i3};
        long[] jArr = {0, 0, 0};
        if (i == 0) {
            iArr[0] = 0;
        }
        if (i2 == 0) {
            iArr[1] = 0;
        }
        if (i3 == 0) {
            iArr[2] = 0;
        }
        NewProtocol newProtocol = new NewProtocol(zArr, iArr, iArr2, jArr);
        newProtocol.valToPacket();
        if (service != null) {
            try {
                long jCurrentTimeMillis = System.currentTimeMillis();
                while (System.currentTimeMillis() - jCurrentTimeMillis < 5 && (service.socket == null || service.socket.writePending)) {
                }
                service.write(newProtocol.packet);
            } catch (IOException unused) {
            }
            Log.i(TAG, "getSetup: " + i + ", " + i2 + ", " + i3);
        }
        boolean[] zArr2 = this.isReadFlash;
        zArr2[i] = false;
        zArr2[i2] = false;
        zArr2[i3] = false;
    }

    public void getTimers(int i, int i2, int i3) {
        boolean[] zArr = {false, false, false};
        int[] iArr = {1, 1, 1};
        int[] iArr2 = {i, i2, i3};
        long[] jArr = {0, 0, 0};
        if (i == 0) {
            iArr[0] = 0;
        }
        if (i2 == 0) {
            iArr[1] = 0;
        }
        if (i3 == 0) {
            iArr[2] = 0;
        }
        NewProtocol newProtocol = new NewProtocol(zArr, iArr, iArr2, jArr);
        newProtocol.valToPacket();
        if (service != null) {
            try {
                long jCurrentTimeMillis = System.currentTimeMillis();
                while (System.currentTimeMillis() - jCurrentTimeMillis < 5 && (service.socket == null || service.socket.writePending)) {
                }
                service.write(newProtocol.packet);
            } catch (IOException unused) {
            }
            Log.i(TAG, "getTimers: " + i + ", " + i2 + ", " + i3);
        }
        boolean[] zArr2 = this.isReadFlash;
        zArr2[i] = false;
        zArr2[i2] = false;
        zArr2[i3] = false;
    }

    public void getParameters(int i, int i2, int i3) {
        boolean[] zArr = {false, false, false};
        int[] iArr = {2, 2, 2};
        int[] iArr2 = {i, i2, i3};
        long[] jArr = {0, 0, 0};
        if (i == 0) {
            iArr[0] = 0;
        }
        if (i2 == 0) {
            iArr[1] = 0;
        }
        if (i3 == 0) {
            iArr[2] = 0;
        }
        NewProtocol newProtocol = new NewProtocol(zArr, iArr, iArr2, jArr);
        newProtocol.valToPacket();
        if (service != null) {
            try {
                long jCurrentTimeMillis = System.currentTimeMillis();
                while (System.currentTimeMillis() - jCurrentTimeMillis < 5 && (service.socket == null || service.socket.writePending)) {
                }
                service.write(newProtocol.packet);
            } catch (IOException unused) {
            }
            Log.i(TAG, "getParameters: " + i + ", " + i2 + ", " + i3);
        }
        boolean[] zArr2 = this.isReadRam;
        zArr2[i] = false;
        zArr2[i2] = false;
        zArr2[i3] = false;
    }

    public void getArrays(int i, int i2, int i3, int i4, int i5, int i6) {
        boolean[] zArr = {false, false, false};
        int[] iArr = {3, 3, 3};
        int[] iArr2 = {i, i3, i5};
        long[] jArr = {i2, i4, i6};
        if (i == 0) {
            iArr[0] = 0;
        }
        if (i3 == 0) {
            iArr[1] = 0;
        }
        if (i5 == 0) {
            iArr[2] = 0;
        }
        NewProtocol newProtocol = new NewProtocol(zArr, iArr, iArr2, jArr);
        newProtocol.valToPacket();
        if (service != null) {
            try {
                long jCurrentTimeMillis = System.currentTimeMillis();
                while (System.currentTimeMillis() - jCurrentTimeMillis < 5 && (service.socket == null || service.socket.writePending)) {
                }
                service.write(newProtocol.packet);
            } catch (IOException unused) {
            }
            Log.i(TAG, "getArrays: " + i + ", " + i3 + ", " + i5);
        }
    }

    public void getFlags(int i, int i2, int i3) {
        boolean[] zArr = {false, false, false};
        int[] iArr = {5, 5, 5};
        int[] iArr2 = {i, i2, i3};
        long[] jArr = {0, 0, 0};
        if (i == 0) {
            iArr[0] = 0;
        }
        if (i2 == 0) {
            iArr[1] = 0;
        }
        if (i3 == 0) {
            iArr[2] = 0;
        }
        NewProtocol newProtocol = new NewProtocol(zArr, iArr, iArr2, jArr);
        newProtocol.valToPacket();
        if (service != null) {
            try {
                long jCurrentTimeMillis = System.currentTimeMillis();
                while (System.currentTimeMillis() - jCurrentTimeMillis < 5 && (service.socket == null || service.socket.writePending)) {
                }
                service.write(newProtocol.packet);
            } catch (IOException unused) {
            }
            Log.i(TAG, "getFlags: " + i + ", " + i2 + ", " + i3);
        }
        boolean[] zArr2 = this.isReadRam;
        zArr2[i] = false;
        zArr2[i2] = false;
        zArr2[i3] = false;
    }

    public void setCommandStart() {
        NewProtocol newProtocol = new NewProtocol(new boolean[]{true, false, false}, new int[]{4, 0, 0}, new int[]{1, 0, 0}, new long[]{0, 0, 0});
        newProtocol.valToPacket();
        SerialService serialService = service;
        if (serialService != null) {
            try {
                serialService.write(newProtocol.packet);
            } catch (IOException unused) {
            }
            Log.i(TAG, "set command start...");
        }
        this.isReadCommand[1] = true;
    }

    public void setCommandPump() {
        NewProtocol newProtocol = new NewProtocol(new boolean[]{true, false, false}, new int[]{4, 0, 0}, new int[]{3, 0, 0}, new long[]{0, 0, 0});
        newProtocol.valToPacket();
        SerialService serialService = service;
        if (serialService != null) {
            try {
                serialService.write(newProtocol.packet);
            } catch (IOException unused) {
            }
            Log.i(TAG, "set command pump...");
        }
        this.isReadCommand[3] = true;
    }

    public void setCommandVentilation() {
        NewProtocol newProtocol = new NewProtocol(new boolean[]{true, false, false}, new int[]{4, 0, 0}, new int[]{2, 0, 0}, new long[]{0, 0, 0});
        newProtocol.valToPacket();
        SerialService serialService = service;
        if (serialService != null) {
            try {
                serialService.write(newProtocol.packet);
            } catch (IOException unused) {
            }
            Log.i(TAG, "set command ventilation...");
        }
        this.isReadCommand[2] = true;
    }

    public void setCommandStop() {
        NewProtocol newProtocol = new NewProtocol(new boolean[]{true, false, false}, new int[]{4, 0, 0}, new int[]{4, 0, 0}, new long[]{0, 0, 0});
        newProtocol.valToPacket();
        SerialService serialService = service;
        if (serialService != null) {
            try {
                serialService.write(newProtocol.packet);
            } catch (IOException unused) {
            }
            Log.i(TAG, "set command stop...");
        }
        this.isReadCommand[4] = true;
    }

    public void setCommandWriteSetup() {
        NewProtocol newProtocol = new NewProtocol(new boolean[]{true, false, false}, new int[]{4, 0, 0}, new int[]{7, 0, 0}, new long[]{0, 0, 0});
        newProtocol.valToPacket();
        SerialService serialService = service;
        if (serialService != null) {
            try {
                serialService.write(newProtocol.packet);
            } catch (IOException unused) {
            }
            Log.i(TAG, "set command write setup...");
        }
        this.isReadCommand[7] = true;
    }

    public void setCommandEraseStory() {
        NewProtocol newProtocol = new NewProtocol(new boolean[]{true, false, false}, new int[]{4, 0, 0}, new int[]{8, 0, 0}, new long[]{0, 0, 0});
        newProtocol.valToPacket();
        SerialService serialService = service;
        if (serialService != null) {
            try {
                serialService.write(newProtocol.packet);
            } catch (IOException unused) {
            }
            Log.i(TAG, "set command erase story...");
        }
        this.isReadCommand[8] = true;
    }

    public void setCommandEraseGraph() {
        NewProtocol newProtocol = new NewProtocol(new boolean[]{true, false, false}, new int[]{4, 0, 0}, new int[]{9, 0, 0}, new long[]{0, 0, 0});
        newProtocol.valToPacket();
        SerialService serialService = service;
        if (serialService != null) {
            try {
                serialService.write(newProtocol.packet);
            } catch (IOException unused) {
            }
            Log.i(TAG, "set command erase graph...");
        }
        this.isReadCommand[9] = true;
    }

    public void setUnixTime() {
        long jCurrentTimeMillis = (System.currentTimeMillis() + ((long) TimeZone.getDefault().getRawOffset())) / 1000;
        NewProtocol newProtocol = new NewProtocol(new boolean[]{true, false, false}, new int[]{2, 0, 0}, new int[]{4, 0, 0}, new long[]{jCurrentTimeMillis, 0, 0});
        newProtocol.valToPacket();
        SerialService serialService = service;
        if (serialService != null) {
            try {
                serialService.write(newProtocol.packet);
            } catch (IOException unused) {
            }
            Log.i(TAG, "set UnixTime: " + jCurrentTimeMillis);
        }
    }

    public static void setCommandBoot() {
        NewProtocol newProtocol = new NewProtocol(new boolean[]{true, false, false}, new int[]{4, 0, 0}, new int[]{6, 0, 0}, new long[]{0, 0, 0});
        newProtocol.valToPacket();
        SerialService serialService = service;
        if (serialService != null) {
            try {
                serialService.write(newProtocol.packet);
            } catch (IOException unused) {
            }
            Log.i(TAG, "set command start bootloader...");
        }
    }

    public void setBaudrate(long j) {
        NewProtocol newProtocol = new NewProtocol(new boolean[]{true, false, false}, new int[]{2, 0, 0}, new int[]{12, 0, 0}, new long[]{j, 0, 0});
        newProtocol.valToPacket();
        SerialService serialService = service;
        if (serialService != null) {
            try {
                serialService.write(newProtocol.packet);
            } catch (IOException unused) {
            }
            Log.i(TAG, "setBaudrate: " + j);
        }
    }

    public void getBaudrate() {
        NewProtocol newProtocol = new NewProtocol(new boolean[]{false, false, false}, new int[]{2, 0, 0}, new int[]{12, 0, 0}, new long[]{0, 0, 0});
        newProtocol.valToPacket();
        SerialService serialService = service;
        if (serialService != null) {
            try {
                serialService.write(newProtocol.packet);
            } catch (IOException unused) {
            }
            Log.i(TAG, "getBaudrate...");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void sendUsartGetParameter_u8(String str, int i, long j) {
        byte[] bArr = new byte[20];
        bArr[0] = 4;
        bArr[1] = 15;
        bArr[2] = -86;
        bArr[3] = (byte) str.charAt(0);
        bArr[4] = (byte) str.charAt(1);
        bArr[5] = (byte) str.charAt(2);
        bArr[6] = (byte) str.charAt(3);
        bArr[7] = (byte) (i | 48);
        bArr[8] = 0;
        bArr[9] = 0;
        bArr[10] = 0;
        long j2 = j & 255;
        bArr[11] = (byte) j2;
        bArr[12] = (byte) ((j >> 8) & 255);
        bArr[13] = (byte) ((j >> 16) & 255);
        bArr[14] = (byte) (255 & (j >> 24));
        int i2 = 65535;
        for (int i3 = 2; i3 < 15; i3++) {
            int i4 = bArr[i3];
            for (int i5 = 1; i5 <= 8; i5++) {
                int i6 = i2 & 1;
                i2 >>= 1;
                if ((i4 & 1) != i6) {
                    i2 ^= 40961;
                }
                i4 >>= 1;
            }
        }
        bArr[15] = (byte) (i2 & 255);
        bArr[16] = (byte) ((i2 >> 8) & 255);
        bArr[17] = 0;
        bArr[18] = 0;
        byte b = -1;
        for (int i7 = 0; i7 < 19; i7++) {
            b = b ^ bArr[i7] ? (byte) 1 : (byte) 0;
            for (int i8 = 0; i8 < 8; i8++) {
                b = (byte) ((b & ByteCompanionObject.MIN_VALUE) != 0 ? (b << 1) ^ 49 : b << 1);
            }
        }
        bArr[19] = b;
        if (service != null) {
            try {
                long jCurrentTimeMillis = System.currentTimeMillis();
                while (System.currentTimeMillis() - jCurrentTimeMillis < 5 && (service.socket == null || service.socket.writePending)) {
                }
                service.write(bArr);
            } catch (IOException unused) {
            }
            Log.i(TAG, "sendUsartSetParameter_u8..." + j2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void sendUsartSetParameter_u8(String str, int i, long j) {
        byte[] bArr = new byte[20];
        bArr[0] = 4;
        bArr[1] = 15;
        bArr[2] = -86;
        bArr[3] = (byte) str.charAt(0);
        bArr[4] = (byte) str.charAt(1);
        bArr[5] = (byte) str.charAt(2);
        bArr[6] = (byte) str.charAt(3);
        bArr[7] = (byte) (i | 176);
        bArr[8] = 0;
        bArr[9] = 0;
        bArr[10] = 0;
        long j2 = j & 255;
        bArr[11] = (byte) j2;
        bArr[12] = (byte) ((j >> 8) & 255);
        bArr[13] = (byte) ((j >> 16) & 255);
        bArr[14] = (byte) (255 & (j >> 24));
        int i2 = 65535;
        for (int i3 = 2; i3 < 15; i3++) {
            int i4 = bArr[i3];
            for (int i5 = 1; i5 <= 8; i5++) {
                int i6 = i2 & 1;
                i2 >>= 1;
                if ((i4 & 1) != i6) {
                    i2 ^= 40961;
                }
                i4 >>= 1;
            }
        }
        bArr[15] = (byte) (i2 & 255);
        bArr[16] = (byte) ((i2 >> 8) & 255);
        bArr[17] = 0;
        bArr[18] = 0;
        byte b = -1;
        for (int i7 = 0; i7 < 19; i7++) {
            b = b ^ bArr[i7] ? (byte) 1 : (byte) 0;
            for (int i8 = 0; i8 < 8; i8++) {
                b = (byte) ((b & ByteCompanionObject.MIN_VALUE) != 0 ? (b << 1) ^ 49 : b << 1);
            }
        }
        bArr[19] = b;
        if (service != null) {
            try {
                long jCurrentTimeMillis = System.currentTimeMillis();
                while (System.currentTimeMillis() - jCurrentTimeMillis < 5 && (service.socket == null || service.socket.writePending)) {
                }
                service.write(bArr);
            } catch (IOException unused) {
            }
            Log.i(TAG, "sendUsartSetParameter_u8..." + j2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void sendUsartProtocol3(int i, int[] iArr) {
        byte[] bArr = new byte[20];
        if (iArr.length > 10) {
            Log.e(TAG, "sendUsartProtocol3, data.length:" + iArr.length);
            return;
        }
        bArr[0] = 4;
        bArr[1] = (byte) (iArr.length + 7);
        bArr[2] = -86;
        bArr[3] = 3;
        bArr[4] = (byte) iArr.length;
        bArr[5] = (byte) ((i >> 8) & 255);
        bArr[6] = (byte) (i & 255);
        for (int i2 = 0; i2 < iArr.length; i2++) {
            bArr[i2 + 7] = (byte) iArr[i2];
        }
        int i3 = 65535;
        for (int i4 = 2; i4 < iArr.length + 7; i4++) {
            int i5 = bArr[i4];
            for (int i6 = 1; i6 <= 8; i6++) {
                int i7 = i3 & 1;
                i3 >>= 1;
                if ((i5 & 1) != i7) {
                    i3 ^= 40961;
                }
                i5 >>= 1;
            }
        }
        bArr[iArr.length + 7] = (byte) ((i3 >> 8) & 255);
        bArr[iArr.length + 8] = (byte) (i3 & 255);
        byte b = -1;
        for (int i8 = 0; i8 < 19; i8++) {
            b = b ^ bArr[i8] ? (byte) 1 : (byte) 0;
            for (int i9 = 0; i9 < 8; i9++) {
                b = (byte) ((b & ByteCompanionObject.MIN_VALUE) != 0 ? (b << 1) ^ 49 : b << 1);
            }
        }
        bArr[19] = b;
        if (service != null) {
            try {
                long jCurrentTimeMillis = System.currentTimeMillis();
                while (System.currentTimeMillis() - jCurrentTimeMillis < 5 && (service.socket == null || service.socket.writePending)) {
                }
                service.write(bArr);
            } catch (IOException unused) {
            }
            Log.i(TAG, "sendUsartProtocol3, command:" + i + ", data:" + bytesToHex(iArr));
        }
    }

    public static String bytesToHex(int[] iArr) {
        char[] cArr = new char[iArr.length * 2];
        for (int i = 0; i < iArr.length; i++) {
            int i2 = iArr[i];
            int i3 = i * 2;
            char[] cArr2 = HEX_ARRAY;
            cArr[i3] = cArr2[(i2 & 255) >>> 4];
            cArr[i3 + 1] = cArr2[i2 & 15];
        }
        return new String(cArr);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void sendUsartFanRevolution(byte b) {
        byte[] bArr = new byte[20];
        bArr[0] = 4;
        bArr[1] = 15;
        bArr[2] = -86;
        bArr[3] = 77;
        bArr[4] = 82;
        bArr[5] = 118;
        bArr[6] = 68;
        bArr[7] = -79;
        bArr[8] = 0;
        bArr[9] = 0;
        bArr[10] = 0;
        bArr[11] = b;
        bArr[12] = 0;
        bArr[13] = 0;
        bArr[14] = 0;
        int i = 65535;
        for (int i2 = 2; i2 < 15; i2++) {
            int i3 = bArr[i2];
            for (int i4 = 1; i4 <= 8; i4++) {
                int i5 = i & 1;
                i >>= 1;
                if ((i3 & 1) != i5) {
                    i ^= 40961;
                }
                i3 >>= 1;
            }
        }
        bArr[15] = (byte) (i & 255);
        bArr[16] = (byte) ((i >> 8) & 255);
        bArr[17] = 0;
        bArr[18] = 0;
        byte b2 = -1;
        for (int i6 = 0; i6 < 19; i6++) {
            b2 = b2 ^ bArr[i6] ? (byte) 1 : (byte) 0;
            for (int i7 = 0; i7 < 8; i7++) {
                b2 = (byte) ((b2 & ByteCompanionObject.MIN_VALUE) != 0 ? (b2 << 1) ^ 49 : b2 << 1);
            }
        }
        bArr[19] = b2;
        SerialService serialService = service;
        if (serialService != null) {
            try {
                serialService.write(bArr);
            } catch (IOException unused) {
            }
            Log.i(TAG, "sendUsart..." + (b & UByte.MAX_VALUE));
        }
    }

    public void sendUsartFanPwm() {
        byte[] bArr = new byte[20];
        bArr[0] = 4;
        bArr[1] = 15;
        bArr[2] = -86;
        bArr[3] = 77;
        bArr[4] = 70;
        bArr[5] = 80;
        bArr[6] = 87;
        bArr[7] = 53;
        bArr[8] = 0;
        bArr[9] = 0;
        bArr[10] = 0;
        byte b = -1;
        bArr[11] = -1;
        bArr[12] = 0;
        bArr[13] = 0;
        bArr[14] = 0;
        int i = 65535;
        for (int i2 = 2; i2 < 15; i2++) {
            int i3 = bArr[i2];
            for (int i4 = 1; i4 <= 8; i4++) {
                int i5 = i & 1;
                i >>= 1;
                if ((i3 & 1) != i5) {
                    i ^= 40961;
                }
                i3 >>= 1;
            }
        }
        bArr[15] = (byte) (i & 255);
        bArr[16] = (byte) ((i >> 8) & 255);
        bArr[17] = 0;
        bArr[18] = 0;
        for (int i6 = 0; i6 < 19; i6++) {
            b = (byte) (bArr[i6] ^ b);
            for (int i7 = 0; i7 < 8; i7++) {
                b = (byte) ((b & ByteCompanionObject.MIN_VALUE) != 0 ? (b << 1) ^ 49 : b << 1);
            }
        }
        bArr[19] = b;
        SerialService serialService = service;
        if (serialService != null) {
            try {
                serialService.write(bArr);
            } catch (IOException unused) {
            }
            Log.i(TAG, "sendUsart...");
        }
    }

    public void setWorkTime(int i) {
        addSetup(10, i);
        this.work_time = i;
    }

    public void setSetpointWarming(int i) {
        addSetup(16, i);
        valueSetpointWarming = i;
    }

    public void setSetpointPreheater(int i) {
        addSetup(17, i);
        valueSetpointPreheater = i;
    }

    public void setSetpointPower(int i) {
        addSetup(11, i);
        valueSetpointPower = i;
    }

    public void setSetpointPowerVentilation(int i) {
        addSetup(24, i);
        valueSetpointVentilation = i;
    }

    public void setSetpointAir(int i) {
        addSetup(12, i);
        valueSetpointAir = i;
    }

    public void addSetup(int i, int i2) {
        Log.i(TAG, "tester1 addSetup:" + i + "=" + i2);
        if (i < 0 || i >= this.valueWriteFlash.length) {
            Log.e(TAG, "addSetup: number out of bounds: " + i);
            return;
        }
        this.counterSetSetupDevice = 2;
        for (int i3 = 0; i3 < 100; i3++) {
            if (this.setupArray[i3].number == i && this.setupArray[i3].value == i2) {
                return;
            }
        }
        for (int i4 = 0; i4 < 100; i4++) {
            if (this.setupArray[i4].number == 0 || this.setupArray[i4].number == i) {
                this.setupArray[i4].number = i;
                this.setupArray[i4].value = i2;
                this.setupArray[i4].counter = 0;
                this.valueWriteFlash[i] = -1;
                Log.i(TAG, "addSetup: " + i + "=" + i2);
                return;
            }
        }
    }

    public void addTimers(int i, int i2) {
        if (i < 0 || i >= this.valueWriteFlash.length) {
            Log.e(TAG, "addTimers: number out of bounds: " + i);
            return;
        }
        this.counterSetTimersDevice = 2;
        for (int i3 = 0; i3 < 100; i3++) {
            if (this.setupArray[i3].number == i && this.setupArray[i3].value == i2) {
                return;
            }
        }
        for (int i4 = 0; i4 < 100; i4++) {
            if (this.setupArray[i4].number == 0 || this.setupArray[i4].number == i) {
                this.setupArray[i4].number = i;
                this.setupArray[i4].value = i2;
                this.setupArray[i4].counter = 0;
                this.valueWriteFlash[i] = -1;
                Log.i(TAG, "addTimers: " + i + "=" + i2);
                return;
            }
        }
    }

    public void getParameter(int i) {
        if (i < 0 || i >= this.isReadRam.length) {
            Log.e(TAG, "getParameter: number out of bounds: " + i);
            return;
        }
        for (int i2 = 0; i2 < 100; i2++) {
            if (this.paramArray[i2].number == i) {
                return;
            }
        }
        for (int i3 = 0; i3 < 100; i3++) {
            if (this.paramArray[i3].number == 0) {
                this.paramArray[i3].number = i;
                this.isReadRam[i] = false;
                Log.i(TAG, "addParam: " + i);
                return;
            }
        }
    }

    private void saveText() {
        this.isSavedID = true;
        SharedPreferences.Editor editorEdit = this.prefs.edit();
        editorEdit.putBoolean(APP_PREFERENCES_ISID, this.isSavedID);
        StringBuilder sb = new StringBuilder();
        for (int i : this.device_ID) {
            sb.append(i);
            sb.append(",");
        }
        editorEdit.putString(APP_PREFERENCES_ID, sb.toString());
        editorEdit.apply();
    }

    private void loadText() {
        this.isSavedID = this.prefs.getBoolean(APP_PREFERENCES_ISID, false);
        this.string_buffer = this.prefs.getString(APP_PREFERENCES_ID, "").split("[,]+");
    }

    private void generateDeviceId() {
        Random random = new Random();
        for (int i = 0; i <= 15; i++) {
            this.device_ID[i] = (byte) (random.nextInt(255) + 1);
        }
        saveText();
    }

    private void readData(int[] iArr) {
        int[] iArr2 = new int[20];
        if (iArr.length == 22) {
            for (int i = 0; i < 20; i++) {
                iArr2[i] = ((byte) iArr[i + 2]) & UByte.MAX_VALUE;
            }
        } else {
            for (int i2 = 0; i2 < 20; i2++) {
                iArr2[i2] = ((byte) iArr[i2]) & UByte.MAX_VALUE;
            }
        }
        Control.globalIsOnlineBle = true;
        int i3 = iArr2[0];
        boolean z = ((i3 & 255) == 168 || (i3 & 255) == 200) && CheckUpdateActivity.isAction;
        Log.i(TAG, "READ DATSSSSA 1SSS");
        if (this.deviceProtocol == 2 && !z) {
            Log.i(TAG, "READ DATSSSSA 1");
            Control.globalDeviceProtocol = 2;
            String string = this.activity.getSharedPreferences(this.activity.getSharedPreferences(APP_PREFERENCES, 0).getString(Preferences.KEY_SELECTED_DEVICE, Control.globalSelectedIdDevice), 0).getString("VERSION_PANEL", "");
            boolean zEquals = Objects.equals(string, "");
            if (!Control.isChangedSavedDevice ? this.versionPanel != null : !zEquals) {
                if (!Control.isChangedSavedDevice ? this.versionPanel.equals("12.0.2.1") : string.equals("12.0.2.1")) {
                    if (Control.isPreheater && !Control.isSliderTime) {
                        Control.isSliderTime = true;
                        if (!Control.isCurrentTime) {
                            this.slider.setPositionTime(this.work_time, "Terminal3");
                        }
                    } else {
                        Control.isSliderTime = Control.isPreheater;
                    }
                    new Protocol2_1(this).read(iArr2);
                    Control.isSearchingBleDevices = false;
                } else if (!Control.isChangedSavedDevice ? isActualBleProtocol() : isActualSavedBleProtocol()) {
                    if (Control.isPreheater && !Control.isSliderTime) {
                        Control.isSliderTime = true;
                        if (!Control.isCurrentTime) {
                            this.slider.setPositionTime(this.work_time, "Terminal2");
                        }
                    } else {
                        Control.isSliderTime = Control.isPreheater;
                    }
                    new Protocol2_2(this).read(iArr2);
                    Control.isSearchingBleDevices = false;
                } else {
                    Control.isSliderTime = false;
                    new Protocol2(this).read(iArr2);
                    Control.isSearchingBleDevices = false;
                }
            } else {
                Control.isSliderTime = false;
                new Protocol2(this).read(iArr2);
                Control.isSearchingBleDevices = false;
            }
        } else {
            Control.globalDeviceProtocol = 1;
            if (Control.isPreheater && !Control.isSliderTime) {
                Control.isSliderTime = true;
                if (!Control.isCurrentTime) {
                    this.slider.setPositionTime(this.work_time, "Terminal1");
                }
            } else {
                Control.isSliderTime = Control.isPreheater;
            }
            new Protocol1(this).read(iArr2);
            Control.isSearchingBleDevices = false;
        }
        if (this.activity.getSharedPreferences("user", 0).getBoolean(Preferences.KEY_BLE_DEVICE, false)) {
            Log.i(TAG, "executeWhenGotDataFromProtocol...");
            executeWhenGotDataFromProtocol(new Runnable() { // from class: com.ddinform.advers.bluetooth.Terminal$$ExternalSyntheticLambda8
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.checkAndSendBleData();
                }
            });
        }
    }

    private void executeWhenGotDataFromProtocol(final Runnable runnable) {
        this.handler.postDelayed(new Runnable() { // from class: com.ddinform.advers.bluetooth.Terminal.2
            @Override // java.lang.Runnable
            public void run() {
                if (!Control.isReadingVersionFromProtocol) {
                    Terminal.this.handler.postDelayed(this, 100L);
                } else {
                    new Handler().postDelayed(runnable, 100L);
                }
            }
        }, Control.isPu28Protocol1 ? 1000L : DragonflyTimersSender.SEND_DELAY_MS);
    }

    public static boolean sendArray(byte[] bArr, String str) {
        if (connected != Connected.True) {
            return false;
        }
        try {
            if (bArr.length >= 22) {
                for (int length = bArr.length - 3; length >= 0; length--) {
                    bArr[length + 2] = bArr[length];
                }
                bArr[0] = (byte) bArr.length;
                int iCalcCrc8 = 255;
                for (int i = 2; i < bArr.length; i++) {
                    iCalcCrc8 = calcCrc8(bArr[i] & UByte.MAX_VALUE, iCalcCrc8);
                }
                bArr[1] = (byte) (iCalcCrc8 & 255);
            }
            service.write(bArr);
            Log.i(TAG, "SendArray old protocol..." + str);
        } catch (Exception unused) {
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void checkAndSendBleData() {
        if (Control.isReadingVersionFromProtocol && Control.isPairingBle) {
            if (isActualBleVersion() || Control.isReadingDataFromPu28Protocol) {
                Log.i(TAG, "isActualBleVersion Control.globalBleHeaterSerialNumber: " + Control.globalBleHeaterSerialNumber);
                Log.i(TAG, "isActualBleVersion Control.globalVersionPanel: " + Control.globalVersionPanel);
                if (!Objects.equals(Control.globalBleHeaterSerialNumber, "") && !Objects.equals(Control.globalVersionPanel, "-.-.-.-")) {
                    if (this.activity.getSharedPreferences("user", 0).getBoolean(Preferences.KEY_BLE_DEVICE, false)) {
                        new HelperHttp(this.activity, "", Intents.INTENT_HEAD_TOKEN_ENDPOINT, Intents.INTENT_HEAD_TOKEN_ENDPOINT, null).headTokenWithSerialNumberAndVersionRequest(URL.HEAD_TOKEN);
                        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.ddinform.advers.bluetooth.Terminal$$ExternalSyntheticLambda0
                            @Override // java.lang.Runnable
                            public final void run() {
                                this.f$0.m657x36e8cf61();
                            }
                        }, 1000L);
                        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.ddinform.advers.bluetooth.Terminal$$ExternalSyntheticLambda2
                            @Override // java.lang.Runnable
                            public final void run() {
                                this.f$0.m658x8e06c040();
                            }
                        }, 2500L);
                    }
                } else if (this.activity.getSharedPreferences("user", 0).getBoolean(Preferences.KEY_BLE_DEVICE, false)) {
                    new HelperHttp(this.activity, Intents.MAIN_BROADCAST_ACTION, Intents.INTENT_HEAD_TOKEN_NO_SERIAL_NUMBER, Intents.INTENT_HEAD_TOKEN_NO_SERIAL_NUMBER, null).headTokenWithVersionOnlyRequest(URL.HEAD_TOKEN);
                    new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.ddinform.advers.bluetooth.Terminal$$ExternalSyntheticLambda3
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f$0.m659xe524b11f();
                        }
                    }, 1000L);
                    new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.ddinform.advers.bluetooth.Terminal$$ExternalSyntheticLambda4
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f$0.m660x3c42a1fe();
                        }
                    }, 2500L);
                }
            } else {
                Log.i(TAG, "NO isActualBleVersion Control.globalVersionHeater: " + Control.globalVersionHeater);
                Log.i(TAG, "NO isActualBleVersion Control.globalVersionPanel: " + Control.globalVersionPanel);
                if (this.activity.getSharedPreferences("user", 0).getBoolean(Preferences.KEY_BLE_DEVICE, false) && !Objects.equals(Control.globalVersionHeater, "") && !Objects.equals(Control.globalVersionPanel, "-.-.-.-")) {
                    new HelperHttp(this.activity, Intents.MAIN_BROADCAST_ACTION, Intents.INTENT_HEAD_TOKEN_NO_SERIAL_NUMBER, Intents.INTENT_HEAD_TOKEN_NO_SERIAL_NUMBER, null).headTokenWithVersionOnlyRequest(URL.HEAD_TOKEN);
                    new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.ddinform.advers.bluetooth.Terminal$$ExternalSyntheticLambda5
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f$0.m661x936092dd();
                        }
                    }, 1000L);
                    new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.ddinform.advers.bluetooth.Terminal$$ExternalSyntheticLambda6
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f$0.m662xea7e83bc();
                        }
                    }, 2500L);
                }
            }
            Control.isPairingBle = false;
        }
    }

    /* JADX INFO: renamed from: lambda$checkAndSendBleData$3$com-ddinform-advers-bluetooth-Terminal, reason: not valid java name */
    /* synthetic */ void m657x36e8cf61() {
        if (Control.serverAuthHeadTokenCode == 409) {
            new HelperHttp(this.activity, "", Intents.INTENT_HEAD_TOKEN_ENDPOINT, Intents.INTENT_HEAD_TOKEN_ENDPOINT, null).headTokenWithSerialNumberAndVersionRequest(URL.HEAD_TOKEN);
        }
    }

    /* JADX INFO: renamed from: lambda$checkAndSendBleData$4$com-ddinform-advers-bluetooth-Terminal, reason: not valid java name */
    /* synthetic */ void m658x8e06c040() {
        if (Control.serverAuthHeadTokenCode == 200) {
            new HelperHttp(this.activity, Intents.INTENT_INSTALLATION_LOCATION, Intents.INTENT_INSTALLATION_LOCATION, Intents.INTENT_INSTALLATION_LOCATION, null).getHeaterInfo(URL.HEATER_INFO, TAG);
        }
    }

    /* JADX INFO: renamed from: lambda$checkAndSendBleData$5$com-ddinform-advers-bluetooth-Terminal, reason: not valid java name */
    /* synthetic */ void m659xe524b11f() {
        if (Control.serverAuthHeadTokenCode == 409) {
            new HelperHttp(this.activity, Intents.MAIN_BROADCAST_ACTION, Intents.INTENT_HEAD_TOKEN_NO_SERIAL_NUMBER, Intents.INTENT_HEAD_TOKEN_NO_SERIAL_NUMBER, null).headTokenWithVersionOnlyRequest(URL.HEAD_TOKEN);
        }
    }

    /* JADX INFO: renamed from: lambda$checkAndSendBleData$6$com-ddinform-advers-bluetooth-Terminal, reason: not valid java name */
    /* synthetic */ void m660x3c42a1fe() {
        if (Control.serverAuthHeadTokenCode == 200) {
            new HelperHttp(this.activity, Intents.INTENT_INSTALLATION_LOCATION, Intents.INTENT_INSTALLATION_LOCATION, Intents.INTENT_INSTALLATION_LOCATION, null).getHeaterInfo(URL.HEATER_INFO, TAG);
        }
    }

    /* JADX INFO: renamed from: lambda$checkAndSendBleData$7$com-ddinform-advers-bluetooth-Terminal, reason: not valid java name */
    /* synthetic */ void m661x936092dd() {
        if (Control.serverAuthHeadTokenCode == 409) {
            new HelperHttp(this.activity, Intents.MAIN_BROADCAST_ACTION, Intents.INTENT_HEAD_TOKEN_NO_SERIAL_NUMBER, Intents.INTENT_HEAD_TOKEN_NO_SERIAL_NUMBER, null).headTokenWithVersionOnlyRequest(URL.HEAD_TOKEN);
        }
    }

    /* JADX INFO: renamed from: lambda$checkAndSendBleData$8$com-ddinform-advers-bluetooth-Terminal, reason: not valid java name */
    /* synthetic */ void m662xea7e83bc() {
        if (Control.serverAuthHeadTokenCode == 200) {
            new HelperHttp(this.activity, Intents.INTENT_INSTALLATION_LOCATION, Intents.INTENT_INSTALLATION_LOCATION, Intents.INTENT_INSTALLATION_LOCATION, null).getHeaterInfo(URL.HEATER_INFO, TAG);
        }
    }

    private boolean isActualBleProtocol() {
        String str;
        int i;
        if (this.devices.listDrawerPosition >= 0 && this.devices.listDrawerPosition < this.devices.listDrawer.size() && (str = this.versionPanel) != null) {
            try {
                String[] strArrSplit = str.split("\\.");
                int length = strArrSplit.length;
                int[] iArr = new int[length];
                for (int i2 = 0; i2 < strArrSplit.length; i2++) {
                    iArr[i2] = Integer.parseInt(strArrSplit[i2]);
                }
                if (length >= 4 && ((iArr[0] == 12 && iArr[1] == 0 && (i = iArr[2]) >= 2 && (i > 2 || iArr[3] >= 2)) || Objects.equals(this.versionPanel, "12.0.3.9"))) {
                    return true;
                }
            } catch (NumberFormatException e) {
                System.out.println("NumberFormatException: " + e.getMessage());
            }
        }
        return false;
    }

    private boolean isActualBleVersion() {
        String str;
        int i;
        if (this.devices.listDrawerPosition >= 0 && this.devices.listDrawerPosition < this.devices.listDrawer.size() && (str = this.versionPanel) != null) {
            try {
                String[] strArrSplit = str.split("\\.");
                int length = strArrSplit.length;
                int[] iArr = new int[length];
                for (int i2 = 0; i2 < strArrSplit.length; i2++) {
                    iArr[i2] = Integer.parseInt(strArrSplit[i2]);
                }
                if (length >= 4 && ((iArr[0] == 12 && iArr[1] == 0 && (i = iArr[2]) >= 2 && (i > 2 || iArr[3] >= 2)) || Objects.equals(this.versionPanel, "12.0.3.9"))) {
                    return true;
                }
            } catch (NumberFormatException e) {
                System.out.println("NumberFormatException: " + e.getMessage());
            }
        }
        return false;
    }

    private boolean isActualSavedBleProtocol() {
        int i;
        String string = this.activity.getSharedPreferences(this.activity.getSharedPreferences(APP_PREFERENCES, 0).getString(Preferences.KEY_SELECTED_DEVICE, Control.globalSelectedIdDevice), 0).getString("VERSION_PANEL", "");
        if (this.devices.listDrawerPosition >= 0 && this.devices.listDrawerPosition < this.devices.listDrawer.size() && !string.isEmpty()) {
            try {
                String[] strArrSplit = string.split("\\.");
                int length = strArrSplit.length;
                int[] iArr = new int[length];
                for (int i2 = 0; i2 < strArrSplit.length; i2++) {
                    iArr[i2] = Integer.parseInt(strArrSplit[i2]);
                }
                if (length >= 4 && ((iArr[0] == 12 && iArr[1] == 0 && (i = iArr[2]) >= 2 && (i > 2 || iArr[3] >= 2)) || Objects.equals(string, "12.0.3.9"))) {
                    return true;
                }
            } catch (NumberFormatException e) {
                System.out.println("NumberFormatException: " + e.getMessage());
            }
        }
        return false;
    }
}

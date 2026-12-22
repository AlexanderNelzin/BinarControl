package com.ddinform.advers.bluetooth;

import android.app.Activity;
import android.app.AlertDialog;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothManager;
import android.bluetooth.BluetoothSocket;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.location.LocationManager;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.View;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.SimpleAdapter;
import android.widget.TextView;
import androidx.activity.OnBackPressedCallback;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.ddinform.advers.Control;
import com.ddinform.advers.MainActivity;
import com.ddinform.advers.MyApplication;
import com.ddinform.advers.R;
import com.ddinform.advers.activities.selection.SelectionDeviceActivity;
import com.ddinform.advers.activities.settings.Setup14TCMiniActivity;
import com.ddinform.advers.activities.settings.SetupAirActivity;
import com.ddinform.advers.activities.settings.SetupBinar10Activity;
import com.ddinform.advers.activities.settings.SetupBinarActivity;
import com.ddinform.advers.activities.settings.SetupSpherosActivity;
import com.ddinform.advers.activities.story.DiagnosticActivity;
import com.ddinform.advers.activities.timers.TimersActivity;
import com.ddinform.advers.activities.update.ble.CheckUpdateActivity;
import com.ddinform.advers.devices.DevicesAdapter;
import com.ddinform.advers.server.api.URL;
import com.ddinform.advers.server.socket.WebSocketManager;
import com.ddinform.advers.tablet.settings.Setup14TCMiniFragment;
import com.ddinform.advers.tablet.settings.SetupAirFragment;
import com.ddinform.advers.tablet.settings.SetupBinar10Fragment;
import com.ddinform.advers.tablet.settings.SetupBinarFragment;
import com.ddinform.advers.tablet.settings.SetupSpherosFragment;
import com.ddinform.advers.tablet.timers.TimersTabletFragment;
import com.ddinform.advers.utils.domain.Intents;
import com.ddinform.advers.utils.domain.Preferences;
import com.ddinform.advers.utils.extensions.MarginDecoration;
import java.io.DataOutputStream;
import java.io.IOException;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.List;
import java.util.Objects;
import java.util.Timer;
import java.util.TimerTask;
import java.util.UUID;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes.dex */
public class Devices {
    private static final long LESCAN_PERIOD = 10000;
    private static final String[] PERMISSIONS_LOCATION = {"android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION", "android.permission.BLUETOOTH_SCAN", "android.permission.BLUETOOTH", "android.permission.BLUETOOTH_CONNECT", "android.permission.BLUETOOTH_PRIVILEGED"};
    private static final String TAG = "Devices";
    public Activity activity;
    SimpleAdapter adapterList;
    public BluetoothAdapter bluetoothAdapter;
    public Control controlDemo;
    private int counterScanDevices;
    int counterScanHandler;
    private int counterSetSetupActivity;
    private int counterSetTimersActivity;
    private int counterVisibleUpdate;
    public String[] devicesAddress;
    public String[] devicesController;
    public BluetoothDevice[] devicesDevice;
    public String[] devicesHeaterId;
    public String[] devicesId;
    public int[][] devicesKey;
    public int devicesLength;
    public String[] devicesName;
    public int[] devicesType;
    private int handlerCount;
    private boolean isAnimationSearch;
    public boolean isContrast;
    boolean isFirstConnection;
    public boolean isSearchNewDevice;
    public boolean isShowListDevices;
    private final BluetoothAdapter.LeScanCallback leScanCallback;
    public int listDrawerPosition;
    public final RecyclerView mDrawerList;
    Timer mTimer;
    public DevicesAdapter numberedAdapter;
    public int priorityPosition;
    Timer scanTimer;
    public Terminal terminal;
    public volatile WebSocketManager webSocketManager;
    private ScanState scanState = ScanState.NONE;
    private final Handler leScanStopHandler = new Handler();
    public ArrayList<ListDrawer> listDrawer = new ArrayList<>();
    public int counterListDevices = 0;
    int autoconnectCount = 0;
    public List<String> SetupActivityName = new ArrayList();
    public List<Integer> SetupActivityValue = new ArrayList();
    public List<String> SetupActivityValueString = new ArrayList();
    public List<String> timersActivityName = new ArrayList();
    public List<Integer> timersActivityValue = new ArrayList();

    private enum ScanState {
        NONE,
        LESCAN,
        DISCOVERY,
        DISCOVERY_FINISHED
    }

    public void on_pause() {
    }

    public void showOfflineDeviceScreen() {
    }

    static /* synthetic */ int access$210(Devices devices) {
        int i = devices.handlerCount;
        devices.handlerCount = i - 1;
        return i;
    }

    static /* synthetic */ int access$310(Devices devices) {
        int i = devices.counterSetTimersActivity;
        devices.counterSetTimersActivity = i - 1;
        return i;
    }

    static /* synthetic */ int access$410(Devices devices) {
        int i = devices.counterSetSetupActivity;
        devices.counterSetSetupActivity = i - 1;
        return i;
    }

    static /* synthetic */ int access$510(Devices devices) {
        int i = devices.counterVisibleUpdate;
        devices.counterVisibleUpdate = i - 1;
        return i;
    }

    static /* synthetic */ int access$610(Devices devices) {
        int i = devices.counterScanDevices;
        devices.counterScanDevices = i - 1;
        return i;
    }

    public WebSocketManager getWebSocketManager() {
        return this.webSocketManager;
    }

    public class ListDrawer {
        public String address;
        public int command;
        public BluetoothDevice device;
        public String heaterControlDevice;
        int heaterFault;
        public String heaterId;
        public int heaterMode;
        public int heaterTemperature1;
        public int heaterTemperature2;
        public int heaterType;
        float heaterVoltage;
        public String id;
        public boolean isNewDevice;
        public boolean isOnlineBle;
        public boolean isOnlineWeb;
        public boolean isOnlineWebToday;
        public boolean isTimersOn;
        public int levelGsm;
        public String modemVersion;
        public String name;
        public int rssi = -10000;
        public int type;

        public ListDrawer() {
        }
    }

    private static String toASCII(int i) {
        StringBuilder sb = new StringBuilder(4);
        for (int i2 = 3; i2 >= 0; i2--) {
            sb.append((char) ((i >> (i2 * 8)) & 255));
        }
        return sb.toString();
    }

    public Devices(final Activity activity) {
        this.activity = activity;
        SharedPreferences sharedPreferences = activity.getSharedPreferences("user", 0);
        boolean z = sharedPreferences.getBoolean(Preferences.KEY_MODEM_DRAGONFLY, false);
        sharedPreferences.getBoolean(Preferences.KEY_MODEM_ECO_DEVICE, false);
        sharedPreferences.getBoolean(Preferences.KEY_BLE_DEVICE, false);
        this.devicesLength = 10;
        this.devicesDevice = new BluetoothDevice[10];
        this.devicesAddress = new String[10];
        this.devicesId = new String[10];
        this.devicesHeaterId = new String[10];
        this.devicesName = new String[10];
        this.devicesController = new String[10];
        this.devicesType = new int[10];
        this.devicesKey = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, 10, 8);
        SharedPreferences sharedPreferences2 = activity.getSharedPreferences(Terminal.APP_PREFERENCES, 0);
        this.priorityPosition = sharedPreferences2.getInt(Preferences.KEY_PRIORITY_POSITION, -1);
        Log.i(TAG, "TESTER_8 loadDevices, PRIORITY_POSITION: " + this.priorityPosition);
        int i = 0;
        for (int i2 = 10; i < i2; i2 = 10) {
            this.devicesDevice[i] = null;
            this.devicesAddress[i] = sharedPreferences2.getString(Preferences.KEY_DEVICES_ADDRESS + i, "");
            this.devicesId[i] = sharedPreferences2.getString(Preferences.KEY_DEVICES_ID + i, "");
            this.devicesHeaterId[i] = sharedPreferences2.getString(Preferences.KEY_DEVICES_HEATER_ID + i, "");
            this.devicesName[i] = sharedPreferences2.getString(Preferences.KEY_DEVICES_NAME + i, "");
            this.devicesController[i] = sharedPreferences2.getString(Preferences.KEY_DEVICES_CONTROLLER + i, "");
            this.devicesType[i] = sharedPreferences2.getInt(Preferences.KEY_DEVICES_TYPE + i, 255);
            Log.i(TAG, "TESTER_8 read devicesId[" + i + "]: " + this.devicesId[i]);
            Log.i(TAG, "TESTER_8 read devicesHeaterId[" + i + "]: " + this.devicesHeaterId[i]);
            Log.i(TAG, "TESTER_8 read devicesName[" + i + "]: " + this.devicesName[i]);
            Log.i(TAG, "TESTER_8 read devicesController[" + i + "]: " + this.devicesController[i]);
            Log.i(TAG, "TESTER_8 read devicesType[" + i + "]: " + this.devicesType[i]);
            StringBuilder sb = new StringBuilder(Preferences.KEY_DEVICES_KEY);
            sb.append(i);
            String string = sharedPreferences2.getString(sb.toString(), "");
            if (!string.isEmpty()) {
                try {
                    String[] strArrSplit = string.split("[,]+");
                    if (strArrSplit.length >= 8) {
                        for (int i3 = 0; i3 < 8; i3++) {
                            this.devicesKey[i][i3] = Integer.parseInt(strArrSplit[i3]);
                        }
                    } else {
                        Log.e(TAG, "TESTER_8 corrupted devicesKey[" + i + "], expected 8 values, got " + strArrSplit.length);
                    }
                } catch (NumberFormatException e) {
                    Log.e(TAG, "TESTER_8 NumberFormatException parsing devicesKey[" + i + "]: " + e.getMessage());
                }
            }
            Log.i(TAG, "TESTER_8 read devicesKey[" + i + "]: " + Arrays.toString(this.devicesKey[i]));
            i++;
        }
        for (int i4 = 0; i4 < this.devicesType.length; i4++) {
            if (!this.devicesId[i4].isEmpty()) {
                Log.i(TAG, "listDrawer add: " + this.devicesAddress[i4]);
                ListDrawer listDrawer = new ListDrawer();
                listDrawer.device = this.devicesDevice[i4];
                listDrawer.id = this.devicesId[i4];
                listDrawer.name = this.devicesName[i4];
                listDrawer.heaterControlDevice = this.devicesController[i4];
                listDrawer.address = this.devicesAddress[i4];
                listDrawer.isOnlineBle = false;
                listDrawer.type = this.devicesType[i4];
                listDrawer.rssi = -10000;
                listDrawer.heaterId = this.devicesHeaterId[i4];
                listDrawer.heaterTemperature1 = -127;
                listDrawer.heaterTemperature2 = -127;
                Log.i(TAG, "typeProtocol(devicesType):" + listDrawer.type);
                Log.i(TAG, "TESTER_8 device list id[" + i4 + "]: " + listDrawer.id);
                this.listDrawer.add(listDrawer);
            }
        }
        this.listDrawerPosition = -1;
        this.counterSetTimersActivity = 0;
        this.counterSetSetupActivity = 0;
        RecyclerView recyclerView = (RecyclerView) activity.findViewById(R.id.recyclerView);
        this.mDrawerList = recyclerView;
        recyclerView.addItemDecoration(new MarginDecoration(activity));
        recyclerView.setHasFixedSize(true);
        recyclerView.setLayoutManager(new GridLayoutManager(activity, 2));
        DevicesAdapter devicesAdapter = new DevicesAdapter(this.listDrawer.size(), activity, this, this.isContrast);
        this.numberedAdapter = devicesAdapter;
        recyclerView.setAdapter(devicesAdapter);
        this.leScanCallback = new BluetoothAdapter.LeScanCallback() { // from class: com.ddinform.advers.bluetooth.Devices$$ExternalSyntheticLambda10
            @Override // android.bluetooth.BluetoothAdapter.LeScanCallback
            public final void onLeScan(BluetoothDevice bluetoothDevice, int i5, byte[] bArr) {
                this.f$0.m643lambda$new$1$comddinformadversbluetoothDevices(activity, bluetoothDevice, i5, bArr);
            }
        };
        new AnonymousClass1(activity);
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.bluetooth.device.action.FOUND");
        intentFilter.addAction("android.bluetooth.adapter.action.DISCOVERY_FINISHED");
        BluetoothManager bluetoothManager = (BluetoothManager) activity.getSystemService("bluetooth");
        if (activity.getPackageManager().hasSystemFeature("android.hardware.bluetooth")) {
            this.bluetoothAdapter = BluetoothAdapter.getDefaultAdapter();
        }
        if (Build.VERSION.SDK_INT >= 31) {
            this.bluetoothAdapter = bluetoothManager.getAdapter();
        } else {
            BluetoothAdapter.getDefaultAdapter();
        }
        setHandler();
        if (this.listDrawer.isEmpty()) {
            this.isShowListDevices = true;
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            editorEdit.putBoolean(Preferences.KEY_FIRST_LAUNCH, true);
            editorEdit.putBoolean(Preferences.KEY_IS_LET_SHOW_MAIN_SCREEN, false);
            editorEdit.apply();
        }
        Log.i(TAG, "new terminal 1");
        this.terminal = new Terminal(activity, this, null);
        if (z) {
            this.webSocketManager = new WebSocketManager(URL.WS, this.terminal.activity, this);
        }
    }

    /* JADX INFO: renamed from: lambda$new$1$com-ddinform-advers-bluetooth-Devices, reason: not valid java name */
    /* synthetic */ void m643lambda$new$1$comddinformadversbluetoothDevices(Activity activity, final BluetoothDevice bluetoothDevice, final int i, final byte[] bArr) {
        if (bluetoothDevice != null) {
            activity.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.bluetooth.Devices$$ExternalSyntheticLambda4
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m642lambda$new$0$comddinformadversbluetoothDevices(bluetoothDevice, i, bArr);
                }
            });
            for (int i2 = 0; i2 < bArr.length; i2++) {
                if (((char) bArr[5]) == 'A') {
                    Log.i(TAG, "scanRecord: " + (((int) bArr[18]) + ", " + ((int) bArr[19]) + ", " + ((int) bArr[20]) + ", " + ((int) bArr[21])));
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.ddinform.advers.bluetooth.Devices$1, reason: invalid class name */
    class AnonymousClass1 extends BroadcastReceiver {
        final /* synthetic */ Activity val$activity;

        AnonymousClass1(Activity activity) {
            this.val$activity = activity;
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            Log.i(Devices.TAG, "context: " + context.toString());
            Log.i(Devices.TAG, "intent: " + intent.toString());
            if (intent.getAction().equals("android.bluetooth.device.action.FOUND")) {
                final BluetoothDevice bluetoothDevice = (BluetoothDevice) intent.getParcelableExtra("android.bluetooth.device.extra.DEVICE");
                if (bluetoothDevice.getType() != 1) {
                    this.val$activity.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.bluetooth.Devices$1$$ExternalSyntheticLambda0
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f$0.m646lambda$onReceive$0$comddinformadversbluetoothDevices$1(bluetoothDevice);
                        }
                    });
                }
            }
            if (intent.getAction().equals("android.bluetooth.adapter.action.DISCOVERY_FINISHED")) {
                Devices.this.scanState = ScanState.DISCOVERY_FINISHED;
                Devices.this.stopScan();
            }
        }

        /* JADX INFO: renamed from: lambda$onReceive$0$com-ddinform-advers-bluetooth-Devices$1, reason: not valid java name */
        /* synthetic */ void m646lambda$onReceive$0$comddinformadversbluetoothDevices$1(BluetoothDevice bluetoothDevice) {
            Devices.this.m642lambda$new$0$comddinformadversbluetoothDevices(bluetoothDevice, 0, null);
        }
    }

    public void chooseSelectDevice(int i) {
        chooseSelectDevice(i, false);
    }

    /* JADX WARN: Code duplicated, block: B:228:0x0867  */
    /* JADX WARN: Code duplicated, block: B:262:0x09bb  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r8v7 */
    public void chooseSelectDevice(int i, boolean z) {
        ?? r8;
        ?? r9;
        Terminal terminal;
        Log.i(TAG, "TESTER_9 chooseSelectDevice:" + i + ", forceReconnect=" + z);
        SharedPreferences sharedPreferences = this.activity.getSharedPreferences("user", 0);
        boolean z2 = sharedPreferences.getBoolean(Preferences.KEY_MODEM_DRAGONFLY, false);
        boolean z3 = sharedPreferences.getBoolean(Preferences.KEY_MODEM_ECO_DEVICE, false);
        boolean z4 = sharedPreferences.getBoolean(Preferences.KEY_BLE_DEVICE, false);
        if (!z && this.listDrawerPosition == i && (terminal = this.terminal) != null && terminal.control != null) {
            boolean z5 = this.webSocketManager != null;
            boolean z6 = this.terminal.control.bleTimerManager != null;
            if (z5 || z6) {
                Log.i(TAG, "FIX: chooseSelectDevice ignored — already active on position " + i + " (wsActive=" + z5 + " bleActive=" + z6 + ")");
                return;
            }
        }
        if (!z && this.listDrawerPosition == -1 && this.terminal != null && this.webSocketManager != null && i >= 0 && i < this.listDrawer.size() && this.listDrawer.get(i).device == null && z2) {
            Log.i(TAG, "FIX: chooseSelectDevice — initial autoconnect to active Dragonfly modem at position " + i + ", adopting without teardown");
            this.listDrawerPosition = i;
            return;
        }
        if (i < this.listDrawer.size()) {
            if (this.listDrawer.get(i).device != null) {
                List<BluetoothDevice> connectedDevices = ((BluetoothManager) this.activity.getSystemService("bluetooth")).getConnectedDevices(8);
                Log.i(TAG, "TESTER_9 getBluetoothAdapter(): " + getBluetoothAdapter().toString());
                Log.i(TAG, "TESTER_9 connected_devices: " + connectedDevices);
                if (Build.VERSION.SDK_INT >= 24) {
                    this.listDrawer.forEach(new Consumer() { // from class: com.ddinform.advers.bluetooth.Devices$$ExternalSyntheticLambda6
                        @Override // java.util.function.Consumer
                        public final void accept(Object obj) {
                            Log.i(Devices.TAG, "TESTER_9 listDrawer " + ((Devices.ListDrawer) obj).name);
                        }
                    });
                }
                Log.i(TAG, "TESTER_9 position: " + i);
                SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                editorEdit.putBoolean(Preferences.KEY_MODEM_ECO_DEVICE, false);
                editorEdit.putBoolean(Preferences.KEY_BLE_DEVICE, true);
                editorEdit.putBoolean(Preferences.KEY_MODEM_DRAGONFLY, false);
                editorEdit.apply();
                new Thread(new Runnable() { // from class: com.ddinform.advers.bluetooth.Devices$$ExternalSyntheticLambda7
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.m639x717f490d();
                    }
                }).start();
                if (!this.listDrawer.isEmpty()) {
                    stopScan();
                    if (this.listDrawerPosition != i || z) {
                        if (this.terminal == null) {
                            Log.i("DevicesList", "TESTER_9 test2");
                            if (this.webSocketManager != null) {
                                Log.i(TAG, "FIX: cleaning webSocketManager session (terminal was null, BLE branch)");
                                try {
                                    this.webSocketManager.disconnectAndCleanup();
                                } catch (Exception e) {
                                    Log.w(TAG, "FIX: WSM disconnectAndCleanup error: " + e.getMessage());
                                }
                            }
                            this.listDrawerPosition = i;
                            BluetoothDevice bluetoothDevice = this.listDrawer.get(i).device;
                            Log.i(TAG, "TESTER_9 device: " + bluetoothDevice.toString());
                            Log.i(TAG, "TESTER_9 new terminal 2");
                            Terminal terminal2 = new Terminal(this.activity, this, bluetoothDevice.getAddress());
                            this.terminal = terminal2;
                            terminal2.deviceProtocol = this.listDrawer.get(this.listDrawerPosition).type;
                            Log.i(TAG, "TESTER_9 new_terminal: " + this.terminal);
                            if (bluetoothDevice != null) {
                                SharedPreferences.Editor editorEdit2 = this.activity.getSharedPreferences("user", 0).edit();
                                editorEdit2.putBoolean(Preferences.KEY_MODEM_ECO_DEVICE, false);
                                editorEdit2.putBoolean(Preferences.KEY_BLE_DEVICE, true);
                                editorEdit2.putBoolean(Preferences.KEY_MODEM_DRAGONFLY, false);
                                editorEdit2.apply();
                            }
                            TextView textView = (TextView) this.activity.findViewById(R.id.control_obj_name);
                            if (textView != null) {
                                if (z3) {
                                    textView.setText(String.format(this.activity.getString(R.string._connect_to), this.listDrawer.get(this.listDrawerPosition).name));
                                }
                                if (z3) {
                                    textView.setTextColor(ContextCompat.getColor(this.activity, R.color.text_title));
                                } else {
                                    textView.setTextColor(ContextCompat.getColor(this.activity, R.color.new_text_color));
                                }
                            }
                            updateTimerText();
                            if (!Control.isReloadOnMainScreen) {
                                View viewFindViewById = this.activity.findViewById(R.id.relative_main);
                                View viewFindViewById2 = this.activity.findViewById(R.id.linear_devices);
                                if (viewFindViewById != null && viewFindViewById2 != null) {
                                    viewFindViewById2.setVisibility(0);
                                    viewFindViewById.setVisibility(8);
                                    TextView textView2 = (TextView) this.activity.findViewById(R.id.text_devices_back);
                                    ImageView imageView = (ImageView) this.activity.findViewById(R.id.left_back_chevron);
                                    if (textView2 != null && imageView != null) {
                                        textView2.setVisibility(8);
                                        imageView.setVisibility(8);
                                    }
                                }
                            }
                        } else {
                            Log.i("TESTER_9 DevicesList", "test3");
                            this.listDrawerPosition = i;
                            if (this.terminal.control != null && this.terminal.control.bleTimerManager != null) {
                                Log.i(TAG, "FIX: releasing old BleTimerManager (BLE→BLE switch)");
                                try {
                                    this.terminal.control.bleTimerManager.onDestroy();
                                } catch (Exception e2) {
                                    Log.w(TAG, "FIX: bleTimerManager.onDestroy error: " + e2.getMessage());
                                }
                                this.terminal.control.bleTimerManager = null;
                            }
                            if (this.webSocketManager != null) {
                                Log.i(TAG, "FIX: cleaning webSocketManager session (BLE→BLE switch)");
                                try {
                                    this.webSocketManager.disconnectAndCleanup();
                                } catch (Exception e3) {
                                    Log.w(TAG, "FIX: WSM disconnectAndCleanup error: " + e3.getMessage());
                                }
                            }
                            this.terminal.handlerCount = -1;
                            Terminal.disconnect();
                            this.terminal.close();
                            this.terminal = null;
                            Control.isWaitingForAcceptBle = true;
                            this.activity.getWindow().addFlags(16);
                            final OnBackPressedCallback onBackPressedCallback = new OnBackPressedCallback(true) { // from class: com.ddinform.advers.bluetooth.Devices.2
                                @Override // androidx.activity.OnBackPressedCallback
                                public void handleOnBackPressed() {
                                    Log.i("TESTER_9 DevicesList", "backBlocker");
                                }
                            };
                            ((AppCompatActivity) this.activity).getOnBackPressedDispatcher().addCallback(onBackPressedCallback);
                            final TextView textView3 = (TextView) this.activity.findViewById(R.id.text_devices_back);
                            final ImageView imageView2 = (ImageView) this.activity.findViewById(R.id.left_back_chevron);
                            if (textView3 != null) {
                                textView3.setEnabled(false);
                                textView3.setClickable(false);
                            }
                            if (imageView2 != null) {
                                imageView2.setEnabled(false);
                                imageView2.setClickable(false);
                            }
                            new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.ddinform.advers.bluetooth.Devices$$ExternalSyntheticLambda8
                                @Override // java.lang.Runnable
                                public final void run() {
                                    this.f$0.m640x3a80404e(onBackPressedCallback, textView3, imageView2);
                                }
                            }, 3500L);
                            BluetoothDevice bluetoothDevice2 = this.listDrawer.get(i).device;
                            Log.i(TAG, "TESTER_9 device: " + bluetoothDevice2.toString());
                            Log.i(TAG, "TESTER_9 new terminal 3");
                            SharedPreferences.Editor editorEdit3 = sharedPreferences.edit();
                            editorEdit3.putBoolean(Preferences.KEY_MODEM_ECO_DEVICE, false);
                            editorEdit3.putBoolean(Preferences.KEY_BLE_DEVICE, true);
                            editorEdit3.putBoolean(Preferences.KEY_MODEM_DRAGONFLY, false);
                            editorEdit3.apply();
                            this.terminal = new Terminal(this.activity, this, bluetoothDevice2.getAddress());
                            if (i >= 0 && i < this.listDrawer.size()) {
                                this.terminal.deviceProtocol = this.listDrawer.get(i).type;
                            }
                            this.listDrawerPosition = i;
                            Log.i(TAG, "TESTER_9 new_terminal: " + this.terminal);
                            TextView textView4 = (TextView) this.activity.findViewById(R.id.control_obj_name);
                            if (textView4 != null) {
                                if (z3) {
                                    textView4.setText(String.format(this.activity.getString(R.string._connect_to), this.listDrawer.get(this.listDrawerPosition).name));
                                }
                                if (z3) {
                                    textView4.setTextColor(ContextCompat.getColor(this.activity, R.color.text_title));
                                } else {
                                    textView4.setTextColor(ContextCompat.getColor(this.activity, R.color.new_text_color));
                                }
                            }
                            updateTimerText();
                            if (!Control.isReloadOnMainScreen) {
                                View viewFindViewById3 = this.activity.findViewById(R.id.relative_main);
                                View viewFindViewById4 = this.activity.findViewById(R.id.linear_devices);
                                if (viewFindViewById3 != null && viewFindViewById4 != null) {
                                    viewFindViewById4.setVisibility(0);
                                    viewFindViewById3.setVisibility(8);
                                    TextView textView5 = (TextView) this.activity.findViewById(R.id.text_devices_back);
                                    ImageView imageView3 = (ImageView) this.activity.findViewById(R.id.left_back_chevron);
                                    if (textView5 != null && imageView3 != null) {
                                        textView5.setVisibility(0);
                                        imageView3.setVisibility(0);
                                    }
                                }
                            }
                            if (i >= 0 && i < this.listDrawer.size() && this.listDrawer.get(i).type == 4) {
                                this.counterVisibleUpdate = 30;
                            }
                        }
                    }
                }
            } else {
                Log.i("DevicesList", "TESTER_9 test4");
                if (this.listDrawerPosition != i || z) {
                    this.listDrawerPosition = i;
                    if (Build.VERSION.SDK_INT >= 24) {
                        this.listDrawer.forEach(new Consumer() { // from class: com.ddinform.advers.bluetooth.Devices$$ExternalSyntheticLambda9
                            @Override // java.util.function.Consumer
                            public final void accept(Object obj) {
                                Log.i(Devices.TAG, "TESTER_9 listDrawer " + ((Devices.ListDrawer) obj).name);
                            }
                        });
                    }
                    if (this.terminal != null) {
                        Log.i("DevicesList", "TESTER_9 test4.1");
                        BluetoothDevice bluetoothDevice3 = this.listDrawer.get(i).device;
                        Log.i("DevicesList", "TESTER_9 test4.11");
                        if (this.terminal.control != null && this.terminal.control.bleTimerManager != null) {
                            Log.i(TAG, "FIX: releasing old BleTimerManager (switch to modem)");
                            try {
                                this.terminal.control.bleTimerManager.onDestroy();
                            } catch (Exception e4) {
                                Log.w(TAG, "FIX: bleTimerManager.onDestroy error: " + e4.getMessage());
                            }
                            this.terminal.control.bleTimerManager = null;
                        }
                        if (this.webSocketManager != null) {
                            Log.i(TAG, "FIX: cleaning webSocketManager session (switch to modem)");
                            try {
                                this.webSocketManager.disconnectAndCleanup();
                            } catch (Exception e5) {
                                Log.w(TAG, "FIX: WSM disconnectAndCleanup error: " + e5.getMessage());
                            }
                        }
                        this.terminal.handlerCount = -1;
                        Terminal.disconnect();
                        this.terminal.close();
                        this.terminal = null;
                        if (bluetoothDevice3 != null) {
                            Log.i(TAG, "TESTER_9 device: " + bluetoothDevice3);
                            Log.i(TAG, "TESTER_9 new terminal 4");
                            this.terminal = new Terminal(this.activity, this, bluetoothDevice3.getAddress());
                            SharedPreferences.Editor editorEdit4 = sharedPreferences.edit();
                            editorEdit4.putBoolean(Preferences.KEY_MODEM_ECO_DEVICE, false);
                            editorEdit4.putBoolean(Preferences.KEY_BLE_DEVICE, true);
                            editorEdit4.putBoolean(Preferences.KEY_MODEM_DRAGONFLY, false);
                            editorEdit4.apply();
                        } else if (this.listDrawer.get(i).address != null) {
                            Log.i(TAG, "TESTER_9 new terminal 5.1, address:" + this.listDrawer.get(i).address);
                            this.listDrawerPosition = i;
                            this.terminal = new Terminal(this.activity, this, this.listDrawer.get(i).address);
                            if (Objects.equals(this.listDrawer.get(i).address, "0:0:0:0")) {
                                SharedPreferences.Editor editorEdit5 = sharedPreferences.edit();
                                editorEdit5.putBoolean(Preferences.KEY_MODEM_ECO_DEVICE, true);
                                editorEdit5.putBoolean(Preferences.KEY_BLE_DEVICE, false);
                                editorEdit5.putBoolean(Preferences.KEY_MODEM_DRAGONFLY, false);
                                editorEdit5.apply();
                            }
                            if (Objects.equals(this.listDrawer.get(i).address, "1:1:1:1")) {
                                SharedPreferences.Editor editorEdit6 = sharedPreferences.edit();
                                editorEdit6.putBoolean(Preferences.KEY_MODEM_ECO_DEVICE, false);
                                editorEdit6.putBoolean(Preferences.KEY_BLE_DEVICE, false);
                                editorEdit6.putBoolean(Preferences.KEY_MODEM_DRAGONFLY, true);
                                editorEdit6.apply();
                            }
                            if (!Objects.equals(this.listDrawer.get(i).address, "1:1:1:1") && !Objects.equals(this.listDrawer.get(i).address, "0:0:0:0")) {
                                SharedPreferences.Editor editorEdit7 = sharedPreferences.edit();
                                editorEdit7.putBoolean(Preferences.KEY_MODEM_ECO_DEVICE, false);
                                editorEdit7.putBoolean(Preferences.KEY_BLE_DEVICE, true);
                                editorEdit7.putBoolean(Preferences.KEY_MODEM_DRAGONFLY, false);
                                editorEdit7.apply();
                            }
                            Log.i(TAG, "IS LAST DEVICE ECO: " + z3);
                            Log.i(TAG, "IS LAST DEVICE BLE: " + z4);
                            Log.i(TAG, "IS LAST DEVICE DRAGONFLY: " + z2);
                        } else {
                            Log.i(TAG, "TESTER_9 new terminal 5.2");
                            this.terminal = new Terminal(this.activity, this, null);
                        }
                        this.terminal.deviceProtocol = this.listDrawer.get(this.listDrawerPosition).type;
                        Log.i(TAG, "TESTER_9 new_terminal: " + this.terminal);
                        if (this.activity.getSharedPreferences("user", 0).getBoolean(Preferences.KEY_MODEM_DRAGONFLY, false) && this.terminal != null) {
                            if (this.webSocketManager == null) {
                                Log.i(TAG, "FIX: creating webSocketManager for new modem connection (test4.11)");
                                this.webSocketManager = new WebSocketManager(URL.WS, this.terminal.activity, this);
                            }
                            Log.i(TAG, "FIX: connectNewSession on webSocketManager (test4.11)");
                            this.webSocketManager.connectNewSession();
                        }
                        TextView textView6 = (TextView) this.activity.findViewById(R.id.control_obj_name);
                        if (textView6 != null) {
                            if (z3) {
                                textView6.setText(String.format(this.activity.getString(R.string.connect_to_device), new Object[0]));
                            }
                            if (z3) {
                                textView6.setTextColor(ContextCompat.getColor(this.activity, R.color.text_title));
                            } else {
                                textView6.setTextColor(ContextCompat.getColor(this.activity, R.color.new_text_color));
                            }
                        }
                        if (!Control.isReloadOnMainScreen) {
                            View viewFindViewById5 = this.activity.findViewById(R.id.relative_main);
                            View viewFindViewById6 = this.activity.findViewById(R.id.linear_devices);
                            if (viewFindViewById5 != null && viewFindViewById6 != null) {
                                viewFindViewById6.setVisibility(0);
                                viewFindViewById5.setVisibility(8);
                                TextView textView7 = (TextView) this.activity.findViewById(R.id.text_devices_back);
                                ImageView imageView4 = (ImageView) this.activity.findViewById(R.id.left_back_chevron);
                                if (textView7 != null && imageView4 != null) {
                                    textView7.setVisibility(0);
                                    imageView4.setVisibility(0);
                                }
                            }
                        }
                        if (this.listDrawer.get(this.listDrawerPosition).type == 4) {
                            this.counterVisibleUpdate = 30;
                        }
                        updateTimerText();
                        Log.i(TAG, "list select color: " + i);
                    } else {
                        Log.i("DevicesList", "TESTER_9 test4.2");
                        Log.i(TAG, "TESTER_9 terminal null");
                        if (this.webSocketManager != null) {
                            Log.i(TAG, "FIX: cleaning webSocketManager session (terminal was null, modem branch)");
                            try {
                                this.webSocketManager.disconnectAndCleanup();
                            } catch (Exception e6) {
                                Log.w(TAG, "FIX: WSM disconnectAndCleanup error: " + e6.getMessage());
                            }
                        }
                        BluetoothManager bluetoothManager = (BluetoothManager) this.activity.getSystemService("bluetooth");
                        List<BluetoothDevice> connectedDevices2 = bluetoothManager.getConnectedDevices(8);
                        if (connectedDevices2.isEmpty()) {
                            connectedDevices2 = bluetoothManager.getConnectedDevices(7);
                        }
                        if (!connectedDevices2.isEmpty()) {
                            Log.i(TAG, "TESTER_9 connect to device: " + connectedDevices2.get(0));
                            Log.i(TAG, "TESTER_9 new terminal 6");
                            Terminal terminal3 = new Terminal(this.activity, this, connectedDevices2.get(0).getAddress());
                            this.terminal = terminal3;
                            terminal3.deviceProtocol = this.listDrawer.get(this.listDrawerPosition).type;
                            this.terminal.mBleAccept = 0;
                            stopScan();
                            TextView textView8 = (TextView) this.activity.findViewById(R.id.control_obj_name);
                            if (textView8 != null) {
                                if (z3) {
                                    textView8.setText(String.format(this.activity.getString(R.string._connect_to), this.listDrawer.get(this.listDrawerPosition).name));
                                }
                                if (z3) {
                                    textView8.setTextColor(ContextCompat.getColor(this.activity, R.color.text_title));
                                } else {
                                    textView8.setTextColor(ContextCompat.getColor(this.activity, R.color.new_text_color));
                                }
                            }
                            if (Control.isReloadOnMainScreen) {
                                r9 = 0;
                            } else {
                                View viewFindViewById7 = this.activity.findViewById(R.id.relative_main);
                                View viewFindViewById8 = this.activity.findViewById(R.id.linear_devices);
                                if (viewFindViewById7 == null || viewFindViewById8 == null) {
                                    r9 = 0;
                                } else {
                                    viewFindViewById8.setVisibility(0);
                                    viewFindViewById7.setVisibility(8);
                                    TextView textView9 = (TextView) this.activity.findViewById(R.id.text_devices_back);
                                    ImageView imageView5 = (ImageView) this.activity.findViewById(R.id.left_back_chevron);
                                    if (textView9 == null || imageView5 == null) {
                                        r9 = 0;
                                    } else {
                                        r9 = 0;
                                        textView9.setVisibility(0);
                                        imageView5.setVisibility(0);
                                    }
                                }
                            }
                            if (this.activity.getSharedPreferences("user", r9).getBoolean(Preferences.KEY_MODEM_DRAGONFLY, r9) && this.terminal != null) {
                                if (this.webSocketManager == null) {
                                    Log.i(TAG, "FIX: creating webSocketManager for new modem connection (test4.2 with device)");
                                    this.webSocketManager = new WebSocketManager(URL.WS, this.terminal.activity, this);
                                }
                                Log.i(TAG, "FIX: connectNewSession on webSocketManager (test4.2 with device)");
                                this.webSocketManager.connectNewSession();
                            }
                            updateTimerText();
                        } else {
                            Log.i(TAG, "TESTER_9 no connect device");
                            if (!this.listDrawer.get(this.listDrawerPosition).id.equals("Demo_1") && !this.listDrawer.get(this.listDrawerPosition).id.equals("Demo_2") && !this.listDrawer.get(this.listDrawerPosition).id.equals("Demo_3") && !this.listDrawer.get(this.listDrawerPosition).id.equals("Demo_4")) {
                                Log.i(TAG, "TESTER_9 try connect to device: " + this.listDrawer.get(this.listDrawerPosition).id);
                                Log.i(TAG, "TESTER_9 new terminal 7");
                                Terminal terminal4 = new Terminal(this.activity, this, this.listDrawer.get(this.listDrawerPosition).id);
                                this.terminal = terminal4;
                                terminal4.deviceProtocol = this.listDrawer.get(this.listDrawerPosition).type;
                                this.terminal.mBleAccept = 0;
                                stopScan();
                                TextView textView10 = (TextView) this.activity.findViewById(R.id.control_obj_name);
                                if (textView10 != null) {
                                    if (z3) {
                                        textView10.setText(String.format(this.activity.getString(R.string.connect_to_device), new Object[0]));
                                    }
                                    if (z3) {
                                        textView10.setTextColor(ContextCompat.getColor(this.activity, R.color.text_title));
                                    } else {
                                        textView10.setTextColor(ContextCompat.getColor(this.activity, R.color.new_text_color));
                                    }
                                }
                                updateTimerText();
                                if (Control.isReloadOnMainScreen) {
                                    r8 = 0;
                                } else {
                                    View viewFindViewById9 = this.activity.findViewById(R.id.relative_main);
                                    View viewFindViewById10 = this.activity.findViewById(R.id.linear_devices);
                                    if (viewFindViewById9 == null || viewFindViewById10 == null) {
                                        r8 = 0;
                                    } else {
                                        viewFindViewById10.setVisibility(0);
                                        viewFindViewById9.setVisibility(8);
                                        TextView textView11 = (TextView) this.activity.findViewById(R.id.text_devices_back);
                                        ImageView imageView6 = (ImageView) this.activity.findViewById(R.id.left_back_chevron);
                                        if (textView11 == null || imageView6 == null) {
                                            r8 = 0;
                                        } else {
                                            r8 = 0;
                                            textView11.setVisibility(0);
                                            imageView6.setVisibility(0);
                                        }
                                    }
                                }
                                if (this.activity.getSharedPreferences("user", r8).getBoolean(Preferences.KEY_MODEM_DRAGONFLY, r8) && this.terminal != null) {
                                    if (this.webSocketManager == null) {
                                        Log.i(TAG, "FIX: creating webSocketManager for new modem connection (test4.2 no device)");
                                        this.webSocketManager = new WebSocketManager(URL.WS, this.terminal.activity, this);
                                    }
                                    Log.i(TAG, "FIX: connectNewSession on webSocketManager (test4.2 no device)");
                                    this.webSocketManager.connectNewSession();
                                }
                            }
                        }
                    }
                }
            }
            if (this.listDrawerPosition >= 0) {
                this.isShowListDevices = false;
                this.isSearchNewDevice = false;
                View viewFindViewById11 = this.activity.findViewById(R.id.relative_main);
                View viewFindViewById12 = this.activity.findViewById(R.id.linear_devices);
                boolean z7 = sharedPreferences.getBoolean(Preferences.KEY_IS_LET_SHOW_MAIN_SCREEN, false);
                Log.i(TAG, "isLetMainScreen: " + z7);
                if (viewFindViewById11 != null && viewFindViewById12 != null) {
                    viewFindViewById12.setVisibility(8);
                    TextView textView12 = (TextView) this.activity.findViewById(R.id.text_devices_back);
                    ImageView imageView7 = (ImageView) this.activity.findViewById(R.id.left_back_chevron);
                    if (textView12 != null && imageView7 != null) {
                        textView12.setVisibility(8);
                        imageView7.setVisibility(8);
                    }
                    View viewFindViewById13 = this.activity.findViewById(R.id.active_tab_indicator);
                    View viewFindViewById14 = this.activity.findViewById(R.id.active_tab_devices_indicator);
                    if (z7) {
                        viewFindViewById12.setVisibility(8);
                        viewFindViewById11.setVisibility(0);
                        if (textView12 != null && imageView7 != null) {
                            textView12.setVisibility(8);
                            imageView7.setVisibility(8);
                        }
                        ImageButton imageButton = (ImageButton) this.activity.findViewById(R.id.btn_home);
                        ImageButton imageButton2 = (ImageButton) this.activity.findViewById(R.id.btn_devices_tab);
                        TextView textView13 = (TextView) this.activity.findViewById(R.id.tab_home_text);
                        TextView textView14 = (TextView) this.activity.findViewById(R.id.tab_devices_text);
                        if (!z3) {
                            if (imageButton != null) {
                                imageButton.setImageDrawable(null);
                                imageButton.setBackground(ContextCompat.getDrawable(this.activity, R.drawable.selected_tab_home_button));
                                imageButton.setScaleX(0.42f);
                                imageButton.setScaleY(0.55f);
                            }
                            if (imageButton2 != null) {
                                imageButton2.setImageDrawable(null);
                                imageButton2.setBackground(ContextCompat.getDrawable(this.activity, R.drawable.new_button_list));
                                imageButton2.setScaleX(0.32f);
                                imageButton2.setScaleY(0.35f);
                            }
                            if (textView13 != null) {
                                textView13.setTextColor(ContextCompat.getColor(this.activity, R.color.new_blue_color));
                            }
                            if (textView14 != null) {
                                textView14.setTextColor(ContextCompat.getColor(this.activity, R.color.new_text_color));
                            }
                            if (viewFindViewById13 != null) {
                                viewFindViewById13.setVisibility(0);
                            }
                            if (viewFindViewById14 != null) {
                                viewFindViewById14.setVisibility(8);
                            }
                        }
                    } else if (!Control.isReloadOnMainScreen) {
                        viewFindViewById11.setVisibility(8);
                        viewFindViewById12.setVisibility(0);
                        if (textView12 != null && imageView7 != null) {
                            textView12.setVisibility(0);
                            imageView7.setVisibility(0);
                        }
                        ImageButton imageButton3 = (ImageButton) this.activity.findViewById(R.id.btn_home);
                        ImageButton imageButton4 = (ImageButton) this.activity.findViewById(R.id.btn_devices_tab);
                        TextView textView15 = (TextView) this.activity.findViewById(R.id.tab_home_text);
                        TextView textView16 = (TextView) this.activity.findViewById(R.id.tab_devices_text);
                        if (!z3) {
                            if (imageButton3 != null) {
                                imageButton3.setImageDrawable(null);
                                imageButton3.setBackground(ContextCompat.getDrawable(this.activity, R.drawable.home_tab_bar_inactive));
                                imageButton3.setScaleX(0.4f);
                                imageButton3.setScaleY(0.5f);
                            }
                            if (imageButton4 != null) {
                                imageButton4.setImageDrawable(null);
                                imageButton4.setBackground(ContextCompat.getDrawable(this.activity, R.drawable.selected_tab_devices_button));
                                imageButton4.setScaleX(0.3f);
                                imageButton4.setScaleY(0.4f);
                            }
                            if (textView15 != null) {
                                textView15.setTextColor(ContextCompat.getColor(this.activity, R.color.new_text_color));
                            }
                            if (textView16 != null) {
                                textView16.setTextColor(ContextCompat.getColor(this.activity, R.color.new_blue_color));
                            }
                            if (viewFindViewById13 != null) {
                                viewFindViewById13.setVisibility(8);
                            }
                            if (viewFindViewById14 != null) {
                                viewFindViewById14.setVisibility(0);
                            }
                        }
                    }
                    Log.i(TAG, "IS ADDING NEW DEVICE: " + Control.isAddNewDevice);
                    if (Control.isAddNewDevice) {
                        Intent intent = new Intent(Intents.MAIN_BROADCAST_ACTION);
                        intent.putExtra(Intents.INTENT_ENTER_DEVICE_SERIAL_NUMBER, true);
                        intent.putExtra(Intents.INTENT_HIDE_SCREEN_BACKGROUND, true);
                        this.activity.sendBroadcast(intent);
                    }
                }
                if (this.listDrawerPosition >= this.listDrawer.size() || this.listDrawer.get(this.listDrawerPosition).type != 4) {
                    return;
                }
                this.counterVisibleUpdate = 30;
            }
        }
    }

    /* JADX INFO: renamed from: lambda$chooseSelectDevice$3$com-ddinform-advers-bluetooth-Devices, reason: not valid java name */
    /* synthetic */ void m639x717f490d() {
        Control control = this.controlDemo;
        if (control != null) {
            control.clear();
            while (System.currentTimeMillis() - System.currentTimeMillis() < 150) {
            }
            this.controlDemo = null;
        }
    }

    /* JADX INFO: renamed from: lambda$chooseSelectDevice$4$com-ddinform-advers-bluetooth-Devices, reason: not valid java name */
    /* synthetic */ void m640x3a80404e(OnBackPressedCallback onBackPressedCallback, TextView textView, ImageView imageView) {
        this.activity.getWindow().clearFlags(16);
        onBackPressedCallback.remove();
        if (textView != null) {
            textView.setEnabled(true);
            textView.setClickable(true);
        }
        if (imageView != null) {
            imageView.setEnabled(true);
            imageView.setClickable(true);
        }
        Control.isWaitingForAcceptBle = false;
        Log.i("TESTER_9 DevicesList", "backBlocker.remove();");
    }

    private static /* synthetic */ void lambda$chooseSelectDevice$6(Control control) {
        control.clear();
        try {
            Thread.sleep(150L);
        } catch (InterruptedException unused) {
        }
    }

    private void setHandler() {
        Timer timer = this.mTimer;
        if (timer != null) {
            timer.cancel();
        }
        this.handlerCount = 15;
        Timer timer2 = new Timer();
        this.mTimer = timer2;
        timer2.schedule(new AnonymousClass3(), 100L, 100L);
    }

    /* JADX INFO: renamed from: com.ddinform.advers.bluetooth.Devices$3, reason: invalid class name */
    class AnonymousClass3 extends TimerTask {
        AnonymousClass3() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            if (Devices.this.handlerCount > 0) {
                Devices.access$210(Devices.this);
            }
            if (Devices.this.handlerCount == 0) {
                Devices.this.activity.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.bluetooth.Devices$3$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.m647lambda$run$0$comddinformadversbluetoothDevices$3();
                    }
                });
                if (Devices.this.counterSetTimersActivity > 0) {
                    Devices.access$310(Devices.this);
                    Devices.this.setTimersActivity();
                }
                if (Devices.this.counterSetSetupActivity > 0) {
                    Devices.access$410(Devices.this);
                    if (Devices.this.counterSetSetupActivity == 0) {
                        Devices.this.setSetupActivity();
                    }
                }
            }
        }

        /* JADX INFO: renamed from: lambda$run$0$com-ddinform-advers-bluetooth-Devices$3, reason: not valid java name */
        /* synthetic */ void m647lambda$run$0$comddinformadversbluetoothDevices$3() {
            int i = 0;
            int i2 = -1;
            if (Devices.this.listDrawerPosition == -1) {
                if (Devices.this.listDrawer.isEmpty()) {
                    return;
                }
                int i3 = !Devices.this.listDrawer.isEmpty() ? Devices.this.listDrawer.get(0).rssi : 0;
                while (true) {
                    if (i >= Devices.this.listDrawer.size()) {
                        i = i2;
                        break;
                    }
                    Log.i(Devices.TAG, "listDrawer, type[" + i + "]:" + Devices.this.listDrawer.get(i).type);
                    if (Devices.this.listDrawer.get(i).type == 4 && Devices.this.listDrawer.get(i).isOnlineBle) {
                        break;
                    }
                    if (!Devices.this.isSearchNewDevice && !Devices.this.listDrawer.get(i).isNewDevice) {
                        if (Devices.this.priorityPosition >= 0 && Devices.this.priorityPosition < Devices.this.listDrawer.size()) {
                            i = Devices.this.priorityPosition;
                            break;
                        } else if (Devices.this.listDrawer.get(i).rssi >= i3 && (Devices.this.listDrawer.get(i).isOnlineBle || Devices.this.listDrawer.get(i).isOnlineWeb)) {
                            i3 = Devices.this.listDrawer.get(i).rssi;
                            i2 = i;
                        }
                    }
                    i++;
                }
                if (Devices.this.mDrawerList != null && i >= 0) {
                    if (Devices.this.autoconnectCount > 0) {
                        Devices.this.autoconnectCount--;
                    } else {
                        Devices.this.autoconnectCount = 30;
                        Devices devices = Devices.this;
                        devices.chooseSelectDevice(devices.priorityPosition);
                        Log.i(Devices.TAG, "AUTOCONNECT POSITION: " + Devices.this.priorityPosition);
                        Log.i(Devices.TAG, "DevicesList, auto choose 1");
                    }
                }
                Log.i(Devices.TAG, "adapterList:" + Devices.this.adapterList);
                if (Devices.this.counterListDevices > 0) {
                    Devices.this.counterListDevices--;
                    return;
                } else {
                    Devices.this.counterListDevices = 10;
                    Devices.this.checkTimersOn();
                    Devices.this.numberedAdapter.updateState();
                    return;
                }
            }
            if (!CheckUpdateActivity.isAction) {
                if (Devices.this.counterVisibleUpdate > 0) {
                    Devices.access$510(Devices.this);
                    if (Devices.this.counterVisibleUpdate == 0 && Devices.this.listDrawerPosition >= 0 && Devices.this.listDrawerPosition < Devices.this.listDrawer.size() && Devices.this.listDrawer.get(Devices.this.listDrawerPosition).type == 4) {
                        Devices devices2 = Devices.this;
                        devices2.visibleUpdate(devices2.listDrawer.get(Devices.this.listDrawerPosition).type);
                    }
                }
                if (Devices.this.counterListDevices > 0) {
                    Devices.this.counterListDevices--;
                } else {
                    Devices.this.counterListDevices = 10;
                    Devices.this.checkTimersOn();
                    Devices.this.numberedAdapter.updateState();
                    if (Devices.this.counterScanDevices > 0) {
                        Devices.access$610(Devices.this);
                    } else if (MainActivity.isAction && Devices.this.isShowListDevices) {
                        Devices.this.counterScanDevices = 10;
                        Devices.this.startScan();
                    }
                    int iCheckStoryFault = Devices.this.checkStoryFault();
                    TextView textView = (TextView) Devices.this.activity.findViewById(R.id.txt_diagnostic_amount);
                    if (textView != null) {
                        textView.setText(Integer.toString(iCheckStoryFault));
                    }
                }
            }
            if (Devices.this.listDrawerPosition < 0 || Devices.this.listDrawerPosition >= Devices.this.listDrawer.size() || Devices.this.terminal == null) {
                return;
            }
            Log.i(Devices.TAG, "setHandler isOnlineBle: " + Devices.this.listDrawer.get(Devices.this.listDrawerPosition).isOnlineBle);
            if (Control.isChangedSavedDevice || Devices.this.listDrawer.get(Devices.this.listDrawerPosition).isOnlineBle) {
                Log.i(Devices.TAG, "setHandler type: " + Devices.this.listDrawer.get(Devices.this.listDrawerPosition).type);
                if (Devices.this.listDrawer.get(Devices.this.listDrawerPosition).type == 2) {
                    Log.i(Devices.TAG, "setHandler terminal.versionPanel: " + Devices.this.terminal.versionPanel);
                    String string = Devices.this.terminal.activity.getSharedPreferences(Devices.this.terminal.activity.getSharedPreferences(Terminal.APP_PREFERENCES, 0).getString(Preferences.KEY_SELECTED_DEVICE, Control.globalSelectedIdDevice), 0).getString("VERSION_PANEL", "");
                    boolean zEquals = Objects.equals(string, "");
                    Log.i(Devices.TAG, "setHandler Control.globalVersionPanel: " + Control.globalVersionPanel);
                    Log.i(Devices.TAG, "setHandler savedBleVersion: " + string);
                    Log.i(Devices.TAG, "setHandler isSavedBleVersion: " + (zEquals ^ true));
                    Log.i(Devices.TAG, "setHandler isActualBleProtocol: " + Devices.this.isActualBleProtocol());
                    if (!Control.isChangedSavedDevice ? Devices.this.terminal.versionPanel != null : !zEquals) {
                        if (!Control.isChangedSavedDevice ? Devices.this.terminal.versionPanel.equals("12.0.2.1") : string.equals("12.0.2.1")) {
                            new Protocol2_1(Devices.this.terminal).handler();
                            Log.i(Devices.TAG, "setHandler Protocol2_1");
                            return;
                        } else if (!Control.isChangedSavedDevice ? Devices.this.isActualBleProtocol() : Devices.this.isActualSavedBleProtocol()) {
                            new Protocol2_2(Devices.this.terminal).handler();
                            Log.i(Devices.TAG, "setHandler Protocol2_2");
                            return;
                        } else {
                            new Protocol2(Devices.this.terminal).handler();
                            Log.i(Devices.TAG, "setHandler Protocol2");
                            return;
                        }
                    }
                    new Protocol2(Devices.this.terminal).handler();
                    Log.i(Devices.TAG, "setHandler Protocol2 terminal.versionPanel = null");
                }
            }
        }
    }

    public void visibleUpdate(int i) {
        if (CheckUpdateActivity.isAction) {
            return;
        }
        Intent intent = new Intent(this.activity, (Class<?>) CheckUpdateActivity.class);
        intent.putExtra(Intents.INTENT_TYPE_DEVICE, getTypeSelectedDevice());
        intent.putExtra("VERSION_PANEL", "-.-.-.-");
        Log.i(TAG, "type_device:" + getTypeSelectedDevice());
        this.activity.startActivity(intent);
    }

    public int getLastNonEmptyIdIndex(String[] strArr) {
        if (strArr != null && strArr.length != 0) {
            for (int length = strArr.length - 1; length >= 0; length--) {
                String str = strArr[length];
                if (str != null && !str.isEmpty()) {
                    return length;
                }
            }
        }
        return -1;
    }

    public void addSetupActivity(String str, int i) {
        this.SetupActivityName.add(str);
        this.SetupActivityValue.add(Integer.valueOf(i));
        this.SetupActivityValueString.add("");
        this.counterSetSetupActivity = 10;
    }

    public void addSetupActivity(String str, String str2) {
        this.SetupActivityName.add(str);
        this.SetupActivityValue.add(-1);
        this.SetupActivityValueString.add(str2);
        this.counterSetSetupActivity = 10;
    }

    public void clearSetupActivity() {
        this.SetupActivityName.clear();
        this.SetupActivityValue.clear();
        this.SetupActivityValueString.clear();
    }

    public void setSetupActivity() {
        if (this.terminal == null) {
            return;
        }
        Log.i(TAG, "setSetupActivity, terminal.deviceType:" + this.terminal.deviceType);
        if (this.terminal.deviceType == 0) {
            if (SetupAirActivity.isAction) {
                return;
            }
            Intent intent = new Intent(this.activity, (Class<?>) SetupAirActivity.class);
            intent.putExtra(Intents.INTENT_SET_SETUP, true);
            intent.putExtra(Intents.INTENT_ID_DEVICE, getHeaterIdSelectedDevice());
            for (int i = 0; i < this.SetupActivityName.size(); i++) {
                String str = this.SetupActivityValueString.get(i);
                if (str != null) {
                    if (str.length() == 0) {
                        intent.putExtra(this.SetupActivityName.get(i), this.SetupActivityValue.get(i));
                    } else {
                        intent.putExtra(this.SetupActivityName.get(i), this.SetupActivityValueString.get(i));
                    }
                }
            }
            clearSetupActivity();
            if (SetupAirActivity.intentToPreferences(this.activity.getSharedPreferences(this.activity.getSharedPreferences(Terminal.APP_PREFERENCES, 0).getString(Preferences.KEY_SELECTED_DEVICE, Control.globalSelectedIdDevice), 0), intent.getExtras(), this.activity.getSharedPreferences("user", 0).getBoolean(Preferences.KEY_MODEM_DRAGONFLY, false))) {
                return;
            }
            Log.e(TAG, "SetupAirActivity.intentToPreferences no result");
            return;
        }
        if (this.terminal.deviceType == 1) {
            if (SetupBinarActivity.isAction) {
                return;
            }
            Intent intent2 = new Intent(this.activity, (Class<?>) SetupBinarActivity.class);
            intent2.putExtra(Intents.INTENT_SET_SETUP, true);
            intent2.putExtra(Intents.INTENT_ID_DEVICE, getHeaterIdSelectedDevice());
            for (int i2 = 0; i2 < this.SetupActivityName.size(); i2++) {
                String str2 = this.SetupActivityValueString.get(i2);
                if (str2 != null) {
                    if (str2.length() == 0) {
                        intent2.putExtra(this.SetupActivityName.get(i2), this.SetupActivityValue.get(i2));
                    } else {
                        intent2.putExtra(this.SetupActivityName.get(i2), this.SetupActivityValueString.get(i2));
                    }
                }
            }
            Log.i(TAG, "SetupBinarActivity.intent:" + intent2.getExtras().toString());
            clearSetupActivity();
            if (SetupBinarActivity.intentToPreferences(this.activity.getSharedPreferences(this.activity.getSharedPreferences(Terminal.APP_PREFERENCES, 0).getString(Preferences.KEY_SELECTED_DEVICE, Control.globalSelectedIdDevice), 0), intent2.getExtras())) {
                return;
            }
            Log.e(TAG, "SetupBinarActivity.intentToPreferences no result");
            return;
        }
        if (this.terminal.deviceType == 2) {
            if (Setup14TCMiniActivity.isAction) {
                return;
            }
            Intent intent3 = new Intent(this.activity, (Class<?>) Setup14TCMiniActivity.class);
            intent3.putExtra(Intents.INTENT_SET_SETUP, true);
            intent3.putExtra(Intents.INTENT_ID_DEVICE, getHeaterIdSelectedDevice());
            for (int i3 = 0; i3 < this.SetupActivityName.size(); i3++) {
                String str3 = this.SetupActivityValueString.get(i3);
                if (str3 != null) {
                    if (str3.length() == 0) {
                        intent3.putExtra(this.SetupActivityName.get(i3), this.SetupActivityValue.get(i3));
                    } else {
                        intent3.putExtra(this.SetupActivityName.get(i3), this.SetupActivityValueString.get(i3));
                    }
                }
            }
            clearSetupActivity();
            if (Setup14TCMiniActivity.intentToPreferences(this.activity.getSharedPreferences(this.activity.getSharedPreferences(Terminal.APP_PREFERENCES, 0).getString(Preferences.KEY_SELECTED_DEVICE, Control.globalSelectedIdDevice), 0), intent3.getExtras())) {
                return;
            }
            Log.e(TAG, "Setup14TCMiniActivity.intentToPreferences no result");
            return;
        }
        if (this.terminal.deviceType == 3) {
            if (SetupSpherosActivity.isAction) {
                return;
            }
            Intent intent4 = new Intent(this.activity, (Class<?>) SetupSpherosActivity.class);
            intent4.putExtra(Intents.INTENT_SET_SETUP, true);
            intent4.putExtra(Intents.INTENT_ID_DEVICE, getHeaterIdSelectedDevice());
            for (int i4 = 0; i4 < this.SetupActivityName.size(); i4++) {
                String str4 = this.SetupActivityValueString.get(i4);
                if (str4 != null) {
                    if (str4.length() == 0) {
                        intent4.putExtra(this.SetupActivityName.get(i4), this.SetupActivityValue.get(i4));
                    } else {
                        intent4.putExtra(this.SetupActivityName.get(i4), this.SetupActivityValueString.get(i4));
                    }
                }
            }
            clearSetupActivity();
            if (SetupSpherosActivity.intentToPreferences(this.activity.getSharedPreferences(this.activity.getSharedPreferences(Terminal.APP_PREFERENCES, 0).getString(Preferences.KEY_SELECTED_DEVICE, Control.globalSelectedIdDevice), 0), intent4.getExtras())) {
                return;
            }
            Log.e(TAG, "SetupSpherosActivity.intentToPreferences no result");
            return;
        }
        if (this.terminal.deviceType != 4 || SetupBinar10Activity.isAction) {
            return;
        }
        Intent intent5 = new Intent(this.activity, (Class<?>) SetupBinar10Activity.class);
        intent5.putExtra(Intents.INTENT_SET_SETUP, true);
        intent5.putExtra(Intents.INTENT_ID_DEVICE, getHeaterIdSelectedDevice());
        for (int i5 = 0; i5 < this.SetupActivityName.size(); i5++) {
            String str5 = this.SetupActivityValueString.get(i5);
            if (str5 != null) {
                if (str5.length() == 0) {
                    intent5.putExtra(this.SetupActivityName.get(i5), this.SetupActivityValue.get(i5));
                } else {
                    intent5.putExtra(this.SetupActivityName.get(i5), this.SetupActivityValueString.get(i5));
                }
            }
        }
        clearSetupActivity();
        if (!SetupBinar10Activity.intentToPreferences(this.activity.getSharedPreferences(this.activity.getSharedPreferences(Terminal.APP_PREFERENCES, 0).getString(Preferences.KEY_SELECTED_DEVICE, Control.globalSelectedIdDevice), 0), intent5.getExtras())) {
            Log.e(TAG, "SetupBinar10Activity.intentToPreferences no result");
        } else {
            Log.i(TAG, "SetupBinar10Activity.intentToPreferences result");
        }
    }

    public void setSetupFragment() {
        if (this.terminal == null) {
            return;
        }
        Log.i(TAG, "terminal.deviceType:" + this.terminal.deviceType);
        if (this.terminal.deviceType == 0) {
            if (SetupAirFragment.isAction) {
                return;
            }
            Intent intent = new Intent(this.activity, (Class<?>) SetupAirFragment.class);
            intent.putExtra(Intents.INTENT_SET_SETUP, true);
            intent.putExtra(Intents.INTENT_ID_DEVICE, getHeaterIdSelectedDevice());
            for (int i = 0; i < this.SetupActivityName.size(); i++) {
                String str = this.SetupActivityValueString.get(i);
                if (str != null) {
                    if (str.length() == 0) {
                        intent.putExtra(this.SetupActivityName.get(i), this.SetupActivityValue.get(i));
                    } else {
                        intent.putExtra(this.SetupActivityName.get(i), this.SetupActivityValueString.get(i));
                    }
                }
            }
            Log.i(TAG, "SetupAirFragment.intent:" + intent.getExtras().toString());
            clearSetupActivity();
            if (SetupAirFragment.bundleToPreferences(this.activity.getSharedPreferences(this.activity.getSharedPreferences(Terminal.APP_PREFERENCES, 0).getString(Preferences.KEY_SELECTED_DEVICE, Control.globalSelectedIdDevice), 0), intent.getExtras())) {
                return;
            }
            Log.e(TAG, "SetupBinarFragment.intentToPreferences no result");
            return;
        }
        if (this.terminal.deviceType == 1) {
            if (SetupBinarFragment.isAction) {
                return;
            }
            Intent intent2 = new Intent(this.activity, (Class<?>) SetupBinarFragment.class);
            intent2.putExtra(Intents.INTENT_SET_SETUP, true);
            intent2.putExtra(Intents.INTENT_ID_DEVICE, getHeaterIdSelectedDevice());
            Log.i(TAG, "SetupBinarFragment.bundle:" + intent2.getExtras().toString());
            for (int i2 = 0; i2 < this.SetupActivityName.size(); i2++) {
                String str2 = this.SetupActivityValueString.get(i2);
                if (str2 != null) {
                    if (str2.length() == 0) {
                        intent2.putExtra(this.SetupActivityName.get(i2), this.SetupActivityValue.get(i2));
                    } else {
                        intent2.putExtra(this.SetupActivityName.get(i2), this.SetupActivityValueString.get(i2));
                    }
                }
            }
            Log.i(TAG, "SetupBinarFragment.intent:" + intent2.getExtras().toString());
            clearSetupActivity();
            if (SetupBinarFragment.bundleToPreferences(this.activity.getSharedPreferences(this.activity.getSharedPreferences(Terminal.APP_PREFERENCES, 0).getString(Preferences.KEY_SELECTED_DEVICE, Control.globalSelectedIdDevice), 0), intent2.getExtras())) {
                return;
            }
            Log.e(TAG, "SetupBinarFragment.intentToPreferences no result");
            return;
        }
        if (this.terminal.deviceType == 2) {
            if (Setup14TCMiniFragment.isAction) {
                return;
            }
            Intent intent3 = new Intent(this.activity, (Class<?>) Setup14TCMiniFragment.class);
            intent3.putExtra(Intents.INTENT_SET_SETUP, true);
            intent3.putExtra(Intents.INTENT_ID_DEVICE, getHeaterIdSelectedDevice());
            for (int i3 = 0; i3 < this.SetupActivityName.size(); i3++) {
                String str3 = this.SetupActivityValueString.get(i3);
                if (str3 != null) {
                    if (str3.length() == 0) {
                        intent3.putExtra(this.SetupActivityName.get(i3), this.SetupActivityValue.get(i3));
                    } else {
                        intent3.putExtra(this.SetupActivityName.get(i3), this.SetupActivityValueString.get(i3));
                    }
                }
            }
            Log.i(TAG, "Setup14TCMiniFragment.intent:" + intent3.getExtras().toString());
            clearSetupActivity();
            if (Setup14TCMiniFragment.bundleToPreferences(this.activity.getSharedPreferences(this.activity.getSharedPreferences(Terminal.APP_PREFERENCES, 0).getString(Preferences.KEY_SELECTED_DEVICE, Control.globalSelectedIdDevice), 0), intent3.getExtras())) {
                return;
            }
            Log.e(TAG, "Setup14TCMiniFragment.intentToPreferences no result");
            return;
        }
        if (this.terminal.deviceType == 3) {
            if (SetupSpherosFragment.isAction) {
                return;
            }
            Intent intent4 = new Intent(this.activity, (Class<?>) SetupSpherosFragment.class);
            intent4.putExtra(Intents.INTENT_SET_SETUP, true);
            intent4.putExtra(Intents.INTENT_ID_DEVICE, getHeaterIdSelectedDevice());
            for (int i4 = 0; i4 < this.SetupActivityName.size(); i4++) {
                String str4 = this.SetupActivityValueString.get(i4);
                if (str4 != null) {
                    if (str4.length() == 0) {
                        intent4.putExtra(this.SetupActivityName.get(i4), this.SetupActivityValue.get(i4));
                    } else {
                        intent4.putExtra(this.SetupActivityName.get(i4), this.SetupActivityValueString.get(i4));
                    }
                }
            }
            Log.i(TAG, "SetupSpherosFragment.intent:" + intent4.getExtras().toString());
            clearSetupActivity();
            if (SetupSpherosFragment.bundleToPreferences(this.activity.getSharedPreferences(this.activity.getSharedPreferences(Terminal.APP_PREFERENCES, 0).getString(Preferences.KEY_SELECTED_DEVICE, Control.globalSelectedIdDevice), 0), intent4.getExtras())) {
                return;
            }
            Log.e(TAG, "SetupSpherosFragment.intentToPreferences no result");
            return;
        }
        if (this.terminal.deviceType != 4 || SetupBinar10Fragment.isAction) {
            return;
        }
        Intent intent5 = new Intent(this.activity, (Class<?>) SetupBinar10Fragment.class);
        intent5.putExtra(Intents.INTENT_SET_SETUP, true);
        intent5.putExtra(Intents.INTENT_ID_DEVICE, getHeaterIdSelectedDevice());
        for (int i5 = 0; i5 < this.SetupActivityName.size(); i5++) {
            String str5 = this.SetupActivityValueString.get(i5);
            if (str5 != null) {
                if (str5.length() == 0) {
                    intent5.putExtra(this.SetupActivityName.get(i5), this.SetupActivityValue.get(i5));
                } else {
                    intent5.putExtra(this.SetupActivityName.get(i5), this.SetupActivityValueString.get(i5));
                }
            }
        }
        Log.i(TAG, "SetupBinar10Fragment.intent:" + intent5.getExtras().toString());
        clearSetupActivity();
        if (SetupBinar10Fragment.bundleToPreferences(this.activity.getSharedPreferences(this.activity.getSharedPreferences(Terminal.APP_PREFERENCES, 0).getString(Preferences.KEY_SELECTED_DEVICE, Control.globalSelectedIdDevice), 0), intent5.getExtras())) {
            return;
        }
        Log.e(TAG, "SetupBinar10Fragment.intentToPreferences no result");
    }

    public void addTimersActivity(String str, int i, String str2) {
        this.timersActivityName.add(str);
        this.timersActivityValue.add(Integer.valueOf(i));
        this.counterSetTimersActivity = 10;
        Log.i(TAG, "addTimersActivity: " + str + " " + i + " WHO: " + str2);
    }

    public void clearTimersActivity() {
        this.timersActivityName.clear();
        this.timersActivityValue.clear();
    }

    public void setTimersActivity() {
        if (TimersActivity.isAction) {
            return;
        }
        Intent intent = new Intent(this.activity, (Class<?>) TimersActivity.class);
        intent.putExtra(Intents.INTENT_SET_TIMERES, true);
        intent.putExtra(Intents.INTENT_ID_DEVICE, getHeaterIdSelectedDevice());
        for (int i = 0; i < this.timersActivityName.size(); i++) {
            if (i < this.timersActivityValue.size()) {
                intent.putExtra(this.timersActivityName.get(i), this.timersActivityValue.get(i));
                Log.i(TAG, "Timers, " + this.timersActivityName.get(i) + "=" + this.timersActivityValue.get(i));
            }
        }
        clearTimersActivity();
        if (TimersActivity.intentToPreferences(this.activity.getSharedPreferences(this.activity.getSharedPreferences(Terminal.APP_PREFERENCES, 0).getString(Preferences.KEY_SELECTED_DEVICE, Control.globalSelectedIdDevice), 0), intent.getExtras())) {
            return;
        }
        Log.e(TAG, "TimersActivity.intentToPreferences no result");
    }

    public void setTimersFragment() {
        if (TimersTabletFragment.isAction) {
            return;
        }
        Intent intent = new Intent(this.activity, (Class<?>) TimersTabletFragment.class);
        intent.putExtra(Intents.INTENT_SET_TIMERES, true);
        intent.putExtra(Intents.INTENT_ID_DEVICE, getHeaterIdSelectedDevice());
        for (int i = 0; i < this.timersActivityName.size(); i++) {
            if (i < this.timersActivityValue.size()) {
                intent.putExtra(this.timersActivityName.get(i), this.timersActivityValue.get(i));
                Log.i(TAG, "Timers, " + this.timersActivityName.get(i) + "=" + this.timersActivityValue.get(i));
            }
        }
        clearTimersActivity();
        if (TimersTabletFragment.bundleToPreferences(this.activity.getSharedPreferences(this.activity.getSharedPreferences(Terminal.APP_PREFERENCES, 0).getString(Preferences.KEY_SELECTED_DEVICE, Control.globalSelectedIdDevice), 0), intent.getExtras())) {
            return;
        }
        Log.e(TAG, "TimersTabletFragment.intentToPreferences no result");
    }

    public void checkTimersOn() {
        SharedPreferences sharedPreferences;
        if (this.listDrawer == null || this.activity == null) {
            return;
        }
        for (int i = 0; i < this.listDrawer.size(); i++) {
            if (this.listDrawer.get(i).heaterId != null) {
                if (this.listDrawer.get(i).heaterId.isEmpty()) {
                    sharedPreferences = this.activity.getSharedPreferences(this.listDrawer.get(i).id, 0);
                } else {
                    sharedPreferences = this.activity.getSharedPreferences(this.listDrawer.get(i).heaterId, 0);
                }
            } else {
                sharedPreferences = this.activity.getSharedPreferences(this.listDrawer.get(i).id, 0);
            }
            this.listDrawer.get(i).isTimersOn = TimersActivity.checkPreferences(sharedPreferences);
        }
    }

    public void updateTimerText() {
        Terminal terminal;
        if (TimersActivity.isAction || (terminal = this.terminal) == null || terminal.control == null) {
            return;
        }
        this.terminal.control.viewTimers(this.activity.getSharedPreferences(this.activity.getSharedPreferences(Terminal.APP_PREFERENCES, 0).getString(Preferences.KEY_SELECTED_DEVICE, Control.globalSelectedIdDevice), 0));
    }

    public int checkStoryFault() {
        Bundle extras;
        Intent intentPreferencesToIntent = DiagnosticActivity.preferencesToIntent(this.activity.getSharedPreferences(this.activity.getSharedPreferences(Terminal.APP_PREFERENCES, 0).getString(Preferences.KEY_SELECTED_DEVICE, Control.globalSelectedIdDevice), 0), false);
        if (intentPreferencesToIntent == null || (extras = intentPreferencesToIntent.getExtras()) == null) {
            return 0;
        }
        try {
            Calendar calendar = Calendar.getInstance();
            calendar.set(5, 1);
            long timeInMillis = calendar.getTimeInMillis() / 1000;
            long[] longArray = extras.getLongArray(Intents.INTENT_STORY_UNIX_ARRAY);
            if (longArray == null) {
                return 0;
            }
            int i = 0;
            for (long j : longArray) {
                try {
                    if (j >= timeInMillis) {
                        i++;
                    }
                } catch (Exception unused) {
                    return i;
                }
            }
            return i;
        } catch (Exception unused2) {
            return 0;
        }
    }

    public String getNameHeater(int i) {
        if (i == 1) {
            return this.activity.getString(R.string.nameHeater_1);
        }
        if (i == 2) {
            return this.activity.getString(R.string.nameHeater_2);
        }
        if (i == 3) {
            return this.activity.getString(R.string.nameHeater_3);
        }
        if (i == 4) {
            return this.activity.getString(R.string.nameHeater_4);
        }
        if (i == 5) {
            return this.activity.getString(R.string.nameHeater_5);
        }
        if (i == 6) {
            return this.activity.getString(R.string.nameHeater_6);
        }
        if (i == 7) {
            return this.activity.getString(R.string.nameHeater_7);
        }
        if (i == 8) {
            return this.activity.getString(R.string.nameHeater_8);
        }
        if (i == 9) {
            return this.activity.getString(R.string.nameHeater_9);
        }
        if (i == 10) {
            return this.activity.getString(R.string.nameHeater_10);
        }
        if (i == 11) {
            return this.activity.getString(R.string.nameHeater_11);
        }
        if (i == 12) {
            return this.activity.getString(R.string.nameHeater_12);
        }
        if (i == 13) {
            return this.activity.getString(R.string.nameHeater_13);
        }
        if (i == 14) {
            return this.activity.getString(R.string.nameHeater_14);
        }
        if (i == 15) {
            return this.activity.getString(R.string.nameHeater_15);
        }
        if (i == 16) {
            return this.activity.getString(R.string.nameHeater_16);
        }
        if (i == 17) {
            return this.activity.getString(R.string.nameHeater_17);
        }
        if (i == 18) {
            return this.activity.getString(R.string.nameHeater_18);
        }
        if (i == 19) {
            return this.activity.getString(R.string.nameHeater_19);
        }
        if (i == 20) {
            return this.activity.getString(R.string.nameHeater_20);
        }
        if (i == 21) {
            return this.activity.getString(R.string.nameHeater_21);
        }
        if (i == 22) {
            return this.activity.getString(R.string.nameHeater_22);
        }
        if (i == 23) {
            return this.activity.getString(R.string.nameHeater_23);
        }
        if (i == 24) {
            return this.activity.getString(R.string.nameHeater_24);
        }
        if (i == 25) {
            return this.activity.getString(R.string.nameHeater_25);
        }
        if (i == 26) {
            return this.activity.getString(R.string.nameHeater_26);
        }
        if (i == 27) {
            return this.activity.getString(R.string.nameHeater_27);
        }
        if (i == 28) {
            return this.activity.getString(R.string.nameHeater_28);
        }
        if (i == 29) {
            return this.activity.getString(R.string.nameHeater_29);
        }
        if (i == 30) {
            return this.activity.getString(R.string.nameHeater_30);
        }
        if (i == 31) {
            return this.activity.getString(R.string.nameHeater_31);
        }
        if (i == 32) {
            return this.activity.getString(R.string.nameHeater_32);
        }
        if (i == 33) {
            return this.activity.getString(R.string.nameHeater_33);
        }
        if (i == 34) {
            return this.activity.getString(R.string.nameHeater_34);
        }
        if (i == 35) {
            return this.activity.getString(R.string.nameHeater_35);
        }
        if (i == 2581) {
            return this.activity.getString(R.string.nameHeater_2581);
        }
        if (i == 2618) {
            return this.activity.getString(R.string.nameHeater_2618);
        }
        return "Unknown";
    }

    public int versionToTypeDevice(String str) {
        String[] strArrSplit = str.split("\\.");
        if (strArrSplit.length >= 4) {
            if (strArrSplit[0].equals("1")) {
                return 2;
            }
            if (strArrSplit[0].equals("2") || strArrSplit[0].equals("3")) {
                return 0;
            }
            if (strArrSplit[0].equals("4") || strArrSplit[0].equals("5")) {
                return 3;
            }
            if (strArrSplit[0].equals("6")) {
                return 1;
            }
            if (strArrSplit[0].equals("7") || strArrSplit[0].equals("8") || strArrSplit[0].equals("9")) {
                return 0;
            }
            if (strArrSplit[0].equals("10")) {
                return 1;
            }
            if (strArrSplit[0].equals("11") || strArrSplit[0].equals("12") || strArrSplit[0].equals("13") || strArrSplit[0].equals("14") || strArrSplit[0].equals("15") || strArrSplit[0].equals("16")) {
                return 0;
            }
            if (strArrSplit[0].equals("17")) {
                return 2;
            }
            if (strArrSplit[0].equals("18")) {
                return 0;
            }
            if (strArrSplit[0].equals("19") || strArrSplit[0].equals("20") || strArrSplit[0].equals("21")) {
                return 2;
            }
            if (strArrSplit[0].equals("22")) {
                return 3;
            }
            if (strArrSplit[0].equals("23") || strArrSplit[0].equals("24")) {
                return 1;
            }
            if (strArrSplit[0].equals("25")) {
                return 3;
            }
            if (strArrSplit[0].equals("26")) {
                return -1;
            }
            if (strArrSplit[0].equals("27")) {
                return 1;
            }
            if (strArrSplit[0].equals("28")) {
                return -1;
            }
            if (strArrSplit[0].equals("29")) {
                return 1;
            }
            if (strArrSplit[0].equals("30")) {
                return 0;
            }
            if (strArrSplit[0].equals("31")) {
                return 2;
            }
            if (strArrSplit[0].equals("32")) {
                return 3;
            }
            if (strArrSplit[0].equals("33")) {
                return 0;
            }
            if (strArrSplit[0].equals("34") || strArrSplit[0].equals("35")) {
                return 4;
            }
            if (strArrSplit[0].equals("2581") || strArrSplit[0].equals("2618")) {
                return 0;
            }
        }
        return -1;
    }

    public int versionToTypeDevice(Integer num) {
        if (num.intValue() == 1) {
            return 2;
        }
        if (num.intValue() == 2 || num.intValue() == 3) {
            return 0;
        }
        if (num.intValue() == 4 || num.intValue() == 5) {
            return 3;
        }
        if (num.intValue() == 6) {
            return 1;
        }
        if (num.intValue() == 7 || num.intValue() == 8 || num.intValue() == 9) {
            return 0;
        }
        if (num.intValue() == 10) {
            return 1;
        }
        if (num.intValue() == 11 || num.intValue() == 12 || num.intValue() == 13 || num.intValue() == 14 || num.intValue() == 15 || num.intValue() == 16) {
            return 0;
        }
        if (num.intValue() == 17) {
            return 2;
        }
        if (num.intValue() == 18) {
            return 0;
        }
        if (num.intValue() == 19 || num.intValue() == 20 || num.intValue() == 21) {
            return 2;
        }
        if (num.intValue() == 22) {
            return 3;
        }
        if (num.intValue() == 23 || num.intValue() == 24) {
            return 1;
        }
        if (num.intValue() == 25) {
            return 3;
        }
        if (num.intValue() == 26) {
            return -1;
        }
        if (num.intValue() == 27) {
            return 1;
        }
        if (num.intValue() == 28) {
            return -1;
        }
        if (num.intValue() == 29) {
            return 1;
        }
        if (num.intValue() == 30) {
            return 0;
        }
        if (num.intValue() == 31) {
            return 2;
        }
        if (num.intValue() == 32) {
            return 3;
        }
        if (num.intValue() == 33) {
            return 0;
        }
        if (num.intValue() == 34 || num.intValue() == 35) {
            return 4;
        }
        return (num.intValue() == 2581 || num.intValue() == 2618) ? 0 : -1;
    }

    public String getNameSelectedDevice() {
        int i = this.listDrawerPosition;
        return (i < 0 || i >= this.listDrawer.size()) ? "" : this.listDrawer.get(this.listDrawerPosition).name;
    }

    public int getTypeSelectedDevice() {
        int i = this.listDrawerPosition;
        int i2 = (i < 0 || i >= this.listDrawer.size()) ? 0 : this.listDrawer.get(this.listDrawerPosition).type;
        Log.i(TAG, "getTypeSelectedDevice: " + i2);
        return i2;
    }

    public String getIdSelectedDevice() {
        int i = this.listDrawerPosition;
        String str = "";
        if (i >= 0 && i < this.listDrawer.size()) {
            try {
                String str2 = this.listDrawer.get(this.listDrawerPosition).heaterId;
                if (str2 != null) {
                    str = str2;
                }
                if (str.length() < 3) {
                    str = this.listDrawer.get(this.listDrawerPosition).id;
                }
            } catch (Exception e) {
                Log.e(TAG, "getIdSelectedDevice exception: " + e);
            }
        }
        Log.i(TAG, "getIdSelectedDevice: " + str);
        if (!str.isEmpty()) {
            Control.globalSelectedIdDevice = str;
        }
        return str;
    }

    public String getHeaterIdSelectedDevice() {
        int i = this.listDrawerPosition;
        return (i < 0 || i >= this.listDrawer.size()) ? "" : this.listDrawer.get(this.listDrawerPosition).heaterId;
    }

    private String getNameDevice(StringBuilder sb, int i) {
        if (sb == null || sb.length() < 2) {
            Log.w(TAG, "getNameDevice: name is null or too short: " + ((Object) sb));
            return "Unknown";
        }
        for (int i2 = 0; i2 < this.devicesLength; i2++) {
            if (this.devicesId[i2].equals(sb.toString())) {
                return this.devicesName[i2];
            }
        }
        Log.i(TAG, "WHAT IS NAME: " + ((Object) sb));
        Log.i(TAG, "WHAT IS HEATER TYPE: " + i);
        if (sb.charAt(0) == 'A') {
            if (sb.charAt(1) == 'A') {
                return "Autoterm PU";
            }
            if (sb.charAt(1) == 'B') {
                return "Camper PU";
            }
            if (sb.charAt(1) == 'C') {
                if (i == 0) {
                    return "Adapter";
                }
                return getNameHeater(i);
            }
        } else if (sb.charAt(0) == 'B') {
            if (sb.charAt(1) == 'A') {
                return "Modem ECO";
            }
        } else if (sb.charAt(0) == 'F') {
            if (sb.charAt(1) == 'C') {
                return "Adapter bootloader";
            }
        } else if (sb.charAt(0) == 'D' && sb.charAt(1) == 'C') {
            if (i == 0 || i == 86) {
                return "Autoterm DF";
            }
            return getNameHeater(i);
        }
        return "Unknown";
    }

    private int getTypeDevice(StringBuilder sb) {
        if (sb == null || sb.length() < 2) {
            Log.w(TAG, "getTypeDevice: name is null or too short: " + ((Object) sb));
            return 255;
        }
        if (sb.charAt(0) == 'A') {
            if (sb.charAt(1) == 'A') {
                Log.i(TAG, "typeProtocol:0");
                return 0;
            }
            if (sb.charAt(1) == 'B') {
                Log.i(TAG, "typeProtocol:1");
                return 1;
            }
            if (sb.charAt(1) == 'C') {
                Log.i(TAG, "typeProtocol:2");
                return 2;
            }
        } else {
            if (sb.charAt(0) == 'B') {
                if (sb.charAt(1) != 'A') {
                    return 1;
                }
                Log.i(TAG, "typeProtocol:3");
                return 3;
            }
            if (sb.charAt(0) == 'D') {
                if (sb.charAt(1) != 'C') {
                    return 1;
                }
                Log.i(TAG, "typeProtocol:2");
                return 2;
            }
            if (sb.charAt(0) == 'F') {
                if (sb.charAt(1) == 'C') {
                    Log.i(TAG, "typeProtocol:4");
                    return 4;
                }
            } else {
                Log.i(TAG, "typeProtocol:255");
                return 255;
            }
        }
        Log.i(TAG, "typeProtocol:255");
        return 255;
    }

    public void checkScanPermissions() {
        int iCheckSelfPermission = ActivityCompat.checkSelfPermission(this.activity, "android.permission.BLUETOOTH_SCAN");
        int iCheckSelfPermission2 = ActivityCompat.checkSelfPermission(this.activity, "android.permission.BLUETOOTH_CONNECT");
        int iCheckSelfPermission3 = ActivityCompat.checkSelfPermission(this.activity, "android.permission.ACCESS_FINE_LOCATION");
        if (iCheckSelfPermission != 0) {
            ActivityCompat.requestPermissions(this.activity, PERMISSIONS_LOCATION, 1);
        } else if (iCheckSelfPermission2 != 0) {
            ActivityCompat.requestPermissions(this.activity, PERMISSIONS_LOCATION, 1);
        } else if (iCheckSelfPermission3 != 0) {
            ActivityCompat.requestPermissions(this.activity, PERMISSIONS_LOCATION, 1);
        }
    }

    public void startScanWithoutLocation() {
        scanHandler();
    }

    public void stopScanWithoutLocation() {
        Timer timer = this.scanTimer;
        if (timer != null) {
            timer.cancel();
        }
    }

    private void scanHandler() {
        this.counterScanHandler = 100;
        Timer timer = this.scanTimer;
        if (timer != null) {
            timer.cancel();
        }
        Timer timer2 = new Timer();
        this.scanTimer = timer2;
        timer2.schedule(new TimerTask() { // from class: com.ddinform.advers.bluetooth.Devices.4
            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                if (Devices.this.counterScanHandler > 0) {
                    Devices.this.counterScanHandler--;
                    NewProtocol newProtocol = new NewProtocol(new boolean[]{false, false, false}, new int[]{1, 1, 1}, new int[]{41, 42, 43}, new long[]{0, 0, 0});
                    newProtocol.valToPacket();
                    for (int i = 0; i < Devices.this.listDrawer.size(); i++) {
                        String str = Devices.this.listDrawer.get(i).id;
                        Log.i("TestBleLocation: ", "id=" + str);
                        UUID uuidFromString = UUID.fromString("00001101-0000-1000-8000-00805F9B34FB");
                        BluetoothDevice remoteDevice = BluetoothAdapter.getDefaultAdapter().getRemoteDevice(str);
                        if (ActivityCompat.checkSelfPermission(Devices.this.activity, "android.permission.BLUETOOTH_CONNECT") != 0 && Build.VERSION.SDK_INT >= 31) {
                            ActivityCompat.requestPermissions(Devices.this.activity, new String[]{"android.permission.BLUETOOTH_CONNECT"}, 101);
                        }
                        try {
                            BluetoothSocket bluetoothSocketCreateRfcommSocketToServiceRecord = remoteDevice.createRfcommSocketToServiceRecord(uuidFromString);
                            Log.i("TestBleLocation: ", "socketToServiceRecord=" + bluetoothSocketCreateRfcommSocketToServiceRecord.toString());
                            if (ActivityCompat.checkSelfPermission(Devices.this.activity, "android.permission.BLUETOOTH_CONNECT") != 0 && Build.VERSION.SDK_INT >= 31) {
                                ActivityCompat.requestPermissions(Devices.this.activity, new String[]{"android.permission.BLUETOOTH_CONNECT"}, 101);
                            }
                            try {
                                bluetoothSocketCreateRfcommSocketToServiceRecord.connect();
                                try {
                                    DataOutputStream dataOutputStream = new DataOutputStream(bluetoothSocketCreateRfcommSocketToServiceRecord.getOutputStream());
                                    try {
                                        dataOutputStream.write(newProtocol.packet);
                                        try {
                                            dataOutputStream.flush();
                                            try {
                                                Thread.sleep(1000L);
                                                try {
                                                    dataOutputStream.close();
                                                    try {
                                                        bluetoothSocketCreateRfcommSocketToServiceRecord.close();
                                                    } catch (IOException e) {
                                                        Log.e("TestBleLocation: ", "socketToServiceRecord close");
                                                        throw new RuntimeException(e);
                                                    }
                                                } catch (IOException e2) {
                                                    Log.e("TestBleLocation: ", "dataOutputStream close");
                                                    throw new RuntimeException(e2);
                                                }
                                            } catch (InterruptedException e3) {
                                                Log.e("TestBleLocation: ", "Thread.sleep");
                                                throw new RuntimeException(e3);
                                            }
                                        } catch (IOException e4) {
                                            Log.e("TestBleLocation: ", "DataOutputStream flush");
                                            throw new RuntimeException(e4);
                                        }
                                    } catch (IOException e5) {
                                        Log.e("TestBleLocation: ", "DataOutputStream write");
                                        throw new RuntimeException(e5);
                                    }
                                } catch (IOException e6) {
                                    Log.e("TestBleLocation: ", "DataOutputStream create");
                                    throw new RuntimeException(e6);
                                }
                            } catch (IOException unused) {
                                Log.e("TestBleLocation: ", "socketToServiceRecord.connect");
                            }
                        } catch (IOException e7) {
                            Log.e("TestBleLocation: ", "remoteDevice.createRfcommSocketToServiceRecord");
                            throw new RuntimeException(e7);
                        }
                    }
                    return;
                }
                Devices.this.stopScanWithoutLocation();
            }
        }, 100L, 100L);
    }

    /* JADX WARN: Type inference failed for: r1v17, types: [com.ddinform.advers.bluetooth.Devices$5] */
    public void startScan() {
        boolean zIsProviderEnabled;
        final BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
        if (defaultAdapter.isEnabled() && this.scanState == ScanState.NONE) {
            this.scanState = ScanState.LESCAN;
            if (this.activity.checkSelfPermission("android.permission.ACCESS_FINE_LOCATION") != 0) {
                this.scanState = ScanState.NONE;
                if (this.activity.getSharedPreferences("user", 0).getBoolean(Preferences.KEY_BLE_DEVICE, false)) {
                    AlertDialog.Builder builder = new AlertDialog.Builder(this.activity);
                    builder.setTitle(R.string.location_permission_title);
                    builder.setMessage(R.string.location_permission_message);
                    builder.setPositiveButton(android.R.string.ok, new DialogInterface.OnClickListener() { // from class: com.ddinform.advers.bluetooth.Devices$$ExternalSyntheticLambda2
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i) {
                            this.f$0.m645lambda$startScan$7$comddinformadversbluetoothDevices(dialogInterface, i);
                        }
                    });
                    builder.setCancelable(false);
                    builder.show();
                    return;
                }
            }
            LocationManager locationManager = (LocationManager) this.activity.getSystemService("location");
            try {
                zIsProviderEnabled = locationManager.isProviderEnabled("gps");
            } catch (Exception unused) {
                zIsProviderEnabled = false;
            }
            try {
                zIsProviderEnabled |= locationManager.isProviderEnabled("network");
            } catch (Exception unused2) {
            }
            if (!zIsProviderEnabled) {
                this.scanState = ScanState.DISCOVERY;
            }
            setListDevicesOffline();
            viewDeviceList();
            if (this.scanState == ScanState.LESCAN) {
                Log.i(TAG, "scanState: ScanState.LESCAN");
                this.leScanStopHandler.postDelayed(new Devices$$ExternalSyntheticLambda11(this), 10000L);
                new AsyncTask<Void, Void, Void>() { // from class: com.ddinform.advers.bluetooth.Devices.5
                    /* JADX INFO: Access modifiers changed from: protected */
                    @Override // android.os.AsyncTask
                    public Void doInBackground(Void[] voidArr) {
                        try {
                            defaultAdapter.startLeScan(null, Devices.this.leScanCallback);
                        } catch (SecurityException e) {
                            Log.e(Devices.TAG, "SecurityException on startLeScan: " + e.getMessage());
                        }
                        return null;
                    }
                }.execute(new Void[0]);
                return;
            }
            Log.i(TAG, "scanState: UNKNOWN");
            if (ContextCompat.checkSelfPermission(this.activity, "android.permission.BLUETOOTH_SCAN") != 0 || Build.VERSION.SDK_INT < 31) {
                return;
            }
            ActivityCompat.requestPermissions(this.activity, new String[]{"android.permission.BLUETOOTH_SCAN"}, 101);
            try {
                defaultAdapter.startDiscovery();
            } catch (SecurityException e) {
                Log.e(TAG, "SecurityException on startDiscovery: " + e.getMessage());
            }
        }
    }

    /* JADX INFO: renamed from: lambda$startScan$7$com-ddinform-advers-bluetooth-Devices, reason: not valid java name */
    /* synthetic */ void m645lambda$startScan$7$comddinformadversbluetoothDevices(DialogInterface dialogInterface, int i) {
        checkScanPermissions();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: updateScan, reason: merged with bridge method [inline-methods] */
    public void m642lambda$new$0$comddinformadversbluetoothDevices(BluetoothDevice bluetoothDevice, int i, byte[] bArr) {
        int i2 = 0;
        if (!this.activity.getSharedPreferences("user", 0).getBoolean(Preferences.KEY_BLE_DEVICE, false) || this.scanState == ScanState.NONE) {
            return;
        }
        if (bArr == null || bArr.length < 25) {
            Log.w(TAG, "updateScan: scanRecord is null or too short, skipping");
            return;
        }
        String name = bluetoothDevice.getName();
        String alias = Build.VERSION.SDK_INT >= 30 ? bluetoothDevice.getAlias() : null;
        if (bArr[5] != 65 || bArr[6] != 117) {
            if (name == null) {
                return;
            }
            if (!name.equals("Autoterm PU ") && !name.equals("Autoterm")) {
                return;
            }
        }
        String[] strArrSplit = bluetoothDevice.getAddress().split(":");
        StringBuilder sb = new StringBuilder("        ");
        String address = bluetoothDevice.getAddress();
        Log.i(TAG, "AUTOCONNECT NAME DEVICE: " + alias);
        boolean[] zArr = new boolean[48];
        int i3 = 0;
        for (int i4 = 6; i3 < i4; i4 = 6) {
            for (int i5 = i2; i5 < 8; i5++) {
                zArr[(i3 * 8) + i5] = (Integer.valueOf(strArrSplit[5 - i3], 16).intValue() & (128 >> i5)) != 0;
            }
            i3++;
            i2 = 0;
        }
        for (int i6 = 0; i6 < 8; i6++) {
            int i7 = 0;
            for (int i8 = 0; i8 < 6; i8++) {
                if (zArr[(i6 * 6) + i8]) {
                    i7 += 32 >> i8;
                }
            }
            sb.setCharAt(i6, (char) (i7 + 32));
        }
        int i9 = 0;
        while (true) {
            if (i9 >= this.listDrawer.size()) {
                i9 = -1;
                break;
            } else if (this.listDrawer.get(i9).id != null && this.listDrawer.get(i9).id.equals(address)) {
                break;
            } else {
                i9++;
            }
        }
        String nameDevice = getNameDevice(sb, bArr[18]);
        Log.i(TAG, "heaterType: " + ((int) bArr[18]));
        Log.i(TAG, "heaterName: " + ((Object) sb));
        float f = ((float) (bArr[23] + (bArr[24] << 8))) / 10.0f;
        if (i9 >= 0) {
            Log.i(TAG, "RSSI CURRENT: " + i + " AND POSITION: " + i9);
            this.listDrawer.get(i9).device = bluetoothDevice;
            this.listDrawer.get(i9).isOnlineBle = true;
            this.listDrawer.get(i9).rssi = i;
            Control.currentRSSI = i;
            Log.i(TAG, "Control.currentRSSI: " + Control.currentRSSI);
            if (f > 5.0f && f < 50.0f) {
                this.listDrawer.get(i9).heaterType = bArr[18];
                this.listDrawer.get(i9).heaterMode = bArr[19];
                this.listDrawer.get(i9).heaterFault = bArr[20];
                this.listDrawer.get(i9).heaterTemperature1 = bArr[22];
                this.listDrawer.get(i9).heaterTemperature2 = bArr[21];
                this.listDrawer.get(i9).heaterVoltage = (bArr[23] + (bArr[24] << 8)) / 10.0f;
            } else {
                this.listDrawer.get(i9).heaterTemperature1 = -127;
                this.listDrawer.get(i9).heaterTemperature2 = -127;
            }
            Log.i(TAG, "listDrawer[" + i9 + "] set: " + bluetoothDevice.getAddress() + ", rssi:" + i);
        } else if (this.isSearchNewDevice) {
            Log.i(TAG, "listDrawer add: " + bluetoothDevice.getAddress());
            ListDrawer listDrawer = new ListDrawer();
            listDrawer.device = bluetoothDevice;
            listDrawer.id = address;
            listDrawer.name = nameDevice;
            listDrawer.address = bluetoothDevice.getAddress();
            listDrawer.heaterControlDevice = "BLE";
            SharedPreferences.Editor editorEdit = this.activity.getSharedPreferences("user", 0).edit();
            editorEdit.putBoolean(Preferences.KEY_MODEM_ECO_DEVICE, false);
            editorEdit.putBoolean(Preferences.KEY_BLE_DEVICE, true);
            editorEdit.putBoolean(Preferences.KEY_MODEM_DRAGONFLY, false);
            editorEdit.apply();
            listDrawer.isNewDevice = true;
            listDrawer.isOnlineBle = true;
            listDrawer.type = getTypeDevice(sb);
            listDrawer.rssi = i;
            if (f > 5.0f && f < 50.0f) {
                listDrawer.heaterType = bArr[18];
                listDrawer.heaterMode = bArr[19];
                listDrawer.heaterFault = bArr[20];
                listDrawer.heaterTemperature1 = bArr[22];
                listDrawer.heaterTemperature2 = bArr[21];
                listDrawer.heaterVoltage = (bArr[23] + (bArr[24] << 8)) / 10.0f;
            } else {
                listDrawer.heaterTemperature1 = -127;
                listDrawer.heaterTemperature2 = -127;
            }
            this.listDrawer.add(listDrawer);
            this.listDrawer.size();
            DevicesAdapter devicesAdapter = new DevicesAdapter(this.listDrawer.size(), this.activity, this, this.isContrast);
            this.numberedAdapter = devicesAdapter;
            this.mDrawerList.setAdapter(devicesAdapter);
        }
        SimpleAdapter simpleAdapter = this.adapterList;
        if (simpleAdapter == null) {
            return;
        }
        simpleAdapter.notifyDataSetChanged();
    }

    public void stopScan() {
        if (!this.activity.getSharedPreferences("user", 0).getBoolean(Preferences.KEY_BLE_DEVICE, false) || this.scanState == ScanState.NONE) {
            return;
        }
        try {
            int iOrdinal = this.scanState.ordinal();
            if (iOrdinal == 1) {
                this.leScanStopHandler.removeCallbacks(new Devices$$ExternalSyntheticLambda11(this));
                this.bluetoothAdapter.stopLeScan(this.leScanCallback);
            } else if (iOrdinal == 2) {
                this.bluetoothAdapter.cancelDiscovery();
            }
        } catch (SecurityException e) {
            Log.e(TAG, "SecurityException on stopScan: " + e.getMessage());
        }
        this.scanState = ScanState.NONE;
    }

    public BluetoothAdapter getBluetoothAdapter() {
        return this.bluetoothAdapter;
    }

    public void saveDevices() {
        SharedPreferences sharedPreferences = this.activity.getSharedPreferences("user", 0);
        for (int i = 0; i < 10; i++) {
            SharedPreferences sharedPreferences2 = this.activity.getSharedPreferences(Terminal.APP_PREFERENCES, 0);
            SharedPreferences.Editor editorEdit = sharedPreferences2.edit();
            editorEdit.putString(Preferences.KEY_DEVICES_ADDRESS + i, this.devicesAddress[i]);
            editorEdit.putString(Preferences.KEY_DEVICES_ID + i, this.devicesId[i]);
            editorEdit.putString(Preferences.KEY_DEVICES_HEATER_ID + i, this.devicesHeaterId[i]);
            editorEdit.apply();
            if (sharedPreferences.getBoolean(Preferences.KEY_BLE_DEVICE, false)) {
                if (!Objects.equals(this.devicesId[i], "")) {
                    Control.globalSelectedIdDevice = this.devicesId[i];
                    SharedPreferences.Editor editorEdit2 = this.activity.getSharedPreferences(Terminal.APP_PREFERENCES, 0).edit();
                    editorEdit2.putString(Preferences.KEY_SELECTED_DEVICE, this.devicesId[i]);
                    editorEdit2.apply();
                    StringBuilder sb = new StringBuilder("TESTER_8 CHECK SAVING ID: ");
                    sb.append(sharedPreferences2.getString(Preferences.KEY_DEVICES_ID + i, ""));
                    Log.i(TAG, sb.toString());
                }
                if (this.devicesType[i] == 0) {
                    SharedPreferences.Editor editorEdit3 = MyApplication.getAppContext().getSharedPreferences("user", 0).edit();
                    editorEdit3.putBoolean(Preferences.KEY_USER_SAVED_PU_28, true);
                    editorEdit3.apply();
                    Log.i(TAG, "saveNewDevice PU 28 SAVED");
                }
            }
            String str = this.devicesName[i];
            if (str != null && !str.isEmpty()) {
                Log.i(TAG, "TESTER_8 saveDevices() devicesAddress[" + i + "]: " + this.devicesAddress[i]);
                Log.i(TAG, "TESTER_8 saveDevices() devicesId[" + i + "]: " + this.devicesId[i]);
                Log.i(TAG, "TESTER_8 saveDevices() devicesHeaterId[" + i + "]: " + this.devicesHeaterId[i]);
                Log.i(TAG, "TESTER_8 saveDevices() devicesName[" + i + "]: " + this.devicesName[i]);
                Log.i(TAG, "TESTER_8 saveDevices() devicesController[" + i + "]: " + this.devicesController[i]);
                Log.i(TAG, "TESTER_8 saveDevices() devicesType[" + i + "]: " + this.devicesType[i]);
            }
            SharedPreferences.Editor editorEdit4 = this.activity.getSharedPreferences(Terminal.APP_PREFERENCES, 0).edit();
            editorEdit4.putString(Preferences.KEY_DEVICES_NAME + i, this.devicesName[i]);
            editorEdit4.putString(Preferences.KEY_DEVICES_CONTROLLER + i, this.devicesController[i]);
            editorEdit4.putInt(Preferences.KEY_DEVICES_TYPE + i, this.devicesType[i]);
            editorEdit4.apply();
            SharedPreferences.Editor editorEdit5 = this.activity.getSharedPreferences("user", 0).edit();
            editorEdit5.putBoolean(Preferences.KEY_HAS_SAVED_CONNECTION, true);
            editorEdit5.apply();
            StringBuilder sb2 = new StringBuilder();
            for (int i2 = 0; i2 < 8; i2++) {
                if (Control.isPu28Protocol1) {
                    sb2.append((int) ((byte) this.devicesKey[i][i2]));
                } else {
                    sb2.append(this.devicesKey[i][i2]);
                }
                if (i2 < 7) {
                    sb2.append(',');
                }
            }
            if (!sb2.toString().equals("255,255,255,255,0,0,0,0") && !sb2.toString().equals("-1,-1,-1,-1,-1,-1,-1,-1") && !sb2.toString().equals("0,0,0,0,0,0,0,0") && !sb2.toString().equals("255,255,255,255,9,0,0,10")) {
                SharedPreferences.Editor editorEdit6 = this.activity.getSharedPreferences(Terminal.APP_PREFERENCES, 0).edit();
                editorEdit6.putString(Preferences.KEY_DEVICES_KEY + i, sb2.toString());
                editorEdit6.apply();
                Log.i(TAG, "TESTER_8 saveDevices() DEVICES_KEY: " + ((Object) sb2));
                if (Control.isPu28Protocol1) {
                    String[] strArrSplit = sb2.toString().split(",");
                    int[] iArr = new int[strArrSplit.length];
                    for (int i3 = 0; i3 < strArrSplit.length; i3++) {
                        iArr[i3] = Integer.parseInt(strArrSplit[i3].trim());
                    }
                    Log.i(TAG, "SAVED KEY VALUES: " + Arrays.toString(iArr));
                    SharedPreferences.Editor editorEdit7 = this.activity.getSharedPreferences("PU28", 0).edit();
                    editorEdit7.putString(Preferences.KEY_DEVICES_PU_28_KEY_1, String.valueOf(iArr[0]));
                    editorEdit7.putString(Preferences.KEY_DEVICES_PU_28_KEY_2, String.valueOf(iArr[1]));
                    editorEdit7.putString(Preferences.KEY_DEVICES_PU_28_KEY_3, String.valueOf(iArr[2]));
                    editorEdit7.putString(Preferences.KEY_DEVICES_PU_28_KEY_4, String.valueOf(iArr[3]));
                    editorEdit7.putString(Preferences.KEY_DEVICES_PU_28_KEY_5, String.valueOf(iArr[4]));
                    editorEdit7.putString(Preferences.KEY_DEVICES_PU_28_KEY_6, String.valueOf(iArr[5]));
                    editorEdit7.putString(Preferences.KEY_DEVICES_PU_28_KEY_7, String.valueOf(iArr[6]));
                    editorEdit7.putString(Preferences.KEY_DEVICES_PU_28_KEY_8, String.valueOf(iArr[7]));
                    editorEdit7.apply();
                }
            }
        }
    }

    public boolean saveHeaterIdDevice() {
        int i = this.listDrawerPosition;
        if (i >= 0 && i < this.listDrawer.size()) {
            for (int i2 = 0; i2 < this.devicesLength; i2++) {
                if (this.devicesId[i2].equals(this.listDrawer.get(this.listDrawerPosition).id)) {
                    this.devicesHeaterId[i2] = this.listDrawer.get(this.listDrawerPosition).heaterId;
                    saveDevices();
                    return true;
                }
            }
        }
        return false;
    }

    public boolean saveNameDevice() {
        int i = this.listDrawerPosition;
        if (i >= 0 && i < this.listDrawer.size()) {
            for (int i2 = 0; i2 < this.devicesLength; i2++) {
                if (this.devicesId[i2].equals(this.listDrawer.get(this.listDrawerPosition).id)) {
                    this.devicesName[i2] = this.listDrawer.get(this.listDrawerPosition).name;
                    saveDevices();
                    return true;
                }
            }
        }
        return false;
    }

    public boolean saveNewDevice() {
        int i = this.listDrawerPosition;
        if (i >= 0 && i < this.listDrawer.size()) {
            for (int i2 = 0; i2 < this.devicesLength; i2++) {
                if (this.devicesId[i2].equals(this.listDrawer.get(this.listDrawerPosition).id)) {
                    return false;
                }
            }
            for (int i3 = 0; i3 < this.devicesLength; i3++) {
                if (this.devicesId[i3].length() == 0) {
                    this.devicesAddress[i3] = this.listDrawer.get(this.listDrawerPosition).address;
                    this.devicesId[i3] = this.listDrawer.get(this.listDrawerPosition).id;
                    this.devicesHeaterId[i3] = this.listDrawer.get(this.listDrawerPosition).heaterId;
                    this.devicesName[i3] = this.listDrawer.get(this.listDrawerPosition).name;
                    this.devicesController[i3] = this.listDrawer.get(this.listDrawerPosition).heaterControlDevice;
                    this.devicesType[i3] = this.listDrawer.get(this.listDrawerPosition).type;
                    saveDevices();
                    return true;
                }
            }
        }
        return false;
    }

    public boolean saveKeyDevice(int[] iArr) {
        int i = this.listDrawerPosition;
        if (i >= 0 && i < this.listDrawer.size()) {
            int i2 = 0;
            while (true) {
                String[] strArr = this.devicesId;
                if (i2 < strArr.length) {
                    if (strArr[i2].equals(this.listDrawer.get(this.listDrawerPosition).id)) {
                        int[] iArr2 = this.devicesKey[i2];
                        System.arraycopy(iArr, 0, iArr2, 0, iArr2.length);
                        saveDevices();
                        return true;
                    }
                    i2++;
                } else {
                    for (int i3 = 0; i3 < this.devicesLength; i3++) {
                        if (this.devicesId[i3].length() == 0) {
                            this.devicesAddress[i3] = this.listDrawer.get(this.listDrawerPosition).address;
                            this.devicesId[i3] = this.listDrawer.get(this.listDrawerPosition).id;
                            this.devicesHeaterId[i3] = this.listDrawer.get(this.listDrawerPosition).heaterId;
                            this.devicesName[i3] = this.listDrawer.get(this.listDrawerPosition).name;
                            this.devicesController[i3] = this.listDrawer.get(this.listDrawerPosition).heaterControlDevice;
                            this.devicesType[i3] = this.listDrawer.get(this.listDrawerPosition).type;
                            int[] iArr3 = this.devicesKey[i3];
                            System.arraycopy(iArr, 0, iArr3, 0, iArr3.length);
                            Control.isChangedSavedDevice = false;
                            saveDevices();
                            return true;
                        }
                    }
                    break;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:13:0x00cc  */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v18 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8, types: [boolean, int] */
    public void addDevice() {
        boolean z;
        ?? r6;
        Log.i(TAG, "listDrawer addDevice");
        ListDrawer listDrawer = new ListDrawer();
        listDrawer.device = null;
        SharedPreferences sharedPreferences = this.activity.getSharedPreferences("user", 0);
        boolean z2 = sharedPreferences.getBoolean(Preferences.KEY_MODEM_DRAGONFLY, false);
        boolean z3 = sharedPreferences.getBoolean(Preferences.KEY_MODEM_ECO_DEVICE, false);
        if (z2) {
            listDrawer.id = String.valueOf(this.activity.getSharedPreferences(Terminal.APP_PREFERENCES, 0).getString(Preferences.KEY_SELECTED_DEVICE, Control.globalSelectedIdDevice));
        } else {
            listDrawer.id = String.valueOf(Control.globalEcoSerialNumber);
            listDrawer.heaterId = String.valueOf(Control.globalEcoSerialNumber);
        }
        Log.i(TAG, "addDevice ID: " + listDrawer.id);
        Log.i(TAG, "addDevice HEATER ID: " + listDrawer.id);
        this.listDrawerPosition = 0;
        SharedPreferences sharedPreferences2 = this.activity.getSharedPreferences(this.activity.getSharedPreferences(Terminal.APP_PREFERENCES, 0).getString(Preferences.KEY_SELECTED_DEVICE, Control.globalSelectedIdDevice), 0);
        String string = sharedPreferences2.getString(Preferences.KEY_HEATER_INFO_PRODUCT_TYPE, Control.globalInstallationProduct);
        String string2 = sharedPreferences2.getString(Preferences.KEY_HEATER_INFO_INSTALLATION, null);
        String string3 = sharedPreferences2.getString(Preferences.KEY_HEATER_INFO_VEHICLE_MARK, Control.globalInstallationVehicleMark);
        String string4 = sharedPreferences2.getString(Preferences.KEY_HEATER_INFO_VEHICLE_MODEL, Control.globalInstallationVehicleModel);
        String string5 = sharedPreferences2.getString(Preferences.KEY_SAVED_SPACE_NUMBER, "");
        String string6 = sharedPreferences2.getString(Preferences.KEY_SAVED_BOAT_NUMBER, "");
        if (z3) {
            int i = 0;
            for (String str : this.devicesName) {
                Log.i(TAG, "ORIG ITEM: " + str);
                if (str.contains("Модем ECO")) {
                    i++;
                }
            }
            z = true;
            listDrawer.name = this.activity.getResources().getString(R.string.auth_modem_eco_type) + " " + (i + 1);
        } else {
            if (string2 == null) {
                listDrawer.name = string;
            } else {
                string2.hashCode();
                switch (string2) {
                    case "car":
                        listDrawer.name = string3 + " " + string4;
                        break;
                    case "boat":
                        listDrawer.name = this.activity.getResources().getString(R.string.installation_type_value_space) + " " + string6;
                        break;
                    case "space":
                        listDrawer.name = this.activity.getResources().getString(R.string.installation_type_value_space) + " " + string5;
                        break;
                }
            }
            z = true;
        }
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        if (z2) {
            listDrawer.address = "1:1:1:1";
            listDrawer.heaterControlDevice = "DragonFly";
            r6 = 0;
            editorEdit.putBoolean(Preferences.KEY_MODEM_ECO_DEVICE, false);
            editorEdit.putBoolean(Preferences.KEY_BLE_DEVICE, false);
            editorEdit.putBoolean(Preferences.KEY_MODEM_DRAGONFLY, z);
        } else {
            boolean z4 = z;
            r6 = 0;
            r6 = 0;
            if (z3) {
                listDrawer.address = "0:0:0:0";
                listDrawer.heaterControlDevice = "ECO";
                editorEdit.putBoolean(Preferences.KEY_MODEM_ECO_DEVICE, z4);
                editorEdit.putBoolean(Preferences.KEY_BLE_DEVICE, false);
                editorEdit.putBoolean(Preferences.KEY_MODEM_DRAGONFLY, false);
            }
        }
        editorEdit.apply();
        listDrawer.isNewDevice = r6;
        listDrawer.isOnlineBle = r6;
        listDrawer.type = -1;
        listDrawer.rssi = -1;
        listDrawer.heaterType = 6;
        listDrawer.heaterMode = r6;
        listDrawer.heaterFault = r6;
        listDrawer.heaterTemperature1 = -127;
        listDrawer.heaterTemperature2 = -127;
        listDrawer.heaterVoltage = 0.0f;
        this.listDrawer.add(listDrawer);
        DevicesAdapter devicesAdapter = new DevicesAdapter(this.listDrawer.size(), this.activity, this, this.isContrast);
        this.numberedAdapter = devicesAdapter;
        this.mDrawerList.setAdapter(devicesAdapter);
        int size = this.listDrawer.size() - 1;
        if (size >= 0) {
            for (int i2 = 0; i2 < this.devicesLength; i2++) {
                String str2 = this.devicesId[i2];
                if (str2 == null || str2.isEmpty()) {
                    this.devicesAddress[i2] = this.listDrawer.get(size).address;
                    this.devicesId[i2] = this.listDrawer.get(size).id;
                    this.devicesHeaterId[i2] = this.listDrawer.get(size).heaterId;
                    this.devicesName[i2] = this.listDrawer.get(size).name;
                    this.devicesController[i2] = this.listDrawer.get(size).heaterControlDevice;
                    this.devicesType[i2] = this.listDrawer.get(size).type;
                    Log.i(TAG, "TESTER_8 addDevice() devicesAddress[" + i2 + "]: " + this.devicesAddress[i2]);
                    Log.i(TAG, "TESTER_8 addDevice() devicesId[" + i2 + "]: " + this.devicesId[i2]);
                    Log.i(TAG, "TESTER_8 addDevice() devicesHeaterId[" + i2 + "]: " + this.devicesHeaterId[i2]);
                    Log.i(TAG, "TESTER_8 addDevice() devicesName[" + i2 + "]: " + this.devicesName[i2]);
                    Log.i(TAG, "TESTER_8 addDevice() devicesController[" + i2 + "]: " + this.devicesController[i2]);
                    Log.i(TAG, "TESTER_8 addDevice() devicesType[" + i2 + "]: " + this.devicesType[i2]);
                    saveDevices();
                    Control.isAddNewDevice = true;
                    if (z2) {
                        Control.isModemSerialNumberChangedAndPaired = false;
                    } else {
                        Control.isHeaterSerialNumberChanged = false;
                    }
                    Intent intent = new Intent(Intents.MAIN_BROADCAST_ACTION);
                    if (z2) {
                        intent.putExtra(Intents.INTENT_IS_SERIAL_NUMBER_ENTERED, Control.isModemSerialNumberChangedAndPaired);
                    } else {
                        intent.putExtra(Intents.INTENT_IS_SERIAL_NUMBER_ENTERED, Control.isHeaterSerialNumberChanged);
                    }
                    this.activity.sendBroadcast(intent);
                }
            }
        }
        viewDeviceList();
    }

    public void deleteDevice(int i) {
        if (i < 0 || i >= this.listDrawer.size()) {
            return;
        }
        this.numberedAdapter.notifyItemRemoved(i);
        int i2 = 0;
        while (i2 < this.devicesLength) {
            Log.i(TAG, "DELETE DEVICE devicesId[i]: " + this.devicesId[i2]);
            Log.i(TAG, "DELETE DEVICE listDrawer.get(position).id): " + this.listDrawer.get(i).id);
            Log.i(TAG, "DELETE DEVICE listDrawer.get(priorityPosition).id): " + this.listDrawer.get(this.priorityPosition).id);
            Log.i(TAG, "DELETE DEVICE position: " + i);
            Log.i(TAG, "DELETE DEVICE position 2: " + i);
            Log.i(TAG, "DELETE DEVICE position 3: " + i);
            Log.i(TAG, "DELETE DEVICE position 4: " + i);
            Log.i(TAG, "DELETE DEVICE position 5: " + i);
            if (this.devicesId[i2].equals(this.listDrawer.get(i).id)) {
                SharedPreferences.Editor editorEdit = this.activity.getSharedPreferences(this.listDrawer.get(i).id, 0).edit();
                if (Objects.equals(this.listDrawer.get(i).heaterControlDevice, "DragonFly")) {
                    editorEdit.putLong(Preferences.KEY_FK_MODEM, 0L);
                    editorEdit.putString(Preferences.KEY_HELPER_HTTP_TOKEN_SESSION, "");
                }
                if (Objects.equals(this.listDrawer.get(i).heaterControlDevice, "BLE")) {
                    if (this.listDrawer.get(i).type == 0) {
                        SharedPreferences.Editor editorEdit2 = this.activity.getSharedPreferences("PU28", 0).edit();
                        editorEdit2.putString(Preferences.KEY_DEVICES_PU_28_ID_1, "1");
                        editorEdit2.putString(Preferences.KEY_DEVICES_PU_28_ID_2, "2");
                        editorEdit2.putString(Preferences.KEY_DEVICES_PU_28_ID_3, "3");
                        editorEdit2.putString(Preferences.KEY_DEVICES_PU_28_ID_4, "4");
                        editorEdit2.putString(Preferences.KEY_DEVICES_PU_28_ID_5, "5");
                        editorEdit2.putString(Preferences.KEY_DEVICES_PU_28_ID_6, "6");
                        editorEdit2.putString(Preferences.KEY_DEVICES_PU_28_ID_7, "7");
                        editorEdit2.putString(Preferences.KEY_DEVICES_PU_28_ID_8, "8");
                        editorEdit2.putString(Preferences.KEY_DEVICES_PU_28_KEY_1, "9");
                        editorEdit2.putString(Preferences.KEY_DEVICES_PU_28_KEY_2, "10");
                        editorEdit2.putString(Preferences.KEY_DEVICES_PU_28_KEY_3, "11");
                        editorEdit2.putString(Preferences.KEY_DEVICES_PU_28_KEY_4, "12");
                        editorEdit2.putString(Preferences.KEY_DEVICES_PU_28_KEY_5, "13");
                        editorEdit2.putString(Preferences.KEY_DEVICES_PU_28_KEY_6, "14");
                        editorEdit2.putString(Preferences.KEY_DEVICES_PU_28_KEY_7, "15");
                        editorEdit2.putString(Preferences.KEY_DEVICES_PU_28_KEY_8, "16");
                        editorEdit2.apply();
                        SharedPreferences.Editor editorEdit3 = this.activity.getSharedPreferences("user", 0).edit();
                        editorEdit3.putBoolean(Preferences.KEY_USER_SAVED_PU_28, false);
                        editorEdit3.putBoolean(Preferences.KEY_USER_ACCEPTED_PU_28_CONNECTION, false);
                        editorEdit3.apply();
                    }
                    editorEdit.putBoolean("USER_APPROVED_NO_ACTUAL_BLE_VERSION", false);
                    editorEdit.putString(Preferences.KEY_HELPER_HTTP_TOKEN_BLE, "");
                    editorEdit.putBoolean(Preferences.KEY_TOKEN_IS_SERVICE, false);
                    editorEdit.putLong(Preferences.KEY_FK_HEATER, 0L);
                    editorEdit.apply();
                }
                while (i2 < 9) {
                    BluetoothDevice[] bluetoothDeviceArr = this.devicesDevice;
                    int i3 = i2 + 1;
                    bluetoothDeviceArr[i2] = bluetoothDeviceArr[i3];
                    String[] strArr = this.devicesAddress;
                    strArr[i2] = strArr[i3];
                    String[] strArr2 = this.devicesId;
                    strArr2[i2] = strArr2[i3];
                    String[] strArr3 = this.devicesHeaterId;
                    strArr3[i2] = strArr3[i3];
                    String[] strArr4 = this.devicesName;
                    strArr4[i2] = strArr4[i3];
                    String[] strArr5 = this.devicesController;
                    strArr5[i2] = strArr5[i3];
                    int[] iArr = this.devicesType;
                    iArr[i2] = iArr[i3];
                    int[][] iArr2 = this.devicesKey;
                    System.arraycopy(iArr2[i3], 0, iArr2[i2], 0, 8);
                    i2 = i3;
                }
                this.devicesDevice[9] = null;
                this.devicesAddress[9] = "";
                this.devicesId[9] = "";
                this.devicesHeaterId[9] = "";
                this.devicesName[9] = "";
                this.devicesController[9] = "";
                this.devicesType[9] = 255;
                for (int i4 = 0; i4 < 8; i4++) {
                    this.devicesKey[9][i4] = 0;
                }
                this.listDrawer.remove(i);
                int i5 = this.listDrawerPosition;
                if (i == i5) {
                    if (this.activity.getSharedPreferences("user", 0).getBoolean(Preferences.KEY_MODEM_DRAGONFLY, false) && this.webSocketManager != null) {
                        this.webSocketManager.disconnect();
                    }
                    this.listDrawerPosition = -2;
                    Control.isCurrentDeviceDeleted = true;
                    Terminal terminal = this.terminal;
                    if (terminal != null) {
                        terminal.handlerCount = -1;
                        Terminal.disconnect();
                        setTextNameDeviceOffline(-1);
                    }
                } else if (i < i5) {
                    this.listDrawerPosition = i5 - 1;
                }
                boolean z = this.numberedAdapter.stateDeleted;
                DevicesAdapter devicesAdapter = new DevicesAdapter(this.listDrawer.size(), this.activity, this, this.isContrast);
                this.numberedAdapter = devicesAdapter;
                this.mDrawerList.setAdapter(devicesAdapter);
                this.numberedAdapter.stateDeleted = z;
                saveDevices();
                viewDeviceList();
                int lastNonEmptyIdIndex = getLastNonEmptyIdIndex(this.devicesId);
                if (lastNonEmptyIdIndex >= 0 && lastNonEmptyIdIndex < this.listDrawer.size()) {
                    SharedPreferences.Editor editorEdit4 = this.activity.getSharedPreferences("user", 0).edit();
                    Log.i(TAG, "AFTER DELETE PREVIOUS HEATER CONTROL DEVICE: " + this.listDrawer.get(lastNonEmptyIdIndex).heaterControlDevice);
                    if (Objects.equals(this.listDrawer.get(lastNonEmptyIdIndex).heaterControlDevice, "DragonFly")) {
                        editorEdit4.putBoolean(Preferences.KEY_MODEM_ECO_DEVICE, false);
                        editorEdit4.putBoolean(Preferences.KEY_BLE_DEVICE, false);
                        editorEdit4.putBoolean(Preferences.KEY_MODEM_DRAGONFLY, true);
                        editorEdit4.apply();
                        Log.i(TAG, "AFTER DELETE LAST AVAILABLE: DragonFly");
                    } else if (Objects.equals(this.listDrawer.get(lastNonEmptyIdIndex).heaterControlDevice, "BLE")) {
                        editorEdit4.putBoolean(Preferences.KEY_MODEM_ECO_DEVICE, false);
                        editorEdit4.putBoolean(Preferences.KEY_BLE_DEVICE, true);
                        editorEdit4.putBoolean(Preferences.KEY_MODEM_DRAGONFLY, false);
                        Log.i(TAG, "AFTER DELETE LAST AVAILABLE: BLE");
                        editorEdit4.apply();
                    } else if (Objects.equals(this.listDrawer.get(lastNonEmptyIdIndex).heaterControlDevice, "ECO")) {
                        editorEdit4.putBoolean(Preferences.KEY_MODEM_ECO_DEVICE, true);
                        editorEdit4.putBoolean(Preferences.KEY_BLE_DEVICE, false);
                        editorEdit4.putBoolean(Preferences.KEY_MODEM_DRAGONFLY, false);
                        Log.i(TAG, "AFTER DELETE LAST AVAILABLE: ECO");
                        editorEdit4.apply();
                    }
                    SharedPreferences sharedPreferences = this.activity.getSharedPreferences(Terminal.APP_PREFERENCES, 0);
                    SharedPreferences.Editor editorEdit5 = sharedPreferences.edit();
                    editorEdit5.putInt(Preferences.KEY_PRIORITY_POSITION, lastNonEmptyIdIndex);
                    editorEdit5.apply();
                    Log.i(TAG, "AFTER DELETE CONNECT POSITION: " + sharedPreferences.getInt(Preferences.KEY_PRIORITY_POSITION, -1));
                    SharedPreferences sharedPreferences2 = this.activity.getSharedPreferences(Terminal.APP_PREFERENCES, 0);
                    SharedPreferences.Editor editorEdit6 = sharedPreferences2.edit();
                    if (Objects.equals(this.listDrawer.get(lastNonEmptyIdIndex).address, "0:0:0:0")) {
                        editorEdit6.putString(Preferences.KEY_SELECTED_DEVICE, this.listDrawer.get(lastNonEmptyIdIndex).heaterId);
                        editorEdit6.apply();
                    } else {
                        editorEdit6.putString(Preferences.KEY_SELECTED_DEVICE, this.listDrawer.get(lastNonEmptyIdIndex).id);
                        editorEdit6.apply();
                    }
                    Log.i(TAG, "AFTER DELETE ID SELECTED DEVICE: " + sharedPreferences2.getString(Preferences.KEY_SELECTED_DEVICE, Control.globalSelectedIdDevice));
                    Control.isChangedSavedDeviceAfterDelete = true;
                }
                i = -1;
                break;
            }
            i2++;
        }
        if (i >= 0) {
            this.listDrawer.remove(i);
            boolean z2 = this.numberedAdapter.stateDeleted;
            DevicesAdapter devicesAdapter2 = new DevicesAdapter(this.listDrawer.size(), this.activity, this, this.isContrast);
            this.numberedAdapter = devicesAdapter2;
            this.mDrawerList.setAdapter(devicesAdapter2);
            this.numberedAdapter.stateDeleted = z2;
            viewDeviceList();
        }
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.ddinform.advers.bluetooth.Devices$$ExternalSyntheticLambda5
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m641lambda$deleteDevice$8$comddinformadversbluetoothDevices();
            }
        }, 150L);
    }

    /* JADX INFO: renamed from: lambda$deleteDevice$8$com-ddinform-advers-bluetooth-Devices, reason: not valid java name */
    /* synthetic */ void m641lambda$deleteDevice$8$comddinformadversbluetoothDevices() {
        if (this.listDrawer.isEmpty()) {
            this.activity.startActivity(new Intent(this.activity, (Class<?>) SelectionDeviceActivity.class));
            SharedPreferences.Editor editorEdit = this.activity.getSharedPreferences("user", 0).edit();
            editorEdit.putBoolean(Preferences.KEY_HAS_SAVED_CONNECTION, false);
            editorEdit.putBoolean(Preferences.KEY_SET_HEATER_INSTALLATION_FORM_FINISHED, false);
            editorEdit.putBoolean(Preferences.KEY_IS_LET_SHOW_MAIN_SCREEN, false);
            editorEdit.putBoolean(Preferences.KEY_FIRST_LAUNCH, true);
            editorEdit.apply();
        }
    }

    public void getKeyDevice(int[] iArr) {
        int i = this.listDrawerPosition;
        if (i < 0 || i >= this.listDrawer.size()) {
            return;
        }
        for (int i2 = 0; i2 < this.devicesLength; i2++) {
            if (this.devicesId[i2].equals(this.listDrawer.get(this.listDrawerPosition).id)) {
                int[] iArr2 = this.devicesKey[i2];
                System.arraycopy(iArr2, 0, iArr, 0, iArr2.length);
            }
        }
    }

    public void setListDevicesOffline() {
        for (int i = 0; i < this.listDrawer.size(); i++) {
            if (i != this.listDrawerPosition) {
                this.listDrawer.get(i).isOnlineBle = false;
            }
        }
    }

    public void changeOnlineDeviceList(boolean z, boolean z2) {
        int i = this.listDrawerPosition;
        if (i < 0 || i >= this.listDrawer.size()) {
            return;
        }
        Log.i(TAG, "changeOnlineDeviceList, isOnlineBle:" + z + ", isOnlineWeb:" + z2);
        if (Control.isPreheater) {
            int i2 = Control.tempLiq;
        } else {
            int i3 = Control.tempAir;
        }
        this.listDrawer.get(this.listDrawerPosition).isOnlineWeb = z2;
        this.listDrawer.get(this.listDrawerPosition).isOnlineBle = z;
        if (!z2) {
            Control.globalIsOnlineWeb = false;
        }
        if (z) {
            Control.globalIsOnlineBle = true;
            Control.globalIsOnlineWeb = false;
            this.listDrawer.get(this.listDrawerPosition).isOnlineWeb = false;
        }
    }

    private void viewDeviceList() {
        for (int i = 0; i < this.listDrawer.size(); i++) {
            if (this.listDrawerPosition == i) {
                if (Control.isPreheater) {
                    int i2 = Control.tempLiq;
                } else {
                    int i3 = Control.tempAir;
                }
            } else {
                int i4 = this.listDrawer.get(i).heaterTemperature1;
                int i5 = this.listDrawer.get(i).heaterTemperature2;
            }
        }
        SimpleAdapter simpleAdapter = this.adapterList;
        if (simpleAdapter == null) {
            return;
        }
        simpleAdapter.notifyDataSetChanged();
    }

    public void setTextNameDeviceOnline() {
        SharedPreferences sharedPreferences = this.activity.getSharedPreferences("user", 0);
        boolean z = sharedPreferences.getBoolean(Preferences.KEY_MODEM_ECO_DEVICE, false);
        boolean z2 = sharedPreferences.getBoolean(Preferences.KEY_MODEM_DRAGONFLY, false);
        TextView textView = (TextView) this.activity.findViewById(R.id.control_obj_name);
        int i = this.listDrawerPosition;
        if (i >= 0 && i < this.listDrawer.size()) {
            textView.setText(this.listDrawer.get(this.listDrawerPosition).name);
            if (z) {
                textView.setTextColor(ContextCompat.getColor(this.activity, R.color.text_title));
            } else {
                textView.setTextColor(ContextCompat.getColor(this.activity, R.color.new_text_color));
            }
            Log.i(TAG, "setTextNameDeviceOnline: 1");
        } else if (!z2) {
            textView.setText("");
            Log.i(TAG, "setTextNameDeviceOnline: 2");
        }
        if (CheckUpdateActivity.isAction) {
            Intent intent = new Intent(CheckUpdateActivity.BROADCAST_ACTION);
            intent.putExtra(Intents.INTENT_RX_UPDATE_CONNECTED, true);
            this.activity.sendBroadcast(intent);
        }
    }

    public void setTextNameDeviceOnlineBle() {
        SharedPreferences sharedPreferences = this.activity.getSharedPreferences("user", 0);
        boolean z = sharedPreferences.getBoolean(Preferences.KEY_MODEM_ECO_DEVICE, false);
        boolean z2 = sharedPreferences.getBoolean(Preferences.KEY_MODEM_DRAGONFLY, false);
        TextView textView = (TextView) this.activity.findViewById(R.id.control_obj_name);
        int i = this.priorityPosition;
        if (i >= 0 && i < this.listDrawer.size()) {
            textView.setText(this.listDrawer.get(this.priorityPosition).name);
            if (z) {
                textView.setTextColor(ContextCompat.getColor(this.activity, R.color.text_title));
            } else {
                textView.setTextColor(ContextCompat.getColor(this.activity, R.color.new_text_color));
            }
            Log.i(TAG, "setTextNameDeviceOnlineDragonfly: " + this.priorityPosition);
        } else if (!z2) {
            textView.setText("");
            Log.i(TAG, "setTextNameDeviceOnlineDragonfly: 2");
        }
        if (CheckUpdateActivity.isAction) {
            Intent intent = new Intent(CheckUpdateActivity.BROADCAST_ACTION);
            intent.putExtra(Intents.INTENT_RX_UPDATE_CONNECTED, true);
            this.activity.sendBroadcast(intent);
        }
    }

    public void setTextNameDeviceOnlineDragonfly() {
        SharedPreferences sharedPreferences = this.activity.getSharedPreferences("user", 0);
        boolean z = sharedPreferences.getBoolean(Preferences.KEY_MODEM_ECO_DEVICE, false);
        boolean z2 = sharedPreferences.getBoolean(Preferences.KEY_MODEM_DRAGONFLY, false);
        TextView textView = (TextView) this.activity.findViewById(R.id.control_obj_name);
        int i = this.priorityPosition;
        if (i >= 0 && i < this.listDrawer.size()) {
            textView.setText(this.listDrawer.get(this.priorityPosition).name);
            if (z) {
                textView.setTextColor(ContextCompat.getColor(this.activity, R.color.text_title));
            } else {
                textView.setTextColor(ContextCompat.getColor(this.activity, R.color.new_text_color));
            }
            Log.i(TAG, "setTextNameDeviceOnlineDragonfly: " + this.priorityPosition);
        } else if (!z2) {
            textView.setText("");
            Log.i(TAG, "setTextNameDeviceOnlineDragonfly: 2");
        }
        if (CheckUpdateActivity.isAction) {
            Intent intent = new Intent(CheckUpdateActivity.BROADCAST_ACTION);
            intent.putExtra(Intents.INTENT_RX_UPDATE_CONNECTED, true);
            this.activity.sendBroadcast(intent);
        }
    }

    public void setTextNameDeviceOnlineWait() {
        TextView textView = (TextView) this.activity.findViewById(R.id.control_obj_name);
        if (textView == null) {
            return;
        }
        int i = this.listDrawerPosition;
        if (i >= 0 && i < this.listDrawer.size()) {
            if (this.listDrawer.get(this.listDrawerPosition).type == 4) {
                textView.setText(this.activity.getString(R.string.bootloader_device));
                Log.i(TAG, "setTextNameDeviceOnlineWait: 1");
            } else {
                textView.setVisibility(8);
                textView.setText(this.activity.getString(R.string.dialog_accept_device_text));
                this.activity.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.bluetooth.Devices$$ExternalSyntheticLambda3
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.m644xd51db68();
                    }
                });
                Log.i(TAG, "setTextNameDeviceOnlineWait: 2");
            }
            if (this.activity.getSharedPreferences("user", 0).getBoolean(Preferences.KEY_MODEM_ECO_DEVICE, false)) {
                textView.setTextColor(ContextCompat.getColor(this.activity, R.color.text_title));
                return;
            } else {
                textView.setTextColor(ContextCompat.getColor(this.activity, R.color.new_text_color));
                return;
            }
        }
        textView.setText("");
        Log.i(TAG, "setTextNameDeviceOnlineWait: 3");
    }

    /* JADX INFO: renamed from: lambda$setTextNameDeviceOnlineWait$9$com-ddinform-advers-bluetooth-Devices, reason: not valid java name */
    /* synthetic */ void m644xd51db68() {
        if (Control.isShowAcceptBleDialog) {
            Intent intent = new Intent(Intents.MAIN_BROADCAST_ACTION);
            intent.putExtra(Intents.INTENT_BLE_ACCEPT_DIALOG, true);
            this.activity.sendBroadcast(intent);
            Control.isShowAcceptBleDialog = false;
        }
    }

    public void setTextNameDeviceOnlineCancel() {
        boolean z = this.activity.getSharedPreferences("user", 0).getBoolean(Preferences.KEY_MODEM_ECO_DEVICE, false);
        TextView textView = (TextView) this.activity.findViewById(R.id.control_obj_name);
        if (textView == null) {
            return;
        }
        if (this.listDrawerPosition >= 0) {
            textView.setText(this.activity.getString(R.string.cancel_device));
            if (z) {
                textView.setTextColor(ContextCompat.getColor(this.activity, R.color.text_title));
                return;
            } else {
                textView.setTextColor(ContextCompat.getColor(this.activity, R.color.new_text_color));
                return;
            }
        }
        textView.setText("");
    }

    public void setTextNameDeviceOffline(int i) {
        TextView textView;
        SharedPreferences sharedPreferences = this.activity.getSharedPreferences("user", 0);
        boolean z = sharedPreferences.getBoolean(Preferences.KEY_MODEM_DRAGONFLY, false);
        boolean z2 = sharedPreferences.getBoolean(Preferences.KEY_MODEM_ECO_DEVICE, false);
        if (z || (textView = (TextView) this.activity.findViewById(R.id.control_obj_name)) == null) {
            return;
        }
        int i2 = this.listDrawerPosition;
        if (i2 >= 0 && i2 < this.listDrawer.size()) {
            if (!this.listDrawer.get(this.listDrawerPosition).isOnlineWebToday) {
                if (z) {
                    textView.setText(String.format(this.activity.getString(R.string._disconnected), "Модем"));
                } else {
                    textView.setText(String.format(this.activity.getString(R.string._disconnected), this.listDrawer.get(this.listDrawerPosition).name));
                }
                if (!z2) {
                    showOfflineDeviceScreen();
                }
            }
            textView.setTextColor(ContextCompat.getColor(this.activity, R.color.device_offline));
        } else {
            textView.setText("");
        }
        if (CheckUpdateActivity.isAction) {
            Intent intent = new Intent(CheckUpdateActivity.BROADCAST_ACTION);
            intent.putExtra(Intents.INTENT_RX_UPDATE_CONNECTED, true);
            this.activity.sendBroadcast(intent);
        }
    }

    public void setTextNameEcoNotConnected(int i) {
        TextView textView;
        SharedPreferences sharedPreferences = this.activity.getSharedPreferences("user", 0);
        boolean z = sharedPreferences.getBoolean(Preferences.KEY_MODEM_DRAGONFLY, false);
        boolean z2 = sharedPreferences.getBoolean(Preferences.KEY_MODEM_ECO_DEVICE, false);
        if (!z2 || (textView = (TextView) this.activity.findViewById(R.id.control_obj_name)) == null) {
            return;
        }
        int i2 = this.listDrawerPosition;
        if (i2 >= 0 && i2 < this.listDrawer.size()) {
            if (!this.listDrawer.get(this.listDrawerPosition).isOnlineWebToday) {
                if (z) {
                    textView.setText(String.format(this.activity.getString(R.string._disconnected), "Модем"));
                } else {
                    textView.setText(String.format(this.activity.getString(R.string._disconnected), "Модем ECO"));
                }
                if (!z2) {
                    showOfflineDeviceScreen();
                }
            }
            textView.setTextColor(ContextCompat.getColor(this.activity, R.color.device_offline));
        } else {
            textView.setText("");
        }
        if (CheckUpdateActivity.isAction) {
            Intent intent = new Intent(CheckUpdateActivity.BROADCAST_ACTION);
            intent.putExtra(Intents.INTENT_RX_UPDATE_CONNECTED, true);
            this.activity.sendBroadcast(intent);
        }
    }

    public void setTextNameDeviceOfflineEcoModem(int i) {
        TextView textView = (TextView) this.activity.findViewById(R.id.control_obj_name);
        if (textView == null) {
            return;
        }
        textView.setTextColor(ContextCompat.getColor(this.activity, R.color.device_offline));
        if (this.listDrawerPosition >= 0) {
            int i2 = i / 60;
            int i3 = i % 60;
            if (i < 600) {
                textView.setText(this.activity.getResources().getString(R.string.modem_offline) + " " + i + this.activity.getResources().getString(R.string.sec));
            } else if (i < 7200) {
                textView.setText(this.activity.getResources().getString(R.string.modem_offline) + " " + i2 + this.activity.getResources().getString(R.string.min));
            } else {
                textView.setText(this.activity.getResources().getString(R.string.modem_offline) + " " + (i / 3600) + this.activity.getResources().getString(R.string.hour));
            }
        } else {
            textView.setText("");
        }
        if (CheckUpdateActivity.isAction) {
            Intent intent = new Intent(CheckUpdateActivity.BROADCAST_ACTION);
            intent.putExtra(Intents.INTENT_RX_UPDATE_CONNECTED, true);
            this.activity.sendBroadcast(intent);
        }
    }

    public void setTextNameDeviceOfflineDragonflyModem(int i) {
        TextView textView = (TextView) this.activity.findViewById(R.id.dragonfly_modem_offline_text);
        int i2 = i / 60;
        int i3 = i % 60;
        if (textView != null) {
            if (i < 600) {
                textView.setVisibility(0);
                textView.setText(this.activity.getResources().getString(R.string.modem_offline) + " " + i + this.activity.getResources().getString(R.string.sec));
            } else if (i < 7200) {
                textView.setVisibility(0);
                textView.setText(this.activity.getResources().getString(R.string.modem_offline) + " " + i2 + this.activity.getResources().getString(R.string.min));
            } else {
                textView.setVisibility(0);
                textView.setText(this.activity.getResources().getString(R.string.modem_offline) + " " + (i / 3600) + this.activity.getResources().getString(R.string.hour));
            }
            textView.setTextColor(ContextCompat.getColor(this.activity, R.color.device_offline));
        }
        if (CheckUpdateActivity.isAction) {
            Intent intent = new Intent(CheckUpdateActivity.BROADCAST_ACTION);
            intent.putExtra(Intents.INTENT_RX_UPDATE_CONNECTED, true);
            this.activity.sendBroadcast(intent);
        }
    }

    public void setTextNameDeviceOfflineDragonflyModemWithNegativeTime() {
        TextView textView = (TextView) this.activity.findViewById(R.id.dragonfly_modem_offline_text);
        if (textView == null) {
            return;
        }
        textView.setVisibility(0);
        textView.setText(this.activity.getResources().getString(R.string.modem_offline));
        textView.setTextColor(ContextCompat.getColor(this.activity, R.color.device_offline));
    }

    public void setTextNameDeviceOffline(String str) {
        TextView textView = (TextView) this.activity.findViewById(R.id.control_obj_name);
        if (textView == null) {
            return;
        }
        if (this.listDrawerPosition >= 0) {
            textView.setText("Нет интернет соединения с сервером: " + str);
            textView.setTextColor(ContextCompat.getColor(this.activity, R.color.device_offline));
        } else {
            textView.setText("");
        }
        if (CheckUpdateActivity.isAction) {
            Intent intent = new Intent(CheckUpdateActivity.BROADCAST_ACTION);
            intent.putExtra(Intents.INTENT_RX_UPDATE_CONNECTED, true);
            this.activity.sendBroadcast(intent);
        }
    }

    public void close() {
        Log.i(TAG, "Devices close");
        Terminal terminal = this.terminal;
        if (terminal != null) {
            terminal.close();
            this.terminal = null;
        }
        Timer timer = this.mTimer;
        if (timer != null) {
            timer.cancel();
            this.mTimer = null;
        }
        Timer timer2 = this.scanTimer;
        if (timer2 != null) {
            timer2.cancel();
            this.scanTimer = null;
        }
        if (this.webSocketManager != null) {
            this.webSocketManager.cleanup();
            Log.i(TAG, "WebSocketManager таймер остановлен");
        }
        saveDevices();
    }

    public void on_start() {
        Terminal terminal = this.terminal;
        if (terminal != null) {
            terminal.on_start();
        }
    }

    public void on_stop() {
        Terminal terminal = this.terminal;
        if (terminal != null) {
            terminal.on_stop();
        }
    }

    public void on_resume() {
        Terminal terminal = this.terminal;
        if (terminal != null) {
            terminal.on_resume();
        }
        setHandler();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isActualBleProtocol() {
        int i;
        int i2;
        if (this.terminal != null && (i = this.listDrawerPosition) >= 0 && i < this.listDrawer.size() && this.terminal.versionPanel != null) {
            try {
                String[] strArrSplit = this.terminal.versionPanel.split("\\.");
                int length = strArrSplit.length;
                int[] iArr = new int[length];
                for (int i3 = 0; i3 < strArrSplit.length; i3++) {
                    iArr[i3] = Integer.parseInt(strArrSplit[i3]);
                }
                if (length >= 4 && ((iArr[0] == 12 && iArr[1] == 0 && (i2 = iArr[2]) >= 2 && (i2 > 2 || iArr[3] >= 2)) || Objects.equals(this.terminal.versionPanel, "12.0.3.9"))) {
                    return true;
                }
            } catch (NumberFormatException e) {
                System.out.println("NumberFormatException: " + e.getMessage());
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isActualSavedBleProtocol() {
        int i;
        String string = this.terminal.activity.getSharedPreferences(this.terminal.activity.getSharedPreferences(Terminal.APP_PREFERENCES, 0).getString(Preferences.KEY_SELECTED_DEVICE, Control.globalSelectedIdDevice), 0).getString("VERSION_PANEL", "");
        int i2 = this.listDrawerPosition;
        if (i2 >= 0 && i2 < this.listDrawer.size() && !string.isEmpty()) {
            try {
                String[] strArrSplit = string.split("\\.");
                int length = strArrSplit.length;
                int[] iArr = new int[length];
                for (int i3 = 0; i3 < strArrSplit.length; i3++) {
                    iArr[i3] = Integer.parseInt(strArrSplit[i3]);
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

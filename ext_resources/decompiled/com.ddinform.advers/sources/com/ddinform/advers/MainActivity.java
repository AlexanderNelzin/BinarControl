package com.ddinform.advers;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.Application;
import android.app.ComponentCaller;
import android.bluetooth.BluetoothAdapter;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcelable;
import android.os.PersistableBundle;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.SimpleAdapter;
import android.widget.TextView;
import android.widget.Toast;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.ddinform.advers.activities.about.AboutActivity;
import com.ddinform.advers.activities.analytics.AnalyticsActivity;
import com.ddinform.advers.activities.installation.InstallationHeaterActivity;
import com.ddinform.advers.activities.installation.model.HeaterInfo;
import com.ddinform.advers.activities.profile.ProfileActivity;
import com.ddinform.advers.activities.selection.SelectionDeviceActivity;
import com.ddinform.advers.activities.settings.Setup14TCMiniActivity;
import com.ddinform.advers.activities.settings.SetupAirActivity;
import com.ddinform.advers.activities.settings.SetupBinar10Activity;
import com.ddinform.advers.activities.settings.SetupBinarActivity;
import com.ddinform.advers.activities.settings.SetupSpherosActivity;
import com.ddinform.advers.activities.story.DiagnosticActivity;
import com.ddinform.advers.activities.story.StoryActivity;
import com.ddinform.advers.activities.timers.DragonflyTimersSender;
import com.ddinform.advers.activities.timers.TimersActivity;
import com.ddinform.advers.activities.update.modem.DragonflyModemUpdateActivity;
import com.ddinform.advers.bluetooth.Devices;
import com.ddinform.advers.bluetooth.Terminal;
import com.ddinform.advers.dialogs.modal.bluetooth.BluetoothAcceptConnectionDialog;
import com.ddinform.advers.dialogs.modal.bluetooth.service.NoActualBleVersionDialog;
import com.ddinform.advers.dialogs.modal.bluetooth.service.NoBleHeaterSerialNumberDialog;
import com.ddinform.advers.dialogs.modal.errors.BleHeaterErrorDialog;
import com.ddinform.advers.dialogs.modal.errors.DragonflyHeaterErrorDialog;
import com.ddinform.advers.dialogs.modal.hint.HintDeleteListDeviceDialog;
import com.ddinform.advers.dialogs.modal.session.DragonflyMultipleConnectionsSessionFinished;
import com.ddinform.advers.dialogs.modal.session.DragonflySingleConnectionSessionFinished;
import com.ddinform.advers.dialogs.modal.update.DragonFlyNewModemVersionDialog;
import com.ddinform.advers.server.api.HelperHttp;
import com.ddinform.advers.server.api.URL;
import com.ddinform.advers.server.socket.commands.HeaterCommands;
import com.ddinform.advers.server.socket.stages.HeaterStages;
import com.ddinform.advers.sheets.BleStorySheet;
import com.ddinform.advers.sheets.DragonflyStorySheet;
import com.ddinform.advers.tablet.analytics.AnalyticsFragment;
import com.ddinform.advers.tablet.profile.ContactsFragment;
import com.ddinform.advers.tablet.profile.ProfileFragment;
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
import com.ddinform.advers.utils.domain.Intents;
import com.ddinform.advers.utils.domain.Preferences;
import com.ddinform.advers.utils.extensions.OnSwipeTouchListener;
import com.ddinform.advers.utils.extensions.StatusBarUtils;
import com.ddinform.advers.utils.managers.ExecutionManager;
import com.github.mikephil.charting.charts.LineChart;
import com.github.mikephil.charting.data.Entry;
import com.jasim.circulargradientseekbar.CircularSeekBar;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Objects;
import java.util.Timer;
import java.util.TimerTask;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class MainActivity extends AppCompatActivity {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final String DESCRIPTION = "description";
    private static final String ICON = "icon";
    private static final String[] PERMISSIONS_LOCATION = {"android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION", "android.permission.BLUETOOTH_SCAN", "android.permission.BLUETOOTH", "android.permission.BLUETOOTH_CONNECT", "android.permission.BLUETOOTH_PRIVILEGED"};
    private static final String TAG = "MainActivity";
    private static final String TIME = "time";
    private static final String TITLE = "catname";
    static SimpleAdapter adapterList = null;
    public static GraphArray[] graphArray = null;
    public static boolean isAction = false;
    private static boolean isInBackground = false;
    public static boolean isStory;
    public static boolean isTemp;
    public static boolean isVoltage;
    private static ArrayList<HashMap<String, Object>> mCatList;
    public static int startPointGraph;
    public static int startPointStory;
    public static StoryArray[] storyArray;
    public static StoryArray[] storyDayArray;
    BroadcastReceiver br;
    BroadcastReceiver broad_rec;
    ImageButton btnSetup;
    LinearLayout btnSetupLinearLayout;
    TextView btnSetupText;
    ImageButton btnTimer;
    LinearLayout btnTimerLinearLayout;
    TextView btnTimerText;
    private CountDownTimer countDownTimer;
    private Devices devices;
    TextView devicesTitle;
    ImageButton ecoBtnProfile;
    ImageButton ecoBtnSetup;
    ImageButton ecoBtnTimer;
    private int graphHourEnd;
    private int graphHourStart;
    private float graphHourStep;
    private LineChart graphView;
    private int graphWeek;
    TextView heatingText;
    TextView heatingTextSimple;
    String idHeaterEcoModem;
    String idSessionDragonFlyModem;
    View imageMain;
    boolean isDarkPressed;
    boolean isInfiniteScreenPressed;
    boolean isLightPressed;
    boolean isShortPressed;
    boolean isSystemPressed;
    private boolean isTimerRunning;
    RelativeLayout layoutHeater;
    View layoutPump;
    ConstraintLayout layoutSplashScreen;
    View layoutStory;
    View layoutTemp;
    RelativeLayout layoutVent;
    View layoutVoltage;
    ImageView leftBackChevron;
    LinearLayout linearHeaterError;
    View logoMain;
    Timer mTimerHeater;
    Timer mTimerPump;
    Timer mTimerRefill;
    Timer mTimerTest;
    Timer mTimerVentilation;
    Timer mTimerWaitGetPhones;
    Timer mTimerWaitGetSettings;
    Timer mTimerWaitGetTimers;
    private int modeGraph;
    private int modeStory;
    ProgressBar preloaderHeaterButton;
    ProgressBar preloaderPumpButton;
    ProgressBar preloaderVentButton;
    int progressHeater;
    int progressPump;
    int progressRefill;
    int progressVentilation;
    TextView pumpText;
    TextView pumpTextSimple;
    ActivityResultLauncher<Intent> resultSetup14TCMini;
    ActivityResultLauncher<Intent> resultSetupAir;
    ActivityResultLauncher<Intent> resultSetupBinar;
    ActivityResultLauncher<Intent> resultSetupBinar10;
    ActivityResultLauncher<Intent> resultSetupSpheros;
    ActivityResultLauncher<Intent> resultTimers;
    View ringMain;
    TextView searchDevicesText;
    CircularSeekBar seekBar;
    CircularSeekBar seekHeater;
    CircularSeekBar seekHeaterWait;
    CircularSeekBar seekPump;
    CircularSeekBar seekPumpWait;
    CircularSeekBar seekVentilation;
    CircularSeekBar seekVentilationWait;
    private TextWatcher stageTextWatcher;
    TextView textDevicesBack;
    Button tryAgainButton;
    TextView ventText;
    TextView ventTextSimple;
    boolean isDragonflyPump = false;
    boolean isDragonflyVentilation = false;
    private boolean hasLeftMainScreen = false;
    private boolean isAnyTimerRunning = false;
    private final Object timerLock = new Object();
    private String currentRunningTimer = "";
    boolean isRecreating = false;
    boolean isCheckingBle = false;
    private String previousText = "";
    private long TIMER_DRAGONFLY_STAGE_LEFT = 90000;
    private boolean isDragonflyHeating = false;
    private boolean isDragonflyCirculation = false;
    final BluetoothAdapter bluetoothAdapter = BluetoothAdapter.getDefaultAdapter();
    ArrayList<Entry> arrayData = new ArrayList<>();
    private final ListView listStory = null;
    private final int weekdayOld = -1;
    private final BroadcastReceiver bluetoothReceiver = new BroadcastReceiver() { // from class: com.ddinform.advers.MainActivity.1
        static final /* synthetic */ boolean $assertionsDisabled = false;

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent.getAction().equals("android.bluetooth.adapter.action.STATE_CHANGED")) {
                int intExtra = intent.getIntExtra("android.bluetooth.adapter.extra.STATE", Integer.MIN_VALUE);
                if (MainActivity.this.getSharedPreferences("user", 0).getBoolean(Preferences.KEY_BLE_DEVICE, false)) {
                    switch (intExtra) {
                        case 10:
                        case 13:
                            if (Control.isAddingDeviceInSearchBleMode) {
                                MainActivity.this.searchDevicesText.setText(R.string.devices_no_bluetooth);
                                MainActivity.this.searchDevicesText.setTextColor(ContextCompat.getColor(MainActivity.this.getApplicationContext(), R.color.no_bluetooth_text));
                            }
                            Control.globalIsBleTurnOn = false;
                            break;
                        case 11:
                        case 12:
                            if (Control.isAddingDeviceInSearchBleMode) {
                                MainActivity.this.searchDevicesText.setText(R.string.search_devices);
                                MainActivity.this.searchDevicesText.setTextColor(ContextCompat.getColor(MainActivity.this.getApplicationContext(), R.color.new_search_swipe_color));
                                View viewFindViewById = MainActivity.this.findViewById(R.id.layout_down);
                                if (viewFindViewById != null) {
                                    viewFindViewById.setVisibility(8);
                                }
                            }
                            Control.globalIsBleTurnOn = true;
                            break;
                    }
                }
            }
        }
    };
    boolean isStartHeaterInstallation = true;
    boolean showTryAgainOpenProfile = true;
    int serverCounterWaitGetPhones = 0;
    boolean showTryAgainOpenTimers = true;
    int serverCounterWaitGetTimers = 0;
    boolean showTryAgainOpenSettings = true;
    int serverCounterWaitGetSettings = 0;
    boolean isFixBle401 = true;

    public static class GraphArray {
        public int week = -1;
        public int hour = -1;
        public int minute = -1;
        public float voltage = -1.0f;
        public int temp = -127;
    }

    public static class StoryArray {
        public int week = -1;
        public int hour = -1;
        public int minute = -1;
        public int code = -1;
    }

    public static float celToFar(float f) {
        return (f * 1.8f) + 32.0f;
    }

    public static float farToCel(float f) {
        return (f - 32.0f) * 0.5555556f;
    }

    private void pressDownButton(View view) {
    }

    private void pressUpButton(View view) {
    }

    /* JADX WARN: Code duplicated, block: B:119:0x0496  */
    /* JADX WARN: Code duplicated, block: B:134:0x04ce  */
    /* JADX WARN: Code duplicated, block: B:137:0x0598  */
    /* JADX WARN: Code duplicated, block: B:139:0x05ad  */
    /* JADX WARN: Code duplicated, block: B:142:0x05cd  */
    /* JADX WARN: Code duplicated, block: B:144:0x05dd  */
    /* JADX WARN: Code duplicated, block: B:145:0x05e2  */
    /* JADX WARN: Code duplicated, block: B:149:0x0635  */
    /* JADX WARN: Code duplicated, block: B:150:0x063a  */
    /* JADX WARN: Code duplicated, block: B:153:0x0653  */
    /* JADX WARN: Code duplicated, block: B:154:0x0657  */
    /* JADX WARN: Code duplicated, block: B:158:0x0669  */
    /* JADX WARN: Code duplicated, block: B:159:0x066b  */
    /* JADX WARN: Code duplicated, block: B:162:0x073c  */
    /* JADX WARN: Code duplicated, block: B:164:0x0740  */
    /* JADX WARN: Code duplicated, block: B:167:0x0745  */
    /* JADX WARN: Code duplicated, block: B:168:0x074b  */
    /* JADX WARN: Code duplicated, block: B:171:0x076f  */
    /* JADX WARN: Code duplicated, block: B:172:0x077a  */
    /* JADX WARN: Code duplicated, block: B:175:0x0785  */
    /* JADX WARN: Code duplicated, block: B:178:0x078c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:179:0x078e  */
    /* JADX WARN: Code duplicated, block: B:185:0x07cf  */
    /* JADX WARN: Code duplicated, block: B:187:0x07d3  */
    /* JADX WARN: Code duplicated, block: B:197:0x07fc  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v44 */
    /* JADX WARN: Type inference failed for: r4v5, types: [boolean, int] */
    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        View viewFindViewById;
        ?? r4;
        int screenHeight;
        double dSqrt;
        int i;
        int i2;
        TextView textView;
        int i3;
        boolean z;
        boolean z2;
        int i4;
        int i5;
        View viewFindViewById2;
        BluetoothAdapter bluetoothAdapter;
        int i6;
        double d;
        int i7;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        int i8;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        RelativeLayout.LayoutParams layoutParams;
        int i9;
        Devices devices;
        TextView textView2;
        int i10;
        CircularSeekBar circularSeekBar;
        super.onCreate(bundle);
        Log.i(TAG, "on_create");
        this.graphHourStart = 0;
        this.graphHourEnd = 24;
        this.graphHourStep = 0.25f;
        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }
        StatusBarUtils.setupTransparentStatusBar(this);
        setRequestedOrientation(1);
        SharedPreferences sharedPreferences = getSharedPreferences("user", 0);
        boolean z3 = sharedPreferences.getBoolean(Preferences.KEY_MODEM_DRAGONFLY, false);
        boolean z4 = sharedPreferences.getBoolean(Preferences.KEY_MODEM_ECO_DEVICE, false);
        boolean z5 = sharedPreferences.getBoolean(Preferences.KEY_BLE_DEVICE, false);
        if (!z4) {
            setContentView(R.layout.new_activity_main);
            this.textDevicesBack = (TextView) findViewById(R.id.text_devices_back);
            this.leftBackChevron = (ImageView) findViewById(R.id.left_back_chevron);
            this.btnTimerLinearLayout = (LinearLayout) findViewById(R.id.linear_btn_timers);
            this.btnTimer = (ImageButton) findViewById(R.id.btn_timer);
            this.btnTimerText = (TextView) findViewById(R.id.btn_text_timers);
            this.btnSetupLinearLayout = (LinearLayout) findViewById(R.id.linear_btn_setup);
            this.btnSetup = (ImageButton) findViewById(R.id.btn_setup);
            this.btnSetupText = (TextView) findViewById(R.id.btn_text_setup);
            this.layoutSplashScreen = (ConstraintLayout) findViewById(R.id.layout_splash_screen);
            this.linearHeaterError = (LinearLayout) findViewById(R.id.linear_heater_error);
            Button button = (Button) findViewById(R.id.try_connect_again_button);
            this.tryAgainButton = button;
            button.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.MainActivity$$ExternalSyntheticLambda7
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f$0.m251lambda$onCreate$0$comddinformadversMainActivity(view);
                }
            });
            new Handler().postDelayed(new Runnable() { // from class: com.ddinform.advers.MainActivity$$ExternalSyntheticLambda9
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m252lambda$onCreate$1$comddinformadversMainActivity();
                }
            }, 4500L);
            this.seekBar = (CircularSeekBar) findViewById(R.id.new_seek_bar);
            this.btnTimerLinearLayout.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.MainActivity$$ExternalSyntheticLambda10
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f$0.m253lambda$onCreate$2$comddinformadversMainActivity(view);
                }
            });
            this.btnTimer.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.MainActivity$$ExternalSyntheticLambda11
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f$0.m254lambda$onCreate$3$comddinformadversMainActivity(view);
                }
            });
            this.btnTimerText.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.MainActivity$$ExternalSyntheticLambda12
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f$0.m255lambda$onCreate$4$comddinformadversMainActivity(view);
                }
            });
            this.btnSetupLinearLayout.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.MainActivity$$ExternalSyntheticLambda13
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f$0.m256lambda$onCreate$5$comddinformadversMainActivity(view);
                }
            });
            this.btnSetup.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.MainActivity$$ExternalSyntheticLambda14
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f$0.m257lambda$onCreate$6$comddinformadversMainActivity(view);
                }
            });
            this.btnSetupText.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.MainActivity$$ExternalSyntheticLambda15
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f$0.m258lambda$onCreate$7$comddinformadversMainActivity(view);
                }
            });
            this.linearHeaterError.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.MainActivity$$ExternalSyntheticLambda16
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f$0.m259lambda$onCreate$8$comddinformadversMainActivity(view);
                }
            });
            onClickVentilation(findViewById(R.id.btn_ventilation), findViewById(R.id.layout_ventilation));
            onClickRefill(findViewById(R.id.btn_refill), findViewById(R.id.layout_refill));
        } else {
            setContentView(R.layout.activity_main);
            this.ecoBtnTimer = (ImageButton) findViewById(R.id.btn_timer);
            this.ecoBtnSetup = (ImageButton) findViewById(R.id.btn_setup);
            this.ecoBtnProfile = (ImageButton) findViewById(R.id.btn_profile);
            this.seekBar = (CircularSeekBar) findViewById(R.id.seek_bar);
            onClickTimer(findViewById(R.id.btn_timer), findViewById(R.id.btn_timer));
            onClickSetup(findViewById(R.id.btn_setup), findViewById(R.id.btn_setup));
            onClickVentilation(findViewById(R.id.btn_ventilation), findViewById(R.id.layout_ventilation));
            onClickRefill(findViewById(R.id.btn_refill), findViewById(R.id.layout_refill));
        }
        if (Build.VERSION.SDK_INT >= 29) {
            registerActivityLifecycleCallbacks(new Application.ActivityLifecycleCallbacks() { // from class: com.ddinform.advers.MainActivity.2
                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityCreated(Activity activity, Bundle bundle2) {
                    Log.i(MainActivity.TAG, "LifecycleScreen: onActivityCreated:");
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityStarted(Activity activity) {
                    Log.i(MainActivity.TAG, "LifecycleScreen: onActivityStarted:");
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityResumed(Activity activity) {
                    Log.i(MainActivity.TAG, "LifecycleScreen: onActivityResumed:");
                    Control.isMobileOnline = true;
                    if (MainActivity.isInBackground) {
                        if (MainActivity.this.getSharedPreferences("user", 0).getBoolean(Preferences.KEY_MODEM_DRAGONFLY, false) && MainActivity.this.getSharedPreferences("user", 0).getBoolean(Preferences.KEY_SET_HEATER_INSTALLATION_START_SOCKET, false) && ExecutionManager.canExecute()) {
                            new HelperHttp(MainActivity.this.getApplicationContext(), Intents.MAIN_BROADCAST_ACTION, Intents.MAIN_BROADCAST_ACTION, Intents.MAIN_BROADCAST_ACTION, null).headMobileOnline(URL.ONLINE);
                        }
                        boolean unused = MainActivity.isInBackground = false;
                    }
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityPaused(Activity activity) {
                    Log.i(MainActivity.TAG, "LifecycleScreen: onActivityPaused:");
                    boolean unused = MainActivity.isInBackground = true;
                    if (MainActivity.this.isRecreating) {
                        return;
                    }
                    Control.isMobileOnline = false;
                    SharedPreferences sharedPreferences2 = MainActivity.this.getSharedPreferences("user", 0);
                    boolean z6 = sharedPreferences2.getBoolean(Preferences.KEY_MODEM_DRAGONFLY, false);
                    boolean z7 = sharedPreferences2.getBoolean(Preferences.KEY_SET_HEATER_INSTALLATION_START_SOCKET, false);
                    if (z6 && z7 && ExecutionManager.canExecute()) {
                        new HelperHttp(MainActivity.this.getApplicationContext(), Intents.MAIN_BROADCAST_ACTION, Intents.MAIN_BROADCAST_ACTION, Intents.MAIN_BROADCAST_ACTION, null).headMobileOnline(URL.ONLINE);
                    }
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityStopped(Activity activity) {
                    Log.i(MainActivity.TAG, "LifecycleScreen: onActivityStopped:");
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivitySaveInstanceState(Activity activity, Bundle bundle2) {
                    Log.i(MainActivity.TAG, "LifecycleScreen: onActivitySaveInstanceState:");
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityDestroyed(Activity activity) {
                    Log.i(MainActivity.TAG, "LifecycleScreen: onActivityDestroyed:");
                }
            });
        }
        this.devicesTitle = (TextView) findViewById(R.id.devices_title);
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.linear_saved_devices);
        if (Control.isAddingDeviceInSearchBleMode) {
            if (linearLayout != null) {
                linearLayout.setVisibility(8);
            }
            this.devicesTitle.setText(R.string.search_devices);
            View viewFindViewById3 = findViewById(R.id.layout_down);
            if (viewFindViewById3 != null) {
                viewFindViewById3.setVisibility(8);
            }
        } else {
            this.devicesTitle.setText(R.string.device);
            if (!z4 && (viewFindViewById = findViewById(R.id.layout_down)) != null) {
                viewFindViewById.setVisibility(0);
            }
        }
        String string = getSharedPreferences(Terminal.APP_PREFERENCES, 0).getString(Preferences.KEY_SELECTED_DEVICE, Control.globalSelectedIdDevice);
        long j = getSharedPreferences(string, 0).getLong(Preferences.KEY_FK_HEATER, Control.globalFKHeater);
        if (z3) {
            if (!Objects.equals(string, "0")) {
                SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                editorEdit.putBoolean(Preferences.KEY_FIRST_LAUNCH, false);
                editorEdit.apply();
            }
        } else if (z5) {
            if (j != 0) {
                SharedPreferences.Editor editorEdit2 = sharedPreferences.edit();
                editorEdit2.putBoolean(Preferences.KEY_FIRST_LAUNCH, false);
                editorEdit2.apply();
            }
        } else if (z4) {
            SharedPreferences.Editor editorEdit3 = sharedPreferences.edit();
            editorEdit3.putBoolean(Preferences.KEY_FIRST_LAUNCH, false);
            editorEdit3.apply();
        }
        View viewFindViewById4 = findViewById(R.id.relative_main);
        View viewFindViewById5 = findViewById(R.id.linear_devices);
        View viewFindViewById6 = findViewById(R.id.layout_splash_screen);
        this.searchDevicesText = (TextView) findViewById(R.id.devices_search);
        if (Control.isHeaterFormFinished) {
            viewFindViewById4.setVisibility(0);
            viewFindViewById5.setVisibility(8);
            TextView textView3 = this.textDevicesBack;
            if (textView3 != null && this.leftBackChevron != null) {
                textView3.setVisibility(8);
                this.leftBackChevron.setVisibility(8);
            }
            if (!z4 && viewFindViewById6 != null) {
                viewFindViewById6.setVisibility(8);
            }
            TextView textView4 = (TextView) findViewById(R.id.text_value);
            TextView textView5 = (TextView) findViewById(R.id.name_value);
            if (!z4) {
                circularSeekBar = (CircularSeekBar) findViewById(R.id.new_seek_bar);
            } else {
                circularSeekBar = (CircularSeekBar) findViewById(R.id.seek_bar);
            }
            TextView textView6 = (TextView) findViewById(R.id.stage_value);
            View viewFindViewById7 = findViewById(R.id.btn_central);
            circularSeekBar.setVisibility(8);
            viewFindViewById7.setVisibility(8);
            textView4.setVisibility(8);
            textView5.setVisibility(8);
            textView6.setVisibility(8);
        }
        if (Control.isHeaterSerialNumberChanged) {
            restartActivityAfterChangedSerialNumber(Control.isHeaterSerialNumberChanged);
            Control.isHeaterSerialNumberChanged = r7;
        }
        if (Control.isRecreateDragonflyAfterInternetResumed) {
            restartActivityAfterInternetResumed(Control.isRecreateDragonflyAfterInternetResumed);
            Control.isRecreateDragonflyAfterInternetResumed = r7;
        }
        if (Control.isRecreatedDragonflyPaired) {
            viewFindViewById4.setVisibility(0);
            viewFindViewById5.setVisibility(8);
            TextView textView7 = this.textDevicesBack;
            if (textView7 != null && this.leftBackChevron != null) {
                textView7.setVisibility(8);
                this.leftBackChevron.setVisibility(8);
            }
            if (!z4 && viewFindViewById6 != null) {
                viewFindViewById6.setVisibility(8);
            }
        }
        this.devices = new Devices(this);
        Intent intent = getIntent();
        this.idSessionDragonFlyModem = intent.getStringExtra(Intents.INTENT_DRAGONFLY_ID_SESSION_DEVICE);
        this.idHeaterEcoModem = intent.getStringExtra(Intents.INTENT_ECO_ID_DEVICE);
        boolean z6 = sharedPreferences.getBoolean(Preferences.KEY_ADDING_DRAGONFLY, true);
        boolean z7 = sharedPreferences.getBoolean(Preferences.KEY_ADDING_ECO, true);
        if (intent.getBooleanExtra(Intents.INTENT_ADD_ECO_DEVICE, false) && viewFindViewById4 != null && viewFindViewById5 != 0) {
            SharedPreferences.Editor editorEdit4 = sharedPreferences.edit();
            editorEdit4.putBoolean(Preferences.KEY_HAS_SESSION_DELETED, false);
            editorEdit4.putBoolean(Preferences.KEY_SET_HEATER_INSTALLATION_ECO_FORM_FINISHED, true);
            editorEdit4.apply();
            if (z7) {
                Control.isChangedSavedDevice = false;
                Control.firstLoadSettings = true;
                this.devices.addDevice();
                Control.isDisableBackToFinishedSession = false;
                Log.i(TAG, "Save idHeater isAddEcoDevice:" + this.idHeaterEcoModem);
                this.devices.terminal.idHeater = this.idHeaterEcoModem;
                try {
                    this.devices.listDrawer.get(this.devices.listDrawerPosition + 1).heaterId = this.idHeaterEcoModem;
                } catch (Exception e) {
                    Log.e(TAG, "catch idHeater, error:" + e);
                }
                this.devices.saveHeaterIdDevice();
                Devices devices2 = this.devices;
                if (devices2 == null || devices2.listDrawerPosition < 0 || this.devices.listDrawerPosition >= this.devices.listDrawer.size()) {
                    i10 = 0;
                } else {
                    Devices devices3 = this.devices;
                    int lastNonEmptyIdIndex = devices3.getLastNonEmptyIdIndex(devices3.devicesId);
                    Log.i(TAG, "GET LAST ITEM INDEX ECO : " + lastNonEmptyIdIndex);
                    i10 = 0;
                    SharedPreferences.Editor editorEdit5 = getSharedPreferences(Terminal.APP_PREFERENCES, 0).edit();
                    editorEdit5.putInt(Preferences.KEY_PRIORITY_POSITION, lastNonEmptyIdIndex);
                    editorEdit5.apply();
                }
                viewFindViewById4.setVisibility(i10);
                viewFindViewById5.setVisibility(8);
                TextView textView8 = this.textDevicesBack;
                if (textView8 != null && this.leftBackChevron != null) {
                    textView8.setVisibility(8);
                    this.leftBackChevron.setVisibility(8);
                }
                SharedPreferences.Editor editorEdit6 = sharedPreferences.edit();
                editorEdit6.putBoolean(Preferences.KEY_IS_LET_SHOW_MAIN_SCREEN, true);
                editorEdit6.apply();
                SharedPreferences.Editor editorEdit7 = sharedPreferences.edit();
                editorEdit7.putBoolean(Preferences.KEY_ADDING_ECO, false);
                editorEdit7.apply();
            }
        }
        if (intent.getBooleanExtra(Intents.INTENT_HIDE_DRAGONFLY_ACCEPT_DIALOG, Control.isHideDragonFlyAcceptDialog) && z6) {
            if (!z4) {
                new HelperHttp(this, Intents.INTENT_INSTALLATION_LOCATION, Intents.INTENT_HEATER_INFO_DRAGONFLY, Intents.INTENT_HEATER_INFO_DRAGONFLY, null).getHeaterInfo(URL.HEATER_INFO, "isAddingDragonfly");
            }
            new Handler().postDelayed(new Runnable() { // from class: com.ddinform.advers.MainActivity$$ExternalSyntheticLambda8
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m260lambda$onCreate$9$comddinformadversMainActivity();
                }
            }, 1000L);
            Intent intent2 = new Intent(this, (Class<?>) InstallationHeaterActivity.class);
            if (this.isStartHeaterInstallation) {
                startActivity(intent2);
                r4 = 0;
                this.isStartHeaterInstallation = false;
            }
            if (intent.getBooleanExtra(Intents.INTENT_ADDING_BLE_CONNECTION, r4) && !Control.isReloadOnMainScreen && viewFindViewById4 != null && viewFindViewById5 != 0) {
                viewFindViewById4.setVisibility(8);
                viewFindViewById5.setVisibility(r4);
                textView2 = this.textDevicesBack;
                if (textView2 != 0 && this.leftBackChevron != null) {
                    textView2.setVisibility(r4);
                    this.leftBackChevron.setVisibility(r4);
                }
                if (!z4 && viewFindViewById6 != null) {
                    viewFindViewById6.setVisibility(8);
                }
                if (Control.isSearchingBleDevices) {
                    this.devices.isSearchNewDevice = true;
                    this.devices.startScan();
                }
            }
            if (z5 && Control.isSearchingBleDevices) {
                this.devices.startScan();
            }
            if (z3 && sharedPreferences.getBoolean(Preferences.KEY_SET_HEATER_INSTALLATION_START_SOCKET, false)) {
                devices = this.devices;
                if (devices != null && devices.webSocketManager != null) {
                    this.devices.webSocketManager.connectNewSession();
                }
                Control.isMobileOnline = true;
                if (ExecutionManager.canExecute()) {
                    new HelperHttp(getApplicationContext(), Intents.MAIN_BROADCAST_ACTION, Intents.MAIN_BROADCAST_ACTION, Intents.MAIN_BROADCAST_ACTION, null).headMobileOnline(URL.ONLINE);
                }
            }
            this.heatingText = (TextView) findViewById(R.id.heating_icon);
            this.heatingTextSimple = (TextView) findViewById(R.id.heating_icon_simple);
            this.pumpText = (TextView) findViewById(R.id.pump_text);
            this.pumpTextSimple = (TextView) findViewById(R.id.pump_text_simple);
            this.ventText = (TextView) findViewById(R.id.ventilation_text);
            this.ventTextSimple = (TextView) findViewById(R.id.ventilation_text_simple);
            this.layoutStory = findViewById(R.id.layout_story);
            this.ringMain = findViewById(R.id.ringMain);
            this.logoMain = findViewById(R.id.logoMain);
            this.imageMain = findViewById(R.id.imageMain);
            screenHeight = getScreenHeight();
            Log.i(TAG, "screenSize, height:" + screenHeight + ", width:" + getScreenWidth());
            DisplayMetrics displayMetrics = new DisplayMetrics();
            getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
            int i11 = displayMetrics.widthPixels;
            int i12 = displayMetrics.heightPixels;
            float f = displayMetrics.density;
            Math.min(i11 / f, i12 / f);
            float f2 = displayMetrics.heightPixels / displayMetrics.ydpi;
            float f3 = displayMetrics.widthPixels / displayMetrics.xdpi;
            dSqrt = Math.sqrt((f3 * f3) + (f2 * f2));
            if (screenHeight < 1800) {
                i6 = (int) (((double) screenHeight) / 2.6d);
                d = i6;
                i7 = (int) (d / 7.9d);
                if (i6 < 500) {
                    i7 = 0;
                }
                Log.i(TAG, "screenSize, size:" + i6 + ", margin:" + i7);
                if (z4) {
                    ViewGroup.LayoutParams layoutParams2 = this.ringMain.getLayoutParams();
                    layoutParams2.width = i6;
                    layoutParams2.height = i6;
                    layoutParams = (RelativeLayout.LayoutParams) layoutParams2;
                    if (dSqrt <= 5.0d) {
                        i9 = 0;
                        layoutParams.setMargins(0, -20, 0, 0);
                    } else {
                        i9 = 0;
                        layoutParams.setMargins(0, -60, 0, 50);
                    }
                    this.ringMain.setLayoutParams(layoutParams);
                    this.seekBar.getLayoutParams();
                    int i13 = (int) (d / 1.05d);
                    RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(i13, i13);
                    layoutParams3.setMargins(i9, i9, i9, i9);
                    this.seekBar.setLayoutParams(layoutParams3);
                    ((TextView) findViewById(R.id.text_value)).setTextSize(40.0f);
                }
                LinearLayout linearLayout2 = (LinearLayout) findViewById(R.id.linear_diagnostic_analytics);
                marginLayoutParams = (ViewGroup.MarginLayoutParams) linearLayout2.getLayoutParams();
                if (dSqrt < 5.0d) {
                    i8 = 0;
                    marginLayoutParams.setMargins(0, 0, 0, -20);
                } else {
                    i8 = 0;
                    marginLayoutParams.setMargins(0, 0, 0, -50);
                }
                linearLayout2.setLayoutParams(marginLayoutParams);
                LinearLayout linearLayout3 = (LinearLayout) findViewById(R.id.layout_button);
                marginLayoutParams2 = (ViewGroup.MarginLayoutParams) linearLayout3.getLayoutParams();
                if (dSqrt < 5.0d) {
                    marginLayoutParams2.setMargins(i8, i8, i8, -20);
                } else {
                    marginLayoutParams2.setMargins(i8, i8, i8, i8);
                }
                linearLayout3.setLayoutParams(marginLayoutParams2);
            }
            i = Calendar.getInstance().get(7);
            if (i < 2) {
                i2 = 6;
            } else {
                i2 = i - 2;
            }
            this.graphWeek = i2;
            Log.i(TAG, "weekday: " + i2);
            this.modeStory = -1;
            storyArray = new StoryArray[1024];
            clearStory();
            startPointStory = 0;
            storyDayArray = new StoryArray[1024];
            this.modeGraph = -1;
            graphArray = new GraphArray[5040];
            clearGraph();
            startPointGraph = 0;
            mCatList = new ArrayList<>();
            viewStory();
            setBroadcast();
            registerReceiver(this.bluetoothReceiver, new IntentFilter("android.bluetooth.adapter.action.STATE_CHANGED"));
            this.layoutHeater = (RelativeLayout) findViewById(R.id.layout_heater);
            this.layoutPump = findViewById(R.id.layout_pump);
            this.layoutVent = (RelativeLayout) findViewById(R.id.layout_ventilation);
            this.seekHeaterWait = (CircularSeekBar) findViewById(R.id.seek_heater_wait_command);
            this.seekPumpWait = (CircularSeekBar) findViewById(R.id.seek_pump_wait_command);
            this.seekVentilationWait = (CircularSeekBar) findViewById(R.id.seek_ventilation_wait_command);
            setSimpleView(sharedPreferences.getBoolean("STATE_SIMPLE_THEME", false));
            boolean z8 = sharedPreferences.getBoolean("STATE_INFINITE_SCREEN_PRESSED", false);
            this.isInfiniteScreenPressed = z8;
            setInfiniteScreenMode(z8);
            this.isDarkPressed = sharedPreferences.getBoolean("STATE_DARK_PRESSED", false);
            this.isLightPressed = sharedPreferences.getBoolean("STATE_LIGHT_PRESSED", false);
            this.isSystemPressed = sharedPreferences.getBoolean("STATE_SYSTEM_PRESSED", true);
            setTheme();
            textView = (TextView) findViewById(R.id.devices_edit);
            i3 = getResources().getConfiguration().uiMode & 48;
            if (z4) {
                if (i3 != 16) {
                    textView.setBackgroundResource(R.drawable.inactive_middle_btn);
                } else if (i3 == 32) {
                    textView.setBackgroundResource(R.drawable.dark_active_middle_btn_back);
                }
            }
            ((LinearLayout) findViewById(R.id.linear_diagnostic_analytics)).setVisibility(0);
            Log.i(TAG, "nightModeFlags: " + i3);
            if (z4) {
                this.isShortPressed = sharedPreferences.getBoolean("STATE_SHORT_PRESSED", true);
                z = false;
            } else {
                z = false;
                this.isShortPressed = false;
            }
            z2 = sharedPreferences.getBoolean("STATE_CONTRAST_THEME", z);
            if (z2) {
                setContrastView(z2);
            }
            if (Control.isAddingDeviceInSearchBleMode) {
                if (z5) {
                    bluetoothAdapter = this.bluetoothAdapter;
                    if (bluetoothAdapter == null && bluetoothAdapter.isEnabled()) {
                        this.searchDevicesText.setText(R.string.devices_search);
                        this.searchDevicesText.setTextColor(ContextCompat.getColor(getApplicationContext(), R.color.new_search_swipe_color));
                        Control.globalIsBleTurnOn = true;
                        i5 = 8;
                        i4 = 0;
                    } else {
                        this.searchDevicesText.setText(R.string.devices_no_bluetooth);
                        this.searchDevicesText.setTextColor(ContextCompat.getColor(getApplicationContext(), R.color.no_bluetooth_text));
                        i4 = 0;
                        Control.globalIsBleTurnOn = false;
                    }
                } else {
                    i4 = 0;
                }
                i5 = 8;
            } else {
                i4 = 0;
                i5 = 8;
                this.searchDevicesText.setVisibility(8);
            }
            viewFindViewById2 = findViewById(R.id.image_searchDevice);
            if (!z5 && Control.isAddingDeviceInSearchBleMode) {
                viewFindViewById2.setVisibility(i4);
            } else {
                viewFindViewById2.setVisibility(i5);
            }
            viewFindViewById2.setOnTouchListener(new AnonymousClass3(this, viewFindViewById2, z5));
            if (!z4) {
                this.preloaderHeaterButton = (ProgressBar) findViewById(R.id.preloader_heater_button);
                this.preloaderPumpButton = (ProgressBar) findViewById(R.id.preloader_pump_button);
                this.preloaderVentButton = (ProgressBar) findViewById(R.id.preloader_vent_button);
            }
            setResultTimers();
            setResultSetupBinar();
            setResultSetupBinar10();
            setResultSetupSpheros();
            setResultSetup14TCMini();
            setResultSetupAir();
        }
        viewFindViewById6 = viewFindViewById6;
        r4 = 0;
        if (intent.getBooleanExtra(Intents.INTENT_ADDING_BLE_CONNECTION, r4)) {
            viewFindViewById4.setVisibility(8);
            viewFindViewById5.setVisibility(r4);
            textView2 = this.textDevicesBack;
            if (textView2 != 0) {
                textView2.setVisibility(r4);
                this.leftBackChevron.setVisibility(r4);
            }
            if (!z4) {
                viewFindViewById6.setVisibility(8);
            }
            if (Control.isSearchingBleDevices) {
                this.devices.isSearchNewDevice = true;
                this.devices.startScan();
            }
        }
        if (z5) {
            this.devices.startScan();
        }
        if (z3) {
            devices = this.devices;
            if (devices != null) {
                this.devices.webSocketManager.connectNewSession();
            }
            Control.isMobileOnline = true;
            if (ExecutionManager.canExecute()) {
                new HelperHttp(getApplicationContext(), Intents.MAIN_BROADCAST_ACTION, Intents.MAIN_BROADCAST_ACTION, Intents.MAIN_BROADCAST_ACTION, null).headMobileOnline(URL.ONLINE);
            }
        }
        this.heatingText = (TextView) findViewById(R.id.heating_icon);
        this.heatingTextSimple = (TextView) findViewById(R.id.heating_icon_simple);
        this.pumpText = (TextView) findViewById(R.id.pump_text);
        this.pumpTextSimple = (TextView) findViewById(R.id.pump_text_simple);
        this.ventText = (TextView) findViewById(R.id.ventilation_text);
        this.ventTextSimple = (TextView) findViewById(R.id.ventilation_text_simple);
        this.layoutStory = findViewById(R.id.layout_story);
        this.ringMain = findViewById(R.id.ringMain);
        this.logoMain = findViewById(R.id.logoMain);
        this.imageMain = findViewById(R.id.imageMain);
        screenHeight = getScreenHeight();
        Log.i(TAG, "screenSize, height:" + screenHeight + ", width:" + getScreenWidth());
        DisplayMetrics displayMetrics2 = new DisplayMetrics();
        getWindowManager().getDefaultDisplay().getMetrics(displayMetrics2);
        int i14 = displayMetrics2.widthPixels;
        int i15 = displayMetrics2.heightPixels;
        float f4 = displayMetrics2.density;
        Math.min(i14 / f4, i15 / f4);
        float f5 = displayMetrics2.heightPixels / displayMetrics2.ydpi;
        float f6 = displayMetrics2.widthPixels / displayMetrics2.xdpi;
        dSqrt = Math.sqrt((f6 * f6) + (f5 * f5));
        if (screenHeight < 1800) {
            i6 = (int) (((double) screenHeight) / 2.6d);
            d = i6;
            i7 = (int) (d / 7.9d);
            if (i6 < 500) {
                i7 = 0;
            }
            Log.i(TAG, "screenSize, size:" + i6 + ", margin:" + i7);
            if (z4) {
                ViewGroup.LayoutParams layoutParams4 = this.ringMain.getLayoutParams();
                layoutParams4.width = i6;
                layoutParams4.height = i6;
                layoutParams = (RelativeLayout.LayoutParams) layoutParams4;
                if (dSqrt <= 5.0d) {
                    i9 = 0;
                    layoutParams.setMargins(0, -20, 0, 0);
                } else {
                    i9 = 0;
                    layoutParams.setMargins(0, -60, 0, 50);
                }
                this.ringMain.setLayoutParams(layoutParams);
                this.seekBar.getLayoutParams();
                int i16 = (int) (d / 1.05d);
                RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(i16, i16);
                layoutParams5.setMargins(i9, i9, i9, i9);
                this.seekBar.setLayoutParams(layoutParams5);
                ((TextView) findViewById(R.id.text_value)).setTextSize(40.0f);
            }
            LinearLayout linearLayout4 = (LinearLayout) findViewById(R.id.linear_diagnostic_analytics);
            marginLayoutParams = (ViewGroup.MarginLayoutParams) linearLayout4.getLayoutParams();
            if (dSqrt < 5.0d) {
                i8 = 0;
                marginLayoutParams.setMargins(0, 0, 0, -20);
            } else {
                i8 = 0;
                marginLayoutParams.setMargins(0, 0, 0, -50);
            }
            linearLayout4.setLayoutParams(marginLayoutParams);
            LinearLayout linearLayout5 = (LinearLayout) findViewById(R.id.layout_button);
            marginLayoutParams2 = (ViewGroup.MarginLayoutParams) linearLayout5.getLayoutParams();
            if (dSqrt < 5.0d) {
                marginLayoutParams2.setMargins(i8, i8, i8, -20);
            } else {
                marginLayoutParams2.setMargins(i8, i8, i8, i8);
            }
            linearLayout5.setLayoutParams(marginLayoutParams2);
        }
        i = Calendar.getInstance().get(7);
        if (i < 2) {
            i2 = 6;
        } else {
            i2 = i - 2;
        }
        this.graphWeek = i2;
        Log.i(TAG, "weekday: " + i2);
        this.modeStory = -1;
        storyArray = new StoryArray[1024];
        clearStory();
        startPointStory = 0;
        storyDayArray = new StoryArray[1024];
        this.modeGraph = -1;
        graphArray = new GraphArray[5040];
        clearGraph();
        startPointGraph = 0;
        mCatList = new ArrayList<>();
        viewStory();
        setBroadcast();
        registerReceiver(this.bluetoothReceiver, new IntentFilter("android.bluetooth.adapter.action.STATE_CHANGED"));
        this.layoutHeater = (RelativeLayout) findViewById(R.id.layout_heater);
        this.layoutPump = findViewById(R.id.layout_pump);
        this.layoutVent = (RelativeLayout) findViewById(R.id.layout_ventilation);
        this.seekHeaterWait = (CircularSeekBar) findViewById(R.id.seek_heater_wait_command);
        this.seekPumpWait = (CircularSeekBar) findViewById(R.id.seek_pump_wait_command);
        this.seekVentilationWait = (CircularSeekBar) findViewById(R.id.seek_ventilation_wait_command);
        setSimpleView(sharedPreferences.getBoolean("STATE_SIMPLE_THEME", false));
        boolean z9 = sharedPreferences.getBoolean("STATE_INFINITE_SCREEN_PRESSED", false);
        this.isInfiniteScreenPressed = z9;
        setInfiniteScreenMode(z9);
        this.isDarkPressed = sharedPreferences.getBoolean("STATE_DARK_PRESSED", false);
        this.isLightPressed = sharedPreferences.getBoolean("STATE_LIGHT_PRESSED", false);
        this.isSystemPressed = sharedPreferences.getBoolean("STATE_SYSTEM_PRESSED", true);
        setTheme();
        textView = (TextView) findViewById(R.id.devices_edit);
        i3 = getResources().getConfiguration().uiMode & 48;
        if (z4) {
            if (i3 != 16) {
                textView.setBackgroundResource(R.drawable.inactive_middle_btn);
            } else if (i3 == 32) {
                textView.setBackgroundResource(R.drawable.dark_active_middle_btn_back);
            }
        }
        ((LinearLayout) findViewById(R.id.linear_diagnostic_analytics)).setVisibility(0);
        Log.i(TAG, "nightModeFlags: " + i3);
        if (z4) {
            this.isShortPressed = sharedPreferences.getBoolean("STATE_SHORT_PRESSED", true);
            z = false;
        } else {
            z = false;
            this.isShortPressed = false;
        }
        z2 = sharedPreferences.getBoolean("STATE_CONTRAST_THEME", z);
        if (z2) {
            setContrastView(z2);
        }
        if (Control.isAddingDeviceInSearchBleMode) {
            if (z5) {
                bluetoothAdapter = this.bluetoothAdapter;
                if (bluetoothAdapter == null) {
                }
                this.searchDevicesText.setText(R.string.devices_no_bluetooth);
                this.searchDevicesText.setTextColor(ContextCompat.getColor(getApplicationContext(), R.color.no_bluetooth_text));
                i4 = 0;
                Control.globalIsBleTurnOn = false;
            } else {
                i4 = 0;
            }
            i5 = 8;
        } else {
            i4 = 0;
            i5 = 8;
            this.searchDevicesText.setVisibility(8);
        }
        viewFindViewById2 = findViewById(R.id.image_searchDevice);
        if (!z5) {
            viewFindViewById2.setVisibility(i5);
        } else {
            viewFindViewById2.setVisibility(i5);
        }
        viewFindViewById2.setOnTouchListener(new AnonymousClass3(this, viewFindViewById2, z5));
        if (!z4) {
            this.preloaderHeaterButton = (ProgressBar) findViewById(R.id.preloader_heater_button);
            this.preloaderPumpButton = (ProgressBar) findViewById(R.id.preloader_pump_button);
            this.preloaderVentButton = (ProgressBar) findViewById(R.id.preloader_vent_button);
        }
        setResultTimers();
        setResultSetupBinar();
        setResultSetupBinar10();
        setResultSetupSpheros();
        setResultSetup14TCMini();
        setResultSetupAir();
    }

    /* JADX INFO: renamed from: lambda$onCreate$0$com-ddinform-advers-MainActivity, reason: not valid java name */
    /* synthetic */ void m251lambda$onCreate$0$comddinformadversMainActivity(View view) {
        checkBluetoothConnection();
    }

    /* JADX INFO: renamed from: lambda$onCreate$1$com-ddinform-advers-MainActivity, reason: not valid java name */
    /* synthetic */ void m252lambda$onCreate$1$comddinformadversMainActivity() {
        this.layoutSplashScreen.setVisibility(8);
    }

    /* JADX INFO: renamed from: lambda$onCreate$2$com-ddinform-advers-MainActivity, reason: not valid java name */
    /* synthetic */ void m253lambda$onCreate$2$comddinformadversMainActivity(View view) {
        viewTimers();
    }

    /* JADX INFO: renamed from: lambda$onCreate$3$com-ddinform-advers-MainActivity, reason: not valid java name */
    /* synthetic */ void m254lambda$onCreate$3$comddinformadversMainActivity(View view) {
        viewTimers();
    }

    /* JADX INFO: renamed from: lambda$onCreate$4$com-ddinform-advers-MainActivity, reason: not valid java name */
    /* synthetic */ void m255lambda$onCreate$4$comddinformadversMainActivity(View view) {
        viewTimers();
    }

    /* JADX INFO: renamed from: lambda$onCreate$5$com-ddinform-advers-MainActivity, reason: not valid java name */
    /* synthetic */ void m256lambda$onCreate$5$comddinformadversMainActivity(View view) {
        viewSetup();
    }

    /* JADX INFO: renamed from: lambda$onCreate$6$com-ddinform-advers-MainActivity, reason: not valid java name */
    /* synthetic */ void m257lambda$onCreate$6$comddinformadversMainActivity(View view) {
        viewSetup();
    }

    /* JADX INFO: renamed from: lambda$onCreate$7$com-ddinform-advers-MainActivity, reason: not valid java name */
    /* synthetic */ void m258lambda$onCreate$7$comddinformadversMainActivity(View view) {
        viewSetup();
    }

    /* JADX INFO: renamed from: lambda$onCreate$8$com-ddinform-advers-MainActivity, reason: not valid java name */
    /* synthetic */ void m259lambda$onCreate$8$comddinformadversMainActivity(View view) {
        SharedPreferences sharedPreferences = getSharedPreferences("user", 0);
        if (sharedPreferences.getBoolean(Preferences.KEY_MODEM_DRAGONFLY, false)) {
            if (sharedPreferences.getBoolean(Preferences.KEY_LET_OPEN_HEATER_ERROR, false)) {
                viewMainBottomSheetDialog(getSupportFragmentManager(), new DragonflyHeaterErrorDialog(), "DragonflyHeaterErrorDialog");
                return;
            }
            return;
        }
        if (sharedPreferences.getBoolean(Preferences.KEY_LET_OPEN_HEATER_ERROR, false)) {
            viewMainBottomSheetDialog(getSupportFragmentManager(), new BleHeaterErrorDialog(), "BleHeaterErrorDialog");
        }
    }

    /* JADX INFO: renamed from: lambda$onCreate$9$com-ddinform-advers-MainActivity, reason: not valid java name */
    /* synthetic */ void m260lambda$onCreate$9$comddinformadversMainActivity() {
        Control.isChangedSavedDevice = false;
        this.devices.addDevice();
        Control.isDisableBackToFinishedSession = false;
        Log.i(TAG, "Save idHeater isAddingDragonfly:" + this.idSessionDragonFlyModem);
        this.devices.terminal.idHeater = this.idSessionDragonFlyModem;
        this.devices.terminal.idDragonFly = this.idSessionDragonFlyModem;
        try {
            this.devices.listDrawer.get(this.devices.listDrawerPosition).heaterId = this.idSessionDragonFlyModem;
            this.devices.listDrawer.get(this.devices.listDrawerPosition).id = this.idSessionDragonFlyModem;
        } catch (Exception e) {
            Log.e(TAG, "catch idHeater, error:" + e);
        }
        this.devices.saveHeaterIdDevice();
    }

    /* JADX INFO: renamed from: com.ddinform.advers.MainActivity$3, reason: invalid class name */
    class AnonymousClass3 extends OnSwipeTouchListener {
        final /* synthetic */ boolean val$isBLE;

        @Override // com.ddinform.advers.utils.extensions.OnSwipeTouchListener
        public void onSwipeLeft() {
        }

        @Override // com.ddinform.advers.utils.extensions.OnSwipeTouchListener
        public void onSwipeRight() {
        }

        @Override // com.ddinform.advers.utils.extensions.OnSwipeTouchListener
        public void onSwipeTop() {
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass3(Context context, View view, boolean z) {
            super(context, view);
            this.val$isBLE = z;
        }

        @Override // com.ddinform.advers.utils.extensions.OnSwipeTouchListener
        public void onSwipeBottom() {
            if (ContextCompat.checkSelfPermission(MainActivity.this, "android.permission.ACCESS_FINE_LOCATION") != 0) {
                if (MainActivity.this.bluetoothAdapter.isEnabled()) {
                    AlertDialog.Builder builder = new AlertDialog.Builder(MainActivity.this);
                    builder.setTitle(R.string.location_permission_title);
                    builder.setMessage(R.string.location_permission_message);
                    builder.setPositiveButton(android.R.string.ok, new DialogInterface.OnClickListener() { // from class: com.ddinform.advers.MainActivity$3$$ExternalSyntheticLambda0
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i) {
                            this.f$0.m278lambda$onSwipeBottom$0$comddinformadversMainActivity$3(dialogInterface, i);
                        }
                    });
                    builder.setCancelable(false);
                    builder.show();
                    Control.globalIsBleTurnOn = true;
                    return;
                }
                return;
            }
            if (this.val$isBLE && Control.isSearchingBleDevices) {
                MainActivity.this.devices.isSearchNewDevice = true;
                MainActivity.this.devices.startScan();
            }
            Intent intent = new Intent(Intents.MAIN_BROADCAST_ACTION);
            Control.isSearching = true;
            intent.putExtra(Intents.INTENT_SEARCH_DEVICE, Control.isSearching);
            MainActivity.this.sendBroadcast(intent);
            if (MainActivity.this.bluetoothAdapter.isEnabled()) {
                Toast.makeText(MainActivity.this.getApplicationContext(), R.string.toast_search_devices, 0).show();
                Control.globalIsBleTurnOn = true;
            } else {
                Toast.makeText(MainActivity.this.getApplicationContext(), R.string.toast_turn_off_bluetooth, 0).show();
                Control.globalIsBleTurnOn = false;
            }
        }

        /* JADX INFO: renamed from: lambda$onSwipeBottom$0$com-ddinform-advers-MainActivity$3, reason: not valid java name */
        /* synthetic */ void m278lambda$onSwipeBottom$0$comddinformadversMainActivity$3(DialogInterface dialogInterface, int i) {
            MainActivity.this.checkPermissions();
        }
    }

    public void onNewIntent(Intent intent, ComponentCaller componentCaller) {
        super.onNewIntent(intent, componentCaller);
        setIntent(intent);
        if (intent.getBooleanExtra(Intents.INTENT_BACK_TO_ACTIVE_CONNECTION_FROM_SELECTION, false)) {
            View viewFindViewById = findViewById(R.id.relative_main);
            View viewFindViewById2 = findViewById(R.id.linear_devices);
            if (viewFindViewById != null && viewFindViewById2 != null) {
                viewFindViewById2.setVisibility(8);
                viewFindViewById.setVisibility(0);
            }
            TextView textView = this.textDevicesBack;
            if (textView != null && this.leftBackChevron != null) {
                textView.setVisibility(8);
                this.leftBackChevron.setVisibility(8);
            }
            if (Objects.equals(Control.currentDevice, "BLE")) {
                Log.i(TAG, "isBackToCurrentConnection BLE");
                Control.isReloadOnMainScreen = true;
                recreateMainActivity();
                new HelperHttp(getApplicationContext(), Intents.INTENT_INSTALLATION_LOCATION, Intents.INTENT_HEATER_INFO_DRAGONFLY, Intents.INTENT_HEATER_INFO_DRAGONFLY, null).getHeaterInfo(URL.HEATER_INFO, "onNewIntent");
                return;
            }
            if (Objects.equals(Control.currentDevice, "DragonFly")) {
                Log.i(TAG, "isBackToCurrentConnection DragonFly");
                Control.isReloadOnMainScreen = true;
                Control.socketOldStage = "";
                recreateMainActivity();
                new HelperHttp(getApplicationContext(), Intents.INTENT_INSTALLATION_LOCATION, Intents.INTENT_HEATER_INFO_DRAGONFLY, Intents.INTENT_HEATER_INFO_DRAGONFLY, null).getHeaterInfo(URL.HEATER_INFO, "onNewIntent");
                return;
            }
            if (Objects.equals(Control.currentDevice, "ECO")) {
                Log.i(TAG, "isBackToCurrentConnection ECO");
                Control.isReloadOnMainScreen = true;
                recreateMainActivity();
            }
        }
    }

    /* JADX INFO: renamed from: com.ddinform.advers.MainActivity$4, reason: invalid class name */
    class AnonymousClass4 extends BroadcastReceiver {
        AnonymousClass4() {
        }

        /* JADX WARN: Code duplicated, block: B:1014:0x243f  */
        /* JADX WARN: Code duplicated, block: B:26:0x00af  */
        /* JADX WARN: Code duplicated, block: B:298:0x0a9f A[PHI: r21
          0x0a9f: PHI (r21v9 int) = (r21v3 int), (r21v4 int), (r21v5 int), (r21v6 int), (r21v7 int), (r21v8 int), (r21v10 int) binds: [B:297:0x0a9d, B:293:0x0a90, B:289:0x0a83, B:285:0x0a74, B:281:0x0a66, B:277:0x0a58, B:273:0x0a4a] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:739:0x1dd7  */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r11v34 */
        /* JADX WARN: Type inference failed for: r11v35, types: [boolean, int] */
        /* JADX WARN: Type inference failed for: r11v40 */
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            SharedPreferences sharedPreferences;
            int i;
            boolean z;
            int i2;
            SharedPreferences sharedPreferences2;
            boolean z2;
            boolean z3;
            boolean z4;
            ?? r11;
            String str;
            boolean z5;
            int i3;
            String str2;
            byte b;
            boolean z6;
            Bundle extras = intent.getExtras();
            if (extras != 0) {
                extras.getBoolean(Intents.INTENT_COMMAND_VIEW_CONTROL, Control.isCommandViewControl);
                if (MainActivity.this.devices != null && MainActivity.this.devices.terminal != null && MainActivity.this.devices.terminal.control != null && MainActivity.this.devices.listDrawerPosition >= 0) {
                    if (MainActivity.this.devices.listDrawerPosition < MainActivity.this.devices.listDrawer.size()) {
                        boolean z7 = MainActivity.this.devices.listDrawer.get(MainActivity.this.devices.listDrawerPosition).isOnlineWeb;
                        z6 = MainActivity.this.devices.listDrawer.get(MainActivity.this.devices.listDrawerPosition).isOnlineBle;
                    } else {
                        z6 = false;
                    }
                    SharedPreferences sharedPreferences3 = MainActivity.this.getSharedPreferences("user", 0);
                    boolean z8 = sharedPreferences3.getBoolean(Preferences.KEY_MODEM_DRAGONFLY, false);
                    sharedPreferences3.getBoolean(Preferences.KEY_MODEM_ECO_DEVICE, false);
                    if (!z6) {
                        Terminal terminal = MainActivity.this.devices.terminal;
                        if (!z8 ? terminal.ecoServer != null : terminal.dragonflyServer != null) {
                            Control.globalIsOnlineWeb = true;
                            Control.globalIsOnlineBle = false;
                        } else {
                            Control.globalIsOnlineBle = true;
                            Control.globalIsOnlineWeb = false;
                        }
                    } else {
                        Control.globalIsOnlineBle = true;
                        Control.globalIsOnlineWeb = false;
                    }
                }
                int[] intArray = extras.getIntArray(Intents.INTENT_RX_STORY_ARRAY);
                if (intArray != null) {
                    if (MainActivity.this.listStory == null) {
                        Log.i(MainActivity.TAG, "listStoryBroadcast, listStory:" + MainActivity.this.listStory);
                        Log.i(MainActivity.TAG, "listStoryBroadcast, rx_story_array:" + intArray);
                    } else {
                        Log.i(MainActivity.TAG, "listStoryBroadcast, listStory:" + MainActivity.this.listStory);
                    }
                    MainActivity.this.setStory(intArray);
                }
                if (extras.getBoolean(Intents.INTENT_VIEW_STORY)) {
                    MainActivity.this.viewStory();
                }
                int[] intArray2 = extras.getIntArray(Intents.INTENT_RX_GRAPH_ARRAY);
                if (intArray2 != null && MainActivity.this.devices != null) {
                    String string = MainActivity.this.getSharedPreferences(Terminal.APP_PREFERENCES, 0).getString(Preferences.KEY_SELECTED_DEVICE, Control.globalSelectedIdDevice);
                    SharedPreferences sharedPreferences4 = MainActivity.this.getSharedPreferences(string, 0);
                    Log.i(MainActivity.TAG, "savedSelectedId: " + string);
                    ArrayList<Terminal.GraphList> arrayListOldProtocolGraphToPreferences = AnalyticsActivity.oldProtocolGraphToPreferences(sharedPreferences4, intArray2);
                    if (MainActivity.this.devices.terminal != null) {
                        SharedPreferences sharedPreferences5 = MainActivity.this.getSharedPreferences("user", 0);
                        boolean z9 = sharedPreferences5.getBoolean(Preferences.KEY_MODEM_DRAGONFLY, false);
                        boolean z10 = sharedPreferences5.getBoolean(Preferences.KEY_MODEM_ECO_DEVICE, false);
                        Terminal terminal2 = MainActivity.this.devices.terminal;
                        if (!z9 ? terminal2.ecoServer != null : terminal2.dragonflyServer != null) {
                            if (z9) {
                                MainActivity.this.devices.terminal.dragonflyServer.setGraphs(arrayListOldProtocolGraphToPreferences);
                            } else if (z10) {
                                MainActivity.this.devices.terminal.ecoServer.setGraphs(arrayListOldProtocolGraphToPreferences);
                            }
                        }
                    }
                }
                String string2 = extras.getString(Intents.INTENT_TEXT_TIMERS);
                if (string2 != null && MainActivity.this.devices != null) {
                    if (MainActivity.this.devices.terminal != null && MainActivity.this.devices.terminal.control != null) {
                        MainActivity.this.devices.terminal.control.setTextTimers(string2);
                    }
                    if (MainActivity.this.devices.controlDemo != null) {
                        MainActivity.this.devices.controlDemo.setTextTimers(string2);
                    }
                }
                String string3 = extras.getString("NAME_DEVICE");
                SharedPreferences sharedPreferences6 = MainActivity.this.getSharedPreferences("user", 0);
                boolean z11 = sharedPreferences6.getBoolean(Preferences.KEY_MODEM_DRAGONFLY, false);
                final boolean z12 = sharedPreferences6.getBoolean(Preferences.KEY_MODEM_ECO_DEVICE, false);
                boolean z13 = sharedPreferences6.getBoolean(Preferences.KEY_BLE_DEVICE, false);
                if (z12 && string3 != null) {
                    Log.i(MainActivity.TAG, "name_device: " + string3);
                    if (MainActivity.this.devices != null && MainActivity.this.devices.listDrawerPosition >= 0 && MainActivity.this.devices.listDrawerPosition < MainActivity.this.devices.listDrawer.size()) {
                        MainActivity.this.devices.listDrawer.get(MainActivity.this.devices.listDrawerPosition).name = string3;
                        MainActivity.this.devices.saveNameDevice();
                        if (!MainActivity.this.devices.listDrawer.get(MainActivity.this.devices.listDrawerPosition).isOnlineBle && !MainActivity.this.devices.listDrawer.get(MainActivity.this.devices.listDrawerPosition).isOnlineWeb) {
                            MainActivity.this.devices.setTextNameDeviceOffline(-1);
                        } else {
                            MainActivity.this.devices.setTextNameDeviceOnline();
                        }
                    }
                }
                SharedPreferences sharedPreferences7 = MainActivity.this.getSharedPreferences(MainActivity.this.getSharedPreferences(Terminal.APP_PREFERENCES, 0).getString(Preferences.KEY_SELECTED_DEVICE, Control.globalSelectedIdDevice), 0);
                boolean z14 = sharedPreferences6.getBoolean(Preferences.KEY_HAS_SAVED_CONNECTION, false);
                boolean z15 = sharedPreferences6.getBoolean(Preferences.KEY_SET_HEATER_INSTALLATION_FORM_FINISHED, false);
                boolean z16 = sharedPreferences6.getBoolean(Preferences.KEY_IS_LET_SHOW_MAIN_SCREEN, false);
                if (extras.getBoolean(Intents.INTENT_ADD_NEW_DEVICE_FROM_LIST, false)) {
                    MainActivity.this.startActivity(new Intent(MainActivity.this, (Class<?>) SelectionDeviceActivity.class));
                }
                final boolean z17 = sharedPreferences7.getBoolean("USER_APPROVED_NO_ACTUAL_BLE_VERSION", false);
                boolean z18 = extras.getBoolean(Intents.INTENT_NO_SERIAL_NUMBER, false);
                boolean z19 = extras.getBoolean("USER_APPROVED_NO_ACTUAL_BLE_VERSION", false);
                Log.i(MainActivity.TAG, "isShowNoSerialNumberFromBleProtocolMessage: " + z18);
                Log.i(MainActivity.TAG, "isUserApprovedNoActualBleVersion: " + z19);
                final boolean z20 = sharedPreferences7.getBoolean(Preferences.KEY_TOKEN_IS_SERVICE, false);
                boolean z21 = extras.getBoolean(Intents.INTENT_ACCEPTED_BLE_CONNECT, false);
                Log.i(MainActivity.TAG, "isAcceptedBleConnection: " + z21 + " Control.isAcceptedBLE: " + Control.isAcceptedBLE);
                TextView textView = (TextView) MainActivity.this.findViewById(R.id.control_obj_name);
                StringBuilder sb = new StringBuilder("ACCEPT TEXT: ");
                sb.append(textView.getText().toString());
                Log.i(MainActivity.TAG, sb.toString());
                if (textView.getText().toString().contains("Подтвердите действие, нажав на") && !z21 && Control.showAcceptBleDialog) {
                    BluetoothAcceptConnectionDialog bluetoothAcceptConnectionDialog = new BluetoothAcceptConnectionDialog();
                    MainActivity mainActivity = MainActivity.this;
                    mainActivity.viewMainBottomSheetDialog(mainActivity.getSupportFragmentManager(), bluetoothAcceptConnectionDialog, "BluetoothAcceptConnectionDialog");
                    MainActivity.this.isCheckingBle = true;
                    View viewFindViewById = MainActivity.this.findViewById(R.id.relative_main);
                    View viewFindViewById2 = MainActivity.this.findViewById(R.id.linear_devices);
                    if (!Control.isPu28Protocol1) {
                        if (viewFindViewById != null && viewFindViewById2 != null) {
                            viewFindViewById.setVisibility(8);
                            viewFindViewById2.setVisibility(8);
                        }
                        if (MainActivity.this.textDevicesBack != null && MainActivity.this.leftBackChevron != null) {
                            MainActivity.this.textDevicesBack.setVisibility(8);
                            MainActivity.this.leftBackChevron.setVisibility(8);
                        }
                    } else {
                        if (viewFindViewById != null && viewFindViewById2 != null) {
                            viewFindViewById.setVisibility(8);
                            viewFindViewById2.setVisibility(8);
                        }
                        if (MainActivity.this.textDevicesBack != null && MainActivity.this.leftBackChevron != null) {
                            MainActivity.this.textDevicesBack.setVisibility(8);
                            MainActivity.this.leftBackChevron.setVisibility(8);
                        }
                    }
                    Control.showAcceptBleDialog = false;
                }
                String string4 = extras.getString(Intents.INTENT_HEATER_INFO_BLE_MAIN, null);
                if (z13 && string4 != null) {
                    MainActivity.this.parsingGetHeaterInfoBle(string4);
                    Log.i(MainActivity.TAG, "heaterInfoBle: " + string4);
                }
                if (z21) {
                    textView.setVisibility(0);
                    if (Control.showBleCheckMessage) {
                        boolean z22 = sharedPreferences6.getBoolean(Preferences.KEY_IS_CHECKED_BLE_DATA, false);
                        Log.i(MainActivity.TAG, "isCheckedBleData: " + z22);
                        MainActivity.this.isCheckingBle = true;
                        View viewFindViewById3 = MainActivity.this.findViewById(R.id.relative_main);
                        View viewFindViewById4 = MainActivity.this.findViewById(R.id.linear_devices);
                        if (!Control.isPu28Protocol1) {
                            if (viewFindViewById3 != null && viewFindViewById4 != null) {
                                viewFindViewById3.setVisibility(8);
                                viewFindViewById4.setVisibility(8);
                            }
                            if (MainActivity.this.textDevicesBack != null && MainActivity.this.leftBackChevron != null) {
                                MainActivity.this.textDevicesBack.setVisibility(8);
                                MainActivity.this.leftBackChevron.setVisibility(8);
                            }
                        }
                        if (!z22) {
                            if (Control.isPu28Protocol1) {
                                Toast.makeText(MainActivity.this.getApplicationContext(), R.string.toast_check_pu28_data, 1).show();
                            } else {
                                Toast.makeText(MainActivity.this.getApplicationContext(), R.string.toast_check_ble_data, 1).show();
                            }
                        }
                        Control.showBleCheckMessage = false;
                    }
                    Handler handler = new Handler();
                    Runnable runnable = new Runnable() { // from class: com.ddinform.advers.MainActivity$4$$ExternalSyntheticLambda1
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f$0.m279lambda$onReceive$0$comddinformadversMainActivity$4(z20, z12, z17);
                        }
                    };
                    sharedPreferences = sharedPreferences6;
                    handler.postDelayed(runnable, DragonflyTimersSender.SEND_DELAY_MS);
                    if (Control.isPu28Protocol1) {
                        Intent intent2 = new Intent(Intents.INTENT_WAIT_ACCEPT_BLE_DIALOG);
                        intent2.putExtra(Intents.INTENT_CLOSE_ACCEPTED_BLE_DIALOG, true);
                        MainActivity.this.sendBroadcast(intent2);
                    }
                } else {
                    sharedPreferences = sharedPreferences6;
                }
                if (extras.getBoolean(Intents.INTENT_SERVICE_HEATER_FORM, false)) {
                    new Handler().postDelayed(new Runnable() { // from class: com.ddinform.advers.MainActivity$4$$ExternalSyntheticLambda2
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f$0.m281lambda$onReceive$2$comddinformadversMainActivity$4(z12);
                        }
                    }, 2000L);
                }
                String string5 = extras.getString(Intents.INTENT_SHOW_MAIN_AFTER_INSTALLATION_LOCATION_BLE, null);
                if (string5 != null) {
                    MainActivity.this.isCheckingBle = false;
                    Control.isBleAuthFinished = true;
                    Control.stage = -2;
                    Control.isReloadOnMainScreen = true;
                    Control.isDisableBackToFinishedSession = false;
                    View viewFindViewById5 = MainActivity.this.findViewById(R.id.relative_main);
                    View viewFindViewById6 = MainActivity.this.findViewById(R.id.linear_devices);
                    SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                    editorEdit.putBoolean(Preferences.KEY_HAS_SESSION_DELETED, false);
                    editorEdit.apply();
                    if (viewFindViewById5 != null && viewFindViewById6 != null) {
                        viewFindViewById6.setVisibility(8);
                        viewFindViewById5.setVisibility(0);
                        if (MainActivity.this.textDevicesBack != null && MainActivity.this.leftBackChevron != null) {
                            MainActivity.this.textDevicesBack.setVisibility(8);
                            MainActivity.this.leftBackChevron.setVisibility(8);
                        }
                    }
                    if (MainActivity.this.devices != null && MainActivity.this.devices.listDrawerPosition >= 0 && MainActivity.this.devices.listDrawerPosition < MainActivity.this.devices.listDrawer.size()) {
                        MainActivity.this.devices.listDrawer.get(MainActivity.this.devices.listDrawerPosition).name = string5;
                        MainActivity.this.devices.saveNameDevice();
                        if (MainActivity.this.devices.listDrawer.get(MainActivity.this.devices.listDrawerPosition).isOnlineBle || MainActivity.this.devices.listDrawer.get(MainActivity.this.devices.listDrawerPosition).isOnlineWeb) {
                            MainActivity.this.devices.setTextNameDeviceOnline();
                        }
                    }
                    if (z13 && MainActivity.this.devices != null && MainActivity.this.devices.listDrawerPosition >= 0 && MainActivity.this.devices.listDrawerPosition < MainActivity.this.devices.listDrawer.size()) {
                        int lastNonEmptyIdIndex = MainActivity.this.devices.getLastNonEmptyIdIndex(MainActivity.this.devices.devicesId);
                        Log.i(MainActivity.TAG, "GET LAST ITEM INDEX BLE: " + lastNonEmptyIdIndex);
                        SharedPreferences.Editor editorEdit2 = MainActivity.this.getSharedPreferences(Terminal.APP_PREFERENCES, 0).edit();
                        editorEdit2.putInt(Preferences.KEY_PRIORITY_POSITION, lastNonEmptyIdIndex);
                        editorEdit2.apply();
                    }
                    if (Control.isPu28Protocol1) {
                        Log.i(MainActivity.TAG, "Control.globalPu28AuthKey: " + Control.globalPu28AuthKey);
                    }
                    MainActivity.this.recreateMainActivity();
                }
                if (extras.getBoolean(Intents.INTENT_SHOW_BLE_HEATER_ERROR_MAIN, false)) {
                    View viewFindViewById7 = MainActivity.this.findViewById(R.id.linear_heater_error);
                    TextView textView2 = (TextView) MainActivity.this.findViewById(R.id.text_heater_error);
                    SharedPreferences.Editor editorEdit3 = sharedPreferences.edit();
                    editorEdit3.putBoolean(Preferences.KEY_LET_OPEN_HEATER_ERROR, true);
                    editorEdit3.apply();
                    if (viewFindViewById7 != null && textView2 != null) {
                        viewFindViewById7.setVisibility(0);
                        textView2.setVisibility(0);
                    }
                    int i4 = extras.getInt(Intents.INTENT_HEATER_ERROR_CODE, Control.faultCode);
                    extras.getString(Intents.INTENT_HEATER_ERROR_NAME, Control.faultName);
                    if (textView2 != null) {
                        textView2.setText("Код " + i4);
                    }
                }
                if (extras.getBoolean(Intents.INTENT_BLE_HEATER_ERROR_HIDE, false)) {
                    View viewFindViewById8 = MainActivity.this.findViewById(R.id.linear_heater_error);
                    TextView textView3 = (TextView) MainActivity.this.findViewById(R.id.text_heater_error);
                    if (viewFindViewById8 != null && textView3 != null) {
                        viewFindViewById8.setVisibility(8);
                        textView3.setVisibility(8);
                        textView3.setText("");
                    }
                    SharedPreferences.Editor editorEdit4 = sharedPreferences.edit();
                    editorEdit4.putBoolean(Preferences.KEY_LET_OPEN_HEATER_ERROR, false);
                    editorEdit4.apply();
                }
                if (extras.getString(Intents.INTENT_401_BLE, null) != null) {
                    MainActivity.this.handlerBle401();
                }
                String string6 = extras.getString(Intents.INTENT_SETTINGS_BLE_UPDATE_PROFILE_TO_MAIN, null);
                if (string6 != null && MainActivity.this.devices != null && MainActivity.this.devices.listDrawerPosition >= 0 && MainActivity.this.devices.listDrawerPosition < MainActivity.this.devices.listDrawer.size()) {
                    MainActivity.this.devices.listDrawer.get(MainActivity.this.devices.listDrawerPosition).name = string6;
                    MainActivity.this.devices.saveNameDevice();
                    if (MainActivity.this.devices.listDrawer.get(MainActivity.this.devices.listDrawerPosition).isOnlineBle || MainActivity.this.devices.listDrawer.get(MainActivity.this.devices.listDrawerPosition).isOnlineWeb) {
                        MainActivity.this.devices.setTextNameDeviceOnline();
                    }
                }
                String string7 = extras.getString(Intents.INTENT_SHOW_MAIN_AFTER_INSTALLATION_LOCATION_DRAGONFLY, null);
                if (string7 != null) {
                    Control.isDragonflyCheckButtons = true;
                    Control.isReloadOnMainScreen = true;
                    Control.socketOldStage = "";
                    MainActivity.this.isRecreating = true;
                    SharedPreferences.Editor editorEdit5 = sharedPreferences.edit();
                    editorEdit5.putBoolean(Preferences.KEY_SET_HEATER_INSTALLATION_START_SOCKET, true);
                    editorEdit5.putBoolean(Preferences.KEY_HAS_SESSION_DELETED, false);
                    editorEdit5.apply();
                    View viewFindViewById9 = MainActivity.this.findViewById(R.id.relative_main);
                    View viewFindViewById10 = MainActivity.this.findViewById(R.id.linear_devices);
                    if (viewFindViewById9 != null && viewFindViewById10 != null) {
                        viewFindViewById10.setVisibility(8);
                        viewFindViewById9.setVisibility(0);
                        if (MainActivity.this.textDevicesBack != null && MainActivity.this.leftBackChevron != null) {
                            MainActivity.this.textDevicesBack.setVisibility(8);
                            MainActivity.this.leftBackChevron.setVisibility(8);
                        }
                    }
                    if (MainActivity.this.devices != null && MainActivity.this.devices.listDrawerPosition >= 0 && MainActivity.this.devices.listDrawerPosition < MainActivity.this.devices.listDrawer.size()) {
                        int lastNonEmptyIdIndex2 = MainActivity.this.devices.getLastNonEmptyIdIndex(MainActivity.this.devices.devicesId);
                        Log.i(MainActivity.TAG, "GET LAST ITEM INDEX DRAGONFLY : " + lastNonEmptyIdIndex2);
                        SharedPreferences.Editor editorEdit6 = MainActivity.this.getSharedPreferences(Terminal.APP_PREFERENCES, 0).edit();
                        editorEdit6.putInt(Preferences.KEY_PRIORITY_POSITION, lastNonEmptyIdIndex2);
                        editorEdit6.apply();
                    }
                    if (MainActivity.this.devices != null && MainActivity.this.devices.listDrawerPosition >= 0 && MainActivity.this.devices.listDrawerPosition < MainActivity.this.devices.listDrawer.size()) {
                        MainActivity.this.devices.listDrawer.get(MainActivity.this.devices.listDrawerPosition).name = string7;
                        MainActivity.this.devices.saveNameDevice();
                        MainActivity.this.devices.setTextNameDeviceOnline();
                    }
                    MainActivity.this.recreateMainActivity();
                    if (!z12) {
                        new HelperHttp(MainActivity.this.getApplicationContext(), Intents.INTENT_INSTALLATION_LOCATION, Intents.INTENT_HEATER_INFO_DRAGONFLY, Intents.INTENT_HEATER_INFO_DRAGONFLY, null).getHeaterInfo(URL.HEATER_INFO, "isAddingDragonfly");
                    }
                }
                String string8 = extras.getString(Intents.INTENT_SETTINGS_DRAGONFLY_UPDATE_PROFILE_TO_MAIN, null);
                if (string8 != null && MainActivity.this.devices != null && MainActivity.this.devices.listDrawerPosition >= 0 && MainActivity.this.devices.listDrawerPosition < MainActivity.this.devices.listDrawer.size()) {
                    MainActivity.this.devices.listDrawer.get(MainActivity.this.devices.listDrawerPosition).name = string8;
                    MainActivity.this.devices.saveNameDevice();
                    ((TextView) MainActivity.this.findViewById(R.id.control_obj_name)).setText(string8);
                    if (!MainActivity.this.devices.listDrawer.get(MainActivity.this.devices.listDrawerPosition).isOnlineBle && MainActivity.this.devices.listDrawer.get(MainActivity.this.devices.listDrawerPosition).isOnlineWeb) {
                        MainActivity.this.devices.setTextNameDeviceOnlineDragonfly();
                    } else {
                        MainActivity.this.devices.setTextNameDeviceOnlineDragonfly();
                    }
                }
                if (extras.getBoolean(Intents.INTENT_SHOW_DRAGONFLY_HEATER_ERROR_MAIN, false)) {
                    View viewFindViewById11 = MainActivity.this.findViewById(R.id.linear_heater_error);
                    TextView textView4 = (TextView) MainActivity.this.findViewById(R.id.text_heater_error);
                    SharedPreferences.Editor editorEdit7 = sharedPreferences.edit();
                    editorEdit7.putBoolean(Preferences.KEY_LET_OPEN_HEATER_ERROR, true);
                    editorEdit7.apply();
                    if (viewFindViewById11 != null && textView4 != null) {
                        viewFindViewById11.setVisibility(0);
                        textView4.setVisibility(0);
                    }
                    int i5 = extras.getInt(Intents.INTENT_HEATER_ERROR_CODE, Control.faultCode);
                    extras.getString(Intents.INTENT_HEATER_ERROR_NAME, Control.faultName);
                    if (textView4 != null) {
                        textView4.setText("Код " + i5);
                    }
                }
                if (extras.getBoolean(Intents.INTENT_DRAGONFLY_HEATER_ERROR_HIDE, false)) {
                    View viewFindViewById12 = MainActivity.this.findViewById(R.id.linear_heater_error);
                    TextView textView5 = (TextView) MainActivity.this.findViewById(R.id.text_heater_error);
                    if (viewFindViewById12 != null && textView5 != null) {
                        viewFindViewById12.setVisibility(8);
                        textView5.setVisibility(8);
                        textView5.setText("");
                    }
                    SharedPreferences.Editor editorEdit8 = sharedPreferences.edit();
                    editorEdit8.putBoolean(Preferences.KEY_LET_OPEN_HEATER_ERROR, false);
                    editorEdit8.apply();
                }
                String string9 = extras.getString(Intents.INTENT_SOCKET_HEATER_STAGE, null);
                TextView textView6 = (TextView) MainActivity.this.findViewById(R.id.text_heater_stage);
                ImageView imageView = (ImageView) MainActivity.this.findViewById(R.id.icon_heater_stage);
                Log.i(MainActivity.TAG, "socketCardHeaterStage: " + string9);
                if (string9 == null || !z11) {
                    i = 3;
                } else {
                    string9.hashCode();
                    switch (string9.hashCode()) {
                        case -664572875:
                            i = 3;
                            if (!string9.equals(HeaterStages.BLOCKING)) {
                                b = -1;
                            } else {
                                b = 0;
                            }
                            break;
                        case -466615865:
                            i = 3;
                            if (!string9.equals(HeaterStages.CIRCULATION)) {
                                b = -1;
                            } else {
                                b = 1;
                            }
                            break;
                        case -284840886:
                            i = 3;
                            if (!string9.equals("unknown")) {
                                b = -1;
                            } else {
                                b = 2;
                            }
                            break;
                        case 3540994:
                            i = 3;
                            if (!string9.equals("stop")) {
                                b = -1;
                            } else {
                                b = 3;
                            }
                            break;
                        case 3641717:
                            i = 3;
                            if (!string9.equals(HeaterStages.WAIT)) {
                                b = -1;
                            } else {
                                b = 4;
                            }
                            break;
                        case 3655441:
                            i = 3;
                            if (!string9.equals(HeaterStages.WORK)) {
                                b = -1;
                            } else {
                                b = 5;
                            }
                            break;
                        case 108386723:
                            i = 3;
                            if (!string9.equals(HeaterStages.READY)) {
                                b = -1;
                            } else {
                                b = 6;
                            }
                            break;
                        default:
                            b = -1;
                            i = 3;
                            break;
                    }
                    switch (b) {
                        case 0:
                            if (imageView != null) {
                                imageView.setImageResource(R.drawable.orange_stage_icon);
                            }
                            if (textView6 != null) {
                                textView6.setText(R.string.modeHeater_block);
                                textView6.setTextColor(MainActivity.this.getResources().getColorStateList(R.color.stage_orange_color));
                            }
                            if (Control.isDragonflyCheckButtons && MainActivity.this.devices != null && MainActivity.this.devices.terminal != null && MainActivity.this.devices.terminal.control != null && MainActivity.this.devices.terminal.control.btnPump != null && MainActivity.this.devices.terminal.control.btnVentilation != null && MainActivity.this.devices.terminal.control.btnHeater != null) {
                                MainActivity.this.devices.terminal.control.btnHeater.setBackgroundResource(R.drawable.new_inactive_heating_btn);
                                MainActivity.this.devices.terminal.control.btnHeater.setTag("0");
                                MainActivity.this.devices.terminal.control.btnPump.setBackgroundResource(R.drawable.new_inactive_pump_btn);
                                MainActivity.this.devices.terminal.control.btnPump.setTag("0");
                                Control.isHeatingSocketCommandCanBeSent = false;
                                Control.isCirculationSocketCommandCanBeSent = false;
                                MainActivity.this.devices.terminal.control.btnHeater.setAlpha(0.3f);
                                MainActivity.this.devices.terminal.control.btnPump.setAlpha(0.3f);
                                MainActivity.this.devices.terminal.control.btnVentilation.setAlpha(0.3f);
                                MainActivity.this.devices.terminal.control.btnHeater.setClickable(false);
                                MainActivity.this.devices.terminal.control.btnPump.setClickable(false);
                                MainActivity.this.devices.terminal.control.btnVentilation.setClickable(false);
                            }
                            if (Control.isBackToCurrentConnectionStage && MainActivity.this.devices != null && MainActivity.this.devices.terminal != null && MainActivity.this.devices.terminal.control != null && MainActivity.this.devices.terminal.control.btnPump != null && MainActivity.this.devices.terminal.control.btnVentilation != null && MainActivity.this.devices.terminal.control.btnHeater != null) {
                                Control.isHeatingSocketCommandCanBeSent = false;
                                Control.isCirculationSocketCommandCanBeSent = false;
                                MainActivity.this.devices.terminal.control.btnHeater.setBackgroundResource(R.drawable.new_inactive_heating_btn);
                                MainActivity.this.devices.terminal.control.btnHeater.setTag("0");
                                MainActivity.this.devices.terminal.control.btnPump.setBackgroundResource(R.drawable.new_inactive_pump_btn);
                                MainActivity.this.devices.terminal.control.btnPump.setTag("0");
                                MainActivity.this.devices.terminal.control.btnHeater.setAlpha(0.3f);
                                MainActivity.this.devices.terminal.control.btnPump.setAlpha(0.3f);
                                MainActivity.this.devices.terminal.control.btnVentilation.setAlpha(0.3f);
                                MainActivity.this.devices.terminal.control.btnHeater.setClickable(false);
                                MainActivity.this.devices.terminal.control.btnPump.setClickable(false);
                                MainActivity.this.devices.terminal.control.btnVentilation.setClickable(false);
                            }
                            break;
                        case 1:
                            if (Control.isPreheater) {
                                if (imageView != null) {
                                    imageView.setImageResource(R.drawable.dialog_info_icon);
                                }
                                if (textView6 != null) {
                                    textView6.setText(R.string.modeHeater_pump);
                                    textView6.setTextColor(MainActivity.this.getResources().getColorStateList(R.color.stage_blue_color));
                                }
                            } else {
                                if (imageView != null) {
                                    imageView.setImageResource(R.drawable.dialog_info_icon);
                                }
                                if (textView6 != null) {
                                    textView6.setText(R.string.new_modeHeater_ventilation);
                                    textView6.setTextColor(MainActivity.this.getResources().getColorStateList(R.color.stage_blue_color));
                                }
                            }
                            if (Control.isDragonflyCheckButtons && MainActivity.this.devices != null && MainActivity.this.devices.terminal != null && MainActivity.this.devices.terminal.control != null && MainActivity.this.devices.terminal.control.btnPump != null && MainActivity.this.devices.terminal.control.btnVentilation != null && MainActivity.this.devices.terminal.control.btnHeater != null) {
                                Control.isBleHeatingCommandCanBeSent = false;
                                Control.isCirculationSocketCommandCanBeSent = true;
                                Control.isHeatingSocketCommandCanBeSent = false;
                                MainActivity.this.devices.terminal.control.btnPump.setBackgroundResource(R.drawable.new_active_pump_btn);
                                MainActivity.this.devices.terminal.control.btnPump.setTag("1");
                                MainActivity.this.devices.terminal.control.btnVentilation.setBackgroundResource(R.drawable.new_active_ventilation_btn);
                                MainActivity.this.devices.terminal.control.btnVentilation.setTag("1");
                                MainActivity.this.devices.terminal.control.btnHeater.setBackgroundResource(R.drawable.new_inactive_heating_btn);
                                MainActivity.this.devices.terminal.control.btnHeater.setTag("0");
                                MainActivity.this.devices.terminal.control.btnHeater.setAlpha(0.3f);
                                MainActivity.this.devices.terminal.control.btnPump.setAlpha(1.0f);
                                MainActivity.this.devices.terminal.control.btnVentilation.setAlpha(1.0f);
                                MainActivity.this.devices.terminal.control.btnHeater.setClickable(false);
                                MainActivity.this.devices.terminal.control.btnPump.setClickable(true);
                                MainActivity.this.devices.terminal.control.btnVentilation.setClickable(true);
                            }
                            if (Control.isBackToCurrentConnectionStage && MainActivity.this.devices != null && MainActivity.this.devices.terminal != null && MainActivity.this.devices.terminal.control != null && MainActivity.this.devices.terminal.control.btnPump != null && MainActivity.this.devices.terminal.control.btnVentilation != null && MainActivity.this.devices.terminal.control.btnHeater != null) {
                                Control.isBleHeatingCommandCanBeSent = false;
                                Control.isCirculationSocketCommandCanBeSent = true;
                                Control.isHeatingSocketCommandCanBeSent = false;
                                MainActivity.this.devices.terminal.control.btnPump.setBackgroundResource(R.drawable.new_active_pump_btn);
                                MainActivity.this.devices.terminal.control.btnPump.setTag("1");
                                MainActivity.this.devices.terminal.control.btnVentilation.setBackgroundResource(R.drawable.new_active_ventilation_btn);
                                MainActivity.this.devices.terminal.control.btnVentilation.setTag("1");
                                MainActivity.this.devices.terminal.control.btnHeater.setBackgroundResource(R.drawable.new_inactive_heating_btn);
                                MainActivity.this.devices.terminal.control.btnHeater.setTag("0");
                                MainActivity.this.devices.terminal.control.btnHeater.setAlpha(0.3f);
                                MainActivity.this.devices.terminal.control.btnPump.setAlpha(1.0f);
                                MainActivity.this.devices.terminal.control.btnVentilation.setAlpha(1.0f);
                                MainActivity.this.devices.terminal.control.btnHeater.setClickable(false);
                                MainActivity.this.devices.terminal.control.btnPump.setClickable(true);
                                MainActivity.this.devices.terminal.control.btnVentilation.setClickable(true);
                            }
                            break;
                        case 2:
                            if (imageView != null) {
                                imageView.setImageResource(R.drawable.orange_stage_icon);
                            }
                            if (textView6 != null) {
                                textView6.setText(R.string.modeHeater_unknown);
                                textView6.setTextColor(MainActivity.this.getResources().getColorStateList(R.color.stage_orange_color));
                            }
                            if (Control.isDragonflyCheckButtons && MainActivity.this.devices != null && MainActivity.this.devices.terminal != null && MainActivity.this.devices.terminal.control != null && MainActivity.this.devices.terminal.control.btnPump != null && MainActivity.this.devices.terminal.control.btnVentilation != null && MainActivity.this.devices.terminal.control.btnHeater != null) {
                                Control.isHeatingSocketCommandCanBeSent = false;
                                Control.isCirculationSocketCommandCanBeSent = false;
                                MainActivity.this.devices.terminal.control.btnHeater.setBackgroundResource(R.drawable.new_inactive_heating_btn);
                                MainActivity.this.devices.terminal.control.btnHeater.setTag("0");
                                MainActivity.this.devices.terminal.control.btnPump.setBackgroundResource(R.drawable.new_inactive_pump_btn);
                                MainActivity.this.devices.terminal.control.btnPump.setTag("0");
                                MainActivity.this.devices.terminal.control.btnHeater.setAlpha(0.3f);
                                MainActivity.this.devices.terminal.control.btnPump.setAlpha(0.3f);
                                MainActivity.this.devices.terminal.control.btnVentilation.setAlpha(0.3f);
                                MainActivity.this.devices.terminal.control.btnHeater.setClickable(false);
                                MainActivity.this.devices.terminal.control.btnPump.setClickable(false);
                                MainActivity.this.devices.terminal.control.btnVentilation.setClickable(false);
                            }
                            if (Control.isBackToCurrentConnectionStage && MainActivity.this.devices != null && MainActivity.this.devices.terminal != null && MainActivity.this.devices.terminal.control != null && MainActivity.this.devices.terminal.control.btnPump != null && MainActivity.this.devices.terminal.control.btnVentilation != null && MainActivity.this.devices.terminal.control.btnHeater != null) {
                                Control.isHeatingSocketCommandCanBeSent = false;
                                Control.isCirculationSocketCommandCanBeSent = false;
                                MainActivity.this.devices.terminal.control.btnHeater.setBackgroundResource(R.drawable.new_inactive_heating_btn);
                                MainActivity.this.devices.terminal.control.btnHeater.setTag("0");
                                MainActivity.this.devices.terminal.control.btnPump.setBackgroundResource(R.drawable.new_inactive_pump_btn);
                                MainActivity.this.devices.terminal.control.btnPump.setTag("0");
                                MainActivity.this.devices.terminal.control.btnHeater.setAlpha(0.3f);
                                MainActivity.this.devices.terminal.control.btnPump.setAlpha(0.3f);
                                MainActivity.this.devices.terminal.control.btnVentilation.setAlpha(0.3f);
                                MainActivity.this.devices.terminal.control.btnHeater.setClickable(false);
                                MainActivity.this.devices.terminal.control.btnPump.setClickable(false);
                                MainActivity.this.devices.terminal.control.btnVentilation.setClickable(false);
                            }
                            break;
                        case 3:
                            if (imageView != null) {
                                imageView.setImageResource(R.drawable.dialog_info_icon);
                            }
                            if (textView6 != null) {
                                textView6.setText(R.string.modeHeater_dragonfly_stopping);
                                textView6.setTextColor(MainActivity.this.getResources().getColorStateList(R.color.stage_blue_color));
                            }
                            if (MainActivity.this.devices != null && MainActivity.this.devices.terminal != null && MainActivity.this.devices.terminal.control != null && MainActivity.this.devices.terminal.control.btnPump != null && MainActivity.this.devices.terminal.control.btnVentilation != null && MainActivity.this.devices.terminal.control.btnHeater != null) {
                                MainActivity.this.devices.terminal.control.btnPump.setBackgroundResource(R.drawable.new_inactive_pump_btn);
                                MainActivity.this.devices.terminal.control.btnPump.setTag("0");
                                MainActivity.this.devices.terminal.control.btnVentilation.setBackgroundResource(R.drawable.new_inactive_ventilation_btn);
                                MainActivity.this.devices.terminal.control.btnVentilation.setTag("0");
                                MainActivity.this.devices.terminal.control.btnHeater.setBackgroundResource(R.drawable.new_inactive_heating_btn);
                                MainActivity.this.devices.terminal.control.btnHeater.setTag("0");
                                Control.isCirculationSocketCommandCanBeSent = false;
                                Control.isHeatingSocketCommandCanBeSent = false;
                                MainActivity.this.devices.terminal.control.btnHeater.setAlpha(0.3f);
                                MainActivity.this.devices.terminal.control.btnPump.setAlpha(0.3f);
                                MainActivity.this.devices.terminal.control.btnVentilation.setAlpha(0.3f);
                                MainActivity.this.devices.terminal.control.btnHeater.setClickable(false);
                                MainActivity.this.devices.terminal.control.btnPump.setClickable(false);
                                MainActivity.this.devices.terminal.control.btnVentilation.setClickable(false);
                            }
                            if (Control.isBackToCurrentConnectionStage && MainActivity.this.devices != null && MainActivity.this.devices.terminal != null && MainActivity.this.devices.terminal.control != null && MainActivity.this.devices.terminal.control.btnPump != null && MainActivity.this.devices.terminal.control.btnVentilation != null && MainActivity.this.devices.terminal.control.btnHeater != null) {
                                Control.isCirculationSocketCommandCanBeSent = false;
                                Control.isHeatingSocketCommandCanBeSent = false;
                                MainActivity.this.devices.terminal.control.btnPump.setBackgroundResource(R.drawable.new_inactive_pump_btn);
                                MainActivity.this.devices.terminal.control.btnPump.setTag("0");
                                MainActivity.this.devices.terminal.control.btnVentilation.setBackgroundResource(R.drawable.new_inactive_ventilation_btn);
                                MainActivity.this.devices.terminal.control.btnVentilation.setTag("0");
                                MainActivity.this.devices.terminal.control.btnHeater.setBackgroundResource(R.drawable.new_inactive_heating_btn);
                                MainActivity.this.devices.terminal.control.btnHeater.setTag("0");
                                MainActivity.this.devices.terminal.control.btnHeater.setAlpha(0.3f);
                                MainActivity.this.devices.terminal.control.btnPump.setAlpha(0.3f);
                                MainActivity.this.devices.terminal.control.btnVentilation.setAlpha(0.3f);
                                MainActivity.this.devices.terminal.control.btnHeater.setClickable(false);
                                MainActivity.this.devices.terminal.control.btnPump.setClickable(false);
                                MainActivity.this.devices.terminal.control.btnVentilation.setClickable(false);
                            }
                            break;
                        case 4:
                            if (imageView != null) {
                                imageView.setImageResource(R.drawable.dialog_info_icon);
                            }
                            if (textView6 != null) {
                                textView6.setText(R.string.modeHeater_waiting);
                                textView6.setTextColor(MainActivity.this.getResources().getColorStateList(R.color.stage_blue_color));
                            }
                            if (Control.isDragonflyCheckButtons && MainActivity.this.devices != null && MainActivity.this.devices.terminal != null && MainActivity.this.devices.terminal.control != null && MainActivity.this.devices.terminal.control.btnPump != null && MainActivity.this.devices.terminal.control.btnVentilation != null && MainActivity.this.devices.terminal.control.btnHeater != null) {
                                MainActivity.this.devices.terminal.control.btnPump.setBackgroundResource(R.drawable.new_inactive_pump_btn);
                                MainActivity.this.devices.terminal.control.btnPump.setTag("0");
                                MainActivity.this.devices.terminal.control.btnVentilation.setBackgroundResource(R.drawable.new_inactive_ventilation_btn);
                                MainActivity.this.devices.terminal.control.btnVentilation.setTag("0");
                                MainActivity.this.devices.terminal.control.btnHeater.setBackgroundResource(R.drawable.new_active_heating_btn);
                                Control.isBleCirculationCommandCanBeSent = false;
                                MainActivity.this.devices.terminal.control.btnHeater.setTag("1");
                                Control.isCirculationSocketCommandCanBeSent = false;
                                Control.isHeatingSocketCommandCanBeSent = true;
                                MainActivity.this.devices.terminal.control.btnHeater.setAlpha(1.0f);
                                MainActivity.this.devices.terminal.control.btnPump.setAlpha(0.3f);
                                MainActivity.this.devices.terminal.control.btnVentilation.setAlpha(0.3f);
                                MainActivity.this.devices.terminal.control.btnHeater.setClickable(true);
                                MainActivity.this.devices.terminal.control.btnPump.setClickable(false);
                                MainActivity.this.devices.terminal.control.btnVentilation.setClickable(false);
                            }
                            if (Control.isBackToCurrentConnectionStage && MainActivity.this.devices != null && MainActivity.this.devices.terminal != null && MainActivity.this.devices.terminal.control != null && MainActivity.this.devices.terminal.control.btnPump != null && MainActivity.this.devices.terminal.control.btnVentilation != null && MainActivity.this.devices.terminal.control.btnHeater != null) {
                                Control.isCirculationSocketCommandCanBeSent = false;
                                Control.isHeatingSocketCommandCanBeSent = true;
                                Control.isBleCirculationCommandCanBeSent = false;
                                MainActivity.this.devices.terminal.control.btnPump.setBackgroundResource(R.drawable.new_inactive_pump_btn);
                                MainActivity.this.devices.terminal.control.btnPump.setTag("0");
                                MainActivity.this.devices.terminal.control.btnVentilation.setBackgroundResource(R.drawable.new_inactive_ventilation_btn);
                                MainActivity.this.devices.terminal.control.btnVentilation.setTag("0");
                                MainActivity.this.devices.terminal.control.btnHeater.setBackgroundResource(R.drawable.new_active_heating_btn);
                                MainActivity.this.devices.terminal.control.btnHeater.setTag("1");
                                MainActivity.this.devices.terminal.control.btnHeater.setAlpha(1.0f);
                                MainActivity.this.devices.terminal.control.btnPump.setAlpha(0.3f);
                                MainActivity.this.devices.terminal.control.btnVentilation.setAlpha(0.3f);
                                MainActivity.this.devices.terminal.control.btnHeater.setClickable(true);
                                MainActivity.this.devices.terminal.control.btnPump.setClickable(false);
                                MainActivity.this.devices.terminal.control.btnVentilation.setClickable(false);
                            }
                            break;
                        case 5:
                            if (imageView != null) {
                                imageView.setImageResource(R.drawable.dialog_info_icon);
                            }
                            if (textView6 != null) {
                                textView6.setText(R.string.modeHeater_work);
                                textView6.setTextColor(MainActivity.this.getResources().getColorStateList(R.color.stage_blue_color));
                            }
                            if (Control.isDragonflyCheckButtons && MainActivity.this.devices != null && MainActivity.this.devices.terminal != null && MainActivity.this.devices.terminal.control != null && MainActivity.this.devices.terminal.control.btnPump != null && MainActivity.this.devices.terminal.control.btnVentilation != null && MainActivity.this.devices.terminal.control.btnHeater != null) {
                                MainActivity.this.devices.terminal.control.btnHeater.setBackgroundResource(R.drawable.new_active_heating_btn);
                                Control.isBleCirculationCommandCanBeSent = false;
                                MainActivity.this.devices.terminal.control.btnHeater.setTag("1");
                                MainActivity.this.devices.terminal.control.btnPump.setBackgroundResource(R.drawable.new_inactive_pump_btn);
                                MainActivity.this.devices.terminal.control.btnPump.setTag("0");
                                Control.isCirculationSocketCommandCanBeSent = false;
                                Control.isHeatingSocketCommandCanBeSent = true;
                                MainActivity.this.devices.terminal.control.btnHeater.setAlpha(1.0f);
                                MainActivity.this.devices.terminal.control.btnPump.setAlpha(0.3f);
                                MainActivity.this.devices.terminal.control.btnVentilation.setAlpha(0.3f);
                                MainActivity.this.devices.terminal.control.btnHeater.setClickable(true);
                                MainActivity.this.devices.terminal.control.btnPump.setClickable(false);
                                MainActivity.this.devices.terminal.control.btnVentilation.setClickable(false);
                            }
                            if (Control.isBackToCurrentConnectionStage && MainActivity.this.devices != null && MainActivity.this.devices.terminal != null && MainActivity.this.devices.terminal.control != null && MainActivity.this.devices.terminal.control.btnPump != null && MainActivity.this.devices.terminal.control.btnVentilation != null && MainActivity.this.devices.terminal.control.btnHeater != null) {
                                MainActivity.this.devices.terminal.control.btnHeater.setBackgroundResource(R.drawable.new_active_heating_btn);
                                Control.isBleCirculationCommandCanBeSent = false;
                                Control.isCirculationSocketCommandCanBeSent = false;
                                Control.isHeatingSocketCommandCanBeSent = true;
                                MainActivity.this.devices.terminal.control.btnHeater.setTag("1");
                                MainActivity.this.devices.terminal.control.btnPump.setBackgroundResource(R.drawable.new_inactive_pump_btn);
                                MainActivity.this.devices.terminal.control.btnPump.setTag("0");
                                MainActivity.this.devices.terminal.control.btnHeater.setAlpha(1.0f);
                                MainActivity.this.devices.terminal.control.btnPump.setAlpha(0.3f);
                                MainActivity.this.devices.terminal.control.btnVentilation.setAlpha(0.3f);
                                MainActivity.this.devices.terminal.control.btnHeater.setClickable(true);
                                MainActivity.this.devices.terminal.control.btnPump.setClickable(false);
                                MainActivity.this.devices.terminal.control.btnVentilation.setClickable(false);
                            }
                            break;
                        case 6:
                            if (imageView != null) {
                                imageView.setImageResource(R.drawable.modem_update_done_icon);
                            }
                            if (textView6 != null) {
                                textView6.setText(R.string.modeHeater_ready);
                                textView6.setTextColor(MainActivity.this.getResources().getColorStateList(R.color.stage_green_color));
                            }
                            if (MainActivity.this.devices != null && MainActivity.this.devices.terminal != null && MainActivity.this.devices.terminal.control != null && MainActivity.this.devices.terminal.control.btnPump != null && MainActivity.this.devices.terminal.control.btnVentilation != null && MainActivity.this.devices.terminal.control.btnHeater != null) {
                                MainActivity.this.devices.terminal.control.btnHeater.setAlpha(1.0f);
                                MainActivity.this.devices.terminal.control.btnPump.setAlpha(1.0f);
                                MainActivity.this.devices.terminal.control.btnVentilation.setAlpha(1.0f);
                            }
                            if (Control.isBackToCurrentConnectionStage && MainActivity.this.devices != null && MainActivity.this.devices.terminal != null && MainActivity.this.devices.terminal.control != null && MainActivity.this.devices.terminal.control.btnPump != null && MainActivity.this.devices.terminal.control.btnVentilation != null && MainActivity.this.devices.terminal.control.btnHeater != null) {
                                Control.isHeatingSocketCommandCanBeSent = true;
                                Control.isCirculationSocketCommandCanBeSent = true;
                                MainActivity.this.devices.terminal.control.btnHeater.setBackgroundResource(R.drawable.new_inactive_heating_btn);
                                MainActivity.this.devices.terminal.control.btnHeater.setTag("0");
                                MainActivity.this.devices.terminal.control.btnPump.setBackgroundResource(R.drawable.new_inactive_pump_btn);
                                MainActivity.this.devices.terminal.control.btnPump.setTag("0");
                                MainActivity.this.devices.terminal.control.btnHeater.setAlpha(1.0f);
                                MainActivity.this.devices.terminal.control.btnPump.setAlpha(1.0f);
                                MainActivity.this.devices.terminal.control.btnVentilation.setAlpha(1.0f);
                                MainActivity.this.devices.terminal.control.btnPump.setClickable(true);
                                MainActivity.this.devices.terminal.control.btnVentilation.setClickable(true);
                                MainActivity.this.devices.terminal.control.btnHeater.setClickable(true);
                            }
                            break;
                        default:
                            if (imageView != null) {
                                imageView.setImageResource(R.drawable.dialog_info_icon);
                            }
                            if (textView6 != null) {
                                textView6.setText(R.string.connect_to_device);
                                textView6.setTextColor(MainActivity.this.getResources().getColorStateList(R.color.stage_blue_color));
                            }
                            break;
                    }
                    if (textView6 != null && MainActivity.this.stageTextWatcher != null) {
                        textView6.removeTextChangedListener(MainActivity.this.stageTextWatcher);
                    }
                    MainActivity.this.stageTextWatcher = new TextWatcher() { // from class: com.ddinform.advers.MainActivity.4.1
                        @Override // android.text.TextWatcher
                        public void onTextChanged(CharSequence charSequence, int i6, int i7, int i8) {
                        }

                        @Override // android.text.TextWatcher
                        public void beforeTextChanged(CharSequence charSequence, int i6, int i7, int i8) {
                            MainActivity.this.previousText = charSequence.toString();
                        }

                        @Override // android.text.TextWatcher
                        public void afterTextChanged(Editable editable) {
                            String string10 = editable.toString();
                            if (MainActivity.this.previousText.equals(string10)) {
                                return;
                            }
                            MainActivity.this.hideButtonPreloader();
                            Log.i(MainActivity.TAG, "CHANGED STAGE: " + string10);
                            if (MainActivity.this.countDownTimer != null) {
                                MainActivity.this.countDownTimer.cancel();
                                Log.i(MainActivity.TAG, "countDownTimer stop change stage...");
                            }
                        }
                    };
                    if (textView6 != null) {
                        textView6.addTextChangedListener(MainActivity.this.stageTextWatcher);
                    }
                }
                if (z11) {
                    new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.ddinform.advers.MainActivity$4$$ExternalSyntheticLambda3
                        @Override // java.lang.Runnable
                        public final void run() {
                            MainActivity.AnonymousClass4.lambda$onReceive$3();
                        }
                    }, 3000L);
                }
                boolean z23 = extras.getBoolean(Intents.INTENT_BOTTOM_NAV_MAIN, false);
                boolean z24 = extras.getBoolean(Intents.INTENT_BOTTOM_NAV_DEVICES, false);
                boolean z25 = extras.getBoolean(Intents.INTENT_SETUP_FROM_TIMERS, false);
                boolean z26 = extras.getBoolean(Intents.INTENT_TIMERS_FROM_SETUP, false);
                if (!z23) {
                    z26 = z26;
                } else if (z16) {
                    if (!z14) {
                        MainActivity.this.startActivity(new Intent(MainActivity.this, (Class<?>) SelectionDeviceActivity.class));
                    }
                    MainActivity.this.onClickMainScreenFromList(null);
                } else {
                    z26 = z26;
                    if (z14 == 0) {
                        MainActivity.this.startActivity(new Intent(MainActivity.this, (Class<?>) SelectionDeviceActivity.class));
                    }
                }
                if (z24) {
                    MainActivity.this.onClickListFromMainScreen(null);
                }
                if (z25) {
                    MainActivity.this.openSetup();
                }
                if (!z26) {
                    z = false;
                } else if (z11) {
                    z = false;
                    Control.isDragonFlyTimersCheckInProgress = false;
                    Control.isSuccessGetStateTimers = false;
                    Control.isFirstDragonFlyTimers = false;
                    MainActivity.this.viewTimers();
                } else {
                    z = false;
                    MainActivity.this.openTimers();
                }
                if (extras.getBoolean(Intents.INTENT_DELETE_FINISHED_SESSION, z)) {
                    Log.i(MainActivity.TAG, "SESSION FINISHED !!!");
                    MainActivity.this.handleDragonflyFinishedSession();
                }
                String string10 = extras.getString(Intents.INTENT_DRAGONFLY_UPDATE_TYPE, null);
                if (string10 != null) {
                    string10.hashCode();
                    if (string10.equals("optional")) {
                        if (z14 != 0 && z15 && Control.isShowDragonflyModemUpdate) {
                            DragonFlyNewModemVersionDialog dragonFlyNewModemVersionDialog = new DragonFlyNewModemVersionDialog();
                            MainActivity mainActivity2 = MainActivity.this;
                            mainActivity2.viewMainBottomSheetDialog(mainActivity2.getSupportFragmentManager(), dragonFlyNewModemVersionDialog, "DragonFlyNewModemVersionDialog");
                            Control.isDragonflyUpdateCancellable = true;
                        }
                    } else if (string10.equals("force") && z14 != 0 && z15 && Control.isShowDragonflyModemUpdate) {
                        DragonFlyNewModemVersionDialog dragonFlyNewModemVersionDialog2 = new DragonFlyNewModemVersionDialog();
                        MainActivity mainActivity3 = MainActivity.this;
                        mainActivity3.viewMainBottomSheetDialog(mainActivity3.getSupportFragmentManager(), dragonFlyNewModemVersionDialog2, "DragonFlyNewModemVersionDialog");
                        Control.isDragonflyUpdateCancellable = false;
                    }
                }
                if (extras.getBoolean(Intents.INTENT_DRAGONFLY_START_RESULT_SCREEN, false)) {
                    Intent intent3 = new Intent(MainActivity.this, (Class<?>) DragonflyModemUpdateActivity.class);
                    MainActivity.this.overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                    MainActivity.this.startActivity(intent3);
                }
                if (extras.getBoolean(Intents.INTENT_CHANGED_DEVICES_LIST, false)) {
                    textView.setText("");
                    Control.isReadingVersionFromProtocol = false;
                    Control.isGetHeaterDragonFlyInfo = true;
                    Control.socketOldStage = "";
                    Control.stage = -2;
                    if (MainActivity.this.devices != null && MainActivity.this.devices.terminal != null && MainActivity.this.devices.terminal.control != null) {
                        MainActivity.this.devices.terminal.control.oldStage = -2;
                        MainActivity.this.devices.terminal.control.oldPower = -1;
                    }
                    if (textView6 != null) {
                        textView6.setText(R.string.connect_to_device);
                    }
                    Control.isModemConnected = false;
                    Control.isPairingBle = true;
                    Control.isGetHeaterBleInfo = true;
                    Control.firstLoadSettings = true;
                    Control.isBackToCurrentConnectionStage = false;
                    Control.isGetHeaterInfoOnce = true;
                    Control.isShowDragonflyModemUpdate = true;
                    Control.isDragonflyCheckButtons = true;
                    Control.isSliderValueManualChanged = false;
                    Control.isSliderValueManualPlus = false;
                    Control.isSliderValueManualMinus = false;
                    TextView textView7 = (TextView) MainActivity.this.findViewById(R.id.dragonfly_modem_offline_text);
                    if (textView7 != null) {
                        textView7.setVisibility(8);
                        textView7.setText("");
                    }
                    MainActivity.this.changeDeviceConnection();
                    new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.ddinform.advers.MainActivity$4$$ExternalSyntheticLambda4
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f$0.m282lambda$onReceive$4$comddinformadversMainActivity$4();
                        }
                    }, 2000L);
                    SharedPreferences.Editor editorEdit9 = sharedPreferences.edit();
                    editorEdit9.putBoolean(Preferences.KEY_HAS_SESSION_DELETED, false);
                    editorEdit9.apply();
                    Control.isChangedSavedDeviceAfterDelete = false;
                }
                if (extras.getBoolean(Intents.INTENT_START_SCAN) && z13 && Control.isSearchingBleDevices) {
                    MainActivity.this.devices.listDrawerPosition = -1;
                    MainActivity.this.devices.isSearchNewDevice = true;
                    MainActivity.this.devices.startScan();
                }
                if (extras.getBoolean(Intents.INTENT_START_CONNECTED) && z13 && Control.isSearchingBleDevices) {
                    MainActivity.this.devices.listDrawerPosition = -1;
                    MainActivity.this.devices.startScan();
                }
                String string11 = extras.getString(Intents.INTENT_MODEM_NEW_VERSION, null);
                if (string11 != null && !z11 && z12) {
                    MainActivity.this.devices.terminal.ecoServer.setSettings(string11);
                }
                if (extras.getBoolean(Intents.INTENT_MODEM_ENTER_BOOT)) {
                    if (MainActivity.this.isNewEcoModem()) {
                        if (z11) {
                            MainActivity.this.devices.terminal.dragonflyServer.addCommand(8192);
                        } else if (z12) {
                            MainActivity.this.devices.terminal.ecoServer.addCommand(8192);
                        }
                    } else if (!z11 && z12) {
                        MainActivity.this.devices.terminal.ecoServer.setCommand(6);
                    }
                    Log.i(MainActivity.TAG, "modemEnterBootloader");
                }
                if (extras.getBoolean(Intents.INTENT_MODEM_HEATER_START)) {
                    String string12 = sharedPreferences7.getString("TEXT_PHONE_MODEM", "");
                    int i6 = (sharedPreferences7.getInt(Preferences.KEY_WORK_TIME_HOURS, 0) * 60) + sharedPreferences7.getInt(Preferences.KEY_WORK_TIME_MINUTES, 0);
                    int i7 = sharedPreferences7.getInt(Preferences.KEY_PREHEATER_TEMP_SETPOINT, 0);
                    if (i6 <= 0 && i7 <= 0) {
                        str2 = "*1";
                    } else {
                        str2 = i6 <= 0 ? "*1." : "*1.T" + i6;
                        if (i7 > 0) {
                            str2 = str2 + "t" + i7;
                        }
                    }
                    Intent intent4 = new Intent("android.intent.action.SENDTO", Uri.parse("smsto:" + string12));
                    intent4.putExtra("sms_body", str2 + "#");
                    if (z11) {
                        MainActivity.this.viewSendDragonflySms(intent4);
                    } else {
                        MainActivity.this.viewSendEcoSms(intent4);
                    }
                }
                if (extras.getBoolean(Intents.INTENT_MODEM_HEATER_STOP)) {
                    String string13 = sharedPreferences7.getString("TEXT_PHONE_MODEM", "");
                    sharedPreferences7.getInt(Preferences.KEY_WORK_TIME_HOURS, 0);
                    sharedPreferences7.getInt(Preferences.KEY_WORK_TIME_MINUTES, 0);
                    sharedPreferences7.getInt(Preferences.KEY_PREHEATER_TEMP_SETPOINT, 0);
                    Intent intent5 = new Intent("android.intent.action.SENDTO", Uri.parse("smsto:" + string13));
                    intent5.putExtra("sms_body", "*3#");
                    if (z11) {
                        MainActivity.this.viewSendDragonflySms(intent5);
                    } else {
                        MainActivity.this.viewSendEcoSms(intent5);
                    }
                }
                int i8 = extras.getInt("STATE_SIMPLE_THEME", -1);
                if (i8 != -1) {
                    MainActivity.this.setSimpleView(i8 == 1);
                    if (MainActivity.this.devices != null && MainActivity.this.devices.terminal != null && MainActivity.this.devices.terminal.control != null) {
                        MainActivity.this.devices.terminal.control.setSimpleView(i8 == 1);
                    }
                }
                if (z12 && (i3 = extras.getInt("STATE_SHORT_PRESSED", -1)) != -1) {
                    MainActivity.this.isShortPressed = i3 == 1;
                    SharedPreferences.Editor editorEdit10 = sharedPreferences.edit();
                    editorEdit10.putBoolean("STATE_SHORT_PRESSED", MainActivity.this.isShortPressed);
                    editorEdit10.apply();
                }
                int i9 = extras.getInt("STATE_CONTRAST_THEME", -1);
                if (i9 != -1) {
                    SharedPreferences.Editor editorEdit11 = sharedPreferences.edit();
                    i2 = 1;
                    editorEdit11.putBoolean("STATE_CONTRAST_THEME", i9 == 1);
                    editorEdit11.apply();
                    MainActivity.this.setContrastView(i9 == 1);
                } else {
                    i2 = 1;
                }
                int i10 = extras.getInt("STATE_INFINITE_SCREEN_PRESSED", -1);
                if (i10 != -1) {
                    MainActivity.this.isInfiniteScreenPressed = i10 == i2;
                    SharedPreferences.Editor editorEdit12 = sharedPreferences.edit();
                    editorEdit12.putBoolean("STATE_INFINITE_SCREEN_PRESSED", MainActivity.this.isInfiniteScreenPressed);
                    editorEdit12.apply();
                }
                int i11 = -1;
                int i12 = extras.getInt("STATE_DARK_PRESSED", -1);
                int i13 = extras.getInt("STATE_LIGHT_PRESSED", -1);
                int i14 = extras.getInt("STATE_SYSTEM_PRESSED", -1);
                if (i12 != -1) {
                    sharedPreferences2 = sharedPreferences;
                    MainActivity.this.isDarkPressed = i12 == 1;
                    if (i12 == 1) {
                        SharedPreferences.Editor editorEdit13 = sharedPreferences2.edit();
                        editorEdit13.putBoolean("STATE_DARK_PRESSED", MainActivity.this.isDarkPressed);
                        editorEdit13.putBoolean("STATE_LIGHT_PRESSED", false);
                        editorEdit13.putBoolean("STATE_SYSTEM_PRESSED", false);
                        editorEdit13.apply();
                    }
                    i11 = -1;
                } else {
                    sharedPreferences2 = sharedPreferences;
                }
                if (i13 != i11) {
                    MainActivity.this.isLightPressed = i13 == 1;
                    if (i13 == 1) {
                        SharedPreferences.Editor editorEdit14 = sharedPreferences2.edit();
                        editorEdit14.putBoolean("STATE_LIGHT_PRESSED", MainActivity.this.isLightPressed);
                        editorEdit14.putBoolean("STATE_SYSTEM_PRESSED", false);
                        editorEdit14.putBoolean("STATE_DARK_PRESSED", false);
                        editorEdit14.apply();
                    }
                    i11 = -1;
                }
                if (i14 != i11) {
                    MainActivity.this.isSystemPressed = i14 == 1;
                    if (i14 == 1) {
                        SharedPreferences.Editor editorEdit15 = sharedPreferences2.edit();
                        editorEdit15.putBoolean("STATE_SYSTEM_PRESSED", MainActivity.this.isSystemPressed);
                        z2 = false;
                        editorEdit15.putBoolean("STATE_LIGHT_PRESSED", false);
                        editorEdit15.putBoolean("STATE_DARK_PRESSED", false);
                        editorEdit15.apply();
                    } else {
                        z2 = false;
                    }
                } else {
                    z2 = false;
                }
                String string14 = extras.getString("TIMEZONE", null);
                boolean z27 = extras.getBoolean("IS_READ_TIMEZONE", z2);
                if (string14 != null) {
                    SharedPreferences.Editor editorEdit16 = sharedPreferences7.edit();
                    editorEdit16.putString("TIMEZONE", string14);
                    editorEdit16.apply();
                    if (MainActivity.this.devices != null && MainActivity.this.devices.terminal != null) {
                        MainActivity.this.devices.terminal.timezone = string14;
                    }
                    if (!z27 && MainActivity.this.devices != null && MainActivity.this.devices.terminal != null) {
                        Terminal terminal3 = MainActivity.this.devices.terminal;
                        if (!z11 ? terminal3.ecoServer != null : terminal3.dragonflyServer != null) {
                            if (!z11 && z12) {
                                MainActivity.this.devices.terminal.ecoServer.setSettingsWithTimeZone();
                            }
                            Log.i(MainActivity.TAG, "SENT TIMEZONE ON SERVER");
                        }
                    }
                }
                String string15 = extras.getString("TEXT_PHONE_MODEM", null);
                if (string15 != null) {
                    if (string15.equals("0")) {
                        str = "";
                    } else {
                        if (string15.length() <= 5 || string15.charAt(0) != '8') {
                            str = string15;
                            z5 = false;
                        } else {
                            str = "7" + string15.substring(1);
                        }
                        SharedPreferences.Editor editorEdit17 = sharedPreferences7.edit();
                        editorEdit17.putString("TEXT_PHONE_MODEM", str);
                        editorEdit17.apply();
                        if (MainActivity.this.devices != null && MainActivity.this.devices.terminal != null) {
                            MainActivity.this.devices.terminal.phoneModem = str;
                        }
                        z4 = z5;
                        z3 = true;
                    }
                    z5 = true;
                    SharedPreferences.Editor editorEdit18 = sharedPreferences7.edit();
                    editorEdit18.putString("TEXT_PHONE_MODEM", str);
                    editorEdit18.apply();
                    if (MainActivity.this.devices != null) {
                        MainActivity.this.devices.terminal.phoneModem = str;
                    }
                    z4 = z5;
                    z3 = true;
                } else {
                    z3 = false;
                    z4 = false;
                }
                String string16 = extras.getString("TEXT_PHONE_1", null);
                if (string16 != null) {
                    SharedPreferences.Editor editorEdit19 = sharedPreferences7.edit();
                    editorEdit19.putString("TEXT_PHONE_1", string16);
                    editorEdit19.apply();
                    if (MainActivity.this.devices != null && MainActivity.this.devices.terminal != null) {
                        MainActivity.this.devices.terminal.phones[1] = string16;
                    }
                    z3 = true;
                }
                String string17 = extras.getString("TEXT_PHONE_2", null);
                if (string17 != null) {
                    SharedPreferences.Editor editorEdit20 = sharedPreferences7.edit();
                    editorEdit20.putString("TEXT_PHONE_2", string17);
                    editorEdit20.apply();
                    if (MainActivity.this.devices != null && MainActivity.this.devices.terminal != null) {
                        MainActivity.this.devices.terminal.phones[2] = string17;
                    }
                    z3 = true;
                }
                String string18 = extras.getString("TEXT_PHONE_3", null);
                if (string18 != null) {
                    SharedPreferences.Editor editorEdit21 = sharedPreferences7.edit();
                    editorEdit21.putString("TEXT_PHONE_3", string18);
                    editorEdit21.apply();
                    if (MainActivity.this.devices != null && MainActivity.this.devices.terminal != null) {
                        MainActivity.this.devices.terminal.phones[i] = string18;
                    }
                    z3 = true;
                }
                String string19 = extras.getString("TEXT_PHONE_4", null);
                if (string19 != null) {
                    SharedPreferences.Editor editorEdit22 = sharedPreferences7.edit();
                    editorEdit22.putString("TEXT_PHONE_4", string19);
                    editorEdit22.apply();
                    if (MainActivity.this.devices != null && MainActivity.this.devices.terminal != null) {
                        MainActivity.this.devices.terminal.phones[4] = string19;
                    }
                    z3 = true;
                }
                String string20 = extras.getString("TEXT_PHONE_5", null);
                if (string20 != null) {
                    SharedPreferences.Editor editorEdit23 = sharedPreferences7.edit();
                    editorEdit23.putString("TEXT_PHONE_5", string20);
                    editorEdit23.apply();
                    if (MainActivity.this.devices != null && MainActivity.this.devices.terminal != null) {
                        MainActivity.this.devices.terminal.phones[5] = string20;
                    }
                    z3 = true;
                }
                int i15 = extras.getInt("TEXT_PHONES_READ", 0);
                String string21 = extras.getString("TEXT_PHONE_BALANCE", null);
                if (string21 != null && i15 != 1) {
                    SharedPreferences.Editor editorEdit24 = sharedPreferences7.edit();
                    editorEdit24.putString("TEXT_PHONE_BALANCE", string21);
                    editorEdit24.apply();
                    if (MainActivity.this.devices != null && MainActivity.this.devices.terminal != null) {
                        MainActivity.this.devices.terminal.phones[6] = string21;
                        Terminal terminal4 = MainActivity.this.devices.terminal;
                        if (!z11 ? terminal4.ecoServer != null : terminal4.dragonflyServer != null) {
                            Log.i(MainActivity.TAG, "Command12Fix: 4");
                        }
                    }
                    z3 = true;
                }
                if (!z3 || i15 == 1) {
                    if (z4 && MainActivity.this.devices != null && MainActivity.this.devices.terminal != null) {
                        Terminal terminal5 = MainActivity.this.devices.terminal;
                        if (!z11 ? terminal5.ecoServer != null : terminal5.dragonflyServer != null) {
                            Log.i(MainActivity.TAG, "setPhones(): Main fix");
                            if (Control.isPhonesChanged) {
                                if (z11) {
                                    MainActivity.this.devices.terminal.dragonflyServer.setPhones();
                                } else if (z12) {
                                    MainActivity.this.devices.terminal.ecoServer.setPhones();
                                }
                            }
                        }
                    }
                } else if (MainActivity.this.devices != null && MainActivity.this.devices.terminal != null) {
                    Terminal terminal6 = MainActivity.this.devices.terminal;
                    if (!z11 ? terminal6.ecoServer != null : terminal6.dragonflyServer != null) {
                        Log.i(MainActivity.TAG, "setPhones(): Main");
                        if (Control.isPhonesChanged) {
                            if (z11) {
                                MainActivity.this.devices.terminal.dragonflyServer.setPhones();
                            } else if (z12) {
                                MainActivity.this.devices.terminal.ecoServer.setPhones();
                            }
                        }
                    }
                }
                String string22 = extras.getString(Intents.INTENT_PHONE_BALANCE_VALUE, null);
                if (string22 != null && !string22.equals("0")) {
                    SharedPreferences.Editor editorEdit25 = sharedPreferences7.edit();
                    editorEdit25.putString(Preferences.KEY_PHONE_BALANCE_VALUE, string22);
                    editorEdit25.apply();
                }
                if (extras.getBoolean(Intents.INTENT_RELOAD_GRAPH)) {
                    Log.i(MainActivity.TAG, "reload_graph");
                    if (MainActivity.this.devices != null && MainActivity.this.devices.terminal != null) {
                        Terminal terminal7 = MainActivity.this.devices.terminal;
                        if (!z11 ? terminal7.ecoServer != null : terminal7.dragonflyServer != null) {
                            if (z11) {
                                MainActivity.this.devices.terminal.dragonflyServer.graphLastUnix = 0L;
                                MainActivity.this.devices.terminal.dragonflyServer.countLastGraph = 0;
                            } else if (z12) {
                                MainActivity.this.devices.terminal.ecoServer.graphLastUnix = 0L;
                                MainActivity.this.devices.terminal.ecoServer.countLastGraph = 0;
                            }
                        }
                        MainActivity.this.devices.terminal.serverCounterGraph = 10;
                    }
                }
                if (extras.getBoolean(Intents.INTENT_RELOAD_STORY)) {
                    Log.i(MainActivity.TAG, "reload_story");
                    if (MainActivity.this.devices != null && MainActivity.this.devices.terminal != null) {
                        Terminal terminal8 = MainActivity.this.devices.terminal;
                        if (!z11 ? terminal8.ecoServer != null : terminal8.dragonflyServer != null) {
                            if (z11) {
                                MainActivity.this.devices.terminal.dragonflyServer.storyLastUnix = 0L;
                                MainActivity.this.devices.terminal.dragonflyServer.countLastStory = 0;
                                MainActivity.this.devices.terminal.dragonflyServer.isStoryLastUnix = false;
                            } else if (z12) {
                                MainActivity.this.devices.terminal.ecoServer.storyLastUnix = 0L;
                                MainActivity.this.devices.terminal.ecoServer.countLastStory = 0;
                                MainActivity.this.devices.terminal.ecoServer.isStoryLastUnix = false;
                            }
                        }
                        MainActivity.this.devices.terminal.serverCounterStory = 10;
                    }
                }
                if (extras.getBoolean(Intents.INTENT_UPDATE_GET_FIRMWARE) && MainActivity.this.devices != null && MainActivity.this.devices.terminal != null) {
                    String string23 = extras.getString(Intents.INTENT_UPDATE_FIRMWARE_NAME, null);
                    int i16 = extras.getInt(Intents.INTENT_UPDATE_FIRMWARE_LINE, -1);
                    int i17 = extras.getInt(Intents.INTENT_UPDATE_FIRMWARE_QUANTITY, -1);
                    if (string23 != null && i16 != -1 && i17 != -1) {
                        if (z11) {
                            MainActivity.this.devices.terminal.dragonflyServer.getFirmware(string23, i16, i17);
                        } else if (z12) {
                            MainActivity.this.devices.terminal.ecoServer.getFirmware(string23, i16, i17);
                        }
                    }
                }
                if (extras.getBoolean("read_debug")) {
                    Log.i(MainActivity.TAG, "read_debug");
                    if (MainActivity.this.devices != null && MainActivity.this.devices.terminal != null) {
                        MainActivity.this.devices.terminal.sendUsartGetParameter_u8(extras.getString(Intents.INTENT_DEBUG_NANE), 0, -1L);
                    }
                }
                if (extras.getBoolean(Intents.INTENT_WRITE_DEBUG)) {
                    Log.i(MainActivity.TAG, "write_debug");
                    if (MainActivity.this.devices != null && MainActivity.this.devices.terminal != null) {
                        MainActivity.this.devices.terminal.sendUsartSetParameter_u8(extras.getString(Intents.INTENT_DEBUG_NANE), extras.getInt(Intents.INTENT_DEBUG_TYPE), extras.getLong(Intents.INTENT_DEBUG_VAL));
                    }
                }
                if (extras.getBoolean(Intents.INTENT_SEND_PROTOCOL_3)) {
                    Log.i(MainActivity.TAG, "send_protocol3");
                    if (MainActivity.this.devices != null && MainActivity.this.devices.terminal != null) {
                        MainActivity.this.devices.terminal.sendUsartProtocol3(extras.getInt(Intents.INTENT_PROTOCOL_3_COMMAND), extras.getIntArray(Intents.INTENT_PROTOCOL_3_DATA));
                    }
                }
                int i18 = extras.getInt("AIR_MODE", -1);
                if (i18 != -1) {
                    Log.i(MainActivity.TAG, "Broadcast air_mode:" + i18);
                    Control.workBy = i18 - 1;
                    if (MainActivity.this.devices == null || MainActivity.this.devices.terminal == null || MainActivity.this.devices.terminal.slider == null) {
                        r11 = 0;
                    } else {
                        if (z11) {
                            if (Control.isWritingDragonflyAirSettings) {
                                if (!Control.isCurrentTime && !Control.isSliderTime && !Control.isPreheater) {
                                    if (Control.workBy == i || Control.stage == 5 || (textView6 != 0 && textView6.getText().toString().equals(MainActivity.this.getString(R.string.new_modeHeater_ventilation)))) {
                                        Control.tempDefined = Terminal.valueSetpointPower;
                                        MainActivity.this.devices.terminal.slider.viewDragonflyPowerValue(Control.tempDefined);
                                        MainActivity.this.devices.terminal.slider.setDragonflyPowerPosition(Control.tempDefined);
                                    } else {
                                        Control.tempDefined = Terminal.valueSetpointAir;
                                        MainActivity.this.devices.terminal.slider.viewDragonflyTempValue(Control.tempDefined);
                                        MainActivity.this.devices.terminal.slider.setDragonflyTempPosition(Control.tempDefined);
                                    }
                                }
                            } else if (!Control.isCurrentTime && !Control.isSliderTime && !Control.isPreheater) {
                                if (Control.workBy == 3 || Control.stage == 5 || (textView6 != 0 && textView6.getText().toString().equals(MainActivity.this.getString(R.string.new_modeHeater_ventilation)))) {
                                    Control.tempDefined = Terminal.valueSetpointPower;
                                    MainActivity.this.devices.terminal.slider.viewDragonflyPowerValue(Control.tempDefined);
                                    MainActivity.this.devices.terminal.slider.setDragonflyPowerPosition(Control.tempDefined);
                                } else {
                                    Control.tempDefined = Terminal.valueSetpointAir;
                                    MainActivity.this.devices.terminal.slider.viewDragonflyTempValue(Control.tempDefined);
                                    MainActivity.this.devices.terminal.slider.setDragonflyTempPosition(Control.tempDefined);
                                }
                            }
                        } else if (!Control.isCurrentTime && !Control.isSliderTime && !Control.isPreheater) {
                            if (Control.workBy == 3 || Control.stage == 5) {
                                Control.tempDefined = Terminal.valueSetpointPower;
                                MainActivity.this.devices.terminal.slider.setPosition(Control.tempDefined);
                            } else {
                                Control.tempDefined = Terminal.valueSetpointAir;
                                MainActivity.this.devices.terminal.slider.setPosition(Control.tempDefined);
                            }
                        }
                        r11 = 0;
                        Control.isWritingDragonflyAirSettings = false;
                    }
                } else {
                    r11 = 0;
                }
                if (extras.getBoolean(Intents.INTENT_BACK_TO_ACTIVE_CONNECTION_FROM_SELECTION, r11)) {
                    View viewFindViewById13 = MainActivity.this.findViewById(R.id.relative_main);
                    View viewFindViewById14 = MainActivity.this.findViewById(R.id.linear_devices);
                    if (viewFindViewById13 != 0 && viewFindViewById14 != null) {
                        viewFindViewById14.setVisibility(8);
                        viewFindViewById13.setVisibility(r11);
                    }
                    if (MainActivity.this.textDevicesBack != null && MainActivity.this.leftBackChevron != null) {
                        MainActivity.this.textDevicesBack.setVisibility(8);
                        MainActivity.this.leftBackChevron.setVisibility(8);
                    }
                    if (Objects.equals(Control.currentDevice, "BLE")) {
                        Log.i(MainActivity.TAG, "isBackToCurrentConnection BLE");
                        Control.isReloadOnMainScreen = true;
                        MainActivity.this.recreateMainActivity();
                        new HelperHttp(MainActivity.this.getApplicationContext(), Intents.INTENT_INSTALLATION_LOCATION, Intents.INTENT_HEATER_INFO_DRAGONFLY, Intents.INTENT_HEATER_INFO_DRAGONFLY, null).getHeaterInfo(URL.HEATER_INFO, "onNewIntent");
                    } else if (Objects.equals(Control.currentDevice, "DragonFly")) {
                        Log.i(MainActivity.TAG, "isBackToCurrentConnection DragonFly");
                        Control.isReloadOnMainScreen = true;
                        Control.socketOldStage = "";
                        MainActivity.this.recreateMainActivity();
                        new HelperHttp(MainActivity.this.getApplicationContext(), Intents.INTENT_INSTALLATION_LOCATION, Intents.INTENT_HEATER_INFO_DRAGONFLY, Intents.INTENT_HEATER_INFO_DRAGONFLY, null).getHeaterInfo(URL.HEATER_INFO, "onNewIntent");
                    } else if (Objects.equals(Control.currentDevice, "ECO")) {
                        Log.i(MainActivity.TAG, "isBackToCurrentConnection ECO");
                        Control.isReloadOnMainScreen = true;
                        MainActivity.this.recreateMainActivity();
                    }
                }
                MainActivity.this.sendSetup(extras);
                MainActivity.this.sendTimers(extras);
            }
        }

        /* JADX INFO: renamed from: lambda$onReceive$0$com-ddinform-advers-MainActivity$4, reason: not valid java name */
        /* synthetic */ void m279lambda$onReceive$0$comddinformadversMainActivity$4(boolean z, boolean z2, boolean z3) {
            if (Control.isActualBleVersion) {
                if (Control.isNoHeaterSerialNumber && !z) {
                    NoBleHeaterSerialNumberDialog noBleHeaterSerialNumberDialog = new NoBleHeaterSerialNumberDialog();
                    MainActivity mainActivity = MainActivity.this;
                    mainActivity.viewMainBottomSheetDialog(mainActivity.getSupportFragmentManager(), noBleHeaterSerialNumberDialog, "NoBleHeaterSerialNumberDialog");
                } else if (Control.isShowHeaterFormOnce) {
                    if (MainActivity.this.isStartHeaterInstallation) {
                        MainActivity.this.startActivity(new Intent(MainActivity.this, (Class<?>) InstallationHeaterActivity.class));
                        MainActivity.this.isStartHeaterInstallation = false;
                    }
                    View viewFindViewById = MainActivity.this.findViewById(R.id.relative_main);
                    View viewFindViewById2 = MainActivity.this.findViewById(R.id.linear_devices);
                    View viewFindViewById3 = MainActivity.this.findViewById(R.id.layout_splash_screen);
                    if (!Control.isReloadOnMainScreen && viewFindViewById != null && viewFindViewById2 != null) {
                        viewFindViewById2.setVisibility(8);
                        viewFindViewById.setVisibility(8);
                        if (MainActivity.this.textDevicesBack != null && MainActivity.this.leftBackChevron != null) {
                            MainActivity.this.textDevicesBack.setVisibility(8);
                            MainActivity.this.leftBackChevron.setVisibility(8);
                        }
                        if (!z2 && viewFindViewById3 != null) {
                            viewFindViewById3.setVisibility(8);
                        }
                    }
                    Control.isShowHeaterFormOnce = false;
                }
            }
            if (Control.isActualBleVersion || z3) {
                return;
            }
            NoActualBleVersionDialog noActualBleVersionDialog = new NoActualBleVersionDialog();
            MainActivity mainActivity2 = MainActivity.this;
            mainActivity2.viewMainBottomSheetDialog(mainActivity2.getSupportFragmentManager(), noActualBleVersionDialog, "NoActualBleVersionDialog");
        }

        /* JADX INFO: renamed from: lambda$onReceive$2$com-ddinform-advers-MainActivity$4, reason: not valid java name */
        /* synthetic */ void m281lambda$onReceive$2$comddinformadversMainActivity$4(boolean z) {
            Intent intent = new Intent(MainActivity.this, (Class<?>) InstallationHeaterActivity.class);
            final View viewFindViewById = MainActivity.this.findViewById(R.id.relative_main);
            final View viewFindViewById2 = MainActivity.this.findViewById(R.id.linear_devices);
            View viewFindViewById3 = MainActivity.this.findViewById(R.id.layout_splash_screen);
            if (viewFindViewById != null && viewFindViewById2 != null) {
                viewFindViewById2.setVisibility(8);
                viewFindViewById.setVisibility(8);
                if (MainActivity.this.textDevicesBack != null && MainActivity.this.leftBackChevron != null) {
                    MainActivity.this.textDevicesBack.setVisibility(8);
                    MainActivity.this.leftBackChevron.setVisibility(8);
                }
                if (!z && viewFindViewById3 != null) {
                    viewFindViewById3.setVisibility(8);
                }
            }
            if (Control.isShowHeaterFormOnce) {
                if (MainActivity.this.isStartHeaterInstallation) {
                    MainActivity.this.startActivity(intent);
                    MainActivity.this.isStartHeaterInstallation = false;
                }
                new Handler().postDelayed(new Runnable() { // from class: com.ddinform.advers.MainActivity$4$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.m280lambda$onReceive$1$comddinformadversMainActivity$4(viewFindViewById, viewFindViewById2);
                    }
                }, 1000L);
                Control.isShowHeaterFormOnce = false;
            }
        }

        /* JADX INFO: renamed from: lambda$onReceive$1$com-ddinform-advers-MainActivity$4, reason: not valid java name */
        /* synthetic */ void m280lambda$onReceive$1$comddinformadversMainActivity$4(View view, View view2) {
            if (Control.isPu28Protocol1) {
                if (view != null) {
                    view.setVisibility(0);
                }
                if (view2 != null) {
                    view2.setVisibility(8);
                    if (MainActivity.this.textDevicesBack == null || MainActivity.this.leftBackChevron == null) {
                        return;
                    }
                    MainActivity.this.textDevicesBack.setVisibility(8);
                    MainActivity.this.leftBackChevron.setVisibility(8);
                }
            }
        }

        static /* synthetic */ void lambda$onReceive$3() {
            if (Control.isDragonflyCheckButtons) {
                Log.i(MainActivity.TAG, "DRAGONFLY BUTTONS CHECK");
            }
        }

        /* JADX INFO: renamed from: lambda$onReceive$4$com-ddinform-advers-MainActivity$4, reason: not valid java name */
        /* synthetic */ void m282lambda$onReceive$4$comddinformadversMainActivity$4() {
            if (!MainActivity.this.getSharedPreferences("user", 0).getBoolean(Preferences.KEY_MODEM_DRAGONFLY, false) || MainActivity.this.devices == null || MainActivity.this.devices.terminal == null || MainActivity.this.devices.terminal.dragonflyServer == null) {
                return;
            }
            Log.d(MainActivity.TAG, "INTENT_CHANGED_DEVICES_LIST: requesting getSettings");
            try {
                MainActivity.this.devices.terminal.dragonflyServer.getSettings(MainActivity.TAG);
            } catch (Exception e) {
                Log.e(MainActivity.TAG, "getSettings error: " + e.getMessage());
            }
        }
    }

    public void setBroadcast() {
        this.br = new AnonymousClass4();
        IntentFilter intentFilter = new IntentFilter(Intents.MAIN_BROADCAST_ACTION);
        if (Build.VERSION.SDK_INT >= 34) {
            registerReceiver(this.br, intentFilter, 2);
        } else {
            registerReceiver(this.br, intentFilter);
        }
    }

    public void viewSendEcoSms(final Intent intent) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setIcon(R.drawable.heating_active_icon);
        builder.setTitle(R.string.send_sms_title);
        builder.setMessage(R.string.send_sms_message);
        String string = getSharedPreferences(getSharedPreferences(Terminal.APP_PREFERENCES, 0).getString(Preferences.KEY_SELECTED_DEVICE, Control.globalSelectedIdDevice), 0).getString("TEXT_PHONE_2", "");
        Log.i(TAG, "viewSendEcoSms isNeedAdminNumber: " + (string.isEmpty() || string.equals("----")));
        builder.setNegativeButton("ОТМЕНА", new DialogInterface.OnClickListener() { // from class: com.ddinform.advers.MainActivity$$ExternalSyntheticLambda36
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                this.f$0.m274lambda$viewSendEcoSms$10$comddinformadversMainActivity(dialogInterface, i);
            }
        });
        builder.setPositiveButton(android.R.string.ok, new DialogInterface.OnClickListener() { // from class: com.ddinform.advers.MainActivity$$ExternalSyntheticLambda2
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                this.f$0.m275lambda$viewSendEcoSms$11$comddinformadversMainActivity(intent, dialogInterface, i);
            }
        });
        builder.show();
    }

    /* JADX INFO: renamed from: lambda$viewSendEcoSms$10$com-ddinform-advers-MainActivity, reason: not valid java name */
    /* synthetic */ void m274lambda$viewSendEcoSms$10$comddinformadversMainActivity(DialogInterface dialogInterface, int i) {
        Devices devices = this.devices;
        if (devices != null && devices.terminal != null && this.devices.terminal.control != null) {
            this.devices.terminal.control.changeHeaterMode();
        }
        dialogInterface.dismiss();
    }

    /* JADX INFO: renamed from: lambda$viewSendEcoSms$11$com-ddinform-advers-MainActivity, reason: not valid java name */
    /* synthetic */ void m275lambda$viewSendEcoSms$11$comddinformadversMainActivity(Intent intent, DialogInterface dialogInterface, int i) {
        sendEcoSms(intent);
    }

    public void viewAddAdminEcoSms(final Intent intent) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setIcon(R.drawable.heating_active_icon);
        builder.setTitle(R.string.send_sms_title);
        builder.setMessage(R.string.send_sms_message);
        builder.setNegativeButton("ОТМЕНА", new DialogInterface.OnClickListener() { // from class: com.ddinform.advers.MainActivity$$ExternalSyntheticLambda24
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                this.f$0.m269lambda$viewAddAdminEcoSms$12$comddinformadversMainActivity(dialogInterface, i);
            }
        });
        builder.setPositiveButton(android.R.string.ok, new DialogInterface.OnClickListener() { // from class: com.ddinform.advers.MainActivity$$ExternalSyntheticLambda25
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                this.f$0.m270lambda$viewAddAdminEcoSms$13$comddinformadversMainActivity(intent, dialogInterface, i);
            }
        });
        builder.show();
    }

    /* JADX INFO: renamed from: lambda$viewAddAdminEcoSms$12$com-ddinform-advers-MainActivity, reason: not valid java name */
    /* synthetic */ void m269lambda$viewAddAdminEcoSms$12$comddinformadversMainActivity(DialogInterface dialogInterface, int i) {
        Devices devices = this.devices;
        if (devices != null && devices.terminal != null && this.devices.terminal.control != null) {
            this.devices.terminal.control.changeHeaterMode();
        }
        dialogInterface.dismiss();
    }

    /* JADX INFO: renamed from: lambda$viewAddAdminEcoSms$13$com-ddinform-advers-MainActivity, reason: not valid java name */
    /* synthetic */ void m270lambda$viewAddAdminEcoSms$13$comddinformadversMainActivity(Intent intent, DialogInterface dialogInterface, int i) {
        sendEcoSms(intent);
    }

    public void sendEcoSms(Intent intent) {
        try {
            startActivity(intent);
        } catch (Exception unused) {
        }
    }

    public void viewSendDragonflySms(final Intent intent) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setIcon(R.drawable.heating_active_icon);
        builder.setTitle(R.string.send_sms_title);
        builder.setMessage(R.string.send_sms_message);
        builder.setNegativeButton("ОТМЕНА", new DialogInterface.OnClickListener() { // from class: com.ddinform.advers.MainActivity$$ExternalSyntheticLambda27
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                this.f$0.m272lambda$viewSendDragonflySms$14$comddinformadversMainActivity(dialogInterface, i);
            }
        });
        builder.setPositiveButton(android.R.string.ok, new DialogInterface.OnClickListener() { // from class: com.ddinform.advers.MainActivity$$ExternalSyntheticLambda28
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                this.f$0.m273lambda$viewSendDragonflySms$15$comddinformadversMainActivity(intent, dialogInterface, i);
            }
        });
        builder.show();
    }

    /* JADX INFO: renamed from: lambda$viewSendDragonflySms$14$com-ddinform-advers-MainActivity, reason: not valid java name */
    /* synthetic */ void m272lambda$viewSendDragonflySms$14$comddinformadversMainActivity(DialogInterface dialogInterface, int i) {
        Devices devices = this.devices;
        if (devices != null && devices.terminal != null && this.devices.terminal.control != null) {
            this.devices.terminal.control.changeHeaterMode();
        }
        dialogInterface.dismiss();
    }

    /* JADX INFO: renamed from: lambda$viewSendDragonflySms$15$com-ddinform-advers-MainActivity, reason: not valid java name */
    /* synthetic */ void m273lambda$viewSendDragonflySms$15$comddinformadversMainActivity(Intent intent, DialogInterface dialogInterface, int i) {
        sendDragonflySms(intent);
    }

    public void sendDragonflySms(Intent intent) {
        try {
            startActivity(intent);
        } catch (Exception unused) {
        }
    }

    public void setTheme() {
        if (this.isDarkPressed) {
            AppCompatDelegate.setDefaultNightMode(-1);
        } else if (this.isLightPressed) {
            AppCompatDelegate.setDefaultNightMode(-1);
        } else if (this.isSystemPressed) {
            AppCompatDelegate.setDefaultNightMode(-1);
        }
    }

    public void setInfiniteScreenMode(boolean z) {
        if (z) {
            getWindow().addFlags(128);
        }
    }

    public void setSimpleView(boolean z) {
        int i = 0;
        SharedPreferences sharedPreferences = getSharedPreferences("user", 0);
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        editorEdit.putBoolean("STATE_SIMPLE_THEME", z);
        editorEdit.apply();
        boolean z2 = sharedPreferences.getBoolean(Preferences.KEY_MODEM_ECO_DEVICE, false);
        int i2 = 8;
        if (z) {
            i2 = 0;
            i = 8;
        }
        View viewFindViewById = findViewById(R.id.layout_diagnostic);
        View viewFindViewById2 = findViewById(R.id.layout_diagnostic_simple);
        if (viewFindViewById != null && viewFindViewById2 != null && z2) {
            viewFindViewById.setVisibility(i);
            viewFindViewById2.setVisibility(i2);
        }
        View viewFindViewById3 = findViewById(R.id.layout_analitic);
        View viewFindViewById4 = findViewById(R.id.layout_analitic_simple);
        if (viewFindViewById3 != null && viewFindViewById4 != null && z2) {
            viewFindViewById3.setVisibility(i);
            viewFindViewById4.setVisibility(i2);
        }
        View viewFindViewById5 = findViewById(R.id.layout_button_classic);
        View viewFindViewById6 = findViewById(R.id.layout_button_simple);
        if (viewFindViewById5 != null && viewFindViewById6 != null) {
            viewFindViewById5.setVisibility(i);
            viewFindViewById6.setVisibility(i2);
        }
        if (z) {
            if (!z2) {
                this.seekPump = (CircularSeekBar) findViewById(R.id.new_seek_pump_simple);
                this.seekHeater = (CircularSeekBar) findViewById(R.id.new_seek_heater_simple);
                this.seekVentilation = (CircularSeekBar) findViewById(R.id.new_seek_ventilation_simple);
            } else {
                this.seekPump = (CircularSeekBar) findViewById(R.id.seek_pump_simple);
                this.seekHeater = (CircularSeekBar) findViewById(R.id.seek_heater_simple);
                this.seekVentilation = (CircularSeekBar) findViewById(R.id.seek_ventilation_simple);
            }
            onClickPump(findViewById(R.id.btn_pump_simple), findViewById(R.id.layout_pump_simple));
            onClickVentilation(findViewById(R.id.btn_ventilation_simple), findViewById(R.id.layout_ventilation_simple));
            onClickHeater(findViewById(R.id.btn_heater_simple), findViewById(R.id.layout_heater_simple));
            if (findViewById(R.id.btn_pump).getTag() != "1") {
                if (!z2) {
                    findViewById(R.id.btn_pump_simple).setBackgroundResource(R.drawable.new_inactive_pump_btn);
                } else {
                    findViewById(R.id.btn_pump_simple).setBackgroundResource(R.drawable.inactive_pump_btn);
                }
                findViewById(R.id.btn_pump_simple).setTag("0");
            } else {
                if (!z2) {
                    findViewById(R.id.btn_pump_simple).setBackgroundResource(R.drawable.new_active_pump_btn);
                } else {
                    findViewById(R.id.btn_pump_simple).setBackgroundResource(R.drawable.active_pump_btn);
                }
                findViewById(R.id.btn_pump_simple).setTag("1");
            }
            if (findViewById(R.id.btn_ventilation).getTag() != "1") {
                if (!z2) {
                    findViewById(R.id.btn_ventilation_simple).setBackgroundResource(R.drawable.new_inactive_ventilation_btn);
                } else {
                    findViewById(R.id.btn_ventilation_simple).setBackgroundResource(R.drawable.inactive_ventilation_btn);
                }
                findViewById(R.id.btn_ventilation_simple).setTag("0");
            } else {
                if (!z2) {
                    findViewById(R.id.btn_ventilation_simple).setBackgroundResource(R.drawable.new_active_ventilation_btn);
                } else {
                    findViewById(R.id.btn_ventilation_simple).setBackgroundResource(R.drawable.active_ventilation_btn);
                }
                findViewById(R.id.btn_ventilation_simple).setTag("1");
            }
            if (findViewById(R.id.btn_heater).getTag() != "1") {
                if (!z2) {
                    findViewById(R.id.btn_heater_simple).setBackgroundResource(R.drawable.new_inactive_heating_btn);
                } else {
                    findViewById(R.id.btn_heater_simple).setBackgroundResource(R.drawable.inactive_heating_btn);
                }
                findViewById(R.id.btn_heater_simple).setTag("0");
                return;
            }
            if (!z2) {
                findViewById(R.id.btn_heater_simple).setBackgroundResource(R.drawable.new_active_heating_btn);
            } else {
                findViewById(R.id.btn_heater_simple).setBackgroundResource(R.drawable.active_heating_btn);
            }
            findViewById(R.id.btn_heater_simple).setTag("1");
            return;
        }
        if (!z2) {
            this.seekPump = (CircularSeekBar) findViewById(R.id.new_seek_pump);
            this.seekHeater = (CircularSeekBar) findViewById(R.id.new_seek_heater);
            this.seekVentilation = (CircularSeekBar) findViewById(R.id.new_seek_ventilation);
        } else {
            this.seekPump = (CircularSeekBar) findViewById(R.id.seek_pump);
            this.seekHeater = (CircularSeekBar) findViewById(R.id.seek_heater);
            this.seekVentilation = (CircularSeekBar) findViewById(R.id.seek_ventilation);
        }
        onClickPump(findViewById(R.id.btn_pump), findViewById(R.id.layout_pump));
        onClickVentilation(findViewById(R.id.btn_ventilation), findViewById(R.id.layout_ventilation));
        onClickHeater(findViewById(R.id.btn_heater), findViewById(R.id.layout_heater));
        if (findViewById(R.id.btn_pump_simple).getTag() != "1") {
            if (!z2) {
                findViewById(R.id.btn_pump).setBackgroundResource(R.drawable.new_inactive_pump_btn);
            } else {
                findViewById(R.id.btn_pump).setBackgroundResource(R.drawable.inactive_pump_btn);
            }
            findViewById(R.id.btn_pump).setTag("0");
        } else {
            if (!z2) {
                findViewById(R.id.btn_pump).setBackgroundResource(R.drawable.new_active_pump_btn);
            } else {
                findViewById(R.id.btn_pump).setBackgroundResource(R.drawable.active_pump_btn);
            }
            findViewById(R.id.btn_pump).setTag("1");
        }
        if (findViewById(R.id.btn_ventilation_simple).getTag() != "1") {
            if (!z2) {
                findViewById(R.id.btn_ventilation).setBackgroundResource(R.drawable.new_inactive_ventilation_btn);
            } else {
                findViewById(R.id.btn_ventilation).setBackgroundResource(R.drawable.inactive_ventilation_btn);
            }
            findViewById(R.id.btn_ventilation).setTag("0");
        } else {
            if (!z2) {
                findViewById(R.id.btn_ventilation).setBackgroundResource(R.drawable.new_active_ventilation_btn);
            } else {
                findViewById(R.id.btn_ventilation).setBackgroundResource(R.drawable.active_ventilation_btn);
            }
            findViewById(R.id.btn_ventilation).setTag("1");
        }
        if (findViewById(R.id.btn_heater_simple).getTag() != "1") {
            if (!z2) {
                findViewById(R.id.btn_heater).setBackgroundResource(R.drawable.new_inactive_heating_btn);
            } else {
                findViewById(R.id.btn_heater).setBackgroundResource(R.drawable.inactive_heating_btn);
            }
            findViewById(R.id.btn_heater).setTag("0");
            return;
        }
        if (!z2) {
            findViewById(R.id.btn_heater).setBackgroundResource(R.drawable.new_active_heating_btn);
        } else {
            findViewById(R.id.btn_heater).setBackgroundResource(R.drawable.active_heating_btn);
        }
        findViewById(R.id.btn_heater).setTag("1");
    }

    /* JADX WARN: Code duplicated, block: B:12:0x003b  */
    /* JADX WARN: Code duplicated, block: B:13:0x003e  */
    public void setContrastView(boolean z) {
        int i = getResources().getConfiguration().uiMode & 48;
        int i2 = -11184811;
        int i3 = -1435140459;
        int i4 = -6052179;
        int i5 = ViewCompat.MEASURED_STATE_MASK;
        if (i != 16) {
            if (i != 32) {
                if (z) {
                    i3 = -16777216;
                    i4 = -16777216;
                } else {
                    i2 = -2894115;
                    i5 = -9077099;
                }
            } else if (z) {
                i3 = -1;
                i2 = -5592406;
                i4 = -1;
                i5 = -1;
            } else {
                i5 = -5000011;
                i3 = -7105387;
                i2 = -2894115;
            }
        } else if (z) {
            i3 = -16777216;
            i4 = -16777216;
        } else {
            i2 = -2894115;
            i5 = -9077099;
        }
        TextView textView = (TextView) findViewById(R.id.text_value);
        if (textView != null) {
            textView.setTextColor(i2);
        }
        TextView textView2 = (TextView) findViewById(R.id.name_value);
        if (textView2 != null) {
            textView2.setTextColor(i4);
        }
        TextView textView3 = (TextView) findViewById(R.id.stage_value);
        if (textView3 != null) {
            textView3.setTextColor(i4);
        }
        TextView textView4 = (TextView) findViewById(R.id.card_text_heading);
        if (textView4 != null) {
            textView4.setTextColor(-9077099);
        }
        TextView textView5 = (TextView) findViewById(R.id.txt_diagnostic_amount);
        if (textView5 != null) {
            textView5.setTextColor(i5);
        }
        TextView textView6 = (TextView) findViewById(R.id.txt_diagnostic_3);
        if (textView6 != null) {
            textView6.setTextColor(i5);
        }
        TextView textView7 = (TextView) findViewById(R.id.txt_title_1_simple);
        if (textView7 != null) {
            textView7.setTextColor(i4);
        }
        TextView textView8 = (TextView) findViewById(R.id.txt_stat_1_simple);
        if (textView8 != null) {
            textView8.setTextColor(i5);
        }
        TextView textView9 = (TextView) findViewById(R.id.card_text_heading2);
        if (textView9 != null) {
            textView9.setTextColor(-9077099);
        }
        TextView textView10 = (TextView) findViewById(R.id.txt_stat_1);
        if (textView10 != null) {
            textView10.setTextColor(i5);
        }
        TextView textView11 = (TextView) findViewById(R.id.txt_stat_2);
        if (textView11 != null) {
            textView11.setTextColor(i5);
        }
        TextView textView12 = (TextView) findViewById(R.id.txt_title_2_simple);
        if (textView12 != null) {
            textView12.setTextColor(i4);
        }
        TextView textView13 = (TextView) findViewById(R.id.txt_stat_2_simple);
        if (textView13 != null) {
            textView13.setTextColor(i5);
        }
        TextView textView14 = (TextView) findViewById(R.id.heating_icon);
        if (textView14 != null) {
            textView14.setTextColor(i3);
        }
        TextView textView15 = (TextView) findViewById(R.id.pump_text);
        if (textView15 != null) {
            textView15.setTextColor(i3);
        }
        TextView textView16 = (TextView) findViewById(R.id.ventilation_text);
        if (textView16 != null) {
            textView16.setTextColor(i3);
        }
        TextView textView17 = (TextView) findViewById(R.id.refill_text);
        if (textView17 != null) {
            textView17.setTextColor(i3);
        }
        TextView textView18 = (TextView) findViewById(R.id.story_text);
        if (textView18 != null) {
            textView18.setTextColor(i3);
        }
        TextView textView19 = (TextView) findViewById(R.id.pump_text_simple);
        if (textView19 != null) {
            textView19.setTextColor(i3);
        }
        TextView textView20 = (TextView) findViewById(R.id.ventilation_text_simple);
        if (textView20 != null) {
            textView20.setTextColor(i3);
        }
        TextView textView21 = (TextView) findViewById(R.id.heating_icon_simple);
        if (textView21 != null) {
            textView21.setTextColor(i3);
        }
        TextView textView22 = (TextView) findViewById(R.id.devices_edit);
        if (textView22 != null) {
            textView22.setTextColor(i5);
        }
        TextView textView23 = (TextView) findViewById(R.id.devices_title);
        if (textView23 != null) {
            textView23.setTextColor(i5);
        }
        TextView textView24 = (TextView) findViewById(R.id.devices_search);
        if (textView24 != null) {
            textView24.setTextColor(i5);
        }
        Devices devices = this.devices;
        if (devices != null) {
            devices.isContrast = z;
        }
    }

    private void onClickHeater(View view, final View view2) {
        view.setOnTouchListener(new View.OnTouchListener() { // from class: com.ddinform.advers.MainActivity$$ExternalSyntheticLambda4
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view3, MotionEvent motionEvent) {
                return this.f$0.m245lambda$onClickHeater$16$comddinformadversMainActivity(view2, view3, motionEvent);
            }
        });
    }

    /* JADX WARN: Code duplicated, block: B:94:0x016b  */
    /* JADX INFO: renamed from: lambda$onClickHeater$16$com-ddinform-advers-MainActivity, reason: not valid java name */
    /* synthetic */ boolean m245lambda$onClickHeater$16$comddinformadversMainActivity(View view, View view2, MotionEvent motionEvent) {
        boolean z;
        boolean z2;
        Devices devices = this.devices;
        if (devices == null || devices.terminal == null || this.devices.terminal.control == null || this.devices.terminal.control.btnPump == null || this.devices.terminal.control.btnVentilation == null) {
            z = true;
        } else {
            z = !"1".equals(this.devices.terminal.control.btnPump.getTag());
            if ("1".equals(this.devices.terminal.control.btnVentilation.getTag())) {
                z = false;
            }
        }
        SharedPreferences sharedPreferences = getSharedPreferences("user", 0);
        boolean z3 = sharedPreferences.getBoolean(Preferences.KEY_MODEM_DRAGONFLY, false);
        sharedPreferences.getBoolean(Preferences.KEY_MODEM_ECO_DEVICE, false);
        boolean z4 = sharedPreferences.getBoolean(Preferences.KEY_BLE_DEVICE, false);
        if (z || (!z4 ? Control.isHeatingSocketCommandCanBeSent : Control.isBleHeatingCommandCanBeSent)) {
            int action = motionEvent.getAction();
            if (action == 0) {
                pressDownButton(view);
                Devices devices2 = this.devices;
                if (devices2 != null && devices2.terminal != null) {
                    if (z4) {
                        boolean z5 = (this.devices.terminal.control == null || this.devices.terminal.control.btnHeater == null || this.devices.terminal.control.btnHeater.getAlpha() == 0.3f) ? false : true;
                        TextView textView = (TextView) findViewById(R.id.text_heater_stage);
                        view2.setClickable(Control.isBleHeatingCommandCanBeSent && (textView != null ? textView.getText().toString().equals(getString(R.string.connect_to_device)) ^ true : true) && z5 && Control.stage != 4);
                    } else {
                        Log.i(TAG, "CHECK CLICK HEATER 1: " + Control.isHeatingSocketCommandCanBeSent);
                        Terminal terminal = this.devices.terminal;
                        if (!z3 ? terminal.ecoServer != null : terminal.dragonflyServer != null) {
                            boolean z6 = (this.devices.terminal.control == null || this.devices.terminal.control.btnHeater == null || this.devices.terminal.control.btnHeater.getAlpha() == 0.3f) ? false : true;
                            if (!z3 ? !this.devices.terminal.ecoServer.isCommand : !(!Control.isHeatingSocketCommandCanBeSent || !z6)) {
                                z2 = Control.stage != 4;
                            }
                            view2.setClickable(z2);
                            Log.i(TAG, "CHECK CLICK HEATER 2: " + Control.isHeatingSocketCommandCanBeSent);
                        }
                    }
                    Log.i(TAG, "CHECK CLICK HEATER 3: " + Control.isHeatingSocketCommandCanBeSent);
                    if (view2.isClickable()) {
                        setHandlerHeater();
                    }
                }
            } else if (action == 1) {
                pressUpButton(view);
                Timer timer = this.mTimerHeater;
                if (timer != null) {
                    timer.cancel();
                    this.mTimerHeater.purge();
                }
                CircularSeekBar circularSeekBar = this.seekHeater;
                if (circularSeekBar != null) {
                    circularSeekBar.setVisibility(8);
                }
                synchronized (this.timerLock) {
                    this.isAnyTimerRunning = false;
                }
            }
        }
        return false;
    }

    private void setHandlerHeater() {
        synchronized (this.timerLock) {
            if (this.isAnyTimerRunning) {
                Log.d("TimerLock", "Heater timer blocked - " + this.currentRunningTimer + " is running");
                return;
            }
            this.isAnyTimerRunning = true;
            this.currentRunningTimer = "HEATER";
            Timer timer = this.mTimerHeater;
            if (timer != null) {
                timer.cancel();
                this.mTimerHeater.purge();
            }
            if (this.isShortPressed) {
                this.progressHeater = 100;
            } else {
                this.progressHeater = 0;
                CircularSeekBar circularSeekBar = this.seekHeater;
                if (circularSeekBar != null) {
                    circularSeekBar.setProgress(0);
                }
                CircularSeekBar circularSeekBar2 = this.seekHeater;
                if (circularSeekBar2 != null) {
                    circularSeekBar2.setVisibility(0);
                }
            }
            Timer timer2 = new Timer();
            this.mTimerHeater = timer2;
            timer2.schedule(new AnonymousClass5(), 0L, 7L);
        }
    }

    /* JADX INFO: renamed from: com.ddinform.advers.MainActivity$5, reason: invalid class name */
    class AnonymousClass5 extends TimerTask {
        AnonymousClass5() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            if (MainActivity.this.progressHeater < 100) {
                MainActivity.this.progressHeater += 2;
                if (MainActivity.this.seekHeater != null) {
                    MainActivity.this.seekHeater.setProgress(MainActivity.this.progressHeater);
                    return;
                }
                return;
            }
            if (MainActivity.this.mTimerHeater != null) {
                MainActivity.this.mTimerHeater.cancel();
                MainActivity.this.mTimerHeater.purge();
            }
            MainActivity.this.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.MainActivity$5$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m283lambda$run$0$comddinformadversMainActivity$5();
                }
            });
        }

        /* JADX WARN: Code duplicated, block: B:82:0x02b7  */
        /* JADX WARN: Code duplicated, block: B:84:0x02c3 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:85:0x02c5  */
        /* JADX WARN: Code duplicated, block: B:86:0x02d1  */
        /* JADX WARN: Code duplicated, block: B:87:0x02dd  */
        /* JADX INFO: renamed from: lambda$run$0$com-ddinform-advers-MainActivity$5, reason: not valid java name */
        /* synthetic */ void m283lambda$run$0$comddinformadversMainActivity$5() {
            boolean z;
            synchronized (MainActivity.this.timerLock) {
                MainActivity.this.isAnyTimerRunning = false;
            }
            Vibrator vibrator = (Vibrator) MainActivity.this.getSystemService("vibrator");
            if (Build.VERSION.SDK_INT >= 26) {
                vibrator.vibrate(VibrationEffect.createOneShot(5L, -1));
            } else {
                vibrator.vibrate(5L);
            }
            if (MainActivity.this.seekHeater != null) {
                MainActivity.this.seekHeater.setVisibility(8);
            }
            if (MainActivity.this.devices != null) {
                if (MainActivity.this.devices.terminal != null && MainActivity.this.devices.terminal.control != null) {
                    boolean zChangeHeaterMode = MainActivity.this.devices.terminal.control.changeHeaterMode();
                    String string = MainActivity.this.getSharedPreferences(MainActivity.this.getSharedPreferences(Terminal.APP_PREFERENCES, 0).getString(Preferences.KEY_SELECTED_DEVICE, Control.globalSelectedIdDevice), 0).getString(Preferences.KEY_INFO_MODEM_SV, "");
                    if (string.length() >= 7) {
                        String[] strArrSplit = string.split("\\.");
                        if (strArrSplit.length >= 4 && strArrSplit[0].equals("2") && strArrSplit[1].equals("0") && strArrSplit[2].equals("2")) {
                            try {
                                Integer.parseInt(strArrSplit[3]);
                            } catch (Exception unused) {
                            }
                        }
                    }
                    if (MainActivity.this.devices.listDrawerPosition < 0 || MainActivity.this.devices.listDrawerPosition >= MainActivity.this.devices.listDrawer.size()) {
                        z = false;
                    } else {
                        boolean z2 = MainActivity.this.devices.listDrawer.get(MainActivity.this.devices.listDrawerPosition).isOnlineWeb;
                        boolean z3 = MainActivity.this.devices.listDrawer.get(MainActivity.this.devices.listDrawerPosition).isOnlineWebToday;
                        z = MainActivity.this.devices.listDrawer.get(MainActivity.this.devices.listDrawerPosition).isOnlineBle;
                    }
                    SharedPreferences sharedPreferences = MainActivity.this.getSharedPreferences("user", 0);
                    boolean z4 = sharedPreferences.getBoolean(Preferences.KEY_MODEM_DRAGONFLY, false);
                    boolean z5 = sharedPreferences.getBoolean(Preferences.KEY_MODEM_ECO_DEVICE, false);
                    if (!z) {
                        Terminal terminal = MainActivity.this.devices.terminal;
                        if (!z4 ? terminal.ecoServer != null : terminal.dragonflyServer != null) {
                            if (MainActivity.this.devices.terminal.deviceProtocol == 2) {
                                MainActivity.this.devices.terminal.control.sendCommand();
                            } else if (zChangeHeaterMode) {
                                MainActivity.this.devices.terminal.setCommandStart();
                            } else {
                                MainActivity.this.devices.terminal.setCommandStop();
                            }
                        } else if (zChangeHeaterMode) {
                            if (z4) {
                                if (Control.isDragonflyOnline) {
                                    if (MainActivity.this.devices.webSocketManager != null) {
                                        MainActivity.this.devices.webSocketManager.setCommand(HeaterCommands.START_HEATER, Control.isHeatingSocketCommandCanBeSent);
                                        MainActivity.this.showHeaterButtonPreloader();
                                        MainActivity.this.TIMER_DRAGONFLY_STAGE_LEFT = 90000L;
                                        MainActivity.this.isDragonflyHeating = true;
                                        MainActivity.this.isDragonflyCirculation = false;
                                        MainActivity.this.startCountDownChangeStageTimer();
                                    }
                                } else {
                                    Intent intent = new Intent(Intents.MAIN_BROADCAST_ACTION);
                                    intent.putExtra(Intents.INTENT_MODEM_HEATER_START, true);
                                    MainActivity.this.sendBroadcast(intent);
                                }
                            } else if (z5) {
                                if (Control.isEcoOnline) {
                                    MainActivity.this.devices.terminal.ecoServer.commandStartHeater();
                                } else {
                                    Intent intent2 = new Intent(Intents.MAIN_BROADCAST_ACTION);
                                    intent2.putExtra(Intents.INTENT_MODEM_HEATER_START, true);
                                    MainActivity.this.sendBroadcast(intent2);
                                }
                            }
                        } else if (z4) {
                            if (Control.isDragonflyOnline) {
                                if (MainActivity.this.devices.webSocketManager != null) {
                                    MainActivity.this.devices.webSocketManager.setCommand("stop", Control.isHeatingSocketCommandCanBeSent);
                                    MainActivity.this.showHeaterButtonPreloader();
                                    MainActivity.this.TIMER_DRAGONFLY_STAGE_LEFT = 90000L;
                                    MainActivity.this.isDragonflyHeating = true;
                                    MainActivity.this.isDragonflyCirculation = false;
                                    MainActivity.this.startCountDownChangeStageTimer();
                                    if (MainActivity.this.devices != null && MainActivity.this.devices.terminal != null && MainActivity.this.devices.terminal.control != null && MainActivity.this.devices.terminal.control.btnPump != null && MainActivity.this.devices.terminal.control.btnVentilation != null) {
                                        MainActivity.this.devices.terminal.control.btnPump.setAlpha(0.3f);
                                        MainActivity.this.devices.terminal.control.btnPump.setClickable(false);
                                        MainActivity.this.devices.terminal.control.btnVentilation.setAlpha(0.3f);
                                        MainActivity.this.devices.terminal.control.btnVentilation.setClickable(false);
                                    }
                                }
                            } else {
                                Intent intent3 = new Intent(Intents.MAIN_BROADCAST_ACTION);
                                intent3.putExtra(Intents.INTENT_MODEM_HEATER_STOP, true);
                                MainActivity.this.sendBroadcast(intent3);
                            }
                        } else if (z5) {
                            if (Control.isEcoOnline) {
                                MainActivity.this.devices.terminal.ecoServer.commandFinishDevice();
                            } else {
                                Intent intent4 = new Intent(Intents.MAIN_BROADCAST_ACTION);
                                intent4.putExtra(Intents.INTENT_MODEM_HEATER_STOP, true);
                                MainActivity.this.sendBroadcast(intent4);
                            }
                        }
                    } else if (MainActivity.this.devices.terminal.deviceProtocol == 2) {
                        MainActivity.this.devices.terminal.control.sendCommand();
                    } else if (zChangeHeaterMode) {
                        MainActivity.this.devices.terminal.setCommandStart();
                    } else {
                        MainActivity.this.devices.terminal.setCommandStop();
                    }
                }
                if (MainActivity.this.devices.controlDemo != null) {
                    MainActivity.this.devices.controlDemo.changeHeaterMode();
                }
            }
        }
    }

    private void onClickPump(View view, final View view2) {
        view.setOnTouchListener(new View.OnTouchListener() { // from class: com.ddinform.advers.MainActivity$$ExternalSyntheticLambda5
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view3, MotionEvent motionEvent) {
                return this.f$0.m246lambda$onClickPump$17$comddinformadversMainActivity(view2, view3, motionEvent);
            }
        });
    }

    /* JADX WARN: Code duplicated, block: B:89:0x0143  */
    /* JADX INFO: renamed from: lambda$onClickPump$17$com-ddinform-advers-MainActivity, reason: not valid java name */
    /* synthetic */ boolean m246lambda$onClickPump$17$comddinformadversMainActivity(View view, View view2, MotionEvent motionEvent) {
        boolean z;
        Devices devices = this.devices;
        boolean z2 = devices == null || devices.terminal == null || this.devices.terminal.control == null || this.devices.terminal.control.btnHeater == null || !"1".equals(this.devices.terminal.control.btnHeater.getTag());
        Log.i(TAG, "Control.isBleCirculationCommandCanBeSent: " + Control.isBleCirculationCommandCanBeSent);
        SharedPreferences sharedPreferences = getSharedPreferences("user", 0);
        boolean z3 = sharedPreferences.getBoolean(Preferences.KEY_MODEM_DRAGONFLY, false);
        boolean z4 = sharedPreferences.getBoolean(Preferences.KEY_BLE_DEVICE, false);
        if (z2 || (!z4 ? Control.isCirculationSocketCommandCanBeSent : Control.isBleCirculationCommandCanBeSent)) {
            int action = motionEvent.getAction();
            if (action == 0) {
                pressDownButton(view);
                Devices devices2 = this.devices;
                if (devices2 != null && devices2.terminal != null) {
                    if (z4) {
                        view2.setClickable(Control.isBleCirculationCommandCanBeSent && !((TextView) findViewById(R.id.text_heater_stage)).getText().toString().equals(getString(R.string.connect_to_device)) && (this.devices.terminal.control != null && this.devices.terminal.control.btnPump != null && (this.devices.terminal.control.btnPump.getAlpha() > 0.3f ? 1 : (this.devices.terminal.control.btnPump.getAlpha() == 0.3f ? 0 : -1)) != 0) && Control.stage != 4);
                    } else {
                        boolean z5 = (this.devices.terminal.control == null || this.devices.terminal.control.btnPump == null || this.devices.terminal.control.btnPump.getAlpha() == 0.3f) ? false : true;
                        Terminal terminal = this.devices.terminal;
                        if (!z3 ? terminal.ecoServer != null : terminal.dragonflyServer != null) {
                            if (!z3 ? !this.devices.terminal.ecoServer.isCommand : !(!Control.isCirculationSocketCommandCanBeSent || !z5)) {
                                z = Control.stage != 4;
                            }
                            view2.setClickable(z);
                        }
                    }
                    if (view2.isClickable()) {
                        setHandlerPump();
                    }
                }
            } else if (action == 1) {
                pressUpButton(view);
                Timer timer = this.mTimerPump;
                if (timer != null) {
                    timer.cancel();
                    this.mTimerPump.purge();
                }
                CircularSeekBar circularSeekBar = this.seekPump;
                if (circularSeekBar != null) {
                    circularSeekBar.setVisibility(8);
                }
                synchronized (this.timerLock) {
                    this.isAnyTimerRunning = false;
                }
            }
        }
        return false;
    }

    private void setHandlerPump() {
        synchronized (this.timerLock) {
            if (this.isAnyTimerRunning) {
                Log.d("TimerLock", "Pump timer blocked - " + this.currentRunningTimer + " is running");
                return;
            }
            this.isAnyTimerRunning = true;
            this.currentRunningTimer = "PUMP";
            Timer timer = this.mTimerPump;
            if (timer != null) {
                timer.cancel();
                this.mTimerPump.purge();
            }
            if (this.isShortPressed) {
                this.progressPump = 100;
            } else {
                this.progressPump = 0;
                CircularSeekBar circularSeekBar = this.seekPump;
                if (circularSeekBar != null) {
                    circularSeekBar.setProgress(0);
                }
                CircularSeekBar circularSeekBar2 = this.seekPump;
                if (circularSeekBar2 != null) {
                    circularSeekBar2.setVisibility(0);
                }
            }
            Timer timer2 = new Timer();
            this.mTimerPump = timer2;
            timer2.schedule(new AnonymousClass6(), 0L, 7L);
        }
    }

    /* JADX INFO: renamed from: com.ddinform.advers.MainActivity$6, reason: invalid class name */
    class AnonymousClass6 extends TimerTask {
        AnonymousClass6() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            if (MainActivity.this.progressPump < 100) {
                MainActivity.this.progressPump += 2;
                if (MainActivity.this.seekPump != null) {
                    MainActivity.this.seekPump.setProgress(MainActivity.this.progressPump);
                    return;
                }
                return;
            }
            if (MainActivity.this.mTimerPump != null) {
                MainActivity.this.mTimerPump.cancel();
                MainActivity.this.mTimerPump.purge();
            }
            MainActivity.this.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.MainActivity$6$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m284lambda$run$0$comddinformadversMainActivity$6();
                }
            });
        }

        /* JADX WARN: Code duplicated, block: B:58:0x01db  */
        /* JADX WARN: Code duplicated, block: B:60:0x01e8 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:61:0x01ea  */
        /* JADX WARN: Code duplicated, block: B:62:0x01f6  */
        /* JADX WARN: Code duplicated, block: B:63:0x0202 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:64:0x0204  */
        /* JADX WARN: Code duplicated, block: B:65:0x0212  */
        /* JADX INFO: renamed from: lambda$run$0$com-ddinform-advers-MainActivity$6, reason: not valid java name */
        /* synthetic */ void m284lambda$run$0$comddinformadversMainActivity$6() {
            boolean z;
            synchronized (MainActivity.this.timerLock) {
                MainActivity.this.isAnyTimerRunning = false;
            }
            Vibrator vibrator = (Vibrator) MainActivity.this.getSystemService("vibrator");
            if (Build.VERSION.SDK_INT >= 26) {
                vibrator.vibrate(VibrationEffect.createOneShot(5L, -1));
            } else {
                vibrator.vibrate(5L);
            }
            if (MainActivity.this.seekPump != null) {
                MainActivity.this.seekPump.setVisibility(8);
            }
            if (MainActivity.this.devices != null) {
                if (MainActivity.this.devices.terminal != null && MainActivity.this.devices.terminal.control != null) {
                    boolean zChangePumpMode = MainActivity.this.devices.terminal.control.changePumpMode();
                    if (MainActivity.this.devices.listDrawerPosition < 0 || MainActivity.this.devices.listDrawerPosition >= MainActivity.this.devices.listDrawer.size()) {
                        z = false;
                    } else {
                        boolean z2 = MainActivity.this.devices.listDrawer.get(MainActivity.this.devices.listDrawerPosition).isOnlineWeb;
                        z = MainActivity.this.devices.listDrawer.get(MainActivity.this.devices.listDrawerPosition).isOnlineBle;
                    }
                    SharedPreferences sharedPreferences = MainActivity.this.getSharedPreferences("user", 0);
                    boolean z3 = sharedPreferences.getBoolean(Preferences.KEY_MODEM_DRAGONFLY, false);
                    if (!z) {
                        Terminal terminal = MainActivity.this.devices.terminal;
                        if (!z3 ? terminal.ecoServer != null : terminal.dragonflyServer != null) {
                            if (MainActivity.this.devices.terminal.deviceProtocol == 2) {
                                if (zChangePumpMode) {
                                    MainActivity.this.devices.terminal.setCommandPump();
                                } else {
                                    MainActivity.this.devices.terminal.setCommandStop();
                                }
                            } else if (zChangePumpMode) {
                                MainActivity.this.devices.terminal.control.sendCommandLong();
                            } else {
                                MainActivity.this.devices.terminal.control.sendCommand();
                            }
                        } else if (zChangePumpMode) {
                            if (z3) {
                                if (MainActivity.this.devices.webSocketManager != null) {
                                    MainActivity.this.devices.webSocketManager.setCommand(HeaterCommands.START_CIRCULATION, Control.isCirculationSocketCommandCanBeSent);
                                    MainActivity.this.showPumpButtonPreloader();
                                    MainActivity.this.TIMER_DRAGONFLY_STAGE_LEFT = 90000L;
                                    MainActivity.this.isDragonflyHeating = false;
                                    MainActivity.this.isDragonflyCirculation = true;
                                    MainActivity.this.isDragonflyPump = true;
                                    MainActivity.this.isDragonflyVentilation = false;
                                    MainActivity.this.startCountDownChangeStageTimer();
                                }
                            } else if (sharedPreferences.getBoolean(Preferences.KEY_MODEM_ECO_DEVICE, false)) {
                                MainActivity.this.devices.terminal.ecoServer.commandStartPump();
                            }
                        } else if (z3) {
                            if (MainActivity.this.devices.webSocketManager != null) {
                                MainActivity.this.devices.webSocketManager.setCommand("stop", Control.isCirculationSocketCommandCanBeSent);
                                MainActivity.this.showPumpButtonPreloader();
                                MainActivity.this.TIMER_DRAGONFLY_STAGE_LEFT = 90000L;
                                MainActivity.this.isDragonflyHeating = false;
                                MainActivity.this.isDragonflyCirculation = true;
                                MainActivity.this.isDragonflyPump = true;
                                MainActivity.this.isDragonflyVentilation = false;
                                MainActivity.this.startCountDownChangeStageTimer();
                                if (MainActivity.this.devices != null && MainActivity.this.devices.terminal != null && MainActivity.this.devices.terminal.control != null && MainActivity.this.devices.terminal.control.btnHeater != null) {
                                    MainActivity.this.devices.terminal.control.btnHeater.setAlpha(0.3f);
                                    MainActivity.this.devices.terminal.control.btnHeater.setClickable(false);
                                }
                            }
                        } else if (sharedPreferences.getBoolean(Preferences.KEY_MODEM_ECO_DEVICE, false)) {
                            MainActivity.this.devices.terminal.ecoServer.commandFinishDevice();
                        }
                    } else if (MainActivity.this.devices.terminal.deviceProtocol == 2) {
                        if (zChangePumpMode) {
                            MainActivity.this.devices.terminal.setCommandPump();
                        } else {
                            MainActivity.this.devices.terminal.setCommandStop();
                        }
                    } else if (zChangePumpMode) {
                        MainActivity.this.devices.terminal.control.sendCommandLong();
                    } else {
                        MainActivity.this.devices.terminal.control.sendCommand();
                    }
                }
                if (MainActivity.this.devices.controlDemo != null) {
                    MainActivity.this.devices.controlDemo.changePumpMode();
                }
            }
        }
    }

    private void onClickVentilation(View view, final View view2) {
        view.setOnTouchListener(new View.OnTouchListener() { // from class: com.ddinform.advers.MainActivity$$ExternalSyntheticLambda29
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view3, MotionEvent motionEvent) {
                return this.f$0.m250lambda$onClickVentilation$18$comddinformadversMainActivity(view2, view3, motionEvent);
            }
        });
    }

    /* JADX WARN: Code duplicated, block: B:89:0x012e  */
    /* JADX INFO: renamed from: lambda$onClickVentilation$18$com-ddinform-advers-MainActivity, reason: not valid java name */
    /* synthetic */ boolean m250lambda$onClickVentilation$18$comddinformadversMainActivity(View view, View view2, MotionEvent motionEvent) {
        boolean z;
        Devices devices = this.devices;
        boolean z2 = devices == null || devices.terminal == null || this.devices.terminal.control == null || this.devices.terminal.control.btnHeater == null || !"1".equals(this.devices.terminal.control.btnHeater.getTag());
        SharedPreferences sharedPreferences = getSharedPreferences("user", 0);
        boolean z3 = sharedPreferences.getBoolean(Preferences.KEY_MODEM_DRAGONFLY, false);
        boolean z4 = sharedPreferences.getBoolean(Preferences.KEY_BLE_DEVICE, false);
        if (z2 || (!z4 ? Control.isCirculationSocketCommandCanBeSent : Control.isBleCirculationCommandCanBeSent)) {
            int action = motionEvent.getAction();
            if (action == 0) {
                pressDownButton(view);
                Devices devices2 = this.devices;
                if (devices2 != null && devices2.terminal != null) {
                    if (z4) {
                        view2.setClickable(Control.isBleCirculationCommandCanBeSent && !((TextView) findViewById(R.id.text_heater_stage)).getText().toString().equals(getString(R.string.connect_to_device)) && (this.devices.terminal.control != null && this.devices.terminal.control.btnVentilation != null && (this.devices.terminal.control.btnVentilation.getAlpha() > 0.3f ? 1 : (this.devices.terminal.control.btnVentilation.getAlpha() == 0.3f ? 0 : -1)) != 0) && Control.stage != 4);
                    } else {
                        boolean z5 = (this.devices.terminal.control == null || this.devices.terminal.control.btnVentilation == null || this.devices.terminal.control.btnVentilation.getAlpha() == 0.3f) ? false : true;
                        Terminal terminal = this.devices.terminal;
                        if (!z3 ? terminal.ecoServer != null : terminal.dragonflyServer != null) {
                            if (!z3 ? !this.devices.terminal.ecoServer.isCommand : !(!Control.isCirculationSocketCommandCanBeSent || !z5)) {
                                z = Control.stage != 4;
                            }
                            view2.setClickable(z);
                        }
                    }
                    if (view2.isClickable()) {
                        setHandlerVentilation();
                    }
                }
            } else if (action == 1) {
                pressUpButton(view);
                Timer timer = this.mTimerVentilation;
                if (timer != null) {
                    timer.cancel();
                    this.mTimerVentilation.purge();
                }
                CircularSeekBar circularSeekBar = this.seekVentilation;
                if (circularSeekBar != null) {
                    circularSeekBar.setVisibility(8);
                }
                synchronized (this.timerLock) {
                    this.isAnyTimerRunning = false;
                }
            }
        }
        return false;
    }

    private void setHandlerVentilation() {
        synchronized (this.timerLock) {
            if (this.isAnyTimerRunning) {
                Log.d("TimerLock", "Vent timer blocked - " + this.currentRunningTimer + " is running");
                return;
            }
            this.isAnyTimerRunning = true;
            this.currentRunningTimer = "VENT";
            Timer timer = this.mTimerVentilation;
            if (timer != null) {
                timer.cancel();
                this.mTimerVentilation.purge();
            }
            if (this.isShortPressed) {
                this.progressVentilation = 100;
            } else {
                this.progressVentilation = 0;
                CircularSeekBar circularSeekBar = this.seekVentilation;
                if (circularSeekBar != null) {
                    circularSeekBar.setProgress(0);
                }
                CircularSeekBar circularSeekBar2 = this.seekVentilation;
                if (circularSeekBar2 != null) {
                    circularSeekBar2.setVisibility(0);
                }
            }
            Timer timer2 = new Timer();
            this.mTimerVentilation = timer2;
            timer2.schedule(new AnonymousClass7(), 0L, 7L);
        }
    }

    /* JADX INFO: renamed from: com.ddinform.advers.MainActivity$7, reason: invalid class name */
    class AnonymousClass7 extends TimerTask {
        AnonymousClass7() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            if (MainActivity.this.progressVentilation < 100) {
                MainActivity.this.progressVentilation += 2;
                if (MainActivity.this.seekVentilation != null) {
                    MainActivity.this.seekVentilation.setProgress(MainActivity.this.progressVentilation);
                    return;
                }
                return;
            }
            if (MainActivity.this.mTimerVentilation != null) {
                MainActivity.this.mTimerVentilation.cancel();
                MainActivity.this.mTimerVentilation.purge();
            }
            MainActivity.this.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.MainActivity$7$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m285lambda$run$0$comddinformadversMainActivity$7();
                }
            });
        }

        /* JADX WARN: Code duplicated, block: B:56:0x01d5  */
        /* JADX WARN: Code duplicated, block: B:58:0x01e2 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:59:0x01e4  */
        /* JADX WARN: Code duplicated, block: B:60:0x01f0  */
        /* JADX WARN: Code duplicated, block: B:61:0x01fc A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:62:0x01fe  */
        /* JADX WARN: Code duplicated, block: B:63:0x020c  */
        /* JADX INFO: renamed from: lambda$run$0$com-ddinform-advers-MainActivity$7, reason: not valid java name */
        /* synthetic */ void m285lambda$run$0$comddinformadversMainActivity$7() {
            boolean z;
            synchronized (MainActivity.this.timerLock) {
                MainActivity.this.isAnyTimerRunning = false;
            }
            Vibrator vibrator = (Vibrator) MainActivity.this.getSystemService("vibrator");
            if (Build.VERSION.SDK_INT >= 26) {
                vibrator.vibrate(VibrationEffect.createOneShot(5L, -1));
            } else {
                vibrator.vibrate(5L);
            }
            if (MainActivity.this.seekVentilation != null) {
                MainActivity.this.seekVentilation.setVisibility(8);
            }
            if (MainActivity.this.devices != null) {
                if (MainActivity.this.devices.terminal != null && MainActivity.this.devices.terminal.control != null) {
                    boolean zChangeVentilationMode = MainActivity.this.devices.terminal.control.changeVentilationMode();
                    if (MainActivity.this.devices.listDrawerPosition < 0 || MainActivity.this.devices.listDrawerPosition >= MainActivity.this.devices.listDrawer.size()) {
                        z = false;
                    } else {
                        boolean z2 = MainActivity.this.devices.listDrawer.get(MainActivity.this.devices.listDrawerPosition).isOnlineWeb;
                        z = MainActivity.this.devices.listDrawer.get(MainActivity.this.devices.listDrawerPosition).isOnlineBle;
                    }
                    SharedPreferences sharedPreferences = MainActivity.this.getSharedPreferences("user", 0);
                    boolean z3 = sharedPreferences.getBoolean(Preferences.KEY_MODEM_DRAGONFLY, false);
                    boolean z4 = sharedPreferences.getBoolean(Preferences.KEY_MODEM_ECO_DEVICE, false);
                    if (!z) {
                        Terminal terminal = MainActivity.this.devices.terminal;
                        if (!z3 ? terminal.ecoServer != null : terminal.dragonflyServer != null) {
                            if (MainActivity.this.devices.terminal.deviceProtocol == 2) {
                                if (zChangeVentilationMode) {
                                    MainActivity.this.devices.terminal.setCommandVentilation();
                                } else {
                                    MainActivity.this.devices.terminal.setCommandStop();
                                }
                            } else if (zChangeVentilationMode) {
                                MainActivity.this.devices.terminal.control.sendCommandLong();
                            } else {
                                MainActivity.this.devices.terminal.control.sendCommand();
                            }
                        } else if (zChangeVentilationMode) {
                            if (z3) {
                                if (MainActivity.this.devices.webSocketManager != null) {
                                    MainActivity.this.devices.webSocketManager.setCommand(HeaterCommands.START_CIRCULATION, Control.isCirculationSocketCommandCanBeSent);
                                    MainActivity.this.showVentButtonPreloader();
                                    MainActivity.this.TIMER_DRAGONFLY_STAGE_LEFT = 90000L;
                                    MainActivity.this.isDragonflyHeating = false;
                                    MainActivity.this.isDragonflyCirculation = true;
                                    MainActivity.this.isDragonflyPump = false;
                                    MainActivity.this.isDragonflyVentilation = true;
                                    MainActivity.this.startCountDownChangeStageTimer();
                                }
                            } else if (z4) {
                                MainActivity.this.devices.terminal.ecoServer.commandStartVentilation();
                            }
                        } else if (z3) {
                            if (MainActivity.this.devices.webSocketManager != null) {
                                MainActivity.this.devices.webSocketManager.setCommand("stop", Control.isCirculationSocketCommandCanBeSent);
                                MainActivity.this.showVentButtonPreloader();
                                MainActivity.this.TIMER_DRAGONFLY_STAGE_LEFT = 90000L;
                                MainActivity.this.isDragonflyHeating = false;
                                MainActivity.this.isDragonflyCirculation = true;
                                MainActivity.this.isDragonflyPump = false;
                                MainActivity.this.isDragonflyVentilation = true;
                                MainActivity.this.startCountDownChangeStageTimer();
                                if (MainActivity.this.devices != null && MainActivity.this.devices.terminal != null && MainActivity.this.devices.terminal.control != null && MainActivity.this.devices.terminal.control.btnHeater != null) {
                                    MainActivity.this.devices.terminal.control.btnHeater.setAlpha(0.3f);
                                    MainActivity.this.devices.terminal.control.btnHeater.setClickable(false);
                                }
                            }
                        } else if (z4) {
                            MainActivity.this.devices.terminal.ecoServer.commandFinishDevice();
                        }
                    } else if (MainActivity.this.devices.terminal.deviceProtocol == 2) {
                        if (zChangeVentilationMode) {
                            MainActivity.this.devices.terminal.setCommandVentilation();
                        } else {
                            MainActivity.this.devices.terminal.setCommandStop();
                        }
                    } else if (zChangeVentilationMode) {
                        MainActivity.this.devices.terminal.control.sendCommandLong();
                    } else {
                        MainActivity.this.devices.terminal.control.sendCommand();
                    }
                }
                if (MainActivity.this.devices.controlDemo != null) {
                    MainActivity.this.devices.controlDemo.changeVentilationMode();
                }
            }
        }
    }

    private void onClickEco(View view, final View view2) {
        view.setOnTouchListener(new View.OnTouchListener() { // from class: com.ddinform.advers.MainActivity$$ExternalSyntheticLambda33
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view3, MotionEvent motionEvent) {
                return this.f$0.m244lambda$onClickEco$19$comddinformadversMainActivity(view2, view3, motionEvent);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$onClickEco$19$com-ddinform-advers-MainActivity, reason: not valid java name */
    /* synthetic */ boolean m244lambda$onClickEco$19$comddinformadversMainActivity(View view, View view2, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                return false;
            }
            pressUpButton(view);
            return false;
        }
        pressDownButton(view);
        Devices devices = this.devices;
        if (devices == null) {
            return false;
        }
        if (devices.terminal != null && this.devices.terminal.control != null) {
            this.devices.terminal.control.changeEcoMode();
            this.devices.terminal.control.sendCommandLong();
        }
        if (this.devices.controlDemo == null) {
            return false;
        }
        this.devices.controlDemo.changeEcoMode();
        return false;
    }

    private void onClickRefill(View view, final View view2) {
        view.setOnTouchListener(new View.OnTouchListener() { // from class: com.ddinform.advers.MainActivity$$ExternalSyntheticLambda34
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view3, MotionEvent motionEvent) {
                return this.f$0.m247lambda$onClickRefill$20$comddinformadversMainActivity(view2, view3, motionEvent);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$onClickRefill$20$com-ddinform-advers-MainActivity, reason: not valid java name */
    /* synthetic */ boolean m247lambda$onClickRefill$20$comddinformadversMainActivity(View view, View view2, MotionEvent motionEvent) {
        if (motionEvent.getAction() != 0) {
            return false;
        }
        pressDownButton(view);
        return false;
    }

    private void setHandlerRefill() {
        Timer timer = this.mTimerRefill;
        if (timer != null) {
            timer.cancel();
            this.mTimerRefill.purge();
        }
        CircularSeekBar circularSeekBar = (CircularSeekBar) findViewById(R.id.seek_refill);
        this.progressRefill = 0;
        circularSeekBar.setProgress(0);
        circularSeekBar.setVisibility(0);
        Timer timer2 = new Timer();
        this.mTimerRefill = timer2;
        timer2.schedule(new AnonymousClass8(circularSeekBar), 0L, 7L);
    }

    /* JADX INFO: renamed from: com.ddinform.advers.MainActivity$8, reason: invalid class name */
    class AnonymousClass8 extends TimerTask {
        final /* synthetic */ CircularSeekBar val$seek;

        AnonymousClass8(CircularSeekBar circularSeekBar) {
            this.val$seek = circularSeekBar;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            if (MainActivity.this.progressRefill < 100) {
                MainActivity.this.progressRefill += 2;
                this.val$seek.setProgress(MainActivity.this.progressRefill);
            } else {
                if (MainActivity.this.mTimerRefill != null) {
                    MainActivity.this.mTimerRefill.cancel();
                    MainActivity.this.mTimerRefill.purge();
                }
                MainActivity mainActivity = MainActivity.this;
                final CircularSeekBar circularSeekBar = this.val$seek;
                mainActivity.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.MainActivity$8$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.m286lambda$run$0$comddinformadversMainActivity$8(circularSeekBar);
                    }
                });
            }
        }

        /* JADX WARN: Code duplicated, block: B:28:0x00c8  */
        /* JADX WARN: Code duplicated, block: B:30:0x00d5 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:31:0x00d7  */
        /* JADX WARN: Code duplicated, block: B:32:0x00e3  */
        /* JADX WARN: Code duplicated, block: B:33:0x00ef A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:34:0x00f1  */
        /* JADX WARN: Code duplicated, block: B:35:0x00ff  */
        /* JADX INFO: renamed from: lambda$run$0$com-ddinform-advers-MainActivity$8, reason: not valid java name */
        /* synthetic */ void m286lambda$run$0$comddinformadversMainActivity$8(CircularSeekBar circularSeekBar) {
            boolean z;
            Vibrator vibrator = (Vibrator) MainActivity.this.getSystemService("vibrator");
            if (Build.VERSION.SDK_INT >= 26) {
                vibrator.vibrate(VibrationEffect.createOneShot(5L, -1));
            } else {
                vibrator.vibrate(5L);
            }
            circularSeekBar.setVisibility(8);
            if (MainActivity.this.devices != null) {
                if (MainActivity.this.devices.terminal != null && MainActivity.this.devices.terminal.control != null) {
                    boolean zChangeRefillMode = MainActivity.this.devices.terminal.control.changeRefillMode();
                    if (MainActivity.this.devices.listDrawerPosition < 0 || MainActivity.this.devices.listDrawerPosition >= MainActivity.this.devices.listDrawer.size()) {
                        z = false;
                    } else {
                        boolean z2 = MainActivity.this.devices.listDrawer.get(MainActivity.this.devices.listDrawerPosition).isOnlineWeb;
                        z = MainActivity.this.devices.listDrawer.get(MainActivity.this.devices.listDrawerPosition).isOnlineBle;
                    }
                    boolean z3 = MainActivity.this.getSharedPreferences("user", 0).getBoolean(Preferences.KEY_MODEM_DRAGONFLY, false);
                    if (!z) {
                        Terminal terminal = MainActivity.this.devices.terminal;
                        if (!z3 ? terminal.ecoServer == null : terminal.dragonflyServer == null) {
                            if (MainActivity.this.devices.terminal.deviceProtocol == 2) {
                                if (zChangeRefillMode) {
                                    MainActivity.this.devices.terminal.setCommandRefill();
                                } else {
                                    MainActivity.this.devices.terminal.setCommandStop();
                                }
                            } else if (zChangeRefillMode) {
                                MainActivity.this.devices.terminal.control.sendCommandRefillStart();
                            } else {
                                MainActivity.this.devices.terminal.control.sendCommandRefillStop();
                            }
                        }
                    } else if (MainActivity.this.devices.terminal.deviceProtocol == 2) {
                        if (zChangeRefillMode) {
                            MainActivity.this.devices.terminal.setCommandRefill();
                        } else {
                            MainActivity.this.devices.terminal.setCommandStop();
                        }
                    } else if (zChangeRefillMode) {
                        MainActivity.this.devices.terminal.control.sendCommandRefillStart();
                    } else {
                        MainActivity.this.devices.terminal.control.sendCommandRefillStop();
                    }
                }
                Control control = MainActivity.this.devices.controlDemo;
            }
        }
    }

    private void clearStory() {
        for (int i = 0; i < 1024; i++) {
            storyArray[i] = new StoryArray();
        }
    }

    private void toSwapStory(int i, int i2) {
        StoryArray[] storyArrayArr = storyDayArray;
        StoryArray storyArray2 = storyArrayArr[i];
        storyArrayArr[i] = storyArrayArr[i2];
        storyArrayArr[i2] = storyArray2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void viewStory() {
        String[] strArr = {getString(R.string.story_0), getString(R.string.story_1), getString(R.string.story_2), getString(R.string.story_3), getString(R.string.story_4), getString(R.string.story_5), getString(R.string.story_6), getString(R.string.story_7), getString(R.string.story_8), getString(R.string.story_9), getString(R.string.story_10), getString(R.string.story_11), getString(R.string.story_12)};
        int[] iArr = {R.drawable.story_image_attention, R.drawable.story_image_power_green, R.drawable.story_image_power_red, R.drawable.story_image_power_green, R.drawable.story_image_power_green, R.drawable.story_image_start, R.drawable.story_image_work, R.drawable.story_image_timer, R.drawable.story_image_blow, R.drawable.story_image_stop, R.drawable.story_image_blow, R.drawable.story_image_blow, R.drawable.story_image_setup};
        ArrayList<HashMap<String, Object>> arrayList = mCatList;
        if (arrayList != null) {
            arrayList.clear();
        }
        for (int i = 0; i < 1024; i++) {
            storyDayArray[i] = new StoryArray();
        }
        int i2 = 0;
        for (int i3 = 0; i3 < 1024; i3++) {
            int i4 = startPointStory + i3;
            if (i4 >= 1024) {
                i4 -= 1024;
            }
            StoryArray[] storyArrayArr = storyArray;
            if (storyArrayArr != null && storyArrayArr[i4].week != -1 && storyArray[i4].week == this.graphWeek) {
                storyDayArray[i2] = storyArray[i4];
                i2++;
            }
        }
        bubbleSorterStory(i2);
        for (int i5 = 0; i5 < i2; i5++) {
            String strTimeToString = timeToString(storyDayArray[i5].hour, storyDayArray[i5].minute);
            if (storyDayArray[i5].code < 128) {
                HashMap<String, Object> map = new HashMap<>();
                if (storyDayArray[i5].code < 13) {
                    map.put(TITLE, strArr[storyDayArray[i5].code]);
                } else {
                    map.put(TITLE, "");
                }
                map.put(TIME, strTimeToString);
                if (storyDayArray[i5].code < 13) {
                    map.put(ICON, Integer.valueOf(iArr[storyDayArray[i5].code]));
                } else {
                    map.put(ICON, Integer.valueOf(iArr[0]));
                }
                ArrayList<HashMap<String, Object>> arrayList2 = mCatList;
                if (arrayList2 != null) {
                    arrayList2.add(map);
                }
            } else {
                HashMap<String, Object> map2 = new HashMap<>();
                map2.put(TITLE, getString(R.string.story_fault) + (storyDayArray[i5].code - 128));
                map2.put(TIME, strTimeToString);
                map2.put(ICON, Integer.valueOf(R.drawable.story_image_attention));
                ArrayList<HashMap<String, Object>> arrayList3 = mCatList;
                if (arrayList3 != null) {
                    arrayList3.add(map2);
                }
            }
        }
        SimpleAdapter simpleAdapter = adapterList;
        if (simpleAdapter == null) {
            if (this.listStory != null) {
                adapterList = new SimpleAdapter(this, mCatList, R.layout.list_data, new String[]{TIME, TITLE, DESCRIPTION, ICON}, new int[]{R.id.text_time, R.id.text1, R.id.text2, R.id.img});
                Parcelable parcelableOnSaveInstanceState = this.listStory.onSaveInstanceState();
                this.listStory.setAdapter((ListAdapter) adapterList);
                this.listStory.onRestoreInstanceState(parcelableOnSaveInstanceState);
                this.listStory.setOnItemClickListener(new DrawerItemClickListener());
                this.listStory.setOnItemLongClickListener(new DrawerItemLongClickListener());
                return;
            }
            return;
        }
        simpleAdapter.notifyDataSetChanged();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setStory(int[] iArr) {
        if (iArr == null) {
            return;
        }
        int i = (iArr[17] << 8) + iArr[18];
        StoryArray[] storyArrayArr = storyArray;
        if (i >= storyArrayArr.length || storyArrayArr == null || storyArrayArr[i] == null) {
            return;
        }
        int i2 = this.modeStory;
        int i3 = iArr[19];
        int i4 = 0;
        if (i2 != i3) {
            this.modeStory = i3;
            if (i3 == 0) {
                clearStory();
                while (i4 < 16) {
                    int i5 = i4 + 1;
                    int i6 = iArr[i5];
                    if (i6 == 0 && iArr[i4 + 2] == 0 && iArr[i4 + 3] == 0 && iArr[i4 + 4] == 0) {
                        break;
                    }
                    storyArray[i].week = i6 >> 5;
                    storyArray[i].hour = iArr[i5] & 31;
                    storyArray[i].minute = iArr[i4 + 2];
                    i4 += 4;
                    storyArray[i].code = iArr[i4];
                    int i7 = i - 1;
                    i = i7 < 0 ? i + 1023 : i7;
                }
                startPointStory = i;
                return;
            }
            return;
        }
        if (i2 == 0) {
            while (i4 < 16) {
                int i8 = i4 + 1;
                int i9 = iArr[i8];
                if (i9 == 0 && iArr[i4 + 2] == 0 && iArr[i4 + 3] == 0 && iArr[i4 + 4] == 0) {
                    break;
                }
                storyArray[i].week = i9 >> 5;
                storyArray[i].hour = iArr[i8] & 31;
                storyArray[i].minute = iArr[i4 + 2];
                i4 += 4;
                storyArray[i].code = iArr[i4];
                int i10 = i - 1;
                i = i10 < 0 ? i + 1023 : i10;
            }
            startPointStory = i;
            return;
        }
        int i11 = 0;
        while (i11 < 16) {
            int i12 = i11 + 1;
            int i13 = iArr[i12];
            if (i13 == 0 && iArr[i11 + 2] == 0 && iArr[i11 + 3] == 0 && iArr[i11 + 4] == 0) {
                return;
            }
            storyArray[i].week = i13 >> 5;
            storyArray[i].hour = iArr[i12] & 31;
            storyArray[i].minute = iArr[i11 + 2];
            i11 += 4;
            storyArray[i].code = iArr[i11];
            i++;
            if (i >= 1024) {
                i = 0;
            }
        }
    }

    public void bubbleSorterStory(int i) {
        for (int i2 = i - 1; i2 >= 1; i2--) {
            int i3 = 0;
            while (i3 < i2) {
                int i4 = i3 + 1;
                if ((storyDayArray[i3].hour * 60) + storyDayArray[i3].minute > (storyDayArray[i4].hour * 60) + storyDayArray[i4].minute) {
                    toSwapStory(i3, i4);
                }
                i3 = i4;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0076  */
    public void onClickStory(View view) {
        boolean z;
        Devices devices = this.devices;
        if (devices != null && devices.terminal != null && this.devices.terminal.control != null) {
            if (this.devices.listDrawerPosition < 0 || this.devices.listDrawerPosition >= this.devices.listDrawer.size()) {
                z = false;
            } else {
                boolean z2 = this.devices.listDrawer.get(this.devices.listDrawerPosition).isOnlineWeb;
                z = this.devices.listDrawer.get(this.devices.listDrawerPosition).isOnlineBle;
            }
            SharedPreferences sharedPreferences = getSharedPreferences("user", 0);
            boolean z3 = sharedPreferences.getBoolean(Preferences.KEY_MODEM_DRAGONFLY, false);
            sharedPreferences.getBoolean(Preferences.KEY_MODEM_ECO_DEVICE, false);
            if (!z) {
                Terminal terminal = this.devices.terminal;
                if (!z3 ? terminal.ecoServer != null : terminal.dragonflyServer != null) {
                    openStory();
                } else if (z3) {
                    this.devices.terminal.dragonflyServer.dataGetHistory();
                }
            } else {
                openStory();
            }
        }
        openStory();
    }

    public void onClickFutureStory(View view) {
        if (getSharedPreferences("user", 0).getBoolean(Preferences.KEY_MODEM_DRAGONFLY, false)) {
            DragonflyStorySheet dragonflyStorySheet = new DragonflyStorySheet();
            Devices devices = this.devices;
            if (devices != null && devices.terminal != null) {
                Bundle bundle = new Bundle();
                bundle.putInt("device_type", this.devices.terminal.deviceType);
                dragonflyStorySheet.setArguments(bundle);
            }
            dragonflyStorySheet.show(getSupportFragmentManager(), "DragonflyStorySheet");
            return;
        }
        Devices devices2 = this.devices;
        if (devices2 != null && devices2.terminal != null) {
            int i = this.devices.terminal.deviceType;
        }
        BleStorySheet bleStorySheet = new BleStorySheet();
        Bundle bundle2 = new Bundle();
        bundle2.putInt("device_type", this.devices.terminal.deviceType);
        bleStorySheet.setArguments(bundle2);
        bleStorySheet.show(getSupportFragmentManager(), "BleStorySheet");
    }

    public void openStory() {
        Intent intent = new Intent(this, (Class<?>) StoryActivity.class);
        Log.i(TAG, "onClickStory idSelectedDevice:" + this.devices.getIdSelectedDevice());
        Intent intentPreferencesToIntent = StoryActivity.preferencesToIntent(getSharedPreferences(getSharedPreferences(Terminal.APP_PREFERENCES, 0).getString(Preferences.KEY_SELECTED_DEVICE, Control.globalSelectedIdDevice), 0));
        intent.setFlags(603979776);
        intent.putExtras(intentPreferencesToIntent);
        startActivity(intent);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0076  */
    public void onClickDiagnostic(View view) {
        boolean z;
        Devices devices = this.devices;
        if (devices != null && devices.terminal != null && this.devices.terminal.control != null) {
            if (this.devices.listDrawerPosition < 0 || this.devices.listDrawerPosition >= this.devices.listDrawer.size()) {
                z = false;
            } else {
                boolean z2 = this.devices.listDrawer.get(this.devices.listDrawerPosition).isOnlineWeb;
                z = this.devices.listDrawer.get(this.devices.listDrawerPosition).isOnlineBle;
            }
            SharedPreferences sharedPreferences = getSharedPreferences("user", 0);
            boolean z3 = sharedPreferences.getBoolean(Preferences.KEY_MODEM_DRAGONFLY, false);
            sharedPreferences.getBoolean(Preferences.KEY_MODEM_ECO_DEVICE, false);
            if (!z) {
                Terminal terminal = this.devices.terminal;
                if (!z3 ? terminal.ecoServer != null : terminal.dragonflyServer != null) {
                    openDiagnostic();
                } else if (z3) {
                    this.devices.terminal.dragonflyServer.dataGetHistory();
                }
            } else {
                openDiagnostic();
            }
        }
        openDiagnostic();
    }

    public void openDiagnostic() {
        Intent intent = new Intent(this, (Class<?>) DiagnosticActivity.class);
        Intent intentPreferencesToIntent = DiagnosticActivity.preferencesToIntent(getSharedPreferences(getSharedPreferences(Terminal.APP_PREFERENCES, 0).getString(Preferences.KEY_SELECTED_DEVICE, Control.globalSelectedIdDevice), 0), true);
        intent.setFlags(603979776);
        intent.putExtras(intentPreferencesToIntent);
        startActivity(intent);
    }

    public void onClickLeftTime(View view) {
        Control.isLeftTime = !Control.isLeftTime;
        SharedPreferences.Editor editorEdit = getSharedPreferences("user", 0).edit();
        editorEdit.putBoolean("is_left_time", Control.isLeftTime);
        editorEdit.apply();
        Devices devices = this.devices;
        if (devices == null || devices.terminal == null || this.devices.terminal.slider == null) {
            return;
        }
        this.devices.terminal.slider.setPosition();
    }

    public void onClickHome(View view) {
        findViewById(R.id.linear_devices).setVisibility(0);
        ProfileFragment profileFragment = (ProfileFragment) getSupportFragmentManager().findFragmentByTag("PROFILE_FRAGMENT");
        DiagnosticFragment diagnosticFragment = (DiagnosticFragment) getSupportFragmentManager().findFragmentByTag("DIAGNOSTIC_FRAGMENT");
        TimersTabletFragment timersTabletFragment = (TimersTabletFragment) getSupportFragmentManager().findFragmentByTag("TIMERS_FRAGMENT");
        SetupAirFragment setupAirFragment = (SetupAirFragment) getSupportFragmentManager().findFragmentByTag("SETUP_AIR_FRAGMENT");
        SetupBinarFragment setupBinarFragment = (SetupBinarFragment) getSupportFragmentManager().findFragmentByTag("SETUP_BINAR_FRAGMENT");
        Setup14TCMiniFragment setup14TCMiniFragment = (Setup14TCMiniFragment) getSupportFragmentManager().findFragmentByTag("SETUP_14TCMINI_FRAGMENT");
        SetupSpherosFragment setupSpherosFragment = (SetupSpherosFragment) getSupportFragmentManager().findFragmentByTag("SETUP_SPHEROS_FRAGMENT");
        SetupBinar10Fragment setupBinar10Fragment = (SetupBinar10Fragment) getSupportFragmentManager().findFragmentByTag("SETUP_BINAR10_FRAGMENT");
        ContactsFragment contactsFragment = (ContactsFragment) getSupportFragmentManager().findFragmentByTag("CONTACTS_FRAGMENT");
        CheckUpdateFragment checkUpdateFragment = (CheckUpdateFragment) getSupportFragmentManager().findFragmentByTag("UPDATE_FRAGMENT");
        StoryFragment storyFragment = (StoryFragment) getSupportFragmentManager().findFragmentByTag("STORY_FRAGMENT");
        DebugFragment debugFragment = (DebugFragment) getSupportFragmentManager().findFragmentByTag("DEBUG_FRAGMENT");
        AnalyticsFragment analyticsFragment = (AnalyticsFragment) getSupportFragmentManager().findFragmentByTag("ANALYTICS_FRAGMENT");
        if (profileFragment != null && profileFragment.isVisible()) {
            hideFragment(profileFragment);
            return;
        }
        if (diagnosticFragment != null && diagnosticFragment.isVisible()) {
            hideFragment(diagnosticFragment);
            return;
        }
        if (timersTabletFragment != null && timersTabletFragment.isVisible()) {
            hideFragment(timersTabletFragment);
            return;
        }
        if (setupAirFragment != null && setupAirFragment.isVisible()) {
            hideFragment(setupAirFragment);
            return;
        }
        if (setupBinarFragment != null && setupBinarFragment.isVisible()) {
            hideFragment(setupBinarFragment);
            return;
        }
        if (setup14TCMiniFragment != null && setup14TCMiniFragment.isVisible()) {
            hideFragment(setup14TCMiniFragment);
            return;
        }
        if (setupSpherosFragment != null && setupSpherosFragment.isVisible()) {
            hideFragment(setupSpherosFragment);
            return;
        }
        if (setupBinar10Fragment != null && setupBinar10Fragment.isVisible()) {
            hideFragment(setupBinar10Fragment);
            return;
        }
        if (contactsFragment != null && contactsFragment.isVisible()) {
            hideFragment(contactsFragment);
            return;
        }
        if (checkUpdateFragment != null && checkUpdateFragment.isVisible()) {
            hideFragment(checkUpdateFragment);
            return;
        }
        if (storyFragment != null && storyFragment.isVisible()) {
            hideFragment(storyFragment);
            return;
        }
        if (debugFragment != null && debugFragment.isVisible()) {
            hideFragment(debugFragment);
        } else {
            if (analyticsFragment == null || !analyticsFragment.isVisible()) {
                return;
            }
            hideFragment(analyticsFragment);
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0076  */
    public void onClickAnalytics(View view) {
        boolean z;
        Devices devices = this.devices;
        if (devices != null && devices.terminal != null && this.devices.terminal.control != null) {
            if (this.devices.listDrawerPosition < 0 || this.devices.listDrawerPosition >= this.devices.listDrawer.size()) {
                z = false;
            } else {
                boolean z2 = this.devices.listDrawer.get(this.devices.listDrawerPosition).isOnlineWeb;
                z = this.devices.listDrawer.get(this.devices.listDrawerPosition).isOnlineBle;
            }
            SharedPreferences sharedPreferences = getSharedPreferences("user", 0);
            boolean z3 = sharedPreferences.getBoolean(Preferences.KEY_MODEM_DRAGONFLY, false);
            sharedPreferences.getBoolean(Preferences.KEY_MODEM_ECO_DEVICE, false);
            if (!z) {
                Terminal terminal = this.devices.terminal;
                if (!z3 ? terminal.ecoServer != null : terminal.dragonflyServer != null) {
                    openAnalytics();
                } else if (z3) {
                    this.devices.terminal.dragonflyServer.dataGetGraphs();
                }
            } else {
                openAnalytics();
            }
        }
        openAnalytics();
    }

    public void openAnalytics() {
        Intent intent = new Intent(this, (Class<?>) AnalyticsActivity.class);
        Intent intentPreferencesToIntent = AnalyticsActivity.preferencesToIntent(getSharedPreferences(getSharedPreferences(Terminal.APP_PREFERENCES, 0).getString(Preferences.KEY_SELECTED_DEVICE, Control.globalSelectedIdDevice), 0));
        intent.setFlags(603979776);
        intent.putExtras(intentPreferencesToIntent);
        startActivity(intent);
    }

    private void clearGraph() {
        for (int i = 0; i < 5040; i++) {
            graphArray[i] = new GraphArray();
        }
    }

    private void toSwap(int i, int i2) {
        GraphArray[] graphArrayArr = graphArray;
        GraphArray graphArray2 = graphArrayArr[i];
        graphArrayArr[i] = graphArrayArr[i2];
        graphArrayArr[i2] = graphArray2;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0086  */
    public void onClickProfile(View view) {
        boolean z;
        Devices devices = this.devices;
        if (devices != null && devices.terminal != null && this.devices.terminal.control != null) {
            if (this.devices.listDrawerPosition < 0 || this.devices.listDrawerPosition >= this.devices.listDrawer.size()) {
                z = false;
            } else {
                boolean z2 = this.devices.listDrawer.get(this.devices.listDrawerPosition).isOnlineWeb;
                z = this.devices.listDrawer.get(this.devices.listDrawerPosition).isOnlineBle;
            }
            isDeviceOk();
            SharedPreferences sharedPreferences = getSharedPreferences("user", 0);
            boolean z3 = sharedPreferences.getBoolean(Preferences.KEY_MODEM_DRAGONFLY, false);
            boolean z4 = sharedPreferences.getBoolean(Preferences.KEY_MODEM_ECO_DEVICE, false);
            if (isDeviceOk() && !z) {
                Terminal terminal = this.devices.terminal;
                if (!z3 ? terminal.ecoServer != null : terminal.dragonflyServer != null) {
                    openProfile();
                } else if (!z4) {
                    openProfile();
                } else if (z4) {
                    this.devices.terminal.ecoServer.dataGetPhones();
                }
            } else {
                openProfile();
            }
        }
        if (Control.isModemConnected && getSharedPreferences("user", 0).getBoolean(Preferences.KEY_MODEM_ECO_DEVICE, false)) {
            ImageButton imageButton = this.ecoBtnProfile;
            if (imageButton != null) {
                imageButton.setClickable(false);
            }
            Log.i(TAG, "setHandlerWaitGetPhones...");
            setHandlerWaitGetPhones();
        }
    }

    public void onClickAboutApp(View view) {
        startActivity(new Intent(this, (Class<?>) AboutActivity.class));
    }

    private void setHandlerWaitGetPhones() {
        Timer timer = this.mTimerWaitGetPhones;
        if (timer != null) {
            timer.cancel();
            this.mTimerWaitGetPhones.purge();
        }
        Timer timer2 = new Timer();
        this.mTimerWaitGetPhones = timer2;
        timer2.schedule(new AnonymousClass9(), 0L, 200L);
    }

    /* JADX INFO: renamed from: com.ddinform.advers.MainActivity$9, reason: invalid class name */
    class AnonymousClass9 extends TimerTask {
        AnonymousClass9() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            MainActivity.this.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.MainActivity$9$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m287lambda$run$0$comddinformadversMainActivity$9();
                }
            });
        }

        /* JADX INFO: renamed from: lambda$run$0$com-ddinform-advers-MainActivity$9, reason: not valid java name */
        /* synthetic */ void m287lambda$run$0$comddinformadversMainActivity$9() {
            if (MainActivity.this.devices == null || MainActivity.this.devices.terminal == null) {
                return;
            }
            SharedPreferences sharedPreferences = MainActivity.this.getSharedPreferences("user", 0);
            boolean z = sharedPreferences.getBoolean(Preferences.KEY_MODEM_DRAGONFLY, false);
            boolean z2 = sharedPreferences.getBoolean(Preferences.KEY_MODEM_ECO_DEVICE, false);
            Terminal terminal = MainActivity.this.devices.terminal;
            if (z) {
                if (terminal.dragonflyServer == null) {
                    return;
                }
            } else if (terminal.ecoServer == null) {
                return;
            }
            Terminal terminal2 = MainActivity.this.devices.terminal;
            if (z) {
                if (terminal2.dragonflyServer.idHeater == null) {
                    return;
                }
            } else if (terminal2.ecoServer.idHeater == null) {
                return;
            }
            if (Control.getPhonesState == 0) {
                if (z) {
                    if (Control.serverPhonesCode == 401) {
                        if (Control.showLoadProfileToastOnce) {
                            Control.showLoadProfileToastOnce = false;
                        }
                    } else if (Control.serverPhonesCode == 409) {
                        if (Control.showLoadProfileToastOnce) {
                            Control.showLoadProfileToastOnce = false;
                        }
                    } else if (Control.showLoadProfileToastOnce) {
                        Toast.makeText(MainActivity.this.getApplicationContext(), R.string.toast_server_loading_phones, 0).show();
                        Control.showLoadProfileToastOnce = false;
                    }
                } else if (Control.showLoadProfileToastOnce) {
                    Toast.makeText(MainActivity.this.getApplicationContext(), R.string.toast_server_loading_phones, 0).show();
                    Control.showLoadProfileToastOnce = false;
                }
                if (MainActivity.this.serverCounterWaitGetPhones <= 25) {
                    MainActivity.this.serverCounterWaitGetPhones++;
                }
                if (MainActivity.this.serverCounterWaitGetPhones == 25 && MainActivity.this.showTryAgainOpenProfile && (!ProfileActivity.isAction || !ProfileFragment.isAction)) {
                    if (z) {
                        MainActivity.this.devices.terminal.dragonflyServer.getPhones(MainActivity.TAG);
                    } else if (z2) {
                        MainActivity.this.devices.terminal.ecoServer.getPhones();
                    }
                    Log.i(MainActivity.TAG, "PROFILE REPEAT REQUEST");
                    if (Control.serverPhonesCode == 409) {
                        Toast.makeText(MainActivity.this.getApplicationContext(), R.string.toast_server_get_data_error, 1).show();
                    }
                    MainActivity.this.showTryAgainOpenProfile = false;
                }
                if (Control.isSuccessGetStatePhones) {
                    if (z) {
                        MainActivity.this.devices.terminal.dragonflyServer.getPhones(MainActivity.TAG);
                    } else if (z2) {
                        MainActivity.this.devices.terminal.ecoServer.getPhones();
                    }
                    Control.isSuccessGetStatePhones = false;
                }
                Log.i(MainActivity.TAG, "PROFILE GET_STATE_WAIT COUNTER: " + MainActivity.this.serverCounterWaitGetPhones + "and SERVER CODE: " + Control.serverPhonesCode);
                return;
            }
            if (Control.getPhonesState == -1) {
                if (z) {
                    if (Control.serverPhonesCode == 401 || Control.serverPhonesCode == 409) {
                        boolean z3 = Control.showLoadProfileToastOnce;
                    } else {
                        boolean z4 = Control.showLoadProfileToastOnce;
                    }
                } else if (Control.showLoadProfileToastOnce) {
                    Toast.makeText(MainActivity.this.getApplicationContext(), R.string.toast_internet_is_not_available, 0).show();
                }
                Control.showLoadProfileToastOnce = false;
                Log.e(MainActivity.TAG, "PROFILE WHAT IS STATE: GET_STATE_ERROR");
                if (MainActivity.this.mTimerWaitGetPhones != null) {
                    MainActivity.this.mTimerWaitGetPhones.cancel();
                    MainActivity.this.mTimerWaitGetPhones.purge();
                    return;
                }
                return;
            }
            if (Control.getPhonesState == 1) {
                if (z) {
                    if (Control.serverPhonesCode == 401 || Control.serverPhonesCode == 409) {
                        boolean z5 = Control.showLoadProfileToastOnce;
                    } else if (Control.serverPhonesCode == 200) {
                        MainActivity.this.openProfile();
                        MainActivity.this.serverCounterWaitGetPhones = 0;
                        MainActivity.this.showTryAgainOpenProfile = false;
                    }
                } else {
                    MainActivity.this.openProfile();
                    MainActivity.this.serverCounterWaitGetPhones = 0;
                    MainActivity.this.showTryAgainOpenProfile = false;
                }
                Control.showLoadProfileToastOnce = false;
                Control.isProfileSuccessOpen = true;
                Control.isSuccessGetStatePhones = true;
                Toast.makeText(MainActivity.this.getApplicationContext(), R.string.toast_200_get, 0).show();
                Log.i(MainActivity.TAG, "PROFILE WHAT IS STATE: GET_STATE_OK");
                if (MainActivity.this.mTimerWaitGetPhones != null) {
                    MainActivity.this.mTimerWaitGetPhones.cancel();
                    MainActivity.this.mTimerWaitGetPhones.purge();
                }
            }
        }
    }

    public void openProfile() {
        ImageButton imageButton;
        Intent intent = new Intent(this, (Class<?>) ProfileActivity.class);
        intent.setFlags(603979776);
        intent.putExtra(Intents.INTENT_SELECTED_DEVICE_ID, this.devices.getIdSelectedDevice());
        startActivity(intent);
        if (!getSharedPreferences("user", 0).getBoolean(Preferences.KEY_MODEM_ECO_DEVICE, false) || (imageButton = this.ecoBtnProfile) == null) {
            return;
        }
        imageButton.setClickable(true);
    }

    public void onClickList(View view) {
        Devices devices = this.devices;
        if (devices != null) {
            devices.isShowListDevices = true;
        }
        View viewFindViewById = findViewById(R.id.relative_main);
        View viewFindViewById2 = findViewById(R.id.linear_devices);
        View viewFindViewById3 = findViewById(R.id.layout_splash_screen);
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility(8);
        }
        if (viewFindViewById2 != null) {
            viewFindViewById2.setVisibility(0);
            TextView textView = this.textDevicesBack;
            if (textView != null && this.leftBackChevron != null) {
                textView.setVisibility(0);
                this.leftBackChevron.setVisibility(0);
            }
            if (viewFindViewById3 != null && !getSharedPreferences("user", 0).getBoolean(Preferences.KEY_MODEM_ECO_DEVICE, false) && viewFindViewById3 != null) {
                viewFindViewById3.setVisibility(8);
            }
        }
        SharedPreferences sharedPreferences = getSharedPreferences("user", 0);
        boolean z = sharedPreferences.getBoolean(Preferences.KEY_HINT_DELETE_DEVICE, true);
        if (sharedPreferences.getBoolean(Preferences.KEY_MODEM_ECO_DEVICE, false) || viewFindViewById2 == null || viewFindViewById2.getVisibility() != 0) {
            return;
        }
        boolean z2 = sharedPreferences.getBoolean(Preferences.KEY_HAS_SAVED_CONNECTION, false);
        boolean z3 = sharedPreferences.getBoolean(Preferences.KEY_SET_HEATER_INSTALLATION_FORM_FINISHED, false);
        if (z2 && z3 && z) {
            viewMainBottomSheetDialog(getSupportFragmentManager(), new HintDeleteListDeviceDialog(), "HintDeleteListDeviceDialog");
        }
    }

    public void onClickListClose(View view) {
        Devices devices;
        SharedPreferences sharedPreferences = getSharedPreferences("user", 0);
        boolean z = sharedPreferences.getBoolean(Preferences.KEY_HAS_SAVED_CONNECTION, false);
        if (!sharedPreferences.getBoolean(Preferences.KEY_IS_LET_SHOW_MAIN_SCREEN, false)) {
            if (!z) {
                startActivity(new Intent(this, (Class<?>) SelectionDeviceActivity.class));
                return;
            }
            Devices devices2 = this.devices;
            if (devices2 == null || devices2.mDrawerList == null || this.devices.mDrawerList.getAdapter() == null) {
                return;
            }
            Log.i(TAG, "CAN BACK MYMYM: " + this.devices.mDrawerList.getAdapter().getItemCount());
            if (this.devices.mDrawerList.getAdapter().getItemCount() >= 2) {
                startActivity(new Intent(this, (Class<?>) SelectionDeviceActivity.class));
                SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                editorEdit.putBoolean(Preferences.KEY_IS_LET_SHOW_MAIN_SCREEN, true);
                editorEdit.apply();
                return;
            }
            return;
        }
        if (!z) {
            startActivity(new Intent(this, (Class<?>) SelectionDeviceActivity.class));
            return;
        }
        Devices devices3 = this.devices;
        if (devices3 != null) {
            devices3.isShowListDevices = false;
            this.devices.isSearchNewDevice = false;
            this.devices.stopScan();
        }
        View viewFindViewById = findViewById(R.id.relative_main);
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility(0);
        }
        View viewFindViewById2 = findViewById(R.id.linear_devices);
        if (viewFindViewById2 != null) {
            viewFindViewById2.setVisibility(8);
            TextView textView = this.textDevicesBack;
            if (textView != null && this.leftBackChevron != null) {
                textView.setVisibility(8);
                this.leftBackChevron.setVisibility(8);
            }
        }
        boolean z2 = sharedPreferences.getBoolean(Preferences.KEY_MODEM_ECO_DEVICE, false);
        if (!z2) {
            TextView textView2 = (TextView) findViewById(R.id.devices_edit);
            if (textView2.getVisibility() == 0) {
                textView2.setVisibility(8);
            }
        }
        if (!z2 && (devices = this.devices) != null && devices.numberedAdapter != null) {
            this.devices.numberedAdapter.stateDeleted = false;
            this.devices.numberedAdapter.setStateDeleted();
        }
        View viewFindViewById3 = findViewById(R.id.layout_splash_screen);
        if (viewFindViewById3 != null && !z2 && viewFindViewById3 != null) {
            viewFindViewById3.setVisibility(8);
        }
        if (Control.isCurrentDeviceDeleted) {
            recreateMainActivity();
            Control.isCurrentDeviceDeleted = false;
        }
    }

    public void onClickMainScreenFromList(View view) {
        Devices devices;
        TextView textView;
        SharedPreferences sharedPreferences = getSharedPreferences("user", 0);
        sharedPreferences.getBoolean(Preferences.KEY_HAS_SAVED_CONNECTION, false);
        if (sharedPreferences.getBoolean(Preferences.KEY_IS_LET_SHOW_MAIN_SCREEN, false)) {
            Devices devices2 = this.devices;
            if (devices2 != null) {
                devices2.isShowListDevices = false;
                this.devices.isSearchNewDevice = false;
                this.devices.stopScan();
            }
            View viewFindViewById = findViewById(R.id.linear_devices);
            if (viewFindViewById != null) {
                viewFindViewById.setVisibility(8);
                TextView textView2 = this.textDevicesBack;
                if (textView2 != null && this.leftBackChevron != null) {
                    textView2.setVisibility(8);
                    this.leftBackChevron.setVisibility(8);
                }
            }
            View viewFindViewById2 = findViewById(R.id.relative_main);
            if (viewFindViewById2 != null) {
                viewFindViewById2.setVisibility(0);
            }
            ImageButton imageButton = (ImageButton) findViewById(R.id.btn_home);
            ImageButton imageButton2 = (ImageButton) findViewById(R.id.btn_devices_tab);
            TextView textView3 = (TextView) findViewById(R.id.tab_home_text);
            TextView textView4 = (TextView) findViewById(R.id.tab_devices_text);
            View viewFindViewById3 = findViewById(R.id.active_tab_indicator);
            View viewFindViewById4 = findViewById(R.id.active_tab_devices_indicator);
            if (imageButton != null) {
                imageButton.setImageDrawable(null);
                imageButton.setBackground(ContextCompat.getDrawable(this, R.drawable.selected_tab_home_button));
                imageButton.setScaleX(0.42f);
                imageButton.setScaleY(0.55f);
                imageButton.setTranslationY(-5.0f);
            }
            if (imageButton2 != null) {
                imageButton2.setImageDrawable(null);
                imageButton2.setBackground(ContextCompat.getDrawable(this, R.drawable.new_button_list));
                imageButton2.setScaleX(0.32f);
                imageButton2.setScaleY(0.35f);
                imageButton2.setTranslationY(3.0f);
            }
            if (textView3 != null) {
                textView3.setTextColor(ContextCompat.getColor(this, R.color.new_blue_color));
            }
            if (textView4 != null) {
                textView4.setTextColor(ContextCompat.getColor(this, R.color.new_text_color));
            }
            if (viewFindViewById3 != null) {
                viewFindViewById3.setVisibility(0);
            }
            if (viewFindViewById4 != null) {
                viewFindViewById4.setVisibility(8);
            }
            View viewFindViewById5 = findViewById(R.id.layout_down);
            if (viewFindViewById5 != null) {
                viewFindViewById5.setVisibility(0);
                viewFindViewById5.bringToFront();
            }
            boolean z = sharedPreferences.getBoolean(Preferences.KEY_MODEM_ECO_DEVICE, false);
            if (!z && (textView = (TextView) findViewById(R.id.devices_edit)) != null && textView.getVisibility() == 0) {
                textView.setVisibility(8);
            }
            if (!z && (devices = this.devices) != null && devices.numberedAdapter != null) {
                this.devices.numberedAdapter.stateDeleted = false;
                this.devices.numberedAdapter.setStateDeleted();
            }
            View viewFindViewById6 = findViewById(R.id.layout_splash_screen);
            if (viewFindViewById6 != null) {
                viewFindViewById6.setVisibility(8);
            }
            if (Control.isCurrentDeviceDeleted) {
                recreateMainActivity();
                Control.isCurrentDeviceDeleted = false;
            }
        }
    }

    public void onClickListFromMainScreen(View view) {
        Devices devices = this.devices;
        if (devices != null) {
            devices.isShowListDevices = true;
        }
        View viewFindViewById = findViewById(R.id.relative_main);
        View viewFindViewById2 = findViewById(R.id.linear_devices);
        View viewFindViewById3 = findViewById(R.id.layout_splash_screen);
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility(8);
        }
        if (viewFindViewById2 != null) {
            viewFindViewById2.setVisibility(0);
            TextView textView = this.textDevicesBack;
            if (textView != null && this.leftBackChevron != null) {
                textView.setVisibility(0);
                this.leftBackChevron.setVisibility(0);
            }
            ImageButton imageButton = (ImageButton) findViewById(R.id.btn_home);
            ImageButton imageButton2 = (ImageButton) findViewById(R.id.btn_devices_tab);
            TextView textView2 = (TextView) findViewById(R.id.tab_home_text);
            TextView textView3 = (TextView) findViewById(R.id.tab_devices_text);
            View viewFindViewById4 = findViewById(R.id.active_tab_indicator);
            View viewFindViewById5 = findViewById(R.id.active_tab_devices_indicator);
            if (imageButton != null) {
                imageButton.setImageDrawable(null);
                imageButton.setBackground(ContextCompat.getDrawable(this, R.drawable.home_tab_bar_inactive));
                imageButton.setScaleX(0.4f);
                imageButton.setScaleY(0.5f);
                imageButton.setTranslationY(5.0f);
            }
            if (imageButton2 != null) {
                imageButton2.setImageDrawable(null);
                imageButton2.setBackground(ContextCompat.getDrawable(this, R.drawable.selected_tab_devices_button));
                imageButton2.setScaleX(0.3f);
                imageButton2.setScaleY(0.4f);
                imageButton2.setTranslationY(-10.0f);
            }
            if (textView2 != null) {
                textView2.setTextColor(ContextCompat.getColor(this, R.color.new_text_color));
            }
            if (textView3 != null) {
                textView3.setTextColor(ContextCompat.getColor(this, R.color.new_blue_color));
            }
            if (viewFindViewById4 != null) {
                viewFindViewById4.setVisibility(8);
            }
            if (viewFindViewById5 != null) {
                viewFindViewById5.setVisibility(0);
            }
            View viewFindViewById6 = findViewById(R.id.layout_down);
            if (viewFindViewById6 != null) {
                viewFindViewById6.setVisibility(0);
                viewFindViewById6.bringToFront();
            }
            if (viewFindViewById3 != null && !getSharedPreferences("user", 0).getBoolean(Preferences.KEY_MODEM_ECO_DEVICE, false)) {
                viewFindViewById3.setVisibility(8);
            }
        }
        SharedPreferences sharedPreferences = getSharedPreferences("user", 0);
        boolean z = sharedPreferences.getBoolean(Preferences.KEY_HINT_DELETE_DEVICE, true);
        if (sharedPreferences.getBoolean(Preferences.KEY_MODEM_ECO_DEVICE, false) || viewFindViewById2 == null || viewFindViewById2.getVisibility() != 0) {
            return;
        }
        boolean z2 = sharedPreferences.getBoolean(Preferences.KEY_HAS_SAVED_CONNECTION, false);
        boolean z3 = sharedPreferences.getBoolean(Preferences.KEY_SET_HEATER_INSTALLATION_FORM_FINISHED, false);
        if (z2 && z3 && z) {
            viewMainBottomSheetDialog(getSupportFragmentManager(), new HintDeleteListDeviceDialog(), "HintDeleteListDeviceDialog");
        }
    }

    private void onClickTimer(View view, final View view2) {
        view.setOnTouchListener(new View.OnTouchListener() { // from class: com.ddinform.advers.MainActivity$$ExternalSyntheticLambda6
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view3, MotionEvent motionEvent) {
                return this.f$0.m249lambda$onClickTimer$21$comddinformadversMainActivity(view2, view3, motionEvent);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$onClickTimer$21$com-ddinform-advers-MainActivity, reason: not valid java name */
    /* synthetic */ boolean m249lambda$onClickTimer$21$comddinformadversMainActivity(View view, View view2, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            pressDownButton(view);
            return false;
        }
        if (action != 1) {
            return false;
        }
        pressUpButton(view);
        viewTimers();
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x008c  */
    void viewTimers() {
        boolean z;
        SharedPreferences sharedPreferences = getSharedPreferences("user", 0);
        Devices devices = this.devices;
        if (devices != null && devices.terminal != null && this.devices.terminal.control != null) {
            if (this.devices.listDrawerPosition < 0 || this.devices.listDrawerPosition >= this.devices.listDrawer.size()) {
                z = false;
            } else {
                boolean z2 = this.devices.listDrawer.get(this.devices.listDrawerPosition).isOnlineWeb;
                z = this.devices.listDrawer.get(this.devices.listDrawerPosition).isOnlineBle;
            }
            isDeviceOk();
            if (isDeviceOk()) {
                boolean z3 = sharedPreferences.getBoolean(Preferences.KEY_MODEM_DRAGONFLY, false);
                boolean z4 = sharedPreferences.getBoolean(Preferences.KEY_MODEM_ECO_DEVICE, false);
                if (!z) {
                    Terminal terminal = this.devices.terminal;
                    if (!z3 ? terminal.ecoServer != null : terminal.dragonflyServer != null) {
                        openTimers();
                    } else if (z3) {
                        this.devices.terminal.dragonflyServer.dataGetTimers();
                    } else if (z4) {
                        this.devices.terminal.ecoServer.dataGetTimers();
                    }
                } else {
                    openTimers();
                }
            } else {
                openTimers();
            }
        }
        boolean z5 = sharedPreferences.getBoolean(Preferences.KEY_MODEM_DRAGONFLY, false);
        boolean z6 = sharedPreferences.getBoolean(Preferences.KEY_MODEM_ECO_DEVICE, false);
        if (z5) {
            if (Control.isModemConnected) {
                Toast.makeText(getApplicationContext(), R.string.toast_server_loading_timers, 0).show();
                checkDragonFlyTimers();
                return;
            }
            return;
        }
        if (z6 && Control.isModemConnected) {
            ImageButton imageButton = this.ecoBtnTimer;
            if (imageButton != null) {
                imageButton.setClickable(false);
            }
            Log.i(TAG, "setHandlerWaitGetTimers...");
            setHandlerWaitGetTimers();
        }
    }

    private void checkDragonFlyTimers() {
        if (Control.isDragonFlyTimersCheckInProgress) {
            Log.w(TAG, "checkDragonFlyTimers already in progress, skipping");
            return;
        }
        Control.isDragonFlyTimersCheckInProgress = true;
        Control.isFirstDragonFlyTimers = false;
        this.btnTimerLinearLayout.setClickable(false);
        this.btnTimer.setClickable(false);
        this.btnTimerText.setClickable(false);
        if (this.devices.terminal.dragonflyServer != null) {
            this.devices.terminal.dragonflyServer.dataGetTimers();
        }
        executeWhenGetFirstEmptyTimers(new Runnable() { // from class: com.ddinform.advers.MainActivity$$ExternalSyntheticLambda20
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m242lambda$checkDragonFlyTimers$22$comddinformadversMainActivity();
            }
        });
        executeWhenSetFirstTimers(new Runnable() { // from class: com.ddinform.advers.MainActivity$$ExternalSyntheticLambda21
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m243lambda$checkDragonFlyTimers$23$comddinformadversMainActivity();
            }
        });
        executeWhenGetTimersId(new Runnable() { // from class: com.ddinform.advers.MainActivity$$ExternalSyntheticLambda23
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.openTimers();
            }
        });
    }

    /* JADX INFO: renamed from: lambda$checkDragonFlyTimers$22$com-ddinform-advers-MainActivity, reason: not valid java name */
    /* synthetic */ void m242lambda$checkDragonFlyTimers$22$comddinformadversMainActivity() {
        if (this.devices.terminal.dragonflyServer != null) {
            this.devices.terminal.dragonflyServer.setFirstTimers();
        }
    }

    /* JADX INFO: renamed from: lambda$checkDragonFlyTimers$23$com-ddinform-advers-MainActivity, reason: not valid java name */
    /* synthetic */ void m243lambda$checkDragonFlyTimers$23$comddinformadversMainActivity() {
        if (this.devices.terminal.dragonflyServer != null) {
            this.devices.terminal.dragonflyServer.dataGetTimers();
        }
    }

    private void executeWhenGetFirstEmptyTimers(final Runnable runnable) {
        Handler handler = new Handler();
        final long jCurrentTimeMillis = System.currentTimeMillis();
        handler.postDelayed(new Runnable() { // from class: com.ddinform.advers.MainActivity.10
            @Override // java.lang.Runnable
            public void run() {
                if (Control.isDragonFlyTimersEmpty) {
                    Control.isDragonFlyTimersEmpty = false;
                    new Handler().postDelayed(runnable, 250L);
                } else if (System.currentTimeMillis() - jCurrentTimeMillis < DragonflyTimersSender.SEND_DELAY_MS) {
                    new Handler().postDelayed(this, 100L);
                } else {
                    Log.w(MainActivity.TAG, "executeWhenGetFirstEmptyTimers timeout");
                }
            }
        }, 250L);
    }

    private void executeWhenSetFirstTimers(final Runnable runnable) {
        new Handler().postDelayed(new Runnable() { // from class: com.ddinform.advers.MainActivity.11
            @Override // java.lang.Runnable
            public void run() {
                Handler handler = new Handler();
                if (Control.isFirstDragonFlyTimers) {
                    handler.postDelayed(runnable, 250L);
                } else {
                    handler.postDelayed(this, 100L);
                }
            }
        }, 500L);
    }

    private void executeWhenGetTimersId(final Runnable runnable) {
        new Handler().postDelayed(new Runnable() { // from class: com.ddinform.advers.MainActivity.12
            @Override // java.lang.Runnable
            public void run() {
                Handler handler = new Handler();
                if (Control.dragonFlyTimer1Id != 0 && Control.dragonFlyTimer2Id != 0 && Control.dragonFlyTimer3Id != 0) {
                    handler.postDelayed(runnable, 250L);
                } else {
                    handler.postDelayed(this, 100L);
                }
            }
        }, 1000L);
    }

    public void openTimers() {
        ImageButton imageButton;
        if (isFinishing() || isDestroyed()) {
            return;
        }
        SharedPreferences sharedPreferences = getSharedPreferences("user", 0);
        boolean z = sharedPreferences.getBoolean(Preferences.KEY_MODEM_DRAGONFLY, false);
        boolean z2 = sharedPreferences.getBoolean(Preferences.KEY_MODEM_ECO_DEVICE, false);
        boolean z3 = sharedPreferences.getBoolean(Preferences.KEY_BLE_DEVICE, false);
        Intent intent = new Intent(this, (Class<?>) TimersActivity.class);
        Intent intentPreferencesToIntent = TimersActivity.preferencesToIntent(getSharedPreferences(getSharedPreferences(Terminal.APP_PREFERENCES, 0).getString(Preferences.KEY_SELECTED_DEVICE, Control.globalSelectedIdDevice), 0));
        if (intentPreferencesToIntent == null) {
            intentPreferencesToIntent = TimersActivity.createIntent();
        }
        if (intentPreferencesToIntent != null) {
            intent.putExtras(intentPreferencesToIntent);
            intent.putExtra("STATE_CONTRAST_THEME", getSharedPreferences("user", 0).getBoolean("STATE_CONTRAST_THEME", false));
        }
        intent.setFlags(603979776);
        if (!z3 || Control.isReadingDataFromBleProtocol || Control.isReadingDataFromPu28Protocol) {
            safeLaunch(this.resultTimers, intent);
        }
        if (z) {
            Control.isDragonFlyTimersCheckInProgress = false;
            this.btnTimerLinearLayout.setClickable(true);
            this.btnTimer.setClickable(true);
            this.btnTimerText.setClickable(true);
        }
        if (!z2 || (imageButton = this.ecoBtnTimer) == null) {
            return;
        }
        imageButton.setClickable(true);
    }

    private void setHandlerWaitGetTimers() {
        Timer timer = this.mTimerWaitGetTimers;
        if (timer != null) {
            timer.cancel();
            this.mTimerWaitGetTimers.purge();
        }
        Timer timer2 = new Timer();
        this.mTimerWaitGetTimers = timer2;
        timer2.schedule(new AnonymousClass13(), 0L, 200L);
    }

    /* JADX INFO: renamed from: com.ddinform.advers.MainActivity$13, reason: invalid class name */
    class AnonymousClass13 extends TimerTask {
        AnonymousClass13() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            MainActivity.this.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.MainActivity$13$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m276lambda$run$0$comddinformadversMainActivity$13();
                }
            });
        }

        /* JADX INFO: renamed from: lambda$run$0$com-ddinform-advers-MainActivity$13, reason: not valid java name */
        /* synthetic */ void m276lambda$run$0$comddinformadversMainActivity$13() {
            if (MainActivity.this.devices == null || MainActivity.this.devices.terminal == null) {
                return;
            }
            SharedPreferences sharedPreferences = MainActivity.this.getSharedPreferences("user", 0);
            boolean z = sharedPreferences.getBoolean(Preferences.KEY_MODEM_DRAGONFLY, false);
            boolean z2 = sharedPreferences.getBoolean(Preferences.KEY_MODEM_ECO_DEVICE, false);
            Terminal terminal = MainActivity.this.devices.terminal;
            if (z) {
                if (terminal.dragonflyServer == null) {
                    return;
                }
            } else if (terminal.ecoServer == null) {
                return;
            }
            Terminal terminal2 = MainActivity.this.devices.terminal;
            if (z) {
                if (terminal2.dragonflyServer.idHeater == null) {
                    return;
                }
            } else if (terminal2.ecoServer.idHeater == null) {
                return;
            }
            if (Control.getTimersState == 0) {
                if (z) {
                    if (Control.serverTimersCode == 401) {
                        if (Control.showLoadTimersToastOnce) {
                            Control.showLoadTimersToastOnce = false;
                        }
                    } else if (Control.serverTimersCode == 409) {
                        if (Control.showLoadTimersToastOnce) {
                            Control.showLoadTimersToastOnce = false;
                        }
                    } else if (Control.showLoadTimersToastOnce) {
                        Toast.makeText(MainActivity.this.getApplicationContext(), R.string.toast_server_loading_timers, 0).show();
                        Control.showLoadTimersToastOnce = false;
                    }
                } else if (Control.showLoadTimersToastOnce) {
                    Toast.makeText(MainActivity.this.getApplicationContext(), R.string.toast_server_loading_timers, 0).show();
                    Control.showLoadTimersToastOnce = false;
                }
                if (MainActivity.this.serverCounterWaitGetTimers <= 25) {
                    MainActivity.this.serverCounterWaitGetTimers++;
                }
                if (MainActivity.this.serverCounterWaitGetTimers == 25 && MainActivity.this.showTryAgainOpenTimers && (!TimersActivity.isAction || !TimersTabletFragment.isAction)) {
                    if (z) {
                        MainActivity.this.devices.terminal.dragonflyServer.getTimers(MainActivity.TAG);
                    } else if (z2) {
                        MainActivity.this.devices.terminal.ecoServer.getTimers();
                    }
                    Log.i(MainActivity.TAG, "TIMERS REPEAT REQUEST");
                    if (Control.serverTimersCode == 409) {
                        Toast.makeText(MainActivity.this.getApplicationContext(), R.string.toast_server_get_data_error, 1).show();
                    }
                    MainActivity.this.showTryAgainOpenTimers = false;
                }
                if (Control.isSuccessGetStateTimers) {
                    if (z) {
                        MainActivity.this.devices.terminal.dragonflyServer.getTimers(MainActivity.TAG);
                    } else if (z2) {
                        MainActivity.this.devices.terminal.ecoServer.getTimers();
                    }
                    Control.isSuccessGetStateTimers = false;
                }
                Log.i(MainActivity.TAG, "TIMERS GET_STATE_WAIT COUNTER: " + MainActivity.this.serverCounterWaitGetTimers + " and SERVER CODE: " + Control.serverTimersCode);
                return;
            }
            if (Control.getTimersState == -1) {
                if (z) {
                    if (Control.serverTimersCode == 401 || Control.serverTimersCode == 409) {
                        boolean z3 = Control.showLoadTimersToastOnce;
                    } else {
                        boolean z4 = Control.showLoadTimersToastOnce;
                    }
                } else if (Control.showLoadTimersToastOnce) {
                    Toast.makeText(MainActivity.this.getApplicationContext(), R.string.toast_internet_is_not_available, 0).show();
                }
                Control.showLoadTimersToastOnce = false;
                Log.e(MainActivity.TAG, "TIMERS WHAT IS STATE: GET_STATE_ERROR");
                if (MainActivity.this.mTimerWaitGetTimers != null) {
                    MainActivity.this.mTimerWaitGetTimers.cancel();
                    MainActivity.this.mTimerWaitGetTimers.purge();
                    return;
                }
                return;
            }
            if (Control.getTimersState == 1) {
                if (z) {
                    if (Control.serverTimersCode == 401 || Control.serverTimersCode == 409) {
                        boolean z5 = Control.showLoadTimersToastOnce;
                    } else if (Control.serverTimersCode == 200) {
                        MainActivity.this.openTimers();
                        MainActivity.this.showTryAgainOpenTimers = false;
                        MainActivity.this.serverCounterWaitGetTimers = 0;
                    }
                } else {
                    MainActivity.this.openTimers();
                    MainActivity.this.showTryAgainOpenTimers = false;
                    MainActivity.this.serverCounterWaitGetTimers = 0;
                }
                Control.showLoadTimersToastOnce = false;
                Control.isTimersSuccessOpen = true;
                Control.isSuccessGetStateTimers = true;
                Toast.makeText(MainActivity.this.getApplicationContext(), R.string.toast_200_get, 0).show();
                Log.i(MainActivity.TAG, "TIMERS WHAT IS STATE: GET_STATE_OK");
                if (MainActivity.this.mTimerWaitGetTimers != null) {
                    MainActivity.this.mTimerWaitGetTimers.cancel();
                    MainActivity.this.mTimerWaitGetTimers.purge();
                }
            }
        }
    }

    private void setResultTimers() {
        this.resultTimers = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback() { // from class: com.ddinform.advers.MainActivity$$ExternalSyntheticLambda3
            @Override // androidx.activity.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                this.f$0.m268lambda$setResultTimers$24$comddinformadversMainActivity((ActivityResult) obj);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$setResultTimers$24$com-ddinform-advers-MainActivity, reason: not valid java name */
    /* synthetic */ void m268lambda$setResultTimers$24$comddinformadversMainActivity(ActivityResult activityResult) {
        if (activityResult.getResultCode() == -1) {
            if (activityResult.getData() == null || activityResult.getData().getExtras() == null) {
                Log.e(TAG, "setResultTimers: result.getData() or extras is null");
                return;
            }
            SharedPreferences sharedPreferences = getSharedPreferences(getSharedPreferences(Terminal.APP_PREFERENCES, 0).getString(Preferences.KEY_SELECTED_DEVICE, Control.globalSelectedIdDevice), 0);
            if (!TimersActivity.intentToPreferences(sharedPreferences, activityResult.getData().getExtras())) {
                Log.e(TAG, "intentToPreferences no result");
            } else {
                Devices devices = this.devices;
                if (devices != null && devices.terminal != null && this.devices.terminal.deviceProtocol != 2) {
                    byte[] bArrPreferencesToOldProtocolTimers = TimersActivity.preferencesToOldProtocolTimers(sharedPreferences);
                    if (bArrPreferencesToOldProtocolTimers != null) {
                        Log.i(TAG, "TimersActivity result old bluetooth protocol");
                        Terminal.sendArray(bArrPreferencesToOldProtocolTimers, TAG);
                        String str = "SendTimers old protocol: ";
                        for (byte b : bArrPreferencesToOldProtocolTimers) {
                            str = str + Integer.toString(b) + ",";
                        }
                        Log.i(TAG, str);
                    } else {
                        Log.e(TAG, "TimersActivity result is null for old bluetooth protocol");
                    }
                }
                Intent data = activityResult.getData();
                if (data != null) {
                    Control.isCheckTimersSet = true;
                    Intent intent = new Intent(Intents.MAIN_BROADCAST_ACTION);
                    intent.putExtras(data);
                    intent.putExtra("is_check_timers_set", Control.isCheckTimersSet);
                    sendBroadcast(intent);
                }
                Log.i(TAG, "TIMERS SENT RESULT");
            }
            Bundle extras = activityResult.getData().getExtras();
            if (extras == null || !extras.getBoolean(Intents.INTENT_VIEW_SETUP, false)) {
                return;
            }
            viewSetup();
            return;
        }
        Log.e(TAG, "TimersActivity no result");
    }

    private void setResultTimersFragment() {
        Bundle bundle = new Bundle();
        SharedPreferences sharedPreferences = getSharedPreferences(getSharedPreferences(Terminal.APP_PREFERENCES, 0).getString(Preferences.KEY_SELECTED_DEVICE, Control.globalSelectedIdDevice), 0);
        if (!TimersTabletFragment.bundleToPreferences(sharedPreferences, bundle)) {
            Log.e(TAG, "TIMERS_TABLET bundleToPreferences no result");
        } else {
            Devices devices = this.devices;
            if (devices != null && devices.terminal != null && this.devices.terminal.deviceProtocol != 2) {
                byte[] bArrPreferencesToOldProtocolTimers = TimersTabletFragment.preferencesToOldProtocolTimers(sharedPreferences);
                Log.e(TAG, "TIMERS TABLET data" + Arrays.toString(bArrPreferencesToOldProtocolTimers));
                if (bArrPreferencesToOldProtocolTimers != null) {
                    Log.i(TAG, "TimersTabletFragment result old bluetooth protocol");
                    Terminal.sendArray(bArrPreferencesToOldProtocolTimers, TAG);
                    String str = "SendTimers old protocol: ";
                    for (byte b : bArrPreferencesToOldProtocolTimers) {
                        str = str + Integer.toString(b) + ",";
                    }
                    Log.i(TAG, str);
                } else {
                    Log.e(TAG, "TimersTabletFragment result is null for old bluetooth protocol");
                }
            }
            Intent intent = new Intent(Intents.MAIN_BROADCAST_ACTION);
            intent.putExtras(bundle);
            sendBroadcast(intent);
        }
        if (bundle.getBoolean(Intents.INTENT_VIEW_TIMERS, false)) {
            viewTimers();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendTimers(Bundle bundle) {
        byte[] bArrPreferencesToOldProtocolTimers;
        byte[] bArrPreferencesToOldProtocolTimers2;
        SharedPreferences sharedPreferences = getSharedPreferences(getSharedPreferences(Terminal.APP_PREFERENCES, 0).getString(Preferences.KEY_SELECTED_DEVICE, Control.globalSelectedIdDevice), 0);
        if (!TimersActivity.intentToPreferences(sharedPreferences, bundle)) {
            Log.e(TAG, "sendTimers: intentToPreferences failed");
        }
        int i = bundle.getInt(Intents.INTENT_TIMERS_UNLIMITED, -1);
        if (i != -1) {
            this.devices.terminal.timers_unlimited = i;
            this.devices.terminal.addTimers(26, i);
        }
        int i2 = bundle.getInt(Intents.INTENT_TIMER_1_DAY, -1);
        if (i2 != -1) {
            this.devices.terminal.timer1_day = i2;
            this.devices.terminal.addTimers(27, i2);
        }
        int i3 = bundle.getInt(Intents.INTENT_TIMER_2_DAY, -1);
        if (i3 != -1) {
            this.devices.terminal.timer2_day = i3;
            this.devices.terminal.addTimers(28, i3);
        }
        int i4 = bundle.getInt(Intents.INTENT_TIMER_3_DAY, -1);
        if (i4 != -1) {
            this.devices.terminal.timer3_day = i4;
            this.devices.terminal.addTimers(29, i4);
        }
        int i5 = bundle.getInt(Intents.INTENT_TIMER_1_HOUR, -1);
        if (i5 != -1) {
            this.devices.terminal.timer1_hour = i5;
            this.devices.terminal.addTimers(30, i5);
        }
        int i6 = bundle.getInt(Intents.INTENT_TIMER_2_HOUR, -1);
        if (i6 != -1) {
            this.devices.terminal.timer2_hour = i6;
            this.devices.terminal.addTimers(31, i6);
        }
        int i7 = bundle.getInt(Intents.INTENT_TIMER_3_HOUR, -1);
        if (i7 != -1) {
            this.devices.terminal.timer3_hour = i7;
            this.devices.terminal.addTimers(32, i7);
        }
        int i8 = bundle.getInt(Intents.INTENT_TIMER_1_MINUTE, -1);
        if (i8 != -1) {
            this.devices.terminal.timer1_minute = i8;
            this.devices.terminal.addTimers(33, i8);
        }
        int i9 = bundle.getInt(Intents.INTENT_TIMER_2_MINUTE, -1);
        if (i9 != -1) {
            this.devices.terminal.timer2_minute = i9;
            this.devices.terminal.addTimers(34, i9);
        }
        int i10 = bundle.getInt(Intents.INTENT_TIMER_3_MINUTE, -1);
        if (i10 != -1) {
            this.devices.terminal.timer3_minute = i10;
            this.devices.terminal.addTimers(35, i10);
        }
        int i11 = bundle.getInt(Intents.INTENT_TIMER_1_ON, -1);
        if (i11 != -1) {
            this.devices.terminal.timer1_on = i11;
            this.devices.terminal.addTimers(36, i11);
        }
        int i12 = bundle.getInt(Intents.INTENT_TIMER_2_ON, -1);
        if (i12 != -1) {
            this.devices.terminal.timer2_on = i12;
            this.devices.terminal.addTimers(37, i12);
        }
        int i13 = bundle.getInt(Intents.INTENT_TIMER_3_ON, -1);
        if (i13 != -1) {
            this.devices.terminal.timer3_on = i13;
            this.devices.terminal.addTimers(38, i13);
        }
        boolean z = getSharedPreferences("user", 0).getBoolean(Preferences.KEY_BLE_DEVICE, false);
        boolean z2 = bundle.getBoolean(Intents.INTENT_SEND_TIMERS_TO_BLE, false);
        if (z && z2) {
            if (Control.isPu28Protocol1) {
                if (Control.isTimersChanged && this.devices.terminal.deviceProtocol != 2 && (bArrPreferencesToOldProtocolTimers2 = TimersActivity.preferencesToOldProtocolTimers(sharedPreferences)) != null) {
                    Terminal.sendArray(bArrPreferencesToOldProtocolTimers2, TAG);
                    Log.i(TAG, "sendTimers: PU28 old protocol sent");
                }
            } else if (Control.isTimersChanged) {
                this.devices.terminal.setCommandWriteSetup();
                Log.i(TAG, "sendTimers: BLE setCommandWriteSetup");
            }
        }
        if (z && !Control.isPu28Protocol1 && this.devices.terminal.deviceProtocol != 2 && (bArrPreferencesToOldProtocolTimers = TimersActivity.preferencesToOldProtocolTimers(sharedPreferences)) != null) {
            Terminal.sendArray(bArrPreferencesToOldProtocolTimers, TAG);
            Log.i(TAG, "sendTimers: old protocol sent");
        }
        if (bundle.getBoolean("view_setup", false)) {
            viewSetup();
        }
    }

    private void onClickSetup(View view, final View view2) {
        view.setOnTouchListener(new View.OnTouchListener() { // from class: com.ddinform.advers.MainActivity$$ExternalSyntheticLambda31
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view3, MotionEvent motionEvent) {
                return this.f$0.m248lambda$onClickSetup$25$comddinformadversMainActivity(view2, view3, motionEvent);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$onClickSetup$25$com-ddinform-advers-MainActivity, reason: not valid java name */
    /* synthetic */ boolean m248lambda$onClickSetup$25$comddinformadversMainActivity(View view, View view2, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            pressDownButton(view);
            return false;
        }
        if (action != 1) {
            return false;
        }
        pressUpButton(view);
        viewSetup();
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x008c  */
    void viewSetup() {
        boolean z;
        Devices devices = this.devices;
        if (devices != null && devices.terminal != null && this.devices.terminal.control != null) {
            if (this.devices.listDrawerPosition < 0 || this.devices.listDrawerPosition >= this.devices.listDrawer.size()) {
                z = false;
            } else {
                boolean z2 = this.devices.listDrawer.get(this.devices.listDrawerPosition).isOnlineWeb;
                z = this.devices.listDrawer.get(this.devices.listDrawerPosition).isOnlineBle;
            }
            isDeviceOk();
            if (isDeviceOk()) {
                SharedPreferences sharedPreferences = getSharedPreferences("user", 0);
                boolean z3 = sharedPreferences.getBoolean(Preferences.KEY_MODEM_DRAGONFLY, false);
                boolean z4 = sharedPreferences.getBoolean(Preferences.KEY_MODEM_ECO_DEVICE, false);
                if (!z) {
                    Terminal terminal = this.devices.terminal;
                    if (!z3 ? terminal.ecoServer != null : terminal.dragonflyServer != null) {
                        openSetup();
                    } else if (z3) {
                        this.devices.terminal.dragonflyServer.dataGetSettings();
                    } else if (z4) {
                        this.devices.terminal.ecoServer.dataGetSettings();
                    }
                } else {
                    openSetup();
                }
            } else {
                openSetup();
            }
        }
        SharedPreferences sharedPreferences2 = getSharedPreferences("user", 0);
        boolean z5 = sharedPreferences2.getBoolean(Preferences.KEY_MODEM_DRAGONFLY, false);
        boolean z6 = sharedPreferences2.getBoolean(Preferences.KEY_MODEM_ECO_DEVICE, false);
        if (Control.isSliderChanged) {
            return;
        }
        if (z5) {
            if (Control.isModemConnected) {
                setHandlerWaitGetSettings();
            }
        } else if (z6 && Control.isModemConnected) {
            ImageButton imageButton = this.ecoBtnSetup;
            if (imageButton != null) {
                imageButton.setClickable(false);
            }
            Log.i(TAG, "setHandlerWaitGetSettings...");
            setHandlerWaitGetSettings();
        }
    }

    private void setHandlerWaitGetSettings() {
        Timer timer = this.mTimerWaitGetSettings;
        if (timer != null) {
            timer.cancel();
            this.mTimerWaitGetSettings.purge();
        }
        Timer timer2 = new Timer();
        this.mTimerWaitGetSettings = timer2;
        timer2.schedule(new AnonymousClass14(), 0L, 200L);
    }

    /* JADX INFO: renamed from: com.ddinform.advers.MainActivity$14, reason: invalid class name */
    class AnonymousClass14 extends TimerTask {
        AnonymousClass14() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            MainActivity.this.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.MainActivity$14$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m277lambda$run$0$comddinformadversMainActivity$14();
                }
            });
        }

        /* JADX INFO: renamed from: lambda$run$0$com-ddinform-advers-MainActivity$14, reason: not valid java name */
        /* synthetic */ void m277lambda$run$0$comddinformadversMainActivity$14() {
            if (MainActivity.this.devices == null || MainActivity.this.devices.terminal == null) {
                return;
            }
            SharedPreferences sharedPreferences = MainActivity.this.getSharedPreferences("user", 0);
            boolean z = sharedPreferences.getBoolean(Preferences.KEY_MODEM_DRAGONFLY, false);
            Terminal terminal = MainActivity.this.devices.terminal;
            if (z) {
                if (terminal.dragonflyServer == null) {
                    return;
                }
            } else if (terminal.ecoServer == null) {
                return;
            }
            Terminal terminal2 = MainActivity.this.devices.terminal;
            if (z) {
                if (terminal2.dragonflyServer.idHeater == null) {
                    return;
                }
            } else if (terminal2.ecoServer.idHeater == null) {
                return;
            }
            Log.i(MainActivity.TAG, "Control.getSettingsState: " + Control.getSettingsState);
            if (Control.getSettingsState == 0) {
                boolean z2 = sharedPreferences.getBoolean(Preferences.KEY_MODEM_ECO_DEVICE, false);
                if (z) {
                    if (Control.serverSettingsCode == 401) {
                        if (Control.showLoadSettingsToastOnce) {
                            Control.showLoadSettingsToastOnce = false;
                        }
                    } else if (Control.serverSettingsCode == 409) {
                        if (Control.showLoadSettingsToastOnce) {
                            Control.showLoadSettingsToastOnce = false;
                        }
                    } else if (Control.showLoadSettingsToastOnce) {
                        Toast.makeText(MainActivity.this.getApplicationContext(), R.string.toast_server_loading_settings, 0).show();
                        Control.showLoadSettingsToastOnce = false;
                    }
                } else if (Control.showLoadSettingsToastOnce) {
                    Toast.makeText(MainActivity.this.getApplicationContext(), R.string.toast_server_loading_settings, 0).show();
                    Control.showLoadSettingsToastOnce = false;
                }
                Log.i(MainActivity.TAG, "SETUP GET_STATE_WAIT COUNTER: " + MainActivity.this.serverCounterWaitGetSettings + " and SERVER CODE: " + Control.serverSettingsCode);
                if (MainActivity.this.serverCounterWaitGetSettings <= 25) {
                    MainActivity.this.serverCounterWaitGetSettings++;
                }
                if (MainActivity.this.serverCounterWaitGetSettings == 25 && MainActivity.this.showTryAgainOpenSettings && (!SetupBinarActivity.isAction || !SetupBinar10Activity.isAction || !SetupSpherosActivity.isAction || !SetupAirActivity.isAction || !Setup14TCMiniActivity.isAction || !SetupBinarFragment.isAction || !SetupBinar10Fragment.isAction || !SetupSpherosFragment.isAction || !SetupAirFragment.isAction || !Setup14TCMiniFragment.isAction)) {
                    if (z) {
                        MainActivity.this.devices.terminal.dragonflyServer.getSettings(MainActivity.TAG);
                    } else if (z2) {
                        MainActivity.this.devices.terminal.ecoServer.getSettings();
                    }
                    Log.i(MainActivity.TAG, "SETUP REPEAT REQUEST");
                    if (Control.serverSettingsCode == 409) {
                        Toast.makeText(MainActivity.this.getApplicationContext(), R.string.toast_server_get_data_error, 1).show();
                    }
                    MainActivity.this.showTryAgainOpenSettings = false;
                }
                if (Control.isSuccessGetStateSettings) {
                    if (z) {
                        MainActivity.this.devices.terminal.dragonflyServer.getSettings(MainActivity.TAG);
                    } else if (z2) {
                        MainActivity.this.devices.terminal.ecoServer.getSettings();
                    }
                    Control.isSuccessGetStateSettings = false;
                }
                Log.i(MainActivity.TAG, "SETUP GET_STATE_WAIT COUNTER: " + MainActivity.this.serverCounterWaitGetSettings + " and SERVER CODE: " + Control.serverSettingsCode);
                return;
            }
            if (Control.getSettingsState == -1) {
                if (z) {
                    if (Control.serverSettingsCode != 401 && Control.serverSettingsCode == 409) {
                        boolean z3 = Control.showLoadSettingsToastOnce;
                    } else {
                        boolean z4 = Control.showLoadSettingsToastOnce;
                    }
                } else if (Control.showLoadSettingsToastOnce) {
                    Toast.makeText(MainActivity.this.getApplicationContext(), R.string.toast_internet_is_not_available, 0).show();
                }
                Log.e(MainActivity.TAG, "SETUP WHAT IS STATE: GET_STATE_ERROR");
                Control.showLoadSettingsToastOnce = false;
                if (MainActivity.this.mTimerWaitGetSettings != null) {
                    MainActivity.this.mTimerWaitGetSettings.cancel();
                    MainActivity.this.mTimerWaitGetSettings.purge();
                    return;
                }
                return;
            }
            if (Control.getSettingsState == 1) {
                if (z) {
                    if (Control.serverSettingsCode == 401) {
                        if (Control.showLoadSettingsToastOnce) {
                            MainActivity.this.openSetup();
                            MainActivity.this.showTryAgainOpenSettings = false;
                        }
                    } else if (Control.serverSettingsCode == 409) {
                        if (Control.showLoadSettingsToastOnce) {
                            MainActivity.this.openSetup();
                            MainActivity.this.showTryAgainOpenSettings = false;
                        }
                    } else if (Control.serverSettingsCode == 200) {
                        MainActivity.this.openSetup();
                        MainActivity.this.showTryAgainOpenSettings = false;
                        MainActivity.this.serverCounterWaitGetSettings = 0;
                    }
                } else {
                    MainActivity.this.openSetup();
                    MainActivity.this.showTryAgainOpenSettings = false;
                    MainActivity.this.serverCounterWaitGetSettings = 0;
                }
                Control.showLoadSettingsToastOnce = false;
                Control.isSettingsSuccessOpen = true;
                Control.isSuccessGetStateSettings = true;
                Toast.makeText(MainActivity.this.getApplicationContext(), R.string.toast_200_get, 0).show();
                Log.i(MainActivity.TAG, "SETUP WHAT IS STATE: GET_STATE_OK: " + Control.serverSettingsCode);
                if (MainActivity.this.mTimerWaitGetSettings != null) {
                    MainActivity.this.mTimerWaitGetSettings.cancel();
                    MainActivity.this.mTimerWaitGetSettings.purge();
                }
            }
        }
    }

    public void openSetup() {
        ImageButton imageButton;
        ActivityResultLauncher<Intent> activityResultLauncher;
        ActivityResultLauncher<Intent> activityResultLauncher2;
        ActivityResultLauncher<Intent> activityResultLauncher3;
        ActivityResultLauncher<Intent> activityResultLauncher4;
        ActivityResultLauncher<Intent> activityResultLauncher5;
        ActivityResultLauncher<Intent> activityResultLauncher6;
        if (isFinishing() || isDestroyed()) {
            return;
        }
        Devices devices = this.devices;
        if (devices != null && devices.listDrawerPosition >= 0 && this.devices.terminal != null) {
            Log.i(TAG, "devices.terminal.deviceType: " + this.devices.terminal.deviceType);
            if (this.devices.terminal.deviceType == 0) {
                Intent intent = new Intent(this, (Class<?>) SetupAirActivity.class);
                intent.putExtra("NAME_DEVICE", this.devices.getNameSelectedDevice());
                intent.putExtra(Intents.INTENT_TYPE_DEVICE, this.devices.getTypeSelectedDevice());
                intent.putExtra(Intents.INTENT_ID_DEVICE, this.devices.getHeaterIdSelectedDevice());
                intent.setFlags(603979776);
                Log.i(TAG, "onClickSetup, idHeater: " + this.devices.getHeaterIdSelectedDevice());
                Intent intentPreferencesToIntent = SetupAirActivity.preferencesToIntent(getSharedPreferences(getSharedPreferences(Terminal.APP_PREFERENCES, 0).getString(Preferences.KEY_SELECTED_DEVICE, Control.globalSelectedIdDevice), 0));
                if (intentPreferencesToIntent != null) {
                    intent.putExtras(intentPreferencesToIntent);
                    intent.putExtra("STATE_CONTRAST_THEME", getSharedPreferences("user", 0).getBoolean("STATE_CONTRAST_THEME", false));
                }
                if (getSharedPreferences("user", 0).getBoolean(Preferences.KEY_BLE_DEVICE, false)) {
                    if ((Control.isReadingDataFromBleProtocol || Control.isReadingDataFromPu28Protocol) && (activityResultLauncher6 = this.resultSetupAir) != null) {
                        safeLaunch(activityResultLauncher6, intent);
                    }
                } else {
                    ActivityResultLauncher<Intent> activityResultLauncher7 = this.resultSetupAir;
                    if (activityResultLauncher7 != null) {
                        safeLaunch(activityResultLauncher7, intent);
                    }
                }
            } else if (this.devices.terminal.deviceType == 1) {
                Intent intent2 = new Intent(this, (Class<?>) SetupBinarActivity.class);
                intent2.putExtra("NAME_DEVICE", this.devices.getNameSelectedDevice());
                intent2.putExtra(Intents.INTENT_TYPE_DEVICE, this.devices.getTypeSelectedDevice());
                intent2.putExtra(Intents.INTENT_ID_DEVICE, this.devices.getHeaterIdSelectedDevice());
                Log.i(TAG, "onClickSetup, idHeater: " + this.devices.getHeaterIdSelectedDevice());
                Log.i(TAG, "onClickSetup, type_device: " + this.devices.getTypeSelectedDevice());
                intent2.setFlags(603979776);
                Intent intentPreferencesToIntent2 = SetupBinarActivity.preferencesToIntent(getSharedPreferences(getSharedPreferences(Terminal.APP_PREFERENCES, 0).getString(Preferences.KEY_SELECTED_DEVICE, Control.globalSelectedIdDevice), 0));
                if (intentPreferencesToIntent2 != null) {
                    intent2.putExtras(intentPreferencesToIntent2);
                    intent2.putExtra("STATE_CONTRAST_THEME", getSharedPreferences("user", 0).getBoolean("STATE_CONTRAST_THEME", false));
                }
                if (getSharedPreferences("user", 0).getBoolean(Preferences.KEY_BLE_DEVICE, false)) {
                    if ((Control.isReadingDataFromBleProtocol || Control.isReadingDataFromPu28Protocol) && (activityResultLauncher5 = this.resultSetupBinar) != null) {
                        safeLaunch(activityResultLauncher5, intent2);
                    }
                } else {
                    ActivityResultLauncher<Intent> activityResultLauncher8 = this.resultSetupBinar;
                    if (activityResultLauncher8 != null) {
                        safeLaunch(activityResultLauncher8, intent2);
                    }
                }
            } else if (this.devices.terminal.deviceType == 2) {
                Intent intent3 = new Intent(this, (Class<?>) Setup14TCMiniActivity.class);
                intent3.putExtra("NAME_DEVICE", this.devices.getNameSelectedDevice());
                intent3.putExtra(Intents.INTENT_TYPE_DEVICE, this.devices.getTypeSelectedDevice());
                intent3.putExtra(Intents.INTENT_ID_DEVICE, this.devices.getHeaterIdSelectedDevice());
                Log.i(TAG, "onClickSetup, idHeater: " + this.devices.getHeaterIdSelectedDevice());
                intent3.setFlags(603979776);
                Intent intentPreferencesToIntent3 = Setup14TCMiniActivity.preferencesToIntent(getSharedPreferences(getSharedPreferences(Terminal.APP_PREFERENCES, 0).getString(Preferences.KEY_SELECTED_DEVICE, Control.globalSelectedIdDevice), 0));
                if (intentPreferencesToIntent3 != null) {
                    intent3.putExtras(intentPreferencesToIntent3);
                    intent3.putExtra("STATE_CONTRAST_THEME", getSharedPreferences("user", 0).getBoolean("STATE_CONTRAST_THEME", false));
                }
                if (getSharedPreferences("user", 0).getBoolean(Preferences.KEY_BLE_DEVICE, false)) {
                    if ((Control.isReadingDataFromBleProtocol || Control.isReadingDataFromPu28Protocol) && (activityResultLauncher4 = this.resultSetup14TCMini) != null) {
                        safeLaunch(activityResultLauncher4, intent3);
                    }
                } else {
                    ActivityResultLauncher<Intent> activityResultLauncher9 = this.resultSetup14TCMini;
                    if (activityResultLauncher9 != null) {
                        safeLaunch(activityResultLauncher9, intent3);
                    }
                }
            } else if (this.devices.terminal.deviceType == 3) {
                Intent intent4 = new Intent(this, (Class<?>) SetupSpherosActivity.class);
                intent4.putExtra("NAME_DEVICE", this.devices.getNameSelectedDevice());
                intent4.putExtra(Intents.INTENT_TYPE_DEVICE, this.devices.getTypeSelectedDevice());
                intent4.putExtra(Intents.INTENT_ID_DEVICE, this.devices.getHeaterIdSelectedDevice());
                Log.i(TAG, "onClickSetup, idHeater: " + this.devices.getHeaterIdSelectedDevice());
                intent4.setFlags(603979776);
                Intent intentPreferencesToIntent4 = SetupSpherosActivity.preferencesToIntent(getSharedPreferences(getSharedPreferences(Terminal.APP_PREFERENCES, 0).getString(Preferences.KEY_SELECTED_DEVICE, Control.globalSelectedIdDevice), 0));
                if (intentPreferencesToIntent4 != null) {
                    intent4.putExtras(intentPreferencesToIntent4);
                    intent4.putExtra("STATE_CONTRAST_THEME", getSharedPreferences("user", 0).getBoolean("STATE_CONTRAST_THEME", false));
                }
                if (getSharedPreferences("user", 0).getBoolean(Preferences.KEY_BLE_DEVICE, false)) {
                    if ((Control.isReadingDataFromBleProtocol || Control.isReadingDataFromPu28Protocol) && (activityResultLauncher3 = this.resultSetupSpheros) != null) {
                        safeLaunch(activityResultLauncher3, intent4);
                    }
                } else {
                    ActivityResultLauncher<Intent> activityResultLauncher10 = this.resultSetupSpheros;
                    if (activityResultLauncher10 != null) {
                        safeLaunch(activityResultLauncher10, intent4);
                    }
                }
            } else if (this.devices.terminal.deviceType == 4) {
                Intent intent5 = new Intent(this, (Class<?>) SetupBinar10Activity.class);
                intent5.putExtra("NAME_DEVICE", this.devices.getNameSelectedDevice());
                intent5.putExtra(Intents.INTENT_TYPE_DEVICE, this.devices.getTypeSelectedDevice());
                intent5.putExtra(Intents.INTENT_ID_DEVICE, this.devices.getHeaterIdSelectedDevice());
                Log.i(TAG, "onClickSetup, idHeater: " + this.devices.getHeaterIdSelectedDevice());
                intent5.setFlags(603979776);
                Intent intentPreferencesToIntent5 = SetupBinar10Activity.preferencesToIntent(getSharedPreferences(getSharedPreferences(Terminal.APP_PREFERENCES, 0).getString(Preferences.KEY_SELECTED_DEVICE, Control.globalSelectedIdDevice), 0));
                if (intentPreferencesToIntent5 != null) {
                    intent5.putExtras(intentPreferencesToIntent5);
                    intent5.putExtra("STATE_CONTRAST_THEME", getSharedPreferences("user", 0).getBoolean("STATE_CONTRAST_THEME", false));
                }
                if (getSharedPreferences("user", 0).getBoolean(Preferences.KEY_BLE_DEVICE, false)) {
                    if ((Control.isReadingDataFromBleProtocol || Control.isReadingDataFromPu28Protocol) && (activityResultLauncher2 = this.resultSetupBinar10) != null) {
                        safeLaunch(activityResultLauncher2, intent5);
                    }
                } else {
                    ActivityResultLauncher<Intent> activityResultLauncher11 = this.resultSetupBinar10;
                    if (activityResultLauncher11 != null) {
                        safeLaunch(activityResultLauncher11, intent5);
                    }
                }
            } else {
                Intent intent6 = new Intent(this, (Class<?>) SetupBinarActivity.class);
                intent6.putExtra("NAME_DEVICE", this.devices.getNameSelectedDevice());
                intent6.putExtra(Intents.INTENT_TYPE_DEVICE, this.devices.getTypeSelectedDevice());
                intent6.putExtra(Intents.INTENT_ID_DEVICE, this.devices.getHeaterIdSelectedDevice());
                Log.i(TAG, "onClickSetup, idHeater: " + this.devices.getHeaterIdSelectedDevice());
                Log.i(TAG, "onClickSetup, type_device: " + this.devices.getTypeSelectedDevice());
                intent6.setFlags(603979776);
                Intent intentPreferencesToIntent6 = SetupBinarActivity.preferencesToIntent(getSharedPreferences(getSharedPreferences(Terminal.APP_PREFERENCES, 0).getString(Preferences.KEY_SELECTED_DEVICE, Control.globalSelectedIdDevice), 0));
                if (intentPreferencesToIntent6 != null) {
                    intent6.putExtras(intentPreferencesToIntent6);
                    intent6.putExtra("STATE_CONTRAST_THEME", getSharedPreferences("user", 0).getBoolean("STATE_CONTRAST_THEME", false));
                }
                if (getSharedPreferences("user", 0).getBoolean(Preferences.KEY_BLE_DEVICE, false)) {
                    if ((Control.isReadingDataFromBleProtocol || Control.isReadingDataFromPu28Protocol) && (activityResultLauncher = this.resultSetupBinar) != null) {
                        safeLaunch(activityResultLauncher, intent6);
                    }
                } else {
                    ActivityResultLauncher<Intent> activityResultLauncher12 = this.resultSetupBinar;
                    if (activityResultLauncher12 != null) {
                        safeLaunch(activityResultLauncher12, intent6);
                    }
                }
            }
        }
        if (!getSharedPreferences("user", 0).getBoolean(Preferences.KEY_MODEM_ECO_DEVICE, false) || (imageButton = this.ecoBtnSetup) == null) {
            return;
        }
        imageButton.setClickable(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendSetup(Bundle bundle) {
        Devices devices = this.devices;
        if (devices == null || devices.terminal == null) {
            return;
        }
        int i = bundle.getInt(Intents.INTENT_WORK_TIME, -1);
        if (i != -1) {
            this.devices.terminal.work_time = i;
            this.devices.terminal.addSetup(10, i);
            Control.workTime = i;
            if (!Control.isCurrentTime && Control.isSliderTime && this.devices.terminal.slider != null) {
                this.devices.terminal.slider.setPositionTime(Control.workTime, TAG);
            }
            if (this.devices.webSocketManager != null) {
                if (i == 65535) {
                    this.devices.webSocketManager.setUnlimitedMode(true);
                } else {
                    this.devices.webSocketManager.setUnlimitedMode(false);
                    this.devices.webSocketManager.setOperatingTime(i);
                }
            }
            if (this.devices.terminal != null && this.devices.terminal.control != null && this.devices.terminal.control.bleTimerManager != null) {
                this.devices.terminal.control.bleTimerManager.onSettingsChanged();
            }
        }
        int i2 = bundle.getInt(Intents.INTENT_AIR_POWER, -1);
        if (i2 != -1) {
            Terminal.valueSetpointPower = i2;
            this.devices.terminal.addSetup(11, i2);
        }
        int i3 = bundle.getInt(Intents.INTENT_AIR_SETPOINT, -1);
        if (i3 != -1) {
            Terminal.valueSetpointAir = i3;
            this.devices.terminal.addSetup(12, i3);
        }
        int i4 = bundle.getInt("AIR_MODE", -1);
        if (i4 != -1) {
            this.devices.terminal.air_mode = i4;
            this.devices.terminal.addSetup(13, i4);
        }
        int i5 = bundle.getInt(Intents.INTENT_VENT_IN_STANDBY, -1);
        if (i5 != -1) {
            this.devices.terminal.vent_in_standby = i5;
            this.devices.terminal.addSetup(14, i5);
        }
        int i6 = bundle.getInt(Intents.INTENT_WARM_UP_MODE, -1);
        if (i6 != -1) {
            this.devices.terminal.warmup_mode = i6;
            this.devices.terminal.addSetup(15, i6);
        }
        int i7 = bundle.getInt(Intents.INTENT_WARM_UP_SETPOINT, -1);
        if (i7 != -1) {
            Terminal.valueSetpointWarming = i7;
            this.devices.terminal.addSetup(16, i7);
            if (!Control.isCurrentTime && !Control.isSliderTime && Control.isPreheater && Control.isWarmingUp) {
                Control.tempDefined = i7;
                if (this.devices.terminal.slider != null) {
                    this.devices.terminal.slider.setPosition(Control.tempDefined);
                }
            }
        }
        int i8 = bundle.getInt(Intents.INTENT_PREHEATER_SETPOINT, -1);
        if (i8 != -1) {
            Terminal.valueSetpointPreheater = i8;
            this.devices.terminal.addSetup(17, i8);
            if (!Control.isCurrentTime && !Control.isSliderTime && Control.isPreheater && !Control.isWarmingUp) {
                Control.tempDefined = i8;
                if (this.devices.terminal.slider != null) {
                    this.devices.terminal.slider.setPosition(Control.tempDefined);
                }
            }
        }
        int i9 = bundle.getInt(Intents.INTENT_PUMP_IN_STANDBY, -1);
        if (i9 != -1) {
            this.devices.terminal.pump_in_standby = i9;
            this.devices.terminal.addSetup(18, i9);
        }
        int i10 = bundle.getInt(Intents.INTENT_PUMP_ON_ENGINE, -1);
        if (i10 != -1) {
            this.devices.terminal.pump_on_engine = i10;
            this.devices.terminal.addSetup(19, i10);
        }
        int i11 = bundle.getInt(Intents.INTENT_FURNACE_ON, -1);
        Log.i(TAG, "val FURNACE ON: " + i11);
        if (i11 != -1) {
            this.devices.terminal.furnace_on = i11;
            this.devices.terminal.addSetup(20, i11);
        }
        int i12 = bundle.getInt(Intents.INTENT_FURNACE_SETPOINT, -1);
        if (i12 != -1) {
            this.devices.terminal.furnace_setpoint = i12;
            this.devices.terminal.addSetup(21, i12);
        }
        int i13 = bundle.getInt(Intents.INTENT_SIGNALING_ON, -1);
        if (i13 != -1) {
            this.devices.terminal.signaling_on = i13;
            this.devices.terminal.addSetup(22, i13);
        }
        int i14 = bundle.getInt(Intents.INTENT_ENGINE_ON, -1);
        if (i14 != -1) {
            this.devices.terminal.engine_on = i14;
            this.devices.terminal.addSetup(23, i14);
        }
        int i15 = bundle.getInt(Intents.INTENT_AIR_VENTILATION, -1);
        if (i15 != -1) {
            this.devices.terminal.addSetup(24, i15);
        }
        int i16 = bundle.getInt(Intents.INTENT_ECO_MODE, -1);
        if (i16 != -1) {
            this.devices.terminal.eco_mode = i16;
            this.devices.terminal.addSetup(25, i16);
        }
    }

    private void setResultSetupBinar() {
        this.resultSetupBinar = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback() { // from class: com.ddinform.advers.MainActivity$$ExternalSyntheticLambda26
            @Override // androidx.activity.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                this.f$0.m265lambda$setResultSetupBinar$26$comddinformadversMainActivity((ActivityResult) obj);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$setResultSetupBinar$26$com-ddinform-advers-MainActivity, reason: not valid java name */
    /* synthetic */ void m265lambda$setResultSetupBinar$26$comddinformadversMainActivity(ActivityResult activityResult) {
        if (activityResult.getResultCode() == -1) {
            if (activityResult.getData() == null || activityResult.getData().getExtras() == null) {
                Log.e(TAG, "setResultSetupBinar: result.getData() or extras is null");
                return;
            }
            SharedPreferences sharedPreferences = getSharedPreferences(getSharedPreferences(Terminal.APP_PREFERENCES, 0).getString(Preferences.KEY_SELECTED_DEVICE, Control.globalSelectedIdDevice), 0);
            if (!SetupBinarActivity.intentToPreferences(sharedPreferences, activityResult.getData().getExtras())) {
                Log.e(TAG, "intentToPreferences no result");
            } else {
                if (this.devices.terminal.deviceProtocol != 2) {
                    byte[] bArrPreferencesToOldProtocolSetup = SetupBinarActivity.preferencesToOldProtocolSetup(sharedPreferences);
                    if (bArrPreferencesToOldProtocolSetup != null) {
                        Log.i(TAG, "SetupBinarActivity result old bluetooth protocol");
                        Terminal.sendArray(bArrPreferencesToOldProtocolSetup, TAG);
                        Log.i(TAG, "SendSetup old protocol...");
                    } else {
                        Log.e(TAG, "SetupBinarActivity result is null for old bluetooth protocol");
                    }
                }
                Intent data = activityResult.getData();
                if (data != null) {
                    Intent intent = new Intent(Intents.MAIN_BROADCAST_ACTION);
                    intent.putExtras(data);
                    sendBroadcast(intent);
                }
                if (this.devices.listDrawerPosition >= 0 && this.devices.listDrawerPosition < this.devices.listDrawer.size()) {
                    Bundle extras = data != null ? data.getExtras() : null;
                    String string = extras != null ? extras.getString(Intents.INTENT_ID_DEVICE, "") : "";
                    if (string.length() == 11 && !string.equals(this.devices.listDrawer.get(this.devices.listDrawerPosition).heaterId)) {
                        Log.i(TAG, "Save idHeater setReslutSetupBinar:" + string);
                        this.devices.terminal.idHeater = string;
                        this.devices.listDrawer.get(this.devices.listDrawerPosition).heaterId = this.devices.terminal.idHeater;
                        this.devices.saveHeaterIdDevice();
                        Devices devices = this.devices;
                        if (devices != null && devices.terminal != null) {
                            try {
                                int i = Integer.parseInt(string.substring(0, 4));
                                int i2 = Integer.parseInt(string.substring(4));
                                this.devices.terminal.sendUsartProtocol3(5, new int[]{i >> 8, i, i2 >> 16, i2 >> 8, i2});
                            } catch (Exception e) {
                                e.printStackTrace();
                                Log.e(TAG, "prepare sendUsartProtocol3, idHeater:" + string + ", exception: " + e);
                            }
                        }
                    }
                }
            }
        } else {
            Log.e(TAG, "SetupBinarActivity no result");
        }
        Log.i(TAG, "result binar timers: " + activityResult.getResultCode());
        if (activityResult.getResultCode() == 101) {
            if (activityResult.getData() != null && activityResult.getData().getExtras() != null && activityResult.getData().getExtras().getBoolean(Intents.INTENT_VIEW_TIMERS, false)) {
                viewTimers();
            }
            Log.i(TAG, "view_timers checked");
            return;
        }
        Log.e(TAG, "SetupBinarActivity no result timers");
    }

    private void setResultSetupBinar10() {
        this.resultSetupBinar10 = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback() { // from class: com.ddinform.advers.MainActivity$$ExternalSyntheticLambda35
            @Override // androidx.activity.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                this.f$0.m266lambda$setResultSetupBinar10$27$comddinformadversMainActivity((ActivityResult) obj);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$setResultSetupBinar10$27$com-ddinform-advers-MainActivity, reason: not valid java name */
    /* synthetic */ void m266lambda$setResultSetupBinar10$27$comddinformadversMainActivity(ActivityResult activityResult) {
        if (activityResult.getResultCode() == -1) {
            if (activityResult.getData() == null || activityResult.getData().getExtras() == null) {
                Log.e(TAG, "setResultSetupBinar10: result.getData() or extras is null");
                return;
            }
            SharedPreferences sharedPreferences = getSharedPreferences(getSharedPreferences(Terminal.APP_PREFERENCES, 0).getString(Preferences.KEY_SELECTED_DEVICE, Control.globalSelectedIdDevice), 0);
            if (!SetupBinar10Activity.intentToPreferences(sharedPreferences, activityResult.getData().getExtras())) {
                Log.e(TAG, "intentToPreferences no result");
            } else {
                if (this.devices.terminal.deviceProtocol != 2) {
                    byte[] bArrPreferencesToOldProtocolSetup = SetupBinar10Activity.preferencesToOldProtocolSetup(sharedPreferences);
                    if (bArrPreferencesToOldProtocolSetup != null) {
                        Log.i(TAG, "SetupBinar10Activity result old bluetooth protocol");
                        Terminal.sendArray(bArrPreferencesToOldProtocolSetup, TAG);
                        Log.i(TAG, "SendSetup old protocol...");
                    } else {
                        Log.e(TAG, "SetupBinar10Activity result is null for old bluetooth protocol");
                    }
                }
                Intent data = activityResult.getData();
                if (data != null) {
                    Intent intent = new Intent(Intents.MAIN_BROADCAST_ACTION);
                    intent.putExtras(data);
                    sendBroadcast(intent);
                }
                if (this.devices.listDrawerPosition >= 0 && this.devices.listDrawerPosition < this.devices.listDrawer.size()) {
                    Bundle extras = data != null ? data.getExtras() : null;
                    String string = extras != null ? extras.getString(Intents.INTENT_ID_DEVICE, "") : "";
                    if (string.length() == 11 && !string.equals(this.devices.listDrawer.get(this.devices.listDrawerPosition).heaterId)) {
                        Log.i(TAG, "Save idHeater setResultSetupBinar10:" + string);
                        this.devices.terminal.idHeater = string;
                        this.devices.listDrawer.get(this.devices.listDrawerPosition).heaterId = this.devices.terminal.idHeater;
                        this.devices.saveHeaterIdDevice();
                    }
                }
            }
            Bundle extras2 = activityResult.getData().getExtras();
            if (extras2 == null || !extras2.getBoolean(Intents.INTENT_VIEW_TIMERS, false)) {
                return;
            }
            viewTimers();
            return;
        }
        Log.e(TAG, "SetupBinar10Activity no result");
    }

    private void setResultSetupSpheros() {
        this.resultSetupSpheros = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback() { // from class: com.ddinform.advers.MainActivity$$ExternalSyntheticLambda19
            @Override // androidx.activity.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                this.f$0.m267lambda$setResultSetupSpheros$28$comddinformadversMainActivity((ActivityResult) obj);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$setResultSetupSpheros$28$com-ddinform-advers-MainActivity, reason: not valid java name */
    /* synthetic */ void m267lambda$setResultSetupSpheros$28$comddinformadversMainActivity(ActivityResult activityResult) {
        if (activityResult.getResultCode() == -1) {
            if (activityResult.getData() == null || activityResult.getData().getExtras() == null) {
                Log.e(TAG, "setResultSetupSpheros: result.getData() or extras is null");
                return;
            }
            SharedPreferences sharedPreferences = getSharedPreferences(getSharedPreferences(Terminal.APP_PREFERENCES, 0).getString(Preferences.KEY_SELECTED_DEVICE, Control.globalSelectedIdDevice), 0);
            if (!SetupSpherosActivity.intentToPreferences(sharedPreferences, activityResult.getData().getExtras())) {
                Log.e(TAG, "intentToPreferences no result");
            } else {
                if (this.devices.terminal.deviceProtocol != 2) {
                    byte[] bArrPreferencesToOldProtocolSetup = SetupSpherosActivity.preferencesToOldProtocolSetup(sharedPreferences);
                    if (bArrPreferencesToOldProtocolSetup != null) {
                        Log.i(TAG, "SetupSpherosActivity result old bluetooth protocol");
                        Terminal.sendArray(bArrPreferencesToOldProtocolSetup, TAG);
                        Log.i(TAG, "SendSetup old protocol...");
                    } else {
                        Log.e(TAG, "SetupSpherosActivity result is null for old bluetooth protocol");
                    }
                }
                Intent data = activityResult.getData();
                if (data != null) {
                    Intent intent = new Intent(Intents.MAIN_BROADCAST_ACTION);
                    intent.putExtras(data);
                    sendBroadcast(intent);
                }
            }
            Bundle extras = activityResult.getData().getExtras();
            if (extras == null || !extras.getBoolean(Intents.INTENT_VIEW_TIMERS, false)) {
                return;
            }
            viewTimers();
            return;
        }
        Log.e(TAG, "SetupSpherosActivity no result");
    }

    private void setResultSetup14TCMini() {
        this.resultSetup14TCMini = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback() { // from class: com.ddinform.advers.MainActivity$$ExternalSyntheticLambda18
            @Override // androidx.activity.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                this.f$0.m263x4edd7c27((ActivityResult) obj);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$setResultSetup14TCMini$29$com-ddinform-advers-MainActivity, reason: not valid java name */
    /* synthetic */ void m263x4edd7c27(ActivityResult activityResult) {
        if (activityResult.getResultCode() == -1) {
            if (activityResult.getData() == null || activityResult.getData().getExtras() == null) {
                Log.e(TAG, "setResultSetup14TCMini: result.getData() or extras is null");
                return;
            }
            SharedPreferences sharedPreferences = getSharedPreferences(getSharedPreferences(Terminal.APP_PREFERENCES, 0).getString(Preferences.KEY_SELECTED_DEVICE, Control.globalSelectedIdDevice), 0);
            if (!Setup14TCMiniActivity.intentToPreferences(sharedPreferences, activityResult.getData().getExtras())) {
                Log.e(TAG, "intentToPreferences no result");
            } else {
                if (this.devices.terminal.deviceProtocol != 2) {
                    byte[] bArrPreferencesToOldProtocolSetup = Setup14TCMiniActivity.preferencesToOldProtocolSetup(sharedPreferences);
                    if (bArrPreferencesToOldProtocolSetup != null) {
                        Log.i(TAG, "Setup14TCMiniActivity result old bluetooth protocol");
                        Terminal.sendArray(bArrPreferencesToOldProtocolSetup, TAG);
                        Log.i(TAG, "SendSetup old protocol...");
                    } else {
                        Log.e(TAG, "Setup14TCMiniActivity result is null for old bluetooth protocol");
                    }
                }
                Intent data = activityResult.getData();
                if (data != null) {
                    Intent intent = new Intent(Intents.MAIN_BROADCAST_ACTION);
                    intent.putExtras(data);
                    sendBroadcast(intent);
                }
            }
            Bundle extras = activityResult.getData().getExtras();
            if (extras == null || !extras.getBoolean(Intents.INTENT_VIEW_TIMERS, false)) {
                return;
            }
            viewTimers();
            return;
        }
        Log.e(TAG, "Setup14TCMiniActivity no result");
    }

    private void setResultSetupAir() {
        this.resultSetupAir = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback() { // from class: com.ddinform.advers.MainActivity$$ExternalSyntheticLambda17
            @Override // androidx.activity.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                this.f$0.m264lambda$setResultSetupAir$30$comddinformadversMainActivity((ActivityResult) obj);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$setResultSetupAir$30$com-ddinform-advers-MainActivity, reason: not valid java name */
    /* synthetic */ void m264lambda$setResultSetupAir$30$comddinformadversMainActivity(ActivityResult activityResult) {
        if (activityResult.getResultCode() == -1) {
            if (activityResult.getData() == null || activityResult.getData().getExtras() == null) {
                Log.e(TAG, "setResultSetupAir: result.getData() or extras is null");
                return;
            }
            SharedPreferences sharedPreferences = getSharedPreferences(getSharedPreferences(Terminal.APP_PREFERENCES, 0).getString(Preferences.KEY_SELECTED_DEVICE, Control.globalSelectedIdDevice), 0);
            if (!SetupAirActivity.intentToPreferences(sharedPreferences, activityResult.getData().getExtras(), getSharedPreferences("user", 0).getBoolean(Preferences.KEY_MODEM_ECO_DEVICE, false))) {
                Log.e(TAG, "intentToPreferences no result");
            } else {
                if (this.devices.terminal.deviceProtocol != 2) {
                    byte[] bArrPreferencesToOldProtocolSetup = SetupAirActivity.preferencesToOldProtocolSetup(sharedPreferences);
                    if (bArrPreferencesToOldProtocolSetup != null) {
                        Log.i(TAG, "SetupAirActivity result old bluetooth protocol");
                        Terminal.sendArray(bArrPreferencesToOldProtocolSetup, TAG);
                        Log.i(TAG, "SendSetup old protocol...");
                    } else {
                        Log.e(TAG, "SetupAirActivity result is null for old bluetooth protocol");
                    }
                }
                Intent data = activityResult.getData();
                if (data != null) {
                    Intent intent = new Intent(Intents.MAIN_BROADCAST_ACTION);
                    intent.putExtras(data);
                    sendBroadcast(intent);
                }
                if (this.devices.listDrawerPosition >= 0 && this.devices.listDrawerPosition < this.devices.listDrawer.size()) {
                    Bundle extras = data != null ? data.getExtras() : null;
                    String string = extras != null ? extras.getString(Intents.INTENT_ID_DEVICE, "") : "";
                    if (string.length() == 11 && !string.equals(this.devices.listDrawer.get(this.devices.listDrawerPosition).heaterId)) {
                        Log.i(TAG, "Save idHeater:" + string);
                        this.devices.terminal.idHeater = string;
                        this.devices.listDrawer.get(this.devices.listDrawerPosition).heaterId = this.devices.terminal.idHeater;
                        this.devices.saveHeaterIdDevice();
                        Devices devices = this.devices;
                        if (devices != null && devices.terminal != null) {
                            try {
                                int i = Integer.parseInt(string.substring(0, 4));
                                int i2 = Integer.parseInt(string.substring(4));
                                this.devices.terminal.sendUsartProtocol3(5, new int[]{i >> 8, i, i2 >> 16, i2 >> 8, i2});
                            } catch (Exception e) {
                                e.printStackTrace();
                                Log.e(TAG, "prepare sendUsartProtocol3, idHeater:" + string + ", exception: " + e);
                            }
                        }
                    }
                }
            }
        } else {
            Log.e(TAG, "SetupAirActivity no result");
        }
        if (activityResult.getResultCode() == 101) {
            if (activityResult.getData() == null || activityResult.getData().getExtras() == null || !activityResult.getData().getExtras().getBoolean(Intents.INTENT_VIEW_TIMERS, false)) {
                return;
            }
            viewTimers();
            return;
        }
        Log.e(TAG, "SetupAirActivity no result timers");
    }

    private void setResultSetupBinarFragment() {
        Bundle bundle = new Bundle();
        SharedPreferences sharedPreferences = getSharedPreferences(getSharedPreferences(Terminal.APP_PREFERENCES, 0).getString(Preferences.KEY_SELECTED_DEVICE, Control.globalSelectedIdDevice), 0);
        if (!SetupBinarFragment.bundleToPreferences(sharedPreferences, bundle)) {
            Log.e(TAG, "bundleToPreferences no result");
        } else {
            if (this.devices.terminal.deviceProtocol != 2) {
                byte[] bArrPreferencesToOldProtocolSetup = SetupBinarFragment.preferencesToOldProtocolSetup(sharedPreferences);
                if (bArrPreferencesToOldProtocolSetup != null) {
                    Log.i(TAG, "SetupBinarFragment result old bluetooth protocol");
                    Terminal.sendArray(bArrPreferencesToOldProtocolSetup, TAG);
                    Log.i(TAG, "SendSetup old protocol...");
                } else {
                    Log.e(TAG, "SetupBinarFragment result is null for old bluetooth protocol");
                }
            }
            if (this.devices.listDrawerPosition >= 0 && this.devices.listDrawerPosition < this.devices.listDrawer.size()) {
                String string = bundle.getString(Intents.INTENT_ID_DEVICE, "");
                if (string.length() == 11 && !string.equals(this.devices.listDrawer.get(this.devices.listDrawerPosition).heaterId)) {
                    Log.i(TAG, "Save idHeater:" + string);
                    this.devices.terminal.idHeater = string;
                    this.devices.listDrawer.get(this.devices.listDrawerPosition).heaterId = this.devices.terminal.idHeater;
                    this.devices.saveHeaterIdDevice();
                }
            }
        }
        if (bundle.getBoolean(Intents.INTENT_VIEW_TIMERS, false)) {
            viewTimers();
        }
    }

    private void setResultSetupBinar10Fragment() {
        Bundle bundle = new Bundle();
        SharedPreferences sharedPreferences = getSharedPreferences(getSharedPreferences(Terminal.APP_PREFERENCES, 0).getString(Preferences.KEY_SELECTED_DEVICE, Control.globalSelectedIdDevice), 0);
        if (!SetupBinar10Fragment.bundleToPreferences(sharedPreferences, bundle)) {
            Log.e(TAG, "intentToPreferences no result");
        } else {
            if (this.devices.terminal.deviceProtocol != 2) {
                byte[] bArrPreferencesToOldProtocolSetup = SetupBinarFragment.preferencesToOldProtocolSetup(sharedPreferences);
                if (bArrPreferencesToOldProtocolSetup != null) {
                    Log.i(TAG, "SetupBinarFragment result old bluetooth protocol");
                    Terminal.sendArray(bArrPreferencesToOldProtocolSetup, TAG);
                    Log.i(TAG, "SendSetup old protocol...");
                } else {
                    Log.e(TAG, "SetupBinarFragment result is null for old bluetooth protocol");
                }
            }
            if (this.devices.listDrawerPosition >= 0 && this.devices.listDrawerPosition < this.devices.listDrawer.size()) {
                String string = bundle.getString(Intents.INTENT_ID_DEVICE, "");
                if (string.length() == 11 && !string.equals(this.devices.listDrawer.get(this.devices.listDrawerPosition).heaterId)) {
                    Log.i(TAG, "Save idHeater:" + string);
                    this.devices.terminal.idHeater = string;
                    this.devices.listDrawer.get(this.devices.listDrawerPosition).heaterId = this.devices.terminal.idHeater;
                    this.devices.saveHeaterIdDevice();
                }
            }
        }
        if (bundle.getBoolean(Intents.INTENT_VIEW_TIMERS, false)) {
            viewTimers();
        }
    }

    private void setResultSetupSpherosFragment() {
        Bundle bundle = new Bundle();
        SharedPreferences sharedPreferences = getSharedPreferences(getSharedPreferences(Terminal.APP_PREFERENCES, 0).getString(Preferences.KEY_SELECTED_DEVICE, Control.globalSelectedIdDevice), 0);
        if (!SetupSpherosFragment.bundleToPreferences(sharedPreferences, bundle)) {
            Log.e(TAG, "bundleToPreferences no result");
        } else {
            if (this.devices.terminal.deviceProtocol != 2) {
                byte[] bArrPreferencesToOldProtocolSetup = SetupSpherosFragment.preferencesToOldProtocolSetup(sharedPreferences);
                if (bArrPreferencesToOldProtocolSetup != null) {
                    Log.i(TAG, "SetupSpherosFragment result old bluetooth protocol");
                    Terminal.sendArray(bArrPreferencesToOldProtocolSetup, TAG);
                    Log.i(TAG, "SendSetup old protocol...");
                } else {
                    Log.e(TAG, "SetupSpherosFragment result is null for old bluetooth protocol");
                }
            }
            if (this.devices.listDrawerPosition >= 0 && this.devices.listDrawerPosition < this.devices.listDrawer.size()) {
                String string = bundle.getString(Intents.INTENT_ID_DEVICE, "");
                if (string.length() == 11 && !string.equals(this.devices.listDrawer.get(this.devices.listDrawerPosition).heaterId)) {
                    Log.i(TAG, "Save idHeater:" + string);
                    this.devices.terminal.idHeater = string;
                    this.devices.listDrawer.get(this.devices.listDrawerPosition).heaterId = this.devices.terminal.idHeater;
                    this.devices.saveHeaterIdDevice();
                }
            }
        }
        if (bundle.getBoolean(Intents.INTENT_VIEW_TIMERS, false)) {
            viewTimers();
        }
    }

    private void setResultSetup14TCMiniFragment() {
        Bundle bundle = new Bundle();
        SharedPreferences sharedPreferences = getSharedPreferences(getSharedPreferences(Terminal.APP_PREFERENCES, 0).getString(Preferences.KEY_SELECTED_DEVICE, Control.globalSelectedIdDevice), 0);
        if (!Setup14TCMiniFragment.bundleToPreferences(sharedPreferences, bundle)) {
            Log.e(TAG, "bundleToPreferences no result");
        } else {
            if (this.devices.terminal.deviceProtocol != 2) {
                byte[] bArrPreferencesToOldProtocolSetup = Setup14TCMiniFragment.preferencesToOldProtocolSetup(sharedPreferences);
                if (bArrPreferencesToOldProtocolSetup != null) {
                    Log.i(TAG, "Setup14TCMiniFragment result old bluetooth protocol");
                    Terminal.sendArray(bArrPreferencesToOldProtocolSetup, TAG);
                    Log.i(TAG, "SendSetup old protocol...");
                } else {
                    Log.e(TAG, "Setup14TCMiniFragment result is null for old bluetooth protocol");
                }
            }
            if (this.devices.listDrawerPosition >= 0 && this.devices.listDrawerPosition < this.devices.listDrawer.size()) {
                String string = bundle.getString(Intents.INTENT_ID_DEVICE, "");
                if (string.length() == 11 && !string.equals(this.devices.listDrawer.get(this.devices.listDrawerPosition).heaterId)) {
                    Log.i(TAG, "Save idHeater:" + string);
                    this.devices.terminal.idHeater = string;
                    this.devices.listDrawer.get(this.devices.listDrawerPosition).heaterId = this.devices.terminal.idHeater;
                    this.devices.saveHeaterIdDevice();
                }
            }
        }
        if (bundle.getBoolean(Intents.INTENT_VIEW_TIMERS, false)) {
            viewTimers();
        }
    }

    private void setResultSetupAirFragment() {
        Bundle bundle = new Bundle();
        SharedPreferences sharedPreferences = getSharedPreferences(getSharedPreferences(Terminal.APP_PREFERENCES, 0).getString(Preferences.KEY_SELECTED_DEVICE, Control.globalSelectedIdDevice), 0);
        if (!SetupAirFragment.bundleToPreferences(sharedPreferences, bundle)) {
            Log.e(TAG, "bundleToPreferences no result");
        } else {
            if (this.devices.terminal.deviceProtocol != 2) {
                byte[] bArrPreferencesToOldProtocolSetup = SetupAirFragment.preferencesToOldProtocolSetup(sharedPreferences);
                if (bArrPreferencesToOldProtocolSetup != null) {
                    Log.i(TAG, "SetupAirFragment result old bluetooth protocol");
                    Terminal.sendArray(bArrPreferencesToOldProtocolSetup, TAG);
                    Log.i(TAG, "SendSetup old protocol...");
                } else {
                    Log.e(TAG, "SetupAirFragment result is null for old bluetooth protocol");
                }
            }
            if (this.devices.listDrawerPosition >= 0 && this.devices.listDrawerPosition < this.devices.listDrawer.size()) {
                String string = bundle.getString(Intents.INTENT_ID_DEVICE, "");
                if (string.length() == 11 && !string.equals(this.devices.listDrawer.get(this.devices.listDrawerPosition).heaterId)) {
                    Log.i(TAG, "Save idHeater:" + string);
                    this.devices.terminal.idHeater = string;
                    this.devices.listDrawer.get(this.devices.listDrawerPosition).heaterId = this.devices.terminal.idHeater;
                    this.devices.saveHeaterIdDevice();
                }
            }
        }
        if (bundle.getBoolean(Intents.INTENT_VIEW_TIMERS, false)) {
            viewTimers();
        }
    }

    public void restartActivityAfterChangedSerialNumber(boolean z) {
        if (z) {
            recreateMainActivity();
        }
    }

    public void restartActivityAfterInternetResumed(boolean z) {
        if (z) {
            recreateMainActivity();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showHeaterButtonPreloader() {
        ProgressBar progressBar = this.preloaderHeaterButton;
        if (progressBar == null || progressBar.getVisibility() != 8) {
            return;
        }
        this.preloaderHeaterButton.setVisibility(0);
        Control.isHeatingSocketCommandCanBeSent = false;
        Control.isCirculationSocketCommandCanBeSent = false;
        Control.isShowHeatingCommandPreloader = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showPumpButtonPreloader() {
        ProgressBar progressBar = this.preloaderPumpButton;
        if (progressBar == null || progressBar.getVisibility() != 8) {
            return;
        }
        this.preloaderPumpButton.setVisibility(0);
        Control.isHeatingSocketCommandCanBeSent = false;
        Control.isCirculationSocketCommandCanBeSent = false;
        Control.isShowCirculationCommandPreloader = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showVentButtonPreloader() {
        ProgressBar progressBar = this.preloaderVentButton;
        if (progressBar == null || progressBar.getVisibility() != 8) {
            return;
        }
        this.preloaderVentButton.setVisibility(0);
        Control.isHeatingSocketCommandCanBeSent = false;
        Control.isCirculationSocketCommandCanBeSent = false;
        Control.isShowCirculationCommandPreloader = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void hideButtonPreloader() {
        ProgressBar progressBar = this.preloaderHeaterButton;
        if (progressBar != null && progressBar.getVisibility() == 0) {
            this.preloaderHeaterButton.setVisibility(8);
        } else {
            ProgressBar progressBar2 = this.preloaderPumpButton;
            if (progressBar2 != null && progressBar2.getVisibility() == 0) {
                this.preloaderPumpButton.setVisibility(8);
            } else {
                ProgressBar progressBar3 = this.preloaderVentButton;
                if (progressBar3 != null && progressBar3.getVisibility() == 0) {
                    this.preloaderVentButton.setVisibility(8);
                }
            }
        }
        Control.isShowHeatingCommandPreloader = false;
        Control.isShowCirculationCommandPreloader = false;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.ddinform.advers.MainActivity$15] */
    public void startCountDownChangeStageTimer() {
        this.countDownTimer = new CountDownTimer(this.TIMER_DRAGONFLY_STAGE_LEFT, 1000L) { // from class: com.ddinform.advers.MainActivity.15
            @Override // android.os.CountDownTimer
            public void onTick(long j) {
                MainActivity.this.TIMER_DRAGONFLY_STAGE_LEFT = j;
                Log.i(MainActivity.TAG, "countDownTimer start tick: " + j);
            }

            @Override // android.os.CountDownTimer
            public void onFinish() {
                boolean z;
                MainActivity.this.isTimerRunning = false;
                MainActivity.this.hideButtonPreloader();
                Toast.makeText(MainActivity.this.getApplicationContext(), R.string.dragonfly_error_send_command, 0).show();
                if (MainActivity.this.devices != null && MainActivity.this.devices.terminal != null && MainActivity.this.devices.terminal.control != null) {
                    if (MainActivity.this.isDragonflyHeating && MainActivity.this.devices.terminal.control.btnHeater != null) {
                        if ("1".equals(MainActivity.this.devices.terminal.control.btnHeater.getTag())) {
                            MainActivity.this.devices.terminal.control.btnHeater.setBackgroundResource(R.drawable.new_inactive_heating_btn);
                            Control.isHeatingSocketCommandCanBeSent = true;
                            Control.isCirculationSocketCommandCanBeSent = true;
                            MainActivity.this.devices.terminal.control.btnHeater.setTag("0");
                            MainActivity.this.devices.terminal.control.btnHeater.setAlpha(1.0f);
                            MainActivity.this.devices.terminal.control.btnHeater.setClickable(true);
                            if (MainActivity.this.devices.terminal.control.btnPump != null) {
                                MainActivity.this.devices.terminal.control.btnPump.setAlpha(1.0f);
                                MainActivity.this.devices.terminal.control.btnPump.setClickable(true);
                            }
                            if (MainActivity.this.devices.terminal.control.btnVentilation != null) {
                                MainActivity.this.devices.terminal.control.btnVentilation.setAlpha(1.0f);
                                MainActivity.this.devices.terminal.control.btnVentilation.setClickable(true);
                            }
                        } else if ("0".equals(MainActivity.this.devices.terminal.control.btnHeater.getTag())) {
                            MainActivity.this.devices.terminal.control.btnHeater.setBackgroundResource(R.drawable.new_active_heating_btn);
                            Control.isHeatingSocketCommandCanBeSent = true;
                            Control.isCirculationSocketCommandCanBeSent = false;
                            MainActivity.this.devices.terminal.control.btnHeater.setTag("1");
                            MainActivity.this.devices.terminal.control.btnHeater.setAlpha(1.0f);
                            MainActivity.this.devices.terminal.control.btnHeater.setClickable(true);
                            if (MainActivity.this.devices.terminal.control.btnPump != null) {
                                MainActivity.this.devices.terminal.control.btnPump.setAlpha(0.3f);
                                MainActivity.this.devices.terminal.control.btnPump.setClickable(false);
                            }
                            if (MainActivity.this.devices.terminal.control.btnVentilation != null) {
                                MainActivity.this.devices.terminal.control.btnVentilation.setAlpha(0.3f);
                                MainActivity.this.devices.terminal.control.btnVentilation.setClickable(false);
                            }
                        }
                    }
                    if (MainActivity.this.isDragonflyCirculation) {
                        if (!MainActivity.this.isDragonflyPump || MainActivity.this.devices.terminal.control.btnPump == null) {
                            z = false;
                        } else {
                            if ("1".equals(MainActivity.this.devices.terminal.control.btnPump.getTag())) {
                                MainActivity.this.devices.terminal.control.btnPump.setBackgroundResource(R.drawable.new_inactive_pump_btn);
                                MainActivity.this.devices.terminal.control.btnPump.setTag("0");
                                MainActivity.this.devices.terminal.control.btnPump.setAlpha(1.0f);
                                MainActivity.this.devices.terminal.control.btnPump.setClickable(true);
                            } else if ("0".equals(MainActivity.this.devices.terminal.control.btnPump.getTag())) {
                                MainActivity.this.devices.terminal.control.btnPump.setBackgroundResource(R.drawable.new_active_pump_btn);
                                MainActivity.this.devices.terminal.control.btnPump.setTag("1");
                                MainActivity.this.devices.terminal.control.btnPump.setAlpha(1.0f);
                                MainActivity.this.devices.terminal.control.btnPump.setClickable(true);
                                z = true;
                            }
                            z = false;
                        }
                        if (MainActivity.this.isDragonflyVentilation && MainActivity.this.devices.terminal.control.btnVentilation != null) {
                            if ("1".equals(MainActivity.this.devices.terminal.control.btnVentilation.getTag())) {
                                MainActivity.this.devices.terminal.control.btnVentilation.setTag("0");
                                MainActivity.this.devices.terminal.control.btnVentilation.setBackgroundResource(R.drawable.new_inactive_ventilation_btn);
                                MainActivity.this.devices.terminal.control.btnVentilation.setAlpha(1.0f);
                                MainActivity.this.devices.terminal.control.btnVentilation.setClickable(true);
                            } else if ("0".equals(MainActivity.this.devices.terminal.control.btnVentilation.getTag())) {
                                MainActivity.this.devices.terminal.control.btnVentilation.setBackgroundResource(R.drawable.new_active_ventilation_btn);
                                MainActivity.this.devices.terminal.control.btnVentilation.setTag("1");
                                MainActivity.this.devices.terminal.control.btnVentilation.setAlpha(1.0f);
                                MainActivity.this.devices.terminal.control.btnVentilation.setClickable(true);
                                z = true;
                            }
                        }
                        Control.isCirculationSocketCommandCanBeSent = true;
                        Control.isHeatingSocketCommandCanBeSent = !z;
                        if (MainActivity.this.devices.terminal.control.btnHeater != null) {
                            MainActivity.this.devices.terminal.control.btnHeater.setAlpha(z ? 0.3f : 1.0f);
                            MainActivity.this.devices.terminal.control.btnHeater.setClickable(!z);
                        }
                        MainActivity.this.isDragonflyPump = false;
                        MainActivity.this.isDragonflyVentilation = false;
                    }
                }
                Log.i(MainActivity.TAG, "countDownTimer finish...");
            }
        }.start();
        this.isTimerRunning = true;
    }

    public void handlerBle401() {
        MainActivity mainActivity;
        if (Control.serverAuthHeadTokenWithFKCode == 200 || !this.isFixBle401) {
            return;
        }
        if (getSharedPreferences("user", 0).getBoolean(Preferences.KEY_BLE_DEVICE, false)) {
            mainActivity = this;
            new HelperHttp(mainActivity, "", "", "", null).headTokenWithFkRequest401(URL.HEAD_TOKEN);
            Log.i(TAG, "handlerBle401");
        } else {
            mainActivity = this;
        }
        mainActivity.isFixBle401 = false;
    }

    /* JADX WARN: Code duplicated, block: B:78:0x0179  */
    public void parsingGetHeaterInfoBle(String str) {
        JSONObject jSONObject = null;
        try {
            JSONObject jSONObject2 = new JSONObject(str);
            try {
                Log.i(TAG, "parsingGetHeaterInfoBle: " + str);
                HeaterInfo heaterInfo = new HeaterInfo();
                byte b = 0;
                SharedPreferences sharedPreferences = getSharedPreferences("user", 0);
                if (jSONObject2.has("product") && !jSONObject2.isNull("product")) {
                    heaterInfo.product = jSONObject2.getString("product");
                }
                if (jSONObject2.has("product_type") && !jSONObject2.isNull("product_type")) {
                    heaterInfo.productType = jSONObject2.getString("product_type");
                }
                if (jSONObject2.has("heater_type") && !jSONObject2.isNull("heater_type")) {
                    heaterInfo.heaterType = jSONObject2.getString("heater_type");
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
                SharedPreferences sharedPreferences2 = getSharedPreferences(getSharedPreferences(Terminal.APP_PREFERENCES, 0).getString(Preferences.KEY_SELECTED_DEVICE, Control.globalSelectedIdDevice), 0);
                String str2 = "";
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
                boolean z = sharedPreferences.getBoolean(Preferences.KEY_HAS_SAVED_CONNECTION, false);
                boolean z2 = sharedPreferences.getBoolean(Preferences.KEY_SET_HEATER_INSTALLATION_FORM_FINISHED, false);
                if (z && z2) {
                    String string = sharedPreferences2.getString(Preferences.KEY_SAVED_SPACE_NUMBER, "");
                    String string2 = sharedPreferences2.getString(Preferences.KEY_SAVED_BOAT_NUMBER, "");
                    if (strOptString == JSONObject.NULL || jSONObject2.isNull("installation")) {
                        str2 = Objects.equals(heaterInfo.productType, "") ? heaterInfo.product : heaterInfo.productType;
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
                            str2 = heaterInfo.vehicleMark + " " + heaterInfo.vehicleModel;
                        } else if (b == 1) {
                            str2 = getResources().getString(R.string.installation_type_value_boat) + " " + string2;
                        } else if (b == 2) {
                            str2 = getResources().getString(R.string.installation_type_value_space) + " " + string;
                        }
                    }
                    if (!str2.isEmpty()) {
                        ((TextView) findViewById(R.id.control_obj_name)).setText(str2);
                        Devices devices = this.devices;
                        if (devices != null && devices.listDrawerPosition >= 0 && this.devices.listDrawerPosition < this.devices.listDrawer.size()) {
                            this.devices.listDrawer.get(this.devices.listDrawerPosition).name = str2;
                            this.devices.saveNameDevice();
                            if (this.devices.listDrawer.get(this.devices.listDrawerPosition).isOnlineBle || this.devices.listDrawer.get(this.devices.listDrawerPosition).isOnlineWeb) {
                                this.devices.setTextNameDeviceOnlineBle();
                            }
                        }
                    }
                }
                SharedPreferences.Editor editorEdit = sharedPreferences2.edit();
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
                editorEdit.apply();
            } catch (Exception e) {
                e = e;
                jSONObject = jSONObject2;
                e.printStackTrace();
                if (jSONObject == null) {
                    Log.i(TAG, "parsingGetHeaterInfoBle, формат JSON не соответствует");
                    return;
                }
                Log.e(TAG, "parsingGetHeaterInfoBle, exception: " + e);
            }
        } catch (Exception e2) {
            e = e2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleDragonflyFinishedSession() {
        SharedPreferences.Editor editorEdit = getSharedPreferences("user", 0).edit();
        editorEdit.putBoolean(Preferences.KEY_HAS_SESSION_DELETED, true);
        editorEdit.apply();
        Devices devices = this.devices;
        if (devices == null || devices.mDrawerList == null || this.devices.mDrawerList.getAdapter() == null) {
            return;
        }
        if (this.devices.mDrawerList.getAdapter().getItemCount() > 2) {
            View viewFindViewById = findViewById(R.id.relative_main);
            if (viewFindViewById != null) {
                viewFindViewById.setVisibility(8);
            }
            View viewFindViewById2 = findViewById(R.id.linear_devices);
            if (viewFindViewById2 != null) {
                viewFindViewById2.setVisibility(0);
                TextView textView = this.textDevicesBack;
                if (textView != null && this.leftBackChevron != null) {
                    textView.setVisibility(8);
                    this.leftBackChevron.setVisibility(8);
                }
            }
            int i = getSharedPreferences(Terminal.APP_PREFERENCES, 0).getInt(Preferences.KEY_PRIORITY_POSITION, -1);
            if (i != -1) {
                this.devices.deleteDevice(i);
            }
            viewMainBottomSheetDialog(getSupportFragmentManager(), new DragonflyMultipleConnectionsSessionFinished(), "DragonflyMultipleConnectionsSessionFinished");
            return;
        }
        View viewFindViewById3 = findViewById(R.id.relative_main);
        if (viewFindViewById3 != null) {
            viewFindViewById3.setVisibility(8);
        }
        View viewFindViewById4 = findViewById(R.id.linear_devices);
        if (viewFindViewById4 != null) {
            viewFindViewById4.setVisibility(0);
            TextView textView2 = this.textDevicesBack;
            if (textView2 != null && this.leftBackChevron != null) {
                textView2.setVisibility(8);
                this.leftBackChevron.setVisibility(8);
            }
        }
        int i2 = getSharedPreferences(Terminal.APP_PREFERENCES, 0).getInt(Preferences.KEY_PRIORITY_POSITION, -1);
        if (i2 != -1) {
            this.devices.deleteDevice(i2);
        }
        viewMainBottomSheetDialog(getSupportFragmentManager(), new DragonflySingleConnectionSessionFinished(), "DragonflySingleConnectionSessionFinished");
    }

    public void viewMainBottomSheetDialog(final FragmentManager fragmentManager, final DialogFragment dialogFragment, final String str) {
        if (fragmentManager == null || dialogFragment == null) {
            return;
        }
        try {
            if (fragmentManager.isDestroyed()) {
                return;
            }
            if (fragmentManager.isStateSaved()) {
                new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.ddinform.advers.MainActivity$$ExternalSyntheticLambda32
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.m271x6b403e6d(fragmentManager, dialogFragment, str);
                    }
                });
                return;
            }
            Fragment fragmentFindFragmentByTag = fragmentManager.findFragmentByTag(str);
            if (fragmentFindFragmentByTag == null || !fragmentFindFragmentByTag.isAdded()) {
                FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager.beginTransaction();
                Fragment fragmentFindFragmentByTag2 = fragmentManager.findFragmentByTag(str);
                if (fragmentFindFragmentByTag2 != null) {
                    fragmentTransactionBeginTransaction.remove(fragmentFindFragmentByTag2);
                }
                fragmentTransactionBeginTransaction.addToBackStack(null);
                dialogFragment.show(fragmentTransactionBeginTransaction, str);
            }
        } catch (Exception e) {
            Log.e("DialogUtils", "Error showing dialog: " + e.getMessage());
        }
    }

    /* JADX INFO: renamed from: lambda$viewMainBottomSheetDialog$31$com-ddinform-advers-MainActivity, reason: not valid java name */
    /* synthetic */ void m271x6b403e6d(FragmentManager fragmentManager, DialogFragment dialogFragment, String str) {
        if (fragmentManager.isDestroyed() || fragmentManager.isStateSaved()) {
            return;
        }
        viewMainBottomSheetDialog(fragmentManager, dialogFragment, str);
    }

    public void checkPermissions() {
        int iCheckSelfPermission = ActivityCompat.checkSelfPermission(this, "android.permission.BLUETOOTH_SCAN");
        int iCheckSelfPermission2 = ActivityCompat.checkSelfPermission(this, "android.permission.BLUETOOTH_CONNECT");
        int iCheckSelfPermission3 = ActivityCompat.checkSelfPermission(this, "android.permission.ACCESS_FINE_LOCATION");
        if (iCheckSelfPermission != 0) {
            ActivityCompat.requestPermissions(this, PERMISSIONS_LOCATION, 1);
        } else if (iCheckSelfPermission2 != 0) {
            ActivityCompat.requestPermissions(this, PERMISSIONS_LOCATION, 1);
        } else if (iCheckSelfPermission3 != 0) {
            ActivityCompat.requestPermissions(this, PERMISSIONS_LOCATION, 1);
        }
    }

    private void checkBluetoothConnection() {
        BluetoothAdapter bluetoothAdapter = this.bluetoothAdapter;
        if (bluetoothAdapter != null && bluetoothAdapter.isEnabled()) {
            View viewFindViewById = findViewById(R.id.relative_main);
            View viewFindViewById2 = findViewById(R.id.linear_devices);
            View viewFindViewById3 = findViewById(R.id.layout_no_ble_connection);
            if (viewFindViewById == null || viewFindViewById2 == null || viewFindViewById3 == null) {
                return;
            }
            Control.isShowDevicesListOnceOffline = true;
            recreateMainActivity();
            return;
        }
        Toast.makeText(this, R.string.auth_no_ble_again, 0).show();
    }

    public void setActiveControlView(boolean z) {
        if (Control.stage == 4) {
            this.devices.terminal.control.btnHeater.setAlpha(0.4f);
            this.devices.terminal.control.btnPump.setAlpha(0.4f);
            this.devices.terminal.control.btnVentilation.setAlpha(0.4f);
            TextView textView = this.heatingText;
            if (textView != null) {
                textView.setAlpha(0.4f);
            }
            TextView textView2 = this.heatingTextSimple;
            if (textView2 != null) {
                textView2.setAlpha(0.4f);
            }
            TextView textView3 = this.pumpText;
            if (textView3 != null) {
                textView3.setAlpha(0.4f);
            }
            TextView textView4 = this.pumpTextSimple;
            if (textView4 != null) {
                textView4.setAlpha(0.4f);
            }
            TextView textView5 = this.ventText;
            if (textView5 != null) {
                textView5.setAlpha(0.4f);
            }
            TextView textView6 = this.ventTextSimple;
            if (textView6 != null) {
                textView6.setAlpha(0.4f);
                return;
            }
            return;
        }
        if (z) {
            this.devices.terminal.control.btnHeater.setAlpha(0.4f);
            this.devices.terminal.control.btnPump.setAlpha(0.4f);
            this.devices.terminal.control.btnVentilation.setAlpha(0.4f);
            this.seekBar.setAlpha(0.4f);
            TextView textView7 = this.heatingText;
            if (textView7 != null) {
                textView7.setAlpha(0.4f);
            }
            TextView textView8 = this.heatingTextSimple;
            if (textView8 != null) {
                textView8.setAlpha(0.4f);
            }
            TextView textView9 = this.pumpText;
            if (textView9 != null) {
                textView9.setAlpha(0.4f);
            }
            TextView textView10 = this.pumpTextSimple;
            if (textView10 != null) {
                textView10.setAlpha(0.4f);
            }
            TextView textView11 = this.ventText;
            if (textView11 != null) {
                textView11.setAlpha(0.4f);
            }
            TextView textView12 = this.ventTextSimple;
            if (textView12 != null) {
                textView12.setAlpha(0.4f);
                return;
            }
            return;
        }
        this.devices.terminal.control.btnHeater.setAlpha(1.0f);
        this.devices.terminal.control.btnPump.setAlpha(1.0f);
        this.devices.terminal.control.btnVentilation.setAlpha(1.0f);
        this.seekBar.setAlpha(1.0f);
        TextView textView13 = this.heatingText;
        if (textView13 != null) {
            textView13.setAlpha(1.0f);
        }
        TextView textView14 = this.heatingTextSimple;
        if (textView14 != null) {
            textView14.setAlpha(1.0f);
        }
        TextView textView15 = this.pumpText;
        if (textView15 != null) {
            textView15.setAlpha(1.0f);
        }
        TextView textView16 = this.pumpTextSimple;
        if (textView16 != null) {
            textView16.setAlpha(1.0f);
        }
        TextView textView17 = this.ventText;
        if (textView17 != null) {
            textView17.setAlpha(1.0f);
        }
        TextView textView18 = this.ventTextSimple;
        if (textView18 != null) {
            textView18.setAlpha(1.0f);
        }
    }

    private boolean isDeviceOk() {
        boolean z = getSharedPreferences("user", 0).getBoolean(Preferences.KEY_MODEM_DRAGONFLY, false);
        Terminal terminal = this.devices.terminal;
        if (!z ? terminal.ecoServer != null : terminal.dragonflyServer != null) {
            Terminal terminal2 = this.devices.terminal;
            if (!z ? terminal2.ecoServer.idHeater != null : terminal2.dragonflyServer.idHeater != null) {
                if (z || this.devices.terminal.ecoServer.idHeater.length() >= 11) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isNewEcoModem() {
        if (this.devices.listDrawerPosition >= 0 && this.devices.listDrawerPosition < this.devices.listDrawer.size() && this.devices.listDrawer.get(this.devices.listDrawerPosition).modemVersion != null) {
            try {
                String[] strArrSplit = this.devices.listDrawer.get(this.devices.listDrawerPosition).modemVersion.split("\\.");
                int length = strArrSplit.length;
                int[] iArr = new int[length];
                for (int i = 0; i < strArrSplit.length; i++) {
                    iArr[i] = Integer.parseInt(strArrSplit[i]);
                }
                if (length >= 4 && iArr[0] == 2 && iArr[1] == 0 && iArr[2] == 2 && iArr[3] >= 15) {
                    return true;
                }
            } catch (NumberFormatException e) {
                System.out.println("NumberFormatException: " + e.getMessage());
            }
        }
        return false;
    }

    private String timeToString(int i, int i2) {
        if (!Control.is12H) {
            return String.format(getString(R.string.timerTime), Integer.valueOf(i), Integer.valueOf(i2));
        }
        if (i > 12) {
            return String.format(getString(R.string.timerTime), Integer.valueOf(i - 12), Integer.valueOf(i2)) + "pm";
        }
        return String.format(getString(R.string.timerTime), Integer.valueOf(i), Integer.valueOf(i2)) + "am";
    }

    private int dpToPx(float f) {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        return (int) ((f * displayMetrics.density) + 0.5f);
    }

    private int pxToDp(float f) {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        return (int) ((f / displayMetrics.density) + 0.5f);
    }

    private int getScreenHeight() {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        return displayMetrics.heightPixels;
    }

    private int getScreenWidth() {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        return displayMetrics.widthPixels;
    }

    private static class DrawerItemClickListener implements AdapterView.OnItemClickListener {
        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
        }

        private DrawerItemClickListener() {
        }
    }

    private static class DrawerItemLongClickListener implements AdapterView.OnItemLongClickListener {
        @Override // android.widget.AdapterView.OnItemLongClickListener
        public boolean onItemLongClick(AdapterView<?> adapterView, View view, int i, long j) {
            return true;
        }

        private DrawerItemLongClickListener() {
        }
    }

    public void hideFragment(Fragment fragment) {
        FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
        fragmentTransactionBeginTransaction.setCustomAnimations(android.R.animator.fade_in, android.R.animator.fade_out);
        fragmentTransactionBeginTransaction.hide(fragment);
        Log.d("Shown", "Hide");
        fragmentTransactionBeginTransaction.commit();
    }

    public void recreateMainActivity() {
        this.isRecreating = true;
        restartActivitySafely();
    }

    private void restartActivitySafely() {
        recreate();
    }

    public void changeDeviceConnection() {
        this.isRecreating = true;
        restartActivitySafely();
    }

    @Override // android.app.Activity
    public void onSaveInstanceState(Bundle bundle, PersistableBundle persistableBundle) {
        super.onSaveInstanceState(bundle, persistableBundle);
    }

    @Override // android.app.Activity
    protected void onRestoreInstanceState(Bundle bundle) {
        super.onRestoreInstanceState(bundle);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        Log.i(TAG, "on_start...");
        isAction = true;
        SharedPreferences.Editor editorEdit = getApplicationContext().getSharedPreferences("user", 0).edit();
        editorEdit.putBoolean(Preferences.KEY_ADDING_DRAGONFLY, false);
        editorEdit.putBoolean(Preferences.KEY_ADDING_ECO, false);
        editorEdit.apply();
        this.devices.on_start();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        isAction = false;
        SharedPreferences.Editor editorEdit = getApplicationContext().getSharedPreferences("user", 0).edit();
        editorEdit.putBoolean(Preferences.KEY_ADDING_DRAGONFLY, false);
        editorEdit.putBoolean(Preferences.KEY_ADDING_ECO, false);
        editorEdit.apply();
        this.devices.on_stop();
        Devices devices = this.devices;
        if (devices != null && devices.numberedAdapter != null) {
            this.devices.numberedAdapter.stateDeleted = false;
            this.devices.numberedAdapter.setStateDeleted();
        }
        Log.i(TAG, "on_stop");
        synchronized (this.timerLock) {
            this.isAnyTimerRunning = false;
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        Devices devices;
        Devices devices2;
        super.onResume();
        Control.isDragonFlyTimersCheckInProgress = false;
        Control.isSuccessGetStateTimers = false;
        Log.i(TAG, "on_resume");
        isAction = true;
        if (this.hasLeftMainScreen) {
            Control.needsFullStageRedraw = true;
        }
        Devices devices3 = this.devices;
        if (devices3 != null) {
            devices3.on_resume();
        }
        if (this.hasLeftMainScreen && (devices2 = this.devices) != null && devices2.webSocketManager != null) {
            new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.ddinform.advers.MainActivity$$ExternalSyntheticLambda22
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m261lambda$onResume$32$comddinformadversMainActivity();
                }
            }, 800L);
        }
        Devices devices4 = this.devices;
        if (devices4 != null && devices4.terminal != null && this.devices.terminal.control != null && this.devices.terminal.control.bleTimerManager != null) {
            this.devices.terminal.control.bleTimerManager.onResume();
        }
        if (!getSharedPreferences("user", 0).getBoolean(Preferences.KEY_MODEM_DRAGONFLY, false) || (devices = this.devices) == null || devices.terminal == null || this.devices.terminal.dragonflyServer == null) {
            return;
        }
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.ddinform.advers.MainActivity$$ExternalSyntheticLambda30
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m262lambda$onResume$33$comddinformadversMainActivity();
            }
        }, 1000L);
    }

    /* JADX INFO: renamed from: lambda$onResume$32$com-ddinform-advers-MainActivity, reason: not valid java name */
    /* synthetic */ void m261lambda$onResume$32$comddinformadversMainActivity() {
        Devices devices = this.devices;
        if (devices == null || devices.webSocketManager == null) {
            return;
        }
        this.devices.webSocketManager.requestCurrentState();
    }

    /* JADX INFO: renamed from: lambda$onResume$33$com-ddinform-advers-MainActivity, reason: not valid java name */
    /* synthetic */ void m262lambda$onResume$33$comddinformadversMainActivity() {
        try {
            Devices devices = this.devices;
            if (devices == null || devices.terminal == null || this.devices.terminal.dragonflyServer == null) {
                return;
            }
            Log.d(TAG, "onResume: requesting getSettings for fresh data");
            this.devices.terminal.dragonflyServer.getSettings(TAG);
        } catch (Exception e) {
            Log.e(TAG, "onResume getSettings error: " + e.getMessage());
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        isAction = false;
        this.hasLeftMainScreen = true;
        Log.i(TAG, "on_pause");
        Devices devices = this.devices;
        if (devices != null && devices.webSocketManager != null) {
            this.devices.webSocketManager.cleanup();
            Log.i(TAG, "Таймер остановлен в onPause");
        }
        Devices devices2 = this.devices;
        if (devices2 != null && devices2.terminal != null && this.devices.terminal.control != null && this.devices.terminal.control.bleTimerManager != null) {
            this.devices.terminal.control.bleTimerManager.onPause();
        }
        Devices devices3 = this.devices;
        if (devices3 != null) {
            devices3.on_pause();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity
    public boolean onSupportNavigateUp() {
        onBackPressed();
        return true;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        Devices devices = this.devices;
        if (devices != null && devices.webSocketManager != null) {
            this.devices.webSocketManager.disconnectAndCleanup();
        }
        Devices devices2 = this.devices;
        if (devices2 != null && devices2.terminal != null && this.devices.terminal.control != null && this.devices.terminal.control.bleTimerManager != null) {
            this.devices.terminal.control.bleTimerManager.onDestroy();
        }
        super.onDestroy();
        Log.i(TAG, "on_destroy");
        Devices devices3 = this.devices;
        if (devices3 != null) {
            devices3.close();
        }
        BroadcastReceiver broadcastReceiver = this.br;
        if (broadcastReceiver != null) {
            try {
                unregisterReceiver(broadcastReceiver);
            } catch (IllegalArgumentException e) {
                Log.w(TAG, "br already unregistered or was never registered", e);
            }
        }
        BroadcastReceiver broadcastReceiver2 = this.bluetoothReceiver;
        if (broadcastReceiver2 != null) {
            try {
                unregisterReceiver(broadcastReceiver2);
            } catch (IllegalArgumentException e2) {
                Log.w(TAG, "bluetoothReceiver already unregistered", e2);
            }
        }
        BroadcastReceiver broadcastReceiver3 = this.broad_rec;
        if (broadcastReceiver3 != null) {
            try {
                unregisterReceiver(broadcastReceiver3);
            } catch (IllegalArgumentException e3) {
                Log.w(TAG, "broad_rec already unregistered", e3);
            }
        }
        Timer timer = this.mTimerTest;
        if (timer != null) {
            timer.cancel();
        }
        CountDownTimer countDownTimer = this.countDownTimer;
        if (countDownTimer != null) {
            countDownTimer.cancel();
            this.countDownTimer = null;
        }
        Timer timer2 = this.mTimerWaitGetPhones;
        if (timer2 != null) {
            timer2.cancel();
            this.mTimerWaitGetPhones = null;
        }
        Timer timer3 = this.mTimerWaitGetTimers;
        if (timer3 != null) {
            timer3.cancel();
            this.mTimerWaitGetTimers = null;
        }
        Timer timer4 = this.mTimerWaitGetSettings;
        if (timer4 != null) {
            timer4.cancel();
            this.mTimerWaitGetSettings = null;
        }
        if (!this.isRecreating) {
            Control.isMobileOnline = false;
            SharedPreferences sharedPreferences = getSharedPreferences("user", 0);
            boolean z = sharedPreferences.getBoolean(Preferences.KEY_MODEM_DRAGONFLY, false);
            boolean z2 = sharedPreferences.getBoolean(Preferences.KEY_SET_HEATER_INSTALLATION_START_SOCKET, false);
            if (z && z2 && ExecutionManager.canExecute()) {
                new HelperHttp(getApplicationContext(), Intents.MAIN_BROADCAST_ACTION, Intents.MAIN_BROADCAST_ACTION, Intents.MAIN_BROADCAST_ACTION, null).headMobileOnline(URL.ONLINE);
            }
        }
        synchronized (this.timerLock) {
            this.isAnyTimerRunning = false;
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        Devices devices;
        SharedPreferences sharedPreferences = getSharedPreferences("user", 0);
        boolean z = sharedPreferences.getBoolean(Preferences.KEY_HAS_SAVED_CONNECTION, false);
        boolean z2 = sharedPreferences.getBoolean(Preferences.KEY_IS_LET_SHOW_MAIN_SCREEN, false);
        View viewFindViewById = findViewById(R.id.relative_main);
        View viewFindViewById2 = findViewById(R.id.linear_devices);
        if (viewFindViewById2 == null || viewFindViewById == null) {
            return;
        }
        if (viewFindViewById2.getVisibility() == 0) {
            if (sharedPreferences.getBoolean(Preferences.KEY_HAS_SESSION_DELETED, false)) {
                return;
            }
            boolean z3 = sharedPreferences.getBoolean(Preferences.KEY_MODEM_ECO_DEVICE, false);
            if (!z2) {
                if (!z) {
                    startActivity(new Intent(this, (Class<?>) SelectionDeviceActivity.class));
                    return;
                }
                Devices devices2 = this.devices;
                if (devices2 == null || devices2.mDrawerList == null || this.devices.mDrawerList.getAdapter() == null) {
                    return;
                }
                Log.i(TAG, "CAN BACK MYMYM: " + this.devices.mDrawerList.getAdapter().getItemCount());
                if (this.devices.mDrawerList.getAdapter().getItemCount() >= 2) {
                    startActivity(new Intent(this, (Class<?>) SelectionDeviceActivity.class));
                    SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                    editorEdit.putBoolean(Preferences.KEY_IS_LET_SHOW_MAIN_SCREEN, true);
                    editorEdit.apply();
                    return;
                }
                return;
            }
            if (!z) {
                startActivity(new Intent(this, (Class<?>) SelectionDeviceActivity.class));
                return;
            }
            Devices devices3 = this.devices;
            if (devices3 != null) {
                devices3.isShowListDevices = false;
                this.devices.isSearchNewDevice = false;
                this.devices.stopScan();
            }
            if (viewFindViewById != null) {
                viewFindViewById.setVisibility(0);
            }
            if (viewFindViewById2 != null) {
                viewFindViewById2.setVisibility(8);
                TextView textView = this.textDevicesBack;
                if (textView != null && this.leftBackChevron != null) {
                    textView.setVisibility(8);
                    this.leftBackChevron.setVisibility(8);
                }
            }
            if (!z3) {
                TextView textView2 = (TextView) findViewById(R.id.devices_edit);
                if (textView2.getVisibility() == 0) {
                    textView2.setVisibility(8);
                }
            }
            if (!z3 && (devices = this.devices) != null && devices.numberedAdapter != null) {
                this.devices.numberedAdapter.stateDeleted = false;
                this.devices.numberedAdapter.setStateDeleted();
            }
            View viewFindViewById3 = findViewById(R.id.layout_splash_screen);
            if (viewFindViewById3 == null || z3 || viewFindViewById3 == null) {
                return;
            }
            viewFindViewById3.setVisibility(8);
            return;
        }
        moveTaskToBack(true);
    }

    private boolean safeLaunch(ActivityResultLauncher<Intent> activityResultLauncher, Intent intent) {
        if (activityResultLauncher != null && !isFinishing() && !isDestroyed()) {
            try {
                activityResultLauncher.launch(intent);
                return true;
            } catch (IllegalStateException e) {
                Log.e(TAG, "Cannot launch activity: " + e.getMessage());
            }
        }
        return false;
    }
}

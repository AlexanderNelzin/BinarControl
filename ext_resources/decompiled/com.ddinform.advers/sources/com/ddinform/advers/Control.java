package com.ddinform.advers;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.ItemTouchHelper;
import com.ddinform.advers.bluetooth.BleTimerManager;
import com.ddinform.advers.bluetooth.Devices;
import com.ddinform.advers.bluetooth.Terminal;
import com.ddinform.advers.utils.domain.Intents;
import com.ddinform.advers.utils.domain.Preferences;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.Timer;
import java.util.TimerTask;

/* JADX INFO: loaded from: classes.dex */
public class Control {
    public static final int GET_STATE_ERROR = -1;
    public static final int GET_STATE_OK = 1;
    public static final int GET_STATE_WAIT = 0;
    public static final int MODE_AIR = 5;
    public static final int MODE_BLOCK = 7;
    public static final int MODE_BLOWING = 12;
    public static final int MODE_HEATING = 14;
    public static final int MODE_IGNITION = 13;
    public static final int MODE_PUMP = 10;
    public static final int MODE_REFILL = 6;
    public static final int MODE_START = 2;
    public static final int MODE_STOP = 4;
    public static final int MODE_WAIT = 1;
    public static final int MODE_WAITING = 11;
    public static final int MODE_WORK = 3;
    public static final int MODE_WORK_ECO = 9;
    private static final String TAG = "Control";
    public static String annotationAirCirculationWait = "Если эта настройка включена, то при переходе изделия в ждущий режим, то работа вентилятора продолжится.\n\nВ ждущем режиме изделие прекращает нагрев, но полной остановки не происходит. Когда температура воздуха снижается ниже установленной на 3С, отопитель возобновляет нагрев.";
    public static String annotationAirMode = "Работа воздушного отопителя может осуществляться по мощности или по датчику температуры.\nЕсли включен режим работы по мощности, то воздушный отопитель будет работать на заданной мощности.\nЕсли выбран режим работы по датчику температуры, то отопитель будет работать до достижения заданной температуры, а затем перейдёт в ждущий режим.\n\nВ ждущем режиме отопитель прекращает нагрев, но полной остановки не происходит. Когда температура воздуха снижается ниже установленной на 3С, отопитель возобновляет нагрев.";
    public static String annotationCirculationEngine = "Этой настройкой можно активировать автоматическое включение помпы совместно с запуском двигателя. Работа помпы обеспечивает дополнительную циркуляцию жидкости во время работы двигателя автомобиля. Она выключится после остановки двигателя.";
    public static String annotationDescription = null;
    public static String annotationEngineStart = "Эта настройка позволяет выбрать способ определения состояния двигателя для работы изделия в режиме догревателя.\nФункция определения по проводу активна при наличии провода на изделии, подключаемого к замку зажигания. Состояние двигателя определяется по напряжению на нём.\nФункция определения по напряжению - изделие будет ориентироваться на напряжение бортовой сети.";
    public static String annotationExternalStart = "Данная функция активна, если провод внешнего запуска изделия подключён к устройству управления. Позволяет управлять запуском нагревателя с помощью внешнего сигнала (например, клавиша с фиксацией или без фиксации, дополнительный выход охранной сигнализации).";
    public static String annotationFurnaceOn = "Данная функция активна при установленном реле отопителя салона (см. руководство по эксплуатации изделий, имеющих такую функцию). Отопление салона включает вентилятор отопителя салона, который обеспечивает распределение тепла по салону автомобиля..";
    public static String annotationFurnaceTemp = "Это заданная температура для включения отопителя салона.";
    public static String annotationPreheaterMode = "В этом режиме работы изделие запускается с двигателем автомобиля.\nЕсли этот режим включен, то он может быть автоматическим или ручным.\nПри автоматическом режиме догревателя изделие включается, как только включается двигатель. При остановке двигателя изделие автоматически выключается. Если изделие было включено, а затем был запущен двигатель, то режим работы переключится с подогреватель на догреватель.\nПри ручном режиме догревателя изделие не запускается автоматически с запуском двигателя, оно включится только при ручном запуске. Если изделие было включено до запуска двигателя, то оно продолжит работу в режиме догревателя.";
    public static String annotationPreheaterTemp = "Это значение температуры жидкости, при достижении которой изделие переходит в ждущий режим.\n\nВ ждущем режиме изделие прекращает нагрев, но полной остановки не происходит. Когда температура жидкости снижается ниже установленной на 18С, изделие возобновляет нагрев.";
    public static String annotationText = null;
    public static String annotationWarmupCirculationWait = "Эта настройка позволяет поддерживать циркуляцию жидкости, когда изделие находится в ждущем режиме. После перехода догревателя в ждущий режим, нагрев прекращается, но работа помпы продолжится.\n\nВ ждущем режиме прекращается нагрев, но полной остановки не происходит. Когда температура жидкости снижается ниже установленной на 18С, изделие возобновляет нагрев.";
    public static String annotationWarmupTemp = "Это значение температуры жидкости, при достижении которой изделие переходит в ждущий режим.\n\nВ ждущем режиме изделие прекращает нагрев, но полной остановки не происходит. Когда температура жидкости снижается ниже установленной на 18С, изделие возобновляет нагрев.";
    public static String annotationWorkTime = "Этот параметр позволяет настраивать длительность работы изделия. Можно выбрать неограниченное время работы или установить точное время работы (в формате ЧЧ:ММ).\nЕсли выбрано неограниченное время работы, то изделие не выключится, пока не будет остановлено вручную.\nВ случае если с модемом установлен пульт или BLE-адаптер, то это время не будет синхронизировано. Например, если на пульте установлено 04:00, а на модеме - 03:30, то в приложении будет отображено 03:30, вне зависимости от порядка установления значений. Если нагреватель будет запущен с пульта, то он отработает 4 часа, а если с приложения (модема), то 3 часа 30 минут.";
    public static String carBrandName = "";
    public static String carModelName = "";
    public static String connectedBleName = "";
    public static String currentDevice = "";
    public static int currentRSSI = -1;
    public static int dragonFlyTimer1Id = 0;
    public static int dragonFlyTimer2Id = 0;
    public static int dragonFlyTimer3Id = 0;
    public static boolean dragonflyTimer1Friday = false;
    public static boolean dragonflyTimer1Monday = false;
    public static boolean dragonflyTimer1Saturday = false;
    public static boolean dragonflyTimer1Sunday = false;
    public static boolean dragonflyTimer1Thursday = false;
    public static boolean dragonflyTimer1Tuesday = false;
    public static boolean dragonflyTimer1Wednesday = false;
    public static boolean dragonflyTimer2Friday = false;
    public static boolean dragonflyTimer2Monday = false;
    public static boolean dragonflyTimer2Saturday = false;
    public static boolean dragonflyTimer2Sunday = false;
    public static boolean dragonflyTimer2Thursday = false;
    public static boolean dragonflyTimer2Tuesday = false;
    public static boolean dragonflyTimer2Wednesday = false;
    public static boolean dragonflyTimer3Friday = false;
    public static boolean dragonflyTimer3Monday = false;
    public static boolean dragonflyTimer3Saturday = false;
    public static boolean dragonflyTimer3Sunday = false;
    public static boolean dragonflyTimer3Thursday = false;
    public static boolean dragonflyTimer3Tuesday = false;
    public static boolean dragonflyTimer3Wednesday = false;
    public static int ecoMode = 0;
    public static int faultCode = 0;
    public static int getGraphsState = 0;
    public static int getHistoryState = 0;
    public static int getPhonesState = 0;
    public static int getSettingsState = 0;
    public static int getTimersState = 0;
    public static int globalDeviceProtocol = 0;
    public static String globalInstallationHeaterType = "";
    public static String globalInstallationProduct = "";
    public static String globalInstallationProductType = "";
    public static String globalInstallationSerialNumber = "";
    public static String globalInstallationVehicleMark = "";
    public static String globalInstallationVehicleModel = "";
    public static String globalPreheaterMode = "";
    public static String globalPu28AuthKey = "";
    public static String globalSelectedIdDevice = "";
    public static String globalStateEngine = "";
    public static boolean initialCarBrandSelection = true;
    public static boolean initialCarModelSelection = true;
    public static boolean installationFormFinished = false;
    public static boolean is14Tc10Mosfet = false;
    public static boolean is14TcMiniMosfet = false;
    public static boolean isAcceptedPu28Connection = false;
    public static boolean isAddDeviceOnce = true;
    public static boolean isAddingDeviceInSearchBleMode = false;
    public static boolean isBackToCurrentConnectionStage = false;
    public static boolean isBinar10 = false;
    public static boolean isBleCirculationCommandCanBeSent = true;
    public static boolean isBleHeatingCommandCanBeSent = true;
    public static int isChangeManualProgress = 0;
    public static boolean isChangedProfileDevice = false;
    public static boolean isChangedSavedDevice = false;
    public static boolean isChangedSavedDeviceAfterDelete = false;
    public static boolean isCirculationSocketCommandCanBeSent = false;
    public static boolean isCurrentDeviceDeleted = false;
    public static boolean isDisableBackToFinishedSession = false;
    public static boolean isDragonFlyTimersCheckInProgress = false;
    public static boolean isDragonflyOnline = false;
    public static boolean isDragonflyUnlimitedWorkTime = false;
    public static boolean isDragonflyUpdateCancellable = false;
    public static boolean isDragonflyUpdateShow = true;
    public static boolean isEcoOnline = false;
    public static boolean isGetCarModelsOnce = true;
    public static boolean isGetHeaterBleInfo = true;
    public static boolean isGetHeaterDragonFlyInfo = true;
    public static boolean isGetHeaterInfoOnce = true;
    public static boolean isGotDataFromPu28Protocol = false;
    public static boolean isHeaterFormFinished = false;
    public static boolean isHeatingSocketCommandCanBeSent = false;
    public static boolean isHideActiveDeviceInSearchBleMode = true;
    public static boolean isModemConnected = false;
    public static boolean isNoHeaterSerialNumber = false;
    public static boolean isPairingBle = true;
    public static boolean isPlaceholderCarBrand = true;
    public static boolean isPlaceholderCarModel = true;
    public static boolean isPu28Protocol1 = false;
    public static boolean isReadingBleProtocol = false;
    public static boolean isReadingDataFromBleProtocol = false;
    public static boolean isReadingDataFromPu28Protocol = false;
    public static long isReadingDragonflyProtocolTime = 0;
    public static boolean isReadingFkHeaterFromProtocol = false;
    public static boolean isReadingVersionFromProtocol = false;
    public static boolean isReloadModemUpdate = true;
    public static boolean isReloadOnMainScreen = false;
    public static boolean isShowDragonflyModemUpdate = true;
    public static boolean isShowHeaterFormOnce = false;
    public static boolean isStartReadingBleProtocol = false;
    public static boolean isStartSuccessOnce = true;
    public static boolean isWaitingForAcceptBle = false;
    public static long isWritingDragonflyProtocolTime = 0;
    public static volatile boolean needsFullStageRedraw = false;
    public static int stage;
    public static int tempDefined;
    public static int tempPanel;
    public static int timer1Day;
    public static int timer1Hour;
    public static int timer1Minute;
    public static int timer1On;
    public static int timer2Day;
    public static int timer2Hour;
    public static int timer2Minute;
    public static int timer2On;
    public static int timer3Day;
    public static int timer3Hour;
    public static int timer3Minute;
    public static int timer3On;
    public static int timersUnlimited;
    public static int typeDevice;
    public static int workTime;
    public static int workTimeCurrent;
    int _mode;
    int _stage;
    Activity activity;
    public BleTimerManager bleTimerManager;
    private final View btnCentral;
    ImageButton btnEco;
    public ImageButton btnHeater;
    public ImageButton btnPump;
    ImageButton btnRefill;
    ImageButton btnTimer;
    public ImageButton btnVentilation;
    public int countSendedTime;
    public int countUpdateButtonTimers;
    int demoGraphCounter;
    public boolean demoMode;
    int demoStoryCounter;
    public int demoTimer;
    Devices devices;
    private boolean fAnimatedButton;
    ImageView iconCardHeaterStage;
    String idSelectedDevice;
    boolean isBLE;
    boolean isChangeStageMode;
    public boolean isChange_1;
    boolean isDragonflyModem;
    boolean isECO;
    boolean isFirstDemo;
    public boolean isHideFaultCode;
    View layoutEco;
    View layoutPump;
    View layoutPumpSimple;
    View layoutVentilation;
    View layoutVentilationSimple;
    private final TextView mFaultText;
    Timer mTimer;
    private int minuteOld;
    public int oldPosition;
    int oldPower;
    int oldStage;
    int power;
    private int resButton;
    Slider slider;
    TextView stageValue;
    TextView textCardHeaterStage;
    TextView textTemp;
    TextView textTempSimple;
    TextView textTimer;
    TextView textVoltage;
    TextView textVoltageSimple;
    public int timerNoStatus;
    public int viewGradeOld;
    public float voltage;
    public static long[] graphTempAndVoltageShift = {0, 0, 0};
    public static String globalVersionHeater = "-.-.-.-";
    public static String globalVersionPanel = "-.-.-.-";
    public static String globalVersionModem = "-.-.-.-";
    public static boolean isCommandViewControl = false;
    public static boolean showNoGraphGetMessageOnce = true;
    public static boolean showNoStoryGetMessageOnce = true;
    public static boolean showNoStoryMessageOnce = true;
    public static boolean showNoGraphMessageOnce = true;
    public static boolean onBoardingFinished = true;
    public static boolean onClickCloseProfile = false;
    public static boolean onClickCloseTimers = false;
    public static boolean onClickCloseSettings = false;
    public static boolean isProfileClosed = false;
    public static boolean isSettingsClosed = false;
    public static boolean isTimersClosed = false;
    public static boolean isResetSettings = false;
    public static String currentUserPhone = "0";
    public static String userModemVersion = "";
    public static String modemActualVersionECO = "";
    public static String modemActualVersionDragonFly = "";
    public static String modemCurrentVersionFromDB = "";
    public static boolean isForceModemUpdate = false;
    public static boolean alreadyUpdated = false;
    public static boolean isShowModemMessage = false;
    public static boolean showLoading = false;
    public static boolean showAuth = false;
    public static boolean hideAuth = false;
    public static boolean isGoingDragonFlyAuth = false;
    public static boolean isShowDevicesListOnceOffline = true;
    public static boolean globalHeadSessionIsService = false;
    public static String globalHeadSessionToken = "0";
    public static String globalHeadSessionTokenValue = "";
    public static boolean globalHeadSessionDenied = false;
    public static boolean isHideDragonFlyAcceptDialog = false;
    public static boolean isDragonflyCheckButtons = false;
    public static boolean isBleAuthFinished = false;
    public static boolean isAcceptedBLE = false;
    public static boolean isActualBleVersion = false;
    public static boolean isUserApprovedNoActualBleVersion = false;
    public static boolean isDeniedDragonflyConnection = false;
    public static boolean globalOpenAcceptDialogOnce = true;
    public static boolean globalHeadTokenIsService = false;
    public static String globalHeadToken = "0";
    public static String globalHeadTokenValue = "";
    public static String globalAnnotationVersion = "0";
    public static String globalEcoSerialNumber = "";
    public static String globalDragonflySerialNumber = "";
    public static long globalFKModem = 0;
    public static String globalEcoHeaterSerialNumber = "";
    public static String globalBleHeaterSerialNumber = "";
    public static long globalFKHeater = 0;
    public static boolean isShowAcceptBleDialog = true;
    public static boolean isGlobalHeadServiceApproved = false;
    public static String authHeaderValue = "";
    public static boolean isAddNewDevice = false;
    public static boolean firstLoadSettings = true;
    public static boolean isTimersChanged = false;
    public static boolean isSettingsChanged = false;
    public static boolean isProfileChanged = false;
    public static boolean isPhonesChanged = false;
    public static boolean isSliderChanged = false;
    public static boolean isSliderValueManualChanged = false;
    public static boolean isSliderValueManualPlus = false;
    public static boolean isSliderValueManualMinus = false;
    public static boolean isSliderChanging = false;
    public static boolean showLoadProfileToastOnce = true;
    public static boolean showLoadTimersToastOnce = true;
    public static boolean showLoadSettingsToastOnce = true;
    public static boolean showSendProfileToastOnce = true;
    public static boolean showSendTimersToastOnce = true;
    public static boolean showSendSettingsToastOnce = true;
    public static boolean isSuccessSetStateSettings = false;
    public static boolean isSuccessSetStateTimers = false;
    public static boolean isSuccessSetStatePhones = false;
    public static boolean showSuccessSaved = true;
    public static boolean isSuccessGetStateSettings = false;
    public static boolean isSuccessGetStateTimers = false;
    public static boolean isSuccessGetStatePhones = false;
    public static boolean isProfileSuccessOpen = false;
    public static boolean isTimersSuccessOpen = false;
    public static boolean isSettingsSuccessOpen = false;
    public static boolean isHeaterSerialNumberChanged = false;
    public static boolean isModemSerialNumberChangedAndPaired = false;
    public static boolean isDismissedAcceptDragonfly = false;
    public static boolean isRecreatedDragonflyPaired = false;
    public static boolean isRecreatedBlePaired = false;
    public static boolean isRecreateDragonflyAfterInternetResumed = false;
    public static boolean isHideAuthBackground = false;
    public static boolean isNewIdConnection = false;
    public static boolean isGoingAuth = false;
    public static boolean showBleCheckMessage = true;
    public static boolean showAcceptBleDialog = true;
    public static boolean showNoActualPU = true;
    public static boolean isMobileOnline = false;
    public static int serverHeadMobileOnlineCode = 0;
    public static int serverAuthHeadSessionCode = 0;
    public static int serverAuthHeadSessionWithFKCode = 0;
    public static int serverAuthHeadTokenWithFKCode = 0;
    public static int serverAuthHeadTokenCode = 0;
    public static int serverAuthPhoneCode = 0;
    public static int serverAnnotationsCode = 0;
    public static int serverSettingsCode = 0;
    public static int serverResetSettingsCode = 0;
    public static int serverTimersCode = 0;
    public static int serverStoryCode = 0;
    public static int serverGraphCode = 0;
    public static int serverPhonesCode = 0;
    public static int serverFirmwaresCode = 0;
    public static int serverVersionModemCode = 0;
    public static int serverDragonFlyModemUpdateCode = 0;
    public static int serverDragonFlyModemUpdateResultCode = 0;
    public static int serverGetHeaterInfoCode = 0;
    public static int serverGetHeaterFormCode = 0;
    public static int serverPatchHeaterInfoCode = 0;
    public static int serverSocketErrorCode = 0;
    public static boolean isFirstAnnotationsPOST = false;
    public static boolean isFirstSettingsPOST = false;
    public static boolean isFirstTimersPOST = false;
    public static boolean isFirstDragonFlyTimers = false;
    public static boolean isDragonFlyTimersEmpty = false;
    public static boolean isFirstStoryPOST = false;
    public static boolean isFirstGraphPOST = false;
    public static boolean isFirstPhonesPOST = false;
    public static boolean isFirstCurrentStatePOST = false;
    public static boolean isFirstFirmwarePOST = false;
    public static boolean isFirstPairingPOST = false;
    public static boolean isFirstXCSRFPOST = false;
    public static boolean isFirstModemVersionPOST = false;
    public static boolean isSuccessCommand = false;
    public static boolean isSuccessTimersSent = false;
    public static boolean isSuccessSettingsSent = false;
    public static boolean isSuccessPhonesSent = false;
    public static boolean isCheckTimersSet = false;
    public static boolean isCheckSettingsSet = false;
    public static boolean isCheckPhonesSet = false;
    public static boolean globalIsBleTurnOn = false;
    public static boolean globalIsOnlineBle = false;
    public static boolean globalIsOnlineWeb = false;
    public static boolean isSearching = false;
    public static boolean isSearchingBleDevices = true;
    public static boolean isFirstLoadTimeFromServer = false;
    static boolean isLeftTime = true;
    public static boolean isWritingDragonflyAirSettings = false;
    public static boolean isCurrentTime = false;
    public static boolean isSliderTime = true;
    public static boolean isCelsius = true;
    public static boolean isPreheater = true;
    public static boolean isWarmingUp = false;
    static boolean isMini = false;
    public static boolean is12H = false;
    public static int workBy = -1;
    public static int tempAir = -127;
    public static int tempLiq = -127;
    public static String faultName = "";
    public static String faultRecommendation = "";
    public static boolean isFaultHideError = false;
    public static String socketOldStage = "";
    public static boolean isShowHeatingCommandPreloader = false;
    public static boolean isShowCirculationCommandPreloader = false;
    public int[] demoDefined = new int[9];
    final int STORY_POWER_ON = 0;
    final int STORY_START_COMMAND = 1;
    final int STORY_STOP_COMMAND = 2;
    final int STORY_VENTILATION_COMMAND = 3;
    final int STORY_PUMP_COMMAND = 4;
    final int STORY_IGNITION = 5;
    final int STORY_RUNNING = 6;
    final int STORY_STANDBY = 7;
    final int STORY_BLOWING = 8;
    final int STORY_STOP = 9;
    final int STORY_VENTILATION = 10;
    final int STORY_PUMP = 11;
    final int STORY_CHANGE_SETUP = 12;
    final int STORY_FAULT_CODE = 128;

    public static float celToFar(float f) {
        return (f * 1.8f) + 32.0f;
    }

    public static float farToCel(float f) {
        return (f - 32.0f) * 0.5555556f;
    }

    public void viewAsTypeDevice(int i) {
    }

    public Control(Activity activity, int i, String str, Devices devices) {
        this.activity = activity;
        this.idSelectedDevice = str;
        this.devices = devices;
        this.stageValue = (TextView) activity.findViewById(R.id.stage_value);
        SharedPreferences sharedPreferences = activity.getSharedPreferences("user", 0);
        this.isDragonflyModem = sharedPreferences.getBoolean(Preferences.KEY_MODEM_DRAGONFLY, false);
        this.isBLE = sharedPreferences.getBoolean(Preferences.KEY_BLE_DEVICE, false);
        this.isECO = sharedPreferences.getBoolean(Preferences.KEY_MODEM_ECO_DEVICE, false);
        if (this.isBLE) {
            this.bleTimerManager = new BleTimerManager(activity, devices);
        }
        this.btnCentral = activity.findViewById(R.id.btn_central);
        this.mFaultText = (TextView) activity.findViewById(R.id.faultText);
        this.btnTimer = (ImageButton) activity.findViewById(R.id.btn_timer);
        this.btnVentilation = (ImageButton) activity.findViewById(R.id.btn_ventilation);
        this.btnRefill = (ImageButton) activity.findViewById(R.id.btn_refill);
        this.layoutVentilation = activity.findViewById(R.id.layout_ventilation);
        this.layoutVentilationSimple = activity.findViewById(R.id.layout_ventilation_simple);
        this.layoutPump = activity.findViewById(R.id.layout_pump);
        this.layoutPumpSimple = activity.findViewById(R.id.layout_pump_simple);
        this.textVoltage = (TextView) activity.findViewById(R.id.txt_stat_2);
        this.textTemp = (TextView) activity.findViewById(R.id.txt_stat_1);
        this.textVoltageSimple = (TextView) activity.findViewById(R.id.txt_stat_2_simple);
        this.textTempSimple = (TextView) activity.findViewById(R.id.txt_stat_1_simple);
        setSimpleView(sharedPreferences.getBoolean("STATE_SIMPLE_THEME", false));
        if (i == -1) {
            setHandler();
        }
        Slider slider = new Slider(activity, devices);
        this.slider = slider;
        slider.createCircularSeekBar();
        this.slider.handler();
        this.slider.reviewGrade();
        this.slider.setPosition();
        viewAsTypeDevice(i);
        this.textCardHeaterStage = (TextView) activity.findViewById(R.id.text_heater_stage);
        this.iconCardHeaterStage = (ImageView) activity.findViewById(R.id.icon_heater_stage);
    }

    public void setSimpleView(boolean z) {
        if (z) {
            this.btnPump = (ImageButton) this.activity.findViewById(R.id.btn_pump_simple);
            this.btnVentilation = (ImageButton) this.activity.findViewById(R.id.btn_ventilation_simple);
            this.btnHeater = (ImageButton) this.activity.findViewById(R.id.btn_heater_simple);
        } else {
            this.btnPump = (ImageButton) this.activity.findViewById(R.id.btn_pump);
            this.btnVentilation = (ImageButton) this.activity.findViewById(R.id.btn_ventilation);
            this.btnHeater = (ImageButton) this.activity.findViewById(R.id.btn_heater);
        }
    }

    public void clear() {
        Timer timer = this.mTimer;
        if (timer != null) {
            this.demoMode = false;
            timer.cancel();
            this.mTimer.purge();
        }
    }

    private void setHandler() {
        Timer timer = this.mTimer;
        if (timer != null) {
            timer.cancel();
            this.mTimer.purge();
        }
        this.minuteOld = -1;
        Timer timer2 = new Timer();
        this.mTimer = timer2;
        timer2.schedule(new TimerTask() { // from class: com.ddinform.advers.Control.1
            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                if (Control.this.timerNoStatus > 0) {
                    Control.this.timerNoStatus--;
                }
                Control.this.onChangeStatus();
                if (Control.this.countSendedTime >= 20 || Control.this.devices == null || Control.this.devices.terminal == null || Terminal.connected != Terminal.Connected.True || Control.isChangedSavedDevice) {
                    return;
                }
                Control.this.sendTime();
            }
        }, 100L, 100L);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v10, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v9 */
    public void viewTimers(SharedPreferences sharedPreferences) {
        String str;
        int iTimersHour;
        int iTimersHour2;
        int iTimersHour3;
        String[] strArr = {this.activity.getString(R.string.setup2_mo), this.activity.getString(R.string.setup2_tu), this.activity.getString(R.string.setup2_we), this.activity.getString(R.string.setup2_th), this.activity.getString(R.string.setup2_fr), this.activity.getString(R.string.setup2_sa), this.activity.getString(R.string.setup2_su)};
        Calendar calendar = Calendar.getInstance();
        int i = calendar.get(7);
        int i2 = i < 2 ? 6 : i - 2;
        int i3 = (calendar.get(11) * 60) + calendar.get(12);
        ?? r3 = 0;
        int i4 = 0;
        while (i4 < 7) {
            String[] strArr2 = new String[3];
            strArr2[r3] = "";
            byte b = 1;
            strArr2[1] = "";
            strArr2[2] = "";
            int i5 = i2 + i4;
            if (i5 >= 7) {
                i5 -= 7;
            }
            byte b2 = -1;
            if (timersWeek(sharedPreferences, r3, i5) && sharedPreferences.getBoolean(Preferences.KEY_TIMER_1_ON, r3)) {
                strArr2[r3] = timeToString(timersHour(sharedPreferences, r3), timersMinute(sharedPreferences, r3));
                iTimersHour = (timersHour(sharedPreferences, r3) * 60) + timersMinute(sharedPreferences, r3);
                if (i4 == 0) {
                    iTimersHour -= i3;
                }
            } else {
                iTimersHour = -1;
            }
            if (timersWeek(sharedPreferences, 1, i5) && sharedPreferences.getBoolean(Preferences.KEY_TIMER_2_ON, r3)) {
                strArr2[1] = timeToString(timersHour(sharedPreferences, 1), timersMinute(sharedPreferences, 1));
                iTimersHour2 = (timersHour(sharedPreferences, 1) * 60) + timersMinute(sharedPreferences, 1);
                if (i4 == 0) {
                    iTimersHour2 -= i3;
                }
            } else {
                iTimersHour2 = -1;
            }
            if (timersWeek(sharedPreferences, 2, i5) && sharedPreferences.getBoolean(Preferences.KEY_TIMER_3_ON, r3)) {
                strArr2[2] = timeToString(timersHour(sharedPreferences, 2), timersMinute(sharedPreferences, 2));
                iTimersHour3 = (timersHour(sharedPreferences, 2) * 60) + timersMinute(sharedPreferences, 2);
                if (i4 == 0) {
                    iTimersHour3 -= i3;
                }
            } else {
                iTimersHour3 = -1;
            }
            if (iTimersHour >= 0 && ((iTimersHour < iTimersHour2 || iTimersHour2 < 0) && (iTimersHour < iTimersHour3 || iTimersHour3 < 0))) {
                b2 = 0;
            }
            if (iTimersHour2 < 0 || ((iTimersHour2 >= iTimersHour && iTimersHour >= 0) || (iTimersHour2 >= iTimersHour3 && iTimersHour3 >= 0))) {
                b = b2;
            }
            if (iTimersHour3 >= 0 && ((iTimersHour3 < iTimersHour || iTimersHour < 0) && (iTimersHour3 < iTimersHour2 || iTimersHour2 < 0))) {
                b = 2;
            }
            if (b >= 0) {
                if (i4 > 0) {
                    str = strArr[i5] + " " + strArr2[b];
                } else {
                    str = strArr2[b];
                }
                Intent intent = new Intent(Intents.MAIN_BROADCAST_ACTION);
                intent.putExtra(Intents.INTENT_TEXT_TIMERS, str);
                this.activity.sendBroadcast(intent);
                Log.i(TAG, "send MainActivity: text_timers");
            }
            i4++;
            r3 = 0;
        }
        str = "--";
        Intent intent2 = new Intent(Intents.MAIN_BROADCAST_ACTION);
        intent2.putExtra(Intents.INTENT_TEXT_TIMERS, str);
        this.activity.sendBroadcast(intent2);
        Log.i(TAG, "send MainActivity: text_timers");
    }

    private boolean timersWeek(SharedPreferences sharedPreferences, int i, int i2) {
        boolean[] zArr = {sharedPreferences.getBoolean(Preferences.KEY_TIMER_1_MONDAY, false), sharedPreferences.getBoolean(Preferences.KEY_TIMER_1_TUESDAY, false), sharedPreferences.getBoolean(Preferences.KEY_TIMER_1_WEDNESDAY, false), sharedPreferences.getBoolean(Preferences.KEY_TIMER_1_THURSDAY, false), sharedPreferences.getBoolean(Preferences.KEY_TIMER_1_FRIDAY, false), sharedPreferences.getBoolean(Preferences.KEY_TIMER_1_SATURDAY, false), sharedPreferences.getBoolean(Preferences.KEY_TIMER_1_SUNDAY, false)};
        if (i == 0) {
            for (int i3 = 0; i3 < 7; i3++) {
                if (zArr[i3]) {
                    if (i2 >= 0 && i2 <= 6) {
                        return zArr[i2];
                    }
                }
            }
            return true;
        }
        boolean[] zArr2 = {sharedPreferences.getBoolean(Preferences.KEY_TIMER_2_MONDAY, false), sharedPreferences.getBoolean(Preferences.KEY_TIMER_2_TUESDAY, false), sharedPreferences.getBoolean(Preferences.KEY_TIMER_2_WEDNESDAY, false), sharedPreferences.getBoolean(Preferences.KEY_TIMER_2_THURSDAY, false), sharedPreferences.getBoolean(Preferences.KEY_TIMER_2_FRIDAY, false), sharedPreferences.getBoolean(Preferences.KEY_TIMER_2_SATURDAY, false), sharedPreferences.getBoolean(Preferences.KEY_TIMER_2_SUNDAY, false)};
        if (i == 1) {
            for (int i4 = 0; i4 < 7; i4++) {
                if (zArr2[i4]) {
                    if (i2 >= 0 && i2 <= 6) {
                        return zArr2[i2];
                    }
                }
            }
            return true;
        }
        boolean[] zArr3 = {sharedPreferences.getBoolean(Preferences.KEY_TIMER_3_MONDAY, false), sharedPreferences.getBoolean(Preferences.KEY_TIMER_3_TUESDAY, false), sharedPreferences.getBoolean(Preferences.KEY_TIMER_3_WEDNESDAY, false), sharedPreferences.getBoolean(Preferences.KEY_TIMER_3_THURSDAY, false), sharedPreferences.getBoolean(Preferences.KEY_TIMER_3_FRIDAY, false), sharedPreferences.getBoolean(Preferences.KEY_TIMER_3_SATURDAY, false), sharedPreferences.getBoolean(Preferences.KEY_TIMER_3_SUNDAY, false)};
        if (i == 2) {
            for (int i5 = 0; i5 < 7; i5++) {
                if (zArr3[i5]) {
                    if (i2 >= 0 && i2 <= 6) {
                        return zArr3[i2];
                    }
                }
            }
            return true;
        }
        return false;
    }

    private int timersHour(SharedPreferences sharedPreferences, int i) {
        if (i == 0) {
            return sharedPreferences.getInt(Preferences.KEY_TIMER_1_HOUR, 0);
        }
        if (i == 1) {
            return sharedPreferences.getInt(Preferences.KEY_TIMER_2_HOUR, 0);
        }
        if (i == 2) {
            return sharedPreferences.getInt(Preferences.KEY_TIMER_3_HOUR, 0);
        }
        return 0;
    }

    private int timersMinute(SharedPreferences sharedPreferences, int i) {
        if (i == 0) {
            return sharedPreferences.getInt(Preferences.KEY_TIMER_1_MINUTE, 0);
        }
        if (i == 1) {
            return sharedPreferences.getInt(Preferences.KEY_TIMER_2_MINUTE, 0);
        }
        if (i == 2) {
            return sharedPreferences.getInt(Preferences.KEY_TIMER_3_MINUTE, 0);
        }
        return 0;
    }

    private String timeToString(int i, int i2) {
        return String.format(this.activity.getString(R.string.timerTime), Integer.valueOf(i), Integer.valueOf(i2));
    }

    private int getGrade() {
        if (isCelsius) {
            if (isPreheater) {
                return isWarmingUp ? 1 : 2;
            }
            return (workBy == 3 || stage == 5) ? 3 : 4;
        }
        if (isPreheater) {
            return isWarmingUp ? 5 : 6;
        }
        return (workBy == 3 || stage == 5) ? 7 : 8;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onChangeStatus() {
        int i;
        int i2;
        if (Slider.isChange || this.isChange_1) {
            final int i3 = 0;
            Slider.isChange = false;
            this.isChange_1 = false;
            this.timerNoStatus = 20;
            Devices devices = this.devices;
            boolean z = (devices == null || devices.terminal == null || this.devices.terminal.deviceProtocol != 2) ? false : true;
            if (!Slider.isPush) {
                if (isCurrentTime) {
                    int i4 = workTime;
                    if (i4 > 0) {
                        int i5 = (workTimeCurrent * ItemTouchHelper.Callback.DEFAULT_DRAG_ANIMATION_DURATION) / i4;
                        i3 = i5 >= 0 ? i5 : 0;
                        if (i3 > 200) {
                            i3 = 200;
                        }
                    }
                    this.activity.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.Control$$ExternalSyntheticLambda0
                        @Override // java.lang.Runnable
                        public final void run() {
                            Control.lambda$onChangeStatus$0(i3);
                        }
                    });
                    Slider.mProgress = i3;
                    Log.i(TAG, "CurrentTime, workTimeCurrent: " + workTimeCurrent + ", workTime: " + workTime);
                    StringBuilder sb = new StringBuilder("onChangeSlider(isCurrentTime): ");
                    sb.append(workTimeCurrent);
                    Log.i(TAG, sb.toString());
                } else if (isSliderTime) {
                    if (Slider.mValues != null && Slider.mProgress >= 0 && Slider.mProgress < Slider.mValues.length) {
                        i3 = Slider.mValues[Slider.mProgress];
                    }
                    Log.w(TAG, "SLIDER TIME: val=" + i3 + " mProgress=" + Slider.mProgress);
                    if (i3 < 24) {
                        int i6 = i3 * 5;
                        i = i6 / 60;
                        i2 = i6 % 60;
                    } else if (i3 < 68) {
                        int i7 = i3 - 20;
                        i = i7 / 2;
                        i2 = (i7 % 2) * 30;
                    } else {
                        i = 23;
                        i2 = 55;
                    }
                    int i8 = (i * 60) + i2;
                    workTime = i8;
                    if (i8 <= 0) {
                        workTime = 5;
                    }
                    Devices devices2 = this.devices;
                    if (devices2 != null && devices2.terminal != null) {
                        this.devices.terminal.work_time = workTime;
                        this.devices.terminal.setWorkTime(workTime);
                        this.devices.addSetupActivity(Intents.INTENT_WORK_TIME, workTime);
                    }
                    isSettingsChanged = true;
                    Log.i(TAG, "onChangeSlider(F10): workTime=" + workTime);
                } else {
                    new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.ddinform.advers.Control$$ExternalSyntheticLambda1
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f$0.m237lambda$onChangeStatus$1$comddinformadversControl();
                        }
                    }, 150L);
                }
            }
            if (z || Terminal.connected != Terminal.Connected.True) {
                return;
            }
            sendStatus_1();
        }
    }

    static /* synthetic */ void lambda$onChangeStatus$0(int i) {
        if (Slider.mSeekBarMain != null) {
            Slider.mSeekBarMain.setProgress(i);
        }
    }

    /* JADX INFO: renamed from: lambda$onChangeStatus$1$com-ddinform-advers-Control, reason: not valid java name */
    /* synthetic */ void m237lambda$onChangeStatus$1$comddinformadversControl() {
        int i;
        int i2;
        if (Slider.checkChangeGrage()) {
            Log.i(TAG, "onChangeStatus: grade changed, recreating...");
            this.slider.reviewGrade();
        }
        if (Slider.mValues != null && Slider.mProgress >= 0 && Slider.mProgress < Slider.mValues.length) {
            int i3 = Slider.mProgress;
            int i4 = Slider.mValues[i3];
            Log.i(TAG, "onChangeSlider (DELAYED 150ms): progress=" + i3 + ", displayValue=" + i4);
            if (isPreheater) {
                if (isWarmingUp) {
                    Devices devices = this.devices;
                    if (devices == null || devices.terminal == null) {
                        return;
                    }
                    this.devices.terminal.setSetpointWarming(i4);
                    this.devices.addSetupActivity(Intents.INTENT_WARM_UP_SETPOINT, i4);
                    Log.i(TAG, "onChangeSlider(F16): sent=" + i4);
                    return;
                }
                Devices devices2 = this.devices;
                if (devices2 == null || devices2.terminal == null) {
                    return;
                }
                this.devices.terminal.setSetpointPreheater(i4);
                this.devices.addSetupActivity(Intents.INTENT_PREHEATER_SETPOINT, i4);
                Log.i(TAG, "onChangeSlider(F17): sent=" + i4);
                return;
            }
            boolean z = this.activity.getSharedPreferences("user", 0).getBoolean(Preferences.KEY_MODEM_ECO_DEVICE, false);
            if (workBy == 3 || stage == 5) {
                if (stage == 5) {
                    Devices devices3 = this.devices;
                    if (devices3 == null || devices3.terminal == null) {
                        return;
                    }
                    int i5 = z ? i4 : i4 / 10;
                    i = i5 >= 1 ? i5 : 1;
                    i2 = i <= 10 ? i : 10;
                    Terminal.valueSetpointVentilation = i2;
                    this.devices.terminal.setSetpointPowerVentilation(i2);
                    this.devices.addSetupActivity(Intents.INTENT_AIR_POWER, i2);
                    Log.i(TAG, "onChangeSlider(AIR_VENTILATION): display=" + i4 + ", sent=" + i2);
                    return;
                }
                Devices devices4 = this.devices;
                if (devices4 == null || devices4.terminal == null) {
                    return;
                }
                int i6 = z ? i4 : i4 / 10;
                i = i6 >= 1 ? i6 : 1;
                i2 = i <= 10 ? i : 10;
                Terminal.valueSetpointPower = i2;
                this.devices.terminal.setSetpointPower(i2);
                this.devices.addSetupActivity(Intents.INTENT_AIR_POWER, i2);
                Log.i(TAG, "onChangeSlider(AIR_POWER): display=" + i4 + ", sent=" + i2);
                return;
            }
            Devices devices5 = this.devices;
            if (devices5 == null || devices5.terminal == null) {
                return;
            }
            this.devices.terminal.setSetpointAir(i4);
            this.devices.addSetupActivity(Intents.INTENT_AIR_SETPOINT, i4);
            Log.i(TAG, "onChangeSlider(SETPOINT AIR): sent=" + i4 + "°");
            return;
        }
        Log.e(TAG, "onChangeStatus: Slider.mValues is null or progress out of bounds");
    }

    private void sendStatus_1() {
        byte[] bArr = new byte[20];
        bArr[0] = 2;
        int i = tempDefined;
        if (!isPreheater && (workBy == 3 || stage == 5)) {
            if (i >= 10) {
                i /= 10;
            }
            if (i < 1) {
                i = 1;
            }
            if (i > 10) {
                i = 10;
            }
        }
        bArr[1] = (byte) i;
        bArr[3] = (byte) faultCode;
        int i2 = tempAir;
        bArr[4] = (byte) ((i2 >> 8) & 255);
        bArr[5] = (byte) (i2 & 255);
        int i3 = tempPanel;
        bArr[6] = (byte) ((i3 >> 8) & 255);
        bArr[7] = (byte) (i3 & 255);
        int i4 = tempLiq;
        bArr[8] = (byte) ((i4 >> 8) & 255);
        bArr[9] = (byte) (i4 & 255);
        bArr[10] = (byte) (this.voltage * 10.0f);
        int i5 = workTime;
        bArr[11] = (byte) ((i5 >> 8) & 255);
        bArr[12] = (byte) (i5 & 255);
        bArr[13] = (byte) stage;
        if (isWarmingUp) {
            bArr[14] = 1;
        } else {
            bArr[14] = 0;
        }
        bArr[15] = (byte) ecoMode;
        if (isCelsius) {
            bArr[16] = 1;
        } else {
            bArr[16] = 0;
        }
        Terminal.sendArray(bArr, TAG);
        Log.i(TAG, "SendStatus1 old protocol... tempDefined=" + tempDefined + " sent=" + i);
    }

    public void sendCommand() {
        Terminal.sendArray(new byte[]{3, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0}, TAG);
        Log.i(TAG, "SendCommand old protocol...");
    }

    public void sendCommandLong() {
        Terminal.sendArray(new byte[]{3, 2, 0, 0, 0, 0, 0, 0, 0, 0, 0}, TAG);
        Log.i(TAG, "SendCommandLong old protocol...");
    }

    public void sendCommandRefillStart() {
        Terminal.sendArray(new byte[]{3, 3, 0, 0, 0, 0, 0, 0, 0, 0, 0}, TAG);
        Log.i(TAG, "SendCommandLong old protocol...");
    }

    public void sendCommandRefillStop() {
        Terminal.sendArray(new byte[]{3, 4, 0, 0, 0, 0, 0, 0, 0, 0, 0}, TAG);
        Log.i(TAG, "SendCommandLong old protocol...");
    }

    public boolean changeButton(int i) {
        if (this.fAnimatedButton || this.resButton == i) {
            return false;
        }
        this.resButton = i;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 90.0f);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.ddinform.advers.Control$$ExternalSyntheticLambda4
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                this.f$0.m236lambda$changeButton$2$comddinformadversControl(valueAnimator);
            }
        });
        valueAnimatorOfFloat.addListener(new AnonymousClass2(i));
        valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        valueAnimatorOfFloat.setDuration(300L);
        valueAnimatorOfFloat.start();
        return true;
    }

    /* JADX INFO: renamed from: lambda$changeButton$2$com-ddinform-advers-Control, reason: not valid java name */
    /* synthetic */ void m236lambda$changeButton$2$comddinformadversControl(ValueAnimator valueAnimator) {
        this.btnCentral.setRotationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    /* JADX INFO: renamed from: com.ddinform.advers.Control$2, reason: invalid class name */
    class AnonymousClass2 implements Animator.AnimatorListener {
        final /* synthetic */ int val$resed;

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        AnonymousClass2(int i) {
            this.val$resed = i;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            Control.this.fAnimatedButton = true;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            Control.this.btnCentral.setBackgroundResource(this.val$resed);
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(270.0f, 360.0f);
            valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.ddinform.advers.Control$2$$ExternalSyntheticLambda0
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    this.f$0.m240lambda$onAnimationEnd$0$comddinformadversControl$2(valueAnimator);
                }
            });
            valueAnimatorOfFloat.addListener(new Animator.AnimatorListener() { // from class: com.ddinform.advers.Control.2.1
                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationCancel(Animator animator2) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationRepeat(Animator animator2) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator2) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator2) {
                    Control.this.fAnimatedButton = false;
                }
            });
            valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
            valueAnimatorOfFloat.setDuration(300L);
            valueAnimatorOfFloat.start();
        }

        /* JADX INFO: renamed from: lambda$onAnimationEnd$0$com-ddinform-advers-Control$2, reason: not valid java name */
        /* synthetic */ void m240lambda$onAnimationEnd$0$comddinformadversControl$2(ValueAnimator valueAnimator) {
            Control.this.btnCentral.setRotationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
        }
    }

    public boolean changeVentilationMode() {
        ImageButton imageButton = this.btnVentilation;
        if (imageButton == null) {
            return false;
        }
        if ("1".equals(imageButton.getTag())) {
            if (!this.isECO) {
                this.btnVentilation.setBackgroundResource(R.drawable.new_inactive_ventilation_btn);
            } else {
                this.btnVentilation.setBackgroundResource(R.drawable.inactive_ventilation_btn);
            }
            isBleHeatingCommandCanBeSent = true;
            isBleCirculationCommandCanBeSent = true;
            this.btnVentilation.setTag("0");
            ImageButton imageButton2 = this.btnHeater;
            if (imageButton2 != null) {
                imageButton2.setAlpha(1.0f);
            }
            ImageButton imageButton3 = this.btnHeater;
            if (imageButton3 != null) {
                imageButton3.setClickable(true);
            }
            return false;
        }
        if (!this.isHideFaultCode && faultCode != 0) {
            this.isHideFaultCode = true;
            this.mFaultText.setText("");
            if (this.isBLE) {
                Intent intent = new Intent(Intents.MAIN_BROADCAST_ACTION);
                intent.putExtra(Intents.INTENT_BLE_HEATER_ERROR_HIDE, true);
                intent.putExtra(Intents.INTENT_SHOW_BLE_HEATER_ERROR_MAIN, false);
                this.activity.sendBroadcast(intent);
            }
        }
        if (!this.isECO) {
            this.btnVentilation.setBackgroundResource(R.drawable.new_active_ventilation_btn);
            isBleHeatingCommandCanBeSent = false;
            isBleCirculationCommandCanBeSent = true;
        } else {
            this.btnVentilation.setBackgroundResource(R.drawable.active_ventilation_btn);
        }
        this.btnVentilation.setTag("1");
        ImageButton imageButton4 = this.btnHeater;
        if (imageButton4 != null) {
            imageButton4.setAlpha(0.3f);
        }
        ImageButton imageButton5 = this.btnHeater;
        if (imageButton5 != null) {
            imageButton5.setClickable(false);
        }
        return true;
    }

    public boolean changePumpMode() {
        ImageButton imageButton = this.btnPump;
        if (imageButton == null) {
            return false;
        }
        if ("1".equals(imageButton.getTag())) {
            if (!this.isECO) {
                this.btnPump.setBackgroundResource(R.drawable.new_inactive_pump_btn);
            } else {
                this.btnPump.setBackgroundResource(R.drawable.inactive_pump_btn);
            }
            isBleHeatingCommandCanBeSent = true;
            isBleCirculationCommandCanBeSent = true;
            this.btnPump.setTag("0");
            ImageButton imageButton2 = this.btnHeater;
            if (imageButton2 != null) {
                imageButton2.setAlpha(1.0f);
            }
            ImageButton imageButton3 = this.btnHeater;
            if (imageButton3 != null) {
                imageButton3.setClickable(true);
            }
            return false;
        }
        if (!this.isHideFaultCode && faultCode != 0) {
            this.isHideFaultCode = true;
            this.mFaultText.setText("");
            if (this.isBLE) {
                Intent intent = new Intent(Intents.MAIN_BROADCAST_ACTION);
                intent.putExtra(Intents.INTENT_BLE_HEATER_ERROR_HIDE, true);
                intent.putExtra(Intents.INTENT_SHOW_BLE_HEATER_ERROR_MAIN, false);
                this.activity.sendBroadcast(intent);
            }
        }
        if (!this.isECO) {
            this.btnPump.setBackgroundResource(R.drawable.new_active_pump_btn);
            isBleHeatingCommandCanBeSent = false;
            isBleCirculationCommandCanBeSent = true;
        } else {
            this.btnPump.setBackgroundResource(R.drawable.active_pump_btn);
        }
        this.btnPump.setTag("1");
        ImageButton imageButton4 = this.btnHeater;
        if (imageButton4 != null) {
            imageButton4.setAlpha(0.3f);
        }
        ImageButton imageButton5 = this.btnHeater;
        if (imageButton5 != null) {
            imageButton5.setClickable(false);
        }
        return true;
    }

    public boolean changeEcoMode() {
        ImageButton imageButton = this.btnEco;
        if (imageButton != null) {
            if ("1".equals(imageButton.getTag())) {
                if (this.isECO) {
                    this.btnEco.setBackgroundResource(R.drawable.inactive_btn_background);
                }
                this.btnEco.setTag("0");
                return false;
            }
            if (!this.isHideFaultCode && faultCode != 0) {
                this.isHideFaultCode = true;
                this.mFaultText.setText("");
                if (this.isBLE) {
                    Intent intent = new Intent(Intents.MAIN_BROADCAST_ACTION);
                    intent.putExtra(Intents.INTENT_BLE_HEATER_ERROR_HIDE, true);
                    intent.putExtra(Intents.INTENT_SHOW_BLE_HEATER_ERROR_MAIN, false);
                    this.activity.sendBroadcast(intent);
                    return false;
                }
            } else {
                this.btnEco.setBackgroundResource(R.drawable.active_btn_bg);
                this.btnEco.setTag("1");
                return true;
            }
        }
        return false;
    }

    public boolean changeHeaterMode() {
        ImageButton imageButton = this.btnHeater;
        if (imageButton == null) {
            return false;
        }
        if ("1".equals(imageButton.getTag())) {
            if (!this.isECO) {
                this.btnHeater.setBackgroundResource(R.drawable.new_inactive_heating_btn);
            } else {
                this.btnHeater.setBackgroundResource(R.drawable.inactive_heating_btn);
            }
            isBleHeatingCommandCanBeSent = true;
            isBleCirculationCommandCanBeSent = true;
            this.btnHeater.setTag("0");
            ImageButton imageButton2 = this.btnPump;
            if (imageButton2 != null) {
                imageButton2.setAlpha(1.0f);
            }
            ImageButton imageButton3 = this.btnVentilation;
            if (imageButton3 != null) {
                imageButton3.setAlpha(1.0f);
            }
            ImageButton imageButton4 = this.btnPump;
            if (imageButton4 != null) {
                imageButton4.setClickable(true);
            }
            ImageButton imageButton5 = this.btnVentilation;
            if (imageButton5 != null) {
                imageButton5.setClickable(true);
            }
            return false;
        }
        if (!this.isHideFaultCode && faultCode != 0) {
            this.isHideFaultCode = true;
            this.mFaultText.setText("");
            if (this.isBLE) {
                Intent intent = new Intent(Intents.MAIN_BROADCAST_ACTION);
                intent.putExtra(Intents.INTENT_BLE_HEATER_ERROR_HIDE, true);
                intent.putExtra(Intents.INTENT_SHOW_BLE_HEATER_ERROR_MAIN, false);
                this.activity.sendBroadcast(intent);
            }
        }
        if (!this.isECO) {
            this.btnHeater.setBackgroundResource(R.drawable.new_active_heating_btn);
        } else {
            this.btnHeater.setBackgroundResource(R.drawable.active_heating_btn);
        }
        isBleHeatingCommandCanBeSent = true;
        isBleCirculationCommandCanBeSent = false;
        this.btnHeater.setTag("1");
        ImageButton imageButton6 = this.btnPump;
        if (imageButton6 != null) {
            imageButton6.setAlpha(0.3f);
        }
        ImageButton imageButton7 = this.btnVentilation;
        if (imageButton7 != null) {
            imageButton7.setAlpha(0.3f);
        }
        ImageButton imageButton8 = this.btnPump;
        if (imageButton8 != null) {
            imageButton8.setClickable(false);
        }
        ImageButton imageButton9 = this.btnVentilation;
        if (imageButton9 != null) {
            imageButton9.setClickable(false);
        }
        return true;
    }

    public boolean changeRefillMode() {
        ImageButton imageButton = this.btnRefill;
        if (imageButton == null) {
            return false;
        }
        if ("1".equals(imageButton.getTag())) {
            if (this.isECO) {
                this.btnRefill.setBackgroundResource(R.drawable.inactive_eco_btn);
            }
            this.btnRefill.setTag("0");
            return false;
        }
        if (this.isECO) {
            this.btnRefill.setBackgroundResource(R.drawable.active_eco_btn);
        }
        this.btnRefill.setTag("1");
        return true;
    }

    public void setViewPreheater(final boolean z) {
        Log.i(TAG, "setViewPreheater, state:" + z);
        this.activity.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.Control$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m238lambda$setViewPreheater$3$comddinformadversControl(z);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$setViewPreheater$3$com-ddinform-advers-Control, reason: not valid java name */
    /* synthetic */ void m238lambda$setViewPreheater$3$comddinformadversControl(boolean z) {
        View view;
        if (this.layoutVentilation == null || this.layoutVentilationSimple == null || (view = this.layoutPump) == null || this.layoutPumpSimple == null) {
            return;
        }
        if (z) {
            view.setVisibility(0);
            this.layoutPumpSimple.setVisibility(0);
            this.layoutVentilation.setVisibility(8);
            this.layoutVentilationSimple.setVisibility(8);
            return;
        }
        view.setVisibility(8);
        this.layoutPumpSimple.setVisibility(8);
        this.layoutVentilation.setVisibility(0);
        this.layoutVentilationSimple.setVisibility(0);
    }

    private void addStory(int i) {
        int[] iArr = new int[20];
        Calendar calendar = Calendar.getInstance();
        int i2 = calendar.get(7);
        int i3 = i2 < 2 ? 6 : i2 - 2;
        int i4 = calendar.get(11);
        int i5 = calendar.get(12);
        int i6 = calendar.get(13);
        Intent intent = new Intent(Intents.MAIN_BROADCAST_ACTION);
        iArr[0] = 11;
        iArr[1] = (i3 << 5) + i4;
        iArr[2] = i5;
        iArr[3] = i6;
        iArr[4] = i;
        iArr[5] = 0;
        iArr[6] = 0;
        iArr[7] = 0;
        iArr[8] = 0;
        iArr[9] = 0;
        iArr[10] = 0;
        iArr[11] = 0;
        iArr[12] = 0;
        iArr[13] = 0;
        iArr[14] = 0;
        iArr[15] = 0;
        iArr[16] = 1;
        iArr[17] = 0;
        int i7 = this.demoStoryCounter;
        this.demoStoryCounter = i7 + 1;
        iArr[18] = i7;
        iArr[19] = 1;
        intent.putExtra(Intents.INTENT_RX_STORY_ARRAY, iArr);
        this.activity.sendBroadcast(intent);
    }

    private void addFirstGraph(float f, int i) {
        int[] iArr = new int[20];
        int i2 = Calendar.getInstance().get(7);
        int i3 = i2 < 2 ? 6 : i2 - 2;
        Intent intent = new Intent(Intents.MAIN_BROADCAST_ACTION);
        iArr[0] = 11;
        iArr[1] = i3 << 5;
        iArr[2] = 0;
        iArr[3] = (int) ((f * 10.0f) - 60.0f);
        iArr[4] = (int) (celToFar(i) - 60.0f);
        iArr[5] = 0;
        iArr[6] = 0;
        iArr[7] = 0;
        iArr[8] = 0;
        iArr[9] = 0;
        iArr[10] = 0;
        iArr[11] = 0;
        iArr[12] = 0;
        iArr[13] = 0;
        iArr[14] = 0;
        iArr[15] = 0;
        iArr[16] = 1;
        iArr[17] = 0;
        int i4 = this.demoGraphCounter;
        this.demoGraphCounter = i4 + 1;
        iArr[18] = i4;
        iArr[19] = 1;
        intent.putExtra(Intents.INTENT_RX_GRAPH_ARRAY, iArr);
        this.activity.sendBroadcast(intent);
    }

    private void addGraph(float f, int i) {
        int[] iArr = new int[20];
        Calendar calendar = Calendar.getInstance();
        int i2 = calendar.get(7);
        int i3 = i2 < 2 ? 6 : i2 - 2;
        int i4 = calendar.get(11);
        int i5 = calendar.get(12);
        Intent intent = new Intent(Intents.MAIN_BROADCAST_ACTION);
        iArr[0] = 11;
        iArr[1] = (i3 << 5) + i4;
        iArr[2] = i5;
        iArr[3] = (int) ((f * 10.0f) - 60.0f);
        iArr[4] = (int) (celToFar(i) - 60.0f);
        iArr[5] = 0;
        iArr[6] = 0;
        iArr[7] = 0;
        iArr[8] = 0;
        iArr[9] = 0;
        iArr[10] = 0;
        iArr[11] = 0;
        iArr[12] = 0;
        iArr[13] = 0;
        iArr[14] = 0;
        iArr[15] = 0;
        iArr[16] = 1;
        iArr[17] = 0;
        int i6 = this.demoGraphCounter;
        this.demoGraphCounter = i6 + 1;
        iArr[18] = i6;
        iArr[19] = 1;
        intent.putExtra(Intents.INTENT_RX_GRAPH_ARRAY, iArr);
        this.activity.sendBroadcast(intent);
    }

    public int stageToMode(int i, int i2) {
        if (isPreheater) {
            if (is14Tc10Mosfet) {
                return calcStage14TC10(i, i2);
            }
            if (is14TcMiniMosfet) {
                return calcStage14TCMini(i, i2);
            }
            if (isBinar10) {
                return calcStageBinar10(i, i2);
            }
            return calcStageBinar5S(i, i2);
        }
        return calcStagePlanars(i, i2);
    }

    public void setStage(int i, int i2) {
        ImageButton imageButton;
        Log.w("STAGE_FLOW", "setStage called: stage=" + i + " mode=" + i2 + " Control.stage=" + stage + " oldStage=" + this.oldStage + " needsFullStageRedraw=" + needsFullStageRedraw);
        this.oldStage = stage;
        StringBuilder sb = new StringBuilder("setStage, stage:");
        sb.append(i);
        sb.append(", mode:");
        sb.append(i2);
        sb.append(", isPreheater:");
        sb.append(isPreheater);
        Log.i(TAG, sb.toString());
        if (this.btnHeater == null || this.btnPump == null || this.btnVentilation == null) {
            Log.w(TAG, "setStage: button views not initialized, skipping UI updates");
            return;
        }
        if (isPreheater) {
            if (is14Tc10Mosfet) {
                stage = calcStage14TC10(i, i2);
            } else if (is14TcMiniMosfet) {
                stage = calcStage14TCMini(i, i2);
            } else if (isBinar10) {
                stage = calcStageBinar10(i, i2);
            } else {
                stage = calcStageBinar5S(i, i2);
            }
        } else {
            stage = calcStagePlanars(i, i2);
        }
        if (stage != this.oldStage || isChangedSavedDevice || needsFullStageRedraw) {
            boolean z = false;
            needsFullStageRedraw = false;
            Devices devices = this.devices;
            if (devices != null && devices.listDrawer != null && this.devices.listDrawerPosition >= 0 && this.devices.listDrawerPosition < this.devices.listDrawer.size()) {
                this.devices.listDrawer.get(this.devices.listDrawerPosition).heaterMode = stage;
                Log.i(TAG, "heaterMode:" + stage);
            }
            TextView textView = this.textCardHeaterStage;
            if (textView != null && this.iconCardHeaterStage != null) {
                textView.setVisibility(0);
                this.iconCardHeaterStage.setVisibility(0);
            }
            BleTimerManager bleTimerManager = this.bleTimerManager;
            boolean z2 = bleTimerManager != null && bleTimerManager.isTimerVisible;
            switch (stage) {
                case 2:
                case 3:
                    changeButton(R.drawable.heating_active_icon);
                    TextView textView2 = this.stageValue;
                    if (textView2 != null && !z2) {
                        int i3 = this.power;
                        if (i3 == 1) {
                            textView2.setText(this.activity.getString(R.string.modeHeater_low));
                        } else if (i3 == 2) {
                            textView2.setText(this.activity.getString(R.string.modeHeater_medium));
                        } else if (i3 == 3) {
                            textView2.setText(this.activity.getString(R.string.modeHeater_high));
                        } else {
                            textView2.setText(this.activity.getString(R.string.modeHeater_working));
                        }
                    }
                    isBleCirculationCommandCanBeSent = false;
                    if (stage != this.oldStage || isChangedSavedDevice) {
                        if (!this.isECO) {
                            this.btnHeater.setBackgroundResource(R.drawable.new_active_heating_btn);
                        } else {
                            this.btnHeater.setBackgroundResource(R.drawable.active_heating_btn);
                        }
                        this.btnHeater.setTag("1");
                        this.btnHeater.setAlpha(1.0f);
                        this.btnPump.setAlpha(0.3f);
                        this.btnVentilation.setAlpha(0.3f);
                        this.btnPump.setClickable(false);
                        this.btnVentilation.setClickable(false);
                    }
                    if (this.textCardHeaterStage != null) {
                        int i4 = this.power;
                        if (i4 == 1) {
                            this.iconCardHeaterStage.setImageResource(R.drawable.dialog_info_icon);
                            this.textCardHeaterStage.setText(this.activity.getString(R.string.modeHeater_low));
                            this.textCardHeaterStage.setTextColor(ContextCompat.getColor(MyApplication.getAppContext(), R.color.stage_blue_color));
                        } else if (i4 == 2) {
                            this.iconCardHeaterStage.setImageResource(R.drawable.dialog_info_icon);
                            this.textCardHeaterStage.setText(this.activity.getString(R.string.modeHeater_medium));
                            this.textCardHeaterStage.setTextColor(ContextCompat.getColor(MyApplication.getAppContext(), R.color.stage_blue_color));
                        } else if (i4 == 3) {
                            this.iconCardHeaterStage.setImageResource(R.drawable.dialog_info_icon);
                            this.textCardHeaterStage.setText(this.activity.getString(R.string.modeHeater_high));
                            this.textCardHeaterStage.setTextColor(ContextCompat.getColor(MyApplication.getAppContext(), R.color.stage_blue_color));
                        } else {
                            this.iconCardHeaterStage.setImageResource(R.drawable.dialog_info_icon);
                            this.textCardHeaterStage.setText(this.activity.getString(R.string.modeHeater_working));
                            this.textCardHeaterStage.setTextColor(ContextCompat.getColor(MyApplication.getAppContext(), R.color.stage_blue_color));
                        }
                    }
                    break;
                case 4:
                    changeButton(R.drawable.heating_inactive_icon);
                    TextView textView3 = this.stageValue;
                    if (textView3 != null && !z2) {
                        if (this.isECO) {
                            textView3.setText(this.activity.getString(R.string.modeHeater_completion));
                        } else {
                            textView3.setText(this.activity.getString(R.string.new_modeHeater_stopped));
                        }
                    }
                    if (this.textCardHeaterStage != null) {
                        this.iconCardHeaterStage.setImageResource(R.drawable.dialog_info_icon);
                        this.textCardHeaterStage.setText(this.activity.getString(R.string.new_modeHeater_stopped));
                        this.textCardHeaterStage.setTextColor(ContextCompat.getColor(MyApplication.getAppContext(), R.color.stage_blue_color));
                    }
                    this.btnHeater.setClickable(false);
                    this.btnHeater.setAlpha(0.3f);
                    this.btnPump.setClickable(false);
                    this.btnPump.setAlpha(0.3f);
                    this.btnVentilation.setAlpha(0.3f);
                    this.btnVentilation.setClickable(false);
                    break;
                case 5:
                    if (isPreheater) {
                        changeButton(R.drawable.active_pump_icon);
                        TextView textView4 = this.stageValue;
                        if (textView4 != null && !z2) {
                            if (this.isECO) {
                                textView4.setText(this.activity.getString(R.string.modeHeater_pump));
                            } else {
                                textView4.setText(this.activity.getString(R.string.new_modeHeater_pump));
                            }
                        }
                        isBleHeatingCommandCanBeSent = false;
                        if (stage != this.oldStage || isChangedSavedDevice) {
                            if (!this.isECO) {
                                this.btnPump.setBackgroundResource(R.drawable.new_active_pump_btn);
                            } else {
                                this.btnPump.setBackgroundResource(R.drawable.active_pump_btn);
                            }
                            this.btnPump.setTag("1");
                            this.btnPump.setAlpha(1.0f);
                            this.btnHeater.setAlpha(0.3f);
                            this.btnHeater.setClickable(false);
                        }
                        TextView textView5 = this.textCardHeaterStage;
                        if (textView5 != null) {
                            textView5.setText(this.activity.getString(R.string.modeHeater_pump));
                            this.iconCardHeaterStage.setImageResource(R.drawable.dialog_info_icon);
                            this.textCardHeaterStage.setTextColor(ContextCompat.getColor(MyApplication.getAppContext(), R.color.stage_blue_color));
                        }
                        this.btnHeater.setTag("0");
                        if (!this.isECO) {
                            this.btnHeater.setBackgroundResource(R.drawable.new_inactive_heating_btn);
                            isBleCirculationCommandCanBeSent = true;
                        } else {
                            this.btnHeater.setBackgroundResource(R.drawable.inactive_heating_btn);
                        }
                    } else {
                        changeButton(R.drawable.blow_vent_icon);
                        TextView textView6 = this.stageValue;
                        if (textView6 != null && !z2) {
                            if (this.isECO) {
                                textView6.setText(this.activity.getString(R.string.modeHeater_ventilation));
                            } else {
                                textView6.setText(this.activity.getString(R.string.new_modeHeater_ventilation));
                            }
                        }
                        isBleHeatingCommandCanBeSent = false;
                        if (stage != this.oldStage || isChangedSavedDevice) {
                            if (!this.isECO) {
                                this.btnVentilation.setBackgroundResource(R.drawable.new_active_ventilation_btn);
                            } else {
                                this.btnVentilation.setBackgroundResource(R.drawable.active_ventilation_btn);
                            }
                            this.btnVentilation.setTag("1");
                            this.btnVentilation.setAlpha(1.0f);
                            this.btnHeater.setAlpha(0.3f);
                            this.btnHeater.setClickable(false);
                        }
                        if (this.textCardHeaterStage != null) {
                            this.iconCardHeaterStage.setImageResource(R.drawable.dialog_info_icon);
                            this.textCardHeaterStage.setText(this.activity.getString(R.string.new_modeHeater_ventilation));
                            this.textCardHeaterStage.setTextColor(ContextCompat.getColor(MyApplication.getAppContext(), R.color.stage_blue_color));
                        }
                        this.btnHeater.setTag("0");
                        isBleCirculationCommandCanBeSent = true;
                        if (!this.isECO) {
                            this.btnHeater.setBackgroundResource(R.drawable.new_inactive_heating_btn);
                        } else {
                            this.btnHeater.setBackgroundResource(R.drawable.inactive_heating_btn);
                        }
                    }
                    break;
                case 6:
                    changeButton(R.drawable.active_refill_icon);
                    TextView textView7 = this.stageValue;
                    if (textView7 != null && !z2) {
                        textView7.setText(this.activity.getString(R.string.modeHeater_refill));
                    }
                    if (stage != this.oldStage || isChangedSavedDevice) {
                        if (this.isECO && (imageButton = this.btnRefill) != null) {
                            imageButton.setBackgroundResource(R.drawable.active_eco_btn);
                        }
                        ImageButton imageButton2 = this.btnRefill;
                        if (imageButton2 != null) {
                            imageButton2.setTag("1");
                        }
                    }
                    TextView textView8 = this.textCardHeaterStage;
                    if (textView8 != null) {
                        textView8.setText(this.activity.getString(R.string.modeHeater_refill));
                        this.iconCardHeaterStage.setImageResource(R.drawable.dialog_info_icon);
                        this.textCardHeaterStage.setTextColor(ContextCompat.getColor(MyApplication.getAppContext(), R.color.stage_blue_color));
                    }
                    break;
                case 7:
                    changeButton(R.drawable.heating_inactive_icon);
                    TextView textView9 = this.stageValue;
                    if (textView9 != null && !z2) {
                        textView9.setText(this.activity.getString(R.string.modeHeater_block));
                    }
                    isBleCirculationCommandCanBeSent = false;
                    if (stage != this.oldStage || isChangedSavedDevice) {
                        if (!this.isECO) {
                            this.btnHeater.setBackgroundResource(R.drawable.new_active_heating_btn);
                        } else {
                            this.btnHeater.setBackgroundResource(R.drawable.active_heating_btn);
                        }
                        this.btnHeater.setTag("1");
                        this.btnHeater.setAlpha(1.0f);
                        this.btnPump.setAlpha(0.3f);
                        this.btnVentilation.setAlpha(0.3f);
                        this.btnPump.setClickable(false);
                        this.btnVentilation.setClickable(false);
                    }
                    TextView textView10 = this.textCardHeaterStage;
                    if (textView10 != null) {
                        textView10.setText(this.activity.getString(R.string.modeHeater_block));
                        this.iconCardHeaterStage.setImageResource(R.drawable.orange_stage_icon);
                        this.textCardHeaterStage.setTextColor(ContextCompat.getColor(MyApplication.getAppContext(), R.color.stage_orange_color));
                    }
                    break;
                case 8:
                default:
                    changeButton(R.drawable.slider_logo);
                    TextView textView11 = this.stageValue;
                    if (textView11 != null) {
                        if (this.isECO) {
                            textView11.setText(this.activity.getString(R.string.modeHeater_stopped));
                        } else {
                            textView11.setText(this.activity.getString(R.string.new_modeHeater_stopped));
                        }
                    }
                    if (stage != this.oldStage) {
                        if (!this.isECO) {
                            this.btnHeater.setBackgroundResource(R.drawable.new_inactive_heating_btn);
                            this.btnPump.setBackgroundResource(R.drawable.new_inactive_pump_btn);
                            this.btnVentilation.setBackgroundResource(R.drawable.new_inactive_ventilation_btn);
                            ImageButton imageButton3 = this.btnRefill;
                            if (imageButton3 != null) {
                                imageButton3.setBackgroundResource(R.drawable.inactive_eco_btn);
                            }
                        } else {
                            this.btnHeater.setBackgroundResource(R.drawable.inactive_heating_btn);
                            this.btnPump.setBackgroundResource(R.drawable.inactive_pump_btn);
                            this.btnVentilation.setBackgroundResource(R.drawable.inactive_ventilation_btn);
                            ImageButton imageButton4 = this.btnRefill;
                            if (imageButton4 != null) {
                                imageButton4.setBackgroundResource(R.drawable.inactive_eco_btn);
                            }
                        }
                        this.btnHeater.setAlpha(1.0f);
                        this.btnPump.setAlpha(1.0f);
                        this.btnVentilation.setAlpha(1.0f);
                        this.btnHeater.setTag("0");
                        this.btnPump.setTag("0");
                        this.btnVentilation.setTag("0");
                        ImageButton imageButton5 = this.btnEco;
                        if (imageButton5 != null) {
                            imageButton5.setTag("0");
                        }
                        ImageButton imageButton6 = this.btnRefill;
                        if (imageButton6 != null) {
                            imageButton6.setTag("0");
                        }
                    }
                    TextView textView12 = this.textCardHeaterStage;
                    if (textView12 != null) {
                        textView12.setText(this.activity.getString(R.string.modeHeater_ready));
                        this.iconCardHeaterStage.setImageResource(R.drawable.modem_update_done_icon);
                        this.textCardHeaterStage.setTextColor(ContextCompat.getColor(MyApplication.getAppContext(), R.color.stage_green_color));
                    }
                    isBleHeatingCommandCanBeSent = this.btnHeater.getAlpha() != 0.3f;
                    isBleCirculationCommandCanBeSent = (this.btnPump.getAlpha() == 0.3f || this.btnVentilation.getAlpha() == 0.3f) ? false : true;
                    break;
                case 9:
                    changeButton(R.drawable.active_eco_btn);
                    TextView textView13 = this.stageValue;
                    if (textView13 != null && !z2) {
                        textView13.setText(this.activity.getString(R.string.modeHeater_eco));
                    }
                    isBleCirculationCommandCanBeSent = false;
                    if (stage != this.oldStage || isChangedSavedDevice) {
                        if (!this.isECO) {
                            this.btnHeater.setBackgroundResource(R.drawable.new_active_heating_btn);
                        } else {
                            this.btnHeater.setBackgroundResource(R.drawable.active_heating_btn);
                        }
                        this.btnHeater.setTag("1");
                        this.btnHeater.setAlpha(1.0f);
                        ImageButton imageButton7 = this.btnEco;
                        if (imageButton7 != null) {
                            imageButton7.setTag("1");
                        }
                        this.btnPump.setAlpha(0.3f);
                        this.btnVentilation.setAlpha(0.3f);
                        this.btnPump.setClickable(false);
                        this.btnVentilation.setClickable(false);
                    }
                    TextView textView14 = this.textCardHeaterStage;
                    if (textView14 != null) {
                        textView14.setText(this.activity.getString(R.string.modeHeater_eco));
                        this.iconCardHeaterStage.setImageResource(R.drawable.dialog_info_icon);
                        this.textCardHeaterStage.setTextColor(ContextCompat.getColor(MyApplication.getAppContext(), R.color.stage_blue_color));
                    }
                    break;
                case 10:
                    changeButton(R.drawable.active_pump_icon);
                    TextView textView15 = this.stageValue;
                    if (textView15 != null && !z2) {
                        if (this.isECO) {
                            textView15.setText(this.activity.getString(R.string.modeHeater_pump));
                        } else {
                            textView15.setText(this.activity.getString(R.string.new_modeHeater_pump));
                        }
                    }
                    isBleHeatingCommandCanBeSent = false;
                    if (stage != this.oldStage || isChangedSavedDevice) {
                        if (!this.isECO) {
                            this.btnPump.setBackgroundResource(R.drawable.new_active_pump_btn);
                        } else {
                            this.btnPump.setBackgroundResource(R.drawable.active_pump_btn);
                        }
                        this.btnPump.setTag("1");
                        this.btnPump.setAlpha(1.0f);
                        this.btnHeater.setAlpha(0.3f);
                        this.btnHeater.setClickable(false);
                    }
                    TextView textView16 = this.textCardHeaterStage;
                    if (textView16 != null) {
                        textView16.setText(this.activity.getString(R.string.new_modeHeater_pump));
                        this.iconCardHeaterStage.setImageResource(R.drawable.dialog_info_icon);
                        this.textCardHeaterStage.setTextColor(ContextCompat.getColor(MyApplication.getAppContext(), R.color.stage_blue_color));
                    }
                    this.btnHeater.setTag("0");
                    if (!this.isECO) {
                        this.btnHeater.setBackgroundResource(R.drawable.new_inactive_heating_btn);
                        isBleCirculationCommandCanBeSent = true;
                    } else {
                        this.btnHeater.setBackgroundResource(R.drawable.inactive_heating_btn);
                    }
                    break;
                case 11:
                    changeButton(R.drawable.heating_inactive_icon);
                    TextView textView17 = this.stageValue;
                    if (textView17 != null && !z2) {
                        textView17.setText(this.activity.getString(R.string.modeHeater_waiting));
                    }
                    isBleCirculationCommandCanBeSent = false;
                    if (stage != this.oldStage || isChangedSavedDevice) {
                        if (!this.isECO) {
                            this.btnHeater.setBackgroundResource(R.drawable.new_active_heating_btn);
                        } else {
                            this.btnHeater.setBackgroundResource(R.drawable.active_heating_btn);
                        }
                        this.btnHeater.setTag("1");
                        this.btnHeater.setAlpha(1.0f);
                        this.btnPump.setAlpha(0.3f);
                        this.btnVentilation.setAlpha(0.3f);
                        this.btnPump.setClickable(false);
                        this.btnVentilation.setClickable(false);
                    }
                    TextView textView18 = this.textCardHeaterStage;
                    if (textView18 != null) {
                        textView18.setText(this.activity.getString(R.string.modeHeater_waiting));
                        this.iconCardHeaterStage.setImageResource(R.drawable.dialog_info_icon);
                        this.textCardHeaterStage.setTextColor(ContextCompat.getColor(MyApplication.getAppContext(), R.color.stage_blue_color));
                    }
                    break;
                case 12:
                    changeButton(R.drawable.blow_vent_icon);
                    TextView textView19 = this.stageValue;
                    if (textView19 != null && !z2) {
                        textView19.setText(this.activity.getString(R.string.modeHeater_blowing));
                    }
                    isBleCirculationCommandCanBeSent = false;
                    if (stage != this.oldStage || isChangedSavedDevice) {
                        if (!this.isECO) {
                            this.btnHeater.setBackgroundResource(R.drawable.new_active_heating_btn);
                        } else {
                            this.btnHeater.setBackgroundResource(R.drawable.active_heating_btn);
                        }
                        this.btnHeater.setTag("1");
                        this.btnHeater.setAlpha(1.0f);
                        this.btnPump.setAlpha(0.3f);
                        this.btnVentilation.setAlpha(0.3f);
                        this.btnPump.setClickable(false);
                        this.btnVentilation.setClickable(false);
                    }
                    TextView textView20 = this.textCardHeaterStage;
                    if (textView20 != null) {
                        textView20.setText(this.activity.getString(R.string.modeHeater_blowing));
                        this.iconCardHeaterStage.setImageResource(R.drawable.dialog_info_icon);
                        this.textCardHeaterStage.setTextColor(ContextCompat.getColor(MyApplication.getAppContext(), R.color.stage_blue_color));
                    }
                    break;
                case 13:
                    changeButton(R.drawable.heating_active_icon);
                    TextView textView21 = this.stageValue;
                    if (textView21 != null && !z2) {
                        textView21.setText(this.activity.getString(R.string.modeHeater_ignition));
                    }
                    isBleCirculationCommandCanBeSent = false;
                    if (stage != this.oldStage || isChangedSavedDevice) {
                        if (!this.isECO) {
                            this.btnHeater.setBackgroundResource(R.drawable.new_active_heating_btn);
                        } else {
                            this.btnHeater.setBackgroundResource(R.drawable.active_heating_btn);
                        }
                        this.btnHeater.setTag("1");
                        this.btnHeater.setAlpha(1.0f);
                        this.btnPump.setAlpha(0.3f);
                        this.btnVentilation.setAlpha(0.3f);
                        this.btnPump.setClickable(false);
                        this.btnVentilation.setClickable(false);
                    }
                    TextView textView22 = this.textCardHeaterStage;
                    if (textView22 != null) {
                        textView22.setText(this.activity.getString(R.string.ble_modeHeater_ignition));
                        this.iconCardHeaterStage.setImageResource(R.drawable.dialog_info_icon);
                        this.textCardHeaterStage.setTextColor(ContextCompat.getColor(MyApplication.getAppContext(), R.color.stage_blue_color));
                    }
                    break;
                case 14:
                    changeButton(R.drawable.heating_active_icon);
                    TextView textView23 = this.stageValue;
                    if (textView23 != null && !z2) {
                        textView23.setText(this.activity.getString(R.string.modeHeater_heating));
                    }
                    isBleCirculationCommandCanBeSent = false;
                    if (stage != this.oldStage || isChangedSavedDevice) {
                        if (!this.isECO) {
                            this.btnHeater.setBackgroundResource(R.drawable.new_active_heating_btn);
                        } else {
                            this.btnHeater.setBackgroundResource(R.drawable.active_heating_btn);
                        }
                        this.btnHeater.setTag("1");
                        this.btnHeater.setAlpha(1.0f);
                        this.btnPump.setAlpha(0.3f);
                        this.btnVentilation.setAlpha(0.3f);
                        this.btnPump.setClickable(false);
                        this.btnVentilation.setClickable(false);
                    }
                    TextView textView24 = this.textCardHeaterStage;
                    if (textView24 != null) {
                        textView24.setText(this.activity.getString(R.string.modeHeater_heating));
                        this.iconCardHeaterStage.setImageResource(R.drawable.dialog_info_icon);
                        this.textCardHeaterStage.setTextColor(ContextCompat.getColor(MyApplication.getAppContext(), R.color.stage_blue_color));
                    }
                    break;
            }
            if (!isPreheater) {
                Devices devices2 = this.devices;
                if (devices2 != null && devices2.webSocketManager != null && this.devices.webSocketManager.isTimerOccupyingSlider) {
                    z = true;
                }
                if (!z2 && !z) {
                    this.slider.setPosition();
                }
            }
            viewCurrentTime();
            viewSetupTime();
            int i5 = stage;
            this.oldStage = i5;
            this.oldPower = this.power;
            BleTimerManager bleTimerManager2 = this.bleTimerManager;
            if (bleTimerManager2 != null) {
                bleTimerManager2.onStageChanged(i5);
            }
        }
    }

    public void setStageButtonsSocket(String str) {
        Log.i(TAG, "setStageButtonsSocket stage: " + str + " and old Stage " + socketOldStage);
        if (str == null) {
            Log.w(TAG, "setStageButtonsSocket: strStage is null");
        }
        if (this.btnHeater == null || this.btnPump == null || this.btnVentilation == null) {
            Log.w(TAG, "setStageButtonsSocket: buttons not initialized");
            return;
        }
        str.hashCode();
        switch (str) {
            case "blocking":
            case "unknown":
                if (!str.equals(socketOldStage)) {
                    this.btnHeater.setBackgroundResource(R.drawable.new_inactive_heating_btn);
                    this.btnHeater.setTag("0");
                    this.btnPump.setBackgroundResource(R.drawable.new_inactive_pump_btn);
                    this.btnPump.setTag("0");
                    isHeatingSocketCommandCanBeSent = false;
                    isCirculationSocketCommandCanBeSent = false;
                    this.btnHeater.setAlpha(0.3f);
                    this.btnPump.setAlpha(0.3f);
                    this.btnVentilation.setAlpha(0.3f);
                    this.btnHeater.setClickable(false);
                    this.btnPump.setClickable(false);
                    this.btnVentilation.setClickable(false);
                    break;
                }
                break;
            case "circulation":
                if (!str.equals(socketOldStage)) {
                    this.btnPump.setBackgroundResource(R.drawable.new_active_pump_btn);
                    this.btnPump.setTag("1");
                    this.btnVentilation.setBackgroundResource(R.drawable.new_active_ventilation_btn);
                    isBleHeatingCommandCanBeSent = false;
                    this.btnVentilation.setTag("1");
                    this.btnHeater.setBackgroundResource(R.drawable.new_inactive_heating_btn);
                    this.btnHeater.setTag("0");
                    isCirculationSocketCommandCanBeSent = true;
                    isHeatingSocketCommandCanBeSent = false;
                    this.btnHeater.setAlpha(0.3f);
                    this.btnPump.setAlpha(1.0f);
                    this.btnVentilation.setAlpha(1.0f);
                    this.btnHeater.setClickable(false);
                    this.btnPump.setClickable(true);
                    this.btnVentilation.setClickable(true);
                    break;
                }
                break;
            case "stop":
                if (!str.equals(socketOldStage)) {
                    this.btnPump.setBackgroundResource(R.drawable.new_inactive_pump_btn);
                    this.btnPump.setTag("0");
                    this.btnVentilation.setBackgroundResource(R.drawable.new_inactive_ventilation_btn);
                    this.btnVentilation.setTag("0");
                    this.btnHeater.setBackgroundResource(R.drawable.new_inactive_heating_btn);
                    this.btnHeater.setTag("0");
                    isCirculationSocketCommandCanBeSent = false;
                    isHeatingSocketCommandCanBeSent = false;
                    this.btnHeater.setAlpha(0.3f);
                    this.btnPump.setAlpha(0.3f);
                    this.btnVentilation.setAlpha(0.3f);
                    this.btnHeater.setClickable(false);
                    this.btnPump.setClickable(false);
                    this.btnVentilation.setClickable(false);
                    break;
                }
                break;
            case "wait":
                if (!str.equals(socketOldStage)) {
                    this.btnPump.setBackgroundResource(R.drawable.new_inactive_pump_btn);
                    this.btnPump.setTag("0");
                    this.btnVentilation.setBackgroundResource(R.drawable.new_inactive_ventilation_btn);
                    this.btnVentilation.setTag("0");
                    this.btnHeater.setBackgroundResource(R.drawable.new_active_heating_btn);
                    isBleCirculationCommandCanBeSent = false;
                    this.btnHeater.setTag("1");
                    isCirculationSocketCommandCanBeSent = false;
                    isHeatingSocketCommandCanBeSent = true;
                    this.btnHeater.setAlpha(1.0f);
                    this.btnPump.setAlpha(0.3f);
                    this.btnVentilation.setAlpha(0.3f);
                    this.btnHeater.setClickable(true);
                    this.btnPump.setClickable(false);
                    this.btnVentilation.setClickable(false);
                    break;
                }
                break;
            case "work":
                if (!str.equals(socketOldStage)) {
                    this.btnHeater.setBackgroundResource(R.drawable.new_active_heating_btn);
                    isBleCirculationCommandCanBeSent = false;
                    this.btnHeater.setTag("1");
                    this.btnPump.setBackgroundResource(R.drawable.new_inactive_pump_btn);
                    this.btnPump.setTag("0");
                    isCirculationSocketCommandCanBeSent = false;
                    isHeatingSocketCommandCanBeSent = true;
                    this.btnHeater.setAlpha(1.0f);
                    this.btnPump.setAlpha(0.3f);
                    this.btnVentilation.setAlpha(0.3f);
                    this.btnHeater.setClickable(true);
                    this.btnPump.setClickable(false);
                    this.btnVentilation.setClickable(false);
                    break;
                }
                break;
            case "ready":
                if (!str.equals(socketOldStage)) {
                    Log.i(TAG, "setStageButtonsSocket READY STAGE");
                    this.btnHeater.setBackgroundResource(R.drawable.new_inactive_heating_btn);
                    this.btnHeater.setTag("0");
                    this.btnPump.setBackgroundResource(R.drawable.new_inactive_pump_btn);
                    this.btnPump.setTag("0");
                    this.btnVentilation.setBackgroundResource(R.drawable.new_inactive_ventilation_btn);
                    this.btnVentilation.setTag("0");
                    isHeatingSocketCommandCanBeSent = true;
                    isCirculationSocketCommandCanBeSent = true;
                    this.btnHeater.setAlpha(1.0f);
                    this.btnPump.setAlpha(1.0f);
                    this.btnVentilation.setAlpha(1.0f);
                    this.btnHeater.setClickable(true);
                    this.btnPump.setClickable(true);
                    this.btnVentilation.setClickable(true);
                    break;
                }
                break;
            default:
                if (!str.equals(socketOldStage)) {
                    this.btnHeater.setBackgroundResource(R.drawable.new_inactive_heating_btn);
                    this.btnHeater.setTag("0");
                    this.btnPump.setBackgroundResource(R.drawable.new_inactive_pump_btn);
                    this.btnPump.setTag("0");
                    isHeatingSocketCommandCanBeSent = true;
                    isCirculationSocketCommandCanBeSent = true;
                    this.btnHeater.setAlpha(1.0f);
                    this.btnPump.setAlpha(1.0f);
                    this.btnVentilation.setAlpha(1.0f);
                    this.btnHeater.setClickable(true);
                    this.btnPump.setClickable(false);
                    this.btnVentilation.setClickable(true);
                    break;
                }
                break;
        }
    }

    private int calcStageBinar5S(int i, int i2) {
        if (i == 0) {
            if (i2 != 2) {
                return i2 != 4 ? 1 : 6;
            }
            return 12;
        }
        if (i == 1) {
            if (i2 != 0) {
                return i2 != 1 ? 1 : 7;
            }
            return 11;
        }
        if (i == 2) {
            return (i2 == 0 || i2 == 1 || i2 == 3 || i2 == 4 || i2 == 5 || i2 != 6) ? 13 : 14;
        }
        if (i != 3) {
            return i == 4 ? 4 : 1;
        }
        if (i2 == 0) {
            this.power = 1;
            return 3;
        }
        if (i2 != 2) {
            switch (i2) {
                case 4:
                case 6:
                    return 12;
                case 5:
                    return 11;
                case 7:
                    return 10;
                case 8:
                    this.power = 2;
                    return 3;
                default:
                    return 3;
            }
        }
        this.power = 3;
        return 3;
    }

    private int calcStage14TC10(int i, int i2) {
        if (i == 0) {
            if (i2 != 2) {
                return i2 != 4 ? 1 : 6;
            }
            return 12;
        }
        if (i == 1) {
            if (i2 != 0) {
                return i2 != 1 ? 1 : 7;
            }
            return 11;
        }
        if (i == 2) {
            return (i2 == 0 || i2 == 1 || i2 == 3 || i2 == 4 || i2 == 5 || i2 != 6) ? 13 : 14;
        }
        if (i != 3) {
            return i == 4 ? 4 : 1;
        }
        if (i2 == 0) {
            this.power = 1;
            return 3;
        }
        if (i2 != 2) {
            switch (i2) {
                case 4:
                case 6:
                    return 12;
                case 5:
                    return 11;
                case 7:
                    return 10;
                case 8:
                    this.power = 2;
                    return 3;
                default:
                    return 3;
            }
        }
        this.power = 3;
        return 3;
    }

    private int calcStage14TCMini(int i, int i2) {
        if (i == 0) {
            if (i2 != 2) {
                return i2 != 42 ? 1 : 6;
            }
            return 12;
        }
        if (i == 1) {
            if (i2 != 0) {
                return i2 != 1 ? 1 : 7;
            }
            return 11;
        }
        if (i == 2) {
            return (i2 == 0 || i2 == 1 || i2 == 3 || i2 == 4 || i2 == 5 || i2 != 6) ? 13 : 14;
        }
        if (i != 3) {
            return i == 4 ? 4 : 1;
        }
        if (i2 == 0) {
            this.power = 1;
            return 3;
        }
        if (i2 == 2) {
            this.power = 3;
            return 3;
        }
        if (i2 == 8) {
            this.power = 2;
            return 3;
        }
        if (i2 == 13) {
            return 10;
        }
        if (i2 == 33 || i2 == 30 || i2 == 31) {
            return 12;
        }
        if (i2 != 40) {
            return i2 != 41 ? 3 : 10;
        }
        return 11;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0033 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:31:0x0037  */
    /* JADX WARN: Code duplicated, block: B:33:0x003a  */
    /* JADX WARN: Code duplicated, block: B:35:0x003f  */
    /* JADX WARN: Code duplicated, block: B:37:0x0044  */
    /* JADX WARN: Code duplicated, block: B:39:0x0048  */
    /* JADX WARN: Code duplicated, block: B:41:0x004b  */
    /* JADX WARN: Code duplicated, block: B:43:0x004f  */
    /* JADX WARN: Code duplicated, block: B:45:0x0052  */
    /* JADX WARN: Code duplicated, block: B:47:0x0055  */
    /* JADX WARN: Code duplicated, block: B:49:0x0058  */
    private int calcStageBinar10(int i, int i2) {
        if (i == 0) {
            return 1;
        }
        if (i == 1) {
            return (i2 == 0 || i2 == 1 || i2 == 3) ? 13 : 11;
        }
        if (i == 2) {
            if (i2 != 4) {
                return i2 != 6 ? 13 : 12;
            }
            return 14;
        }
        if (i != 3) {
            if (i == 4) {
                return 4;
            }
            return i == 6 ? 6 : 1;
        }
        switch (i2) {
            case 0:
                this.power = 1;
                return 3;
            case 1:
            case 11:
                this.power = 2;
                return 3;
            case 2:
            case 12:
                this.power = 3;
                return 3;
            case 3:
            case 13:
                this.power = 4;
                return 3;
            case 4:
            case 14:
                this.power = 5;
                return 3;
            case 5:
            case 15:
                this.power = 6;
                return 3;
            case 6:
            case 16:
                this.power = 7;
                return 3;
            case 7:
            case 17:
                this.power = 8;
                return 3;
            case 8:
            case 18:
                this.power = 9;
                return 3;
            case 9:
            case 19:
                this.power = 10;
                return 3;
            case 10:
            case 20:
                this.power = 11;
                return 3;
            case 21:
            case 22:
            case 23:
                return 12;
            default:
                switch (i2) {
                    case 25:
                        this.power = 1;
                        return 3;
                    case 26:
                        this.power = 2;
                        return 3;
                    case 27:
                        this.power = 3;
                        return 3;
                    case 28:
                        return 12;
                    case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HORIZONTAL_BIAS /* 29 */:
                        return 11;
                    case 30:
                        return 10;
                    default:
                        switch (i2) {
                            case 50:
                                this.power = 1;
                                return 3;
                            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_TAG /* 51 */:
                                this.power = 2;
                                return 3;
                            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_BASELINE_TO_TOP_OF /* 52 */:
                                this.power = 3;
                                return 3;
                            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_BASELINE_TO_BOTTOM_OF /* 53 */:
                                this.power = 4;
                                return 3;
                            case ConstraintLayout.LayoutParams.Table.LAYOUT_MARGIN_BASELINE /* 54 */:
                                this.power = 5;
                                return 3;
                            case ConstraintLayout.LayoutParams.Table.LAYOUT_GONE_MARGIN_BASELINE /* 55 */:
                                this.power = 6;
                                return 3;
                            case 56:
                                this.power = 7;
                                return 3;
                            case 57:
                                this.power = 8;
                                return 3;
                            case 58:
                                this.power = 9;
                                return 3;
                            case 59:
                                this.power = 10;
                                return 3;
                            default:
                                return 3;
                        }
                }
        }
    }

    private int calcStagePlanars(int i, int i2) {
        Log.i(TAG, "calcStagePlanars, stage:" + i + ", mode:" + i2);
        if (i == 0) {
            return 1;
        }
        if (i == 1) {
            return (i2 == 0 || i2 == 1 || i2 != 2) ? 13 : 11;
        }
        if (i == 2) {
            return i2 != 4 ? 13 : 14;
        }
        if (i != 3) {
            return i == 4 ? 4 : 1;
        }
        this.power = 0;
        if (i2 == 0 || i2 == 2) {
            return 3;
        }
        if (i2 == 21) {
            return 12;
        }
        if (i2 == 29) {
            return 11;
        }
        if (i2 == 35) {
            return 5;
        }
        switch (i2) {
            default:
                switch (i2) {
                    case 40:
                    case 41:
                    case 42:
                    case 43:
                    case 44:
                    case 45:
                    case 46:
                    case 47:
                    case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE /* 48 */:
                    case ConstraintLayout.LayoutParams.Table.LAYOUT_EDITOR_ABSOLUTEX /* 49 */:
                        return 5;
                }
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
                return 3;
        }
    }

    public void setStatus(int[] iArr) {
        int i;
        TextView textView;
        if (iArr == null || iArr.length < 20) {
            StringBuilder sb = new StringBuilder("setStatus: buf is null or too short (length=");
            sb.append(iArr != null ? Integer.valueOf(iArr.length) : "null");
            sb.append(")");
            Log.w(TAG, sb.toString());
            return;
        }
        if (this.timerNoStatus != 0 || this.isChange_1 || (i = iArr[10]) <= 5 || i >= 255) {
            return;
        }
        tempDefined = iArr[1];
        int i2 = faultCode;
        faultCode = iArr[3];
        tempAir = (short) ((iArr[4] * 256) + iArr[5]);
        tempPanel = (short) ((iArr[6] * 256) + iArr[7]);
        tempLiq = (short) ((iArr[8] * 256) + iArr[9]);
        this.voltage = i / 10.0f;
        workTimeCurrent = (iArr[11] * 256) + iArr[12];
        int i3 = stage;
        stage = iArr[13];
        isWarmingUp = iArr[14] == 1;
        ecoMode = iArr[15];
        if (((iArr[17] >> 3) & 7) > 0) {
            stage = 6;
        }
        int i4 = this._stage;
        int i5 = iArr[18];
        this.isChangeStageMode = (i4 == i5 && this._mode == iArr[19]) ? false : true;
        this._stage = i5;
        this._mode = iArr[19];
        this.power = 0;
        Log.i(TAG, "setStatus, stage:" + this._stage + ", mode:" + this._mode);
        if (this._stage == 0 && this._mode == 1 && (textView = this.textCardHeaterStage) != null) {
            textView.setText(this.activity.getString(R.string.modeHeater_ready));
            this.iconCardHeaterStage.setImageResource(R.drawable.modem_update_done_icon);
            this.textCardHeaterStage.setTextColor(ContextCompat.getColor(MyApplication.getAppContext(), R.color.stage_green_color));
            ImageButton imageButton = this.btnHeater;
            if (imageButton != null) {
                imageButton.setAlpha(1.0f);
            }
            ImageButton imageButton2 = this.btnPump;
            if (imageButton2 != null) {
                imageButton2.setAlpha(1.0f);
            }
            ImageButton imageButton3 = this.btnVentilation;
            if (imageButton3 != null) {
                imageButton3.setAlpha(1.0f);
            }
        }
        int i6 = this._stage;
        if (i6 > 0 || this._mode > 0) {
            if (isBinar10) {
                stage = calcStageBinar10(i6, this._mode);
            } else if (isPreheater) {
                if (is14Tc10Mosfet) {
                    stage = calcStage14TC10(i6, this._mode);
                } else if (is14TcMiniMosfet) {
                    stage = calcStage14TCMini(i6, this._mode);
                } else {
                    stage = calcStageBinar5S(i6, this._mode);
                }
            } else {
                stage = calcStagePlanars(i6, this._mode);
            }
        }
        Devices devices = this.devices;
        if (devices != null && devices.listDrawer != null && this.devices.listDrawerPosition >= 0 && this.devices.listDrawerPosition < this.devices.listDrawer.size()) {
            this.devices.listDrawer.get(this.devices.listDrawerPosition).heaterMode = stage;
            Log.i(TAG, "heaterMode:" + stage);
        }
        BleTimerManager bleTimerManager = this.bleTimerManager;
        boolean z = bleTimerManager != null && bleTimerManager.isTimerVisible;
        if (stage != i3 || this.isChangeStageMode || needsFullStageRedraw) {
            needsFullStageRedraw = false;
            BleTimerManager bleTimerManager2 = this.bleTimerManager;
            if (bleTimerManager2 != null) {
                bleTimerManager2.onStageChanged(stage);
                z = this.bleTimerManager.isTimerVisible;
            }
            if (this.btnHeater == null || this.btnPump == null || this.btnVentilation == null) {
                Log.w(TAG, "setStatus: button views not initialized, skipping stage UI update");
            } else {
                switch (stage) {
                    case 2:
                    case 3:
                        changeButton(R.drawable.heating_active_icon);
                        TextView textView2 = this.stageValue;
                        if (textView2 != null && !z) {
                            if (this.power > 0) {
                                textView2.setText(String.format(this.activity.getString(R.string.modeHeater_power), Integer.valueOf(this.power)));
                            } else {
                                textView2.setText(this.activity.getString(R.string.modeHeater_working));
                            }
                        }
                        TextView textView3 = this.textCardHeaterStage;
                        if (textView3 != null) {
                            if (this.power > 0) {
                                textView3.setText(String.format(this.activity.getString(R.string.modeHeater_power), Integer.valueOf(this.power)));
                                this.iconCardHeaterStage.setImageResource(R.drawable.dialog_info_icon);
                                this.textCardHeaterStage.setTextColor(ContextCompat.getColor(MyApplication.getAppContext(), R.color.stage_blue_color));
                            } else {
                                textView3.setText(this.activity.getString(R.string.modeHeater_working));
                                this.iconCardHeaterStage.setImageResource(R.drawable.dialog_info_icon);
                                this.textCardHeaterStage.setTextColor(ContextCompat.getColor(MyApplication.getAppContext(), R.color.stage_blue_color));
                            }
                        }
                        isBleCirculationCommandCanBeSent = false;
                        if (!this.isECO) {
                            this.btnHeater.setBackgroundResource(R.drawable.new_active_heating_btn);
                        } else {
                            this.btnHeater.setBackgroundResource(R.drawable.active_heating_btn);
                        }
                        this.btnHeater.setAlpha(1.0f);
                        this.btnPump.setAlpha(0.3f);
                        this.btnVentilation.setAlpha(0.3f);
                        this.btnPump.setClickable(false);
                        this.btnVentilation.setClickable(false);
                        this.btnHeater.setTag("1");
                        break;
                    case 4:
                        changeButton(R.drawable.heating_inactive_icon);
                        TextView textView4 = this.stageValue;
                        if (textView4 != null && !z) {
                            if (this.isECO) {
                                textView4.setText(this.activity.getString(R.string.modeHeater_completion));
                            } else {
                                textView4.setText(this.activity.getString(R.string.new_modeHeater_stopped));
                            }
                        }
                        if (this.textCardHeaterStage != null) {
                            this.iconCardHeaterStage.setImageResource(R.drawable.dialog_info_icon);
                            this.textCardHeaterStage.setText(this.activity.getString(R.string.new_modeHeater_stopped));
                            this.textCardHeaterStage.setTextColor(ContextCompat.getColor(MyApplication.getAppContext(), R.color.stage_blue_color));
                        }
                        this.btnHeater.setClickable(false);
                        this.btnHeater.setAlpha(0.3f);
                        this.btnPump.setClickable(false);
                        this.btnPump.setAlpha(0.3f);
                        this.btnVentilation.setAlpha(0.3f);
                        this.btnVentilation.setClickable(false);
                        break;
                    case 5:
                        if (isPreheater) {
                            changeButton(R.drawable.active_pump_icon);
                            TextView textView5 = this.stageValue;
                            if (textView5 != null && !z) {
                                if (this.isECO) {
                                    textView5.setText(this.activity.getString(R.string.modeHeater_pump));
                                } else {
                                    textView5.setText(this.activity.getString(R.string.new_modeHeater_pump));
                                }
                            }
                            TextView textView6 = this.textCardHeaterStage;
                            if (textView6 != null) {
                                textView6.setText(this.activity.getString(R.string.new_modeHeater_pump));
                                this.iconCardHeaterStage.setImageResource(R.drawable.dialog_info_icon);
                                this.textCardHeaterStage.setTextColor(ContextCompat.getColor(MyApplication.getAppContext(), R.color.stage_blue_color));
                            }
                            isBleHeatingCommandCanBeSent = false;
                            if (!this.isECO) {
                                this.btnPump.setBackgroundResource(R.drawable.new_active_pump_btn);
                            } else {
                                this.btnPump.setBackgroundResource(R.drawable.active_pump_btn);
                            }
                            this.btnPump.setTag("1");
                            this.btnPump.setAlpha(1.0f);
                            this.btnHeater.setTag("0");
                            isBleCirculationCommandCanBeSent = true;
                            if (!this.isECO) {
                                this.btnHeater.setBackgroundResource(R.drawable.new_inactive_heating_btn);
                            } else {
                                this.btnHeater.setBackgroundResource(R.drawable.inactive_heating_btn);
                            }
                        } else {
                            changeButton(R.drawable.blow_vent_icon);
                            TextView textView7 = this.stageValue;
                            if (textView7 != null && !z) {
                                if (this.isECO) {
                                    textView7.setText(this.activity.getString(R.string.modeHeater_ventilation));
                                } else {
                                    textView7.setText(this.activity.getString(R.string.new_modeHeater_ventilation));
                                }
                            }
                            TextView textView8 = this.textCardHeaterStage;
                            if (textView8 != null) {
                                textView8.setText(this.activity.getString(R.string.new_modeHeater_ventilation));
                                this.iconCardHeaterStage.setImageResource(R.drawable.dialog_info_icon);
                                this.textCardHeaterStage.setTextColor(ContextCompat.getColor(MyApplication.getAppContext(), R.color.stage_blue_color));
                            }
                            isBleHeatingCommandCanBeSent = false;
                            if (!this.isECO) {
                                this.btnVentilation.setBackgroundResource(R.drawable.new_active_ventilation_btn);
                            } else {
                                this.btnVentilation.setBackgroundResource(R.drawable.active_ventilation_btn);
                            }
                            this.btnHeater.setAlpha(0.3f);
                            this.btnHeater.setClickable(false);
                            this.btnVentilation.setTag("1");
                            this.btnVentilation.setAlpha(1.0f);
                            this.btnHeater.setTag("0");
                            isBleCirculationCommandCanBeSent = true;
                            if (!this.isECO) {
                                this.btnHeater.setBackgroundResource(R.drawable.new_inactive_heating_btn);
                            } else {
                                this.btnHeater.setBackgroundResource(R.drawable.inactive_heating_btn);
                            }
                        }
                        break;
                    case 6:
                        changeButton(R.drawable.active_refill_icon);
                        TextView textView9 = this.stageValue;
                        if (textView9 != null && !z) {
                            textView9.setText(this.activity.getString(R.string.modeHeater_refill));
                        }
                        TextView textView10 = this.textCardHeaterStage;
                        if (textView10 != null) {
                            textView10.setText(this.activity.getString(R.string.modeHeater_refill));
                            this.iconCardHeaterStage.setImageResource(R.drawable.dialog_info_icon);
                            this.textCardHeaterStage.setTextColor(ContextCompat.getColor(MyApplication.getAppContext(), R.color.stage_blue_color));
                        }
                        if (!this.isECO) {
                            ImageButton imageButton4 = this.btnRefill;
                            if (imageButton4 != null) {
                                imageButton4.setBackgroundResource(R.drawable.active_eco_btn);
                            }
                        } else {
                            ImageButton imageButton5 = this.btnRefill;
                            if (imageButton5 != null) {
                                imageButton5.setBackgroundResource(R.drawable.active_eco_btn);
                            }
                        }
                        ImageButton imageButton6 = this.btnRefill;
                        if (imageButton6 != null) {
                            imageButton6.setTag("1");
                        }
                        break;
                    case 7:
                    case 8:
                    default:
                        changeButton(R.drawable.slider_logo);
                        TextView textView11 = this.stageValue;
                        if (textView11 != null) {
                            if (this.isECO) {
                                textView11.setText(this.activity.getString(R.string.modeHeater_stopped));
                            } else {
                                textView11.setText(this.activity.getString(R.string.new_modeHeater_stopped));
                            }
                        }
                        if (stage != i3) {
                            if (!this.isECO) {
                                this.btnHeater.setBackgroundResource(R.drawable.new_inactive_heating_btn);
                                this.btnPump.setBackgroundResource(R.drawable.new_inactive_pump_btn);
                                this.btnVentilation.setBackgroundResource(R.drawable.new_inactive_ventilation_btn);
                                ImageButton imageButton7 = this.btnRefill;
                                if (imageButton7 != null) {
                                    imageButton7.setBackgroundResource(R.drawable.inactive_eco_btn);
                                }
                            } else {
                                this.btnHeater.setBackgroundResource(R.drawable.inactive_heating_btn);
                                this.btnPump.setBackgroundResource(R.drawable.inactive_pump_btn);
                                this.btnVentilation.setBackgroundResource(R.drawable.inactive_ventilation_btn);
                                ImageButton imageButton8 = this.btnRefill;
                                if (imageButton8 != null) {
                                    imageButton8.setBackgroundResource(R.drawable.inactive_eco_btn);
                                }
                            }
                            this.btnHeater.setAlpha(1.0f);
                            this.btnPump.setAlpha(1.0f);
                            this.btnVentilation.setAlpha(1.0f);
                            this.btnHeater.setTag("0");
                            this.btnPump.setTag("0");
                            this.btnVentilation.setTag("0");
                            ImageButton imageButton9 = this.btnEco;
                            if (imageButton9 != null) {
                                imageButton9.setTag("0");
                            }
                            ImageButton imageButton10 = this.btnRefill;
                            if (imageButton10 != null) {
                                imageButton10.setTag("0");
                            }
                        }
                        TextView textView12 = this.textCardHeaterStage;
                        if (textView12 != null) {
                            textView12.setText(this.activity.getString(R.string.modeHeater_ready));
                            this.iconCardHeaterStage.setImageResource(R.drawable.modem_update_done_icon);
                            this.textCardHeaterStage.setTextColor(ContextCompat.getColor(MyApplication.getAppContext(), R.color.stage_green_color));
                        }
                        isBleHeatingCommandCanBeSent = this.btnHeater.getAlpha() != 0.3f;
                        isBleCirculationCommandCanBeSent = (this.btnPump.getAlpha() == 0.3f || this.btnVentilation.getAlpha() == 0.3f) ? false : true;
                        break;
                    case 9:
                        changeButton(R.drawable.active_eco_btn);
                        TextView textView13 = this.stageValue;
                        if (textView13 != null && !z) {
                            textView13.setText(this.activity.getString(R.string.modeHeater_eco));
                        }
                        TextView textView14 = this.textCardHeaterStage;
                        if (textView14 != null) {
                            textView14.setText(this.activity.getString(R.string.modeHeater_eco));
                            this.iconCardHeaterStage.setImageResource(R.drawable.dialog_info_icon);
                            this.textCardHeaterStage.setTextColor(ContextCompat.getColor(MyApplication.getAppContext(), R.color.stage_blue_color));
                        }
                        isBleCirculationCommandCanBeSent = false;
                        if (!this.isECO) {
                            this.btnHeater.setBackgroundResource(R.drawable.new_active_heating_btn);
                        } else {
                            this.btnHeater.setBackgroundResource(R.drawable.active_heating_btn);
                        }
                        this.btnHeater.setAlpha(1.0f);
                        this.btnPump.setAlpha(0.3f);
                        this.btnVentilation.setAlpha(0.3f);
                        this.btnPump.setClickable(false);
                        this.btnVentilation.setClickable(false);
                        this.btnHeater.setTag("1");
                        ImageButton imageButton11 = this.btnEco;
                        if (imageButton11 != null) {
                            imageButton11.setTag("1");
                        }
                        break;
                    case 10:
                        changeButton(R.drawable.active_pump_icon);
                        TextView textView15 = this.stageValue;
                        if (textView15 != null && !z) {
                            if (this.isECO) {
                                textView15.setText(this.activity.getString(R.string.modeHeater_pump));
                            } else {
                                textView15.setText(this.activity.getString(R.string.new_modeHeater_pump));
                            }
                        }
                        TextView textView16 = this.textCardHeaterStage;
                        if (textView16 != null) {
                            textView16.setText(this.activity.getString(R.string.new_modeHeater_pump));
                            this.iconCardHeaterStage.setImageResource(R.drawable.dialog_info_icon);
                            this.textCardHeaterStage.setTextColor(ContextCompat.getColor(MyApplication.getAppContext(), R.color.stage_blue_color));
                        }
                        isBleHeatingCommandCanBeSent = false;
                        if (!this.isECO) {
                            this.btnPump.setBackgroundResource(R.drawable.new_active_pump_btn);
                        } else {
                            this.btnPump.setBackgroundResource(R.drawable.active_pump_btn);
                        }
                        this.btnPump.setTag("1");
                        this.btnPump.setAlpha(1.0f);
                        this.btnHeater.setTag("0");
                        isBleCirculationCommandCanBeSent = true;
                        if (!this.isECO) {
                            this.btnHeater.setBackgroundResource(R.drawable.new_inactive_heating_btn);
                        } else {
                            this.btnHeater.setBackgroundResource(R.drawable.inactive_heating_btn);
                        }
                        break;
                    case 11:
                        changeButton(R.drawable.heating_inactive_icon);
                        TextView textView17 = this.stageValue;
                        if (textView17 != null && !z) {
                            textView17.setText(this.activity.getString(R.string.modeHeater_waiting));
                        }
                        TextView textView18 = this.textCardHeaterStage;
                        if (textView18 != null) {
                            textView18.setText(this.activity.getString(R.string.modeHeater_waiting));
                            this.iconCardHeaterStage.setImageResource(R.drawable.dialog_info_icon);
                            this.textCardHeaterStage.setTextColor(ContextCompat.getColor(MyApplication.getAppContext(), R.color.stage_blue_color));
                        }
                        isBleCirculationCommandCanBeSent = false;
                        if (!this.isECO) {
                            this.btnHeater.setBackgroundResource(R.drawable.new_active_heating_btn);
                        } else {
                            this.btnHeater.setBackgroundResource(R.drawable.active_heating_btn);
                        }
                        this.btnHeater.setAlpha(1.0f);
                        this.btnPump.setAlpha(0.3f);
                        this.btnVentilation.setAlpha(0.3f);
                        this.btnPump.setClickable(false);
                        this.btnVentilation.setClickable(false);
                        this.btnHeater.setTag("1");
                        break;
                    case 12:
                        changeButton(R.drawable.blow_vent_icon);
                        TextView textView19 = this.stageValue;
                        if (textView19 != null && !z) {
                            textView19.setText(this.activity.getString(R.string.modeHeater_blowing));
                        }
                        TextView textView20 = this.textCardHeaterStage;
                        if (textView20 != null) {
                            textView20.setText(this.activity.getString(R.string.modeHeater_blowing));
                            this.iconCardHeaterStage.setImageResource(R.drawable.dialog_info_icon);
                            this.textCardHeaterStage.setTextColor(ContextCompat.getColor(MyApplication.getAppContext(), R.color.stage_blue_color));
                        }
                        isBleCirculationCommandCanBeSent = false;
                        if (!this.isECO) {
                            this.btnHeater.setBackgroundResource(R.drawable.new_active_heating_btn);
                        } else {
                            this.btnHeater.setBackgroundResource(R.drawable.active_heating_btn);
                        }
                        this.btnHeater.setAlpha(1.0f);
                        this.btnPump.setAlpha(0.3f);
                        this.btnVentilation.setAlpha(0.3f);
                        this.btnPump.setClickable(false);
                        this.btnVentilation.setClickable(false);
                        this.btnHeater.setTag("1");
                        break;
                    case 13:
                        changeButton(R.drawable.heating_active_icon);
                        TextView textView21 = this.stageValue;
                        if (textView21 != null && !z) {
                            textView21.setText(this.activity.getString(R.string.modeHeater_ignition));
                        }
                        TextView textView22 = this.textCardHeaterStage;
                        if (textView22 != null) {
                            textView22.setText(this.activity.getString(R.string.ble_modeHeater_ignition));
                            this.iconCardHeaterStage.setImageResource(R.drawable.dialog_info_icon);
                            this.textCardHeaterStage.setTextColor(ContextCompat.getColor(MyApplication.getAppContext(), R.color.stage_blue_color));
                        }
                        isBleCirculationCommandCanBeSent = false;
                        if (!this.isECO) {
                            this.btnHeater.setBackgroundResource(R.drawable.new_active_heating_btn);
                        } else {
                            this.btnHeater.setBackgroundResource(R.drawable.active_heating_btn);
                        }
                        this.btnHeater.setAlpha(1.0f);
                        this.btnPump.setAlpha(0.3f);
                        this.btnVentilation.setAlpha(0.3f);
                        this.btnPump.setClickable(false);
                        this.btnVentilation.setClickable(false);
                        this.btnHeater.setTag("1");
                        break;
                    case 14:
                        changeButton(R.drawable.heating_active_icon);
                        TextView textView23 = this.stageValue;
                        if (textView23 != null && !z) {
                            textView23.setText(this.activity.getString(R.string.modeHeater_heating));
                        }
                        TextView textView24 = this.textCardHeaterStage;
                        if (textView24 != null) {
                            textView24.setText(this.activity.getString(R.string.modeHeater_heating));
                            this.iconCardHeaterStage.setImageResource(R.drawable.dialog_info_icon);
                            this.textCardHeaterStage.setTextColor(ContextCompat.getColor(MyApplication.getAppContext(), R.color.stage_blue_color));
                        }
                        isBleCirculationCommandCanBeSent = false;
                        if (!this.isECO) {
                            this.btnHeater.setBackgroundResource(R.drawable.new_active_heating_btn);
                        } else {
                            this.btnHeater.setBackgroundResource(R.drawable.active_heating_btn);
                        }
                        this.btnHeater.setAlpha(1.0f);
                        this.btnPump.setAlpha(0.3f);
                        this.btnVentilation.setAlpha(0.3f);
                        this.btnPump.setClickable(false);
                        this.btnVentilation.setClickable(false);
                        this.btnHeater.setTag("1");
                        break;
                }
            }
            Devices devices2 = this.devices;
            boolean z2 = (devices2 == null || devices2.webSocketManager == null || !this.devices.webSocketManager.isTimerOccupyingSlider) ? false : true;
            if (!z && !z2) {
                this.slider.setPosition();
            }
        }
        if (i2 != faultCode) {
            this.isHideFaultCode = false;
            viewFaultCode();
            if (isPu28Protocol1 && faultCode > 0) {
                Intent intent = new Intent(Intents.INTENT_BLE_HEATER_ERROR_DIALOG);
                intent.putExtra(Intents.INTENT_HEATER_ERROR_CODE, faultCode);
                intent.putExtra(Intents.INTENT_HEATER_ERROR_NAME, faultName);
                intent.putExtra(Intents.INTENT_HEATER_ERROR_RECOMMENDATION, faultRecommendation);
                this.activity.sendBroadcast(intent);
                Intent intent2 = new Intent(Intents.MAIN_BROADCAST_ACTION);
                intent2.putExtra(Intents.INTENT_SHOW_BLE_HEATER_ERROR_MAIN, true);
                intent2.putExtra(Intents.INTENT_HEATER_ERROR_CODE, faultCode);
                intent2.putExtra(Intents.INTENT_HEATER_ERROR_NAME, faultName);
                this.activity.sendBroadcast(intent2);
            }
        }
        viewVoltage();
        viewTemperature();
        BleTimerManager bleTimerManager3 = this.bleTimerManager;
        if (bleTimerManager3 == null || !bleTimerManager3.isTimerVisible) {
            viewCurrentTime();
            viewSetupTime();
        }
        if (isPreheater) {
            return;
        }
        BleTimerManager bleTimerManager4 = this.bleTimerManager;
        if (bleTimerManager4 == null || !bleTimerManager4.isTimerVisible) {
            this.slider.setPosition(tempDefined);
        }
    }

    public void setTextTimers(String str) {
        if (this.textTimer != null) {
            if (str.equals("--")) {
                this.textTimer.setText(R.string.timer);
                ImageButton imageButton = this.btnTimer;
                if (imageButton != null) {
                    imageButton.setBackgroundResource(R.drawable.inactive_btn_background);
                    return;
                }
                return;
            }
            this.textTimer.setText(str);
            ImageButton imageButton2 = this.btnTimer;
            if (imageButton2 != null) {
                imageButton2.setBackgroundResource(R.drawable.active_btn_bg);
            }
        }
    }

    public void viewVoltage() {
        float f = this.voltage;
        double d = f;
        if (d <= 6.0d) {
            f = (float) (d + 25.5d);
        }
        if (this.textVoltage == null || this.textVoltageSimple == null) {
            return;
        }
        String str = String.format(Locale.ENGLISH, "%02.1f", Float.valueOf(f));
        this.textVoltage.setText(str + this.activity.getString(R.string.voltage));
        this.textVoltageSimple.setText(str + this.activity.getString(R.string.voltage));
    }

    public void viewDragonflyNoVoltage() {
        TextView textView = this.textVoltage;
        if (textView != null) {
            textView.setText("--");
        }
        TextView textView2 = this.textVoltageSimple;
        if (textView2 != null) {
            textView2.setText("--");
        }
    }

    public void viewDragonflyNoTemp() {
        TextView textView = this.textTemp;
        if (textView != null) {
            textView.setText("--");
        }
        TextView textView2 = this.textTempSimple;
        if (textView2 != null) {
            textView2.setText("--");
        }
    }

    public void viewTemperatureFix() {
        viewTemperature();
    }

    public void viewTemperature() {
        this.activity.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.Control$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m239lambda$viewTemperature$4$comddinformadversControl();
            }
        });
    }

    /* JADX INFO: renamed from: lambda$viewTemperature$4$com-ddinform-advers-Control, reason: not valid java name */
    /* synthetic */ void m239lambda$viewTemperature$4$comddinformadversControl() {
        String string;
        int i;
        if (this.textTemp == null || this.textTempSimple == null) {
            return;
        }
        if (isCelsius) {
            string = this.activity.getString(R.string.celsiusTemperature);
        } else {
            string = this.activity.getString(R.string.fahrenheitTemperature);
        }
        if (isPreheater) {
            i = isCelsius ? 126 : 258;
            int i2 = tempLiq;
            if (i2 <= -50 || i2 >= i) {
                this.textTemp.setText("--");
                this.textTempSimple.setText("--");
                return;
            }
            this.textTemp.setText(tempLiq + string);
            this.textTempSimple.setText(tempLiq + string);
            return;
        }
        int i3 = workBy;
        if (i3 == 0) {
            i = isCelsius ? 126 : 258;
            int i4 = tempAir;
            if (i4 <= -50 || i4 >= i) {
                this.textTemp.setText("--");
                this.textTempSimple.setText("--");
                return;
            }
            this.textTemp.setText(tempAir + string);
            this.textTempSimple.setText(tempAir + string);
            return;
        }
        if (i3 == 1) {
            i = isCelsius ? 126 : 258;
            int i5 = tempPanel;
            if (i5 <= -50 || i5 >= i) {
                this.textTemp.setText("--");
                this.textTempSimple.setText("--");
                return;
            }
            this.textTemp.setText(tempPanel + string);
            this.textTempSimple.setText(tempPanel + string);
            return;
        }
        if (i3 == 2) {
            i = isCelsius ? 126 : 258;
            int i6 = tempLiq;
            if (i6 <= -50 || i6 >= i) {
                this.textTemp.setText("--");
                this.textTempSimple.setText("--");
                return;
            }
            this.textTemp.setText(tempLiq + string);
            this.textTempSimple.setText(tempLiq + string);
            return;
        }
        i = isCelsius ? 126 : 258;
        int i7 = tempLiq;
        if (i7 > -50 && i7 < i) {
            this.textTemp.setText(tempLiq + string);
            this.textTempSimple.setText(tempLiq + string);
            return;
        }
        int i8 = tempAir;
        if (i8 <= -50 || i8 >= 126) {
            this.textTemp.setText("--");
            this.textTempSimple.setText("--");
            return;
        }
        this.textTemp.setText(tempAir + string);
        this.textTempSimple.setText(tempAir + string);
    }

    public void viewCurrentTime() {
        if (isPreheater) {
            BleTimerManager bleTimerManager = this.bleTimerManager;
            if (bleTimerManager == null || !bleTimerManager.isTimerVisible) {
                int i = stage;
                if (i == 1) {
                    if (isCurrentTime) {
                        isCurrentTime = false;
                    }
                } else if (i > 1 && !isCurrentTime) {
                    isCurrentTime = true;
                }
                if (isCurrentTime) {
                    this.slider.setPositionTime(workTimeCurrent, "Control2");
                    this.slider.setPosition();
                    return;
                }
                return;
            }
            return;
        }
        isCurrentTime = false;
        isSliderTime = false;
    }

    public void viewSetupTime() {
        if (isPreheater) {
            BleTimerManager bleTimerManager = this.bleTimerManager;
            if (bleTimerManager == null || !bleTimerManager.isTimerVisible) {
                int i = stage;
                if (i == 1) {
                    if (isCurrentTime) {
                        isCurrentTime = false;
                    }
                } else if (i > 1 && !isCurrentTime) {
                    isCurrentTime = true;
                }
                if (isCurrentTime || !isSliderTime || isFirstLoadTimeFromServer) {
                    return;
                }
                this.slider.setPositionTime(workTime, "Control1");
                return;
            }
            return;
        }
        isCurrentTime = false;
        isSliderTime = false;
    }

    public void viewFaultCode() {
        String str;
        if (this.mFaultText != null) {
            try {
                String[] strArr = new String[100];
                strArr[0] = this.activity.getString(R.string.story_list_60) + faultCode;
                strArr[1] = this.activity.getString(R.string.story_list_60_1);
                strArr[3] = this.activity.getString(R.string.story_list_60_3);
                strArr[4] = this.activity.getString(R.string.story_list_60_4);
                strArr[5] = this.activity.getString(R.string.story_list_60_5);
                strArr[6] = this.activity.getString(R.string.story_list_60_6);
                strArr[9] = this.activity.getString(R.string.story_list_60_9);
                strArr[10] = this.activity.getString(R.string.story_list_60_10);
                strArr[12] = this.activity.getString(R.string.story_list_60_12);
                strArr[13] = this.activity.getString(R.string.story_list_60_13);
                strArr[14] = this.activity.getString(R.string.story_list_60_14);
                strArr[15] = this.activity.getString(R.string.story_list_60_15);
                strArr[16] = this.activity.getString(R.string.story_list_60_16);
                strArr[17] = this.activity.getString(R.string.story_list_60_17);
                strArr[20] = this.activity.getString(R.string.story_list_60_20);
                strArr[21] = this.activity.getString(R.string.story_list_60_21);
                strArr[22] = this.activity.getString(R.string.story_list_60_22);
                strArr[24] = this.activity.getString(R.string.story_list_60_24);
                strArr[25] = this.activity.getString(R.string.story_list_60_25);
                strArr[27] = this.activity.getString(R.string.story_list_60_27);
                strArr[28] = this.activity.getString(R.string.story_list_60_28);
                strArr[29] = this.activity.getString(R.string.story_list_60_29);
                strArr[30] = "";
                strArr[37] = this.activity.getString(R.string.story_list_60_37);
                strArr[50] = "";
                strArr[78] = this.activity.getString(R.string.story_list_60_78);
                int i = faultCode;
                if (i < 0 || i >= 100 || (str = strArr[i]) == null) {
                    str = strArr[0];
                }
                if (!this.isECO) {
                    faultName = str;
                } else if (i == 0) {
                    this.mFaultText.setText("");
                } else {
                    this.mFaultText.setText(str);
                }
            } catch (Exception e) {
                System.out.println(e);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendTime() {
        String[] strArrSplit = new SimpleDateFormat("HH:mm:ss", Locale.getDefault()).format(new Date()).replaceAll("[^0-9:]", "").split("[:]+");
        if (strArrSplit.length < 3) {
            Log.w(TAG, "sendTime: unexpected time format, time.length=" + strArrSplit.length);
            return;
        }
        int i = Calendar.getInstance().get(7);
        int i2 = i < 2 ? 6 : i - 2;
        try {
            int i3 = !strArrSplit[0].isEmpty() ? Integer.parseInt(strArrSplit[0]) : -1;
            int i4 = !strArrSplit[1].isEmpty() ? Integer.parseInt(strArrSplit[1]) : -1;
            int i5 = strArrSplit[2].isEmpty() ? -1 : Integer.parseInt(strArrSplit[2]);
            if (i3 < 0 || i4 < 0 || i5 < 0) {
                return;
            }
            boolean zSendArray = Terminal.sendArray(new byte[]{(byte) 7, (byte) i3, (byte) i4, (byte) i5, (byte) i2, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, TAG);
            Log.i(TAG, "SendTime old protocol...");
            if (zSendArray) {
                this.countSendedTime++;
            }
        } catch (NumberFormatException e) {
            Log.w(TAG, "sendTime: failed to parse time values", e);
        }
    }
}

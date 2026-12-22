package com.ddinform.advers.activities.settings;

import android.content.BroadcastReceiver;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RadioButton;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.SeekBar;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.TimePicker;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.recyclerview.widget.ItemTouchHelper;
import com.budiyev.android.codescanner.BarcodeUtils;
import com.ddinform.advers.Control;
import com.ddinform.advers.MainActivity;
import com.ddinform.advers.R;
import com.ddinform.advers.activities.installation.model.CarBrand;
import com.ddinform.advers.activities.installation.model.CarModel;
import com.ddinform.advers.activities.installation.model.HeaterInfo;
import com.ddinform.advers.activities.update.ble.CheckUpdateActivity;
import com.ddinform.advers.bluetooth.Terminal;
import com.ddinform.advers.dialogs.modal.action.DialogExitSettings;
import com.ddinform.advers.dialogs.modal.action.DialogResetSettings;
import com.ddinform.advers.dialogs.modal.annotations.DialogSettingsAnnotation;
import com.ddinform.advers.server.api.HelperHttp;
import com.ddinform.advers.server.api.URL;
import com.ddinform.advers.sheets.CarBrandsBottomSheet;
import com.ddinform.advers.sheets.CarModelsBottomSheet;
import com.ddinform.advers.sheets.InstallationTypeBottomSheet;
import com.ddinform.advers.utils.domain.Intents;
import com.ddinform.advers.utils.domain.Preferences;
import com.ddinform.advers.utils.extensions.EditTextWithPrefix;
import com.ddinform.advers.utils.extensions.StatusBarUtils;
import com.shawnlin.numberpicker.NumberPicker;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Timer;
import java.util.TimerTask;
import kotlinx.coroutines.DebugKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class SetupBinarActivity extends AppCompatActivity {
    private static final int FIRST_PHASE_HOURS = 2;
    private static final int MAX_HOURS = 4;
    private static final int MINUTE_INTERVAL = 5;
    private static final int MIN_MINUTES = 10;
    public static final int RESULT_VIEW_TIMERS = 101;
    private static final int STEP_PHASE1 = 10;
    private static final int STEP_PHASE2 = 30;
    private static final String TAG = "SetupBinarActivity";
    public static boolean isAction;
    ImageButton annotationEngineWithInputButton;
    ImageButton annotationExternalButton;
    ImageButton annotationFurnaceButton;
    ImageButton annotationFurnaceTempButton;
    ImageButton annotationPreheaterModeButton;
    ImageButton annotationPreheaterTempButton;
    ImageButton annotationPumpInStandbyButton;
    ImageButton annotationPumpWithEngineButton;
    ImageButton annotationWarmUpTempButton;
    ImageButton annotationWorkTimeButton;
    private Button boatNumberDecrementButton;
    private Button boatNumberIncrementButton;
    BroadcastReceiver br;
    CarBrandsBottomSheet carBrandsBottomSheet;
    CarModelsBottomSheet carModelsBottomSheet;
    private Runnable decrementRunnableFurnaceTemp;
    private Runnable decrementRunnablePreheaterTemp;
    private Runnable decrementRunnableWarmupTemp;
    EditTextWithPrefix editInstallationBoatNumber;
    EditTextWithPrefix editInstallationSpaceNumber;
    LinearLayout furnaceOnExpandedContent;
    TextView furnaceSetpointText;
    private Button furnaceTempSetpointDecrementButton;
    private Button furnaceTempSetpointIncrementButton;
    private Handler handlerFurnaceTemp;
    private Handler handlerPreheaterTemp;
    private Handler handlerWarmupTemp;
    HeaterInfo heaterInfo;
    String heaterInfoDragonflySerialNumber;
    String heaterInfoInstallation;
    String heaterInfoProduct;
    String heaterInfoProductType;
    String heaterInfoSerialNumber;
    String heaterInfoVehicleMark;
    String heaterInfoVehicleModel;
    String heaterInfoVersionHeater;
    String heaterInfoVersionModem;
    String heaterInfoVersionPanel;
    Button heaterProfileCarBrandPicker;
    Button heaterProfileCarModelPicker;
    Button heaterProfileInstallationTypePicker;
    String heaterType;
    private Runnable incrementRunnableFurnaceTemp;
    private Runnable incrementRunnablePreheaterTemp;
    private Runnable incrementRunnableWarmupTemp;
    LinearLayout installationCardLayout;
    InstallationTypeBottomSheet installationTypeBottomSheet;
    boolean isInfiniteScreenPressed;
    LinearLayout linearAdvancedSettingsLayout;
    LinearLayout linearBoatNumber;
    LinearLayout linearCarBrand;
    LinearLayout linearCarModel;
    LinearLayout linearDragonflyModemVersion;
    LinearLayout linearDragonflyModemVersionHeading;
    LinearLayout linearDragonflySerialNumber;
    LinearLayout linearFurnaceOnCard;
    LinearLayout linearHeaterProfileLayout;
    LinearLayout linearHeaterSettingsLayout;
    LinearLayout linearInputEngineCondition;
    LinearLayout linearLayoutExternalOperating;
    LinearLayout linearPanelVersion;
    LinearLayout linearPanelVersionHeading;
    LinearLayout linearPreheaterModeCard;
    LinearLayout linearPreheaterModeLayout;
    LinearLayout linearResetSettings;
    LinearLayout linearSpaceNumber;
    NumberPicker pickerWorkTimeHours;
    NumberPicker pickerWorkTimeMinutes;
    private Button preheaterTempSetpointDecrementButton;
    private Button preheaterTempSetpointIncrementButton;
    TextView preheaterTempSetpointText;
    ProgressBar preloaderBar;
    TextView productText;
    TextView productTypeText;
    RelativeLayout relativeWorkTimeLayout;
    TextView resetSettingsTextButton;
    TextView saveProfileTextButton;
    TextView saveSettingsTextButton;
    TextView selectedProfileText;
    TextView selectedSettingsText;
    TextView serialNumberHeaterText;
    RadioButton setupEngineInputByLeadRadioButton;
    TextView setupEngineInputByLeadText;
    RadioButton setupEngineInputByVoltageRadioButton;
    TextView setupEngineInputByVoltageText;
    TextView setupPumpAndVehicleHeater;
    TextView setupWarmUpAutoCard;
    RadioButton setupWarmUpAutoRadioButton;
    TextView setupWarmUpManualCard;
    RadioButton setupWarmUpManualRadioButton;
    ScrollView setup_scrollView;
    private Button spaceNumberDecrementButton;
    private Button spaceNumberIncrementButton;
    Switch switchPreheaterMode;
    Switch switchSetupTurnOnFurnace;
    int typeDevice;
    String versionHeater;
    TextView versionHeaterText;
    TextView versionModemText;
    String versionPanel;
    TextView versionPanelText;
    private Button warmUpTempSetpointDecrementButton;
    private Button warmUpTempSetpointIncrementButton;
    TextView warmUpTempSetpointText;
    private boolean isLongPlusPreheaterTemp = false;
    private boolean isLongMinusPreheaterTemp = false;
    private boolean isLongPlusWarmupTemp = false;
    private boolean isLongMinusWarmupTemp = false;
    private boolean isLongPlusFurnaceTemp = false;
    private boolean isLongMinusFurnaceTemp = false;
    private final int LONG_PRESS_INITIAL_DELAY = 500;
    private final int LONG_PRESS_REPEAT_DELAY = ItemTouchHelper.Callback.DEFAULT_DRAG_ANIMATION_DURATION;
    private final int ACCELERATION_RATE = 5;
    private final String[] WORK_TIME_HOUR_VALUES = {"0", "1", "2", "3", "4", "--"};
    private final String[] WORK_TIME_MINUTES_VALUES = {"0", "5", "10", "15", "20", "25", "30", "35", "40", "45", "50", "55", "--"};
    String installationTypeValue = "";
    String installationCarBrandValue = "";
    String installationCarModelValue = "";
    String installationHeaterName = "";
    private int currentSpaceValue = 1;
    private int currentBoatValue = 1;
    private int currentPreheaterTempSetpointValue = 88;
    private int currentWarmupTempSetpointValue = 88;
    private int currentFurnaceTempSetpointValue = 40;
    boolean isFirstResetCarBrand = true;
    boolean isFirstResetCarModel = true;
    boolean isResetCarBrand = false;
    boolean isResetCarModel = false;
    boolean isEngineStateByLead = true;
    boolean isEngineStateVolt = false;
    boolean isWarmUpAuto = true;
    boolean isWarmUpManual = false;
    List<CarModel> vehicleCarModels = new ArrayList();
    List<CarBrand> vehicleCarBrands = new ArrayList();
    private final boolean isFirstOpenInstallationTypeSelection = true;
    private boolean isFirstOpenCarBrandSelection = true;
    private final boolean isFirstOpenCarModelSelection = true;
    private final boolean isSelectedInstallationType = false;
    private final Handler handler = new Handler();
    boolean isShowLoading = true;

    static /* synthetic */ boolean lambda$disableWorkTimeMinutesPickerScrolling$83(View view, MotionEvent motionEvent) {
        return true;
    }

    private void setSettingsTabState(boolean z) {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -1, 1.0f);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(0, -1, 1.0f);
        if (z) {
            this.selectedSettingsText.setLayoutParams(layoutParams);
            this.selectedSettingsText.setBackgroundResource(R.drawable.top_tab_selected);
            this.selectedSettingsText.setTextColor(getResources().getColor(R.color.white));
            this.selectedProfileText.setLayoutParams(layoutParams2);
            this.selectedProfileText.setBackground(null);
            this.selectedProfileText.setTextColor(getResources().getColor(R.color.new_text_color));
            return;
        }
        this.selectedSettingsText.setLayoutParams(layoutParams);
        this.selectedSettingsText.setBackground(null);
        this.selectedSettingsText.setTextColor(getResources().getColor(R.color.new_text_color));
        this.selectedProfileText.setLayoutParams(layoutParams2);
        this.selectedProfileText.setBackgroundResource(R.drawable.top_tab_selected);
        this.selectedProfileText.setTextColor(getResources().getColor(R.color.white));
    }

    private int dpToPx(int i) {
        return Math.round(i * getResources().getDisplayMetrics().density);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        final TextView textView;
        super.onCreate(bundle);
        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }
        StatusBarUtils.setupTransparentStatusBar(this);
        SharedPreferences sharedPreferences = getSharedPreferences("user", 0);
        boolean z = sharedPreferences.getBoolean(Preferences.KEY_MODEM_DRAGONFLY, false);
        boolean z2 = sharedPreferences.getBoolean(Preferences.KEY_MODEM_ECO_DEVICE, false);
        setRequestedOrientation(1);
        if (!z2) {
            setContentView(R.layout.new_activity_setup_binar);
            this.linearDragonflySerialNumber = (LinearLayout) findViewById(R.id.linear_dragonfly_serial_number);
            this.linearInputEngineCondition = (LinearLayout) findViewById(R.id.linear_layout_input_engine_condition);
            this.linearLayoutExternalOperating = (LinearLayout) findViewById(R.id.linear_layout_external_operating);
            if (z) {
                this.linearDragonflySerialNumber.setVisibility(0);
            } else {
                this.linearDragonflySerialNumber.setVisibility(8);
            }
            this.pickerWorkTimeHours = (NumberPicker) findViewById(R.id.work_time_hour_picker);
            this.pickerWorkTimeMinutes = (NumberPicker) findViewById(R.id.work_time_minutes_picker);
            this.pickerWorkTimeHours.setMaxValue(this.WORK_TIME_HOUR_VALUES.length - 1);
            this.pickerWorkTimeHours.setDisplayedValues(this.WORK_TIME_HOUR_VALUES);
            this.pickerWorkTimeMinutes.setMaxValue(this.WORK_TIME_MINUTES_VALUES.length - 1);
            this.pickerWorkTimeMinutes.setDisplayedValues(this.WORK_TIME_MINUTES_VALUES);
            this.setupPumpAndVehicleHeater = (TextView) findViewById(R.id.setupPumpAndVehicleHeater);
            this.linearAdvancedSettingsLayout = (LinearLayout) findViewById(R.id.linear_advanced_settings_layout);
            this.linearResetSettings = (LinearLayout) findViewById(R.id.linear_reset_settings);
            this.furnaceOnExpandedContent = (LinearLayout) findViewById(R.id.furnace_on_expanded_content);
            this.relativeWorkTimeLayout = (RelativeLayout) findViewById(R.id.relative_work_time);
            this.preheaterTempSetpointIncrementButton = (Button) findViewById(R.id.preheater_temp_setpoint_increment_button);
            this.preheaterTempSetpointDecrementButton = (Button) findViewById(R.id.preheater_temp_setpoint_decrement_button);
            this.warmUpTempSetpointIncrementButton = (Button) findViewById(R.id.warmup_temp_setpoint_increment_button);
            this.warmUpTempSetpointDecrementButton = (Button) findViewById(R.id.warmup_temp_setpoint_decrement_button);
            this.furnaceTempSetpointIncrementButton = (Button) findViewById(R.id.furnace_temp_setpoint_increment_button);
            this.furnaceTempSetpointDecrementButton = (Button) findViewById(R.id.furnace_temp_setpoint_decrement_button);
            TextView textView2 = (TextView) findViewById(R.id.text_setupPreheaterTempSetpoint);
            this.preheaterTempSetpointText = textView2;
            try {
                this.currentPreheaterTempSetpointValue = Integer.parseInt(((CharSequence) Objects.requireNonNull(textView2.getText())).toString());
            } catch (NumberFormatException unused) {
                this.currentPreheaterTempSetpointValue = 88;
            }
            this.preheaterTempSetpointText.addTextChangedListener(new TextWatcher() { // from class: com.ddinform.advers.activities.settings.SetupBinarActivity.1
                @Override // android.text.TextWatcher
                public void afterTextChanged(Editable editable) {
                }

                @Override // android.text.TextWatcher
                public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                }

                @Override // android.text.TextWatcher
                public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                    String string = charSequence.toString();
                    try {
                        SetupBinarActivity.this.currentPreheaterTempSetpointValue = Integer.parseInt(string);
                    } catch (NumberFormatException unused2) {
                        SetupBinarActivity.this.preheaterTempSetpointText.setText(String.valueOf(SetupBinarActivity.this.currentPreheaterTempSetpointValue));
                    }
                }
            });
            setupPreheaterTempHandlers();
            setupPreheaterTempButtonListeners();
            TextView textView3 = (TextView) findViewById(R.id.text_setupWarmUpTempSetpoint);
            this.warmUpTempSetpointText = textView3;
            try {
                this.currentWarmupTempSetpointValue = Integer.parseInt(((CharSequence) Objects.requireNonNull(textView3.getText())).toString());
            } catch (NumberFormatException unused2) {
                this.currentWarmupTempSetpointValue = 88;
            }
            this.warmUpTempSetpointText.addTextChangedListener(new TextWatcher() { // from class: com.ddinform.advers.activities.settings.SetupBinarActivity.2
                @Override // android.text.TextWatcher
                public void afterTextChanged(Editable editable) {
                }

                @Override // android.text.TextWatcher
                public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                }

                @Override // android.text.TextWatcher
                public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                    String string = charSequence.toString();
                    try {
                        SetupBinarActivity.this.currentWarmupTempSetpointValue = Integer.parseInt(string);
                    } catch (NumberFormatException unused3) {
                        SetupBinarActivity.this.warmUpTempSetpointText.setText(String.valueOf(SetupBinarActivity.this.currentWarmupTempSetpointValue));
                    }
                }
            });
            setupWarmupTempHandlers();
            setupWarmupTempButtonListeners();
            TextView textView4 = (TextView) findViewById(R.id.text_setupFurnaceTempSetpoint);
            this.furnaceSetpointText = textView4;
            try {
                this.currentFurnaceTempSetpointValue = Integer.parseInt(((CharSequence) Objects.requireNonNull(textView4.getText())).toString());
            } catch (NumberFormatException unused3) {
                this.currentFurnaceTempSetpointValue = 40;
            }
            this.furnaceSetpointText.addTextChangedListener(new TextWatcher() { // from class: com.ddinform.advers.activities.settings.SetupBinarActivity.3
                @Override // android.text.TextWatcher
                public void afterTextChanged(Editable editable) {
                }

                @Override // android.text.TextWatcher
                public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                }

                @Override // android.text.TextWatcher
                public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                    try {
                        SetupBinarActivity setupBinarActivity = SetupBinarActivity.this;
                        setupBinarActivity.currentFurnaceTempSetpointValue = Integer.parseInt(((CharSequence) Objects.requireNonNull(setupBinarActivity.furnaceSetpointText.getText())).toString());
                    } catch (NumberFormatException unused4) {
                        SetupBinarActivity.this.currentFurnaceTempSetpointValue = 40;
                    }
                }
            });
            setupFurnaceTempHandlers();
            setupFurnaceTempButtonListeners();
            this.preloaderBar = (ProgressBar) findViewById(R.id.progress_bar_heater_profile);
            this.installationCardLayout = (LinearLayout) findViewById(R.id.linear_heater_profile_installation_content);
            this.saveProfileTextButton = (TextView) findViewById(R.id.save_profile_text_button);
            this.linearHeaterSettingsLayout = (LinearLayout) findViewById(R.id.linear_heater_settings_tab);
            this.linearHeaterProfileLayout = (LinearLayout) findViewById(R.id.linear_heater_profile_tab);
            Switch r2 = (Switch) findViewById(R.id.switch_furnace_on);
            this.switchSetupTurnOnFurnace = r2;
            r2.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.settings.SetupBinarActivity$$ExternalSyntheticLambda10
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f$0.m463x66aadb96(view);
                }
            });
            this.setupWarmUpAutoCard = (TextView) findViewById(R.id.switch_setupWarmUpAutoCard);
            this.setupWarmUpManualCard = (TextView) findViewById(R.id.switch_setupWarmUpManualCard);
            this.setupWarmUpAutoRadioButton = (RadioButton) findViewById(R.id.switch_setupWarmUpAutoCard_radio_button);
            this.setupWarmUpManualRadioButton = (RadioButton) findViewById(R.id.switch_setupWarmUpManualCard_radio_button);
            this.setupEngineInputByLeadText = (TextView) findViewById(R.id.setupEngineInputByLead);
            this.setupEngineInputByVoltageText = (TextView) findViewById(R.id.setupEngineInputByVolt);
            this.setupEngineInputByLeadRadioButton = (RadioButton) findViewById(R.id.setupEngineInputByLead_radio_button);
            this.setupEngineInputByVoltageRadioButton = (RadioButton) findViewById(R.id.setupEngineInputByVolt_radio_button);
            this.setupWarmUpAutoRadioButton.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.settings.SetupBinarActivity$$ExternalSyntheticLambda23
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f$0.m464x6caea6f5(view);
                }
            });
            this.setupWarmUpManualRadioButton.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.settings.SetupBinarActivity$$ExternalSyntheticLambda35
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f$0.m475x72b27254(view);
                }
            });
            this.setupEngineInputByLeadRadioButton.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.settings.SetupBinarActivity$$ExternalSyntheticLambda43
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f$0.m486x78b63db3(view);
                }
            });
            this.setupEngineInputByVoltageRadioButton.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.settings.SetupBinarActivity$$ExternalSyntheticLambda45
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f$0.m495x7eba0912(view);
                }
            });
            final SharedPreferences sharedPreferences2 = getSharedPreferences(getSharedPreferences(Terminal.APP_PREFERENCES, 0).getString(Preferences.KEY_SELECTED_DEVICE, Control.globalSelectedIdDevice), 0);
            boolean z3 = sharedPreferences2.getBoolean(Preferences.KEY_PREHEATER_MODE, false);
            Log.i(TAG, "isPreheaterMode: " + z3);
            this.linearPanelVersionHeading = (LinearLayout) findViewById(R.id.linear_panel_version_heading);
            this.linearPanelVersion = (LinearLayout) findViewById(R.id.linear_panel_version);
            if (Control.globalVersionPanel != null && !Objects.equals(Control.globalVersionPanel, "") && !Control.globalVersionPanel.equals("-.-.-.-")) {
                this.linearPanelVersionHeading.setVisibility(0);
                this.linearPanelVersion.setVisibility(0);
            } else {
                this.linearPanelVersionHeading.setVisibility(8);
                this.linearPanelVersion.setVisibility(8);
            }
            this.linearDragonflyModemVersion = (LinearLayout) findViewById(R.id.linear_modem_version);
            this.linearDragonflyModemVersionHeading = (LinearLayout) findViewById(R.id.linear_modem_version_heading);
            if (z) {
                this.linearDragonflyModemVersion.setVisibility(0);
                this.linearDragonflyModemVersionHeading.setVisibility(0);
            } else {
                this.linearDragonflyModemVersion.setVisibility(8);
                this.linearDragonflyModemVersionHeading.setVisibility(8);
            }
            this.linearPreheaterModeLayout = (LinearLayout) findViewById(R.id.linear_preheater_mode_content);
            this.linearPreheaterModeCard = (LinearLayout) findViewById(R.id.linear_preheater_mode_card);
            this.linearFurnaceOnCard = (LinearLayout) findViewById(R.id.linear_furnace_card);
            this.switchPreheaterMode = (Switch) findViewById(R.id.switch_setupPreheaterMode);
            if (Control.isPu28Protocol1) {
                this.switchPreheaterMode.setChecked(z3);
                DisplayMetrics displayMetrics = new DisplayMetrics();
                getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
                int i = displayMetrics.heightPixels;
                if (z3) {
                    this.linearPreheaterModeLayout.setVisibility(0);
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, (int) (((double) i) / 1.75d));
                    layoutParams.setMargins(0, 50, 0, 50);
                    this.linearPreheaterModeCard.setLayoutParams(layoutParams);
                } else {
                    this.linearPreheaterModeLayout.setVisibility(8);
                    LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, i / 9);
                    layoutParams2.setMargins(0, 50, 0, 50);
                    this.linearPreheaterModeCard.setLayoutParams(layoutParams2);
                }
            }
            this.switchPreheaterMode.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.settings.SetupBinarActivity$$ExternalSyntheticLambda46
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f$0.m496x84bdd471(sharedPreferences2, view);
                }
            });
            DisplayMetrics displayMetrics2 = new DisplayMetrics();
            getWindowManager().getDefaultDisplay().getMetrics(displayMetrics2);
            int i2 = displayMetrics2.heightPixels;
            this.selectedSettingsText = (TextView) findViewById(R.id.tab_settings);
            this.selectedProfileText = (TextView) findViewById(R.id.tab_profile);
            this.annotationWorkTimeButton = (ImageButton) findViewById(R.id.annotation_work_time_btn);
            this.annotationPreheaterModeButton = (ImageButton) findViewById(R.id.annotation_preheater_mode_btn);
            this.annotationPumpInStandbyButton = (ImageButton) findViewById(R.id.annotation_pump_standby_btn);
            this.annotationPumpWithEngineButton = (ImageButton) findViewById(R.id.annotation_pump_engine_btn);
            this.annotationFurnaceButton = (ImageButton) findViewById(R.id.annotation_furnace_btn);
            this.annotationExternalButton = (ImageButton) findViewById(R.id.annotation_external_btn);
            this.annotationEngineWithInputButton = (ImageButton) findViewById(R.id.annotation_engine_input_btn);
            this.annotationPreheaterTempButton = (ImageButton) findViewById(R.id.annotation_preheater_temp_btn);
            this.annotationWarmUpTempButton = (ImageButton) findViewById(R.id.annotation_warmup_temp_btn);
            this.annotationFurnaceTempButton = (ImageButton) findViewById(R.id.annotation_furnace_temp_btn);
            this.annotationWorkTimeButton.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.settings.SetupBinarActivity$$ExternalSyntheticLambda47
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f$0.m497x8ac19fd0(view);
                }
            });
            this.annotationPreheaterModeButton.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.settings.SetupBinarActivity$$ExternalSyntheticLambda48
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f$0.m498x90c56b2f(view);
                }
            });
            this.annotationPumpInStandbyButton.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.settings.SetupBinarActivity$$ExternalSyntheticLambda49
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f$0.m499x96c9368e(view);
                }
            });
            this.annotationPumpWithEngineButton.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.settings.SetupBinarActivity$$ExternalSyntheticLambda50
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f$0.m500x9ccd01ed(view);
                }
            });
            this.annotationFurnaceButton.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.settings.SetupBinarActivity$$ExternalSyntheticLambda12
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f$0.m465x34df2f6f(view);
                }
            });
            this.annotationExternalButton.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.settings.SetupBinarActivity$$ExternalSyntheticLambda13
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f$0.m466x3ae2face(view);
                }
            });
            this.annotationEngineWithInputButton.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.settings.SetupBinarActivity$$ExternalSyntheticLambda14
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f$0.m467x40e6c62d(view);
                }
            });
            this.annotationPreheaterTempButton.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.settings.SetupBinarActivity$$ExternalSyntheticLambda15
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f$0.m468x46ea918c(view);
                }
            });
            this.annotationWarmUpTempButton.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.settings.SetupBinarActivity$$ExternalSyntheticLambda16
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f$0.m469x4cee5ceb(view);
                }
            });
            setSettingsTabState(true);
            this.linearHeaterSettingsLayout.setVisibility(0);
            this.linearHeaterProfileLayout.setVisibility(8);
            this.selectedSettingsText.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.settings.SetupBinarActivity$$ExternalSyntheticLambda17
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f$0.m470x52f2284a(view);
                }
            });
            this.selectedProfileText.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.settings.SetupBinarActivity$$ExternalSyntheticLambda18
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f$0.m471x58f5f3a9(view);
                }
            });
            TextView textView5 = (TextView) findViewById(R.id.reset_settings_text_button);
            this.resetSettingsTextButton = textView5;
            if (z) {
                textView5.setVisibility(0);
                this.resetSettingsTextButton.setClickable(true);
                this.resetSettingsTextButton.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.settings.SetupBinarActivity$$ExternalSyntheticLambda19
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        this.f$0.m472x5ef9bf08(view);
                    }
                });
            } else {
                textView5.setVisibility(8);
                this.resetSettingsTextButton.setClickable(false);
            }
            TextView textView6 = (TextView) findViewById(R.id.save_settings_text_button);
            this.saveSettingsTextButton = textView6;
            textView6.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.settings.SetupBinarActivity$$ExternalSyntheticLambda20
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f$0.onClickSave(view);
                }
            });
            this.saveSettingsTextButton.setAlpha(0.3f);
            this.saveSettingsTextButton.setClickable(false);
            this.saveProfileTextButton.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.settings.SetupBinarActivity$$ExternalSyntheticLambda21
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f$0.m473x64fd8a67(view);
                }
            });
            new HelperHttp(this, Intents.INTENT_GET_ANNOTATIONS_SETTINGS, Intents.INTENT_GET_ANNOTATIONS_SETTINGS, Intents.INTENT_GET_ANNOTATIONS_SETTINGS, null).getAnnotationsRequest(URL.ANNOTATIONS);
            this.heaterInfoProduct = sharedPreferences2.getString(Preferences.KEY_HEATER_INFO_PRODUCT, "----");
            this.heaterInfoProductType = sharedPreferences2.getString(Preferences.KEY_HEATER_INFO_PRODUCT_TYPE, "----");
            this.heaterType = sharedPreferences2.getString(Preferences.KEY_HEATER_INFO_HEATER_TYPE, "----");
            this.heaterInfoSerialNumber = sharedPreferences2.getString(Preferences.KEY_HEATER_INFO_SERIAL_NUMBER, "----");
            this.heaterInfoVersionHeater = sharedPreferences2.getString(Preferences.KEY_HEATER_INFO_VERSION_HEATER, Control.globalVersionHeater);
            this.heaterInfoVersionPanel = sharedPreferences2.getString(Preferences.KEY_HEATER_INFO_VERSION_PANEL, Control.globalVersionPanel);
            this.heaterInfoVersionModem = sharedPreferences2.getString(Preferences.KEY_HEATER_INFO_VERSION_MODEM, Control.globalVersionModem);
            this.heaterInfoInstallation = sharedPreferences2.getString(Preferences.KEY_HEATER_INFO_INSTALLATION, "----");
            this.heaterInfoVehicleMark = sharedPreferences2.getString(Preferences.KEY_HEATER_INFO_VEHICLE_MARK, "----");
            this.heaterInfoVehicleModel = sharedPreferences2.getString(Preferences.KEY_HEATER_INFO_VEHICLE_MODEL, "----");
            this.heaterInfoDragonflySerialNumber = sharedPreferences2.getString(Preferences.KEY_HEATER_INFO_DRAGONFLY_SERIAL_NUMBER, "----");
            if (z && (textView = (TextView) findViewById(R.id.text_setupInfoDragonflySerialNumber)) != null) {
                textView.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.settings.SetupBinarActivity$$ExternalSyntheticLambda24
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        this.f$0.m474x6b0155c6(textView, view);
                    }
                });
            }
            TextView textView7 = (TextView) findViewById(R.id.text_setupInfoHeaterProduct);
            this.productText = textView7;
            textView7.setText(this.heaterInfoProduct);
            TextView textView8 = (TextView) findViewById(R.id.text_setupInfoHeaterProductType);
            this.productTypeText = textView8;
            textView8.setText(this.heaterInfoProductType);
            final TextView textView9 = (TextView) findViewById(R.id.text_setupInfoHeaterProductType);
            if (textView9 != null) {
                textView9.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.settings.SetupBinarActivity$$ExternalSyntheticLambda25
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        this.f$0.m476xef54cff0(textView9, view);
                    }
                });
            }
            final TextView textView10 = (TextView) findViewById(R.id.text_setupInfoHeaterProduct);
            if (textView10 != null) {
                textView10.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.settings.SetupBinarActivity$$ExternalSyntheticLambda26
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        this.f$0.m477xf5589b4f(textView10, view);
                    }
                });
            }
            this.serialNumberHeaterText = (TextView) findViewById(R.id.text_setupInfoHeaterId);
            this.versionHeaterText = (TextView) findViewById(R.id.text_setupInfoHeaterSv);
            this.versionPanelText = (TextView) findViewById(R.id.text_setupInfoPanelSv);
            this.versionModemText = (TextView) findViewById(R.id.text_setupInfoModemSv);
            this.serialNumberHeaterText.setText("-----");
            this.versionHeaterText.setText(this.heaterInfoVersionHeater);
            this.versionPanelText.setText(this.heaterInfoVersionPanel);
            this.versionModemText.setText(this.heaterInfoVersionModem);
            this.heaterInfo = new HeaterInfo();
            this.vehicleCarBrands.add(new CarBrand(0, ""));
            this.vehicleCarModels.add(new CarModel(0, ""));
            this.linearCarModel = (LinearLayout) findViewById(R.id.linear_car_model);
            this.linearCarBrand = (LinearLayout) findViewById(R.id.linear_car_brand);
            this.linearSpaceNumber = (LinearLayout) findViewById(R.id.linear_space_number);
            this.linearBoatNumber = (LinearLayout) findViewById(R.id.linear_boat_number);
            this.installationTypeBottomSheet = new InstallationTypeBottomSheet();
            this.carBrandsBottomSheet = new CarBrandsBottomSheet(this.vehicleCarBrands);
            this.carModelsBottomSheet = new CarModelsBottomSheet(this.vehicleCarModels);
            this.heaterProfileInstallationTypePicker = (Button) findViewById(R.id.heater_info_installation_type_picker);
            new HelperHttp(getApplicationContext(), Intents.INTENT_INSTALLATION_LOCATION, Intents.INTENT_INSTALLATION_LOCATION, Intents.INTENT_INSTALLATION_LOCATION, null).getHeaterInfo(URL.HEATER_INFO, TAG);
            executeWhenGetInfo(new Runnable() { // from class: com.ddinform.advers.activities.settings.SetupBinarActivity$$ExternalSyntheticLambda27
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m478xfb5c66ae();
                }
            });
            Button button = (Button) findViewById(R.id.heater_info_car_brand_picker);
            this.heaterProfileCarBrandPicker = button;
            if (button.getVisibility() == 0) {
                new HelperHttp(this, Intents.INTENT_INSTALLATION_LOCATION, Intents.INTENT_VEHICLE_BRANDS, Intents.INTENT_VEHICLE_BRANDS, null).getVehicleBrands(URL.VEHICLES);
            }
            this.heaterProfileCarModelPicker = (Button) findViewById(R.id.heater_info_car_model_picker);
            this.editInstallationSpaceNumber = (EditTextWithPrefix) findViewById(R.id.edit_installation_space_number);
            this.editInstallationBoatNumber = (EditTextWithPrefix) findViewById(R.id.edit_installation_boat_number);
            this.spaceNumberIncrementButton = (Button) findViewById(R.id.space_increment_button);
            this.spaceNumberDecrementButton = (Button) findViewById(R.id.space_decrement_button);
            this.boatNumberIncrementButton = (Button) findViewById(R.id.boat_increment_button);
            this.boatNumberDecrementButton = (Button) findViewById(R.id.boat_decrement_button);
            String string = sharedPreferences2.getString(Preferences.KEY_SAVED_SPACE_NUMBER, "");
            String string2 = sharedPreferences2.getString(Preferences.KEY_SAVED_BOAT_NUMBER, "");
            String string3 = sharedPreferences2.getString(Preferences.KEY_HEATER_INFO_VEHICLE_MARK, Control.carBrandName);
            String string4 = sharedPreferences2.getString(Preferences.KEY_HEATER_INFO_VEHICLE_MODEL, Control.carModelName);
            if (!Objects.equals(string, "")) {
                this.editInstallationSpaceNumber.setText(string);
            } else {
                this.editInstallationSpaceNumber.setText("1");
            }
            if (!Objects.equals(string2, "")) {
                this.editInstallationBoatNumber.setText(string2);
            } else {
                this.editInstallationBoatNumber.setText("1");
            }
            this.heaterProfileCarBrandPicker.setText(string3);
            this.heaterProfileCarModelPicker.setText(string4);
            try {
                this.currentSpaceValue = Integer.parseInt(((Editable) Objects.requireNonNull(this.editInstallationSpaceNumber.getText())).toString());
            } catch (NumberFormatException unused4) {
                this.currentSpaceValue = 1;
            }
            try {
                this.currentBoatValue = Integer.parseInt(((Editable) Objects.requireNonNull(this.editInstallationBoatNumber.getText())).toString());
            } catch (NumberFormatException unused5) {
                this.currentBoatValue = 1;
            }
            this.editInstallationSpaceNumber.addTextChangedListener(new TextWatcher() { // from class: com.ddinform.advers.activities.settings.SetupBinarActivity.4
                @Override // android.text.TextWatcher
                public void afterTextChanged(Editable editable) {
                }

                @Override // android.text.TextWatcher
                public void beforeTextChanged(CharSequence charSequence, int i3, int i4, int i5) {
                    try {
                        SetupBinarActivity setupBinarActivity = SetupBinarActivity.this;
                        setupBinarActivity.currentSpaceValue = Integer.parseInt(((Editable) Objects.requireNonNull(setupBinarActivity.editInstallationSpaceNumber.getText())).toString());
                    } catch (NumberFormatException unused6) {
                        SetupBinarActivity.this.currentSpaceValue = 1;
                    }
                    if (((Editable) Objects.requireNonNull(SetupBinarActivity.this.editInstallationSpaceNumber.getText())).toString().equals("1")) {
                        SetupBinarActivity.this.spaceNumberDecrementButton.setAlpha(0.4f);
                        SetupBinarActivity.this.spaceNumberDecrementButton.setClickable(false);
                    } else {
                        SetupBinarActivity.this.spaceNumberDecrementButton.setAlpha(1.0f);
                        SetupBinarActivity.this.spaceNumberDecrementButton.setClickable(true);
                    }
                }

                @Override // android.text.TextWatcher
                public void onTextChanged(CharSequence charSequence, int i3, int i4, int i5) {
                    String string5 = charSequence.toString();
                    boolean z4 = Math.abs(i5 - i4) == 1;
                    try {
                        SetupBinarActivity.this.currentSpaceValue = Integer.parseInt(string5);
                    } catch (NumberFormatException unused6) {
                    }
                    if (z4) {
                        if (((Editable) Objects.requireNonNull(SetupBinarActivity.this.editInstallationSpaceNumber.getText())).toString().isEmpty()) {
                            SetupBinarActivity.this.saveProfileTextButton.setAlpha(0.3f);
                            SetupBinarActivity.this.saveProfileTextButton.setClickable(false);
                        } else {
                            SetupBinarActivity.this.saveProfileTextButton.setAlpha(1.0f);
                            SetupBinarActivity.this.saveProfileTextButton.setClickable(true);
                        }
                    }
                    if (((Editable) Objects.requireNonNull(SetupBinarActivity.this.editInstallationSpaceNumber.getText())).toString().equals("1")) {
                        SetupBinarActivity.this.spaceNumberDecrementButton.setAlpha(0.4f);
                        SetupBinarActivity.this.spaceNumberDecrementButton.setClickable(false);
                    } else {
                        SetupBinarActivity.this.spaceNumberDecrementButton.setAlpha(1.0f);
                        SetupBinarActivity.this.spaceNumberDecrementButton.setClickable(true);
                    }
                }
            });
            this.editInstallationBoatNumber.addTextChangedListener(new TextWatcher() { // from class: com.ddinform.advers.activities.settings.SetupBinarActivity.5
                @Override // android.text.TextWatcher
                public void afterTextChanged(Editable editable) {
                }

                @Override // android.text.TextWatcher
                public void beforeTextChanged(CharSequence charSequence, int i3, int i4, int i5) {
                    try {
                        SetupBinarActivity setupBinarActivity = SetupBinarActivity.this;
                        setupBinarActivity.currentBoatValue = Integer.parseInt(((Editable) Objects.requireNonNull(setupBinarActivity.editInstallationBoatNumber.getText())).toString());
                    } catch (NumberFormatException unused6) {
                        SetupBinarActivity.this.currentBoatValue = 1;
                    }
                    if (((Editable) Objects.requireNonNull(SetupBinarActivity.this.editInstallationBoatNumber.getText())).toString().equals("1")) {
                        SetupBinarActivity.this.boatNumberDecrementButton.setAlpha(0.4f);
                        SetupBinarActivity.this.boatNumberDecrementButton.setClickable(false);
                    } else {
                        SetupBinarActivity.this.boatNumberDecrementButton.setAlpha(1.0f);
                        SetupBinarActivity.this.boatNumberDecrementButton.setClickable(true);
                    }
                }

                @Override // android.text.TextWatcher
                public void onTextChanged(CharSequence charSequence, int i3, int i4, int i5) {
                    String string5 = charSequence.toString();
                    boolean z4 = Math.abs(i5 - i4) == 1;
                    try {
                        SetupBinarActivity.this.currentBoatValue = Integer.parseInt(string5);
                    } catch (NumberFormatException unused6) {
                    }
                    if (z4) {
                        if (((Editable) Objects.requireNonNull(SetupBinarActivity.this.editInstallationBoatNumber.getText())).toString().isEmpty()) {
                            SetupBinarActivity.this.saveProfileTextButton.setAlpha(0.3f);
                            SetupBinarActivity.this.saveProfileTextButton.setClickable(false);
                        } else {
                            SetupBinarActivity.this.saveProfileTextButton.setAlpha(1.0f);
                            SetupBinarActivity.this.saveProfileTextButton.setClickable(true);
                        }
                    }
                    if (((Editable) Objects.requireNonNull(SetupBinarActivity.this.editInstallationBoatNumber.getText())).toString().equals("1")) {
                        SetupBinarActivity.this.boatNumberDecrementButton.setAlpha(0.4f);
                        SetupBinarActivity.this.boatNumberDecrementButton.setClickable(false);
                    } else {
                        SetupBinarActivity.this.boatNumberDecrementButton.setAlpha(1.0f);
                        SetupBinarActivity.this.boatNumberDecrementButton.setClickable(true);
                    }
                }
            });
            this.spaceNumberIncrementButton.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.settings.SetupBinarActivity$$ExternalSyntheticLambda28
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f$0.m479x160320d(view);
                }
            });
            this.spaceNumberDecrementButton.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.settings.SetupBinarActivity$$ExternalSyntheticLambda29
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f$0.m480x763fd6c(view);
                }
            });
            this.boatNumberIncrementButton.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.settings.SetupBinarActivity$$ExternalSyntheticLambda30
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f$0.m481xd67c8cb(view);
                }
            });
            this.boatNumberDecrementButton.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.settings.SetupBinarActivity$$ExternalSyntheticLambda31
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f$0.m482x136b942a(view);
                }
            });
            this.installationTypeBottomSheet = new InstallationTypeBottomSheet();
            this.carBrandsBottomSheet = new CarBrandsBottomSheet(this.vehicleCarBrands);
            this.carModelsBottomSheet = new CarModelsBottomSheet(this.vehicleCarModels);
            this.heaterProfileInstallationTypePicker.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.settings.SetupBinarActivity$$ExternalSyntheticLambda32
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f$0.m484x1f732ae8(view);
                }
            });
            this.heaterProfileCarBrandPicker.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.settings.SetupBinarActivity$$ExternalSyntheticLambda34
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f$0.m487xa9ca7071(view);
                }
            });
            this.heaterProfileCarModelPicker.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.settings.SetupBinarActivity$$ExternalSyntheticLambda36
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f$0.m489xb5d2072f(view);
                }
            });
            setBroadcast();
        } else {
            setContentView(R.layout.activity_setup_binar);
            TimePicker timePicker = (TimePicker) findViewById(R.id.picker_setupWorkTime);
            if (timePicker != null) {
                timePicker.setOnTimeChangedListener(new TimePicker.OnTimeChangedListener() { // from class: com.ddinform.advers.activities.settings.SetupBinarActivity$$ExternalSyntheticLambda37
                    @Override // android.widget.TimePicker.OnTimeChangedListener
                    public final void onTimeChanged(TimePicker timePicker2, int i3, int i4) {
                        Control.isSettingsChanged = true;
                    }
                });
            }
        }
        final TextView textView11 = (TextView) findViewById(R.id.text_setupInfoHeaterId);
        if (textView11 != null) {
            textView11.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.settings.SetupBinarActivity$$ExternalSyntheticLambda38
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f$0.m490xc1d99ded(textView11, view);
                }
            });
        }
        final TextView textView12 = (TextView) findViewById(R.id.text_setupInfoHeaterSv);
        if (textView12 != null) {
            textView12.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.settings.SetupBinarActivity$$ExternalSyntheticLambda39
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f$0.m491xc7dd694c(textView12, view);
                }
            });
        }
        final TextView textView13 = (TextView) findViewById(R.id.text_setupInfoPanelSv);
        if (textView13 != null) {
            textView13.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.settings.SetupBinarActivity$$ExternalSyntheticLambda40
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f$0.m492xcde134ab(textView13, view);
                }
            });
        }
        final TextView textView14 = (TextView) findViewById(R.id.text_setupInfoModemSv);
        if (textView14 != null) {
            textView14.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.settings.SetupBinarActivity$$ExternalSyntheticLambda41
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f$0.m493xd3e5000a(textView14, view);
                }
            });
        }
        boolean z4 = sharedPreferences.getBoolean("STATE_INFINITE_SCREEN_PRESSED", false);
        this.isInfiniteScreenPressed = z4;
        setInfiniteScreenMode(z4);
        this.setup_scrollView = (ScrollView) findViewById(R.id.setup_scrollView);
        try {
            boolean z5 = getIntent().getExtras().getBoolean("STATE_CONTRAST_THEME", false);
            if (z5) {
                setContrastView(z5);
            }
        } catch (Exception e) {
            e.printStackTrace();
            Log.e(TAG, "state_contrast_theme, exception: " + e);
        }
        intentToSetup(getIntent());
        updateTextSetup();
        EditText editText = (EditText) findViewById(R.id.edit_setupDeviceName);
        if (editText != null) {
            editText.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.ddinform.advers.activities.settings.SetupBinarActivity$$ExternalSyntheticLambda42
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view, boolean z6) {
                    this.f$0.m494xd9e8cb69(view, z6);
                }
            });
            editText.addTextChangedListener(new TextWatcher() { // from class: com.ddinform.advers.activities.settings.SetupBinarActivity.7
                @Override // android.text.TextWatcher
                public void afterTextChanged(Editable editable) {
                }

                @Override // android.text.TextWatcher
                public void beforeTextChanged(CharSequence charSequence, int i3, int i4, int i5) {
                }

                @Override // android.text.TextWatcher
                public void onTextChanged(CharSequence charSequence, int i3, int i4, int i5) {
                    boolean z6 = Math.abs(i5 - i4) == 1;
                    Log.i(SetupBinarActivity.TAG, "IS ECO NAME CHANGED 1");
                    if (z6) {
                        Log.i(SetupBinarActivity.TAG, "IS ECO NAME CHANGED 2");
                        Control.isSettingsChanged = true;
                    }
                }
            });
        }
    }

    /* JADX INFO: renamed from: lambda$onCreate$0$com-ddinform-advers-activities-settings-SetupBinarActivity, reason: not valid java name */
    /* synthetic */ void m463x66aadb96(View view) {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        int i = displayMetrics.heightPixels;
        if (this.switchSetupTurnOnFurnace.isChecked()) {
            this.furnaceOnExpandedContent.setVisibility(0);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, (int) (((double) i) / 2.8d));
            layoutParams.setMargins(0, 50, 0, 50);
            this.linearFurnaceOnCard.setLayoutParams(layoutParams);
        } else {
            this.furnaceOnExpandedContent.setVisibility(8);
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, i / 8);
            layoutParams2.setMargins(0, 50, 0, 50);
            this.linearFurnaceOnCard.setLayoutParams(layoutParams2);
        }
        Control.isSettingsChanged = true;
        this.saveSettingsTextButton.setAlpha(1.0f);
        this.saveSettingsTextButton.setClickable(true);
    }

    /* JADX INFO: renamed from: lambda$onCreate$1$com-ddinform-advers-activities-settings-SetupBinarActivity, reason: not valid java name */
    /* synthetic */ void m464x6caea6f5(View view) {
        this.setupWarmUpAutoRadioButton.setChecked(true);
        this.setupWarmUpManualRadioButton.setChecked(false);
        Control.isSettingsChanged = true;
        this.saveSettingsTextButton.setAlpha(1.0f);
        this.saveSettingsTextButton.setClickable(true);
        this.isWarmUpAuto = true;
        this.isWarmUpManual = false;
    }

    /* JADX INFO: renamed from: lambda$onCreate$2$com-ddinform-advers-activities-settings-SetupBinarActivity, reason: not valid java name */
    /* synthetic */ void m475x72b27254(View view) {
        this.setupWarmUpAutoRadioButton.setChecked(false);
        this.setupWarmUpManualRadioButton.setChecked(true);
        Control.isSettingsChanged = true;
        this.saveSettingsTextButton.setAlpha(1.0f);
        this.saveSettingsTextButton.setClickable(true);
        this.isWarmUpAuto = false;
        this.isWarmUpManual = true;
    }

    /* JADX INFO: renamed from: lambda$onCreate$3$com-ddinform-advers-activities-settings-SetupBinarActivity, reason: not valid java name */
    /* synthetic */ void m486x78b63db3(View view) {
        this.setupEngineInputByLeadRadioButton.setChecked(true);
        this.setupEngineInputByVoltageRadioButton.setChecked(false);
        Control.isSettingsChanged = true;
        this.saveSettingsTextButton.setAlpha(1.0f);
        this.saveSettingsTextButton.setClickable(true);
        Control.globalStateEngine = "lead";
        this.isEngineStateByLead = true;
        this.isEngineStateVolt = false;
    }

    /* JADX INFO: renamed from: lambda$onCreate$4$com-ddinform-advers-activities-settings-SetupBinarActivity, reason: not valid java name */
    /* synthetic */ void m495x7eba0912(View view) {
        this.setupEngineInputByLeadRadioButton.setChecked(false);
        this.setupEngineInputByVoltageRadioButton.setChecked(true);
        Control.isSettingsChanged = true;
        this.saveSettingsTextButton.setAlpha(1.0f);
        this.saveSettingsTextButton.setClickable(true);
        Control.globalStateEngine = "volt";
        this.isEngineStateVolt = true;
        this.isEngineStateByLead = false;
    }

    /* JADX INFO: renamed from: lambda$onCreate$5$com-ddinform-advers-activities-settings-SetupBinarActivity, reason: not valid java name */
    /* synthetic */ void m496x84bdd471(SharedPreferences sharedPreferences, View view) {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        int i = displayMetrics.heightPixels;
        if (this.switchPreheaterMode.isChecked()) {
            this.linearPreheaterModeLayout.setVisibility(0);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, (int) (((double) i) / 1.75d));
            layoutParams.setMargins(0, 50, 0, 50);
            this.linearPreheaterModeCard.setLayoutParams(layoutParams);
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            editorEdit.putBoolean(Preferences.KEY_PREHEATER_MODE, true);
            editorEdit.apply();
            Control.isSettingsChanged = true;
            this.saveSettingsTextButton.setAlpha(1.0f);
            this.saveSettingsTextButton.setClickable(true);
            this.setupWarmUpAutoRadioButton.setChecked(true);
            this.setupWarmUpManualRadioButton.setChecked(false);
            return;
        }
        this.linearPreheaterModeLayout.setVisibility(8);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, i / 9);
        layoutParams2.setMargins(0, 50, 0, 50);
        this.linearPreheaterModeCard.setLayoutParams(layoutParams2);
        SharedPreferences.Editor editorEdit2 = sharedPreferences.edit();
        editorEdit2.putBoolean(Preferences.KEY_PREHEATER_MODE, false);
        editorEdit2.apply();
        Control.isSettingsChanged = true;
        this.saveSettingsTextButton.setAlpha(1.0f);
        this.saveSettingsTextButton.setClickable(true);
        this.setupWarmUpAutoRadioButton.setChecked(false);
        this.setupWarmUpManualRadioButton.setChecked(false);
    }

    /* JADX INFO: renamed from: lambda$onCreate$6$com-ddinform-advers-activities-settings-SetupBinarActivity, reason: not valid java name */
    /* synthetic */ void m497x8ac19fd0(View view) {
        sendBroadcastToAnnotationDialog(view);
        viewSettingsBottomSheetDialog(getSupportFragmentManager(), new DialogSettingsAnnotation(), "DialogSettingsAnnotation");
    }

    /* JADX INFO: renamed from: lambda$onCreate$7$com-ddinform-advers-activities-settings-SetupBinarActivity, reason: not valid java name */
    /* synthetic */ void m498x90c56b2f(View view) {
        sendBroadcastToAnnotationDialog(view);
        viewSettingsBottomSheetDialog(getSupportFragmentManager(), new DialogSettingsAnnotation(), "DialogSettingsAnnotation");
    }

    /* JADX INFO: renamed from: lambda$onCreate$8$com-ddinform-advers-activities-settings-SetupBinarActivity, reason: not valid java name */
    /* synthetic */ void m499x96c9368e(View view) {
        sendBroadcastToAnnotationDialog(view);
        viewSettingsBottomSheetDialog(getSupportFragmentManager(), new DialogSettingsAnnotation(), "DialogSettingsAnnotation");
    }

    /* JADX INFO: renamed from: lambda$onCreate$9$com-ddinform-advers-activities-settings-SetupBinarActivity, reason: not valid java name */
    /* synthetic */ void m500x9ccd01ed(View view) {
        sendBroadcastToAnnotationDialog(view);
        viewSettingsBottomSheetDialog(getSupportFragmentManager(), new DialogSettingsAnnotation(), "DialogSettingsAnnotation");
    }

    /* JADX INFO: renamed from: lambda$onCreate$10$com-ddinform-advers-activities-settings-SetupBinarActivity, reason: not valid java name */
    /* synthetic */ void m465x34df2f6f(View view) {
        sendBroadcastToAnnotationDialog(view);
        viewSettingsBottomSheetDialog(getSupportFragmentManager(), new DialogSettingsAnnotation(), "DialogSettingsAnnotation");
    }

    /* JADX INFO: renamed from: lambda$onCreate$11$com-ddinform-advers-activities-settings-SetupBinarActivity, reason: not valid java name */
    /* synthetic */ void m466x3ae2face(View view) {
        sendBroadcastToAnnotationDialog(view);
        viewSettingsBottomSheetDialog(getSupportFragmentManager(), new DialogSettingsAnnotation(), "DialogSettingsAnnotation");
    }

    /* JADX INFO: renamed from: lambda$onCreate$12$com-ddinform-advers-activities-settings-SetupBinarActivity, reason: not valid java name */
    /* synthetic */ void m467x40e6c62d(View view) {
        sendBroadcastToAnnotationDialog(view);
        viewSettingsBottomSheetDialog(getSupportFragmentManager(), new DialogSettingsAnnotation(), "DialogSettingsAnnotation");
    }

    /* JADX INFO: renamed from: lambda$onCreate$13$com-ddinform-advers-activities-settings-SetupBinarActivity, reason: not valid java name */
    /* synthetic */ void m468x46ea918c(View view) {
        sendBroadcastToAnnotationDialog(view);
        viewSettingsBottomSheetDialog(getSupportFragmentManager(), new DialogSettingsAnnotation(), "DialogSettingsAnnotation");
    }

    /* JADX INFO: renamed from: lambda$onCreate$14$com-ddinform-advers-activities-settings-SetupBinarActivity, reason: not valid java name */
    /* synthetic */ void m469x4cee5ceb(View view) {
        sendBroadcastToAnnotationDialog(view);
        viewSettingsBottomSheetDialog(getSupportFragmentManager(), new DialogSettingsAnnotation(), "DialogSettingsAnnotation");
    }

    /* JADX INFO: renamed from: lambda$onCreate$15$com-ddinform-advers-activities-settings-SetupBinarActivity, reason: not valid java name */
    /* synthetic */ void m470x52f2284a(View view) {
        this.linearHeaterSettingsLayout.setVisibility(0);
        this.linearHeaterProfileLayout.setVisibility(8);
        setSettingsTabState(true);
        if (getSharedPreferences("user", 0).getBoolean(Preferences.KEY_MODEM_DRAGONFLY, false)) {
            this.resetSettingsTextButton.setVisibility(0);
        }
        this.linearInputEngineCondition.setVisibility(0);
        this.linearLayoutExternalOperating.setVisibility(0);
        this.saveSettingsTextButton.setVisibility(0);
    }

    /* JADX INFO: renamed from: lambda$onCreate$16$com-ddinform-advers-activities-settings-SetupBinarActivity, reason: not valid java name */
    /* synthetic */ void m471x58f5f3a9(View view) {
        this.linearHeaterSettingsLayout.setVisibility(8);
        this.linearHeaterProfileLayout.setVisibility(0);
        setSettingsTabState(false);
        if (getSharedPreferences("user", 0).getBoolean(Preferences.KEY_MODEM_DRAGONFLY, false)) {
            this.resetSettingsTextButton.setVisibility(8);
        }
        this.linearInputEngineCondition.setVisibility(8);
        this.linearLayoutExternalOperating.setVisibility(8);
        this.saveSettingsTextButton.setVisibility(8);
    }

    /* JADX INFO: renamed from: lambda$onCreate$17$com-ddinform-advers-activities-settings-SetupBinarActivity, reason: not valid java name */
    /* synthetic */ void m472x5ef9bf08(View view) {
        viewSettingsBottomSheetDialog(getSupportFragmentManager(), new DialogResetSettings(), "DialogResetSettings");
    }

    /* JADX INFO: renamed from: lambda$onCreate$18$com-ddinform-advers-activities-settings-SetupBinarActivity, reason: not valid java name */
    /* synthetic */ void m473x64fd8a67(View view) {
        sendInstallationData();
        Toast.makeText(getApplicationContext(), R.string.toast_heater_profile_updated, 0).show();
        Control.isChangedProfileDevice = true;
    }

    /* JADX INFO: renamed from: lambda$onCreate$19$com-ddinform-advers-activities-settings-SetupBinarActivity, reason: not valid java name */
    /* synthetic */ void m474x6b0155c6(TextView textView, View view) {
        ((ClipboardManager) getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("text", textView.getText().toString()));
    }

    /* JADX INFO: renamed from: lambda$onCreate$20$com-ddinform-advers-activities-settings-SetupBinarActivity, reason: not valid java name */
    /* synthetic */ void m476xef54cff0(TextView textView, View view) {
        ((ClipboardManager) getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("text", textView.getText().toString()));
    }

    /* JADX INFO: renamed from: lambda$onCreate$21$com-ddinform-advers-activities-settings-SetupBinarActivity, reason: not valid java name */
    /* synthetic */ void m477xf5589b4f(TextView textView, View view) {
        ((ClipboardManager) getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("text", textView.getText().toString()));
    }

    /* JADX INFO: renamed from: lambda$onCreate$22$com-ddinform-advers-activities-settings-SetupBinarActivity, reason: not valid java name */
    /* synthetic */ void m478xfb5c66ae() {
        new HelperHttp(this, Intents.INTENT_INSTALLATION_LOCATION, Intents.INTENT_VEHICLE_INSTALLATION_FORM, Intents.INTENT_VEHICLE_INSTALLATION_FORM, null).getHeaterForm(URL.HEATER_FORM);
        hidePreloader();
    }

    /* JADX INFO: renamed from: lambda$onCreate$23$com-ddinform-advers-activities-settings-SetupBinarActivity, reason: not valid java name */
    /* synthetic */ void m479x160320d(View view) {
        Control.isProfileChanged = true;
        int i = this.currentSpaceValue + 1;
        this.currentSpaceValue = i;
        this.editInstallationSpaceNumber.setText(String.valueOf(i));
    }

    /* JADX INFO: renamed from: lambda$onCreate$24$com-ddinform-advers-activities-settings-SetupBinarActivity, reason: not valid java name */
    /* synthetic */ void m480x763fd6c(View view) {
        if (this.currentSpaceValue > 1) {
            Control.isProfileChanged = true;
            int i = this.currentSpaceValue - 1;
            this.currentSpaceValue = i;
            this.editInstallationSpaceNumber.setText(String.valueOf(i));
        }
    }

    /* JADX INFO: renamed from: lambda$onCreate$25$com-ddinform-advers-activities-settings-SetupBinarActivity, reason: not valid java name */
    /* synthetic */ void m481xd67c8cb(View view) {
        Control.isProfileChanged = true;
        int i = this.currentBoatValue + 1;
        this.currentBoatValue = i;
        this.editInstallationBoatNumber.setText(String.valueOf(i));
    }

    /* JADX INFO: renamed from: lambda$onCreate$26$com-ddinform-advers-activities-settings-SetupBinarActivity, reason: not valid java name */
    /* synthetic */ void m482x136b942a(View view) {
        if (this.currentBoatValue > 1) {
            Control.isProfileChanged = true;
            int i = this.currentBoatValue - 1;
            this.currentBoatValue = i;
            this.editInstallationBoatNumber.setText(String.valueOf(i));
        }
    }

    /* JADX INFO: renamed from: lambda$onCreate$28$com-ddinform-advers-activities-settings-SetupBinarActivity, reason: not valid java name */
    /* synthetic */ void m484x1f732ae8(View view) {
        InstallationTypeBottomSheet installationTypeBottomSheet = new InstallationTypeBottomSheet();
        installationTypeBottomSheet.setOnItemSelectedListener(new InstallationTypeBottomSheet.OnItemSelectedListener() { // from class: com.ddinform.advers.activities.settings.SetupBinarActivity$$ExternalSyntheticLambda51
            @Override // com.ddinform.advers.sheets.InstallationTypeBottomSheet.OnItemSelectedListener
            public final void onItemSelected(String str) {
                this.f$0.m483x196f5f89(str);
            }
        });
        installationTypeBottomSheet.show(getSupportFragmentManager(), "InstallationTypeBottomSheet");
    }

    /* JADX INFO: renamed from: lambda$onCreate$27$com-ddinform-advers-activities-settings-SetupBinarActivity, reason: not valid java name */
    /* synthetic */ void m483x196f5f89(String str) {
        Control.isProfileChanged = true;
        this.heaterProfileInstallationTypePicker.setBackgroundResource(R.drawable.closed_spinner_background);
        String[] stringArray = getResources().getStringArray(R.array.installation_types);
        if (Objects.equals(str, stringArray[0])) {
            this.heaterProfileInstallationTypePicker.setText(R.string.installation_type_value_auto);
            this.linearCarBrand.setVisibility(0);
            this.linearSpaceNumber.setVisibility(8);
            this.linearBoatNumber.setVisibility(8);
            this.installationTypeValue = "car";
            resetCarBrandSpinnerPlaceholder();
            resetCarModelSpinnerPlaceholder();
            return;
        }
        if (Objects.equals(str, stringArray[1])) {
            this.heaterProfileInstallationTypePicker.setText(R.string.installation_type_value_space);
            this.linearCarBrand.setVisibility(8);
            this.linearCarModel.setVisibility(8);
            this.linearSpaceNumber.setVisibility(0);
            this.linearBoatNumber.setVisibility(8);
            this.installationTypeValue = "space";
            this.isFirstResetCarBrand = false;
            this.isFirstResetCarModel = false;
            Control.initialCarBrandSelection = false;
            Control.initialCarModelSelection = false;
            return;
        }
        if (Objects.equals(str, stringArray[2])) {
            this.heaterProfileInstallationTypePicker.setText(R.string.installation_type_value_boat);
            this.linearCarBrand.setVisibility(8);
            this.linearCarModel.setVisibility(8);
            this.linearSpaceNumber.setVisibility(8);
            this.linearBoatNumber.setVisibility(0);
            this.installationTypeValue = "boat";
            this.isFirstResetCarBrand = false;
            this.isFirstResetCarModel = false;
            Control.initialCarBrandSelection = false;
            Control.initialCarModelSelection = false;
            return;
        }
        if (Objects.equals(str, stringArray[3])) {
            this.heaterProfileInstallationTypePicker.setText(R.string.installation_type_value_not_selected);
            this.linearCarBrand.setVisibility(8);
            this.linearCarModel.setVisibility(8);
            this.linearSpaceNumber.setVisibility(8);
            this.linearBoatNumber.setVisibility(8);
            this.installationTypeValue = "";
            this.isFirstResetCarBrand = false;
            this.isFirstResetCarModel = false;
            Control.initialCarBrandSelection = false;
            Control.initialCarModelSelection = false;
        }
    }

    /* JADX INFO: renamed from: lambda$onCreate$30$com-ddinform-advers-activities-settings-SetupBinarActivity, reason: not valid java name */
    /* synthetic */ void m487xa9ca7071(View view) {
        CarBrandsBottomSheet carBrandsBottomSheet = new CarBrandsBottomSheet(this.vehicleCarBrands);
        carBrandsBottomSheet.setOnItemSelectedListener(new CarBrandsBottomSheet.OnItemSelectedListener() { // from class: com.ddinform.advers.activities.settings.SetupBinarActivity$$ExternalSyntheticLambda6
            @Override // com.ddinform.advers.sheets.CarBrandsBottomSheet.OnItemSelectedListener
            public final void onItemSelected(String str, int i) {
                this.f$0.m485x2576f647(str, i);
            }
        });
        carBrandsBottomSheet.show(getSupportFragmentManager(), "CarBrandsBottomSheet");
    }

    /* JADX INFO: renamed from: lambda$onCreate$29$com-ddinform-advers-activities-settings-SetupBinarActivity, reason: not valid java name */
    /* synthetic */ void m485x2576f647(String str, int i) {
        Control.isProfileChanged = true;
        this.heaterProfileCarModelPicker.setText(R.string.installation_type_value_not_selected);
        this.saveProfileTextButton.setAlpha(0.3f);
        this.saveProfileTextButton.setClickable(false);
        this.installationCarBrandValue = String.valueOf(i);
        this.heaterProfileCarBrandPicker.setText(str);
        Control.carBrandName = str;
        this.vehicleCarModels.clear();
        new HelperHttp(getApplicationContext(), Intents.INTENT_INSTALLATION_LOCATION, Intents.INTENT_VEHICLE_MODELS, Intents.INTENT_VEHICLE_MODELS, null).getVehicleModels(URL.VEHICLES + i);
        this.linearCarModel.setVisibility(0);
        this.isFirstResetCarBrand = false;
        Control.isPlaceholderCarBrand = false;
        Control.initialCarBrandSelection = false;
    }

    /* JADX INFO: renamed from: lambda$onCreate$32$com-ddinform-advers-activities-settings-SetupBinarActivity, reason: not valid java name */
    /* synthetic */ void m489xb5d2072f(View view) {
        CarModelsBottomSheet carModelsBottomSheet = new CarModelsBottomSheet(this.vehicleCarModels);
        carModelsBottomSheet.setOnItemSelectedListener(new CarModelsBottomSheet.OnItemSelectedListener() { // from class: com.ddinform.advers.activities.settings.SetupBinarActivity$$ExternalSyntheticLambda7
            @Override // com.ddinform.advers.sheets.CarModelsBottomSheet.OnItemSelectedListener
            public final void onItemSelected(String str, int i) {
                this.f$0.m488xafce3bd0(str, i);
            }
        });
        carModelsBottomSheet.show(getSupportFragmentManager(), "CarModelsBottomSheet");
    }

    /* JADX INFO: renamed from: lambda$onCreate$31$com-ddinform-advers-activities-settings-SetupBinarActivity, reason: not valid java name */
    /* synthetic */ void m488xafce3bd0(String str, int i) {
        Control.isProfileChanged = true;
        this.installationCarModelValue = String.valueOf(i);
        this.heaterProfileCarModelPicker.setText(str);
        Control.carModelName = str;
        this.saveProfileTextButton.setAlpha(1.0f);
        this.saveProfileTextButton.setClickable(true);
        Control.isPlaceholderCarModel = false;
        Control.initialCarModelSelection = false;
        this.isFirstResetCarModel = false;
    }

    /* JADX INFO: renamed from: lambda$onCreate$34$com-ddinform-advers-activities-settings-SetupBinarActivity, reason: not valid java name */
    /* synthetic */ void m490xc1d99ded(TextView textView, View view) {
        ((ClipboardManager) getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("text", textView.getText().toString()));
    }

    /* JADX INFO: renamed from: lambda$onCreate$35$com-ddinform-advers-activities-settings-SetupBinarActivity, reason: not valid java name */
    /* synthetic */ void m491xc7dd694c(TextView textView, View view) {
        ((ClipboardManager) getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("text", textView.getText().toString()));
    }

    /* JADX INFO: renamed from: lambda$onCreate$36$com-ddinform-advers-activities-settings-SetupBinarActivity, reason: not valid java name */
    /* synthetic */ void m492xcde134ab(TextView textView, View view) {
        ((ClipboardManager) getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("text", textView.getText().toString()));
    }

    /* JADX INFO: renamed from: lambda$onCreate$37$com-ddinform-advers-activities-settings-SetupBinarActivity, reason: not valid java name */
    /* synthetic */ void m493xd3e5000a(TextView textView, View view) {
        ((ClipboardManager) getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("text", textView.getText().toString()));
    }

    /* JADX INFO: renamed from: lambda$onCreate$38$com-ddinform-advers-activities-settings-SetupBinarActivity, reason: not valid java name */
    /* synthetic */ void m494xd9e8cb69(View view, boolean z) {
        if (z) {
            final ScrollView scrollView = (ScrollView) findViewById(R.id.setup_scrollView);
            final int[] iArr = {10};
            final Timer timer = new Timer();
            timer.schedule(new TimerTask() { // from class: com.ddinform.advers.activities.settings.SetupBinarActivity.6
                @Override // java.util.TimerTask, java.lang.Runnable
                public void run() {
                    scrollView.scrollTo(0, 10000);
                    int[] iArr2 = iArr;
                    int i = iArr2[0];
                    if (i > 0) {
                        iArr2[0] = i - 1;
                    } else {
                        timer.cancel();
                    }
                }
            }, 100L, 100L);
        }
    }

    public void setBroadcast() {
        this.br = new BroadcastReceiver() { // from class: com.ddinform.advers.activities.settings.SetupBinarActivity.8
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                Bundle extras = intent.getExtras();
                if (extras != null) {
                    String string = extras.getString(Intents.INTENT_VEHICLE_INSTALLATION_FORM);
                    if (string != null) {
                        SetupBinarActivity.this.parsingGetHeaterInstallationForm(string);
                    }
                    String string2 = extras.getString(Intents.INTENT_VEHICLE_BRANDS);
                    if (string2 != null) {
                        SetupBinarActivity.this.parsingGetVehicleBrands(string2);
                    }
                    String string3 = extras.getString(Intents.INTENT_VEHICLE_MODELS);
                    if (string3 != null) {
                        SetupBinarActivity.this.parsingGetVehicleModels(string3);
                    }
                    String string4 = extras.getString(Intents.INTENT_GET_ANNOTATIONS_SETTINGS, null);
                    if (string4 != null) {
                        SetupBinarActivity.this.parsingGetBleAnnotations(string4);
                    }
                    String string5 = extras.getString(Intents.INTENT_DRAGONFLY_PREHEATER_MODE, Control.globalPreheaterMode);
                    if (!Objects.equals(string5, "")) {
                        if (string5 == null) {
                            SetupBinarActivity.this.setupWarmUpAutoRadioButton.setChecked(true);
                            SetupBinarActivity.this.setupWarmUpManualRadioButton.setChecked(false);
                            SetupBinarActivity.this.isWarmUpManual = false;
                            SetupBinarActivity.this.isWarmUpAuto = true;
                        } else {
                            string5.hashCode();
                            if (string5.equals("manual")) {
                                SetupBinarActivity.this.setupWarmUpManualRadioButton.setChecked(true);
                                SetupBinarActivity.this.setupWarmUpAutoRadioButton.setChecked(false);
                                SetupBinarActivity.this.isWarmUpManual = true;
                                SetupBinarActivity.this.isWarmUpAuto = false;
                            } else if (string5.equals(DebugKt.DEBUG_PROPERTY_VALUE_AUTO)) {
                                SetupBinarActivity.this.setupWarmUpAutoRadioButton.setChecked(true);
                                SetupBinarActivity.this.setupWarmUpManualRadioButton.setChecked(false);
                                SetupBinarActivity.this.isWarmUpManual = false;
                                SetupBinarActivity.this.isWarmUpAuto = true;
                            }
                        }
                    }
                    String string6 = extras.getString(Intents.INTENT_DRAGONFLY_ENGINE_STATE, Control.globalStateEngine);
                    Log.i(SetupBinarActivity.TAG, "settingsEngineState: " + string6);
                    SharedPreferences sharedPreferences = SetupBinarActivity.this.getSharedPreferences("user", 0);
                    if (sharedPreferences.getBoolean(Preferences.KEY_MODEM_DRAGONFLY, false) && !Objects.equals(string6, "")) {
                        string6.hashCode();
                        if (string6.equals("lead")) {
                            SetupBinarActivity.this.setupEngineInputByLeadRadioButton.setChecked(true);
                            SetupBinarActivity.this.setupEngineInputByVoltageRadioButton.setChecked(false);
                            SetupBinarActivity.this.isEngineStateByLead = true;
                            SetupBinarActivity.this.isEngineStateVolt = false;
                        } else if (string6.equals("volt")) {
                            SetupBinarActivity.this.setupEngineInputByVoltageRadioButton.setChecked(true);
                            SetupBinarActivity.this.setupEngineInputByLeadRadioButton.setChecked(false);
                            SetupBinarActivity.this.isEngineStateVolt = true;
                            SetupBinarActivity.this.isEngineStateByLead = false;
                        }
                    }
                    boolean z = extras.getBoolean(Intents.INTENT_ACCEPT_EXIT_FROM_SETTINGS_MAIN, false);
                    boolean z2 = extras.getBoolean(Intents.INTENT_ACCEPT_EXIT_FROM_SETTINGS_DEVICES, false);
                    boolean z3 = extras.getBoolean(Intents.INTENT_ACCEPT_EXIT_FROM_SETTINGS_TIMERS, false);
                    if (z) {
                        Intent intent2 = new Intent(Intents.MAIN_BROADCAST_ACTION);
                        intent2.putExtra(Intents.INTENT_BOTTOM_NAV_MAIN, true);
                        SetupBinarActivity.this.sendBroadcast(intent2);
                        Intent intent3 = new Intent(SetupBinarActivity.this, (Class<?>) MainActivity.class);
                        intent3.setFlags(603979776);
                        SetupBinarActivity.this.overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                        SetupBinarActivity.this.startActivity(intent3);
                    }
                    if (z3) {
                        Intent intent4 = SetupBinarActivity.this.setupToIntent();
                        if (intent4 != null) {
                            if (sharedPreferences.getBoolean(Preferences.KEY_MODEM_ECO_DEVICE, false)) {
                                intent4.putExtra(Intents.INTENT_VIEW_TIMERS, true);
                                SetupBinarActivity.this.setResult(101, intent4);
                            } else {
                                Intent intent5 = new Intent(Intents.MAIN_BROADCAST_ACTION);
                                intent5.putExtra(Intents.INTENT_TIMERS_FROM_SETUP, true);
                                SetupBinarActivity.this.sendBroadcast(intent5);
                            }
                        }
                        SetupBinarActivity.this.finish();
                    }
                    if (z2) {
                        Intent intent6 = new Intent(Intents.MAIN_BROADCAST_ACTION);
                        intent6.putExtra(Intents.INTENT_BOTTOM_NAV_DEVICES, true);
                        SetupBinarActivity.this.sendBroadcast(intent6);
                        Intent intent7 = new Intent(SetupBinarActivity.this, (Class<?>) MainActivity.class);
                        intent7.setFlags(603979776);
                        SetupBinarActivity.this.overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                        SetupBinarActivity.this.startActivity(intent7);
                    }
                    if (extras.getBoolean(Intents.INTENT_RESET_SETTINGS_VARIABLES, false)) {
                        SetupBinarActivity.this.finish();
                    }
                }
            }
        };
        IntentFilter intentFilter = new IntentFilter(Intents.INTENT_HEATER_SETUP_SCREEN);
        if (Build.VERSION.SDK_INT >= 34) {
            registerReceiver(this.br, intentFilter, 2);
        } else {
            registerReceiver(this.br, intentFilter);
        }
    }

    public void parsingGetBleAnnotations(String str) {
        JSONObject jSONObject = null;
        try {
            JSONObject jSONObject2 = new JSONObject(str);
            try {
                Log.i(TAG, "parsingGetBleAnnotations: " + str);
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
                SharedPreferences.Editor editorEdit = getSharedPreferences("user", 0).edit();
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
                    Log.i(TAG, "parsingGetBleAnnotations, формат JSON не соответствует");
                    return;
                }
                Log.e(TAG, "parsingGetBleAnnotations, exception: " + e);
            }
        } catch (Exception e2) {
            e = e2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x00a4  */
    public void parsingGetHeaterInstallationForm(String str) {
        Exception exc;
        byte b;
        JSONObject jSONObject = null;
        try {
            JSONObject jSONObject2 = new JSONObject(str);
            try {
                Log.i(TAG, "parsingGetHeaterInstallationForm: " + str);
                SharedPreferences sharedPreferences = getSharedPreferences(getSharedPreferences(Terminal.APP_PREFERENCES, 0).getString(Preferences.KEY_SELECTED_DEVICE, Control.globalSelectedIdDevice), 0);
                sharedPreferences.getString(Preferences.KEY_HEATER_INFO_PRODUCT_TYPE, "");
                String string = sharedPreferences.getString(Preferences.KEY_HEATER_INFO_VEHICLE_MARK, Control.carBrandName);
                String string2 = sharedPreferences.getString(Preferences.KEY_HEATER_INFO_VEHICLE_MODEL, Control.carModelName);
                String string3 = sharedPreferences.getString(Preferences.KEY_SAVED_SPACE_NUMBER, "");
                String string4 = sharedPreferences.getString(Preferences.KEY_SAVED_BOAT_NUMBER, "");
                this.heaterInfo = new HeaterInfo();
                String strOptString = jSONObject2.optString("installation");
                this.installationTypeValue = strOptString;
                strOptString.replace("\"", "").trim();
                String str2 = this.installationTypeValue;
                int iHashCode = str2.hashCode();
                if (iHashCode != 98260) {
                    if (iHashCode != 3029312) {
                        if (iHashCode == 109637894 && str2.equals("space")) {
                            b = 1;
                        } else {
                            b = -1;
                        }
                    } else if (str2.equals("boat")) {
                        b = 2;
                    } else {
                        b = -1;
                    }
                } else if (str2.equals("car")) {
                    b = 0;
                } else {
                    b = -1;
                }
                if (b == 0) {
                    this.heaterProfileInstallationTypePicker.setText(getResources().getString(R.string.installation_type_value_auto));
                    this.heaterProfileCarBrandPicker.setText(string);
                    this.heaterProfileCarModelPicker.setText(string2);
                    this.linearCarBrand.setVisibility(0);
                    this.linearCarModel.setVisibility(0);
                    this.linearSpaceNumber.setVisibility(8);
                    this.linearBoatNumber.setVisibility(8);
                } else if (b == 1) {
                    this.heaterProfileInstallationTypePicker.setText(getResources().getString(R.string.installation_type_value_space));
                    if (Objects.equals(string3, "")) {
                        this.editInstallationSpaceNumber.setText("1");
                    } else {
                        this.editInstallationSpaceNumber.setText(string3);
                    }
                    this.linearSpaceNumber.setVisibility(0);
                    this.linearBoatNumber.setVisibility(8);
                    this.linearCarBrand.setVisibility(8);
                    this.linearCarModel.setVisibility(8);
                } else if (b != 2) {
                    this.heaterProfileInstallationTypePicker.setText(getResources().getString(R.string.installation_type_value_not_selected));
                    this.linearCarBrand.setVisibility(8);
                    this.linearCarModel.setVisibility(8);
                    this.linearSpaceNumber.setVisibility(8);
                    this.linearBoatNumber.setVisibility(8);
                } else {
                    this.heaterProfileInstallationTypePicker.setText(getResources().getString(R.string.installation_type_value_boat));
                    if (Objects.equals(string4, "")) {
                        this.editInstallationBoatNumber.setText("1");
                    } else {
                        this.editInstallationBoatNumber.setText(string4);
                    }
                    this.linearSpaceNumber.setVisibility(8);
                    this.linearBoatNumber.setVisibility(0);
                    this.linearCarBrand.setVisibility(8);
                    this.linearCarModel.setVisibility(8);
                }
                if (jSONObject2.has("vehicle_mark")) {
                    this.heaterInfo.vehicleMark = jSONObject2.getString("vehicle_mark");
                    this.installationCarBrandValue = this.heaterInfo.vehicleMark;
                } else {
                    Log.i(TAG, "PLACEHOLDER VEHICLE MARK");
                }
                if (jSONObject2.has("vehicle_model")) {
                    this.heaterInfo.vehicleModel = jSONObject2.getString("vehicle_model");
                    this.installationCarModelValue = this.heaterInfo.vehicleModel;
                } else {
                    Log.i(TAG, "PLACEHOLDER VEHICLE MODEL");
                }
                setupInstallationTypeSpinner();
                setupVehicleCarSpinner();
                this.vehicleCarModels.remove(0);
                if (this.heaterProfileCarModelPicker.getVisibility() == 0 && Control.isGetCarModelsOnce) {
                    new HelperHttp(getApplicationContext(), Intents.INTENT_INSTALLATION_LOCATION, Intents.INTENT_VEHICLE_MODELS, Intents.INTENT_VEHICLE_MODELS, null).getVehicleModels(URL.VEHICLES + this.installationCarBrandValue);
                    Control.isGetCarModelsOnce = false;
                }
            } catch (Exception e) {
                exc = e;
                jSONObject = jSONObject2;
                exc.printStackTrace();
                if (jSONObject == null) {
                    Log.i(TAG, "parsingGetHeaterInstallationForm, формат JSON не соответствует");
                    return;
                }
                Log.e(TAG, "parsingGetHeaterInstallationForm, exception: " + jSONObject + exc);
            }
        } catch (Exception e2) {
            exc = e2;
        }
    }

    public void parsingGetVehicleBrands(String str) {
        JSONArray jSONArray = null;
        try {
            JSONArray jSONArray2 = new JSONArray(str);
            for (int i = 0; i < jSONArray2.length(); i++) {
                try {
                    JSONObject jSONObject = jSONArray2.getJSONObject(i);
                    this.vehicleCarBrands.add(new CarBrand(jSONObject.getInt("value"), jSONObject.getString("label")));
                } catch (Exception e) {
                    e = e;
                    jSONArray = jSONArray2;
                    e.printStackTrace();
                    if (jSONArray == null) {
                        Log.i(TAG, "vehicles, формат JSON не соответствует");
                        return;
                    }
                    Log.e(TAG, "vehicles, exception: " + e.getMessage());
                    return;
                }
            }
            this.vehicleCarBrands.remove(0);
        } catch (Exception e2) {
            e = e2;
        }
    }

    public void parsingGetVehicleModels(String str) {
        JSONArray jSONArray = null;
        try {
            JSONArray jSONArray2 = new JSONArray(str);
            for (int i = 0; i < jSONArray2.length(); i++) {
                try {
                    JSONObject jSONObject = jSONArray2.getJSONObject(i);
                    this.vehicleCarModels.add(new CarModel(jSONObject.getInt("value"), jSONObject.getString("label")));
                } catch (Exception e) {
                    e = e;
                    jSONArray = jSONArray2;
                    e.printStackTrace();
                    if (jSONArray == null) {
                        Log.i(TAG, "vehicles models, формат JSON не соответствует");
                        return;
                    }
                    Log.e(TAG, "vehicles models, exception: " + e.getMessage());
                    return;
                }
            }
            setupVehicleCarModelsSpinner();
        } catch (Exception e2) {
            e = e2;
        }
    }

    public void sendInstallationData() {
        if (Objects.equals(this.installationTypeValue, "car")) {
            if (this.saveProfileTextButton.getAlpha() == 1.0f) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("installation", this.installationTypeValue);
                    jSONObject.put("vehicle_mark", this.installationCarBrandValue);
                    jSONObject.put("vehicle_model", this.installationCarModelValue);
                } catch (JSONException e) {
                    Log.e(TAG, "installation, exception: " + e);
                }
                Log.i(TAG, "installationJson CAR: " + jSONObject);
                new HelperHttp(this, Intents.INTENT_INSTALLATION_LOCATION, Intents.INTENT_PATCH_HEATER_INFO, Intents.INTENT_PATCH_HEATER_INFO, null).setHeaterInfo(7, URL.HEATER_PATCH, jSONObject);
                sendBroadcastToMainScreen();
                finish();
            }
        } else if (this.saveProfileTextButton.getAlpha() == 1.0f) {
            JSONObject jSONObject2 = new JSONObject();
            try {
                if (Objects.equals(this.installationTypeValue, "")) {
                    jSONObject2.put("installation", JSONObject.NULL);
                } else {
                    jSONObject2.put("installation", this.installationTypeValue);
                }
                jSONObject2.put("vehicle_mark", (Object) null);
                jSONObject2.put("vehicle_model", (Object) null);
            } catch (JSONException e2) {
                Log.e(TAG, "installation, exception: " + e2);
            }
            Log.i(TAG, "installationJson NOT CAR: " + jSONObject2);
            new HelperHttp(this, Intents.INTENT_INSTALLATION_LOCATION, Intents.INTENT_PATCH_HEATER_INFO, Intents.INTENT_PATCH_HEATER_INFO, null).setHeaterInfo(7, URL.HEATER_PATCH, jSONObject2);
            if (this.editInstallationSpaceNumber.getVisibility() == 0) {
                SharedPreferences.Editor editorEdit = getSharedPreferences(getSharedPreferences(Terminal.APP_PREFERENCES, 0).getString(Preferences.KEY_SELECTED_DEVICE, Control.globalSelectedIdDevice), 0).edit();
                editorEdit.putString(Preferences.KEY_SAVED_SPACE_NUMBER, ((Editable) Objects.requireNonNull(this.editInstallationSpaceNumber.getText())).toString());
                editorEdit.apply();
            }
            if (this.editInstallationBoatNumber.getVisibility() == 0) {
                SharedPreferences.Editor editorEdit2 = getSharedPreferences(getSharedPreferences(Terminal.APP_PREFERENCES, 0).getString(Preferences.KEY_SELECTED_DEVICE, Control.globalSelectedIdDevice), 0).edit();
                editorEdit2.putString(Preferences.KEY_SAVED_BOAT_NUMBER, ((Editable) Objects.requireNonNull(this.editInstallationBoatNumber.getText())).toString());
                editorEdit2.apply();
            }
            sendBroadcastToMainScreen();
            finish();
        }
        SharedPreferences sharedPreferences = getSharedPreferences(getSharedPreferences(Terminal.APP_PREFERENCES, 0).getString(Preferences.KEY_SELECTED_DEVICE, Control.globalSelectedIdDevice), 0);
        String str = this.installationTypeValue;
        str.hashCode();
        switch (str) {
            case "car":
                SharedPreferences.Editor editorEdit3 = sharedPreferences.edit();
                editorEdit3.putString(Preferences.KEY_SAVED_CAR_BRAND, this.heaterProfileCarBrandPicker.getText().toString());
                editorEdit3.putString(Preferences.KEY_SAVED_CAR_MODEL, this.heaterProfileCarModelPicker.getText().toString());
                editorEdit3.apply();
                break;
            case "boat":
                SharedPreferences.Editor editorEdit4 = sharedPreferences.edit();
                editorEdit4.putString(Preferences.KEY_SAVED_INSTALLATION_TYPE, this.installationTypeValue);
                editorEdit4.apply();
                break;
            case "space":
                SharedPreferences.Editor editorEdit5 = sharedPreferences.edit();
                editorEdit5.putString(Preferences.KEY_SAVED_INSTALLATION_TYPE, this.installationTypeValue);
                editorEdit5.apply();
                break;
            default:
                SharedPreferences.Editor editorEdit6 = sharedPreferences.edit();
                editorEdit6.putString(Preferences.KEY_SAVED_INSTALLATION_TYPE, null);
                editorEdit6.apply();
                break;
        }
        SharedPreferences.Editor editorEdit7 = sharedPreferences.edit();
        editorEdit7.putString(Preferences.KEY_SAVED_INSTALLATION_TYPE, this.installationTypeValue);
        editorEdit7.apply();
        SharedPreferences.Editor editorEdit8 = getSharedPreferences("user", 0).edit();
        editorEdit8.putBoolean(Preferences.KEY_FIRST_LAUNCH, false);
        editorEdit8.apply();
    }

    public void sendBroadcastToAnnotationDialog(View view) {
        Intent intent = new Intent(Intents.INTENT_SETTINGS_ANNOTATION_DIALOG);
        SharedPreferences sharedPreferences = getSharedPreferences("user", 0);
        String strReplace = sharedPreferences.getString(Preferences.KEY_ANNOTATION_AIR_MODE, Control.annotationAirMode).replace("\\n", "\n\n");
        String strReplace2 = sharedPreferences.getString(Preferences.KEY_ANNOTATION_WORK_TIME, Control.annotationWorkTime).replace("\\n", "\n\n");
        String strReplace3 = sharedPreferences.getString(Preferences.KEY_ANNOTATION_CIRCULATION_WAIT, Control.annotationWarmupCirculationWait).replace("\\n", "\n\n");
        String strReplace4 = sharedPreferences.getString(Preferences.KEY_ANNOTATION_CIRCULATION_ENGINE, Control.annotationCirculationEngine).replace("\\n", "\n\n");
        String strReplace5 = sharedPreferences.getString(Preferences.KEY_ANNOTATION_EXTERNAL_START, Control.annotationExternalStart).replace("\\n", "\n\n");
        String strReplace6 = sharedPreferences.getString(Preferences.KEY_ANNOTATION_FURNACE_ON, Control.annotationFurnaceOn).replace("\\n", "\n\n");
        String strReplace7 = sharedPreferences.getString(Preferences.KEY_ANNOTATION_ENGINE_START, Control.annotationEngineStart).replace("\\n", "\n\n");
        String strReplace8 = sharedPreferences.getString(Preferences.KEY_ANNOTATION_PREHEATER_MODE, Control.annotationPreheaterMode).replace("\\n", "\n\n");
        String strReplace9 = sharedPreferences.getString(Preferences.KEY_ANNOTATION_PREHEATER_TEMP, Control.annotationPreheaterTemp).replace("\\n", "\n\n");
        String strReplace10 = sharedPreferences.getString(Preferences.KEY_ANNOTATION_WARMUP_TEMP, Control.annotationWarmupTemp).replace("\\n", "\n\n");
        String strReplace11 = sharedPreferences.getString(Preferences.KEY_ANNOTATION_FURNACE_TEMP, Control.annotationFurnaceTemp).replace("\\n", "\n\n");
        if (view.getId() == R.id.annotation_work_time_btn) {
            Control.annotationText = "Режим подогревателя";
            Control.annotationDescription = strReplace2;
        } else if (view.getId() == R.id.annotation_work_mode_air) {
            Control.annotationText = "Режим работы";
            Control.annotationDescription = strReplace;
        } else if (view.getId() == R.id.annotation_pump_engine_btn) {
            Control.annotationText = "Включение помпы при работе двигателя";
            Control.annotationDescription = strReplace4;
        } else if (view.getId() == R.id.annotation_pump_standby_btn) {
            Control.annotationText = "Включение помпы в ждущем режиме";
            Control.annotationDescription = strReplace3;
        } else if (view.getId() == R.id.annotation_preheater_mode_btn) {
            Control.annotationText = "Режим догревателя";
            Control.annotationDescription = strReplace8;
        } else if (view.getId() == R.id.annotation_external_btn) {
            Control.annotationText = "Внешний запуск";
            Control.annotationDescription = strReplace5;
        } else if (view.getId() == R.id.annotation_furnace_btn) {
            Control.annotationText = "Включение отопителя салона";
            Control.annotationDescription = strReplace6;
        } else if (view.getId() == R.id.annotation_engine_input_btn) {
            Control.annotationText = "Способ определения состояния двигателя";
            Control.annotationDescription = strReplace7;
        } else if (view.getId() == R.id.annotation_preheater_temp_btn) {
            Control.annotationText = "Целевая температура подогревателя";
            Control.annotationDescription = strReplace9;
        } else if (view.getId() == R.id.annotation_warmup_temp_btn) {
            Control.annotationText = "Целевая температура догревателя";
            Control.annotationDescription = strReplace10;
        } else if (view.getId() == R.id.annotation_furnace_temp_btn) {
            Control.annotationText = "Уставка включения отопителя салона";
            Control.annotationDescription = strReplace11;
        }
        intent.putExtra(Intents.INTENT_SETTINGS_ANNOTATION_TEXT, Control.annotationText);
        intent.putExtra(Intents.INTENT_SETTINGS_ANNOTATION_DESCRIPTION, Control.annotationDescription);
        sendBroadcast(intent);
    }

    public void sendBroadcastToMainScreen() {
        Intent intent = new Intent(Intents.MAIN_BROADCAST_ACTION);
        getSharedPreferences(getSharedPreferences(Terminal.APP_PREFERENCES, 0).getString(Preferences.KEY_SELECTED_DEVICE, Control.globalSelectedIdDevice), 0).getString(Preferences.KEY_HEATER_INFO_PRODUCT_TYPE, Control.globalInstallationProduct);
        String str = this.installationTypeValue;
        str.hashCode();
        switch (str) {
            case "car":
                this.installationHeaterName = this.heaterProfileCarBrandPicker.getText().toString() + " " + this.heaterProfileCarModelPicker.getText().toString();
                break;
            case "boat":
                this.installationHeaterName = getResources().getString(R.string.installation_type_value_boat) + " " + Objects.requireNonNull(this.editInstallationBoatNumber.getText());
                break;
            case "space":
                this.installationHeaterName = getResources().getString(R.string.installation_type_value_space) + " " + Objects.requireNonNull(this.editInstallationSpaceNumber.getText());
                break;
            default:
                this.installationHeaterName = this.productTypeText.getText().toString();
                break;
        }
        if (getSharedPreferences("user", 0).getBoolean(Preferences.KEY_MODEM_DRAGONFLY, false)) {
            intent.putExtra(Intents.INTENT_SETTINGS_DRAGONFLY_UPDATE_PROFILE_TO_MAIN, this.installationHeaterName);
            sendBroadcast(intent);
        } else {
            Control.isHeaterFormFinished = true;
            if (Control.isPu28Protocol1) {
                Intent intent2 = new Intent(Intents.MAIN_BROADCAST_ACTION);
                intent2.putExtra(Intents.INTENT_SETTINGS_BLE_UPDATE_PROFILE_TO_MAIN, this.installationHeaterName);
                sendBroadcast(intent2);
                finish();
            } else {
                Intent intent3 = new Intent(Intents.MAIN_BROADCAST_ACTION);
                intent3.putExtra(Intents.INTENT_SETTINGS_BLE_UPDATE_PROFILE_TO_MAIN, this.installationHeaterName);
                sendBroadcast(intent3);
            }
        }
        Log.i(TAG, "installationTypeValue: " + this.installationTypeValue);
        Log.i(TAG, "installationHeaterName: " + this.installationHeaterName);
        Log.i(TAG, "heaterInfoProductType: " + this.heaterInfoProductType);
    }

    private void setupInstallationTypeSpinner() {
        byte b = 0;
        SharedPreferences sharedPreferences = getSharedPreferences(getSharedPreferences(Terminal.APP_PREFERENCES, 0).getString(Preferences.KEY_SELECTED_DEVICE, Control.globalSelectedIdDevice), 0);
        sharedPreferences.getString(Preferences.KEY_HEATER_INFO_PRODUCT_TYPE, "");
        String string = sharedPreferences.getString(Preferences.KEY_HEATER_INFO_VEHICLE_MARK, Control.carBrandName);
        String string2 = sharedPreferences.getString(Preferences.KEY_HEATER_INFO_VEHICLE_MODEL, Control.carModelName);
        String string3 = sharedPreferences.getString(Preferences.KEY_SAVED_SPACE_NUMBER, "");
        String string4 = sharedPreferences.getString(Preferences.KEY_SAVED_BOAT_NUMBER, "");
        String str = this.installationTypeValue;
        str.hashCode();
        switch (str.hashCode()) {
            case 98260:
                if (!str.equals("car")) {
                    b = -1;
                }
                break;
            case 3029312:
                b = !str.equals("boat") ? (byte) -1 : (byte) 1;
                break;
            case 109637894:
                b = !str.equals("space") ? (byte) -1 : (byte) 2;
                break;
            default:
                b = -1;
                break;
        }
        switch (b) {
            case 0:
                this.heaterProfileInstallationTypePicker.setText(R.string.installation_type_value_auto);
                this.heaterProfileCarBrandPicker.setText(string);
                this.heaterProfileCarModelPicker.setText(string2);
                break;
            case 1:
                this.heaterProfileInstallationTypePicker.setText(R.string.installation_type_value_boat);
                if (!Objects.equals(string4, "")) {
                    this.editInstallationBoatNumber.setText(string4);
                } else {
                    this.editInstallationBoatNumber.setText("1");
                }
                break;
            case 2:
                this.heaterProfileInstallationTypePicker.setText(R.string.installation_type_value_space);
                if (!Objects.equals(string3, "")) {
                    this.editInstallationSpaceNumber.setText(string3);
                } else {
                    this.editInstallationSpaceNumber.setText("1");
                }
                break;
            default:
                this.heaterProfileInstallationTypePicker.setText(R.string.installation_type_value_not_selected);
                break;
        }
        this.installationTypeBottomSheet.setOnItemSelectedListener(new InstallationTypeBottomSheet.OnItemSelectedListener() { // from class: com.ddinform.advers.activities.settings.SetupBinarActivity$$ExternalSyntheticLambda9
            @Override // com.ddinform.advers.sheets.InstallationTypeBottomSheet.OnItemSelectedListener
            public final void onItemSelected(String str2) {
                this.f$0.m507x4708d575(str2);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$setupInstallationTypeSpinner$39$com-ddinform-advers-activities-settings-SetupBinarActivity, reason: not valid java name */
    /* synthetic */ void m507x4708d575(String str) {
        this.heaterProfileInstallationTypePicker.setBackgroundResource(R.drawable.closed_spinner_background);
        String[] stringArray = getResources().getStringArray(R.array.installation_types);
        if (Objects.equals(str, stringArray[0])) {
            this.heaterProfileInstallationTypePicker.setText(R.string.installation_type_value_auto);
            this.linearCarBrand.setVisibility(0);
            this.linearSpaceNumber.setVisibility(8);
            this.linearBoatNumber.setVisibility(8);
            this.installationTypeValue = "car";
            resetCarBrandSpinnerPlaceholder();
            resetCarModelSpinnerPlaceholder();
            return;
        }
        if (Objects.equals(str, stringArray[1])) {
            this.heaterProfileInstallationTypePicker.setText(R.string.installation_type_value_space);
            this.linearCarBrand.setVisibility(8);
            this.linearCarModel.setVisibility(8);
            this.linearSpaceNumber.setVisibility(0);
            this.linearBoatNumber.setVisibility(8);
            this.installationTypeValue = "space";
            this.isFirstResetCarBrand = false;
            this.isFirstResetCarModel = false;
            Control.initialCarBrandSelection = false;
            Control.initialCarModelSelection = false;
            return;
        }
        if (Objects.equals(str, stringArray[2])) {
            this.heaterProfileInstallationTypePicker.setText(R.string.installation_type_value_boat);
            this.linearCarBrand.setVisibility(8);
            this.linearCarModel.setVisibility(8);
            this.linearSpaceNumber.setVisibility(8);
            this.linearBoatNumber.setVisibility(0);
            this.installationTypeValue = "boat";
            this.isFirstResetCarBrand = false;
            this.isFirstResetCarModel = false;
            Control.initialCarBrandSelection = false;
            Control.initialCarModelSelection = false;
            return;
        }
        if (Objects.equals(str, stringArray[3])) {
            this.heaterProfileInstallationTypePicker.setText(R.string.installation_type_value_not_selected);
            this.linearCarBrand.setVisibility(8);
            this.linearCarModel.setVisibility(8);
            this.linearSpaceNumber.setVisibility(8);
            this.linearBoatNumber.setVisibility(8);
            this.installationTypeValue = "";
            this.isFirstResetCarBrand = false;
            this.isFirstResetCarModel = false;
            Control.initialCarBrandSelection = false;
            Control.initialCarModelSelection = false;
        }
    }

    private void setupVehicleCarSpinner() {
        this.carBrandsBottomSheet.setOnItemSelectedListener(new CarBrandsBottomSheet.OnItemSelectedListener() { // from class: com.ddinform.advers.activities.settings.SetupBinarActivity$$ExternalSyntheticLambda82
            @Override // com.ddinform.advers.sheets.CarBrandsBottomSheet.OnItemSelectedListener
            public final void onItemSelected(String str, int i) {
                this.f$0.m515x5d4793ab(str, i);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$setupVehicleCarSpinner$40$com-ddinform-advers-activities-settings-SetupBinarActivity, reason: not valid java name */
    /* synthetic */ void m515x5d4793ab(String str, int i) {
        if (!this.isFirstOpenCarBrandSelection) {
            this.installationCarBrandValue = String.valueOf(i);
            Control.carBrandName = str;
            this.vehicleCarModels.clear();
            new HelperHttp(getApplicationContext(), Intents.INTENT_INSTALLATION_LOCATION, Intents.INTENT_VEHICLE_MODELS, Intents.INTENT_VEHICLE_MODELS, null).getVehicleModels(URL.VEHICLES + i);
            this.linearCarModel.setVisibility(0);
            this.isFirstResetCarBrand = false;
            Control.isPlaceholderCarBrand = false;
        } else {
            Control.carBrandName = str;
            this.isFirstOpenCarBrandSelection = false;
        }
        Control.initialCarBrandSelection = false;
    }

    private void setupVehicleCarModelsSpinner() {
        this.carModelsBottomSheet.setOnItemSelectedListener(new CarModelsBottomSheet.OnItemSelectedListener() { // from class: com.ddinform.advers.activities.settings.SetupBinarActivity$$ExternalSyntheticLambda5
            @Override // com.ddinform.advers.sheets.CarModelsBottomSheet.OnItemSelectedListener
            public final void onItemSelected(String str, int i) {
                this.f$0.m514x606da4c0(str, i);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$setupVehicleCarModelsSpinner$41$com-ddinform-advers-activities-settings-SetupBinarActivity, reason: not valid java name */
    /* synthetic */ void m514x606da4c0(String str, int i) {
        this.installationCarModelValue = String.valueOf(i);
        this.heaterProfileCarModelPicker.setText(str);
        Control.carModelName = str;
        this.saveProfileTextButton.setAlpha(1.0f);
        this.saveProfileTextButton.setClickable(true);
        Control.isPlaceholderCarModel = false;
        Control.initialCarModelSelection = false;
        this.isFirstResetCarModel = false;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity
    protected void onPostCreate(Bundle bundle) {
        super.onPostCreate(bundle);
    }

    public void onClickMainFromBinarSettings(View view) {
        if (Control.isSettingsChanged || Control.isProfileChanged) {
            SharedPreferences.Editor editorEdit = getSharedPreferences("user", 0).edit();
            editorEdit.putBoolean(Preferences.KEY_SETTINGS_TO_MAIN, true);
            editorEdit.putBoolean(Preferences.KEY_SETTINGS_TO_TIMERS, false);
            editorEdit.putBoolean(Preferences.KEY_SETTINGS_TO_DEVICES, false);
            editorEdit.apply();
            viewSettingsBottomSheetDialog(getSupportFragmentManager(), new DialogExitSettings(), "DialogExitSettings");
            return;
        }
        Control.onClickCloseSettings = true;
        if (view != null) {
            ((InputMethodManager) getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
        Intent intent = new Intent(Intents.MAIN_BROADCAST_ACTION);
        intent.putExtra(Intents.INTENT_BOTTOM_NAV_MAIN, true);
        sendBroadcast(intent);
        Intent intent2 = new Intent(this, (Class<?>) MainActivity.class);
        intent2.setFlags(603979776);
        overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
        startActivity(intent2);
        finish();
    }

    public void onClickListFromBinarSettings(View view) {
        if (Control.isSettingsChanged || Control.isProfileChanged) {
            SharedPreferences.Editor editorEdit = getSharedPreferences("user", 0).edit();
            editorEdit.putBoolean(Preferences.KEY_SETTINGS_TO_MAIN, false);
            editorEdit.putBoolean(Preferences.KEY_SETTINGS_TO_TIMERS, false);
            editorEdit.putBoolean(Preferences.KEY_SETTINGS_TO_DEVICES, true);
            editorEdit.apply();
            viewSettingsBottomSheetDialog(getSupportFragmentManager(), new DialogExitSettings(), "DialogExitSettings");
            return;
        }
        Control.onClickCloseSettings = true;
        if (view != null) {
            ((InputMethodManager) getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
        Intent intent = new Intent(Intents.MAIN_BROADCAST_ACTION);
        intent.putExtra(Intents.INTENT_BOTTOM_NAV_DEVICES, true);
        sendBroadcast(intent);
        Intent intent2 = new Intent(this, (Class<?>) MainActivity.class);
        intent2.setFlags(603979776);
        overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
        startActivity(intent2);
        finish();
    }

    public void onClickTimerAndSave(View view) {
        Intent intent = setupToIntent();
        if (intent != null) {
            intent.putExtra(Intents.INTENT_VIEW_TIMERS, true);
            setResult(-1, intent);
        }
        if (view != null) {
            ((InputMethodManager) getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
        finish();
    }

    public void onClickTimerAndSaveFromBinarSettings(View view) {
        SharedPreferences sharedPreferences = getSharedPreferences("user", 0);
        if (!sharedPreferences.getBoolean(Preferences.KEY_MODEM_ECO_DEVICE, false)) {
            if (Control.isSettingsChanged || Control.isProfileChanged) {
                SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                editorEdit.putBoolean(Preferences.KEY_SETTINGS_TO_MAIN, false);
                editorEdit.putBoolean(Preferences.KEY_SETTINGS_TO_TIMERS, true);
                editorEdit.putBoolean(Preferences.KEY_SETTINGS_TO_DEVICES, false);
                editorEdit.apply();
                viewSettingsBottomSheetDialog(getSupportFragmentManager(), new DialogExitSettings(), "DialogExitSettings");
                return;
            }
            Control.onClickCloseSettings = true;
            if (view != null) {
                ((InputMethodManager) getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
            }
            if (setupToIntent() != null) {
                Intent intent = new Intent(Intents.MAIN_BROADCAST_ACTION);
                intent.putExtra(Intents.INTENT_TIMERS_FROM_SETUP, true);
                sendBroadcast(intent);
            }
            finish();
            return;
        }
        Intent intent2 = setupToIntent();
        if (intent2 != null) {
            intent2.putExtra(Intents.INTENT_VIEW_TIMERS, true);
            setResult(-1, intent2);
        }
        if (view != null) {
            ((InputMethodManager) getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
        finish();
    }

    public void onClickSave(View view) {
        Control.onClickCloseSettings = true;
        if (Control.isSettingsChanged) {
            if (view != null) {
                ((InputMethodManager) getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
            }
            Intent intent = setupToIntent();
            if (intent != null) {
                setResult(-1, intent);
            }
            finish();
            return;
        }
        finish();
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0027  */
    public void setContrastView(boolean z) {
        int i = getResources().getConfiguration().uiMode & 48;
        int i2 = ViewCompat.MEASURED_STATE_MASK;
        if (i != 16) {
            if (i == 32) {
                i2 = z ? -1 : -5000011;
            } else if (!z) {
                i2 = -9077099;
            }
        } else if (!z) {
            i2 = -9077099;
        }
        TextView textView = (TextView) findViewById(R.id.setupWorkTime);
        if (textView != null) {
            textView.setTextColor(i2);
        }
        TextView textView2 = (TextView) findViewById(R.id.setupWorkUnlimited);
        if (textView2 != null) {
            textView2.setTextColor(i2);
        }
        TextView textView3 = (TextView) findViewById(R.id.setupPreheaterAndWarmUp);
        if (textView3 != null) {
            textView3.setTextColor(i2);
        }
        TextView textView4 = (TextView) findViewById(R.id.setupWarmUpAuto);
        if (textView4 != null) {
            textView4.setTextColor(i2);
        }
        TextView textView5 = (TextView) findViewById(R.id.setupWarmUpManual);
        if (textView5 != null) {
            textView5.setTextColor(i2);
        }
        TextView textView6 = (TextView) findViewById(R.id.setupWarmUpTSetPoint);
        if (textView6 != null) {
            textView6.setTextColor(i2);
        }
        TextView textView7 = (TextView) findViewById(R.id.text_setupWarmUpTempSetpoint);
        if (textView7 != null) {
            textView7.setTextColor(i2);
        }
        TextView textView8 = (TextView) findViewById(R.id.setupPreheaterTSetPoint);
        if (textView8 != null) {
            textView8.setTextColor(i2);
        }
        TextView textView9 = (TextView) findViewById(R.id.text_setupPreheaterTempSetpoint);
        if (textView9 != null) {
            textView9.setTextColor(i2);
        }
        TextView textView10 = (TextView) findViewById(R.id.setupPumpAndVehicleHeater);
        if (textView10 != null) {
            textView10.setTextColor(i2);
        }
        TextView textView11 = (TextView) findViewById(R.id.setupPumpInStandby);
        if (textView11 != null) {
            textView11.setTextColor(i2);
        }
        TextView textView12 = (TextView) findViewById(R.id.setupPumpOnEngine);
        if (textView12 != null) {
            textView12.setTextColor(i2);
        }
        TextView textView13 = (TextView) findViewById(R.id.setupTurnOnFurnace);
        if (textView13 != null) {
            textView13.setTextColor(i2);
        }
        TextView textView14 = (TextView) findViewById(R.id.setupFurnaceTSetPoint);
        if (textView14 != null) {
            textView14.setTextColor(i2);
        }
        TextView textView15 = (TextView) findViewById(R.id.text_setupFurnaceTempSetpoint);
        if (textView15 != null) {
            textView15.setTextColor(i2);
        }
        TextView textView16 = (TextView) findViewById(R.id.setupSystem);
        if (textView16 != null) {
            textView16.setTextColor(i2);
        }
        TextView textView17 = (TextView) findViewById(R.id.setupExternalOperating);
        if (textView17 != null) {
            textView17.setTextColor(i2);
        }
        TextView textView18 = (TextView) findViewById(R.id.setupEngineInput);
        if (textView18 != null) {
            textView18.setTextColor(i2);
        }
        TextView textView19 = (TextView) findViewById(R.id.setupCelsius);
        if (textView19 != null) {
            textView19.setTextColor(i2);
        }
        TextView textView20 = (TextView) findViewById(R.id.setupFahrenheit);
        if (textView20 != null) {
            textView20.setTextColor(i2);
        }
        TextView textView21 = (TextView) findViewById(R.id.setupSystem12Hour);
        if (textView21 != null) {
            textView21.setTextColor(i2);
        }
        TextView textView22 = (TextView) findViewById(R.id.setupInfo);
        if (textView22 != null) {
            textView22.setTextColor(i2);
        }
        TextView textView23 = (TextView) findViewById(R.id.setupDeviceName);
        if (textView23 != null) {
            textView23.setTextColor(i2);
        }
        TextView textView24 = (TextView) findViewById(R.id.setupInfoHeaterId);
        if (textView24 != null) {
            textView24.setTextColor(i2);
        }
        TextView textView25 = (TextView) findViewById(R.id.text_setupInfoHeaterId);
        if (textView25 != null) {
            textView25.setTextColor(i2);
        }
        TextView textView26 = (TextView) findViewById(R.id.setupInfoHeaterSv);
        if (textView26 != null) {
            textView26.setTextColor(i2);
        }
        TextView textView27 = (TextView) findViewById(R.id.text_setupInfoHeaterSv);
        if (textView27 != null) {
            textView27.setTextColor(i2);
        }
        TextView textView28 = (TextView) findViewById(R.id.setupInfoPanelSv);
        if (textView28 != null) {
            textView28.setTextColor(i2);
        }
        TextView textView29 = (TextView) findViewById(R.id.text_setupInfoPanelSv);
        if (textView29 != null) {
            textView29.setTextColor(i2);
        }
        TextView textView30 = (TextView) findViewById(R.id.setupInfoModemSv);
        if (textView30 != null) {
            textView30.setTextColor(i2);
        }
        TextView textView31 = (TextView) findViewById(R.id.text_setupInfoModemSv);
        if (textView31 != null) {
            textView31.setTextColor(i2);
        }
        TextView textView32 = (TextView) findViewById(R.id.setupInfoTotalHours);
        if (textView32 != null) {
            textView32.setTextColor(i2);
        }
        TextView textView33 = (TextView) findViewById(R.id.text_setupInfoTotalHours);
        if (textView33 != null) {
            textView33.setTextColor(i2);
        }
        TextView textView34 = (TextView) findViewById(R.id.setupInfoDebug);
        if (textView34 != null) {
            textView34.setTextColor(i2);
        }
        TextView textView35 = (TextView) findViewById(R.id.setupInfoCheckUpdate);
        if (textView35 != null) {
            textView35.setTextColor(i2);
        }
    }

    public static byte[] preferencesToOldProtocolSetup(SharedPreferences sharedPreferences) {
        try {
            byte[] bArr = new byte[20];
            bArr[0] = 1;
            bArr[1] = 1;
            bArr[2] = 0;
            bArr[3] = (byte) sharedPreferences.getInt(Preferences.KEY_WORK_TIME_DAYS, 0);
            bArr[4] = (byte) sharedPreferences.getInt(Preferences.KEY_WORK_TIME_HOURS, 0);
            bArr[5] = (byte) sharedPreferences.getInt(Preferences.KEY_WORK_TIME_MINUTES, 0);
            if (sharedPreferences.getInt(Preferences.KEY_WORK_TIME_UNLIMITED, 0) == 1) {
                bArr[6] = 1;
            } else {
                bArr[6] = 0;
            }
            if (sharedPreferences.getBoolean(Preferences.KEY_PREHEATER_MODE, false)) {
                if (sharedPreferences.getInt(Preferences.KEY_WARM_UP_AUTO, 0) == 1) {
                    bArr[7] = 1;
                } else {
                    bArr[7] = 0;
                }
                if (sharedPreferences.getInt(Preferences.KEY_WARM_UP_MANUAL, 0) == 1) {
                    bArr[8] = 1;
                } else {
                    bArr[8] = 0;
                }
            } else {
                bArr[7] = 0;
                bArr[8] = 0;
            }
            bArr[9] = (byte) sharedPreferences.getInt(Preferences.KEY_WARM_UP_SETPOINT, 88);
            bArr[10] = (byte) sharedPreferences.getInt(Preferences.KEY_PREHEATER_TEMP_SETPOINT, 88);
            if (sharedPreferences.getInt(Preferences.KEY_PUMP_IN_STANDBY, 0) == 1) {
                bArr[11] = 1;
            } else {
                bArr[11] = 0;
            }
            if (sharedPreferences.getInt(Preferences.KEY_PUMP_ON_ENGINE, 0) == 1) {
                bArr[12] = 1;
            } else {
                bArr[12] = 0;
            }
            if (sharedPreferences.getInt(Preferences.KEY_TURN_ON_FURNACE, 0) == 1) {
                bArr[13] = 1;
            } else {
                bArr[13] = 0;
            }
            bArr[14] = (byte) sharedPreferences.getInt(Preferences.KEY_FURNACE_TEMP_SETPOINT, 40);
            if (sharedPreferences.getInt(Preferences.KEY_EXTERNAL_OPERATING, 0) == 1) {
                bArr[15] = 1;
            } else {
                bArr[15] = 0;
            }
            if (sharedPreferences.getInt(Preferences.KEY_CELSIUS, 1) == 1) {
                bArr[16] = 1;
            } else {
                bArr[16] = 0;
            }
            if (sharedPreferences.getInt(Preferences.KEY_12_HOUR_FORMAT, 0) == 1) {
                bArr[17] = 1;
            } else {
                bArr[17] = 0;
            }
            bArr[18] = 0;
            bArr[19] = 0;
            return bArr;
        } catch (Exception e) {
            e.printStackTrace();
            Log.e(TAG, "preferencesToOldProtocolSetup, exception: " + e);
            return null;
        }
    }

    public static void oldProtocolSetupToPreferences(SharedPreferences sharedPreferences, int[] iArr) {
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        Log.i(TAG, "oldProtocolSetupToPreferences: " + Arrays.toString(iArr));
        editorEdit.putInt(Preferences.KEY_WORK_TIME_DAYS, iArr[3]);
        editorEdit.putInt(Preferences.KEY_WORK_TIME_HOURS, iArr[4]);
        editorEdit.putInt(Preferences.KEY_WORK_TIME_MINUTES, iArr[5]);
        boolean z = true;
        editorEdit.putInt(Preferences.KEY_WORK_TIME_UNLIMITED, iArr[6] & 1);
        editorEdit.putInt(Preferences.KEY_WARM_UP_AUTO, iArr[7] & 1);
        editorEdit.putInt(Preferences.KEY_WARM_UP_MANUAL, iArr[8] & 1);
        editorEdit.putInt(Preferences.KEY_WARM_UP_SETPOINT, iArr[9]);
        editorEdit.putInt(Preferences.KEY_PREHEATER_TEMP_SETPOINT, iArr[10]);
        editorEdit.putInt(Preferences.KEY_PUMP_IN_STANDBY, iArr[11] & 1);
        editorEdit.putInt(Preferences.KEY_PUMP_ON_ENGINE, iArr[12] & 1);
        editorEdit.putInt(Preferences.KEY_TURN_ON_FURNACE, iArr[13] & 1);
        editorEdit.putInt(Preferences.KEY_FURNACE_TEMP_SETPOINT, iArr[14]);
        editorEdit.putInt(Preferences.KEY_EXTERNAL_OPERATING, iArr[15] & 1);
        editorEdit.putInt(Preferences.KEY_12_HOUR_FORMAT, iArr[17] & 1);
        editorEdit.putInt(Preferences.KEY_ENGINE_INPUT, -1);
        if (iArr[7] == 0 && iArr[8] == 0) {
            z = false;
        }
        editorEdit.putBoolean(Preferences.KEY_PREHEATER_MODE, z);
        editorEdit.apply();
        setControlData(sharedPreferences);
    }

    public static void oldProtocolVersionToPreferences(SharedPreferences sharedPreferences, int[] iArr) {
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        editorEdit.putString(Preferences.KEY_INFO_HEATER_SV, iArr[1] + "." + iArr[2] + "." + iArr[3] + "." + iArr[4]);
        editorEdit.putString(Preferences.KEY_INFO_PANEL_SV, iArr[5] + "." + iArr[6] + "." + iArr[7] + "." + iArr[8]);
        editorEdit.putInt(Preferences.KEY_INFO_TOTAL_HOURS, (iArr[9] << 8) + iArr[10]);
        editorEdit.apply();
    }

    /* JADX WARN: Code duplicated, block: B:123:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:76:0x0133  */
    /* JADX WARN: Code duplicated, block: B:77:0x0135  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v16, types: [int] */
    /* JADX WARN: Type inference failed for: r4v20 */
    /* JADX WARN: Type inference failed for: r4v21 */
    /* JADX WARN: Type inference failed for: r4v35 */
    /* JADX WARN: Type inference failed for: r5v0, types: [android.content.Intent] */
    public Intent setupToIntent() {
        int hoursFromPicker;
        int progress;
        int i;
        int i2;
        int i3;
        int progress2;
        int i4;
        ?? r4;
        String string;
        int i5;
        try {
            ?? intent = new Intent();
            Switch r6 = (Switch) findViewById(R.id.switch_setupSystemCelsius);
            int i6 = 1;
            boolean zIsChecked = r6 != null ? r6.isChecked() : true;
            SharedPreferences sharedPreferences = getSharedPreferences("user", 0);
            boolean z = sharedPreferences.getBoolean(Preferences.KEY_MODEM_DRAGONFLY, false);
            boolean z2 = sharedPreferences.getBoolean(Preferences.KEY_MODEM_ECO_DEVICE, false);
            int i7 = 10;
            if (z2) {
                Switch r7 = (Switch) findViewById(R.id.switch_setupWorkUnlimited);
                if (r7 != null) {
                    if (r7.isChecked()) {
                        if (z) {
                            Control.isDragonflyUnlimitedWorkTime = true;
                        }
                        if (!z2) {
                            this.relativeWorkTimeLayout.setVisibility(8);
                        }
                        i5 = 65535;
                    } else {
                        TimePicker timePicker = (TimePicker) findViewById(R.id.picker_setupWorkTime);
                        if (timePicker != null) {
                            timePicker.setIs24HourView(true);
                            int hour = (timePicker.getHour() * 60) + timePicker.getMinute();
                            timePicker.setOnTimeChangedListener(new TimePicker.OnTimeChangedListener() { // from class: com.ddinform.advers.activities.settings.SetupBinarActivity$$ExternalSyntheticLambda11
                                @Override // android.widget.TimePicker.OnTimeChangedListener
                                public final void onTimeChanged(TimePicker timePicker2, int i8, int i9) {
                                    Control.isSettingsChanged = true;
                                }
                            });
                            i5 = hour;
                        } else {
                            i5 = -1;
                        }
                        if (!z2) {
                            this.relativeWorkTimeLayout.setVisibility(0);
                        }
                        if (z) {
                            Control.isDragonflyUnlimitedWorkTime = false;
                        }
                    }
                    if (i5 >= 10) {
                        i7 = i5;
                    }
                    intent.putExtra(Intents.INTENT_WORK_TIME, i7);
                }
            } else {
                RadioButton radioButton = (RadioButton) findViewById(R.id.switch_setupWorkUnlimited);
                RadioButton radioButton2 = (RadioButton) findViewById(R.id.switch_setupWorkTimeLimit);
                if (r6 != null) {
                    if (radioButton.isChecked()) {
                        if (z) {
                            Control.isDragonflyUnlimitedWorkTime = true;
                        }
                        radioButton2.setChecked(false);
                        if (!z2) {
                            this.relativeWorkTimeLayout.setVisibility(8);
                        }
                        hoursFromPicker = 65535;
                    } else {
                        hoursFromPicker = !z2 ? getHoursFromPicker(this.pickerWorkTimeHours.getValue()) + getMinutesFromPicker(this.pickerWorkTimeMinutes.getValue()) : -1;
                        if (!z2) {
                            this.relativeWorkTimeLayout.setVisibility(0);
                        }
                        if (z) {
                            Control.isDragonflyUnlimitedWorkTime = false;
                        }
                        radioButton2.setChecked(true);
                    }
                    intent.putExtra(Intents.INTENT_WORK_TIME, hoursFromPicker < 10 ? 10 : hoursFromPicker);
                }
            }
            int i8 = 3;
            if (z2) {
                Switch r12 = (Switch) findViewById(R.id.switch_setupWarmUpAuto);
                if (r12 == null) {
                    i8 = -1;
                } else if (r12.isChecked()) {
                    i8 = 2;
                } else {
                    Switch r11 = (Switch) findViewById(R.id.switch_setupWarmUpManual);
                    if (r11 == null) {
                        i8 = -1;
                    } else if (!r11.isChecked()) {
                        i8 = 0;
                    }
                }
            } else {
                RadioButton radioButton3 = this.setupWarmUpAutoRadioButton;
                if (radioButton3 == null) {
                    i8 = -1;
                } else if (radioButton3.isChecked()) {
                    i8 = 2;
                } else {
                    RadioButton radioButton4 = this.setupWarmUpManualRadioButton;
                    if (radioButton4 == null) {
                        i8 = -1;
                    } else if (!radioButton4.isChecked()) {
                        i8 = 0;
                    }
                }
            }
            intent.putExtra(Intents.INTENT_WARM_UP_MODE, i8);
            SeekBar seekBar = (SeekBar) findViewById(R.id.seek_setupWarmUpTempSetpoint);
            int progress3 = 88;
            if (seekBar == null) {
                progress = -1;
            } else if (z2) {
                progress = zIsChecked ? seekBar.getProgress() + 70 : seekBar.getProgress() + 170;
            } else {
                try {
                    progress = Integer.parseInt(this.warmUpTempSetpointText.getText().toString());
                } catch (NumberFormatException unused) {
                    progress = 88;
                }
            }
            intent.putExtra(Intents.INTENT_WARM_UP_SETPOINT, progress);
            SeekBar seekBar2 = (SeekBar) findViewById(R.id.seek_setupPreheaterTempSetpoint);
            if (seekBar2 == null) {
                progress3 = -1;
            } else if (z2) {
                progress3 = zIsChecked ? seekBar2.getProgress() + 20 : seekBar2.getProgress() + 70;
            } else {
                try {
                    progress3 = Integer.parseInt(this.preheaterTempSetpointText.getText().toString());
                } catch (NumberFormatException unused2) {
                }
            }
            intent.putExtra(Intents.INTENT_PREHEATER_SETPOINT, progress3);
            Switch r8 = (Switch) findViewById(R.id.switch_setupPumpInStandby);
            if (r8 != null) {
                i = !r8.isChecked() ? 1 : 0;
            } else {
                i = -1;
            }
            intent.putExtra(Intents.INTENT_PUMP_IN_STANDBY, i);
            Switch r9 = (Switch) findViewById(R.id.switch_setupPumpOnEngine);
            if (r9 != null) {
                i2 = r9.isChecked() ? 1 : 0;
            } else {
                i2 = -1;
            }
            intent.putExtra(Intents.INTENT_PUMP_ON_ENGINE, i2);
            Switch r10 = (Switch) findViewById(R.id.switch_setupTurnOnFurnace);
            if (z2) {
                if (r10 == null) {
                    i3 = -1;
                } else if (r10.isChecked()) {
                    i3 = 0;
                } else {
                    i3 = 1;
                }
            } else if (this.switchSetupTurnOnFurnace.isChecked()) {
                i3 = 0;
            } else {
                i3 = 1;
            }
            Log.i(TAG, "FURNACE ON sss:" + i3);
            intent.putExtra(Intents.INTENT_FURNACE_ON, i3);
            SeekBar seekBar3 = (SeekBar) findViewById(R.id.seek_setupFurnaceTempSetpoint);
            if (seekBar3 == null) {
                progress2 = -1;
            } else if (z2) {
                progress2 = zIsChecked ? seekBar3.getProgress() + 30 : seekBar3.getProgress() + 90;
            } else {
                try {
                    progress2 = Integer.parseInt(this.furnaceSetpointText.getText().toString());
                } catch (NumberFormatException unused3) {
                    progress2 = 40;
                }
            }
            intent.putExtra(Intents.INTENT_FURNACE_SETPOINT, progress2);
            Switch r5 = (Switch) findViewById(R.id.switch_setupExternalOperating);
            if (r5 != null) {
                i4 = !r5.isChecked() ? 1 : 0;
            } else {
                i4 = -1;
            }
            intent.putExtra(Intents.INTENT_SIGNALING_ON, i4);
            if (z2) {
                Switch r3 = (Switch) findViewById(R.id.switch_setupEngineInput);
                r4 = (r3 == null || !r3.isChecked()) ? 0 : 1;
            } else {
                boolean zIsChecked2 = this.setupEngineInputByLeadRadioButton.isChecked();
                Log.i(TAG, "INTENT_ENGINE_ON: " + (zIsChecked2 ? 1 : 0));
                r4 = zIsChecked2;
            }
            intent.putExtra(Intents.INTENT_ENGINE_ON, r4);
            if (zIsChecked) {
                intent.putExtra(Intents.INTENT_CELSIUS, 1);
            } else {
                intent.putExtra(Intents.INTENT_CELSIUS, 0);
            }
            Switch r13 = (Switch) findViewById(R.id.switch_setupSystem12Hour);
            if (r13 == null) {
                i6 = -1;
            } else if (!r13.isChecked()) {
                i6 = 0;
            }
            intent.putExtra(Intents.INTENT_12_HOUR_FORMAT, i6);
            EditText editText = (EditText) findViewById(R.id.edit_setupDeviceName);
            String string2 = "";
            if (editText != null) {
                string = editText.getText().toString();
                editText.addTextChangedListener(new TextWatcher() { // from class: com.ddinform.advers.activities.settings.SetupBinarActivity.9
                    @Override // android.text.TextWatcher
                    public void afterTextChanged(Editable editable) {
                    }

                    @Override // android.text.TextWatcher
                    public void beforeTextChanged(CharSequence charSequence, int i9, int i10, int i11) {
                    }

                    @Override // android.text.TextWatcher
                    public void onTextChanged(CharSequence charSequence, int i9, int i10, int i11) {
                        boolean z3 = Math.abs(i11 - i10) == 1;
                        Log.i(SetupBinarActivity.TAG, "IS ECO NAME CHANGED 1");
                        if (z3) {
                            Log.i(SetupBinarActivity.TAG, "IS ECO NAME CHANGED 2");
                            Control.isSettingsChanged = true;
                        }
                    }
                });
            } else {
                string = "";
            }
            intent.putExtra("NAME_DEVICE", string);
            TextView textView = (TextView) findViewById(R.id.text_setupInfoHeaterId);
            if (textView != null) {
                string2 = textView.getText().toString();
                Log.i(TAG, "intentToPreferences idHeater:" + string2);
            }
            intent.putExtra(Intents.INTENT_ID_DEVICE, string2);
            return intent;
        } catch (Exception e) {
            e.printStackTrace();
            Log.e(TAG, "setupToIntent, exception: " + e);
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x023a  */
    /* JADX WARN: Code duplicated, block: B:103:0x0250 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:104:0x0252  */
    /* JADX WARN: Code duplicated, block: B:105:0x0254  */
    /* JADX WARN: Code duplicated, block: B:107:0x026a A[Catch: Exception -> 0x0767, TRY_LEAVE, TryCatch #2 {Exception -> 0x0767, blocks: (B:3:0x0014, B:7:0x002a, B:9:0x0044, B:13:0x0054, B:19:0x0066, B:22:0x0071, B:27:0x0088, B:46:0x0119, B:48:0x012e, B:50:0x0138, B:56:0x0149, B:93:0x0218, B:96:0x0224, B:101:0x023b, B:106:0x0255, B:117:0x0390, B:126:0x03a6, B:129:0x03b2, B:131:0x03bd, B:130:0x03b8, B:137:0x03ef, B:144:0x0402, B:146:0x0413, B:149:0x041f, B:151:0x042a, B:150:0x0425, B:157:0x045c, B:159:0x0467, B:164:0x0476, B:166:0x0483, B:168:0x048e, B:173:0x049d, B:175:0x04aa, B:177:0x04b5, B:183:0x04c6, B:194:0x0534, B:204:0x054b, B:207:0x0557, B:209:0x0562, B:208:0x055d, B:215:0x0594, B:217:0x059f, B:222:0x05ae, B:224:0x05bb, B:226:0x05c5, B:228:0x05d6, B:234:0x05e6, B:239:0x061c, B:241:0x062e, B:243:0x0643, B:244:0x0658, B:250:0x066e, B:251:0x0679, B:253:0x068b, B:254:0x068e, B:257:0x069f, B:258:0x06a5, B:260:0x06a9, B:262:0x06b1, B:264:0x06bb, B:266:0x06c3, B:267:0x06c9, B:268:0x06cf, B:269:0x06d5, B:271:0x06dc, B:273:0x06e6, B:274:0x06eb, B:276:0x06ff, B:278:0x0710, B:281:0x071c, B:283:0x072e, B:285:0x073d, B:286:0x0741, B:287:0x0746, B:289:0x0755, B:290:0x075a, B:279:0x0714, B:235:0x05f2, B:237:0x0604, B:238:0x0610, B:225:0x05be, B:216:0x0598, B:210:0x056b, B:211:0x056e, B:213:0x058b, B:198:0x053d, B:184:0x04d2, B:188:0x04da, B:190:0x04f7, B:191:0x0517, B:176:0x04ae, B:167:0x0487, B:158:0x0460, B:152:0x0433, B:153:0x0436, B:155:0x0453, B:141:0x03f8, B:132:0x03c6, B:133:0x03c9, B:135:0x03e6, B:120:0x0397, B:107:0x026a, B:110:0x0281, B:112:0x02dc, B:114:0x0336, B:94:0x021b, B:57:0x0155, B:70:0x0198, B:71:0x019a, B:88:0x01fc, B:91:0x020b, B:74:0x01a1, B:75:0x01a9, B:76:0x01b1, B:77:0x01b9, B:78:0x01c1, B:79:0x01c9, B:80:0x01d0, B:81:0x01d7, B:82:0x01de, B:83:0x01e4, B:84:0x01ea, B:86:0x01f3, B:65:0x0179, B:66:0x0180, B:67:0x0186, B:68:0x018c, B:69:0x0192, B:26:0x0082, B:30:0x00a9, B:36:0x00c5, B:39:0x00d0, B:45:0x00ed, B:43:0x00e5, B:11:0x004b), top: B:299:0x0014, inners: #0, #1, #3 }] */
    /* JADX WARN: Code duplicated, block: B:110:0x0281 A[Catch: Exception -> 0x0767, TRY_ENTER, TryCatch #2 {Exception -> 0x0767, blocks: (B:3:0x0014, B:7:0x002a, B:9:0x0044, B:13:0x0054, B:19:0x0066, B:22:0x0071, B:27:0x0088, B:46:0x0119, B:48:0x012e, B:50:0x0138, B:56:0x0149, B:93:0x0218, B:96:0x0224, B:101:0x023b, B:106:0x0255, B:117:0x0390, B:126:0x03a6, B:129:0x03b2, B:131:0x03bd, B:130:0x03b8, B:137:0x03ef, B:144:0x0402, B:146:0x0413, B:149:0x041f, B:151:0x042a, B:150:0x0425, B:157:0x045c, B:159:0x0467, B:164:0x0476, B:166:0x0483, B:168:0x048e, B:173:0x049d, B:175:0x04aa, B:177:0x04b5, B:183:0x04c6, B:194:0x0534, B:204:0x054b, B:207:0x0557, B:209:0x0562, B:208:0x055d, B:215:0x0594, B:217:0x059f, B:222:0x05ae, B:224:0x05bb, B:226:0x05c5, B:228:0x05d6, B:234:0x05e6, B:239:0x061c, B:241:0x062e, B:243:0x0643, B:244:0x0658, B:250:0x066e, B:251:0x0679, B:253:0x068b, B:254:0x068e, B:257:0x069f, B:258:0x06a5, B:260:0x06a9, B:262:0x06b1, B:264:0x06bb, B:266:0x06c3, B:267:0x06c9, B:268:0x06cf, B:269:0x06d5, B:271:0x06dc, B:273:0x06e6, B:274:0x06eb, B:276:0x06ff, B:278:0x0710, B:281:0x071c, B:283:0x072e, B:285:0x073d, B:286:0x0741, B:287:0x0746, B:289:0x0755, B:290:0x075a, B:279:0x0714, B:235:0x05f2, B:237:0x0604, B:238:0x0610, B:225:0x05be, B:216:0x0598, B:210:0x056b, B:211:0x056e, B:213:0x058b, B:198:0x053d, B:184:0x04d2, B:188:0x04da, B:190:0x04f7, B:191:0x0517, B:176:0x04ae, B:167:0x0487, B:158:0x0460, B:152:0x0433, B:153:0x0436, B:155:0x0453, B:141:0x03f8, B:132:0x03c6, B:133:0x03c9, B:135:0x03e6, B:120:0x0397, B:107:0x026a, B:110:0x0281, B:112:0x02dc, B:114:0x0336, B:94:0x021b, B:57:0x0155, B:70:0x0198, B:71:0x019a, B:88:0x01fc, B:91:0x020b, B:74:0x01a1, B:75:0x01a9, B:76:0x01b1, B:77:0x01b9, B:78:0x01c1, B:79:0x01c9, B:80:0x01d0, B:81:0x01d7, B:82:0x01de, B:83:0x01e4, B:84:0x01ea, B:86:0x01f3, B:65:0x0179, B:66:0x0180, B:67:0x0186, B:68:0x018c, B:69:0x0192, B:26:0x0082, B:30:0x00a9, B:36:0x00c5, B:39:0x00d0, B:45:0x00ed, B:43:0x00e5, B:11:0x004b), top: B:299:0x0014, inners: #0, #1, #3 }] */
    /* JADX WARN: Code duplicated, block: B:111:0x02da A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:112:0x02dc A[Catch: Exception -> 0x0767, TryCatch #2 {Exception -> 0x0767, blocks: (B:3:0x0014, B:7:0x002a, B:9:0x0044, B:13:0x0054, B:19:0x0066, B:22:0x0071, B:27:0x0088, B:46:0x0119, B:48:0x012e, B:50:0x0138, B:56:0x0149, B:93:0x0218, B:96:0x0224, B:101:0x023b, B:106:0x0255, B:117:0x0390, B:126:0x03a6, B:129:0x03b2, B:131:0x03bd, B:130:0x03b8, B:137:0x03ef, B:144:0x0402, B:146:0x0413, B:149:0x041f, B:151:0x042a, B:150:0x0425, B:157:0x045c, B:159:0x0467, B:164:0x0476, B:166:0x0483, B:168:0x048e, B:173:0x049d, B:175:0x04aa, B:177:0x04b5, B:183:0x04c6, B:194:0x0534, B:204:0x054b, B:207:0x0557, B:209:0x0562, B:208:0x055d, B:215:0x0594, B:217:0x059f, B:222:0x05ae, B:224:0x05bb, B:226:0x05c5, B:228:0x05d6, B:234:0x05e6, B:239:0x061c, B:241:0x062e, B:243:0x0643, B:244:0x0658, B:250:0x066e, B:251:0x0679, B:253:0x068b, B:254:0x068e, B:257:0x069f, B:258:0x06a5, B:260:0x06a9, B:262:0x06b1, B:264:0x06bb, B:266:0x06c3, B:267:0x06c9, B:268:0x06cf, B:269:0x06d5, B:271:0x06dc, B:273:0x06e6, B:274:0x06eb, B:276:0x06ff, B:278:0x0710, B:281:0x071c, B:283:0x072e, B:285:0x073d, B:286:0x0741, B:287:0x0746, B:289:0x0755, B:290:0x075a, B:279:0x0714, B:235:0x05f2, B:237:0x0604, B:238:0x0610, B:225:0x05be, B:216:0x0598, B:210:0x056b, B:211:0x056e, B:213:0x058b, B:198:0x053d, B:184:0x04d2, B:188:0x04da, B:190:0x04f7, B:191:0x0517, B:176:0x04ae, B:167:0x0487, B:158:0x0460, B:152:0x0433, B:153:0x0436, B:155:0x0453, B:141:0x03f8, B:132:0x03c6, B:133:0x03c9, B:135:0x03e6, B:120:0x0397, B:107:0x026a, B:110:0x0281, B:112:0x02dc, B:114:0x0336, B:94:0x021b, B:57:0x0155, B:70:0x0198, B:71:0x019a, B:88:0x01fc, B:91:0x020b, B:74:0x01a1, B:75:0x01a9, B:76:0x01b1, B:77:0x01b9, B:78:0x01c1, B:79:0x01c9, B:80:0x01d0, B:81:0x01d7, B:82:0x01de, B:83:0x01e4, B:84:0x01ea, B:86:0x01f3, B:65:0x0179, B:66:0x0180, B:67:0x0186, B:68:0x018c, B:69:0x0192, B:26:0x0082, B:30:0x00a9, B:36:0x00c5, B:39:0x00d0, B:45:0x00ed, B:43:0x00e5, B:11:0x004b), top: B:299:0x0014, inners: #0, #1, #3 }] */
    /* JADX WARN: Code duplicated, block: B:113:0x0334 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:114:0x0336 A[Catch: Exception -> 0x0767, TryCatch #2 {Exception -> 0x0767, blocks: (B:3:0x0014, B:7:0x002a, B:9:0x0044, B:13:0x0054, B:19:0x0066, B:22:0x0071, B:27:0x0088, B:46:0x0119, B:48:0x012e, B:50:0x0138, B:56:0x0149, B:93:0x0218, B:96:0x0224, B:101:0x023b, B:106:0x0255, B:117:0x0390, B:126:0x03a6, B:129:0x03b2, B:131:0x03bd, B:130:0x03b8, B:137:0x03ef, B:144:0x0402, B:146:0x0413, B:149:0x041f, B:151:0x042a, B:150:0x0425, B:157:0x045c, B:159:0x0467, B:164:0x0476, B:166:0x0483, B:168:0x048e, B:173:0x049d, B:175:0x04aa, B:177:0x04b5, B:183:0x04c6, B:194:0x0534, B:204:0x054b, B:207:0x0557, B:209:0x0562, B:208:0x055d, B:215:0x0594, B:217:0x059f, B:222:0x05ae, B:224:0x05bb, B:226:0x05c5, B:228:0x05d6, B:234:0x05e6, B:239:0x061c, B:241:0x062e, B:243:0x0643, B:244:0x0658, B:250:0x066e, B:251:0x0679, B:253:0x068b, B:254:0x068e, B:257:0x069f, B:258:0x06a5, B:260:0x06a9, B:262:0x06b1, B:264:0x06bb, B:266:0x06c3, B:267:0x06c9, B:268:0x06cf, B:269:0x06d5, B:271:0x06dc, B:273:0x06e6, B:274:0x06eb, B:276:0x06ff, B:278:0x0710, B:281:0x071c, B:283:0x072e, B:285:0x073d, B:286:0x0741, B:287:0x0746, B:289:0x0755, B:290:0x075a, B:279:0x0714, B:235:0x05f2, B:237:0x0604, B:238:0x0610, B:225:0x05be, B:216:0x0598, B:210:0x056b, B:211:0x056e, B:213:0x058b, B:198:0x053d, B:184:0x04d2, B:188:0x04da, B:190:0x04f7, B:191:0x0517, B:176:0x04ae, B:167:0x0487, B:158:0x0460, B:152:0x0433, B:153:0x0436, B:155:0x0453, B:141:0x03f8, B:132:0x03c6, B:133:0x03c9, B:135:0x03e6, B:120:0x0397, B:107:0x026a, B:110:0x0281, B:112:0x02dc, B:114:0x0336, B:94:0x021b, B:57:0x0155, B:70:0x0198, B:71:0x019a, B:88:0x01fc, B:91:0x020b, B:74:0x01a1, B:75:0x01a9, B:76:0x01b1, B:77:0x01b9, B:78:0x01c1, B:79:0x01c9, B:80:0x01d0, B:81:0x01d7, B:82:0x01de, B:83:0x01e4, B:84:0x01ea, B:86:0x01f3, B:65:0x0179, B:66:0x0180, B:67:0x0186, B:68:0x018c, B:69:0x0192, B:26:0x0082, B:30:0x00a9, B:36:0x00c5, B:39:0x00d0, B:45:0x00ed, B:43:0x00e5, B:11:0x004b), top: B:299:0x0014, inners: #0, #1, #3 }] */
    /* JADX WARN: Code duplicated, block: B:117:0x0390 A[Catch: Exception -> 0x0767, TryCatch #2 {Exception -> 0x0767, blocks: (B:3:0x0014, B:7:0x002a, B:9:0x0044, B:13:0x0054, B:19:0x0066, B:22:0x0071, B:27:0x0088, B:46:0x0119, B:48:0x012e, B:50:0x0138, B:56:0x0149, B:93:0x0218, B:96:0x0224, B:101:0x023b, B:106:0x0255, B:117:0x0390, B:126:0x03a6, B:129:0x03b2, B:131:0x03bd, B:130:0x03b8, B:137:0x03ef, B:144:0x0402, B:146:0x0413, B:149:0x041f, B:151:0x042a, B:150:0x0425, B:157:0x045c, B:159:0x0467, B:164:0x0476, B:166:0x0483, B:168:0x048e, B:173:0x049d, B:175:0x04aa, B:177:0x04b5, B:183:0x04c6, B:194:0x0534, B:204:0x054b, B:207:0x0557, B:209:0x0562, B:208:0x055d, B:215:0x0594, B:217:0x059f, B:222:0x05ae, B:224:0x05bb, B:226:0x05c5, B:228:0x05d6, B:234:0x05e6, B:239:0x061c, B:241:0x062e, B:243:0x0643, B:244:0x0658, B:250:0x066e, B:251:0x0679, B:253:0x068b, B:254:0x068e, B:257:0x069f, B:258:0x06a5, B:260:0x06a9, B:262:0x06b1, B:264:0x06bb, B:266:0x06c3, B:267:0x06c9, B:268:0x06cf, B:269:0x06d5, B:271:0x06dc, B:273:0x06e6, B:274:0x06eb, B:276:0x06ff, B:278:0x0710, B:281:0x071c, B:283:0x072e, B:285:0x073d, B:286:0x0741, B:287:0x0746, B:289:0x0755, B:290:0x075a, B:279:0x0714, B:235:0x05f2, B:237:0x0604, B:238:0x0610, B:225:0x05be, B:216:0x0598, B:210:0x056b, B:211:0x056e, B:213:0x058b, B:198:0x053d, B:184:0x04d2, B:188:0x04da, B:190:0x04f7, B:191:0x0517, B:176:0x04ae, B:167:0x0487, B:158:0x0460, B:152:0x0433, B:153:0x0436, B:155:0x0453, B:141:0x03f8, B:132:0x03c6, B:133:0x03c9, B:135:0x03e6, B:120:0x0397, B:107:0x026a, B:110:0x0281, B:112:0x02dc, B:114:0x0336, B:94:0x021b, B:57:0x0155, B:70:0x0198, B:71:0x019a, B:88:0x01fc, B:91:0x020b, B:74:0x01a1, B:75:0x01a9, B:76:0x01b1, B:77:0x01b9, B:78:0x01c1, B:79:0x01c9, B:80:0x01d0, B:81:0x01d7, B:82:0x01de, B:83:0x01e4, B:84:0x01ea, B:86:0x01f3, B:65:0x0179, B:66:0x0180, B:67:0x0186, B:68:0x018c, B:69:0x0192, B:26:0x0082, B:30:0x00a9, B:36:0x00c5, B:39:0x00d0, B:45:0x00ed, B:43:0x00e5, B:11:0x004b), top: B:299:0x0014, inners: #0, #1, #3 }] */
    /* JADX WARN: Code duplicated, block: B:119:0x0396  */
    /* JADX WARN: Code duplicated, block: B:120:0x0397 A[Catch: Exception -> 0x0767, TRY_LEAVE, TryCatch #2 {Exception -> 0x0767, blocks: (B:3:0x0014, B:7:0x002a, B:9:0x0044, B:13:0x0054, B:19:0x0066, B:22:0x0071, B:27:0x0088, B:46:0x0119, B:48:0x012e, B:50:0x0138, B:56:0x0149, B:93:0x0218, B:96:0x0224, B:101:0x023b, B:106:0x0255, B:117:0x0390, B:126:0x03a6, B:129:0x03b2, B:131:0x03bd, B:130:0x03b8, B:137:0x03ef, B:144:0x0402, B:146:0x0413, B:149:0x041f, B:151:0x042a, B:150:0x0425, B:157:0x045c, B:159:0x0467, B:164:0x0476, B:166:0x0483, B:168:0x048e, B:173:0x049d, B:175:0x04aa, B:177:0x04b5, B:183:0x04c6, B:194:0x0534, B:204:0x054b, B:207:0x0557, B:209:0x0562, B:208:0x055d, B:215:0x0594, B:217:0x059f, B:222:0x05ae, B:224:0x05bb, B:226:0x05c5, B:228:0x05d6, B:234:0x05e6, B:239:0x061c, B:241:0x062e, B:243:0x0643, B:244:0x0658, B:250:0x066e, B:251:0x0679, B:253:0x068b, B:254:0x068e, B:257:0x069f, B:258:0x06a5, B:260:0x06a9, B:262:0x06b1, B:264:0x06bb, B:266:0x06c3, B:267:0x06c9, B:268:0x06cf, B:269:0x06d5, B:271:0x06dc, B:273:0x06e6, B:274:0x06eb, B:276:0x06ff, B:278:0x0710, B:281:0x071c, B:283:0x072e, B:285:0x073d, B:286:0x0741, B:287:0x0746, B:289:0x0755, B:290:0x075a, B:279:0x0714, B:235:0x05f2, B:237:0x0604, B:238:0x0610, B:225:0x05be, B:216:0x0598, B:210:0x056b, B:211:0x056e, B:213:0x058b, B:198:0x053d, B:184:0x04d2, B:188:0x04da, B:190:0x04f7, B:191:0x0517, B:176:0x04ae, B:167:0x0487, B:158:0x0460, B:152:0x0433, B:153:0x0436, B:155:0x0453, B:141:0x03f8, B:132:0x03c6, B:133:0x03c9, B:135:0x03e6, B:120:0x0397, B:107:0x026a, B:110:0x0281, B:112:0x02dc, B:114:0x0336, B:94:0x021b, B:57:0x0155, B:70:0x0198, B:71:0x019a, B:88:0x01fc, B:91:0x020b, B:74:0x01a1, B:75:0x01a9, B:76:0x01b1, B:77:0x01b9, B:78:0x01c1, B:79:0x01c9, B:80:0x01d0, B:81:0x01d7, B:82:0x01de, B:83:0x01e4, B:84:0x01ea, B:86:0x01f3, B:65:0x0179, B:66:0x0180, B:67:0x0186, B:68:0x018c, B:69:0x0192, B:26:0x0082, B:30:0x00a9, B:36:0x00c5, B:39:0x00d0, B:45:0x00ed, B:43:0x00e5, B:11:0x004b), top: B:299:0x0014, inners: #0, #1, #3 }] */
    /* JADX WARN: Code duplicated, block: B:123:0x03a1  */
    /* JADX WARN: Code duplicated, block: B:126:0x03a6 A[Catch: Exception -> 0x0767, TRY_ENTER, TryCatch #2 {Exception -> 0x0767, blocks: (B:3:0x0014, B:7:0x002a, B:9:0x0044, B:13:0x0054, B:19:0x0066, B:22:0x0071, B:27:0x0088, B:46:0x0119, B:48:0x012e, B:50:0x0138, B:56:0x0149, B:93:0x0218, B:96:0x0224, B:101:0x023b, B:106:0x0255, B:117:0x0390, B:126:0x03a6, B:129:0x03b2, B:131:0x03bd, B:130:0x03b8, B:137:0x03ef, B:144:0x0402, B:146:0x0413, B:149:0x041f, B:151:0x042a, B:150:0x0425, B:157:0x045c, B:159:0x0467, B:164:0x0476, B:166:0x0483, B:168:0x048e, B:173:0x049d, B:175:0x04aa, B:177:0x04b5, B:183:0x04c6, B:194:0x0534, B:204:0x054b, B:207:0x0557, B:209:0x0562, B:208:0x055d, B:215:0x0594, B:217:0x059f, B:222:0x05ae, B:224:0x05bb, B:226:0x05c5, B:228:0x05d6, B:234:0x05e6, B:239:0x061c, B:241:0x062e, B:243:0x0643, B:244:0x0658, B:250:0x066e, B:251:0x0679, B:253:0x068b, B:254:0x068e, B:257:0x069f, B:258:0x06a5, B:260:0x06a9, B:262:0x06b1, B:264:0x06bb, B:266:0x06c3, B:267:0x06c9, B:268:0x06cf, B:269:0x06d5, B:271:0x06dc, B:273:0x06e6, B:274:0x06eb, B:276:0x06ff, B:278:0x0710, B:281:0x071c, B:283:0x072e, B:285:0x073d, B:286:0x0741, B:287:0x0746, B:289:0x0755, B:290:0x075a, B:279:0x0714, B:235:0x05f2, B:237:0x0604, B:238:0x0610, B:225:0x05be, B:216:0x0598, B:210:0x056b, B:211:0x056e, B:213:0x058b, B:198:0x053d, B:184:0x04d2, B:188:0x04da, B:190:0x04f7, B:191:0x0517, B:176:0x04ae, B:167:0x0487, B:158:0x0460, B:152:0x0433, B:153:0x0436, B:155:0x0453, B:141:0x03f8, B:132:0x03c6, B:133:0x03c9, B:135:0x03e6, B:120:0x0397, B:107:0x026a, B:110:0x0281, B:112:0x02dc, B:114:0x0336, B:94:0x021b, B:57:0x0155, B:70:0x0198, B:71:0x019a, B:88:0x01fc, B:91:0x020b, B:74:0x01a1, B:75:0x01a9, B:76:0x01b1, B:77:0x01b9, B:78:0x01c1, B:79:0x01c9, B:80:0x01d0, B:81:0x01d7, B:82:0x01de, B:83:0x01e4, B:84:0x01ea, B:86:0x01f3, B:65:0x0179, B:66:0x0180, B:67:0x0186, B:68:0x018c, B:69:0x0192, B:26:0x0082, B:30:0x00a9, B:36:0x00c5, B:39:0x00d0, B:45:0x00ed, B:43:0x00e5, B:11:0x004b), top: B:299:0x0014, inners: #0, #1, #3 }] */
    /* JADX WARN: Code duplicated, block: B:128:0x03b0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:129:0x03b2 A[Catch: Exception -> 0x0767, TryCatch #2 {Exception -> 0x0767, blocks: (B:3:0x0014, B:7:0x002a, B:9:0x0044, B:13:0x0054, B:19:0x0066, B:22:0x0071, B:27:0x0088, B:46:0x0119, B:48:0x012e, B:50:0x0138, B:56:0x0149, B:93:0x0218, B:96:0x0224, B:101:0x023b, B:106:0x0255, B:117:0x0390, B:126:0x03a6, B:129:0x03b2, B:131:0x03bd, B:130:0x03b8, B:137:0x03ef, B:144:0x0402, B:146:0x0413, B:149:0x041f, B:151:0x042a, B:150:0x0425, B:157:0x045c, B:159:0x0467, B:164:0x0476, B:166:0x0483, B:168:0x048e, B:173:0x049d, B:175:0x04aa, B:177:0x04b5, B:183:0x04c6, B:194:0x0534, B:204:0x054b, B:207:0x0557, B:209:0x0562, B:208:0x055d, B:215:0x0594, B:217:0x059f, B:222:0x05ae, B:224:0x05bb, B:226:0x05c5, B:228:0x05d6, B:234:0x05e6, B:239:0x061c, B:241:0x062e, B:243:0x0643, B:244:0x0658, B:250:0x066e, B:251:0x0679, B:253:0x068b, B:254:0x068e, B:257:0x069f, B:258:0x06a5, B:260:0x06a9, B:262:0x06b1, B:264:0x06bb, B:266:0x06c3, B:267:0x06c9, B:268:0x06cf, B:269:0x06d5, B:271:0x06dc, B:273:0x06e6, B:274:0x06eb, B:276:0x06ff, B:278:0x0710, B:281:0x071c, B:283:0x072e, B:285:0x073d, B:286:0x0741, B:287:0x0746, B:289:0x0755, B:290:0x075a, B:279:0x0714, B:235:0x05f2, B:237:0x0604, B:238:0x0610, B:225:0x05be, B:216:0x0598, B:210:0x056b, B:211:0x056e, B:213:0x058b, B:198:0x053d, B:184:0x04d2, B:188:0x04da, B:190:0x04f7, B:191:0x0517, B:176:0x04ae, B:167:0x0487, B:158:0x0460, B:152:0x0433, B:153:0x0436, B:155:0x0453, B:141:0x03f8, B:132:0x03c6, B:133:0x03c9, B:135:0x03e6, B:120:0x0397, B:107:0x026a, B:110:0x0281, B:112:0x02dc, B:114:0x0336, B:94:0x021b, B:57:0x0155, B:70:0x0198, B:71:0x019a, B:88:0x01fc, B:91:0x020b, B:74:0x01a1, B:75:0x01a9, B:76:0x01b1, B:77:0x01b9, B:78:0x01c1, B:79:0x01c9, B:80:0x01d0, B:81:0x01d7, B:82:0x01de, B:83:0x01e4, B:84:0x01ea, B:86:0x01f3, B:65:0x0179, B:66:0x0180, B:67:0x0186, B:68:0x018c, B:69:0x0192, B:26:0x0082, B:30:0x00a9, B:36:0x00c5, B:39:0x00d0, B:45:0x00ed, B:43:0x00e5, B:11:0x004b), top: B:299:0x0014, inners: #0, #1, #3 }] */
    /* JADX WARN: Code duplicated, block: B:130:0x03b8 A[Catch: Exception -> 0x0767, TryCatch #2 {Exception -> 0x0767, blocks: (B:3:0x0014, B:7:0x002a, B:9:0x0044, B:13:0x0054, B:19:0x0066, B:22:0x0071, B:27:0x0088, B:46:0x0119, B:48:0x012e, B:50:0x0138, B:56:0x0149, B:93:0x0218, B:96:0x0224, B:101:0x023b, B:106:0x0255, B:117:0x0390, B:126:0x03a6, B:129:0x03b2, B:131:0x03bd, B:130:0x03b8, B:137:0x03ef, B:144:0x0402, B:146:0x0413, B:149:0x041f, B:151:0x042a, B:150:0x0425, B:157:0x045c, B:159:0x0467, B:164:0x0476, B:166:0x0483, B:168:0x048e, B:173:0x049d, B:175:0x04aa, B:177:0x04b5, B:183:0x04c6, B:194:0x0534, B:204:0x054b, B:207:0x0557, B:209:0x0562, B:208:0x055d, B:215:0x0594, B:217:0x059f, B:222:0x05ae, B:224:0x05bb, B:226:0x05c5, B:228:0x05d6, B:234:0x05e6, B:239:0x061c, B:241:0x062e, B:243:0x0643, B:244:0x0658, B:250:0x066e, B:251:0x0679, B:253:0x068b, B:254:0x068e, B:257:0x069f, B:258:0x06a5, B:260:0x06a9, B:262:0x06b1, B:264:0x06bb, B:266:0x06c3, B:267:0x06c9, B:268:0x06cf, B:269:0x06d5, B:271:0x06dc, B:273:0x06e6, B:274:0x06eb, B:276:0x06ff, B:278:0x0710, B:281:0x071c, B:283:0x072e, B:285:0x073d, B:286:0x0741, B:287:0x0746, B:289:0x0755, B:290:0x075a, B:279:0x0714, B:235:0x05f2, B:237:0x0604, B:238:0x0610, B:225:0x05be, B:216:0x0598, B:210:0x056b, B:211:0x056e, B:213:0x058b, B:198:0x053d, B:184:0x04d2, B:188:0x04da, B:190:0x04f7, B:191:0x0517, B:176:0x04ae, B:167:0x0487, B:158:0x0460, B:152:0x0433, B:153:0x0436, B:155:0x0453, B:141:0x03f8, B:132:0x03c6, B:133:0x03c9, B:135:0x03e6, B:120:0x0397, B:107:0x026a, B:110:0x0281, B:112:0x02dc, B:114:0x0336, B:94:0x021b, B:57:0x0155, B:70:0x0198, B:71:0x019a, B:88:0x01fc, B:91:0x020b, B:74:0x01a1, B:75:0x01a9, B:76:0x01b1, B:77:0x01b9, B:78:0x01c1, B:79:0x01c9, B:80:0x01d0, B:81:0x01d7, B:82:0x01de, B:83:0x01e4, B:84:0x01ea, B:86:0x01f3, B:65:0x0179, B:66:0x0180, B:67:0x0186, B:68:0x018c, B:69:0x0192, B:26:0x0082, B:30:0x00a9, B:36:0x00c5, B:39:0x00d0, B:45:0x00ed, B:43:0x00e5, B:11:0x004b), top: B:299:0x0014, inners: #0, #1, #3 }] */
    /* JADX WARN: Code duplicated, block: B:132:0x03c6 A[Catch: Exception -> 0x0767, TRY_LEAVE, TryCatch #2 {Exception -> 0x0767, blocks: (B:3:0x0014, B:7:0x002a, B:9:0x0044, B:13:0x0054, B:19:0x0066, B:22:0x0071, B:27:0x0088, B:46:0x0119, B:48:0x012e, B:50:0x0138, B:56:0x0149, B:93:0x0218, B:96:0x0224, B:101:0x023b, B:106:0x0255, B:117:0x0390, B:126:0x03a6, B:129:0x03b2, B:131:0x03bd, B:130:0x03b8, B:137:0x03ef, B:144:0x0402, B:146:0x0413, B:149:0x041f, B:151:0x042a, B:150:0x0425, B:157:0x045c, B:159:0x0467, B:164:0x0476, B:166:0x0483, B:168:0x048e, B:173:0x049d, B:175:0x04aa, B:177:0x04b5, B:183:0x04c6, B:194:0x0534, B:204:0x054b, B:207:0x0557, B:209:0x0562, B:208:0x055d, B:215:0x0594, B:217:0x059f, B:222:0x05ae, B:224:0x05bb, B:226:0x05c5, B:228:0x05d6, B:234:0x05e6, B:239:0x061c, B:241:0x062e, B:243:0x0643, B:244:0x0658, B:250:0x066e, B:251:0x0679, B:253:0x068b, B:254:0x068e, B:257:0x069f, B:258:0x06a5, B:260:0x06a9, B:262:0x06b1, B:264:0x06bb, B:266:0x06c3, B:267:0x06c9, B:268:0x06cf, B:269:0x06d5, B:271:0x06dc, B:273:0x06e6, B:274:0x06eb, B:276:0x06ff, B:278:0x0710, B:281:0x071c, B:283:0x072e, B:285:0x073d, B:286:0x0741, B:287:0x0746, B:289:0x0755, B:290:0x075a, B:279:0x0714, B:235:0x05f2, B:237:0x0604, B:238:0x0610, B:225:0x05be, B:216:0x0598, B:210:0x056b, B:211:0x056e, B:213:0x058b, B:198:0x053d, B:184:0x04d2, B:188:0x04da, B:190:0x04f7, B:191:0x0517, B:176:0x04ae, B:167:0x0487, B:158:0x0460, B:152:0x0433, B:153:0x0436, B:155:0x0453, B:141:0x03f8, B:132:0x03c6, B:133:0x03c9, B:135:0x03e6, B:120:0x0397, B:107:0x026a, B:110:0x0281, B:112:0x02dc, B:114:0x0336, B:94:0x021b, B:57:0x0155, B:70:0x0198, B:71:0x019a, B:88:0x01fc, B:91:0x020b, B:74:0x01a1, B:75:0x01a9, B:76:0x01b1, B:77:0x01b9, B:78:0x01c1, B:79:0x01c9, B:80:0x01d0, B:81:0x01d7, B:82:0x01de, B:83:0x01e4, B:84:0x01ea, B:86:0x01f3, B:65:0x0179, B:66:0x0180, B:67:0x0186, B:68:0x018c, B:69:0x0192, B:26:0x0082, B:30:0x00a9, B:36:0x00c5, B:39:0x00d0, B:45:0x00ed, B:43:0x00e5, B:11:0x004b), top: B:299:0x0014, inners: #0, #1, #3 }] */
    /* JADX WARN: Code duplicated, block: B:137:0x03ef A[Catch: Exception -> 0x0767, TryCatch #2 {Exception -> 0x0767, blocks: (B:3:0x0014, B:7:0x002a, B:9:0x0044, B:13:0x0054, B:19:0x0066, B:22:0x0071, B:27:0x0088, B:46:0x0119, B:48:0x012e, B:50:0x0138, B:56:0x0149, B:93:0x0218, B:96:0x0224, B:101:0x023b, B:106:0x0255, B:117:0x0390, B:126:0x03a6, B:129:0x03b2, B:131:0x03bd, B:130:0x03b8, B:137:0x03ef, B:144:0x0402, B:146:0x0413, B:149:0x041f, B:151:0x042a, B:150:0x0425, B:157:0x045c, B:159:0x0467, B:164:0x0476, B:166:0x0483, B:168:0x048e, B:173:0x049d, B:175:0x04aa, B:177:0x04b5, B:183:0x04c6, B:194:0x0534, B:204:0x054b, B:207:0x0557, B:209:0x0562, B:208:0x055d, B:215:0x0594, B:217:0x059f, B:222:0x05ae, B:224:0x05bb, B:226:0x05c5, B:228:0x05d6, B:234:0x05e6, B:239:0x061c, B:241:0x062e, B:243:0x0643, B:244:0x0658, B:250:0x066e, B:251:0x0679, B:253:0x068b, B:254:0x068e, B:257:0x069f, B:258:0x06a5, B:260:0x06a9, B:262:0x06b1, B:264:0x06bb, B:266:0x06c3, B:267:0x06c9, B:268:0x06cf, B:269:0x06d5, B:271:0x06dc, B:273:0x06e6, B:274:0x06eb, B:276:0x06ff, B:278:0x0710, B:281:0x071c, B:283:0x072e, B:285:0x073d, B:286:0x0741, B:287:0x0746, B:289:0x0755, B:290:0x075a, B:279:0x0714, B:235:0x05f2, B:237:0x0604, B:238:0x0610, B:225:0x05be, B:216:0x0598, B:210:0x056b, B:211:0x056e, B:213:0x058b, B:198:0x053d, B:184:0x04d2, B:188:0x04da, B:190:0x04f7, B:191:0x0517, B:176:0x04ae, B:167:0x0487, B:158:0x0460, B:152:0x0433, B:153:0x0436, B:155:0x0453, B:141:0x03f8, B:132:0x03c6, B:133:0x03c9, B:135:0x03e6, B:120:0x0397, B:107:0x026a, B:110:0x0281, B:112:0x02dc, B:114:0x0336, B:94:0x021b, B:57:0x0155, B:70:0x0198, B:71:0x019a, B:88:0x01fc, B:91:0x020b, B:74:0x01a1, B:75:0x01a9, B:76:0x01b1, B:77:0x01b9, B:78:0x01c1, B:79:0x01c9, B:80:0x01d0, B:81:0x01d7, B:82:0x01de, B:83:0x01e4, B:84:0x01ea, B:86:0x01f3, B:65:0x0179, B:66:0x0180, B:67:0x0186, B:68:0x018c, B:69:0x0192, B:26:0x0082, B:30:0x00a9, B:36:0x00c5, B:39:0x00d0, B:45:0x00ed, B:43:0x00e5, B:11:0x004b), top: B:299:0x0014, inners: #0, #1, #3 }] */
    /* JADX WARN: Code duplicated, block: B:139:0x03f5  */
    /* JADX WARN: Code duplicated, block: B:140:0x03f6 A[PHI: r4
      0x03f6: PHI (r4v22 int) = (r4v21 int), (r4v71 int) binds: [B:143:0x0400, B:138:0x03f3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:141:0x03f8 A[Catch: Exception -> 0x0767, TryCatch #2 {Exception -> 0x0767, blocks: (B:3:0x0014, B:7:0x002a, B:9:0x0044, B:13:0x0054, B:19:0x0066, B:22:0x0071, B:27:0x0088, B:46:0x0119, B:48:0x012e, B:50:0x0138, B:56:0x0149, B:93:0x0218, B:96:0x0224, B:101:0x023b, B:106:0x0255, B:117:0x0390, B:126:0x03a6, B:129:0x03b2, B:131:0x03bd, B:130:0x03b8, B:137:0x03ef, B:144:0x0402, B:146:0x0413, B:149:0x041f, B:151:0x042a, B:150:0x0425, B:157:0x045c, B:159:0x0467, B:164:0x0476, B:166:0x0483, B:168:0x048e, B:173:0x049d, B:175:0x04aa, B:177:0x04b5, B:183:0x04c6, B:194:0x0534, B:204:0x054b, B:207:0x0557, B:209:0x0562, B:208:0x055d, B:215:0x0594, B:217:0x059f, B:222:0x05ae, B:224:0x05bb, B:226:0x05c5, B:228:0x05d6, B:234:0x05e6, B:239:0x061c, B:241:0x062e, B:243:0x0643, B:244:0x0658, B:250:0x066e, B:251:0x0679, B:253:0x068b, B:254:0x068e, B:257:0x069f, B:258:0x06a5, B:260:0x06a9, B:262:0x06b1, B:264:0x06bb, B:266:0x06c3, B:267:0x06c9, B:268:0x06cf, B:269:0x06d5, B:271:0x06dc, B:273:0x06e6, B:274:0x06eb, B:276:0x06ff, B:278:0x0710, B:281:0x071c, B:283:0x072e, B:285:0x073d, B:286:0x0741, B:287:0x0746, B:289:0x0755, B:290:0x075a, B:279:0x0714, B:235:0x05f2, B:237:0x0604, B:238:0x0610, B:225:0x05be, B:216:0x0598, B:210:0x056b, B:211:0x056e, B:213:0x058b, B:198:0x053d, B:184:0x04d2, B:188:0x04da, B:190:0x04f7, B:191:0x0517, B:176:0x04ae, B:167:0x0487, B:158:0x0460, B:152:0x0433, B:153:0x0436, B:155:0x0453, B:141:0x03f8, B:132:0x03c6, B:133:0x03c9, B:135:0x03e6, B:120:0x0397, B:107:0x026a, B:110:0x0281, B:112:0x02dc, B:114:0x0336, B:94:0x021b, B:57:0x0155, B:70:0x0198, B:71:0x019a, B:88:0x01fc, B:91:0x020b, B:74:0x01a1, B:75:0x01a9, B:76:0x01b1, B:77:0x01b9, B:78:0x01c1, B:79:0x01c9, B:80:0x01d0, B:81:0x01d7, B:82:0x01de, B:83:0x01e4, B:84:0x01ea, B:86:0x01f3, B:65:0x0179, B:66:0x0180, B:67:0x0186, B:68:0x018c, B:69:0x0192, B:26:0x0082, B:30:0x00a9, B:36:0x00c5, B:39:0x00d0, B:45:0x00ed, B:43:0x00e5, B:11:0x004b), top: B:299:0x0014, inners: #0, #1, #3 }] */
    /* JADX WARN: Code duplicated, block: B:146:0x0413 A[Catch: Exception -> 0x0767, TryCatch #2 {Exception -> 0x0767, blocks: (B:3:0x0014, B:7:0x002a, B:9:0x0044, B:13:0x0054, B:19:0x0066, B:22:0x0071, B:27:0x0088, B:46:0x0119, B:48:0x012e, B:50:0x0138, B:56:0x0149, B:93:0x0218, B:96:0x0224, B:101:0x023b, B:106:0x0255, B:117:0x0390, B:126:0x03a6, B:129:0x03b2, B:131:0x03bd, B:130:0x03b8, B:137:0x03ef, B:144:0x0402, B:146:0x0413, B:149:0x041f, B:151:0x042a, B:150:0x0425, B:157:0x045c, B:159:0x0467, B:164:0x0476, B:166:0x0483, B:168:0x048e, B:173:0x049d, B:175:0x04aa, B:177:0x04b5, B:183:0x04c6, B:194:0x0534, B:204:0x054b, B:207:0x0557, B:209:0x0562, B:208:0x055d, B:215:0x0594, B:217:0x059f, B:222:0x05ae, B:224:0x05bb, B:226:0x05c5, B:228:0x05d6, B:234:0x05e6, B:239:0x061c, B:241:0x062e, B:243:0x0643, B:244:0x0658, B:250:0x066e, B:251:0x0679, B:253:0x068b, B:254:0x068e, B:257:0x069f, B:258:0x06a5, B:260:0x06a9, B:262:0x06b1, B:264:0x06bb, B:266:0x06c3, B:267:0x06c9, B:268:0x06cf, B:269:0x06d5, B:271:0x06dc, B:273:0x06e6, B:274:0x06eb, B:276:0x06ff, B:278:0x0710, B:281:0x071c, B:283:0x072e, B:285:0x073d, B:286:0x0741, B:287:0x0746, B:289:0x0755, B:290:0x075a, B:279:0x0714, B:235:0x05f2, B:237:0x0604, B:238:0x0610, B:225:0x05be, B:216:0x0598, B:210:0x056b, B:211:0x056e, B:213:0x058b, B:198:0x053d, B:184:0x04d2, B:188:0x04da, B:190:0x04f7, B:191:0x0517, B:176:0x04ae, B:167:0x0487, B:158:0x0460, B:152:0x0433, B:153:0x0436, B:155:0x0453, B:141:0x03f8, B:132:0x03c6, B:133:0x03c9, B:135:0x03e6, B:120:0x0397, B:107:0x026a, B:110:0x0281, B:112:0x02dc, B:114:0x0336, B:94:0x021b, B:57:0x0155, B:70:0x0198, B:71:0x019a, B:88:0x01fc, B:91:0x020b, B:74:0x01a1, B:75:0x01a9, B:76:0x01b1, B:77:0x01b9, B:78:0x01c1, B:79:0x01c9, B:80:0x01d0, B:81:0x01d7, B:82:0x01de, B:83:0x01e4, B:84:0x01ea, B:86:0x01f3, B:65:0x0179, B:66:0x0180, B:67:0x0186, B:68:0x018c, B:69:0x0192, B:26:0x0082, B:30:0x00a9, B:36:0x00c5, B:39:0x00d0, B:45:0x00ed, B:43:0x00e5, B:11:0x004b), top: B:299:0x0014, inners: #0, #1, #3 }] */
    /* JADX WARN: Code duplicated, block: B:148:0x041d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:149:0x041f A[Catch: Exception -> 0x0767, TryCatch #2 {Exception -> 0x0767, blocks: (B:3:0x0014, B:7:0x002a, B:9:0x0044, B:13:0x0054, B:19:0x0066, B:22:0x0071, B:27:0x0088, B:46:0x0119, B:48:0x012e, B:50:0x0138, B:56:0x0149, B:93:0x0218, B:96:0x0224, B:101:0x023b, B:106:0x0255, B:117:0x0390, B:126:0x03a6, B:129:0x03b2, B:131:0x03bd, B:130:0x03b8, B:137:0x03ef, B:144:0x0402, B:146:0x0413, B:149:0x041f, B:151:0x042a, B:150:0x0425, B:157:0x045c, B:159:0x0467, B:164:0x0476, B:166:0x0483, B:168:0x048e, B:173:0x049d, B:175:0x04aa, B:177:0x04b5, B:183:0x04c6, B:194:0x0534, B:204:0x054b, B:207:0x0557, B:209:0x0562, B:208:0x055d, B:215:0x0594, B:217:0x059f, B:222:0x05ae, B:224:0x05bb, B:226:0x05c5, B:228:0x05d6, B:234:0x05e6, B:239:0x061c, B:241:0x062e, B:243:0x0643, B:244:0x0658, B:250:0x066e, B:251:0x0679, B:253:0x068b, B:254:0x068e, B:257:0x069f, B:258:0x06a5, B:260:0x06a9, B:262:0x06b1, B:264:0x06bb, B:266:0x06c3, B:267:0x06c9, B:268:0x06cf, B:269:0x06d5, B:271:0x06dc, B:273:0x06e6, B:274:0x06eb, B:276:0x06ff, B:278:0x0710, B:281:0x071c, B:283:0x072e, B:285:0x073d, B:286:0x0741, B:287:0x0746, B:289:0x0755, B:290:0x075a, B:279:0x0714, B:235:0x05f2, B:237:0x0604, B:238:0x0610, B:225:0x05be, B:216:0x0598, B:210:0x056b, B:211:0x056e, B:213:0x058b, B:198:0x053d, B:184:0x04d2, B:188:0x04da, B:190:0x04f7, B:191:0x0517, B:176:0x04ae, B:167:0x0487, B:158:0x0460, B:152:0x0433, B:153:0x0436, B:155:0x0453, B:141:0x03f8, B:132:0x03c6, B:133:0x03c9, B:135:0x03e6, B:120:0x0397, B:107:0x026a, B:110:0x0281, B:112:0x02dc, B:114:0x0336, B:94:0x021b, B:57:0x0155, B:70:0x0198, B:71:0x019a, B:88:0x01fc, B:91:0x020b, B:74:0x01a1, B:75:0x01a9, B:76:0x01b1, B:77:0x01b9, B:78:0x01c1, B:79:0x01c9, B:80:0x01d0, B:81:0x01d7, B:82:0x01de, B:83:0x01e4, B:84:0x01ea, B:86:0x01f3, B:65:0x0179, B:66:0x0180, B:67:0x0186, B:68:0x018c, B:69:0x0192, B:26:0x0082, B:30:0x00a9, B:36:0x00c5, B:39:0x00d0, B:45:0x00ed, B:43:0x00e5, B:11:0x004b), top: B:299:0x0014, inners: #0, #1, #3 }] */
    /* JADX WARN: Code duplicated, block: B:150:0x0425 A[Catch: Exception -> 0x0767, TryCatch #2 {Exception -> 0x0767, blocks: (B:3:0x0014, B:7:0x002a, B:9:0x0044, B:13:0x0054, B:19:0x0066, B:22:0x0071, B:27:0x0088, B:46:0x0119, B:48:0x012e, B:50:0x0138, B:56:0x0149, B:93:0x0218, B:96:0x0224, B:101:0x023b, B:106:0x0255, B:117:0x0390, B:126:0x03a6, B:129:0x03b2, B:131:0x03bd, B:130:0x03b8, B:137:0x03ef, B:144:0x0402, B:146:0x0413, B:149:0x041f, B:151:0x042a, B:150:0x0425, B:157:0x045c, B:159:0x0467, B:164:0x0476, B:166:0x0483, B:168:0x048e, B:173:0x049d, B:175:0x04aa, B:177:0x04b5, B:183:0x04c6, B:194:0x0534, B:204:0x054b, B:207:0x0557, B:209:0x0562, B:208:0x055d, B:215:0x0594, B:217:0x059f, B:222:0x05ae, B:224:0x05bb, B:226:0x05c5, B:228:0x05d6, B:234:0x05e6, B:239:0x061c, B:241:0x062e, B:243:0x0643, B:244:0x0658, B:250:0x066e, B:251:0x0679, B:253:0x068b, B:254:0x068e, B:257:0x069f, B:258:0x06a5, B:260:0x06a9, B:262:0x06b1, B:264:0x06bb, B:266:0x06c3, B:267:0x06c9, B:268:0x06cf, B:269:0x06d5, B:271:0x06dc, B:273:0x06e6, B:274:0x06eb, B:276:0x06ff, B:278:0x0710, B:281:0x071c, B:283:0x072e, B:285:0x073d, B:286:0x0741, B:287:0x0746, B:289:0x0755, B:290:0x075a, B:279:0x0714, B:235:0x05f2, B:237:0x0604, B:238:0x0610, B:225:0x05be, B:216:0x0598, B:210:0x056b, B:211:0x056e, B:213:0x058b, B:198:0x053d, B:184:0x04d2, B:188:0x04da, B:190:0x04f7, B:191:0x0517, B:176:0x04ae, B:167:0x0487, B:158:0x0460, B:152:0x0433, B:153:0x0436, B:155:0x0453, B:141:0x03f8, B:132:0x03c6, B:133:0x03c9, B:135:0x03e6, B:120:0x0397, B:107:0x026a, B:110:0x0281, B:112:0x02dc, B:114:0x0336, B:94:0x021b, B:57:0x0155, B:70:0x0198, B:71:0x019a, B:88:0x01fc, B:91:0x020b, B:74:0x01a1, B:75:0x01a9, B:76:0x01b1, B:77:0x01b9, B:78:0x01c1, B:79:0x01c9, B:80:0x01d0, B:81:0x01d7, B:82:0x01de, B:83:0x01e4, B:84:0x01ea, B:86:0x01f3, B:65:0x0179, B:66:0x0180, B:67:0x0186, B:68:0x018c, B:69:0x0192, B:26:0x0082, B:30:0x00a9, B:36:0x00c5, B:39:0x00d0, B:45:0x00ed, B:43:0x00e5, B:11:0x004b), top: B:299:0x0014, inners: #0, #1, #3 }] */
    /* JADX WARN: Code duplicated, block: B:152:0x0433 A[Catch: Exception -> 0x0767, TRY_LEAVE, TryCatch #2 {Exception -> 0x0767, blocks: (B:3:0x0014, B:7:0x002a, B:9:0x0044, B:13:0x0054, B:19:0x0066, B:22:0x0071, B:27:0x0088, B:46:0x0119, B:48:0x012e, B:50:0x0138, B:56:0x0149, B:93:0x0218, B:96:0x0224, B:101:0x023b, B:106:0x0255, B:117:0x0390, B:126:0x03a6, B:129:0x03b2, B:131:0x03bd, B:130:0x03b8, B:137:0x03ef, B:144:0x0402, B:146:0x0413, B:149:0x041f, B:151:0x042a, B:150:0x0425, B:157:0x045c, B:159:0x0467, B:164:0x0476, B:166:0x0483, B:168:0x048e, B:173:0x049d, B:175:0x04aa, B:177:0x04b5, B:183:0x04c6, B:194:0x0534, B:204:0x054b, B:207:0x0557, B:209:0x0562, B:208:0x055d, B:215:0x0594, B:217:0x059f, B:222:0x05ae, B:224:0x05bb, B:226:0x05c5, B:228:0x05d6, B:234:0x05e6, B:239:0x061c, B:241:0x062e, B:243:0x0643, B:244:0x0658, B:250:0x066e, B:251:0x0679, B:253:0x068b, B:254:0x068e, B:257:0x069f, B:258:0x06a5, B:260:0x06a9, B:262:0x06b1, B:264:0x06bb, B:266:0x06c3, B:267:0x06c9, B:268:0x06cf, B:269:0x06d5, B:271:0x06dc, B:273:0x06e6, B:274:0x06eb, B:276:0x06ff, B:278:0x0710, B:281:0x071c, B:283:0x072e, B:285:0x073d, B:286:0x0741, B:287:0x0746, B:289:0x0755, B:290:0x075a, B:279:0x0714, B:235:0x05f2, B:237:0x0604, B:238:0x0610, B:225:0x05be, B:216:0x0598, B:210:0x056b, B:211:0x056e, B:213:0x058b, B:198:0x053d, B:184:0x04d2, B:188:0x04da, B:190:0x04f7, B:191:0x0517, B:176:0x04ae, B:167:0x0487, B:158:0x0460, B:152:0x0433, B:153:0x0436, B:155:0x0453, B:141:0x03f8, B:132:0x03c6, B:133:0x03c9, B:135:0x03e6, B:120:0x0397, B:107:0x026a, B:110:0x0281, B:112:0x02dc, B:114:0x0336, B:94:0x021b, B:57:0x0155, B:70:0x0198, B:71:0x019a, B:88:0x01fc, B:91:0x020b, B:74:0x01a1, B:75:0x01a9, B:76:0x01b1, B:77:0x01b9, B:78:0x01c1, B:79:0x01c9, B:80:0x01d0, B:81:0x01d7, B:82:0x01de, B:83:0x01e4, B:84:0x01ea, B:86:0x01f3, B:65:0x0179, B:66:0x0180, B:67:0x0186, B:68:0x018c, B:69:0x0192, B:26:0x0082, B:30:0x00a9, B:36:0x00c5, B:39:0x00d0, B:45:0x00ed, B:43:0x00e5, B:11:0x004b), top: B:299:0x0014, inners: #0, #1, #3 }] */
    /* JADX WARN: Code duplicated, block: B:157:0x045c A[Catch: Exception -> 0x0767, TryCatch #2 {Exception -> 0x0767, blocks: (B:3:0x0014, B:7:0x002a, B:9:0x0044, B:13:0x0054, B:19:0x0066, B:22:0x0071, B:27:0x0088, B:46:0x0119, B:48:0x012e, B:50:0x0138, B:56:0x0149, B:93:0x0218, B:96:0x0224, B:101:0x023b, B:106:0x0255, B:117:0x0390, B:126:0x03a6, B:129:0x03b2, B:131:0x03bd, B:130:0x03b8, B:137:0x03ef, B:144:0x0402, B:146:0x0413, B:149:0x041f, B:151:0x042a, B:150:0x0425, B:157:0x045c, B:159:0x0467, B:164:0x0476, B:166:0x0483, B:168:0x048e, B:173:0x049d, B:175:0x04aa, B:177:0x04b5, B:183:0x04c6, B:194:0x0534, B:204:0x054b, B:207:0x0557, B:209:0x0562, B:208:0x055d, B:215:0x0594, B:217:0x059f, B:222:0x05ae, B:224:0x05bb, B:226:0x05c5, B:228:0x05d6, B:234:0x05e6, B:239:0x061c, B:241:0x062e, B:243:0x0643, B:244:0x0658, B:250:0x066e, B:251:0x0679, B:253:0x068b, B:254:0x068e, B:257:0x069f, B:258:0x06a5, B:260:0x06a9, B:262:0x06b1, B:264:0x06bb, B:266:0x06c3, B:267:0x06c9, B:268:0x06cf, B:269:0x06d5, B:271:0x06dc, B:273:0x06e6, B:274:0x06eb, B:276:0x06ff, B:278:0x0710, B:281:0x071c, B:283:0x072e, B:285:0x073d, B:286:0x0741, B:287:0x0746, B:289:0x0755, B:290:0x075a, B:279:0x0714, B:235:0x05f2, B:237:0x0604, B:238:0x0610, B:225:0x05be, B:216:0x0598, B:210:0x056b, B:211:0x056e, B:213:0x058b, B:198:0x053d, B:184:0x04d2, B:188:0x04da, B:190:0x04f7, B:191:0x0517, B:176:0x04ae, B:167:0x0487, B:158:0x0460, B:152:0x0433, B:153:0x0436, B:155:0x0453, B:141:0x03f8, B:132:0x03c6, B:133:0x03c9, B:135:0x03e6, B:120:0x0397, B:107:0x026a, B:110:0x0281, B:112:0x02dc, B:114:0x0336, B:94:0x021b, B:57:0x0155, B:70:0x0198, B:71:0x019a, B:88:0x01fc, B:91:0x020b, B:74:0x01a1, B:75:0x01a9, B:76:0x01b1, B:77:0x01b9, B:78:0x01c1, B:79:0x01c9, B:80:0x01d0, B:81:0x01d7, B:82:0x01de, B:83:0x01e4, B:84:0x01ea, B:86:0x01f3, B:65:0x0179, B:66:0x0180, B:67:0x0186, B:68:0x018c, B:69:0x0192, B:26:0x0082, B:30:0x00a9, B:36:0x00c5, B:39:0x00d0, B:45:0x00ed, B:43:0x00e5, B:11:0x004b), top: B:299:0x0014, inners: #0, #1, #3 }] */
    /* JADX WARN: Code duplicated, block: B:158:0x0460 A[Catch: Exception -> 0x0767, TryCatch #2 {Exception -> 0x0767, blocks: (B:3:0x0014, B:7:0x002a, B:9:0x0044, B:13:0x0054, B:19:0x0066, B:22:0x0071, B:27:0x0088, B:46:0x0119, B:48:0x012e, B:50:0x0138, B:56:0x0149, B:93:0x0218, B:96:0x0224, B:101:0x023b, B:106:0x0255, B:117:0x0390, B:126:0x03a6, B:129:0x03b2, B:131:0x03bd, B:130:0x03b8, B:137:0x03ef, B:144:0x0402, B:146:0x0413, B:149:0x041f, B:151:0x042a, B:150:0x0425, B:157:0x045c, B:159:0x0467, B:164:0x0476, B:166:0x0483, B:168:0x048e, B:173:0x049d, B:175:0x04aa, B:177:0x04b5, B:183:0x04c6, B:194:0x0534, B:204:0x054b, B:207:0x0557, B:209:0x0562, B:208:0x055d, B:215:0x0594, B:217:0x059f, B:222:0x05ae, B:224:0x05bb, B:226:0x05c5, B:228:0x05d6, B:234:0x05e6, B:239:0x061c, B:241:0x062e, B:243:0x0643, B:244:0x0658, B:250:0x066e, B:251:0x0679, B:253:0x068b, B:254:0x068e, B:257:0x069f, B:258:0x06a5, B:260:0x06a9, B:262:0x06b1, B:264:0x06bb, B:266:0x06c3, B:267:0x06c9, B:268:0x06cf, B:269:0x06d5, B:271:0x06dc, B:273:0x06e6, B:274:0x06eb, B:276:0x06ff, B:278:0x0710, B:281:0x071c, B:283:0x072e, B:285:0x073d, B:286:0x0741, B:287:0x0746, B:289:0x0755, B:290:0x075a, B:279:0x0714, B:235:0x05f2, B:237:0x0604, B:238:0x0610, B:225:0x05be, B:216:0x0598, B:210:0x056b, B:211:0x056e, B:213:0x058b, B:198:0x053d, B:184:0x04d2, B:188:0x04da, B:190:0x04f7, B:191:0x0517, B:176:0x04ae, B:167:0x0487, B:158:0x0460, B:152:0x0433, B:153:0x0436, B:155:0x0453, B:141:0x03f8, B:132:0x03c6, B:133:0x03c9, B:135:0x03e6, B:120:0x0397, B:107:0x026a, B:110:0x0281, B:112:0x02dc, B:114:0x0336, B:94:0x021b, B:57:0x0155, B:70:0x0198, B:71:0x019a, B:88:0x01fc, B:91:0x020b, B:74:0x01a1, B:75:0x01a9, B:76:0x01b1, B:77:0x01b9, B:78:0x01c1, B:79:0x01c9, B:80:0x01d0, B:81:0x01d7, B:82:0x01de, B:83:0x01e4, B:84:0x01ea, B:86:0x01f3, B:65:0x0179, B:66:0x0180, B:67:0x0186, B:68:0x018c, B:69:0x0192, B:26:0x0082, B:30:0x00a9, B:36:0x00c5, B:39:0x00d0, B:45:0x00ed, B:43:0x00e5, B:11:0x004b), top: B:299:0x0014, inners: #0, #1, #3 }] */
    /* JADX WARN: Code duplicated, block: B:161:0x0471 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:162:0x0473  */
    /* JADX WARN: Code duplicated, block: B:163:0x0475  */
    /* JADX WARN: Code duplicated, block: B:166:0x0483 A[Catch: Exception -> 0x0767, TryCatch #2 {Exception -> 0x0767, blocks: (B:3:0x0014, B:7:0x002a, B:9:0x0044, B:13:0x0054, B:19:0x0066, B:22:0x0071, B:27:0x0088, B:46:0x0119, B:48:0x012e, B:50:0x0138, B:56:0x0149, B:93:0x0218, B:96:0x0224, B:101:0x023b, B:106:0x0255, B:117:0x0390, B:126:0x03a6, B:129:0x03b2, B:131:0x03bd, B:130:0x03b8, B:137:0x03ef, B:144:0x0402, B:146:0x0413, B:149:0x041f, B:151:0x042a, B:150:0x0425, B:157:0x045c, B:159:0x0467, B:164:0x0476, B:166:0x0483, B:168:0x048e, B:173:0x049d, B:175:0x04aa, B:177:0x04b5, B:183:0x04c6, B:194:0x0534, B:204:0x054b, B:207:0x0557, B:209:0x0562, B:208:0x055d, B:215:0x0594, B:217:0x059f, B:222:0x05ae, B:224:0x05bb, B:226:0x05c5, B:228:0x05d6, B:234:0x05e6, B:239:0x061c, B:241:0x062e, B:243:0x0643, B:244:0x0658, B:250:0x066e, B:251:0x0679, B:253:0x068b, B:254:0x068e, B:257:0x069f, B:258:0x06a5, B:260:0x06a9, B:262:0x06b1, B:264:0x06bb, B:266:0x06c3, B:267:0x06c9, B:268:0x06cf, B:269:0x06d5, B:271:0x06dc, B:273:0x06e6, B:274:0x06eb, B:276:0x06ff, B:278:0x0710, B:281:0x071c, B:283:0x072e, B:285:0x073d, B:286:0x0741, B:287:0x0746, B:289:0x0755, B:290:0x075a, B:279:0x0714, B:235:0x05f2, B:237:0x0604, B:238:0x0610, B:225:0x05be, B:216:0x0598, B:210:0x056b, B:211:0x056e, B:213:0x058b, B:198:0x053d, B:184:0x04d2, B:188:0x04da, B:190:0x04f7, B:191:0x0517, B:176:0x04ae, B:167:0x0487, B:158:0x0460, B:152:0x0433, B:153:0x0436, B:155:0x0453, B:141:0x03f8, B:132:0x03c6, B:133:0x03c9, B:135:0x03e6, B:120:0x0397, B:107:0x026a, B:110:0x0281, B:112:0x02dc, B:114:0x0336, B:94:0x021b, B:57:0x0155, B:70:0x0198, B:71:0x019a, B:88:0x01fc, B:91:0x020b, B:74:0x01a1, B:75:0x01a9, B:76:0x01b1, B:77:0x01b9, B:78:0x01c1, B:79:0x01c9, B:80:0x01d0, B:81:0x01d7, B:82:0x01de, B:83:0x01e4, B:84:0x01ea, B:86:0x01f3, B:65:0x0179, B:66:0x0180, B:67:0x0186, B:68:0x018c, B:69:0x0192, B:26:0x0082, B:30:0x00a9, B:36:0x00c5, B:39:0x00d0, B:45:0x00ed, B:43:0x00e5, B:11:0x004b), top: B:299:0x0014, inners: #0, #1, #3 }] */
    /* JADX WARN: Code duplicated, block: B:167:0x0487 A[Catch: Exception -> 0x0767, TryCatch #2 {Exception -> 0x0767, blocks: (B:3:0x0014, B:7:0x002a, B:9:0x0044, B:13:0x0054, B:19:0x0066, B:22:0x0071, B:27:0x0088, B:46:0x0119, B:48:0x012e, B:50:0x0138, B:56:0x0149, B:93:0x0218, B:96:0x0224, B:101:0x023b, B:106:0x0255, B:117:0x0390, B:126:0x03a6, B:129:0x03b2, B:131:0x03bd, B:130:0x03b8, B:137:0x03ef, B:144:0x0402, B:146:0x0413, B:149:0x041f, B:151:0x042a, B:150:0x0425, B:157:0x045c, B:159:0x0467, B:164:0x0476, B:166:0x0483, B:168:0x048e, B:173:0x049d, B:175:0x04aa, B:177:0x04b5, B:183:0x04c6, B:194:0x0534, B:204:0x054b, B:207:0x0557, B:209:0x0562, B:208:0x055d, B:215:0x0594, B:217:0x059f, B:222:0x05ae, B:224:0x05bb, B:226:0x05c5, B:228:0x05d6, B:234:0x05e6, B:239:0x061c, B:241:0x062e, B:243:0x0643, B:244:0x0658, B:250:0x066e, B:251:0x0679, B:253:0x068b, B:254:0x068e, B:257:0x069f, B:258:0x06a5, B:260:0x06a9, B:262:0x06b1, B:264:0x06bb, B:266:0x06c3, B:267:0x06c9, B:268:0x06cf, B:269:0x06d5, B:271:0x06dc, B:273:0x06e6, B:274:0x06eb, B:276:0x06ff, B:278:0x0710, B:281:0x071c, B:283:0x072e, B:285:0x073d, B:286:0x0741, B:287:0x0746, B:289:0x0755, B:290:0x075a, B:279:0x0714, B:235:0x05f2, B:237:0x0604, B:238:0x0610, B:225:0x05be, B:216:0x0598, B:210:0x056b, B:211:0x056e, B:213:0x058b, B:198:0x053d, B:184:0x04d2, B:188:0x04da, B:190:0x04f7, B:191:0x0517, B:176:0x04ae, B:167:0x0487, B:158:0x0460, B:152:0x0433, B:153:0x0436, B:155:0x0453, B:141:0x03f8, B:132:0x03c6, B:133:0x03c9, B:135:0x03e6, B:120:0x0397, B:107:0x026a, B:110:0x0281, B:112:0x02dc, B:114:0x0336, B:94:0x021b, B:57:0x0155, B:70:0x0198, B:71:0x019a, B:88:0x01fc, B:91:0x020b, B:74:0x01a1, B:75:0x01a9, B:76:0x01b1, B:77:0x01b9, B:78:0x01c1, B:79:0x01c9, B:80:0x01d0, B:81:0x01d7, B:82:0x01de, B:83:0x01e4, B:84:0x01ea, B:86:0x01f3, B:65:0x0179, B:66:0x0180, B:67:0x0186, B:68:0x018c, B:69:0x0192, B:26:0x0082, B:30:0x00a9, B:36:0x00c5, B:39:0x00d0, B:45:0x00ed, B:43:0x00e5, B:11:0x004b), top: B:299:0x0014, inners: #0, #1, #3 }] */
    /* JADX WARN: Code duplicated, block: B:170:0x0498 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:171:0x049a  */
    /* JADX WARN: Code duplicated, block: B:172:0x049c  */
    /* JADX WARN: Code duplicated, block: B:175:0x04aa A[Catch: Exception -> 0x0767, TryCatch #2 {Exception -> 0x0767, blocks: (B:3:0x0014, B:7:0x002a, B:9:0x0044, B:13:0x0054, B:19:0x0066, B:22:0x0071, B:27:0x0088, B:46:0x0119, B:48:0x012e, B:50:0x0138, B:56:0x0149, B:93:0x0218, B:96:0x0224, B:101:0x023b, B:106:0x0255, B:117:0x0390, B:126:0x03a6, B:129:0x03b2, B:131:0x03bd, B:130:0x03b8, B:137:0x03ef, B:144:0x0402, B:146:0x0413, B:149:0x041f, B:151:0x042a, B:150:0x0425, B:157:0x045c, B:159:0x0467, B:164:0x0476, B:166:0x0483, B:168:0x048e, B:173:0x049d, B:175:0x04aa, B:177:0x04b5, B:183:0x04c6, B:194:0x0534, B:204:0x054b, B:207:0x0557, B:209:0x0562, B:208:0x055d, B:215:0x0594, B:217:0x059f, B:222:0x05ae, B:224:0x05bb, B:226:0x05c5, B:228:0x05d6, B:234:0x05e6, B:239:0x061c, B:241:0x062e, B:243:0x0643, B:244:0x0658, B:250:0x066e, B:251:0x0679, B:253:0x068b, B:254:0x068e, B:257:0x069f, B:258:0x06a5, B:260:0x06a9, B:262:0x06b1, B:264:0x06bb, B:266:0x06c3, B:267:0x06c9, B:268:0x06cf, B:269:0x06d5, B:271:0x06dc, B:273:0x06e6, B:274:0x06eb, B:276:0x06ff, B:278:0x0710, B:281:0x071c, B:283:0x072e, B:285:0x073d, B:286:0x0741, B:287:0x0746, B:289:0x0755, B:290:0x075a, B:279:0x0714, B:235:0x05f2, B:237:0x0604, B:238:0x0610, B:225:0x05be, B:216:0x0598, B:210:0x056b, B:211:0x056e, B:213:0x058b, B:198:0x053d, B:184:0x04d2, B:188:0x04da, B:190:0x04f7, B:191:0x0517, B:176:0x04ae, B:167:0x0487, B:158:0x0460, B:152:0x0433, B:153:0x0436, B:155:0x0453, B:141:0x03f8, B:132:0x03c6, B:133:0x03c9, B:135:0x03e6, B:120:0x0397, B:107:0x026a, B:110:0x0281, B:112:0x02dc, B:114:0x0336, B:94:0x021b, B:57:0x0155, B:70:0x0198, B:71:0x019a, B:88:0x01fc, B:91:0x020b, B:74:0x01a1, B:75:0x01a9, B:76:0x01b1, B:77:0x01b9, B:78:0x01c1, B:79:0x01c9, B:80:0x01d0, B:81:0x01d7, B:82:0x01de, B:83:0x01e4, B:84:0x01ea, B:86:0x01f3, B:65:0x0179, B:66:0x0180, B:67:0x0186, B:68:0x018c, B:69:0x0192, B:26:0x0082, B:30:0x00a9, B:36:0x00c5, B:39:0x00d0, B:45:0x00ed, B:43:0x00e5, B:11:0x004b), top: B:299:0x0014, inners: #0, #1, #3 }] */
    /* JADX WARN: Code duplicated, block: B:176:0x04ae A[Catch: Exception -> 0x0767, TryCatch #2 {Exception -> 0x0767, blocks: (B:3:0x0014, B:7:0x002a, B:9:0x0044, B:13:0x0054, B:19:0x0066, B:22:0x0071, B:27:0x0088, B:46:0x0119, B:48:0x012e, B:50:0x0138, B:56:0x0149, B:93:0x0218, B:96:0x0224, B:101:0x023b, B:106:0x0255, B:117:0x0390, B:126:0x03a6, B:129:0x03b2, B:131:0x03bd, B:130:0x03b8, B:137:0x03ef, B:144:0x0402, B:146:0x0413, B:149:0x041f, B:151:0x042a, B:150:0x0425, B:157:0x045c, B:159:0x0467, B:164:0x0476, B:166:0x0483, B:168:0x048e, B:173:0x049d, B:175:0x04aa, B:177:0x04b5, B:183:0x04c6, B:194:0x0534, B:204:0x054b, B:207:0x0557, B:209:0x0562, B:208:0x055d, B:215:0x0594, B:217:0x059f, B:222:0x05ae, B:224:0x05bb, B:226:0x05c5, B:228:0x05d6, B:234:0x05e6, B:239:0x061c, B:241:0x062e, B:243:0x0643, B:244:0x0658, B:250:0x066e, B:251:0x0679, B:253:0x068b, B:254:0x068e, B:257:0x069f, B:258:0x06a5, B:260:0x06a9, B:262:0x06b1, B:264:0x06bb, B:266:0x06c3, B:267:0x06c9, B:268:0x06cf, B:269:0x06d5, B:271:0x06dc, B:273:0x06e6, B:274:0x06eb, B:276:0x06ff, B:278:0x0710, B:281:0x071c, B:283:0x072e, B:285:0x073d, B:286:0x0741, B:287:0x0746, B:289:0x0755, B:290:0x075a, B:279:0x0714, B:235:0x05f2, B:237:0x0604, B:238:0x0610, B:225:0x05be, B:216:0x0598, B:210:0x056b, B:211:0x056e, B:213:0x058b, B:198:0x053d, B:184:0x04d2, B:188:0x04da, B:190:0x04f7, B:191:0x0517, B:176:0x04ae, B:167:0x0487, B:158:0x0460, B:152:0x0433, B:153:0x0436, B:155:0x0453, B:141:0x03f8, B:132:0x03c6, B:133:0x03c9, B:135:0x03e6, B:120:0x0397, B:107:0x026a, B:110:0x0281, B:112:0x02dc, B:114:0x0336, B:94:0x021b, B:57:0x0155, B:70:0x0198, B:71:0x019a, B:88:0x01fc, B:91:0x020b, B:74:0x01a1, B:75:0x01a9, B:76:0x01b1, B:77:0x01b9, B:78:0x01c1, B:79:0x01c9, B:80:0x01d0, B:81:0x01d7, B:82:0x01de, B:83:0x01e4, B:84:0x01ea, B:86:0x01f3, B:65:0x0179, B:66:0x0180, B:67:0x0186, B:68:0x018c, B:69:0x0192, B:26:0x0082, B:30:0x00a9, B:36:0x00c5, B:39:0x00d0, B:45:0x00ed, B:43:0x00e5, B:11:0x004b), top: B:299:0x0014, inners: #0, #1, #3 }] */
    /* JADX WARN: Code duplicated, block: B:179:0x04bf  */
    /* JADX WARN: Code duplicated, block: B:180:0x04c1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:181:0x04c3  */
    /* JADX WARN: Code duplicated, block: B:182:0x04c5  */
    /* JADX WARN: Code duplicated, block: B:184:0x04d2 A[Catch: Exception -> 0x0767, TryCatch #2 {Exception -> 0x0767, blocks: (B:3:0x0014, B:7:0x002a, B:9:0x0044, B:13:0x0054, B:19:0x0066, B:22:0x0071, B:27:0x0088, B:46:0x0119, B:48:0x012e, B:50:0x0138, B:56:0x0149, B:93:0x0218, B:96:0x0224, B:101:0x023b, B:106:0x0255, B:117:0x0390, B:126:0x03a6, B:129:0x03b2, B:131:0x03bd, B:130:0x03b8, B:137:0x03ef, B:144:0x0402, B:146:0x0413, B:149:0x041f, B:151:0x042a, B:150:0x0425, B:157:0x045c, B:159:0x0467, B:164:0x0476, B:166:0x0483, B:168:0x048e, B:173:0x049d, B:175:0x04aa, B:177:0x04b5, B:183:0x04c6, B:194:0x0534, B:204:0x054b, B:207:0x0557, B:209:0x0562, B:208:0x055d, B:215:0x0594, B:217:0x059f, B:222:0x05ae, B:224:0x05bb, B:226:0x05c5, B:228:0x05d6, B:234:0x05e6, B:239:0x061c, B:241:0x062e, B:243:0x0643, B:244:0x0658, B:250:0x066e, B:251:0x0679, B:253:0x068b, B:254:0x068e, B:257:0x069f, B:258:0x06a5, B:260:0x06a9, B:262:0x06b1, B:264:0x06bb, B:266:0x06c3, B:267:0x06c9, B:268:0x06cf, B:269:0x06d5, B:271:0x06dc, B:273:0x06e6, B:274:0x06eb, B:276:0x06ff, B:278:0x0710, B:281:0x071c, B:283:0x072e, B:285:0x073d, B:286:0x0741, B:287:0x0746, B:289:0x0755, B:290:0x075a, B:279:0x0714, B:235:0x05f2, B:237:0x0604, B:238:0x0610, B:225:0x05be, B:216:0x0598, B:210:0x056b, B:211:0x056e, B:213:0x058b, B:198:0x053d, B:184:0x04d2, B:188:0x04da, B:190:0x04f7, B:191:0x0517, B:176:0x04ae, B:167:0x0487, B:158:0x0460, B:152:0x0433, B:153:0x0436, B:155:0x0453, B:141:0x03f8, B:132:0x03c6, B:133:0x03c9, B:135:0x03e6, B:120:0x0397, B:107:0x026a, B:110:0x0281, B:112:0x02dc, B:114:0x0336, B:94:0x021b, B:57:0x0155, B:70:0x0198, B:71:0x019a, B:88:0x01fc, B:91:0x020b, B:74:0x01a1, B:75:0x01a9, B:76:0x01b1, B:77:0x01b9, B:78:0x01c1, B:79:0x01c9, B:80:0x01d0, B:81:0x01d7, B:82:0x01de, B:83:0x01e4, B:84:0x01ea, B:86:0x01f3, B:65:0x0179, B:66:0x0180, B:67:0x0186, B:68:0x018c, B:69:0x0192, B:26:0x0082, B:30:0x00a9, B:36:0x00c5, B:39:0x00d0, B:45:0x00ed, B:43:0x00e5, B:11:0x004b), top: B:299:0x0014, inners: #0, #1, #3 }] */
    /* JADX WARN: Code duplicated, block: B:186:0x04d7  */
    /* JADX WARN: Code duplicated, block: B:187:0x04d9  */
    /* JADX WARN: Code duplicated, block: B:190:0x04f7 A[Catch: Exception -> 0x0767, TryCatch #2 {Exception -> 0x0767, blocks: (B:3:0x0014, B:7:0x002a, B:9:0x0044, B:13:0x0054, B:19:0x0066, B:22:0x0071, B:27:0x0088, B:46:0x0119, B:48:0x012e, B:50:0x0138, B:56:0x0149, B:93:0x0218, B:96:0x0224, B:101:0x023b, B:106:0x0255, B:117:0x0390, B:126:0x03a6, B:129:0x03b2, B:131:0x03bd, B:130:0x03b8, B:137:0x03ef, B:144:0x0402, B:146:0x0413, B:149:0x041f, B:151:0x042a, B:150:0x0425, B:157:0x045c, B:159:0x0467, B:164:0x0476, B:166:0x0483, B:168:0x048e, B:173:0x049d, B:175:0x04aa, B:177:0x04b5, B:183:0x04c6, B:194:0x0534, B:204:0x054b, B:207:0x0557, B:209:0x0562, B:208:0x055d, B:215:0x0594, B:217:0x059f, B:222:0x05ae, B:224:0x05bb, B:226:0x05c5, B:228:0x05d6, B:234:0x05e6, B:239:0x061c, B:241:0x062e, B:243:0x0643, B:244:0x0658, B:250:0x066e, B:251:0x0679, B:253:0x068b, B:254:0x068e, B:257:0x069f, B:258:0x06a5, B:260:0x06a9, B:262:0x06b1, B:264:0x06bb, B:266:0x06c3, B:267:0x06c9, B:268:0x06cf, B:269:0x06d5, B:271:0x06dc, B:273:0x06e6, B:274:0x06eb, B:276:0x06ff, B:278:0x0710, B:281:0x071c, B:283:0x072e, B:285:0x073d, B:286:0x0741, B:287:0x0746, B:289:0x0755, B:290:0x075a, B:279:0x0714, B:235:0x05f2, B:237:0x0604, B:238:0x0610, B:225:0x05be, B:216:0x0598, B:210:0x056b, B:211:0x056e, B:213:0x058b, B:198:0x053d, B:184:0x04d2, B:188:0x04da, B:190:0x04f7, B:191:0x0517, B:176:0x04ae, B:167:0x0487, B:158:0x0460, B:152:0x0433, B:153:0x0436, B:155:0x0453, B:141:0x03f8, B:132:0x03c6, B:133:0x03c9, B:135:0x03e6, B:120:0x0397, B:107:0x026a, B:110:0x0281, B:112:0x02dc, B:114:0x0336, B:94:0x021b, B:57:0x0155, B:70:0x0198, B:71:0x019a, B:88:0x01fc, B:91:0x020b, B:74:0x01a1, B:75:0x01a9, B:76:0x01b1, B:77:0x01b9, B:78:0x01c1, B:79:0x01c9, B:80:0x01d0, B:81:0x01d7, B:82:0x01de, B:83:0x01e4, B:84:0x01ea, B:86:0x01f3, B:65:0x0179, B:66:0x0180, B:67:0x0186, B:68:0x018c, B:69:0x0192, B:26:0x0082, B:30:0x00a9, B:36:0x00c5, B:39:0x00d0, B:45:0x00ed, B:43:0x00e5, B:11:0x004b), top: B:299:0x0014, inners: #0, #1, #3 }] */
    /* JADX WARN: Code duplicated, block: B:191:0x0517 A[Catch: Exception -> 0x0767, TryCatch #2 {Exception -> 0x0767, blocks: (B:3:0x0014, B:7:0x002a, B:9:0x0044, B:13:0x0054, B:19:0x0066, B:22:0x0071, B:27:0x0088, B:46:0x0119, B:48:0x012e, B:50:0x0138, B:56:0x0149, B:93:0x0218, B:96:0x0224, B:101:0x023b, B:106:0x0255, B:117:0x0390, B:126:0x03a6, B:129:0x03b2, B:131:0x03bd, B:130:0x03b8, B:137:0x03ef, B:144:0x0402, B:146:0x0413, B:149:0x041f, B:151:0x042a, B:150:0x0425, B:157:0x045c, B:159:0x0467, B:164:0x0476, B:166:0x0483, B:168:0x048e, B:173:0x049d, B:175:0x04aa, B:177:0x04b5, B:183:0x04c6, B:194:0x0534, B:204:0x054b, B:207:0x0557, B:209:0x0562, B:208:0x055d, B:215:0x0594, B:217:0x059f, B:222:0x05ae, B:224:0x05bb, B:226:0x05c5, B:228:0x05d6, B:234:0x05e6, B:239:0x061c, B:241:0x062e, B:243:0x0643, B:244:0x0658, B:250:0x066e, B:251:0x0679, B:253:0x068b, B:254:0x068e, B:257:0x069f, B:258:0x06a5, B:260:0x06a9, B:262:0x06b1, B:264:0x06bb, B:266:0x06c3, B:267:0x06c9, B:268:0x06cf, B:269:0x06d5, B:271:0x06dc, B:273:0x06e6, B:274:0x06eb, B:276:0x06ff, B:278:0x0710, B:281:0x071c, B:283:0x072e, B:285:0x073d, B:286:0x0741, B:287:0x0746, B:289:0x0755, B:290:0x075a, B:279:0x0714, B:235:0x05f2, B:237:0x0604, B:238:0x0610, B:225:0x05be, B:216:0x0598, B:210:0x056b, B:211:0x056e, B:213:0x058b, B:198:0x053d, B:184:0x04d2, B:188:0x04da, B:190:0x04f7, B:191:0x0517, B:176:0x04ae, B:167:0x0487, B:158:0x0460, B:152:0x0433, B:153:0x0436, B:155:0x0453, B:141:0x03f8, B:132:0x03c6, B:133:0x03c9, B:135:0x03e6, B:120:0x0397, B:107:0x026a, B:110:0x0281, B:112:0x02dc, B:114:0x0336, B:94:0x021b, B:57:0x0155, B:70:0x0198, B:71:0x019a, B:88:0x01fc, B:91:0x020b, B:74:0x01a1, B:75:0x01a9, B:76:0x01b1, B:77:0x01b9, B:78:0x01c1, B:79:0x01c9, B:80:0x01d0, B:81:0x01d7, B:82:0x01de, B:83:0x01e4, B:84:0x01ea, B:86:0x01f3, B:65:0x0179, B:66:0x0180, B:67:0x0186, B:68:0x018c, B:69:0x0192, B:26:0x0082, B:30:0x00a9, B:36:0x00c5, B:39:0x00d0, B:45:0x00ed, B:43:0x00e5, B:11:0x004b), top: B:299:0x0014, inners: #0, #1, #3 }] */
    /* JADX WARN: Code duplicated, block: B:194:0x0534 A[Catch: Exception -> 0x0767, TryCatch #2 {Exception -> 0x0767, blocks: (B:3:0x0014, B:7:0x002a, B:9:0x0044, B:13:0x0054, B:19:0x0066, B:22:0x0071, B:27:0x0088, B:46:0x0119, B:48:0x012e, B:50:0x0138, B:56:0x0149, B:93:0x0218, B:96:0x0224, B:101:0x023b, B:106:0x0255, B:117:0x0390, B:126:0x03a6, B:129:0x03b2, B:131:0x03bd, B:130:0x03b8, B:137:0x03ef, B:144:0x0402, B:146:0x0413, B:149:0x041f, B:151:0x042a, B:150:0x0425, B:157:0x045c, B:159:0x0467, B:164:0x0476, B:166:0x0483, B:168:0x048e, B:173:0x049d, B:175:0x04aa, B:177:0x04b5, B:183:0x04c6, B:194:0x0534, B:204:0x054b, B:207:0x0557, B:209:0x0562, B:208:0x055d, B:215:0x0594, B:217:0x059f, B:222:0x05ae, B:224:0x05bb, B:226:0x05c5, B:228:0x05d6, B:234:0x05e6, B:239:0x061c, B:241:0x062e, B:243:0x0643, B:244:0x0658, B:250:0x066e, B:251:0x0679, B:253:0x068b, B:254:0x068e, B:257:0x069f, B:258:0x06a5, B:260:0x06a9, B:262:0x06b1, B:264:0x06bb, B:266:0x06c3, B:267:0x06c9, B:268:0x06cf, B:269:0x06d5, B:271:0x06dc, B:273:0x06e6, B:274:0x06eb, B:276:0x06ff, B:278:0x0710, B:281:0x071c, B:283:0x072e, B:285:0x073d, B:286:0x0741, B:287:0x0746, B:289:0x0755, B:290:0x075a, B:279:0x0714, B:235:0x05f2, B:237:0x0604, B:238:0x0610, B:225:0x05be, B:216:0x0598, B:210:0x056b, B:211:0x056e, B:213:0x058b, B:198:0x053d, B:184:0x04d2, B:188:0x04da, B:190:0x04f7, B:191:0x0517, B:176:0x04ae, B:167:0x0487, B:158:0x0460, B:152:0x0433, B:153:0x0436, B:155:0x0453, B:141:0x03f8, B:132:0x03c6, B:133:0x03c9, B:135:0x03e6, B:120:0x0397, B:107:0x026a, B:110:0x0281, B:112:0x02dc, B:114:0x0336, B:94:0x021b, B:57:0x0155, B:70:0x0198, B:71:0x019a, B:88:0x01fc, B:91:0x020b, B:74:0x01a1, B:75:0x01a9, B:76:0x01b1, B:77:0x01b9, B:78:0x01c1, B:79:0x01c9, B:80:0x01d0, B:81:0x01d7, B:82:0x01de, B:83:0x01e4, B:84:0x01ea, B:86:0x01f3, B:65:0x0179, B:66:0x0180, B:67:0x0186, B:68:0x018c, B:69:0x0192, B:26:0x0082, B:30:0x00a9, B:36:0x00c5, B:39:0x00d0, B:45:0x00ed, B:43:0x00e5, B:11:0x004b), top: B:299:0x0014, inners: #0, #1, #3 }] */
    /* JADX WARN: Code duplicated, block: B:196:0x053a  */
    /* JADX WARN: Code duplicated, block: B:197:0x053b  */
    /* JADX WARN: Code duplicated, block: B:198:0x053d A[Catch: Exception -> 0x0767, TryCatch #2 {Exception -> 0x0767, blocks: (B:3:0x0014, B:7:0x002a, B:9:0x0044, B:13:0x0054, B:19:0x0066, B:22:0x0071, B:27:0x0088, B:46:0x0119, B:48:0x012e, B:50:0x0138, B:56:0x0149, B:93:0x0218, B:96:0x0224, B:101:0x023b, B:106:0x0255, B:117:0x0390, B:126:0x03a6, B:129:0x03b2, B:131:0x03bd, B:130:0x03b8, B:137:0x03ef, B:144:0x0402, B:146:0x0413, B:149:0x041f, B:151:0x042a, B:150:0x0425, B:157:0x045c, B:159:0x0467, B:164:0x0476, B:166:0x0483, B:168:0x048e, B:173:0x049d, B:175:0x04aa, B:177:0x04b5, B:183:0x04c6, B:194:0x0534, B:204:0x054b, B:207:0x0557, B:209:0x0562, B:208:0x055d, B:215:0x0594, B:217:0x059f, B:222:0x05ae, B:224:0x05bb, B:226:0x05c5, B:228:0x05d6, B:234:0x05e6, B:239:0x061c, B:241:0x062e, B:243:0x0643, B:244:0x0658, B:250:0x066e, B:251:0x0679, B:253:0x068b, B:254:0x068e, B:257:0x069f, B:258:0x06a5, B:260:0x06a9, B:262:0x06b1, B:264:0x06bb, B:266:0x06c3, B:267:0x06c9, B:268:0x06cf, B:269:0x06d5, B:271:0x06dc, B:273:0x06e6, B:274:0x06eb, B:276:0x06ff, B:278:0x0710, B:281:0x071c, B:283:0x072e, B:285:0x073d, B:286:0x0741, B:287:0x0746, B:289:0x0755, B:290:0x075a, B:279:0x0714, B:235:0x05f2, B:237:0x0604, B:238:0x0610, B:225:0x05be, B:216:0x0598, B:210:0x056b, B:211:0x056e, B:213:0x058b, B:198:0x053d, B:184:0x04d2, B:188:0x04da, B:190:0x04f7, B:191:0x0517, B:176:0x04ae, B:167:0x0487, B:158:0x0460, B:152:0x0433, B:153:0x0436, B:155:0x0453, B:141:0x03f8, B:132:0x03c6, B:133:0x03c9, B:135:0x03e6, B:120:0x0397, B:107:0x026a, B:110:0x0281, B:112:0x02dc, B:114:0x0336, B:94:0x021b, B:57:0x0155, B:70:0x0198, B:71:0x019a, B:88:0x01fc, B:91:0x020b, B:74:0x01a1, B:75:0x01a9, B:76:0x01b1, B:77:0x01b9, B:78:0x01c1, B:79:0x01c9, B:80:0x01d0, B:81:0x01d7, B:82:0x01de, B:83:0x01e4, B:84:0x01ea, B:86:0x01f3, B:65:0x0179, B:66:0x0180, B:67:0x0186, B:68:0x018c, B:69:0x0192, B:26:0x0082, B:30:0x00a9, B:36:0x00c5, B:39:0x00d0, B:45:0x00ed, B:43:0x00e5, B:11:0x004b), top: B:299:0x0014, inners: #0, #1, #3 }] */
    /* JADX WARN: Code duplicated, block: B:204:0x054b A[Catch: Exception -> 0x0767, TryCatch #2 {Exception -> 0x0767, blocks: (B:3:0x0014, B:7:0x002a, B:9:0x0044, B:13:0x0054, B:19:0x0066, B:22:0x0071, B:27:0x0088, B:46:0x0119, B:48:0x012e, B:50:0x0138, B:56:0x0149, B:93:0x0218, B:96:0x0224, B:101:0x023b, B:106:0x0255, B:117:0x0390, B:126:0x03a6, B:129:0x03b2, B:131:0x03bd, B:130:0x03b8, B:137:0x03ef, B:144:0x0402, B:146:0x0413, B:149:0x041f, B:151:0x042a, B:150:0x0425, B:157:0x045c, B:159:0x0467, B:164:0x0476, B:166:0x0483, B:168:0x048e, B:173:0x049d, B:175:0x04aa, B:177:0x04b5, B:183:0x04c6, B:194:0x0534, B:204:0x054b, B:207:0x0557, B:209:0x0562, B:208:0x055d, B:215:0x0594, B:217:0x059f, B:222:0x05ae, B:224:0x05bb, B:226:0x05c5, B:228:0x05d6, B:234:0x05e6, B:239:0x061c, B:241:0x062e, B:243:0x0643, B:244:0x0658, B:250:0x066e, B:251:0x0679, B:253:0x068b, B:254:0x068e, B:257:0x069f, B:258:0x06a5, B:260:0x06a9, B:262:0x06b1, B:264:0x06bb, B:266:0x06c3, B:267:0x06c9, B:268:0x06cf, B:269:0x06d5, B:271:0x06dc, B:273:0x06e6, B:274:0x06eb, B:276:0x06ff, B:278:0x0710, B:281:0x071c, B:283:0x072e, B:285:0x073d, B:286:0x0741, B:287:0x0746, B:289:0x0755, B:290:0x075a, B:279:0x0714, B:235:0x05f2, B:237:0x0604, B:238:0x0610, B:225:0x05be, B:216:0x0598, B:210:0x056b, B:211:0x056e, B:213:0x058b, B:198:0x053d, B:184:0x04d2, B:188:0x04da, B:190:0x04f7, B:191:0x0517, B:176:0x04ae, B:167:0x0487, B:158:0x0460, B:152:0x0433, B:153:0x0436, B:155:0x0453, B:141:0x03f8, B:132:0x03c6, B:133:0x03c9, B:135:0x03e6, B:120:0x0397, B:107:0x026a, B:110:0x0281, B:112:0x02dc, B:114:0x0336, B:94:0x021b, B:57:0x0155, B:70:0x0198, B:71:0x019a, B:88:0x01fc, B:91:0x020b, B:74:0x01a1, B:75:0x01a9, B:76:0x01b1, B:77:0x01b9, B:78:0x01c1, B:79:0x01c9, B:80:0x01d0, B:81:0x01d7, B:82:0x01de, B:83:0x01e4, B:84:0x01ea, B:86:0x01f3, B:65:0x0179, B:66:0x0180, B:67:0x0186, B:68:0x018c, B:69:0x0192, B:26:0x0082, B:30:0x00a9, B:36:0x00c5, B:39:0x00d0, B:45:0x00ed, B:43:0x00e5, B:11:0x004b), top: B:299:0x0014, inners: #0, #1, #3 }] */
    /* JADX WARN: Code duplicated, block: B:206:0x0555 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:207:0x0557 A[Catch: Exception -> 0x0767, TryCatch #2 {Exception -> 0x0767, blocks: (B:3:0x0014, B:7:0x002a, B:9:0x0044, B:13:0x0054, B:19:0x0066, B:22:0x0071, B:27:0x0088, B:46:0x0119, B:48:0x012e, B:50:0x0138, B:56:0x0149, B:93:0x0218, B:96:0x0224, B:101:0x023b, B:106:0x0255, B:117:0x0390, B:126:0x03a6, B:129:0x03b2, B:131:0x03bd, B:130:0x03b8, B:137:0x03ef, B:144:0x0402, B:146:0x0413, B:149:0x041f, B:151:0x042a, B:150:0x0425, B:157:0x045c, B:159:0x0467, B:164:0x0476, B:166:0x0483, B:168:0x048e, B:173:0x049d, B:175:0x04aa, B:177:0x04b5, B:183:0x04c6, B:194:0x0534, B:204:0x054b, B:207:0x0557, B:209:0x0562, B:208:0x055d, B:215:0x0594, B:217:0x059f, B:222:0x05ae, B:224:0x05bb, B:226:0x05c5, B:228:0x05d6, B:234:0x05e6, B:239:0x061c, B:241:0x062e, B:243:0x0643, B:244:0x0658, B:250:0x066e, B:251:0x0679, B:253:0x068b, B:254:0x068e, B:257:0x069f, B:258:0x06a5, B:260:0x06a9, B:262:0x06b1, B:264:0x06bb, B:266:0x06c3, B:267:0x06c9, B:268:0x06cf, B:269:0x06d5, B:271:0x06dc, B:273:0x06e6, B:274:0x06eb, B:276:0x06ff, B:278:0x0710, B:281:0x071c, B:283:0x072e, B:285:0x073d, B:286:0x0741, B:287:0x0746, B:289:0x0755, B:290:0x075a, B:279:0x0714, B:235:0x05f2, B:237:0x0604, B:238:0x0610, B:225:0x05be, B:216:0x0598, B:210:0x056b, B:211:0x056e, B:213:0x058b, B:198:0x053d, B:184:0x04d2, B:188:0x04da, B:190:0x04f7, B:191:0x0517, B:176:0x04ae, B:167:0x0487, B:158:0x0460, B:152:0x0433, B:153:0x0436, B:155:0x0453, B:141:0x03f8, B:132:0x03c6, B:133:0x03c9, B:135:0x03e6, B:120:0x0397, B:107:0x026a, B:110:0x0281, B:112:0x02dc, B:114:0x0336, B:94:0x021b, B:57:0x0155, B:70:0x0198, B:71:0x019a, B:88:0x01fc, B:91:0x020b, B:74:0x01a1, B:75:0x01a9, B:76:0x01b1, B:77:0x01b9, B:78:0x01c1, B:79:0x01c9, B:80:0x01d0, B:81:0x01d7, B:82:0x01de, B:83:0x01e4, B:84:0x01ea, B:86:0x01f3, B:65:0x0179, B:66:0x0180, B:67:0x0186, B:68:0x018c, B:69:0x0192, B:26:0x0082, B:30:0x00a9, B:36:0x00c5, B:39:0x00d0, B:45:0x00ed, B:43:0x00e5, B:11:0x004b), top: B:299:0x0014, inners: #0, #1, #3 }] */
    /* JADX WARN: Code duplicated, block: B:208:0x055d A[Catch: Exception -> 0x0767, TryCatch #2 {Exception -> 0x0767, blocks: (B:3:0x0014, B:7:0x002a, B:9:0x0044, B:13:0x0054, B:19:0x0066, B:22:0x0071, B:27:0x0088, B:46:0x0119, B:48:0x012e, B:50:0x0138, B:56:0x0149, B:93:0x0218, B:96:0x0224, B:101:0x023b, B:106:0x0255, B:117:0x0390, B:126:0x03a6, B:129:0x03b2, B:131:0x03bd, B:130:0x03b8, B:137:0x03ef, B:144:0x0402, B:146:0x0413, B:149:0x041f, B:151:0x042a, B:150:0x0425, B:157:0x045c, B:159:0x0467, B:164:0x0476, B:166:0x0483, B:168:0x048e, B:173:0x049d, B:175:0x04aa, B:177:0x04b5, B:183:0x04c6, B:194:0x0534, B:204:0x054b, B:207:0x0557, B:209:0x0562, B:208:0x055d, B:215:0x0594, B:217:0x059f, B:222:0x05ae, B:224:0x05bb, B:226:0x05c5, B:228:0x05d6, B:234:0x05e6, B:239:0x061c, B:241:0x062e, B:243:0x0643, B:244:0x0658, B:250:0x066e, B:251:0x0679, B:253:0x068b, B:254:0x068e, B:257:0x069f, B:258:0x06a5, B:260:0x06a9, B:262:0x06b1, B:264:0x06bb, B:266:0x06c3, B:267:0x06c9, B:268:0x06cf, B:269:0x06d5, B:271:0x06dc, B:273:0x06e6, B:274:0x06eb, B:276:0x06ff, B:278:0x0710, B:281:0x071c, B:283:0x072e, B:285:0x073d, B:286:0x0741, B:287:0x0746, B:289:0x0755, B:290:0x075a, B:279:0x0714, B:235:0x05f2, B:237:0x0604, B:238:0x0610, B:225:0x05be, B:216:0x0598, B:210:0x056b, B:211:0x056e, B:213:0x058b, B:198:0x053d, B:184:0x04d2, B:188:0x04da, B:190:0x04f7, B:191:0x0517, B:176:0x04ae, B:167:0x0487, B:158:0x0460, B:152:0x0433, B:153:0x0436, B:155:0x0453, B:141:0x03f8, B:132:0x03c6, B:133:0x03c9, B:135:0x03e6, B:120:0x0397, B:107:0x026a, B:110:0x0281, B:112:0x02dc, B:114:0x0336, B:94:0x021b, B:57:0x0155, B:70:0x0198, B:71:0x019a, B:88:0x01fc, B:91:0x020b, B:74:0x01a1, B:75:0x01a9, B:76:0x01b1, B:77:0x01b9, B:78:0x01c1, B:79:0x01c9, B:80:0x01d0, B:81:0x01d7, B:82:0x01de, B:83:0x01e4, B:84:0x01ea, B:86:0x01f3, B:65:0x0179, B:66:0x0180, B:67:0x0186, B:68:0x018c, B:69:0x0192, B:26:0x0082, B:30:0x00a9, B:36:0x00c5, B:39:0x00d0, B:45:0x00ed, B:43:0x00e5, B:11:0x004b), top: B:299:0x0014, inners: #0, #1, #3 }] */
    /* JADX WARN: Code duplicated, block: B:210:0x056b A[Catch: Exception -> 0x0767, TRY_LEAVE, TryCatch #2 {Exception -> 0x0767, blocks: (B:3:0x0014, B:7:0x002a, B:9:0x0044, B:13:0x0054, B:19:0x0066, B:22:0x0071, B:27:0x0088, B:46:0x0119, B:48:0x012e, B:50:0x0138, B:56:0x0149, B:93:0x0218, B:96:0x0224, B:101:0x023b, B:106:0x0255, B:117:0x0390, B:126:0x03a6, B:129:0x03b2, B:131:0x03bd, B:130:0x03b8, B:137:0x03ef, B:144:0x0402, B:146:0x0413, B:149:0x041f, B:151:0x042a, B:150:0x0425, B:157:0x045c, B:159:0x0467, B:164:0x0476, B:166:0x0483, B:168:0x048e, B:173:0x049d, B:175:0x04aa, B:177:0x04b5, B:183:0x04c6, B:194:0x0534, B:204:0x054b, B:207:0x0557, B:209:0x0562, B:208:0x055d, B:215:0x0594, B:217:0x059f, B:222:0x05ae, B:224:0x05bb, B:226:0x05c5, B:228:0x05d6, B:234:0x05e6, B:239:0x061c, B:241:0x062e, B:243:0x0643, B:244:0x0658, B:250:0x066e, B:251:0x0679, B:253:0x068b, B:254:0x068e, B:257:0x069f, B:258:0x06a5, B:260:0x06a9, B:262:0x06b1, B:264:0x06bb, B:266:0x06c3, B:267:0x06c9, B:268:0x06cf, B:269:0x06d5, B:271:0x06dc, B:273:0x06e6, B:274:0x06eb, B:276:0x06ff, B:278:0x0710, B:281:0x071c, B:283:0x072e, B:285:0x073d, B:286:0x0741, B:287:0x0746, B:289:0x0755, B:290:0x075a, B:279:0x0714, B:235:0x05f2, B:237:0x0604, B:238:0x0610, B:225:0x05be, B:216:0x0598, B:210:0x056b, B:211:0x056e, B:213:0x058b, B:198:0x053d, B:184:0x04d2, B:188:0x04da, B:190:0x04f7, B:191:0x0517, B:176:0x04ae, B:167:0x0487, B:158:0x0460, B:152:0x0433, B:153:0x0436, B:155:0x0453, B:141:0x03f8, B:132:0x03c6, B:133:0x03c9, B:135:0x03e6, B:120:0x0397, B:107:0x026a, B:110:0x0281, B:112:0x02dc, B:114:0x0336, B:94:0x021b, B:57:0x0155, B:70:0x0198, B:71:0x019a, B:88:0x01fc, B:91:0x020b, B:74:0x01a1, B:75:0x01a9, B:76:0x01b1, B:77:0x01b9, B:78:0x01c1, B:79:0x01c9, B:80:0x01d0, B:81:0x01d7, B:82:0x01de, B:83:0x01e4, B:84:0x01ea, B:86:0x01f3, B:65:0x0179, B:66:0x0180, B:67:0x0186, B:68:0x018c, B:69:0x0192, B:26:0x0082, B:30:0x00a9, B:36:0x00c5, B:39:0x00d0, B:45:0x00ed, B:43:0x00e5, B:11:0x004b), top: B:299:0x0014, inners: #0, #1, #3 }] */
    /* JADX WARN: Code duplicated, block: B:215:0x0594 A[Catch: Exception -> 0x0767, TryCatch #2 {Exception -> 0x0767, blocks: (B:3:0x0014, B:7:0x002a, B:9:0x0044, B:13:0x0054, B:19:0x0066, B:22:0x0071, B:27:0x0088, B:46:0x0119, B:48:0x012e, B:50:0x0138, B:56:0x0149, B:93:0x0218, B:96:0x0224, B:101:0x023b, B:106:0x0255, B:117:0x0390, B:126:0x03a6, B:129:0x03b2, B:131:0x03bd, B:130:0x03b8, B:137:0x03ef, B:144:0x0402, B:146:0x0413, B:149:0x041f, B:151:0x042a, B:150:0x0425, B:157:0x045c, B:159:0x0467, B:164:0x0476, B:166:0x0483, B:168:0x048e, B:173:0x049d, B:175:0x04aa, B:177:0x04b5, B:183:0x04c6, B:194:0x0534, B:204:0x054b, B:207:0x0557, B:209:0x0562, B:208:0x055d, B:215:0x0594, B:217:0x059f, B:222:0x05ae, B:224:0x05bb, B:226:0x05c5, B:228:0x05d6, B:234:0x05e6, B:239:0x061c, B:241:0x062e, B:243:0x0643, B:244:0x0658, B:250:0x066e, B:251:0x0679, B:253:0x068b, B:254:0x068e, B:257:0x069f, B:258:0x06a5, B:260:0x06a9, B:262:0x06b1, B:264:0x06bb, B:266:0x06c3, B:267:0x06c9, B:268:0x06cf, B:269:0x06d5, B:271:0x06dc, B:273:0x06e6, B:274:0x06eb, B:276:0x06ff, B:278:0x0710, B:281:0x071c, B:283:0x072e, B:285:0x073d, B:286:0x0741, B:287:0x0746, B:289:0x0755, B:290:0x075a, B:279:0x0714, B:235:0x05f2, B:237:0x0604, B:238:0x0610, B:225:0x05be, B:216:0x0598, B:210:0x056b, B:211:0x056e, B:213:0x058b, B:198:0x053d, B:184:0x04d2, B:188:0x04da, B:190:0x04f7, B:191:0x0517, B:176:0x04ae, B:167:0x0487, B:158:0x0460, B:152:0x0433, B:153:0x0436, B:155:0x0453, B:141:0x03f8, B:132:0x03c6, B:133:0x03c9, B:135:0x03e6, B:120:0x0397, B:107:0x026a, B:110:0x0281, B:112:0x02dc, B:114:0x0336, B:94:0x021b, B:57:0x0155, B:70:0x0198, B:71:0x019a, B:88:0x01fc, B:91:0x020b, B:74:0x01a1, B:75:0x01a9, B:76:0x01b1, B:77:0x01b9, B:78:0x01c1, B:79:0x01c9, B:80:0x01d0, B:81:0x01d7, B:82:0x01de, B:83:0x01e4, B:84:0x01ea, B:86:0x01f3, B:65:0x0179, B:66:0x0180, B:67:0x0186, B:68:0x018c, B:69:0x0192, B:26:0x0082, B:30:0x00a9, B:36:0x00c5, B:39:0x00d0, B:45:0x00ed, B:43:0x00e5, B:11:0x004b), top: B:299:0x0014, inners: #0, #1, #3 }] */
    /* JADX WARN: Code duplicated, block: B:216:0x0598 A[Catch: Exception -> 0x0767, TryCatch #2 {Exception -> 0x0767, blocks: (B:3:0x0014, B:7:0x002a, B:9:0x0044, B:13:0x0054, B:19:0x0066, B:22:0x0071, B:27:0x0088, B:46:0x0119, B:48:0x012e, B:50:0x0138, B:56:0x0149, B:93:0x0218, B:96:0x0224, B:101:0x023b, B:106:0x0255, B:117:0x0390, B:126:0x03a6, B:129:0x03b2, B:131:0x03bd, B:130:0x03b8, B:137:0x03ef, B:144:0x0402, B:146:0x0413, B:149:0x041f, B:151:0x042a, B:150:0x0425, B:157:0x045c, B:159:0x0467, B:164:0x0476, B:166:0x0483, B:168:0x048e, B:173:0x049d, B:175:0x04aa, B:177:0x04b5, B:183:0x04c6, B:194:0x0534, B:204:0x054b, B:207:0x0557, B:209:0x0562, B:208:0x055d, B:215:0x0594, B:217:0x059f, B:222:0x05ae, B:224:0x05bb, B:226:0x05c5, B:228:0x05d6, B:234:0x05e6, B:239:0x061c, B:241:0x062e, B:243:0x0643, B:244:0x0658, B:250:0x066e, B:251:0x0679, B:253:0x068b, B:254:0x068e, B:257:0x069f, B:258:0x06a5, B:260:0x06a9, B:262:0x06b1, B:264:0x06bb, B:266:0x06c3, B:267:0x06c9, B:268:0x06cf, B:269:0x06d5, B:271:0x06dc, B:273:0x06e6, B:274:0x06eb, B:276:0x06ff, B:278:0x0710, B:281:0x071c, B:283:0x072e, B:285:0x073d, B:286:0x0741, B:287:0x0746, B:289:0x0755, B:290:0x075a, B:279:0x0714, B:235:0x05f2, B:237:0x0604, B:238:0x0610, B:225:0x05be, B:216:0x0598, B:210:0x056b, B:211:0x056e, B:213:0x058b, B:198:0x053d, B:184:0x04d2, B:188:0x04da, B:190:0x04f7, B:191:0x0517, B:176:0x04ae, B:167:0x0487, B:158:0x0460, B:152:0x0433, B:153:0x0436, B:155:0x0453, B:141:0x03f8, B:132:0x03c6, B:133:0x03c9, B:135:0x03e6, B:120:0x0397, B:107:0x026a, B:110:0x0281, B:112:0x02dc, B:114:0x0336, B:94:0x021b, B:57:0x0155, B:70:0x0198, B:71:0x019a, B:88:0x01fc, B:91:0x020b, B:74:0x01a1, B:75:0x01a9, B:76:0x01b1, B:77:0x01b9, B:78:0x01c1, B:79:0x01c9, B:80:0x01d0, B:81:0x01d7, B:82:0x01de, B:83:0x01e4, B:84:0x01ea, B:86:0x01f3, B:65:0x0179, B:66:0x0180, B:67:0x0186, B:68:0x018c, B:69:0x0192, B:26:0x0082, B:30:0x00a9, B:36:0x00c5, B:39:0x00d0, B:45:0x00ed, B:43:0x00e5, B:11:0x004b), top: B:299:0x0014, inners: #0, #1, #3 }] */
    /* JADX WARN: Code duplicated, block: B:219:0x05a9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:220:0x05ab  */
    /* JADX WARN: Code duplicated, block: B:221:0x05ad  */
    /* JADX WARN: Code duplicated, block: B:224:0x05bb A[Catch: Exception -> 0x0767, TryCatch #2 {Exception -> 0x0767, blocks: (B:3:0x0014, B:7:0x002a, B:9:0x0044, B:13:0x0054, B:19:0x0066, B:22:0x0071, B:27:0x0088, B:46:0x0119, B:48:0x012e, B:50:0x0138, B:56:0x0149, B:93:0x0218, B:96:0x0224, B:101:0x023b, B:106:0x0255, B:117:0x0390, B:126:0x03a6, B:129:0x03b2, B:131:0x03bd, B:130:0x03b8, B:137:0x03ef, B:144:0x0402, B:146:0x0413, B:149:0x041f, B:151:0x042a, B:150:0x0425, B:157:0x045c, B:159:0x0467, B:164:0x0476, B:166:0x0483, B:168:0x048e, B:173:0x049d, B:175:0x04aa, B:177:0x04b5, B:183:0x04c6, B:194:0x0534, B:204:0x054b, B:207:0x0557, B:209:0x0562, B:208:0x055d, B:215:0x0594, B:217:0x059f, B:222:0x05ae, B:224:0x05bb, B:226:0x05c5, B:228:0x05d6, B:234:0x05e6, B:239:0x061c, B:241:0x062e, B:243:0x0643, B:244:0x0658, B:250:0x066e, B:251:0x0679, B:253:0x068b, B:254:0x068e, B:257:0x069f, B:258:0x06a5, B:260:0x06a9, B:262:0x06b1, B:264:0x06bb, B:266:0x06c3, B:267:0x06c9, B:268:0x06cf, B:269:0x06d5, B:271:0x06dc, B:273:0x06e6, B:274:0x06eb, B:276:0x06ff, B:278:0x0710, B:281:0x071c, B:283:0x072e, B:285:0x073d, B:286:0x0741, B:287:0x0746, B:289:0x0755, B:290:0x075a, B:279:0x0714, B:235:0x05f2, B:237:0x0604, B:238:0x0610, B:225:0x05be, B:216:0x0598, B:210:0x056b, B:211:0x056e, B:213:0x058b, B:198:0x053d, B:184:0x04d2, B:188:0x04da, B:190:0x04f7, B:191:0x0517, B:176:0x04ae, B:167:0x0487, B:158:0x0460, B:152:0x0433, B:153:0x0436, B:155:0x0453, B:141:0x03f8, B:132:0x03c6, B:133:0x03c9, B:135:0x03e6, B:120:0x0397, B:107:0x026a, B:110:0x0281, B:112:0x02dc, B:114:0x0336, B:94:0x021b, B:57:0x0155, B:70:0x0198, B:71:0x019a, B:88:0x01fc, B:91:0x020b, B:74:0x01a1, B:75:0x01a9, B:76:0x01b1, B:77:0x01b9, B:78:0x01c1, B:79:0x01c9, B:80:0x01d0, B:81:0x01d7, B:82:0x01de, B:83:0x01e4, B:84:0x01ea, B:86:0x01f3, B:65:0x0179, B:66:0x0180, B:67:0x0186, B:68:0x018c, B:69:0x0192, B:26:0x0082, B:30:0x00a9, B:36:0x00c5, B:39:0x00d0, B:45:0x00ed, B:43:0x00e5, B:11:0x004b), top: B:299:0x0014, inners: #0, #1, #3 }] */
    /* JADX WARN: Code duplicated, block: B:225:0x05be A[Catch: Exception -> 0x0767, TryCatch #2 {Exception -> 0x0767, blocks: (B:3:0x0014, B:7:0x002a, B:9:0x0044, B:13:0x0054, B:19:0x0066, B:22:0x0071, B:27:0x0088, B:46:0x0119, B:48:0x012e, B:50:0x0138, B:56:0x0149, B:93:0x0218, B:96:0x0224, B:101:0x023b, B:106:0x0255, B:117:0x0390, B:126:0x03a6, B:129:0x03b2, B:131:0x03bd, B:130:0x03b8, B:137:0x03ef, B:144:0x0402, B:146:0x0413, B:149:0x041f, B:151:0x042a, B:150:0x0425, B:157:0x045c, B:159:0x0467, B:164:0x0476, B:166:0x0483, B:168:0x048e, B:173:0x049d, B:175:0x04aa, B:177:0x04b5, B:183:0x04c6, B:194:0x0534, B:204:0x054b, B:207:0x0557, B:209:0x0562, B:208:0x055d, B:215:0x0594, B:217:0x059f, B:222:0x05ae, B:224:0x05bb, B:226:0x05c5, B:228:0x05d6, B:234:0x05e6, B:239:0x061c, B:241:0x062e, B:243:0x0643, B:244:0x0658, B:250:0x066e, B:251:0x0679, B:253:0x068b, B:254:0x068e, B:257:0x069f, B:258:0x06a5, B:260:0x06a9, B:262:0x06b1, B:264:0x06bb, B:266:0x06c3, B:267:0x06c9, B:268:0x06cf, B:269:0x06d5, B:271:0x06dc, B:273:0x06e6, B:274:0x06eb, B:276:0x06ff, B:278:0x0710, B:281:0x071c, B:283:0x072e, B:285:0x073d, B:286:0x0741, B:287:0x0746, B:289:0x0755, B:290:0x075a, B:279:0x0714, B:235:0x05f2, B:237:0x0604, B:238:0x0610, B:225:0x05be, B:216:0x0598, B:210:0x056b, B:211:0x056e, B:213:0x058b, B:198:0x053d, B:184:0x04d2, B:188:0x04da, B:190:0x04f7, B:191:0x0517, B:176:0x04ae, B:167:0x0487, B:158:0x0460, B:152:0x0433, B:153:0x0436, B:155:0x0453, B:141:0x03f8, B:132:0x03c6, B:133:0x03c9, B:135:0x03e6, B:120:0x0397, B:107:0x026a, B:110:0x0281, B:112:0x02dc, B:114:0x0336, B:94:0x021b, B:57:0x0155, B:70:0x0198, B:71:0x019a, B:88:0x01fc, B:91:0x020b, B:74:0x01a1, B:75:0x01a9, B:76:0x01b1, B:77:0x01b9, B:78:0x01c1, B:79:0x01c9, B:80:0x01d0, B:81:0x01d7, B:82:0x01de, B:83:0x01e4, B:84:0x01ea, B:86:0x01f3, B:65:0x0179, B:66:0x0180, B:67:0x0186, B:68:0x018c, B:69:0x0192, B:26:0x0082, B:30:0x00a9, B:36:0x00c5, B:39:0x00d0, B:45:0x00ed, B:43:0x00e5, B:11:0x004b), top: B:299:0x0014, inners: #0, #1, #3 }] */
    /* JADX WARN: Code duplicated, block: B:228:0x05d6 A[Catch: Exception -> 0x0767, TryCatch #2 {Exception -> 0x0767, blocks: (B:3:0x0014, B:7:0x002a, B:9:0x0044, B:13:0x0054, B:19:0x0066, B:22:0x0071, B:27:0x0088, B:46:0x0119, B:48:0x012e, B:50:0x0138, B:56:0x0149, B:93:0x0218, B:96:0x0224, B:101:0x023b, B:106:0x0255, B:117:0x0390, B:126:0x03a6, B:129:0x03b2, B:131:0x03bd, B:130:0x03b8, B:137:0x03ef, B:144:0x0402, B:146:0x0413, B:149:0x041f, B:151:0x042a, B:150:0x0425, B:157:0x045c, B:159:0x0467, B:164:0x0476, B:166:0x0483, B:168:0x048e, B:173:0x049d, B:175:0x04aa, B:177:0x04b5, B:183:0x04c6, B:194:0x0534, B:204:0x054b, B:207:0x0557, B:209:0x0562, B:208:0x055d, B:215:0x0594, B:217:0x059f, B:222:0x05ae, B:224:0x05bb, B:226:0x05c5, B:228:0x05d6, B:234:0x05e6, B:239:0x061c, B:241:0x062e, B:243:0x0643, B:244:0x0658, B:250:0x066e, B:251:0x0679, B:253:0x068b, B:254:0x068e, B:257:0x069f, B:258:0x06a5, B:260:0x06a9, B:262:0x06b1, B:264:0x06bb, B:266:0x06c3, B:267:0x06c9, B:268:0x06cf, B:269:0x06d5, B:271:0x06dc, B:273:0x06e6, B:274:0x06eb, B:276:0x06ff, B:278:0x0710, B:281:0x071c, B:283:0x072e, B:285:0x073d, B:286:0x0741, B:287:0x0746, B:289:0x0755, B:290:0x075a, B:279:0x0714, B:235:0x05f2, B:237:0x0604, B:238:0x0610, B:225:0x05be, B:216:0x0598, B:210:0x056b, B:211:0x056e, B:213:0x058b, B:198:0x053d, B:184:0x04d2, B:188:0x04da, B:190:0x04f7, B:191:0x0517, B:176:0x04ae, B:167:0x0487, B:158:0x0460, B:152:0x0433, B:153:0x0436, B:155:0x0453, B:141:0x03f8, B:132:0x03c6, B:133:0x03c9, B:135:0x03e6, B:120:0x0397, B:107:0x026a, B:110:0x0281, B:112:0x02dc, B:114:0x0336, B:94:0x021b, B:57:0x0155, B:70:0x0198, B:71:0x019a, B:88:0x01fc, B:91:0x020b, B:74:0x01a1, B:75:0x01a9, B:76:0x01b1, B:77:0x01b9, B:78:0x01c1, B:79:0x01c9, B:80:0x01d0, B:81:0x01d7, B:82:0x01de, B:83:0x01e4, B:84:0x01ea, B:86:0x01f3, B:65:0x0179, B:66:0x0180, B:67:0x0186, B:68:0x018c, B:69:0x0192, B:26:0x0082, B:30:0x00a9, B:36:0x00c5, B:39:0x00d0, B:45:0x00ed, B:43:0x00e5, B:11:0x004b), top: B:299:0x0014, inners: #0, #1, #3 }] */
    /* JADX WARN: Code duplicated, block: B:230:0x05e0  */
    /* JADX WARN: Code duplicated, block: B:232:0x05e3  */
    /* JADX WARN: Code duplicated, block: B:233:0x05e5  */
    /* JADX WARN: Code duplicated, block: B:235:0x05f2 A[Catch: Exception -> 0x0767, TryCatch #2 {Exception -> 0x0767, blocks: (B:3:0x0014, B:7:0x002a, B:9:0x0044, B:13:0x0054, B:19:0x0066, B:22:0x0071, B:27:0x0088, B:46:0x0119, B:48:0x012e, B:50:0x0138, B:56:0x0149, B:93:0x0218, B:96:0x0224, B:101:0x023b, B:106:0x0255, B:117:0x0390, B:126:0x03a6, B:129:0x03b2, B:131:0x03bd, B:130:0x03b8, B:137:0x03ef, B:144:0x0402, B:146:0x0413, B:149:0x041f, B:151:0x042a, B:150:0x0425, B:157:0x045c, B:159:0x0467, B:164:0x0476, B:166:0x0483, B:168:0x048e, B:173:0x049d, B:175:0x04aa, B:177:0x04b5, B:183:0x04c6, B:194:0x0534, B:204:0x054b, B:207:0x0557, B:209:0x0562, B:208:0x055d, B:215:0x0594, B:217:0x059f, B:222:0x05ae, B:224:0x05bb, B:226:0x05c5, B:228:0x05d6, B:234:0x05e6, B:239:0x061c, B:241:0x062e, B:243:0x0643, B:244:0x0658, B:250:0x066e, B:251:0x0679, B:253:0x068b, B:254:0x068e, B:257:0x069f, B:258:0x06a5, B:260:0x06a9, B:262:0x06b1, B:264:0x06bb, B:266:0x06c3, B:267:0x06c9, B:268:0x06cf, B:269:0x06d5, B:271:0x06dc, B:273:0x06e6, B:274:0x06eb, B:276:0x06ff, B:278:0x0710, B:281:0x071c, B:283:0x072e, B:285:0x073d, B:286:0x0741, B:287:0x0746, B:289:0x0755, B:290:0x075a, B:279:0x0714, B:235:0x05f2, B:237:0x0604, B:238:0x0610, B:225:0x05be, B:216:0x0598, B:210:0x056b, B:211:0x056e, B:213:0x058b, B:198:0x053d, B:184:0x04d2, B:188:0x04da, B:190:0x04f7, B:191:0x0517, B:176:0x04ae, B:167:0x0487, B:158:0x0460, B:152:0x0433, B:153:0x0436, B:155:0x0453, B:141:0x03f8, B:132:0x03c6, B:133:0x03c9, B:135:0x03e6, B:120:0x0397, B:107:0x026a, B:110:0x0281, B:112:0x02dc, B:114:0x0336, B:94:0x021b, B:57:0x0155, B:70:0x0198, B:71:0x019a, B:88:0x01fc, B:91:0x020b, B:74:0x01a1, B:75:0x01a9, B:76:0x01b1, B:77:0x01b9, B:78:0x01c1, B:79:0x01c9, B:80:0x01d0, B:81:0x01d7, B:82:0x01de, B:83:0x01e4, B:84:0x01ea, B:86:0x01f3, B:65:0x0179, B:66:0x0180, B:67:0x0186, B:68:0x018c, B:69:0x0192, B:26:0x0082, B:30:0x00a9, B:36:0x00c5, B:39:0x00d0, B:45:0x00ed, B:43:0x00e5, B:11:0x004b), top: B:299:0x0014, inners: #0, #1, #3 }] */
    /* JADX WARN: Code duplicated, block: B:237:0x0604 A[Catch: Exception -> 0x0767, TryCatch #2 {Exception -> 0x0767, blocks: (B:3:0x0014, B:7:0x002a, B:9:0x0044, B:13:0x0054, B:19:0x0066, B:22:0x0071, B:27:0x0088, B:46:0x0119, B:48:0x012e, B:50:0x0138, B:56:0x0149, B:93:0x0218, B:96:0x0224, B:101:0x023b, B:106:0x0255, B:117:0x0390, B:126:0x03a6, B:129:0x03b2, B:131:0x03bd, B:130:0x03b8, B:137:0x03ef, B:144:0x0402, B:146:0x0413, B:149:0x041f, B:151:0x042a, B:150:0x0425, B:157:0x045c, B:159:0x0467, B:164:0x0476, B:166:0x0483, B:168:0x048e, B:173:0x049d, B:175:0x04aa, B:177:0x04b5, B:183:0x04c6, B:194:0x0534, B:204:0x054b, B:207:0x0557, B:209:0x0562, B:208:0x055d, B:215:0x0594, B:217:0x059f, B:222:0x05ae, B:224:0x05bb, B:226:0x05c5, B:228:0x05d6, B:234:0x05e6, B:239:0x061c, B:241:0x062e, B:243:0x0643, B:244:0x0658, B:250:0x066e, B:251:0x0679, B:253:0x068b, B:254:0x068e, B:257:0x069f, B:258:0x06a5, B:260:0x06a9, B:262:0x06b1, B:264:0x06bb, B:266:0x06c3, B:267:0x06c9, B:268:0x06cf, B:269:0x06d5, B:271:0x06dc, B:273:0x06e6, B:274:0x06eb, B:276:0x06ff, B:278:0x0710, B:281:0x071c, B:283:0x072e, B:285:0x073d, B:286:0x0741, B:287:0x0746, B:289:0x0755, B:290:0x075a, B:279:0x0714, B:235:0x05f2, B:237:0x0604, B:238:0x0610, B:225:0x05be, B:216:0x0598, B:210:0x056b, B:211:0x056e, B:213:0x058b, B:198:0x053d, B:184:0x04d2, B:188:0x04da, B:190:0x04f7, B:191:0x0517, B:176:0x04ae, B:167:0x0487, B:158:0x0460, B:152:0x0433, B:153:0x0436, B:155:0x0453, B:141:0x03f8, B:132:0x03c6, B:133:0x03c9, B:135:0x03e6, B:120:0x0397, B:107:0x026a, B:110:0x0281, B:112:0x02dc, B:114:0x0336, B:94:0x021b, B:57:0x0155, B:70:0x0198, B:71:0x019a, B:88:0x01fc, B:91:0x020b, B:74:0x01a1, B:75:0x01a9, B:76:0x01b1, B:77:0x01b9, B:78:0x01c1, B:79:0x01c9, B:80:0x01d0, B:81:0x01d7, B:82:0x01de, B:83:0x01e4, B:84:0x01ea, B:86:0x01f3, B:65:0x0179, B:66:0x0180, B:67:0x0186, B:68:0x018c, B:69:0x0192, B:26:0x0082, B:30:0x00a9, B:36:0x00c5, B:39:0x00d0, B:45:0x00ed, B:43:0x00e5, B:11:0x004b), top: B:299:0x0014, inners: #0, #1, #3 }] */
    /* JADX WARN: Code duplicated, block: B:238:0x0610 A[Catch: Exception -> 0x0767, TryCatch #2 {Exception -> 0x0767, blocks: (B:3:0x0014, B:7:0x002a, B:9:0x0044, B:13:0x0054, B:19:0x0066, B:22:0x0071, B:27:0x0088, B:46:0x0119, B:48:0x012e, B:50:0x0138, B:56:0x0149, B:93:0x0218, B:96:0x0224, B:101:0x023b, B:106:0x0255, B:117:0x0390, B:126:0x03a6, B:129:0x03b2, B:131:0x03bd, B:130:0x03b8, B:137:0x03ef, B:144:0x0402, B:146:0x0413, B:149:0x041f, B:151:0x042a, B:150:0x0425, B:157:0x045c, B:159:0x0467, B:164:0x0476, B:166:0x0483, B:168:0x048e, B:173:0x049d, B:175:0x04aa, B:177:0x04b5, B:183:0x04c6, B:194:0x0534, B:204:0x054b, B:207:0x0557, B:209:0x0562, B:208:0x055d, B:215:0x0594, B:217:0x059f, B:222:0x05ae, B:224:0x05bb, B:226:0x05c5, B:228:0x05d6, B:234:0x05e6, B:239:0x061c, B:241:0x062e, B:243:0x0643, B:244:0x0658, B:250:0x066e, B:251:0x0679, B:253:0x068b, B:254:0x068e, B:257:0x069f, B:258:0x06a5, B:260:0x06a9, B:262:0x06b1, B:264:0x06bb, B:266:0x06c3, B:267:0x06c9, B:268:0x06cf, B:269:0x06d5, B:271:0x06dc, B:273:0x06e6, B:274:0x06eb, B:276:0x06ff, B:278:0x0710, B:281:0x071c, B:283:0x072e, B:285:0x073d, B:286:0x0741, B:287:0x0746, B:289:0x0755, B:290:0x075a, B:279:0x0714, B:235:0x05f2, B:237:0x0604, B:238:0x0610, B:225:0x05be, B:216:0x0598, B:210:0x056b, B:211:0x056e, B:213:0x058b, B:198:0x053d, B:184:0x04d2, B:188:0x04da, B:190:0x04f7, B:191:0x0517, B:176:0x04ae, B:167:0x0487, B:158:0x0460, B:152:0x0433, B:153:0x0436, B:155:0x0453, B:141:0x03f8, B:132:0x03c6, B:133:0x03c9, B:135:0x03e6, B:120:0x0397, B:107:0x026a, B:110:0x0281, B:112:0x02dc, B:114:0x0336, B:94:0x021b, B:57:0x0155, B:70:0x0198, B:71:0x019a, B:88:0x01fc, B:91:0x020b, B:74:0x01a1, B:75:0x01a9, B:76:0x01b1, B:77:0x01b9, B:78:0x01c1, B:79:0x01c9, B:80:0x01d0, B:81:0x01d7, B:82:0x01de, B:83:0x01e4, B:84:0x01ea, B:86:0x01f3, B:65:0x0179, B:66:0x0180, B:67:0x0186, B:68:0x018c, B:69:0x0192, B:26:0x0082, B:30:0x00a9, B:36:0x00c5, B:39:0x00d0, B:45:0x00ed, B:43:0x00e5, B:11:0x004b), top: B:299:0x0014, inners: #0, #1, #3 }] */
    /* JADX WARN: Code duplicated, block: B:241:0x062e A[Catch: Exception -> 0x0767, TryCatch #2 {Exception -> 0x0767, blocks: (B:3:0x0014, B:7:0x002a, B:9:0x0044, B:13:0x0054, B:19:0x0066, B:22:0x0071, B:27:0x0088, B:46:0x0119, B:48:0x012e, B:50:0x0138, B:56:0x0149, B:93:0x0218, B:96:0x0224, B:101:0x023b, B:106:0x0255, B:117:0x0390, B:126:0x03a6, B:129:0x03b2, B:131:0x03bd, B:130:0x03b8, B:137:0x03ef, B:144:0x0402, B:146:0x0413, B:149:0x041f, B:151:0x042a, B:150:0x0425, B:157:0x045c, B:159:0x0467, B:164:0x0476, B:166:0x0483, B:168:0x048e, B:173:0x049d, B:175:0x04aa, B:177:0x04b5, B:183:0x04c6, B:194:0x0534, B:204:0x054b, B:207:0x0557, B:209:0x0562, B:208:0x055d, B:215:0x0594, B:217:0x059f, B:222:0x05ae, B:224:0x05bb, B:226:0x05c5, B:228:0x05d6, B:234:0x05e6, B:239:0x061c, B:241:0x062e, B:243:0x0643, B:244:0x0658, B:250:0x066e, B:251:0x0679, B:253:0x068b, B:254:0x068e, B:257:0x069f, B:258:0x06a5, B:260:0x06a9, B:262:0x06b1, B:264:0x06bb, B:266:0x06c3, B:267:0x06c9, B:268:0x06cf, B:269:0x06d5, B:271:0x06dc, B:273:0x06e6, B:274:0x06eb, B:276:0x06ff, B:278:0x0710, B:281:0x071c, B:283:0x072e, B:285:0x073d, B:286:0x0741, B:287:0x0746, B:289:0x0755, B:290:0x075a, B:279:0x0714, B:235:0x05f2, B:237:0x0604, B:238:0x0610, B:225:0x05be, B:216:0x0598, B:210:0x056b, B:211:0x056e, B:213:0x058b, B:198:0x053d, B:184:0x04d2, B:188:0x04da, B:190:0x04f7, B:191:0x0517, B:176:0x04ae, B:167:0x0487, B:158:0x0460, B:152:0x0433, B:153:0x0436, B:155:0x0453, B:141:0x03f8, B:132:0x03c6, B:133:0x03c9, B:135:0x03e6, B:120:0x0397, B:107:0x026a, B:110:0x0281, B:112:0x02dc, B:114:0x0336, B:94:0x021b, B:57:0x0155, B:70:0x0198, B:71:0x019a, B:88:0x01fc, B:91:0x020b, B:74:0x01a1, B:75:0x01a9, B:76:0x01b1, B:77:0x01b9, B:78:0x01c1, B:79:0x01c9, B:80:0x01d0, B:81:0x01d7, B:82:0x01de, B:83:0x01e4, B:84:0x01ea, B:86:0x01f3, B:65:0x0179, B:66:0x0180, B:67:0x0186, B:68:0x018c, B:69:0x0192, B:26:0x0082, B:30:0x00a9, B:36:0x00c5, B:39:0x00d0, B:45:0x00ed, B:43:0x00e5, B:11:0x004b), top: B:299:0x0014, inners: #0, #1, #3 }] */
    /* JADX WARN: Code duplicated, block: B:243:0x0643 A[Catch: Exception -> 0x0767, TryCatch #2 {Exception -> 0x0767, blocks: (B:3:0x0014, B:7:0x002a, B:9:0x0044, B:13:0x0054, B:19:0x0066, B:22:0x0071, B:27:0x0088, B:46:0x0119, B:48:0x012e, B:50:0x0138, B:56:0x0149, B:93:0x0218, B:96:0x0224, B:101:0x023b, B:106:0x0255, B:117:0x0390, B:126:0x03a6, B:129:0x03b2, B:131:0x03bd, B:130:0x03b8, B:137:0x03ef, B:144:0x0402, B:146:0x0413, B:149:0x041f, B:151:0x042a, B:150:0x0425, B:157:0x045c, B:159:0x0467, B:164:0x0476, B:166:0x0483, B:168:0x048e, B:173:0x049d, B:175:0x04aa, B:177:0x04b5, B:183:0x04c6, B:194:0x0534, B:204:0x054b, B:207:0x0557, B:209:0x0562, B:208:0x055d, B:215:0x0594, B:217:0x059f, B:222:0x05ae, B:224:0x05bb, B:226:0x05c5, B:228:0x05d6, B:234:0x05e6, B:239:0x061c, B:241:0x062e, B:243:0x0643, B:244:0x0658, B:250:0x066e, B:251:0x0679, B:253:0x068b, B:254:0x068e, B:257:0x069f, B:258:0x06a5, B:260:0x06a9, B:262:0x06b1, B:264:0x06bb, B:266:0x06c3, B:267:0x06c9, B:268:0x06cf, B:269:0x06d5, B:271:0x06dc, B:273:0x06e6, B:274:0x06eb, B:276:0x06ff, B:278:0x0710, B:281:0x071c, B:283:0x072e, B:285:0x073d, B:286:0x0741, B:287:0x0746, B:289:0x0755, B:290:0x075a, B:279:0x0714, B:235:0x05f2, B:237:0x0604, B:238:0x0610, B:225:0x05be, B:216:0x0598, B:210:0x056b, B:211:0x056e, B:213:0x058b, B:198:0x053d, B:184:0x04d2, B:188:0x04da, B:190:0x04f7, B:191:0x0517, B:176:0x04ae, B:167:0x0487, B:158:0x0460, B:152:0x0433, B:153:0x0436, B:155:0x0453, B:141:0x03f8, B:132:0x03c6, B:133:0x03c9, B:135:0x03e6, B:120:0x0397, B:107:0x026a, B:110:0x0281, B:112:0x02dc, B:114:0x0336, B:94:0x021b, B:57:0x0155, B:70:0x0198, B:71:0x019a, B:88:0x01fc, B:91:0x020b, B:74:0x01a1, B:75:0x01a9, B:76:0x01b1, B:77:0x01b9, B:78:0x01c1, B:79:0x01c9, B:80:0x01d0, B:81:0x01d7, B:82:0x01de, B:83:0x01e4, B:84:0x01ea, B:86:0x01f3, B:65:0x0179, B:66:0x0180, B:67:0x0186, B:68:0x018c, B:69:0x0192, B:26:0x0082, B:30:0x00a9, B:36:0x00c5, B:39:0x00d0, B:45:0x00ed, B:43:0x00e5, B:11:0x004b), top: B:299:0x0014, inners: #0, #1, #3 }] */
    /* JADX WARN: Code duplicated, block: B:246:0x0669  */
    /* JADX WARN: Code duplicated, block: B:248:0x066c  */
    /* JADX WARN: Code duplicated, block: B:249:0x066d  */
    /* JADX WARN: Code duplicated, block: B:253:0x068b A[Catch: Exception -> 0x0767, TryCatch #2 {Exception -> 0x0767, blocks: (B:3:0x0014, B:7:0x002a, B:9:0x0044, B:13:0x0054, B:19:0x0066, B:22:0x0071, B:27:0x0088, B:46:0x0119, B:48:0x012e, B:50:0x0138, B:56:0x0149, B:93:0x0218, B:96:0x0224, B:101:0x023b, B:106:0x0255, B:117:0x0390, B:126:0x03a6, B:129:0x03b2, B:131:0x03bd, B:130:0x03b8, B:137:0x03ef, B:144:0x0402, B:146:0x0413, B:149:0x041f, B:151:0x042a, B:150:0x0425, B:157:0x045c, B:159:0x0467, B:164:0x0476, B:166:0x0483, B:168:0x048e, B:173:0x049d, B:175:0x04aa, B:177:0x04b5, B:183:0x04c6, B:194:0x0534, B:204:0x054b, B:207:0x0557, B:209:0x0562, B:208:0x055d, B:215:0x0594, B:217:0x059f, B:222:0x05ae, B:224:0x05bb, B:226:0x05c5, B:228:0x05d6, B:234:0x05e6, B:239:0x061c, B:241:0x062e, B:243:0x0643, B:244:0x0658, B:250:0x066e, B:251:0x0679, B:253:0x068b, B:254:0x068e, B:257:0x069f, B:258:0x06a5, B:260:0x06a9, B:262:0x06b1, B:264:0x06bb, B:266:0x06c3, B:267:0x06c9, B:268:0x06cf, B:269:0x06d5, B:271:0x06dc, B:273:0x06e6, B:274:0x06eb, B:276:0x06ff, B:278:0x0710, B:281:0x071c, B:283:0x072e, B:285:0x073d, B:286:0x0741, B:287:0x0746, B:289:0x0755, B:290:0x075a, B:279:0x0714, B:235:0x05f2, B:237:0x0604, B:238:0x0610, B:225:0x05be, B:216:0x0598, B:210:0x056b, B:211:0x056e, B:213:0x058b, B:198:0x053d, B:184:0x04d2, B:188:0x04da, B:190:0x04f7, B:191:0x0517, B:176:0x04ae, B:167:0x0487, B:158:0x0460, B:152:0x0433, B:153:0x0436, B:155:0x0453, B:141:0x03f8, B:132:0x03c6, B:133:0x03c9, B:135:0x03e6, B:120:0x0397, B:107:0x026a, B:110:0x0281, B:112:0x02dc, B:114:0x0336, B:94:0x021b, B:57:0x0155, B:70:0x0198, B:71:0x019a, B:88:0x01fc, B:91:0x020b, B:74:0x01a1, B:75:0x01a9, B:76:0x01b1, B:77:0x01b9, B:78:0x01c1, B:79:0x01c9, B:80:0x01d0, B:81:0x01d7, B:82:0x01de, B:83:0x01e4, B:84:0x01ea, B:86:0x01f3, B:65:0x0179, B:66:0x0180, B:67:0x0186, B:68:0x018c, B:69:0x0192, B:26:0x0082, B:30:0x00a9, B:36:0x00c5, B:39:0x00d0, B:45:0x00ed, B:43:0x00e5, B:11:0x004b), top: B:299:0x0014, inners: #0, #1, #3 }] */
    /* JADX WARN: Code duplicated, block: B:256:0x069d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:257:0x069f A[Catch: Exception -> 0x0767, TryCatch #2 {Exception -> 0x0767, blocks: (B:3:0x0014, B:7:0x002a, B:9:0x0044, B:13:0x0054, B:19:0x0066, B:22:0x0071, B:27:0x0088, B:46:0x0119, B:48:0x012e, B:50:0x0138, B:56:0x0149, B:93:0x0218, B:96:0x0224, B:101:0x023b, B:106:0x0255, B:117:0x0390, B:126:0x03a6, B:129:0x03b2, B:131:0x03bd, B:130:0x03b8, B:137:0x03ef, B:144:0x0402, B:146:0x0413, B:149:0x041f, B:151:0x042a, B:150:0x0425, B:157:0x045c, B:159:0x0467, B:164:0x0476, B:166:0x0483, B:168:0x048e, B:173:0x049d, B:175:0x04aa, B:177:0x04b5, B:183:0x04c6, B:194:0x0534, B:204:0x054b, B:207:0x0557, B:209:0x0562, B:208:0x055d, B:215:0x0594, B:217:0x059f, B:222:0x05ae, B:224:0x05bb, B:226:0x05c5, B:228:0x05d6, B:234:0x05e6, B:239:0x061c, B:241:0x062e, B:243:0x0643, B:244:0x0658, B:250:0x066e, B:251:0x0679, B:253:0x068b, B:254:0x068e, B:257:0x069f, B:258:0x06a5, B:260:0x06a9, B:262:0x06b1, B:264:0x06bb, B:266:0x06c3, B:267:0x06c9, B:268:0x06cf, B:269:0x06d5, B:271:0x06dc, B:273:0x06e6, B:274:0x06eb, B:276:0x06ff, B:278:0x0710, B:281:0x071c, B:283:0x072e, B:285:0x073d, B:286:0x0741, B:287:0x0746, B:289:0x0755, B:290:0x075a, B:279:0x0714, B:235:0x05f2, B:237:0x0604, B:238:0x0610, B:225:0x05be, B:216:0x0598, B:210:0x056b, B:211:0x056e, B:213:0x058b, B:198:0x053d, B:184:0x04d2, B:188:0x04da, B:190:0x04f7, B:191:0x0517, B:176:0x04ae, B:167:0x0487, B:158:0x0460, B:152:0x0433, B:153:0x0436, B:155:0x0453, B:141:0x03f8, B:132:0x03c6, B:133:0x03c9, B:135:0x03e6, B:120:0x0397, B:107:0x026a, B:110:0x0281, B:112:0x02dc, B:114:0x0336, B:94:0x021b, B:57:0x0155, B:70:0x0198, B:71:0x019a, B:88:0x01fc, B:91:0x020b, B:74:0x01a1, B:75:0x01a9, B:76:0x01b1, B:77:0x01b9, B:78:0x01c1, B:79:0x01c9, B:80:0x01d0, B:81:0x01d7, B:82:0x01de, B:83:0x01e4, B:84:0x01ea, B:86:0x01f3, B:65:0x0179, B:66:0x0180, B:67:0x0186, B:68:0x018c, B:69:0x0192, B:26:0x0082, B:30:0x00a9, B:36:0x00c5, B:39:0x00d0, B:45:0x00ed, B:43:0x00e5, B:11:0x004b), top: B:299:0x0014, inners: #0, #1, #3 }] */
    /* JADX WARN: Code duplicated, block: B:258:0x06a5 A[Catch: Exception -> 0x0767, TryCatch #2 {Exception -> 0x0767, blocks: (B:3:0x0014, B:7:0x002a, B:9:0x0044, B:13:0x0054, B:19:0x0066, B:22:0x0071, B:27:0x0088, B:46:0x0119, B:48:0x012e, B:50:0x0138, B:56:0x0149, B:93:0x0218, B:96:0x0224, B:101:0x023b, B:106:0x0255, B:117:0x0390, B:126:0x03a6, B:129:0x03b2, B:131:0x03bd, B:130:0x03b8, B:137:0x03ef, B:144:0x0402, B:146:0x0413, B:149:0x041f, B:151:0x042a, B:150:0x0425, B:157:0x045c, B:159:0x0467, B:164:0x0476, B:166:0x0483, B:168:0x048e, B:173:0x049d, B:175:0x04aa, B:177:0x04b5, B:183:0x04c6, B:194:0x0534, B:204:0x054b, B:207:0x0557, B:209:0x0562, B:208:0x055d, B:215:0x0594, B:217:0x059f, B:222:0x05ae, B:224:0x05bb, B:226:0x05c5, B:228:0x05d6, B:234:0x05e6, B:239:0x061c, B:241:0x062e, B:243:0x0643, B:244:0x0658, B:250:0x066e, B:251:0x0679, B:253:0x068b, B:254:0x068e, B:257:0x069f, B:258:0x06a5, B:260:0x06a9, B:262:0x06b1, B:264:0x06bb, B:266:0x06c3, B:267:0x06c9, B:268:0x06cf, B:269:0x06d5, B:271:0x06dc, B:273:0x06e6, B:274:0x06eb, B:276:0x06ff, B:278:0x0710, B:281:0x071c, B:283:0x072e, B:285:0x073d, B:286:0x0741, B:287:0x0746, B:289:0x0755, B:290:0x075a, B:279:0x0714, B:235:0x05f2, B:237:0x0604, B:238:0x0610, B:225:0x05be, B:216:0x0598, B:210:0x056b, B:211:0x056e, B:213:0x058b, B:198:0x053d, B:184:0x04d2, B:188:0x04da, B:190:0x04f7, B:191:0x0517, B:176:0x04ae, B:167:0x0487, B:158:0x0460, B:152:0x0433, B:153:0x0436, B:155:0x0453, B:141:0x03f8, B:132:0x03c6, B:133:0x03c9, B:135:0x03e6, B:120:0x0397, B:107:0x026a, B:110:0x0281, B:112:0x02dc, B:114:0x0336, B:94:0x021b, B:57:0x0155, B:70:0x0198, B:71:0x019a, B:88:0x01fc, B:91:0x020b, B:74:0x01a1, B:75:0x01a9, B:76:0x01b1, B:77:0x01b9, B:78:0x01c1, B:79:0x01c9, B:80:0x01d0, B:81:0x01d7, B:82:0x01de, B:83:0x01e4, B:84:0x01ea, B:86:0x01f3, B:65:0x0179, B:66:0x0180, B:67:0x0186, B:68:0x018c, B:69:0x0192, B:26:0x0082, B:30:0x00a9, B:36:0x00c5, B:39:0x00d0, B:45:0x00ed, B:43:0x00e5, B:11:0x004b), top: B:299:0x0014, inners: #0, #1, #3 }] */
    /* JADX WARN: Code duplicated, block: B:260:0x06a9 A[Catch: Exception -> 0x0767, TryCatch #2 {Exception -> 0x0767, blocks: (B:3:0x0014, B:7:0x002a, B:9:0x0044, B:13:0x0054, B:19:0x0066, B:22:0x0071, B:27:0x0088, B:46:0x0119, B:48:0x012e, B:50:0x0138, B:56:0x0149, B:93:0x0218, B:96:0x0224, B:101:0x023b, B:106:0x0255, B:117:0x0390, B:126:0x03a6, B:129:0x03b2, B:131:0x03bd, B:130:0x03b8, B:137:0x03ef, B:144:0x0402, B:146:0x0413, B:149:0x041f, B:151:0x042a, B:150:0x0425, B:157:0x045c, B:159:0x0467, B:164:0x0476, B:166:0x0483, B:168:0x048e, B:173:0x049d, B:175:0x04aa, B:177:0x04b5, B:183:0x04c6, B:194:0x0534, B:204:0x054b, B:207:0x0557, B:209:0x0562, B:208:0x055d, B:215:0x0594, B:217:0x059f, B:222:0x05ae, B:224:0x05bb, B:226:0x05c5, B:228:0x05d6, B:234:0x05e6, B:239:0x061c, B:241:0x062e, B:243:0x0643, B:244:0x0658, B:250:0x066e, B:251:0x0679, B:253:0x068b, B:254:0x068e, B:257:0x069f, B:258:0x06a5, B:260:0x06a9, B:262:0x06b1, B:264:0x06bb, B:266:0x06c3, B:267:0x06c9, B:268:0x06cf, B:269:0x06d5, B:271:0x06dc, B:273:0x06e6, B:274:0x06eb, B:276:0x06ff, B:278:0x0710, B:281:0x071c, B:283:0x072e, B:285:0x073d, B:286:0x0741, B:287:0x0746, B:289:0x0755, B:290:0x075a, B:279:0x0714, B:235:0x05f2, B:237:0x0604, B:238:0x0610, B:225:0x05be, B:216:0x0598, B:210:0x056b, B:211:0x056e, B:213:0x058b, B:198:0x053d, B:184:0x04d2, B:188:0x04da, B:190:0x04f7, B:191:0x0517, B:176:0x04ae, B:167:0x0487, B:158:0x0460, B:152:0x0433, B:153:0x0436, B:155:0x0453, B:141:0x03f8, B:132:0x03c6, B:133:0x03c9, B:135:0x03e6, B:120:0x0397, B:107:0x026a, B:110:0x0281, B:112:0x02dc, B:114:0x0336, B:94:0x021b, B:57:0x0155, B:70:0x0198, B:71:0x019a, B:88:0x01fc, B:91:0x020b, B:74:0x01a1, B:75:0x01a9, B:76:0x01b1, B:77:0x01b9, B:78:0x01c1, B:79:0x01c9, B:80:0x01d0, B:81:0x01d7, B:82:0x01de, B:83:0x01e4, B:84:0x01ea, B:86:0x01f3, B:65:0x0179, B:66:0x0180, B:67:0x0186, B:68:0x018c, B:69:0x0192, B:26:0x0082, B:30:0x00a9, B:36:0x00c5, B:39:0x00d0, B:45:0x00ed, B:43:0x00e5, B:11:0x004b), top: B:299:0x0014, inners: #0, #1, #3 }] */
    /* JADX WARN: Code duplicated, block: B:261:0x06af  */
    /* JADX WARN: Code duplicated, block: B:276:0x06ff A[Catch: Exception -> 0x0767, TryCatch #2 {Exception -> 0x0767, blocks: (B:3:0x0014, B:7:0x002a, B:9:0x0044, B:13:0x0054, B:19:0x0066, B:22:0x0071, B:27:0x0088, B:46:0x0119, B:48:0x012e, B:50:0x0138, B:56:0x0149, B:93:0x0218, B:96:0x0224, B:101:0x023b, B:106:0x0255, B:117:0x0390, B:126:0x03a6, B:129:0x03b2, B:131:0x03bd, B:130:0x03b8, B:137:0x03ef, B:144:0x0402, B:146:0x0413, B:149:0x041f, B:151:0x042a, B:150:0x0425, B:157:0x045c, B:159:0x0467, B:164:0x0476, B:166:0x0483, B:168:0x048e, B:173:0x049d, B:175:0x04aa, B:177:0x04b5, B:183:0x04c6, B:194:0x0534, B:204:0x054b, B:207:0x0557, B:209:0x0562, B:208:0x055d, B:215:0x0594, B:217:0x059f, B:222:0x05ae, B:224:0x05bb, B:226:0x05c5, B:228:0x05d6, B:234:0x05e6, B:239:0x061c, B:241:0x062e, B:243:0x0643, B:244:0x0658, B:250:0x066e, B:251:0x0679, B:253:0x068b, B:254:0x068e, B:257:0x069f, B:258:0x06a5, B:260:0x06a9, B:262:0x06b1, B:264:0x06bb, B:266:0x06c3, B:267:0x06c9, B:268:0x06cf, B:269:0x06d5, B:271:0x06dc, B:273:0x06e6, B:274:0x06eb, B:276:0x06ff, B:278:0x0710, B:281:0x071c, B:283:0x072e, B:285:0x073d, B:286:0x0741, B:287:0x0746, B:289:0x0755, B:290:0x075a, B:279:0x0714, B:235:0x05f2, B:237:0x0604, B:238:0x0610, B:225:0x05be, B:216:0x0598, B:210:0x056b, B:211:0x056e, B:213:0x058b, B:198:0x053d, B:184:0x04d2, B:188:0x04da, B:190:0x04f7, B:191:0x0517, B:176:0x04ae, B:167:0x0487, B:158:0x0460, B:152:0x0433, B:153:0x0436, B:155:0x0453, B:141:0x03f8, B:132:0x03c6, B:133:0x03c9, B:135:0x03e6, B:120:0x0397, B:107:0x026a, B:110:0x0281, B:112:0x02dc, B:114:0x0336, B:94:0x021b, B:57:0x0155, B:70:0x0198, B:71:0x019a, B:88:0x01fc, B:91:0x020b, B:74:0x01a1, B:75:0x01a9, B:76:0x01b1, B:77:0x01b9, B:78:0x01c1, B:79:0x01c9, B:80:0x01d0, B:81:0x01d7, B:82:0x01de, B:83:0x01e4, B:84:0x01ea, B:86:0x01f3, B:65:0x0179, B:66:0x0180, B:67:0x0186, B:68:0x018c, B:69:0x0192, B:26:0x0082, B:30:0x00a9, B:36:0x00c5, B:39:0x00d0, B:45:0x00ed, B:43:0x00e5, B:11:0x004b), top: B:299:0x0014, inners: #0, #1, #3 }] */
    /* JADX WARN: Code duplicated, block: B:278:0x0710 A[Catch: Exception -> 0x0767, TryCatch #2 {Exception -> 0x0767, blocks: (B:3:0x0014, B:7:0x002a, B:9:0x0044, B:13:0x0054, B:19:0x0066, B:22:0x0071, B:27:0x0088, B:46:0x0119, B:48:0x012e, B:50:0x0138, B:56:0x0149, B:93:0x0218, B:96:0x0224, B:101:0x023b, B:106:0x0255, B:117:0x0390, B:126:0x03a6, B:129:0x03b2, B:131:0x03bd, B:130:0x03b8, B:137:0x03ef, B:144:0x0402, B:146:0x0413, B:149:0x041f, B:151:0x042a, B:150:0x0425, B:157:0x045c, B:159:0x0467, B:164:0x0476, B:166:0x0483, B:168:0x048e, B:173:0x049d, B:175:0x04aa, B:177:0x04b5, B:183:0x04c6, B:194:0x0534, B:204:0x054b, B:207:0x0557, B:209:0x0562, B:208:0x055d, B:215:0x0594, B:217:0x059f, B:222:0x05ae, B:224:0x05bb, B:226:0x05c5, B:228:0x05d6, B:234:0x05e6, B:239:0x061c, B:241:0x062e, B:243:0x0643, B:244:0x0658, B:250:0x066e, B:251:0x0679, B:253:0x068b, B:254:0x068e, B:257:0x069f, B:258:0x06a5, B:260:0x06a9, B:262:0x06b1, B:264:0x06bb, B:266:0x06c3, B:267:0x06c9, B:268:0x06cf, B:269:0x06d5, B:271:0x06dc, B:273:0x06e6, B:274:0x06eb, B:276:0x06ff, B:278:0x0710, B:281:0x071c, B:283:0x072e, B:285:0x073d, B:286:0x0741, B:287:0x0746, B:289:0x0755, B:290:0x075a, B:279:0x0714, B:235:0x05f2, B:237:0x0604, B:238:0x0610, B:225:0x05be, B:216:0x0598, B:210:0x056b, B:211:0x056e, B:213:0x058b, B:198:0x053d, B:184:0x04d2, B:188:0x04da, B:190:0x04f7, B:191:0x0517, B:176:0x04ae, B:167:0x0487, B:158:0x0460, B:152:0x0433, B:153:0x0436, B:155:0x0453, B:141:0x03f8, B:132:0x03c6, B:133:0x03c9, B:135:0x03e6, B:120:0x0397, B:107:0x026a, B:110:0x0281, B:112:0x02dc, B:114:0x0336, B:94:0x021b, B:57:0x0155, B:70:0x0198, B:71:0x019a, B:88:0x01fc, B:91:0x020b, B:74:0x01a1, B:75:0x01a9, B:76:0x01b1, B:77:0x01b9, B:78:0x01c1, B:79:0x01c9, B:80:0x01d0, B:81:0x01d7, B:82:0x01de, B:83:0x01e4, B:84:0x01ea, B:86:0x01f3, B:65:0x0179, B:66:0x0180, B:67:0x0186, B:68:0x018c, B:69:0x0192, B:26:0x0082, B:30:0x00a9, B:36:0x00c5, B:39:0x00d0, B:45:0x00ed, B:43:0x00e5, B:11:0x004b), top: B:299:0x0014, inners: #0, #1, #3 }] */
    /* JADX WARN: Code duplicated, block: B:279:0x0714 A[Catch: Exception -> 0x0767, TryCatch #2 {Exception -> 0x0767, blocks: (B:3:0x0014, B:7:0x002a, B:9:0x0044, B:13:0x0054, B:19:0x0066, B:22:0x0071, B:27:0x0088, B:46:0x0119, B:48:0x012e, B:50:0x0138, B:56:0x0149, B:93:0x0218, B:96:0x0224, B:101:0x023b, B:106:0x0255, B:117:0x0390, B:126:0x03a6, B:129:0x03b2, B:131:0x03bd, B:130:0x03b8, B:137:0x03ef, B:144:0x0402, B:146:0x0413, B:149:0x041f, B:151:0x042a, B:150:0x0425, B:157:0x045c, B:159:0x0467, B:164:0x0476, B:166:0x0483, B:168:0x048e, B:173:0x049d, B:175:0x04aa, B:177:0x04b5, B:183:0x04c6, B:194:0x0534, B:204:0x054b, B:207:0x0557, B:209:0x0562, B:208:0x055d, B:215:0x0594, B:217:0x059f, B:222:0x05ae, B:224:0x05bb, B:226:0x05c5, B:228:0x05d6, B:234:0x05e6, B:239:0x061c, B:241:0x062e, B:243:0x0643, B:244:0x0658, B:250:0x066e, B:251:0x0679, B:253:0x068b, B:254:0x068e, B:257:0x069f, B:258:0x06a5, B:260:0x06a9, B:262:0x06b1, B:264:0x06bb, B:266:0x06c3, B:267:0x06c9, B:268:0x06cf, B:269:0x06d5, B:271:0x06dc, B:273:0x06e6, B:274:0x06eb, B:276:0x06ff, B:278:0x0710, B:281:0x071c, B:283:0x072e, B:285:0x073d, B:286:0x0741, B:287:0x0746, B:289:0x0755, B:290:0x075a, B:279:0x0714, B:235:0x05f2, B:237:0x0604, B:238:0x0610, B:225:0x05be, B:216:0x0598, B:210:0x056b, B:211:0x056e, B:213:0x058b, B:198:0x053d, B:184:0x04d2, B:188:0x04da, B:190:0x04f7, B:191:0x0517, B:176:0x04ae, B:167:0x0487, B:158:0x0460, B:152:0x0433, B:153:0x0436, B:155:0x0453, B:141:0x03f8, B:132:0x03c6, B:133:0x03c9, B:135:0x03e6, B:120:0x0397, B:107:0x026a, B:110:0x0281, B:112:0x02dc, B:114:0x0336, B:94:0x021b, B:57:0x0155, B:70:0x0198, B:71:0x019a, B:88:0x01fc, B:91:0x020b, B:74:0x01a1, B:75:0x01a9, B:76:0x01b1, B:77:0x01b9, B:78:0x01c1, B:79:0x01c9, B:80:0x01d0, B:81:0x01d7, B:82:0x01de, B:83:0x01e4, B:84:0x01ea, B:86:0x01f3, B:65:0x0179, B:66:0x0180, B:67:0x0186, B:68:0x018c, B:69:0x0192, B:26:0x0082, B:30:0x00a9, B:36:0x00c5, B:39:0x00d0, B:45:0x00ed, B:43:0x00e5, B:11:0x004b), top: B:299:0x0014, inners: #0, #1, #3 }] */
    /* JADX WARN: Code duplicated, block: B:280:0x071a  */
    /* JADX WARN: Code duplicated, block: B:283:0x072e A[Catch: Exception -> 0x0767, TryCatch #2 {Exception -> 0x0767, blocks: (B:3:0x0014, B:7:0x002a, B:9:0x0044, B:13:0x0054, B:19:0x0066, B:22:0x0071, B:27:0x0088, B:46:0x0119, B:48:0x012e, B:50:0x0138, B:56:0x0149, B:93:0x0218, B:96:0x0224, B:101:0x023b, B:106:0x0255, B:117:0x0390, B:126:0x03a6, B:129:0x03b2, B:131:0x03bd, B:130:0x03b8, B:137:0x03ef, B:144:0x0402, B:146:0x0413, B:149:0x041f, B:151:0x042a, B:150:0x0425, B:157:0x045c, B:159:0x0467, B:164:0x0476, B:166:0x0483, B:168:0x048e, B:173:0x049d, B:175:0x04aa, B:177:0x04b5, B:183:0x04c6, B:194:0x0534, B:204:0x054b, B:207:0x0557, B:209:0x0562, B:208:0x055d, B:215:0x0594, B:217:0x059f, B:222:0x05ae, B:224:0x05bb, B:226:0x05c5, B:228:0x05d6, B:234:0x05e6, B:239:0x061c, B:241:0x062e, B:243:0x0643, B:244:0x0658, B:250:0x066e, B:251:0x0679, B:253:0x068b, B:254:0x068e, B:257:0x069f, B:258:0x06a5, B:260:0x06a9, B:262:0x06b1, B:264:0x06bb, B:266:0x06c3, B:267:0x06c9, B:268:0x06cf, B:269:0x06d5, B:271:0x06dc, B:273:0x06e6, B:274:0x06eb, B:276:0x06ff, B:278:0x0710, B:281:0x071c, B:283:0x072e, B:285:0x073d, B:286:0x0741, B:287:0x0746, B:289:0x0755, B:290:0x075a, B:279:0x0714, B:235:0x05f2, B:237:0x0604, B:238:0x0610, B:225:0x05be, B:216:0x0598, B:210:0x056b, B:211:0x056e, B:213:0x058b, B:198:0x053d, B:184:0x04d2, B:188:0x04da, B:190:0x04f7, B:191:0x0517, B:176:0x04ae, B:167:0x0487, B:158:0x0460, B:152:0x0433, B:153:0x0436, B:155:0x0453, B:141:0x03f8, B:132:0x03c6, B:133:0x03c9, B:135:0x03e6, B:120:0x0397, B:107:0x026a, B:110:0x0281, B:112:0x02dc, B:114:0x0336, B:94:0x021b, B:57:0x0155, B:70:0x0198, B:71:0x019a, B:88:0x01fc, B:91:0x020b, B:74:0x01a1, B:75:0x01a9, B:76:0x01b1, B:77:0x01b9, B:78:0x01c1, B:79:0x01c9, B:80:0x01d0, B:81:0x01d7, B:82:0x01de, B:83:0x01e4, B:84:0x01ea, B:86:0x01f3, B:65:0x0179, B:66:0x0180, B:67:0x0186, B:68:0x018c, B:69:0x0192, B:26:0x0082, B:30:0x00a9, B:36:0x00c5, B:39:0x00d0, B:45:0x00ed, B:43:0x00e5, B:11:0x004b), top: B:299:0x0014, inners: #0, #1, #3 }] */
    /* JADX WARN: Code duplicated, block: B:285:0x073d A[Catch: Exception -> 0x0767, TryCatch #2 {Exception -> 0x0767, blocks: (B:3:0x0014, B:7:0x002a, B:9:0x0044, B:13:0x0054, B:19:0x0066, B:22:0x0071, B:27:0x0088, B:46:0x0119, B:48:0x012e, B:50:0x0138, B:56:0x0149, B:93:0x0218, B:96:0x0224, B:101:0x023b, B:106:0x0255, B:117:0x0390, B:126:0x03a6, B:129:0x03b2, B:131:0x03bd, B:130:0x03b8, B:137:0x03ef, B:144:0x0402, B:146:0x0413, B:149:0x041f, B:151:0x042a, B:150:0x0425, B:157:0x045c, B:159:0x0467, B:164:0x0476, B:166:0x0483, B:168:0x048e, B:173:0x049d, B:175:0x04aa, B:177:0x04b5, B:183:0x04c6, B:194:0x0534, B:204:0x054b, B:207:0x0557, B:209:0x0562, B:208:0x055d, B:215:0x0594, B:217:0x059f, B:222:0x05ae, B:224:0x05bb, B:226:0x05c5, B:228:0x05d6, B:234:0x05e6, B:239:0x061c, B:241:0x062e, B:243:0x0643, B:244:0x0658, B:250:0x066e, B:251:0x0679, B:253:0x068b, B:254:0x068e, B:257:0x069f, B:258:0x06a5, B:260:0x06a9, B:262:0x06b1, B:264:0x06bb, B:266:0x06c3, B:267:0x06c9, B:268:0x06cf, B:269:0x06d5, B:271:0x06dc, B:273:0x06e6, B:274:0x06eb, B:276:0x06ff, B:278:0x0710, B:281:0x071c, B:283:0x072e, B:285:0x073d, B:286:0x0741, B:287:0x0746, B:289:0x0755, B:290:0x075a, B:279:0x0714, B:235:0x05f2, B:237:0x0604, B:238:0x0610, B:225:0x05be, B:216:0x0598, B:210:0x056b, B:211:0x056e, B:213:0x058b, B:198:0x053d, B:184:0x04d2, B:188:0x04da, B:190:0x04f7, B:191:0x0517, B:176:0x04ae, B:167:0x0487, B:158:0x0460, B:152:0x0433, B:153:0x0436, B:155:0x0453, B:141:0x03f8, B:132:0x03c6, B:133:0x03c9, B:135:0x03e6, B:120:0x0397, B:107:0x026a, B:110:0x0281, B:112:0x02dc, B:114:0x0336, B:94:0x021b, B:57:0x0155, B:70:0x0198, B:71:0x019a, B:88:0x01fc, B:91:0x020b, B:74:0x01a1, B:75:0x01a9, B:76:0x01b1, B:77:0x01b9, B:78:0x01c1, B:79:0x01c9, B:80:0x01d0, B:81:0x01d7, B:82:0x01de, B:83:0x01e4, B:84:0x01ea, B:86:0x01f3, B:65:0x0179, B:66:0x0180, B:67:0x0186, B:68:0x018c, B:69:0x0192, B:26:0x0082, B:30:0x00a9, B:36:0x00c5, B:39:0x00d0, B:45:0x00ed, B:43:0x00e5, B:11:0x004b), top: B:299:0x0014, inners: #0, #1, #3 }] */
    /* JADX WARN: Code duplicated, block: B:286:0x0741 A[Catch: Exception -> 0x0767, TryCatch #2 {Exception -> 0x0767, blocks: (B:3:0x0014, B:7:0x002a, B:9:0x0044, B:13:0x0054, B:19:0x0066, B:22:0x0071, B:27:0x0088, B:46:0x0119, B:48:0x012e, B:50:0x0138, B:56:0x0149, B:93:0x0218, B:96:0x0224, B:101:0x023b, B:106:0x0255, B:117:0x0390, B:126:0x03a6, B:129:0x03b2, B:131:0x03bd, B:130:0x03b8, B:137:0x03ef, B:144:0x0402, B:146:0x0413, B:149:0x041f, B:151:0x042a, B:150:0x0425, B:157:0x045c, B:159:0x0467, B:164:0x0476, B:166:0x0483, B:168:0x048e, B:173:0x049d, B:175:0x04aa, B:177:0x04b5, B:183:0x04c6, B:194:0x0534, B:204:0x054b, B:207:0x0557, B:209:0x0562, B:208:0x055d, B:215:0x0594, B:217:0x059f, B:222:0x05ae, B:224:0x05bb, B:226:0x05c5, B:228:0x05d6, B:234:0x05e6, B:239:0x061c, B:241:0x062e, B:243:0x0643, B:244:0x0658, B:250:0x066e, B:251:0x0679, B:253:0x068b, B:254:0x068e, B:257:0x069f, B:258:0x06a5, B:260:0x06a9, B:262:0x06b1, B:264:0x06bb, B:266:0x06c3, B:267:0x06c9, B:268:0x06cf, B:269:0x06d5, B:271:0x06dc, B:273:0x06e6, B:274:0x06eb, B:276:0x06ff, B:278:0x0710, B:281:0x071c, B:283:0x072e, B:285:0x073d, B:286:0x0741, B:287:0x0746, B:289:0x0755, B:290:0x075a, B:279:0x0714, B:235:0x05f2, B:237:0x0604, B:238:0x0610, B:225:0x05be, B:216:0x0598, B:210:0x056b, B:211:0x056e, B:213:0x058b, B:198:0x053d, B:184:0x04d2, B:188:0x04da, B:190:0x04f7, B:191:0x0517, B:176:0x04ae, B:167:0x0487, B:158:0x0460, B:152:0x0433, B:153:0x0436, B:155:0x0453, B:141:0x03f8, B:132:0x03c6, B:133:0x03c9, B:135:0x03e6, B:120:0x0397, B:107:0x026a, B:110:0x0281, B:112:0x02dc, B:114:0x0336, B:94:0x021b, B:57:0x0155, B:70:0x0198, B:71:0x019a, B:88:0x01fc, B:91:0x020b, B:74:0x01a1, B:75:0x01a9, B:76:0x01b1, B:77:0x01b9, B:78:0x01c1, B:79:0x01c9, B:80:0x01d0, B:81:0x01d7, B:82:0x01de, B:83:0x01e4, B:84:0x01ea, B:86:0x01f3, B:65:0x0179, B:66:0x0180, B:67:0x0186, B:68:0x018c, B:69:0x0192, B:26:0x0082, B:30:0x00a9, B:36:0x00c5, B:39:0x00d0, B:45:0x00ed, B:43:0x00e5, B:11:0x004b), top: B:299:0x0014, inners: #0, #1, #3 }] */
    /* JADX WARN: Code duplicated, block: B:289:0x0755 A[Catch: Exception -> 0x0767, TryCatch #2 {Exception -> 0x0767, blocks: (B:3:0x0014, B:7:0x002a, B:9:0x0044, B:13:0x0054, B:19:0x0066, B:22:0x0071, B:27:0x0088, B:46:0x0119, B:48:0x012e, B:50:0x0138, B:56:0x0149, B:93:0x0218, B:96:0x0224, B:101:0x023b, B:106:0x0255, B:117:0x0390, B:126:0x03a6, B:129:0x03b2, B:131:0x03bd, B:130:0x03b8, B:137:0x03ef, B:144:0x0402, B:146:0x0413, B:149:0x041f, B:151:0x042a, B:150:0x0425, B:157:0x045c, B:159:0x0467, B:164:0x0476, B:166:0x0483, B:168:0x048e, B:173:0x049d, B:175:0x04aa, B:177:0x04b5, B:183:0x04c6, B:194:0x0534, B:204:0x054b, B:207:0x0557, B:209:0x0562, B:208:0x055d, B:215:0x0594, B:217:0x059f, B:222:0x05ae, B:224:0x05bb, B:226:0x05c5, B:228:0x05d6, B:234:0x05e6, B:239:0x061c, B:241:0x062e, B:243:0x0643, B:244:0x0658, B:250:0x066e, B:251:0x0679, B:253:0x068b, B:254:0x068e, B:257:0x069f, B:258:0x06a5, B:260:0x06a9, B:262:0x06b1, B:264:0x06bb, B:266:0x06c3, B:267:0x06c9, B:268:0x06cf, B:269:0x06d5, B:271:0x06dc, B:273:0x06e6, B:274:0x06eb, B:276:0x06ff, B:278:0x0710, B:281:0x071c, B:283:0x072e, B:285:0x073d, B:286:0x0741, B:287:0x0746, B:289:0x0755, B:290:0x075a, B:279:0x0714, B:235:0x05f2, B:237:0x0604, B:238:0x0610, B:225:0x05be, B:216:0x0598, B:210:0x056b, B:211:0x056e, B:213:0x058b, B:198:0x053d, B:184:0x04d2, B:188:0x04da, B:190:0x04f7, B:191:0x0517, B:176:0x04ae, B:167:0x0487, B:158:0x0460, B:152:0x0433, B:153:0x0436, B:155:0x0453, B:141:0x03f8, B:132:0x03c6, B:133:0x03c9, B:135:0x03e6, B:120:0x0397, B:107:0x026a, B:110:0x0281, B:112:0x02dc, B:114:0x0336, B:94:0x021b, B:57:0x0155, B:70:0x0198, B:71:0x019a, B:88:0x01fc, B:91:0x020b, B:74:0x01a1, B:75:0x01a9, B:76:0x01b1, B:77:0x01b9, B:78:0x01c1, B:79:0x01c9, B:80:0x01d0, B:81:0x01d7, B:82:0x01de, B:83:0x01e4, B:84:0x01ea, B:86:0x01f3, B:65:0x0179, B:66:0x0180, B:67:0x0186, B:68:0x018c, B:69:0x0192, B:26:0x0082, B:30:0x00a9, B:36:0x00c5, B:39:0x00d0, B:45:0x00ed, B:43:0x00e5, B:11:0x004b), top: B:299:0x0014, inners: #0, #1, #3 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x012e A[Catch: Exception -> 0x0767, TryCatch #2 {Exception -> 0x0767, blocks: (B:3:0x0014, B:7:0x002a, B:9:0x0044, B:13:0x0054, B:19:0x0066, B:22:0x0071, B:27:0x0088, B:46:0x0119, B:48:0x012e, B:50:0x0138, B:56:0x0149, B:93:0x0218, B:96:0x0224, B:101:0x023b, B:106:0x0255, B:117:0x0390, B:126:0x03a6, B:129:0x03b2, B:131:0x03bd, B:130:0x03b8, B:137:0x03ef, B:144:0x0402, B:146:0x0413, B:149:0x041f, B:151:0x042a, B:150:0x0425, B:157:0x045c, B:159:0x0467, B:164:0x0476, B:166:0x0483, B:168:0x048e, B:173:0x049d, B:175:0x04aa, B:177:0x04b5, B:183:0x04c6, B:194:0x0534, B:204:0x054b, B:207:0x0557, B:209:0x0562, B:208:0x055d, B:215:0x0594, B:217:0x059f, B:222:0x05ae, B:224:0x05bb, B:226:0x05c5, B:228:0x05d6, B:234:0x05e6, B:239:0x061c, B:241:0x062e, B:243:0x0643, B:244:0x0658, B:250:0x066e, B:251:0x0679, B:253:0x068b, B:254:0x068e, B:257:0x069f, B:258:0x06a5, B:260:0x06a9, B:262:0x06b1, B:264:0x06bb, B:266:0x06c3, B:267:0x06c9, B:268:0x06cf, B:269:0x06d5, B:271:0x06dc, B:273:0x06e6, B:274:0x06eb, B:276:0x06ff, B:278:0x0710, B:281:0x071c, B:283:0x072e, B:285:0x073d, B:286:0x0741, B:287:0x0746, B:289:0x0755, B:290:0x075a, B:279:0x0714, B:235:0x05f2, B:237:0x0604, B:238:0x0610, B:225:0x05be, B:216:0x0598, B:210:0x056b, B:211:0x056e, B:213:0x058b, B:198:0x053d, B:184:0x04d2, B:188:0x04da, B:190:0x04f7, B:191:0x0517, B:176:0x04ae, B:167:0x0487, B:158:0x0460, B:152:0x0433, B:153:0x0436, B:155:0x0453, B:141:0x03f8, B:132:0x03c6, B:133:0x03c9, B:135:0x03e6, B:120:0x0397, B:107:0x026a, B:110:0x0281, B:112:0x02dc, B:114:0x0336, B:94:0x021b, B:57:0x0155, B:70:0x0198, B:71:0x019a, B:88:0x01fc, B:91:0x020b, B:74:0x01a1, B:75:0x01a9, B:76:0x01b1, B:77:0x01b9, B:78:0x01c1, B:79:0x01c9, B:80:0x01d0, B:81:0x01d7, B:82:0x01de, B:83:0x01e4, B:84:0x01ea, B:86:0x01f3, B:65:0x0179, B:66:0x0180, B:67:0x0186, B:68:0x018c, B:69:0x0192, B:26:0x0082, B:30:0x00a9, B:36:0x00c5, B:39:0x00d0, B:45:0x00ed, B:43:0x00e5, B:11:0x004b), top: B:299:0x0014, inners: #0, #1, #3 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x0138 A[Catch: Exception -> 0x0767, TryCatch #2 {Exception -> 0x0767, blocks: (B:3:0x0014, B:7:0x002a, B:9:0x0044, B:13:0x0054, B:19:0x0066, B:22:0x0071, B:27:0x0088, B:46:0x0119, B:48:0x012e, B:50:0x0138, B:56:0x0149, B:93:0x0218, B:96:0x0224, B:101:0x023b, B:106:0x0255, B:117:0x0390, B:126:0x03a6, B:129:0x03b2, B:131:0x03bd, B:130:0x03b8, B:137:0x03ef, B:144:0x0402, B:146:0x0413, B:149:0x041f, B:151:0x042a, B:150:0x0425, B:157:0x045c, B:159:0x0467, B:164:0x0476, B:166:0x0483, B:168:0x048e, B:173:0x049d, B:175:0x04aa, B:177:0x04b5, B:183:0x04c6, B:194:0x0534, B:204:0x054b, B:207:0x0557, B:209:0x0562, B:208:0x055d, B:215:0x0594, B:217:0x059f, B:222:0x05ae, B:224:0x05bb, B:226:0x05c5, B:228:0x05d6, B:234:0x05e6, B:239:0x061c, B:241:0x062e, B:243:0x0643, B:244:0x0658, B:250:0x066e, B:251:0x0679, B:253:0x068b, B:254:0x068e, B:257:0x069f, B:258:0x06a5, B:260:0x06a9, B:262:0x06b1, B:264:0x06bb, B:266:0x06c3, B:267:0x06c9, B:268:0x06cf, B:269:0x06d5, B:271:0x06dc, B:273:0x06e6, B:274:0x06eb, B:276:0x06ff, B:278:0x0710, B:281:0x071c, B:283:0x072e, B:285:0x073d, B:286:0x0741, B:287:0x0746, B:289:0x0755, B:290:0x075a, B:279:0x0714, B:235:0x05f2, B:237:0x0604, B:238:0x0610, B:225:0x05be, B:216:0x0598, B:210:0x056b, B:211:0x056e, B:213:0x058b, B:198:0x053d, B:184:0x04d2, B:188:0x04da, B:190:0x04f7, B:191:0x0517, B:176:0x04ae, B:167:0x0487, B:158:0x0460, B:152:0x0433, B:153:0x0436, B:155:0x0453, B:141:0x03f8, B:132:0x03c6, B:133:0x03c9, B:135:0x03e6, B:120:0x0397, B:107:0x026a, B:110:0x0281, B:112:0x02dc, B:114:0x0336, B:94:0x021b, B:57:0x0155, B:70:0x0198, B:71:0x019a, B:88:0x01fc, B:91:0x020b, B:74:0x01a1, B:75:0x01a9, B:76:0x01b1, B:77:0x01b9, B:78:0x01c1, B:79:0x01c9, B:80:0x01d0, B:81:0x01d7, B:82:0x01de, B:83:0x01e4, B:84:0x01ea, B:86:0x01f3, B:65:0x0179, B:66:0x0180, B:67:0x0186, B:68:0x018c, B:69:0x0192, B:26:0x0082, B:30:0x00a9, B:36:0x00c5, B:39:0x00d0, B:45:0x00ed, B:43:0x00e5, B:11:0x004b), top: B:299:0x0014, inners: #0, #1, #3 }] */
    /* JADX WARN: Code duplicated, block: B:52:0x0141  */
    /* JADX WARN: Code duplicated, block: B:55:0x0147  */
    /* JADX WARN: Code duplicated, block: B:57:0x0155 A[Catch: Exception -> 0x0767, TryCatch #2 {Exception -> 0x0767, blocks: (B:3:0x0014, B:7:0x002a, B:9:0x0044, B:13:0x0054, B:19:0x0066, B:22:0x0071, B:27:0x0088, B:46:0x0119, B:48:0x012e, B:50:0x0138, B:56:0x0149, B:93:0x0218, B:96:0x0224, B:101:0x023b, B:106:0x0255, B:117:0x0390, B:126:0x03a6, B:129:0x03b2, B:131:0x03bd, B:130:0x03b8, B:137:0x03ef, B:144:0x0402, B:146:0x0413, B:149:0x041f, B:151:0x042a, B:150:0x0425, B:157:0x045c, B:159:0x0467, B:164:0x0476, B:166:0x0483, B:168:0x048e, B:173:0x049d, B:175:0x04aa, B:177:0x04b5, B:183:0x04c6, B:194:0x0534, B:204:0x054b, B:207:0x0557, B:209:0x0562, B:208:0x055d, B:215:0x0594, B:217:0x059f, B:222:0x05ae, B:224:0x05bb, B:226:0x05c5, B:228:0x05d6, B:234:0x05e6, B:239:0x061c, B:241:0x062e, B:243:0x0643, B:244:0x0658, B:250:0x066e, B:251:0x0679, B:253:0x068b, B:254:0x068e, B:257:0x069f, B:258:0x06a5, B:260:0x06a9, B:262:0x06b1, B:264:0x06bb, B:266:0x06c3, B:267:0x06c9, B:268:0x06cf, B:269:0x06d5, B:271:0x06dc, B:273:0x06e6, B:274:0x06eb, B:276:0x06ff, B:278:0x0710, B:281:0x071c, B:283:0x072e, B:285:0x073d, B:286:0x0741, B:287:0x0746, B:289:0x0755, B:290:0x075a, B:279:0x0714, B:235:0x05f2, B:237:0x0604, B:238:0x0610, B:225:0x05be, B:216:0x0598, B:210:0x056b, B:211:0x056e, B:213:0x058b, B:198:0x053d, B:184:0x04d2, B:188:0x04da, B:190:0x04f7, B:191:0x0517, B:176:0x04ae, B:167:0x0487, B:158:0x0460, B:152:0x0433, B:153:0x0436, B:155:0x0453, B:141:0x03f8, B:132:0x03c6, B:133:0x03c9, B:135:0x03e6, B:120:0x0397, B:107:0x026a, B:110:0x0281, B:112:0x02dc, B:114:0x0336, B:94:0x021b, B:57:0x0155, B:70:0x0198, B:71:0x019a, B:88:0x01fc, B:91:0x020b, B:74:0x01a1, B:75:0x01a9, B:76:0x01b1, B:77:0x01b9, B:78:0x01c1, B:79:0x01c9, B:80:0x01d0, B:81:0x01d7, B:82:0x01de, B:83:0x01e4, B:84:0x01ea, B:86:0x01f3, B:65:0x0179, B:66:0x0180, B:67:0x0186, B:68:0x018c, B:69:0x0192, B:26:0x0082, B:30:0x00a9, B:36:0x00c5, B:39:0x00d0, B:45:0x00ed, B:43:0x00e5, B:11:0x004b), top: B:299:0x0014, inners: #0, #1, #3 }] */
    /* JADX WARN: Code duplicated, block: B:59:0x016e  */
    /* JADX WARN: Code duplicated, block: B:61:0x0172 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:62:0x0174 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:63:0x0176 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:64:0x0178  */
    /* JADX WARN: Code duplicated, block: B:65:0x0179 A[Catch: Exception -> 0x0767, TryCatch #2 {Exception -> 0x0767, blocks: (B:3:0x0014, B:7:0x002a, B:9:0x0044, B:13:0x0054, B:19:0x0066, B:22:0x0071, B:27:0x0088, B:46:0x0119, B:48:0x012e, B:50:0x0138, B:56:0x0149, B:93:0x0218, B:96:0x0224, B:101:0x023b, B:106:0x0255, B:117:0x0390, B:126:0x03a6, B:129:0x03b2, B:131:0x03bd, B:130:0x03b8, B:137:0x03ef, B:144:0x0402, B:146:0x0413, B:149:0x041f, B:151:0x042a, B:150:0x0425, B:157:0x045c, B:159:0x0467, B:164:0x0476, B:166:0x0483, B:168:0x048e, B:173:0x049d, B:175:0x04aa, B:177:0x04b5, B:183:0x04c6, B:194:0x0534, B:204:0x054b, B:207:0x0557, B:209:0x0562, B:208:0x055d, B:215:0x0594, B:217:0x059f, B:222:0x05ae, B:224:0x05bb, B:226:0x05c5, B:228:0x05d6, B:234:0x05e6, B:239:0x061c, B:241:0x062e, B:243:0x0643, B:244:0x0658, B:250:0x066e, B:251:0x0679, B:253:0x068b, B:254:0x068e, B:257:0x069f, B:258:0x06a5, B:260:0x06a9, B:262:0x06b1, B:264:0x06bb, B:266:0x06c3, B:267:0x06c9, B:268:0x06cf, B:269:0x06d5, B:271:0x06dc, B:273:0x06e6, B:274:0x06eb, B:276:0x06ff, B:278:0x0710, B:281:0x071c, B:283:0x072e, B:285:0x073d, B:286:0x0741, B:287:0x0746, B:289:0x0755, B:290:0x075a, B:279:0x0714, B:235:0x05f2, B:237:0x0604, B:238:0x0610, B:225:0x05be, B:216:0x0598, B:210:0x056b, B:211:0x056e, B:213:0x058b, B:198:0x053d, B:184:0x04d2, B:188:0x04da, B:190:0x04f7, B:191:0x0517, B:176:0x04ae, B:167:0x0487, B:158:0x0460, B:152:0x0433, B:153:0x0436, B:155:0x0453, B:141:0x03f8, B:132:0x03c6, B:133:0x03c9, B:135:0x03e6, B:120:0x0397, B:107:0x026a, B:110:0x0281, B:112:0x02dc, B:114:0x0336, B:94:0x021b, B:57:0x0155, B:70:0x0198, B:71:0x019a, B:88:0x01fc, B:91:0x020b, B:74:0x01a1, B:75:0x01a9, B:76:0x01b1, B:77:0x01b9, B:78:0x01c1, B:79:0x01c9, B:80:0x01d0, B:81:0x01d7, B:82:0x01de, B:83:0x01e4, B:84:0x01ea, B:86:0x01f3, B:65:0x0179, B:66:0x0180, B:67:0x0186, B:68:0x018c, B:69:0x0192, B:26:0x0082, B:30:0x00a9, B:36:0x00c5, B:39:0x00d0, B:45:0x00ed, B:43:0x00e5, B:11:0x004b), top: B:299:0x0014, inners: #0, #1, #3 }] */
    /* JADX WARN: Code duplicated, block: B:66:0x0180 A[Catch: Exception -> 0x0767, TryCatch #2 {Exception -> 0x0767, blocks: (B:3:0x0014, B:7:0x002a, B:9:0x0044, B:13:0x0054, B:19:0x0066, B:22:0x0071, B:27:0x0088, B:46:0x0119, B:48:0x012e, B:50:0x0138, B:56:0x0149, B:93:0x0218, B:96:0x0224, B:101:0x023b, B:106:0x0255, B:117:0x0390, B:126:0x03a6, B:129:0x03b2, B:131:0x03bd, B:130:0x03b8, B:137:0x03ef, B:144:0x0402, B:146:0x0413, B:149:0x041f, B:151:0x042a, B:150:0x0425, B:157:0x045c, B:159:0x0467, B:164:0x0476, B:166:0x0483, B:168:0x048e, B:173:0x049d, B:175:0x04aa, B:177:0x04b5, B:183:0x04c6, B:194:0x0534, B:204:0x054b, B:207:0x0557, B:209:0x0562, B:208:0x055d, B:215:0x0594, B:217:0x059f, B:222:0x05ae, B:224:0x05bb, B:226:0x05c5, B:228:0x05d6, B:234:0x05e6, B:239:0x061c, B:241:0x062e, B:243:0x0643, B:244:0x0658, B:250:0x066e, B:251:0x0679, B:253:0x068b, B:254:0x068e, B:257:0x069f, B:258:0x06a5, B:260:0x06a9, B:262:0x06b1, B:264:0x06bb, B:266:0x06c3, B:267:0x06c9, B:268:0x06cf, B:269:0x06d5, B:271:0x06dc, B:273:0x06e6, B:274:0x06eb, B:276:0x06ff, B:278:0x0710, B:281:0x071c, B:283:0x072e, B:285:0x073d, B:286:0x0741, B:287:0x0746, B:289:0x0755, B:290:0x075a, B:279:0x0714, B:235:0x05f2, B:237:0x0604, B:238:0x0610, B:225:0x05be, B:216:0x0598, B:210:0x056b, B:211:0x056e, B:213:0x058b, B:198:0x053d, B:184:0x04d2, B:188:0x04da, B:190:0x04f7, B:191:0x0517, B:176:0x04ae, B:167:0x0487, B:158:0x0460, B:152:0x0433, B:153:0x0436, B:155:0x0453, B:141:0x03f8, B:132:0x03c6, B:133:0x03c9, B:135:0x03e6, B:120:0x0397, B:107:0x026a, B:110:0x0281, B:112:0x02dc, B:114:0x0336, B:94:0x021b, B:57:0x0155, B:70:0x0198, B:71:0x019a, B:88:0x01fc, B:91:0x020b, B:74:0x01a1, B:75:0x01a9, B:76:0x01b1, B:77:0x01b9, B:78:0x01c1, B:79:0x01c9, B:80:0x01d0, B:81:0x01d7, B:82:0x01de, B:83:0x01e4, B:84:0x01ea, B:86:0x01f3, B:65:0x0179, B:66:0x0180, B:67:0x0186, B:68:0x018c, B:69:0x0192, B:26:0x0082, B:30:0x00a9, B:36:0x00c5, B:39:0x00d0, B:45:0x00ed, B:43:0x00e5, B:11:0x004b), top: B:299:0x0014, inners: #0, #1, #3 }] */
    /* JADX WARN: Code duplicated, block: B:67:0x0186 A[Catch: Exception -> 0x0767, TryCatch #2 {Exception -> 0x0767, blocks: (B:3:0x0014, B:7:0x002a, B:9:0x0044, B:13:0x0054, B:19:0x0066, B:22:0x0071, B:27:0x0088, B:46:0x0119, B:48:0x012e, B:50:0x0138, B:56:0x0149, B:93:0x0218, B:96:0x0224, B:101:0x023b, B:106:0x0255, B:117:0x0390, B:126:0x03a6, B:129:0x03b2, B:131:0x03bd, B:130:0x03b8, B:137:0x03ef, B:144:0x0402, B:146:0x0413, B:149:0x041f, B:151:0x042a, B:150:0x0425, B:157:0x045c, B:159:0x0467, B:164:0x0476, B:166:0x0483, B:168:0x048e, B:173:0x049d, B:175:0x04aa, B:177:0x04b5, B:183:0x04c6, B:194:0x0534, B:204:0x054b, B:207:0x0557, B:209:0x0562, B:208:0x055d, B:215:0x0594, B:217:0x059f, B:222:0x05ae, B:224:0x05bb, B:226:0x05c5, B:228:0x05d6, B:234:0x05e6, B:239:0x061c, B:241:0x062e, B:243:0x0643, B:244:0x0658, B:250:0x066e, B:251:0x0679, B:253:0x068b, B:254:0x068e, B:257:0x069f, B:258:0x06a5, B:260:0x06a9, B:262:0x06b1, B:264:0x06bb, B:266:0x06c3, B:267:0x06c9, B:268:0x06cf, B:269:0x06d5, B:271:0x06dc, B:273:0x06e6, B:274:0x06eb, B:276:0x06ff, B:278:0x0710, B:281:0x071c, B:283:0x072e, B:285:0x073d, B:286:0x0741, B:287:0x0746, B:289:0x0755, B:290:0x075a, B:279:0x0714, B:235:0x05f2, B:237:0x0604, B:238:0x0610, B:225:0x05be, B:216:0x0598, B:210:0x056b, B:211:0x056e, B:213:0x058b, B:198:0x053d, B:184:0x04d2, B:188:0x04da, B:190:0x04f7, B:191:0x0517, B:176:0x04ae, B:167:0x0487, B:158:0x0460, B:152:0x0433, B:153:0x0436, B:155:0x0453, B:141:0x03f8, B:132:0x03c6, B:133:0x03c9, B:135:0x03e6, B:120:0x0397, B:107:0x026a, B:110:0x0281, B:112:0x02dc, B:114:0x0336, B:94:0x021b, B:57:0x0155, B:70:0x0198, B:71:0x019a, B:88:0x01fc, B:91:0x020b, B:74:0x01a1, B:75:0x01a9, B:76:0x01b1, B:77:0x01b9, B:78:0x01c1, B:79:0x01c9, B:80:0x01d0, B:81:0x01d7, B:82:0x01de, B:83:0x01e4, B:84:0x01ea, B:86:0x01f3, B:65:0x0179, B:66:0x0180, B:67:0x0186, B:68:0x018c, B:69:0x0192, B:26:0x0082, B:30:0x00a9, B:36:0x00c5, B:39:0x00d0, B:45:0x00ed, B:43:0x00e5, B:11:0x004b), top: B:299:0x0014, inners: #0, #1, #3 }] */
    /* JADX WARN: Code duplicated, block: B:68:0x018c A[Catch: Exception -> 0x0767, TryCatch #2 {Exception -> 0x0767, blocks: (B:3:0x0014, B:7:0x002a, B:9:0x0044, B:13:0x0054, B:19:0x0066, B:22:0x0071, B:27:0x0088, B:46:0x0119, B:48:0x012e, B:50:0x0138, B:56:0x0149, B:93:0x0218, B:96:0x0224, B:101:0x023b, B:106:0x0255, B:117:0x0390, B:126:0x03a6, B:129:0x03b2, B:131:0x03bd, B:130:0x03b8, B:137:0x03ef, B:144:0x0402, B:146:0x0413, B:149:0x041f, B:151:0x042a, B:150:0x0425, B:157:0x045c, B:159:0x0467, B:164:0x0476, B:166:0x0483, B:168:0x048e, B:173:0x049d, B:175:0x04aa, B:177:0x04b5, B:183:0x04c6, B:194:0x0534, B:204:0x054b, B:207:0x0557, B:209:0x0562, B:208:0x055d, B:215:0x0594, B:217:0x059f, B:222:0x05ae, B:224:0x05bb, B:226:0x05c5, B:228:0x05d6, B:234:0x05e6, B:239:0x061c, B:241:0x062e, B:243:0x0643, B:244:0x0658, B:250:0x066e, B:251:0x0679, B:253:0x068b, B:254:0x068e, B:257:0x069f, B:258:0x06a5, B:260:0x06a9, B:262:0x06b1, B:264:0x06bb, B:266:0x06c3, B:267:0x06c9, B:268:0x06cf, B:269:0x06d5, B:271:0x06dc, B:273:0x06e6, B:274:0x06eb, B:276:0x06ff, B:278:0x0710, B:281:0x071c, B:283:0x072e, B:285:0x073d, B:286:0x0741, B:287:0x0746, B:289:0x0755, B:290:0x075a, B:279:0x0714, B:235:0x05f2, B:237:0x0604, B:238:0x0610, B:225:0x05be, B:216:0x0598, B:210:0x056b, B:211:0x056e, B:213:0x058b, B:198:0x053d, B:184:0x04d2, B:188:0x04da, B:190:0x04f7, B:191:0x0517, B:176:0x04ae, B:167:0x0487, B:158:0x0460, B:152:0x0433, B:153:0x0436, B:155:0x0453, B:141:0x03f8, B:132:0x03c6, B:133:0x03c9, B:135:0x03e6, B:120:0x0397, B:107:0x026a, B:110:0x0281, B:112:0x02dc, B:114:0x0336, B:94:0x021b, B:57:0x0155, B:70:0x0198, B:71:0x019a, B:88:0x01fc, B:91:0x020b, B:74:0x01a1, B:75:0x01a9, B:76:0x01b1, B:77:0x01b9, B:78:0x01c1, B:79:0x01c9, B:80:0x01d0, B:81:0x01d7, B:82:0x01de, B:83:0x01e4, B:84:0x01ea, B:86:0x01f3, B:65:0x0179, B:66:0x0180, B:67:0x0186, B:68:0x018c, B:69:0x0192, B:26:0x0082, B:30:0x00a9, B:36:0x00c5, B:39:0x00d0, B:45:0x00ed, B:43:0x00e5, B:11:0x004b), top: B:299:0x0014, inners: #0, #1, #3 }] */
    /* JADX WARN: Code duplicated, block: B:69:0x0192 A[Catch: Exception -> 0x0767, TryCatch #2 {Exception -> 0x0767, blocks: (B:3:0x0014, B:7:0x002a, B:9:0x0044, B:13:0x0054, B:19:0x0066, B:22:0x0071, B:27:0x0088, B:46:0x0119, B:48:0x012e, B:50:0x0138, B:56:0x0149, B:93:0x0218, B:96:0x0224, B:101:0x023b, B:106:0x0255, B:117:0x0390, B:126:0x03a6, B:129:0x03b2, B:131:0x03bd, B:130:0x03b8, B:137:0x03ef, B:144:0x0402, B:146:0x0413, B:149:0x041f, B:151:0x042a, B:150:0x0425, B:157:0x045c, B:159:0x0467, B:164:0x0476, B:166:0x0483, B:168:0x048e, B:173:0x049d, B:175:0x04aa, B:177:0x04b5, B:183:0x04c6, B:194:0x0534, B:204:0x054b, B:207:0x0557, B:209:0x0562, B:208:0x055d, B:215:0x0594, B:217:0x059f, B:222:0x05ae, B:224:0x05bb, B:226:0x05c5, B:228:0x05d6, B:234:0x05e6, B:239:0x061c, B:241:0x062e, B:243:0x0643, B:244:0x0658, B:250:0x066e, B:251:0x0679, B:253:0x068b, B:254:0x068e, B:257:0x069f, B:258:0x06a5, B:260:0x06a9, B:262:0x06b1, B:264:0x06bb, B:266:0x06c3, B:267:0x06c9, B:268:0x06cf, B:269:0x06d5, B:271:0x06dc, B:273:0x06e6, B:274:0x06eb, B:276:0x06ff, B:278:0x0710, B:281:0x071c, B:283:0x072e, B:285:0x073d, B:286:0x0741, B:287:0x0746, B:289:0x0755, B:290:0x075a, B:279:0x0714, B:235:0x05f2, B:237:0x0604, B:238:0x0610, B:225:0x05be, B:216:0x0598, B:210:0x056b, B:211:0x056e, B:213:0x058b, B:198:0x053d, B:184:0x04d2, B:188:0x04da, B:190:0x04f7, B:191:0x0517, B:176:0x04ae, B:167:0x0487, B:158:0x0460, B:152:0x0433, B:153:0x0436, B:155:0x0453, B:141:0x03f8, B:132:0x03c6, B:133:0x03c9, B:135:0x03e6, B:120:0x0397, B:107:0x026a, B:110:0x0281, B:112:0x02dc, B:114:0x0336, B:94:0x021b, B:57:0x0155, B:70:0x0198, B:71:0x019a, B:88:0x01fc, B:91:0x020b, B:74:0x01a1, B:75:0x01a9, B:76:0x01b1, B:77:0x01b9, B:78:0x01c1, B:79:0x01c9, B:80:0x01d0, B:81:0x01d7, B:82:0x01de, B:83:0x01e4, B:84:0x01ea, B:86:0x01f3, B:65:0x0179, B:66:0x0180, B:67:0x0186, B:68:0x018c, B:69:0x0192, B:26:0x0082, B:30:0x00a9, B:36:0x00c5, B:39:0x00d0, B:45:0x00ed, B:43:0x00e5, B:11:0x004b), top: B:299:0x0014, inners: #0, #1, #3 }] */
    /* JADX WARN: Code duplicated, block: B:72:0x019d  */
    /* JADX WARN: Code duplicated, block: B:74:0x01a1 A[Catch: Exception -> 0x0767, TryCatch #2 {Exception -> 0x0767, blocks: (B:3:0x0014, B:7:0x002a, B:9:0x0044, B:13:0x0054, B:19:0x0066, B:22:0x0071, B:27:0x0088, B:46:0x0119, B:48:0x012e, B:50:0x0138, B:56:0x0149, B:93:0x0218, B:96:0x0224, B:101:0x023b, B:106:0x0255, B:117:0x0390, B:126:0x03a6, B:129:0x03b2, B:131:0x03bd, B:130:0x03b8, B:137:0x03ef, B:144:0x0402, B:146:0x0413, B:149:0x041f, B:151:0x042a, B:150:0x0425, B:157:0x045c, B:159:0x0467, B:164:0x0476, B:166:0x0483, B:168:0x048e, B:173:0x049d, B:175:0x04aa, B:177:0x04b5, B:183:0x04c6, B:194:0x0534, B:204:0x054b, B:207:0x0557, B:209:0x0562, B:208:0x055d, B:215:0x0594, B:217:0x059f, B:222:0x05ae, B:224:0x05bb, B:226:0x05c5, B:228:0x05d6, B:234:0x05e6, B:239:0x061c, B:241:0x062e, B:243:0x0643, B:244:0x0658, B:250:0x066e, B:251:0x0679, B:253:0x068b, B:254:0x068e, B:257:0x069f, B:258:0x06a5, B:260:0x06a9, B:262:0x06b1, B:264:0x06bb, B:266:0x06c3, B:267:0x06c9, B:268:0x06cf, B:269:0x06d5, B:271:0x06dc, B:273:0x06e6, B:274:0x06eb, B:276:0x06ff, B:278:0x0710, B:281:0x071c, B:283:0x072e, B:285:0x073d, B:286:0x0741, B:287:0x0746, B:289:0x0755, B:290:0x075a, B:279:0x0714, B:235:0x05f2, B:237:0x0604, B:238:0x0610, B:225:0x05be, B:216:0x0598, B:210:0x056b, B:211:0x056e, B:213:0x058b, B:198:0x053d, B:184:0x04d2, B:188:0x04da, B:190:0x04f7, B:191:0x0517, B:176:0x04ae, B:167:0x0487, B:158:0x0460, B:152:0x0433, B:153:0x0436, B:155:0x0453, B:141:0x03f8, B:132:0x03c6, B:133:0x03c9, B:135:0x03e6, B:120:0x0397, B:107:0x026a, B:110:0x0281, B:112:0x02dc, B:114:0x0336, B:94:0x021b, B:57:0x0155, B:70:0x0198, B:71:0x019a, B:88:0x01fc, B:91:0x020b, B:74:0x01a1, B:75:0x01a9, B:76:0x01b1, B:77:0x01b9, B:78:0x01c1, B:79:0x01c9, B:80:0x01d0, B:81:0x01d7, B:82:0x01de, B:83:0x01e4, B:84:0x01ea, B:86:0x01f3, B:65:0x0179, B:66:0x0180, B:67:0x0186, B:68:0x018c, B:69:0x0192, B:26:0x0082, B:30:0x00a9, B:36:0x00c5, B:39:0x00d0, B:45:0x00ed, B:43:0x00e5, B:11:0x004b), top: B:299:0x0014, inners: #0, #1, #3 }] */
    /* JADX WARN: Code duplicated, block: B:75:0x01a9 A[Catch: Exception -> 0x0767, TryCatch #2 {Exception -> 0x0767, blocks: (B:3:0x0014, B:7:0x002a, B:9:0x0044, B:13:0x0054, B:19:0x0066, B:22:0x0071, B:27:0x0088, B:46:0x0119, B:48:0x012e, B:50:0x0138, B:56:0x0149, B:93:0x0218, B:96:0x0224, B:101:0x023b, B:106:0x0255, B:117:0x0390, B:126:0x03a6, B:129:0x03b2, B:131:0x03bd, B:130:0x03b8, B:137:0x03ef, B:144:0x0402, B:146:0x0413, B:149:0x041f, B:151:0x042a, B:150:0x0425, B:157:0x045c, B:159:0x0467, B:164:0x0476, B:166:0x0483, B:168:0x048e, B:173:0x049d, B:175:0x04aa, B:177:0x04b5, B:183:0x04c6, B:194:0x0534, B:204:0x054b, B:207:0x0557, B:209:0x0562, B:208:0x055d, B:215:0x0594, B:217:0x059f, B:222:0x05ae, B:224:0x05bb, B:226:0x05c5, B:228:0x05d6, B:234:0x05e6, B:239:0x061c, B:241:0x062e, B:243:0x0643, B:244:0x0658, B:250:0x066e, B:251:0x0679, B:253:0x068b, B:254:0x068e, B:257:0x069f, B:258:0x06a5, B:260:0x06a9, B:262:0x06b1, B:264:0x06bb, B:266:0x06c3, B:267:0x06c9, B:268:0x06cf, B:269:0x06d5, B:271:0x06dc, B:273:0x06e6, B:274:0x06eb, B:276:0x06ff, B:278:0x0710, B:281:0x071c, B:283:0x072e, B:285:0x073d, B:286:0x0741, B:287:0x0746, B:289:0x0755, B:290:0x075a, B:279:0x0714, B:235:0x05f2, B:237:0x0604, B:238:0x0610, B:225:0x05be, B:216:0x0598, B:210:0x056b, B:211:0x056e, B:213:0x058b, B:198:0x053d, B:184:0x04d2, B:188:0x04da, B:190:0x04f7, B:191:0x0517, B:176:0x04ae, B:167:0x0487, B:158:0x0460, B:152:0x0433, B:153:0x0436, B:155:0x0453, B:141:0x03f8, B:132:0x03c6, B:133:0x03c9, B:135:0x03e6, B:120:0x0397, B:107:0x026a, B:110:0x0281, B:112:0x02dc, B:114:0x0336, B:94:0x021b, B:57:0x0155, B:70:0x0198, B:71:0x019a, B:88:0x01fc, B:91:0x020b, B:74:0x01a1, B:75:0x01a9, B:76:0x01b1, B:77:0x01b9, B:78:0x01c1, B:79:0x01c9, B:80:0x01d0, B:81:0x01d7, B:82:0x01de, B:83:0x01e4, B:84:0x01ea, B:86:0x01f3, B:65:0x0179, B:66:0x0180, B:67:0x0186, B:68:0x018c, B:69:0x0192, B:26:0x0082, B:30:0x00a9, B:36:0x00c5, B:39:0x00d0, B:45:0x00ed, B:43:0x00e5, B:11:0x004b), top: B:299:0x0014, inners: #0, #1, #3 }] */
    /* JADX WARN: Code duplicated, block: B:76:0x01b1 A[Catch: Exception -> 0x0767, TryCatch #2 {Exception -> 0x0767, blocks: (B:3:0x0014, B:7:0x002a, B:9:0x0044, B:13:0x0054, B:19:0x0066, B:22:0x0071, B:27:0x0088, B:46:0x0119, B:48:0x012e, B:50:0x0138, B:56:0x0149, B:93:0x0218, B:96:0x0224, B:101:0x023b, B:106:0x0255, B:117:0x0390, B:126:0x03a6, B:129:0x03b2, B:131:0x03bd, B:130:0x03b8, B:137:0x03ef, B:144:0x0402, B:146:0x0413, B:149:0x041f, B:151:0x042a, B:150:0x0425, B:157:0x045c, B:159:0x0467, B:164:0x0476, B:166:0x0483, B:168:0x048e, B:173:0x049d, B:175:0x04aa, B:177:0x04b5, B:183:0x04c6, B:194:0x0534, B:204:0x054b, B:207:0x0557, B:209:0x0562, B:208:0x055d, B:215:0x0594, B:217:0x059f, B:222:0x05ae, B:224:0x05bb, B:226:0x05c5, B:228:0x05d6, B:234:0x05e6, B:239:0x061c, B:241:0x062e, B:243:0x0643, B:244:0x0658, B:250:0x066e, B:251:0x0679, B:253:0x068b, B:254:0x068e, B:257:0x069f, B:258:0x06a5, B:260:0x06a9, B:262:0x06b1, B:264:0x06bb, B:266:0x06c3, B:267:0x06c9, B:268:0x06cf, B:269:0x06d5, B:271:0x06dc, B:273:0x06e6, B:274:0x06eb, B:276:0x06ff, B:278:0x0710, B:281:0x071c, B:283:0x072e, B:285:0x073d, B:286:0x0741, B:287:0x0746, B:289:0x0755, B:290:0x075a, B:279:0x0714, B:235:0x05f2, B:237:0x0604, B:238:0x0610, B:225:0x05be, B:216:0x0598, B:210:0x056b, B:211:0x056e, B:213:0x058b, B:198:0x053d, B:184:0x04d2, B:188:0x04da, B:190:0x04f7, B:191:0x0517, B:176:0x04ae, B:167:0x0487, B:158:0x0460, B:152:0x0433, B:153:0x0436, B:155:0x0453, B:141:0x03f8, B:132:0x03c6, B:133:0x03c9, B:135:0x03e6, B:120:0x0397, B:107:0x026a, B:110:0x0281, B:112:0x02dc, B:114:0x0336, B:94:0x021b, B:57:0x0155, B:70:0x0198, B:71:0x019a, B:88:0x01fc, B:91:0x020b, B:74:0x01a1, B:75:0x01a9, B:76:0x01b1, B:77:0x01b9, B:78:0x01c1, B:79:0x01c9, B:80:0x01d0, B:81:0x01d7, B:82:0x01de, B:83:0x01e4, B:84:0x01ea, B:86:0x01f3, B:65:0x0179, B:66:0x0180, B:67:0x0186, B:68:0x018c, B:69:0x0192, B:26:0x0082, B:30:0x00a9, B:36:0x00c5, B:39:0x00d0, B:45:0x00ed, B:43:0x00e5, B:11:0x004b), top: B:299:0x0014, inners: #0, #1, #3 }] */
    /* JADX WARN: Code duplicated, block: B:77:0x01b9 A[Catch: Exception -> 0x0767, TryCatch #2 {Exception -> 0x0767, blocks: (B:3:0x0014, B:7:0x002a, B:9:0x0044, B:13:0x0054, B:19:0x0066, B:22:0x0071, B:27:0x0088, B:46:0x0119, B:48:0x012e, B:50:0x0138, B:56:0x0149, B:93:0x0218, B:96:0x0224, B:101:0x023b, B:106:0x0255, B:117:0x0390, B:126:0x03a6, B:129:0x03b2, B:131:0x03bd, B:130:0x03b8, B:137:0x03ef, B:144:0x0402, B:146:0x0413, B:149:0x041f, B:151:0x042a, B:150:0x0425, B:157:0x045c, B:159:0x0467, B:164:0x0476, B:166:0x0483, B:168:0x048e, B:173:0x049d, B:175:0x04aa, B:177:0x04b5, B:183:0x04c6, B:194:0x0534, B:204:0x054b, B:207:0x0557, B:209:0x0562, B:208:0x055d, B:215:0x0594, B:217:0x059f, B:222:0x05ae, B:224:0x05bb, B:226:0x05c5, B:228:0x05d6, B:234:0x05e6, B:239:0x061c, B:241:0x062e, B:243:0x0643, B:244:0x0658, B:250:0x066e, B:251:0x0679, B:253:0x068b, B:254:0x068e, B:257:0x069f, B:258:0x06a5, B:260:0x06a9, B:262:0x06b1, B:264:0x06bb, B:266:0x06c3, B:267:0x06c9, B:268:0x06cf, B:269:0x06d5, B:271:0x06dc, B:273:0x06e6, B:274:0x06eb, B:276:0x06ff, B:278:0x0710, B:281:0x071c, B:283:0x072e, B:285:0x073d, B:286:0x0741, B:287:0x0746, B:289:0x0755, B:290:0x075a, B:279:0x0714, B:235:0x05f2, B:237:0x0604, B:238:0x0610, B:225:0x05be, B:216:0x0598, B:210:0x056b, B:211:0x056e, B:213:0x058b, B:198:0x053d, B:184:0x04d2, B:188:0x04da, B:190:0x04f7, B:191:0x0517, B:176:0x04ae, B:167:0x0487, B:158:0x0460, B:152:0x0433, B:153:0x0436, B:155:0x0453, B:141:0x03f8, B:132:0x03c6, B:133:0x03c9, B:135:0x03e6, B:120:0x0397, B:107:0x026a, B:110:0x0281, B:112:0x02dc, B:114:0x0336, B:94:0x021b, B:57:0x0155, B:70:0x0198, B:71:0x019a, B:88:0x01fc, B:91:0x020b, B:74:0x01a1, B:75:0x01a9, B:76:0x01b1, B:77:0x01b9, B:78:0x01c1, B:79:0x01c9, B:80:0x01d0, B:81:0x01d7, B:82:0x01de, B:83:0x01e4, B:84:0x01ea, B:86:0x01f3, B:65:0x0179, B:66:0x0180, B:67:0x0186, B:68:0x018c, B:69:0x0192, B:26:0x0082, B:30:0x00a9, B:36:0x00c5, B:39:0x00d0, B:45:0x00ed, B:43:0x00e5, B:11:0x004b), top: B:299:0x0014, inners: #0, #1, #3 }] */
    /* JADX WARN: Code duplicated, block: B:78:0x01c1 A[Catch: Exception -> 0x0767, TryCatch #2 {Exception -> 0x0767, blocks: (B:3:0x0014, B:7:0x002a, B:9:0x0044, B:13:0x0054, B:19:0x0066, B:22:0x0071, B:27:0x0088, B:46:0x0119, B:48:0x012e, B:50:0x0138, B:56:0x0149, B:93:0x0218, B:96:0x0224, B:101:0x023b, B:106:0x0255, B:117:0x0390, B:126:0x03a6, B:129:0x03b2, B:131:0x03bd, B:130:0x03b8, B:137:0x03ef, B:144:0x0402, B:146:0x0413, B:149:0x041f, B:151:0x042a, B:150:0x0425, B:157:0x045c, B:159:0x0467, B:164:0x0476, B:166:0x0483, B:168:0x048e, B:173:0x049d, B:175:0x04aa, B:177:0x04b5, B:183:0x04c6, B:194:0x0534, B:204:0x054b, B:207:0x0557, B:209:0x0562, B:208:0x055d, B:215:0x0594, B:217:0x059f, B:222:0x05ae, B:224:0x05bb, B:226:0x05c5, B:228:0x05d6, B:234:0x05e6, B:239:0x061c, B:241:0x062e, B:243:0x0643, B:244:0x0658, B:250:0x066e, B:251:0x0679, B:253:0x068b, B:254:0x068e, B:257:0x069f, B:258:0x06a5, B:260:0x06a9, B:262:0x06b1, B:264:0x06bb, B:266:0x06c3, B:267:0x06c9, B:268:0x06cf, B:269:0x06d5, B:271:0x06dc, B:273:0x06e6, B:274:0x06eb, B:276:0x06ff, B:278:0x0710, B:281:0x071c, B:283:0x072e, B:285:0x073d, B:286:0x0741, B:287:0x0746, B:289:0x0755, B:290:0x075a, B:279:0x0714, B:235:0x05f2, B:237:0x0604, B:238:0x0610, B:225:0x05be, B:216:0x0598, B:210:0x056b, B:211:0x056e, B:213:0x058b, B:198:0x053d, B:184:0x04d2, B:188:0x04da, B:190:0x04f7, B:191:0x0517, B:176:0x04ae, B:167:0x0487, B:158:0x0460, B:152:0x0433, B:153:0x0436, B:155:0x0453, B:141:0x03f8, B:132:0x03c6, B:133:0x03c9, B:135:0x03e6, B:120:0x0397, B:107:0x026a, B:110:0x0281, B:112:0x02dc, B:114:0x0336, B:94:0x021b, B:57:0x0155, B:70:0x0198, B:71:0x019a, B:88:0x01fc, B:91:0x020b, B:74:0x01a1, B:75:0x01a9, B:76:0x01b1, B:77:0x01b9, B:78:0x01c1, B:79:0x01c9, B:80:0x01d0, B:81:0x01d7, B:82:0x01de, B:83:0x01e4, B:84:0x01ea, B:86:0x01f3, B:65:0x0179, B:66:0x0180, B:67:0x0186, B:68:0x018c, B:69:0x0192, B:26:0x0082, B:30:0x00a9, B:36:0x00c5, B:39:0x00d0, B:45:0x00ed, B:43:0x00e5, B:11:0x004b), top: B:299:0x0014, inners: #0, #1, #3 }] */
    /* JADX WARN: Code duplicated, block: B:79:0x01c9 A[Catch: Exception -> 0x0767, TryCatch #2 {Exception -> 0x0767, blocks: (B:3:0x0014, B:7:0x002a, B:9:0x0044, B:13:0x0054, B:19:0x0066, B:22:0x0071, B:27:0x0088, B:46:0x0119, B:48:0x012e, B:50:0x0138, B:56:0x0149, B:93:0x0218, B:96:0x0224, B:101:0x023b, B:106:0x0255, B:117:0x0390, B:126:0x03a6, B:129:0x03b2, B:131:0x03bd, B:130:0x03b8, B:137:0x03ef, B:144:0x0402, B:146:0x0413, B:149:0x041f, B:151:0x042a, B:150:0x0425, B:157:0x045c, B:159:0x0467, B:164:0x0476, B:166:0x0483, B:168:0x048e, B:173:0x049d, B:175:0x04aa, B:177:0x04b5, B:183:0x04c6, B:194:0x0534, B:204:0x054b, B:207:0x0557, B:209:0x0562, B:208:0x055d, B:215:0x0594, B:217:0x059f, B:222:0x05ae, B:224:0x05bb, B:226:0x05c5, B:228:0x05d6, B:234:0x05e6, B:239:0x061c, B:241:0x062e, B:243:0x0643, B:244:0x0658, B:250:0x066e, B:251:0x0679, B:253:0x068b, B:254:0x068e, B:257:0x069f, B:258:0x06a5, B:260:0x06a9, B:262:0x06b1, B:264:0x06bb, B:266:0x06c3, B:267:0x06c9, B:268:0x06cf, B:269:0x06d5, B:271:0x06dc, B:273:0x06e6, B:274:0x06eb, B:276:0x06ff, B:278:0x0710, B:281:0x071c, B:283:0x072e, B:285:0x073d, B:286:0x0741, B:287:0x0746, B:289:0x0755, B:290:0x075a, B:279:0x0714, B:235:0x05f2, B:237:0x0604, B:238:0x0610, B:225:0x05be, B:216:0x0598, B:210:0x056b, B:211:0x056e, B:213:0x058b, B:198:0x053d, B:184:0x04d2, B:188:0x04da, B:190:0x04f7, B:191:0x0517, B:176:0x04ae, B:167:0x0487, B:158:0x0460, B:152:0x0433, B:153:0x0436, B:155:0x0453, B:141:0x03f8, B:132:0x03c6, B:133:0x03c9, B:135:0x03e6, B:120:0x0397, B:107:0x026a, B:110:0x0281, B:112:0x02dc, B:114:0x0336, B:94:0x021b, B:57:0x0155, B:70:0x0198, B:71:0x019a, B:88:0x01fc, B:91:0x020b, B:74:0x01a1, B:75:0x01a9, B:76:0x01b1, B:77:0x01b9, B:78:0x01c1, B:79:0x01c9, B:80:0x01d0, B:81:0x01d7, B:82:0x01de, B:83:0x01e4, B:84:0x01ea, B:86:0x01f3, B:65:0x0179, B:66:0x0180, B:67:0x0186, B:68:0x018c, B:69:0x0192, B:26:0x0082, B:30:0x00a9, B:36:0x00c5, B:39:0x00d0, B:45:0x00ed, B:43:0x00e5, B:11:0x004b), top: B:299:0x0014, inners: #0, #1, #3 }] */
    /* JADX WARN: Code duplicated, block: B:80:0x01d0 A[Catch: Exception -> 0x0767, TryCatch #2 {Exception -> 0x0767, blocks: (B:3:0x0014, B:7:0x002a, B:9:0x0044, B:13:0x0054, B:19:0x0066, B:22:0x0071, B:27:0x0088, B:46:0x0119, B:48:0x012e, B:50:0x0138, B:56:0x0149, B:93:0x0218, B:96:0x0224, B:101:0x023b, B:106:0x0255, B:117:0x0390, B:126:0x03a6, B:129:0x03b2, B:131:0x03bd, B:130:0x03b8, B:137:0x03ef, B:144:0x0402, B:146:0x0413, B:149:0x041f, B:151:0x042a, B:150:0x0425, B:157:0x045c, B:159:0x0467, B:164:0x0476, B:166:0x0483, B:168:0x048e, B:173:0x049d, B:175:0x04aa, B:177:0x04b5, B:183:0x04c6, B:194:0x0534, B:204:0x054b, B:207:0x0557, B:209:0x0562, B:208:0x055d, B:215:0x0594, B:217:0x059f, B:222:0x05ae, B:224:0x05bb, B:226:0x05c5, B:228:0x05d6, B:234:0x05e6, B:239:0x061c, B:241:0x062e, B:243:0x0643, B:244:0x0658, B:250:0x066e, B:251:0x0679, B:253:0x068b, B:254:0x068e, B:257:0x069f, B:258:0x06a5, B:260:0x06a9, B:262:0x06b1, B:264:0x06bb, B:266:0x06c3, B:267:0x06c9, B:268:0x06cf, B:269:0x06d5, B:271:0x06dc, B:273:0x06e6, B:274:0x06eb, B:276:0x06ff, B:278:0x0710, B:281:0x071c, B:283:0x072e, B:285:0x073d, B:286:0x0741, B:287:0x0746, B:289:0x0755, B:290:0x075a, B:279:0x0714, B:235:0x05f2, B:237:0x0604, B:238:0x0610, B:225:0x05be, B:216:0x0598, B:210:0x056b, B:211:0x056e, B:213:0x058b, B:198:0x053d, B:184:0x04d2, B:188:0x04da, B:190:0x04f7, B:191:0x0517, B:176:0x04ae, B:167:0x0487, B:158:0x0460, B:152:0x0433, B:153:0x0436, B:155:0x0453, B:141:0x03f8, B:132:0x03c6, B:133:0x03c9, B:135:0x03e6, B:120:0x0397, B:107:0x026a, B:110:0x0281, B:112:0x02dc, B:114:0x0336, B:94:0x021b, B:57:0x0155, B:70:0x0198, B:71:0x019a, B:88:0x01fc, B:91:0x020b, B:74:0x01a1, B:75:0x01a9, B:76:0x01b1, B:77:0x01b9, B:78:0x01c1, B:79:0x01c9, B:80:0x01d0, B:81:0x01d7, B:82:0x01de, B:83:0x01e4, B:84:0x01ea, B:86:0x01f3, B:65:0x0179, B:66:0x0180, B:67:0x0186, B:68:0x018c, B:69:0x0192, B:26:0x0082, B:30:0x00a9, B:36:0x00c5, B:39:0x00d0, B:45:0x00ed, B:43:0x00e5, B:11:0x004b), top: B:299:0x0014, inners: #0, #1, #3 }] */
    /* JADX WARN: Code duplicated, block: B:81:0x01d7 A[Catch: Exception -> 0x0767, TryCatch #2 {Exception -> 0x0767, blocks: (B:3:0x0014, B:7:0x002a, B:9:0x0044, B:13:0x0054, B:19:0x0066, B:22:0x0071, B:27:0x0088, B:46:0x0119, B:48:0x012e, B:50:0x0138, B:56:0x0149, B:93:0x0218, B:96:0x0224, B:101:0x023b, B:106:0x0255, B:117:0x0390, B:126:0x03a6, B:129:0x03b2, B:131:0x03bd, B:130:0x03b8, B:137:0x03ef, B:144:0x0402, B:146:0x0413, B:149:0x041f, B:151:0x042a, B:150:0x0425, B:157:0x045c, B:159:0x0467, B:164:0x0476, B:166:0x0483, B:168:0x048e, B:173:0x049d, B:175:0x04aa, B:177:0x04b5, B:183:0x04c6, B:194:0x0534, B:204:0x054b, B:207:0x0557, B:209:0x0562, B:208:0x055d, B:215:0x0594, B:217:0x059f, B:222:0x05ae, B:224:0x05bb, B:226:0x05c5, B:228:0x05d6, B:234:0x05e6, B:239:0x061c, B:241:0x062e, B:243:0x0643, B:244:0x0658, B:250:0x066e, B:251:0x0679, B:253:0x068b, B:254:0x068e, B:257:0x069f, B:258:0x06a5, B:260:0x06a9, B:262:0x06b1, B:264:0x06bb, B:266:0x06c3, B:267:0x06c9, B:268:0x06cf, B:269:0x06d5, B:271:0x06dc, B:273:0x06e6, B:274:0x06eb, B:276:0x06ff, B:278:0x0710, B:281:0x071c, B:283:0x072e, B:285:0x073d, B:286:0x0741, B:287:0x0746, B:289:0x0755, B:290:0x075a, B:279:0x0714, B:235:0x05f2, B:237:0x0604, B:238:0x0610, B:225:0x05be, B:216:0x0598, B:210:0x056b, B:211:0x056e, B:213:0x058b, B:198:0x053d, B:184:0x04d2, B:188:0x04da, B:190:0x04f7, B:191:0x0517, B:176:0x04ae, B:167:0x0487, B:158:0x0460, B:152:0x0433, B:153:0x0436, B:155:0x0453, B:141:0x03f8, B:132:0x03c6, B:133:0x03c9, B:135:0x03e6, B:120:0x0397, B:107:0x026a, B:110:0x0281, B:112:0x02dc, B:114:0x0336, B:94:0x021b, B:57:0x0155, B:70:0x0198, B:71:0x019a, B:88:0x01fc, B:91:0x020b, B:74:0x01a1, B:75:0x01a9, B:76:0x01b1, B:77:0x01b9, B:78:0x01c1, B:79:0x01c9, B:80:0x01d0, B:81:0x01d7, B:82:0x01de, B:83:0x01e4, B:84:0x01ea, B:86:0x01f3, B:65:0x0179, B:66:0x0180, B:67:0x0186, B:68:0x018c, B:69:0x0192, B:26:0x0082, B:30:0x00a9, B:36:0x00c5, B:39:0x00d0, B:45:0x00ed, B:43:0x00e5, B:11:0x004b), top: B:299:0x0014, inners: #0, #1, #3 }] */
    /* JADX WARN: Code duplicated, block: B:82:0x01de A[Catch: Exception -> 0x0767, TryCatch #2 {Exception -> 0x0767, blocks: (B:3:0x0014, B:7:0x002a, B:9:0x0044, B:13:0x0054, B:19:0x0066, B:22:0x0071, B:27:0x0088, B:46:0x0119, B:48:0x012e, B:50:0x0138, B:56:0x0149, B:93:0x0218, B:96:0x0224, B:101:0x023b, B:106:0x0255, B:117:0x0390, B:126:0x03a6, B:129:0x03b2, B:131:0x03bd, B:130:0x03b8, B:137:0x03ef, B:144:0x0402, B:146:0x0413, B:149:0x041f, B:151:0x042a, B:150:0x0425, B:157:0x045c, B:159:0x0467, B:164:0x0476, B:166:0x0483, B:168:0x048e, B:173:0x049d, B:175:0x04aa, B:177:0x04b5, B:183:0x04c6, B:194:0x0534, B:204:0x054b, B:207:0x0557, B:209:0x0562, B:208:0x055d, B:215:0x0594, B:217:0x059f, B:222:0x05ae, B:224:0x05bb, B:226:0x05c5, B:228:0x05d6, B:234:0x05e6, B:239:0x061c, B:241:0x062e, B:243:0x0643, B:244:0x0658, B:250:0x066e, B:251:0x0679, B:253:0x068b, B:254:0x068e, B:257:0x069f, B:258:0x06a5, B:260:0x06a9, B:262:0x06b1, B:264:0x06bb, B:266:0x06c3, B:267:0x06c9, B:268:0x06cf, B:269:0x06d5, B:271:0x06dc, B:273:0x06e6, B:274:0x06eb, B:276:0x06ff, B:278:0x0710, B:281:0x071c, B:283:0x072e, B:285:0x073d, B:286:0x0741, B:287:0x0746, B:289:0x0755, B:290:0x075a, B:279:0x0714, B:235:0x05f2, B:237:0x0604, B:238:0x0610, B:225:0x05be, B:216:0x0598, B:210:0x056b, B:211:0x056e, B:213:0x058b, B:198:0x053d, B:184:0x04d2, B:188:0x04da, B:190:0x04f7, B:191:0x0517, B:176:0x04ae, B:167:0x0487, B:158:0x0460, B:152:0x0433, B:153:0x0436, B:155:0x0453, B:141:0x03f8, B:132:0x03c6, B:133:0x03c9, B:135:0x03e6, B:120:0x0397, B:107:0x026a, B:110:0x0281, B:112:0x02dc, B:114:0x0336, B:94:0x021b, B:57:0x0155, B:70:0x0198, B:71:0x019a, B:88:0x01fc, B:91:0x020b, B:74:0x01a1, B:75:0x01a9, B:76:0x01b1, B:77:0x01b9, B:78:0x01c1, B:79:0x01c9, B:80:0x01d0, B:81:0x01d7, B:82:0x01de, B:83:0x01e4, B:84:0x01ea, B:86:0x01f3, B:65:0x0179, B:66:0x0180, B:67:0x0186, B:68:0x018c, B:69:0x0192, B:26:0x0082, B:30:0x00a9, B:36:0x00c5, B:39:0x00d0, B:45:0x00ed, B:43:0x00e5, B:11:0x004b), top: B:299:0x0014, inners: #0, #1, #3 }] */
    /* JADX WARN: Code duplicated, block: B:83:0x01e4 A[Catch: Exception -> 0x0767, TryCatch #2 {Exception -> 0x0767, blocks: (B:3:0x0014, B:7:0x002a, B:9:0x0044, B:13:0x0054, B:19:0x0066, B:22:0x0071, B:27:0x0088, B:46:0x0119, B:48:0x012e, B:50:0x0138, B:56:0x0149, B:93:0x0218, B:96:0x0224, B:101:0x023b, B:106:0x0255, B:117:0x0390, B:126:0x03a6, B:129:0x03b2, B:131:0x03bd, B:130:0x03b8, B:137:0x03ef, B:144:0x0402, B:146:0x0413, B:149:0x041f, B:151:0x042a, B:150:0x0425, B:157:0x045c, B:159:0x0467, B:164:0x0476, B:166:0x0483, B:168:0x048e, B:173:0x049d, B:175:0x04aa, B:177:0x04b5, B:183:0x04c6, B:194:0x0534, B:204:0x054b, B:207:0x0557, B:209:0x0562, B:208:0x055d, B:215:0x0594, B:217:0x059f, B:222:0x05ae, B:224:0x05bb, B:226:0x05c5, B:228:0x05d6, B:234:0x05e6, B:239:0x061c, B:241:0x062e, B:243:0x0643, B:244:0x0658, B:250:0x066e, B:251:0x0679, B:253:0x068b, B:254:0x068e, B:257:0x069f, B:258:0x06a5, B:260:0x06a9, B:262:0x06b1, B:264:0x06bb, B:266:0x06c3, B:267:0x06c9, B:268:0x06cf, B:269:0x06d5, B:271:0x06dc, B:273:0x06e6, B:274:0x06eb, B:276:0x06ff, B:278:0x0710, B:281:0x071c, B:283:0x072e, B:285:0x073d, B:286:0x0741, B:287:0x0746, B:289:0x0755, B:290:0x075a, B:279:0x0714, B:235:0x05f2, B:237:0x0604, B:238:0x0610, B:225:0x05be, B:216:0x0598, B:210:0x056b, B:211:0x056e, B:213:0x058b, B:198:0x053d, B:184:0x04d2, B:188:0x04da, B:190:0x04f7, B:191:0x0517, B:176:0x04ae, B:167:0x0487, B:158:0x0460, B:152:0x0433, B:153:0x0436, B:155:0x0453, B:141:0x03f8, B:132:0x03c6, B:133:0x03c9, B:135:0x03e6, B:120:0x0397, B:107:0x026a, B:110:0x0281, B:112:0x02dc, B:114:0x0336, B:94:0x021b, B:57:0x0155, B:70:0x0198, B:71:0x019a, B:88:0x01fc, B:91:0x020b, B:74:0x01a1, B:75:0x01a9, B:76:0x01b1, B:77:0x01b9, B:78:0x01c1, B:79:0x01c9, B:80:0x01d0, B:81:0x01d7, B:82:0x01de, B:83:0x01e4, B:84:0x01ea, B:86:0x01f3, B:65:0x0179, B:66:0x0180, B:67:0x0186, B:68:0x018c, B:69:0x0192, B:26:0x0082, B:30:0x00a9, B:36:0x00c5, B:39:0x00d0, B:45:0x00ed, B:43:0x00e5, B:11:0x004b), top: B:299:0x0014, inners: #0, #1, #3 }] */
    /* JADX WARN: Code duplicated, block: B:84:0x01ea A[Catch: Exception -> 0x0767, TryCatch #2 {Exception -> 0x0767, blocks: (B:3:0x0014, B:7:0x002a, B:9:0x0044, B:13:0x0054, B:19:0x0066, B:22:0x0071, B:27:0x0088, B:46:0x0119, B:48:0x012e, B:50:0x0138, B:56:0x0149, B:93:0x0218, B:96:0x0224, B:101:0x023b, B:106:0x0255, B:117:0x0390, B:126:0x03a6, B:129:0x03b2, B:131:0x03bd, B:130:0x03b8, B:137:0x03ef, B:144:0x0402, B:146:0x0413, B:149:0x041f, B:151:0x042a, B:150:0x0425, B:157:0x045c, B:159:0x0467, B:164:0x0476, B:166:0x0483, B:168:0x048e, B:173:0x049d, B:175:0x04aa, B:177:0x04b5, B:183:0x04c6, B:194:0x0534, B:204:0x054b, B:207:0x0557, B:209:0x0562, B:208:0x055d, B:215:0x0594, B:217:0x059f, B:222:0x05ae, B:224:0x05bb, B:226:0x05c5, B:228:0x05d6, B:234:0x05e6, B:239:0x061c, B:241:0x062e, B:243:0x0643, B:244:0x0658, B:250:0x066e, B:251:0x0679, B:253:0x068b, B:254:0x068e, B:257:0x069f, B:258:0x06a5, B:260:0x06a9, B:262:0x06b1, B:264:0x06bb, B:266:0x06c3, B:267:0x06c9, B:268:0x06cf, B:269:0x06d5, B:271:0x06dc, B:273:0x06e6, B:274:0x06eb, B:276:0x06ff, B:278:0x0710, B:281:0x071c, B:283:0x072e, B:285:0x073d, B:286:0x0741, B:287:0x0746, B:289:0x0755, B:290:0x075a, B:279:0x0714, B:235:0x05f2, B:237:0x0604, B:238:0x0610, B:225:0x05be, B:216:0x0598, B:210:0x056b, B:211:0x056e, B:213:0x058b, B:198:0x053d, B:184:0x04d2, B:188:0x04da, B:190:0x04f7, B:191:0x0517, B:176:0x04ae, B:167:0x0487, B:158:0x0460, B:152:0x0433, B:153:0x0436, B:155:0x0453, B:141:0x03f8, B:132:0x03c6, B:133:0x03c9, B:135:0x03e6, B:120:0x0397, B:107:0x026a, B:110:0x0281, B:112:0x02dc, B:114:0x0336, B:94:0x021b, B:57:0x0155, B:70:0x0198, B:71:0x019a, B:88:0x01fc, B:91:0x020b, B:74:0x01a1, B:75:0x01a9, B:76:0x01b1, B:77:0x01b9, B:78:0x01c1, B:79:0x01c9, B:80:0x01d0, B:81:0x01d7, B:82:0x01de, B:83:0x01e4, B:84:0x01ea, B:86:0x01f3, B:65:0x0179, B:66:0x0180, B:67:0x0186, B:68:0x018c, B:69:0x0192, B:26:0x0082, B:30:0x00a9, B:36:0x00c5, B:39:0x00d0, B:45:0x00ed, B:43:0x00e5, B:11:0x004b), top: B:299:0x0014, inners: #0, #1, #3 }] */
    /* JADX WARN: Code duplicated, block: B:86:0x01f3 A[Catch: Exception -> 0x0767, TryCatch #2 {Exception -> 0x0767, blocks: (B:3:0x0014, B:7:0x002a, B:9:0x0044, B:13:0x0054, B:19:0x0066, B:22:0x0071, B:27:0x0088, B:46:0x0119, B:48:0x012e, B:50:0x0138, B:56:0x0149, B:93:0x0218, B:96:0x0224, B:101:0x023b, B:106:0x0255, B:117:0x0390, B:126:0x03a6, B:129:0x03b2, B:131:0x03bd, B:130:0x03b8, B:137:0x03ef, B:144:0x0402, B:146:0x0413, B:149:0x041f, B:151:0x042a, B:150:0x0425, B:157:0x045c, B:159:0x0467, B:164:0x0476, B:166:0x0483, B:168:0x048e, B:173:0x049d, B:175:0x04aa, B:177:0x04b5, B:183:0x04c6, B:194:0x0534, B:204:0x054b, B:207:0x0557, B:209:0x0562, B:208:0x055d, B:215:0x0594, B:217:0x059f, B:222:0x05ae, B:224:0x05bb, B:226:0x05c5, B:228:0x05d6, B:234:0x05e6, B:239:0x061c, B:241:0x062e, B:243:0x0643, B:244:0x0658, B:250:0x066e, B:251:0x0679, B:253:0x068b, B:254:0x068e, B:257:0x069f, B:258:0x06a5, B:260:0x06a9, B:262:0x06b1, B:264:0x06bb, B:266:0x06c3, B:267:0x06c9, B:268:0x06cf, B:269:0x06d5, B:271:0x06dc, B:273:0x06e6, B:274:0x06eb, B:276:0x06ff, B:278:0x0710, B:281:0x071c, B:283:0x072e, B:285:0x073d, B:286:0x0741, B:287:0x0746, B:289:0x0755, B:290:0x075a, B:279:0x0714, B:235:0x05f2, B:237:0x0604, B:238:0x0610, B:225:0x05be, B:216:0x0598, B:210:0x056b, B:211:0x056e, B:213:0x058b, B:198:0x053d, B:184:0x04d2, B:188:0x04da, B:190:0x04f7, B:191:0x0517, B:176:0x04ae, B:167:0x0487, B:158:0x0460, B:152:0x0433, B:153:0x0436, B:155:0x0453, B:141:0x03f8, B:132:0x03c6, B:133:0x03c9, B:135:0x03e6, B:120:0x0397, B:107:0x026a, B:110:0x0281, B:112:0x02dc, B:114:0x0336, B:94:0x021b, B:57:0x0155, B:70:0x0198, B:71:0x019a, B:88:0x01fc, B:91:0x020b, B:74:0x01a1, B:75:0x01a9, B:76:0x01b1, B:77:0x01b9, B:78:0x01c1, B:79:0x01c9, B:80:0x01d0, B:81:0x01d7, B:82:0x01de, B:83:0x01e4, B:84:0x01ea, B:86:0x01f3, B:65:0x0179, B:66:0x0180, B:67:0x0186, B:68:0x018c, B:69:0x0192, B:26:0x0082, B:30:0x00a9, B:36:0x00c5, B:39:0x00d0, B:45:0x00ed, B:43:0x00e5, B:11:0x004b), top: B:299:0x0014, inners: #0, #1, #3 }] */
    /* JADX WARN: Code duplicated, block: B:88:0x01fc A[Catch: Exception -> 0x0767, TryCatch #2 {Exception -> 0x0767, blocks: (B:3:0x0014, B:7:0x002a, B:9:0x0044, B:13:0x0054, B:19:0x0066, B:22:0x0071, B:27:0x0088, B:46:0x0119, B:48:0x012e, B:50:0x0138, B:56:0x0149, B:93:0x0218, B:96:0x0224, B:101:0x023b, B:106:0x0255, B:117:0x0390, B:126:0x03a6, B:129:0x03b2, B:131:0x03bd, B:130:0x03b8, B:137:0x03ef, B:144:0x0402, B:146:0x0413, B:149:0x041f, B:151:0x042a, B:150:0x0425, B:157:0x045c, B:159:0x0467, B:164:0x0476, B:166:0x0483, B:168:0x048e, B:173:0x049d, B:175:0x04aa, B:177:0x04b5, B:183:0x04c6, B:194:0x0534, B:204:0x054b, B:207:0x0557, B:209:0x0562, B:208:0x055d, B:215:0x0594, B:217:0x059f, B:222:0x05ae, B:224:0x05bb, B:226:0x05c5, B:228:0x05d6, B:234:0x05e6, B:239:0x061c, B:241:0x062e, B:243:0x0643, B:244:0x0658, B:250:0x066e, B:251:0x0679, B:253:0x068b, B:254:0x068e, B:257:0x069f, B:258:0x06a5, B:260:0x06a9, B:262:0x06b1, B:264:0x06bb, B:266:0x06c3, B:267:0x06c9, B:268:0x06cf, B:269:0x06d5, B:271:0x06dc, B:273:0x06e6, B:274:0x06eb, B:276:0x06ff, B:278:0x0710, B:281:0x071c, B:283:0x072e, B:285:0x073d, B:286:0x0741, B:287:0x0746, B:289:0x0755, B:290:0x075a, B:279:0x0714, B:235:0x05f2, B:237:0x0604, B:238:0x0610, B:225:0x05be, B:216:0x0598, B:210:0x056b, B:211:0x056e, B:213:0x058b, B:198:0x053d, B:184:0x04d2, B:188:0x04da, B:190:0x04f7, B:191:0x0517, B:176:0x04ae, B:167:0x0487, B:158:0x0460, B:152:0x0433, B:153:0x0436, B:155:0x0453, B:141:0x03f8, B:132:0x03c6, B:133:0x03c9, B:135:0x03e6, B:120:0x0397, B:107:0x026a, B:110:0x0281, B:112:0x02dc, B:114:0x0336, B:94:0x021b, B:57:0x0155, B:70:0x0198, B:71:0x019a, B:88:0x01fc, B:91:0x020b, B:74:0x01a1, B:75:0x01a9, B:76:0x01b1, B:77:0x01b9, B:78:0x01c1, B:79:0x01c9, B:80:0x01d0, B:81:0x01d7, B:82:0x01de, B:83:0x01e4, B:84:0x01ea, B:86:0x01f3, B:65:0x0179, B:66:0x0180, B:67:0x0186, B:68:0x018c, B:69:0x0192, B:26:0x0082, B:30:0x00a9, B:36:0x00c5, B:39:0x00d0, B:45:0x00ed, B:43:0x00e5, B:11:0x004b), top: B:299:0x0014, inners: #0, #1, #3 }] */
    /* JADX WARN: Code duplicated, block: B:91:0x020b A[Catch: Exception -> 0x0767, TryCatch #2 {Exception -> 0x0767, blocks: (B:3:0x0014, B:7:0x002a, B:9:0x0044, B:13:0x0054, B:19:0x0066, B:22:0x0071, B:27:0x0088, B:46:0x0119, B:48:0x012e, B:50:0x0138, B:56:0x0149, B:93:0x0218, B:96:0x0224, B:101:0x023b, B:106:0x0255, B:117:0x0390, B:126:0x03a6, B:129:0x03b2, B:131:0x03bd, B:130:0x03b8, B:137:0x03ef, B:144:0x0402, B:146:0x0413, B:149:0x041f, B:151:0x042a, B:150:0x0425, B:157:0x045c, B:159:0x0467, B:164:0x0476, B:166:0x0483, B:168:0x048e, B:173:0x049d, B:175:0x04aa, B:177:0x04b5, B:183:0x04c6, B:194:0x0534, B:204:0x054b, B:207:0x0557, B:209:0x0562, B:208:0x055d, B:215:0x0594, B:217:0x059f, B:222:0x05ae, B:224:0x05bb, B:226:0x05c5, B:228:0x05d6, B:234:0x05e6, B:239:0x061c, B:241:0x062e, B:243:0x0643, B:244:0x0658, B:250:0x066e, B:251:0x0679, B:253:0x068b, B:254:0x068e, B:257:0x069f, B:258:0x06a5, B:260:0x06a9, B:262:0x06b1, B:264:0x06bb, B:266:0x06c3, B:267:0x06c9, B:268:0x06cf, B:269:0x06d5, B:271:0x06dc, B:273:0x06e6, B:274:0x06eb, B:276:0x06ff, B:278:0x0710, B:281:0x071c, B:283:0x072e, B:285:0x073d, B:286:0x0741, B:287:0x0746, B:289:0x0755, B:290:0x075a, B:279:0x0714, B:235:0x05f2, B:237:0x0604, B:238:0x0610, B:225:0x05be, B:216:0x0598, B:210:0x056b, B:211:0x056e, B:213:0x058b, B:198:0x053d, B:184:0x04d2, B:188:0x04da, B:190:0x04f7, B:191:0x0517, B:176:0x04ae, B:167:0x0487, B:158:0x0460, B:152:0x0433, B:153:0x0436, B:155:0x0453, B:141:0x03f8, B:132:0x03c6, B:133:0x03c9, B:135:0x03e6, B:120:0x0397, B:107:0x026a, B:110:0x0281, B:112:0x02dc, B:114:0x0336, B:94:0x021b, B:57:0x0155, B:70:0x0198, B:71:0x019a, B:88:0x01fc, B:91:0x020b, B:74:0x01a1, B:75:0x01a9, B:76:0x01b1, B:77:0x01b9, B:78:0x01c1, B:79:0x01c9, B:80:0x01d0, B:81:0x01d7, B:82:0x01de, B:83:0x01e4, B:84:0x01ea, B:86:0x01f3, B:65:0x0179, B:66:0x0180, B:67:0x0186, B:68:0x018c, B:69:0x0192, B:26:0x0082, B:30:0x00a9, B:36:0x00c5, B:39:0x00d0, B:45:0x00ed, B:43:0x00e5, B:11:0x004b), top: B:299:0x0014, inners: #0, #1, #3 }] */
    /* JADX WARN: Code duplicated, block: B:93:0x0218 A[Catch: Exception -> 0x0767, TryCatch #2 {Exception -> 0x0767, blocks: (B:3:0x0014, B:7:0x002a, B:9:0x0044, B:13:0x0054, B:19:0x0066, B:22:0x0071, B:27:0x0088, B:46:0x0119, B:48:0x012e, B:50:0x0138, B:56:0x0149, B:93:0x0218, B:96:0x0224, B:101:0x023b, B:106:0x0255, B:117:0x0390, B:126:0x03a6, B:129:0x03b2, B:131:0x03bd, B:130:0x03b8, B:137:0x03ef, B:144:0x0402, B:146:0x0413, B:149:0x041f, B:151:0x042a, B:150:0x0425, B:157:0x045c, B:159:0x0467, B:164:0x0476, B:166:0x0483, B:168:0x048e, B:173:0x049d, B:175:0x04aa, B:177:0x04b5, B:183:0x04c6, B:194:0x0534, B:204:0x054b, B:207:0x0557, B:209:0x0562, B:208:0x055d, B:215:0x0594, B:217:0x059f, B:222:0x05ae, B:224:0x05bb, B:226:0x05c5, B:228:0x05d6, B:234:0x05e6, B:239:0x061c, B:241:0x062e, B:243:0x0643, B:244:0x0658, B:250:0x066e, B:251:0x0679, B:253:0x068b, B:254:0x068e, B:257:0x069f, B:258:0x06a5, B:260:0x06a9, B:262:0x06b1, B:264:0x06bb, B:266:0x06c3, B:267:0x06c9, B:268:0x06cf, B:269:0x06d5, B:271:0x06dc, B:273:0x06e6, B:274:0x06eb, B:276:0x06ff, B:278:0x0710, B:281:0x071c, B:283:0x072e, B:285:0x073d, B:286:0x0741, B:287:0x0746, B:289:0x0755, B:290:0x075a, B:279:0x0714, B:235:0x05f2, B:237:0x0604, B:238:0x0610, B:225:0x05be, B:216:0x0598, B:210:0x056b, B:211:0x056e, B:213:0x058b, B:198:0x053d, B:184:0x04d2, B:188:0x04da, B:190:0x04f7, B:191:0x0517, B:176:0x04ae, B:167:0x0487, B:158:0x0460, B:152:0x0433, B:153:0x0436, B:155:0x0453, B:141:0x03f8, B:132:0x03c6, B:133:0x03c9, B:135:0x03e6, B:120:0x0397, B:107:0x026a, B:110:0x0281, B:112:0x02dc, B:114:0x0336, B:94:0x021b, B:57:0x0155, B:70:0x0198, B:71:0x019a, B:88:0x01fc, B:91:0x020b, B:74:0x01a1, B:75:0x01a9, B:76:0x01b1, B:77:0x01b9, B:78:0x01c1, B:79:0x01c9, B:80:0x01d0, B:81:0x01d7, B:82:0x01de, B:83:0x01e4, B:84:0x01ea, B:86:0x01f3, B:65:0x0179, B:66:0x0180, B:67:0x0186, B:68:0x018c, B:69:0x0192, B:26:0x0082, B:30:0x00a9, B:36:0x00c5, B:39:0x00d0, B:45:0x00ed, B:43:0x00e5, B:11:0x004b), top: B:299:0x0014, inners: #0, #1, #3 }] */
    /* JADX WARN: Code duplicated, block: B:94:0x021b A[Catch: Exception -> 0x0767, TryCatch #2 {Exception -> 0x0767, blocks: (B:3:0x0014, B:7:0x002a, B:9:0x0044, B:13:0x0054, B:19:0x0066, B:22:0x0071, B:27:0x0088, B:46:0x0119, B:48:0x012e, B:50:0x0138, B:56:0x0149, B:93:0x0218, B:96:0x0224, B:101:0x023b, B:106:0x0255, B:117:0x0390, B:126:0x03a6, B:129:0x03b2, B:131:0x03bd, B:130:0x03b8, B:137:0x03ef, B:144:0x0402, B:146:0x0413, B:149:0x041f, B:151:0x042a, B:150:0x0425, B:157:0x045c, B:159:0x0467, B:164:0x0476, B:166:0x0483, B:168:0x048e, B:173:0x049d, B:175:0x04aa, B:177:0x04b5, B:183:0x04c6, B:194:0x0534, B:204:0x054b, B:207:0x0557, B:209:0x0562, B:208:0x055d, B:215:0x0594, B:217:0x059f, B:222:0x05ae, B:224:0x05bb, B:226:0x05c5, B:228:0x05d6, B:234:0x05e6, B:239:0x061c, B:241:0x062e, B:243:0x0643, B:244:0x0658, B:250:0x066e, B:251:0x0679, B:253:0x068b, B:254:0x068e, B:257:0x069f, B:258:0x06a5, B:260:0x06a9, B:262:0x06b1, B:264:0x06bb, B:266:0x06c3, B:267:0x06c9, B:268:0x06cf, B:269:0x06d5, B:271:0x06dc, B:273:0x06e6, B:274:0x06eb, B:276:0x06ff, B:278:0x0710, B:281:0x071c, B:283:0x072e, B:285:0x073d, B:286:0x0741, B:287:0x0746, B:289:0x0755, B:290:0x075a, B:279:0x0714, B:235:0x05f2, B:237:0x0604, B:238:0x0610, B:225:0x05be, B:216:0x0598, B:210:0x056b, B:211:0x056e, B:213:0x058b, B:198:0x053d, B:184:0x04d2, B:188:0x04da, B:190:0x04f7, B:191:0x0517, B:176:0x04ae, B:167:0x0487, B:158:0x0460, B:152:0x0433, B:153:0x0436, B:155:0x0453, B:141:0x03f8, B:132:0x03c6, B:133:0x03c9, B:135:0x03e6, B:120:0x0397, B:107:0x026a, B:110:0x0281, B:112:0x02dc, B:114:0x0336, B:94:0x021b, B:57:0x0155, B:70:0x0198, B:71:0x019a, B:88:0x01fc, B:91:0x020b, B:74:0x01a1, B:75:0x01a9, B:76:0x01b1, B:77:0x01b9, B:78:0x01c1, B:79:0x01c9, B:80:0x01d0, B:81:0x01d7, B:82:0x01de, B:83:0x01e4, B:84:0x01ea, B:86:0x01f3, B:65:0x0179, B:66:0x0180, B:67:0x0186, B:68:0x018c, B:69:0x0192, B:26:0x0082, B:30:0x00a9, B:36:0x00c5, B:39:0x00d0, B:45:0x00ed, B:43:0x00e5, B:11:0x004b), top: B:299:0x0014, inners: #0, #1, #3 }] */
    /* JADX WARN: Code duplicated, block: B:96:0x0224 A[Catch: Exception -> 0x0767, TryCatch #2 {Exception -> 0x0767, blocks: (B:3:0x0014, B:7:0x002a, B:9:0x0044, B:13:0x0054, B:19:0x0066, B:22:0x0071, B:27:0x0088, B:46:0x0119, B:48:0x012e, B:50:0x0138, B:56:0x0149, B:93:0x0218, B:96:0x0224, B:101:0x023b, B:106:0x0255, B:117:0x0390, B:126:0x03a6, B:129:0x03b2, B:131:0x03bd, B:130:0x03b8, B:137:0x03ef, B:144:0x0402, B:146:0x0413, B:149:0x041f, B:151:0x042a, B:150:0x0425, B:157:0x045c, B:159:0x0467, B:164:0x0476, B:166:0x0483, B:168:0x048e, B:173:0x049d, B:175:0x04aa, B:177:0x04b5, B:183:0x04c6, B:194:0x0534, B:204:0x054b, B:207:0x0557, B:209:0x0562, B:208:0x055d, B:215:0x0594, B:217:0x059f, B:222:0x05ae, B:224:0x05bb, B:226:0x05c5, B:228:0x05d6, B:234:0x05e6, B:239:0x061c, B:241:0x062e, B:243:0x0643, B:244:0x0658, B:250:0x066e, B:251:0x0679, B:253:0x068b, B:254:0x068e, B:257:0x069f, B:258:0x06a5, B:260:0x06a9, B:262:0x06b1, B:264:0x06bb, B:266:0x06c3, B:267:0x06c9, B:268:0x06cf, B:269:0x06d5, B:271:0x06dc, B:273:0x06e6, B:274:0x06eb, B:276:0x06ff, B:278:0x0710, B:281:0x071c, B:283:0x072e, B:285:0x073d, B:286:0x0741, B:287:0x0746, B:289:0x0755, B:290:0x075a, B:279:0x0714, B:235:0x05f2, B:237:0x0604, B:238:0x0610, B:225:0x05be, B:216:0x0598, B:210:0x056b, B:211:0x056e, B:213:0x058b, B:198:0x053d, B:184:0x04d2, B:188:0x04da, B:190:0x04f7, B:191:0x0517, B:176:0x04ae, B:167:0x0487, B:158:0x0460, B:152:0x0433, B:153:0x0436, B:155:0x0453, B:141:0x03f8, B:132:0x03c6, B:133:0x03c9, B:135:0x03e6, B:120:0x0397, B:107:0x026a, B:110:0x0281, B:112:0x02dc, B:114:0x0336, B:94:0x021b, B:57:0x0155, B:70:0x0198, B:71:0x019a, B:88:0x01fc, B:91:0x020b, B:74:0x01a1, B:75:0x01a9, B:76:0x01b1, B:77:0x01b9, B:78:0x01c1, B:79:0x01c9, B:80:0x01d0, B:81:0x01d7, B:82:0x01de, B:83:0x01e4, B:84:0x01ea, B:86:0x01f3, B:65:0x0179, B:66:0x0180, B:67:0x0186, B:68:0x018c, B:69:0x0192, B:26:0x0082, B:30:0x00a9, B:36:0x00c5, B:39:0x00d0, B:45:0x00ed, B:43:0x00e5, B:11:0x004b), top: B:299:0x0014, inners: #0, #1, #3 }] */
    /* JADX WARN: Code duplicated, block: B:98:0x0236 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:99:0x0238  */
    /* JADX WARN: Failed to find 'out' block for switch in B:71:0x019a. Please report as an issue. */
    /* JADX WARN: Instruction removed from duplicated block: B:107:0x026a, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:235:0x05f2, please report this as an issue */
    public void intentToSetup(Intent intent) {
        boolean z;
        boolean z2;
        boolean z3;
        int i;
        boolean z4;
        boolean z5;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        Switch r11;
        int i12;
        int i13;
        Switch r12;
        int i14;
        int i15;
        Switch r13;
        boolean z6;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        Switch r3;
        int i21;
        final Switch r0;
        final Switch r4;
        int i22;
        Switch r5;
        String string;
        EditText editText;
        TextView textView;
        TextView textView2;
        String str;
        TextView textView3;
        TextView textView4;
        String string2;
        String string3;
        TextView textView5;
        boolean z7;
        Switch r6;
        boolean z8;
        boolean z9;
        SeekBar seekBar;
        int i23;
        boolean z10;
        boolean z11;
        boolean z12;
        SeekBar seekBar2;
        SeekBar seekBar3;
        final Switch r14;
        final Switch r15;
        boolean z13;
        boolean z14;
        TimePicker timePicker;
        try {
            Log.i(TAG, "intentToSetup");
            Bundle extras = intent.getExtras();
            boolean z15 = extras.getInt(Intents.INTENT_CELSIUS, -1) != 0;
            SharedPreferences sharedPreferences = getSharedPreferences("user", 0);
            final boolean z16 = sharedPreferences.getBoolean(Preferences.KEY_MODEM_DRAGONFLY, false);
            final boolean z17 = sharedPreferences.getBoolean(Preferences.KEY_MODEM_ECO_DEVICE, false);
            boolean z18 = sharedPreferences.getBoolean(Preferences.KEY_BLE_DEVICE, false);
            int i24 = z16 ? Control.workTime : extras.getInt(Intents.INTENT_WORK_TIME, 120);
            if (!z17) {
                z = z15;
                final RadioButton radioButton = (RadioButton) findViewById(R.id.switch_setupWorkUnlimited);
                final RadioButton radioButton2 = (RadioButton) findViewById(R.id.switch_setupWorkTimeLimit);
                if (radioButton != null) {
                    radioButton.setChecked(i24 == 65535);
                    if (!radioButton.isChecked()) {
                        z2 = z17;
                        if (!z2) {
                            z3 = false;
                            this.relativeWorkTimeLayout.setVisibility(0);
                        }
                        radioButton.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.ddinform.advers.activities.settings.SetupBinarActivity$$ExternalSyntheticLambda73
                            @Override // android.widget.CompoundButton.OnCheckedChangeListener
                            public final void onCheckedChanged(CompoundButton compoundButton, boolean z19) {
                                this.f$0.m446xabff6a7e(compoundButton, z19);
                            }
                        });
                        i = i24;
                        z4 = z;
                        z17 = z2;
                        z5 = true;
                        i2 = 120;
                        radioButton.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.settings.SetupBinarActivity$$ExternalSyntheticLambda74
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                this.f$0.m447xb20335dd(z17, radioButton, radioButton2, z16, view);
                            }
                        });
                        radioButton2.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.settings.SetupBinarActivity$$ExternalSyntheticLambda75
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                this.f$0.m448xb807013c(z17, radioButton, radioButton2, view);
                            }
                        });
                    } else if (z17) {
                        z2 = z17;
                    } else {
                        z2 = z17;
                        this.relativeWorkTimeLayout.setVisibility(8);
                        radioButton2.setChecked(false);
                    }
                    z3 = false;
                    radioButton.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.ddinform.advers.activities.settings.SetupBinarActivity$$ExternalSyntheticLambda73
                        @Override // android.widget.CompoundButton.OnCheckedChangeListener
                        public final void onCheckedChanged(CompoundButton compoundButton, boolean z19) {
                            this.f$0.m446xabff6a7e(compoundButton, z19);
                        }
                    });
                    i = i24;
                    z4 = z;
                    z17 = z2;
                    z5 = true;
                    i2 = 120;
                    radioButton.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.settings.SetupBinarActivity$$ExternalSyntheticLambda74
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            this.f$0.m447xb20335dd(z17, radioButton, radioButton2, z16, view);
                        }
                    });
                    radioButton2.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.settings.SetupBinarActivity$$ExternalSyntheticLambda75
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            this.f$0.m448xb807013c(z17, radioButton, radioButton2, view);
                        }
                    });
                }
                Log.i(TAG, "WORK TIME TO PICKER: " + i);
                if (z17) {
                    timePicker = (TimePicker) findViewById(R.id.picker_setupWorkTime);
                    if (timePicker != null) {
                        timePicker.setIs24HourView(Boolean.valueOf(z5));
                        if (i < 10) {
                            i = 10;
                        }
                        if (i == 65535) {
                            i = i2;
                        }
                        timePicker.setHour(i / 60);
                        timePicker.setMinute(i % 60);
                    }
                } else {
                    this.pickerWorkTimeHours.setOnValueChangedListener(new NumberPicker.OnValueChangeListener() { // from class: com.ddinform.advers.activities.settings.SetupBinarActivity$$ExternalSyntheticLambda76
                        @Override // com.shawnlin.numberpicker.NumberPicker.OnValueChangeListener
                        public final void onValueChange(NumberPicker numberPicker, int i25, int i26) {
                            this.f$0.m449xbe0acc9b(z17, numberPicker, i25, i26);
                        }
                    });
                    this.pickerWorkTimeMinutes.setOnValueChangedListener(new NumberPicker.OnValueChangeListener() { // from class: com.ddinform.advers.activities.settings.SetupBinarActivity$$ExternalSyntheticLambda78
                        @Override // com.shawnlin.numberpicker.NumberPicker.OnValueChangeListener
                        public final void onValueChange(NumberPicker numberPicker, int i25, int i26) {
                            this.f$0.m450xc40e97fa(z17, numberPicker, i25, i26);
                        }
                    });
                    i3 = i / 60;
                    if (i3 != 0) {
                        this.pickerWorkTimeHours.setValue(1);
                    } else if (i3 != z5) {
                        this.pickerWorkTimeHours.setValue(2);
                    } else if (i3 != 2) {
                        this.pickerWorkTimeHours.setValue(3);
                    } else if (i3 != 3) {
                        this.pickerWorkTimeHours.setValue(4);
                    } else if (i3 != 4) {
                        this.pickerWorkTimeHours.setValue(5);
                    }
                    switch (i % 60) {
                        case 0:
                            i4 = 1;
                            this.pickerWorkTimeMinutes.setValue(1);
                            i5 = 10;
                            break;
                        case 5:
                            this.pickerWorkTimeMinutes.setValue(2);
                            i5 = 10;
                            i4 = 1;
                            break;
                        case 10:
                            this.pickerWorkTimeMinutes.setValue(3);
                            i5 = 10;
                            i4 = 1;
                            break;
                        case 15:
                            this.pickerWorkTimeMinutes.setValue(4);
                            i5 = 10;
                            i4 = 1;
                            break;
                        case 20:
                            this.pickerWorkTimeMinutes.setValue(5);
                            i5 = 10;
                            i4 = 1;
                            break;
                        case 25:
                            this.pickerWorkTimeMinutes.setValue(6);
                            i5 = 10;
                            i4 = 1;
                            break;
                        case 30:
                            this.pickerWorkTimeMinutes.setValue(7);
                            i5 = 10;
                            i4 = 1;
                            break;
                        case 35:
                            this.pickerWorkTimeMinutes.setValue(8);
                            i5 = 10;
                            i4 = 1;
                            break;
                        case 40:
                            this.pickerWorkTimeMinutes.setValue(9);
                            i5 = 10;
                            i4 = 1;
                            break;
                        case 45:
                            this.pickerWorkTimeMinutes.setValue(10);
                            i5 = 10;
                            i4 = 1;
                            break;
                        case 50:
                            this.pickerWorkTimeMinutes.setValue(11);
                            i5 = 10;
                            i4 = 1;
                            break;
                        case ConstraintLayout.LayoutParams.Table.LAYOUT_GONE_MARGIN_BASELINE /* 55 */:
                            this.pickerWorkTimeMinutes.setValue(12);
                            i5 = 10;
                            i4 = 1;
                            break;
                        default:
                            i4 = 1;
                            i5 = 10;
                            break;
                    }
                    if (i < i5) {
                        this.pickerWorkTimeHours.setValue(i4);
                        this.pickerWorkTimeMinutes.setValue(3);
                    }
                    if (i == 65535) {
                        this.pickerWorkTimeHours.setValue(3);
                        this.pickerWorkTimeMinutes.setValue(1);
                    }
                }
                if (z16) {
                    i6 = Terminal.dragonFlyWarmupMode;
                } else {
                    i6 = extras.getInt(Intents.INTENT_WARM_UP_MODE, 0);
                }
                if (z17) {
                    r14 = (Switch) findViewById(R.id.switch_setupWarmUpAuto);
                    r15 = (Switch) findViewById(R.id.switch_setupWarmUpManual);
                    if (r14 != null) {
                        if (i6 == 2) {
                            z14 = true;
                        } else {
                            z14 = false;
                        }
                        r14.setChecked(z14);
                        r14.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.ddinform.advers.activities.settings.SetupBinarActivity$$ExternalSyntheticLambda79
                            @Override // android.widget.CompoundButton.OnCheckedChangeListener
                            public final void onCheckedChanged(CompoundButton compoundButton, boolean z19) {
                                SetupBinarActivity.lambda$intentToSetup$50(r15, compoundButton, z19);
                            }
                        });
                        r14.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.settings.SetupBinarActivity$$ExternalSyntheticLambda80
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                this.f$0.m451x4e65dd83(z17, view);
                            }
                        });
                    }
                    if (r15 != null) {
                        if (i6 == 3) {
                            z13 = true;
                        } else {
                            z13 = false;
                        }
                        r15.setChecked(z13);
                        r15.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.ddinform.advers.activities.settings.SetupBinarActivity$$ExternalSyntheticLambda81
                            @Override // android.widget.CompoundButton.OnCheckedChangeListener
                            public final void onCheckedChanged(CompoundButton compoundButton, boolean z19) {
                                SetupBinarActivity.lambda$intentToSetup$52(r14, compoundButton, z19);
                            }
                        });
                        r15.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.settings.SetupBinarActivity$$ExternalSyntheticLambda60
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                this.f$0.m452x5a6d7441(z17, view);
                            }
                        });
                    }
                } else {
                    Log.i(TAG, "warmup_mode: " + i6);
                    if (i6 == 2) {
                        DisplayMetrics displayMetrics = new DisplayMetrics();
                        getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
                        int i25 = displayMetrics.heightPixels;
                        this.setupWarmUpAutoRadioButton.setChecked(true);
                        this.setupWarmUpManualRadioButton.setChecked(false);
                        this.switchPreheaterMode.setChecked(true);
                        SharedPreferences.Editor editorEdit = getSharedPreferences(getSharedPreferences(Terminal.APP_PREFERENCES, 0).getString(Preferences.KEY_SELECTED_DEVICE, Control.globalSelectedIdDevice), 0).edit();
                        editorEdit.putBoolean(Preferences.KEY_PREHEATER_MODE, true);
                        editorEdit.apply();
                        this.linearPreheaterModeLayout.setVisibility(0);
                        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, (int) (((double) i25) / 1.75d));
                        layoutParams.setMargins(0, 50, 0, 50);
                        this.linearPreheaterModeCard.setLayoutParams(layoutParams);
                    } else if (i6 == 3) {
                        DisplayMetrics displayMetrics2 = new DisplayMetrics();
                        getWindowManager().getDefaultDisplay().getMetrics(displayMetrics2);
                        int i26 = displayMetrics2.heightPixels;
                        this.setupWarmUpManualRadioButton.setChecked(true);
                        this.setupWarmUpAutoRadioButton.setChecked(false);
                        this.switchPreheaterMode.setChecked(true);
                        SharedPreferences.Editor editorEdit2 = getSharedPreferences(getSharedPreferences(Terminal.APP_PREFERENCES, 0).getString(Preferences.KEY_SELECTED_DEVICE, Control.globalSelectedIdDevice), 0).edit();
                        editorEdit2.putBoolean(Preferences.KEY_PREHEATER_MODE, true);
                        editorEdit2.apply();
                        this.linearPreheaterModeLayout.setVisibility(0);
                        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, (int) (((double) i26) / 1.75d));
                        layoutParams2.setMargins(0, 50, 0, 50);
                        this.linearPreheaterModeCard.setLayoutParams(layoutParams2);
                    } else if (i6 == 0) {
                        DisplayMetrics displayMetrics3 = new DisplayMetrics();
                        getWindowManager().getDefaultDisplay().getMetrics(displayMetrics3);
                        int i27 = displayMetrics3.heightPixels;
                        this.setupWarmUpAutoRadioButton.setChecked(false);
                        this.setupWarmUpManualRadioButton.setChecked(false);
                        this.switchPreheaterMode.setChecked(false);
                        SharedPreferences.Editor editorEdit3 = getSharedPreferences(getSharedPreferences(Terminal.APP_PREFERENCES, 0).getString(Preferences.KEY_SELECTED_DEVICE, Control.globalSelectedIdDevice), 0).edit();
                        editorEdit3.putBoolean(Preferences.KEY_PREHEATER_MODE, false);
                        editorEdit3.apply();
                        this.linearPreheaterModeLayout.setVisibility(8);
                        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, i27 / 9);
                        layoutParams3.setMargins(0, 50, 0, 50);
                        this.linearPreheaterModeCard.setLayoutParams(layoutParams3);
                    }
                }
                i7 = 88;
                if (z16) {
                    i8 = Terminal.valueSetpointWarming;
                    if (Terminal.valueSetpointWarming == 0) {
                        i8 = 88;
                    }
                    e.printStackTrace();
                    Log.e(TAG, "intentToSetup, exception: " + e);
                }
                i8 = extras.getInt(Intents.INTENT_WARM_UP_SETPOINT, 88);
                if (i8 <= 127 || i8 == 0) {
                    i8 = 88;
                }
                if (z17) {
                    seekBar3 = (SeekBar) findViewById(R.id.seek_setupWarmUpTempSetpoint);
                    if (seekBar3 != null) {
                        if (z4) {
                            seekBar3.setProgress(i8 - 70);
                        } else {
                            seekBar3.setProgress(i8 - 170);
                        }
                        seekBar3.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { // from class: com.ddinform.advers.activities.settings.SetupBinarActivity.10
                            @Override // android.widget.SeekBar.OnSeekBarChangeListener
                            public void onStartTrackingTouch(SeekBar seekBar4) {
                            }

                            @Override // android.widget.SeekBar.OnSeekBarChangeListener
                            public void onStopTrackingTouch(SeekBar seekBar4) {
                            }

                            @Override // android.widget.SeekBar.OnSeekBarChangeListener
                            public void onProgressChanged(SeekBar seekBar4, int i28, boolean z19) {
                                Control.isSettingsChanged = true;
                                SetupBinarActivity.this.updateTextSetup();
                            }
                        });
                    }
                } else {
                    updateTextSetup();
                    try {
                        this.warmUpTempSetpointText.setText(Integer.parseInt(String.valueOf(i8)) + "");
                    } catch (NumberFormatException unused) {
                        this.warmUpTempSetpointText.setText("88");
                    }
                }
                if (z16) {
                    i9 = Terminal.valueSetpointPreheater;
                    if (Terminal.valueSetpointPreheater == 0) {
                        i7 = i9;
                    }
                } else {
                    i9 = extras.getInt(Intents.INTENT_PREHEATER_SETPOINT, 88);
                    if (i9 <= 127 && i9 != 0) {
                        i7 = i9;
                    }
                }
                Log.i(TAG, "preheater_setpoint: " + i7);
                if (z17) {
                    seekBar2 = (SeekBar) findViewById(R.id.seek_setupPreheaterTempSetpoint);
                    if (seekBar2 != null) {
                        if (z4) {
                            seekBar2.setProgress(i7 - 20);
                        } else {
                            seekBar2.setProgress(i7 - 70);
                        }
                        seekBar2.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { // from class: com.ddinform.advers.activities.settings.SetupBinarActivity.11
                            @Override // android.widget.SeekBar.OnSeekBarChangeListener
                            public void onStartTrackingTouch(SeekBar seekBar4) {
                            }

                            @Override // android.widget.SeekBar.OnSeekBarChangeListener
                            public void onStopTrackingTouch(SeekBar seekBar4) {
                            }

                            @Override // android.widget.SeekBar.OnSeekBarChangeListener
                            public void onProgressChanged(SeekBar seekBar4, int i28, boolean z19) {
                                SetupBinarActivity.this.updateTextSetup();
                                Control.isSettingsChanged = true;
                            }
                        });
                    }
                } else {
                    updateTextSetup();
                    try {
                        this.preheaterTempSetpointText.setText(Integer.parseInt(String.valueOf(i7)) + "");
                    } catch (NumberFormatException unused2) {
                        this.preheaterTempSetpointText.setText("88");
                    }
                }
                if (z16) {
                    i11 = Terminal.dragonFlyPumpInStandby;
                    i10 = 1;
                } else {
                    i10 = 1;
                    i11 = extras.getInt(Intents.INTENT_PUMP_IN_STANDBY, 1);
                }
                r11 = (Switch) findViewById(R.id.switch_setupPumpInStandby);
                if (r11 != null) {
                    if (i11 != i10) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    r11.setChecked(z12);
                    r11.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.settings.SetupBinarActivity$$ExternalSyntheticLambda61
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            this.f$0.m453x60713fa0(z17, view);
                        }
                    });
                }
                if (z16) {
                    i13 = Terminal.dragonFlyPumpOnEngine;
                    i12 = 1;
                } else {
                    i12 = 1;
                    i13 = extras.getInt(Intents.INTENT_PUMP_ON_ENGINE, 1);
                }
                r12 = (Switch) findViewById(R.id.switch_setupPumpOnEngine);
                if (r12 != null) {
                    if (i13 == i12) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    r12.setChecked(z11);
                    r12.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.settings.SetupBinarActivity$$ExternalSyntheticLambda62
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            this.f$0.m454x66750aff(z17, view);
                        }
                    });
                }
                if (z16) {
                    i15 = Terminal.dragonFlyFurnaceOn;
                    i14 = 1;
                } else {
                    i14 = 1;
                    i15 = extras.getInt(Intents.INTENT_FURNACE_ON, 1);
                }
                r13 = (Switch) findViewById(R.id.switch_setupTurnOnFurnace);
                if (z17) {
                    Switch r7 = this.switchSetupTurnOnFurnace;
                    if (i15 != 1) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    r7.setChecked(z6);
                    DisplayMetrics displayMetrics4 = new DisplayMetrics();
                    getWindowManager().getDefaultDisplay().getMetrics(displayMetrics4);
                    i16 = displayMetrics4.heightPixels;
                    if (this.switchSetupTurnOnFurnace.isChecked()) {
                        this.furnaceOnExpandedContent.setVisibility(0);
                        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-1, (int) (((double) i16) / 2.8d));
                        layoutParams4.setMargins(0, 50, 0, 50);
                        this.linearFurnaceOnCard.setLayoutParams(layoutParams4);
                    } else {
                        this.furnaceOnExpandedContent.setVisibility(8);
                        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-1, i16 / 8);
                        layoutParams5.setMargins(0, 50, 0, 50);
                        this.linearFurnaceOnCard.setLayoutParams(layoutParams5);
                    }
                } else if (r13 != null) {
                    if (i15 != i14) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    r13.setChecked(z10);
                    r13.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.settings.SetupBinarActivity$$ExternalSyntheticLambda63
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            this.f$0.m455x6c78d65e(z17, view);
                        }
                    });
                }
                i17 = 40;
                if (z16) {
                    i23 = Terminal.dragonFlyFurnaceSetpoint;
                    if (Terminal.dragonFlyFurnaceSetpoint == 0) {
                        i17 = i23;
                    }
                } else {
                    i18 = extras.getInt(Intents.INTENT_FURNACE_SETPOINT, 40);
                    if (i18 <= 127 && i18 != 0) {
                        i17 = i18;
                    }
                }
                if (z17) {
                    seekBar = (SeekBar) findViewById(R.id.seek_setupFurnaceTempSetpoint);
                    if (seekBar != null) {
                        if (z4) {
                            seekBar.setProgress(i17 - 30);
                        } else {
                            seekBar.setProgress(i17 - 90);
                        }
                        seekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { // from class: com.ddinform.advers.activities.settings.SetupBinarActivity.12
                            @Override // android.widget.SeekBar.OnSeekBarChangeListener
                            public void onStartTrackingTouch(SeekBar seekBar4) {
                            }

                            @Override // android.widget.SeekBar.OnSeekBarChangeListener
                            public void onStopTrackingTouch(SeekBar seekBar4) {
                            }

                            @Override // android.widget.SeekBar.OnSeekBarChangeListener
                            public void onProgressChanged(SeekBar seekBar4, int i28, boolean z19) {
                                SetupBinarActivity.this.updateTextSetup();
                                Control.isSettingsChanged = true;
                            }
                        });
                    }
                } else {
                    updateTextSetup();
                    try {
                        this.furnaceSetpointText.setText(Integer.parseInt(String.valueOf(i17)) + "");
                    } catch (NumberFormatException unused3) {
                        this.furnaceSetpointText.setText("40");
                    }
                }
                if (z16) {
                    i20 = Terminal.dragonFlySignalingOn;
                    i19 = 1;
                } else {
                    i19 = 1;
                    i20 = extras.getInt(Intents.INTENT_SIGNALING_ON, 1);
                }
                r3 = (Switch) findViewById(R.id.switch_setupExternalOperating);
                if (r3 != null) {
                    if (i20 != i19) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    r3.setChecked(z9);
                    r3.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.settings.SetupBinarActivity$$ExternalSyntheticLambda64
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            this.f$0.m456x727ca1bd(z17, view);
                        }
                    });
                }
                if (z16) {
                    i21 = Terminal.dragonFlyEngineOn;
                } else {
                    i21 = extras.getInt(Intents.INTENT_ENGINE_ON, 0);
                }
                Log.i(TAG, "engine_on: " + i21);
                if (z17) {
                    r6 = (Switch) findViewById(R.id.switch_setupEngineInput);
                    if (r6 != null) {
                        if (i21 == 1) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        r6.setChecked(z8);
                        r6.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.settings.SetupBinarActivity$$ExternalSyntheticLambda65
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                this.f$0.m457x78806d1c(z17, view);
                            }
                        });
                    }
                } else {
                    Log.i(TAG, "BLE ENGINE OR DF: " + i21);
                    if (i21 == 1) {
                        this.setupEngineInputByVoltageRadioButton.setChecked(false);
                        this.setupEngineInputByLeadRadioButton.setChecked(true);
                    } else {
                        this.setupEngineInputByVoltageRadioButton.setChecked(true);
                        this.setupEngineInputByLeadRadioButton.setChecked(false);
                    }
                }
                r0 = (Switch) findViewById(R.id.switch_setupSystemCelsius);
                r4 = (Switch) findViewById(R.id.switch_setupSystemFahrenheit);
                if (r0 != null) {
                    r0.setChecked(z4);
                    r0.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.ddinform.advers.activities.settings.SetupBinarActivity$$ExternalSyntheticLambda67
                        @Override // android.widget.CompoundButton.OnCheckedChangeListener
                        public final void onCheckedChanged(CompoundButton compoundButton, boolean z19) {
                            this.f$0.m458x7e84387b(r4, compoundButton, z19);
                        }
                    });
                    r0.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.settings.SetupBinarActivity$$ExternalSyntheticLambda68
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            this.f$0.m459x2d7b2a5(z17, view);
                        }
                    });
                }
                if (r4 != null) {
                    r4.setChecked(!z4);
                    r4.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.ddinform.advers.activities.settings.SetupBinarActivity$$ExternalSyntheticLambda69
                        @Override // android.widget.CompoundButton.OnCheckedChangeListener
                        public final void onCheckedChanged(CompoundButton compoundButton, boolean z19) {
                            this.f$0.m460x8db7e04(r0, compoundButton, z19);
                        }
                    });
                    r4.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.settings.SetupBinarActivity$$ExternalSyntheticLambda70
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            this.f$0.m461xedf4963(z17, view);
                        }
                    });
                }
                i22 = extras.getInt(Intents.INTENT_12_HOUR_FORMAT, 0);
                r5 = (Switch) findViewById(R.id.switch_setupSystem12Hour);
                if (r5 != null) {
                    z7 = true;
                    if (i22 == 1) {
                        z7 = false;
                    }
                    r5.setChecked(z7);
                    r5.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.settings.SetupBinarActivity$$ExternalSyntheticLambda72
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            this.f$0.m462x14e314c2(z17, view);
                        }
                    });
                }
                string = extras.getString("NAME_DEVICE", "Binar-5S");
                editText = (EditText) findViewById(R.id.edit_setupDeviceName);
                if (editText != null) {
                    editText.setText(string);
                }
                textView = (TextView) findViewById(R.id.text_setupInfoHeaterId);
                extras.getString(Intents.INTENT_ID_DEVICE, "");
                if (textView != null) {
                    if (z17) {
                        textView.setText(Control.globalEcoHeaterSerialNumber);
                    } else if (Control.isPu28Protocol1) {
                        textView.setText(Control.globalBleHeaterSerialNumber);
                    } else if (z18 || !Objects.equals(this.heaterInfoSerialNumber, "----")) {
                        textView.setText(this.heaterInfoSerialNumber);
                    } else if (Objects.equals(Control.globalBleHeaterSerialNumber, "")) {
                        textView.setText("----");
                    } else {
                        textView.setText(Control.globalBleHeaterSerialNumber);
                    }
                }
                if (z16 && (textView5 = (TextView) findViewById(R.id.text_setupInfoDragonflySerialNumber)) != null) {
                    textView5.setText(this.heaterInfoDragonflySerialNumber);
                }
                textView2 = (TextView) findViewById(R.id.text_setupInfoHeaterSv);
                this.versionHeater = extras.getString("VERSION_HEATER", "-.-.-.-");
                if (textView2 != null) {
                    str = "user";
                    string3 = getSharedPreferences(str, 0).getString("VERSION_HEATER", Control.globalVersionHeater);
                    if (z16) {
                        textView2.setText(string3);
                    } else {
                        textView2.setText(Control.globalVersionHeater);
                    }
                } else {
                    str = r7;
                }
                textView3 = (TextView) findViewById(R.id.text_setupInfoPanelSv);
                this.versionPanel = extras.getString("VERSION_PANEL", "-.-.-.-");
                if (textView3 != null) {
                    string2 = getSharedPreferences(str, 0).getString("VERSION_PANEL", Control.globalVersionPanel);
                    if (z16) {
                        textView3.setText(string2);
                    } else {
                        textView3.setText(Control.globalVersionPanel);
                    }
                }
                textView4 = (TextView) findViewById(R.id.text_setupInfoModemSv);
                extras.getString(Intents.INTENT_VERSION_MODEM, "-.-.-.-");
                if (textView4 != null) {
                    textView4.setText(Control.globalVersionModem);
                }
                viewWorkTime();
                this.typeDevice = extras.getInt(Intents.INTENT_TYPE_DEVICE, 0);
            }
            final Switch r8 = (Switch) findViewById(R.id.switch_setupWorkUnlimited);
            if (r8 != null) {
                r8.setChecked(i24 == 65535);
                if (!r8.isChecked()) {
                    z = z15;
                    if (!z17) {
                        this.relativeWorkTimeLayout.setVisibility(0);
                    }
                } else if (z17) {
                    z = z15;
                } else {
                    z = z15;
                    this.relativeWorkTimeLayout.setVisibility(8);
                }
                r8.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.ddinform.advers.activities.settings.SetupBinarActivity$$ExternalSyntheticLambda59
                    @Override // android.widget.CompoundButton.OnCheckedChangeListener
                    public final void onCheckedChanged(CompoundButton compoundButton, boolean z19) {
                        this.f$0.m444x9ff7d3c0(compoundButton, z19);
                    }
                });
                r8.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.settings.SetupBinarActivity$$ExternalSyntheticLambda71
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        this.f$0.m445xa5fb9f1f(z17, r8, z16, view);
                    }
                });
            } else {
                z = z15;
            }
            i = i24;
            z4 = z;
            z5 = true;
            i2 = 120;
            Log.i(TAG, "WORK TIME TO PICKER: " + i);
            if (z17) {
                timePicker = (TimePicker) findViewById(R.id.picker_setupWorkTime);
                if (timePicker != null) {
                    timePicker.setIs24HourView(Boolean.valueOf(z5));
                    if (i < 10) {
                        i = 10;
                    }
                    if (i == 65535) {
                        i = i2;
                    }
                    timePicker.setHour(i / 60);
                    timePicker.setMinute(i % 60);
                }
            } else {
                this.pickerWorkTimeHours.setOnValueChangedListener(new NumberPicker.OnValueChangeListener() { // from class: com.ddinform.advers.activities.settings.SetupBinarActivity$$ExternalSyntheticLambda76
                    @Override // com.shawnlin.numberpicker.NumberPicker.OnValueChangeListener
                    public final void onValueChange(NumberPicker numberPicker, int i28, int i29) {
                        this.f$0.m449xbe0acc9b(z17, numberPicker, i28, i29);
                    }
                });
                this.pickerWorkTimeMinutes.setOnValueChangedListener(new NumberPicker.OnValueChangeListener() { // from class: com.ddinform.advers.activities.settings.SetupBinarActivity$$ExternalSyntheticLambda78
                    @Override // com.shawnlin.numberpicker.NumberPicker.OnValueChangeListener
                    public final void onValueChange(NumberPicker numberPicker, int i28, int i29) {
                        this.f$0.m450xc40e97fa(z17, numberPicker, i28, i29);
                    }
                });
                i3 = i / 60;
                if (i3 != 0) {
                    this.pickerWorkTimeHours.setValue(1);
                } else if (i3 != z5) {
                    this.pickerWorkTimeHours.setValue(2);
                } else if (i3 != 2) {
                    this.pickerWorkTimeHours.setValue(3);
                } else if (i3 != 3) {
                    this.pickerWorkTimeHours.setValue(4);
                } else if (i3 != 4) {
                    this.pickerWorkTimeHours.setValue(5);
                }
                switch (i % 60) {
                    case 0:
                        i4 = 1;
                        this.pickerWorkTimeMinutes.setValue(1);
                        i5 = 10;
                        break;
                    case 5:
                        this.pickerWorkTimeMinutes.setValue(2);
                        i5 = 10;
                        i4 = 1;
                        break;
                    case 10:
                        this.pickerWorkTimeMinutes.setValue(3);
                        i5 = 10;
                        i4 = 1;
                        break;
                    case 15:
                        this.pickerWorkTimeMinutes.setValue(4);
                        i5 = 10;
                        i4 = 1;
                        break;
                    case 20:
                        this.pickerWorkTimeMinutes.setValue(5);
                        i5 = 10;
                        i4 = 1;
                        break;
                    case 25:
                        this.pickerWorkTimeMinutes.setValue(6);
                        i5 = 10;
                        i4 = 1;
                        break;
                    case 30:
                        this.pickerWorkTimeMinutes.setValue(7);
                        i5 = 10;
                        i4 = 1;
                        break;
                    case 35:
                        this.pickerWorkTimeMinutes.setValue(8);
                        i5 = 10;
                        i4 = 1;
                        break;
                    case 40:
                        this.pickerWorkTimeMinutes.setValue(9);
                        i5 = 10;
                        i4 = 1;
                        break;
                    case 45:
                        this.pickerWorkTimeMinutes.setValue(10);
                        i5 = 10;
                        i4 = 1;
                        break;
                    case 50:
                        this.pickerWorkTimeMinutes.setValue(11);
                        i5 = 10;
                        i4 = 1;
                        break;
                    case ConstraintLayout.LayoutParams.Table.LAYOUT_GONE_MARGIN_BASELINE /* 55 */:
                        this.pickerWorkTimeMinutes.setValue(12);
                        i5 = 10;
                        i4 = 1;
                        break;
                    default:
                        i4 = 1;
                        i5 = 10;
                        break;
                }
                if (i < i5) {
                    this.pickerWorkTimeHours.setValue(i4);
                    this.pickerWorkTimeMinutes.setValue(3);
                }
                if (i == 65535) {
                    this.pickerWorkTimeHours.setValue(3);
                    this.pickerWorkTimeMinutes.setValue(1);
                }
            }
            if (z16) {
                i6 = Terminal.dragonFlyWarmupMode;
            } else {
                i6 = extras.getInt(Intents.INTENT_WARM_UP_MODE, 0);
            }
            if (z17) {
                r14 = (Switch) findViewById(R.id.switch_setupWarmUpAuto);
                r15 = (Switch) findViewById(R.id.switch_setupWarmUpManual);
                if (r14 != null) {
                    if (i6 == 2) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    r14.setChecked(z14);
                    r14.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.ddinform.advers.activities.settings.SetupBinarActivity$$ExternalSyntheticLambda79
                        @Override // android.widget.CompoundButton.OnCheckedChangeListener
                        public final void onCheckedChanged(CompoundButton compoundButton, boolean z19) {
                            SetupBinarActivity.lambda$intentToSetup$50(r15, compoundButton, z19);
                        }
                    });
                    r14.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.settings.SetupBinarActivity$$ExternalSyntheticLambda80
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            this.f$0.m451x4e65dd83(z17, view);
                        }
                    });
                }
                if (r15 != null) {
                    if (i6 == 3) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    r15.setChecked(z13);
                    r15.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.ddinform.advers.activities.settings.SetupBinarActivity$$ExternalSyntheticLambda81
                        @Override // android.widget.CompoundButton.OnCheckedChangeListener
                        public final void onCheckedChanged(CompoundButton compoundButton, boolean z19) {
                            SetupBinarActivity.lambda$intentToSetup$52(r14, compoundButton, z19);
                        }
                    });
                    r15.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.settings.SetupBinarActivity$$ExternalSyntheticLambda60
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            this.f$0.m452x5a6d7441(z17, view);
                        }
                    });
                }
            } else {
                Log.i(TAG, "warmup_mode: " + i6);
                if (i6 == 2) {
                    DisplayMetrics displayMetrics5 = new DisplayMetrics();
                    getWindowManager().getDefaultDisplay().getMetrics(displayMetrics5);
                    int i28 = displayMetrics5.heightPixels;
                    this.setupWarmUpAutoRadioButton.setChecked(true);
                    this.setupWarmUpManualRadioButton.setChecked(false);
                    this.switchPreheaterMode.setChecked(true);
                    SharedPreferences.Editor editorEdit4 = getSharedPreferences(getSharedPreferences(Terminal.APP_PREFERENCES, 0).getString(Preferences.KEY_SELECTED_DEVICE, Control.globalSelectedIdDevice), 0).edit();
                    editorEdit4.putBoolean(Preferences.KEY_PREHEATER_MODE, true);
                    editorEdit4.apply();
                    this.linearPreheaterModeLayout.setVisibility(0);
                    LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(-1, (int) (((double) i28) / 1.75d));
                    layoutParams6.setMargins(0, 50, 0, 50);
                    this.linearPreheaterModeCard.setLayoutParams(layoutParams6);
                } else if (i6 == 3) {
                    DisplayMetrics displayMetrics6 = new DisplayMetrics();
                    getWindowManager().getDefaultDisplay().getMetrics(displayMetrics6);
                    int i29 = displayMetrics6.heightPixels;
                    this.setupWarmUpManualRadioButton.setChecked(true);
                    this.setupWarmUpAutoRadioButton.setChecked(false);
                    this.switchPreheaterMode.setChecked(true);
                    SharedPreferences.Editor editorEdit5 = getSharedPreferences(getSharedPreferences(Terminal.APP_PREFERENCES, 0).getString(Preferences.KEY_SELECTED_DEVICE, Control.globalSelectedIdDevice), 0).edit();
                    editorEdit5.putBoolean(Preferences.KEY_PREHEATER_MODE, true);
                    editorEdit5.apply();
                    this.linearPreheaterModeLayout.setVisibility(0);
                    LinearLayout.LayoutParams layoutParams7 = new LinearLayout.LayoutParams(-1, (int) (((double) i29) / 1.75d));
                    layoutParams7.setMargins(0, 50, 0, 50);
                    this.linearPreheaterModeCard.setLayoutParams(layoutParams7);
                } else if (i6 == 0) {
                    DisplayMetrics displayMetrics7 = new DisplayMetrics();
                    getWindowManager().getDefaultDisplay().getMetrics(displayMetrics7);
                    int i210 = displayMetrics7.heightPixels;
                    this.setupWarmUpAutoRadioButton.setChecked(false);
                    this.setupWarmUpManualRadioButton.setChecked(false);
                    this.switchPreheaterMode.setChecked(false);
                    SharedPreferences.Editor editorEdit6 = getSharedPreferences(getSharedPreferences(Terminal.APP_PREFERENCES, 0).getString(Preferences.KEY_SELECTED_DEVICE, Control.globalSelectedIdDevice), 0).edit();
                    editorEdit6.putBoolean(Preferences.KEY_PREHEATER_MODE, false);
                    editorEdit6.apply();
                    this.linearPreheaterModeLayout.setVisibility(8);
                    LinearLayout.LayoutParams layoutParams8 = new LinearLayout.LayoutParams(-1, i210 / 9);
                    layoutParams8.setMargins(0, 50, 0, 50);
                    this.linearPreheaterModeCard.setLayoutParams(layoutParams8);
                }
            }
            i7 = 88;
            if (z16) {
                i8 = Terminal.valueSetpointWarming;
                if (Terminal.valueSetpointWarming == 0) {
                    i8 = 88;
                }
                e.printStackTrace();
                Log.e(TAG, "intentToSetup, exception: " + e);
            }
            i8 = extras.getInt(Intents.INTENT_WARM_UP_SETPOINT, 88);
            if (i8 <= 127) {
                i8 = 88;
            } else {
                i8 = 88;
            }
            if (z17) {
                seekBar3 = (SeekBar) findViewById(R.id.seek_setupWarmUpTempSetpoint);
                if (seekBar3 != null) {
                    if (z4) {
                        seekBar3.setProgress(i8 - 70);
                    } else {
                        seekBar3.setProgress(i8 - 170);
                    }
                    seekBar3.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { // from class: com.ddinform.advers.activities.settings.SetupBinarActivity.10
                        @Override // android.widget.SeekBar.OnSeekBarChangeListener
                        public void onStartTrackingTouch(SeekBar seekBar4) {
                        }

                        @Override // android.widget.SeekBar.OnSeekBarChangeListener
                        public void onStopTrackingTouch(SeekBar seekBar4) {
                        }

                        @Override // android.widget.SeekBar.OnSeekBarChangeListener
                        public void onProgressChanged(SeekBar seekBar4, int i211, boolean z19) {
                            Control.isSettingsChanged = true;
                            SetupBinarActivity.this.updateTextSetup();
                        }
                    });
                }
            } else {
                updateTextSetup();
                this.warmUpTempSetpointText.setText(Integer.parseInt(String.valueOf(i8)) + "");
            }
            if (z16) {
                i9 = Terminal.valueSetpointPreheater;
                if (Terminal.valueSetpointPreheater == 0) {
                    i7 = i9;
                }
            } else {
                i9 = extras.getInt(Intents.INTENT_PREHEATER_SETPOINT, 88);
                if (i9 <= 127) {
                    i7 = i9;
                }
            }
            Log.i(TAG, "preheater_setpoint: " + i7);
            if (z17) {
                seekBar2 = (SeekBar) findViewById(R.id.seek_setupPreheaterTempSetpoint);
                if (seekBar2 != null) {
                    if (z4) {
                        seekBar2.setProgress(i7 - 20);
                    } else {
                        seekBar2.setProgress(i7 - 70);
                    }
                    seekBar2.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { // from class: com.ddinform.advers.activities.settings.SetupBinarActivity.11
                        @Override // android.widget.SeekBar.OnSeekBarChangeListener
                        public void onStartTrackingTouch(SeekBar seekBar4) {
                        }

                        @Override // android.widget.SeekBar.OnSeekBarChangeListener
                        public void onStopTrackingTouch(SeekBar seekBar4) {
                        }

                        @Override // android.widget.SeekBar.OnSeekBarChangeListener
                        public void onProgressChanged(SeekBar seekBar4, int i211, boolean z19) {
                            SetupBinarActivity.this.updateTextSetup();
                            Control.isSettingsChanged = true;
                        }
                    });
                }
            } else {
                updateTextSetup();
                this.preheaterTempSetpointText.setText(Integer.parseInt(String.valueOf(i7)) + "");
            }
            if (z16) {
                i11 = Terminal.dragonFlyPumpInStandby;
                i10 = 1;
            } else {
                i10 = 1;
                i11 = extras.getInt(Intents.INTENT_PUMP_IN_STANDBY, 1);
            }
            r11 = (Switch) findViewById(R.id.switch_setupPumpInStandby);
            if (r11 != null) {
                if (i11 != i10) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                r11.setChecked(z12);
                r11.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.settings.SetupBinarActivity$$ExternalSyntheticLambda61
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        this.f$0.m453x60713fa0(z17, view);
                    }
                });
            }
            if (z16) {
                i13 = Terminal.dragonFlyPumpOnEngine;
                i12 = 1;
            } else {
                i12 = 1;
                i13 = extras.getInt(Intents.INTENT_PUMP_ON_ENGINE, 1);
            }
            r12 = (Switch) findViewById(R.id.switch_setupPumpOnEngine);
            if (r12 != null) {
                if (i13 == i12) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                r12.setChecked(z11);
                r12.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.settings.SetupBinarActivity$$ExternalSyntheticLambda62
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        this.f$0.m454x66750aff(z17, view);
                    }
                });
            }
            if (z16) {
                i15 = Terminal.dragonFlyFurnaceOn;
                i14 = 1;
            } else {
                i14 = 1;
                i15 = extras.getInt(Intents.INTENT_FURNACE_ON, 1);
            }
            r13 = (Switch) findViewById(R.id.switch_setupTurnOnFurnace);
            if (z17) {
                Switch r9 = this.switchSetupTurnOnFurnace;
                if (i15 != 1) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                r9.setChecked(z6);
                DisplayMetrics displayMetrics8 = new DisplayMetrics();
                getWindowManager().getDefaultDisplay().getMetrics(displayMetrics8);
                i16 = displayMetrics8.heightPixels;
                if (this.switchSetupTurnOnFurnace.isChecked()) {
                    this.furnaceOnExpandedContent.setVisibility(0);
                    LinearLayout.LayoutParams layoutParams9 = new LinearLayout.LayoutParams(-1, (int) (((double) i16) / 2.8d));
                    layoutParams9.setMargins(0, 50, 0, 50);
                    this.linearFurnaceOnCard.setLayoutParams(layoutParams9);
                } else {
                    this.furnaceOnExpandedContent.setVisibility(8);
                    LinearLayout.LayoutParams layoutParams10 = new LinearLayout.LayoutParams(-1, i16 / 8);
                    layoutParams10.setMargins(0, 50, 0, 50);
                    this.linearFurnaceOnCard.setLayoutParams(layoutParams10);
                }
            } else if (r13 != null) {
                if (i15 != i14) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                r13.setChecked(z10);
                r13.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.settings.SetupBinarActivity$$ExternalSyntheticLambda63
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        this.f$0.m455x6c78d65e(z17, view);
                    }
                });
            }
            i17 = 40;
            if (z16) {
                i23 = Terminal.dragonFlyFurnaceSetpoint;
                if (Terminal.dragonFlyFurnaceSetpoint == 0) {
                    i17 = i23;
                }
            } else {
                i18 = extras.getInt(Intents.INTENT_FURNACE_SETPOINT, 40);
                if (i18 <= 127) {
                    i17 = i18;
                }
            }
            if (z17) {
                seekBar = (SeekBar) findViewById(R.id.seek_setupFurnaceTempSetpoint);
                if (seekBar != null) {
                    if (z4) {
                        seekBar.setProgress(i17 - 30);
                    } else {
                        seekBar.setProgress(i17 - 90);
                    }
                    seekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { // from class: com.ddinform.advers.activities.settings.SetupBinarActivity.12
                        @Override // android.widget.SeekBar.OnSeekBarChangeListener
                        public void onStartTrackingTouch(SeekBar seekBar4) {
                        }

                        @Override // android.widget.SeekBar.OnSeekBarChangeListener
                        public void onStopTrackingTouch(SeekBar seekBar4) {
                        }

                        @Override // android.widget.SeekBar.OnSeekBarChangeListener
                        public void onProgressChanged(SeekBar seekBar4, int i211, boolean z19) {
                            SetupBinarActivity.this.updateTextSetup();
                            Control.isSettingsChanged = true;
                        }
                    });
                }
            } else {
                updateTextSetup();
                this.furnaceSetpointText.setText(Integer.parseInt(String.valueOf(i17)) + "");
            }
            if (z16) {
                i20 = Terminal.dragonFlySignalingOn;
                i19 = 1;
            } else {
                i19 = 1;
                i20 = extras.getInt(Intents.INTENT_SIGNALING_ON, 1);
            }
            r3 = (Switch) findViewById(R.id.switch_setupExternalOperating);
            if (r3 != null) {
                if (i20 != i19) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                r3.setChecked(z9);
                r3.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.settings.SetupBinarActivity$$ExternalSyntheticLambda64
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        this.f$0.m456x727ca1bd(z17, view);
                    }
                });
            }
            if (z16) {
                i21 = Terminal.dragonFlyEngineOn;
            } else {
                i21 = extras.getInt(Intents.INTENT_ENGINE_ON, 0);
            }
            Log.i(TAG, "engine_on: " + i21);
            if (z17) {
                r6 = (Switch) findViewById(R.id.switch_setupEngineInput);
                if (r6 != null) {
                    if (i21 == 1) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    r6.setChecked(z8);
                    r6.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.settings.SetupBinarActivity$$ExternalSyntheticLambda65
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            this.f$0.m457x78806d1c(z17, view);
                        }
                    });
                }
            } else {
                Log.i(TAG, "BLE ENGINE OR DF: " + i21);
                if (i21 == 1) {
                    this.setupEngineInputByVoltageRadioButton.setChecked(false);
                    this.setupEngineInputByLeadRadioButton.setChecked(true);
                } else {
                    this.setupEngineInputByVoltageRadioButton.setChecked(true);
                    this.setupEngineInputByLeadRadioButton.setChecked(false);
                }
            }
            r0 = (Switch) findViewById(R.id.switch_setupSystemCelsius);
            r4 = (Switch) findViewById(R.id.switch_setupSystemFahrenheit);
            if (r0 != null) {
                r0.setChecked(z4);
                r0.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.ddinform.advers.activities.settings.SetupBinarActivity$$ExternalSyntheticLambda67
                    @Override // android.widget.CompoundButton.OnCheckedChangeListener
                    public final void onCheckedChanged(CompoundButton compoundButton, boolean z19) {
                        this.f$0.m458x7e84387b(r4, compoundButton, z19);
                    }
                });
                r0.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.settings.SetupBinarActivity$$ExternalSyntheticLambda68
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        this.f$0.m459x2d7b2a5(z17, view);
                    }
                });
            }
            if (r4 != null) {
                r4.setChecked(!z4);
                r4.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.ddinform.advers.activities.settings.SetupBinarActivity$$ExternalSyntheticLambda69
                    @Override // android.widget.CompoundButton.OnCheckedChangeListener
                    public final void onCheckedChanged(CompoundButton compoundButton, boolean z19) {
                        this.f$0.m460x8db7e04(r0, compoundButton, z19);
                    }
                });
                r4.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.settings.SetupBinarActivity$$ExternalSyntheticLambda70
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        this.f$0.m461xedf4963(z17, view);
                    }
                });
            }
            i22 = extras.getInt(Intents.INTENT_12_HOUR_FORMAT, 0);
            r5 = (Switch) findViewById(R.id.switch_setupSystem12Hour);
            if (r5 != null) {
                z7 = true;
                if (i22 == 1) {
                    z7 = false;
                }
                r5.setChecked(z7);
                r5.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.settings.SetupBinarActivity$$ExternalSyntheticLambda72
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        this.f$0.m462x14e314c2(z17, view);
                    }
                });
            }
            string = extras.getString("NAME_DEVICE", "Binar-5S");
            editText = (EditText) findViewById(R.id.edit_setupDeviceName);
            if (editText != null) {
                editText.setText(string);
            }
            textView = (TextView) findViewById(R.id.text_setupInfoHeaterId);
            extras.getString(Intents.INTENT_ID_DEVICE, "");
            if (textView != null) {
                if (z17) {
                    textView.setText(Control.globalEcoHeaterSerialNumber);
                } else if (Control.isPu28Protocol1) {
                    textView.setText(Control.globalBleHeaterSerialNumber);
                } else if (z18) {
                    textView.setText(this.heaterInfoSerialNumber);
                } else {
                    textView.setText(this.heaterInfoSerialNumber);
                }
            }
            if (z16) {
                textView5.setText(this.heaterInfoDragonflySerialNumber);
            }
            textView2 = (TextView) findViewById(R.id.text_setupInfoHeaterSv);
            this.versionHeater = extras.getString("VERSION_HEATER", "-.-.-.-");
            if (textView2 != null) {
                str = "user";
                string3 = getSharedPreferences(str, 0).getString("VERSION_HEATER", Control.globalVersionHeater);
                if (z16) {
                    textView2.setText(string3);
                } else {
                    textView2.setText(Control.globalVersionHeater);
                }
            } else {
                str = r7;
            }
            textView3 = (TextView) findViewById(R.id.text_setupInfoPanelSv);
            this.versionPanel = extras.getString("VERSION_PANEL", "-.-.-.-");
            if (textView3 != null) {
                string2 = getSharedPreferences(str, 0).getString("VERSION_PANEL", Control.globalVersionPanel);
                if (z16) {
                    textView3.setText(string2);
                } else {
                    textView3.setText(Control.globalVersionPanel);
                }
            }
            textView4 = (TextView) findViewById(R.id.text_setupInfoModemSv);
            extras.getString(Intents.INTENT_VERSION_MODEM, "-.-.-.-");
            if (textView4 != null) {
                textView4.setText(Control.globalVersionModem);
            }
            viewWorkTime();
            this.typeDevice = extras.getInt(Intents.INTENT_TYPE_DEVICE, 0);
        } catch (Exception e) {
            e.printStackTrace();
            Log.e(TAG, "intentToSetup, exception: " + e);
        }
    }

    /* JADX INFO: renamed from: lambda$intentToSetup$43$com-ddinform-advers-activities-settings-SetupBinarActivity, reason: not valid java name */
    /* synthetic */ void m444x9ff7d3c0(CompoundButton compoundButton, boolean z) {
        viewWorkTime();
    }

    /* JADX INFO: renamed from: lambda$intentToSetup$44$com-ddinform-advers-activities-settings-SetupBinarActivity, reason: not valid java name */
    /* synthetic */ void m445xa5fb9f1f(boolean z, Switch r4, boolean z2, View view) {
        Control.isSettingsChanged = true;
        if (!z) {
            this.saveSettingsTextButton.setAlpha(1.0f);
            this.saveSettingsTextButton.setClickable(true);
        }
        if (r4.isChecked()) {
            if (!z) {
                this.relativeWorkTimeLayout.setVisibility(8);
            }
            if (z2) {
                Control.isDragonflyUnlimitedWorkTime = true;
                return;
            }
            return;
        }
        if (!z) {
            this.relativeWorkTimeLayout.setVisibility(0);
        }
        if (z2) {
            Control.isDragonflyUnlimitedWorkTime = false;
        }
    }

    /* JADX INFO: renamed from: lambda$intentToSetup$45$com-ddinform-advers-activities-settings-SetupBinarActivity, reason: not valid java name */
    /* synthetic */ void m446xabff6a7e(CompoundButton compoundButton, boolean z) {
        viewWorkTime();
    }

    /* JADX INFO: renamed from: lambda$intentToSetup$46$com-ddinform-advers-activities-settings-SetupBinarActivity, reason: not valid java name */
    /* synthetic */ void m447xb20335dd(boolean z, RadioButton radioButton, RadioButton radioButton2, boolean z2, View view) {
        Control.isSettingsChanged = true;
        if (!z) {
            this.saveSettingsTextButton.setAlpha(1.0f);
            this.saveSettingsTextButton.setClickable(true);
        }
        if (radioButton.isChecked()) {
            if (!z) {
                this.relativeWorkTimeLayout.setVisibility(8);
                radioButton2.setChecked(false);
            }
            if (z2) {
                Control.isDragonflyUnlimitedWorkTime = true;
                return;
            }
            return;
        }
        if (!z) {
            this.relativeWorkTimeLayout.setVisibility(0);
        }
        radioButton2.setChecked(true);
        if (z2) {
            Control.isDragonflyUnlimitedWorkTime = false;
        }
    }

    /* JADX INFO: renamed from: lambda$intentToSetup$47$com-ddinform-advers-activities-settings-SetupBinarActivity, reason: not valid java name */
    /* synthetic */ void m448xb807013c(boolean z, RadioButton radioButton, RadioButton radioButton2, View view) {
        Control.isSettingsChanged = true;
        if (!z) {
            this.saveSettingsTextButton.setAlpha(1.0f);
            this.saveSettingsTextButton.setClickable(true);
        }
        radioButton.setChecked(!radioButton2.isChecked());
        if (z) {
            return;
        }
        this.relativeWorkTimeLayout.setVisibility(0);
    }

    /* JADX INFO: renamed from: lambda$intentToSetup$48$com-ddinform-advers-activities-settings-SetupBinarActivity, reason: not valid java name */
    /* synthetic */ void m449xbe0acc9b(boolean z, NumberPicker numberPicker, int i, int i2) {
        if (this.pickerWorkTimeHours.getValue() == 5 && this.pickerWorkTimeMinutes.getValue() > 1) {
            this.pickerWorkTimeMinutes.setValue(1);
            disableWorkTimeMinutesPickerScrolling(true);
        } else {
            disableWorkTimeMinutesPickerScrolling(false);
        }
        if (this.pickerWorkTimeHours.getValue() == 1 && this.pickerWorkTimeMinutes.getValue() == 1) {
            this.pickerWorkTimeHours.setValue(1);
            this.pickerWorkTimeMinutes.setValue(3);
        }
        if (this.pickerWorkTimeHours.getValue() == 1 && this.pickerWorkTimeMinutes.getValue() == 2) {
            this.pickerWorkTimeHours.setValue(1);
            this.pickerWorkTimeMinutes.setValue(3);
        }
        Control.isSettingsChanged = true;
        if (z) {
            return;
        }
        this.saveSettingsTextButton.setAlpha(1.0f);
        this.saveSettingsTextButton.setClickable(true);
    }

    /* JADX INFO: renamed from: lambda$intentToSetup$49$com-ddinform-advers-activities-settings-SetupBinarActivity, reason: not valid java name */
    /* synthetic */ void m450xc40e97fa(boolean z, NumberPicker numberPicker, int i, int i2) {
        if (this.pickerWorkTimeHours.getValue() == 5 && this.pickerWorkTimeMinutes.getValue() > 1) {
            this.pickerWorkTimeMinutes.setValue(1);
            disableWorkTimeMinutesPickerScrolling(true);
        } else {
            disableWorkTimeMinutesPickerScrolling(false);
        }
        if (this.pickerWorkTimeHours.getValue() == 1 && this.pickerWorkTimeMinutes.getValue() == 1) {
            this.pickerWorkTimeHours.setValue(1);
            this.pickerWorkTimeMinutes.setValue(3);
        }
        if (this.pickerWorkTimeHours.getValue() == 1 && this.pickerWorkTimeMinutes.getValue() == 2) {
            this.pickerWorkTimeHours.setValue(1);
            this.pickerWorkTimeMinutes.setValue(3);
        }
        Control.isSettingsChanged = true;
        if (z) {
            return;
        }
        this.saveSettingsTextButton.setAlpha(1.0f);
        this.saveSettingsTextButton.setClickable(true);
    }

    static /* synthetic */ void lambda$intentToSetup$50(Switch r0, CompoundButton compoundButton, boolean z) {
        if (compoundButton.isPressed() && r0 != null && z) {
            r0.setChecked(false);
        }
    }

    /* JADX INFO: renamed from: lambda$intentToSetup$51$com-ddinform-advers-activities-settings-SetupBinarActivity, reason: not valid java name */
    /* synthetic */ void m451x4e65dd83(boolean z, View view) {
        Control.isSettingsChanged = true;
        if (z) {
            return;
        }
        this.saveSettingsTextButton.setAlpha(1.0f);
        this.saveSettingsTextButton.setClickable(true);
    }

    static /* synthetic */ void lambda$intentToSetup$52(Switch r0, CompoundButton compoundButton, boolean z) {
        if (compoundButton.isPressed() && r0 != null && z) {
            r0.setChecked(false);
        }
    }

    /* JADX INFO: renamed from: lambda$intentToSetup$53$com-ddinform-advers-activities-settings-SetupBinarActivity, reason: not valid java name */
    /* synthetic */ void m452x5a6d7441(boolean z, View view) {
        Control.isSettingsChanged = true;
        if (z) {
            return;
        }
        this.saveSettingsTextButton.setAlpha(1.0f);
        this.saveSettingsTextButton.setClickable(true);
    }

    /* JADX INFO: renamed from: lambda$intentToSetup$54$com-ddinform-advers-activities-settings-SetupBinarActivity, reason: not valid java name */
    /* synthetic */ void m453x60713fa0(boolean z, View view) {
        Control.isSettingsChanged = true;
        if (z) {
            return;
        }
        this.saveSettingsTextButton.setAlpha(1.0f);
        this.saveSettingsTextButton.setClickable(true);
    }

    /* JADX INFO: renamed from: lambda$intentToSetup$55$com-ddinform-advers-activities-settings-SetupBinarActivity, reason: not valid java name */
    /* synthetic */ void m454x66750aff(boolean z, View view) {
        Control.isSettingsChanged = true;
        if (z) {
            return;
        }
        this.saveSettingsTextButton.setAlpha(1.0f);
        this.saveSettingsTextButton.setClickable(true);
    }

    /* JADX INFO: renamed from: lambda$intentToSetup$56$com-ddinform-advers-activities-settings-SetupBinarActivity, reason: not valid java name */
    /* synthetic */ void m455x6c78d65e(boolean z, View view) {
        Control.isSettingsChanged = true;
        if (z) {
            return;
        }
        this.saveSettingsTextButton.setAlpha(1.0f);
        this.saveSettingsTextButton.setClickable(true);
    }

    /* JADX INFO: renamed from: lambda$intentToSetup$57$com-ddinform-advers-activities-settings-SetupBinarActivity, reason: not valid java name */
    /* synthetic */ void m456x727ca1bd(boolean z, View view) {
        Control.isSettingsChanged = true;
        if (z) {
            return;
        }
        this.saveSettingsTextButton.setAlpha(1.0f);
        this.saveSettingsTextButton.setClickable(true);
    }

    /* JADX INFO: renamed from: lambda$intentToSetup$58$com-ddinform-advers-activities-settings-SetupBinarActivity, reason: not valid java name */
    /* synthetic */ void m457x78806d1c(boolean z, View view) {
        Control.isSettingsChanged = true;
        if (z) {
            return;
        }
        this.saveSettingsTextButton.setAlpha(1.0f);
        this.saveSettingsTextButton.setClickable(true);
    }

    /* JADX INFO: renamed from: lambda$intentToSetup$59$com-ddinform-advers-activities-settings-SetupBinarActivity, reason: not valid java name */
    /* synthetic */ void m458x7e84387b(Switch r1, CompoundButton compoundButton, boolean z) {
        if (compoundButton.isPressed()) {
            if (r1 != null) {
                r1.setChecked(!z);
            }
            changeUnit();
            updateTextSetup();
        }
    }

    /* JADX INFO: renamed from: lambda$intentToSetup$60$com-ddinform-advers-activities-settings-SetupBinarActivity, reason: not valid java name */
    /* synthetic */ void m459x2d7b2a5(boolean z, View view) {
        Control.isSettingsChanged = true;
        this.saveSettingsTextButton.setAlpha(1.0f);
        if (z) {
            return;
        }
        this.saveSettingsTextButton.setClickable(true);
    }

    /* JADX INFO: renamed from: lambda$intentToSetup$61$com-ddinform-advers-activities-settings-SetupBinarActivity, reason: not valid java name */
    /* synthetic */ void m460x8db7e04(Switch r1, CompoundButton compoundButton, boolean z) {
        if (compoundButton.isPressed()) {
            if (r1 != null) {
                r1.setChecked(!z);
            }
            changeUnit();
            updateTextSetup();
        }
    }

    /* JADX INFO: renamed from: lambda$intentToSetup$62$com-ddinform-advers-activities-settings-SetupBinarActivity, reason: not valid java name */
    /* synthetic */ void m461xedf4963(boolean z, View view) {
        Control.isSettingsChanged = true;
        if (z) {
            return;
        }
        this.saveSettingsTextButton.setAlpha(1.0f);
        this.saveSettingsTextButton.setClickable(true);
    }

    /* JADX INFO: renamed from: lambda$intentToSetup$63$com-ddinform-advers-activities-settings-SetupBinarActivity, reason: not valid java name */
    /* synthetic */ void m462x14e314c2(boolean z, View view) {
        Control.isSettingsChanged = true;
        if (z) {
            return;
        }
        this.saveSettingsTextButton.setAlpha(1.0f);
        this.saveSettingsTextButton.setClickable(true);
    }

    public static Intent preferencesToIntent(SharedPreferences sharedPreferences) {
        int i;
        try {
            Intent intent = new Intent();
            Log.i(TAG, "preferencesToIntent, sPref:" + sharedPreferences.getAll());
            if (sharedPreferences.getInt(Preferences.KEY_WORK_TIME_UNLIMITED, 0) != 1) {
                sharedPreferences.getInt(Preferences.KEY_WORK_TIME_HOURS, 0);
                sharedPreferences.getInt(Preferences.KEY_WORK_TIME_MINUTES, 0);
                intent.putExtra(Intents.INTENT_WORK_TIME, Control.workTime);
            } else {
                intent.putExtra(Intents.INTENT_WORK_TIME, 65535);
            }
            if (sharedPreferences.getInt(Preferences.KEY_WARM_UP_AUTO, 0) == 1) {
                i = 2;
            } else {
                i = sharedPreferences.getInt(Preferences.KEY_WARM_UP_MANUAL, 0) == 1 ? 3 : 0;
            }
            intent.putExtra(Intents.INTENT_WARM_UP_MODE, i);
            intent.putExtra(Intents.INTENT_WARM_UP_SETPOINT, sharedPreferences.getInt(Preferences.KEY_WARM_UP_SETPOINT, 88));
            intent.putExtra(Intents.INTENT_PREHEATER_SETPOINT, sharedPreferences.getInt(Preferences.KEY_PREHEATER_TEMP_SETPOINT, 88));
            intent.putExtra(Intents.INTENT_PUMP_IN_STANDBY, sharedPreferences.getInt(Preferences.KEY_PUMP_IN_STANDBY, 0) != 1 ? 1 : 0);
            intent.putExtra(Intents.INTENT_PUMP_ON_ENGINE, sharedPreferences.getInt(Preferences.KEY_PUMP_ON_ENGINE, 0) == 1 ? 1 : 0);
            intent.putExtra(Intents.INTENT_FURNACE_ON, sharedPreferences.getInt(Preferences.KEY_TURN_ON_FURNACE, 0) != 1 ? 1 : 0);
            intent.putExtra(Intents.INTENT_FURNACE_SETPOINT, sharedPreferences.getInt(Preferences.KEY_FURNACE_TEMP_SETPOINT, 40));
            intent.putExtra(Intents.INTENT_SIGNALING_ON, sharedPreferences.getInt(Preferences.KEY_EXTERNAL_OPERATING, 0) != 1 ? 1 : 0);
            intent.putExtra(Intents.INTENT_ENGINE_ON, sharedPreferences.getInt(Preferences.KEY_ENGINE_INPUT, 0));
            intent.putExtra(Intents.INTENT_CELSIUS, sharedPreferences.getInt(Preferences.KEY_CELSIUS, 1) == 1 ? 1 : 0);
            intent.putExtra(Intents.INTENT_12_HOUR_FORMAT, sharedPreferences.getInt(Preferences.KEY_12_HOUR_FORMAT, 0) == 1 ? 1 : 0);
            intent.putExtra("VERSION_HEATER", sharedPreferences.getString(Preferences.KEY_INFO_HEATER_SV, Control.globalVersionHeater));
            intent.putExtra("VERSION_PANEL", sharedPreferences.getString(Preferences.KEY_INFO_PANEL_SV, Control.globalVersionPanel));
            intent.putExtra(Intents.INTENT_VERSION_MODEM, sharedPreferences.getString(Preferences.KEY_INFO_MODEM_SV, Control.globalVersionModem));
            return intent;
        } catch (Exception e) {
            e.printStackTrace();
            Log.e(TAG, "preferencesToIntent, exception: " + e);
            return null;
        }
    }

    public static boolean intentToPreferences(SharedPreferences sharedPreferences, Bundle bundle) {
        boolean z;
        try {
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            Log.i(TAG, "intentToPreferences, arguments:" + bundle);
            int i = bundle.getInt(Intents.INTENT_WORK_TIME, -1);
            boolean z2 = true;
            if (i != -1) {
                if (i == 65535) {
                    editorEdit.putInt(Preferences.KEY_WORK_TIME_UNLIMITED, 1);
                } else {
                    editorEdit.putInt(Preferences.KEY_WORK_TIME_UNLIMITED, 0);
                    editorEdit.putInt(Preferences.KEY_WORK_TIME_DAYS, 0);
                    editorEdit.putInt(Preferences.KEY_WORK_TIME_HOURS, i / 60);
                    editorEdit.putInt(Preferences.KEY_WORK_TIME_MINUTES, i % 60);
                }
                z = true;
            } else {
                z = false;
            }
            int i2 = bundle.getInt(Intents.INTENT_WARM_UP_MODE, -1);
            if (i2 != -1) {
                if (i2 == 0) {
                    editorEdit.putInt(Preferences.KEY_WARM_UP_AUTO, 0);
                    editorEdit.putInt(Preferences.KEY_WARM_UP_MANUAL, 0);
                } else if (i2 == 2) {
                    editorEdit.putInt(Preferences.KEY_WARM_UP_AUTO, 1);
                    editorEdit.putInt(Preferences.KEY_WARM_UP_MANUAL, 0);
                } else if (i2 == 3) {
                    editorEdit.putInt(Preferences.KEY_WARM_UP_AUTO, 0);
                    editorEdit.putInt(Preferences.KEY_WARM_UP_MANUAL, 1);
                }
                z = true;
            }
            int i3 = bundle.getInt(Intents.INTENT_WARM_UP_SETPOINT, -1);
            if (i3 != -1) {
                editorEdit.putInt(Preferences.KEY_WARM_UP_SETPOINT, i3);
                z = true;
            }
            int i4 = bundle.getInt(Intents.INTENT_PREHEATER_SETPOINT, -1);
            if (i4 != -1) {
                editorEdit.putInt(Preferences.KEY_PREHEATER_TEMP_SETPOINT, i4);
                z = true;
            }
            int i5 = bundle.getInt(Intents.INTENT_PUMP_IN_STANDBY, -1);
            if (i5 != -1) {
                editorEdit.putInt(Preferences.KEY_PUMP_IN_STANDBY, i5 == 1 ? 0 : 1);
                z = true;
            }
            int i6 = bundle.getInt(Intents.INTENT_PUMP_ON_ENGINE, -1);
            if (i6 != -1) {
                editorEdit.putInt(Preferences.KEY_PUMP_ON_ENGINE, i6 & 1);
                z = true;
            }
            int i7 = bundle.getInt(Intents.INTENT_FURNACE_ON, -1);
            if (i7 != -1) {
                editorEdit.putInt(Preferences.KEY_TURN_ON_FURNACE, i7 == 1 ? 0 : 1);
                z = true;
            }
            int i8 = bundle.getInt(Intents.INTENT_FURNACE_SETPOINT, -1);
            if (i8 != -1) {
                editorEdit.putInt(Preferences.KEY_FURNACE_TEMP_SETPOINT, i8);
                z = true;
            }
            int i9 = bundle.getInt(Intents.INTENT_SIGNALING_ON, -1);
            if (i9 != -1) {
                editorEdit.putInt(Preferences.KEY_EXTERNAL_OPERATING, i9 == 1 ? 0 : 1);
                z = true;
            }
            int i10 = bundle.getInt(Intents.INTENT_ENGINE_ON, -1);
            if (i10 != -1) {
                editorEdit.putInt(Preferences.KEY_ENGINE_INPUT, i10 & 1);
                z = true;
            }
            int i11 = bundle.getInt(Intents.INTENT_CELSIUS, -1);
            if (i11 != -1) {
                editorEdit.putInt(Preferences.KEY_CELSIUS, i11 & 1);
                z = true;
            }
            int i12 = bundle.getInt(Intents.INTENT_12_HOUR_FORMAT, 0);
            if (i12 != -1) {
                editorEdit.putInt(Preferences.KEY_12_HOUR_FORMAT, i12 & 1);
            } else {
                z2 = z;
            }
            String string = bundle.getString("VERSION_HEATER", "");
            if (!string.isEmpty()) {
                editorEdit.putString(Preferences.KEY_INFO_HEATER_SV, string);
            }
            String string2 = bundle.getString("VERSION_PANEL", "");
            if (!string2.isEmpty()) {
                editorEdit.putString(Preferences.KEY_INFO_PANEL_SV, string2);
            }
            String string3 = bundle.getString(Intents.INTENT_VERSION_MODEM, "");
            if (!string3.isEmpty()) {
                editorEdit.putString(Preferences.KEY_INFO_MODEM_SV, string3);
            }
            String string4 = bundle.getString(Intents.INTENT_ID_DEVICE, "");
            if (!string4.isEmpty()) {
                editorEdit.putString(Preferences.KEY_INFO_HEATER_ID, string4);
                Log.i(TAG, "intentToPreferences idHeater:" + string4);
            }
            editorEdit.apply();
            setControlData(sharedPreferences);
            return z2;
        } catch (Exception e) {
            e.printStackTrace();
            Log.e(TAG, "intentToPreferences, exception: " + e);
            return false;
        }
    }

    public void viewWorkTime() {
        TimePicker timePicker;
        if (!getSharedPreferences("user", 0).getBoolean(Preferences.KEY_MODEM_ECO_DEVICE, false) || (timePicker = (TimePicker) findViewById(R.id.picker_setupWorkTime)) == null) {
            return;
        }
        timePicker.setIs24HourView(true);
    }

    private static void setControlData(SharedPreferences sharedPreferences) {
        Control.isCelsius = sharedPreferences.getInt(Preferences.KEY_CELSIUS, 1) == 1;
        Control.is12H = sharedPreferences.getInt(Preferences.KEY_12_HOUR_FORMAT, 0) == 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateTextSetup() {
        SeekBar seekBar = (SeekBar) findViewById(R.id.seek_setupWarmUpTempSetpoint);
        TextView textView = (TextView) findViewById(R.id.text_setupWarmUpTempSetpoint);
        SeekBar seekBar2 = (SeekBar) findViewById(R.id.seek_setupPreheaterTempSetpoint);
        TextView textView2 = (TextView) findViewById(R.id.text_setupPreheaterTempSetpoint);
        SeekBar seekBar3 = (SeekBar) findViewById(R.id.seek_setupFurnaceTempSetpoint);
        TextView textView3 = (TextView) findViewById(R.id.text_setupFurnaceTempSetpoint);
        Switch r6 = (Switch) findViewById(R.id.switch_setupSystemCelsius);
        if (r6 == null || seekBar == null || seekBar2 == null || seekBar3 == null || textView == null || textView2 == null || textView3 == null || !getSharedPreferences("user", 0).getBoolean(Preferences.KEY_MODEM_ECO_DEVICE, false)) {
            return;
        }
        if (r6.isChecked()) {
            String string = getString(R.string.celsiusTemperature);
            textView.setText((seekBar.getProgress() + 70) + string);
            textView2.setText((seekBar2.getProgress() + 20) + string);
            textView3.setText((seekBar3.getProgress() + 30) + string);
            return;
        }
        String string2 = getString(R.string.fahrenheitTemperature);
        textView.setText((seekBar.getProgress() + 170) + string2);
        textView2.setText((seekBar2.getProgress() + 70) + string2);
        textView3.setText((seekBar3.getProgress() + 90) + string2);
    }

    private void changeUnit() {
        SeekBar seekBar = (SeekBar) findViewById(R.id.seek_setupWarmUpTempSetpoint);
        SeekBar seekBar2 = (SeekBar) findViewById(R.id.seek_setupPreheaterTempSetpoint);
        SeekBar seekBar3 = (SeekBar) findViewById(R.id.seek_setupFurnaceTempSetpoint);
        Switch r3 = (Switch) findViewById(R.id.switch_setupSystemCelsius);
        if (r3 == null || seekBar == null || seekBar2 == null || seekBar3 == null) {
            return;
        }
        if (r3.isChecked()) {
            seekBar.setMax(255);
            seekBar2.setMax(255);
            seekBar3.setMax(255);
            seekBar.setProgress(Math.round(Control.farToCel(seekBar.getProgress() + BarcodeUtils.ROTATION_180) - 80.0f));
            seekBar2.setProgress(Math.round(Control.farToCel(seekBar2.getProgress() + 70) - 20.0f));
            seekBar3.setProgress(Math.round(Control.farToCel(seekBar3.getProgress() + 90) - 30.0f));
            seekBar.setMax(15);
            seekBar2.setMax(75);
            seekBar3.setMax(30);
            return;
        }
        seekBar.setMax(255);
        seekBar2.setMax(255);
        seekBar3.setMax(255);
        seekBar.setProgress(Math.round(Control.celToFar(seekBar.getProgress() + 80) - 180.0f));
        seekBar2.setProgress(Math.round(Control.celToFar(seekBar2.getProgress() + 20) - 70.0f));
        seekBar3.setProgress(Math.round(Control.celToFar(seekBar3.getProgress() + 60) - 90.0f));
        seekBar.setMax(20);
        seekBar2.setMax(130);
        seekBar3.setMax(50);
    }

    public void onClickCheckUpdate(View view) {
        Intent intent = new Intent(this, (Class<?>) CheckUpdateActivity.class);
        intent.putExtra(Intents.INTENT_TYPE_DEVICE, this.typeDevice);
        intent.putExtra("VERSION_PANEL", this.versionPanel);
        intent.putExtra("VERSION_HEATER", this.versionHeater);
        startActivity(intent);
    }

    public void onClickDebug(View view) {
        startActivity(new Intent(this, (Class<?>) DebugActivity.class));
    }

    public void setInfiniteScreenMode(boolean z) {
        if (z) {
            getWindow().addFlags(128);
        }
    }

    private void executeWhenGetInfo(final Runnable runnable) {
        this.handler.postDelayed(new Runnable() { // from class: com.ddinform.advers.activities.settings.SetupBinarActivity.13
            @Override // java.lang.Runnable
            public void run() {
                if (Control.serverGetHeaterInfoCode != 200) {
                    SetupBinarActivity.this.showPreloader();
                    if (SetupBinarActivity.this.isShowLoading) {
                        SetupBinarActivity.this.isShowLoading = false;
                    }
                    SetupBinarActivity.this.handler.postDelayed(this, 500L);
                    return;
                }
                new Handler().postDelayed(runnable, 500L);
            }
        }, 1000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showPreloader() {
        hidePreloader();
    }

    private void hidePreloader() {
        this.preloaderBar.setVisibility(8);
        this.installationCardLayout.setVisibility(0);
        this.saveProfileTextButton.setVisibility(0);
    }

    public void viewSettingsBottomSheetDialog(final FragmentManager fragmentManager, final DialogFragment dialogFragment, final String str) {
        if (fragmentManager == null || dialogFragment == null) {
            return;
        }
        try {
            if (fragmentManager.isDestroyed()) {
                return;
            }
            if (fragmentManager.isStateSaved()) {
                new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.ddinform.advers.activities.settings.SetupBinarActivity$$ExternalSyntheticLambda8
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.m522xbac39a6f(fragmentManager, dialogFragment, str);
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

    /* JADX INFO: renamed from: lambda$viewSettingsBottomSheetDialog$64$com-ddinform-advers-activities-settings-SetupBinarActivity, reason: not valid java name */
    /* synthetic */ void m522xbac39a6f(FragmentManager fragmentManager, DialogFragment dialogFragment, String str) {
        if (fragmentManager.isDestroyed() || fragmentManager.isStateSaved()) {
            return;
        }
        viewSettingsBottomSheetDialog(fragmentManager, dialogFragment, str);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        isAction = true;
        Control.onClickCloseSettings = false;
        Control.isSettingsChanged = false;
        Control.isProfileChanged = false;
        Control.serverSettingsCode = 0;
        Control.getSettingsState = 0;
        Control.isSettingsClosed = false;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        isAction = false;
        Control.showLoadSettingsToastOnce = true;
        Control.isCheckSettingsSet = false;
        Control.isSliderChanged = false;
        Control.isSettingsClosed = true;
        Control.isGetCarModelsOnce = true;
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        Control.onClickCloseSettings = true;
        SharedPreferences sharedPreferences = getSharedPreferences("user", 0);
        if (!sharedPreferences.getBoolean(Preferences.KEY_MODEM_ECO_DEVICE, false)) {
            if (Control.isSettingsChanged || Control.isProfileChanged) {
                SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                editorEdit.putBoolean(Preferences.KEY_SETTINGS_TO_MAIN, true);
                editorEdit.putBoolean(Preferences.KEY_SETTINGS_TO_TIMERS, false);
                editorEdit.putBoolean(Preferences.KEY_SETTINGS_TO_DEVICES, false);
                editorEdit.apply();
                viewSettingsBottomSheetDialog(getSupportFragmentManager(), new DialogExitSettings(), "DialogExitSettings");
                return;
            }
            Intent intent = new Intent(Intents.MAIN_BROADCAST_ACTION);
            intent.putExtra(Intents.INTENT_BOTTOM_NAV_MAIN, true);
            sendBroadcast(intent);
            Intent intent2 = new Intent(this, (Class<?>) MainActivity.class);
            intent2.setFlags(603979776);
            overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
            startActivity(intent2);
            finish();
            return;
        }
        Intent intent3 = setupToIntent();
        if (intent3 != null) {
            setResult(-1, intent3);
        }
        finish();
    }

    public void resetCarBrandSpinnerPlaceholder() {
        this.isResetCarBrand = true;
        Control.initialCarBrandSelection = true;
        setupVehicleCarSpinner();
        this.heaterProfileCarBrandPicker.setText(R.string.installation_type_value_not_selected);
        this.saveProfileTextButton.setAlpha(0.3f);
        this.saveProfileTextButton.setClickable(false);
    }

    public void resetCarModelSpinnerPlaceholder() {
        this.isResetCarModel = true;
        Control.initialCarModelSelection = true;
        setupVehicleCarModelsSpinner();
        this.heaterProfileCarModelPicker.setText(R.string.installation_type_value_not_selected);
        this.saveProfileTextButton.setAlpha(0.3f);
        this.saveProfileTextButton.setClickable(false);
    }

    private void setupPreheaterTempHandlers() {
        this.handlerPreheaterTemp = new Handler();
        this.incrementRunnablePreheaterTemp = new Runnable() { // from class: com.ddinform.advers.activities.settings.SetupBinarActivity.14
            @Override // java.lang.Runnable
            public void run() {
                if (!SetupBinarActivity.this.isLongPlusPreheaterTemp || SetupBinarActivity.this.currentPreheaterTempSetpointValue >= 95) {
                    return;
                }
                SetupBinarActivity setupBinarActivity = SetupBinarActivity.this;
                setupBinarActivity.currentPreheaterTempSetpointValue = Math.min(setupBinarActivity.currentPreheaterTempSetpointValue + 5, 95);
                SetupBinarActivity.this.preheaterTempSetpointText.setText(String.valueOf(SetupBinarActivity.this.currentPreheaterTempSetpointValue));
                SetupBinarActivity.this.handlerPreheaterTemp.postDelayed(this, 200L);
            }
        };
        this.decrementRunnablePreheaterTemp = new Runnable() { // from class: com.ddinform.advers.activities.settings.SetupBinarActivity.15
            @Override // java.lang.Runnable
            public void run() {
                if (!SetupBinarActivity.this.isLongMinusPreheaterTemp || SetupBinarActivity.this.currentPreheaterTempSetpointValue <= 20) {
                    return;
                }
                SetupBinarActivity setupBinarActivity = SetupBinarActivity.this;
                setupBinarActivity.currentPreheaterTempSetpointValue = Math.max(setupBinarActivity.currentPreheaterTempSetpointValue - 5, 20);
                SetupBinarActivity.this.preheaterTempSetpointText.setText(String.valueOf(SetupBinarActivity.this.currentPreheaterTempSetpointValue));
                SetupBinarActivity.this.handlerPreheaterTemp.postDelayed(this, 200L);
            }
        };
    }

    private void setupPreheaterTempButtonListeners() {
        this.preheaterTempSetpointIncrementButton.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.settings.SetupBinarActivity$$ExternalSyntheticLambda22
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m508xb41a1030(view);
            }
        });
        this.preheaterTempSetpointIncrementButton.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.ddinform.advers.activities.settings.SetupBinarActivity$$ExternalSyntheticLambda33
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                return this.f$0.m509xba1ddb8f(view);
            }
        });
        this.preheaterTempSetpointIncrementButton.setOnTouchListener(new View.OnTouchListener() { // from class: com.ddinform.advers.activities.settings.SetupBinarActivity$$ExternalSyntheticLambda44
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return this.f$0.m510xc021a6ee(view, motionEvent);
            }
        });
        this.preheaterTempSetpointDecrementButton.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.settings.SetupBinarActivity$$ExternalSyntheticLambda55
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m511xc625724d(view);
            }
        });
        this.preheaterTempSetpointDecrementButton.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.ddinform.advers.activities.settings.SetupBinarActivity$$ExternalSyntheticLambda66
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                return this.f$0.m512xcc293dac(view);
            }
        });
        this.preheaterTempSetpointDecrementButton.setOnTouchListener(new View.OnTouchListener() { // from class: com.ddinform.advers.activities.settings.SetupBinarActivity$$ExternalSyntheticLambda77
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return this.f$0.m513x507cb7d6(view, motionEvent);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$setupPreheaterTempButtonListeners$65$com-ddinform-advers-activities-settings-SetupBinarActivity, reason: not valid java name */
    /* synthetic */ void m508xb41a1030(View view) {
        onPreheaterTempPlusSingleClick();
        Control.isSettingsChanged = true;
        if (getSharedPreferences("user", 0).getBoolean(Preferences.KEY_MODEM_ECO_DEVICE, false)) {
            return;
        }
        this.saveSettingsTextButton.setAlpha(1.0f);
        this.saveSettingsTextButton.setClickable(true);
    }

    /* JADX INFO: renamed from: lambda$setupPreheaterTempButtonListeners$66$com-ddinform-advers-activities-settings-SetupBinarActivity, reason: not valid java name */
    /* synthetic */ boolean m509xba1ddb8f(View view) {
        onPreheaterTempPlusLongPressStart();
        Control.isSettingsChanged = true;
        if (!getSharedPreferences("user", 0).getBoolean(Preferences.KEY_MODEM_ECO_DEVICE, false)) {
            this.saveSettingsTextButton.setAlpha(1.0f);
            this.saveSettingsTextButton.setClickable(true);
        }
        return true;
    }

    /* JADX INFO: renamed from: lambda$setupPreheaterTempButtonListeners$67$com-ddinform-advers-activities-settings-SetupBinarActivity, reason: not valid java name */
    /* synthetic */ boolean m510xc021a6ee(View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 1) {
            if (this.isLongPlusPreheaterTemp) {
                onPreheaterTempPlusLongPressEnd();
            }
            Control.isSettingsChanged = true;
            if (!getSharedPreferences("user", 0).getBoolean(Preferences.KEY_MODEM_ECO_DEVICE, false)) {
                this.saveSettingsTextButton.setAlpha(1.0f);
                this.saveSettingsTextButton.setClickable(true);
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: lambda$setupPreheaterTempButtonListeners$68$com-ddinform-advers-activities-settings-SetupBinarActivity, reason: not valid java name */
    /* synthetic */ void m511xc625724d(View view) {
        onPreheaterTempMinusSingleClick();
        Control.isSettingsChanged = true;
        if (getSharedPreferences("user", 0).getBoolean(Preferences.KEY_MODEM_ECO_DEVICE, false)) {
            return;
        }
        this.saveSettingsTextButton.setAlpha(1.0f);
        this.saveSettingsTextButton.setClickable(true);
    }

    /* JADX INFO: renamed from: lambda$setupPreheaterTempButtonListeners$69$com-ddinform-advers-activities-settings-SetupBinarActivity, reason: not valid java name */
    /* synthetic */ boolean m512xcc293dac(View view) {
        onPreheaterTempMinusLongPressStart();
        Control.isSettingsChanged = true;
        if (!getSharedPreferences("user", 0).getBoolean(Preferences.KEY_MODEM_ECO_DEVICE, false)) {
            this.saveSettingsTextButton.setAlpha(1.0f);
            this.saveSettingsTextButton.setClickable(true);
        }
        return true;
    }

    /* JADX INFO: renamed from: lambda$setupPreheaterTempButtonListeners$70$com-ddinform-advers-activities-settings-SetupBinarActivity, reason: not valid java name */
    /* synthetic */ boolean m513x507cb7d6(View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 1) {
            if (this.isLongMinusPreheaterTemp) {
                onPreheaterTempMinusLongPressEnd();
            }
            Control.isSettingsChanged = true;
            if (!getSharedPreferences("user", 0).getBoolean(Preferences.KEY_MODEM_ECO_DEVICE, false)) {
                this.saveSettingsTextButton.setAlpha(1.0f);
                this.saveSettingsTextButton.setClickable(true);
            }
        }
        return false;
    }

    private void onPreheaterTempPlusSingleClick() {
        int currentPreheaterTempSetpointValue = getCurrentPreheaterTempSetpointValue();
        this.currentPreheaterTempSetpointValue = currentPreheaterTempSetpointValue;
        if (currentPreheaterTempSetpointValue < 95) {
            int i = currentPreheaterTempSetpointValue + 1;
            this.currentPreheaterTempSetpointValue = i;
            this.preheaterTempSetpointText.setText(String.valueOf(i));
            Control.isSettingsChanged = true;
            this.saveSettingsTextButton.setAlpha(1.0f);
            this.saveSettingsTextButton.setClickable(true);
            this.preheaterTempSetpointText.setText(String.valueOf(this.currentPreheaterTempSetpointValue));
        }
    }

    private void onPreheaterTempPlusLongPressStart() {
        this.currentPreheaterTempSetpointValue = getCurrentPreheaterTempSetpointValue();
        this.isLongPlusPreheaterTemp = true;
        this.handlerPreheaterTemp.postDelayed(this.incrementRunnablePreheaterTemp, 500L);
    }

    private void onPreheaterTempPlusLongPressEnd() {
        this.isLongPlusPreheaterTemp = false;
        this.handlerPreheaterTemp.removeCallbacks(this.incrementRunnablePreheaterTemp);
    }

    private void onPreheaterTempMinusSingleClick() {
        int currentPreheaterTempSetpointValue = getCurrentPreheaterTempSetpointValue();
        this.currentPreheaterTempSetpointValue = currentPreheaterTempSetpointValue;
        if (currentPreheaterTempSetpointValue > 20) {
            this.currentPreheaterTempSetpointValue = currentPreheaterTempSetpointValue - 1;
            Control.isSettingsChanged = true;
            this.saveSettingsTextButton.setAlpha(1.0f);
            this.saveSettingsTextButton.setClickable(true);
            this.preheaterTempSetpointText.setText(String.valueOf(this.currentPreheaterTempSetpointValue));
        }
    }

    private void onPreheaterTempMinusLongPressStart() {
        this.currentPreheaterTempSetpointValue = getCurrentPreheaterTempSetpointValue();
        this.isLongMinusPreheaterTemp = true;
        this.handlerPreheaterTemp.postDelayed(this.decrementRunnablePreheaterTemp, 500L);
    }

    private void onPreheaterTempMinusLongPressEnd() {
        this.isLongMinusPreheaterTemp = false;
        this.handlerPreheaterTemp.removeCallbacks(this.decrementRunnablePreheaterTemp);
    }

    private int getCurrentPreheaterTempSetpointValue() {
        try {
            String string = this.preheaterTempSetpointText.getText().toString();
            if (string.isEmpty()) {
                return 88;
            }
            return Integer.parseInt(string);
        } catch (NumberFormatException unused) {
            return 88;
        }
    }

    private void setupWarmupTempHandlers() {
        this.handlerWarmupTemp = new Handler();
        this.incrementRunnableWarmupTemp = new Runnable() { // from class: com.ddinform.advers.activities.settings.SetupBinarActivity.16
            @Override // java.lang.Runnable
            public void run() {
                if (!SetupBinarActivity.this.isLongPlusWarmupTemp || SetupBinarActivity.this.currentWarmupTempSetpointValue >= 95) {
                    return;
                }
                SetupBinarActivity setupBinarActivity = SetupBinarActivity.this;
                setupBinarActivity.currentWarmupTempSetpointValue = Math.min(setupBinarActivity.currentWarmupTempSetpointValue + 5, 95);
                SetupBinarActivity.this.warmUpTempSetpointText.setText(String.valueOf(SetupBinarActivity.this.currentWarmupTempSetpointValue));
                SetupBinarActivity.this.handlerWarmupTemp.postDelayed(this, 200L);
            }
        };
        this.decrementRunnableWarmupTemp = new Runnable() { // from class: com.ddinform.advers.activities.settings.SetupBinarActivity.17
            @Override // java.lang.Runnable
            public void run() {
                if (!SetupBinarActivity.this.isLongMinusWarmupTemp || SetupBinarActivity.this.currentWarmupTempSetpointValue <= 70) {
                    return;
                }
                SetupBinarActivity setupBinarActivity = SetupBinarActivity.this;
                setupBinarActivity.currentWarmupTempSetpointValue = Math.max(setupBinarActivity.currentWarmupTempSetpointValue - 5, 70);
                SetupBinarActivity.this.warmUpTempSetpointText.setText(String.valueOf(SetupBinarActivity.this.currentWarmupTempSetpointValue));
                SetupBinarActivity.this.handlerWarmupTemp.postDelayed(this, 200L);
            }
        };
    }

    private void setupWarmupTempButtonListeners() {
        this.warmUpTempSetpointIncrementButton.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.settings.SetupBinarActivity$$ExternalSyntheticLambda52
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m516xd2f99755(view);
            }
        });
        this.warmUpTempSetpointIncrementButton.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.ddinform.advers.activities.settings.SetupBinarActivity$$ExternalSyntheticLambda53
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                return this.f$0.m517xd8fd62b4(view);
            }
        });
        this.warmUpTempSetpointIncrementButton.setOnTouchListener(new View.OnTouchListener() { // from class: com.ddinform.advers.activities.settings.SetupBinarActivity$$ExternalSyntheticLambda54
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return this.f$0.m518xdf012e13(view, motionEvent);
            }
        });
        this.warmUpTempSetpointDecrementButton.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.settings.SetupBinarActivity$$ExternalSyntheticLambda56
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m519xe504f972(view);
            }
        });
        this.warmUpTempSetpointDecrementButton.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.ddinform.advers.activities.settings.SetupBinarActivity$$ExternalSyntheticLambda57
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                return this.f$0.m520xeb08c4d1(view);
            }
        });
        this.warmUpTempSetpointDecrementButton.setOnTouchListener(new View.OnTouchListener() { // from class: com.ddinform.advers.activities.settings.SetupBinarActivity$$ExternalSyntheticLambda58
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return this.f$0.m521xf10c9030(view, motionEvent);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$setupWarmupTempButtonListeners$71$com-ddinform-advers-activities-settings-SetupBinarActivity, reason: not valid java name */
    /* synthetic */ void m516xd2f99755(View view) {
        onWarmupTempPlusSingleClick();
        Control.isSettingsChanged = true;
        if (getSharedPreferences("user", 0).getBoolean(Preferences.KEY_MODEM_ECO_DEVICE, false)) {
            return;
        }
        this.saveSettingsTextButton.setAlpha(1.0f);
        this.saveSettingsTextButton.setClickable(true);
    }

    /* JADX INFO: renamed from: lambda$setupWarmupTempButtonListeners$72$com-ddinform-advers-activities-settings-SetupBinarActivity, reason: not valid java name */
    /* synthetic */ boolean m517xd8fd62b4(View view) {
        onWarmupTempPlusLongPressStart();
        Control.isSettingsChanged = true;
        if (!getSharedPreferences("user", 0).getBoolean(Preferences.KEY_MODEM_ECO_DEVICE, false)) {
            this.saveSettingsTextButton.setAlpha(1.0f);
            this.saveSettingsTextButton.setClickable(true);
        }
        return true;
    }

    /* JADX INFO: renamed from: lambda$setupWarmupTempButtonListeners$73$com-ddinform-advers-activities-settings-SetupBinarActivity, reason: not valid java name */
    /* synthetic */ boolean m518xdf012e13(View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 1) {
            if (this.isLongPlusWarmupTemp) {
                onWarmupTempPlusLongPressEnd();
            }
            Control.isSettingsChanged = true;
            if (!getSharedPreferences("user", 0).getBoolean(Preferences.KEY_MODEM_ECO_DEVICE, false)) {
                this.saveSettingsTextButton.setAlpha(1.0f);
                this.saveSettingsTextButton.setClickable(true);
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: lambda$setupWarmupTempButtonListeners$74$com-ddinform-advers-activities-settings-SetupBinarActivity, reason: not valid java name */
    /* synthetic */ void m519xe504f972(View view) {
        onWarmupTempMinusSingleClick();
    }

    /* JADX INFO: renamed from: lambda$setupWarmupTempButtonListeners$75$com-ddinform-advers-activities-settings-SetupBinarActivity, reason: not valid java name */
    /* synthetic */ boolean m520xeb08c4d1(View view) {
        onWarmupTempMinusLongPressStart();
        Control.isSettingsChanged = true;
        if (!getSharedPreferences("user", 0).getBoolean(Preferences.KEY_MODEM_ECO_DEVICE, false)) {
            this.saveSettingsTextButton.setAlpha(1.0f);
            this.saveSettingsTextButton.setClickable(true);
        }
        return true;
    }

    /* JADX INFO: renamed from: lambda$setupWarmupTempButtonListeners$76$com-ddinform-advers-activities-settings-SetupBinarActivity, reason: not valid java name */
    /* synthetic */ boolean m521xf10c9030(View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 1) {
            if (this.isLongMinusWarmupTemp) {
                onWarmupTempMinusLongPressEnd();
            }
            Control.isSettingsChanged = true;
            if (!getSharedPreferences("user", 0).getBoolean(Preferences.KEY_MODEM_ECO_DEVICE, false)) {
                this.saveSettingsTextButton.setAlpha(1.0f);
                this.saveSettingsTextButton.setClickable(true);
            }
        }
        return false;
    }

    private void onWarmupTempPlusSingleClick() {
        int currentWarmupTempSetpointValue = getCurrentWarmupTempSetpointValue();
        this.currentWarmupTempSetpointValue = currentWarmupTempSetpointValue;
        if (currentWarmupTempSetpointValue < 95) {
            this.currentWarmupTempSetpointValue = currentWarmupTempSetpointValue + 1;
            Control.isSettingsChanged = true;
            this.saveSettingsTextButton.setAlpha(1.0f);
            this.saveSettingsTextButton.setClickable(true);
            this.warmUpTempSetpointText.setText(String.valueOf(this.currentWarmupTempSetpointValue));
        }
    }

    private void onWarmupTempPlusLongPressStart() {
        this.currentWarmupTempSetpointValue = getCurrentWarmupTempSetpointValue();
        this.isLongPlusWarmupTemp = true;
        this.handlerWarmupTemp.postDelayed(this.incrementRunnableWarmupTemp, 500L);
    }

    private void onWarmupTempPlusLongPressEnd() {
        this.isLongPlusWarmupTemp = false;
        this.handlerWarmupTemp.removeCallbacks(this.incrementRunnableWarmupTemp);
    }

    private void onWarmupTempMinusSingleClick() {
        int currentWarmupTempSetpointValue = getCurrentWarmupTempSetpointValue();
        this.currentWarmupTempSetpointValue = currentWarmupTempSetpointValue;
        if (currentWarmupTempSetpointValue > 70) {
            this.currentWarmupTempSetpointValue = currentWarmupTempSetpointValue - 1;
            Control.isSettingsChanged = true;
            this.saveSettingsTextButton.setAlpha(1.0f);
            this.saveSettingsTextButton.setClickable(true);
            this.warmUpTempSetpointText.setText(String.valueOf(this.currentWarmupTempSetpointValue));
        }
    }

    private void onWarmupTempMinusLongPressStart() {
        this.currentWarmupTempSetpointValue = getCurrentWarmupTempSetpointValue();
        this.isLongMinusWarmupTemp = true;
        this.handlerWarmupTemp.postDelayed(this.decrementRunnableWarmupTemp, 500L);
    }

    private void onWarmupTempMinusLongPressEnd() {
        this.isLongMinusWarmupTemp = false;
        this.handlerWarmupTemp.removeCallbacks(this.decrementRunnableWarmupTemp);
    }

    private int getCurrentWarmupTempSetpointValue() {
        try {
            String string = this.warmUpTempSetpointText.getText().toString();
            if (string.isEmpty()) {
                return 88;
            }
            return Integer.parseInt(string);
        } catch (NumberFormatException unused) {
            return 88;
        }
    }

    private void setupFurnaceTempHandlers() {
        this.handlerFurnaceTemp = new Handler();
        this.incrementRunnableFurnaceTemp = new Runnable() { // from class: com.ddinform.advers.activities.settings.SetupBinarActivity.18
            @Override // java.lang.Runnable
            public void run() {
                if (!SetupBinarActivity.this.isLongPlusFurnaceTemp || SetupBinarActivity.this.currentFurnaceTempSetpointValue >= 60) {
                    return;
                }
                SetupBinarActivity setupBinarActivity = SetupBinarActivity.this;
                setupBinarActivity.currentFurnaceTempSetpointValue = Math.min(setupBinarActivity.currentFurnaceTempSetpointValue + 5, 60);
                SetupBinarActivity.this.furnaceSetpointText.setText(String.valueOf(SetupBinarActivity.this.currentFurnaceTempSetpointValue));
                SetupBinarActivity.this.handlerFurnaceTemp.postDelayed(this, 200L);
            }
        };
        this.decrementRunnableFurnaceTemp = new Runnable() { // from class: com.ddinform.advers.activities.settings.SetupBinarActivity.19
            @Override // java.lang.Runnable
            public void run() {
                if (!SetupBinarActivity.this.isLongMinusFurnaceTemp || SetupBinarActivity.this.currentFurnaceTempSetpointValue <= 30) {
                    return;
                }
                SetupBinarActivity setupBinarActivity = SetupBinarActivity.this;
                setupBinarActivity.currentFurnaceTempSetpointValue = Math.max(setupBinarActivity.currentFurnaceTempSetpointValue - 5, 30);
                SetupBinarActivity.this.furnaceSetpointText.setText(String.valueOf(SetupBinarActivity.this.currentFurnaceTempSetpointValue));
                SetupBinarActivity.this.handlerFurnaceTemp.postDelayed(this, 200L);
            }
        };
    }

    private void setupFurnaceTempButtonListeners() {
        this.furnaceTempSetpointIncrementButton.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.settings.SetupBinarActivity$$ExternalSyntheticLambda84
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m501x2cd46017(view);
            }
        });
        this.furnaceTempSetpointIncrementButton.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.ddinform.advers.activities.settings.SetupBinarActivity$$ExternalSyntheticLambda85
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                return this.f$0.m502x32d82b76(view);
            }
        });
        this.furnaceTempSetpointIncrementButton.setOnTouchListener(new View.OnTouchListener() { // from class: com.ddinform.advers.activities.settings.SetupBinarActivity$$ExternalSyntheticLambda1
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return this.f$0.m503x38dbf6d5(view, motionEvent);
            }
        });
        this.furnaceTempSetpointDecrementButton.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.settings.SetupBinarActivity$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m504xbd2f70ff(view);
            }
        });
        this.furnaceTempSetpointDecrementButton.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.ddinform.advers.activities.settings.SetupBinarActivity$$ExternalSyntheticLambda3
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                return this.f$0.m505xc3333c5e(view);
            }
        });
        this.furnaceTempSetpointDecrementButton.setOnTouchListener(new View.OnTouchListener() { // from class: com.ddinform.advers.activities.settings.SetupBinarActivity$$ExternalSyntheticLambda4
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return this.f$0.m506xc93707bd(view, motionEvent);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$setupFurnaceTempButtonListeners$77$com-ddinform-advers-activities-settings-SetupBinarActivity, reason: not valid java name */
    /* synthetic */ void m501x2cd46017(View view) {
        onFurnaceTempPlusSingleClick();
        Control.isSettingsChanged = true;
        if (getSharedPreferences("user", 0).getBoolean(Preferences.KEY_MODEM_ECO_DEVICE, false)) {
            return;
        }
        this.saveSettingsTextButton.setAlpha(1.0f);
        this.saveSettingsTextButton.setClickable(true);
    }

    /* JADX INFO: renamed from: lambda$setupFurnaceTempButtonListeners$78$com-ddinform-advers-activities-settings-SetupBinarActivity, reason: not valid java name */
    /* synthetic */ boolean m502x32d82b76(View view) {
        onFurnaceTempPlusLongPressStart();
        Control.isSettingsChanged = true;
        if (!getSharedPreferences("user", 0).getBoolean(Preferences.KEY_MODEM_ECO_DEVICE, false)) {
            this.saveSettingsTextButton.setAlpha(1.0f);
            this.saveSettingsTextButton.setClickable(true);
        }
        return true;
    }

    /* JADX INFO: renamed from: lambda$setupFurnaceTempButtonListeners$79$com-ddinform-advers-activities-settings-SetupBinarActivity, reason: not valid java name */
    /* synthetic */ boolean m503x38dbf6d5(View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 1) {
            if (this.isLongPlusFurnaceTemp) {
                onFurnaceTempPlusLongPressEnd();
            }
            Control.isSettingsChanged = true;
            if (!getSharedPreferences("user", 0).getBoolean(Preferences.KEY_MODEM_ECO_DEVICE, false)) {
                this.saveSettingsTextButton.setAlpha(1.0f);
                this.saveSettingsTextButton.setClickable(true);
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: lambda$setupFurnaceTempButtonListeners$80$com-ddinform-advers-activities-settings-SetupBinarActivity, reason: not valid java name */
    /* synthetic */ void m504xbd2f70ff(View view) {
        onFurnaceTempMinusSingleClick();
        Control.isSettingsChanged = true;
        if (getSharedPreferences("user", 0).getBoolean(Preferences.KEY_MODEM_ECO_DEVICE, false)) {
            return;
        }
        this.saveSettingsTextButton.setAlpha(1.0f);
        this.saveSettingsTextButton.setClickable(true);
    }

    /* JADX INFO: renamed from: lambda$setupFurnaceTempButtonListeners$81$com-ddinform-advers-activities-settings-SetupBinarActivity, reason: not valid java name */
    /* synthetic */ boolean m505xc3333c5e(View view) {
        onFurnaceTempMinusLongPressStart();
        Control.isSettingsChanged = true;
        if (!getSharedPreferences("user", 0).getBoolean(Preferences.KEY_MODEM_ECO_DEVICE, false)) {
            this.saveSettingsTextButton.setAlpha(1.0f);
            this.saveSettingsTextButton.setClickable(true);
        }
        return true;
    }

    /* JADX INFO: renamed from: lambda$setupFurnaceTempButtonListeners$82$com-ddinform-advers-activities-settings-SetupBinarActivity, reason: not valid java name */
    /* synthetic */ boolean m506xc93707bd(View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 1) {
            if (this.isLongMinusFurnaceTemp) {
                onFurnaceTempMinusLongPressEnd();
            }
            Control.isSettingsChanged = true;
            if (!getSharedPreferences("user", 0).getBoolean(Preferences.KEY_MODEM_ECO_DEVICE, false)) {
                this.saveSettingsTextButton.setAlpha(1.0f);
                this.saveSettingsTextButton.setClickable(true);
            }
        }
        return false;
    }

    private void onFurnaceTempPlusSingleClick() {
        int currentFurnaceTempSetpointValue = getCurrentFurnaceTempSetpointValue();
        this.currentFurnaceTempSetpointValue = currentFurnaceTempSetpointValue;
        if (currentFurnaceTempSetpointValue < 60) {
            this.currentFurnaceTempSetpointValue = currentFurnaceTempSetpointValue + 1;
            Control.isSettingsChanged = true;
            this.saveSettingsTextButton.setAlpha(1.0f);
            this.saveSettingsTextButton.setClickable(true);
            this.furnaceSetpointText.setText(String.valueOf(this.currentFurnaceTempSetpointValue));
        }
    }

    private void onFurnaceTempPlusLongPressStart() {
        this.currentFurnaceTempSetpointValue = getCurrentFurnaceTempSetpointValue();
        this.isLongPlusFurnaceTemp = true;
        this.handlerFurnaceTemp.postDelayed(this.incrementRunnableFurnaceTemp, 500L);
    }

    private void onFurnaceTempPlusLongPressEnd() {
        this.isLongPlusFurnaceTemp = false;
        this.handlerFurnaceTemp.removeCallbacks(this.incrementRunnableFurnaceTemp);
    }

    private void onFurnaceTempMinusSingleClick() {
        int currentFurnaceTempSetpointValue = getCurrentFurnaceTempSetpointValue();
        this.currentFurnaceTempSetpointValue = currentFurnaceTempSetpointValue;
        if (currentFurnaceTempSetpointValue > 30) {
            this.currentFurnaceTempSetpointValue = currentFurnaceTempSetpointValue - 1;
            Control.isSettingsChanged = true;
            this.saveSettingsTextButton.setAlpha(1.0f);
            this.saveSettingsTextButton.setClickable(true);
            this.furnaceSetpointText.setText(String.valueOf(this.currentFurnaceTempSetpointValue));
        }
    }

    private void onFurnaceTempMinusLongPressStart() {
        this.currentFurnaceTempSetpointValue = getCurrentFurnaceTempSetpointValue();
        this.isLongMinusFurnaceTemp = true;
        this.handlerFurnaceTemp.postDelayed(this.decrementRunnableFurnaceTemp, 500L);
    }

    private void onFurnaceTempMinusLongPressEnd() {
        this.isLongMinusFurnaceTemp = false;
        this.handlerFurnaceTemp.removeCallbacks(this.decrementRunnableFurnaceTemp);
    }

    private int getCurrentFurnaceTempSetpointValue() {
        try {
            String string = this.furnaceSetpointText.getText().toString();
            if (string.isEmpty()) {
                return 40;
            }
            return Integer.parseInt(string);
        } catch (NumberFormatException unused) {
            return 40;
        }
    }

    public int getHoursFromPicker(int i) {
        int value = this.pickerWorkTimeHours.getValue();
        if (value == 1) {
            return 0;
        }
        if (value == 2) {
            return 60;
        }
        if (value == 3) {
            return 120;
        }
        if (value == 4) {
            return BarcodeUtils.ROTATION_180;
        }
        if (value != 5) {
            return i;
        }
        return 240;
    }

    public int getMinutesFromPicker(int i) {
        switch (this.pickerWorkTimeMinutes.getValue()) {
            case 1:
                return 0;
            case 2:
                return 5;
            case 3:
                return 10;
            case 4:
                return 15;
            case 5:
                return 20;
            case 6:
                return 25;
            case 7:
                return 30;
            case 8:
                return 35;
            case 9:
                return 40;
            case 10:
                return 45;
            case 11:
                return 50;
            case 12:
                return 55;
            default:
                return i;
        }
    }

    private void disableWorkTimeMinutesPickerScrolling(boolean z) {
        this.pickerWorkTimeMinutes.setEnabled(!z);
        if (z) {
            this.pickerWorkTimeMinutes.setOnTouchListener(new View.OnTouchListener() { // from class: com.ddinform.advers.activities.settings.SetupBinarActivity$$ExternalSyntheticLambda83
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    return SetupBinarActivity.lambda$disableWorkTimeMinutesPickerScrolling$83(view, motionEvent);
                }
            });
        } else {
            this.pickerWorkTimeMinutes.setOnTouchListener(null);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        if (getSharedPreferences("user", 0).getBoolean(Preferences.KEY_MODEM_ECO_DEVICE, false)) {
            return;
        }
        this.handlerPreheaterTemp.removeCallbacks(this.incrementRunnablePreheaterTemp);
        this.handlerPreheaterTemp.removeCallbacks(this.decrementRunnablePreheaterTemp);
        this.handlerWarmupTemp.removeCallbacks(this.incrementRunnableWarmupTemp);
        this.handlerWarmupTemp.removeCallbacks(this.decrementRunnableWarmupTemp);
        this.handlerFurnaceTemp.removeCallbacks(this.incrementRunnableFurnaceTemp);
        this.handlerFurnaceTemp.removeCallbacks(this.decrementRunnableFurnaceTemp);
    }
}

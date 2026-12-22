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
import android.text.Editable;
import android.text.TextWatcher;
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
import android.widget.Switch;
import android.widget.TextView;
import android.widget.TimePicker;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.budiyev.android.codescanner.BarcodeUtils;
import com.ddinform.advers.Control;
import com.ddinform.advers.MainActivity;
import com.ddinform.advers.R;
import com.ddinform.advers.activities.installation.model.CarBrand;
import com.ddinform.advers.activities.installation.model.CarModel;
import com.ddinform.advers.activities.installation.model.HeaterInfo;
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
import java.util.List;
import java.util.Objects;
import java.util.Timer;
import java.util.TimerTask;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class SetupAirActivity extends AppCompatActivity {
    public static final int RESULT_VIEW_TIMERS = 101;
    private static final String TAG = "SetupAirActivity";
    public static boolean isAction;
    ImageButton annotationAirCirculationWait;
    ImageButton annotationWorkMode;
    private Button boatNumberDecrementButton;
    private Button boatNumberIncrementButton;
    BroadcastReceiver br;
    CarBrandsBottomSheet carBrandsBottomSheet;
    CarModelsBottomSheet carModelsBottomSheet;
    EditTextWithPrefix editInstallationBoatNumber;
    EditTextWithPrefix editInstallationSpaceNumber;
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
    LinearLayout installationCardLayout;
    InstallationTypeBottomSheet installationTypeBottomSheet;
    boolean isInfiniteScreenPressed;
    LinearLayout linearBoatNumber;
    LinearLayout linearCarBrand;
    LinearLayout linearCarModel;
    LinearLayout linearDragonflyModemVersion;
    LinearLayout linearDragonflyModemVersionHeading;
    LinearLayout linearDragonflySerialNumber;
    LinearLayout linearHeaterProfileLayout;
    LinearLayout linearHeaterSettingsLayout;
    LinearLayout linearLayoutSetupWorkByDragonflySelected;
    LinearLayout linearLayoutSetupWorkByHeater;
    LinearLayout linearLayoutSetupWorkByOutside;
    LinearLayout linearLayoutSetupWorkByPanel;
    LinearLayout linearPanelVersion;
    LinearLayout linearPanelVersionHeading;
    LinearLayout linearSpaceNumber;
    NumberPicker pickerWorkTimeHours;
    NumberPicker pickerWorkTimeMinutes;
    ProgressBar preloaderBar;
    TextView productText;
    TextView productTypeText;
    RadioButton radioButtonSetupVentilationOnStandby;
    RadioButton radioButtonSetupWorkByDragonflySelectedSensor;
    RadioButton radioButtonSetupWorkByHeater;
    RadioButton radioButtonSetupWorkByOutside;
    RadioButton radioButtonSetupWorkByPanel;
    RadioButton radioButtonSetupWorkByPower;
    RelativeLayout relativeWorkTimeLayout;
    TextView resetSettingsTextButton;
    TextView saveProfileTextButton;
    TextView saveSettingsTextButton;
    TextView selectedProfileText;
    TextView selectedSettingsText;
    TextView serialNumberHeaterText;
    private Button spaceNumberDecrementButton;
    private Button spaceNumberIncrementButton;
    Switch switch_setupVentilationOnStandby;
    Switch switch_setupWorkByHeater;
    Switch switch_setupWorkByOutside;
    Switch switch_setupWorkByPanel;
    Switch switch_setupWorkByPower;
    int typeDevice;
    String versionHeater;
    TextView versionHeaterText;
    TextView versionModemText;
    String versionPanel;
    TextView versionPanelText;
    private final String[] WORK_TIME_HOUR_VALUES = {"0", "1", "2", "3", "4", "--"};
    private final String[] WORK_TIME_MINUTES_VALUES = {"0", "5", "10", "15", "20", "25", "30", "35", "40", "45", "50", "55", "--"};
    String installationTypeValue = "";
    String installationCarBrandValue = "";
    String installationCarModelValue = "";
    String installationHeaterName = "";
    private int currentSpaceValue = 1;
    private int currentBoatValue = 1;
    boolean isFirstResetCarBrand = true;
    boolean isFirstResetCarModel = true;
    boolean isResetCarBrand = false;
    boolean isResetCarModel = false;
    List<CarModel> vehicleCarModels = new ArrayList();
    List<CarBrand> vehicleCarBrands = new ArrayList();
    private final boolean isFirstOpenInstallationTypeSelection = true;
    private boolean isFirstOpenCarBrandSelection = true;
    private final boolean isFirstOpenCarModelSelection = true;
    private final boolean isSelectedInstallationType = false;
    private final Handler handler = new Handler();
    boolean isShowLoading = true;

    static /* synthetic */ boolean lambda$disableWorkTimeMinutesPickerScrolling$64(View view, MotionEvent motionEvent) {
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
        final boolean z = sharedPreferences.getBoolean(Preferences.KEY_MODEM_DRAGONFLY, false);
        boolean z2 = sharedPreferences.getBoolean(Preferences.KEY_MODEM_ECO_DEVICE, false);
        setRequestedOrientation(1);
        if (!z2) {
            setContentView(R.layout.new_activity_setup_air);
            this.preloaderBar = (ProgressBar) findViewById(R.id.progress_bar_heater_profile);
            this.installationCardLayout = (LinearLayout) findViewById(R.id.linear_heater_profile_installation_content);
            this.saveProfileTextButton = (TextView) findViewById(R.id.save_profile_text_button);
            this.linearHeaterSettingsLayout = (LinearLayout) findViewById(R.id.linear_heater_settings_tab);
            this.linearHeaterProfileLayout = (LinearLayout) findViewById(R.id.linear_heater_profile_tab);
            LinearLayout linearLayout = (LinearLayout) findViewById(R.id.linear_dragonfly_serial_number);
            this.linearDragonflySerialNumber = linearLayout;
            if (z) {
                linearLayout.setVisibility(0);
            } else {
                linearLayout.setVisibility(8);
            }
            this.pickerWorkTimeHours = (NumberPicker) findViewById(R.id.work_time_hour_picker);
            this.pickerWorkTimeMinutes = (NumberPicker) findViewById(R.id.work_time_minutes_picker);
            this.pickerWorkTimeHours.setMaxValue(this.WORK_TIME_HOUR_VALUES.length - 1);
            this.pickerWorkTimeHours.setDisplayedValues(this.WORK_TIME_HOUR_VALUES);
            this.pickerWorkTimeMinutes.setMaxValue(this.WORK_TIME_MINUTES_VALUES.length - 1);
            this.pickerWorkTimeMinutes.setDisplayedValues(this.WORK_TIME_MINUTES_VALUES);
            this.relativeWorkTimeLayout = (RelativeLayout) findViewById(R.id.relative_work_time);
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
            this.linearLayoutSetupWorkByHeater = (LinearLayout) findViewById(R.id.linear_setupWorkByHeater);
            this.linearLayoutSetupWorkByPanel = (LinearLayout) findViewById(R.id.linear_setupWorkByPanel);
            this.linearLayoutSetupWorkByOutside = (LinearLayout) findViewById(R.id.linear_setupWorkByOutside);
            this.linearLayoutSetupWorkByDragonflySelected = (LinearLayout) findViewById(R.id.linear_setupWorkByDragonflySelected);
            this.radioButtonSetupWorkByHeater = (RadioButton) findViewById(R.id.radio_button_setupWorkByHeater);
            this.radioButtonSetupWorkByPower = (RadioButton) findViewById(R.id.radio_button_setupWorkByPower);
            this.radioButtonSetupWorkByPanel = (RadioButton) findViewById(R.id.radio_button_setupWorkByPanel);
            this.radioButtonSetupWorkByOutside = (RadioButton) findViewById(R.id.radio_button_setupWorkByOutside);
            this.radioButtonSetupWorkByDragonflySelectedSensor = (RadioButton) findViewById(R.id.radio_button_setupWorkByDragonflySelectedSensor);
            this.radioButtonSetupVentilationOnStandby = (RadioButton) findViewById(R.id.radio_button_setupVentilationOnStandby);
            if (z) {
                this.linearLayoutSetupWorkByHeater.setVisibility(8);
                this.linearLayoutSetupWorkByOutside.setVisibility(8);
                this.linearLayoutSetupWorkByPanel.setVisibility(8);
                this.linearLayoutSetupWorkByDragonflySelected.setVisibility(0);
            } else {
                this.linearLayoutSetupWorkByHeater.setVisibility(0);
                this.linearLayoutSetupWorkByOutside.setVisibility(0);
                if (Control.isPu28Protocol1) {
                    this.linearLayoutSetupWorkByPanel.setVisibility(0);
                } else {
                    this.linearLayoutSetupWorkByPanel.setVisibility(8);
                }
                this.linearLayoutSetupWorkByDragonflySelected.setVisibility(8);
            }
            this.selectedSettingsText = (TextView) findViewById(R.id.tab_settings);
            this.selectedProfileText = (TextView) findViewById(R.id.tab_profile);
            new HelperHttp(this, Intents.INTENT_GET_ANNOTATIONS_SETTINGS, Intents.INTENT_GET_ANNOTATIONS_SETTINGS, Intents.INTENT_GET_ANNOTATIONS_SETTINGS, null).getAnnotationsRequest(URL.ANNOTATIONS);
            this.annotationWorkMode = (ImageButton) findViewById(R.id.annotation_work_mode_air);
            this.annotationAirCirculationWait = (ImageButton) findViewById(R.id.annotation_air_circulation_wait);
            this.annotationWorkMode.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.settings.SetupAirActivity$$ExternalSyntheticLambda36
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f$0.m406x4c536f28(view);
                }
            });
            this.annotationAirCirculationWait.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.settings.SetupAirActivity$$ExternalSyntheticLambda48
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f$0.m407xd9408647(view);
                }
            });
            TextView textView2 = (TextView) findViewById(R.id.reset_settings_text_button);
            this.resetSettingsTextButton = textView2;
            if (z) {
                textView2.setVisibility(0);
                this.resetSettingsTextButton.setClickable(true);
                this.resetSettingsTextButton.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.settings.SetupAirActivity$$ExternalSyntheticLambda52
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        this.f$0.m418x662d9d66(view);
                    }
                });
            } else {
                textView2.setVisibility(8);
                this.resetSettingsTextButton.setClickable(false);
            }
            TextView textView3 = (TextView) findViewById(R.id.save_settings_text_button);
            this.saveSettingsTextButton = textView3;
            textView3.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.settings.SetupAirActivity$$ExternalSyntheticLambda53
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f$0.onClickSave(view);
                }
            });
            this.saveProfileTextButton.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.settings.SetupAirActivity$$ExternalSyntheticLambda54
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f$0.m424xf31ab485(view);
                }
            });
            setSettingsTabState(true);
            this.linearHeaterSettingsLayout.setVisibility(0);
            this.linearHeaterProfileLayout.setVisibility(8);
            this.selectedSettingsText.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.settings.SetupAirActivity$$ExternalSyntheticLambda56
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f$0.m425x8007cba4(z, view);
                }
            });
            this.selectedProfileText.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.settings.SetupAirActivity$$ExternalSyntheticLambda57
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f$0.m426xcf4e2c3(z, view);
                }
            });
            SharedPreferences sharedPreferences2 = getSharedPreferences(getSharedPreferences(Terminal.APP_PREFERENCES, 0).getString(Preferences.KEY_SELECTED_DEVICE, Control.globalSelectedIdDevice), 0);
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
                textView.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.settings.SetupAirActivity$$ExternalSyntheticLambda58
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        this.f$0.m427x99e1f9e2(textView, view);
                    }
                });
            }
            TextView textView4 = (TextView) findViewById(R.id.text_setupInfoHeaterProduct);
            this.productText = textView4;
            textView4.setText(this.heaterInfoProduct);
            TextView textView5 = (TextView) findViewById(R.id.text_setupInfoHeaterProductType);
            this.productTypeText = textView5;
            textView5.setText(this.heaterInfoProductType);
            final TextView textView6 = (TextView) findViewById(R.id.text_setupInfoHeaterProductType);
            if (textView6 != null) {
                textView6.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.settings.SetupAirActivity$$ExternalSyntheticLambda59
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        this.f$0.m428x26cf1101(textView6, view);
                    }
                });
            }
            final TextView textView7 = (TextView) findViewById(R.id.text_setupInfoHeaterProduct);
            if (textView7 != null) {
                textView7.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.settings.SetupAirActivity$$ExternalSyntheticLambda60
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        this.f$0.m429xb3bc2820(textView7, view);
                    }
                });
            }
            TextView textView8 = (TextView) findViewById(R.id.text_setupInfoHeaterId);
            this.serialNumberHeaterText = textView8;
            textView8.setText("-----");
            this.versionHeaterText = (TextView) findViewById(R.id.text_setupInfoHeaterSv);
            this.versionPanelText = (TextView) findViewById(R.id.text_setupInfoPanelSv);
            this.versionModemText = (TextView) findViewById(R.id.text_setupInfoModemSv);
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
            executeWhenGetInfo(new Runnable() { // from class: com.ddinform.advers.activities.settings.SetupAirActivity$$ExternalSyntheticLambda37
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m430x40a93f3f();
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
            } catch (NumberFormatException unused) {
                this.currentSpaceValue = 1;
            }
            try {
                this.currentBoatValue = Integer.parseInt(((Editable) Objects.requireNonNull(this.editInstallationBoatNumber.getText())).toString());
            } catch (NumberFormatException unused2) {
                this.currentBoatValue = 1;
            }
            this.editInstallationSpaceNumber.addTextChangedListener(new TextWatcher() { // from class: com.ddinform.advers.activities.settings.SetupAirActivity.1
                @Override // android.text.TextWatcher
                public void afterTextChanged(Editable editable) {
                }

                @Override // android.text.TextWatcher
                public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                    try {
                        SetupAirActivity setupAirActivity = SetupAirActivity.this;
                        setupAirActivity.currentSpaceValue = Integer.parseInt(((Editable) Objects.requireNonNull(setupAirActivity.editInstallationSpaceNumber.getText())).toString());
                    } catch (NumberFormatException unused3) {
                        SetupAirActivity.this.currentSpaceValue = 1;
                    }
                    if (((Editable) Objects.requireNonNull(SetupAirActivity.this.editInstallationSpaceNumber.getText())).toString().equals("1")) {
                        SetupAirActivity.this.spaceNumberDecrementButton.setAlpha(0.4f);
                        SetupAirActivity.this.spaceNumberDecrementButton.setClickable(false);
                    } else {
                        SetupAirActivity.this.spaceNumberDecrementButton.setAlpha(1.0f);
                        SetupAirActivity.this.spaceNumberDecrementButton.setClickable(true);
                    }
                }

                @Override // android.text.TextWatcher
                public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                    String string5 = charSequence.toString();
                    boolean z3 = Math.abs(i3 - i2) == 1;
                    try {
                        SetupAirActivity.this.currentSpaceValue = Integer.parseInt(string5);
                    } catch (NumberFormatException unused3) {
                    }
                    if (z3) {
                        if (((Editable) Objects.requireNonNull(SetupAirActivity.this.editInstallationSpaceNumber.getText())).toString().isEmpty()) {
                            SetupAirActivity.this.saveProfileTextButton.setAlpha(0.3f);
                            SetupAirActivity.this.saveProfileTextButton.setClickable(false);
                        } else {
                            SetupAirActivity.this.saveProfileTextButton.setAlpha(1.0f);
                            SetupAirActivity.this.saveProfileTextButton.setClickable(true);
                        }
                    }
                    if (((Editable) Objects.requireNonNull(SetupAirActivity.this.editInstallationSpaceNumber.getText())).toString().equals("1")) {
                        SetupAirActivity.this.spaceNumberDecrementButton.setAlpha(0.4f);
                        SetupAirActivity.this.spaceNumberDecrementButton.setClickable(false);
                    } else {
                        SetupAirActivity.this.spaceNumberDecrementButton.setAlpha(1.0f);
                        SetupAirActivity.this.spaceNumberDecrementButton.setClickable(true);
                    }
                }
            });
            this.editInstallationBoatNumber.addTextChangedListener(new TextWatcher() { // from class: com.ddinform.advers.activities.settings.SetupAirActivity.2
                @Override // android.text.TextWatcher
                public void afterTextChanged(Editable editable) {
                }

                @Override // android.text.TextWatcher
                public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                    try {
                        SetupAirActivity setupAirActivity = SetupAirActivity.this;
                        setupAirActivity.currentBoatValue = Integer.parseInt(((Editable) Objects.requireNonNull(setupAirActivity.editInstallationBoatNumber.getText())).toString());
                    } catch (NumberFormatException unused3) {
                        SetupAirActivity.this.currentBoatValue = 1;
                    }
                    if (((Editable) Objects.requireNonNull(SetupAirActivity.this.editInstallationBoatNumber.getText())).toString().equals("1")) {
                        SetupAirActivity.this.boatNumberDecrementButton.setAlpha(0.4f);
                        SetupAirActivity.this.boatNumberDecrementButton.setClickable(false);
                    } else {
                        SetupAirActivity.this.boatNumberDecrementButton.setAlpha(1.0f);
                        SetupAirActivity.this.boatNumberDecrementButton.setClickable(true);
                    }
                }

                @Override // android.text.TextWatcher
                public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                    String string5 = charSequence.toString();
                    boolean z3 = Math.abs(i3 - i2) == 1;
                    try {
                        SetupAirActivity.this.currentBoatValue = Integer.parseInt(string5);
                    } catch (NumberFormatException unused3) {
                    }
                    if (z3) {
                        if (((Editable) Objects.requireNonNull(SetupAirActivity.this.editInstallationBoatNumber.getText())).toString().isEmpty()) {
                            SetupAirActivity.this.saveProfileTextButton.setAlpha(0.3f);
                            SetupAirActivity.this.saveProfileTextButton.setClickable(false);
                        } else {
                            SetupAirActivity.this.saveProfileTextButton.setAlpha(1.0f);
                            SetupAirActivity.this.saveProfileTextButton.setClickable(true);
                        }
                    }
                    if (((Editable) Objects.requireNonNull(SetupAirActivity.this.editInstallationBoatNumber.getText())).toString().equals("1")) {
                        SetupAirActivity.this.boatNumberDecrementButton.setAlpha(0.4f);
                        SetupAirActivity.this.boatNumberDecrementButton.setClickable(false);
                    } else {
                        SetupAirActivity.this.boatNumberDecrementButton.setAlpha(1.0f);
                        SetupAirActivity.this.boatNumberDecrementButton.setClickable(true);
                    }
                }
            });
            this.spaceNumberIncrementButton.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.settings.SetupAirActivity$$ExternalSyntheticLambda38
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f$0.m408xe30ce541(view);
                }
            });
            this.spaceNumberDecrementButton.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.settings.SetupAirActivity$$ExternalSyntheticLambda39
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f$0.m409x6ff9fc60(view);
                }
            });
            this.boatNumberIncrementButton.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.settings.SetupAirActivity$$ExternalSyntheticLambda40
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f$0.m410xfce7137f(view);
                }
            });
            this.boatNumberDecrementButton.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.settings.SetupAirActivity$$ExternalSyntheticLambda41
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f$0.m411x89d42a9e(view);
                }
            });
            this.installationTypeBottomSheet = new InstallationTypeBottomSheet();
            this.carBrandsBottomSheet = new CarBrandsBottomSheet(this.vehicleCarBrands);
            this.carModelsBottomSheet = new CarModelsBottomSheet(this.vehicleCarModels);
            this.heaterProfileInstallationTypePicker.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.settings.SetupAirActivity$$ExternalSyntheticLambda42
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f$0.m413xa3ae58dc(view);
                }
            });
            this.heaterProfileCarBrandPicker.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.settings.SetupAirActivity$$ExternalSyntheticLambda43
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f$0.m415xbd88871a(view);
                }
            });
            this.heaterProfileCarModelPicker.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.settings.SetupAirActivity$$ExternalSyntheticLambda45
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f$0.m417xd762b558(view);
                }
            });
            setBroadcast();
        } else {
            setContentView(R.layout.activity_setup_air);
        }
        final TextView textView9 = (TextView) findViewById(R.id.text_setupInfoHeaterId);
        if (textView9 != null) {
            textView9.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.settings.SetupAirActivity$$ExternalSyntheticLambda46
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f$0.m419xf3c2b202(textView9, view);
                }
            });
        }
        final TextView textView10 = (TextView) findViewById(R.id.text_setupInfoHeaterSv);
        if (textView10 != null) {
            textView10.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.settings.SetupAirActivity$$ExternalSyntheticLambda47
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f$0.m420x80afc921(textView10, view);
                }
            });
        }
        final TextView textView11 = (TextView) findViewById(R.id.text_setupInfoPanelSv);
        if (textView11 != null) {
            textView11.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.settings.SetupAirActivity$$ExternalSyntheticLambda49
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f$0.m421xd9ce040(textView11, view);
                }
            });
        }
        final TextView textView12 = (TextView) findViewById(R.id.text_setupInfoModemSv);
        if (textView12 != null) {
            textView12.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.settings.SetupAirActivity$$ExternalSyntheticLambda50
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f$0.m422x9a89f75f(textView12, view);
                }
            });
        }
        boolean z3 = sharedPreferences.getBoolean("STATE_INFINITE_SCREEN_PRESSED", false);
        this.isInfiniteScreenPressed = z3;
        setInfiniteScreenMode(z3);
        if (z2) {
            this.switch_setupWorkByHeater = (Switch) findViewById(R.id.switch_setupWorkByHeater);
            this.switch_setupWorkByPanel = (Switch) findViewById(R.id.switch_setupWorkByPanel);
            this.switch_setupWorkByOutside = (Switch) findViewById(R.id.switch_setupWorkByOutside);
            this.switch_setupWorkByPower = (Switch) findViewById(R.id.switch_setupWorkByPower);
            this.switch_setupVentilationOnStandby = (Switch) findViewById(R.id.switch_setupVentilationOnStandby);
        }
        intentToSetup(getIntent());
        EditText editText = (EditText) findViewById(R.id.edit_setupDeviceName);
        if (editText != null) {
            editText.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.ddinform.advers.activities.settings.SetupAirActivity$$ExternalSyntheticLambda51
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view, boolean z4) {
                    this.f$0.m423x27770e7e(view, z4);
                }
            });
        }
    }

    /* JADX INFO: renamed from: lambda$onCreate$0$com-ddinform-advers-activities-settings-SetupAirActivity, reason: not valid java name */
    /* synthetic */ void m406x4c536f28(View view) {
        sendBroadcastToAnnotationDialog(view);
        viewSettingsAnnotationDialog();
    }

    /* JADX INFO: renamed from: lambda$onCreate$1$com-ddinform-advers-activities-settings-SetupAirActivity, reason: not valid java name */
    /* synthetic */ void m407xd9408647(View view) {
        sendBroadcastToAnnotationDialog(view);
        viewSettingsAnnotationDialog();
    }

    /* JADX INFO: renamed from: lambda$onCreate$2$com-ddinform-advers-activities-settings-SetupAirActivity, reason: not valid java name */
    /* synthetic */ void m418x662d9d66(View view) {
        viewResetSettingsDialog();
    }

    /* JADX INFO: renamed from: lambda$onCreate$3$com-ddinform-advers-activities-settings-SetupAirActivity, reason: not valid java name */
    /* synthetic */ void m424xf31ab485(View view) {
        sendInstallationData();
        Toast.makeText(getApplicationContext(), R.string.toast_heater_profile_updated, 0).show();
        Control.isChangedProfileDevice = true;
    }

    /* JADX INFO: renamed from: lambda$onCreate$4$com-ddinform-advers-activities-settings-SetupAirActivity, reason: not valid java name */
    /* synthetic */ void m425x8007cba4(boolean z, View view) {
        this.linearHeaterSettingsLayout.setVisibility(0);
        this.linearHeaterProfileLayout.setVisibility(8);
        setSettingsTabState(true);
        if (z) {
            this.resetSettingsTextButton.setVisibility(0);
        }
        this.saveSettingsTextButton.setVisibility(0);
    }

    /* JADX INFO: renamed from: lambda$onCreate$5$com-ddinform-advers-activities-settings-SetupAirActivity, reason: not valid java name */
    /* synthetic */ void m426xcf4e2c3(boolean z, View view) {
        this.linearHeaterSettingsLayout.setVisibility(8);
        this.linearHeaterProfileLayout.setVisibility(0);
        setSettingsTabState(false);
        if (z) {
            this.resetSettingsTextButton.setVisibility(8);
        }
        this.saveSettingsTextButton.setVisibility(8);
    }

    /* JADX INFO: renamed from: lambda$onCreate$6$com-ddinform-advers-activities-settings-SetupAirActivity, reason: not valid java name */
    /* synthetic */ void m427x99e1f9e2(TextView textView, View view) {
        ((ClipboardManager) getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("text", textView.getText().toString()));
    }

    /* JADX INFO: renamed from: lambda$onCreate$7$com-ddinform-advers-activities-settings-SetupAirActivity, reason: not valid java name */
    /* synthetic */ void m428x26cf1101(TextView textView, View view) {
        ((ClipboardManager) getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("text", textView.getText().toString()));
    }

    /* JADX INFO: renamed from: lambda$onCreate$8$com-ddinform-advers-activities-settings-SetupAirActivity, reason: not valid java name */
    /* synthetic */ void m429xb3bc2820(TextView textView, View view) {
        ((ClipboardManager) getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("text", textView.getText().toString()));
    }

    /* JADX INFO: renamed from: lambda$onCreate$9$com-ddinform-advers-activities-settings-SetupAirActivity, reason: not valid java name */
    /* synthetic */ void m430x40a93f3f() {
        new HelperHttp(this, Intents.INTENT_INSTALLATION_LOCATION, Intents.INTENT_VEHICLE_INSTALLATION_FORM, Intents.INTENT_VEHICLE_INSTALLATION_FORM, null).getHeaterForm(URL.HEATER_FORM);
        hidePreloader();
    }

    /* JADX INFO: renamed from: lambda$onCreate$10$com-ddinform-advers-activities-settings-SetupAirActivity, reason: not valid java name */
    /* synthetic */ void m408xe30ce541(View view) {
        Control.isProfileChanged = true;
        int i = this.currentSpaceValue + 1;
        this.currentSpaceValue = i;
        this.editInstallationSpaceNumber.setText(String.valueOf(i));
    }

    /* JADX INFO: renamed from: lambda$onCreate$11$com-ddinform-advers-activities-settings-SetupAirActivity, reason: not valid java name */
    /* synthetic */ void m409x6ff9fc60(View view) {
        if (this.currentSpaceValue > 1) {
            Control.isProfileChanged = true;
            int i = this.currentSpaceValue - 1;
            this.currentSpaceValue = i;
            this.editInstallationSpaceNumber.setText(String.valueOf(i));
        }
    }

    /* JADX INFO: renamed from: lambda$onCreate$12$com-ddinform-advers-activities-settings-SetupAirActivity, reason: not valid java name */
    /* synthetic */ void m410xfce7137f(View view) {
        Control.isProfileChanged = true;
        int i = this.currentBoatValue + 1;
        this.currentBoatValue = i;
        this.editInstallationBoatNumber.setText(String.valueOf(i));
    }

    /* JADX INFO: renamed from: lambda$onCreate$13$com-ddinform-advers-activities-settings-SetupAirActivity, reason: not valid java name */
    /* synthetic */ void m411x89d42a9e(View view) {
        if (this.currentBoatValue > 1) {
            Control.isProfileChanged = true;
            int i = this.currentBoatValue - 1;
            this.currentBoatValue = i;
            this.editInstallationBoatNumber.setText(String.valueOf(i));
        }
    }

    /* JADX INFO: renamed from: lambda$onCreate$15$com-ddinform-advers-activities-settings-SetupAirActivity, reason: not valid java name */
    /* synthetic */ void m413xa3ae58dc(View view) {
        InstallationTypeBottomSheet installationTypeBottomSheet = new InstallationTypeBottomSheet();
        installationTypeBottomSheet.setOnItemSelectedListener(new InstallationTypeBottomSheet.OnItemSelectedListener() { // from class: com.ddinform.advers.activities.settings.SetupAirActivity$$ExternalSyntheticLambda22
            @Override // com.ddinform.advers.sheets.InstallationTypeBottomSheet.OnItemSelectedListener
            public final void onItemSelected(String str) {
                this.f$0.m412x16c141bd(str);
            }
        });
        installationTypeBottomSheet.show(getSupportFragmentManager(), "InstallationTypeBottomSheet");
    }

    /* JADX INFO: renamed from: lambda$onCreate$14$com-ddinform-advers-activities-settings-SetupAirActivity, reason: not valid java name */
    /* synthetic */ void m412x16c141bd(String str) {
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

    /* JADX INFO: renamed from: lambda$onCreate$17$com-ddinform-advers-activities-settings-SetupAirActivity, reason: not valid java name */
    /* synthetic */ void m415xbd88871a(View view) {
        CarBrandsBottomSheet carBrandsBottomSheet = new CarBrandsBottomSheet(this.vehicleCarBrands);
        carBrandsBottomSheet.setOnItemSelectedListener(new CarBrandsBottomSheet.OnItemSelectedListener() { // from class: com.ddinform.advers.activities.settings.SetupAirActivity$$ExternalSyntheticLambda63
            @Override // com.ddinform.advers.sheets.CarBrandsBottomSheet.OnItemSelectedListener
            public final void onItemSelected(String str, int i) {
                this.f$0.m414x309b6ffb(str, i);
            }
        });
        carBrandsBottomSheet.show(getSupportFragmentManager(), "CarBrandsBottomSheet");
    }

    /* JADX INFO: renamed from: lambda$onCreate$16$com-ddinform-advers-activities-settings-SetupAirActivity, reason: not valid java name */
    /* synthetic */ void m414x309b6ffb(String str, int i) {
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

    /* JADX INFO: renamed from: lambda$onCreate$19$com-ddinform-advers-activities-settings-SetupAirActivity, reason: not valid java name */
    /* synthetic */ void m417xd762b558(View view) {
        CarModelsBottomSheet carModelsBottomSheet = new CarModelsBottomSheet(this.vehicleCarModels);
        carModelsBottomSheet.setOnItemSelectedListener(new CarModelsBottomSheet.OnItemSelectedListener() { // from class: com.ddinform.advers.activities.settings.SetupAirActivity$$ExternalSyntheticLambda62
            @Override // com.ddinform.advers.sheets.CarModelsBottomSheet.OnItemSelectedListener
            public final void onItemSelected(String str, int i) {
                this.f$0.m416x4a759e39(str, i);
            }
        });
        carModelsBottomSheet.show(getSupportFragmentManager(), "CarModelsBottomSheet");
    }

    /* JADX INFO: renamed from: lambda$onCreate$18$com-ddinform-advers-activities-settings-SetupAirActivity, reason: not valid java name */
    /* synthetic */ void m416x4a759e39(String str, int i) {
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

    /* JADX INFO: renamed from: lambda$onCreate$20$com-ddinform-advers-activities-settings-SetupAirActivity, reason: not valid java name */
    /* synthetic */ void m419xf3c2b202(TextView textView, View view) {
        ((ClipboardManager) getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("text", textView.getText().toString()));
    }

    /* JADX INFO: renamed from: lambda$onCreate$21$com-ddinform-advers-activities-settings-SetupAirActivity, reason: not valid java name */
    /* synthetic */ void m420x80afc921(TextView textView, View view) {
        ((ClipboardManager) getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("text", textView.getText().toString()));
    }

    /* JADX INFO: renamed from: lambda$onCreate$22$com-ddinform-advers-activities-settings-SetupAirActivity, reason: not valid java name */
    /* synthetic */ void m421xd9ce040(TextView textView, View view) {
        ((ClipboardManager) getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("text", textView.getText().toString()));
    }

    /* JADX INFO: renamed from: lambda$onCreate$23$com-ddinform-advers-activities-settings-SetupAirActivity, reason: not valid java name */
    /* synthetic */ void m422x9a89f75f(TextView textView, View view) {
        ((ClipboardManager) getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("text", textView.getText().toString()));
    }

    /* JADX INFO: renamed from: lambda$onCreate$24$com-ddinform-advers-activities-settings-SetupAirActivity, reason: not valid java name */
    /* synthetic */ void m423x27770e7e(View view, boolean z) {
        if (z) {
            final ScrollView scrollView = (ScrollView) findViewById(R.id.setup_scrollView);
            final int[] iArr = {10};
            final Timer timer = new Timer();
            timer.schedule(new TimerTask() { // from class: com.ddinform.advers.activities.settings.SetupAirActivity.3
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
        this.br = new BroadcastReceiver() { // from class: com.ddinform.advers.activities.settings.SetupAirActivity.4
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                Bundle extras = intent.getExtras();
                if (extras != null) {
                    String string = extras.getString(Intents.INTENT_VEHICLE_INSTALLATION_FORM);
                    if (string != null) {
                        SetupAirActivity.this.parsingGetHeaterInstallationForm(string);
                    }
                    String string2 = extras.getString(Intents.INTENT_VEHICLE_BRANDS);
                    if (string2 != null) {
                        SetupAirActivity.this.parsingGetVehicleBrands(string2);
                    }
                    String string3 = extras.getString(Intents.INTENT_VEHICLE_MODELS);
                    if (string3 != null) {
                        SetupAirActivity.this.parsingGetVehicleModels(string3);
                    }
                    String string4 = extras.getString(Intents.INTENT_GET_ANNOTATIONS_SETTINGS, null);
                    if (string4 != null) {
                        SetupAirActivity.this.parsingGetBleAnnotations(string4);
                    }
                    boolean z = extras.getBoolean(Intents.INTENT_ACCEPT_EXIT_FROM_SETTINGS_MAIN, false);
                    boolean z2 = extras.getBoolean(Intents.INTENT_ACCEPT_EXIT_FROM_SETTINGS_DEVICES, false);
                    boolean z3 = extras.getBoolean(Intents.INTENT_ACCEPT_EXIT_FROM_SETTINGS_TIMERS, false);
                    if (z) {
                        Intent intent2 = new Intent(Intents.MAIN_BROADCAST_ACTION);
                        intent2.putExtra(Intents.INTENT_BOTTOM_NAV_MAIN, true);
                        SetupAirActivity.this.sendBroadcast(intent2);
                        Intent intent3 = new Intent(SetupAirActivity.this, (Class<?>) MainActivity.class);
                        intent3.setFlags(603979776);
                        SetupAirActivity.this.overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                        SetupAirActivity.this.startActivity(intent3);
                    }
                    if (z3) {
                        Intent intent4 = SetupAirActivity.this.setupToIntent();
                        if (intent4 != null) {
                            if (SetupAirActivity.this.getSharedPreferences("user", 0).getBoolean(Preferences.KEY_MODEM_ECO_DEVICE, false)) {
                                intent4.putExtra(Intents.INTENT_VIEW_TIMERS, true);
                                SetupAirActivity.this.setResult(101, intent4);
                            } else {
                                Intent intent5 = new Intent(Intents.MAIN_BROADCAST_ACTION);
                                intent5.putExtra(Intents.INTENT_TIMERS_FROM_SETUP, true);
                                SetupAirActivity.this.sendBroadcast(intent5);
                            }
                        }
                        SetupAirActivity.this.finish();
                    }
                    if (z2) {
                        Intent intent6 = new Intent(Intents.MAIN_BROADCAST_ACTION);
                        intent6.putExtra(Intents.INTENT_BOTTOM_NAV_DEVICES, true);
                        SetupAirActivity.this.sendBroadcast(intent6);
                        Intent intent7 = new Intent(SetupAirActivity.this, (Class<?>) MainActivity.class);
                        intent7.setFlags(603979776);
                        SetupAirActivity.this.overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                        SetupAirActivity.this.startActivity(intent7);
                    }
                    if (extras.getBoolean(Intents.INTENT_RESET_SETTINGS_VARIABLES, false)) {
                        SetupAirActivity.this.finish();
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
                if (!jSONObject2.has("vehicle_mark") || jSONObject2.isNull("vehicle_mark")) {
                    Log.i(TAG, "PLACEHOLDER VEHICLE MARK");
                } else {
                    this.heaterInfo.vehicleMark = jSONObject2.getString("vehicle_mark");
                    this.installationCarBrandValue = this.heaterInfo.vehicleMark;
                }
                if (!jSONObject2.has("vehicle_model") || jSONObject2.isNull("vehicle_model")) {
                    Log.i(TAG, "PLACEHOLDER VEHICLE MODEL");
                } else {
                    this.heaterInfo.vehicleModel = jSONObject2.getString("vehicle_model");
                    this.installationCarModelValue = this.heaterInfo.vehicleModel;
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
        String strReplace2 = sharedPreferences.getString(Preferences.KEY_ANNOTATION_EXTERNAL_START, Control.annotationAirCirculationWait).replace("\\n", "\n\n");
        if (view.getId() == R.id.annotation_work_mode_air) {
            Control.annotationText = "Режим работы";
            Control.annotationDescription = strReplace;
        } else if (view.getId() == R.id.annotation_air_circulation_wait) {
            Control.annotationText = "Вентиляция в ждущем";
            Control.annotationDescription = strReplace2;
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
        this.installationTypeBottomSheet.setOnItemSelectedListener(new InstallationTypeBottomSheet.OnItemSelectedListener() { // from class: com.ddinform.advers.activities.settings.SetupAirActivity$$ExternalSyntheticLambda11
            @Override // com.ddinform.advers.sheets.InstallationTypeBottomSheet.OnItemSelectedListener
            public final void onItemSelected(String str2) {
                this.f$0.m431x24ea2b8a(str2);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$setupInstallationTypeSpinner$25$com-ddinform-advers-activities-settings-SetupAirActivity, reason: not valid java name */
    /* synthetic */ void m431x24ea2b8a(String str) {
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
        this.carBrandsBottomSheet.setOnItemSelectedListener(new CarBrandsBottomSheet.OnItemSelectedListener() { // from class: com.ddinform.advers.activities.settings.SetupAirActivity$$ExternalSyntheticLambda61
            @Override // com.ddinform.advers.sheets.CarBrandsBottomSheet.OnItemSelectedListener
            public final void onItemSelected(String str, int i) {
                this.f$0.m433x219c19b5(str, i);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$setupVehicleCarSpinner$26$com-ddinform-advers-activities-settings-SetupAirActivity, reason: not valid java name */
    /* synthetic */ void m433x219c19b5(String str, int i) {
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
        this.carModelsBottomSheet.setOnItemSelectedListener(new CarModelsBottomSheet.OnItemSelectedListener() { // from class: com.ddinform.advers.activities.settings.SetupAirActivity$$ExternalSyntheticLambda44
            @Override // com.ddinform.advers.sheets.CarModelsBottomSheet.OnItemSelectedListener
            public final void onItemSelected(String str, int i) {
                this.f$0.m432xebcd6c0a(str, i);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$setupVehicleCarModelsSpinner$27$com-ddinform-advers-activities-settings-SetupAirActivity, reason: not valid java name */
    /* synthetic */ void m432xebcd6c0a(String str, int i) {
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

    public void onClickMainFromAirSettings(View view) {
        if (Control.isSettingsChanged || Control.isProfileChanged) {
            SharedPreferences.Editor editorEdit = getSharedPreferences("user", 0).edit();
            editorEdit.putBoolean(Preferences.KEY_SETTINGS_TO_MAIN, true);
            editorEdit.putBoolean(Preferences.KEY_SETTINGS_TO_TIMERS, false);
            editorEdit.putBoolean(Preferences.KEY_SETTINGS_TO_DEVICES, false);
            editorEdit.apply();
            viewExitFromSettingsDialog();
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

    public void onClickListFromAirSettings(View view) {
        if (Control.isSettingsChanged || Control.isProfileChanged) {
            SharedPreferences.Editor editorEdit = getSharedPreferences("user", 0).edit();
            editorEdit.putBoolean(Preferences.KEY_SETTINGS_TO_MAIN, false);
            editorEdit.putBoolean(Preferences.KEY_SETTINGS_TO_TIMERS, false);
            editorEdit.putBoolean(Preferences.KEY_SETTINGS_TO_DEVICES, true);
            editorEdit.apply();
            viewExitFromSettingsDialog();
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

    public void onClickTimerAndSaveFromAirSettings(View view) {
        SharedPreferences sharedPreferences = getSharedPreferences("user", 0);
        if (!sharedPreferences.getBoolean(Preferences.KEY_MODEM_ECO_DEVICE, false)) {
            if (Control.isSettingsChanged || Control.isProfileChanged) {
                SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                editorEdit.putBoolean(Preferences.KEY_SETTINGS_TO_MAIN, false);
                editorEdit.putBoolean(Preferences.KEY_SETTINGS_TO_TIMERS, true);
                editorEdit.putBoolean(Preferences.KEY_SETTINGS_TO_DEVICES, false);
                editorEdit.apply();
                viewExitFromSettingsDialog();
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
        if (getSharedPreferences("user", 0).getBoolean(Preferences.KEY_MODEM_DRAGONFLY, false)) {
            Control.isWritingDragonflyAirSettings = true;
        }
        Intent intent = setupToIntent();
        if (Control.isSettingsChanged) {
            if (view != null) {
                ((InputMethodManager) getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
            }
            if (intent != null) {
                setResult(-1, intent);
            }
            finish();
            return;
        }
        finish();
    }

    public static byte[] preferencesToOldProtocolSetup(SharedPreferences sharedPreferences) {
        try {
            byte[] bArr = new byte[20];
            bArr[0] = 1;
            bArr[1] = 0;
            bArr[2] = 0;
            if (sharedPreferences.getInt(Preferences.KEY_WORK_BY_HEATER, 0) == 1) {
                bArr[3] = 0;
            } else if (sharedPreferences.getInt(Preferences.KEY_WORK_BY_PANEL, 0) == 1) {
                bArr[3] = 1;
            } else if (sharedPreferences.getInt(Preferences.KEY_WORK_BY_OUTSIDE, 0) == 1) {
                bArr[3] = 2;
            } else if (sharedPreferences.getInt(Preferences.KEY_WORK_BY_POWER, 0) == 1) {
                bArr[3] = 3;
            } else {
                bArr[3] = 0;
            }
            bArr[4] = (byte) sharedPreferences.getInt(Preferences.KEY_WORK_TIME_DAYS, 0);
            bArr[5] = (byte) sharedPreferences.getInt(Preferences.KEY_WORK_TIME_HOURS, 0);
            bArr[6] = (byte) sharedPreferences.getInt(Preferences.KEY_WORK_TIME_MINUTES, 0);
            if (sharedPreferences.getInt(Preferences.KEY_WORK_TIME_UNLIMITED, 0) == 1) {
                bArr[7] = 1;
            } else {
                bArr[7] = 0;
            }
            bArr[8] = (byte) sharedPreferences.getInt(Preferences.KEY_TEMP_SETPOINT, 22);
            bArr[9] = (byte) sharedPreferences.getInt(Preferences.KEY_POWER_SETPOINT, 7);
            if (sharedPreferences.getInt(Preferences.KEY_VENT_IN_STANDBY, 0) == 1) {
                bArr[10] = 1;
            } else {
                bArr[10] = 0;
            }
            if (sharedPreferences.getInt(Preferences.KEY_CELSIUS, 1) == 1) {
                bArr[11] = 1;
            } else {
                bArr[11] = 0;
            }
            if (sharedPreferences.getInt(Preferences.KEY_12_HOUR_FORMAT, 0) == 1) {
                bArr[12] = 1;
            } else {
                bArr[12] = 0;
            }
            bArr[13] = 0;
            bArr[14] = 0;
            bArr[15] = 0;
            bArr[16] = 0;
            bArr[17] = 0;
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
        editorEdit.putInt(Preferences.KEY_WORK_BY_HEATER, iArr[3] == 0 ? 1 : 0);
        editorEdit.putInt(Preferences.KEY_WORK_BY_PANEL, iArr[3] == 1 ? 1 : 0);
        editorEdit.putInt(Preferences.KEY_WORK_BY_OUTSIDE, iArr[3] == 2 ? 1 : 0);
        editorEdit.putInt(Preferences.KEY_WORK_BY_POWER, iArr[3] == 3 ? 1 : 0);
        editorEdit.putInt(Preferences.KEY_WORK_TIME_DAYS, iArr[4]);
        editorEdit.putInt(Preferences.KEY_WORK_TIME_HOURS, iArr[5]);
        editorEdit.putInt(Preferences.KEY_WORK_TIME_MINUTES, iArr[6]);
        editorEdit.putInt(Preferences.KEY_WORK_TIME_UNLIMITED, iArr[7] & 1);
        editorEdit.putInt(Preferences.KEY_TEMP_SETPOINT, iArr[8]);
        editorEdit.putInt(Preferences.KEY_POWER_SETPOINT, iArr[9]);
        editorEdit.putInt(Preferences.KEY_VENT_IN_STANDBY, iArr[10] & 1);
        editorEdit.putInt(Preferences.KEY_12_HOUR_FORMAT, iArr[12] & 1);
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

    /* JADX WARN: Code duplicated, block: B:119:0x018f  */
    /* JADX WARN: Code duplicated, block: B:132:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:71:0x0118  */
    public Intent setupToIntent() {
        int i;
        int i2;
        int i3;
        try {
            Intent intent = new Intent();
            Switch r4 = (Switch) findViewById(R.id.switch_setupSystemCelsius);
            int i4 = 1;
            boolean zIsChecked = r4 != null ? r4.isChecked() : true;
            SharedPreferences sharedPreferences = getSharedPreferences("user", 0);
            boolean z = sharedPreferences.getBoolean(Preferences.KEY_MODEM_DRAGONFLY, false);
            boolean z2 = sharedPreferences.getBoolean(Preferences.KEY_MODEM_ECO_DEVICE, false);
            int i5 = 10;
            if (z2) {
                Switch r5 = (Switch) findViewById(R.id.switch_setupWorkUnlimited);
                if (r5 != null) {
                    if (r5.isChecked()) {
                        if (z) {
                            Control.isDragonflyUnlimitedWorkTime = true;
                        }
                        if (!z2) {
                            this.relativeWorkTimeLayout.setVisibility(8);
                        }
                        i3 = 65535;
                    } else {
                        TimePicker timePicker = (TimePicker) findViewById(R.id.picker_setupWorkTime);
                        if (timePicker != null) {
                            timePicker.setIs24HourView(true);
                            int hour = (timePicker.getHour() * 60) + timePicker.getMinute();
                            timePicker.setOnTimeChangedListener(new TimePicker.OnTimeChangedListener() { // from class: com.ddinform.advers.activities.settings.SetupAirActivity$$ExternalSyntheticLambda55
                                @Override // android.widget.TimePicker.OnTimeChangedListener
                                public final void onTimeChanged(TimePicker timePicker2, int i6, int i7) {
                                    Control.isSettingsChanged = true;
                                }
                            });
                            i3 = hour;
                        } else {
                            i3 = -1;
                        }
                        if (!z2) {
                            this.relativeWorkTimeLayout.setVisibility(0);
                        }
                        if (z) {
                            Control.isDragonflyUnlimitedWorkTime = false;
                        }
                    }
                    if (i3 >= 10) {
                        i5 = i3;
                    }
                    intent.putExtra(Intents.INTENT_WORK_TIME, i5);
                }
            } else {
                RadioButton radioButton = (RadioButton) findViewById(R.id.switch_setupWorkUnlimited);
                RadioButton radioButton2 = (RadioButton) findViewById(R.id.switch_setupWorkTimeLimit);
                if (r4 != null) {
                    if (radioButton.isChecked()) {
                        if (z) {
                            Control.isDragonflyUnlimitedWorkTime = true;
                        }
                        radioButton2.setChecked(false);
                        if (!z2) {
                            this.relativeWorkTimeLayout.setVisibility(8);
                        }
                        i = 65535;
                    } else {
                        int hoursFromPicker = !z2 ? getHoursFromPicker(this.pickerWorkTimeHours.getValue()) + getMinutesFromPicker(this.pickerWorkTimeMinutes.getValue()) : -1;
                        if (!z2) {
                            this.relativeWorkTimeLayout.setVisibility(0);
                        }
                        if (z) {
                            Control.isDragonflyUnlimitedWorkTime = false;
                        }
                        radioButton2.setChecked(true);
                        i = hoursFromPicker;
                    }
                    if (i >= 10) {
                        i5 = i;
                    }
                    intent.putExtra(Intents.INTENT_WORK_TIME, i5);
                }
            }
            int i6 = 4;
            if (z2) {
                Switch r10 = (Switch) findViewById(R.id.switch_setupWorkByHeater);
                if (r10 == null || !r10.isChecked()) {
                    i2 = 4;
                } else {
                    i2 = 1;
                }
            } else if (z) {
                RadioButton radioButton3 = this.radioButtonSetupWorkByDragonflySelectedSensor;
                if (radioButton3 == null || !radioButton3.isChecked()) {
                    i2 = 4;
                } else {
                    i2 = 1;
                }
            } else {
                RadioButton radioButton4 = this.radioButtonSetupWorkByHeater;
                if (radioButton4 == null || !radioButton4.isChecked()) {
                    i2 = 4;
                } else {
                    i2 = 1;
                }
            }
            int i7 = 2;
            if (z2) {
                Switch r12 = (Switch) findViewById(R.id.switch_setupWorkByPanel);
                if (r12 != null && r12.isChecked()) {
                    i2 = 2;
                }
            } else if (z) {
                RadioButton radioButton5 = this.radioButtonSetupWorkByDragonflySelectedSensor;
                if (radioButton5 != null && radioButton5.isChecked()) {
                    i2 = 2;
                }
            } else {
                RadioButton radioButton6 = this.radioButtonSetupWorkByPanel;
                if (radioButton6 != null && radioButton6.isChecked()) {
                    i2 = 2;
                }
            }
            if (z2) {
                Switch r9 = (Switch) findViewById(R.id.switch_setupWorkByOutside);
                if (r9 != null && r9.isChecked()) {
                    i2 = 3;
                }
            } else if (z) {
                RadioButton radioButton7 = this.radioButtonSetupWorkByDragonflySelectedSensor;
                if (radioButton7 != null && radioButton7.isChecked()) {
                    i2 = 3;
                }
            } else {
                RadioButton radioButton8 = this.radioButtonSetupWorkByOutside;
                if (radioButton8 != null && radioButton8.isChecked()) {
                    i2 = 3;
                }
            }
            if (z2) {
                Switch r11 = (Switch) findViewById(R.id.switch_setupWorkByPower);
                if (r11 == null || !r11.isChecked()) {
                    i6 = i2;
                }
            } else {
                RadioButton radioButton9 = this.radioButtonSetupWorkByPower;
                if (radioButton9 == null || !radioButton9.isChecked()) {
                    i6 = i2;
                }
            }
            intent.putExtra("AIR_MODE", i6);
            if (z2) {
                Switch r6 = (Switch) findViewById(R.id.switch_setupVentilationOnStandby);
                if (r6 == null) {
                    i7 = -1;
                } else if (r6.isChecked()) {
                    i7 = 1;
                }
            } else {
                RadioButton radioButton10 = this.radioButtonSetupVentilationOnStandby;
                if (radioButton10 == null) {
                    i7 = -1;
                } else if (radioButton10.isChecked()) {
                    i7 = 1;
                }
            }
            intent.putExtra(Intents.INTENT_VENT_IN_STANDBY, i7);
            if (zIsChecked) {
                intent.putExtra(Intents.INTENT_CELSIUS, 1);
            } else {
                intent.putExtra(Intents.INTENT_CELSIUS, 0);
            }
            Switch r7 = (Switch) findViewById(R.id.switch_setupSystem12Hour);
            if (r7 == null) {
                i4 = -1;
            } else if (!r7.isChecked()) {
                i4 = 0;
            }
            intent.putExtra(Intents.INTENT_12_HOUR_FORMAT, i4);
            EditText editText = (EditText) findViewById(R.id.edit_setupDeviceName);
            String string = "";
            intent.putExtra("NAME_DEVICE", editText != null ? editText.getText().toString() : "");
            TextView textView = (TextView) findViewById(R.id.text_setupInfoHeaterId);
            if (textView != null) {
                string = textView.getText().toString();
                Log.i(TAG, "intentToPreferences idHeater:" + string);
            }
            intent.putExtra(Intents.INTENT_ID_DEVICE, string);
            return intent;
        } catch (Exception e) {
            e.printStackTrace();
            Log.e(TAG, "setupToIntent, exception: " + e);
            return null;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:112:0x024c  */
    /* JADX WARN: Code duplicated, block: B:113:0x024e  */
    /* JADX WARN: Code duplicated, block: B:126:0x027c  */
    /* JADX WARN: Code duplicated, block: B:128:0x027f  */
    /* JADX WARN: Code duplicated, block: B:129:0x0281  */
    /* JADX WARN: Code duplicated, block: B:131:0x029a  */
    /* JADX WARN: Code duplicated, block: B:133:0x029d  */
    /* JADX WARN: Code duplicated, block: B:134:0x029f  */
    /* JADX WARN: Code duplicated, block: B:147:0x02cd  */
    /* JADX WARN: Code duplicated, block: B:149:0x02d0  */
    /* JADX WARN: Code duplicated, block: B:150:0x02d2  */
    /* JADX WARN: Code duplicated, block: B:152:0x02eb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:153:0x02ed  */
    /* JADX WARN: Code duplicated, block: B:154:0x02ef  */
    /* JADX WARN: Code duplicated, block: B:167:0x031d  */
    /* JADX WARN: Code duplicated, block: B:169:0x0320  */
    /* JADX WARN: Code duplicated, block: B:170:0x0322  */
    /* JADX WARN: Code duplicated, block: B:172:0x033b  */
    /* JADX WARN: Code duplicated, block: B:174:0x033e  */
    /* JADX WARN: Code duplicated, block: B:175:0x0340  */
    /* JADX WARN: Code duplicated, block: B:182:0x0361  */
    /* JADX WARN: Code duplicated, block: B:183:0x0363  */
    /* JADX WARN: Code duplicated, block: B:190:0x0384  */
    /* JADX WARN: Code duplicated, block: B:191:0x0386  */
    /* JADX WARN: Code duplicated, block: B:198:0x03a7  */
    /* JADX WARN: Code duplicated, block: B:199:0x03a9  */
    /* JADX WARN: Code duplicated, block: B:205:0x03c9  */
    /* JADX WARN: Code duplicated, block: B:206:0x03cb  */
    /* JADX WARN: Code duplicated, block: B:224:0x0426  */
    /* JADX WARN: Code duplicated, block: B:226:0x0429  */
    /* JADX WARN: Code duplicated, block: B:227:0x042b  */
    /* JADX WARN: Code duplicated, block: B:232:0x043d  */
    /* JADX WARN: Code duplicated, block: B:234:0x0440  */
    /* JADX WARN: Code duplicated, block: B:236:0x0443  */
    /* JADX WARN: Code duplicated, block: B:237:0x0445  */
    /* JADX WARN: Code duplicated, block: B:242:0x0465 A[Catch: Exception -> 0x0570, TryCatch #0 {Exception -> 0x0570, blocks: (B:3:0x000e, B:7:0x001f, B:9:0x003c, B:13:0x004e, B:18:0x005e, B:21:0x0069, B:24:0x0076, B:23:0x0071, B:39:0x00e4, B:41:0x00f9, B:43:0x0103, B:50:0x0115, B:85:0x01dc, B:100:0x0220, B:102:0x0239, B:104:0x023d, B:106:0x0241, B:108:0x0245, B:114:0x024f, B:115:0x0266, B:117:0x026a, B:119:0x026e, B:121:0x0272, B:123:0x0276, B:130:0x0282, B:135:0x02a0, B:136:0x02b7, B:138:0x02bb, B:140:0x02bf, B:142:0x02c3, B:144:0x02c7, B:151:0x02d3, B:155:0x02f0, B:156:0x0307, B:158:0x030b, B:160:0x030f, B:162:0x0313, B:164:0x0317, B:171:0x0323, B:176:0x0341, B:178:0x035a, B:184:0x0364, B:186:0x037d, B:192:0x0387, B:194:0x03a0, B:200:0x03aa, B:202:0x03c3, B:207:0x03cc, B:209:0x03e5, B:211:0x03e9, B:213:0x03ed, B:215:0x03f3, B:217:0x03fb, B:218:0x040c, B:220:0x041f, B:228:0x042c, B:229:0x042f, B:230:0x0439, B:238:0x0446, B:239:0x0449, B:240:0x0453, B:242:0x0465, B:244:0x047a, B:245:0x0491, B:251:0x04a8, B:252:0x04ab, B:254:0x04bd, B:255:0x04c0, B:258:0x04d1, B:259:0x04d7, B:261:0x04db, B:263:0x04e3, B:265:0x04eb, B:267:0x04f3, B:268:0x04f7, B:269:0x04fd, B:270:0x0503, B:272:0x050a, B:274:0x0514, B:275:0x0519, B:278:0x052d, B:279:0x0533, B:280:0x0538, B:282:0x054a, B:283:0x054f, B:285:0x055e, B:286:0x0563, B:88:0x01f9, B:91:0x0203, B:94:0x020d, B:97:0x0217, B:51:0x0121, B:65:0x0165, B:66:0x0167, B:81:0x01c2, B:84:0x01d1, B:68:0x016c, B:69:0x0174, B:70:0x017c, B:71:0x0182, B:72:0x018a, B:73:0x0192, B:74:0x0199, B:75:0x01a0, B:76:0x01a7, B:77:0x01ae, B:78:0x01b4, B:79:0x01ba, B:60:0x0145, B:61:0x014c, B:62:0x0153, B:63:0x0159, B:64:0x015f, B:26:0x008c, B:32:0x00a7, B:35:0x00b2, B:38:0x00c4, B:37:0x00be, B:10:0x003f), top: B:291:0x000e }] */
    /* JADX WARN: Code duplicated, block: B:244:0x047a A[Catch: Exception -> 0x0570, TryCatch #0 {Exception -> 0x0570, blocks: (B:3:0x000e, B:7:0x001f, B:9:0x003c, B:13:0x004e, B:18:0x005e, B:21:0x0069, B:24:0x0076, B:23:0x0071, B:39:0x00e4, B:41:0x00f9, B:43:0x0103, B:50:0x0115, B:85:0x01dc, B:100:0x0220, B:102:0x0239, B:104:0x023d, B:106:0x0241, B:108:0x0245, B:114:0x024f, B:115:0x0266, B:117:0x026a, B:119:0x026e, B:121:0x0272, B:123:0x0276, B:130:0x0282, B:135:0x02a0, B:136:0x02b7, B:138:0x02bb, B:140:0x02bf, B:142:0x02c3, B:144:0x02c7, B:151:0x02d3, B:155:0x02f0, B:156:0x0307, B:158:0x030b, B:160:0x030f, B:162:0x0313, B:164:0x0317, B:171:0x0323, B:176:0x0341, B:178:0x035a, B:184:0x0364, B:186:0x037d, B:192:0x0387, B:194:0x03a0, B:200:0x03aa, B:202:0x03c3, B:207:0x03cc, B:209:0x03e5, B:211:0x03e9, B:213:0x03ed, B:215:0x03f3, B:217:0x03fb, B:218:0x040c, B:220:0x041f, B:228:0x042c, B:229:0x042f, B:230:0x0439, B:238:0x0446, B:239:0x0449, B:240:0x0453, B:242:0x0465, B:244:0x047a, B:245:0x0491, B:251:0x04a8, B:252:0x04ab, B:254:0x04bd, B:255:0x04c0, B:258:0x04d1, B:259:0x04d7, B:261:0x04db, B:263:0x04e3, B:265:0x04eb, B:267:0x04f3, B:268:0x04f7, B:269:0x04fd, B:270:0x0503, B:272:0x050a, B:274:0x0514, B:275:0x0519, B:278:0x052d, B:279:0x0533, B:280:0x0538, B:282:0x054a, B:283:0x054f, B:285:0x055e, B:286:0x0563, B:88:0x01f9, B:91:0x0203, B:94:0x020d, B:97:0x0217, B:51:0x0121, B:65:0x0165, B:66:0x0167, B:81:0x01c2, B:84:0x01d1, B:68:0x016c, B:69:0x0174, B:70:0x017c, B:71:0x0182, B:72:0x018a, B:73:0x0192, B:74:0x0199, B:75:0x01a0, B:76:0x01a7, B:77:0x01ae, B:78:0x01b4, B:79:0x01ba, B:60:0x0145, B:61:0x014c, B:62:0x0153, B:63:0x0159, B:64:0x015f, B:26:0x008c, B:32:0x00a7, B:35:0x00b2, B:38:0x00c4, B:37:0x00be, B:10:0x003f), top: B:291:0x000e }] */
    /* JADX WARN: Code duplicated, block: B:247:0x04a2  */
    /* JADX WARN: Code duplicated, block: B:249:0x04a5  */
    /* JADX WARN: Code duplicated, block: B:250:0x04a7  */
    /* JADX WARN: Code duplicated, block: B:254:0x04bd A[Catch: Exception -> 0x0570, TryCatch #0 {Exception -> 0x0570, blocks: (B:3:0x000e, B:7:0x001f, B:9:0x003c, B:13:0x004e, B:18:0x005e, B:21:0x0069, B:24:0x0076, B:23:0x0071, B:39:0x00e4, B:41:0x00f9, B:43:0x0103, B:50:0x0115, B:85:0x01dc, B:100:0x0220, B:102:0x0239, B:104:0x023d, B:106:0x0241, B:108:0x0245, B:114:0x024f, B:115:0x0266, B:117:0x026a, B:119:0x026e, B:121:0x0272, B:123:0x0276, B:130:0x0282, B:135:0x02a0, B:136:0x02b7, B:138:0x02bb, B:140:0x02bf, B:142:0x02c3, B:144:0x02c7, B:151:0x02d3, B:155:0x02f0, B:156:0x0307, B:158:0x030b, B:160:0x030f, B:162:0x0313, B:164:0x0317, B:171:0x0323, B:176:0x0341, B:178:0x035a, B:184:0x0364, B:186:0x037d, B:192:0x0387, B:194:0x03a0, B:200:0x03aa, B:202:0x03c3, B:207:0x03cc, B:209:0x03e5, B:211:0x03e9, B:213:0x03ed, B:215:0x03f3, B:217:0x03fb, B:218:0x040c, B:220:0x041f, B:228:0x042c, B:229:0x042f, B:230:0x0439, B:238:0x0446, B:239:0x0449, B:240:0x0453, B:242:0x0465, B:244:0x047a, B:245:0x0491, B:251:0x04a8, B:252:0x04ab, B:254:0x04bd, B:255:0x04c0, B:258:0x04d1, B:259:0x04d7, B:261:0x04db, B:263:0x04e3, B:265:0x04eb, B:267:0x04f3, B:268:0x04f7, B:269:0x04fd, B:270:0x0503, B:272:0x050a, B:274:0x0514, B:275:0x0519, B:278:0x052d, B:279:0x0533, B:280:0x0538, B:282:0x054a, B:283:0x054f, B:285:0x055e, B:286:0x0563, B:88:0x01f9, B:91:0x0203, B:94:0x020d, B:97:0x0217, B:51:0x0121, B:65:0x0165, B:66:0x0167, B:81:0x01c2, B:84:0x01d1, B:68:0x016c, B:69:0x0174, B:70:0x017c, B:71:0x0182, B:72:0x018a, B:73:0x0192, B:74:0x0199, B:75:0x01a0, B:76:0x01a7, B:77:0x01ae, B:78:0x01b4, B:79:0x01ba, B:60:0x0145, B:61:0x014c, B:62:0x0153, B:63:0x0159, B:64:0x015f, B:26:0x008c, B:32:0x00a7, B:35:0x00b2, B:38:0x00c4, B:37:0x00be, B:10:0x003f), top: B:291:0x000e }] */
    /* JADX WARN: Code duplicated, block: B:257:0x04cf A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:258:0x04d1 A[Catch: Exception -> 0x0570, TryCatch #0 {Exception -> 0x0570, blocks: (B:3:0x000e, B:7:0x001f, B:9:0x003c, B:13:0x004e, B:18:0x005e, B:21:0x0069, B:24:0x0076, B:23:0x0071, B:39:0x00e4, B:41:0x00f9, B:43:0x0103, B:50:0x0115, B:85:0x01dc, B:100:0x0220, B:102:0x0239, B:104:0x023d, B:106:0x0241, B:108:0x0245, B:114:0x024f, B:115:0x0266, B:117:0x026a, B:119:0x026e, B:121:0x0272, B:123:0x0276, B:130:0x0282, B:135:0x02a0, B:136:0x02b7, B:138:0x02bb, B:140:0x02bf, B:142:0x02c3, B:144:0x02c7, B:151:0x02d3, B:155:0x02f0, B:156:0x0307, B:158:0x030b, B:160:0x030f, B:162:0x0313, B:164:0x0317, B:171:0x0323, B:176:0x0341, B:178:0x035a, B:184:0x0364, B:186:0x037d, B:192:0x0387, B:194:0x03a0, B:200:0x03aa, B:202:0x03c3, B:207:0x03cc, B:209:0x03e5, B:211:0x03e9, B:213:0x03ed, B:215:0x03f3, B:217:0x03fb, B:218:0x040c, B:220:0x041f, B:228:0x042c, B:229:0x042f, B:230:0x0439, B:238:0x0446, B:239:0x0449, B:240:0x0453, B:242:0x0465, B:244:0x047a, B:245:0x0491, B:251:0x04a8, B:252:0x04ab, B:254:0x04bd, B:255:0x04c0, B:258:0x04d1, B:259:0x04d7, B:261:0x04db, B:263:0x04e3, B:265:0x04eb, B:267:0x04f3, B:268:0x04f7, B:269:0x04fd, B:270:0x0503, B:272:0x050a, B:274:0x0514, B:275:0x0519, B:278:0x052d, B:279:0x0533, B:280:0x0538, B:282:0x054a, B:283:0x054f, B:285:0x055e, B:286:0x0563, B:88:0x01f9, B:91:0x0203, B:94:0x020d, B:97:0x0217, B:51:0x0121, B:65:0x0165, B:66:0x0167, B:81:0x01c2, B:84:0x01d1, B:68:0x016c, B:69:0x0174, B:70:0x017c, B:71:0x0182, B:72:0x018a, B:73:0x0192, B:74:0x0199, B:75:0x01a0, B:76:0x01a7, B:77:0x01ae, B:78:0x01b4, B:79:0x01ba, B:60:0x0145, B:61:0x014c, B:62:0x0153, B:63:0x0159, B:64:0x015f, B:26:0x008c, B:32:0x00a7, B:35:0x00b2, B:38:0x00c4, B:37:0x00be, B:10:0x003f), top: B:291:0x000e }] */
    /* JADX WARN: Code duplicated, block: B:259:0x04d7 A[Catch: Exception -> 0x0570, TryCatch #0 {Exception -> 0x0570, blocks: (B:3:0x000e, B:7:0x001f, B:9:0x003c, B:13:0x004e, B:18:0x005e, B:21:0x0069, B:24:0x0076, B:23:0x0071, B:39:0x00e4, B:41:0x00f9, B:43:0x0103, B:50:0x0115, B:85:0x01dc, B:100:0x0220, B:102:0x0239, B:104:0x023d, B:106:0x0241, B:108:0x0245, B:114:0x024f, B:115:0x0266, B:117:0x026a, B:119:0x026e, B:121:0x0272, B:123:0x0276, B:130:0x0282, B:135:0x02a0, B:136:0x02b7, B:138:0x02bb, B:140:0x02bf, B:142:0x02c3, B:144:0x02c7, B:151:0x02d3, B:155:0x02f0, B:156:0x0307, B:158:0x030b, B:160:0x030f, B:162:0x0313, B:164:0x0317, B:171:0x0323, B:176:0x0341, B:178:0x035a, B:184:0x0364, B:186:0x037d, B:192:0x0387, B:194:0x03a0, B:200:0x03aa, B:202:0x03c3, B:207:0x03cc, B:209:0x03e5, B:211:0x03e9, B:213:0x03ed, B:215:0x03f3, B:217:0x03fb, B:218:0x040c, B:220:0x041f, B:228:0x042c, B:229:0x042f, B:230:0x0439, B:238:0x0446, B:239:0x0449, B:240:0x0453, B:242:0x0465, B:244:0x047a, B:245:0x0491, B:251:0x04a8, B:252:0x04ab, B:254:0x04bd, B:255:0x04c0, B:258:0x04d1, B:259:0x04d7, B:261:0x04db, B:263:0x04e3, B:265:0x04eb, B:267:0x04f3, B:268:0x04f7, B:269:0x04fd, B:270:0x0503, B:272:0x050a, B:274:0x0514, B:275:0x0519, B:278:0x052d, B:279:0x0533, B:280:0x0538, B:282:0x054a, B:283:0x054f, B:285:0x055e, B:286:0x0563, B:88:0x01f9, B:91:0x0203, B:94:0x020d, B:97:0x0217, B:51:0x0121, B:65:0x0165, B:66:0x0167, B:81:0x01c2, B:84:0x01d1, B:68:0x016c, B:69:0x0174, B:70:0x017c, B:71:0x0182, B:72:0x018a, B:73:0x0192, B:74:0x0199, B:75:0x01a0, B:76:0x01a7, B:77:0x01ae, B:78:0x01b4, B:79:0x01ba, B:60:0x0145, B:61:0x014c, B:62:0x0153, B:63:0x0159, B:64:0x015f, B:26:0x008c, B:32:0x00a7, B:35:0x00b2, B:38:0x00c4, B:37:0x00be, B:10:0x003f), top: B:291:0x000e }] */
    /* JADX WARN: Code duplicated, block: B:261:0x04db A[Catch: Exception -> 0x0570, TryCatch #0 {Exception -> 0x0570, blocks: (B:3:0x000e, B:7:0x001f, B:9:0x003c, B:13:0x004e, B:18:0x005e, B:21:0x0069, B:24:0x0076, B:23:0x0071, B:39:0x00e4, B:41:0x00f9, B:43:0x0103, B:50:0x0115, B:85:0x01dc, B:100:0x0220, B:102:0x0239, B:104:0x023d, B:106:0x0241, B:108:0x0245, B:114:0x024f, B:115:0x0266, B:117:0x026a, B:119:0x026e, B:121:0x0272, B:123:0x0276, B:130:0x0282, B:135:0x02a0, B:136:0x02b7, B:138:0x02bb, B:140:0x02bf, B:142:0x02c3, B:144:0x02c7, B:151:0x02d3, B:155:0x02f0, B:156:0x0307, B:158:0x030b, B:160:0x030f, B:162:0x0313, B:164:0x0317, B:171:0x0323, B:176:0x0341, B:178:0x035a, B:184:0x0364, B:186:0x037d, B:192:0x0387, B:194:0x03a0, B:200:0x03aa, B:202:0x03c3, B:207:0x03cc, B:209:0x03e5, B:211:0x03e9, B:213:0x03ed, B:215:0x03f3, B:217:0x03fb, B:218:0x040c, B:220:0x041f, B:228:0x042c, B:229:0x042f, B:230:0x0439, B:238:0x0446, B:239:0x0449, B:240:0x0453, B:242:0x0465, B:244:0x047a, B:245:0x0491, B:251:0x04a8, B:252:0x04ab, B:254:0x04bd, B:255:0x04c0, B:258:0x04d1, B:259:0x04d7, B:261:0x04db, B:263:0x04e3, B:265:0x04eb, B:267:0x04f3, B:268:0x04f7, B:269:0x04fd, B:270:0x0503, B:272:0x050a, B:274:0x0514, B:275:0x0519, B:278:0x052d, B:279:0x0533, B:280:0x0538, B:282:0x054a, B:283:0x054f, B:285:0x055e, B:286:0x0563, B:88:0x01f9, B:91:0x0203, B:94:0x020d, B:97:0x0217, B:51:0x0121, B:65:0x0165, B:66:0x0167, B:81:0x01c2, B:84:0x01d1, B:68:0x016c, B:69:0x0174, B:70:0x017c, B:71:0x0182, B:72:0x018a, B:73:0x0192, B:74:0x0199, B:75:0x01a0, B:76:0x01a7, B:77:0x01ae, B:78:0x01b4, B:79:0x01ba, B:60:0x0145, B:61:0x014c, B:62:0x0153, B:63:0x0159, B:64:0x015f, B:26:0x008c, B:32:0x00a7, B:35:0x00b2, B:38:0x00c4, B:37:0x00be, B:10:0x003f), top: B:291:0x000e }] */
    /* JADX WARN: Code duplicated, block: B:262:0x04e1  */
    /* JADX WARN: Code duplicated, block: B:277:0x052b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:278:0x052d A[Catch: Exception -> 0x0570, TryCatch #0 {Exception -> 0x0570, blocks: (B:3:0x000e, B:7:0x001f, B:9:0x003c, B:13:0x004e, B:18:0x005e, B:21:0x0069, B:24:0x0076, B:23:0x0071, B:39:0x00e4, B:41:0x00f9, B:43:0x0103, B:50:0x0115, B:85:0x01dc, B:100:0x0220, B:102:0x0239, B:104:0x023d, B:106:0x0241, B:108:0x0245, B:114:0x024f, B:115:0x0266, B:117:0x026a, B:119:0x026e, B:121:0x0272, B:123:0x0276, B:130:0x0282, B:135:0x02a0, B:136:0x02b7, B:138:0x02bb, B:140:0x02bf, B:142:0x02c3, B:144:0x02c7, B:151:0x02d3, B:155:0x02f0, B:156:0x0307, B:158:0x030b, B:160:0x030f, B:162:0x0313, B:164:0x0317, B:171:0x0323, B:176:0x0341, B:178:0x035a, B:184:0x0364, B:186:0x037d, B:192:0x0387, B:194:0x03a0, B:200:0x03aa, B:202:0x03c3, B:207:0x03cc, B:209:0x03e5, B:211:0x03e9, B:213:0x03ed, B:215:0x03f3, B:217:0x03fb, B:218:0x040c, B:220:0x041f, B:228:0x042c, B:229:0x042f, B:230:0x0439, B:238:0x0446, B:239:0x0449, B:240:0x0453, B:242:0x0465, B:244:0x047a, B:245:0x0491, B:251:0x04a8, B:252:0x04ab, B:254:0x04bd, B:255:0x04c0, B:258:0x04d1, B:259:0x04d7, B:261:0x04db, B:263:0x04e3, B:265:0x04eb, B:267:0x04f3, B:268:0x04f7, B:269:0x04fd, B:270:0x0503, B:272:0x050a, B:274:0x0514, B:275:0x0519, B:278:0x052d, B:279:0x0533, B:280:0x0538, B:282:0x054a, B:283:0x054f, B:285:0x055e, B:286:0x0563, B:88:0x01f9, B:91:0x0203, B:94:0x020d, B:97:0x0217, B:51:0x0121, B:65:0x0165, B:66:0x0167, B:81:0x01c2, B:84:0x01d1, B:68:0x016c, B:69:0x0174, B:70:0x017c, B:71:0x0182, B:72:0x018a, B:73:0x0192, B:74:0x0199, B:75:0x01a0, B:76:0x01a7, B:77:0x01ae, B:78:0x01b4, B:79:0x01ba, B:60:0x0145, B:61:0x014c, B:62:0x0153, B:63:0x0159, B:64:0x015f, B:26:0x008c, B:32:0x00a7, B:35:0x00b2, B:38:0x00c4, B:37:0x00be, B:10:0x003f), top: B:291:0x000e }] */
    /* JADX WARN: Code duplicated, block: B:279:0x0533 A[Catch: Exception -> 0x0570, TryCatch #0 {Exception -> 0x0570, blocks: (B:3:0x000e, B:7:0x001f, B:9:0x003c, B:13:0x004e, B:18:0x005e, B:21:0x0069, B:24:0x0076, B:23:0x0071, B:39:0x00e4, B:41:0x00f9, B:43:0x0103, B:50:0x0115, B:85:0x01dc, B:100:0x0220, B:102:0x0239, B:104:0x023d, B:106:0x0241, B:108:0x0245, B:114:0x024f, B:115:0x0266, B:117:0x026a, B:119:0x026e, B:121:0x0272, B:123:0x0276, B:130:0x0282, B:135:0x02a0, B:136:0x02b7, B:138:0x02bb, B:140:0x02bf, B:142:0x02c3, B:144:0x02c7, B:151:0x02d3, B:155:0x02f0, B:156:0x0307, B:158:0x030b, B:160:0x030f, B:162:0x0313, B:164:0x0317, B:171:0x0323, B:176:0x0341, B:178:0x035a, B:184:0x0364, B:186:0x037d, B:192:0x0387, B:194:0x03a0, B:200:0x03aa, B:202:0x03c3, B:207:0x03cc, B:209:0x03e5, B:211:0x03e9, B:213:0x03ed, B:215:0x03f3, B:217:0x03fb, B:218:0x040c, B:220:0x041f, B:228:0x042c, B:229:0x042f, B:230:0x0439, B:238:0x0446, B:239:0x0449, B:240:0x0453, B:242:0x0465, B:244:0x047a, B:245:0x0491, B:251:0x04a8, B:252:0x04ab, B:254:0x04bd, B:255:0x04c0, B:258:0x04d1, B:259:0x04d7, B:261:0x04db, B:263:0x04e3, B:265:0x04eb, B:267:0x04f3, B:268:0x04f7, B:269:0x04fd, B:270:0x0503, B:272:0x050a, B:274:0x0514, B:275:0x0519, B:278:0x052d, B:279:0x0533, B:280:0x0538, B:282:0x054a, B:283:0x054f, B:285:0x055e, B:286:0x0563, B:88:0x01f9, B:91:0x0203, B:94:0x020d, B:97:0x0217, B:51:0x0121, B:65:0x0165, B:66:0x0167, B:81:0x01c2, B:84:0x01d1, B:68:0x016c, B:69:0x0174, B:70:0x017c, B:71:0x0182, B:72:0x018a, B:73:0x0192, B:74:0x0199, B:75:0x01a0, B:76:0x01a7, B:77:0x01ae, B:78:0x01b4, B:79:0x01ba, B:60:0x0145, B:61:0x014c, B:62:0x0153, B:63:0x0159, B:64:0x015f, B:26:0x008c, B:32:0x00a7, B:35:0x00b2, B:38:0x00c4, B:37:0x00be, B:10:0x003f), top: B:291:0x000e }] */
    /* JADX WARN: Code duplicated, block: B:282:0x054a A[Catch: Exception -> 0x0570, TryCatch #0 {Exception -> 0x0570, blocks: (B:3:0x000e, B:7:0x001f, B:9:0x003c, B:13:0x004e, B:18:0x005e, B:21:0x0069, B:24:0x0076, B:23:0x0071, B:39:0x00e4, B:41:0x00f9, B:43:0x0103, B:50:0x0115, B:85:0x01dc, B:100:0x0220, B:102:0x0239, B:104:0x023d, B:106:0x0241, B:108:0x0245, B:114:0x024f, B:115:0x0266, B:117:0x026a, B:119:0x026e, B:121:0x0272, B:123:0x0276, B:130:0x0282, B:135:0x02a0, B:136:0x02b7, B:138:0x02bb, B:140:0x02bf, B:142:0x02c3, B:144:0x02c7, B:151:0x02d3, B:155:0x02f0, B:156:0x0307, B:158:0x030b, B:160:0x030f, B:162:0x0313, B:164:0x0317, B:171:0x0323, B:176:0x0341, B:178:0x035a, B:184:0x0364, B:186:0x037d, B:192:0x0387, B:194:0x03a0, B:200:0x03aa, B:202:0x03c3, B:207:0x03cc, B:209:0x03e5, B:211:0x03e9, B:213:0x03ed, B:215:0x03f3, B:217:0x03fb, B:218:0x040c, B:220:0x041f, B:228:0x042c, B:229:0x042f, B:230:0x0439, B:238:0x0446, B:239:0x0449, B:240:0x0453, B:242:0x0465, B:244:0x047a, B:245:0x0491, B:251:0x04a8, B:252:0x04ab, B:254:0x04bd, B:255:0x04c0, B:258:0x04d1, B:259:0x04d7, B:261:0x04db, B:263:0x04e3, B:265:0x04eb, B:267:0x04f3, B:268:0x04f7, B:269:0x04fd, B:270:0x0503, B:272:0x050a, B:274:0x0514, B:275:0x0519, B:278:0x052d, B:279:0x0533, B:280:0x0538, B:282:0x054a, B:283:0x054f, B:285:0x055e, B:286:0x0563, B:88:0x01f9, B:91:0x0203, B:94:0x020d, B:97:0x0217, B:51:0x0121, B:65:0x0165, B:66:0x0167, B:81:0x01c2, B:84:0x01d1, B:68:0x016c, B:69:0x0174, B:70:0x017c, B:71:0x0182, B:72:0x018a, B:73:0x0192, B:74:0x0199, B:75:0x01a0, B:76:0x01a7, B:77:0x01ae, B:78:0x01b4, B:79:0x01ba, B:60:0x0145, B:61:0x014c, B:62:0x0153, B:63:0x0159, B:64:0x015f, B:26:0x008c, B:32:0x00a7, B:35:0x00b2, B:38:0x00c4, B:37:0x00be, B:10:0x003f), top: B:291:0x000e }] */
    /* JADX WARN: Code duplicated, block: B:285:0x055e A[Catch: Exception -> 0x0570, TryCatch #0 {Exception -> 0x0570, blocks: (B:3:0x000e, B:7:0x001f, B:9:0x003c, B:13:0x004e, B:18:0x005e, B:21:0x0069, B:24:0x0076, B:23:0x0071, B:39:0x00e4, B:41:0x00f9, B:43:0x0103, B:50:0x0115, B:85:0x01dc, B:100:0x0220, B:102:0x0239, B:104:0x023d, B:106:0x0241, B:108:0x0245, B:114:0x024f, B:115:0x0266, B:117:0x026a, B:119:0x026e, B:121:0x0272, B:123:0x0276, B:130:0x0282, B:135:0x02a0, B:136:0x02b7, B:138:0x02bb, B:140:0x02bf, B:142:0x02c3, B:144:0x02c7, B:151:0x02d3, B:155:0x02f0, B:156:0x0307, B:158:0x030b, B:160:0x030f, B:162:0x0313, B:164:0x0317, B:171:0x0323, B:176:0x0341, B:178:0x035a, B:184:0x0364, B:186:0x037d, B:192:0x0387, B:194:0x03a0, B:200:0x03aa, B:202:0x03c3, B:207:0x03cc, B:209:0x03e5, B:211:0x03e9, B:213:0x03ed, B:215:0x03f3, B:217:0x03fb, B:218:0x040c, B:220:0x041f, B:228:0x042c, B:229:0x042f, B:230:0x0439, B:238:0x0446, B:239:0x0449, B:240:0x0453, B:242:0x0465, B:244:0x047a, B:245:0x0491, B:251:0x04a8, B:252:0x04ab, B:254:0x04bd, B:255:0x04c0, B:258:0x04d1, B:259:0x04d7, B:261:0x04db, B:263:0x04e3, B:265:0x04eb, B:267:0x04f3, B:268:0x04f7, B:269:0x04fd, B:270:0x0503, B:272:0x050a, B:274:0x0514, B:275:0x0519, B:278:0x052d, B:279:0x0533, B:280:0x0538, B:282:0x054a, B:283:0x054f, B:285:0x055e, B:286:0x0563, B:88:0x01f9, B:91:0x0203, B:94:0x020d, B:97:0x0217, B:51:0x0121, B:65:0x0165, B:66:0x0167, B:81:0x01c2, B:84:0x01d1, B:68:0x016c, B:69:0x0174, B:70:0x017c, B:71:0x0182, B:72:0x018a, B:73:0x0192, B:74:0x0199, B:75:0x01a0, B:76:0x01a7, B:77:0x01ae, B:78:0x01b4, B:79:0x01ba, B:60:0x0145, B:61:0x014c, B:62:0x0153, B:63:0x0159, B:64:0x015f, B:26:0x008c, B:32:0x00a7, B:35:0x00b2, B:38:0x00c4, B:37:0x00be, B:10:0x003f), top: B:291:0x000e }] */
    /* JADX WARN: Code duplicated, block: B:41:0x00f9 A[Catch: Exception -> 0x0570, TryCatch #0 {Exception -> 0x0570, blocks: (B:3:0x000e, B:7:0x001f, B:9:0x003c, B:13:0x004e, B:18:0x005e, B:21:0x0069, B:24:0x0076, B:23:0x0071, B:39:0x00e4, B:41:0x00f9, B:43:0x0103, B:50:0x0115, B:85:0x01dc, B:100:0x0220, B:102:0x0239, B:104:0x023d, B:106:0x0241, B:108:0x0245, B:114:0x024f, B:115:0x0266, B:117:0x026a, B:119:0x026e, B:121:0x0272, B:123:0x0276, B:130:0x0282, B:135:0x02a0, B:136:0x02b7, B:138:0x02bb, B:140:0x02bf, B:142:0x02c3, B:144:0x02c7, B:151:0x02d3, B:155:0x02f0, B:156:0x0307, B:158:0x030b, B:160:0x030f, B:162:0x0313, B:164:0x0317, B:171:0x0323, B:176:0x0341, B:178:0x035a, B:184:0x0364, B:186:0x037d, B:192:0x0387, B:194:0x03a0, B:200:0x03aa, B:202:0x03c3, B:207:0x03cc, B:209:0x03e5, B:211:0x03e9, B:213:0x03ed, B:215:0x03f3, B:217:0x03fb, B:218:0x040c, B:220:0x041f, B:228:0x042c, B:229:0x042f, B:230:0x0439, B:238:0x0446, B:239:0x0449, B:240:0x0453, B:242:0x0465, B:244:0x047a, B:245:0x0491, B:251:0x04a8, B:252:0x04ab, B:254:0x04bd, B:255:0x04c0, B:258:0x04d1, B:259:0x04d7, B:261:0x04db, B:263:0x04e3, B:265:0x04eb, B:267:0x04f3, B:268:0x04f7, B:269:0x04fd, B:270:0x0503, B:272:0x050a, B:274:0x0514, B:275:0x0519, B:278:0x052d, B:279:0x0533, B:280:0x0538, B:282:0x054a, B:283:0x054f, B:285:0x055e, B:286:0x0563, B:88:0x01f9, B:91:0x0203, B:94:0x020d, B:97:0x0217, B:51:0x0121, B:65:0x0165, B:66:0x0167, B:81:0x01c2, B:84:0x01d1, B:68:0x016c, B:69:0x0174, B:70:0x017c, B:71:0x0182, B:72:0x018a, B:73:0x0192, B:74:0x0199, B:75:0x01a0, B:76:0x01a7, B:77:0x01ae, B:78:0x01b4, B:79:0x01ba, B:60:0x0145, B:61:0x014c, B:62:0x0153, B:63:0x0159, B:64:0x015f, B:26:0x008c, B:32:0x00a7, B:35:0x00b2, B:38:0x00c4, B:37:0x00be, B:10:0x003f), top: B:291:0x000e }] */
    /* JADX WARN: Code duplicated, block: B:43:0x0103 A[Catch: Exception -> 0x0570, TryCatch #0 {Exception -> 0x0570, blocks: (B:3:0x000e, B:7:0x001f, B:9:0x003c, B:13:0x004e, B:18:0x005e, B:21:0x0069, B:24:0x0076, B:23:0x0071, B:39:0x00e4, B:41:0x00f9, B:43:0x0103, B:50:0x0115, B:85:0x01dc, B:100:0x0220, B:102:0x0239, B:104:0x023d, B:106:0x0241, B:108:0x0245, B:114:0x024f, B:115:0x0266, B:117:0x026a, B:119:0x026e, B:121:0x0272, B:123:0x0276, B:130:0x0282, B:135:0x02a0, B:136:0x02b7, B:138:0x02bb, B:140:0x02bf, B:142:0x02c3, B:144:0x02c7, B:151:0x02d3, B:155:0x02f0, B:156:0x0307, B:158:0x030b, B:160:0x030f, B:162:0x0313, B:164:0x0317, B:171:0x0323, B:176:0x0341, B:178:0x035a, B:184:0x0364, B:186:0x037d, B:192:0x0387, B:194:0x03a0, B:200:0x03aa, B:202:0x03c3, B:207:0x03cc, B:209:0x03e5, B:211:0x03e9, B:213:0x03ed, B:215:0x03f3, B:217:0x03fb, B:218:0x040c, B:220:0x041f, B:228:0x042c, B:229:0x042f, B:230:0x0439, B:238:0x0446, B:239:0x0449, B:240:0x0453, B:242:0x0465, B:244:0x047a, B:245:0x0491, B:251:0x04a8, B:252:0x04ab, B:254:0x04bd, B:255:0x04c0, B:258:0x04d1, B:259:0x04d7, B:261:0x04db, B:263:0x04e3, B:265:0x04eb, B:267:0x04f3, B:268:0x04f7, B:269:0x04fd, B:270:0x0503, B:272:0x050a, B:274:0x0514, B:275:0x0519, B:278:0x052d, B:279:0x0533, B:280:0x0538, B:282:0x054a, B:283:0x054f, B:285:0x055e, B:286:0x0563, B:88:0x01f9, B:91:0x0203, B:94:0x020d, B:97:0x0217, B:51:0x0121, B:65:0x0165, B:66:0x0167, B:81:0x01c2, B:84:0x01d1, B:68:0x016c, B:69:0x0174, B:70:0x017c, B:71:0x0182, B:72:0x018a, B:73:0x0192, B:74:0x0199, B:75:0x01a0, B:76:0x01a7, B:77:0x01ae, B:78:0x01b4, B:79:0x01ba, B:60:0x0145, B:61:0x014c, B:62:0x0153, B:63:0x0159, B:64:0x015f, B:26:0x008c, B:32:0x00a7, B:35:0x00b2, B:38:0x00c4, B:37:0x00be, B:10:0x003f), top: B:291:0x000e }] */
    /* JADX WARN: Code duplicated, block: B:45:0x010c  */
    /* JADX WARN: Code duplicated, block: B:46:0x010d  */
    /* JADX WARN: Code duplicated, block: B:49:0x0113  */
    /* JADX WARN: Code duplicated, block: B:51:0x0121 A[Catch: Exception -> 0x0570, TryCatch #0 {Exception -> 0x0570, blocks: (B:3:0x000e, B:7:0x001f, B:9:0x003c, B:13:0x004e, B:18:0x005e, B:21:0x0069, B:24:0x0076, B:23:0x0071, B:39:0x00e4, B:41:0x00f9, B:43:0x0103, B:50:0x0115, B:85:0x01dc, B:100:0x0220, B:102:0x0239, B:104:0x023d, B:106:0x0241, B:108:0x0245, B:114:0x024f, B:115:0x0266, B:117:0x026a, B:119:0x026e, B:121:0x0272, B:123:0x0276, B:130:0x0282, B:135:0x02a0, B:136:0x02b7, B:138:0x02bb, B:140:0x02bf, B:142:0x02c3, B:144:0x02c7, B:151:0x02d3, B:155:0x02f0, B:156:0x0307, B:158:0x030b, B:160:0x030f, B:162:0x0313, B:164:0x0317, B:171:0x0323, B:176:0x0341, B:178:0x035a, B:184:0x0364, B:186:0x037d, B:192:0x0387, B:194:0x03a0, B:200:0x03aa, B:202:0x03c3, B:207:0x03cc, B:209:0x03e5, B:211:0x03e9, B:213:0x03ed, B:215:0x03f3, B:217:0x03fb, B:218:0x040c, B:220:0x041f, B:228:0x042c, B:229:0x042f, B:230:0x0439, B:238:0x0446, B:239:0x0449, B:240:0x0453, B:242:0x0465, B:244:0x047a, B:245:0x0491, B:251:0x04a8, B:252:0x04ab, B:254:0x04bd, B:255:0x04c0, B:258:0x04d1, B:259:0x04d7, B:261:0x04db, B:263:0x04e3, B:265:0x04eb, B:267:0x04f3, B:268:0x04f7, B:269:0x04fd, B:270:0x0503, B:272:0x050a, B:274:0x0514, B:275:0x0519, B:278:0x052d, B:279:0x0533, B:280:0x0538, B:282:0x054a, B:283:0x054f, B:285:0x055e, B:286:0x0563, B:88:0x01f9, B:91:0x0203, B:94:0x020d, B:97:0x0217, B:51:0x0121, B:65:0x0165, B:66:0x0167, B:81:0x01c2, B:84:0x01d1, B:68:0x016c, B:69:0x0174, B:70:0x017c, B:71:0x0182, B:72:0x018a, B:73:0x0192, B:74:0x0199, B:75:0x01a0, B:76:0x01a7, B:77:0x01ae, B:78:0x01b4, B:79:0x01ba, B:60:0x0145, B:61:0x014c, B:62:0x0153, B:63:0x0159, B:64:0x015f, B:26:0x008c, B:32:0x00a7, B:35:0x00b2, B:38:0x00c4, B:37:0x00be, B:10:0x003f), top: B:291:0x000e }] */
    /* JADX WARN: Code duplicated, block: B:53:0x0139  */
    /* JADX WARN: Code duplicated, block: B:55:0x013d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:56:0x013f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:57:0x0141  */
    /* JADX WARN: Code duplicated, block: B:59:0x0144  */
    /* JADX WARN: Code duplicated, block: B:60:0x0145 A[Catch: Exception -> 0x0570, TryCatch #0 {Exception -> 0x0570, blocks: (B:3:0x000e, B:7:0x001f, B:9:0x003c, B:13:0x004e, B:18:0x005e, B:21:0x0069, B:24:0x0076, B:23:0x0071, B:39:0x00e4, B:41:0x00f9, B:43:0x0103, B:50:0x0115, B:85:0x01dc, B:100:0x0220, B:102:0x0239, B:104:0x023d, B:106:0x0241, B:108:0x0245, B:114:0x024f, B:115:0x0266, B:117:0x026a, B:119:0x026e, B:121:0x0272, B:123:0x0276, B:130:0x0282, B:135:0x02a0, B:136:0x02b7, B:138:0x02bb, B:140:0x02bf, B:142:0x02c3, B:144:0x02c7, B:151:0x02d3, B:155:0x02f0, B:156:0x0307, B:158:0x030b, B:160:0x030f, B:162:0x0313, B:164:0x0317, B:171:0x0323, B:176:0x0341, B:178:0x035a, B:184:0x0364, B:186:0x037d, B:192:0x0387, B:194:0x03a0, B:200:0x03aa, B:202:0x03c3, B:207:0x03cc, B:209:0x03e5, B:211:0x03e9, B:213:0x03ed, B:215:0x03f3, B:217:0x03fb, B:218:0x040c, B:220:0x041f, B:228:0x042c, B:229:0x042f, B:230:0x0439, B:238:0x0446, B:239:0x0449, B:240:0x0453, B:242:0x0465, B:244:0x047a, B:245:0x0491, B:251:0x04a8, B:252:0x04ab, B:254:0x04bd, B:255:0x04c0, B:258:0x04d1, B:259:0x04d7, B:261:0x04db, B:263:0x04e3, B:265:0x04eb, B:267:0x04f3, B:268:0x04f7, B:269:0x04fd, B:270:0x0503, B:272:0x050a, B:274:0x0514, B:275:0x0519, B:278:0x052d, B:279:0x0533, B:280:0x0538, B:282:0x054a, B:283:0x054f, B:285:0x055e, B:286:0x0563, B:88:0x01f9, B:91:0x0203, B:94:0x020d, B:97:0x0217, B:51:0x0121, B:65:0x0165, B:66:0x0167, B:81:0x01c2, B:84:0x01d1, B:68:0x016c, B:69:0x0174, B:70:0x017c, B:71:0x0182, B:72:0x018a, B:73:0x0192, B:74:0x0199, B:75:0x01a0, B:76:0x01a7, B:77:0x01ae, B:78:0x01b4, B:79:0x01ba, B:60:0x0145, B:61:0x014c, B:62:0x0153, B:63:0x0159, B:64:0x015f, B:26:0x008c, B:32:0x00a7, B:35:0x00b2, B:38:0x00c4, B:37:0x00be, B:10:0x003f), top: B:291:0x000e }] */
    /* JADX WARN: Code duplicated, block: B:61:0x014c A[Catch: Exception -> 0x0570, TryCatch #0 {Exception -> 0x0570, blocks: (B:3:0x000e, B:7:0x001f, B:9:0x003c, B:13:0x004e, B:18:0x005e, B:21:0x0069, B:24:0x0076, B:23:0x0071, B:39:0x00e4, B:41:0x00f9, B:43:0x0103, B:50:0x0115, B:85:0x01dc, B:100:0x0220, B:102:0x0239, B:104:0x023d, B:106:0x0241, B:108:0x0245, B:114:0x024f, B:115:0x0266, B:117:0x026a, B:119:0x026e, B:121:0x0272, B:123:0x0276, B:130:0x0282, B:135:0x02a0, B:136:0x02b7, B:138:0x02bb, B:140:0x02bf, B:142:0x02c3, B:144:0x02c7, B:151:0x02d3, B:155:0x02f0, B:156:0x0307, B:158:0x030b, B:160:0x030f, B:162:0x0313, B:164:0x0317, B:171:0x0323, B:176:0x0341, B:178:0x035a, B:184:0x0364, B:186:0x037d, B:192:0x0387, B:194:0x03a0, B:200:0x03aa, B:202:0x03c3, B:207:0x03cc, B:209:0x03e5, B:211:0x03e9, B:213:0x03ed, B:215:0x03f3, B:217:0x03fb, B:218:0x040c, B:220:0x041f, B:228:0x042c, B:229:0x042f, B:230:0x0439, B:238:0x0446, B:239:0x0449, B:240:0x0453, B:242:0x0465, B:244:0x047a, B:245:0x0491, B:251:0x04a8, B:252:0x04ab, B:254:0x04bd, B:255:0x04c0, B:258:0x04d1, B:259:0x04d7, B:261:0x04db, B:263:0x04e3, B:265:0x04eb, B:267:0x04f3, B:268:0x04f7, B:269:0x04fd, B:270:0x0503, B:272:0x050a, B:274:0x0514, B:275:0x0519, B:278:0x052d, B:279:0x0533, B:280:0x0538, B:282:0x054a, B:283:0x054f, B:285:0x055e, B:286:0x0563, B:88:0x01f9, B:91:0x0203, B:94:0x020d, B:97:0x0217, B:51:0x0121, B:65:0x0165, B:66:0x0167, B:81:0x01c2, B:84:0x01d1, B:68:0x016c, B:69:0x0174, B:70:0x017c, B:71:0x0182, B:72:0x018a, B:73:0x0192, B:74:0x0199, B:75:0x01a0, B:76:0x01a7, B:77:0x01ae, B:78:0x01b4, B:79:0x01ba, B:60:0x0145, B:61:0x014c, B:62:0x0153, B:63:0x0159, B:64:0x015f, B:26:0x008c, B:32:0x00a7, B:35:0x00b2, B:38:0x00c4, B:37:0x00be, B:10:0x003f), top: B:291:0x000e }] */
    /* JADX WARN: Code duplicated, block: B:62:0x0153 A[Catch: Exception -> 0x0570, TryCatch #0 {Exception -> 0x0570, blocks: (B:3:0x000e, B:7:0x001f, B:9:0x003c, B:13:0x004e, B:18:0x005e, B:21:0x0069, B:24:0x0076, B:23:0x0071, B:39:0x00e4, B:41:0x00f9, B:43:0x0103, B:50:0x0115, B:85:0x01dc, B:100:0x0220, B:102:0x0239, B:104:0x023d, B:106:0x0241, B:108:0x0245, B:114:0x024f, B:115:0x0266, B:117:0x026a, B:119:0x026e, B:121:0x0272, B:123:0x0276, B:130:0x0282, B:135:0x02a0, B:136:0x02b7, B:138:0x02bb, B:140:0x02bf, B:142:0x02c3, B:144:0x02c7, B:151:0x02d3, B:155:0x02f0, B:156:0x0307, B:158:0x030b, B:160:0x030f, B:162:0x0313, B:164:0x0317, B:171:0x0323, B:176:0x0341, B:178:0x035a, B:184:0x0364, B:186:0x037d, B:192:0x0387, B:194:0x03a0, B:200:0x03aa, B:202:0x03c3, B:207:0x03cc, B:209:0x03e5, B:211:0x03e9, B:213:0x03ed, B:215:0x03f3, B:217:0x03fb, B:218:0x040c, B:220:0x041f, B:228:0x042c, B:229:0x042f, B:230:0x0439, B:238:0x0446, B:239:0x0449, B:240:0x0453, B:242:0x0465, B:244:0x047a, B:245:0x0491, B:251:0x04a8, B:252:0x04ab, B:254:0x04bd, B:255:0x04c0, B:258:0x04d1, B:259:0x04d7, B:261:0x04db, B:263:0x04e3, B:265:0x04eb, B:267:0x04f3, B:268:0x04f7, B:269:0x04fd, B:270:0x0503, B:272:0x050a, B:274:0x0514, B:275:0x0519, B:278:0x052d, B:279:0x0533, B:280:0x0538, B:282:0x054a, B:283:0x054f, B:285:0x055e, B:286:0x0563, B:88:0x01f9, B:91:0x0203, B:94:0x020d, B:97:0x0217, B:51:0x0121, B:65:0x0165, B:66:0x0167, B:81:0x01c2, B:84:0x01d1, B:68:0x016c, B:69:0x0174, B:70:0x017c, B:71:0x0182, B:72:0x018a, B:73:0x0192, B:74:0x0199, B:75:0x01a0, B:76:0x01a7, B:77:0x01ae, B:78:0x01b4, B:79:0x01ba, B:60:0x0145, B:61:0x014c, B:62:0x0153, B:63:0x0159, B:64:0x015f, B:26:0x008c, B:32:0x00a7, B:35:0x00b2, B:38:0x00c4, B:37:0x00be, B:10:0x003f), top: B:291:0x000e }] */
    /* JADX WARN: Code duplicated, block: B:63:0x0159 A[Catch: Exception -> 0x0570, TryCatch #0 {Exception -> 0x0570, blocks: (B:3:0x000e, B:7:0x001f, B:9:0x003c, B:13:0x004e, B:18:0x005e, B:21:0x0069, B:24:0x0076, B:23:0x0071, B:39:0x00e4, B:41:0x00f9, B:43:0x0103, B:50:0x0115, B:85:0x01dc, B:100:0x0220, B:102:0x0239, B:104:0x023d, B:106:0x0241, B:108:0x0245, B:114:0x024f, B:115:0x0266, B:117:0x026a, B:119:0x026e, B:121:0x0272, B:123:0x0276, B:130:0x0282, B:135:0x02a0, B:136:0x02b7, B:138:0x02bb, B:140:0x02bf, B:142:0x02c3, B:144:0x02c7, B:151:0x02d3, B:155:0x02f0, B:156:0x0307, B:158:0x030b, B:160:0x030f, B:162:0x0313, B:164:0x0317, B:171:0x0323, B:176:0x0341, B:178:0x035a, B:184:0x0364, B:186:0x037d, B:192:0x0387, B:194:0x03a0, B:200:0x03aa, B:202:0x03c3, B:207:0x03cc, B:209:0x03e5, B:211:0x03e9, B:213:0x03ed, B:215:0x03f3, B:217:0x03fb, B:218:0x040c, B:220:0x041f, B:228:0x042c, B:229:0x042f, B:230:0x0439, B:238:0x0446, B:239:0x0449, B:240:0x0453, B:242:0x0465, B:244:0x047a, B:245:0x0491, B:251:0x04a8, B:252:0x04ab, B:254:0x04bd, B:255:0x04c0, B:258:0x04d1, B:259:0x04d7, B:261:0x04db, B:263:0x04e3, B:265:0x04eb, B:267:0x04f3, B:268:0x04f7, B:269:0x04fd, B:270:0x0503, B:272:0x050a, B:274:0x0514, B:275:0x0519, B:278:0x052d, B:279:0x0533, B:280:0x0538, B:282:0x054a, B:283:0x054f, B:285:0x055e, B:286:0x0563, B:88:0x01f9, B:91:0x0203, B:94:0x020d, B:97:0x0217, B:51:0x0121, B:65:0x0165, B:66:0x0167, B:81:0x01c2, B:84:0x01d1, B:68:0x016c, B:69:0x0174, B:70:0x017c, B:71:0x0182, B:72:0x018a, B:73:0x0192, B:74:0x0199, B:75:0x01a0, B:76:0x01a7, B:77:0x01ae, B:78:0x01b4, B:79:0x01ba, B:60:0x0145, B:61:0x014c, B:62:0x0153, B:63:0x0159, B:64:0x015f, B:26:0x008c, B:32:0x00a7, B:35:0x00b2, B:38:0x00c4, B:37:0x00be, B:10:0x003f), top: B:291:0x000e }] */
    /* JADX WARN: Code duplicated, block: B:64:0x015f A[Catch: Exception -> 0x0570, TryCatch #0 {Exception -> 0x0570, blocks: (B:3:0x000e, B:7:0x001f, B:9:0x003c, B:13:0x004e, B:18:0x005e, B:21:0x0069, B:24:0x0076, B:23:0x0071, B:39:0x00e4, B:41:0x00f9, B:43:0x0103, B:50:0x0115, B:85:0x01dc, B:100:0x0220, B:102:0x0239, B:104:0x023d, B:106:0x0241, B:108:0x0245, B:114:0x024f, B:115:0x0266, B:117:0x026a, B:119:0x026e, B:121:0x0272, B:123:0x0276, B:130:0x0282, B:135:0x02a0, B:136:0x02b7, B:138:0x02bb, B:140:0x02bf, B:142:0x02c3, B:144:0x02c7, B:151:0x02d3, B:155:0x02f0, B:156:0x0307, B:158:0x030b, B:160:0x030f, B:162:0x0313, B:164:0x0317, B:171:0x0323, B:176:0x0341, B:178:0x035a, B:184:0x0364, B:186:0x037d, B:192:0x0387, B:194:0x03a0, B:200:0x03aa, B:202:0x03c3, B:207:0x03cc, B:209:0x03e5, B:211:0x03e9, B:213:0x03ed, B:215:0x03f3, B:217:0x03fb, B:218:0x040c, B:220:0x041f, B:228:0x042c, B:229:0x042f, B:230:0x0439, B:238:0x0446, B:239:0x0449, B:240:0x0453, B:242:0x0465, B:244:0x047a, B:245:0x0491, B:251:0x04a8, B:252:0x04ab, B:254:0x04bd, B:255:0x04c0, B:258:0x04d1, B:259:0x04d7, B:261:0x04db, B:263:0x04e3, B:265:0x04eb, B:267:0x04f3, B:268:0x04f7, B:269:0x04fd, B:270:0x0503, B:272:0x050a, B:274:0x0514, B:275:0x0519, B:278:0x052d, B:279:0x0533, B:280:0x0538, B:282:0x054a, B:283:0x054f, B:285:0x055e, B:286:0x0563, B:88:0x01f9, B:91:0x0203, B:94:0x020d, B:97:0x0217, B:51:0x0121, B:65:0x0165, B:66:0x0167, B:81:0x01c2, B:84:0x01d1, B:68:0x016c, B:69:0x0174, B:70:0x017c, B:71:0x0182, B:72:0x018a, B:73:0x0192, B:74:0x0199, B:75:0x01a0, B:76:0x01a7, B:77:0x01ae, B:78:0x01b4, B:79:0x01ba, B:60:0x0145, B:61:0x014c, B:62:0x0153, B:63:0x0159, B:64:0x015f, B:26:0x008c, B:32:0x00a7, B:35:0x00b2, B:38:0x00c4, B:37:0x00be, B:10:0x003f), top: B:291:0x000e }] */
    /* JADX WARN: Code duplicated, block: B:67:0x016a  */
    /* JADX WARN: Code duplicated, block: B:68:0x016c A[Catch: Exception -> 0x0570, TryCatch #0 {Exception -> 0x0570, blocks: (B:3:0x000e, B:7:0x001f, B:9:0x003c, B:13:0x004e, B:18:0x005e, B:21:0x0069, B:24:0x0076, B:23:0x0071, B:39:0x00e4, B:41:0x00f9, B:43:0x0103, B:50:0x0115, B:85:0x01dc, B:100:0x0220, B:102:0x0239, B:104:0x023d, B:106:0x0241, B:108:0x0245, B:114:0x024f, B:115:0x0266, B:117:0x026a, B:119:0x026e, B:121:0x0272, B:123:0x0276, B:130:0x0282, B:135:0x02a0, B:136:0x02b7, B:138:0x02bb, B:140:0x02bf, B:142:0x02c3, B:144:0x02c7, B:151:0x02d3, B:155:0x02f0, B:156:0x0307, B:158:0x030b, B:160:0x030f, B:162:0x0313, B:164:0x0317, B:171:0x0323, B:176:0x0341, B:178:0x035a, B:184:0x0364, B:186:0x037d, B:192:0x0387, B:194:0x03a0, B:200:0x03aa, B:202:0x03c3, B:207:0x03cc, B:209:0x03e5, B:211:0x03e9, B:213:0x03ed, B:215:0x03f3, B:217:0x03fb, B:218:0x040c, B:220:0x041f, B:228:0x042c, B:229:0x042f, B:230:0x0439, B:238:0x0446, B:239:0x0449, B:240:0x0453, B:242:0x0465, B:244:0x047a, B:245:0x0491, B:251:0x04a8, B:252:0x04ab, B:254:0x04bd, B:255:0x04c0, B:258:0x04d1, B:259:0x04d7, B:261:0x04db, B:263:0x04e3, B:265:0x04eb, B:267:0x04f3, B:268:0x04f7, B:269:0x04fd, B:270:0x0503, B:272:0x050a, B:274:0x0514, B:275:0x0519, B:278:0x052d, B:279:0x0533, B:280:0x0538, B:282:0x054a, B:283:0x054f, B:285:0x055e, B:286:0x0563, B:88:0x01f9, B:91:0x0203, B:94:0x020d, B:97:0x0217, B:51:0x0121, B:65:0x0165, B:66:0x0167, B:81:0x01c2, B:84:0x01d1, B:68:0x016c, B:69:0x0174, B:70:0x017c, B:71:0x0182, B:72:0x018a, B:73:0x0192, B:74:0x0199, B:75:0x01a0, B:76:0x01a7, B:77:0x01ae, B:78:0x01b4, B:79:0x01ba, B:60:0x0145, B:61:0x014c, B:62:0x0153, B:63:0x0159, B:64:0x015f, B:26:0x008c, B:32:0x00a7, B:35:0x00b2, B:38:0x00c4, B:37:0x00be, B:10:0x003f), top: B:291:0x000e }] */
    /* JADX WARN: Code duplicated, block: B:69:0x0174 A[Catch: Exception -> 0x0570, TryCatch #0 {Exception -> 0x0570, blocks: (B:3:0x000e, B:7:0x001f, B:9:0x003c, B:13:0x004e, B:18:0x005e, B:21:0x0069, B:24:0x0076, B:23:0x0071, B:39:0x00e4, B:41:0x00f9, B:43:0x0103, B:50:0x0115, B:85:0x01dc, B:100:0x0220, B:102:0x0239, B:104:0x023d, B:106:0x0241, B:108:0x0245, B:114:0x024f, B:115:0x0266, B:117:0x026a, B:119:0x026e, B:121:0x0272, B:123:0x0276, B:130:0x0282, B:135:0x02a0, B:136:0x02b7, B:138:0x02bb, B:140:0x02bf, B:142:0x02c3, B:144:0x02c7, B:151:0x02d3, B:155:0x02f0, B:156:0x0307, B:158:0x030b, B:160:0x030f, B:162:0x0313, B:164:0x0317, B:171:0x0323, B:176:0x0341, B:178:0x035a, B:184:0x0364, B:186:0x037d, B:192:0x0387, B:194:0x03a0, B:200:0x03aa, B:202:0x03c3, B:207:0x03cc, B:209:0x03e5, B:211:0x03e9, B:213:0x03ed, B:215:0x03f3, B:217:0x03fb, B:218:0x040c, B:220:0x041f, B:228:0x042c, B:229:0x042f, B:230:0x0439, B:238:0x0446, B:239:0x0449, B:240:0x0453, B:242:0x0465, B:244:0x047a, B:245:0x0491, B:251:0x04a8, B:252:0x04ab, B:254:0x04bd, B:255:0x04c0, B:258:0x04d1, B:259:0x04d7, B:261:0x04db, B:263:0x04e3, B:265:0x04eb, B:267:0x04f3, B:268:0x04f7, B:269:0x04fd, B:270:0x0503, B:272:0x050a, B:274:0x0514, B:275:0x0519, B:278:0x052d, B:279:0x0533, B:280:0x0538, B:282:0x054a, B:283:0x054f, B:285:0x055e, B:286:0x0563, B:88:0x01f9, B:91:0x0203, B:94:0x020d, B:97:0x0217, B:51:0x0121, B:65:0x0165, B:66:0x0167, B:81:0x01c2, B:84:0x01d1, B:68:0x016c, B:69:0x0174, B:70:0x017c, B:71:0x0182, B:72:0x018a, B:73:0x0192, B:74:0x0199, B:75:0x01a0, B:76:0x01a7, B:77:0x01ae, B:78:0x01b4, B:79:0x01ba, B:60:0x0145, B:61:0x014c, B:62:0x0153, B:63:0x0159, B:64:0x015f, B:26:0x008c, B:32:0x00a7, B:35:0x00b2, B:38:0x00c4, B:37:0x00be, B:10:0x003f), top: B:291:0x000e }] */
    /* JADX WARN: Code duplicated, block: B:70:0x017c A[Catch: Exception -> 0x0570, TryCatch #0 {Exception -> 0x0570, blocks: (B:3:0x000e, B:7:0x001f, B:9:0x003c, B:13:0x004e, B:18:0x005e, B:21:0x0069, B:24:0x0076, B:23:0x0071, B:39:0x00e4, B:41:0x00f9, B:43:0x0103, B:50:0x0115, B:85:0x01dc, B:100:0x0220, B:102:0x0239, B:104:0x023d, B:106:0x0241, B:108:0x0245, B:114:0x024f, B:115:0x0266, B:117:0x026a, B:119:0x026e, B:121:0x0272, B:123:0x0276, B:130:0x0282, B:135:0x02a0, B:136:0x02b7, B:138:0x02bb, B:140:0x02bf, B:142:0x02c3, B:144:0x02c7, B:151:0x02d3, B:155:0x02f0, B:156:0x0307, B:158:0x030b, B:160:0x030f, B:162:0x0313, B:164:0x0317, B:171:0x0323, B:176:0x0341, B:178:0x035a, B:184:0x0364, B:186:0x037d, B:192:0x0387, B:194:0x03a0, B:200:0x03aa, B:202:0x03c3, B:207:0x03cc, B:209:0x03e5, B:211:0x03e9, B:213:0x03ed, B:215:0x03f3, B:217:0x03fb, B:218:0x040c, B:220:0x041f, B:228:0x042c, B:229:0x042f, B:230:0x0439, B:238:0x0446, B:239:0x0449, B:240:0x0453, B:242:0x0465, B:244:0x047a, B:245:0x0491, B:251:0x04a8, B:252:0x04ab, B:254:0x04bd, B:255:0x04c0, B:258:0x04d1, B:259:0x04d7, B:261:0x04db, B:263:0x04e3, B:265:0x04eb, B:267:0x04f3, B:268:0x04f7, B:269:0x04fd, B:270:0x0503, B:272:0x050a, B:274:0x0514, B:275:0x0519, B:278:0x052d, B:279:0x0533, B:280:0x0538, B:282:0x054a, B:283:0x054f, B:285:0x055e, B:286:0x0563, B:88:0x01f9, B:91:0x0203, B:94:0x020d, B:97:0x0217, B:51:0x0121, B:65:0x0165, B:66:0x0167, B:81:0x01c2, B:84:0x01d1, B:68:0x016c, B:69:0x0174, B:70:0x017c, B:71:0x0182, B:72:0x018a, B:73:0x0192, B:74:0x0199, B:75:0x01a0, B:76:0x01a7, B:77:0x01ae, B:78:0x01b4, B:79:0x01ba, B:60:0x0145, B:61:0x014c, B:62:0x0153, B:63:0x0159, B:64:0x015f, B:26:0x008c, B:32:0x00a7, B:35:0x00b2, B:38:0x00c4, B:37:0x00be, B:10:0x003f), top: B:291:0x000e }] */
    /* JADX WARN: Code duplicated, block: B:71:0x0182 A[Catch: Exception -> 0x0570, TryCatch #0 {Exception -> 0x0570, blocks: (B:3:0x000e, B:7:0x001f, B:9:0x003c, B:13:0x004e, B:18:0x005e, B:21:0x0069, B:24:0x0076, B:23:0x0071, B:39:0x00e4, B:41:0x00f9, B:43:0x0103, B:50:0x0115, B:85:0x01dc, B:100:0x0220, B:102:0x0239, B:104:0x023d, B:106:0x0241, B:108:0x0245, B:114:0x024f, B:115:0x0266, B:117:0x026a, B:119:0x026e, B:121:0x0272, B:123:0x0276, B:130:0x0282, B:135:0x02a0, B:136:0x02b7, B:138:0x02bb, B:140:0x02bf, B:142:0x02c3, B:144:0x02c7, B:151:0x02d3, B:155:0x02f0, B:156:0x0307, B:158:0x030b, B:160:0x030f, B:162:0x0313, B:164:0x0317, B:171:0x0323, B:176:0x0341, B:178:0x035a, B:184:0x0364, B:186:0x037d, B:192:0x0387, B:194:0x03a0, B:200:0x03aa, B:202:0x03c3, B:207:0x03cc, B:209:0x03e5, B:211:0x03e9, B:213:0x03ed, B:215:0x03f3, B:217:0x03fb, B:218:0x040c, B:220:0x041f, B:228:0x042c, B:229:0x042f, B:230:0x0439, B:238:0x0446, B:239:0x0449, B:240:0x0453, B:242:0x0465, B:244:0x047a, B:245:0x0491, B:251:0x04a8, B:252:0x04ab, B:254:0x04bd, B:255:0x04c0, B:258:0x04d1, B:259:0x04d7, B:261:0x04db, B:263:0x04e3, B:265:0x04eb, B:267:0x04f3, B:268:0x04f7, B:269:0x04fd, B:270:0x0503, B:272:0x050a, B:274:0x0514, B:275:0x0519, B:278:0x052d, B:279:0x0533, B:280:0x0538, B:282:0x054a, B:283:0x054f, B:285:0x055e, B:286:0x0563, B:88:0x01f9, B:91:0x0203, B:94:0x020d, B:97:0x0217, B:51:0x0121, B:65:0x0165, B:66:0x0167, B:81:0x01c2, B:84:0x01d1, B:68:0x016c, B:69:0x0174, B:70:0x017c, B:71:0x0182, B:72:0x018a, B:73:0x0192, B:74:0x0199, B:75:0x01a0, B:76:0x01a7, B:77:0x01ae, B:78:0x01b4, B:79:0x01ba, B:60:0x0145, B:61:0x014c, B:62:0x0153, B:63:0x0159, B:64:0x015f, B:26:0x008c, B:32:0x00a7, B:35:0x00b2, B:38:0x00c4, B:37:0x00be, B:10:0x003f), top: B:291:0x000e }] */
    /* JADX WARN: Code duplicated, block: B:72:0x018a A[Catch: Exception -> 0x0570, TryCatch #0 {Exception -> 0x0570, blocks: (B:3:0x000e, B:7:0x001f, B:9:0x003c, B:13:0x004e, B:18:0x005e, B:21:0x0069, B:24:0x0076, B:23:0x0071, B:39:0x00e4, B:41:0x00f9, B:43:0x0103, B:50:0x0115, B:85:0x01dc, B:100:0x0220, B:102:0x0239, B:104:0x023d, B:106:0x0241, B:108:0x0245, B:114:0x024f, B:115:0x0266, B:117:0x026a, B:119:0x026e, B:121:0x0272, B:123:0x0276, B:130:0x0282, B:135:0x02a0, B:136:0x02b7, B:138:0x02bb, B:140:0x02bf, B:142:0x02c3, B:144:0x02c7, B:151:0x02d3, B:155:0x02f0, B:156:0x0307, B:158:0x030b, B:160:0x030f, B:162:0x0313, B:164:0x0317, B:171:0x0323, B:176:0x0341, B:178:0x035a, B:184:0x0364, B:186:0x037d, B:192:0x0387, B:194:0x03a0, B:200:0x03aa, B:202:0x03c3, B:207:0x03cc, B:209:0x03e5, B:211:0x03e9, B:213:0x03ed, B:215:0x03f3, B:217:0x03fb, B:218:0x040c, B:220:0x041f, B:228:0x042c, B:229:0x042f, B:230:0x0439, B:238:0x0446, B:239:0x0449, B:240:0x0453, B:242:0x0465, B:244:0x047a, B:245:0x0491, B:251:0x04a8, B:252:0x04ab, B:254:0x04bd, B:255:0x04c0, B:258:0x04d1, B:259:0x04d7, B:261:0x04db, B:263:0x04e3, B:265:0x04eb, B:267:0x04f3, B:268:0x04f7, B:269:0x04fd, B:270:0x0503, B:272:0x050a, B:274:0x0514, B:275:0x0519, B:278:0x052d, B:279:0x0533, B:280:0x0538, B:282:0x054a, B:283:0x054f, B:285:0x055e, B:286:0x0563, B:88:0x01f9, B:91:0x0203, B:94:0x020d, B:97:0x0217, B:51:0x0121, B:65:0x0165, B:66:0x0167, B:81:0x01c2, B:84:0x01d1, B:68:0x016c, B:69:0x0174, B:70:0x017c, B:71:0x0182, B:72:0x018a, B:73:0x0192, B:74:0x0199, B:75:0x01a0, B:76:0x01a7, B:77:0x01ae, B:78:0x01b4, B:79:0x01ba, B:60:0x0145, B:61:0x014c, B:62:0x0153, B:63:0x0159, B:64:0x015f, B:26:0x008c, B:32:0x00a7, B:35:0x00b2, B:38:0x00c4, B:37:0x00be, B:10:0x003f), top: B:291:0x000e }] */
    /* JADX WARN: Code duplicated, block: B:73:0x0192 A[Catch: Exception -> 0x0570, TryCatch #0 {Exception -> 0x0570, blocks: (B:3:0x000e, B:7:0x001f, B:9:0x003c, B:13:0x004e, B:18:0x005e, B:21:0x0069, B:24:0x0076, B:23:0x0071, B:39:0x00e4, B:41:0x00f9, B:43:0x0103, B:50:0x0115, B:85:0x01dc, B:100:0x0220, B:102:0x0239, B:104:0x023d, B:106:0x0241, B:108:0x0245, B:114:0x024f, B:115:0x0266, B:117:0x026a, B:119:0x026e, B:121:0x0272, B:123:0x0276, B:130:0x0282, B:135:0x02a0, B:136:0x02b7, B:138:0x02bb, B:140:0x02bf, B:142:0x02c3, B:144:0x02c7, B:151:0x02d3, B:155:0x02f0, B:156:0x0307, B:158:0x030b, B:160:0x030f, B:162:0x0313, B:164:0x0317, B:171:0x0323, B:176:0x0341, B:178:0x035a, B:184:0x0364, B:186:0x037d, B:192:0x0387, B:194:0x03a0, B:200:0x03aa, B:202:0x03c3, B:207:0x03cc, B:209:0x03e5, B:211:0x03e9, B:213:0x03ed, B:215:0x03f3, B:217:0x03fb, B:218:0x040c, B:220:0x041f, B:228:0x042c, B:229:0x042f, B:230:0x0439, B:238:0x0446, B:239:0x0449, B:240:0x0453, B:242:0x0465, B:244:0x047a, B:245:0x0491, B:251:0x04a8, B:252:0x04ab, B:254:0x04bd, B:255:0x04c0, B:258:0x04d1, B:259:0x04d7, B:261:0x04db, B:263:0x04e3, B:265:0x04eb, B:267:0x04f3, B:268:0x04f7, B:269:0x04fd, B:270:0x0503, B:272:0x050a, B:274:0x0514, B:275:0x0519, B:278:0x052d, B:279:0x0533, B:280:0x0538, B:282:0x054a, B:283:0x054f, B:285:0x055e, B:286:0x0563, B:88:0x01f9, B:91:0x0203, B:94:0x020d, B:97:0x0217, B:51:0x0121, B:65:0x0165, B:66:0x0167, B:81:0x01c2, B:84:0x01d1, B:68:0x016c, B:69:0x0174, B:70:0x017c, B:71:0x0182, B:72:0x018a, B:73:0x0192, B:74:0x0199, B:75:0x01a0, B:76:0x01a7, B:77:0x01ae, B:78:0x01b4, B:79:0x01ba, B:60:0x0145, B:61:0x014c, B:62:0x0153, B:63:0x0159, B:64:0x015f, B:26:0x008c, B:32:0x00a7, B:35:0x00b2, B:38:0x00c4, B:37:0x00be, B:10:0x003f), top: B:291:0x000e }] */
    /* JADX WARN: Code duplicated, block: B:74:0x0199 A[Catch: Exception -> 0x0570, TryCatch #0 {Exception -> 0x0570, blocks: (B:3:0x000e, B:7:0x001f, B:9:0x003c, B:13:0x004e, B:18:0x005e, B:21:0x0069, B:24:0x0076, B:23:0x0071, B:39:0x00e4, B:41:0x00f9, B:43:0x0103, B:50:0x0115, B:85:0x01dc, B:100:0x0220, B:102:0x0239, B:104:0x023d, B:106:0x0241, B:108:0x0245, B:114:0x024f, B:115:0x0266, B:117:0x026a, B:119:0x026e, B:121:0x0272, B:123:0x0276, B:130:0x0282, B:135:0x02a0, B:136:0x02b7, B:138:0x02bb, B:140:0x02bf, B:142:0x02c3, B:144:0x02c7, B:151:0x02d3, B:155:0x02f0, B:156:0x0307, B:158:0x030b, B:160:0x030f, B:162:0x0313, B:164:0x0317, B:171:0x0323, B:176:0x0341, B:178:0x035a, B:184:0x0364, B:186:0x037d, B:192:0x0387, B:194:0x03a0, B:200:0x03aa, B:202:0x03c3, B:207:0x03cc, B:209:0x03e5, B:211:0x03e9, B:213:0x03ed, B:215:0x03f3, B:217:0x03fb, B:218:0x040c, B:220:0x041f, B:228:0x042c, B:229:0x042f, B:230:0x0439, B:238:0x0446, B:239:0x0449, B:240:0x0453, B:242:0x0465, B:244:0x047a, B:245:0x0491, B:251:0x04a8, B:252:0x04ab, B:254:0x04bd, B:255:0x04c0, B:258:0x04d1, B:259:0x04d7, B:261:0x04db, B:263:0x04e3, B:265:0x04eb, B:267:0x04f3, B:268:0x04f7, B:269:0x04fd, B:270:0x0503, B:272:0x050a, B:274:0x0514, B:275:0x0519, B:278:0x052d, B:279:0x0533, B:280:0x0538, B:282:0x054a, B:283:0x054f, B:285:0x055e, B:286:0x0563, B:88:0x01f9, B:91:0x0203, B:94:0x020d, B:97:0x0217, B:51:0x0121, B:65:0x0165, B:66:0x0167, B:81:0x01c2, B:84:0x01d1, B:68:0x016c, B:69:0x0174, B:70:0x017c, B:71:0x0182, B:72:0x018a, B:73:0x0192, B:74:0x0199, B:75:0x01a0, B:76:0x01a7, B:77:0x01ae, B:78:0x01b4, B:79:0x01ba, B:60:0x0145, B:61:0x014c, B:62:0x0153, B:63:0x0159, B:64:0x015f, B:26:0x008c, B:32:0x00a7, B:35:0x00b2, B:38:0x00c4, B:37:0x00be, B:10:0x003f), top: B:291:0x000e }] */
    /* JADX WARN: Code duplicated, block: B:75:0x01a0 A[Catch: Exception -> 0x0570, TryCatch #0 {Exception -> 0x0570, blocks: (B:3:0x000e, B:7:0x001f, B:9:0x003c, B:13:0x004e, B:18:0x005e, B:21:0x0069, B:24:0x0076, B:23:0x0071, B:39:0x00e4, B:41:0x00f9, B:43:0x0103, B:50:0x0115, B:85:0x01dc, B:100:0x0220, B:102:0x0239, B:104:0x023d, B:106:0x0241, B:108:0x0245, B:114:0x024f, B:115:0x0266, B:117:0x026a, B:119:0x026e, B:121:0x0272, B:123:0x0276, B:130:0x0282, B:135:0x02a0, B:136:0x02b7, B:138:0x02bb, B:140:0x02bf, B:142:0x02c3, B:144:0x02c7, B:151:0x02d3, B:155:0x02f0, B:156:0x0307, B:158:0x030b, B:160:0x030f, B:162:0x0313, B:164:0x0317, B:171:0x0323, B:176:0x0341, B:178:0x035a, B:184:0x0364, B:186:0x037d, B:192:0x0387, B:194:0x03a0, B:200:0x03aa, B:202:0x03c3, B:207:0x03cc, B:209:0x03e5, B:211:0x03e9, B:213:0x03ed, B:215:0x03f3, B:217:0x03fb, B:218:0x040c, B:220:0x041f, B:228:0x042c, B:229:0x042f, B:230:0x0439, B:238:0x0446, B:239:0x0449, B:240:0x0453, B:242:0x0465, B:244:0x047a, B:245:0x0491, B:251:0x04a8, B:252:0x04ab, B:254:0x04bd, B:255:0x04c0, B:258:0x04d1, B:259:0x04d7, B:261:0x04db, B:263:0x04e3, B:265:0x04eb, B:267:0x04f3, B:268:0x04f7, B:269:0x04fd, B:270:0x0503, B:272:0x050a, B:274:0x0514, B:275:0x0519, B:278:0x052d, B:279:0x0533, B:280:0x0538, B:282:0x054a, B:283:0x054f, B:285:0x055e, B:286:0x0563, B:88:0x01f9, B:91:0x0203, B:94:0x020d, B:97:0x0217, B:51:0x0121, B:65:0x0165, B:66:0x0167, B:81:0x01c2, B:84:0x01d1, B:68:0x016c, B:69:0x0174, B:70:0x017c, B:71:0x0182, B:72:0x018a, B:73:0x0192, B:74:0x0199, B:75:0x01a0, B:76:0x01a7, B:77:0x01ae, B:78:0x01b4, B:79:0x01ba, B:60:0x0145, B:61:0x014c, B:62:0x0153, B:63:0x0159, B:64:0x015f, B:26:0x008c, B:32:0x00a7, B:35:0x00b2, B:38:0x00c4, B:37:0x00be, B:10:0x003f), top: B:291:0x000e }] */
    /* JADX WARN: Code duplicated, block: B:76:0x01a7 A[Catch: Exception -> 0x0570, TryCatch #0 {Exception -> 0x0570, blocks: (B:3:0x000e, B:7:0x001f, B:9:0x003c, B:13:0x004e, B:18:0x005e, B:21:0x0069, B:24:0x0076, B:23:0x0071, B:39:0x00e4, B:41:0x00f9, B:43:0x0103, B:50:0x0115, B:85:0x01dc, B:100:0x0220, B:102:0x0239, B:104:0x023d, B:106:0x0241, B:108:0x0245, B:114:0x024f, B:115:0x0266, B:117:0x026a, B:119:0x026e, B:121:0x0272, B:123:0x0276, B:130:0x0282, B:135:0x02a0, B:136:0x02b7, B:138:0x02bb, B:140:0x02bf, B:142:0x02c3, B:144:0x02c7, B:151:0x02d3, B:155:0x02f0, B:156:0x0307, B:158:0x030b, B:160:0x030f, B:162:0x0313, B:164:0x0317, B:171:0x0323, B:176:0x0341, B:178:0x035a, B:184:0x0364, B:186:0x037d, B:192:0x0387, B:194:0x03a0, B:200:0x03aa, B:202:0x03c3, B:207:0x03cc, B:209:0x03e5, B:211:0x03e9, B:213:0x03ed, B:215:0x03f3, B:217:0x03fb, B:218:0x040c, B:220:0x041f, B:228:0x042c, B:229:0x042f, B:230:0x0439, B:238:0x0446, B:239:0x0449, B:240:0x0453, B:242:0x0465, B:244:0x047a, B:245:0x0491, B:251:0x04a8, B:252:0x04ab, B:254:0x04bd, B:255:0x04c0, B:258:0x04d1, B:259:0x04d7, B:261:0x04db, B:263:0x04e3, B:265:0x04eb, B:267:0x04f3, B:268:0x04f7, B:269:0x04fd, B:270:0x0503, B:272:0x050a, B:274:0x0514, B:275:0x0519, B:278:0x052d, B:279:0x0533, B:280:0x0538, B:282:0x054a, B:283:0x054f, B:285:0x055e, B:286:0x0563, B:88:0x01f9, B:91:0x0203, B:94:0x020d, B:97:0x0217, B:51:0x0121, B:65:0x0165, B:66:0x0167, B:81:0x01c2, B:84:0x01d1, B:68:0x016c, B:69:0x0174, B:70:0x017c, B:71:0x0182, B:72:0x018a, B:73:0x0192, B:74:0x0199, B:75:0x01a0, B:76:0x01a7, B:77:0x01ae, B:78:0x01b4, B:79:0x01ba, B:60:0x0145, B:61:0x014c, B:62:0x0153, B:63:0x0159, B:64:0x015f, B:26:0x008c, B:32:0x00a7, B:35:0x00b2, B:38:0x00c4, B:37:0x00be, B:10:0x003f), top: B:291:0x000e }] */
    /* JADX WARN: Code duplicated, block: B:77:0x01ae A[Catch: Exception -> 0x0570, TryCatch #0 {Exception -> 0x0570, blocks: (B:3:0x000e, B:7:0x001f, B:9:0x003c, B:13:0x004e, B:18:0x005e, B:21:0x0069, B:24:0x0076, B:23:0x0071, B:39:0x00e4, B:41:0x00f9, B:43:0x0103, B:50:0x0115, B:85:0x01dc, B:100:0x0220, B:102:0x0239, B:104:0x023d, B:106:0x0241, B:108:0x0245, B:114:0x024f, B:115:0x0266, B:117:0x026a, B:119:0x026e, B:121:0x0272, B:123:0x0276, B:130:0x0282, B:135:0x02a0, B:136:0x02b7, B:138:0x02bb, B:140:0x02bf, B:142:0x02c3, B:144:0x02c7, B:151:0x02d3, B:155:0x02f0, B:156:0x0307, B:158:0x030b, B:160:0x030f, B:162:0x0313, B:164:0x0317, B:171:0x0323, B:176:0x0341, B:178:0x035a, B:184:0x0364, B:186:0x037d, B:192:0x0387, B:194:0x03a0, B:200:0x03aa, B:202:0x03c3, B:207:0x03cc, B:209:0x03e5, B:211:0x03e9, B:213:0x03ed, B:215:0x03f3, B:217:0x03fb, B:218:0x040c, B:220:0x041f, B:228:0x042c, B:229:0x042f, B:230:0x0439, B:238:0x0446, B:239:0x0449, B:240:0x0453, B:242:0x0465, B:244:0x047a, B:245:0x0491, B:251:0x04a8, B:252:0x04ab, B:254:0x04bd, B:255:0x04c0, B:258:0x04d1, B:259:0x04d7, B:261:0x04db, B:263:0x04e3, B:265:0x04eb, B:267:0x04f3, B:268:0x04f7, B:269:0x04fd, B:270:0x0503, B:272:0x050a, B:274:0x0514, B:275:0x0519, B:278:0x052d, B:279:0x0533, B:280:0x0538, B:282:0x054a, B:283:0x054f, B:285:0x055e, B:286:0x0563, B:88:0x01f9, B:91:0x0203, B:94:0x020d, B:97:0x0217, B:51:0x0121, B:65:0x0165, B:66:0x0167, B:81:0x01c2, B:84:0x01d1, B:68:0x016c, B:69:0x0174, B:70:0x017c, B:71:0x0182, B:72:0x018a, B:73:0x0192, B:74:0x0199, B:75:0x01a0, B:76:0x01a7, B:77:0x01ae, B:78:0x01b4, B:79:0x01ba, B:60:0x0145, B:61:0x014c, B:62:0x0153, B:63:0x0159, B:64:0x015f, B:26:0x008c, B:32:0x00a7, B:35:0x00b2, B:38:0x00c4, B:37:0x00be, B:10:0x003f), top: B:291:0x000e }] */
    /* JADX WARN: Code duplicated, block: B:78:0x01b4 A[Catch: Exception -> 0x0570, TryCatch #0 {Exception -> 0x0570, blocks: (B:3:0x000e, B:7:0x001f, B:9:0x003c, B:13:0x004e, B:18:0x005e, B:21:0x0069, B:24:0x0076, B:23:0x0071, B:39:0x00e4, B:41:0x00f9, B:43:0x0103, B:50:0x0115, B:85:0x01dc, B:100:0x0220, B:102:0x0239, B:104:0x023d, B:106:0x0241, B:108:0x0245, B:114:0x024f, B:115:0x0266, B:117:0x026a, B:119:0x026e, B:121:0x0272, B:123:0x0276, B:130:0x0282, B:135:0x02a0, B:136:0x02b7, B:138:0x02bb, B:140:0x02bf, B:142:0x02c3, B:144:0x02c7, B:151:0x02d3, B:155:0x02f0, B:156:0x0307, B:158:0x030b, B:160:0x030f, B:162:0x0313, B:164:0x0317, B:171:0x0323, B:176:0x0341, B:178:0x035a, B:184:0x0364, B:186:0x037d, B:192:0x0387, B:194:0x03a0, B:200:0x03aa, B:202:0x03c3, B:207:0x03cc, B:209:0x03e5, B:211:0x03e9, B:213:0x03ed, B:215:0x03f3, B:217:0x03fb, B:218:0x040c, B:220:0x041f, B:228:0x042c, B:229:0x042f, B:230:0x0439, B:238:0x0446, B:239:0x0449, B:240:0x0453, B:242:0x0465, B:244:0x047a, B:245:0x0491, B:251:0x04a8, B:252:0x04ab, B:254:0x04bd, B:255:0x04c0, B:258:0x04d1, B:259:0x04d7, B:261:0x04db, B:263:0x04e3, B:265:0x04eb, B:267:0x04f3, B:268:0x04f7, B:269:0x04fd, B:270:0x0503, B:272:0x050a, B:274:0x0514, B:275:0x0519, B:278:0x052d, B:279:0x0533, B:280:0x0538, B:282:0x054a, B:283:0x054f, B:285:0x055e, B:286:0x0563, B:88:0x01f9, B:91:0x0203, B:94:0x020d, B:97:0x0217, B:51:0x0121, B:65:0x0165, B:66:0x0167, B:81:0x01c2, B:84:0x01d1, B:68:0x016c, B:69:0x0174, B:70:0x017c, B:71:0x0182, B:72:0x018a, B:73:0x0192, B:74:0x0199, B:75:0x01a0, B:76:0x01a7, B:77:0x01ae, B:78:0x01b4, B:79:0x01ba, B:60:0x0145, B:61:0x014c, B:62:0x0153, B:63:0x0159, B:64:0x015f, B:26:0x008c, B:32:0x00a7, B:35:0x00b2, B:38:0x00c4, B:37:0x00be, B:10:0x003f), top: B:291:0x000e }] */
    /* JADX WARN: Code duplicated, block: B:79:0x01ba A[Catch: Exception -> 0x0570, TryCatch #0 {Exception -> 0x0570, blocks: (B:3:0x000e, B:7:0x001f, B:9:0x003c, B:13:0x004e, B:18:0x005e, B:21:0x0069, B:24:0x0076, B:23:0x0071, B:39:0x00e4, B:41:0x00f9, B:43:0x0103, B:50:0x0115, B:85:0x01dc, B:100:0x0220, B:102:0x0239, B:104:0x023d, B:106:0x0241, B:108:0x0245, B:114:0x024f, B:115:0x0266, B:117:0x026a, B:119:0x026e, B:121:0x0272, B:123:0x0276, B:130:0x0282, B:135:0x02a0, B:136:0x02b7, B:138:0x02bb, B:140:0x02bf, B:142:0x02c3, B:144:0x02c7, B:151:0x02d3, B:155:0x02f0, B:156:0x0307, B:158:0x030b, B:160:0x030f, B:162:0x0313, B:164:0x0317, B:171:0x0323, B:176:0x0341, B:178:0x035a, B:184:0x0364, B:186:0x037d, B:192:0x0387, B:194:0x03a0, B:200:0x03aa, B:202:0x03c3, B:207:0x03cc, B:209:0x03e5, B:211:0x03e9, B:213:0x03ed, B:215:0x03f3, B:217:0x03fb, B:218:0x040c, B:220:0x041f, B:228:0x042c, B:229:0x042f, B:230:0x0439, B:238:0x0446, B:239:0x0449, B:240:0x0453, B:242:0x0465, B:244:0x047a, B:245:0x0491, B:251:0x04a8, B:252:0x04ab, B:254:0x04bd, B:255:0x04c0, B:258:0x04d1, B:259:0x04d7, B:261:0x04db, B:263:0x04e3, B:265:0x04eb, B:267:0x04f3, B:268:0x04f7, B:269:0x04fd, B:270:0x0503, B:272:0x050a, B:274:0x0514, B:275:0x0519, B:278:0x052d, B:279:0x0533, B:280:0x0538, B:282:0x054a, B:283:0x054f, B:285:0x055e, B:286:0x0563, B:88:0x01f9, B:91:0x0203, B:94:0x020d, B:97:0x0217, B:51:0x0121, B:65:0x0165, B:66:0x0167, B:81:0x01c2, B:84:0x01d1, B:68:0x016c, B:69:0x0174, B:70:0x017c, B:71:0x0182, B:72:0x018a, B:73:0x0192, B:74:0x0199, B:75:0x01a0, B:76:0x01a7, B:77:0x01ae, B:78:0x01b4, B:79:0x01ba, B:60:0x0145, B:61:0x014c, B:62:0x0153, B:63:0x0159, B:64:0x015f, B:26:0x008c, B:32:0x00a7, B:35:0x00b2, B:38:0x00c4, B:37:0x00be, B:10:0x003f), top: B:291:0x000e }] */
    /* JADX WARN: Code duplicated, block: B:81:0x01c2 A[Catch: Exception -> 0x0570, TryCatch #0 {Exception -> 0x0570, blocks: (B:3:0x000e, B:7:0x001f, B:9:0x003c, B:13:0x004e, B:18:0x005e, B:21:0x0069, B:24:0x0076, B:23:0x0071, B:39:0x00e4, B:41:0x00f9, B:43:0x0103, B:50:0x0115, B:85:0x01dc, B:100:0x0220, B:102:0x0239, B:104:0x023d, B:106:0x0241, B:108:0x0245, B:114:0x024f, B:115:0x0266, B:117:0x026a, B:119:0x026e, B:121:0x0272, B:123:0x0276, B:130:0x0282, B:135:0x02a0, B:136:0x02b7, B:138:0x02bb, B:140:0x02bf, B:142:0x02c3, B:144:0x02c7, B:151:0x02d3, B:155:0x02f0, B:156:0x0307, B:158:0x030b, B:160:0x030f, B:162:0x0313, B:164:0x0317, B:171:0x0323, B:176:0x0341, B:178:0x035a, B:184:0x0364, B:186:0x037d, B:192:0x0387, B:194:0x03a0, B:200:0x03aa, B:202:0x03c3, B:207:0x03cc, B:209:0x03e5, B:211:0x03e9, B:213:0x03ed, B:215:0x03f3, B:217:0x03fb, B:218:0x040c, B:220:0x041f, B:228:0x042c, B:229:0x042f, B:230:0x0439, B:238:0x0446, B:239:0x0449, B:240:0x0453, B:242:0x0465, B:244:0x047a, B:245:0x0491, B:251:0x04a8, B:252:0x04ab, B:254:0x04bd, B:255:0x04c0, B:258:0x04d1, B:259:0x04d7, B:261:0x04db, B:263:0x04e3, B:265:0x04eb, B:267:0x04f3, B:268:0x04f7, B:269:0x04fd, B:270:0x0503, B:272:0x050a, B:274:0x0514, B:275:0x0519, B:278:0x052d, B:279:0x0533, B:280:0x0538, B:282:0x054a, B:283:0x054f, B:285:0x055e, B:286:0x0563, B:88:0x01f9, B:91:0x0203, B:94:0x020d, B:97:0x0217, B:51:0x0121, B:65:0x0165, B:66:0x0167, B:81:0x01c2, B:84:0x01d1, B:68:0x016c, B:69:0x0174, B:70:0x017c, B:71:0x0182, B:72:0x018a, B:73:0x0192, B:74:0x0199, B:75:0x01a0, B:76:0x01a7, B:77:0x01ae, B:78:0x01b4, B:79:0x01ba, B:60:0x0145, B:61:0x014c, B:62:0x0153, B:63:0x0159, B:64:0x015f, B:26:0x008c, B:32:0x00a7, B:35:0x00b2, B:38:0x00c4, B:37:0x00be, B:10:0x003f), top: B:291:0x000e }] */
    /* JADX WARN: Code duplicated, block: B:84:0x01d1 A[Catch: Exception -> 0x0570, TryCatch #0 {Exception -> 0x0570, blocks: (B:3:0x000e, B:7:0x001f, B:9:0x003c, B:13:0x004e, B:18:0x005e, B:21:0x0069, B:24:0x0076, B:23:0x0071, B:39:0x00e4, B:41:0x00f9, B:43:0x0103, B:50:0x0115, B:85:0x01dc, B:100:0x0220, B:102:0x0239, B:104:0x023d, B:106:0x0241, B:108:0x0245, B:114:0x024f, B:115:0x0266, B:117:0x026a, B:119:0x026e, B:121:0x0272, B:123:0x0276, B:130:0x0282, B:135:0x02a0, B:136:0x02b7, B:138:0x02bb, B:140:0x02bf, B:142:0x02c3, B:144:0x02c7, B:151:0x02d3, B:155:0x02f0, B:156:0x0307, B:158:0x030b, B:160:0x030f, B:162:0x0313, B:164:0x0317, B:171:0x0323, B:176:0x0341, B:178:0x035a, B:184:0x0364, B:186:0x037d, B:192:0x0387, B:194:0x03a0, B:200:0x03aa, B:202:0x03c3, B:207:0x03cc, B:209:0x03e5, B:211:0x03e9, B:213:0x03ed, B:215:0x03f3, B:217:0x03fb, B:218:0x040c, B:220:0x041f, B:228:0x042c, B:229:0x042f, B:230:0x0439, B:238:0x0446, B:239:0x0449, B:240:0x0453, B:242:0x0465, B:244:0x047a, B:245:0x0491, B:251:0x04a8, B:252:0x04ab, B:254:0x04bd, B:255:0x04c0, B:258:0x04d1, B:259:0x04d7, B:261:0x04db, B:263:0x04e3, B:265:0x04eb, B:267:0x04f3, B:268:0x04f7, B:269:0x04fd, B:270:0x0503, B:272:0x050a, B:274:0x0514, B:275:0x0519, B:278:0x052d, B:279:0x0533, B:280:0x0538, B:282:0x054a, B:283:0x054f, B:285:0x055e, B:286:0x0563, B:88:0x01f9, B:91:0x0203, B:94:0x020d, B:97:0x0217, B:51:0x0121, B:65:0x0165, B:66:0x0167, B:81:0x01c2, B:84:0x01d1, B:68:0x016c, B:69:0x0174, B:70:0x017c, B:71:0x0182, B:72:0x018a, B:73:0x0192, B:74:0x0199, B:75:0x01a0, B:76:0x01a7, B:77:0x01ae, B:78:0x01b4, B:79:0x01ba, B:60:0x0145, B:61:0x014c, B:62:0x0153, B:63:0x0159, B:64:0x015f, B:26:0x008c, B:32:0x00a7, B:35:0x00b2, B:38:0x00c4, B:37:0x00be, B:10:0x003f), top: B:291:0x000e }] */
    /* JADX WARN: Code duplicated, block: B:87:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:88:0x01f9 A[Catch: Exception -> 0x0570, TryCatch #0 {Exception -> 0x0570, blocks: (B:3:0x000e, B:7:0x001f, B:9:0x003c, B:13:0x004e, B:18:0x005e, B:21:0x0069, B:24:0x0076, B:23:0x0071, B:39:0x00e4, B:41:0x00f9, B:43:0x0103, B:50:0x0115, B:85:0x01dc, B:100:0x0220, B:102:0x0239, B:104:0x023d, B:106:0x0241, B:108:0x0245, B:114:0x024f, B:115:0x0266, B:117:0x026a, B:119:0x026e, B:121:0x0272, B:123:0x0276, B:130:0x0282, B:135:0x02a0, B:136:0x02b7, B:138:0x02bb, B:140:0x02bf, B:142:0x02c3, B:144:0x02c7, B:151:0x02d3, B:155:0x02f0, B:156:0x0307, B:158:0x030b, B:160:0x030f, B:162:0x0313, B:164:0x0317, B:171:0x0323, B:176:0x0341, B:178:0x035a, B:184:0x0364, B:186:0x037d, B:192:0x0387, B:194:0x03a0, B:200:0x03aa, B:202:0x03c3, B:207:0x03cc, B:209:0x03e5, B:211:0x03e9, B:213:0x03ed, B:215:0x03f3, B:217:0x03fb, B:218:0x040c, B:220:0x041f, B:228:0x042c, B:229:0x042f, B:230:0x0439, B:238:0x0446, B:239:0x0449, B:240:0x0453, B:242:0x0465, B:244:0x047a, B:245:0x0491, B:251:0x04a8, B:252:0x04ab, B:254:0x04bd, B:255:0x04c0, B:258:0x04d1, B:259:0x04d7, B:261:0x04db, B:263:0x04e3, B:265:0x04eb, B:267:0x04f3, B:268:0x04f7, B:269:0x04fd, B:270:0x0503, B:272:0x050a, B:274:0x0514, B:275:0x0519, B:278:0x052d, B:279:0x0533, B:280:0x0538, B:282:0x054a, B:283:0x054f, B:285:0x055e, B:286:0x0563, B:88:0x01f9, B:91:0x0203, B:94:0x020d, B:97:0x0217, B:51:0x0121, B:65:0x0165, B:66:0x0167, B:81:0x01c2, B:84:0x01d1, B:68:0x016c, B:69:0x0174, B:70:0x017c, B:71:0x0182, B:72:0x018a, B:73:0x0192, B:74:0x0199, B:75:0x01a0, B:76:0x01a7, B:77:0x01ae, B:78:0x01b4, B:79:0x01ba, B:60:0x0145, B:61:0x014c, B:62:0x0153, B:63:0x0159, B:64:0x015f, B:26:0x008c, B:32:0x00a7, B:35:0x00b2, B:38:0x00c4, B:37:0x00be, B:10:0x003f), top: B:291:0x000e }] */
    /* JADX WARN: Code duplicated, block: B:90:0x0201  */
    /* JADX WARN: Code duplicated, block: B:91:0x0203 A[Catch: Exception -> 0x0570, TryCatch #0 {Exception -> 0x0570, blocks: (B:3:0x000e, B:7:0x001f, B:9:0x003c, B:13:0x004e, B:18:0x005e, B:21:0x0069, B:24:0x0076, B:23:0x0071, B:39:0x00e4, B:41:0x00f9, B:43:0x0103, B:50:0x0115, B:85:0x01dc, B:100:0x0220, B:102:0x0239, B:104:0x023d, B:106:0x0241, B:108:0x0245, B:114:0x024f, B:115:0x0266, B:117:0x026a, B:119:0x026e, B:121:0x0272, B:123:0x0276, B:130:0x0282, B:135:0x02a0, B:136:0x02b7, B:138:0x02bb, B:140:0x02bf, B:142:0x02c3, B:144:0x02c7, B:151:0x02d3, B:155:0x02f0, B:156:0x0307, B:158:0x030b, B:160:0x030f, B:162:0x0313, B:164:0x0317, B:171:0x0323, B:176:0x0341, B:178:0x035a, B:184:0x0364, B:186:0x037d, B:192:0x0387, B:194:0x03a0, B:200:0x03aa, B:202:0x03c3, B:207:0x03cc, B:209:0x03e5, B:211:0x03e9, B:213:0x03ed, B:215:0x03f3, B:217:0x03fb, B:218:0x040c, B:220:0x041f, B:228:0x042c, B:229:0x042f, B:230:0x0439, B:238:0x0446, B:239:0x0449, B:240:0x0453, B:242:0x0465, B:244:0x047a, B:245:0x0491, B:251:0x04a8, B:252:0x04ab, B:254:0x04bd, B:255:0x04c0, B:258:0x04d1, B:259:0x04d7, B:261:0x04db, B:263:0x04e3, B:265:0x04eb, B:267:0x04f3, B:268:0x04f7, B:269:0x04fd, B:270:0x0503, B:272:0x050a, B:274:0x0514, B:275:0x0519, B:278:0x052d, B:279:0x0533, B:280:0x0538, B:282:0x054a, B:283:0x054f, B:285:0x055e, B:286:0x0563, B:88:0x01f9, B:91:0x0203, B:94:0x020d, B:97:0x0217, B:51:0x0121, B:65:0x0165, B:66:0x0167, B:81:0x01c2, B:84:0x01d1, B:68:0x016c, B:69:0x0174, B:70:0x017c, B:71:0x0182, B:72:0x018a, B:73:0x0192, B:74:0x0199, B:75:0x01a0, B:76:0x01a7, B:77:0x01ae, B:78:0x01b4, B:79:0x01ba, B:60:0x0145, B:61:0x014c, B:62:0x0153, B:63:0x0159, B:64:0x015f, B:26:0x008c, B:32:0x00a7, B:35:0x00b2, B:38:0x00c4, B:37:0x00be, B:10:0x003f), top: B:291:0x000e }] */
    /* JADX WARN: Code duplicated, block: B:93:0x020b  */
    /* JADX WARN: Code duplicated, block: B:94:0x020d A[Catch: Exception -> 0x0570, TryCatch #0 {Exception -> 0x0570, blocks: (B:3:0x000e, B:7:0x001f, B:9:0x003c, B:13:0x004e, B:18:0x005e, B:21:0x0069, B:24:0x0076, B:23:0x0071, B:39:0x00e4, B:41:0x00f9, B:43:0x0103, B:50:0x0115, B:85:0x01dc, B:100:0x0220, B:102:0x0239, B:104:0x023d, B:106:0x0241, B:108:0x0245, B:114:0x024f, B:115:0x0266, B:117:0x026a, B:119:0x026e, B:121:0x0272, B:123:0x0276, B:130:0x0282, B:135:0x02a0, B:136:0x02b7, B:138:0x02bb, B:140:0x02bf, B:142:0x02c3, B:144:0x02c7, B:151:0x02d3, B:155:0x02f0, B:156:0x0307, B:158:0x030b, B:160:0x030f, B:162:0x0313, B:164:0x0317, B:171:0x0323, B:176:0x0341, B:178:0x035a, B:184:0x0364, B:186:0x037d, B:192:0x0387, B:194:0x03a0, B:200:0x03aa, B:202:0x03c3, B:207:0x03cc, B:209:0x03e5, B:211:0x03e9, B:213:0x03ed, B:215:0x03f3, B:217:0x03fb, B:218:0x040c, B:220:0x041f, B:228:0x042c, B:229:0x042f, B:230:0x0439, B:238:0x0446, B:239:0x0449, B:240:0x0453, B:242:0x0465, B:244:0x047a, B:245:0x0491, B:251:0x04a8, B:252:0x04ab, B:254:0x04bd, B:255:0x04c0, B:258:0x04d1, B:259:0x04d7, B:261:0x04db, B:263:0x04e3, B:265:0x04eb, B:267:0x04f3, B:268:0x04f7, B:269:0x04fd, B:270:0x0503, B:272:0x050a, B:274:0x0514, B:275:0x0519, B:278:0x052d, B:279:0x0533, B:280:0x0538, B:282:0x054a, B:283:0x054f, B:285:0x055e, B:286:0x0563, B:88:0x01f9, B:91:0x0203, B:94:0x020d, B:97:0x0217, B:51:0x0121, B:65:0x0165, B:66:0x0167, B:81:0x01c2, B:84:0x01d1, B:68:0x016c, B:69:0x0174, B:70:0x017c, B:71:0x0182, B:72:0x018a, B:73:0x0192, B:74:0x0199, B:75:0x01a0, B:76:0x01a7, B:77:0x01ae, B:78:0x01b4, B:79:0x01ba, B:60:0x0145, B:61:0x014c, B:62:0x0153, B:63:0x0159, B:64:0x015f, B:26:0x008c, B:32:0x00a7, B:35:0x00b2, B:38:0x00c4, B:37:0x00be, B:10:0x003f), top: B:291:0x000e }] */
    /* JADX WARN: Code duplicated, block: B:96:0x0215  */
    public void intentToSetup(Intent intent) {
        final boolean z;
        int i;
        int i2;
        int i3;
        int i4;
        SharedPreferences sharedPreferences;
        int i5;
        int i6;
        RadioButton radioButton;
        int i7;
        RadioButton radioButton2;
        final Switch r0;
        final Switch r3;
        int i8;
        Switch r4;
        String string;
        EditText editText;
        TextView textView;
        TextView textView2;
        TextView textView3;
        TextView textView4;
        TextView textView5;
        boolean z2;
        boolean z3;
        Switch r5;
        boolean z4;
        RadioButton radioButton3;
        Switch r10;
        boolean z5;
        Switch r11;
        boolean z6;
        Switch r12;
        boolean z7;
        Switch r13;
        boolean z8;
        RadioButton radioButton4;
        RadioButton radioButton5;
        boolean z9;
        boolean z10;
        RadioButton radioButton6;
        RadioButton radioButton7;
        boolean z11;
        boolean z12;
        RadioButton radioButton8;
        RadioButton radioButton9;
        boolean z13;
        boolean z14;
        boolean z15;
        TimePicker timePicker;
        try {
            Bundle extras = intent.getExtras();
            boolean z16 = extras.getInt(Intents.INTENT_CELSIUS, -1) != 0;
            SharedPreferences sharedPreferences2 = getSharedPreferences("user", 0);
            final boolean z17 = sharedPreferences2.getBoolean(Preferences.KEY_MODEM_DRAGONFLY, false);
            final boolean z18 = sharedPreferences2.getBoolean(Preferences.KEY_MODEM_ECO_DEVICE, false);
            boolean z19 = sharedPreferences2.getBoolean(Preferences.KEY_BLE_DEVICE, false);
            int i9 = z17 ? Control.workTime : extras.getInt(Intents.INTENT_WORK_TIME, 120);
            if (!z18) {
                final RadioButton radioButton10 = (RadioButton) findViewById(R.id.switch_setupWorkUnlimited);
                final RadioButton radioButton11 = (RadioButton) findViewById(R.id.switch_setupWorkTimeLimit);
                if (radioButton10 != null) {
                    radioButton10.setChecked(i9 == 65535);
                    if (radioButton10.isChecked()) {
                        if (!z18) {
                            this.relativeWorkTimeLayout.setVisibility(8);
                            radioButton11.setChecked(false);
                        }
                    } else if (!z18) {
                        this.relativeWorkTimeLayout.setVisibility(0);
                    }
                    radioButton10.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.ddinform.advers.activities.settings.SetupAirActivity$$ExternalSyntheticLambda21
                        @Override // android.widget.CompoundButton.OnCheckedChangeListener
                        public final void onCheckedChanged(CompoundButton compoundButton, boolean z20) {
                            this.f$0.m377x3f646ed3(compoundButton, z20);
                        }
                    });
                    z = z18;
                    i = 120;
                    radioButton10.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.settings.SetupAirActivity$$ExternalSyntheticLambda28
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            this.f$0.m378xcc5185f2(z, radioButton10, radioButton11, z17, view);
                        }
                    });
                    radioButton11.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.settings.SetupAirActivity$$ExternalSyntheticLambda29
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            this.f$0.m379x593e9d11(z, radioButton10, radioButton11, view);
                        }
                    });
                }
                Log.i(TAG, "WORK TIME TO PICKER: " + i9);
                i2 = 10;
                if (z) {
                    timePicker = (TimePicker) findViewById(R.id.picker_setupWorkTime);
                    if (timePicker != null) {
                        timePicker.setIs24HourView(true);
                        if (i9 < 10) {
                            i2 = i9;
                        }
                        if (i2 == 65535) {
                            i2 = i;
                        }
                        timePicker.setHour(i2 / 60);
                        timePicker.setMinute(i2 % 60);
                    }
                } else {
                    this.pickerWorkTimeHours.setOnValueChangedListener(new NumberPicker.OnValueChangeListener() { // from class: com.ddinform.advers.activities.settings.SetupAirActivity$$ExternalSyntheticLambda30
                        @Override // com.shawnlin.numberpicker.NumberPicker.OnValueChangeListener
                        public final void onValueChange(NumberPicker numberPicker, int i10, int i11) {
                            this.f$0.m380xe62bb430(z, numberPicker, i10, i11);
                        }
                    });
                    this.pickerWorkTimeMinutes.setOnValueChangedListener(new NumberPicker.OnValueChangeListener() { // from class: com.ddinform.advers.activities.settings.SetupAirActivity$$ExternalSyntheticLambda31
                        @Override // com.shawnlin.numberpicker.NumberPicker.OnValueChangeListener
                        public final void onValueChange(NumberPicker numberPicker, int i10, int i11) {
                            this.f$0.m381x7318cb4f(z, numberPicker, i10, i11);
                        }
                    });
                    i3 = i9 / 60;
                    if (i3 != 0) {
                        this.pickerWorkTimeHours.setValue(1);
                    } else if (i3 != 1) {
                        this.pickerWorkTimeHours.setValue(2);
                    } else if (i3 != 2) {
                        this.pickerWorkTimeHours.setValue(3);
                    } else if (i3 != 3) {
                        this.pickerWorkTimeHours.setValue(4);
                    } else if (i3 != 4) {
                        this.pickerWorkTimeHours.setValue(5);
                    }
                    switch (i9 % 60) {
                        case 0:
                            i4 = 1;
                            this.pickerWorkTimeMinutes.setValue(1);
                            break;
                        case 5:
                            this.pickerWorkTimeMinutes.setValue(2);
                            i4 = 1;
                            break;
                        case 10:
                            this.pickerWorkTimeMinutes.setValue(3);
                            i4 = 1;
                            break;
                        case 15:
                            this.pickerWorkTimeMinutes.setValue(4);
                            i4 = 1;
                            break;
                        case 20:
                            this.pickerWorkTimeMinutes.setValue(5);
                            i4 = 1;
                            break;
                        case 25:
                            this.pickerWorkTimeMinutes.setValue(6);
                            i4 = 1;
                            break;
                        case 30:
                            this.pickerWorkTimeMinutes.setValue(7);
                            i4 = 1;
                            break;
                        case 35:
                            this.pickerWorkTimeMinutes.setValue(8);
                            i4 = 1;
                            break;
                        case 40:
                            this.pickerWorkTimeMinutes.setValue(9);
                            i4 = 1;
                            break;
                        case 45:
                            this.pickerWorkTimeMinutes.setValue(10);
                            i4 = 1;
                            break;
                        case 50:
                            this.pickerWorkTimeMinutes.setValue(11);
                            i4 = 1;
                            break;
                        case ConstraintLayout.LayoutParams.Table.LAYOUT_GONE_MARGIN_BASELINE /* 55 */:
                            this.pickerWorkTimeMinutes.setValue(12);
                            i4 = 1;
                            break;
                        default:
                            i4 = 1;
                            break;
                    }
                    if (i9 < 10) {
                        this.pickerWorkTimeHours.setValue(i4);
                        this.pickerWorkTimeMinutes.setValue(3);
                    }
                    if (i9 == 65535) {
                        this.pickerWorkTimeHours.setValue(3);
                        this.pickerWorkTimeMinutes.setValue(1);
                    }
                }
                String string2 = getSharedPreferences(Terminal.APP_PREFERENCES, 0).getString(Preferences.KEY_SELECTED_DEVICE, Control.globalSelectedIdDevice);
                sharedPreferences = getSharedPreferences(string2, 0);
                i5 = 1;
                if (sharedPreferences.getInt(Preferences.KEY_WORK_BY_HEATER, 0) != 1) {
                    if (sharedPreferences.getInt(Preferences.KEY_WORK_BY_PANEL, 0) == 1) {
                        i5 = 2;
                    } else if (sharedPreferences.getInt(Preferences.KEY_WORK_BY_OUTSIDE, 0) == 1) {
                        i5 = 3;
                    } else if (sharedPreferences.getInt(Preferences.KEY_WORK_BY_POWER, 0) == 1 && sharedPreferences.getInt(Preferences.KEY_WORK_BY_DRAGONFLY_SELECTED_SENSOR, 0) == 1) {
                        i5 = 5;
                    } else {
                        i5 = 4;
                    }
                }
                i6 = extras.getInt("AIR_MODE", i5);
                Log.i(TAG, "SETUP_AIR_MODE: " + i6);
                radioButton = this.radioButtonSetupWorkByPower;
                if (radioButton != null && this.radioButtonSetupWorkByDragonflySelectedSensor != null && this.radioButtonSetupWorkByHeater != null && this.radioButtonSetupWorkByPanel != null && this.radioButtonSetupWorkByOutside != null) {
                    if (i6 == 4) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    radioButton.setChecked(z15);
                    this.radioButtonSetupWorkByPower.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.ddinform.advers.activities.settings.SetupAirActivity$$ExternalSyntheticLambda32
                        @Override // android.widget.CompoundButton.OnCheckedChangeListener
                        public final void onCheckedChanged(CompoundButton compoundButton, boolean z20) {
                            this.f$0.m382x5e26e(compoundButton, z20);
                        }
                    });
                    this.radioButtonSetupWorkByPower.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.settings.SetupAirActivity$$ExternalSyntheticLambda34
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            this.f$0.m383x8cf2f98d(z17, z, view);
                        }
                    });
                }
                if (this.radioButtonSetupWorkByPower != null && (radioButton8 = this.radioButtonSetupWorkByDragonflySelectedSensor) != null && (radioButton9 = this.radioButtonSetupWorkByHeater) != null && this.radioButtonSetupWorkByPanel != null && this.radioButtonSetupWorkByOutside != null) {
                    if (z17) {
                        if (i6 == 5) {
                            z14 = true;
                        } else {
                            z14 = false;
                        }
                        radioButton8.setChecked(z14);
                        this.radioButtonSetupWorkByDragonflySelectedSensor.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.ddinform.advers.activities.settings.SetupAirActivity$$ExternalSyntheticLambda35
                            @Override // android.widget.CompoundButton.OnCheckedChangeListener
                            public final void onCheckedChanged(CompoundButton compoundButton, boolean z20) {
                                this.f$0.m384x19e010ac(compoundButton, z20);
                            }
                        });
                        this.radioButtonSetupWorkByDragonflySelectedSensor.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.settings.SetupAirActivity$$ExternalSyntheticLambda65
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                this.f$0.m385xa6cd27cb(z, view);
                            }
                        });
                    } else {
                        if (i6 == 1) {
                            z13 = true;
                        } else {
                            z13 = false;
                        }
                        radioButton9.setChecked(z13);
                        this.radioButtonSetupWorkByHeater.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.ddinform.advers.activities.settings.SetupAirActivity$$ExternalSyntheticLambda66
                            @Override // android.widget.CompoundButton.OnCheckedChangeListener
                            public final void onCheckedChanged(CompoundButton compoundButton, boolean z20) {
                                this.f$0.m386xc32d2475(compoundButton, z20);
                            }
                        });
                        this.radioButtonSetupWorkByHeater.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.settings.SetupAirActivity$$ExternalSyntheticLambda1
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                this.f$0.m387x501a3b94(z, view);
                            }
                        });
                    }
                }
                if (this.radioButtonSetupWorkByPower != null && (radioButton6 = this.radioButtonSetupWorkByDragonflySelectedSensor) != null && this.radioButtonSetupWorkByHeater != null && (radioButton7 = this.radioButtonSetupWorkByPanel) != null && this.radioButtonSetupWorkByOutside != null) {
                    if (z17) {
                        if (i6 == 5) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        radioButton6.setChecked(z12);
                        this.radioButtonSetupWorkByDragonflySelectedSensor.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.ddinform.advers.activities.settings.SetupAirActivity$$ExternalSyntheticLambda2
                            @Override // android.widget.CompoundButton.OnCheckedChangeListener
                            public final void onCheckedChanged(CompoundButton compoundButton, boolean z20) {
                                this.f$0.m388xdd0752b3(compoundButton, z20);
                            }
                        });
                        this.radioButtonSetupWorkByDragonflySelectedSensor.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.settings.SetupAirActivity$$ExternalSyntheticLambda3
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                this.f$0.m389x69f469d2(z, view);
                            }
                        });
                    } else {
                        if (i6 == 2) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        radioButton7.setChecked(z11);
                        this.radioButtonSetupWorkByPanel.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.ddinform.advers.activities.settings.SetupAirActivity$$ExternalSyntheticLambda4
                            @Override // android.widget.CompoundButton.OnCheckedChangeListener
                            public final void onCheckedChanged(CompoundButton compoundButton, boolean z20) {
                                this.f$0.m390xf6e180f1(compoundButton, z20);
                            }
                        });
                        this.radioButtonSetupWorkByPanel.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.settings.SetupAirActivity$$ExternalSyntheticLambda5
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                this.f$0.m391x83ce9810(z, view);
                            }
                        });
                    }
                }
                if (this.radioButtonSetupWorkByPower != null && (radioButton4 = this.radioButtonSetupWorkByDragonflySelectedSensor) != null && this.radioButtonSetupWorkByHeater != null && this.radioButtonSetupWorkByPanel != null && (radioButton5 = this.radioButtonSetupWorkByOutside) != null) {
                    if (z17) {
                        if (i6 == 5) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        radioButton4.setChecked(z10);
                        this.radioButtonSetupWorkByDragonflySelectedSensor.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.ddinform.advers.activities.settings.SetupAirActivity$$ExternalSyntheticLambda6
                            @Override // android.widget.CompoundButton.OnCheckedChangeListener
                            public final void onCheckedChanged(CompoundButton compoundButton, boolean z20) {
                                this.f$0.m392x10bbaf2f(compoundButton, z20);
                            }
                        });
                        this.radioButtonSetupWorkByDragonflySelectedSensor.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.settings.SetupAirActivity$$ExternalSyntheticLambda7
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                this.f$0.m393x9da8c64e(z, view);
                            }
                        });
                    } else {
                        if (i6 == 3) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        radioButton5.setChecked(z9);
                        this.radioButtonSetupWorkByOutside.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.ddinform.advers.activities.settings.SetupAirActivity$$ExternalSyntheticLambda8
                            @Override // android.widget.CompoundButton.OnCheckedChangeListener
                            public final void onCheckedChanged(CompoundButton compoundButton, boolean z20) {
                                this.f$0.m394x2a95dd6d(compoundButton, z20);
                            }
                        });
                        this.radioButtonSetupWorkByOutside.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.settings.SetupAirActivity$$ExternalSyntheticLambda10
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                this.f$0.m395xb782f48c(z, view);
                            }
                        });
                    }
                }
                if (z && (r13 = this.switch_setupWorkByHeater) != null) {
                    if (i6 == 1) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    r13.setChecked(z8);
                    this.switch_setupWorkByHeater.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.ddinform.advers.activities.settings.SetupAirActivity$$ExternalSyntheticLambda12
                        @Override // android.widget.CompoundButton.OnCheckedChangeListener
                        public final void onCheckedChanged(CompoundButton compoundButton, boolean z20) {
                            this.f$0.m396xd3e2f136(compoundButton, z20);
                        }
                    });
                    this.switch_setupWorkByHeater.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.settings.SetupAirActivity$$ExternalSyntheticLambda13
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            this.f$0.m397x60d00855(z, view);
                        }
                    });
                }
                if (z && (r12 = this.switch_setupWorkByPower) != null) {
                    if (i6 == 4) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    r12.setChecked(z7);
                    this.switch_setupWorkByPower.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.ddinform.advers.activities.settings.SetupAirActivity$$ExternalSyntheticLambda14
                        @Override // android.widget.CompoundButton.OnCheckedChangeListener
                        public final void onCheckedChanged(CompoundButton compoundButton, boolean z20) {
                            this.f$0.m398xedbd1f74(compoundButton, z20);
                        }
                    });
                    this.switch_setupWorkByPower.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.settings.SetupAirActivity$$ExternalSyntheticLambda15
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            this.f$0.m399x7aaa3693(z, view);
                        }
                    });
                }
                if (z && (r11 = this.switch_setupWorkByOutside) != null) {
                    if (i6 == 3) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    r11.setChecked(z6);
                    this.switch_setupWorkByOutside.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.ddinform.advers.activities.settings.SetupAirActivity$$ExternalSyntheticLambda16
                        @Override // android.widget.CompoundButton.OnCheckedChangeListener
                        public final void onCheckedChanged(CompoundButton compoundButton, boolean z20) {
                            this.f$0.m400x7974db2(compoundButton, z20);
                        }
                    });
                    this.switch_setupWorkByOutside.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.settings.SetupAirActivity$$ExternalSyntheticLambda17
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            Control.isSettingsChanged = true;
                        }
                    });
                }
                if (z && (r10 = this.switch_setupWorkByPanel) != null) {
                    if (i6 == 2) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    r10.setChecked(z5);
                    this.switch_setupWorkByPanel.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.ddinform.advers.activities.settings.SetupAirActivity$$ExternalSyntheticLambda18
                        @Override // android.widget.CompoundButton.OnCheckedChangeListener
                        public final void onCheckedChanged(CompoundButton compoundButton, boolean z20) {
                            this.f$0.m401x21717bf0(compoundButton, z20);
                        }
                    });
                    this.switch_setupWorkByPanel.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.settings.SetupAirActivity$$ExternalSyntheticLambda19
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            Control.isSettingsChanged = true;
                        }
                    });
                }
                if (z17 && (radioButton3 = this.radioButtonSetupWorkByPower) != null && this.radioButtonSetupWorkByDragonflySelectedSensor != null && !radioButton3.isChecked() && !this.radioButtonSetupWorkByDragonflySelectedSensor.isChecked()) {
                    this.radioButtonSetupWorkByPower.setChecked(true);
                    this.radioButtonSetupWorkByDragonflySelectedSensor.setChecked(false);
                    Log.i(TAG, "POWER IS DEFAULT...");
                }
                i7 = extras.getInt(Intents.INTENT_VENT_IN_STANDBY, getSharedPreferences(string2, 0).getInt(Preferences.KEY_VENT_IN_STANDBY, 0));
                if (z && (r5 = this.switch_setupVentilationOnStandby) != null) {
                    if (i7 != -1) {
                        if (i7 == 1) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        r5.setChecked(z4);
                    }
                    this.switch_setupVentilationOnStandby.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.settings.SetupAirActivity$$ExternalSyntheticLambda20
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            this.f$0.m402x3b4baa2e(z, view);
                        }
                    });
                }
                radioButton2 = this.radioButtonSetupVentilationOnStandby;
                if (radioButton2 != null) {
                    if (i7 != -1) {
                        if (i7 == 1) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        radioButton2.setChecked(z3);
                    }
                    this.radioButtonSetupVentilationOnStandby.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.settings.SetupAirActivity$$ExternalSyntheticLambda23
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            this.f$0.m403xc838c14d(z, view);
                        }
                    });
                }
                r0 = (Switch) findViewById(R.id.switch_setupSystemCelsius);
                r3 = (Switch) findViewById(R.id.switch_setupSystemFahrenheit);
                if (r0 != null) {
                    r0.setChecked(z16);
                    r0.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.ddinform.advers.activities.settings.SetupAirActivity$$ExternalSyntheticLambda24
                        @Override // android.widget.CompoundButton.OnCheckedChangeListener
                        public final void onCheckedChanged(CompoundButton compoundButton, boolean z20) {
                            SetupAirActivity.lambda$intentToSetup$60(r3, compoundButton, z20);
                        }
                    });
                    r0.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.settings.SetupAirActivity$$ExternalSyntheticLambda25
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            this.f$0.m404x7185d516(z, view);
                        }
                    });
                }
                if (r3 != null) {
                    r3.setChecked(!z16);
                    r3.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.ddinform.advers.activities.settings.SetupAirActivity$$ExternalSyntheticLambda26
                        @Override // android.widget.CompoundButton.OnCheckedChangeListener
                        public final void onCheckedChanged(CompoundButton compoundButton, boolean z20) {
                            SetupAirActivity.lambda$intentToSetup$62(r0, compoundButton, z20);
                        }
                    });
                    r3.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.settings.SetupAirActivity$$ExternalSyntheticLambda27
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            this.f$0.m405x8b600354(z, view);
                        }
                    });
                }
                i8 = extras.getInt(Intents.INTENT_12_HOUR_FORMAT, 0);
                r4 = (Switch) findViewById(R.id.switch_setupSystem12Hour);
                if (r4 != null) {
                    if (i8 == 1) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    r4.setChecked(z2);
                }
                string = extras.getString("NAME_DEVICE", "Planar");
                editText = (EditText) findViewById(R.id.edit_setupDeviceName);
                if (editText != null) {
                    editText.setText(string);
                }
                textView = (TextView) findViewById(R.id.text_setupInfoHeaterId);
                extras.getString(Intents.INTENT_ID_DEVICE, "");
                if (textView != null) {
                    if (z) {
                        textView.setText(Control.globalEcoHeaterSerialNumber);
                    } else if (Control.isPu28Protocol1) {
                        textView.setText(Control.globalBleHeaterSerialNumber);
                    } else if (z19 || !Objects.equals(this.heaterInfoSerialNumber, "----")) {
                        textView.setText(this.heaterInfoSerialNumber);
                    } else if (Objects.equals(Control.globalBleHeaterSerialNumber, "")) {
                        textView.setText("----");
                    } else {
                        textView.setText(Control.globalBleHeaterSerialNumber);
                    }
                }
                if (z17 && (textView5 = (TextView) findViewById(R.id.text_setupInfoDragonflySerialNumber)) != null) {
                    textView5.setText(this.heaterInfoDragonflySerialNumber);
                }
                textView2 = (TextView) findViewById(R.id.text_setupInfoHeaterSv);
                this.versionHeater = extras.getString("VERSION_HEATER", "-.-.-.-");
                if (textView2 != null) {
                    if (z) {
                        textView2.setText(Control.globalVersionHeater);
                    } else {
                        textView2.setText(this.heaterInfoVersionHeater);
                    }
                }
                textView3 = (TextView) findViewById(R.id.text_setupInfoPanelSv);
                this.versionPanel = extras.getString("VERSION_PANEL", "-.-.-.-");
                if (textView3 != null) {
                    textView3.setText(Control.globalVersionPanel);
                }
                textView4 = (TextView) findViewById(R.id.text_setupInfoModemSv);
                extras.getString(Intents.INTENT_VERSION_MODEM, "-.-.-.-");
                if (textView4 != null) {
                    textView4.setText(Control.globalVersionModem);
                }
                viewWorkTime();
                this.typeDevice = extras.getInt(Intents.INTENT_TYPE_DEVICE, 0);
            }
            final Switch r2 = (Switch) findViewById(R.id.switch_setupWorkUnlimited);
            if (r2 != null) {
                r2.setChecked(i9 == 65535);
                if (r2.isChecked()) {
                    if (!z18) {
                        this.relativeWorkTimeLayout.setVisibility(8);
                    }
                } else if (!z18) {
                    this.relativeWorkTimeLayout.setVisibility(0);
                }
                r2.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.ddinform.advers.activities.settings.SetupAirActivity$$ExternalSyntheticLambda64
                    @Override // android.widget.CompoundButton.OnCheckedChangeListener
                    public final void onCheckedChanged(CompoundButton compoundButton, boolean z20) {
                        this.f$0.m375x96175b0a(compoundButton, z20);
                    }
                });
                r2.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.settings.SetupAirActivity$$ExternalSyntheticLambda9
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        this.f$0.m376xb27757b4(z18, r2, z17, view);
                    }
                });
            }
            z = z18;
            i = 120;
            Log.i(TAG, "WORK TIME TO PICKER: " + i9);
            i2 = 10;
            if (z) {
                timePicker = (TimePicker) findViewById(R.id.picker_setupWorkTime);
                if (timePicker != null) {
                    timePicker.setIs24HourView(true);
                    if (i9 < 10) {
                        i2 = i9;
                    }
                    if (i2 == 65535) {
                        i2 = i;
                    }
                    timePicker.setHour(i2 / 60);
                    timePicker.setMinute(i2 % 60);
                }
            } else {
                this.pickerWorkTimeHours.setOnValueChangedListener(new NumberPicker.OnValueChangeListener() { // from class: com.ddinform.advers.activities.settings.SetupAirActivity$$ExternalSyntheticLambda30
                    @Override // com.shawnlin.numberpicker.NumberPicker.OnValueChangeListener
                    public final void onValueChange(NumberPicker numberPicker, int i10, int i11) {
                        this.f$0.m380xe62bb430(z, numberPicker, i10, i11);
                    }
                });
                this.pickerWorkTimeMinutes.setOnValueChangedListener(new NumberPicker.OnValueChangeListener() { // from class: com.ddinform.advers.activities.settings.SetupAirActivity$$ExternalSyntheticLambda31
                    @Override // com.shawnlin.numberpicker.NumberPicker.OnValueChangeListener
                    public final void onValueChange(NumberPicker numberPicker, int i10, int i11) {
                        this.f$0.m381x7318cb4f(z, numberPicker, i10, i11);
                    }
                });
                i3 = i9 / 60;
                if (i3 != 0) {
                    this.pickerWorkTimeHours.setValue(1);
                } else if (i3 != 1) {
                    this.pickerWorkTimeHours.setValue(2);
                } else if (i3 != 2) {
                    this.pickerWorkTimeHours.setValue(3);
                } else if (i3 != 3) {
                    this.pickerWorkTimeHours.setValue(4);
                } else if (i3 != 4) {
                    this.pickerWorkTimeHours.setValue(5);
                }
                switch (i9 % 60) {
                    case 0:
                        i4 = 1;
                        this.pickerWorkTimeMinutes.setValue(1);
                        break;
                    case 5:
                        this.pickerWorkTimeMinutes.setValue(2);
                        i4 = 1;
                        break;
                    case 10:
                        this.pickerWorkTimeMinutes.setValue(3);
                        i4 = 1;
                        break;
                    case 15:
                        this.pickerWorkTimeMinutes.setValue(4);
                        i4 = 1;
                        break;
                    case 20:
                        this.pickerWorkTimeMinutes.setValue(5);
                        i4 = 1;
                        break;
                    case 25:
                        this.pickerWorkTimeMinutes.setValue(6);
                        i4 = 1;
                        break;
                    case 30:
                        this.pickerWorkTimeMinutes.setValue(7);
                        i4 = 1;
                        break;
                    case 35:
                        this.pickerWorkTimeMinutes.setValue(8);
                        i4 = 1;
                        break;
                    case 40:
                        this.pickerWorkTimeMinutes.setValue(9);
                        i4 = 1;
                        break;
                    case 45:
                        this.pickerWorkTimeMinutes.setValue(10);
                        i4 = 1;
                        break;
                    case 50:
                        this.pickerWorkTimeMinutes.setValue(11);
                        i4 = 1;
                        break;
                    case ConstraintLayout.LayoutParams.Table.LAYOUT_GONE_MARGIN_BASELINE /* 55 */:
                        this.pickerWorkTimeMinutes.setValue(12);
                        i4 = 1;
                        break;
                    default:
                        i4 = 1;
                        break;
                }
                if (i9 < 10) {
                    this.pickerWorkTimeHours.setValue(i4);
                    this.pickerWorkTimeMinutes.setValue(3);
                }
                if (i9 == 65535) {
                    this.pickerWorkTimeHours.setValue(3);
                    this.pickerWorkTimeMinutes.setValue(1);
                }
            }
            String string3 = getSharedPreferences(Terminal.APP_PREFERENCES, 0).getString(Preferences.KEY_SELECTED_DEVICE, Control.globalSelectedIdDevice);
            sharedPreferences = getSharedPreferences(string3, 0);
            i5 = 1;
            if (sharedPreferences.getInt(Preferences.KEY_WORK_BY_HEATER, 0) != 1) {
                if (sharedPreferences.getInt(Preferences.KEY_WORK_BY_PANEL, 0) == 1) {
                    i5 = 2;
                } else if (sharedPreferences.getInt(Preferences.KEY_WORK_BY_OUTSIDE, 0) == 1) {
                    i5 = 3;
                } else if (sharedPreferences.getInt(Preferences.KEY_WORK_BY_POWER, 0) == 1) {
                    i5 = 4;
                } else {
                    i5 = 5;
                }
            }
            i6 = extras.getInt("AIR_MODE", i5);
            Log.i(TAG, "SETUP_AIR_MODE: " + i6);
            radioButton = this.radioButtonSetupWorkByPower;
            if (radioButton != null) {
                if (i6 == 4) {
                    z15 = true;
                } else {
                    z15 = false;
                }
                radioButton.setChecked(z15);
                this.radioButtonSetupWorkByPower.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.ddinform.advers.activities.settings.SetupAirActivity$$ExternalSyntheticLambda32
                    @Override // android.widget.CompoundButton.OnCheckedChangeListener
                    public final void onCheckedChanged(CompoundButton compoundButton, boolean z20) {
                        this.f$0.m382x5e26e(compoundButton, z20);
                    }
                });
                this.radioButtonSetupWorkByPower.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.settings.SetupAirActivity$$ExternalSyntheticLambda34
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        this.f$0.m383x8cf2f98d(z17, z, view);
                    }
                });
            }
            if (this.radioButtonSetupWorkByPower != null) {
                if (z17) {
                    if (i6 == 5) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    radioButton8.setChecked(z14);
                    this.radioButtonSetupWorkByDragonflySelectedSensor.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.ddinform.advers.activities.settings.SetupAirActivity$$ExternalSyntheticLambda35
                        @Override // android.widget.CompoundButton.OnCheckedChangeListener
                        public final void onCheckedChanged(CompoundButton compoundButton, boolean z20) {
                            this.f$0.m384x19e010ac(compoundButton, z20);
                        }
                    });
                    this.radioButtonSetupWorkByDragonflySelectedSensor.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.settings.SetupAirActivity$$ExternalSyntheticLambda65
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            this.f$0.m385xa6cd27cb(z, view);
                        }
                    });
                } else {
                    if (i6 == 1) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    radioButton9.setChecked(z13);
                    this.radioButtonSetupWorkByHeater.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.ddinform.advers.activities.settings.SetupAirActivity$$ExternalSyntheticLambda66
                        @Override // android.widget.CompoundButton.OnCheckedChangeListener
                        public final void onCheckedChanged(CompoundButton compoundButton, boolean z20) {
                            this.f$0.m386xc32d2475(compoundButton, z20);
                        }
                    });
                    this.radioButtonSetupWorkByHeater.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.settings.SetupAirActivity$$ExternalSyntheticLambda1
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            this.f$0.m387x501a3b94(z, view);
                        }
                    });
                }
            }
            if (this.radioButtonSetupWorkByPower != null) {
                if (z17) {
                    if (i6 == 5) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    radioButton6.setChecked(z12);
                    this.radioButtonSetupWorkByDragonflySelectedSensor.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.ddinform.advers.activities.settings.SetupAirActivity$$ExternalSyntheticLambda2
                        @Override // android.widget.CompoundButton.OnCheckedChangeListener
                        public final void onCheckedChanged(CompoundButton compoundButton, boolean z20) {
                            this.f$0.m388xdd0752b3(compoundButton, z20);
                        }
                    });
                    this.radioButtonSetupWorkByDragonflySelectedSensor.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.settings.SetupAirActivity$$ExternalSyntheticLambda3
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            this.f$0.m389x69f469d2(z, view);
                        }
                    });
                } else {
                    if (i6 == 2) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    radioButton7.setChecked(z11);
                    this.radioButtonSetupWorkByPanel.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.ddinform.advers.activities.settings.SetupAirActivity$$ExternalSyntheticLambda4
                        @Override // android.widget.CompoundButton.OnCheckedChangeListener
                        public final void onCheckedChanged(CompoundButton compoundButton, boolean z20) {
                            this.f$0.m390xf6e180f1(compoundButton, z20);
                        }
                    });
                    this.radioButtonSetupWorkByPanel.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.settings.SetupAirActivity$$ExternalSyntheticLambda5
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            this.f$0.m391x83ce9810(z, view);
                        }
                    });
                }
            }
            if (this.radioButtonSetupWorkByPower != null) {
                if (z17) {
                    if (i6 == 5) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    radioButton4.setChecked(z10);
                    this.radioButtonSetupWorkByDragonflySelectedSensor.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.ddinform.advers.activities.settings.SetupAirActivity$$ExternalSyntheticLambda6
                        @Override // android.widget.CompoundButton.OnCheckedChangeListener
                        public final void onCheckedChanged(CompoundButton compoundButton, boolean z20) {
                            this.f$0.m392x10bbaf2f(compoundButton, z20);
                        }
                    });
                    this.radioButtonSetupWorkByDragonflySelectedSensor.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.settings.SetupAirActivity$$ExternalSyntheticLambda7
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            this.f$0.m393x9da8c64e(z, view);
                        }
                    });
                } else {
                    if (i6 == 3) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    radioButton5.setChecked(z9);
                    this.radioButtonSetupWorkByOutside.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.ddinform.advers.activities.settings.SetupAirActivity$$ExternalSyntheticLambda8
                        @Override // android.widget.CompoundButton.OnCheckedChangeListener
                        public final void onCheckedChanged(CompoundButton compoundButton, boolean z20) {
                            this.f$0.m394x2a95dd6d(compoundButton, z20);
                        }
                    });
                    this.radioButtonSetupWorkByOutside.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.settings.SetupAirActivity$$ExternalSyntheticLambda10
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            this.f$0.m395xb782f48c(z, view);
                        }
                    });
                }
            }
            if (z) {
                if (i6 == 1) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                r13.setChecked(z8);
                this.switch_setupWorkByHeater.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.ddinform.advers.activities.settings.SetupAirActivity$$ExternalSyntheticLambda12
                    @Override // android.widget.CompoundButton.OnCheckedChangeListener
                    public final void onCheckedChanged(CompoundButton compoundButton, boolean z20) {
                        this.f$0.m396xd3e2f136(compoundButton, z20);
                    }
                });
                this.switch_setupWorkByHeater.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.settings.SetupAirActivity$$ExternalSyntheticLambda13
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        this.f$0.m397x60d00855(z, view);
                    }
                });
            }
            if (z) {
                if (i6 == 4) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                r12.setChecked(z7);
                this.switch_setupWorkByPower.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.ddinform.advers.activities.settings.SetupAirActivity$$ExternalSyntheticLambda14
                    @Override // android.widget.CompoundButton.OnCheckedChangeListener
                    public final void onCheckedChanged(CompoundButton compoundButton, boolean z20) {
                        this.f$0.m398xedbd1f74(compoundButton, z20);
                    }
                });
                this.switch_setupWorkByPower.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.settings.SetupAirActivity$$ExternalSyntheticLambda15
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        this.f$0.m399x7aaa3693(z, view);
                    }
                });
            }
            if (z) {
                if (i6 == 3) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                r11.setChecked(z6);
                this.switch_setupWorkByOutside.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.ddinform.advers.activities.settings.SetupAirActivity$$ExternalSyntheticLambda16
                    @Override // android.widget.CompoundButton.OnCheckedChangeListener
                    public final void onCheckedChanged(CompoundButton compoundButton, boolean z20) {
                        this.f$0.m400x7974db2(compoundButton, z20);
                    }
                });
                this.switch_setupWorkByOutside.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.settings.SetupAirActivity$$ExternalSyntheticLambda17
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        Control.isSettingsChanged = true;
                    }
                });
            }
            if (z) {
                if (i6 == 2) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                r10.setChecked(z5);
                this.switch_setupWorkByPanel.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.ddinform.advers.activities.settings.SetupAirActivity$$ExternalSyntheticLambda18
                    @Override // android.widget.CompoundButton.OnCheckedChangeListener
                    public final void onCheckedChanged(CompoundButton compoundButton, boolean z20) {
                        this.f$0.m401x21717bf0(compoundButton, z20);
                    }
                });
                this.switch_setupWorkByPanel.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.settings.SetupAirActivity$$ExternalSyntheticLambda19
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        Control.isSettingsChanged = true;
                    }
                });
            }
            if (z17) {
                this.radioButtonSetupWorkByPower.setChecked(true);
                this.radioButtonSetupWorkByDragonflySelectedSensor.setChecked(false);
                Log.i(TAG, "POWER IS DEFAULT...");
            }
            i7 = extras.getInt(Intents.INTENT_VENT_IN_STANDBY, getSharedPreferences(string3, 0).getInt(Preferences.KEY_VENT_IN_STANDBY, 0));
            if (z) {
                if (i7 != -1) {
                    if (i7 == 1) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    r5.setChecked(z4);
                }
                this.switch_setupVentilationOnStandby.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.settings.SetupAirActivity$$ExternalSyntheticLambda20
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        this.f$0.m402x3b4baa2e(z, view);
                    }
                });
            }
            radioButton2 = this.radioButtonSetupVentilationOnStandby;
            if (radioButton2 != null) {
                if (i7 != -1) {
                    if (i7 == 1) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    radioButton2.setChecked(z3);
                }
                this.radioButtonSetupVentilationOnStandby.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.settings.SetupAirActivity$$ExternalSyntheticLambda23
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        this.f$0.m403xc838c14d(z, view);
                    }
                });
            }
            r0 = (Switch) findViewById(R.id.switch_setupSystemCelsius);
            r3 = (Switch) findViewById(R.id.switch_setupSystemFahrenheit);
            if (r0 != null) {
                r0.setChecked(z16);
                r0.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.ddinform.advers.activities.settings.SetupAirActivity$$ExternalSyntheticLambda24
                    @Override // android.widget.CompoundButton.OnCheckedChangeListener
                    public final void onCheckedChanged(CompoundButton compoundButton, boolean z20) {
                        SetupAirActivity.lambda$intentToSetup$60(r3, compoundButton, z20);
                    }
                });
                r0.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.settings.SetupAirActivity$$ExternalSyntheticLambda25
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        this.f$0.m404x7185d516(z, view);
                    }
                });
            }
            if (r3 != null) {
                r3.setChecked(!z16);
                r3.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.ddinform.advers.activities.settings.SetupAirActivity$$ExternalSyntheticLambda26
                    @Override // android.widget.CompoundButton.OnCheckedChangeListener
                    public final void onCheckedChanged(CompoundButton compoundButton, boolean z20) {
                        SetupAirActivity.lambda$intentToSetup$62(r0, compoundButton, z20);
                    }
                });
                r3.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.settings.SetupAirActivity$$ExternalSyntheticLambda27
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        this.f$0.m405x8b600354(z, view);
                    }
                });
            }
            i8 = extras.getInt(Intents.INTENT_12_HOUR_FORMAT, 0);
            r4 = (Switch) findViewById(R.id.switch_setupSystem12Hour);
            if (r4 != null) {
                if (i8 == 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                r4.setChecked(z2);
            }
            string = extras.getString("NAME_DEVICE", "Planar");
            editText = (EditText) findViewById(R.id.edit_setupDeviceName);
            if (editText != null) {
                editText.setText(string);
            }
            textView = (TextView) findViewById(R.id.text_setupInfoHeaterId);
            extras.getString(Intents.INTENT_ID_DEVICE, "");
            if (textView != null) {
                if (z) {
                    textView.setText(Control.globalEcoHeaterSerialNumber);
                } else if (Control.isPu28Protocol1) {
                    textView.setText(Control.globalBleHeaterSerialNumber);
                } else if (z19) {
                    textView.setText(this.heaterInfoSerialNumber);
                } else {
                    textView.setText(this.heaterInfoSerialNumber);
                }
            }
            if (z17) {
                textView5.setText(this.heaterInfoDragonflySerialNumber);
            }
            textView2 = (TextView) findViewById(R.id.text_setupInfoHeaterSv);
            this.versionHeater = extras.getString("VERSION_HEATER", "-.-.-.-");
            if (textView2 != null) {
                if (z) {
                    textView2.setText(Control.globalVersionHeater);
                } else {
                    textView2.setText(this.heaterInfoVersionHeater);
                }
            }
            textView3 = (TextView) findViewById(R.id.text_setupInfoPanelSv);
            this.versionPanel = extras.getString("VERSION_PANEL", "-.-.-.-");
            if (textView3 != null) {
                textView3.setText(Control.globalVersionPanel);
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

    /* JADX INFO: renamed from: lambda$intentToSetup$29$com-ddinform-advers-activities-settings-SetupAirActivity, reason: not valid java name */
    /* synthetic */ void m375x96175b0a(CompoundButton compoundButton, boolean z) {
        viewWorkTime();
    }

    /* JADX INFO: renamed from: lambda$intentToSetup$30$com-ddinform-advers-activities-settings-SetupAirActivity, reason: not valid java name */
    /* synthetic */ void m376xb27757b4(boolean z, Switch r4, boolean z2, View view) {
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

    /* JADX INFO: renamed from: lambda$intentToSetup$31$com-ddinform-advers-activities-settings-SetupAirActivity, reason: not valid java name */
    /* synthetic */ void m377x3f646ed3(CompoundButton compoundButton, boolean z) {
        viewWorkTime();
    }

    /* JADX INFO: renamed from: lambda$intentToSetup$32$com-ddinform-advers-activities-settings-SetupAirActivity, reason: not valid java name */
    /* synthetic */ void m378xcc5185f2(boolean z, RadioButton radioButton, RadioButton radioButton2, boolean z2, View view) {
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

    /* JADX INFO: renamed from: lambda$intentToSetup$33$com-ddinform-advers-activities-settings-SetupAirActivity, reason: not valid java name */
    /* synthetic */ void m379x593e9d11(boolean z, RadioButton radioButton, RadioButton radioButton2, View view) {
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

    /* JADX INFO: renamed from: lambda$intentToSetup$34$com-ddinform-advers-activities-settings-SetupAirActivity, reason: not valid java name */
    /* synthetic */ void m380xe62bb430(boolean z, NumberPicker numberPicker, int i, int i2) {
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

    /* JADX INFO: renamed from: lambda$intentToSetup$35$com-ddinform-advers-activities-settings-SetupAirActivity, reason: not valid java name */
    /* synthetic */ void m381x7318cb4f(boolean z, NumberPicker numberPicker, int i, int i2) {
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

    /* JADX INFO: renamed from: lambda$intentToSetup$36$com-ddinform-advers-activities-settings-SetupAirActivity, reason: not valid java name */
    /* synthetic */ void m382x5e26e(CompoundButton compoundButton, boolean z) {
        if (compoundButton.isPressed()) {
            if (z) {
                this.radioButtonSetupWorkByHeater.setChecked(false);
                this.radioButtonSetupWorkByOutside.setChecked(false);
            } else {
                this.radioButtonSetupWorkByPower.setChecked(true);
            }
        }
    }

    /* JADX INFO: renamed from: lambda$intentToSetup$37$com-ddinform-advers-activities-settings-SetupAirActivity, reason: not valid java name */
    /* synthetic */ void m383x8cf2f98d(boolean z, boolean z2, View view) {
        if (z) {
            this.radioButtonSetupWorkByDragonflySelectedSensor.setChecked(false);
        }
        Control.isSettingsChanged = true;
        if (z2) {
            return;
        }
        this.saveSettingsTextButton.setAlpha(1.0f);
        this.saveSettingsTextButton.setClickable(true);
    }

    /* JADX INFO: renamed from: lambda$intentToSetup$38$com-ddinform-advers-activities-settings-SetupAirActivity, reason: not valid java name */
    /* synthetic */ void m384x19e010ac(CompoundButton compoundButton, boolean z) {
        if (compoundButton.isPressed()) {
            if (z) {
                this.radioButtonSetupWorkByPower.setChecked(false);
            } else {
                this.radioButtonSetupWorkByDragonflySelectedSensor.setChecked(true);
            }
        }
    }

    /* JADX INFO: renamed from: lambda$intentToSetup$39$com-ddinform-advers-activities-settings-SetupAirActivity, reason: not valid java name */
    /* synthetic */ void m385xa6cd27cb(boolean z, View view) {
        Control.isSettingsChanged = true;
        if (z) {
            return;
        }
        this.saveSettingsTextButton.setAlpha(1.0f);
        this.saveSettingsTextButton.setClickable(true);
    }

    /* JADX INFO: renamed from: lambda$intentToSetup$40$com-ddinform-advers-activities-settings-SetupAirActivity, reason: not valid java name */
    /* synthetic */ void m386xc32d2475(CompoundButton compoundButton, boolean z) {
        if (compoundButton.isPressed()) {
            if (z) {
                this.radioButtonSetupWorkByPower.setChecked(false);
                this.radioButtonSetupWorkByPanel.setChecked(false);
                this.radioButtonSetupWorkByOutside.setChecked(false);
                return;
            }
            this.radioButtonSetupWorkByHeater.setChecked(true);
        }
    }

    /* JADX INFO: renamed from: lambda$intentToSetup$41$com-ddinform-advers-activities-settings-SetupAirActivity, reason: not valid java name */
    /* synthetic */ void m387x501a3b94(boolean z, View view) {
        Control.isSettingsChanged = true;
        if (z) {
            return;
        }
        this.saveSettingsTextButton.setAlpha(1.0f);
        this.saveSettingsTextButton.setClickable(true);
    }

    /* JADX INFO: renamed from: lambda$intentToSetup$42$com-ddinform-advers-activities-settings-SetupAirActivity, reason: not valid java name */
    /* synthetic */ void m388xdd0752b3(CompoundButton compoundButton, boolean z) {
        if (compoundButton.isPressed()) {
            if (z) {
                this.radioButtonSetupWorkByPower.setChecked(false);
            } else {
                this.radioButtonSetupWorkByDragonflySelectedSensor.setChecked(true);
            }
        }
    }

    /* JADX INFO: renamed from: lambda$intentToSetup$43$com-ddinform-advers-activities-settings-SetupAirActivity, reason: not valid java name */
    /* synthetic */ void m389x69f469d2(boolean z, View view) {
        Control.isSettingsChanged = true;
        if (z) {
            return;
        }
        this.saveSettingsTextButton.setAlpha(1.0f);
        this.saveSettingsTextButton.setClickable(true);
    }

    /* JADX INFO: renamed from: lambda$intentToSetup$44$com-ddinform-advers-activities-settings-SetupAirActivity, reason: not valid java name */
    /* synthetic */ void m390xf6e180f1(CompoundButton compoundButton, boolean z) {
        if (compoundButton.isPressed()) {
            if (z) {
                this.radioButtonSetupWorkByOutside.setChecked(false);
                this.radioButtonSetupWorkByHeater.setChecked(false);
                this.radioButtonSetupWorkByPower.setChecked(false);
                return;
            }
            this.radioButtonSetupWorkByPanel.setChecked(true);
        }
    }

    /* JADX INFO: renamed from: lambda$intentToSetup$45$com-ddinform-advers-activities-settings-SetupAirActivity, reason: not valid java name */
    /* synthetic */ void m391x83ce9810(boolean z, View view) {
        Control.isSettingsChanged = true;
        if (z) {
            return;
        }
        this.saveSettingsTextButton.setAlpha(1.0f);
        this.saveSettingsTextButton.setClickable(true);
    }

    /* JADX INFO: renamed from: lambda$intentToSetup$46$com-ddinform-advers-activities-settings-SetupAirActivity, reason: not valid java name */
    /* synthetic */ void m392x10bbaf2f(CompoundButton compoundButton, boolean z) {
        if (compoundButton.isPressed()) {
            if (z) {
                this.radioButtonSetupWorkByPanel.setChecked(false);
                this.radioButtonSetupWorkByHeater.setChecked(false);
                this.radioButtonSetupWorkByPower.setChecked(false);
                return;
            }
            this.radioButtonSetupWorkByDragonflySelectedSensor.setChecked(true);
        }
    }

    /* JADX INFO: renamed from: lambda$intentToSetup$47$com-ddinform-advers-activities-settings-SetupAirActivity, reason: not valid java name */
    /* synthetic */ void m393x9da8c64e(boolean z, View view) {
        Control.isSettingsChanged = true;
        this.radioButtonSetupWorkByPower.setChecked(false);
        if (z) {
            return;
        }
        this.saveSettingsTextButton.setAlpha(1.0f);
        this.saveSettingsTextButton.setClickable(true);
    }

    /* JADX INFO: renamed from: lambda$intentToSetup$48$com-ddinform-advers-activities-settings-SetupAirActivity, reason: not valid java name */
    /* synthetic */ void m394x2a95dd6d(CompoundButton compoundButton, boolean z) {
        if (compoundButton.isPressed()) {
            if (z) {
                this.radioButtonSetupWorkByPanel.setChecked(false);
                this.radioButtonSetupWorkByHeater.setChecked(false);
                this.radioButtonSetupWorkByPower.setChecked(false);
                return;
            }
            this.radioButtonSetupWorkByOutside.setChecked(true);
        }
    }

    /* JADX INFO: renamed from: lambda$intentToSetup$49$com-ddinform-advers-activities-settings-SetupAirActivity, reason: not valid java name */
    /* synthetic */ void m395xb782f48c(boolean z, View view) {
        Control.isSettingsChanged = true;
        if (z) {
            return;
        }
        this.saveSettingsTextButton.setAlpha(1.0f);
        this.saveSettingsTextButton.setClickable(true);
    }

    /* JADX INFO: renamed from: lambda$intentToSetup$50$com-ddinform-advers-activities-settings-SetupAirActivity, reason: not valid java name */
    /* synthetic */ void m396xd3e2f136(CompoundButton compoundButton, boolean z) {
        if (compoundButton.isPressed()) {
            if (z) {
                this.switch_setupWorkByPanel.setChecked(false);
                this.switch_setupWorkByOutside.setChecked(false);
                this.switch_setupWorkByPower.setChecked(false);
                return;
            }
            this.switch_setupWorkByHeater.setChecked(true);
        }
    }

    /* JADX INFO: renamed from: lambda$intentToSetup$51$com-ddinform-advers-activities-settings-SetupAirActivity, reason: not valid java name */
    /* synthetic */ void m397x60d00855(boolean z, View view) {
        Control.isSettingsChanged = true;
        if (z) {
            return;
        }
        this.saveSettingsTextButton.setAlpha(1.0f);
        this.saveSettingsTextButton.setClickable(true);
    }

    /* JADX INFO: renamed from: lambda$intentToSetup$52$com-ddinform-advers-activities-settings-SetupAirActivity, reason: not valid java name */
    /* synthetic */ void m398xedbd1f74(CompoundButton compoundButton, boolean z) {
        if (compoundButton.isPressed()) {
            if (z) {
                this.switch_setupWorkByPanel.setChecked(false);
                this.switch_setupWorkByOutside.setChecked(false);
                this.switch_setupWorkByHeater.setChecked(false);
                return;
            }
            this.switch_setupWorkByPower.setChecked(true);
        }
    }

    /* JADX INFO: renamed from: lambda$intentToSetup$53$com-ddinform-advers-activities-settings-SetupAirActivity, reason: not valid java name */
    /* synthetic */ void m399x7aaa3693(boolean z, View view) {
        Control.isSettingsChanged = true;
        if (z) {
            return;
        }
        this.saveSettingsTextButton.setAlpha(1.0f);
        this.saveSettingsTextButton.setClickable(true);
    }

    /* JADX INFO: renamed from: lambda$intentToSetup$54$com-ddinform-advers-activities-settings-SetupAirActivity, reason: not valid java name */
    /* synthetic */ void m400x7974db2(CompoundButton compoundButton, boolean z) {
        if (compoundButton.isPressed()) {
            if (z) {
                this.switch_setupWorkByPanel.setChecked(false);
                this.switch_setupWorkByHeater.setChecked(false);
                this.switch_setupWorkByPower.setChecked(false);
                return;
            }
            this.switch_setupWorkByOutside.setChecked(true);
        }
    }

    /* JADX INFO: renamed from: lambda$intentToSetup$56$com-ddinform-advers-activities-settings-SetupAirActivity, reason: not valid java name */
    /* synthetic */ void m401x21717bf0(CompoundButton compoundButton, boolean z) {
        if (compoundButton.isPressed()) {
            if (z) {
                this.switch_setupWorkByHeater.setChecked(false);
                this.switch_setupWorkByOutside.setChecked(false);
                this.switch_setupWorkByPower.setChecked(false);
                return;
            }
            this.switch_setupWorkByPanel.setChecked(true);
        }
    }

    /* JADX INFO: renamed from: lambda$intentToSetup$58$com-ddinform-advers-activities-settings-SetupAirActivity, reason: not valid java name */
    /* synthetic */ void m402x3b4baa2e(boolean z, View view) {
        Control.isSettingsChanged = true;
        if (z) {
            return;
        }
        this.saveSettingsTextButton.setAlpha(1.0f);
        this.saveSettingsTextButton.setClickable(true);
    }

    /* JADX INFO: renamed from: lambda$intentToSetup$59$com-ddinform-advers-activities-settings-SetupAirActivity, reason: not valid java name */
    /* synthetic */ void m403xc838c14d(boolean z, View view) {
        Control.isSettingsChanged = true;
        if (z) {
            return;
        }
        this.saveSettingsTextButton.setAlpha(1.0f);
        this.saveSettingsTextButton.setClickable(true);
    }

    static /* synthetic */ void lambda$intentToSetup$60(Switch r0, CompoundButton compoundButton, boolean z) {
        if (!compoundButton.isPressed() || r0 == null) {
            return;
        }
        r0.setChecked(!z);
    }

    /* JADX INFO: renamed from: lambda$intentToSetup$61$com-ddinform-advers-activities-settings-SetupAirActivity, reason: not valid java name */
    /* synthetic */ void m404x7185d516(boolean z, View view) {
        Control.isSettingsChanged = true;
        if (z) {
            return;
        }
        this.saveSettingsTextButton.setAlpha(1.0f);
        this.saveSettingsTextButton.setClickable(true);
    }

    static /* synthetic */ void lambda$intentToSetup$62(Switch r0, CompoundButton compoundButton, boolean z) {
        if (!compoundButton.isPressed() || r0 == null) {
            return;
        }
        r0.setChecked(!z);
    }

    /* JADX INFO: renamed from: lambda$intentToSetup$63$com-ddinform-advers-activities-settings-SetupAirActivity, reason: not valid java name */
    /* synthetic */ void m405x8b600354(boolean z, View view) {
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
            if (sharedPreferences.getInt(Preferences.KEY_WORK_TIME_UNLIMITED, 0) != 1) {
                sharedPreferences.getInt(Preferences.KEY_WORK_TIME_HOURS, 0);
                sharedPreferences.getInt(Preferences.KEY_WORK_TIME_MINUTES, 0);
                intent.putExtra(Intents.INTENT_WORK_TIME, Control.workTime);
            } else {
                intent.putExtra(Intents.INTENT_WORK_TIME, 65535);
            }
            if (sharedPreferences.getInt(Preferences.KEY_WORK_BY_HEATER, 0) == 1) {
                i = 1;
            } else if (sharedPreferences.getInt(Preferences.KEY_WORK_BY_PANEL, 0) == 1) {
                i = 2;
            } else if (sharedPreferences.getInt(Preferences.KEY_WORK_BY_OUTSIDE, 0) == 1) {
                i = 3;
            } else {
                i = (sharedPreferences.getInt(Preferences.KEY_WORK_BY_POWER, 0) != 1 && sharedPreferences.getInt(Preferences.KEY_WORK_BY_DRAGONFLY_SELECTED_SENSOR, 0) == 1) ? 5 : 4;
            }
            intent.putExtra("AIR_MODE", i);
            intent.putExtra(Intents.INTENT_VENT_IN_STANDBY, sharedPreferences.getInt(Preferences.KEY_VENT_IN_STANDBY, 0));
            intent.putExtra(Intents.INTENT_CELSIUS, sharedPreferences.getInt(Preferences.KEY_CELSIUS, 1) == 1 ? 1 : 0);
            intent.putExtra(Intents.INTENT_12_HOUR_FORMAT, sharedPreferences.getInt(Preferences.KEY_12_HOUR_FORMAT, 0) == 1 ? 1 : 0);
            intent.putExtra("VERSION_HEATER", sharedPreferences.getString(Preferences.KEY_INFO_HEATER_SV, Control.globalVersionHeater));
            intent.putExtra("VERSION_PANEL", sharedPreferences.getString(Preferences.KEY_WORK_BY_PANEL, Control.globalVersionPanel));
            intent.putExtra(Intents.INTENT_VERSION_MODEM, sharedPreferences.getString(Preferences.KEY_INFO_MODEM_SV, Control.globalVersionModem));
            return intent;
        } catch (Exception e) {
            e.printStackTrace();
            Log.e(TAG, "preferencesToIntent, exception: " + e);
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00a2 A[Catch: Exception -> 0x0151, TryCatch #0 {Exception -> 0x0151, blocks: (B:3:0x000b, B:8:0x002f, B:12:0x004c, B:15:0x005c, B:26:0x009a, B:28:0x00a2, B:29:0x00a8, B:31:0x00b0, B:32:0x00b6, B:34:0x00be, B:35:0x00c4, B:37:0x00cc, B:38:0x00d2, B:40:0x00da, B:41:0x00e1, B:43:0x00e9, B:44:0x00f1, B:46:0x00fd, B:47:0x0103, B:49:0x010f, B:50:0x0115, B:52:0x0121, B:54:0x0128, B:56:0x0134, B:57:0x0148, B:59:0x014d, B:19:0x006d, B:22:0x007d, B:25:0x008d, B:9:0x0033), top: B:64:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:31:0x00b0 A[Catch: Exception -> 0x0151, TryCatch #0 {Exception -> 0x0151, blocks: (B:3:0x000b, B:8:0x002f, B:12:0x004c, B:15:0x005c, B:26:0x009a, B:28:0x00a2, B:29:0x00a8, B:31:0x00b0, B:32:0x00b6, B:34:0x00be, B:35:0x00c4, B:37:0x00cc, B:38:0x00d2, B:40:0x00da, B:41:0x00e1, B:43:0x00e9, B:44:0x00f1, B:46:0x00fd, B:47:0x0103, B:49:0x010f, B:50:0x0115, B:52:0x0121, B:54:0x0128, B:56:0x0134, B:57:0x0148, B:59:0x014d, B:19:0x006d, B:22:0x007d, B:25:0x008d, B:9:0x0033), top: B:64:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:34:0x00be A[Catch: Exception -> 0x0151, TryCatch #0 {Exception -> 0x0151, blocks: (B:3:0x000b, B:8:0x002f, B:12:0x004c, B:15:0x005c, B:26:0x009a, B:28:0x00a2, B:29:0x00a8, B:31:0x00b0, B:32:0x00b6, B:34:0x00be, B:35:0x00c4, B:37:0x00cc, B:38:0x00d2, B:40:0x00da, B:41:0x00e1, B:43:0x00e9, B:44:0x00f1, B:46:0x00fd, B:47:0x0103, B:49:0x010f, B:50:0x0115, B:52:0x0121, B:54:0x0128, B:56:0x0134, B:57:0x0148, B:59:0x014d, B:19:0x006d, B:22:0x007d, B:25:0x008d, B:9:0x0033), top: B:64:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:37:0x00cc A[Catch: Exception -> 0x0151, TryCatch #0 {Exception -> 0x0151, blocks: (B:3:0x000b, B:8:0x002f, B:12:0x004c, B:15:0x005c, B:26:0x009a, B:28:0x00a2, B:29:0x00a8, B:31:0x00b0, B:32:0x00b6, B:34:0x00be, B:35:0x00c4, B:37:0x00cc, B:38:0x00d2, B:40:0x00da, B:41:0x00e1, B:43:0x00e9, B:44:0x00f1, B:46:0x00fd, B:47:0x0103, B:49:0x010f, B:50:0x0115, B:52:0x0121, B:54:0x0128, B:56:0x0134, B:57:0x0148, B:59:0x014d, B:19:0x006d, B:22:0x007d, B:25:0x008d, B:9:0x0033), top: B:64:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:40:0x00da A[Catch: Exception -> 0x0151, TryCatch #0 {Exception -> 0x0151, blocks: (B:3:0x000b, B:8:0x002f, B:12:0x004c, B:15:0x005c, B:26:0x009a, B:28:0x00a2, B:29:0x00a8, B:31:0x00b0, B:32:0x00b6, B:34:0x00be, B:35:0x00c4, B:37:0x00cc, B:38:0x00d2, B:40:0x00da, B:41:0x00e1, B:43:0x00e9, B:44:0x00f1, B:46:0x00fd, B:47:0x0103, B:49:0x010f, B:50:0x0115, B:52:0x0121, B:54:0x0128, B:56:0x0134, B:57:0x0148, B:59:0x014d, B:19:0x006d, B:22:0x007d, B:25:0x008d, B:9:0x0033), top: B:64:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:43:0x00e9 A[Catch: Exception -> 0x0151, TryCatch #0 {Exception -> 0x0151, blocks: (B:3:0x000b, B:8:0x002f, B:12:0x004c, B:15:0x005c, B:26:0x009a, B:28:0x00a2, B:29:0x00a8, B:31:0x00b0, B:32:0x00b6, B:34:0x00be, B:35:0x00c4, B:37:0x00cc, B:38:0x00d2, B:40:0x00da, B:41:0x00e1, B:43:0x00e9, B:44:0x00f1, B:46:0x00fd, B:47:0x0103, B:49:0x010f, B:50:0x0115, B:52:0x0121, B:54:0x0128, B:56:0x0134, B:57:0x0148, B:59:0x014d, B:19:0x006d, B:22:0x007d, B:25:0x008d, B:9:0x0033), top: B:64:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:46:0x00fd A[Catch: Exception -> 0x0151, TryCatch #0 {Exception -> 0x0151, blocks: (B:3:0x000b, B:8:0x002f, B:12:0x004c, B:15:0x005c, B:26:0x009a, B:28:0x00a2, B:29:0x00a8, B:31:0x00b0, B:32:0x00b6, B:34:0x00be, B:35:0x00c4, B:37:0x00cc, B:38:0x00d2, B:40:0x00da, B:41:0x00e1, B:43:0x00e9, B:44:0x00f1, B:46:0x00fd, B:47:0x0103, B:49:0x010f, B:50:0x0115, B:52:0x0121, B:54:0x0128, B:56:0x0134, B:57:0x0148, B:59:0x014d, B:19:0x006d, B:22:0x007d, B:25:0x008d, B:9:0x0033), top: B:64:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:49:0x010f A[Catch: Exception -> 0x0151, TryCatch #0 {Exception -> 0x0151, blocks: (B:3:0x000b, B:8:0x002f, B:12:0x004c, B:15:0x005c, B:26:0x009a, B:28:0x00a2, B:29:0x00a8, B:31:0x00b0, B:32:0x00b6, B:34:0x00be, B:35:0x00c4, B:37:0x00cc, B:38:0x00d2, B:40:0x00da, B:41:0x00e1, B:43:0x00e9, B:44:0x00f1, B:46:0x00fd, B:47:0x0103, B:49:0x010f, B:50:0x0115, B:52:0x0121, B:54:0x0128, B:56:0x0134, B:57:0x0148, B:59:0x014d, B:19:0x006d, B:22:0x007d, B:25:0x008d, B:9:0x0033), top: B:64:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:52:0x0121 A[Catch: Exception -> 0x0151, TryCatch #0 {Exception -> 0x0151, blocks: (B:3:0x000b, B:8:0x002f, B:12:0x004c, B:15:0x005c, B:26:0x009a, B:28:0x00a2, B:29:0x00a8, B:31:0x00b0, B:32:0x00b6, B:34:0x00be, B:35:0x00c4, B:37:0x00cc, B:38:0x00d2, B:40:0x00da, B:41:0x00e1, B:43:0x00e9, B:44:0x00f1, B:46:0x00fd, B:47:0x0103, B:49:0x010f, B:50:0x0115, B:52:0x0121, B:54:0x0128, B:56:0x0134, B:57:0x0148, B:59:0x014d, B:19:0x006d, B:22:0x007d, B:25:0x008d, B:9:0x0033), top: B:64:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:53:0x0127  */
    /* JADX WARN: Code duplicated, block: B:56:0x0134 A[Catch: Exception -> 0x0151, TryCatch #0 {Exception -> 0x0151, blocks: (B:3:0x000b, B:8:0x002f, B:12:0x004c, B:15:0x005c, B:26:0x009a, B:28:0x00a2, B:29:0x00a8, B:31:0x00b0, B:32:0x00b6, B:34:0x00be, B:35:0x00c4, B:37:0x00cc, B:38:0x00d2, B:40:0x00da, B:41:0x00e1, B:43:0x00e9, B:44:0x00f1, B:46:0x00fd, B:47:0x0103, B:49:0x010f, B:50:0x0115, B:52:0x0121, B:54:0x0128, B:56:0x0134, B:57:0x0148, B:59:0x014d, B:19:0x006d, B:22:0x007d, B:25:0x008d, B:9:0x0033), top: B:64:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:59:0x014d A[Catch: Exception -> 0x0151, TRY_LEAVE, TryCatch #0 {Exception -> 0x0151, blocks: (B:3:0x000b, B:8:0x002f, B:12:0x004c, B:15:0x005c, B:26:0x009a, B:28:0x00a2, B:29:0x00a8, B:31:0x00b0, B:32:0x00b6, B:34:0x00be, B:35:0x00c4, B:37:0x00cc, B:38:0x00d2, B:40:0x00da, B:41:0x00e1, B:43:0x00e9, B:44:0x00f1, B:46:0x00fd, B:47:0x0103, B:49:0x010f, B:50:0x0115, B:52:0x0121, B:54:0x0128, B:56:0x0134, B:57:0x0148, B:59:0x014d, B:19:0x006d, B:22:0x007d, B:25:0x008d, B:9:0x0033), top: B:64:0x000b }] */
    /* JADX WARN: Instruction removed from duplicated block: B:56:0x0134, please report this as an issue */
    public static boolean intentToPreferences(SharedPreferences sharedPreferences, Bundle bundle, boolean z) {
        boolean z2;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        String string;
        String string2;
        String string3;
        String string4;
        try {
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            Log.i(TAG, "arguments:" + bundle);
            int i7 = bundle.getInt(Intents.INTENT_WORK_TIME, -1);
            boolean z3 = true;
            if (i7 != -1) {
                if (i7 == 65535) {
                    editorEdit.putInt(Preferences.KEY_WORK_TIME_UNLIMITED, 1);
                } else {
                    editorEdit.putInt(Preferences.KEY_WORK_TIME_UNLIMITED, 0);
                    editorEdit.putInt(Preferences.KEY_WORK_TIME_DAYS, 0);
                    editorEdit.putInt(Preferences.KEY_WORK_TIME_HOURS, i7 / 60);
                    editorEdit.putInt(Preferences.KEY_WORK_TIME_MINUTES, i7 % 60);
                }
                z2 = true;
            } else {
                z2 = false;
            }
            int i8 = bundle.getInt("AIR_MODE", -1);
            if (i8 == 1) {
                editorEdit.putInt(Preferences.KEY_WORK_BY_HEATER, 1);
                editorEdit.putInt(Preferences.KEY_WORK_BY_PANEL, 0);
                editorEdit.putInt(Preferences.KEY_WORK_BY_OUTSIDE, 0);
                editorEdit.putInt(Preferences.KEY_WORK_BY_POWER, 0);
            } else if (i8 == 2) {
                editorEdit.putInt(Preferences.KEY_WORK_BY_HEATER, 0);
                editorEdit.putInt(Preferences.KEY_WORK_BY_PANEL, 1);
                editorEdit.putInt(Preferences.KEY_WORK_BY_OUTSIDE, 0);
                editorEdit.putInt(Preferences.KEY_WORK_BY_POWER, 0);
            } else {
                if (i8 != 3) {
                    if (i8 == 4) {
                        editorEdit.putInt(Preferences.KEY_WORK_BY_HEATER, 0);
                        editorEdit.putInt(Preferences.KEY_WORK_BY_PANEL, 0);
                        editorEdit.putInt(Preferences.KEY_WORK_BY_OUTSIDE, 0);
                        editorEdit.putInt(Preferences.KEY_WORK_BY_POWER, 1);
                    }
                    i = bundle.getInt(Intents.INTENT_AIR_POWER, -1);
                    if (i != -1) {
                        editorEdit.putInt(Preferences.KEY_AIR_POWER, i);
                        z2 = true;
                    }
                    i2 = bundle.getInt(Intents.INTENT_AIR_SETPOINT, -1);
                    if (i2 != -1) {
                        editorEdit.putInt(Preferences.KEY_AIR_SETPOINT, i2);
                        z2 = true;
                    }
                    i3 = bundle.getInt(Intents.INTENT_AIR_VENTILATION, -1);
                    if (i3 != -1) {
                        editorEdit.putInt(Preferences.KEY_AIR_VENT, i3);
                        z2 = true;
                    }
                    i4 = bundle.getInt(Intents.INTENT_VENT_IN_STANDBY, -1);
                    if (i4 != -1) {
                        editorEdit.putInt(Preferences.KEY_VENT_IN_STANDBY, i4);
                        z2 = true;
                    }
                    i5 = bundle.getInt(Intents.INTENT_CELSIUS, -1);
                    if (i5 != -1) {
                        editorEdit.putInt(Preferences.KEY_CELSIUS, i5 & 1);
                        z2 = true;
                    }
                    i6 = bundle.getInt(Intents.INTENT_12_HOUR_FORMAT, 0);
                    if (i6 != -1) {
                        editorEdit.putInt(Preferences.KEY_12_HOUR_FORMAT, i6 & 1);
                        z2 = true;
                    }
                    string = bundle.getString("VERSION_HEATER", "");
                    if (!string.isEmpty()) {
                        editorEdit.putString(Preferences.KEY_INFO_HEATER_SV, string);
                        z2 = true;
                    }
                    string2 = bundle.getString("VERSION_PANEL", "");
                    if (!string2.isEmpty()) {
                        editorEdit.putString(Preferences.KEY_INFO_PANEL_SV, string2);
                        z2 = true;
                    }
                    string3 = bundle.getString(Intents.INTENT_VERSION_MODEM, "");
                    if (string3.isEmpty()) {
                        z3 = z2;
                    } else {
                        editorEdit.putString(Preferences.KEY_INFO_MODEM_SV, string3);
                    }
                    string4 = bundle.getString(Intents.INTENT_ID_DEVICE, "");
                    if (!string4.isEmpty()) {
                        editorEdit.putString(Preferences.KEY_INFO_HEATER_ID, string4);
                        Log.i(TAG, "intentToPreferences idHeater:" + string4);
                    }
                    editorEdit.apply();
                    if (!z) {
                        setControlData(sharedPreferences);
                    }
                    return z3;
                }
                editorEdit.putInt(Preferences.KEY_WORK_BY_HEATER, 0);
                editorEdit.putInt(Preferences.KEY_WORK_BY_PANEL, 0);
                editorEdit.putInt(Preferences.KEY_WORK_BY_OUTSIDE, 1);
                editorEdit.putInt(Preferences.KEY_WORK_BY_POWER, 0);
            }
            z2 = true;
            i = bundle.getInt(Intents.INTENT_AIR_POWER, -1);
            if (i != -1) {
                editorEdit.putInt(Preferences.KEY_AIR_POWER, i);
                z2 = true;
            }
            i2 = bundle.getInt(Intents.INTENT_AIR_SETPOINT, -1);
            if (i2 != -1) {
                editorEdit.putInt(Preferences.KEY_AIR_SETPOINT, i2);
                z2 = true;
            }
            i3 = bundle.getInt(Intents.INTENT_AIR_VENTILATION, -1);
            if (i3 != -1) {
                editorEdit.putInt(Preferences.KEY_AIR_VENT, i3);
                z2 = true;
            }
            i4 = bundle.getInt(Intents.INTENT_VENT_IN_STANDBY, -1);
            if (i4 != -1) {
                editorEdit.putInt(Preferences.KEY_VENT_IN_STANDBY, i4);
                z2 = true;
            }
            i5 = bundle.getInt(Intents.INTENT_CELSIUS, -1);
            if (i5 != -1) {
                editorEdit.putInt(Preferences.KEY_CELSIUS, i5 & 1);
                z2 = true;
            }
            i6 = bundle.getInt(Intents.INTENT_12_HOUR_FORMAT, 0);
            if (i6 != -1) {
                editorEdit.putInt(Preferences.KEY_12_HOUR_FORMAT, i6 & 1);
                z2 = true;
            }
            string = bundle.getString("VERSION_HEATER", "");
            if (!string.isEmpty()) {
                editorEdit.putString(Preferences.KEY_INFO_HEATER_SV, string);
                z2 = true;
            }
            string2 = bundle.getString("VERSION_PANEL", "");
            if (!string2.isEmpty()) {
                editorEdit.putString(Preferences.KEY_INFO_PANEL_SV, string2);
                z2 = true;
            }
            string3 = bundle.getString(Intents.INTENT_VERSION_MODEM, "");
            if (string3.isEmpty()) {
                editorEdit.putString(Preferences.KEY_INFO_MODEM_SV, string3);
            } else {
                z3 = z2;
            }
            string4 = bundle.getString(Intents.INTENT_ID_DEVICE, "");
            if (!string4.isEmpty()) {
                editorEdit.putString(Preferences.KEY_INFO_HEATER_ID, string4);
                Log.i(TAG, "intentToPreferences idHeater:" + string4);
            }
            editorEdit.apply();
            if (!z) {
                setControlData(sharedPreferences);
            }
            return z3;
        } catch (Exception e) {
            e.printStackTrace();
            Log.e(TAG, "intentToPreferences, exception: " + e);
            return false;
        }
    }

    public void viewWorkTime() {
        TimePicker timePicker = (TimePicker) findViewById(R.id.picker_setupWorkTime);
        if (timePicker != null) {
            timePicker.setIs24HourView(Boolean.valueOf(getSharedPreferences("user", 0).getBoolean(Preferences.KEY_MODEM_ECO_DEVICE, false)));
        }
    }

    private static void setControlData(SharedPreferences sharedPreferences) {
        Control.isCelsius = sharedPreferences.getInt(Preferences.KEY_CELSIUS, 1) == 1;
        Control.is12H = sharedPreferences.getInt(Preferences.KEY_12_HOUR_FORMAT, 0) == 1;
        if (sharedPreferences.getInt(Preferences.KEY_WORK_BY_HEATER, 0) == 1) {
            Control.workBy = 0;
            return;
        }
        if (sharedPreferences.getInt(Preferences.KEY_WORK_BY_PANEL, 0) == 1) {
            Control.workBy = 1;
            return;
        }
        if (sharedPreferences.getInt(Preferences.KEY_WORK_BY_OUTSIDE, 0) == 1) {
            Control.workBy = 2;
        } else if (sharedPreferences.getInt(Preferences.KEY_WORK_BY_POWER, 0) == 1) {
            Control.workBy = 3;
        } else if (sharedPreferences.getInt(Preferences.KEY_WORK_BY_DRAGONFLY_SELECTED_SENSOR, 0) == 1) {
            Control.workBy = 4;
        }
    }

    public void setInfiniteScreenMode(boolean z) {
        if (z) {
            getWindow().addFlags(128);
        }
    }

    private void executeWhenGetInfo(final Runnable runnable) {
        this.handler.postDelayed(new Runnable() { // from class: com.ddinform.advers.activities.settings.SetupAirActivity.5
            @Override // java.lang.Runnable
            public void run() {
                if (Control.serverGetHeaterInfoCode != 200) {
                    SetupAirActivity.this.showPreloader();
                    if (SetupAirActivity.this.isShowLoading) {
                        SetupAirActivity.this.isShowLoading = false;
                    }
                    SetupAirActivity.this.handler.postDelayed(this, 250L);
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

    public void viewSettingsAnnotationDialog() {
        DialogSettingsAnnotation dialogSettingsAnnotation = new DialogSettingsAnnotation();
        try {
            if (!dialogSettingsAnnotation.isAdded() && !getSupportFragmentManager().isStateSaved()) {
                dialogSettingsAnnotation.show(getSupportFragmentManager(), "DialogSettingsAnnotation");
            }
        } catch (Exception unused) {
        }
    }

    public void viewResetSettingsDialog() {
        DialogResetSettings dialogResetSettings = new DialogResetSettings();
        try {
            if (!dialogResetSettings.isAdded() && !getSupportFragmentManager().isStateSaved()) {
                dialogResetSettings.show(getSupportFragmentManager(), "DialogResetSettings");
            }
        } catch (Exception unused) {
        }
    }

    public void viewExitFromSettingsDialog() {
        DialogExitSettings dialogExitSettings = new DialogExitSettings();
        try {
            if (!dialogExitSettings.isAdded() && !getSupportFragmentManager().isStateSaved()) {
                dialogExitSettings.show(getSupportFragmentManager(), "DialogExitSettings");
            }
        } catch (Exception unused) {
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        isAction = true;
        Control.onClickCloseSettings = false;
        Control.isSettingsChanged = false;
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

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        Control.onClickCloseSettings = true;
        SharedPreferences sharedPreferences = getSharedPreferences("user", 0);
        if (!sharedPreferences.getBoolean(Preferences.KEY_MODEM_ECO_DEVICE, false)) {
            if (Control.isSettingsChanged) {
                SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                editorEdit.putBoolean(Preferences.KEY_SETTINGS_TO_MAIN, true);
                editorEdit.putBoolean(Preferences.KEY_SETTINGS_TO_TIMERS, false);
                editorEdit.putBoolean(Preferences.KEY_SETTINGS_TO_DEVICES, false);
                editorEdit.apply();
                viewExitFromSettingsDialog();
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
            this.pickerWorkTimeMinutes.setOnTouchListener(new View.OnTouchListener() { // from class: com.ddinform.advers.activities.settings.SetupAirActivity$$ExternalSyntheticLambda33
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    return SetupAirActivity.lambda$disableWorkTimeMinutesPickerScrolling$64(view, motionEvent);
                }
            });
        } else {
            this.pickerWorkTimeMinutes.setOnTouchListener(null);
        }
    }
}

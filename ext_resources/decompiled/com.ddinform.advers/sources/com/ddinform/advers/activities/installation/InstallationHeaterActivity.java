package com.ddinform.advers.activities.installation;

import android.content.BroadcastReceiver;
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
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.ddinform.advers.Control;
import com.ddinform.advers.MainActivity;
import com.ddinform.advers.R;
import com.ddinform.advers.activities.installation.model.CarBrand;
import com.ddinform.advers.activities.installation.model.CarModel;
import com.ddinform.advers.activities.installation.model.HeaterInfo;
import com.ddinform.advers.bluetooth.Terminal;
import com.ddinform.advers.server.api.HelperHttp;
import com.ddinform.advers.server.api.URL;
import com.ddinform.advers.sheets.CarBrandsBottomSheet;
import com.ddinform.advers.sheets.CarModelsBottomSheet;
import com.ddinform.advers.sheets.InstallationTypeBottomSheet;
import com.ddinform.advers.utils.domain.Intents;
import com.ddinform.advers.utils.domain.Preferences;
import com.ddinform.advers.utils.extensions.EditTextWithPrefix;
import com.ddinform.advers.utils.extensions.StatusBarUtils;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class InstallationHeaterActivity extends AppCompatActivity {
    private static final long FORCE_HIDE_TIMEOUT_MS = 10000;
    public static final String TAG = "InstallationHeaterActivity";
    public static boolean isAction;
    private Button boatNumberDecrementButton;
    private Button boatNumberIncrementButton;
    BroadcastReceiver br;
    Button buttonSendInstallationData;
    CarBrandsBottomSheet carBrandsBottomSheet;
    CarModelsBottomSheet carModelsBottomSheet;
    EditTextWithPrefix editInstallationBoatNumber;
    EditTextWithPrefix editInstallationSpaceNumber;
    private Runnable forceHideRunnable;
    boolean hasInstallationFormFinished;
    boolean hasSavedConnection;
    HeaterInfo heaterInfo;
    Button installationCarBrandPicker;
    Button installationCarModelPicker;
    LinearLayout installationCardLayout;
    InstallationTypeBottomSheet installationTypeBottomSheet;
    Button installationTypePicker;
    boolean isBLE;
    boolean isDragonflyModem;
    LinearLayout linearBoatNumber;
    LinearLayout linearCarBrand;
    LinearLayout linearCarModel;
    LinearLayout linearSpaceNumber;
    ProgressBar preloaderBar;
    RelativeLayout relativeDoneButton;
    private Button spaceNumberDecrementButton;
    private Button spaceNumberIncrementButton;
    boolean isGetModelsOnce = true;
    private int currentSpaceValue = 1;
    private int currentBoatValue = 1;
    boolean isFirstResetCarBrand = true;
    boolean isFirstResetCarModel = true;
    boolean isResetCarBrand = false;
    boolean isResetCarModel = false;
    List<CarModel> vehicleCarModels = new ArrayList();
    List<CarBrand> vehicleCarBrands = new ArrayList();
    String installationTypeValue = "";
    String installationHeaterName = "";
    String installationCarBrandValue = "";
    String installationCarModelValue = "";
    private final boolean isFirstOpenInstallationTypeSelection = true;
    private boolean isFirstOpenCarBrandSelection = true;
    private final boolean isSelectedInstallationType = false;
    private final Handler handler = new Handler(Looper.getMainLooper());
    private final Handler forceHideHandler = new Handler(Looper.getMainLooper());
    private boolean isForcedHideTimerExpired = false;
    boolean isShowPreloader = true;
    boolean isFixBle401 = true;
    boolean isShowLoading = true;

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        InstallationHeaterActivity installationHeaterActivity;
        super.onCreate(bundle);
        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }
        StatusBarUtils.setupTransparentStatusBar(this);
        SharedPreferences sharedPreferences = getSharedPreferences("user", 0);
        this.isDragonflyModem = sharedPreferences.getBoolean(Preferences.KEY_MODEM_DRAGONFLY, false);
        this.isBLE = sharedPreferences.getBoolean(Preferences.KEY_BLE_DEVICE, false);
        setRequestedOrientation(1);
        setContentView(R.layout.activity_heater_installation_location);
        this.hasSavedConnection = sharedPreferences.getBoolean(Preferences.KEY_HAS_SAVED_CONNECTION, false);
        this.hasInstallationFormFinished = sharedPreferences.getBoolean(Preferences.KEY_SET_HEATER_INSTALLATION_FORM_FINISHED, false);
        this.linearCarModel = (LinearLayout) findViewById(R.id.linear_car_model);
        this.linearCarBrand = (LinearLayout) findViewById(R.id.linear_car_brand);
        this.linearSpaceNumber = (LinearLayout) findViewById(R.id.linear_space_number);
        this.linearBoatNumber = (LinearLayout) findViewById(R.id.linear_boat_number);
        this.preloaderBar = (ProgressBar) findViewById(R.id.progressBar);
        this.installationCardLayout = (LinearLayout) findViewById(R.id.linear_installation_content);
        this.relativeDoneButton = (RelativeLayout) findViewById(R.id.relative_done_button);
        this.installationTypePicker = (Button) findViewById(R.id.installation_type_picker);
        executeWhenGetInfo(new Runnable() { // from class: com.ddinform.advers.activities.installation.InstallationHeaterActivity$$ExternalSyntheticLambda22
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m333x85ff509b();
            }
        });
        this.vehicleCarBrands.add(new CarBrand(0, ""));
        this.vehicleCarModels.add(new CarModel(0, ""));
        Button button = (Button) findViewById(R.id.installation_car_brand_picker);
        this.installationCarBrandPicker = button;
        if (button.getVisibility() == 0) {
            installationHeaterActivity = this;
            new HelperHttp(installationHeaterActivity, Intents.INTENT_INSTALLATION_LOCATION, Intents.INTENT_VEHICLE_BRANDS, Intents.INTENT_VEHICLE_BRANDS, null).getVehicleBrands(URL.VEHICLES);
        } else {
            installationHeaterActivity = this;
        }
        installationHeaterActivity.installationCarModelPicker = (Button) findViewById(R.id.installation_car_model_picker);
        installationHeaterActivity.editInstallationSpaceNumber = (EditTextWithPrefix) findViewById(R.id.edit_installation_space_number);
        installationHeaterActivity.editInstallationBoatNumber = (EditTextWithPrefix) findViewById(R.id.edit_installation_boat_number);
        installationHeaterActivity.spaceNumberIncrementButton = (Button) findViewById(R.id.space_increment_button);
        installationHeaterActivity.spaceNumberDecrementButton = (Button) findViewById(R.id.space_decrement_button);
        installationHeaterActivity.boatNumberIncrementButton = (Button) findViewById(R.id.boat_increment_button);
        installationHeaterActivity.boatNumberDecrementButton = (Button) findViewById(R.id.boat_decrement_button);
        installationHeaterActivity.editInstallationSpaceNumber.setText("1");
        installationHeaterActivity.editInstallationBoatNumber.setText("1");
        try {
            installationHeaterActivity.currentSpaceValue = Integer.parseInt(((Editable) Objects.requireNonNull(installationHeaterActivity.editInstallationSpaceNumber.getText())).toString());
        } catch (NumberFormatException unused) {
            installationHeaterActivity.currentSpaceValue = 1;
        }
        try {
            installationHeaterActivity.currentBoatValue = Integer.parseInt(((Editable) Objects.requireNonNull(installationHeaterActivity.editInstallationBoatNumber.getText())).toString());
        } catch (NumberFormatException unused2) {
            installationHeaterActivity.currentBoatValue = 1;
        }
        installationHeaterActivity.editInstallationSpaceNumber.addTextChangedListener(new TextWatcher() { // from class: com.ddinform.advers.activities.installation.InstallationHeaterActivity.1
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                try {
                    InstallationHeaterActivity installationHeaterActivity2 = InstallationHeaterActivity.this;
                    installationHeaterActivity2.currentSpaceValue = Integer.parseInt(((Editable) Objects.requireNonNull(installationHeaterActivity2.editInstallationSpaceNumber.getText())).toString());
                } catch (NumberFormatException unused3) {
                    InstallationHeaterActivity.this.currentSpaceValue = 1;
                }
                if (((Editable) Objects.requireNonNull(InstallationHeaterActivity.this.editInstallationSpaceNumber.getText())).toString().equals("1")) {
                    InstallationHeaterActivity.this.spaceNumberDecrementButton.setAlpha(0.4f);
                    InstallationHeaterActivity.this.spaceNumberDecrementButton.setClickable(false);
                } else {
                    InstallationHeaterActivity.this.spaceNumberDecrementButton.setAlpha(1.0f);
                    InstallationHeaterActivity.this.spaceNumberDecrementButton.setClickable(true);
                }
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                String string = charSequence.toString();
                try {
                    InstallationHeaterActivity.this.currentSpaceValue = Integer.parseInt(string);
                } catch (NumberFormatException unused3) {
                }
                if (((Editable) Objects.requireNonNull(InstallationHeaterActivity.this.editInstallationSpaceNumber.getText())).toString().isEmpty()) {
                    InstallationHeaterActivity.this.buttonSendInstallationData.setAlpha(0.3f);
                    InstallationHeaterActivity.this.buttonSendInstallationData.setClickable(false);
                } else {
                    InstallationHeaterActivity.this.buttonSendInstallationData.setAlpha(1.0f);
                    InstallationHeaterActivity.this.buttonSendInstallationData.setClickable(true);
                }
                if (((Editable) Objects.requireNonNull(InstallationHeaterActivity.this.editInstallationSpaceNumber.getText())).toString().equals("1")) {
                    InstallationHeaterActivity.this.spaceNumberDecrementButton.setAlpha(0.4f);
                    InstallationHeaterActivity.this.spaceNumberDecrementButton.setClickable(false);
                } else {
                    InstallationHeaterActivity.this.spaceNumberDecrementButton.setAlpha(1.0f);
                    InstallationHeaterActivity.this.spaceNumberDecrementButton.setClickable(true);
                }
            }
        });
        installationHeaterActivity.editInstallationBoatNumber.addTextChangedListener(new TextWatcher() { // from class: com.ddinform.advers.activities.installation.InstallationHeaterActivity.2
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                try {
                    InstallationHeaterActivity installationHeaterActivity2 = InstallationHeaterActivity.this;
                    installationHeaterActivity2.currentBoatValue = Integer.parseInt(((Editable) Objects.requireNonNull(installationHeaterActivity2.editInstallationBoatNumber.getText())).toString());
                } catch (NumberFormatException unused3) {
                    InstallationHeaterActivity.this.currentBoatValue = 1;
                }
                if (((Editable) Objects.requireNonNull(InstallationHeaterActivity.this.editInstallationBoatNumber.getText())).toString().equals("1")) {
                    InstallationHeaterActivity.this.boatNumberDecrementButton.setAlpha(0.4f);
                    InstallationHeaterActivity.this.boatNumberDecrementButton.setClickable(false);
                } else {
                    InstallationHeaterActivity.this.boatNumberDecrementButton.setAlpha(1.0f);
                    InstallationHeaterActivity.this.boatNumberDecrementButton.setClickable(true);
                }
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                String string = charSequence.toString();
                try {
                    InstallationHeaterActivity.this.currentBoatValue = Integer.parseInt(string);
                } catch (NumberFormatException unused3) {
                }
                if (((Editable) Objects.requireNonNull(InstallationHeaterActivity.this.editInstallationBoatNumber.getText())).toString().isEmpty()) {
                    InstallationHeaterActivity.this.buttonSendInstallationData.setAlpha(0.3f);
                    InstallationHeaterActivity.this.buttonSendInstallationData.setClickable(false);
                } else {
                    InstallationHeaterActivity.this.buttonSendInstallationData.setAlpha(1.0f);
                    InstallationHeaterActivity.this.buttonSendInstallationData.setClickable(true);
                }
                if (((Editable) Objects.requireNonNull(InstallationHeaterActivity.this.editInstallationBoatNumber.getText())).toString().equals("1")) {
                    InstallationHeaterActivity.this.boatNumberDecrementButton.setAlpha(0.4f);
                    InstallationHeaterActivity.this.boatNumberDecrementButton.setClickable(false);
                } else {
                    InstallationHeaterActivity.this.boatNumberDecrementButton.setAlpha(1.0f);
                    InstallationHeaterActivity.this.boatNumberDecrementButton.setClickable(true);
                }
            }
        });
        installationHeaterActivity.spaceNumberIncrementButton.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.installation.InstallationHeaterActivity$$ExternalSyntheticLambda23
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m334x84a057a(view);
            }
        });
        installationHeaterActivity.spaceNumberDecrementButton.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.installation.InstallationHeaterActivity$$ExternalSyntheticLambda24
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m337x8a94ba59(view);
            }
        });
        installationHeaterActivity.boatNumberIncrementButton.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.installation.InstallationHeaterActivity$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m338xcdf6f38(view);
            }
        });
        installationHeaterActivity.boatNumberDecrementButton.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.installation.InstallationHeaterActivity$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m339x8f2a2417(view);
            }
        });
        Button button2 = (Button) findViewById(R.id.btn_enter_installation_data);
        installationHeaterActivity.buttonSendInstallationData = button2;
        button2.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.installation.InstallationHeaterActivity$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m340x1174d8f6(view);
            }
        });
        installationHeaterActivity.installationTypeBottomSheet = new InstallationTypeBottomSheet();
        installationHeaterActivity.carBrandsBottomSheet = new CarBrandsBottomSheet(installationHeaterActivity.vehicleCarBrands);
        installationHeaterActivity.carModelsBottomSheet = new CarModelsBottomSheet(installationHeaterActivity.vehicleCarModels);
        installationHeaterActivity.installationTypePicker.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.installation.InstallationHeaterActivity$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m342x160a42b4(view);
            }
        });
        installationHeaterActivity.installationCarBrandPicker.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.installation.InstallationHeaterActivity$$ExternalSyntheticLambda5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m344x1a9fac72(view);
            }
        });
        installationHeaterActivity.installationCarModelPicker.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.installation.InstallationHeaterActivity$$ExternalSyntheticLambda6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m336xd0aa5bd3(view);
            }
        });
        setBroadcast();
    }

    /* JADX INFO: renamed from: lambda$onCreate$0$com-ddinform-advers-activities-installation-InstallationHeaterActivity, reason: not valid java name */
    /* synthetic */ void m333x85ff509b() {
        new HelperHttp(this, Intents.INTENT_INSTALLATION_LOCATION, Intents.INTENT_VEHICLE_INSTALLATION_FORM, Intents.INTENT_VEHICLE_INSTALLATION_FORM, null).getHeaterForm(URL.HEATER_FORM);
        hidePreloader();
    }

    /* JADX INFO: renamed from: lambda$onCreate$1$com-ddinform-advers-activities-installation-InstallationHeaterActivity, reason: not valid java name */
    /* synthetic */ void m334x84a057a(View view) {
        int i = this.currentSpaceValue + 1;
        this.currentSpaceValue = i;
        this.editInstallationSpaceNumber.setText(String.valueOf(i));
    }

    /* JADX INFO: renamed from: lambda$onCreate$2$com-ddinform-advers-activities-installation-InstallationHeaterActivity, reason: not valid java name */
    /* synthetic */ void m337x8a94ba59(View view) {
        int i = this.currentSpaceValue;
        if (i > 1) {
            int i2 = i - 1;
            this.currentSpaceValue = i2;
            this.editInstallationSpaceNumber.setText(String.valueOf(i2));
        }
    }

    /* JADX INFO: renamed from: lambda$onCreate$3$com-ddinform-advers-activities-installation-InstallationHeaterActivity, reason: not valid java name */
    /* synthetic */ void m338xcdf6f38(View view) {
        int i = this.currentBoatValue + 1;
        this.currentBoatValue = i;
        this.editInstallationBoatNumber.setText(String.valueOf(i));
    }

    /* JADX INFO: renamed from: lambda$onCreate$4$com-ddinform-advers-activities-installation-InstallationHeaterActivity, reason: not valid java name */
    /* synthetic */ void m339x8f2a2417(View view) {
        int i = this.currentBoatValue;
        if (i > 1) {
            int i2 = i - 1;
            this.currentBoatValue = i2;
            this.editInstallationBoatNumber.setText(String.valueOf(i2));
        }
    }

    /* JADX INFO: renamed from: lambda$onCreate$5$com-ddinform-advers-activities-installation-InstallationHeaterActivity, reason: not valid java name */
    /* synthetic */ void m340x1174d8f6(View view) {
        sendInstallationData();
    }

    /* JADX INFO: renamed from: lambda$onCreate$7$com-ddinform-advers-activities-installation-InstallationHeaterActivity, reason: not valid java name */
    /* synthetic */ void m342x160a42b4(View view) {
        InstallationTypeBottomSheet installationTypeBottomSheet = new InstallationTypeBottomSheet();
        installationTypeBottomSheet.setOnItemSelectedListener(new InstallationTypeBottomSheet.OnItemSelectedListener() { // from class: com.ddinform.advers.activities.installation.InstallationHeaterActivity$$ExternalSyntheticLambda17
            @Override // com.ddinform.advers.sheets.InstallationTypeBottomSheet.OnItemSelectedListener
            public final void onItemSelected(String str) {
                this.f$0.m341x93bf8dd5(str);
            }
        });
        installationTypeBottomSheet.show(getSupportFragmentManager(), "InstallationTypeBottomSheet");
    }

    /* JADX INFO: renamed from: lambda$onCreate$6$com-ddinform-advers-activities-installation-InstallationHeaterActivity, reason: not valid java name */
    /* synthetic */ void m341x93bf8dd5(String str) {
        this.installationTypePicker.setBackgroundResource(R.drawable.closed_spinner_background);
        String[] stringArray = getResources().getStringArray(R.array.installation_types);
        if (Objects.equals(str, stringArray[0])) {
            this.installationTypePicker.setText(getResources().getString(R.string.installation_type_value_auto));
            this.linearCarBrand.setVisibility(0);
            this.linearSpaceNumber.setVisibility(8);
            this.linearBoatNumber.setVisibility(8);
            this.installationTypeValue = "car";
            resetCarBrandSpinnerPlaceholder();
            resetCarModelSpinnerPlaceholder();
            return;
        }
        if (Objects.equals(str, stringArray[1])) {
            this.installationTypePicker.setText(getResources().getString(R.string.installation_type_value_space));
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
            this.installationTypePicker.setText(getResources().getString(R.string.installation_type_value_boat));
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
            this.installationTypePicker.setText(getResources().getString(R.string.installation_type_value_not_selected));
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

    /* JADX INFO: renamed from: lambda$onCreate$9$com-ddinform-advers-activities-installation-InstallationHeaterActivity, reason: not valid java name */
    /* synthetic */ void m344x1a9fac72(View view) {
        CarBrandsBottomSheet carBrandsBottomSheet = new CarBrandsBottomSheet(this.vehicleCarBrands);
        carBrandsBottomSheet.setOnItemSelectedListener(new CarBrandsBottomSheet.OnItemSelectedListener() { // from class: com.ddinform.advers.activities.installation.InstallationHeaterActivity$$ExternalSyntheticLambda18
            @Override // com.ddinform.advers.sheets.CarBrandsBottomSheet.OnItemSelectedListener
            public final void onItemSelected(String str, int i) {
                this.f$0.m343x9854f793(str, i);
            }
        });
        carBrandsBottomSheet.show(getSupportFragmentManager(), "CarBrandsBottomSheet");
    }

    /* JADX INFO: renamed from: lambda$onCreate$8$com-ddinform-advers-activities-installation-InstallationHeaterActivity, reason: not valid java name */
    /* synthetic */ void m343x9854f793(String str, int i) {
        this.installationCarModelPicker.setText(R.string.installation_type_value_not_selected);
        this.buttonSendInstallationData.setAlpha(0.3f);
        this.buttonSendInstallationData.setClickable(false);
        this.installationCarBrandValue = String.valueOf(i);
        this.installationCarBrandPicker.setText(str);
        Control.carBrandName = str;
        this.vehicleCarModels.clear();
        new HelperHttp(getApplicationContext(), Intents.INTENT_INSTALLATION_LOCATION, Intents.INTENT_VEHICLE_MODELS, Intents.INTENT_VEHICLE_MODELS, null).getVehicleModels(URL.VEHICLES + this.installationCarBrandValue);
        this.linearCarModel.setVisibility(0);
        this.isFirstResetCarBrand = false;
        Control.isPlaceholderCarBrand = false;
        Control.initialCarBrandSelection = false;
    }

    /* JADX INFO: renamed from: lambda$onCreate$11$com-ddinform-advers-activities-installation-InstallationHeaterActivity, reason: not valid java name */
    /* synthetic */ void m336xd0aa5bd3(View view) {
        CarModelsBottomSheet carModelsBottomSheet = new CarModelsBottomSheet(this.vehicleCarModels);
        carModelsBottomSheet.setOnItemSelectedListener(new CarModelsBottomSheet.OnItemSelectedListener() { // from class: com.ddinform.advers.activities.installation.InstallationHeaterActivity$$ExternalSyntheticLambda19
            @Override // com.ddinform.advers.sheets.CarModelsBottomSheet.OnItemSelectedListener
            public final void onItemSelected(String str, int i) {
                this.f$0.m335x4e5fa6f4(str, i);
            }
        });
        carModelsBottomSheet.show(getSupportFragmentManager(), "CarModelsBottomSheet");
    }

    /* JADX INFO: renamed from: lambda$onCreate$10$com-ddinform-advers-activities-installation-InstallationHeaterActivity, reason: not valid java name */
    /* synthetic */ void m335x4e5fa6f4(String str, int i) {
        this.installationCarModelValue = String.valueOf(i);
        this.installationCarModelPicker.setText(str);
        Control.carModelName = str;
        this.buttonSendInstallationData.setAlpha(1.0f);
        this.buttonSendInstallationData.setClickable(true);
        Control.isPlaceholderCarModel = false;
        Control.initialCarModelSelection = false;
        this.isFirstResetCarModel = false;
    }

    public void setBroadcast() {
        this.br = new BroadcastReceiver() { // from class: com.ddinform.advers.activities.installation.InstallationHeaterActivity.3
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                Bundle extras = intent.getExtras();
                if (extras != null) {
                    String string = extras.getString(Intents.INTENT_HEATER_INFO_BLE_INSTALLATION, null);
                    if (string != null) {
                        InstallationHeaterActivity.this.parsingGetHeaterInfoBleInstallation(string);
                    }
                    String string2 = extras.getString(Intents.INTENT_VEHICLE_INSTALLATION_FORM);
                    if (string2 != null) {
                        InstallationHeaterActivity.this.parsingGetHeaterInstallationForm(string2);
                    }
                    String string3 = extras.getString(Intents.INTENT_VEHICLE_BRANDS);
                    if (string3 != null) {
                        InstallationHeaterActivity.this.parsingGetVehicleBrands(string3);
                    }
                    String string4 = extras.getString(Intents.INTENT_VEHICLE_MODELS);
                    if (string4 != null) {
                        InstallationHeaterActivity.this.parsingGetVehicleModels(string4);
                    }
                    if (extras.getString(Intents.INTENT_401_BLE, null) != null) {
                        InstallationHeaterActivity.this.handlerBle401();
                    }
                }
            }
        };
        IntentFilter intentFilter = new IntentFilter(Intents.INTENT_INSTALLATION_LOCATION);
        if (Build.VERSION.SDK_INT >= 34) {
            registerReceiver(this.br, intentFilter, 2);
        } else {
            registerReceiver(this.br, intentFilter);
        }
    }

    public void parsingGetHeaterInfoBleInstallation(String str) {
        JSONObject jSONObject = null;
        try {
            JSONObject jSONObject2 = new JSONObject(str);
            try {
                Log.i(TAG, "parsingGetHeaterInfoBleInstallation: " + str);
                HeaterInfo heaterInfo = new HeaterInfo();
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
                String strOptString = jSONObject2.optString("installation");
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
                SharedPreferences.Editor editorEdit = getSharedPreferences(getSharedPreferences(Terminal.APP_PREFERENCES, 0).getString(Preferences.KEY_SELECTED_DEVICE, Control.globalSelectedIdDevice), 0).edit();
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
                    Log.i(TAG, "parsingGetHeaterInfoBleInstallation, формат JSON не соответствует");
                    return;
                }
                Log.e(TAG, "parsingGetHeaterInfoBleInstallation, exception: " + e);
            }
        } catch (Exception e2) {
            e = e2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x00b7  */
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
                Log.i(TAG, "parsingGetHeaterInstallationForm installationTypeValue: " + this.installationTypeValue);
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
                    this.installationTypePicker.setText(getResources().getString(R.string.installation_type_value_auto));
                    this.installationCarBrandPicker.setText(string);
                    this.installationCarModelPicker.setText(string2);
                    this.linearCarBrand.setVisibility(0);
                    this.linearCarModel.setVisibility(0);
                    this.linearSpaceNumber.setVisibility(8);
                    this.linearBoatNumber.setVisibility(8);
                } else if (b == 1) {
                    this.installationTypePicker.setText(getResources().getString(R.string.installation_type_value_space));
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
                    this.installationTypePicker.setText(getResources().getString(R.string.installation_type_value_not_selected));
                    this.linearCarBrand.setVisibility(8);
                    this.linearCarModel.setVisibility(8);
                    this.linearSpaceNumber.setVisibility(8);
                    this.linearBoatNumber.setVisibility(8);
                } else {
                    this.installationTypePicker.setText(getResources().getString(R.string.installation_type_value_boat));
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
                if (this.installationCarModelPicker.getVisibility() == 0 && Control.isGetCarModelsOnce) {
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
            if (this.buttonSendInstallationData.getAlpha() == 1.0f) {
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
                return;
            }
            return;
        }
        if (this.buttonSendInstallationData.getAlpha() == 1.0f) {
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
            sendBroadcastToMainScreen();
            finish();
        }
    }

    public void sendBroadcastToMainScreen() {
        byte b = 0;
        SharedPreferences.Editor editorEdit = getSharedPreferences("user", 0).edit();
        editorEdit.putBoolean(Preferences.KEY_FIRST_LAUNCH, false);
        editorEdit.putBoolean(Preferences.KEY_SET_HEATER_INSTALLATION_FORM_FINISHED, true);
        editorEdit.putBoolean(Preferences.KEY_IS_LET_SHOW_MAIN_SCREEN, true);
        if (this.isBLE) {
            editorEdit.putBoolean(Preferences.KEY_SET_HEATER_INSTALLATION_BLE_FORM_FINISHED, true);
            editorEdit.putBoolean(Preferences.KEY_IS_CHECKED_BLE_DATA, true);
        }
        if (this.isDragonflyModem) {
            editorEdit.putBoolean(Preferences.KEY_SET_HEATER_INSTALLATION_DRAGONFLY_FORM_FINISHED, true);
        }
        editorEdit.apply();
        SharedPreferences.Editor editorEdit2 = getSharedPreferences(getSharedPreferences(Terminal.APP_PREFERENCES, 0).getString(Preferences.KEY_SELECTED_DEVICE, Control.globalSelectedIdDevice), 0).edit();
        editorEdit2.putString(Preferences.KEY_SAVED_INSTALLATION_TYPE, this.installationTypeValue);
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
                this.installationHeaterName = this.installationCarBrandPicker.getText().toString() + " " + this.installationCarModelPicker.getText().toString();
                editorEdit2.putString(Preferences.KEY_SAVED_CAR_BRAND, this.installationCarBrandPicker.getText().toString());
                editorEdit2.putString(Preferences.KEY_SAVED_CAR_MODEL, this.installationCarModelPicker.getText().toString());
                editorEdit2.apply();
                break;
            case 1:
                this.installationHeaterName = getResources().getString(R.string.installation_type_value_boat) + " " + ((Object) this.editInstallationBoatNumber.getText());
                editorEdit2.putString(Preferences.KEY_SAVED_BOAT_NUMBER, String.valueOf(this.editInstallationBoatNumber.getText()));
                editorEdit2.apply();
                break;
            case 2:
                this.installationHeaterName = getResources().getString(R.string.installation_type_value_space) + " " + ((Object) this.editInstallationSpaceNumber.getText());
                editorEdit2.putString(Preferences.KEY_SAVED_SPACE_NUMBER, String.valueOf(this.editInstallationSpaceNumber.getText()));
                editorEdit2.apply();
                break;
            default:
                if (Control.globalInstallationProductType != null && !Control.globalInstallationProductType.isEmpty()) {
                    this.installationHeaterName = Control.globalInstallationProductType;
                } else if (this.isBLE && Objects.equals(Control.globalInstallationProduct, "")) {
                    this.installationHeaterName = Control.connectedBleName;
                } else {
                    this.installationHeaterName = Control.globalInstallationProduct;
                }
                break;
        }
        Control.isHeaterFormFinished = true;
        Control.isGetCarModelsOnce = true;
        Intent intent = new Intent(Intents.MAIN_BROADCAST_ACTION);
        if (this.isDragonflyModem) {
            Intent intent2 = new Intent(this, (Class<?>) MainActivity.class);
            intent2.setFlags(603979776);
            intent.putExtra(Intents.INTENT_SHOW_MAIN_AFTER_INSTALLATION_LOCATION_DRAGONFLY, this.installationHeaterName);
            sendBroadcast(intent);
            startActivity(intent2);
            Log.i(TAG, "START ACTIVITY AFTER INSTALLATION");
        } else {
            intent.putExtra(Intents.INTENT_SHOW_MAIN_AFTER_INSTALLATION_LOCATION_BLE, this.installationHeaterName);
            sendBroadcast(intent);
        }
        Log.i(TAG, "installationTypeValue: " + this.installationTypeValue);
        Log.i(TAG, "installationHeaterName: " + this.installationHeaterName);
        finish();
        Control.connectedBleName = "";
    }

    private void setupInstallationTypeSpinner() {
        String str = this.installationTypeValue;
        str.hashCode();
        switch (str) {
            case "car":
                this.installationTypePicker.setText(R.string.installation_type_value_auto);
                break;
            case "boat":
                this.installationTypePicker.setText(R.string.installation_type_value_boat);
                break;
            case "space":
                this.installationTypePicker.setText(R.string.installation_type_value_space);
                break;
            default:
                this.installationTypePicker.setText(R.string.installation_type_value_not_selected);
                break;
        }
        this.installationTypeBottomSheet.setOnItemSelectedListener(new InstallationTypeBottomSheet.OnItemSelectedListener() { // from class: com.ddinform.advers.activities.installation.InstallationHeaterActivity$$ExternalSyntheticLambda20
            @Override // com.ddinform.advers.sheets.InstallationTypeBottomSheet.OnItemSelectedListener
            public final void onItemSelected(String str2) {
                this.f$0.m348xda2fb3df(str2);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$setupInstallationTypeSpinner$12$com-ddinform-advers-activities-installation-InstallationHeaterActivity, reason: not valid java name */
    /* synthetic */ void m348xda2fb3df(String str) {
        this.installationTypePicker.setBackgroundResource(R.drawable.closed_spinner_background);
        String[] stringArray = getResources().getStringArray(R.array.installation_types);
        if (Objects.equals(str, stringArray[0])) {
            this.installationTypePicker.setText(R.string.installation_type_value_auto);
            this.linearCarBrand.setVisibility(0);
            this.linearSpaceNumber.setVisibility(8);
            this.linearBoatNumber.setVisibility(8);
            this.installationTypeValue = "car";
            resetCarBrandSpinnerPlaceholder();
            resetCarModelSpinnerPlaceholder();
            return;
        }
        if (Objects.equals(str, stringArray[1])) {
            this.installationTypePicker.setText(R.string.installation_type_value_space);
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
            this.installationTypePicker.setText(R.string.installation_type_value_boat);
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
            this.installationTypePicker.setText(R.string.installation_type_value_not_selected);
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
        this.carBrandsBottomSheet.setOnItemSelectedListener(new CarBrandsBottomSheet.OnItemSelectedListener() { // from class: com.ddinform.advers.activities.installation.InstallationHeaterActivity$$ExternalSyntheticLambda16
            @Override // com.ddinform.advers.sheets.CarBrandsBottomSheet.OnItemSelectedListener
            public final void onItemSelected(String str, int i) {
                this.f$0.m350x61c3faca(str, i);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$setupVehicleCarSpinner$13$com-ddinform-advers-activities-installation-InstallationHeaterActivity, reason: not valid java name */
    /* synthetic */ void m350x61c3faca(String str, int i) {
        if (!this.isFirstOpenCarBrandSelection) {
            this.installationCarBrandValue = String.valueOf(i);
            Control.carBrandName = str;
            this.vehicleCarModels.clear();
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
        this.carModelsBottomSheet.setOnItemSelectedListener(new CarModelsBottomSheet.OnItemSelectedListener() { // from class: com.ddinform.advers.activities.installation.InstallationHeaterActivity$$ExternalSyntheticLambda21
            @Override // com.ddinform.advers.sheets.CarModelsBottomSheet.OnItemSelectedListener
            public final void onItemSelected(String str, int i) {
                this.f$0.m349x2018145f(str, i);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$setupVehicleCarModelsSpinner$14$com-ddinform-advers-activities-installation-InstallationHeaterActivity, reason: not valid java name */
    /* synthetic */ void m349x2018145f(String str, int i) {
        this.installationCarModelValue = String.valueOf(i);
        this.installationCarModelPicker.setText(str);
        Control.carModelName = str;
        this.buttonSendInstallationData.setAlpha(1.0f);
        this.buttonSendInstallationData.setClickable(true);
        Control.isPlaceholderCarModel = false;
        Control.initialCarModelSelection = false;
        this.isFirstResetCarModel = false;
    }

    public void handlerBle401() {
        InstallationHeaterActivity installationHeaterActivity;
        if (Control.serverAuthHeadTokenWithFKCode == 200 || !this.isFixBle401) {
            return;
        }
        if (this.isBLE) {
            installationHeaterActivity = this;
            new HelperHttp(installationHeaterActivity, "", "", "", null).headTokenWithFkRequest(URL.HEAD_TOKEN);
            Log.i(TAG, "handlerBle401");
        } else {
            installationHeaterActivity = this;
        }
        installationHeaterActivity.isFixBle401 = false;
    }

    private void executeWhenGetInfo(final Runnable runnable) {
        this.handler.postDelayed(new Runnable() { // from class: com.ddinform.advers.activities.installation.InstallationHeaterActivity.4
            @Override // java.lang.Runnable
            public void run() {
                if (InstallationHeaterActivity.this.isForcedHideTimerExpired) {
                    Log.i(InstallationHeaterActivity.TAG, "executeWhenGetInfo: остановлен по тайм-ауту принудительного скрытия");
                    return;
                }
                if (Control.serverGetHeaterInfoCode == 200) {
                    new Handler(Looper.getMainLooper()).postDelayed(runnable, 100L);
                    return;
                }
                if (InstallationHeaterActivity.this.isBLE && InstallationHeaterActivity.this.isShowPreloader) {
                    InstallationHeaterActivity.this.showPreloader();
                    if (InstallationHeaterActivity.this.isShowLoading) {
                        Toast.makeText(InstallationHeaterActivity.this.getApplicationContext(), "Загрузка данных...", 0).show();
                        InstallationHeaterActivity.this.isShowLoading = false;
                    }
                }
                InstallationHeaterActivity.this.handler.postDelayed(this, 100L);
            }
        }, 1000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showPreloader() {
        this.preloaderBar.setVisibility(0);
        this.installationCardLayout.setVisibility(8);
        this.buttonSendInstallationData.setVisibility(8);
        this.relativeDoneButton.setVisibility(8);
    }

    private void hidePreloader() {
        this.isShowPreloader = false;
        this.buttonSendInstallationData.setVisibility(0);
        this.preloaderBar.setVisibility(8);
        this.installationCardLayout.setVisibility(0);
        this.relativeDoneButton.setVisibility(0);
    }

    public void resetCarBrandSpinnerPlaceholder() {
        this.isResetCarBrand = true;
        Control.initialCarBrandSelection = true;
        setupVehicleCarSpinner();
        this.installationCarBrandPicker.setText(R.string.installation_type_value_not_selected);
        this.buttonSendInstallationData.setAlpha(0.3f);
        this.buttonSendInstallationData.setClickable(false);
    }

    public void resetCarModelSpinnerPlaceholder() {
        this.isResetCarModel = true;
        Control.initialCarModelSelection = true;
        setupVehicleCarModelsSpinner();
        this.installationCarModelPicker.setText(R.string.installation_type_value_not_selected);
        this.buttonSendInstallationData.setAlpha(0.3f);
        this.buttonSendInstallationData.setClickable(false);
    }

    private void scheduleForceHidePreloader() {
        Runnable runnable = this.forceHideRunnable;
        if (runnable != null) {
            this.forceHideHandler.removeCallbacks(runnable);
        }
        this.isForcedHideTimerExpired = false;
        Runnable runnable2 = new Runnable() { // from class: com.ddinform.advers.activities.installation.InstallationHeaterActivity$$ExternalSyntheticLambda11
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m347xacc24b34();
            }
        };
        this.forceHideRunnable = runnable2;
        this.forceHideHandler.postDelayed(runnable2, 10000L);
    }

    /* JADX INFO: renamed from: lambda$scheduleForceHidePreloader$15$com-ddinform-advers-activities-installation-InstallationHeaterActivity, reason: not valid java name */
    /* synthetic */ void m347xacc24b34() {
        Log.i(TAG, "scheduleForceHidePreloader: проверка по тайм-ауту, code=" + Control.serverGetHeaterInfoCode);
        if (Control.serverGetHeaterInfoCode != 200) {
            Log.i(TAG, "scheduleForceHidePreloader: принудительное скрытие прелоадера");
            this.isForcedHideTimerExpired = true;
            this.handler.removeCallbacksAndMessages(null);
            hidePreloader();
            Button button = this.buttonSendInstallationData;
            if (button != null) {
                button.setAlpha(1.0f);
                this.buttonSendInstallationData.setClickable(true);
            }
            Button button2 = this.installationTypePicker;
            if (button2 != null) {
                button2.setText(getResources().getString(R.string.installation_type_value_not_selected));
            }
            LinearLayout linearLayout = this.linearCarBrand;
            if (linearLayout != null) {
                linearLayout.setVisibility(8);
            }
            LinearLayout linearLayout2 = this.linearCarModel;
            if (linearLayout2 != null) {
                linearLayout2.setVisibility(8);
            }
            LinearLayout linearLayout3 = this.linearSpaceNumber;
            if (linearLayout3 != null) {
                linearLayout3.setVisibility(8);
            }
            LinearLayout linearLayout4 = this.linearBoatNumber;
            if (linearLayout4 != null) {
                linearLayout4.setVisibility(8);
            }
            Toast.makeText(getApplicationContext(), "Нет связи с интернетом или сервером", 1).show();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStart() {
        super.onStart();
        isAction = true;
        Control.isAddingDeviceInSearchBleMode = false;
        if (this.isBLE) {
            new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.ddinform.advers.activities.installation.InstallationHeaterActivity$$ExternalSyntheticLambda14
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m345xfd8bd89c();
                }
            }, 4000L);
        } else {
            new HelperHttp(getApplicationContext(), Intents.INTENT_INSTALLATION_LOCATION, Intents.INTENT_INSTALLATION_LOCATION, Intents.INTENT_INSTALLATION_LOCATION, null).getHeaterInfo(URL.HEATER_INFO, TAG);
        }
        if (this.isBLE) {
            new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.ddinform.advers.activities.installation.InstallationHeaterActivity$$ExternalSyntheticLambda15
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m346x7fd68d7b();
                }
            }, 5000L);
        }
        if (this.isBLE || this.isDragonflyModem) {
            scheduleForceHidePreloader();
        }
    }

    /* JADX INFO: renamed from: lambda$onStart$16$com-ddinform-advers-activities-installation-InstallationHeaterActivity, reason: not valid java name */
    /* synthetic */ void m345xfd8bd89c() {
        new HelperHttp(getApplicationContext(), Intents.INTENT_INSTALLATION_LOCATION, Intents.INTENT_INSTALLATION_LOCATION, Intents.INTENT_INSTALLATION_LOCATION, null).getHeaterInfo(URL.HEATER_INFO, TAG);
    }

    /* JADX INFO: renamed from: lambda$onStart$17$com-ddinform-advers-activities-installation-InstallationHeaterActivity, reason: not valid java name */
    /* synthetic */ void m346x7fd68d7b() {
        if (Control.serverGetHeaterInfoCode == 500) {
            checkAndSendBleData();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStop() {
        super.onStop();
        isAction = false;
        Control.installationFormFinished = true;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        this.handler.removeCallbacksAndMessages(null);
        this.forceHideHandler.removeCallbacksAndMessages(null);
        BroadcastReceiver broadcastReceiver = this.br;
        if (broadcastReceiver != null) {
            try {
                unregisterReceiver(broadcastReceiver);
            } catch (IllegalArgumentException unused) {
            }
            this.br = null;
        }
    }

    private void checkAndSendBleData() {
        if (Control.isActualBleVersion) {
            Log.i(TAG, "checkAndSendBleData Control.globalBleHeaterSerialNumber: " + Control.globalBleHeaterSerialNumber);
            Log.i(TAG, "checkAndSendBleData Control.globalVersionPanel: " + Control.globalVersionPanel);
            if (!Objects.equals(Control.globalBleHeaterSerialNumber, "") && !Objects.equals(Control.globalVersionPanel, "-.-.-.-")) {
                new HelperHttp(this, "", Intents.INTENT_HEAD_TOKEN_ENDPOINT, Intents.INTENT_HEAD_TOKEN_ENDPOINT, null).headTokenWithSerialNumberAndVersionRequest(URL.HEAD_TOKEN);
                new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.ddinform.advers.activities.installation.InstallationHeaterActivity$$ExternalSyntheticLambda7
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.m327x131db225();
                    }
                }, 1000L);
                new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.ddinform.advers.activities.installation.InstallationHeaterActivity$$ExternalSyntheticLambda8
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.m328x95686704();
                    }
                }, 1500L);
                return;
            } else {
                new HelperHttp(this, Intents.MAIN_BROADCAST_ACTION, Intents.INTENT_HEAD_TOKEN_NO_SERIAL_NUMBER, Intents.INTENT_HEAD_TOKEN_NO_SERIAL_NUMBER, null).headTokenWithVersionOnlyRequest(URL.HEAD_TOKEN);
                new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.ddinform.advers.activities.installation.InstallationHeaterActivity$$ExternalSyntheticLambda9
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.m329xc7d3f22e();
                    }
                }, 1000L);
                new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.ddinform.advers.activities.installation.InstallationHeaterActivity$$ExternalSyntheticLambda10
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.m330x4a1ea70d();
                    }
                }, 1500L);
                return;
            }
        }
        Log.i(TAG, "NO isActualBleVersion Control.globalVersionHeater: " + Control.globalVersionHeater);
        Log.i(TAG, "NO isActualBleVersion Control.globalVersionPanel: " + Control.globalVersionPanel);
        if (Objects.equals(Control.globalVersionHeater, "") || Objects.equals(Control.globalVersionPanel, "-.-.-.-")) {
            return;
        }
        new HelperHttp(this, Intents.MAIN_BROADCAST_ACTION, Intents.INTENT_HEAD_TOKEN_NO_SERIAL_NUMBER, Intents.INTENT_HEAD_TOKEN_NO_SERIAL_NUMBER, null).headTokenWithVersionOnlyRequest(URL.HEAD_TOKEN);
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.ddinform.advers.activities.installation.InstallationHeaterActivity$$ExternalSyntheticLambda12
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m331xcc695bec();
            }
        }, 1000L);
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.ddinform.advers.activities.installation.InstallationHeaterActivity$$ExternalSyntheticLambda13
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m332x4eb410cb();
            }
        }, 1500L);
    }

    /* JADX INFO: renamed from: lambda$checkAndSendBleData$18$com-ddinform-advers-activities-installation-InstallationHeaterActivity, reason: not valid java name */
    /* synthetic */ void m327x131db225() {
        if (Control.serverAuthHeadTokenCode == 409) {
            new HelperHttp(this, "", Intents.INTENT_HEAD_TOKEN_ENDPOINT, Intents.INTENT_HEAD_TOKEN_ENDPOINT, null).headTokenWithSerialNumberAndVersionRequest(URL.HEAD_TOKEN);
        }
    }

    /* JADX INFO: renamed from: lambda$checkAndSendBleData$19$com-ddinform-advers-activities-installation-InstallationHeaterActivity, reason: not valid java name */
    /* synthetic */ void m328x95686704() {
        if (Control.serverAuthHeadTokenCode == 200) {
            new HelperHttp(this, Intents.INTENT_INSTALLATION_LOCATION, Intents.INTENT_INSTALLATION_LOCATION, Intents.INTENT_INSTALLATION_LOCATION, null).getHeaterInfo(URL.HEATER_INFO, TAG);
        }
    }

    /* JADX INFO: renamed from: lambda$checkAndSendBleData$20$com-ddinform-advers-activities-installation-InstallationHeaterActivity, reason: not valid java name */
    /* synthetic */ void m329xc7d3f22e() {
        if (Control.serverAuthHeadTokenCode == 409) {
            new HelperHttp(this, Intents.MAIN_BROADCAST_ACTION, Intents.INTENT_HEAD_TOKEN_NO_SERIAL_NUMBER, Intents.INTENT_HEAD_TOKEN_NO_SERIAL_NUMBER, null).headTokenWithVersionOnlyRequest(URL.HEAD_TOKEN);
        }
    }

    /* JADX INFO: renamed from: lambda$checkAndSendBleData$21$com-ddinform-advers-activities-installation-InstallationHeaterActivity, reason: not valid java name */
    /* synthetic */ void m330x4a1ea70d() {
        if (Control.serverAuthHeadTokenCode == 200) {
            new HelperHttp(this, Intents.INTENT_INSTALLATION_LOCATION, Intents.INTENT_INSTALLATION_LOCATION, Intents.INTENT_INSTALLATION_LOCATION, null).getHeaterInfo(URL.HEATER_INFO, TAG);
        }
    }

    /* JADX INFO: renamed from: lambda$checkAndSendBleData$22$com-ddinform-advers-activities-installation-InstallationHeaterActivity, reason: not valid java name */
    /* synthetic */ void m331xcc695bec() {
        if (Control.serverAuthHeadTokenCode == 409) {
            new HelperHttp(this, Intents.MAIN_BROADCAST_ACTION, Intents.INTENT_HEAD_TOKEN_NO_SERIAL_NUMBER, Intents.INTENT_HEAD_TOKEN_NO_SERIAL_NUMBER, null).headTokenWithVersionOnlyRequest(URL.HEAD_TOKEN);
        }
    }

    /* JADX INFO: renamed from: lambda$checkAndSendBleData$23$com-ddinform-advers-activities-installation-InstallationHeaterActivity, reason: not valid java name */
    /* synthetic */ void m332x4eb410cb() {
        if (Control.serverAuthHeadTokenCode == 200) {
            new HelperHttp(this, Intents.INTENT_INSTALLATION_LOCATION, Intents.INTENT_INSTALLATION_LOCATION, Intents.INTENT_INSTALLATION_LOCATION, null).getHeaterInfo(URL.HEATER_INFO, TAG);
        }
    }
}

package com.ddinform.advers.activities.profile;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.ColorStateList;
import android.net.Uri;
import android.os.Bundle;
import android.text.Editable;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import com.ddinform.advers.BuildConfig;
import com.ddinform.advers.Control;
import com.ddinform.advers.R;
import com.ddinform.advers.utils.domain.Intents;
import com.ddinform.advers.utils.domain.Preferences;
import com.ddinform.advers.utils.extensions.StatusBarUtils;
import com.ddinform.advers.utils.extensions.TextChangedListener;
import java.util.Objects;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public class ProfileActivity extends AppCompatActivity {
    public static final String BROADCAST_ACTION = "com.ddinform.advers.activities.profile.ProfileActivity";
    private static final String TAG = "ProfileActivity";
    public static boolean isAction;
    BroadcastReceiver br;
    String idSelectedDevice;
    boolean isDragonflyModem;
    boolean isECO;
    boolean isEditablePhone1;
    boolean isEditablePhone2;
    boolean isEditablePhone3;
    boolean isEditablePhone4;
    boolean isEditablePhone5;
    boolean isEditablePhoneBalance;
    boolean isEditablePhoneModem;
    boolean isEditableTimezone;
    boolean isInfiniteScreenPressed;
    LinearLayout linearDarkMode;
    LinearLayout linearLightMode;
    LinearLayout linearModemNumbers;
    LinearLayout linearSystemTheme;

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }
        StatusBarUtils.setupTransparentStatusBar(this);
        setRequestedOrientation(1);
        setContentView(R.layout.activity_profile);
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            this.idSelectedDevice = extras.getString(Intents.INTENT_SELECTED_DEVICE_ID);
        }
        this.linearSystemTheme = (LinearLayout) findViewById(R.id.linear_system_theme);
        this.linearLightMode = (LinearLayout) findViewById(R.id.linear_light_mode);
        this.linearDarkMode = (LinearLayout) findViewById(R.id.linear_dark_mode);
        this.linearSystemTheme.setVisibility(8);
        this.linearLightMode.setVisibility(8);
        this.linearDarkMode.setVisibility(8);
        Log.i(TAG, "WHAT IS SELECTED DEVICE ID: " + this.idSelectedDevice);
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(ContextCompat.getColor(this, R.color.hint_color));
        SharedPreferences sharedPreferences = getSharedPreferences("user", 0);
        boolean z = sharedPreferences.getBoolean("STATE_INFINITE_SCREEN_PRESSED", false);
        this.isInfiniteScreenPressed = z;
        setInfiniteScreenMode(z);
        this.isDragonflyModem = sharedPreferences.getBoolean(Preferences.KEY_MODEM_DRAGONFLY, false);
        this.isECO = sharedPreferences.getBoolean(Preferences.KEY_MODEM_ECO_DEVICE, false);
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.linear_modem_numbers);
        this.linearModemNumbers = linearLayout;
        if (this.isECO) {
            linearLayout.setVisibility(0);
        } else {
            linearLayout.setVisibility(8);
        }
        String[] stringArray = getResources().getStringArray(R.array.time_zones);
        ((ImageButton) findViewById(R.id.icon_back)).setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.profile.ProfileActivity$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m353xeea1eaf6(view);
            }
        });
        ((ImageButton) findViewById(R.id.showContacts)).setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.profile.ProfileActivity$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m354xefd83dd5(view);
            }
        });
        ((ImageButton) findViewById(R.id.showPolitics)).setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.profile.ProfileActivity$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m355xf10e90b4(view);
            }
        });
        ((TextView) findViewById(R.id.app_version)).setText(BuildConfig.VERSION_NAME);
        final Switch r6 = (Switch) findViewById(R.id.switch_easy_mode);
        SharedPreferences sharedPreferences2 = getSharedPreferences(this.idSelectedDevice, 0);
        r6.setChecked(sharedPreferences.getBoolean("STATE_SIMPLE_THEME", false));
        r6.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.profile.ProfileActivity$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m356xf244e393(r6, view);
            }
        });
        final Switch r7 = (Switch) findViewById(R.id.switch_contrast_mode);
        r7.setChecked(sharedPreferences.getBoolean("STATE_CONTRAST_THEME", false));
        r7.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.profile.ProfileActivity$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m357xf37b3672(r7, view);
            }
        });
        final Switch r8 = (Switch) findViewById(R.id.switch_short);
        r8.setChecked(sharedPreferences.getBoolean("STATE_SHORT_PRESSED", true));
        r8.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.profile.ProfileActivity$$ExternalSyntheticLambda5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m358xf4b18951(r8, view);
            }
        });
        Switch r9 = (Switch) findViewById(R.id.switch_dark_theme);
        Switch r10 = (Switch) findViewById(R.id.switch_light_theme);
        Switch r11 = (Switch) findViewById(R.id.switch_system_theme);
        sharedPreferences.getBoolean("STATE_DARK_PRESSED", false);
        r9.setChecked(false);
        sharedPreferences.getBoolean("STATE_LIGHT_PRESSED", false);
        r10.setChecked(false);
        sharedPreferences.getBoolean("STATE_SYSTEM_PRESSED", true);
        r11.setChecked(true);
        final Switch r12 = (Switch) findViewById(R.id.switch_infinite_screen);
        r12.setChecked(sharedPreferences.getBoolean("STATE_INFINITE_SCREEN_PRESSED", false));
        r12.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.profile.ProfileActivity$$ExternalSyntheticLambda6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m360xf71e2f0f(r12, view);
            }
        });
        String string = sharedPreferences2.getString("TEXT_PHONE_BALANCE", "");
        EditText editText = (EditText) findViewById(R.id.text_phone_balance);
        editText.setBackgroundTintList(colorStateListValueOf);
        if (string.equals("----")) {
            string = "";
        }
        editText.setText(string);
        editText.addTextChangedListener(new TextChangedListener<EditText>(editText) { // from class: com.ddinform.advers.activities.profile.ProfileActivity.1
            @Override // com.ddinform.advers.utils.extensions.TextChangedListener
            public void onTextChanged(EditText editText2, Editable editable) {
                Log.i(ProfileActivity.TAG, "Command12Fix: 5");
                ProfileActivity.this.isEditablePhoneBalance = true;
                Control.isPhonesChanged = true;
            }
        });
        String string2 = sharedPreferences2.getString("TEXT_PHONE_MODEM", "");
        EditText editText2 = (EditText) findViewById(R.id.text_phone_modem);
        editText2.setBackgroundTintList(colorStateListValueOf);
        editText2.setText(string2);
        editText2.addTextChangedListener(new TextChangedListener<EditText>(editText2) { // from class: com.ddinform.advers.activities.profile.ProfileActivity.2
            @Override // com.ddinform.advers.utils.extensions.TextChangedListener
            public void onTextChanged(EditText editText3, Editable editable) {
                ProfileActivity.this.isEditablePhoneModem = true;
                Control.isPhonesChanged = true;
            }
        });
        String string3 = sharedPreferences2.getString("TEXT_PHONE_1", "");
        if (string3.equals("----")) {
            string3 = "";
        }
        if (string3.isEmpty()) {
            string3 = "";
        } else if (this.isDragonflyModem) {
            if (string3.charAt(0) == '7') {
                string3 = string3.substring(1);
            }
        } else {
            if (string3.charAt(0) == '+') {
                string3 = string3.substring(2);
            }
            if (string3.charAt(0) == '7') {
                string3 = string3.substring(1);
            }
        }
        EditText editText3 = (EditText) findViewById(R.id.text_phone_1);
        editText3.setBackgroundTintList(colorStateListValueOf);
        editText3.setText(string3);
        editText3.addTextChangedListener(new TextChangedListener<EditText>(editText3) { // from class: com.ddinform.advers.activities.profile.ProfileActivity.3
            @Override // com.ddinform.advers.utils.extensions.TextChangedListener
            public void onTextChanged(EditText editText4, Editable editable) {
                ProfileActivity.this.isEditablePhone1 = true;
                Control.isPhonesChanged = true;
            }
        });
        String string4 = sharedPreferences2.getString("TEXT_PHONE_2", "");
        if (string4.equals("----")) {
            string4 = "";
        }
        if (string4.isEmpty()) {
            string4 = "";
        } else if (this.isDragonflyModem) {
            if (string4.charAt(0) == '7') {
                string4 = string4.substring(1);
            }
        } else {
            if (string4.charAt(0) == '+') {
                string4 = string4.substring(2);
            }
            if (string4.charAt(0) == '7') {
                string4 = string4.substring(1);
            }
        }
        EditText editText4 = (EditText) findViewById(R.id.text_phone_2);
        editText4.setBackgroundTintList(colorStateListValueOf);
        editText4.setText(string4);
        editText4.addTextChangedListener(new TextChangedListener<EditText>(editText4) { // from class: com.ddinform.advers.activities.profile.ProfileActivity.4
            @Override // com.ddinform.advers.utils.extensions.TextChangedListener
            public void onTextChanged(EditText editText5, Editable editable) {
                ProfileActivity.this.isEditablePhone2 = true;
                Control.isPhonesChanged = true;
            }
        });
        String string5 = sharedPreferences2.getString("TEXT_PHONE_3", "");
        if (string5.equals("----")) {
            string5 = "";
        }
        if (string5.isEmpty()) {
            string5 = "";
        } else if (this.isDragonflyModem) {
            if (string5.charAt(0) == '7') {
                string5 = string5.substring(1);
            }
        } else {
            if (string5.charAt(0) == '+') {
                string5 = string5.substring(2);
            }
            if (string5.charAt(0) == '7') {
                string5 = string5.substring(1);
            }
        }
        EditText editText5 = (EditText) findViewById(R.id.text_phone_3);
        editText5.setBackgroundTintList(colorStateListValueOf);
        editText5.setText(string5);
        editText5.addTextChangedListener(new TextChangedListener<EditText>(editText5) { // from class: com.ddinform.advers.activities.profile.ProfileActivity.5
            @Override // com.ddinform.advers.utils.extensions.TextChangedListener
            public void onTextChanged(EditText editText6, Editable editable) {
                ProfileActivity.this.isEditablePhone3 = true;
                Control.isPhonesChanged = true;
            }
        });
        String string6 = sharedPreferences2.getString("TEXT_PHONE_4", "");
        if (string6.equals("----")) {
            string6 = "";
        }
        if (string6.isEmpty()) {
            string6 = "";
        } else if (this.isDragonflyModem) {
            if (string6.charAt(0) == '7') {
                string6 = string6.substring(1);
            }
        } else {
            if (string6.charAt(0) == '+') {
                string6 = string6.substring(2);
            }
            if (string6.charAt(0) == '7') {
                string6 = string6.substring(1);
            }
        }
        EditText editText6 = (EditText) findViewById(R.id.text_phone_4);
        editText6.setText(string6);
        editText6.addTextChangedListener(new TextChangedListener<EditText>(editText6) { // from class: com.ddinform.advers.activities.profile.ProfileActivity.6
            @Override // com.ddinform.advers.utils.extensions.TextChangedListener
            public void onTextChanged(EditText editText7, Editable editable) {
                ProfileActivity.this.isEditablePhone4 = true;
                Control.isPhonesChanged = true;
            }
        });
        String string7 = sharedPreferences2.getString("TEXT_PHONE_5", "");
        if (string7.equals("----")) {
            string7 = "";
        }
        if (string7.isEmpty()) {
            string7 = "";
        } else if (this.isDragonflyModem) {
            if (string7.charAt(0) == '7') {
                string7 = string7.substring(1);
            }
        } else {
            if (string7.charAt(0) == '+') {
                string7 = string7.substring(2);
            }
            if (string7.charAt(0) == '7') {
                string7 = string7.substring(1);
            }
        }
        EditText editText7 = (EditText) findViewById(R.id.text_phone_5);
        editText7.setText(string7);
        editText7.addTextChangedListener(new TextChangedListener<EditText>(editText7) { // from class: com.ddinform.advers.activities.profile.ProfileActivity.7
            @Override // com.ddinform.advers.utils.extensions.TextChangedListener
            public void onTextChanged(EditText editText8, Editable editable) {
                ProfileActivity.this.isEditablePhone5 = true;
                Control.isPhonesChanged = true;
            }
        });
        ((TextView) findViewById(R.id.profileBalance)).setText(sharedPreferences2.getString(Preferences.KEY_PHONE_BALANCE_VALUE, ""));
        Spinner spinner = (Spinner) findViewById(R.id.time_zone_picker);
        TimeZoneAdapter timeZoneAdapter = new TimeZoneAdapter(this, R.layout.timezone_row, stringArray);
        timeZoneAdapter.setDropDownViewResource(R.layout.timezone_row);
        spinner.setAdapter((SpinnerAdapter) timeZoneAdapter);
        String string8 = sharedPreferences2.getString("TIMEZONE", "");
        string8.hashCode();
        switch (string8) {
            case "2":
                spinner.setSelection(0, true);
                break;
            case "3":
                spinner.setSelection(1, true);
                break;
            case "4":
                spinner.setSelection(2, true);
                break;
            case "5":
                spinner.setSelection(3, true);
                break;
            case "6":
                spinner.setSelection(4, true);
                break;
            case "7":
                spinner.setSelection(5, true);
                break;
            case "8":
                spinner.setSelection(6, true);
                break;
            case "9":
                spinner.setSelection(7, true);
                break;
            case "10":
                spinner.setSelection(8, true);
                break;
            case "11":
                spinner.setSelection(9, true);
                break;
            case "12":
                spinner.setSelection(10, true);
                break;
        }
        spinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() { // from class: com.ddinform.advers.activities.profile.ProfileActivity.8
            @Override // android.widget.AdapterView.OnItemSelectedListener
            public void onNothingSelected(AdapterView<?> adapterView) {
            }

            @Override // android.widget.AdapterView.OnItemSelectedListener
            public void onItemSelected(AdapterView<?> adapterView, View view, int i, long j) {
                ProfileActivity.this.isEditableTimezone = true;
                String[] stringArray2 = ProfileActivity.this.getResources().getStringArray(R.array.time_zones);
                Intent intent = new Intent(Intents.MAIN_BROADCAST_ACTION);
                if (Objects.equals(stringArray2[i], stringArray2[0])) {
                    intent.putExtra("TIMEZONE", "2");
                } else if (Objects.equals(stringArray2[i], stringArray2[1])) {
                    intent.putExtra("TIMEZONE", "3");
                } else if (Objects.equals(stringArray2[i], stringArray2[2])) {
                    intent.putExtra("TIMEZONE", "4");
                } else if (Objects.equals(stringArray2[i], stringArray2[3])) {
                    intent.putExtra("TIMEZONE", "5");
                } else if (Objects.equals(stringArray2[i], stringArray2[4])) {
                    intent.putExtra("TIMEZONE", "6");
                } else if (Objects.equals(stringArray2[i], stringArray2[5])) {
                    intent.putExtra("TIMEZONE", "7");
                } else if (Objects.equals(stringArray2[i], stringArray2[6])) {
                    intent.putExtra("TIMEZONE", "8");
                } else if (Objects.equals(stringArray2[i], stringArray2[7])) {
                    intent.putExtra("TIMEZONE", "9");
                } else if (Objects.equals(stringArray2[i], stringArray2[8])) {
                    intent.putExtra("TIMEZONE", "10");
                } else if (Objects.equals(stringArray2[i], stringArray2[9])) {
                    intent.putExtra("TIMEZONE", "11");
                } else if (Objects.equals(stringArray2[i], stringArray2[10])) {
                    intent.putExtra("TIMEZONE", "12");
                }
                ProfileActivity.this.sendBroadcast(intent);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$onCreate$0$com-ddinform-advers-activities-profile-ProfileActivity, reason: not valid java name */
    /* synthetic */ void m353xeea1eaf6(View view) {
        onClickClose();
    }

    /* JADX INFO: renamed from: lambda$onCreate$1$com-ddinform-advers-activities-profile-ProfileActivity, reason: not valid java name */
    /* synthetic */ void m354xefd83dd5(View view) {
        onClickContacts();
    }

    /* JADX INFO: renamed from: lambda$onCreate$2$com-ddinform-advers-activities-profile-ProfileActivity, reason: not valid java name */
    /* synthetic */ void m355xf10e90b4(View view) {
        showPolitics();
    }

    /* JADX INFO: renamed from: lambda$onCreate$3$com-ddinform-advers-activities-profile-ProfileActivity, reason: not valid java name */
    /* synthetic */ void m356xf244e393(Switch r2, View view) {
        boolean zIsChecked = r2.isChecked();
        Intent intent = new Intent(Intents.MAIN_BROADCAST_ACTION);
        intent.putExtra("STATE_SIMPLE_THEME", zIsChecked ? 1 : 0);
        sendBroadcast(intent);
    }

    /* JADX INFO: renamed from: lambda$onCreate$4$com-ddinform-advers-activities-profile-ProfileActivity, reason: not valid java name */
    /* synthetic */ void m357xf37b3672(Switch r2, View view) {
        boolean zIsChecked = r2.isChecked();
        Intent intent = new Intent(Intents.MAIN_BROADCAST_ACTION);
        intent.putExtra("STATE_CONTRAST_THEME", zIsChecked ? 1 : 0);
        sendBroadcast(intent);
    }

    /* JADX INFO: renamed from: lambda$onCreate$5$com-ddinform-advers-activities-profile-ProfileActivity, reason: not valid java name */
    /* synthetic */ void m358xf4b18951(Switch r2, View view) {
        boolean zIsChecked = r2.isChecked();
        Intent intent = new Intent(Intents.MAIN_BROADCAST_ACTION);
        intent.putExtra("STATE_SHORT_PRESSED", zIsChecked ? 1 : 0);
        sendBroadcast(intent);
    }

    /* JADX INFO: renamed from: lambda$onCreate$7$com-ddinform-advers-activities-profile-ProfileActivity, reason: not valid java name */
    /* synthetic */ void m360xf71e2f0f(Switch r2, View view) {
        boolean zIsChecked = r2.isChecked();
        Intent intent = new Intent(Intents.MAIN_BROADCAST_ACTION);
        intent.putExtra("STATE_INFINITE_SCREEN_PRESSED", zIsChecked ? 1 : 0);
        sendBroadcast(intent);
        runOnUiThread(new Runnable() { // from class: com.ddinform.advers.activities.profile.ProfileActivity$$ExternalSyntheticLambda7
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m359xf5e7dc30();
            }
        });
    }

    /* JADX INFO: renamed from: lambda$onCreate$6$com-ddinform-advers-activities-profile-ProfileActivity, reason: not valid java name */
    /* synthetic */ void m359xf5e7dc30() {
        Toast.makeText(getApplicationContext(), R.string.toast_infinite_screen_changed_after_restart, 0).show();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        Control.onClickCloseProfile = false;
        Control.showSuccessSaved = true;
        Control.isPhonesChanged = false;
        Control.serverPhonesCode = 0;
        Control.getPhonesState = 0;
        this.isEditableTimezone = false;
        this.isEditablePhoneBalance = false;
        this.isEditablePhone1 = false;
        this.isEditablePhone2 = false;
        this.isEditablePhone3 = false;
        this.isEditablePhone4 = false;
        this.isEditablePhone5 = false;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        EditText editText;
        EditText editText2;
        EditText editText3;
        super.onStop();
        Control.isProfileClosed = true;
        Control.showLoadProfileToastOnce = true;
        Control.isCheckPhonesSet = false;
        isAction = false;
        String str = "----";
        if (this.isEditablePhoneBalance && (editText3 = (EditText) findViewById(R.id.text_phone_balance)) != null) {
            Intent intent = new Intent(Intents.MAIN_BROADCAST_ACTION);
            Log.i(TAG, "Command12Fix: 6");
            String string = editText3.getText().toString();
            if (this.isECO && (string == null || string.isEmpty() || string.length() < 5)) {
                string = "----";
            }
            intent.putExtra("TEXT_PHONE_BALANCE", string);
            sendBroadcast(intent);
        }
        if (this.isEditablePhoneModem && (editText2 = (EditText) findViewById(R.id.text_phone_modem)) != null) {
            Intent intent2 = new Intent(Intents.MAIN_BROADCAST_ACTION);
            intent2.putExtra("TEXT_PHONE_MODEM", editText2.getText().toString());
            sendBroadcast(intent2);
        }
        if (this.isEditablePhone1 && (editText = (EditText) findViewById(R.id.text_phone_1)) != null) {
            if (Pattern.compile("^\\(?(\\d{3})\\)?[- ]?(\\d{3})[- ]?(\\d{4})$").matcher(editText.getText().toString()).matches() || editText.getText().toString().isEmpty()) {
                Intent intent3 = new Intent(Intents.MAIN_BROADCAST_ACTION);
                String string2 = editText.getText().toString();
                if (this.isECO && (string2 == null || string2.isEmpty() || string2.length() < 5)) {
                    string2 = "----";
                }
                intent3.putExtra("TEXT_PHONE_1", string2);
                sendBroadcast(intent3);
            } else {
                Toast.makeText(getApplicationContext(), R.string.toast_trusted_number_1_not_valid, 0).show();
            }
        }
        if (this.isEditablePhone2) {
            EditText editText4 = (EditText) findViewById(R.id.text_phone_2);
            if (Pattern.compile("^\\(?(\\d{3})\\)?[- ]?(\\d{3})[- ]?(\\d{4})$").matcher(editText4.getText().toString()).matches() || editText4.getText().toString().isEmpty()) {
                Intent intent4 = new Intent(Intents.MAIN_BROADCAST_ACTION);
                String string3 = editText4.getText().toString();
                if (this.isECO && (string3 == null || string3.isEmpty() || string3.length() < 5)) {
                    string3 = "----";
                }
                intent4.putExtra("TEXT_PHONE_2", string3);
                sendBroadcast(intent4);
            } else {
                Toast.makeText(getApplicationContext(), R.string.toast_trusted_number_2_not_valid, 0).show();
            }
        }
        if (this.isEditablePhone3) {
            EditText editText5 = (EditText) findViewById(R.id.text_phone_3);
            if (Pattern.compile("^\\(?(\\d{3})\\)?[- ]?(\\d{3})[- ]?(\\d{4})$").matcher(editText5.getText().toString()).matches() || editText5.getText().toString().isEmpty()) {
                Intent intent5 = new Intent(Intents.MAIN_BROADCAST_ACTION);
                String string4 = editText5.getText().toString();
                if (this.isECO && (string4 == null || string4.isEmpty() || string4.length() < 5)) {
                    string4 = "----";
                }
                intent5.putExtra("TEXT_PHONE_3", string4);
                sendBroadcast(intent5);
            } else {
                Toast.makeText(getApplicationContext(), R.string.toast_trusted_number_3_not_valid, 0).show();
            }
        }
        if (this.isEditablePhone4) {
            EditText editText6 = (EditText) findViewById(R.id.text_phone_4);
            if (Pattern.compile("^\\(?(\\d{3})\\)?[- ]?(\\d{3})[- ]?(\\d{4})$").matcher(editText6.getText().toString()).matches() || editText6.getText().toString().isEmpty()) {
                Intent intent6 = new Intent(Intents.MAIN_BROADCAST_ACTION);
                String string5 = editText6.getText().toString();
                if (this.isECO && (string5 == null || string5.isEmpty() || string5.length() < 5)) {
                    string5 = "----";
                }
                intent6.putExtra("TEXT_PHONE_4", string5);
                sendBroadcast(intent6);
            } else {
                Toast.makeText(getApplicationContext(), R.string.toast_trusted_number_4_not_valid, 0).show();
            }
        }
        if (this.isEditablePhone5) {
            EditText editText7 = (EditText) findViewById(R.id.text_phone_5);
            if (Pattern.compile("^\\(?(\\d{3})\\)?[- ]?(\\d{3})[- ]?(\\d{4})$").matcher(editText7.getText().toString()).matches() || editText7.getText().toString().isEmpty()) {
                Intent intent7 = new Intent(Intents.MAIN_BROADCAST_ACTION);
                String string6 = editText7.getText().toString();
                if (!this.isECO || (string6 != null && !string6.isEmpty() && string6.length() >= 5)) {
                    str = string6;
                }
                intent7.putExtra("TEXT_PHONE_5", str);
                sendBroadcast(intent7);
                return;
            }
            Toast.makeText(getApplicationContext(), R.string.toast_trusted_number_5_not_valid, 0).show();
        }
    }

    public void onClickContacts() {
        startActivity(new Intent(this, (Class<?>) ContactsActivity.class));
    }

    public void showPolitics() {
        startActivity(new Intent("android.intent.action.VIEW", Uri.parse("https://advers.ru/storage/app/media/certificate/privacy_policy.pdf")));
    }

    public void onClickClose() {
        Control.onClickCloseProfile = true;
        finish();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        Control.onClickCloseProfile = true;
        finish();
    }

    public class TimeZoneAdapter extends ArrayAdapter<String> {
        public TimeZoneAdapter(Context context, int i, String[] strArr) {
            super(context, i, strArr);
        }

        @Override // android.widget.ArrayAdapter, android.widget.BaseAdapter, android.widget.SpinnerAdapter
        public View getDropDownView(int i, View view, ViewGroup viewGroup) {
            ProfileActivity.this.getLayoutInflater();
            return getCustomView(i, view, viewGroup);
        }

        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            return getCustomView(i, view, viewGroup);
        }

        public View getCustomView(int i, View view, ViewGroup viewGroup) {
            String[] stringArray = ProfileActivity.this.getResources().getStringArray(R.array.time_zones);
            String[] stringArray2 = ProfileActivity.this.getResources().getStringArray(R.array.time_zones_gmt);
            View viewInflate = ProfileActivity.this.getLayoutInflater().inflate(R.layout.timezone_row, viewGroup, false);
            ((TextView) viewInflate.findViewById(R.id.time_zone_city)).setText(stringArray[i]);
            ((TextView) viewInflate.findViewById(R.id.time_zone_gmt)).setText(stringArray2[i]);
            return viewInflate;
        }
    }

    public void setInfiniteScreenMode(boolean z) {
        if (z) {
            getWindow().addFlags(128);
        }
    }

    private void hideSystemUI() {
        WindowCompat.setDecorFitsSystemWindows(getWindow(), false);
        WindowInsetsControllerCompat windowInsetsControllerCompat = new WindowInsetsControllerCompat(getWindow(), getWindow().getDecorView().findViewById(android.R.id.content));
        windowInsetsControllerCompat.hide(WindowInsetsCompat.Type.systemBars());
        windowInsetsControllerCompat.setSystemBarsBehavior(2);
    }
}

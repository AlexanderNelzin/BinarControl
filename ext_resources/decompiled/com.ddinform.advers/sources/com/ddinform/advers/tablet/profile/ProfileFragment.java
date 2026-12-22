package com.ddinform.advers.tablet.profile;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.ColorStateList;
import android.net.Uri;
import android.os.Bundle;
import android.text.Editable;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import com.ddinform.advers.BuildConfig;
import com.ddinform.advers.Control;
import com.ddinform.advers.R;
import com.ddinform.advers.utils.domain.Intents;
import com.ddinform.advers.utils.domain.Preferences;
import com.ddinform.advers.utils.extensions.TextChangedListener;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import java.util.Objects;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public class ProfileFragment extends Fragment {
    public static final String BROADCAST_ACTION = "com.ddinform.advers.tablet.profile.ProfileFragment";
    private static final String TAG = "ProfileFragment";
    public static boolean isAction;
    Activity activity;
    BottomSheetBehavior<View> bottomSheetBehavior;
    BottomSheetDialog dialog;
    SharedPreferences.Editor editor;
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
    View rootView;
    SharedPreferences sharedPreferences;
    boolean switchModeDark;

    public ProfileFragment(Activity activity, String str) {
        this.activity = activity;
        this.idSelectedDevice = str;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_profile, viewGroup, false);
        this.rootView = viewInflate;
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        String[] stringArray = getResources().getStringArray(R.array.time_zones);
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(ContextCompat.getColor(this.activity, R.color.hint_color));
        ((ImageButton) this.rootView.findViewById(R.id.icon_back_fragment_profile)).setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.tablet.profile.ProfileFragment$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f$0.m887x20daf701(view2);
            }
        });
        ((ImageButton) this.rootView.findViewById(R.id.showContacts_fragment_profile)).setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.tablet.profile.ProfileFragment$$ExternalSyntheticLambda5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f$0.m888x4eb39160(view2);
            }
        });
        ((ImageButton) this.rootView.findViewById(R.id.showPolitics_fragment_profile)).setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.tablet.profile.ProfileFragment$$ExternalSyntheticLambda6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f$0.m891x7c8c2bbf(view2);
            }
        });
        ((TextView) this.rootView.findViewById(R.id.app_version_fragment_profile)).setText(BuildConfig.VERSION_NAME);
        final Switch r0 = (Switch) this.rootView.findViewById(R.id.switch_easy_mode_fragment_profile);
        SharedPreferences sharedPreferences = this.activity.getSharedPreferences("user", 0);
        SharedPreferences sharedPreferences2 = this.activity.getSharedPreferences(this.idSelectedDevice, 0);
        r0.setChecked(sharedPreferences.getBoolean("STATE_SIMPLE_THEME", false));
        this.isDragonflyModem = sharedPreferences.getBoolean(Preferences.KEY_MODEM_DRAGONFLY, false);
        this.isECO = sharedPreferences.getBoolean(Preferences.KEY_MODEM_ECO_DEVICE, false);
        r0.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.tablet.profile.ProfileFragment$$ExternalSyntheticLambda7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f$0.m892xaa64c61e(r0, view2);
            }
        });
        final Switch r1 = (Switch) this.rootView.findViewById(R.id.switch_contrast_mode_fragment_profile);
        r1.setChecked(sharedPreferences.getBoolean("STATE_CONTRAST_THEME", false));
        r1.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.tablet.profile.ProfileFragment$$ExternalSyntheticLambda8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f$0.m893xd83d607d(r1, view2);
            }
        });
        final Switch r2 = (Switch) this.rootView.findViewById(R.id.switch_short_fragment_profile);
        r2.setChecked(sharedPreferences.getBoolean("STATE_SHORT_PRESSED", true));
        r2.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.tablet.profile.ProfileFragment$$ExternalSyntheticLambda9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f$0.m894x615fadc(r2, view2);
            }
        });
        final Switch r3 = (Switch) this.rootView.findViewById(R.id.switch_dark_theme_fragment_profile);
        final Switch r4 = (Switch) this.rootView.findViewById(R.id.switch_light_theme_fragment_profile);
        final Switch r6 = (Switch) this.rootView.findViewById(R.id.switch_system_theme_fragment_profile);
        r3.setChecked(sharedPreferences.getBoolean("STATE_DARK_PRESSED", false));
        r3.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.tablet.profile.ProfileFragment$$ExternalSyntheticLambda10
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f$0.m896x61c72f9a(r3, r4, r6, view2);
            }
        });
        r4.setChecked(sharedPreferences.getBoolean("STATE_LIGHT_PRESSED", false));
        r4.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.tablet.profile.ProfileFragment$$ExternalSyntheticLambda11
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f$0.m898xbd786458(r4, r3, r6, view2);
            }
        });
        r6.setChecked(sharedPreferences.getBoolean("STATE_SYSTEM_PRESSED", true));
        r6.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.tablet.profile.ProfileFragment$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f$0.m890xa768cfb7(r6, r4, r3, view2);
            }
        });
        if (!r4.isChecked() && !r3.isChecked()) {
            r6.setClickable(false);
        }
        String string = sharedPreferences2.getString("TEXT_PHONE_BALANCE", "");
        EditText editText = (EditText) this.rootView.findViewById(R.id.text_phone_balance_fragment_profile);
        editText.setBackgroundTintList(colorStateListValueOf);
        if (string.equals("----")) {
            string = "";
        }
        editText.setText(string);
        editText.addTextChangedListener(new TextChangedListener<EditText>(editText) { // from class: com.ddinform.advers.tablet.profile.ProfileFragment.1
            @Override // com.ddinform.advers.utils.extensions.TextChangedListener
            public void onTextChanged(EditText editText2, Editable editable) {
                Log.i(ProfileFragment.TAG, "Command12Fix: 5");
                ProfileFragment.this.isEditablePhoneBalance = true;
            }
        });
        String string2 = sharedPreferences2.getString("TEXT_PHONE_MODEM", "");
        EditText editText2 = (EditText) this.rootView.findViewById(R.id.text_phone_modem_fragment_profile);
        editText2.setBackgroundTintList(colorStateListValueOf);
        editText2.setText(string2);
        editText2.addTextChangedListener(new TextChangedListener<EditText>(editText2) { // from class: com.ddinform.advers.tablet.profile.ProfileFragment.2
            @Override // com.ddinform.advers.utils.extensions.TextChangedListener
            public void onTextChanged(EditText editText3, Editable editable) {
                ProfileFragment.this.isEditablePhoneModem = true;
            }
        });
        String string3 = sharedPreferences2.getString("TEXT_PHONE_1", "");
        if (string3.equals("----")) {
            string3 = "";
        }
        if (string3.isEmpty()) {
            string3 = "";
        } else if (string3.charAt(0) == '7') {
            string3 = string3.substring(1);
        }
        EditText editText3 = (EditText) this.rootView.findViewById(R.id.text_phone_1_fragment_profile);
        editText3.setBackgroundTintList(colorStateListValueOf);
        editText3.setText(string3);
        editText3.addTextChangedListener(new TextChangedListener<EditText>(editText3) { // from class: com.ddinform.advers.tablet.profile.ProfileFragment.3
            @Override // com.ddinform.advers.utils.extensions.TextChangedListener
            public void onTextChanged(EditText editText4, Editable editable) {
                ProfileFragment.this.isEditablePhone1 = true;
            }
        });
        String string4 = sharedPreferences2.getString("TEXT_PHONE_2", "");
        if (string4.equals("----")) {
            string4 = "";
        }
        if (string4.isEmpty()) {
            string4 = "";
        } else if (string4.charAt(0) == '7') {
            string4 = string4.substring(1);
        }
        EditText editText4 = (EditText) this.rootView.findViewById(R.id.text_phone_2_fragment_profile);
        editText4.setBackgroundTintList(colorStateListValueOf);
        editText4.setText(string4);
        editText4.addTextChangedListener(new TextChangedListener<EditText>(editText4) { // from class: com.ddinform.advers.tablet.profile.ProfileFragment.4
            @Override // com.ddinform.advers.utils.extensions.TextChangedListener
            public void onTextChanged(EditText editText5, Editable editable) {
                ProfileFragment.this.isEditablePhone2 = true;
            }
        });
        String string5 = sharedPreferences2.getString("TEXT_PHONE_3", "");
        if (string5.equals("----")) {
            string5 = "";
        }
        if (string5.isEmpty()) {
            string5 = "";
        } else if (string5.charAt(0) == '7') {
            string5 = string5.substring(1);
        }
        EditText editText5 = (EditText) this.rootView.findViewById(R.id.text_phone_3_fragment_profile);
        editText5.setBackgroundTintList(colorStateListValueOf);
        editText5.setText(string5);
        editText5.addTextChangedListener(new TextChangedListener<EditText>(editText5) { // from class: com.ddinform.advers.tablet.profile.ProfileFragment.5
            @Override // com.ddinform.advers.utils.extensions.TextChangedListener
            public void onTextChanged(EditText editText6, Editable editable) {
                ProfileFragment.this.isEditablePhone3 = true;
            }
        });
        String string6 = sharedPreferences2.getString("TEXT_PHONE_4", "");
        if (string6.equals("----")) {
            string6 = "";
        }
        if (string6.isEmpty()) {
            string6 = "";
        } else if (string6.charAt(0) == '7') {
            string6 = string6.substring(1);
        }
        EditText editText6 = (EditText) this.rootView.findViewById(R.id.text_phone_4_fragment_profile);
        editText6.setBackgroundTintList(colorStateListValueOf);
        editText6.setText(string6);
        editText6.addTextChangedListener(new TextChangedListener<EditText>(editText6) { // from class: com.ddinform.advers.tablet.profile.ProfileFragment.6
            @Override // com.ddinform.advers.utils.extensions.TextChangedListener
            public void onTextChanged(EditText editText7, Editable editable) {
                ProfileFragment.this.isEditablePhone4 = true;
            }
        });
        String string7 = sharedPreferences2.getString("TEXT_PHONE_5", "");
        if (string7.equals("----")) {
            string7 = "";
        }
        if (string7.isEmpty()) {
            string7 = "";
        } else if (string7.charAt(0) == '7') {
            string7 = string7.substring(1);
        }
        EditText editText7 = (EditText) this.rootView.findViewById(R.id.text_phone_5_fragment_profile);
        editText7.setBackgroundTintList(colorStateListValueOf);
        editText7.setText(string7);
        editText7.addTextChangedListener(new TextChangedListener<EditText>(editText7) { // from class: com.ddinform.advers.tablet.profile.ProfileFragment.7
            @Override // com.ddinform.advers.utils.extensions.TextChangedListener
            public void onTextChanged(EditText editText8, Editable editable) {
                ProfileFragment.this.isEditablePhone5 = true;
            }
        });
        ((TextView) this.rootView.findViewById(R.id.profileBalance_fragment_profile)).setText(sharedPreferences2.getString(Preferences.KEY_PHONE_BALANCE_VALUE, ""));
        Spinner spinner = (Spinner) this.rootView.findViewById(R.id.time_zone_picker_fragment_profile);
        TimeZoneAdapter timeZoneAdapter = new TimeZoneAdapter(this.activity, R.layout.timezone_row, stringArray);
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
        spinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() { // from class: com.ddinform.advers.tablet.profile.ProfileFragment.8
            @Override // android.widget.AdapterView.OnItemSelectedListener
            public void onNothingSelected(AdapterView<?> adapterView) {
            }

            @Override // android.widget.AdapterView.OnItemSelectedListener
            public void onItemSelected(AdapterView<?> adapterView, View view2, int i, long j) {
                ProfileFragment.this.isEditableTimezone = true;
                String[] stringArray2 = ProfileFragment.this.getResources().getStringArray(R.array.time_zones);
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
                ProfileFragment.this.activity.sendBroadcast(intent);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$onViewCreated$0$com-ddinform-advers-tablet-profile-ProfileFragment, reason: not valid java name */
    /* synthetic */ void m887x20daf701(View view) {
        onClickCancel();
    }

    /* JADX INFO: renamed from: lambda$onViewCreated$1$com-ddinform-advers-tablet-profile-ProfileFragment, reason: not valid java name */
    /* synthetic */ void m888x4eb39160(View view) {
        onClickContacts();
    }

    /* JADX INFO: renamed from: lambda$onViewCreated$2$com-ddinform-advers-tablet-profile-ProfileFragment, reason: not valid java name */
    /* synthetic */ void m891x7c8c2bbf(View view) {
        showPolitics();
    }

    /* JADX INFO: renamed from: lambda$onViewCreated$3$com-ddinform-advers-tablet-profile-ProfileFragment, reason: not valid java name */
    /* synthetic */ void m892xaa64c61e(Switch r2, View view) {
        boolean zIsChecked = r2.isChecked();
        Intent intent = new Intent(Intents.MAIN_BROADCAST_ACTION);
        intent.putExtra("STATE_SIMPLE_THEME", zIsChecked ? 1 : 0);
        this.activity.sendBroadcast(intent);
    }

    /* JADX INFO: renamed from: lambda$onViewCreated$4$com-ddinform-advers-tablet-profile-ProfileFragment, reason: not valid java name */
    /* synthetic */ void m893xd83d607d(Switch r2, View view) {
        boolean zIsChecked = r2.isChecked();
        Intent intent = new Intent(Intents.MAIN_BROADCAST_ACTION);
        intent.putExtra("STATE_CONTRAST_THEME", zIsChecked ? 1 : 0);
        this.activity.sendBroadcast(intent);
    }

    /* JADX INFO: renamed from: lambda$onViewCreated$5$com-ddinform-advers-tablet-profile-ProfileFragment, reason: not valid java name */
    /* synthetic */ void m894x615fadc(Switch r2, View view) {
        boolean zIsChecked = r2.isChecked();
        Intent intent = new Intent(Intents.MAIN_BROADCAST_ACTION);
        intent.putExtra("STATE_SHORT_PRESSED", zIsChecked ? 1 : 0);
        this.activity.sendBroadcast(intent);
    }

    /* JADX INFO: renamed from: lambda$onViewCreated$7$com-ddinform-advers-tablet-profile-ProfileFragment, reason: not valid java name */
    /* synthetic */ void m896x61c72f9a(Switch r2, Switch r3, Switch r4, View view) {
        int i = 1;
        if (r2.isChecked()) {
            r3.setChecked(false);
            r4.setChecked(false);
            r4.setClickable(true);
        } else {
            r4.setClickable(false);
            r4.setChecked(true);
            i = 0;
        }
        Intent intent = new Intent(Intents.MAIN_BROADCAST_ACTION);
        intent.putExtra("STATE_DARK_PRESSED", i);
        this.activity.sendBroadcast(intent);
        this.activity.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.tablet.profile.ProfileFragment$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m895x33ee953b();
            }
        });
    }

    /* JADX INFO: renamed from: lambda$onViewCreated$6$com-ddinform-advers-tablet-profile-ProfileFragment, reason: not valid java name */
    /* synthetic */ void m895x33ee953b() {
        Toast.makeText(this.activity, R.string.toast_app_theme_changed_after_restart, 0).show();
    }

    /* JADX INFO: renamed from: lambda$onViewCreated$9$com-ddinform-advers-tablet-profile-ProfileFragment, reason: not valid java name */
    /* synthetic */ void m898xbd786458(Switch r2, Switch r3, Switch r4, View view) {
        int i = 1;
        if (r2.isChecked()) {
            r3.setChecked(false);
            r4.setChecked(false);
            r4.setClickable(true);
        } else {
            r4.setClickable(false);
            r4.setChecked(true);
            i = 0;
        }
        Intent intent = new Intent(Intents.MAIN_BROADCAST_ACTION);
        intent.putExtra("STATE_LIGHT_PRESSED", i);
        this.activity.sendBroadcast(intent);
        this.activity.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.tablet.profile.ProfileFragment$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m897x8f9fc9f9();
            }
        });
    }

    /* JADX INFO: renamed from: lambda$onViewCreated$8$com-ddinform-advers-tablet-profile-ProfileFragment, reason: not valid java name */
    /* synthetic */ void m897x8f9fc9f9() {
        Toast.makeText(this.activity, R.string.toast_app_theme_changed_after_restart, 0).show();
    }

    /* JADX INFO: renamed from: lambda$onViewCreated$11$com-ddinform-advers-tablet-profile-ProfileFragment, reason: not valid java name */
    /* synthetic */ void m890xa768cfb7(Switch r2, Switch r3, Switch r4, View view) {
        int i = 0;
        if (r2.isChecked()) {
            r3.setChecked(false);
            r4.setChecked(false);
            r2.setClickable(false);
            i = 1;
        }
        Intent intent = new Intent(Intents.MAIN_BROADCAST_ACTION);
        intent.putExtra("STATE_SYSTEM_PRESSED", i);
        this.activity.sendBroadcast(intent);
        this.activity.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.tablet.profile.ProfileFragment$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m889x79903558();
            }
        });
    }

    /* JADX INFO: renamed from: lambda$onViewCreated$10$com-ddinform-advers-tablet-profile-ProfileFragment, reason: not valid java name */
    /* synthetic */ void m889x79903558() {
        Toast.makeText(this.activity, R.string.toast_app_theme_changed_after_restart, 0).show();
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        this.isEditablePhone1 = false;
        this.isEditablePhone2 = false;
        this.isEditablePhone3 = false;
        this.isEditablePhone4 = false;
        this.isEditablePhone5 = false;
        isAction = true;
    }

    @Override // androidx.fragment.app.Fragment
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
        if (this.isEditablePhoneBalance && (editText3 = (EditText) this.activity.findViewById(R.id.text_phone_balance_fragment_profile)) != null) {
            Intent intent = new Intent(Intents.MAIN_BROADCAST_ACTION);
            Log.i(TAG, "Command12Fix: 6");
            String string = editText3.getText().toString();
            if (this.isECO && (string == null || string.isEmpty() || string.length() < 5)) {
                string = "----";
            }
            intent.putExtra("TEXT_PHONE_BALANCE", string);
            this.activity.sendBroadcast(intent);
        }
        if (this.isEditablePhoneModem && (editText2 = (EditText) this.activity.findViewById(R.id.text_phone_modem_fragment_profile)) != null) {
            Intent intent2 = new Intent(Intents.MAIN_BROADCAST_ACTION);
            intent2.putExtra(Intents.INTENT_VERSION_MODEM, editText2.getText().toString());
            this.activity.sendBroadcast(intent2);
        }
        if (this.isEditablePhone1 && (editText = (EditText) this.activity.findViewById(R.id.text_phone_1_fragment_profile)) != null) {
            if (Pattern.compile("^\\(?(\\d{3})\\)?[- ]?(\\d{3})[- ]?(\\d{4})$").matcher(editText.getText().toString()).matches() || editText.getText().toString().isEmpty()) {
                Intent intent3 = new Intent(Intents.MAIN_BROADCAST_ACTION);
                String string2 = editText.getText().toString();
                if (this.isECO && (string2 == null || string2.isEmpty() || string2.length() < 5)) {
                    string2 = "----";
                }
                intent3.putExtra("TEXT_PHONE_1", string2);
                this.activity.sendBroadcast(intent3);
            } else {
                Toast.makeText(this.activity, R.string.toast_trusted_number_1_not_valid, 0).show();
            }
        }
        if (this.isEditablePhone2) {
            EditText editText4 = (EditText) this.activity.findViewById(R.id.text_phone_2_fragment_profile);
            if (Pattern.compile("^\\(?(\\d{3})\\)?[- ]?(\\d{3})[- ]?(\\d{4})$").matcher(editText4.getText().toString()).matches() || editText4.getText().toString().isEmpty()) {
                Intent intent4 = new Intent(Intents.MAIN_BROADCAST_ACTION);
                String string3 = editText4.getText().toString();
                if (this.isECO && (string3 == null || string3.isEmpty() || string3.length() < 5)) {
                    string3 = "----";
                }
                intent4.putExtra("TEXT_PHONE_2", string3);
                this.activity.sendBroadcast(intent4);
            } else {
                Toast.makeText(this.activity, R.string.toast_trusted_number_2_not_valid, 0).show();
            }
        }
        if (this.isEditablePhone3) {
            EditText editText5 = (EditText) this.activity.findViewById(R.id.text_phone_3_fragment_profile);
            if (Pattern.compile("^\\(?(\\d{3})\\)?[- ]?(\\d{3})[- ]?(\\d{4})$").matcher(editText5.getText().toString()).matches() || editText5.getText().toString().isEmpty()) {
                Intent intent5 = new Intent(Intents.MAIN_BROADCAST_ACTION);
                String string4 = editText5.getText().toString();
                if (this.isECO && (string4 == null || string4.isEmpty() || string4.length() < 5)) {
                    string4 = "----";
                }
                intent5.putExtra("TEXT_PHONE_3", string4);
                this.activity.sendBroadcast(intent5);
            } else {
                Toast.makeText(this.activity, R.string.toast_trusted_number_3_not_valid, 0).show();
            }
        }
        if (this.isEditablePhone4) {
            EditText editText6 = (EditText) this.activity.findViewById(R.id.text_phone_4_fragment_profile);
            if (Pattern.compile("^\\(?(\\d{3})\\)?[- ]?(\\d{3})[- ]?(\\d{4})$").matcher(editText6.getText().toString()).matches() || editText6.getText().toString().isEmpty()) {
                Intent intent6 = new Intent(Intents.MAIN_BROADCAST_ACTION);
                String string5 = editText6.getText().toString();
                if (this.isECO && (string5 == null || string5.isEmpty() || string5.length() < 5)) {
                    string5 = "----";
                }
                intent6.putExtra("TEXT_PHONE_4", string5);
                this.activity.sendBroadcast(intent6);
            } else {
                Toast.makeText(this.activity, R.string.toast_trusted_number_4_not_valid, 0).show();
            }
        }
        if (this.isEditablePhone5) {
            EditText editText7 = (EditText) this.activity.findViewById(R.id.text_phone_5_fragment_profile);
            if (Pattern.compile("^\\(?(\\d{3})\\)?[- ]?(\\d{3})[- ]?(\\d{4})$").matcher(editText7.getText().toString()).matches() || editText7.getText().toString().isEmpty()) {
                Intent intent7 = new Intent(Intents.MAIN_BROADCAST_ACTION);
                String string6 = editText7.getText().toString();
                if (!this.isECO || (string6 != null && !string6.isEmpty() && string6.length() >= 5)) {
                    str = string6;
                }
                intent7.putExtra("TEXT_PHONE_5", str);
                this.activity.sendBroadcast(intent7);
                return;
            }
            Toast.makeText(this.activity, R.string.toast_trusted_number_5_not_valid, 0).show();
        }
    }

    public void onClickContacts() {
        ProfileFragment profileFragment = (ProfileFragment) getActivity().getSupportFragmentManager().findFragmentByTag("PROFILE_FRAGMENT");
        if (profileFragment == null || !profileFragment.isVisible()) {
            return;
        }
        hideFragment(profileFragment);
    }

    public void showPolitics() {
        startActivity(new Intent("android.intent.action.VIEW", Uri.parse("https://advers.ru/storage/app/media/certificate/privacy_policy.pdf")));
    }

    public void onClickCancel() {
        ProfileFragment profileFragment = (ProfileFragment) getActivity().getSupportFragmentManager().findFragmentByTag("PROFILE_FRAGMENT");
        if (profileFragment != null && profileFragment.isVisible()) {
            hideFragment(profileFragment);
        }
        View viewFindViewById = this.activity.findViewById(R.id.linear_devices);
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility(0);
        }
    }

    public void hideFragment(Fragment fragment) {
        FragmentTransaction fragmentTransactionBeginTransaction = getActivity().getSupportFragmentManager().beginTransaction();
        fragmentTransactionBeginTransaction.setCustomAnimations(android.R.animator.fade_in, android.R.animator.fade_out);
        fragmentTransactionBeginTransaction.hide(fragment);
        Log.d("Shown", "Hide");
        fragmentTransactionBeginTransaction.commit();
    }

    public class TimeZoneAdapter extends ArrayAdapter<String> {
        public TimeZoneAdapter(Context context, int i, String[] strArr) {
            super(context, i, strArr);
        }

        @Override // android.widget.ArrayAdapter, android.widget.BaseAdapter, android.widget.SpinnerAdapter
        public View getDropDownView(int i, View view, ViewGroup viewGroup) {
            ProfileFragment.this.getLayoutInflater();
            return getCustomView(i, view, viewGroup);
        }

        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            return getCustomView(i, view, viewGroup);
        }

        public View getCustomView(int i, View view, ViewGroup viewGroup) {
            String[] stringArray = ProfileFragment.this.getResources().getStringArray(R.array.time_zones);
            String[] stringArray2 = ProfileFragment.this.getResources().getStringArray(R.array.time_zones_gmt);
            View viewInflate = ProfileFragment.this.getLayoutInflater().inflate(R.layout.timezone_row, viewGroup, false);
            ((TextView) viewInflate.findViewById(R.id.time_zone_city)).setText(stringArray[i]);
            ((TextView) viewInflate.findViewById(R.id.time_zone_gmt)).setText(stringArray2[i]);
            return viewInflate;
        }
    }
}

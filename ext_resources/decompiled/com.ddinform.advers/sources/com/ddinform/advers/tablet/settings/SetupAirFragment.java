package com.ddinform.advers.tablet.settings;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.TimePicker;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import com.ddinform.advers.Control;
import com.ddinform.advers.R;
import com.ddinform.advers.utils.domain.Intents;
import com.ddinform.advers.utils.domain.Preferences;
import java.util.Timer;
import java.util.TimerTask;

/* JADX INFO: loaded from: classes.dex */
public class SetupAirFragment extends Fragment {
    public static final String BROADCAST_ACTION = "com.ddinform.advers.tablet.settings.SetupAirFragment";
    private static final String TAG = "SetupAirFragment";
    public static boolean isAction;
    Activity activity;
    BroadcastReceiver br;
    View rootView;
    Switch switch_setupWorkByHeater;
    Switch switch_setupWorkByOutside;
    Switch switch_setupWorkByPanel;
    Switch switch_setupWorkByPower;
    int typeDevice;
    String versionHeater;
    String versionPanel;

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.rootView = layoutInflater.inflate(R.layout.fragment_setup_air, viewGroup, false);
        this.activity.getWindow().addFlags(Integer.MIN_VALUE);
        this.activity.getWindow().setStatusBarColor(ContextCompat.getColor(this.activity, R.color.background_light_start));
        this.activity.getWindow().setNavigationBarColor(ContextCompat.getColor(this.activity, R.color.background_light_start));
        if (Build.VERSION.SDK_INT >= 26 && ContextCompat.getColor(this.activity, R.color.background_light_start) != -16777216) {
            this.activity.getWindow().getDecorView().setSystemUiVisibility(16);
        }
        this.switch_setupWorkByHeater = (Switch) this.rootView.findViewById(R.id.switch_setupWorkByHeater_fragment_air);
        this.switch_setupWorkByPanel = (Switch) this.rootView.findViewById(R.id.switch_setupWorkByPanel_fragment_air);
        this.switch_setupWorkByOutside = (Switch) this.rootView.findViewById(R.id.switch_setupWorkByOutside_fragment_air);
        this.switch_setupWorkByPower = (Switch) this.rootView.findViewById(R.id.switch_setupWorkByPower_fragment_air);
        Bundle arguments = getArguments();
        if (arguments != null) {
            bundleToSetup(arguments);
        }
        return this.rootView;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        ((TextView) view.findViewById(R.id.setupInfoCheckUpdate_fragment_air)).setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.tablet.settings.SetupAirFragment$$ExternalSyntheticLambda10
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f$0.m921x8e7870b3(view2);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$onViewCreated$0$com-ddinform-advers-tablet-settings-SetupAirFragment, reason: not valid java name */
    /* synthetic */ void m921x8e7870b3(View view) {
        onClickCheckUpdate();
    }

    public SetupAirFragment(Activity activity) {
        this.activity = activity;
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        isAction = true;
        Control.serverSettingsCode = 0;
        Control.getSettingsState = 0;
        Control.isSettingsClosed = false;
        Control.isSettingsChanged = false;
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        isAction = false;
        Control.showLoadSettingsToastOnce = true;
        Control.isCheckSettingsSet = false;
        Control.isSliderChanged = false;
        Control.isSettingsClosed = true;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        FragmentTransaction fragmentTransactionBeginTransaction = getFragmentManager().beginTransaction();
        fragmentTransactionBeginTransaction.setCustomAnimations(R.anim.slide_in_right, R.anim.slide_out_left);
        fragmentTransactionBeginTransaction.remove(this);
        fragmentTransactionBeginTransaction.setTransition(8194);
        fragmentTransactionBeginTransaction.commit();
    }

    public void onClickSave(final View view) {
        new Timer().schedule(new TimerTask() { // from class: com.ddinform.advers.tablet.settings.SetupAirFragment.1
            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                Intent intent = SetupAirFragment.this.setupToIntent();
                if (intent != null) {
                    intent.putExtra(Intents.INTENT_VIEW_TIMERS, true);
                    SetupAirFragment.this.activity.setResult(-1, intent);
                }
                if (view != null) {
                    ((InputMethodManager) SetupAirFragment.this.activity.getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
                }
            }
        }, 2000L);
    }

    public void onClickCancel(View view) {
        if (view != null) {
            ((InputMethodManager) this.activity.getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
        View viewFindViewById = this.activity.findViewById(R.id.linear_devices);
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility(0);
        }
        FragmentTransaction fragmentTransactionBeginTransaction = getFragmentManager().beginTransaction();
        fragmentTransactionBeginTransaction.setCustomAnimations(R.anim.slide_in_right, R.anim.slide_out_left);
        fragmentTransactionBeginTransaction.remove(this);
        fragmentTransactionBeginTransaction.setTransition(8194);
        fragmentTransactionBeginTransaction.commit();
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
            bArr[8] = (byte) sharedPreferences.getInt("seek_setupTempSetpoint", 22);
            bArr[9] = (byte) sharedPreferences.getInt("seek_setupPowerSetpoint", 7);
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
        editorEdit.putInt("seek_setupTempSetpoint", iArr[8]);
        editorEdit.putInt("seek_setupPowerSetpoint", iArr[9]);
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

    public Intent setupToIntent() {
        int minute;
        try {
            Intent intent = new Intent(Intents.MAIN_BROADCAST_ACTION);
            Switch r3 = (Switch) this.rootView.findViewById(R.id.switch_setupSystemCelsius_fragment_air);
            int i = 1;
            boolean zIsChecked = r3 != null ? r3.isChecked() : true;
            Switch r5 = (Switch) this.rootView.findViewById(R.id.switch_setupWorkUnlimited_fragment_air);
            if (r5 != null) {
                if (r5.isChecked()) {
                    minute = 65535;
                } else {
                    TimePicker timePicker = (TimePicker) this.rootView.findViewById(R.id.picker_setupWorkTime_fragment_air);
                    if (timePicker != null) {
                        timePicker.setIs24HourView(true);
                        minute = timePicker.getMinute() + (timePicker.getHour() * 60);
                    } else {
                        minute = -1;
                    }
                }
                if (minute < 10) {
                    minute = 10;
                }
                intent.putExtra(Intents.INTENT_WORK_TIME, minute);
            }
            Switch r6 = (Switch) this.rootView.findViewById(R.id.switch_setupWorkByHeater_fragment_air);
            int i2 = 4;
            int i3 = (r6 == null || !r6.isChecked()) ? 4 : 1;
            Switch r8 = (Switch) this.rootView.findViewById(R.id.switch_setupWorkByPanel_fragment_air);
            int i4 = 2;
            if (r8 != null && r8.isChecked()) {
                i3 = 2;
            }
            Switch r9 = (Switch) this.rootView.findViewById(R.id.switch_setupWorkByOutside_fragment_air);
            if (r9 != null && r9.isChecked()) {
                i3 = 3;
            }
            Switch r10 = (Switch) this.rootView.findViewById(R.id.switch_setupWorkByPower_fragment_air);
            if (r10 == null || !r10.isChecked()) {
                i2 = i3;
            }
            intent.putExtra("AIR_MODE", i2);
            Switch r7 = (Switch) this.rootView.findViewById(R.id.switch_setupVentilationOnStandby_fragment_air);
            if (r7 == null) {
                i4 = -1;
            } else if (r7.isChecked()) {
                i4 = 1;
            }
            intent.putExtra(Intents.INTENT_VENT_IN_STANDBY, i4);
            if (zIsChecked) {
                intent.putExtra(Intents.INTENT_CELSIUS, 1);
            } else {
                intent.putExtra(Intents.INTENT_CELSIUS, 0);
            }
            Switch r4 = (Switch) this.rootView.findViewById(R.id.switch_setupSystem12Hour_fragment_air);
            if (r4 == null) {
                i = -1;
            } else if (!r4.isChecked()) {
                i = 0;
            }
            intent.putExtra(Intents.INTENT_12_HOUR_FORMAT, i);
            EditText editText = (EditText) this.rootView.findViewById(R.id.edit_setupDeviceName_fragment_air);
            String string = "";
            intent.putExtra("NAME_DEVICE", editText != null ? editText.getText().toString() : "");
            TextView textView = (TextView) this.rootView.findViewById(R.id.text_setupInfoHeaterId_fragment_air);
            if (textView != null) {
                string = textView.getText().toString();
                Log.i(TAG, "intentToPreferences idHeater:" + string);
            }
            intent.putExtra(Intents.INTENT_ID_DEVICE, string);
            this.activity.sendBroadcast(intent);
            return intent;
        } catch (Exception e) {
            e.printStackTrace();
            Log.e(TAG, "setupToIntent, exception: " + e);
            return null;
        }
    }

    public void bundleToSetup(Bundle bundle) {
        Switch r2;
        try {
            boolean z = bundle.getInt(Intents.INTENT_CELSIUS, -1) != 0;
            int i = bundle.getInt(Intents.INTENT_WORK_TIME, 120);
            Switch r6 = (Switch) this.rootView.findViewById(R.id.switch_setupWorkUnlimited_fragment_air);
            if (r6 != null) {
                r6.setChecked(i == 65535);
                r6.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.ddinform.advers.tablet.settings.SetupAirFragment$$ExternalSyntheticLambda0
                    @Override // android.widget.CompoundButton.OnCheckedChangeListener
                    public final void onCheckedChanged(CompoundButton compoundButton, boolean z2) {
                        this.f$0.m911x64b39b16(compoundButton, z2);
                    }
                });
                r6.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.tablet.settings.SetupAirFragment$$ExternalSyntheticLambda1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        Control.isSettingsChanged = true;
                    }
                });
            }
            TimePicker timePicker = (TimePicker) this.rootView.findViewById(R.id.picker_setupWorkTime_fragment_air);
            if (timePicker != null) {
                timePicker.setIs24HourView(true);
                if (i < 10) {
                    i = 10;
                }
                if (i != 65535) {
                    timePicker.setHour(i / 60);
                    timePicker.setMinute(i % 60);
                }
                timePicker.setOnTimeChangedListener(new TimePicker.OnTimeChangedListener() { // from class: com.ddinform.advers.tablet.settings.SetupAirFragment$$ExternalSyntheticLambda2
                    @Override // android.widget.TimePicker.OnTimeChangedListener
                    public final void onTimeChanged(TimePicker timePicker2, int i2, int i3) {
                        this.f$0.m917x98ea9854(timePicker2, i2, i3);
                    }
                });
            }
            int i2 = bundle.getInt("AIR_MODE", 4);
            Switch r7 = this.switch_setupWorkByHeater;
            if (r7 != null) {
                r7.setChecked(i2 == 1);
                this.switch_setupWorkByHeater.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.ddinform.advers.tablet.settings.SetupAirFragment$$ExternalSyntheticLambda3
                    @Override // android.widget.CompoundButton.OnCheckedChangeListener
                    public final void onCheckedChanged(CompoundButton compoundButton, boolean z2) {
                        this.f$0.m918xb30616f3(compoundButton, z2);
                    }
                });
                this.switch_setupWorkByHeater.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.tablet.settings.SetupAirFragment$$ExternalSyntheticLambda4
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        Control.isSettingsChanged = true;
                    }
                });
            }
            Switch r8 = this.switch_setupWorkByPanel;
            if (r8 != null) {
                r8.setChecked(i2 == 2);
                this.switch_setupWorkByPanel.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.ddinform.advers.tablet.settings.SetupAirFragment$$ExternalSyntheticLambda5
                    @Override // android.widget.CompoundButton.OnCheckedChangeListener
                    public final void onCheckedChanged(CompoundButton compoundButton, boolean z2) {
                        this.f$0.m919xe73d1431(compoundButton, z2);
                    }
                });
                this.switch_setupWorkByPanel.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.tablet.settings.SetupAirFragment$$ExternalSyntheticLambda6
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        Control.isSettingsChanged = true;
                    }
                });
            }
            Switch r9 = this.switch_setupWorkByOutside;
            if (r9 != null) {
                r9.setChecked(i2 == 3);
                this.switch_setupWorkByOutside.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.ddinform.advers.tablet.settings.SetupAirFragment$$ExternalSyntheticLambda7
                    @Override // android.widget.CompoundButton.OnCheckedChangeListener
                    public final void onCheckedChanged(CompoundButton compoundButton, boolean z2) {
                        this.f$0.m920x1b74116f(compoundButton, z2);
                    }
                });
                this.switch_setupWorkByOutside.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.tablet.settings.SetupAirFragment$$ExternalSyntheticLambda8
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        Control.isSettingsChanged = true;
                    }
                });
            }
            Switch r10 = this.switch_setupWorkByPower;
            if (r10 != null) {
                r10.setChecked(i2 == 4);
                this.switch_setupWorkByPower.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.ddinform.advers.tablet.settings.SetupAirFragment$$ExternalSyntheticLambda9
                    @Override // android.widget.CompoundButton.OnCheckedChangeListener
                    public final void onCheckedChanged(CompoundButton compoundButton, boolean z2) {
                        this.f$0.m912x56ad4206(compoundButton, z2);
                    }
                });
                this.switch_setupWorkByPower.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.tablet.settings.SetupAirFragment$$ExternalSyntheticLambda11
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        Control.isSettingsChanged = true;
                    }
                });
            }
            int i3 = bundle.getInt(Intents.INTENT_VENT_IN_STANDBY, -1);
            if (i3 != -1 && (r2 = (Switch) this.rootView.findViewById(R.id.switch_setupVentilationOnStandby_fragment_air)) != null) {
                r2.setChecked(i3 == 1);
                r2.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.ddinform.advers.tablet.settings.SetupAirFragment$$ExternalSyntheticLambda12
                    @Override // android.widget.CompoundButton.OnCheckedChangeListener
                    public final void onCheckedChanged(CompoundButton compoundButton, boolean z2) {
                        this.f$0.m913x8ae43f44(compoundButton, z2);
                    }
                });
                r2.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.tablet.settings.SetupAirFragment$$ExternalSyntheticLambda13
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        Control.isSettingsChanged = true;
                    }
                });
            }
            final Switch r3 = (Switch) this.rootView.findViewById(R.id.switch_setupSystemCelsius_fragment_air);
            final Switch r5 = (Switch) this.rootView.findViewById(R.id.switch_setupSystemFahrenheit_fragment_air);
            if (r3 != null) {
                r3.setChecked(z);
                r3.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.ddinform.advers.tablet.settings.SetupAirFragment$$ExternalSyntheticLambda14
                    @Override // android.widget.CompoundButton.OnCheckedChangeListener
                    public final void onCheckedChanged(CompoundButton compoundButton, boolean z2) {
                        this.f$0.m914xbf1b3c82(r5, compoundButton, z2);
                    }
                });
                r3.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.tablet.settings.SetupAirFragment$$ExternalSyntheticLambda15
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        Control.isSettingsChanged = true;
                    }
                });
            }
            if (r5 != null) {
                r5.setChecked(!z);
                r5.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.ddinform.advers.tablet.settings.SetupAirFragment$$ExternalSyntheticLambda16
                    @Override // android.widget.CompoundButton.OnCheckedChangeListener
                    public final void onCheckedChanged(CompoundButton compoundButton, boolean z2) {
                        this.f$0.m915xf35239c0(r3, compoundButton, z2);
                    }
                });
                r5.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.tablet.settings.SetupAirFragment$$ExternalSyntheticLambda17
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        Control.isSettingsChanged = true;
                    }
                });
            }
            int i4 = bundle.getInt(Intents.INTENT_12_HOUR_FORMAT, 0);
            Switch r4 = (Switch) this.rootView.findViewById(R.id.switch_setupSystem12Hour_fragment_air);
            if (r4 != null) {
                r4.setChecked(i4 == 1);
                r4.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.ddinform.advers.tablet.settings.SetupAirFragment$$ExternalSyntheticLambda18
                    @Override // android.widget.CompoundButton.OnCheckedChangeListener
                    public final void onCheckedChanged(CompoundButton compoundButton, boolean z2) {
                        this.f$0.m916x278936fe(compoundButton, z2);
                    }
                });
                r4.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.tablet.settings.SetupAirFragment$$ExternalSyntheticLambda19
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        Control.isSettingsChanged = true;
                    }
                });
            }
            String string = bundle.getString("NAME_DEVICE", "Planar");
            EditText editText = (EditText) this.rootView.findViewById(R.id.edit_setupDeviceName_fragment_air);
            if (editText != null) {
                editText.setText(string);
            }
            TextView textView = (TextView) this.rootView.findViewById(R.id.text_setupInfoHeaterId_fragment_air);
            String string2 = bundle.getString(Intents.INTENT_ID_DEVICE, "");
            if (textView != null) {
                textView.setText(string2);
            }
            TextView textView2 = (TextView) this.rootView.findViewById(R.id.text_setupInfoHeaterSv_fragment_air);
            this.versionHeater = bundle.getString("VERSION_HEATER", "-.-.-.-");
            if (textView2 != null) {
                textView2.setText(Control.globalVersionHeater);
            }
            TextView textView3 = (TextView) this.rootView.findViewById(R.id.text_setupInfoPanelSv_fragment_air);
            this.versionPanel = bundle.getString("VERSION_PANEL", "-.-.-.-");
            if (textView3 != null) {
                textView3.setText(Control.globalVersionPanel);
            }
            TextView textView4 = (TextView) this.rootView.findViewById(R.id.text_setupInfoModemSv_fragment_air);
            bundle.getString(Intents.INTENT_VERSION_MODEM, "-.-.-.-");
            if (textView4 != null) {
                textView4.setText(Control.globalVersionModem);
            }
            viewWorkTime();
        } catch (Exception e) {
            e.printStackTrace();
            Log.e(TAG, "bundleToSetup, exception: " + e);
        }
    }

    /* JADX INFO: renamed from: lambda$bundleToSetup$1$com-ddinform-advers-tablet-settings-SetupAirFragment, reason: not valid java name */
    /* synthetic */ void m911x64b39b16(CompoundButton compoundButton, boolean z) {
        viewWorkTime();
        onClickSave(this.rootView);
    }

    /* JADX INFO: renamed from: lambda$bundleToSetup$3$com-ddinform-advers-tablet-settings-SetupAirFragment, reason: not valid java name */
    /* synthetic */ void m917x98ea9854(TimePicker timePicker, int i, int i2) {
        if ((i * 60) + i2 < 10) {
            timePicker.setMinute(10);
        }
        Control.isSettingsChanged = true;
        onClickSave(this.rootView);
    }

    /* JADX INFO: renamed from: lambda$bundleToSetup$4$com-ddinform-advers-tablet-settings-SetupAirFragment, reason: not valid java name */
    /* synthetic */ void m918xb30616f3(CompoundButton compoundButton, boolean z) {
        if (compoundButton.isPressed()) {
            if (z) {
                this.switch_setupWorkByPanel.setChecked(false);
                this.switch_setupWorkByOutside.setChecked(false);
                this.switch_setupWorkByPower.setChecked(false);
            } else {
                this.switch_setupWorkByHeater.setChecked(true);
            }
        }
        onClickSave(this.rootView);
    }

    /* JADX INFO: renamed from: lambda$bundleToSetup$6$com-ddinform-advers-tablet-settings-SetupAirFragment, reason: not valid java name */
    /* synthetic */ void m919xe73d1431(CompoundButton compoundButton, boolean z) {
        if (compoundButton.isPressed()) {
            if (z) {
                this.switch_setupWorkByHeater.setChecked(false);
                this.switch_setupWorkByOutside.setChecked(false);
                this.switch_setupWorkByPower.setChecked(false);
            } else {
                this.switch_setupWorkByPanel.setChecked(true);
            }
        }
        onClickSave(this.rootView);
    }

    /* JADX INFO: renamed from: lambda$bundleToSetup$8$com-ddinform-advers-tablet-settings-SetupAirFragment, reason: not valid java name */
    /* synthetic */ void m920x1b74116f(CompoundButton compoundButton, boolean z) {
        if (compoundButton.isPressed()) {
            if (z) {
                this.switch_setupWorkByPanel.setChecked(false);
                this.switch_setupWorkByHeater.setChecked(false);
                this.switch_setupWorkByPower.setChecked(false);
            } else {
                this.switch_setupWorkByOutside.setChecked(true);
            }
        }
        onClickSave(this.rootView);
    }

    /* JADX INFO: renamed from: lambda$bundleToSetup$10$com-ddinform-advers-tablet-settings-SetupAirFragment, reason: not valid java name */
    /* synthetic */ void m912x56ad4206(CompoundButton compoundButton, boolean z) {
        if (compoundButton.isPressed()) {
            if (z) {
                this.switch_setupWorkByPanel.setChecked(false);
                this.switch_setupWorkByOutside.setChecked(false);
                this.switch_setupWorkByHeater.setChecked(false);
            } else {
                this.switch_setupWorkByPower.setChecked(true);
            }
        }
        onClickSave(this.rootView);
    }

    /* JADX INFO: renamed from: lambda$bundleToSetup$12$com-ddinform-advers-tablet-settings-SetupAirFragment, reason: not valid java name */
    /* synthetic */ void m913x8ae43f44(CompoundButton compoundButton, boolean z) {
        onClickSave(this.rootView);
    }

    /* JADX INFO: renamed from: lambda$bundleToSetup$14$com-ddinform-advers-tablet-settings-SetupAirFragment, reason: not valid java name */
    /* synthetic */ void m914xbf1b3c82(Switch r1, CompoundButton compoundButton, boolean z) {
        if (compoundButton.isPressed() && r1 != null) {
            r1.setChecked(!z);
        }
        onClickSave(this.rootView);
    }

    /* JADX INFO: renamed from: lambda$bundleToSetup$16$com-ddinform-advers-tablet-settings-SetupAirFragment, reason: not valid java name */
    /* synthetic */ void m915xf35239c0(Switch r1, CompoundButton compoundButton, boolean z) {
        if (compoundButton.isPressed() && r1 != null) {
            r1.setChecked(!z);
        }
        onClickSave(this.rootView);
    }

    /* JADX INFO: renamed from: lambda$bundleToSetup$18$com-ddinform-advers-tablet-settings-SetupAirFragment, reason: not valid java name */
    /* synthetic */ void m916x278936fe(CompoundButton compoundButton, boolean z) {
        onClickSave(this.rootView);
    }

    public static Bundle preferencesToBundle(SharedPreferences sharedPreferences) {
        int i;
        try {
            Bundle bundle = new Bundle();
            if (sharedPreferences.getInt(Preferences.KEY_WORK_TIME_UNLIMITED, 0) != 1) {
                sharedPreferences.getInt(Preferences.KEY_WORK_TIME_HOURS, 0);
                sharedPreferences.getInt(Preferences.KEY_WORK_TIME_MINUTES, 0);
                bundle.putInt(Intents.INTENT_WORK_TIME, Control.workTime);
                Log.i(TAG, "intent.putInt work_time: " + Control.workTime);
            } else {
                bundle.putInt(Intents.INTENT_WORK_TIME, 65535);
            }
            if (sharedPreferences.getInt(Preferences.KEY_WORK_BY_HEATER, 0) == 1) {
                i = 1;
            } else if (sharedPreferences.getInt(Preferences.KEY_WORK_BY_PANEL, 0) == 1) {
                i = 2;
            } else if (sharedPreferences.getInt(Preferences.KEY_WORK_BY_OUTSIDE, 0) == 1) {
                i = 3;
            } else {
                sharedPreferences.getInt(Preferences.KEY_WORK_BY_POWER, 0);
                i = 4;
            }
            bundle.putInt("AIR_MODE", i);
            bundle.putInt(Intents.INTENT_VENT_IN_STANDBY, sharedPreferences.getInt("switch_setupVentilationOnStandby", 0));
            bundle.putInt(Intents.INTENT_CELSIUS, sharedPreferences.getInt(Preferences.KEY_CELSIUS, 1) == 1 ? 1 : 0);
            bundle.putInt(Intents.INTENT_12_HOUR_FORMAT, sharedPreferences.getInt(Preferences.KEY_12_HOUR_FORMAT, 0) == 1 ? 1 : 0);
            bundle.putString("VERSION_HEATER", sharedPreferences.getString(Preferences.KEY_INFO_HEATER_SV, Control.globalVersionHeater));
            bundle.putString("VERSION_PANEL", sharedPreferences.getString(Preferences.KEY_WORK_BY_PANEL, Control.globalVersionPanel));
            return bundle;
        } catch (Exception e) {
            e.printStackTrace();
            Log.e(TAG, "preferencesToBundle, exception: " + e);
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00a2 A[Catch: Exception -> 0x0117, TryCatch #0 {Exception -> 0x0117, blocks: (B:3:0x0007, B:8:0x002f, B:12:0x004c, B:15:0x005c, B:26:0x009a, B:28:0x00a2, B:29:0x00a8, B:31:0x00b0, B:32:0x00b7, B:34:0x00bf, B:35:0x00c7, B:37:0x00d3, B:38:0x00d9, B:40:0x00e5, B:41:0x00eb, B:43:0x00f7, B:44:0x00fd, B:46:0x0109, B:48:0x0110, B:19:0x006d, B:22:0x007d, B:25:0x008d, B:9:0x0033), top: B:53:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x00b0 A[Catch: Exception -> 0x0117, TryCatch #0 {Exception -> 0x0117, blocks: (B:3:0x0007, B:8:0x002f, B:12:0x004c, B:15:0x005c, B:26:0x009a, B:28:0x00a2, B:29:0x00a8, B:31:0x00b0, B:32:0x00b7, B:34:0x00bf, B:35:0x00c7, B:37:0x00d3, B:38:0x00d9, B:40:0x00e5, B:41:0x00eb, B:43:0x00f7, B:44:0x00fd, B:46:0x0109, B:48:0x0110, B:19:0x006d, B:22:0x007d, B:25:0x008d, B:9:0x0033), top: B:53:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x00bf A[Catch: Exception -> 0x0117, TryCatch #0 {Exception -> 0x0117, blocks: (B:3:0x0007, B:8:0x002f, B:12:0x004c, B:15:0x005c, B:26:0x009a, B:28:0x00a2, B:29:0x00a8, B:31:0x00b0, B:32:0x00b7, B:34:0x00bf, B:35:0x00c7, B:37:0x00d3, B:38:0x00d9, B:40:0x00e5, B:41:0x00eb, B:43:0x00f7, B:44:0x00fd, B:46:0x0109, B:48:0x0110, B:19:0x006d, B:22:0x007d, B:25:0x008d, B:9:0x0033), top: B:53:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x00d3 A[Catch: Exception -> 0x0117, TryCatch #0 {Exception -> 0x0117, blocks: (B:3:0x0007, B:8:0x002f, B:12:0x004c, B:15:0x005c, B:26:0x009a, B:28:0x00a2, B:29:0x00a8, B:31:0x00b0, B:32:0x00b7, B:34:0x00bf, B:35:0x00c7, B:37:0x00d3, B:38:0x00d9, B:40:0x00e5, B:41:0x00eb, B:43:0x00f7, B:44:0x00fd, B:46:0x0109, B:48:0x0110, B:19:0x006d, B:22:0x007d, B:25:0x008d, B:9:0x0033), top: B:53:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x00e5 A[Catch: Exception -> 0x0117, TryCatch #0 {Exception -> 0x0117, blocks: (B:3:0x0007, B:8:0x002f, B:12:0x004c, B:15:0x005c, B:26:0x009a, B:28:0x00a2, B:29:0x00a8, B:31:0x00b0, B:32:0x00b7, B:34:0x00bf, B:35:0x00c7, B:37:0x00d3, B:38:0x00d9, B:40:0x00e5, B:41:0x00eb, B:43:0x00f7, B:44:0x00fd, B:46:0x0109, B:48:0x0110, B:19:0x006d, B:22:0x007d, B:25:0x008d, B:9:0x0033), top: B:53:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:43:0x00f7 A[Catch: Exception -> 0x0117, TryCatch #0 {Exception -> 0x0117, blocks: (B:3:0x0007, B:8:0x002f, B:12:0x004c, B:15:0x005c, B:26:0x009a, B:28:0x00a2, B:29:0x00a8, B:31:0x00b0, B:32:0x00b7, B:34:0x00bf, B:35:0x00c7, B:37:0x00d3, B:38:0x00d9, B:40:0x00e5, B:41:0x00eb, B:43:0x00f7, B:44:0x00fd, B:46:0x0109, B:48:0x0110, B:19:0x006d, B:22:0x007d, B:25:0x008d, B:9:0x0033), top: B:53:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x0109 A[Catch: Exception -> 0x0117, TryCatch #0 {Exception -> 0x0117, blocks: (B:3:0x0007, B:8:0x002f, B:12:0x004c, B:15:0x005c, B:26:0x009a, B:28:0x00a2, B:29:0x00a8, B:31:0x00b0, B:32:0x00b7, B:34:0x00bf, B:35:0x00c7, B:37:0x00d3, B:38:0x00d9, B:40:0x00e5, B:41:0x00eb, B:43:0x00f7, B:44:0x00fd, B:46:0x0109, B:48:0x0110, B:19:0x006d, B:22:0x007d, B:25:0x008d, B:9:0x0033), top: B:53:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x010f  */
    public static boolean bundleToPreferences(SharedPreferences sharedPreferences, Bundle bundle) {
        boolean z;
        int i;
        int i2;
        int i3;
        String string;
        String string2;
        String string3;
        String string4;
        try {
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            Log.i(TAG, "arguments:" + bundle.toString());
            int i4 = bundle.getInt(Intents.INTENT_WORK_TIME, -1);
            boolean z2 = true;
            if (i4 != -1) {
                if (i4 == 65535) {
                    editorEdit.putInt(Preferences.KEY_WORK_TIME_UNLIMITED, 1);
                } else {
                    editorEdit.putInt(Preferences.KEY_WORK_TIME_UNLIMITED, 0);
                    editorEdit.putInt(Preferences.KEY_WORK_TIME_DAYS, 0);
                    editorEdit.putInt(Preferences.KEY_WORK_TIME_HOURS, i4 / 60);
                    editorEdit.putInt(Preferences.KEY_WORK_TIME_MINUTES, i4 % 60);
                }
                z = true;
            } else {
                z = false;
            }
            int i5 = bundle.getInt("AIR_MODE", -1);
            if (i5 == 1) {
                editorEdit.putInt(Preferences.KEY_WORK_BY_HEATER, 1);
                editorEdit.putInt(Preferences.KEY_WORK_BY_PANEL, 0);
                editorEdit.putInt(Preferences.KEY_WORK_BY_OUTSIDE, 0);
                editorEdit.putInt(Preferences.KEY_WORK_BY_POWER, 0);
            } else if (i5 == 2) {
                editorEdit.putInt(Preferences.KEY_WORK_BY_HEATER, 0);
                editorEdit.putInt(Preferences.KEY_WORK_BY_PANEL, 1);
                editorEdit.putInt(Preferences.KEY_WORK_BY_OUTSIDE, 0);
                editorEdit.putInt(Preferences.KEY_WORK_BY_POWER, 0);
            } else {
                if (i5 != 3) {
                    if (i5 == 4) {
                        editorEdit.putInt(Preferences.KEY_WORK_BY_HEATER, 0);
                        editorEdit.putInt(Preferences.KEY_WORK_BY_PANEL, 0);
                        editorEdit.putInt(Preferences.KEY_WORK_BY_OUTSIDE, 0);
                        editorEdit.putInt(Preferences.KEY_WORK_BY_POWER, 1);
                    }
                    i = bundle.getInt(Intents.INTENT_VENT_IN_STANDBY, -1);
                    if (i != -1) {
                        editorEdit.putInt(Preferences.KEY_VENT_IN_STANDBY, i);
                        z = true;
                    }
                    i2 = bundle.getInt(Intents.INTENT_CELSIUS, -1);
                    if (i2 != -1) {
                        editorEdit.putInt(Preferences.KEY_CELSIUS, i2 & 1);
                        z = true;
                    }
                    i3 = bundle.getInt(Intents.INTENT_12_HOUR_FORMAT, 0);
                    if (i3 != -1) {
                        editorEdit.putInt(Preferences.KEY_12_HOUR_FORMAT, i3 & 1);
                        z = true;
                    }
                    string = bundle.getString("VERSION_HEATER", "");
                    if (!string.isEmpty()) {
                        editorEdit.putString(Preferences.KEY_INFO_HEATER_SV, string);
                        z = true;
                    }
                    string2 = bundle.getString("VERSION_PANEL", "");
                    if (!string2.isEmpty()) {
                        editorEdit.putString(Preferences.KEY_INFO_PANEL_SV, string2);
                        z = true;
                    }
                    string3 = bundle.getString(Intents.INTENT_VERSION_MODEM, "");
                    if (!string3.isEmpty()) {
                        editorEdit.putString(Preferences.KEY_INFO_MODEM_SV, string3);
                        z = true;
                    }
                    string4 = bundle.getString(Intents.INTENT_ID_HEATER, "");
                    if (string4.isEmpty()) {
                        z2 = z;
                    } else {
                        editorEdit.putString(Preferences.KEY_INFO_HEATER_ID, string4);
                    }
                    editorEdit.apply();
                    setControlData(sharedPreferences);
                    return z2;
                }
                editorEdit.putInt(Preferences.KEY_WORK_BY_HEATER, 0);
                editorEdit.putInt(Preferences.KEY_WORK_BY_PANEL, 0);
                editorEdit.putInt(Preferences.KEY_WORK_BY_OUTSIDE, 1);
                editorEdit.putInt(Preferences.KEY_WORK_BY_POWER, 0);
            }
            z = true;
            i = bundle.getInt(Intents.INTENT_VENT_IN_STANDBY, -1);
            if (i != -1) {
                editorEdit.putInt(Preferences.KEY_VENT_IN_STANDBY, i);
                z = true;
            }
            i2 = bundle.getInt(Intents.INTENT_CELSIUS, -1);
            if (i2 != -1) {
                editorEdit.putInt(Preferences.KEY_CELSIUS, i2 & 1);
                z = true;
            }
            i3 = bundle.getInt(Intents.INTENT_12_HOUR_FORMAT, 0);
            if (i3 != -1) {
                editorEdit.putInt(Preferences.KEY_12_HOUR_FORMAT, i3 & 1);
                z = true;
            }
            string = bundle.getString("VERSION_HEATER", "");
            if (!string.isEmpty()) {
                editorEdit.putString(Preferences.KEY_INFO_HEATER_SV, string);
                z = true;
            }
            string2 = bundle.getString("VERSION_PANEL", "");
            if (!string2.isEmpty()) {
                editorEdit.putString(Preferences.KEY_INFO_PANEL_SV, string2);
                z = true;
            }
            string3 = bundle.getString(Intents.INTENT_VERSION_MODEM, "");
            if (!string3.isEmpty()) {
                editorEdit.putString(Preferences.KEY_INFO_MODEM_SV, string3);
                z = true;
            }
            string4 = bundle.getString(Intents.INTENT_ID_HEATER, "");
            if (string4.isEmpty()) {
                editorEdit.putString(Preferences.KEY_INFO_HEATER_ID, string4);
            } else {
                z2 = z;
            }
            editorEdit.apply();
            setControlData(sharedPreferences);
            return z2;
        } catch (Exception e) {
            e.printStackTrace();
            Log.e(TAG, "bundleToPreferences, exception: " + e);
            return false;
        }
    }

    public void viewWorkTime() {
        TimePicker timePicker = (TimePicker) this.rootView.findViewById(R.id.picker_setupWorkTime_fragment_air);
        if (timePicker != null) {
            timePicker.setIs24HourView(true);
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
        } else if (sharedPreferences.getInt(Preferences.KEY_WORK_BY_OUTSIDE, 0) == 1) {
            Control.workBy = 2;
        } else if (sharedPreferences.getInt(Preferences.KEY_WORK_BY_POWER, 0) == 1) {
            Control.workBy = 3;
        }
    }

    public void onClickCheckUpdate() {
        SetupAirFragment setupAirFragment = (SetupAirFragment) getActivity().getSupportFragmentManager().findFragmentByTag("SETUP_AIR_FRAGMENT");
        if (setupAirFragment != null && setupAirFragment.isVisible()) {
            hideFragment(setupAirFragment);
        }
        Bundle bundle = new Bundle();
        bundle.putInt(Intents.INTENT_TYPE_DEVICE, this.typeDevice);
        bundle.putString("VERSION_PANEL", this.versionPanel);
        bundle.putString("VERSION_HEATER", this.versionHeater);
        setArguments(bundle);
    }

    public void onClickCancel() {
        if (this.rootView != null) {
            ((InputMethodManager) this.activity.getSystemService("input_method")).hideSoftInputFromWindow(this.rootView.getWindowToken(), 0);
        }
        FragmentTransaction fragmentTransactionBeginTransaction = getFragmentManager().beginTransaction();
        fragmentTransactionBeginTransaction.setCustomAnimations(R.anim.slide_in_right, R.anim.slide_out_left);
        fragmentTransactionBeginTransaction.remove(this);
        fragmentTransactionBeginTransaction.setTransition(8194);
        fragmentTransactionBeginTransaction.commit();
    }

    public void hideFragment(Fragment fragment) {
        FragmentTransaction fragmentTransactionBeginTransaction = getActivity().getSupportFragmentManager().beginTransaction();
        fragmentTransactionBeginTransaction.setCustomAnimations(android.R.animator.fade_in, android.R.animator.fade_out);
        fragmentTransactionBeginTransaction.hide(fragment);
        Log.d("Shown", "Hide");
        fragmentTransactionBeginTransaction.commit();
    }
}

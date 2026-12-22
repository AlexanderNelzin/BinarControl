package com.ddinform.advers.tablet.settings;

import android.app.Activity;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Bundle;
import android.text.InputFilter;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.SeekBar;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.TimePicker;
import android.widget.Toast;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import com.ddinform.advers.Control;
import com.ddinform.advers.R;
import com.ddinform.advers.utils.domain.Intents;
import com.ddinform.advers.utils.domain.Preferences;
import java.util.Timer;
import java.util.TimerTask;

/* JADX INFO: loaded from: classes.dex */
public class SetupBinar10Fragment extends Fragment {
    public static final String BROADCAST_ACTION = "com.ddinform.advers.tablet.settings.SetupBinar10Fragment";
    private static final String TAG = "SetupBinar10Fragment";
    public static boolean isAction;
    Activity activity;
    View rootView;
    int typeDevice;
    String versionHeater;
    String versionPanel;

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        boolean z;
        this.rootView = layoutInflater.inflate(R.layout.fragment_setup_binar10, viewGroup, false);
        this.activity.getWindow().addFlags(Integer.MIN_VALUE);
        this.activity.getWindow().setStatusBarColor(ContextCompat.getColor(this.activity, R.color.background_light_start));
        this.activity.getWindow().setNavigationBarColor(ContextCompat.getColor(this.activity, R.color.background_light_start));
        if (Build.VERSION.SDK_INT >= 26 && ContextCompat.getColor(this.activity, R.color.background_light_start) != -16777216) {
            this.activity.getWindow().getDecorView().setSystemUiVisibility(16);
        }
        try {
            Bundle arguments = getArguments();
            if (arguments != null && (z = arguments.getBoolean("STATE_INFINITE_SCREEN_PRESSED", false))) {
                setContrastView(z);
            }
        } catch (Exception e) {
            e.printStackTrace();
            Log.e(TAG, "state_contrast_theme, exception: " + e);
        }
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            bundleToSetup(arguments2);
        }
        updateTextSetup();
        return this.rootView;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        ((TextView) view.findViewById(R.id.setupInfoCheckUpdate_fragment_binar10)).setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.tablet.settings.SetupBinar10Fragment$$ExternalSyntheticLambda10
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f$0.m932x535da180(view2);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$onViewCreated$0$com-ddinform-advers-tablet-settings-SetupBinar10Fragment, reason: not valid java name */
    /* synthetic */ void m932x535da180(View view) {
        onClickCheckUpdate();
    }

    public SetupBinar10Fragment(Activity activity) {
        this.activity = activity;
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        isAction = true;
        Control.isSettingsChanged = false;
        Control.serverSettingsCode = 0;
        Control.getSettingsState = 0;
        Control.isSettingsClosed = false;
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
        new Timer().schedule(new TimerTask() { // from class: com.ddinform.advers.tablet.settings.SetupBinar10Fragment.1
            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                Intent intent = SetupBinar10Fragment.this.setupToIntent();
                if (intent != null) {
                    intent.putExtra(Intents.INTENT_VIEW_TIMERS, true);
                    SetupBinar10Fragment.this.activity.setResult(-1, intent);
                }
                if (view != null) {
                    ((InputMethodManager) SetupBinar10Fragment.this.activity.getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
                }
            }
        }, 2000L);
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
        TextView textView = (TextView) this.rootView.findViewById(R.id.setupWorkTime_fragment_binar10);
        if (textView != null) {
            textView.setTextColor(i2);
        }
        TextView textView2 = (TextView) this.rootView.findViewById(R.id.setupWorkUnlimited_fragment_binar10);
        if (textView2 != null) {
            textView2.setTextColor(i2);
        }
        TextView textView3 = (TextView) this.rootView.findViewById(R.id.setupPreheaterAndWarmUp_fragment_binar10);
        if (textView3 != null) {
            textView3.setTextColor(i2);
        }
        TextView textView4 = (TextView) this.rootView.findViewById(R.id.setupWarmUpAuto_fragment_binar10);
        if (textView4 != null) {
            textView4.setTextColor(i2);
        }
        TextView textView5 = (TextView) this.rootView.findViewById(R.id.setupWarmUpManual_fragment_binar10);
        if (textView5 != null) {
            textView5.setTextColor(i2);
        }
        TextView textView6 = (TextView) this.rootView.findViewById(R.id.setupWarmUpTSetPoint_fragment_binar10);
        if (textView6 != null) {
            textView6.setTextColor(i2);
        }
        EditText editText = (EditText) this.rootView.findViewById(R.id.text_setupWarmUpTempSetpoint_fragment_binar10);
        if (editText != null) {
            editText.setTextColor(i2);
        }
        TextView textView7 = (TextView) this.rootView.findViewById(R.id.setupPreheaterTSetPoint_fragment_binar10);
        if (textView7 != null) {
            textView7.setTextColor(i2);
        }
        EditText editText2 = (EditText) this.rootView.findViewById(R.id.text_setupPreheaterTempSetpoint_fragment_binar10);
        if (editText2 != null) {
            editText2.setTextColor(i2);
        }
        TextView textView8 = (TextView) this.rootView.findViewById(R.id.setupPumpAndVehicleHeater_fragment_binar10);
        if (textView8 != null) {
            textView8.setTextColor(i2);
        }
        TextView textView9 = (TextView) this.rootView.findViewById(R.id.setupPumpInStandby_fragment_binar10);
        if (textView9 != null) {
            textView9.setTextColor(i2);
        }
        TextView textView10 = (TextView) this.rootView.findViewById(R.id.setupPumpOnEngine_fragment_binar10);
        if (textView10 != null) {
            textView10.setTextColor(i2);
        }
        TextView textView11 = (TextView) this.rootView.findViewById(R.id.setupTurnOnFurnace_fragment_binar10);
        if (textView11 != null) {
            textView11.setTextColor(i2);
        }
        TextView textView12 = (TextView) this.rootView.findViewById(R.id.setupFurnaceTSetPoint_fragment_binar10);
        if (textView12 != null) {
            textView12.setTextColor(i2);
        }
        EditText editText3 = (EditText) this.rootView.findViewById(R.id.text_setupFurnaceTempSetpoint_fragment_binar10);
        if (editText3 != null) {
            editText3.setTextColor(i2);
        }
        TextView textView13 = (TextView) this.rootView.findViewById(R.id.setupSystem_fragment_binar10);
        if (textView13 != null) {
            textView13.setTextColor(i2);
        }
        TextView textView14 = (TextView) this.rootView.findViewById(R.id.setupExternalOperating_fragment_binar10);
        if (textView14 != null) {
            textView14.setTextColor(i2);
        }
        TextView textView15 = (TextView) this.rootView.findViewById(R.id.setupEngineInput_fragment_binar10);
        if (textView15 != null) {
            textView15.setTextColor(i2);
        }
        TextView textView16 = (TextView) this.rootView.findViewById(R.id.setupCelsius_fragment_binar10);
        if (textView16 != null) {
            textView16.setTextColor(i2);
        }
        TextView textView17 = (TextView) this.rootView.findViewById(R.id.setupFahrenheit_fragment_binar10);
        if (textView17 != null) {
            textView17.setTextColor(i2);
        }
        TextView textView18 = (TextView) this.rootView.findViewById(R.id.setupSystem12Hour_fragment_binar10);
        if (textView18 != null) {
            textView18.setTextColor(i2);
        }
        TextView textView19 = (TextView) this.rootView.findViewById(R.id.setupInfo_fragment_binar10);
        if (textView19 != null) {
            textView19.setTextColor(i2);
        }
        TextView textView20 = (TextView) this.rootView.findViewById(R.id.setupDeviceName_fragment_binar10);
        if (textView20 != null) {
            textView20.setTextColor(i2);
        }
        TextView textView21 = (TextView) this.rootView.findViewById(R.id.setupInfoHeaterId_fragment_binar10);
        if (textView21 != null) {
            textView21.setTextColor(i2);
        }
        TextView textView22 = (TextView) this.rootView.findViewById(R.id.text_setupInfoHeaterId_fragment_binar10);
        if (textView22 != null) {
            textView22.setTextColor(i2);
        }
        TextView textView23 = (TextView) this.rootView.findViewById(R.id.setupInfoHeaterSv_fragment_binar10);
        if (textView23 != null) {
            textView23.setTextColor(i2);
        }
        TextView textView24 = (TextView) this.rootView.findViewById(R.id.text_setupInfoHeaterSv_fragment_binar10);
        if (textView24 != null) {
            textView24.setTextColor(i2);
        }
        TextView textView25 = (TextView) this.rootView.findViewById(R.id.setupInfoPanelSv_fragment_binar10);
        if (textView25 != null) {
            textView25.setTextColor(i2);
        }
        TextView textView26 = (TextView) this.rootView.findViewById(R.id.text_setupInfoPanelSv_fragment_binar10);
        if (textView26 != null) {
            textView26.setTextColor(i2);
        }
        TextView textView27 = (TextView) this.rootView.findViewById(R.id.setupInfoModemSv_fragment_binar10);
        if (textView27 != null) {
            textView27.setTextColor(i2);
        }
        TextView textView28 = (TextView) this.rootView.findViewById(R.id.text_setupInfoModemSv_fragment_binar10);
        if (textView28 != null) {
            textView28.setTextColor(i2);
        }
        TextView textView29 = (TextView) this.rootView.findViewById(R.id.setupInfoTotalHours_fragment_binar10);
        if (textView29 != null) {
            textView29.setTextColor(i2);
        }
        TextView textView30 = (TextView) this.rootView.findViewById(R.id.text_setupInfoTotalHours_fragment_binar10);
        if (textView30 != null) {
            textView30.setTextColor(i2);
        }
        TextView textView31 = (TextView) this.rootView.findViewById(R.id.setupInfoCheckUpdate_fragment_binar10);
        if (textView31 != null) {
            textView31.setTextColor(i2);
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
        editorEdit.putInt(Preferences.KEY_WORK_TIME_DAYS, iArr[3]);
        editorEdit.putInt(Preferences.KEY_WORK_TIME_HOURS, iArr[4]);
        editorEdit.putInt(Preferences.KEY_WORK_TIME_MINUTES, iArr[5]);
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
        editorEdit.apply();
        setControlData(sharedPreferences);
    }

    public static void oldProtocolVersionToPreferences(SharedPreferences sharedPreferences, int[] iArr) {
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        editorEdit.putString(Preferences.KEY_INFO_HEATER_SV, iArr[1] + "." + iArr[2] + "." + iArr[3] + "." + iArr[4]);
        editorEdit.putString(Preferences.KEY_INFO_PANEL_SV, iArr[5] + "." + iArr[6] + "." + iArr[7] + "." + iArr[8]);
        editorEdit.putInt(Preferences.KEY_INFO_TOTAL_HOURS, (iArr[9] << 8) + iArr[10]);
        editorEdit.putInt(Preferences.KEY_INFO_FUEL_LEVEL_MAX, iArr[11]);
        editorEdit.putInt(Preferences.KEY_INFO_FUEL_LEVEL, (iArr[12] << 8) + iArr[13]);
        editorEdit.putInt(Preferences.KEY_INFO_FUEL_SPENT, (iArr[14] << 8) + iArr[15]);
        editorEdit.putInt(Preferences.KEY_INFO_FUEL_CONSUMPTION, (iArr[16] << 8) + iArr[17]);
        editorEdit.apply();
    }

    /* JADX WARN: Code duplicated, block: B:31:0x008a  */
    public Intent setupToIntent() {
        int i;
        int progress;
        int progress2;
        int i2;
        int i3;
        int progress3;
        int i4;
        int minute;
        try {
            Intent intent = new Intent(Intents.MAIN_BROADCAST_ACTION);
            Switch r3 = (Switch) this.rootView.findViewById(R.id.switch_setupSystemCelsius_fragment_binar10);
            int i5 = 1;
            boolean zIsChecked = r3 != null ? r3.isChecked() : true;
            Switch r5 = (Switch) this.rootView.findViewById(R.id.switch_setupWorkUnlimited_fragment_binar10);
            if (r5 != null) {
                if (r5.isChecked()) {
                    minute = 65535;
                } else {
                    TimePicker timePicker = (TimePicker) this.rootView.findViewById(R.id.picker_setupWorkTime_fragment_binar10);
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
            Switch r6 = (Switch) this.rootView.findViewById(R.id.switch_setupWarmUpAuto_fragment_binar10);
            if (r6 == null) {
                i = -1;
            } else if (r6.isChecked()) {
                i = 2;
            } else {
                Switch r7 = (Switch) this.rootView.findViewById(R.id.switch_setupWarmUpManual_fragment_binar10);
                if (r7 != null) {
                    i = r7.isChecked() ? 3 : 0;
                } else {
                    i = -1;
                }
            }
            intent.putExtra(Intents.INTENT_WARM_UP_MODE, i);
            SeekBar seekBar = (SeekBar) this.rootView.findViewById(R.id.seek_setupWarmUpTempSetpoint_fragment_binar10);
            if (seekBar != null) {
                progress = zIsChecked ? seekBar.getProgress() + 20 : seekBar.getProgress() + 70;
            } else {
                progress = -1;
            }
            intent.putExtra(Intents.INTENT_WARM_UP_SETPOINT, progress);
            SeekBar seekBar2 = (SeekBar) this.rootView.findViewById(R.id.seek_setupPreheaterTempSetpoint_fragment_binar10);
            if (seekBar2 != null) {
                progress2 = zIsChecked ? seekBar2.getProgress() + 20 : seekBar2.getProgress() + 70;
            } else {
                progress2 = -1;
            }
            intent.putExtra(Intents.INTENT_PREHEATER_SETPOINT, progress2);
            Switch r8 = (Switch) this.rootView.findViewById(R.id.switch_setupPumpInStandby_fragment_binar10);
            if (r8 != null) {
                i2 = r8.isChecked() ? 1 : 0;
            } else {
                i2 = -1;
            }
            intent.putExtra(Intents.INTENT_PUMP_IN_STANDBY, i2);
            Switch r9 = (Switch) this.rootView.findViewById(R.id.switch_setupPumpOnEngine_fragment_binar10);
            if (r9 != null) {
                i3 = r9.isChecked() ? 1 : 0;
            } else {
                i3 = -1;
            }
            intent.putExtra(Intents.INTENT_PUMP_ON_ENGINE, i3);
            SeekBar seekBar3 = (SeekBar) this.rootView.findViewById(R.id.seek_setupFurnaceTempSetpoint_fragment_binar10);
            if (seekBar3 != null) {
                progress3 = zIsChecked ? seekBar3.getProgress() + 20 : seekBar3.getProgress() + 70;
            } else {
                progress3 = -1;
            }
            intent.putExtra(Intents.INTENT_FURNACE_SETPOINT, progress3);
            Switch r10 = (Switch) this.rootView.findViewById(R.id.switch_setupExternalOperating_fragment_binar10);
            if (r10 != null) {
                i4 = r10.isChecked() ? 1 : 0;
            } else {
                i4 = -1;
            }
            intent.putExtra(Intents.INTENT_SIGNALING_ON, i4);
            if (zIsChecked) {
                intent.putExtra(Intents.INTENT_CELSIUS, 1);
            } else {
                intent.putExtra(Intents.INTENT_CELSIUS, 0);
            }
            Switch r4 = (Switch) this.rootView.findViewById(R.id.switch_setupSystem12Hour_fragment_binar10);
            if (r4 == null) {
                i5 = -1;
            } else if (!r4.isChecked()) {
                i5 = 0;
            }
            intent.putExtra(Intents.INTENT_12_HOUR_FORMAT, i5);
            EditText editText = (EditText) this.rootView.findViewById(R.id.edit_setupDeviceName_fragment_binar10);
            String string = "";
            intent.putExtra("NAME_DEVICE", editText != null ? editText.getText().toString() : "");
            TextView textView = (TextView) this.rootView.findViewById(R.id.text_setupInfoHeaterId_fragment_binar10);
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
        try {
            boolean z = true;
            boolean z2 = bundle.getInt(Intents.INTENT_CELSIUS, -1) != 0;
            int i = bundle.getInt(Intents.INTENT_WORK_TIME, 120);
            Switch r5 = (Switch) this.rootView.findViewById(R.id.switch_setupWorkUnlimited_fragment_binar10);
            if (r5 != null) {
                r5.setChecked(i == 65535);
                r5.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.ddinform.advers.tablet.settings.SetupBinar10Fragment$$ExternalSyntheticLambda0
                    @Override // android.widget.CompoundButton.OnCheckedChangeListener
                    public final void onCheckedChanged(CompoundButton compoundButton, boolean z3) {
                        this.f$0.m922xe966e263(compoundButton, z3);
                    }
                });
                r5.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.tablet.settings.SetupBinar10Fragment$$ExternalSyntheticLambda1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        Control.isSettingsChanged = true;
                    }
                });
            }
            TimePicker timePicker = (TimePicker) this.rootView.findViewById(R.id.picker_setupWorkTime_fragment_binar10);
            if (timePicker != null) {
                timePicker.setIs24HourView(true);
                if (i < 10) {
                    i = 10;
                }
                if (i != 65535) {
                    timePicker.setHour(i / 60);
                    timePicker.setMinute(i % 60);
                }
                timePicker.setOnTimeChangedListener(new TimePicker.OnTimeChangedListener() { // from class: com.ddinform.advers.tablet.settings.SetupBinar10Fragment$$ExternalSyntheticLambda2
                    @Override // android.widget.TimePicker.OnTimeChangedListener
                    public final void onTimeChanged(TimePicker timePicker2, int i2, int i3) {
                        this.f$0.m928x34110a1(timePicker2, i2, i3);
                    }
                });
            }
            int i2 = bundle.getInt(Intents.INTENT_WARM_UP_MODE, 0);
            final Switch r6 = (Switch) this.rootView.findViewById(R.id.switch_setupWarmUpAuto_fragment_binar10);
            final Switch r7 = (Switch) this.rootView.findViewById(R.id.switch_setupWarmUpManual_fragment_binar10);
            if (r6 != null) {
                r6.setChecked(i2 == 2);
                r6.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.ddinform.advers.tablet.settings.SetupBinar10Fragment$$ExternalSyntheticLambda3
                    @Override // android.widget.CompoundButton.OnCheckedChangeListener
                    public final void onCheckedChanged(CompoundButton compoundButton, boolean z3) {
                        this.f$0.m929x902e27c0(r7, compoundButton, z3);
                    }
                });
                r6.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.tablet.settings.SetupBinar10Fragment$$ExternalSyntheticLambda4
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        Control.isSettingsChanged = true;
                    }
                });
            }
            if (r7 != null) {
                r7.setChecked(i2 == 3);
                r7.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.ddinform.advers.tablet.settings.SetupBinar10Fragment$$ExternalSyntheticLambda5
                    @Override // android.widget.CompoundButton.OnCheckedChangeListener
                    public final void onCheckedChanged(CompoundButton compoundButton, boolean z3) {
                        this.f$0.m930xaa0855fe(r6, compoundButton, z3);
                    }
                });
                r7.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.tablet.settings.SetupBinar10Fragment$$ExternalSyntheticLambda6
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        Control.isSettingsChanged = true;
                    }
                });
            }
            int i3 = bundle.getInt(Intents.INTENT_WARM_UP_SETPOINT, 88);
            SeekBar seekBar = (SeekBar) this.rootView.findViewById(R.id.seek_setupWarmUpTempSetpoint_fragment_binar10);
            if (seekBar != null) {
                if (z2) {
                    seekBar.setProgress(i3 - 20);
                } else {
                    seekBar.setProgress(i3 - 70);
                }
                seekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { // from class: com.ddinform.advers.tablet.settings.SetupBinar10Fragment.2
                    @Override // android.widget.SeekBar.OnSeekBarChangeListener
                    public void onStartTrackingTouch(SeekBar seekBar2) {
                    }

                    @Override // android.widget.SeekBar.OnSeekBarChangeListener
                    public void onProgressChanged(SeekBar seekBar2, int i4, boolean z3) {
                        SetupBinar10Fragment.this.updateTextSetup();
                        Control.isSettingsChanged = true;
                    }

                    @Override // android.widget.SeekBar.OnSeekBarChangeListener
                    public void onStopTrackingTouch(SeekBar seekBar2) {
                        SetupBinar10Fragment setupBinar10Fragment = SetupBinar10Fragment.this;
                        setupBinar10Fragment.onClickSave(setupBinar10Fragment.rootView);
                    }
                });
            }
            int i4 = bundle.getInt(Intents.INTENT_PREHEATER_SETPOINT, 88);
            SeekBar seekBar2 = (SeekBar) this.rootView.findViewById(R.id.seek_setupPreheaterTempSetpoint_fragment_binar10);
            if (seekBar2 != null) {
                if (z2) {
                    seekBar2.setProgress(i4 - 20);
                } else {
                    seekBar2.setProgress(i4 - 70);
                }
                seekBar2.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { // from class: com.ddinform.advers.tablet.settings.SetupBinar10Fragment.3
                    @Override // android.widget.SeekBar.OnSeekBarChangeListener
                    public void onStartTrackingTouch(SeekBar seekBar3) {
                    }

                    @Override // android.widget.SeekBar.OnSeekBarChangeListener
                    public void onProgressChanged(SeekBar seekBar3, int i5, boolean z3) {
                        SetupBinar10Fragment.this.updateTextSetup();
                        Control.isSettingsChanged = true;
                    }

                    @Override // android.widget.SeekBar.OnSeekBarChangeListener
                    public void onStopTrackingTouch(SeekBar seekBar3) {
                        SetupBinar10Fragment setupBinar10Fragment = SetupBinar10Fragment.this;
                        setupBinar10Fragment.onClickSave(setupBinar10Fragment.rootView);
                    }
                });
            }
            int i5 = bundle.getInt(Intents.INTENT_PUMP_IN_STANDBY, 1);
            Switch r8 = (Switch) this.rootView.findViewById(R.id.switch_setupPumpInStandby_fragment_binar10);
            if (r8 != null) {
                r8.setChecked(i5 == 1);
                r8.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.ddinform.advers.tablet.settings.SetupBinar10Fragment$$ExternalSyntheticLambda7
                    @Override // android.widget.CompoundButton.OnCheckedChangeListener
                    public final void onCheckedChanged(CompoundButton compoundButton, boolean z3) {
                        this.f$0.m931xc3e2843c(compoundButton, z3);
                    }
                });
                r8.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.tablet.settings.SetupBinar10Fragment$$ExternalSyntheticLambda8
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        Control.isSettingsChanged = true;
                    }
                });
            }
            int i6 = bundle.getInt(Intents.INTENT_PUMP_ON_ENGINE, 1);
            Switch r9 = (Switch) this.rootView.findViewById(R.id.switch_setupPumpOnEngine_fragment_binar10);
            if (r9 != null) {
                r9.setChecked(i6 == 1);
                r9.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.ddinform.advers.tablet.settings.SetupBinar10Fragment$$ExternalSyntheticLambda9
                    @Override // android.widget.CompoundButton.OnCheckedChangeListener
                    public final void onCheckedChanged(CompoundButton compoundButton, boolean z3) {
                        this.f$0.m923x67539153(compoundButton, z3);
                    }
                });
                r9.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.tablet.settings.SetupBinar10Fragment$$ExternalSyntheticLambda11
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        Control.isSettingsChanged = true;
                    }
                });
            }
            int i7 = bundle.getInt(Intents.INTENT_FURNACE_SETPOINT, 60);
            SeekBar seekBar3 = (SeekBar) this.rootView.findViewById(R.id.seek_setupFurnaceTempSetpoint_fragment_binar10);
            if (seekBar3 != null) {
                if (z2) {
                    seekBar3.setProgress(i7 - 20);
                } else {
                    seekBar3.setProgress(i7 - 70);
                }
                seekBar3.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { // from class: com.ddinform.advers.tablet.settings.SetupBinar10Fragment.4
                    @Override // android.widget.SeekBar.OnSeekBarChangeListener
                    public void onStartTrackingTouch(SeekBar seekBar4) {
                    }

                    @Override // android.widget.SeekBar.OnSeekBarChangeListener
                    public void onProgressChanged(SeekBar seekBar4, int i8, boolean z3) {
                        SetupBinar10Fragment.this.updateTextSetup();
                        Control.isSettingsChanged = true;
                    }

                    @Override // android.widget.SeekBar.OnSeekBarChangeListener
                    public void onStopTrackingTouch(SeekBar seekBar4) {
                        SetupBinar10Fragment setupBinar10Fragment = SetupBinar10Fragment.this;
                        setupBinar10Fragment.onClickSave(setupBinar10Fragment.rootView);
                    }
                });
            }
            int i8 = bundle.getInt(Intents.INTENT_SIGNALING_ON, 1);
            Switch r10 = (Switch) this.rootView.findViewById(R.id.switch_setupExternalOperating_fragment_binar10);
            if (r10 != null) {
                r10.setChecked(i8 == 1);
                r10.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.ddinform.advers.tablet.settings.SetupBinar10Fragment$$ExternalSyntheticLambda18
                    @Override // android.widget.CompoundButton.OnCheckedChangeListener
                    public final void onCheckedChanged(CompoundButton compoundButton, boolean z3) {
                        this.f$0.m924x812dbf91(compoundButton, z3);
                    }
                });
                r10.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.tablet.settings.SetupBinar10Fragment$$ExternalSyntheticLambda19
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        Control.isSettingsChanged = true;
                    }
                });
            }
            final Switch r4 = (Switch) this.rootView.findViewById(R.id.switch_setupSystemCelsius_fragment_binar10);
            final Switch r11 = (Switch) this.rootView.findViewById(R.id.switch_setupSystemFahrenheit_fragment_binar10);
            if (r4 != null) {
                r4.setChecked(z2);
                r4.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.ddinform.advers.tablet.settings.SetupBinar10Fragment$$ExternalSyntheticLambda20
                    @Override // android.widget.CompoundButton.OnCheckedChangeListener
                    public final void onCheckedChanged(CompoundButton compoundButton, boolean z3) {
                        this.f$0.m925x9b07edcf(r11, compoundButton, z3);
                    }
                });
                r4.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.tablet.settings.SetupBinar10Fragment$$ExternalSyntheticLambda21
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        Control.isSettingsChanged = true;
                    }
                });
            }
            if (r11 != null) {
                r11.setChecked(!z2);
                r11.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.ddinform.advers.tablet.settings.SetupBinar10Fragment$$ExternalSyntheticLambda22
                    @Override // android.widget.CompoundButton.OnCheckedChangeListener
                    public final void onCheckedChanged(CompoundButton compoundButton, boolean z3) {
                        this.f$0.m926xb4e21c0d(r4, compoundButton, z3);
                    }
                });
                r11.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.tablet.settings.SetupBinar10Fragment$$ExternalSyntheticLambda23
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        Control.isSettingsChanged = true;
                    }
                });
            }
            int i9 = bundle.getInt(Intents.INTENT_12_HOUR_FORMAT, 0);
            Switch r12 = (Switch) this.rootView.findViewById(R.id.switch_setupSystem12Hour_fragment_binar10);
            if (r12 != null) {
                if (i9 != 1) {
                    z = false;
                }
                r12.setChecked(z);
                r12.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.ddinform.advers.tablet.settings.SetupBinar10Fragment$$ExternalSyntheticLambda24
                    @Override // android.widget.CompoundButton.OnCheckedChangeListener
                    public final void onCheckedChanged(CompoundButton compoundButton, boolean z3) {
                        this.f$0.m927xcebc4a4b(compoundButton, z3);
                    }
                });
                r12.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.tablet.settings.SetupBinar10Fragment$$ExternalSyntheticLambda25
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        Control.isSettingsChanged = true;
                    }
                });
            }
            String string = bundle.getString("NAME_DEVICE", "Binar-10");
            EditText editText = (EditText) this.rootView.findViewById(R.id.edit_setupDeviceName_fragment_binar10);
            if (editText != null) {
                editText.setText(string);
            }
            TextView textView = (TextView) this.rootView.findViewById(R.id.text_setupInfoHeaterId_fragment_binar10);
            String string2 = bundle.getString(Intents.INTENT_ID_DEVICE, "");
            if (textView != null) {
                textView.setText(string2);
            }
            TextView textView2 = (TextView) this.rootView.findViewById(R.id.text_setupInfoHeaterSv_fragment_binar10);
            this.versionHeater = bundle.getString("VERSION_HEATER", "-.-.-.-");
            if (textView2 != null) {
                textView2.setText(Control.globalVersionHeater);
            }
            TextView textView3 = (TextView) this.rootView.findViewById(R.id.text_setupInfoPanelSv_fragment_binar10);
            this.versionPanel = bundle.getString("VERSION_PANEL", "-.-.-.-");
            if (textView3 != null) {
                textView3.setText(Control.globalVersionPanel);
            }
            TextView textView4 = (TextView) this.rootView.findViewById(R.id.text_setupInfoModemSv_fragment_binar10);
            bundle.getString(Intents.INTENT_VERSION_MODEM, "-.-.-.-");
            if (textView4 != null) {
                textView4.setText(Control.globalVersionModem);
            }
            TextView textView5 = (TextView) this.rootView.findViewById(R.id.text_setupInfoTotalHours_fragment_binar10);
            int i10 = bundle.getInt(Intents.INTENT_TOTAL_HOURS, 0);
            if (textView5 != null) {
                textView5.setText(i10);
            }
            viewWorkTime();
        } catch (Exception e) {
            e.printStackTrace();
            Log.e(TAG, "bundleToSetup, exception: " + e);
        }
    }

    /* JADX INFO: renamed from: lambda$bundleToSetup$1$com-ddinform-advers-tablet-settings-SetupBinar10Fragment, reason: not valid java name */
    /* synthetic */ void m922xe966e263(CompoundButton compoundButton, boolean z) {
        viewWorkTime();
        onClickSave(this.rootView);
    }

    /* JADX INFO: renamed from: lambda$bundleToSetup$3$com-ddinform-advers-tablet-settings-SetupBinar10Fragment, reason: not valid java name */
    /* synthetic */ void m928x34110a1(TimePicker timePicker, int i, int i2) {
        if ((i * 60) + i2 < 10) {
            timePicker.setMinute(10);
        }
        Control.isSettingsChanged = true;
        onClickSave(this.rootView);
    }

    /* JADX INFO: renamed from: lambda$bundleToSetup$4$com-ddinform-advers-tablet-settings-SetupBinar10Fragment, reason: not valid java name */
    /* synthetic */ void m929x902e27c0(Switch r1, CompoundButton compoundButton, boolean z) {
        if (compoundButton.isPressed() && r1 != null && z) {
            r1.setChecked(false);
        }
        onClickSave(this.rootView);
    }

    /* JADX INFO: renamed from: lambda$bundleToSetup$6$com-ddinform-advers-tablet-settings-SetupBinar10Fragment, reason: not valid java name */
    /* synthetic */ void m930xaa0855fe(Switch r1, CompoundButton compoundButton, boolean z) {
        if (compoundButton.isPressed() && r1 != null && z) {
            r1.setChecked(false);
        }
        onClickSave(this.rootView);
    }

    /* JADX INFO: renamed from: lambda$bundleToSetup$8$com-ddinform-advers-tablet-settings-SetupBinar10Fragment, reason: not valid java name */
    /* synthetic */ void m931xc3e2843c(CompoundButton compoundButton, boolean z) {
        onClickSave(this.rootView);
    }

    /* JADX INFO: renamed from: lambda$bundleToSetup$10$com-ddinform-advers-tablet-settings-SetupBinar10Fragment, reason: not valid java name */
    /* synthetic */ void m923x67539153(CompoundButton compoundButton, boolean z) {
        onClickSave(this.rootView);
    }

    /* JADX INFO: renamed from: lambda$bundleToSetup$12$com-ddinform-advers-tablet-settings-SetupBinar10Fragment, reason: not valid java name */
    /* synthetic */ void m924x812dbf91(CompoundButton compoundButton, boolean z) {
        onClickSave(this.rootView);
    }

    /* JADX INFO: renamed from: lambda$bundleToSetup$14$com-ddinform-advers-tablet-settings-SetupBinar10Fragment, reason: not valid java name */
    /* synthetic */ void m925x9b07edcf(Switch r1, CompoundButton compoundButton, boolean z) {
        if (compoundButton.isPressed()) {
            if (r1 != null) {
                r1.setChecked(!z);
            }
            changeUnit();
            updateTextSetup();
            onClickSave(this.rootView);
        }
    }

    /* JADX INFO: renamed from: lambda$bundleToSetup$16$com-ddinform-advers-tablet-settings-SetupBinar10Fragment, reason: not valid java name */
    /* synthetic */ void m926xb4e21c0d(Switch r1, CompoundButton compoundButton, boolean z) {
        if (compoundButton.isPressed()) {
            if (r1 != null) {
                r1.setChecked(!z);
            }
            changeUnit();
            updateTextSetup();
            onClickSave(this.rootView);
        }
    }

    /* JADX INFO: renamed from: lambda$bundleToSetup$18$com-ddinform-advers-tablet-settings-SetupBinar10Fragment, reason: not valid java name */
    /* synthetic */ void m927xcebc4a4b(CompoundButton compoundButton, boolean z) {
        onClickSave(this.rootView);
    }

    public static Bundle preferencesToBundle(SharedPreferences sharedPreferences) {
        int i;
        try {
            Bundle bundle = new Bundle();
            int i2 = 1;
            if (sharedPreferences.getInt(Preferences.KEY_WORK_TIME_UNLIMITED, 0) != 1) {
                sharedPreferences.getInt(Preferences.KEY_WORK_TIME_HOURS, 0);
                sharedPreferences.getInt(Preferences.KEY_WORK_TIME_MINUTES, 0);
                bundle.putInt(Intents.INTENT_WORK_TIME, Control.workTime);
                Log.i(TAG, "intent.putInt work_time: " + Control.workTime);
            } else {
                bundle.putInt(Intents.INTENT_WORK_TIME, 65535);
            }
            if (sharedPreferences.getInt(Preferences.KEY_WARM_UP_AUTO, 0) == 1) {
                i = 2;
            } else {
                i = sharedPreferences.getInt(Preferences.KEY_WARM_UP_MANUAL, 0) == 1 ? 3 : 0;
            }
            bundle.putInt(Intents.INTENT_WARM_UP_MODE, i);
            bundle.putInt(Intents.INTENT_WARM_UP_SETPOINT, sharedPreferences.getInt(Preferences.KEY_WARM_UP_SETPOINT, 0));
            bundle.putInt(Intents.INTENT_PREHEATER_SETPOINT, sharedPreferences.getInt(Preferences.KEY_PREHEATER_TEMP_SETPOINT, 0));
            bundle.putInt(Intents.INTENT_PUMP_IN_STANDBY, sharedPreferences.getInt(Preferences.KEY_PUMP_IN_STANDBY, 0) == 1 ? 1 : 0);
            bundle.putInt(Intents.INTENT_PUMP_ON_ENGINE, sharedPreferences.getInt(Preferences.KEY_PUMP_ON_ENGINE, 0) == 1 ? 1 : 0);
            bundle.putInt(Intents.INTENT_FURNACE_SETPOINT, sharedPreferences.getInt(Preferences.KEY_FURNACE_TEMP_SETPOINT, 0));
            bundle.putInt(Intents.INTENT_SIGNALING_ON, sharedPreferences.getInt(Preferences.KEY_EXTERNAL_OPERATING, 0) == 1 ? 1 : 0);
            bundle.putInt(Intents.INTENT_CELSIUS, sharedPreferences.getInt(Preferences.KEY_CELSIUS, 1) == 1 ? 1 : 0);
            if (sharedPreferences.getInt(Preferences.KEY_12_HOUR_FORMAT, 0) != 1) {
                i2 = 0;
            }
            bundle.putInt(Intents.INTENT_12_HOUR_FORMAT, i2);
            bundle.putString("VERSION_HEATER", sharedPreferences.getString(Preferences.KEY_INFO_HEATER_SV, Control.globalVersionHeater));
            bundle.putString("VERSION_PANEL", sharedPreferences.getString(Preferences.KEY_WORK_BY_PANEL, Control.globalVersionPanel));
            bundle.putInt("total_hours", sharedPreferences.getInt(Preferences.KEY_INFO_TOTAL_HOURS, 0));
            return bundle;
        } catch (Exception e) {
            e.printStackTrace();
            Log.e(TAG, "preferencesToBundle, exception: " + e);
            return null;
        }
    }

    public static boolean bundleToPreferences(SharedPreferences sharedPreferences, Bundle bundle) {
        boolean z;
        try {
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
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
                editorEdit.putInt(Preferences.KEY_PUMP_IN_STANDBY, i5 & 1);
                z = true;
            }
            int i6 = bundle.getInt(Intents.INTENT_PUMP_ON_ENGINE, -1);
            if (i6 != -1) {
                editorEdit.putInt(Preferences.KEY_PUMP_ON_ENGINE, i6 & 1);
                z = true;
            }
            int i7 = bundle.getInt(Intents.INTENT_FURNACE_SETPOINT, -1);
            if (i7 != -1) {
                editorEdit.putInt(Preferences.KEY_FURNACE_TEMP_SETPOINT, i7);
                z = true;
            }
            int i8 = bundle.getInt(Intents.INTENT_SIGNALING_ON, -1);
            if (i8 != -1) {
                editorEdit.putInt(Preferences.KEY_EXTERNAL_OPERATING, i8 & 1);
                z = true;
            }
            int i9 = bundle.getInt(Intents.INTENT_CELSIUS, -1);
            if (i9 != -1) {
                editorEdit.putInt(Preferences.KEY_CELSIUS, i9 & 1);
                z = true;
            }
            int i10 = bundle.getInt(Intents.INTENT_12_HOUR_FORMAT, 0);
            if (i10 != -1) {
                editorEdit.putInt(Preferences.KEY_12_HOUR_FORMAT, i10 & 1);
            } else {
                z2 = z;
            }
            String string = bundle.getString("NAME_DEVICE", null);
            if (string != null) {
                editorEdit.putString("NAME_DEVICE", string);
            }
            String string2 = bundle.getString("VERSION_HEATER", null);
            if (string2 != null) {
                editorEdit.putString(Preferences.KEY_INFO_HEATER_SV, string2);
            }
            String string3 = bundle.getString("VERSION_PANEL", null);
            if (string3 != null) {
                editorEdit.putString(Preferences.KEY_INFO_PANEL_SV, string3);
            }
            String string4 = bundle.getString(Intents.INTENT_VERSION_MODEM, null);
            if (string4 != null) {
                editorEdit.putString(Preferences.KEY_INFO_MODEM_SV, string4);
            }
            String string5 = bundle.getString(Intents.INTENT_ID_DEVICE, "");
            if (!string5.isEmpty()) {
                editorEdit.putString(Preferences.KEY_INFO_HEATER_ID, string5);
                Log.i(TAG, "bundleToPreferences idHeater:" + string5);
            }
            int i11 = bundle.getInt(Intents.INTENT_TOTAL_HOURS, 0);
            if (i11 != 0) {
                editorEdit.putInt(Preferences.KEY_INFO_TOTAL_HOURS, i11);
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
        TimePicker timePicker = (TimePicker) this.rootView.findViewById(R.id.picker_setupWorkTime_fragment_binar10);
        if (timePicker != null) {
            timePicker.setIs24HourView(true);
        }
    }

    private static void setControlData(SharedPreferences sharedPreferences) {
        Control.isCelsius = sharedPreferences.getInt(Preferences.KEY_CELSIUS, 1) == 1;
        Control.is12H = sharedPreferences.getInt(Preferences.KEY_12_HOUR_FORMAT, 0) == 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateTextSetup() {
        final SeekBar seekBar = (SeekBar) this.rootView.findViewById(R.id.seek_setupWarmUpTempSetpoint_fragment_binar10);
        final EditText editText = (EditText) this.rootView.findViewById(R.id.text_setupWarmUpTempSetpoint_fragment_binar10);
        final SeekBar seekBar2 = (SeekBar) this.rootView.findViewById(R.id.seek_setupPreheaterTempSetpoint_fragment_binar10);
        final EditText editText2 = (EditText) this.rootView.findViewById(R.id.text_setupPreheaterTempSetpoint_fragment_binar10);
        final SeekBar seekBar3 = (SeekBar) this.rootView.findViewById(R.id.seek_setupFurnaceTempSetpoint_fragment_binar10);
        final EditText editText3 = (EditText) this.rootView.findViewById(R.id.text_setupFurnaceTempSetpoint_fragment_binar10);
        Switch r6 = (Switch) this.rootView.findViewById(R.id.switch_setupSystemCelsius_fragment_binar10);
        if (r6 == null || seekBar == null || seekBar2 == null || seekBar3 == null || editText == null || editText2 == null || editText3 == null) {
            return;
        }
        if (r6.isChecked()) {
            final String string = getString(R.string.celsiusTemperature);
            InputFilter[] inputFilterArr = {new InputFilter.LengthFilter(4)};
            editText.setFilters(inputFilterArr);
            editText.setText((seekBar.getProgress() + 20) + string);
            editText.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.ddinform.advers.tablet.settings.SetupBinar10Fragment$$ExternalSyntheticLambda12
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view, boolean z) {
                    this.f$0.m933xe01d757b(editText, string, seekBar, view, z);
                }
            });
            editText2.setFilters(inputFilterArr);
            editText2.setText((seekBar2.getProgress() + 20) + string);
            editText2.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.ddinform.advers.tablet.settings.SetupBinar10Fragment$$ExternalSyntheticLambda13
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view, boolean z) {
                    this.f$0.m934x6d0a8c9a(editText2, string, seekBar2, view, z);
                }
            });
            editText3.setFilters(inputFilterArr);
            editText3.setText((seekBar3.getProgress() + 30) + string);
            editText3.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.ddinform.advers.tablet.settings.SetupBinar10Fragment$$ExternalSyntheticLambda14
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view, boolean z) {
                    this.f$0.m935xf9f7a3b9(editText3, string, seekBar3, view, z);
                }
            });
            return;
        }
        final String string2 = getString(R.string.fahrenheitTemperature);
        InputFilter[] inputFilterArr2 = {new InputFilter.LengthFilter(5)};
        editText.setFilters(inputFilterArr2);
        editText.setText((seekBar.getProgress() + 70) + string2);
        editText.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.ddinform.advers.tablet.settings.SetupBinar10Fragment$$ExternalSyntheticLambda15
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                this.f$0.m936x86e4bad8(editText, string2, seekBar, view, z);
            }
        });
        editText2.setFilters(inputFilterArr2);
        editText2.setText((seekBar2.getProgress() + 70) + string2);
        editText2.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.ddinform.advers.tablet.settings.SetupBinar10Fragment$$ExternalSyntheticLambda16
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                this.f$0.m937x13d1d1f7(editText2, string2, seekBar2, view, z);
            }
        });
        editText3.setFilters(inputFilterArr2);
        editText3.setText((seekBar3.getProgress() + 90) + string2);
        editText3.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.ddinform.advers.tablet.settings.SetupBinar10Fragment$$ExternalSyntheticLambda17
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                this.f$0.m938xa0bee916(editText3, string2, seekBar3, view, z);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$updateTextSetup$20$com-ddinform-advers-tablet-settings-SetupBinar10Fragment, reason: not valid java name */
    /* synthetic */ void m933xe01d757b(EditText editText, String str, SeekBar seekBar, View view, boolean z) {
        if (z) {
            return;
        }
        int i = Integer.parseInt(editText.getText().toString().split(str)[0]);
        if ((i <= 90) && (i >= 20)) {
            seekBar.setProgress(i - 20);
            editText.setText((seekBar.getProgress() + 20) + str);
            return;
        }
        if (i < 20) {
            seekBar.setProgress(0);
            editText.setText((seekBar.getProgress() + 20) + str);
            Toast.makeText(this.activity, R.string.toast_range_20_to_90, 0).show();
        }
        if (i > 90) {
            seekBar.setProgress(70);
            editText.setText((seekBar.getProgress() + 20) + str);
            Toast.makeText(this.activity, R.string.toast_range_20_to_90, 0).show();
        }
    }

    /* JADX INFO: renamed from: lambda$updateTextSetup$21$com-ddinform-advers-tablet-settings-SetupBinar10Fragment, reason: not valid java name */
    /* synthetic */ void m934x6d0a8c9a(EditText editText, String str, SeekBar seekBar, View view, boolean z) {
        if (z) {
            return;
        }
        int i = Integer.parseInt(editText.getText().toString().split(str)[0]);
        if ((i <= 90) && (i >= 20)) {
            seekBar.setProgress(i - 20);
            editText.setText((seekBar.getProgress() + 20) + str);
            return;
        }
        if (i < 20) {
            seekBar.setProgress(0);
            editText.setText((seekBar.getProgress() + 20) + str);
            Toast.makeText(this.activity, R.string.toast_range_20_to_90, 0).show();
        }
        if (i > 90) {
            seekBar.setProgress(70);
            editText.setText((seekBar.getProgress() + 20) + str);
            Toast.makeText(this.activity, R.string.toast_range_20_to_90, 0).show();
        }
    }

    /* JADX INFO: renamed from: lambda$updateTextSetup$22$com-ddinform-advers-tablet-settings-SetupBinar10Fragment, reason: not valid java name */
    /* synthetic */ void m935xf9f7a3b9(EditText editText, String str, SeekBar seekBar, View view, boolean z) {
        if (z) {
            return;
        }
        int i = Integer.parseInt(editText.getText().toString().split(str)[0]);
        if ((i <= 60) && (i >= 30)) {
            seekBar.setProgress(i - 30);
            editText.setText((seekBar.getProgress() + 30) + str);
            return;
        }
        if (i < 30) {
            seekBar.setProgress(0);
            editText.setText((seekBar.getProgress() + 30) + str);
            Toast.makeText(this.activity, R.string.toast_range_30_to_60, 0).show();
        }
        if (i > 60) {
            seekBar.setProgress(30);
            editText.setText((seekBar.getProgress() + 30) + str);
            Toast.makeText(this.activity, R.string.toast_range_30_to_60, 0).show();
        }
    }

    /* JADX INFO: renamed from: lambda$updateTextSetup$23$com-ddinform-advers-tablet-settings-SetupBinar10Fragment, reason: not valid java name */
    /* synthetic */ void m936x86e4bad8(EditText editText, String str, SeekBar seekBar, View view, boolean z) {
        if (z) {
            return;
        }
        int i = Integer.parseInt(editText.getText().toString().split(str)[0]);
        if ((i <= 194) && (i >= 70)) {
            seekBar.setProgress(i - 70);
            editText.setText((seekBar.getProgress() + 70) + str);
            return;
        }
        if (i < 70) {
            seekBar.setProgress(0);
            editText.setText((seekBar.getProgress() + 70) + str);
            Toast.makeText(this.activity, R.string.toast_range_70_to_194, 0).show();
        }
        if (i > 194) {
            seekBar.setProgress(124);
            editText.setText((seekBar.getProgress() + 70) + str);
            Toast.makeText(this.activity, R.string.toast_range_70_to_194, 0).show();
        }
    }

    /* JADX INFO: renamed from: lambda$updateTextSetup$24$com-ddinform-advers-tablet-settings-SetupBinar10Fragment, reason: not valid java name */
    /* synthetic */ void m937x13d1d1f7(EditText editText, String str, SeekBar seekBar, View view, boolean z) {
        if (z) {
            return;
        }
        int i = Integer.parseInt(editText.getText().toString().split(str)[0]);
        if ((i <= 194) && (i >= 70)) {
            seekBar.setProgress(i - 70);
            editText.setText((seekBar.getProgress() + 70) + str);
            return;
        }
        if (i < 70) {
            seekBar.setProgress(0);
            editText.setText((seekBar.getProgress() + 70) + str);
            Toast.makeText(this.activity, R.string.toast_range_70_to_194, 0).show();
        }
        if (i > 194) {
            seekBar.setProgress(124);
            editText.setText((seekBar.getProgress() + 70) + str);
            Toast.makeText(this.activity, R.string.toast_range_70_to_194, 0).show();
        }
    }

    /* JADX INFO: renamed from: lambda$updateTextSetup$25$com-ddinform-advers-tablet-settings-SetupBinar10Fragment, reason: not valid java name */
    /* synthetic */ void m938xa0bee916(EditText editText, String str, SeekBar seekBar, View view, boolean z) {
        if (z) {
            return;
        }
        int i = Integer.parseInt(editText.getText().toString().split(str)[0]);
        if ((i <= 120) && (i >= 90)) {
            seekBar.setProgress(i - 90);
            editText.setText((seekBar.getProgress() + 90) + str);
            return;
        }
        if (i < 90) {
            seekBar.setProgress(0);
            editText.setText((seekBar.getProgress() + 90) + str);
            Toast.makeText(this.activity, R.string.toast_range_90_to_140, 0).show();
        }
        if (i > 140) {
            seekBar.setProgress(50);
            editText.setText((seekBar.getProgress() + 90) + str);
            Toast.makeText(this.activity, R.string.toast_range_90_to_140, 0).show();
        }
    }

    private void changeUnit() {
        SeekBar seekBar = (SeekBar) this.rootView.findViewById(R.id.seek_setupWarmUpTempSetpoint_fragment_binar10);
        SeekBar seekBar2 = (SeekBar) this.rootView.findViewById(R.id.seek_setupPreheaterTempSetpoint_fragment_binar10);
        SeekBar seekBar3 = (SeekBar) this.rootView.findViewById(R.id.seek_setupFurnaceTempSetpoint_fragment_binar10);
        Switch r3 = (Switch) this.rootView.findViewById(R.id.switch_setupSystemCelsius_fragment_binar10);
        if (r3 == null || seekBar == null || seekBar2 == null || seekBar3 == null) {
            return;
        }
        if (r3.isChecked()) {
            seekBar.setMax(255);
            seekBar2.setMax(255);
            seekBar3.setMax(255);
            seekBar.setProgress(Math.round(Control.farToCel(seekBar.getProgress() + 70) - 20.0f));
            seekBar2.setProgress(Math.round(Control.farToCel(seekBar2.getProgress() + 70) - 20.0f));
            seekBar3.setProgress(Math.round(Control.farToCel(seekBar3.getProgress() + 90) - 30.0f));
            seekBar.setMax(70);
            seekBar2.setMax(70);
            seekBar3.setMax(30);
            return;
        }
        seekBar.setMax(255);
        seekBar2.setMax(255);
        seekBar3.setMax(255);
        seekBar.setProgress(Math.round(Control.celToFar(seekBar.getProgress() + 20) - 70.0f));
        seekBar2.setProgress(Math.round(Control.celToFar(seekBar2.getProgress() + 20) - 70.0f));
        seekBar3.setProgress(Math.round(Control.celToFar(seekBar3.getProgress() + 60) - 90.0f));
        seekBar.setMax(124);
        seekBar2.setMax(124);
        seekBar3.setMax(50);
    }

    public void onClickCheckUpdate() {
        SetupBinar10Fragment setupBinar10Fragment = (SetupBinar10Fragment) getActivity().getSupportFragmentManager().findFragmentByTag("SETUP_BINAR10_FRAGMENT");
        if (setupBinar10Fragment != null && setupBinar10Fragment.isVisible()) {
            hideFragment(setupBinar10Fragment);
        }
        getActivity().getSupportFragmentManager().beginTransaction();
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

    public void hideFragment(Fragment fragment) {
        FragmentTransaction fragmentTransactionBeginTransaction = getActivity().getSupportFragmentManager().beginTransaction();
        fragmentTransactionBeginTransaction.setCustomAnimations(android.R.animator.fade_in, android.R.animator.fade_out);
        fragmentTransactionBeginTransaction.hide(fragment);
        Log.d("Shown", "Hide");
        fragmentTransactionBeginTransaction.commit();
    }
}

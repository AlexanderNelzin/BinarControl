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
import android.widget.Button;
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
import com.budiyev.android.codescanner.BarcodeUtils;
import com.ddinform.advers.Control;
import com.ddinform.advers.R;
import com.ddinform.advers.utils.domain.Intents;
import com.ddinform.advers.utils.domain.Preferences;
import java.util.Timer;
import java.util.TimerTask;

/* JADX INFO: loaded from: classes.dex */
public class SetupBinarFragment extends Fragment {
    public static final String BROADCAST_ACTION = "com.ddinform.advers.tablet.settings.SetupBinarFragment";
    private static final String TAG = "SetupBinarFragment";
    public static boolean isAction;
    Activity activity;
    String id_device;
    View rootView;
    int typeDevice;
    String versionHeater;
    String versionPanel;

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.rootView = layoutInflater.inflate(R.layout.fragment_setup_binar, viewGroup, false);
        this.activity.getWindow().addFlags(Integer.MIN_VALUE);
        this.activity.getWindow().setStatusBarColor(ContextCompat.getColor(this.activity, R.color.background_light_start));
        this.activity.getWindow().setNavigationBarColor(ContextCompat.getColor(this.activity, R.color.background_light_start));
        if (Build.VERSION.SDK_INT >= 26 && ContextCompat.getColor(this.activity, R.color.background_light_start) != -16777216) {
            this.activity.getWindow().getDecorView().setSystemUiVisibility(16);
        }
        try {
            Bundle arguments = getArguments();
            if (arguments != null) {
                boolean z = arguments.getBoolean("STATE_CONTRAST_THEME");
                if (z) {
                    setContrastView(z);
                }
                Log.e(TAG, "state_contrast_theme, state: " + z);
            }
        } catch (Exception e) {
            e.printStackTrace();
            Log.e(TAG, "state_contrast_theme, exception: " + e);
        }
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            bundleToSetup(arguments2);
            Log.e(TAG, "arguments getArguments: " + arguments2);
        }
        updateTextSetup();
        return this.rootView;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        Button button = (Button) view.findViewById(R.id.setupInfoCheckUpdate_fragment_binar);
        Button button2 = (Button) view.findViewById(R.id.setupInfoDebug_fragment_binar);
        button.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.tablet.settings.SetupBinarFragment$$ExternalSyntheticLambda11
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f$0.m952x6d9472a1(view2);
            }
        });
        button2.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.tablet.settings.SetupBinarFragment$$ExternalSyntheticLambda22
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f$0.m953x6ecac580(view2);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$onViewCreated$0$com-ddinform-advers-tablet-settings-SetupBinarFragment, reason: not valid java name */
    /* synthetic */ void m952x6d9472a1(View view) {
        onClickCheckUpdate();
    }

    /* JADX INFO: renamed from: lambda$onViewCreated$1$com-ddinform-advers-tablet-settings-SetupBinarFragment, reason: not valid java name */
    /* synthetic */ void m953x6ecac580(View view) {
        onClickDebug();
    }

    public SetupBinarFragment(Activity activity) {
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
        new Timer().schedule(new TimerTask() { // from class: com.ddinform.advers.tablet.settings.SetupBinarFragment.1
            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                Intent intent = SetupBinarFragment.this.setupToIntent();
                if (intent != null) {
                    intent.putExtra(Intents.INTENT_VIEW_TIMERS, true);
                    SetupBinarFragment.this.activity.setResult(-1, intent);
                }
                if (view != null) {
                    ((InputMethodManager) SetupBinarFragment.this.activity.getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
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
        TextView textView = (TextView) this.rootView.findViewById(R.id.setupWorkTime);
        if (textView != null) {
            textView.setTextColor(i2);
        }
        TextView textView2 = (TextView) this.rootView.findViewById(R.id.setupWorkUnlimited);
        if (textView2 != null) {
            textView2.setTextColor(i2);
        }
        TextView textView3 = (TextView) this.rootView.findViewById(R.id.setupPreheaterAndWarmUp);
        if (textView3 != null) {
            textView3.setTextColor(i2);
        }
        TextView textView4 = (TextView) this.rootView.findViewById(R.id.setupWarmUpAuto);
        if (textView4 != null) {
            textView4.setTextColor(i2);
        }
        TextView textView5 = (TextView) this.rootView.findViewById(R.id.setupWarmUpManual);
        if (textView5 != null) {
            textView5.setTextColor(i2);
        }
        TextView textView6 = (TextView) this.rootView.findViewById(R.id.setupWarmUpTSetPoint);
        if (textView6 != null) {
            textView6.setTextColor(i2);
        }
        EditText editText = (EditText) this.rootView.findViewById(R.id.text_setupWarmUpTempSetpoint);
        if (editText != null) {
            editText.setTextColor(i2);
        }
        TextView textView7 = (TextView) this.rootView.findViewById(R.id.setupPreheaterTSetPoint);
        if (textView7 != null) {
            textView7.setTextColor(i2);
        }
        EditText editText2 = (EditText) this.rootView.findViewById(R.id.text_setupPreheaterTempSetpoint);
        if (editText2 != null) {
            editText2.setTextColor(i2);
        }
        TextView textView8 = (TextView) this.rootView.findViewById(R.id.setupPumpAndVehicleHeater);
        if (textView8 != null) {
            textView8.setTextColor(i2);
        }
        TextView textView9 = (TextView) this.rootView.findViewById(R.id.setupPumpInStandby);
        if (textView9 != null) {
            textView9.setTextColor(i2);
        }
        TextView textView10 = (TextView) this.rootView.findViewById(R.id.setupPumpOnEngine);
        if (textView10 != null) {
            textView10.setTextColor(i2);
        }
        TextView textView11 = (TextView) this.rootView.findViewById(R.id.setupTurnOnFurnace);
        if (textView11 != null) {
            textView11.setTextColor(i2);
        }
        TextView textView12 = (TextView) this.rootView.findViewById(R.id.setupFurnaceTSetPoint);
        if (textView12 != null) {
            textView12.setTextColor(i2);
        }
        EditText editText3 = (EditText) this.rootView.findViewById(R.id.text_setupFurnaceTempSetpoint);
        if (editText3 != null) {
            editText3.setTextColor(i2);
        }
        TextView textView13 = (TextView) this.rootView.findViewById(R.id.setupSystem);
        if (textView13 != null) {
            textView13.setTextColor(i2);
        }
        TextView textView14 = (TextView) this.rootView.findViewById(R.id.setupExternalOperating);
        if (textView14 != null) {
            textView14.setTextColor(i2);
        }
        TextView textView15 = (TextView) this.rootView.findViewById(R.id.setupEngineInput);
        if (textView15 != null) {
            textView15.setTextColor(i2);
        }
        TextView textView16 = (TextView) this.rootView.findViewById(R.id.setupCelsius);
        if (textView16 != null) {
            textView16.setTextColor(i2);
        }
        TextView textView17 = (TextView) this.rootView.findViewById(R.id.setupFahrenheit);
        if (textView17 != null) {
            textView17.setTextColor(i2);
        }
        TextView textView18 = (TextView) this.rootView.findViewById(R.id.setupSystem12Hour);
        if (textView18 != null) {
            textView18.setTextColor(i2);
        }
        TextView textView19 = (TextView) this.rootView.findViewById(R.id.setupInfo);
        if (textView19 != null) {
            textView19.setTextColor(i2);
        }
        TextView textView20 = (TextView) this.rootView.findViewById(R.id.setupDeviceName);
        if (textView20 != null) {
            textView20.setTextColor(i2);
        }
        TextView textView21 = (TextView) this.rootView.findViewById(R.id.setupInfoHeaterId);
        if (textView21 != null) {
            textView21.setTextColor(i2);
        }
        TextView textView22 = (TextView) this.rootView.findViewById(R.id.text_setupInfoHeaterId);
        if (textView22 != null) {
            textView22.setTextColor(i2);
        }
        TextView textView23 = (TextView) this.rootView.findViewById(R.id.setupInfoHeaterSv);
        if (textView23 != null) {
            textView23.setTextColor(i2);
        }
        TextView textView24 = (TextView) this.rootView.findViewById(R.id.text_setupInfoHeaterSv);
        if (textView24 != null) {
            textView24.setTextColor(i2);
        }
        TextView textView25 = (TextView) this.rootView.findViewById(R.id.setupInfoPanelSv);
        if (textView25 != null) {
            textView25.setTextColor(i2);
        }
        TextView textView26 = (TextView) this.rootView.findViewById(R.id.text_setupInfoPanelSv);
        if (textView26 != null) {
            textView26.setTextColor(i2);
        }
        TextView textView27 = (TextView) this.rootView.findViewById(R.id.setupInfoModemSv);
        if (textView27 != null) {
            textView27.setTextColor(i2);
        }
        TextView textView28 = (TextView) this.rootView.findViewById(R.id.text_setupInfoModemSv);
        if (textView28 != null) {
            textView28.setTextColor(i2);
        }
        TextView textView29 = (TextView) this.rootView.findViewById(R.id.setupInfoTotalHours);
        if (textView29 != null) {
            textView29.setTextColor(i2);
        }
        TextView textView30 = (TextView) this.rootView.findViewById(R.id.text_setupInfoTotalHours);
        if (textView30 != null) {
            textView30.setTextColor(i2);
        }
        TextView textView31 = (TextView) this.rootView.findViewById(R.id.setupInfoDebug);
        if (textView31 != null) {
            textView31.setTextColor(i2);
        }
        TextView textView32 = (TextView) this.rootView.findViewById(R.id.setupInfoCheckUpdate);
        if (textView32 != null) {
            textView32.setTextColor(i2);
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
        editorEdit.apply();
    }

    public void bundleToSetup(Bundle bundle) {
        try {
            boolean z = true;
            boolean z2 = bundle.getInt(Intents.INTENT_CELSIUS, -1) != 0;
            int i = 120;
            int i2 = bundle.getInt(Intents.INTENT_WORK_TIME, 120);
            Switch r6 = (Switch) this.rootView.findViewById(R.id.switch_setupWorkUnlimited_fragment_binar);
            if (r6 != null) {
                r6.setChecked(i2 == 65535);
                r6.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.ddinform.advers.tablet.settings.SetupBinarFragment$$ExternalSyntheticLambda25
                    @Override // android.widget.CompoundButton.OnCheckedChangeListener
                    public final void onCheckedChanged(CompoundButton compoundButton, boolean z3) {
                        this.f$0.m944xa2e4e323(compoundButton, z3);
                    }
                });
                r6.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.tablet.settings.SetupBinarFragment$$ExternalSyntheticLambda5
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        Control.isSettingsChanged = true;
                    }
                });
            }
            TimePicker timePicker = (TimePicker) this.rootView.findViewById(R.id.picker_setupWorkTime_fragment_binar);
            if (timePicker != null) {
                timePicker.setIs24HourView(true);
                if (i2 < 10) {
                    i2 = 10;
                }
                if (i2 != 65535) {
                    i = i2;
                }
                timePicker.setHour(i / 60);
                timePicker.setMinute(i % 60);
                timePicker.setOnTimeChangedListener(new TimePicker.OnTimeChangedListener() { // from class: com.ddinform.advers.tablet.settings.SetupBinarFragment$$ExternalSyntheticLambda9
                    @Override // android.widget.TimePicker.OnTimeChangedListener
                    public final void onTimeChanged(TimePicker timePicker2, int i3, int i4) {
                        this.f$0.m947xa55188e1(timePicker2, i3, i4);
                    }
                });
            }
            int i3 = bundle.getInt(Intents.INTENT_WARM_UP_MODE, 0);
            final Switch r5 = (Switch) this.rootView.findViewById(R.id.switch_setupWarmUpAuto_fragment_binar);
            final Switch r7 = (Switch) this.rootView.findViewById(R.id.switch_setupWarmUpManual_fragment_binar);
            if (r5 != null) {
                r5.setChecked(i3 == 2);
                r5.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.ddinform.advers.tablet.settings.SetupBinarFragment$$ExternalSyntheticLambda10
                    @Override // android.widget.CompoundButton.OnCheckedChangeListener
                    public final void onCheckedChanged(CompoundButton compoundButton, boolean z3) {
                        this.f$0.m948xa687dbc0(r7, compoundButton, z3);
                    }
                });
                r5.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.tablet.settings.SetupBinarFragment$$ExternalSyntheticLambda12
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        Control.isSettingsChanged = true;
                    }
                });
            }
            if (r7 != null) {
                r7.setChecked(i3 == 3);
                r7.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.ddinform.advers.tablet.settings.SetupBinarFragment$$ExternalSyntheticLambda13
                    @Override // android.widget.CompoundButton.OnCheckedChangeListener
                    public final void onCheckedChanged(CompoundButton compoundButton, boolean z3) {
                        this.f$0.m949xa8f4817e(r5, compoundButton, z3);
                    }
                });
                r7.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.tablet.settings.SetupBinarFragment$$ExternalSyntheticLambda14
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        Control.isSettingsChanged = true;
                    }
                });
            }
            int i4 = bundle.getInt(Intents.INTENT_WARM_UP_SETPOINT, 88);
            SeekBar seekBar = (SeekBar) this.rootView.findViewById(R.id.seek_setupWarmUpTempSetpoint_fragment_binar);
            if (seekBar != null) {
                if (z2) {
                    seekBar.setProgress(i4 - 80);
                } else {
                    seekBar.setProgress(i4 - 180);
                }
                seekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { // from class: com.ddinform.advers.tablet.settings.SetupBinarFragment.2
                    @Override // android.widget.SeekBar.OnSeekBarChangeListener
                    public void onStartTrackingTouch(SeekBar seekBar2) {
                    }

                    @Override // android.widget.SeekBar.OnSeekBarChangeListener
                    public void onProgressChanged(SeekBar seekBar2, int i5, boolean z3) {
                        SetupBinarFragment.this.updateTextSetup();
                    }

                    @Override // android.widget.SeekBar.OnSeekBarChangeListener
                    public void onStopTrackingTouch(SeekBar seekBar2) {
                        SetupBinarFragment setupBinarFragment = SetupBinarFragment.this;
                        setupBinarFragment.onClickSave(setupBinarFragment.rootView);
                    }
                });
            }
            int i5 = bundle.getInt(Intents.INTENT_PREHEATER_SETPOINT, 88);
            SeekBar seekBar2 = (SeekBar) this.rootView.findViewById(R.id.seek_setupPreheaterTempSetpoint_fragment_binar);
            if (seekBar2 != null) {
                if (z2) {
                    seekBar2.setProgress(i5 - 20);
                } else {
                    seekBar2.setProgress(i5 - 70);
                }
                seekBar2.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { // from class: com.ddinform.advers.tablet.settings.SetupBinarFragment.3
                    @Override // android.widget.SeekBar.OnSeekBarChangeListener
                    public void onStartTrackingTouch(SeekBar seekBar3) {
                    }

                    @Override // android.widget.SeekBar.OnSeekBarChangeListener
                    public void onProgressChanged(SeekBar seekBar3, int i6, boolean z3) {
                        SetupBinarFragment.this.updateTextSetup();
                    }

                    @Override // android.widget.SeekBar.OnSeekBarChangeListener
                    public void onStopTrackingTouch(SeekBar seekBar3) {
                        SetupBinarFragment setupBinarFragment = SetupBinarFragment.this;
                        setupBinarFragment.onClickSave(setupBinarFragment.rootView);
                    }
                });
            }
            int i6 = bundle.getInt(Intents.INTENT_PUMP_IN_STANDBY, 1);
            Switch r8 = (Switch) this.rootView.findViewById(R.id.switch_setupPumpInStandby_fragment_binar);
            if (r8 != null) {
                r8.setChecked(i6 != 1);
                r8.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.ddinform.advers.tablet.settings.SetupBinarFragment$$ExternalSyntheticLambda15
                    @Override // android.widget.CompoundButton.OnCheckedChangeListener
                    public final void onCheckedChanged(CompoundButton compoundButton, boolean z3) {
                        this.f$0.m950xab61273c(compoundButton, z3);
                    }
                });
                r8.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.tablet.settings.SetupBinarFragment$$ExternalSyntheticLambda16
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        Control.isSettingsChanged = true;
                    }
                });
            }
            int i7 = bundle.getInt(Intents.INTENT_PUMP_ON_ENGINE, 1);
            Switch r9 = (Switch) this.rootView.findViewById(R.id.switch_setupPumpOnEngine_fragment_binar);
            if (r9 != null) {
                r9.setChecked(i7 == 1);
                r9.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.ddinform.advers.tablet.settings.SetupBinarFragment$$ExternalSyntheticLambda17
                    @Override // android.widget.CompoundButton.OnCheckedChangeListener
                    public final void onCheckedChanged(CompoundButton compoundButton, boolean z3) {
                        this.f$0.m939xfd108e13(compoundButton, z3);
                    }
                });
                r9.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.tablet.settings.SetupBinarFragment$$ExternalSyntheticLambda26
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        Control.isSettingsChanged = true;
                    }
                });
            }
            int i8 = bundle.getInt(Intents.INTENT_FURNACE_ON, 1);
            Switch r10 = (Switch) this.rootView.findViewById(R.id.switch_setupTurnOnFurnace_fragment_binar);
            if (r10 != null) {
                r10.setChecked(i8 != 1);
                r10.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.ddinform.advers.tablet.settings.SetupBinarFragment$$ExternalSyntheticLambda27
                    @Override // android.widget.CompoundButton.OnCheckedChangeListener
                    public final void onCheckedChanged(CompoundButton compoundButton, boolean z3) {
                        this.f$0.m940xff7d33d1(compoundButton, z3);
                    }
                });
                r10.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.tablet.settings.SetupBinarFragment$$ExternalSyntheticLambda28
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        Control.isSettingsChanged = true;
                    }
                });
            }
            int i9 = bundle.getInt(Intents.INTENT_FURNACE_SETPOINT, 60);
            SeekBar seekBar3 = (SeekBar) this.rootView.findViewById(R.id.seek_setupFurnaceTempSetpoint_fragment_binar);
            if (seekBar3 != null) {
                if (z2) {
                    seekBar3.setProgress(i9 - 30);
                } else {
                    seekBar3.setProgress(i9 - 90);
                }
                seekBar3.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { // from class: com.ddinform.advers.tablet.settings.SetupBinarFragment.4
                    @Override // android.widget.SeekBar.OnSeekBarChangeListener
                    public void onStartTrackingTouch(SeekBar seekBar4) {
                    }

                    @Override // android.widget.SeekBar.OnSeekBarChangeListener
                    public void onProgressChanged(SeekBar seekBar4, int i10, boolean z3) {
                        SetupBinarFragment.this.updateTextSetup();
                    }

                    @Override // android.widget.SeekBar.OnSeekBarChangeListener
                    public void onStopTrackingTouch(SeekBar seekBar4) {
                        SetupBinarFragment setupBinarFragment = SetupBinarFragment.this;
                        setupBinarFragment.onClickSave(setupBinarFragment.rootView);
                    }
                });
            }
            int i10 = bundle.getInt(Intents.INTENT_SIGNALING_ON, 1);
            Switch r11 = (Switch) this.rootView.findViewById(R.id.switch_setupExternalOperating_fragment_binar);
            if (r11 != null) {
                r11.setChecked(i10 != 1);
                r11.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.ddinform.advers.tablet.settings.SetupBinarFragment$$ExternalSyntheticLambda29
                    @Override // android.widget.CompoundButton.OnCheckedChangeListener
                    public final void onCheckedChanged(CompoundButton compoundButton, boolean z3) {
                        this.f$0.m941x1e9d98f(compoundButton, z3);
                    }
                });
                r11.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.tablet.settings.SetupBinarFragment$$ExternalSyntheticLambda30
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        Control.isSettingsChanged = true;
                    }
                });
            }
            int i11 = bundle.getInt(Intents.INTENT_ENGINE_ON, 0);
            Switch r12 = (Switch) this.rootView.findViewById(R.id.switch_setupEngineInput_fragment_binar);
            if (r12 != null) {
                r12.setChecked(i11 == 1);
                r12.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.ddinform.advers.tablet.settings.SetupBinarFragment$$ExternalSyntheticLambda31
                    @Override // android.widget.CompoundButton.OnCheckedChangeListener
                    public final void onCheckedChanged(CompoundButton compoundButton, boolean z3) {
                        this.f$0.m942x4567f4d(compoundButton, z3);
                    }
                });
                r12.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.tablet.settings.SetupBinarFragment$$ExternalSyntheticLambda1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        Control.isSettingsChanged = true;
                    }
                });
            }
            final Switch r4 = (Switch) this.rootView.findViewById(R.id.switch_setupSystemCelsius_fragment_binar);
            final Switch r13 = (Switch) this.rootView.findViewById(R.id.switch_setupSystemFahrenheit_fragment_binar);
            if (r4 != null) {
                r4.setChecked(z2);
                r4.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.ddinform.advers.tablet.settings.SetupBinarFragment$$ExternalSyntheticLambda2
                    @Override // android.widget.CompoundButton.OnCheckedChangeListener
                    public final void onCheckedChanged(CompoundButton compoundButton, boolean z3) {
                        this.f$0.m943x6c3250b(r13, compoundButton, z3);
                    }
                });
                r4.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.tablet.settings.SetupBinarFragment$$ExternalSyntheticLambda3
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        Control.isSettingsChanged = true;
                    }
                });
            }
            if (r13 != null) {
                r13.setChecked(!z2);
                r13.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.ddinform.advers.tablet.settings.SetupBinarFragment$$ExternalSyntheticLambda4
                    @Override // android.widget.CompoundButton.OnCheckedChangeListener
                    public final void onCheckedChanged(CompoundButton compoundButton, boolean z3) {
                        this.f$0.m945x22a49714(r4, compoundButton, z3);
                    }
                });
                r13.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.tablet.settings.SetupBinarFragment$$ExternalSyntheticLambda6
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        Control.isSettingsChanged = true;
                    }
                });
            }
            int i12 = bundle.getInt(Intents.INTENT_12_HOUR_FORMAT, 0);
            Switch r14 = (Switch) this.rootView.findViewById(R.id.switch_setupSystem12Hour_fragment_binar);
            if (r14 != null) {
                if (i12 != 1) {
                    z = false;
                }
                r14.setChecked(z);
                r14.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.ddinform.advers.tablet.settings.SetupBinarFragment$$ExternalSyntheticLambda7
                    @Override // android.widget.CompoundButton.OnCheckedChangeListener
                    public final void onCheckedChanged(CompoundButton compoundButton, boolean z3) {
                        this.f$0.m946x25113cd2(compoundButton, z3);
                    }
                });
                r14.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.tablet.settings.SetupBinarFragment$$ExternalSyntheticLambda8
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        Control.isSettingsChanged = true;
                    }
                });
            }
            String string = bundle.getString("NAME_DEVICE", "Binar-5S");
            EditText editText = (EditText) this.rootView.findViewById(R.id.edit_setupDeviceName_fragment_binar);
            if (editText != null) {
                editText.setText(string);
            }
            EditText editText2 = (EditText) this.rootView.findViewById(R.id.text_setupInfoHeaterId_fragment_binar);
            String string2 = bundle.getString(Intents.INTENT_ID_DEVICE, "");
            if (editText2 != null) {
                editText2.setText(string2);
            }
            TextView textView = (TextView) this.rootView.findViewById(R.id.text_setupInfoHeaterSv_fragment_binar);
            this.versionHeater = bundle.getString("VERSION_HEATER", "-.-.-.-");
            if (textView != null) {
                textView.setText(Control.globalVersionHeater);
            }
            TextView textView2 = (TextView) this.rootView.findViewById(R.id.text_setupInfoPanelSv_fragment_binar);
            this.versionPanel = bundle.getString("VERSION_PANEL", "-.-.-.-");
            if (textView2 != null) {
                textView2.setText(Control.globalVersionPanel);
            }
            TextView textView3 = (TextView) this.rootView.findViewById(R.id.text_setupInfoModemSv_fragment_binar);
            bundle.getString(Intents.INTENT_VERSION_MODEM, "-.-.-.-");
            if (textView3 != null) {
                textView3.setText(Control.globalVersionModem);
            }
            viewWorkTime();
            this.typeDevice = bundle.getInt(Intents.INTENT_TYPE_DEVICE, 0);
        } catch (Exception e) {
            e.printStackTrace();
            Log.e(TAG, "bundleToSetup, exception: " + e);
        }
    }

    /* JADX INFO: renamed from: lambda$bundleToSetup$2$com-ddinform-advers-tablet-settings-SetupBinarFragment, reason: not valid java name */
    /* synthetic */ void m944xa2e4e323(CompoundButton compoundButton, boolean z) {
        viewWorkTime();
        onClickSave(this.rootView);
    }

    /* JADX INFO: renamed from: lambda$bundleToSetup$4$com-ddinform-advers-tablet-settings-SetupBinarFragment, reason: not valid java name */
    /* synthetic */ void m947xa55188e1(TimePicker timePicker, int i, int i2) {
        if ((i * 60) + i2 < 10) {
            timePicker.setMinute(10);
        }
        Control.isSettingsChanged = true;
        onClickSave(this.rootView);
    }

    /* JADX INFO: renamed from: lambda$bundleToSetup$5$com-ddinform-advers-tablet-settings-SetupBinarFragment, reason: not valid java name */
    /* synthetic */ void m948xa687dbc0(Switch r1, CompoundButton compoundButton, boolean z) {
        if (compoundButton.isPressed() && r1 != null && z) {
            r1.setChecked(false);
        }
        onClickSave(this.rootView);
    }

    /* JADX INFO: renamed from: lambda$bundleToSetup$7$com-ddinform-advers-tablet-settings-SetupBinarFragment, reason: not valid java name */
    /* synthetic */ void m949xa8f4817e(Switch r1, CompoundButton compoundButton, boolean z) {
        if (compoundButton.isPressed() && r1 != null && z) {
            r1.setChecked(false);
        }
        onClickSave(this.rootView);
    }

    /* JADX INFO: renamed from: lambda$bundleToSetup$9$com-ddinform-advers-tablet-settings-SetupBinarFragment, reason: not valid java name */
    /* synthetic */ void m950xab61273c(CompoundButton compoundButton, boolean z) {
        onClickSave(this.rootView);
    }

    /* JADX INFO: renamed from: lambda$bundleToSetup$11$com-ddinform-advers-tablet-settings-SetupBinarFragment, reason: not valid java name */
    /* synthetic */ void m939xfd108e13(CompoundButton compoundButton, boolean z) {
        onClickSave(this.rootView);
    }

    /* JADX INFO: renamed from: lambda$bundleToSetup$13$com-ddinform-advers-tablet-settings-SetupBinarFragment, reason: not valid java name */
    /* synthetic */ void m940xff7d33d1(CompoundButton compoundButton, boolean z) {
        onClickSave(this.rootView);
    }

    /* JADX INFO: renamed from: lambda$bundleToSetup$15$com-ddinform-advers-tablet-settings-SetupBinarFragment, reason: not valid java name */
    /* synthetic */ void m941x1e9d98f(CompoundButton compoundButton, boolean z) {
        onClickSave(this.rootView);
    }

    /* JADX INFO: renamed from: lambda$bundleToSetup$17$com-ddinform-advers-tablet-settings-SetupBinarFragment, reason: not valid java name */
    /* synthetic */ void m942x4567f4d(CompoundButton compoundButton, boolean z) {
        onClickSave(this.rootView);
    }

    /* JADX INFO: renamed from: lambda$bundleToSetup$19$com-ddinform-advers-tablet-settings-SetupBinarFragment, reason: not valid java name */
    /* synthetic */ void m943x6c3250b(Switch r1, CompoundButton compoundButton, boolean z) {
        if (compoundButton.isPressed()) {
            if (r1 != null) {
                r1.setChecked(!z);
            }
            changeUnit();
            updateTextSetup();
            onClickSave(this.rootView);
        }
    }

    /* JADX INFO: renamed from: lambda$bundleToSetup$21$com-ddinform-advers-tablet-settings-SetupBinarFragment, reason: not valid java name */
    /* synthetic */ void m945x22a49714(Switch r1, CompoundButton compoundButton, boolean z) {
        if (compoundButton.isPressed()) {
            if (r1 != null) {
                r1.setChecked(!z);
            }
            changeUnit();
            updateTextSetup();
            onClickSave(this.rootView);
        }
    }

    /* JADX INFO: renamed from: lambda$bundleToSetup$23$com-ddinform-advers-tablet-settings-SetupBinarFragment, reason: not valid java name */
    /* synthetic */ void m946x25113cd2(CompoundButton compoundButton, boolean z) {
        onClickSave(this.rootView);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x008a  */
    public Intent setupToIntent() {
        int i;
        int progress;
        int progress2;
        int i2;
        int i3;
        int i4;
        int progress3;
        int i5;
        int minute;
        try {
            Intent intent = new Intent(Intents.MAIN_BROADCAST_ACTION);
            Switch r3 = (Switch) this.rootView.findViewById(R.id.switch_setupSystemCelsius_fragment_binar);
            int i6 = 1;
            boolean zIsChecked = r3 != null ? r3.isChecked() : true;
            Switch r5 = (Switch) this.rootView.findViewById(R.id.switch_setupWorkUnlimited_fragment_binar);
            if (r5 != null) {
                if (r5.isChecked()) {
                    minute = 65535;
                } else {
                    TimePicker timePicker = (TimePicker) this.rootView.findViewById(R.id.picker_setupWorkTime_fragment_binar);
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
            Switch r6 = (Switch) this.rootView.findViewById(R.id.switch_setupWarmUpAuto_fragment_binar);
            if (r6 == null) {
                i = -1;
            } else if (r6.isChecked()) {
                i = 2;
            } else {
                Switch r7 = (Switch) this.rootView.findViewById(R.id.switch_setupWarmUpManual_fragment_binar);
                if (r7 != null) {
                    i = r7.isChecked() ? 3 : 0;
                } else {
                    i = -1;
                }
            }
            intent.putExtra(Intents.INTENT_WARM_UP_MODE, i);
            SeekBar seekBar = (SeekBar) this.rootView.findViewById(R.id.seek_setupWarmUpTempSetpoint_fragment_binar);
            if (seekBar != null) {
                progress = zIsChecked ? seekBar.getProgress() + 80 : seekBar.getProgress() + BarcodeUtils.ROTATION_180;
            } else {
                progress = -1;
            }
            intent.putExtra(Intents.INTENT_WARM_UP_SETPOINT, progress);
            SeekBar seekBar2 = (SeekBar) this.rootView.findViewById(R.id.seek_setupPreheaterTempSetpoint_fragment_binar);
            if (seekBar2 != null) {
                progress2 = zIsChecked ? seekBar2.getProgress() + 20 : seekBar2.getProgress() + 70;
            } else {
                progress2 = -1;
            }
            intent.putExtra(Intents.INTENT_PREHEATER_SETPOINT, progress2);
            Switch r8 = (Switch) this.rootView.findViewById(R.id.switch_setupPumpInStandby_fragment_binar);
            if (r8 != null) {
                i2 = !r8.isChecked() ? 1 : 0;
            } else {
                i2 = -1;
            }
            intent.putExtra(Intents.INTENT_PUMP_IN_STANDBY, i2);
            Switch r9 = (Switch) this.rootView.findViewById(R.id.switch_setupPumpOnEngine_fragment_binar);
            if (r9 != null) {
                i3 = r9.isChecked() ? 1 : 0;
            } else {
                i3 = -1;
            }
            intent.putExtra(Intents.INTENT_PUMP_ON_ENGINE, i3);
            Switch r10 = (Switch) this.rootView.findViewById(R.id.switch_setupTurnOnFurnace_fragment_binar);
            if (r10 != null) {
                i4 = !r10.isChecked() ? 1 : 0;
            } else {
                i4 = -1;
            }
            intent.putExtra(Intents.INTENT_FURNACE_ON, i4);
            SeekBar seekBar3 = (SeekBar) this.rootView.findViewById(R.id.seek_setupFurnaceTempSetpoint_fragment_binar);
            if (seekBar3 != null) {
                progress3 = zIsChecked ? seekBar3.getProgress() + 30 : seekBar3.getProgress() + 90;
            } else {
                progress3 = -1;
            }
            intent.putExtra(Intents.INTENT_FURNACE_SETPOINT, progress3);
            Switch r11 = (Switch) this.rootView.findViewById(R.id.switch_setupExternalOperating_fragment_binar);
            if (r11 != null) {
                i5 = !r11.isChecked() ? 1 : 0;
            } else {
                i5 = -1;
            }
            intent.putExtra(Intents.INTENT_SIGNALING_ON, i5);
            Switch r12 = (Switch) this.rootView.findViewById(R.id.switch_setupEngineInput_fragment_binar);
            intent.putExtra("engine_on", (r12 == null || !r12.isChecked()) ? 0 : 1);
            if (zIsChecked) {
                intent.putExtra(Intents.INTENT_CELSIUS, 1);
            } else {
                intent.putExtra(Intents.INTENT_CELSIUS, 0);
            }
            Switch r4 = (Switch) this.rootView.findViewById(R.id.switch_setupSystem12Hour_fragment_binar);
            if (r4 == null) {
                i6 = -1;
            } else if (!r4.isChecked()) {
                i6 = 0;
            }
            intent.putExtra(Intents.INTENT_12_HOUR_FORMAT, i6);
            EditText editText = (EditText) this.rootView.findViewById(R.id.edit_setupDeviceName_fragment_binar);
            String string = "";
            intent.putExtra("NAME_DEVICE", editText != null ? editText.getText().toString() : "");
            TextView textView = (TextView) this.rootView.findViewById(R.id.text_setupInfoHeaterId_fragment_binar);
            if (textView != null) {
                string = textView.getText().toString();
                Log.i(TAG, "intentToPreferences idHeater:" + string);
            }
            intent.putExtra(Intents.INTENT_ID_DEVICE, string);
            Log.e(TAG, "setupToIntent, saved: ");
            this.activity.sendBroadcast(intent);
            return intent;
        } catch (Exception e) {
            e.printStackTrace();
            Log.e(TAG, "setupToIntent, exception: " + e);
            return null;
        }
    }

    public static Bundle preferencesToBundle(SharedPreferences sharedPreferences) {
        int i;
        try {
            Bundle bundle = new Bundle();
            Log.i(TAG, "preferencesToBundle, sPref:" + sharedPreferences.getAll());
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
            bundle.putInt(Intents.INTENT_PUMP_IN_STANDBY, sharedPreferences.getInt(Preferences.KEY_PUMP_IN_STANDBY, 0) != 1 ? 1 : 0);
            bundle.putInt(Intents.INTENT_PUMP_ON_ENGINE, sharedPreferences.getInt(Preferences.KEY_PUMP_ON_ENGINE, 0) == 1 ? 1 : 0);
            bundle.putInt(Intents.INTENT_FURNACE_ON, sharedPreferences.getInt(Preferences.KEY_TURN_ON_FURNACE, 0) != 1 ? 1 : 0);
            bundle.putInt(Intents.INTENT_FURNACE_SETPOINT, sharedPreferences.getInt(Preferences.KEY_FURNACE_TEMP_SETPOINT, 0));
            bundle.putInt(Intents.INTENT_SIGNALING_ON, sharedPreferences.getInt(Preferences.KEY_EXTERNAL_OPERATING, 0) != 1 ? 1 : 0);
            bundle.putInt(Intents.INTENT_ENGINE_ON, sharedPreferences.getInt(Preferences.KEY_ENGINE_INPUT, 0));
            bundle.putInt(Intents.INTENT_CELSIUS, sharedPreferences.getInt(Preferences.KEY_CELSIUS, 1) == 1 ? 1 : 0);
            bundle.putInt(Intents.INTENT_12_HOUR_FORMAT, sharedPreferences.getInt(Preferences.KEY_12_HOUR_FORMAT, 0) == 1 ? 1 : 0);
            bundle.putString("VERSION_HEATER", sharedPreferences.getString(Preferences.KEY_INFO_HEATER_SV, Control.globalVersionHeater));
            bundle.putString("VERSION_PANEL", sharedPreferences.getString(Preferences.KEY_WORK_BY_PANEL, Control.globalVersionPanel));
            bundle.putString(Intents.INTENT_VERSION_MODEM, sharedPreferences.getString(Preferences.KEY_INFO_MODEM_SV, Control.globalVersionModem));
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
            Log.i(TAG, "bundleToPreferences, arguments:" + bundle);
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
            int i10 = bundle.getInt(Intents.INTENT_ENGINE_ON, 0);
            if (i10 != -1) {
                editorEdit.putInt(Preferences.KEY_ENGINE_INPUT, i10 & 1);
                z = true;
            } else {
                editorEdit.putInt(Preferences.KEY_ENGINE_INPUT, -1);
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
                Log.i(TAG, "bundleToPreferences idHeater:" + string4);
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
        TimePicker timePicker = (TimePicker) this.rootView.findViewById(R.id.picker_setupWorkTime_fragment_binar);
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
        final SeekBar seekBar = (SeekBar) this.rootView.findViewById(R.id.seek_setupWarmUpTempSetpoint_fragment_binar);
        final EditText editText = (EditText) this.rootView.findViewById(R.id.text_setupWarmUpTempSetpoint_fragment_binar);
        final SeekBar seekBar2 = (SeekBar) this.rootView.findViewById(R.id.seek_setupPreheaterTempSetpoint_fragment_binar);
        final EditText editText2 = (EditText) this.rootView.findViewById(R.id.text_setupPreheaterTempSetpoint_fragment_binar);
        final SeekBar seekBar3 = (SeekBar) this.rootView.findViewById(R.id.seek_setupFurnaceTempSetpoint_fragment_binar);
        final EditText editText3 = (EditText) this.rootView.findViewById(R.id.text_setupFurnaceTempSetpoint_fragment_binar);
        Switch r6 = (Switch) this.rootView.findViewById(R.id.switch_setupSystemCelsius_fragment_binar);
        if (r6 == null || seekBar == null || seekBar2 == null || seekBar3 == null || editText == null || editText2 == null || editText3 == null) {
            return;
        }
        if (r6.isChecked()) {
            final String string = getString(R.string.celsiusTemperature);
            InputFilter[] inputFilterArr = {new InputFilter.LengthFilter(4)};
            editText.setFilters(inputFilterArr);
            editText.setText((seekBar.getProgress() + 80) + string);
            editText.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.ddinform.advers.tablet.settings.SetupBinarFragment$$ExternalSyntheticLambda18
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view, boolean z) {
                    this.f$0.m954x18aea7b7(editText, string, seekBar, view, z);
                }
            });
            editText2.setFilters(inputFilterArr);
            editText2.setText((seekBar2.getProgress() + 20) + string);
            editText2.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.ddinform.advers.tablet.settings.SetupBinarFragment$$ExternalSyntheticLambda19
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view, boolean z) {
                    this.f$0.m955x19e4fa96(editText2, string, seekBar2, view, z);
                }
            });
            editText3.setFilters(inputFilterArr);
            editText3.setText((seekBar3.getProgress() + 30) + string);
            editText3.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.ddinform.advers.tablet.settings.SetupBinarFragment$$ExternalSyntheticLambda20
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view, boolean z) {
                    this.f$0.m956x1b1b4d75(editText3, string, seekBar3, view, z);
                }
            });
            return;
        }
        final String string2 = getString(R.string.fahrenheitTemperature);
        InputFilter[] inputFilterArr2 = {new InputFilter.LengthFilter(5)};
        editText.setFilters(inputFilterArr2);
        editText.setText((seekBar.getProgress() + BarcodeUtils.ROTATION_180) + string2);
        editText.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.ddinform.advers.tablet.settings.SetupBinarFragment$$ExternalSyntheticLambda21
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                this.f$0.m957x1c51a054(editText, string2, seekBar, view, z);
            }
        });
        editText2.setFilters(inputFilterArr2);
        editText2.setText((seekBar2.getProgress() + 70) + string2);
        editText2.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.ddinform.advers.tablet.settings.SetupBinarFragment$$ExternalSyntheticLambda23
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                this.f$0.m958x1d87f333(editText2, string2, seekBar2, view, z);
            }
        });
        editText3.setFilters(inputFilterArr2);
        editText3.setText((seekBar3.getProgress() + 90) + string2);
        editText3.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.ddinform.advers.tablet.settings.SetupBinarFragment$$ExternalSyntheticLambda24
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                this.f$0.m959x3833125d(editText3, string2, seekBar3, view, z);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$updateTextSetup$25$com-ddinform-advers-tablet-settings-SetupBinarFragment, reason: not valid java name */
    /* synthetic */ void m954x18aea7b7(EditText editText, String str, SeekBar seekBar, View view, boolean z) {
        if (z) {
            return;
        }
        int i = Integer.parseInt(editText.getText().toString().split(str)[0]);
        if ((i <= 95) && (i >= 80)) {
            seekBar.setProgress(i - 80);
            editText.setText((seekBar.getProgress() + 80) + str);
            return;
        }
        if (i < 80) {
            seekBar.setProgress(0);
            editText.setText((seekBar.getProgress() + 80) + str);
            Toast.makeText(this.activity, R.string.toast_range_80_to_95, 0).show();
        }
        if (i > 95) {
            seekBar.setProgress(15);
            editText.setText((seekBar.getProgress() + 80) + str);
            Toast.makeText(this.activity, R.string.toast_range_80_to_95, 0).show();
        }
    }

    /* JADX INFO: renamed from: lambda$updateTextSetup$26$com-ddinform-advers-tablet-settings-SetupBinarFragment, reason: not valid java name */
    /* synthetic */ void m955x19e4fa96(EditText editText, String str, SeekBar seekBar, View view, boolean z) {
        if (z) {
            return;
        }
        int i = Integer.parseInt(editText.getText().toString().split(str)[0]);
        if ((i <= 95) && (i >= 20)) {
            seekBar.setProgress(i - 20);
            editText.setText((seekBar.getProgress() + 20) + str);
            return;
        }
        if (i < 20) {
            seekBar.setProgress(0);
            editText.setText((seekBar.getProgress() + 20) + str);
            Toast.makeText(this.activity, R.string.toast_range_20_to_95, 0).show();
        }
        if (i > 95) {
            seekBar.setProgress(75);
            editText.setText((seekBar.getProgress() + 20) + str);
            Toast.makeText(this.activity, R.string.toast_range_20_to_95, 0).show();
        }
    }

    /* JADX INFO: renamed from: lambda$updateTextSetup$27$com-ddinform-advers-tablet-settings-SetupBinarFragment, reason: not valid java name */
    /* synthetic */ void m956x1b1b4d75(EditText editText, String str, SeekBar seekBar, View view, boolean z) {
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

    /* JADX INFO: renamed from: lambda$updateTextSetup$28$com-ddinform-advers-tablet-settings-SetupBinarFragment, reason: not valid java name */
    /* synthetic */ void m957x1c51a054(EditText editText, String str, SeekBar seekBar, View view, boolean z) {
        if (z) {
            return;
        }
        int i = Integer.parseInt(editText.getText().toString().split(str)[0]);
        if ((i <= 195) && (i >= 180)) {
            seekBar.setProgress(i - BarcodeUtils.ROTATION_180);
            editText.setText((seekBar.getProgress() + BarcodeUtils.ROTATION_180) + str);
            return;
        }
        if (i < 180) {
            seekBar.setProgress(0);
            editText.setText((seekBar.getProgress() + BarcodeUtils.ROTATION_180) + str);
            Toast.makeText(this.activity, R.string.toast_range_180_to_200, 0).show();
        }
        if (i > 200) {
            seekBar.setProgress(20);
            editText.setText((seekBar.getProgress() + BarcodeUtils.ROTATION_180) + str);
            Toast.makeText(this.activity, R.string.toast_range_180_to_200, 0).show();
        }
    }

    /* JADX INFO: renamed from: lambda$updateTextSetup$29$com-ddinform-advers-tablet-settings-SetupBinarFragment, reason: not valid java name */
    /* synthetic */ void m958x1d87f333(EditText editText, String str, SeekBar seekBar, View view, boolean z) {
        if (z) {
            return;
        }
        int i = Integer.parseInt(editText.getText().toString().split(str)[0]);
        if ((i <= 145) && (i >= 70)) {
            seekBar.setProgress(i - 70);
            editText.setText((seekBar.getProgress() + 70) + str);
            return;
        }
        if (i < 70) {
            seekBar.setProgress(0);
            editText.setText((seekBar.getProgress() + 70) + str);
            Toast.makeText(this.activity, R.string.toast_range_70_to_200, 0).show();
        }
        if (i > 200) {
            seekBar.setProgress(130);
            editText.setText((seekBar.getProgress() + 70) + str);
            Toast.makeText(this.activity, R.string.toast_range_70_to_200, 0).show();
        }
    }

    /* JADX INFO: renamed from: lambda$updateTextSetup$30$com-ddinform-advers-tablet-settings-SetupBinarFragment, reason: not valid java name */
    /* synthetic */ void m959x3833125d(EditText editText, String str, SeekBar seekBar, View view, boolean z) {
        if (z) {
            return;
        }
        int i = Integer.parseInt(editText.getText().toString().split(str)[0]);
        if ((i <= 140) && (i >= 90)) {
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
        SeekBar seekBar = (SeekBar) this.rootView.findViewById(R.id.seek_setupWarmUpTempSetpoint_fragment_binar);
        SeekBar seekBar2 = (SeekBar) this.rootView.findViewById(R.id.seek_setupPreheaterTempSetpoint_fragment_binar);
        SeekBar seekBar3 = (SeekBar) this.rootView.findViewById(R.id.seek_setupFurnaceTempSetpoint_fragment_binar);
        Switch r3 = (Switch) this.rootView.findViewById(R.id.switch_setupSystemCelsius_fragment_binar);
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

    public void onClickCheckUpdate() {
        SetupBinarFragment setupBinarFragment = (SetupBinarFragment) getActivity().getSupportFragmentManager().findFragmentByTag("SETUP_BINAR_FRAGMENT");
        if (setupBinarFragment != null && setupBinarFragment.isVisible()) {
            hideFragment(setupBinarFragment);
        }
        getActivity().getSupportFragmentManager().beginTransaction();
        Bundle bundle = new Bundle();
        bundle.putInt(Intents.INTENT_TYPE_DEVICE, this.typeDevice);
        setArguments(bundle);
    }

    public void onClickDebug() {
        Bundle bundle = new Bundle();
        bundle.putInt(Intents.INTENT_TYPE_DEVICE, this.typeDevice);
        setArguments(bundle);
        SetupBinarFragment setupBinarFragment = (SetupBinarFragment) getActivity().getSupportFragmentManager().findFragmentByTag("SETUP_BINAR_FRAGMENT");
        if (setupBinarFragment == null || !setupBinarFragment.isVisible()) {
            return;
        }
        hideFragment(setupBinarFragment);
    }

    public void onClickCancel() {
        if (this.rootView != null) {
            ((InputMethodManager) getActivity().getSystemService("input_method")).hideSoftInputFromWindow(this.rootView.getWindowToken(), 0);
        }
        View viewFindViewById = this.activity.findViewById(R.id.linear_devices);
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility(0);
        }
        if (this.rootView != null) {
            ((InputMethodManager) this.activity.getSystemService("input_method")).hideSoftInputFromWindow(this.rootView.getWindowToken(), 0);
        }
        this.activity.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.tablet.settings.SetupBinarFragment$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m951xfd160f38();
            }
        });
        FragmentTransaction fragmentTransactionBeginTransaction = getFragmentManager().beginTransaction();
        fragmentTransactionBeginTransaction.setCustomAnimations(R.anim.slide_in_right, R.anim.slide_out_left);
        fragmentTransactionBeginTransaction.remove(this);
        fragmentTransactionBeginTransaction.setTransition(8194);
        fragmentTransactionBeginTransaction.commit();
    }

    /* JADX INFO: renamed from: lambda$onClickCancel$31$com-ddinform-advers-tablet-settings-SetupBinarFragment, reason: not valid java name */
    /* synthetic */ void m951xfd160f38() {
        Toast.makeText(this.activity, R.string.toast_settings_not_saved, 0).show();
    }

    public void hideFragment(Fragment fragment) {
        FragmentTransaction fragmentTransactionBeginTransaction = getActivity().getSupportFragmentManager().beginTransaction();
        fragmentTransactionBeginTransaction.setCustomAnimations(android.R.animator.fade_in, android.R.animator.fade_out);
        fragmentTransactionBeginTransaction.hide(fragment);
        Log.d("Shown", "Hide");
        fragmentTransactionBeginTransaction.commit();
    }
}

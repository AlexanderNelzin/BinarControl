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
import android.widget.ImageButton;
import android.widget.SeekBar;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.TimePicker;
import android.widget.Toast;
import androidx.core.content.ContextCompat;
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
public class SetupSpherosFragment extends Fragment {
    public static final String BROADCAST_ACTION = "com.ddinform.advers.tablet.settings.SetupSpherosFragment";
    private static final String TAG = "SetupSpherosFragment";
    public static boolean isAction;
    Activity activity;
    View rootView;
    int typeDevice;
    String versionHeater;
    String versionPanel;

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.rootView = layoutInflater.inflate(R.layout.fragment_setup_spheros, viewGroup, false);
        this.activity.getWindow().addFlags(Integer.MIN_VALUE);
        this.activity.getWindow().setStatusBarColor(ContextCompat.getColor(this.activity, R.color.background_light_start));
        this.activity.getWindow().setNavigationBarColor(ContextCompat.getColor(this.activity, R.color.background_light_start));
        if (Build.VERSION.SDK_INT >= 26 && ContextCompat.getColor(this.activity, R.color.background_light_start) != -16777216) {
            this.activity.getWindow().getDecorView().setSystemUiVisibility(16);
        }
        Bundle arguments = getArguments();
        if (arguments != null) {
            bundleToSetup(arguments);
        }
        updateTextSetup();
        return this.rootView;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        ((ImageButton) view.findViewById(R.id.setupInfoCheckUpdate_fragment_spheros)).setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.tablet.settings.SetupSpherosFragment$$ExternalSyntheticLambda15
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f$0.m970xf7671465(view2);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$onViewCreated$0$com-ddinform-advers-tablet-settings-SetupSpherosFragment, reason: not valid java name */
    /* synthetic */ void m970xf7671465(View view) {
        onClickCheckUpdate();
    }

    public SetupSpherosFragment(Activity activity) {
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
        new Timer().schedule(new TimerTask() { // from class: com.ddinform.advers.tablet.settings.SetupSpherosFragment.1
            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                Intent intent = SetupSpherosFragment.this.setupToIntent();
                if (intent != null) {
                    SetupSpherosFragment.this.activity.setResult(-1, intent);
                }
                if (view != null) {
                    ((InputMethodManager) SetupSpherosFragment.this.activity.getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
                }
            }
        }, 2000L);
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
            if (sharedPreferences.getInt(Preferences.KEY_WARM_UP, 0) == 1) {
                bArr[7] = 1;
            } else {
                bArr[7] = 0;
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
        editorEdit.putInt(Preferences.KEY_WARM_UP, iArr[7] & 1);
        editorEdit.putInt(Preferences.KEY_WARM_UP_SETPOINT, iArr[9]);
        editorEdit.putInt(Preferences.KEY_PREHEATER_TEMP_SETPOINT, iArr[10]);
        editorEdit.putInt(Preferences.KEY_PUMP_IN_STANDBY, iArr[11] & 1);
        editorEdit.putInt(Preferences.KEY_PUMP_ON_ENGINE, iArr[12] & 1);
        editorEdit.putInt(Preferences.KEY_TURN_ON_FURNACE, iArr[13] & 1);
        editorEdit.putInt(Preferences.KEY_FURNACE_TEMP_SETPOINT, iArr[14]);
        editorEdit.putInt(Preferences.KEY_EXTERNAL_OPERATING, iArr[15] & 1);
        editorEdit.putInt(Preferences.KEY_12_HOUR_FORMAT, iArr[17] & 1);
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
        int i;
        int progress;
        int progress2;
        int i2;
        int i3;
        int i4;
        int progress3;
        int minute;
        try {
            Intent intent = new Intent(Intents.MAIN_BROADCAST_ACTION);
            Switch r1 = (Switch) this.rootView.findViewById(R.id.switch_setupSystemCelsius_fragment_spheros);
            int i5 = 1;
            boolean zIsChecked = r1 != null ? r1.isChecked() : true;
            Switch r3 = (Switch) this.rootView.findViewById(R.id.switch_setupWorkUnlimited_fragment_spheros);
            if (r3 != null) {
                if (r3.isChecked()) {
                    minute = 65535;
                } else {
                    TimePicker timePicker = (TimePicker) this.rootView.findViewById(R.id.picker_setupWorkTime_fragment_spheros);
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
            Switch r4 = (Switch) this.rootView.findViewById(R.id.switch_setupWarmUp_fragment_spheros);
            if (r4 != null) {
                i = r4.isChecked() ? 3 : 0;
            } else {
                i = -1;
            }
            intent.putExtra(Intents.INTENT_WARM_UP_MODE, i);
            SeekBar seekBar = (SeekBar) this.rootView.findViewById(R.id.seek_setupWarmUpTempSetpoint_fragment_spheros);
            if (seekBar == null) {
                progress = -1;
            } else if (zIsChecked) {
                progress = seekBar.getProgress() + 20;
            } else {
                progress = seekBar.getProgress() + 70;
            }
            intent.putExtra(Intents.INTENT_WARM_UP_SETPOINT, progress);
            SeekBar seekBar2 = (SeekBar) this.rootView.findViewById(R.id.seek_setupPreheaterTempSetpoint_fragment_spheros);
            if (seekBar2 == null) {
                progress2 = -1;
            } else if (zIsChecked) {
                progress2 = seekBar2.getProgress() + 20;
            } else {
                progress2 = seekBar2.getProgress() + 70;
            }
            intent.putExtra(Intents.INTENT_PREHEATER_SETPOINT, progress2);
            Switch r5 = (Switch) this.rootView.findViewById(R.id.switch_setupPumpInStandby_fragment_spheros);
            if (r5 != null) {
                i2 = r5.isChecked() ? 1 : 0;
            } else {
                i2 = -1;
            }
            intent.putExtra(Intents.INTENT_PUMP_IN_STANDBY, i2);
            Switch r6 = (Switch) this.rootView.findViewById(R.id.switch_setupPumpOnEngine_fragment_spheros);
            if (r6 != null) {
                i3 = r6.isChecked() ? 1 : 0;
            } else {
                i3 = -1;
            }
            intent.putExtra(Intents.INTENT_PUMP_ON_ENGINE, i3);
            Switch r7 = (Switch) this.rootView.findViewById(R.id.switch_setupPumpOnEngine_fragment_spheros);
            if (r7 != null) {
                i4 = r7.isChecked() ? 1 : 0;
            } else {
                i4 = -1;
            }
            intent.putExtra(Intents.INTENT_FURNACE_ON, i4);
            SeekBar seekBar3 = (SeekBar) this.rootView.findViewById(R.id.seek_setupFurnaceTempSetpoint);
            if (seekBar3 == null) {
                progress3 = -1;
            } else if (zIsChecked) {
                progress3 = seekBar3.getProgress() + 30;
            } else {
                progress3 = seekBar3.getProgress() + 90;
            }
            intent.putExtra(Intents.INTENT_FURNACE_SETPOINT, progress3);
            if (zIsChecked) {
                intent.putExtra(Intents.INTENT_CELSIUS, 1);
            } else {
                intent.putExtra(Intents.INTENT_CELSIUS, 0);
            }
            Switch r2 = (Switch) this.rootView.findViewById(R.id.switch_setupSystem12Hour_fragment_spheros);
            if (r2 == null) {
                i5 = -1;
            } else if (!r2.isChecked()) {
                i5 = 0;
            }
            intent.putExtra(Intents.INTENT_12_HOUR_FORMAT, i5);
            String string = "";
            EditText editText = (EditText) this.rootView.findViewById(R.id.edit_setupDeviceName_fragment_spheros);
            if (editText != null) {
                string = editText.getText().toString();
            }
            intent.putExtra("NAME_DEVICE", string);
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
            boolean z = bundle.getInt(Intents.INTENT_CELSIUS, -1) != 0;
            int i = bundle.getInt(Intents.INTENT_WORK_TIME, 120);
            Switch r6 = (Switch) this.rootView.findViewById(R.id.switch_setupWorkUnlimited_fragment_spheros);
            if (r6 != null) {
                r6.setChecked(i == 65535);
                r6.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.ddinform.advers.tablet.settings.SetupSpherosFragment$$ExternalSyntheticLambda0
                    @Override // android.widget.CompoundButton.OnCheckedChangeListener
                    public final void onCheckedChanged(CompoundButton compoundButton, boolean z2) {
                        this.f$0.m960x8d705548(compoundButton, z2);
                    }
                });
                r6.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.tablet.settings.SetupSpherosFragment$$ExternalSyntheticLambda1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        Control.isSettingsChanged = true;
                    }
                });
            }
            TimePicker timePicker = (TimePicker) this.rootView.findViewById(R.id.picker_setupWorkTime_fragment_spheros);
            if (timePicker != null) {
                timePicker.setIs24HourView(true);
                if (i < 10) {
                    i = 10;
                }
                if (i != 65535) {
                    timePicker.setHour(i / 60);
                    timePicker.setMinute(i % 60);
                }
                timePicker.setOnTimeChangedListener(new TimePicker.OnTimeChangedListener() { // from class: com.ddinform.advers.tablet.settings.SetupSpherosFragment$$ExternalSyntheticLambda2
                    @Override // android.widget.TimePicker.OnTimeChangedListener
                    public final void onTimeChanged(TimePicker timePicker2, int i2, int i3) {
                        this.f$0.m966xa74a8386(timePicker2, i2, i3);
                    }
                });
            }
            int i2 = bundle.getInt(Intents.INTENT_WARM_UP_MODE, 0);
            Switch r7 = (Switch) this.rootView.findViewById(R.id.switch_setupWarmUp_fragment_spheros);
            if (r7 != null) {
                r7.setChecked(i2 == 3);
                r7.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.ddinform.advers.tablet.settings.SetupSpherosFragment$$ExternalSyntheticLambda3
                    @Override // android.widget.CompoundButton.OnCheckedChangeListener
                    public final void onCheckedChanged(CompoundButton compoundButton, boolean z2) {
                        this.f$0.m967x34379aa5(compoundButton, z2);
                    }
                });
                r7.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.tablet.settings.SetupSpherosFragment$$ExternalSyntheticLambda4
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        Control.isSettingsChanged = true;
                    }
                });
            }
            int i3 = bundle.getInt(Intents.INTENT_WARM_UP_SETPOINT, 88);
            SeekBar seekBar = (SeekBar) this.rootView.findViewById(R.id.seek_setupWarmUpTempSetpoint_fragment_spheros);
            if (seekBar != null) {
                if (z) {
                    seekBar.setProgress(i3 - 20);
                } else {
                    seekBar.setProgress(i3 - 70);
                }
                seekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { // from class: com.ddinform.advers.tablet.settings.SetupSpherosFragment.2
                    @Override // android.widget.SeekBar.OnSeekBarChangeListener
                    public void onStartTrackingTouch(SeekBar seekBar2) {
                    }

                    @Override // android.widget.SeekBar.OnSeekBarChangeListener
                    public void onProgressChanged(SeekBar seekBar2, int i4, boolean z2) {
                        SetupSpherosFragment.this.updateTextSetup();
                        Control.isSettingsChanged = true;
                    }

                    @Override // android.widget.SeekBar.OnSeekBarChangeListener
                    public void onStopTrackingTouch(SeekBar seekBar2) {
                        SetupSpherosFragment setupSpherosFragment = SetupSpherosFragment.this;
                        setupSpherosFragment.onClickSave(setupSpherosFragment.rootView);
                    }
                });
            }
            int i4 = bundle.getInt(Intents.INTENT_PREHEATER_SETPOINT, 88);
            SeekBar seekBar2 = (SeekBar) this.rootView.findViewById(R.id.seek_setupPreheaterTempSetpoint_fragment_spheros);
            if (seekBar2 != null) {
                if (z) {
                    seekBar2.setProgress(i4 - 20);
                } else {
                    seekBar2.setProgress(i4 - 70);
                }
                seekBar2.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { // from class: com.ddinform.advers.tablet.settings.SetupSpherosFragment.3
                    @Override // android.widget.SeekBar.OnSeekBarChangeListener
                    public void onStartTrackingTouch(SeekBar seekBar3) {
                    }

                    @Override // android.widget.SeekBar.OnSeekBarChangeListener
                    public void onProgressChanged(SeekBar seekBar3, int i5, boolean z2) {
                        SetupSpherosFragment.this.updateTextSetup();
                        Control.isSettingsChanged = true;
                    }

                    @Override // android.widget.SeekBar.OnSeekBarChangeListener
                    public void onStopTrackingTouch(SeekBar seekBar3) {
                        SetupSpherosFragment setupSpherosFragment = SetupSpherosFragment.this;
                        setupSpherosFragment.onClickSave(setupSpherosFragment.rootView);
                    }
                });
            }
            int i5 = bundle.getInt(Intents.INTENT_PUMP_IN_STANDBY, 1);
            Switch r8 = (Switch) this.rootView.findViewById(R.id.switch_setupPumpInStandby_fragment_spheros);
            if (r8 != null) {
                r8.setChecked(i5 == 1);
            }
            int i6 = bundle.getInt(Intents.INTENT_PUMP_ON_ENGINE, 1);
            Switch r9 = (Switch) this.rootView.findViewById(R.id.switch_setupPumpOnEngine_fragment_spheros);
            if (r9 != null) {
                r9.setChecked(i6 == 1);
                r9.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.ddinform.advers.tablet.settings.SetupSpherosFragment$$ExternalSyntheticLambda5
                    @Override // android.widget.CompoundButton.OnCheckedChangeListener
                    public final void onCheckedChanged(CompoundButton compoundButton, boolean z2) {
                        this.f$0.m968x4e11c8e3(compoundButton, z2);
                    }
                });
                r9.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.tablet.settings.SetupSpherosFragment$$ExternalSyntheticLambda6
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        Control.isSettingsChanged = true;
                    }
                });
            }
            int i7 = bundle.getInt(Intents.INTENT_FURNACE_ON, 1);
            Switch r10 = (Switch) this.rootView.findViewById(R.id.switch_setupTurnOnFurnace);
            if (r10 != null) {
                r10.setChecked(i7 == 1);
                r10.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.ddinform.advers.tablet.settings.SetupSpherosFragment$$ExternalSyntheticLambda7
                    @Override // android.widget.CompoundButton.OnCheckedChangeListener
                    public final void onCheckedChanged(CompoundButton compoundButton, boolean z2) {
                        this.f$0.m969x67ebf721(compoundButton, z2);
                    }
                });
                r10.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.tablet.settings.SetupSpherosFragment$$ExternalSyntheticLambda8
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        Control.isSettingsChanged = true;
                    }
                });
            }
            int i8 = bundle.getInt(Intents.INTENT_FURNACE_SETPOINT, 60);
            SeekBar seekBar3 = (SeekBar) this.rootView.findViewById(R.id.seek_setupFurnaceTempSetpoint);
            if (seekBar3 != null) {
                if (z) {
                    seekBar3.setProgress(i8 - 30);
                } else {
                    seekBar3.setProgress(i8 - 90);
                }
                seekBar3.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { // from class: com.ddinform.advers.tablet.settings.SetupSpherosFragment.4
                    @Override // android.widget.SeekBar.OnSeekBarChangeListener
                    public void onStartTrackingTouch(SeekBar seekBar4) {
                    }

                    @Override // android.widget.SeekBar.OnSeekBarChangeListener
                    public void onProgressChanged(SeekBar seekBar4, int i9, boolean z2) {
                        SetupSpherosFragment.this.updateTextSetup();
                        Control.isSettingsChanged = true;
                    }

                    @Override // android.widget.SeekBar.OnSeekBarChangeListener
                    public void onStopTrackingTouch(SeekBar seekBar4) {
                        SetupSpherosFragment setupSpherosFragment = SetupSpherosFragment.this;
                        setupSpherosFragment.onClickSave(setupSpherosFragment.rootView);
                    }
                });
            }
            int i9 = bundle.getInt(Intents.INTENT_SIGNALING_ON, 1);
            Switch r11 = (Switch) this.rootView.findViewById(R.id.switch_setupExternalOperating);
            if (r11 != null) {
                r11.setChecked(i9 == 1);
                r11.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.ddinform.advers.tablet.settings.SetupSpherosFragment$$ExternalSyntheticLambda9
                    @Override // android.widget.CompoundButton.OnCheckedChangeListener
                    public final void onCheckedChanged(CompoundButton compoundButton, boolean z2) {
                        this.f$0.m961xb5d0438(compoundButton, z2);
                    }
                });
                r11.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.tablet.settings.SetupSpherosFragment$$ExternalSyntheticLambda11
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        Control.isSettingsChanged = true;
                    }
                });
            }
            int i10 = bundle.getInt(Intents.INTENT_ENGINE_ON, -1);
            View viewFindViewById = this.rootView.findViewById(R.id.view_setupEngineInput);
            if (i10 != -1) {
                if (viewFindViewById != null) {
                    viewFindViewById.setVisibility(0);
                }
                Switch r2 = (Switch) this.rootView.findViewById(R.id.switch_setupEngineInput);
                if (r2 != null) {
                    r2.setChecked(i10 == 1);
                    r2.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.ddinform.advers.tablet.settings.SetupSpherosFragment$$ExternalSyntheticLambda16
                        @Override // android.widget.CompoundButton.OnCheckedChangeListener
                        public final void onCheckedChanged(CompoundButton compoundButton, boolean z2) {
                            this.f$0.m962x25373276(compoundButton, z2);
                        }
                    });
                    r2.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.tablet.settings.SetupSpherosFragment$$ExternalSyntheticLambda17
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            Control.isSettingsChanged = true;
                        }
                    });
                }
            } else if (viewFindViewById != null) {
                viewFindViewById.setVisibility(8);
            }
            final Switch r3 = (Switch) this.rootView.findViewById(R.id.switch_setupSystemCelsius_fragment_spheros);
            final Switch r5 = (Switch) this.rootView.findViewById(R.id.switch_setupSystemFahrenheit_fragment_spheros);
            if (r3 != null) {
                r3.setChecked(z);
                r3.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.ddinform.advers.tablet.settings.SetupSpherosFragment$$ExternalSyntheticLambda18
                    @Override // android.widget.CompoundButton.OnCheckedChangeListener
                    public final void onCheckedChanged(CompoundButton compoundButton, boolean z2) {
                        this.f$0.m963x3f1160b4(r5, compoundButton, z2);
                    }
                });
                r3.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.tablet.settings.SetupSpherosFragment$$ExternalSyntheticLambda19
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        Control.isSettingsChanged = true;
                    }
                });
            }
            if (r5 != null) {
                r5.setChecked(!z);
                r5.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.ddinform.advers.tablet.settings.SetupSpherosFragment$$ExternalSyntheticLambda20
                    @Override // android.widget.CompoundButton.OnCheckedChangeListener
                    public final void onCheckedChanged(CompoundButton compoundButton, boolean z2) {
                        this.f$0.m964x58eb8ef2(r3, compoundButton, z2);
                    }
                });
                r5.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.tablet.settings.SetupSpherosFragment$$ExternalSyntheticLambda21
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        Control.isSettingsChanged = true;
                    }
                });
            }
            int i11 = bundle.getInt(Intents.INTENT_12_HOUR_FORMAT, 0);
            Switch r4 = (Switch) this.rootView.findViewById(R.id.switch_setupSystem12Hour_fragment_spheros);
            if (r4 != null) {
                r4.setChecked(i11 == 1);
                r4.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.ddinform.advers.tablet.settings.SetupSpherosFragment$$ExternalSyntheticLambda22
                    @Override // android.widget.CompoundButton.OnCheckedChangeListener
                    public final void onCheckedChanged(CompoundButton compoundButton, boolean z2) {
                        this.f$0.m965x72c5bd30(compoundButton, z2);
                    }
                });
                r4.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.tablet.settings.SetupSpherosFragment$$ExternalSyntheticLambda23
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        Control.isSettingsChanged = true;
                    }
                });
            }
            String string = bundle.getString("NAME_DEVICE", "Spheros");
            EditText editText = (EditText) this.rootView.findViewById(R.id.edit_setupDeviceName_fragment_spheros);
            if (editText != null) {
                editText.setText(string);
            }
            TextView textView = (TextView) this.rootView.findViewById(R.id.text_setupInfoHeaterId_fragment_spheros);
            String string2 = bundle.getString(Intents.INTENT_ID_DEVICE, "");
            if (textView != null) {
                textView.setText(string2);
            }
            TextView textView2 = (TextView) this.rootView.findViewById(R.id.text_setupInfoHeaterSv_fragment_spheros);
            bundle.getString("VERSION_HEATER", "-.-.-.-");
            if (textView2 != null) {
                textView2.setText(Control.globalVersionHeater);
            }
            TextView textView3 = (TextView) this.rootView.findViewById(R.id.text_setupInfoPanelSv_fragment_spheros);
            bundle.getString("VERSION_PANEL", "-.-.-.-");
            if (textView3 != null) {
                textView3.setText(Control.globalVersionPanel);
            }
            TextView textView4 = (TextView) this.rootView.findViewById(R.id.text_setupInfoModemSv_fragment_spheros);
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

    /* JADX INFO: renamed from: lambda$bundleToSetup$1$com-ddinform-advers-tablet-settings-SetupSpherosFragment, reason: not valid java name */
    /* synthetic */ void m960x8d705548(CompoundButton compoundButton, boolean z) {
        viewWorkTime();
        onClickSave(this.rootView);
    }

    /* JADX INFO: renamed from: lambda$bundleToSetup$3$com-ddinform-advers-tablet-settings-SetupSpherosFragment, reason: not valid java name */
    /* synthetic */ void m966xa74a8386(TimePicker timePicker, int i, int i2) {
        if ((i * 60) + i2 < 10) {
            timePicker.setMinute(10);
        }
        Control.isSettingsChanged = true;
        onClickSave(this.rootView);
    }

    /* JADX INFO: renamed from: lambda$bundleToSetup$4$com-ddinform-advers-tablet-settings-SetupSpherosFragment, reason: not valid java name */
    /* synthetic */ void m967x34379aa5(CompoundButton compoundButton, boolean z) {
        if (compoundButton.isPressed()) {
            onClickSave(this.rootView);
        }
    }

    /* JADX INFO: renamed from: lambda$bundleToSetup$6$com-ddinform-advers-tablet-settings-SetupSpherosFragment, reason: not valid java name */
    /* synthetic */ void m968x4e11c8e3(CompoundButton compoundButton, boolean z) {
        onClickSave(this.rootView);
    }

    /* JADX INFO: renamed from: lambda$bundleToSetup$8$com-ddinform-advers-tablet-settings-SetupSpherosFragment, reason: not valid java name */
    /* synthetic */ void m969x67ebf721(CompoundButton compoundButton, boolean z) {
        onClickSave(this.rootView);
    }

    /* JADX INFO: renamed from: lambda$bundleToSetup$10$com-ddinform-advers-tablet-settings-SetupSpherosFragment, reason: not valid java name */
    /* synthetic */ void m961xb5d0438(CompoundButton compoundButton, boolean z) {
        onClickSave(this.rootView);
    }

    /* JADX INFO: renamed from: lambda$bundleToSetup$12$com-ddinform-advers-tablet-settings-SetupSpherosFragment, reason: not valid java name */
    /* synthetic */ void m962x25373276(CompoundButton compoundButton, boolean z) {
        onClickSave(this.rootView);
    }

    /* JADX INFO: renamed from: lambda$bundleToSetup$14$com-ddinform-advers-tablet-settings-SetupSpherosFragment, reason: not valid java name */
    /* synthetic */ void m963x3f1160b4(Switch r1, CompoundButton compoundButton, boolean z) {
        if (compoundButton.isPressed()) {
            if (r1 != null) {
                r1.setChecked(!z);
            }
            changeUnit();
            updateTextSetup();
            onClickSave(this.rootView);
        }
    }

    /* JADX INFO: renamed from: lambda$bundleToSetup$16$com-ddinform-advers-tablet-settings-SetupSpherosFragment, reason: not valid java name */
    /* synthetic */ void m964x58eb8ef2(Switch r1, CompoundButton compoundButton, boolean z) {
        if (compoundButton.isPressed()) {
            if (r1 != null) {
                r1.setChecked(!z);
            }
            changeUnit();
            updateTextSetup();
            onClickSave(this.rootView);
        }
    }

    /* JADX INFO: renamed from: lambda$bundleToSetup$18$com-ddinform-advers-tablet-settings-SetupSpherosFragment, reason: not valid java name */
    /* synthetic */ void m965x72c5bd30(CompoundButton compoundButton, boolean z) {
        onClickSave(this.rootView);
    }

    public static Bundle preferencesToBundle(SharedPreferences sharedPreferences) {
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
            bundle.putInt(Intents.INTENT_WARM_UP_MODE, sharedPreferences.getInt(Preferences.KEY_WARM_UP, 0) == 1 ? 3 : 0);
            bundle.putInt(Intents.INTENT_WARM_UP_SETPOINT, sharedPreferences.getInt(Preferences.KEY_WARM_UP_SETPOINT, 0));
            bundle.putInt(Intents.INTENT_PREHEATER_SETPOINT, sharedPreferences.getInt(Preferences.KEY_PREHEATER_TEMP_SETPOINT, 0));
            bundle.putInt(Intents.INTENT_PUMP_IN_STANDBY, sharedPreferences.getInt(Preferences.KEY_PUMP_IN_STANDBY, 0) == 1 ? 1 : 0);
            bundle.putInt(Intents.INTENT_PUMP_ON_ENGINE, sharedPreferences.getInt(Preferences.KEY_PUMP_ON_ENGINE, 0) == 1 ? 1 : 0);
            bundle.putInt(Intents.INTENT_FURNACE_ON, sharedPreferences.getInt(Preferences.KEY_TURN_ON_FURNACE, 0) == 1 ? 1 : 0);
            bundle.putInt(Intents.INTENT_FURNACE_SETPOINT, sharedPreferences.getInt(Preferences.KEY_PREHEATER_TEMP_SETPOINT, 0));
            bundle.putInt(Intents.INTENT_SIGNALING_ON, sharedPreferences.getInt(Preferences.KEY_EXTERNAL_OPERATING, 0) == 1 ? 1 : 0);
            bundle.putInt(Intents.INTENT_ENGINE_ON, sharedPreferences.getInt(Preferences.KEY_ENGINE_INPUT, -1));
            bundle.putInt(Intents.INTENT_CELSIUS, sharedPreferences.getInt(Preferences.KEY_CELSIUS, 1) == 1 ? 1 : 0);
            bundle.putInt(Intents.INTENT_12_HOUR_FORMAT, sharedPreferences.getInt(Preferences.KEY_12_HOUR_FORMAT, 0) == 1 ? 1 : 0);
            bundle.putString("VERSION_HEATER", sharedPreferences.getString(Preferences.KEY_INFO_HEATER_SV, Control.globalVersionHeater));
            bundle.putString("VERSION_PANEL", sharedPreferences.getString(Preferences.KEY_WORK_BY_PANEL, "-.-.-.-"));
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
                    editorEdit.putInt(Preferences.KEY_WARM_UP, 0);
                } else {
                    editorEdit.putInt(Preferences.KEY_WARM_UP, 1);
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
            int i7 = bundle.getInt(Intents.INTENT_FURNACE_ON, -1);
            if (i7 != -1) {
                editorEdit.putInt(Preferences.KEY_TURN_ON_FURNACE, i7 & 1);
                z = true;
            }
            int i8 = bundle.getInt(Intents.INTENT_FURNACE_SETPOINT, -1);
            if (i8 != -1) {
                editorEdit.putInt(Preferences.KEY_FURNACE_TEMP_SETPOINT, i8);
                z = true;
            }
            int i9 = bundle.getInt(Intents.INTENT_SIGNALING_ON, -1);
            if (i9 != -1) {
                editorEdit.putInt(Preferences.KEY_EXTERNAL_OPERATING, i9 & 1);
                z = true;
            }
            int i10 = bundle.getInt(Intents.INTENT_ENGINE_ON, -1);
            if (i10 != -1) {
                editorEdit.putInt(Preferences.KEY_ENGINE_INPUT, i10 & 1);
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
            String string4 = bundle.getString(Intents.INTENT_ID_HEATER, "");
            if (!string4.isEmpty()) {
                editorEdit.putString(Preferences.KEY_INFO_HEATER_ID, string4);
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
        TimePicker timePicker = (TimePicker) this.rootView.findViewById(R.id.picker_setupWorkTime_fragment_spheros);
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
        final SeekBar seekBar = (SeekBar) this.rootView.findViewById(R.id.seek_setupWarmUpTempSetpoint_fragment_spheros);
        final EditText editText = (EditText) this.rootView.findViewById(R.id.text_setupWarmUpTempSetpoint_fragment_spheros);
        final SeekBar seekBar2 = (SeekBar) this.rootView.findViewById(R.id.seek_setupPreheaterTempSetpoint_fragment_spheros);
        final EditText editText2 = (EditText) this.rootView.findViewById(R.id.text_setupPreheaterTempSetpoint_fragment_spheros);
        Switch r4 = (Switch) this.rootView.findViewById(R.id.switch_setupSystemCelsius_fragment_spheros);
        if (r4 == null || seekBar == null || seekBar2 == null || editText == null || editText2 == null) {
            return;
        }
        if (r4.isChecked()) {
            final String string = getString(R.string.celsiusTemperature);
            InputFilter[] inputFilterArr = {new InputFilter.LengthFilter(4)};
            editText.setFilters(inputFilterArr);
            editText.setText((seekBar.getProgress() + 80) + string);
            editText.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.ddinform.advers.tablet.settings.SetupSpherosFragment$$ExternalSyntheticLambda10
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view, boolean z) {
                    this.f$0.m971x8426e860(editText, string, seekBar, view, z);
                }
            });
            editText2.setFilters(inputFilterArr);
            editText2.setText((seekBar2.getProgress() + 20) + string);
            editText2.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.ddinform.advers.tablet.settings.SetupSpherosFragment$$ExternalSyntheticLambda12
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view, boolean z) {
                    this.f$0.m972x1113ff7f(editText2, string, seekBar2, view, z);
                }
            });
            return;
        }
        final String string2 = getString(R.string.fahrenheitTemperature);
        InputFilter[] inputFilterArr2 = {new InputFilter.LengthFilter(5)};
        editText.setFilters(inputFilterArr2);
        editText.setText((seekBar.getProgress() + BarcodeUtils.ROTATION_180) + string2);
        editText.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.ddinform.advers.tablet.settings.SetupSpherosFragment$$ExternalSyntheticLambda13
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                this.f$0.m973x9e01169e(editText, string2, seekBar, view, z);
            }
        });
        editText2.setFilters(inputFilterArr2);
        editText2.setText((seekBar2.getProgress() + 70) + string2);
        editText2.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.ddinform.advers.tablet.settings.SetupSpherosFragment$$ExternalSyntheticLambda14
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                this.f$0.m974x2aee2dbd(editText2, string2, seekBar2, view, z);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$updateTextSetup$20$com-ddinform-advers-tablet-settings-SetupSpherosFragment, reason: not valid java name */
    /* synthetic */ void m971x8426e860(EditText editText, String str, SeekBar seekBar, View view, boolean z) {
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

    /* JADX INFO: renamed from: lambda$updateTextSetup$21$com-ddinform-advers-tablet-settings-SetupSpherosFragment, reason: not valid java name */
    /* synthetic */ void m972x1113ff7f(EditText editText, String str, SeekBar seekBar, View view, boolean z) {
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

    /* JADX INFO: renamed from: lambda$updateTextSetup$22$com-ddinform-advers-tablet-settings-SetupSpherosFragment, reason: not valid java name */
    /* synthetic */ void m973x9e01169e(EditText editText, String str, SeekBar seekBar, View view, boolean z) {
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

    /* JADX INFO: renamed from: lambda$updateTextSetup$23$com-ddinform-advers-tablet-settings-SetupSpherosFragment, reason: not valid java name */
    /* synthetic */ void m974x2aee2dbd(EditText editText, String str, SeekBar seekBar, View view, boolean z) {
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

    private void changeUnit() {
        SeekBar seekBar = (SeekBar) this.rootView.findViewById(R.id.seek_setupWarmUpTempSetpoint_fragment_spheros);
        SeekBar seekBar2 = (SeekBar) this.rootView.findViewById(R.id.seek_setupPreheaterTempSetpoint_fragment_spheros);
        Switch r2 = (Switch) this.rootView.findViewById(R.id.switch_setupSystemCelsius_fragment_spheros);
        if (r2 == null || seekBar == null || seekBar2 == null) {
            return;
        }
        if (r2.isChecked()) {
            seekBar.setMax(255);
            seekBar2.setMax(255);
            seekBar.setProgress(Math.round(Control.farToCel(seekBar.getProgress() + 70) - 20.0f));
            seekBar2.setProgress(Math.round(Control.farToCel(seekBar2.getProgress() + 70) - 20.0f));
            seekBar.setMax(75);
            seekBar2.setMax(75);
            return;
        }
        seekBar.setMax(255);
        seekBar2.setMax(255);
        seekBar.setProgress(Math.round(Control.celToFar(seekBar.getProgress() + 20) - 70.0f));
        seekBar2.setProgress(Math.round(Control.celToFar(seekBar2.getProgress() + 20) - 70.0f));
        seekBar.setMax(130);
        seekBar2.setMax(130);
    }

    public void onClickCheckUpdate() {
        SetupSpherosFragment setupSpherosFragment = (SetupSpherosFragment) getActivity().getSupportFragmentManager().findFragmentByTag("SETUP_SPHEROS_FRAGMENT");
        if (setupSpherosFragment != null && setupSpherosFragment.isVisible()) {
            hideFragment(setupSpherosFragment);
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

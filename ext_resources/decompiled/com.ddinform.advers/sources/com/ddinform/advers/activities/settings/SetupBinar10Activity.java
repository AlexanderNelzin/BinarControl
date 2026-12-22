package com.ddinform.advers.activities.settings;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.InputFilter;
import android.util.Log;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.ScrollView;
import android.widget.SeekBar;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.TimePicker;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.ViewCompat;
import com.ddinform.advers.Control;
import com.ddinform.advers.R;
import com.ddinform.advers.activities.update.ble.CheckUpdateActivity;
import com.ddinform.advers.utils.domain.Intents;
import com.ddinform.advers.utils.domain.Preferences;
import com.ddinform.advers.utils.extensions.StatusBarUtils;
import java.util.Timer;
import java.util.TimerTask;

/* JADX INFO: loaded from: classes.dex */
public class SetupBinar10Activity extends AppCompatActivity {
    public static final String BROADCAST_ACTION = "com.ddinform.advers.activities.settings.SetupBinar10Activity";
    private static final String TAG = "SetupBinar10Activity";
    public static boolean isAction;
    boolean isInfiniteScreenPressed;
    int typeDevice;
    String versionHeater;
    String versionPanel;

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }
        StatusBarUtils.setupTransparentStatusBar(this);
        setRequestedOrientation(1);
        setContentView(R.layout.activity_setup_binar10);
        boolean z = getSharedPreferences("user", 0).getBoolean("STATE_INFINITE_SCREEN_PRESSED", false);
        this.isInfiniteScreenPressed = z;
        setInfiniteScreenMode(z);
        try {
            boolean z2 = getIntent().getExtras().getBoolean("STATE_CONTRAST_THEME", false);
            if (z2) {
                setContrastView(z2);
            }
        } catch (Exception e) {
            e.printStackTrace();
            Log.e(TAG, "state_contrast_theme, exception: " + e);
        }
        intentToSetup(getIntent());
        updateTextSetup();
        EditText editText = (EditText) findViewById(R.id.edit_setupDeviceName);
        if (editText != null) {
            editText.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.ddinform.advers.activities.settings.SetupBinar10Activity$$ExternalSyntheticLambda0
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view, boolean z3) {
                    this.f$0.m437xa67ed4f5(view, z3);
                }
            });
        }
    }

    /* JADX INFO: renamed from: lambda$onCreate$0$com-ddinform-advers-activities-settings-SetupBinar10Activity, reason: not valid java name */
    /* synthetic */ void m437xa67ed4f5(View view, boolean z) {
        if (z) {
            final ScrollView scrollView = (ScrollView) findViewById(R.id.setup_scrollView);
            final int[] iArr = {10};
            final Timer timer = new Timer();
            timer.schedule(new TimerTask() { // from class: com.ddinform.advers.activities.settings.SetupBinar10Activity.1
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
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity
    protected void onPostCreate(Bundle bundle) {
        super.onPostCreate(bundle);
    }

    public void onClickSave(View view) {
        Control.onClickCloseSettings = true;
        Intent intent = setupToIntent();
        if (intent != null) {
            setResult(-1, intent);
        }
        if (view != null) {
            ((InputMethodManager) getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
        finish();
    }

    public void onClickCancel(View view) {
        if (view != null) {
            ((InputMethodManager) getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
        finish();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        Control.onClickCloseSettings = true;
        Intent intent = setupToIntent();
        if (intent != null) {
            setResult(-1, intent);
        }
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
        EditText editText = (EditText) findViewById(R.id.text_setupWarmUpTempSetpoint);
        if (editText != null) {
            editText.setTextColor(i2);
        }
        TextView textView7 = (TextView) findViewById(R.id.setupPreheaterTSetPoint);
        if (textView7 != null) {
            textView7.setTextColor(i2);
        }
        EditText editText2 = (EditText) findViewById(R.id.text_setupPreheaterTempSetpoint);
        if (editText2 != null) {
            editText2.setTextColor(i2);
        }
        TextView textView8 = (TextView) findViewById(R.id.setupPumpAndVehicleHeater);
        if (textView8 != null) {
            textView8.setTextColor(i2);
        }
        TextView textView9 = (TextView) findViewById(R.id.setupPumpInStandby);
        if (textView9 != null) {
            textView9.setTextColor(i2);
        }
        TextView textView10 = (TextView) findViewById(R.id.setupPumpOnEngine);
        if (textView10 != null) {
            textView10.setTextColor(i2);
        }
        TextView textView11 = (TextView) findViewById(R.id.setupTurnOnFurnace);
        if (textView11 != null) {
            textView11.setTextColor(i2);
        }
        TextView textView12 = (TextView) findViewById(R.id.setupFurnaceTSetPoint);
        if (textView12 != null) {
            textView12.setTextColor(i2);
        }
        EditText editText3 = (EditText) findViewById(R.id.text_setupFurnaceTempSetpoint);
        if (editText3 != null) {
            editText3.setTextColor(i2);
        }
        TextView textView13 = (TextView) findViewById(R.id.setupSystem);
        if (textView13 != null) {
            textView13.setTextColor(i2);
        }
        TextView textView14 = (TextView) findViewById(R.id.setupExternalOperating);
        if (textView14 != null) {
            textView14.setTextColor(i2);
        }
        TextView textView15 = (TextView) findViewById(R.id.setupEngineInput);
        if (textView15 != null) {
            textView15.setTextColor(i2);
        }
        TextView textView16 = (TextView) findViewById(R.id.setupCelsius);
        if (textView16 != null) {
            textView16.setTextColor(i2);
        }
        TextView textView17 = (TextView) findViewById(R.id.setupFahrenheit);
        if (textView17 != null) {
            textView17.setTextColor(i2);
        }
        TextView textView18 = (TextView) findViewById(R.id.setupSystem12Hour);
        if (textView18 != null) {
            textView18.setTextColor(i2);
        }
        TextView textView19 = (TextView) findViewById(R.id.setupInfo);
        if (textView19 != null) {
            textView19.setTextColor(i2);
        }
        TextView textView20 = (TextView) findViewById(R.id.setupDeviceName);
        if (textView20 != null) {
            textView20.setTextColor(i2);
        }
        TextView textView21 = (TextView) findViewById(R.id.setupInfoHeaterId);
        if (textView21 != null) {
            textView21.setTextColor(i2);
        }
        TextView textView22 = (TextView) findViewById(R.id.text_setupInfoHeaterId);
        if (textView22 != null) {
            textView22.setTextColor(i2);
        }
        TextView textView23 = (TextView) findViewById(R.id.setupInfoHeaterSv);
        if (textView23 != null) {
            textView23.setTextColor(i2);
        }
        TextView textView24 = (TextView) findViewById(R.id.text_setupInfoHeaterSv);
        if (textView24 != null) {
            textView24.setTextColor(i2);
        }
        TextView textView25 = (TextView) findViewById(R.id.setupInfoPanelSv);
        if (textView25 != null) {
            textView25.setTextColor(i2);
        }
        TextView textView26 = (TextView) findViewById(R.id.text_setupInfoPanelSv);
        if (textView26 != null) {
            textView26.setTextColor(i2);
        }
        TextView textView27 = (TextView) findViewById(R.id.setupInfoModemSv);
        if (textView27 != null) {
            textView27.setTextColor(i2);
        }
        TextView textView28 = (TextView) findViewById(R.id.text_setupInfoModemSv);
        if (textView28 != null) {
            textView28.setTextColor(i2);
        }
        TextView textView29 = (TextView) findViewById(R.id.setupInfoTotalHours);
        if (textView29 != null) {
            textView29.setTextColor(i2);
        }
        TextView textView30 = (TextView) findViewById(R.id.text_setupInfoTotalHours);
        if (textView30 != null) {
            textView30.setTextColor(i2);
        }
        TextView textView31 = (TextView) findViewById(R.id.setupInfoDebug);
        if (textView31 != null) {
            textView31.setTextColor(i2);
        }
        TextView textView32 = (TextView) findViewById(R.id.setupInfoCheckUpdate);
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
        editorEdit.putInt(Preferences.KEY_INFO_FUEL_LEVEL_MAX, iArr[11]);
        editorEdit.putInt(Preferences.KEY_INFO_FUEL_LEVEL, (iArr[12] << 8) + iArr[13]);
        editorEdit.putInt(Preferences.KEY_INFO_FUEL_SPENT, (iArr[14] << 8) + iArr[15]);
        editorEdit.putInt(Preferences.KEY_INFO_FUEL_CONSUMPTION, (iArr[16] << 8) + iArr[17]);
        editorEdit.apply();
    }

    /* JADX WARN: Code duplicated, block: B:31:0x007e  */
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
            Intent intent = new Intent();
            Switch r3 = (Switch) findViewById(R.id.switch_setupSystemCelsius);
            int i5 = 1;
            boolean zIsChecked = r3 != null ? r3.isChecked() : true;
            Switch r5 = (Switch) findViewById(R.id.switch_setupWorkUnlimited);
            if (r5 != null) {
                if (r5.isChecked()) {
                    minute = 65535;
                } else {
                    TimePicker timePicker = (TimePicker) findViewById(R.id.picker_setupWorkTime);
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
            Switch r6 = (Switch) findViewById(R.id.switch_setupWarmUpAuto);
            if (r6 == null) {
                i = -1;
            } else if (r6.isChecked()) {
                i = 2;
            } else {
                Switch r7 = (Switch) findViewById(R.id.switch_setupWarmUpManual);
                if (r7 != null) {
                    i = r7.isChecked() ? 3 : 0;
                } else {
                    i = -1;
                }
            }
            intent.putExtra(Intents.INTENT_WARM_UP_MODE, i);
            SeekBar seekBar = (SeekBar) findViewById(R.id.seek_setupWarmUpTempSetpoint);
            if (seekBar != null) {
                progress = zIsChecked ? seekBar.getProgress() + 20 : seekBar.getProgress() + 70;
            } else {
                progress = -1;
            }
            intent.putExtra(Intents.INTENT_WARM_UP_SETPOINT, progress);
            SeekBar seekBar2 = (SeekBar) findViewById(R.id.seek_setupPreheaterTempSetpoint);
            if (seekBar2 != null) {
                progress2 = zIsChecked ? seekBar2.getProgress() + 20 : seekBar2.getProgress() + 70;
            } else {
                progress2 = -1;
            }
            intent.putExtra(Intents.INTENT_PREHEATER_SETPOINT, progress2);
            Switch r8 = (Switch) findViewById(R.id.switch_setupPumpInStandby);
            if (r8 != null) {
                i2 = r8.isChecked() ? 1 : 0;
            } else {
                i2 = -1;
            }
            intent.putExtra(Intents.INTENT_PUMP_IN_STANDBY, i2);
            Switch r9 = (Switch) findViewById(R.id.switch_setupPumpOnEngine);
            if (r9 != null) {
                i3 = r9.isChecked() ? 1 : 0;
            } else {
                i3 = -1;
            }
            intent.putExtra(Intents.INTENT_PUMP_ON_ENGINE, i3);
            SeekBar seekBar3 = (SeekBar) findViewById(R.id.seek_setupFurnaceTempSetpoint);
            if (seekBar3 != null) {
                progress3 = zIsChecked ? seekBar3.getProgress() + 20 : seekBar3.getProgress() + 70;
            } else {
                progress3 = -1;
            }
            intent.putExtra(Intents.INTENT_FURNACE_SETPOINT, progress3);
            Switch r10 = (Switch) findViewById(R.id.switch_setupExternalOperating);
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
            Switch r4 = (Switch) findViewById(R.id.switch_setupSystem12Hour);
            if (r4 == null) {
                i5 = -1;
            } else if (!r4.isChecked()) {
                i5 = 0;
            }
            intent.putExtra(Intents.INTENT_12_HOUR_FORMAT, i5);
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

    public void intentToSetup(Intent intent) {
        try {
            Bundle extras = intent.getExtras();
            boolean z = true;
            boolean z2 = extras.getInt(Intents.INTENT_CELSIUS, -1) != 0;
            int i = extras.getInt(Intents.INTENT_WORK_TIME, 120);
            Switch r5 = (Switch) findViewById(R.id.switch_setupWorkUnlimited);
            if (r5 != null) {
                r5.setChecked(i == 65535);
                r5.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.ddinform.advers.activities.settings.SetupBinar10Activity$$ExternalSyntheticLambda9
                    @Override // android.widget.CompoundButton.OnCheckedChangeListener
                    public final void onCheckedChanged(CompoundButton compoundButton, boolean z3) {
                        this.f$0.m434x469cfa03(compoundButton, z3);
                    }
                });
                r5.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.settings.SetupBinar10Activity$$ExternalSyntheticLambda11
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        Control.isSettingsChanged = true;
                    }
                });
            }
            TimePicker timePicker = (TimePicker) findViewById(R.id.picker_setupWorkTime);
            if (timePicker != null) {
                timePicker.setIs24HourView(true);
                if (i < 10) {
                    i = 10;
                }
                if (i != 65535) {
                    timePicker.setHour(i / 60);
                    timePicker.setMinute(i % 60);
                }
                timePicker.setOnTimeChangedListener(new TimePicker.OnTimeChangedListener() { // from class: com.ddinform.advers.activities.settings.SetupBinar10Activity$$ExternalSyntheticLambda12
                    @Override // android.widget.TimePicker.OnTimeChangedListener
                    public final void onTimeChanged(TimePicker timePicker2, int i2, int i3) {
                        SetupBinar10Activity.lambda$intentToSetup$3(timePicker2, i2, i3);
                    }
                });
            }
            int i2 = extras.getInt(Intents.INTENT_WARM_UP_MODE, 0);
            final Switch r6 = (Switch) findViewById(R.id.switch_setupWarmUpAuto);
            final Switch r7 = (Switch) findViewById(R.id.switch_setupWarmUpManual);
            if (r6 != null) {
                r6.setChecked(i2 == 2);
                r6.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.ddinform.advers.activities.settings.SetupBinar10Activity$$ExternalSyntheticLambda13
                    @Override // android.widget.CompoundButton.OnCheckedChangeListener
                    public final void onCheckedChanged(CompoundButton compoundButton, boolean z3) {
                        SetupBinar10Activity.lambda$intentToSetup$4(r7, compoundButton, z3);
                    }
                });
                r6.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.settings.SetupBinar10Activity$$ExternalSyntheticLambda14
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        Control.isSettingsChanged = true;
                    }
                });
            }
            if (r7 != null) {
                r7.setChecked(i2 == 3);
                r7.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.ddinform.advers.activities.settings.SetupBinar10Activity$$ExternalSyntheticLambda15
                    @Override // android.widget.CompoundButton.OnCheckedChangeListener
                    public final void onCheckedChanged(CompoundButton compoundButton, boolean z3) {
                        SetupBinar10Activity.lambda$intentToSetup$6(r6, compoundButton, z3);
                    }
                });
                r7.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.settings.SetupBinar10Activity$$ExternalSyntheticLambda16
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        Control.isSettingsChanged = true;
                    }
                });
            }
            int i3 = extras.getInt(Intents.INTENT_WARM_UP_SETPOINT, 88);
            SeekBar seekBar = (SeekBar) findViewById(R.id.seek_setupWarmUpTempSetpoint);
            if (seekBar != null) {
                if (z2) {
                    seekBar.setProgress(i3 - 20);
                } else {
                    seekBar.setProgress(i3 - 70);
                }
                seekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { // from class: com.ddinform.advers.activities.settings.SetupBinar10Activity.2
                    @Override // android.widget.SeekBar.OnSeekBarChangeListener
                    public void onStartTrackingTouch(SeekBar seekBar2) {
                    }

                    @Override // android.widget.SeekBar.OnSeekBarChangeListener
                    public void onStopTrackingTouch(SeekBar seekBar2) {
                    }

                    @Override // android.widget.SeekBar.OnSeekBarChangeListener
                    public void onProgressChanged(SeekBar seekBar2, int i4, boolean z3) {
                        SetupBinar10Activity.this.updateTextSetup();
                        Control.isSettingsChanged = true;
                    }
                });
            }
            int i4 = extras.getInt(Intents.INTENT_PREHEATER_SETPOINT, 88);
            SeekBar seekBar2 = (SeekBar) findViewById(R.id.seek_setupPreheaterTempSetpoint);
            if (seekBar2 != null) {
                if (z2) {
                    seekBar2.setProgress(i4 - 20);
                } else {
                    seekBar2.setProgress(i4 - 70);
                }
                seekBar2.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { // from class: com.ddinform.advers.activities.settings.SetupBinar10Activity.3
                    @Override // android.widget.SeekBar.OnSeekBarChangeListener
                    public void onStartTrackingTouch(SeekBar seekBar3) {
                    }

                    @Override // android.widget.SeekBar.OnSeekBarChangeListener
                    public void onStopTrackingTouch(SeekBar seekBar3) {
                    }

                    @Override // android.widget.SeekBar.OnSeekBarChangeListener
                    public void onProgressChanged(SeekBar seekBar3, int i5, boolean z3) {
                        SetupBinar10Activity.this.updateTextSetup();
                        Control.isSettingsChanged = true;
                    }
                });
            }
            int i5 = extras.getInt(Intents.INTENT_PUMP_IN_STANDBY, 1);
            Switch r8 = (Switch) findViewById(R.id.switch_setupPumpInStandby);
            if (r8 != null) {
                r8.setChecked(i5 == 1);
            }
            int i6 = extras.getInt(Intents.INTENT_PUMP_ON_ENGINE, 1);
            Switch r9 = (Switch) findViewById(R.id.switch_setupPumpOnEngine);
            if (r9 != null) {
                r9.setChecked(i6 == 1);
            }
            int i7 = extras.getInt(Intents.INTENT_FURNACE_SETPOINT, 40);
            SeekBar seekBar3 = (SeekBar) findViewById(R.id.seek_setupFurnaceTempSetpoint);
            if (seekBar3 != null) {
                if (z2) {
                    seekBar3.setProgress(i7 - 20);
                } else {
                    seekBar3.setProgress(i7 - 70);
                }
                seekBar3.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { // from class: com.ddinform.advers.activities.settings.SetupBinar10Activity.4
                    @Override // android.widget.SeekBar.OnSeekBarChangeListener
                    public void onStartTrackingTouch(SeekBar seekBar4) {
                    }

                    @Override // android.widget.SeekBar.OnSeekBarChangeListener
                    public void onStopTrackingTouch(SeekBar seekBar4) {
                    }

                    @Override // android.widget.SeekBar.OnSeekBarChangeListener
                    public void onProgressChanged(SeekBar seekBar4, int i8, boolean z3) {
                        SetupBinar10Activity.this.updateTextSetup();
                        Control.isSettingsChanged = true;
                    }
                });
            }
            int i8 = extras.getInt(Intents.INTENT_SIGNALING_ON, 1);
            Switch r10 = (Switch) findViewById(R.id.switch_setupExternalOperating);
            if (r10 != null) {
                r10.setChecked(i8 == 1);
            }
            final Switch r4 = (Switch) findViewById(R.id.switch_setupSystemCelsius);
            final Switch r11 = (Switch) findViewById(R.id.switch_setupSystemFahrenheit);
            if (r4 != null) {
                r4.setChecked(z2);
                r4.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.ddinform.advers.activities.settings.SetupBinar10Activity$$ExternalSyntheticLambda17
                    @Override // android.widget.CompoundButton.OnCheckedChangeListener
                    public final void onCheckedChanged(CompoundButton compoundButton, boolean z3) {
                        this.f$0.m436x5452075c(r11, compoundButton, z3);
                    }
                });
                r4.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.settings.SetupBinar10Activity$$ExternalSyntheticLambda1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        Control.isSettingsChanged = true;
                    }
                });
            }
            if (r11 != null) {
                r11.setChecked(!z2);
                r11.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.ddinform.advers.activities.settings.SetupBinar10Activity$$ExternalSyntheticLambda2
                    @Override // android.widget.CompoundButton.OnCheckedChangeListener
                    public final void onCheckedChanged(CompoundButton compoundButton, boolean z3) {
                        this.f$0.m435x29048eff(r4, compoundButton, z3);
                    }
                });
                r11.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.settings.SetupBinar10Activity$$ExternalSyntheticLambda10
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        Control.isSettingsChanged = true;
                    }
                });
            }
            int i9 = extras.getInt(Intents.INTENT_12_HOUR_FORMAT, 0);
            Switch r12 = (Switch) findViewById(R.id.switch_setupSystem12Hour);
            if (r12 != null) {
                if (i9 != 1) {
                    z = false;
                }
                r12.setChecked(z);
            }
            String string = extras.getString("NAME_DEVICE", "Binar-10");
            EditText editText = (EditText) findViewById(R.id.edit_setupDeviceName);
            if (editText != null) {
                editText.setText(string);
            }
            TextView textView = (TextView) findViewById(R.id.text_setupInfoHeaterId);
            String string2 = extras.getString(Intents.INTENT_ID_DEVICE, "");
            if (textView != null) {
                textView.setText(string2);
            }
            TextView textView2 = (TextView) findViewById(R.id.text_setupInfoHeaterSv);
            this.versionHeater = extras.getString("VERSION_HEATER", "-.-.-.-");
            if (textView2 != null) {
                textView2.setText(Control.globalVersionHeater);
            }
            TextView textView3 = (TextView) findViewById(R.id.text_setupInfoPanelSv);
            this.versionPanel = extras.getString("VERSION_PANEL", "-.-.-.-");
            if (textView3 != null) {
                textView3.setText(Control.globalVersionPanel);
            }
            TextView textView4 = (TextView) findViewById(R.id.text_setupInfoModemSv);
            extras.getString(Intents.INTENT_VERSION_MODEM, "-.-.-.-");
            if (textView4 != null) {
                textView4.setText(Control.globalVersionModem);
            }
            TextView textView5 = (TextView) findViewById(R.id.text_setupInfoTotalHours);
            int i10 = extras.getInt(Intents.INTENT_TOTAL_HOURS, 0);
            if (textView5 != null) {
                textView5.setText(i10);
            }
            viewWorkTime();
        } catch (Exception e) {
            e.printStackTrace();
            Log.e(TAG, "intentToSetup, exception: " + e);
        }
    }

    /* JADX INFO: renamed from: lambda$intentToSetup$1$com-ddinform-advers-activities-settings-SetupBinar10Activity, reason: not valid java name */
    /* synthetic */ void m434x469cfa03(CompoundButton compoundButton, boolean z) {
        viewWorkTime();
    }

    static /* synthetic */ void lambda$intentToSetup$3(TimePicker timePicker, int i, int i2) {
        if ((i * 60) + i2 < 10) {
            timePicker.setMinute(10);
        }
        Control.isSettingsChanged = true;
    }

    static /* synthetic */ void lambda$intentToSetup$4(Switch r0, CompoundButton compoundButton, boolean z) {
        if (compoundButton.isPressed() && r0 != null && z) {
            r0.setChecked(false);
        }
    }

    static /* synthetic */ void lambda$intentToSetup$6(Switch r0, CompoundButton compoundButton, boolean z) {
        if (compoundButton.isPressed() && r0 != null && z) {
            r0.setChecked(false);
        }
    }

    /* JADX INFO: renamed from: lambda$intentToSetup$8$com-ddinform-advers-activities-settings-SetupBinar10Activity, reason: not valid java name */
    /* synthetic */ void m436x5452075c(Switch r1, CompoundButton compoundButton, boolean z) {
        if (compoundButton.isPressed()) {
            if (r1 != null) {
                r1.setChecked(!z);
            }
            changeUnit();
            updateTextSetup();
        }
    }

    /* JADX INFO: renamed from: lambda$intentToSetup$10$com-ddinform-advers-activities-settings-SetupBinar10Activity, reason: not valid java name */
    /* synthetic */ void m435x29048eff(Switch r1, CompoundButton compoundButton, boolean z) {
        if (compoundButton.isPressed()) {
            if (r1 != null) {
                r1.setChecked(!z);
            }
            changeUnit();
            updateTextSetup();
        }
    }

    public static Intent preferencesToIntent(SharedPreferences sharedPreferences) {
        int i;
        try {
            Intent intent = new Intent();
            int i2 = 1;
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
            intent.putExtra(Intents.INTENT_PUMP_IN_STANDBY, sharedPreferences.getInt(Preferences.KEY_PUMP_IN_STANDBY, 0) == 1 ? 1 : 0);
            intent.putExtra(Intents.INTENT_PUMP_ON_ENGINE, sharedPreferences.getInt(Preferences.KEY_PUMP_ON_ENGINE, 0) == 1 ? 1 : 0);
            intent.putExtra(Intents.INTENT_FURNACE_SETPOINT, sharedPreferences.getInt(Preferences.KEY_FURNACE_TEMP_SETPOINT, 40));
            intent.putExtra(Intents.INTENT_SIGNALING_ON, sharedPreferences.getInt(Preferences.KEY_EXTERNAL_OPERATING, 0) == 1 ? 1 : 0);
            intent.putExtra(Intents.INTENT_CELSIUS, sharedPreferences.getInt(Preferences.KEY_CELSIUS, 1) == 1 ? 1 : 0);
            if (sharedPreferences.getInt(Preferences.KEY_12_HOUR_FORMAT, 0) != 1) {
                i2 = 0;
            }
            intent.putExtra(Intents.INTENT_12_HOUR_FORMAT, i2);
            intent.putExtra("VERSION_HEATER", sharedPreferences.getString(Preferences.KEY_INFO_HEATER_SV, Control.globalVersionHeater));
            intent.putExtra("VERSION_PANEL", sharedPreferences.getString(Preferences.KEY_WORK_BY_PANEL, Control.globalVersionPanel));
            intent.putExtra(Intents.INTENT_VERSION_MODEM, sharedPreferences.getString(Preferences.KEY_INFO_MODEM_SV, Control.globalVersionModem));
            intent.putExtra(Intents.INTENT_TOTAL_HOURS, sharedPreferences.getInt(Preferences.KEY_INFO_TOTAL_HOURS, 0));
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
                Log.i(TAG, "intentToPreferences idHeater:" + string5);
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
            Log.e(TAG, "intentToPreferences, exception: " + e);
            return false;
        }
    }

    public void viewWorkTime() {
        TimePicker timePicker = (TimePicker) findViewById(R.id.picker_setupWorkTime);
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
        final SeekBar seekBar = (SeekBar) findViewById(R.id.seek_setupWarmUpTempSetpoint);
        final EditText editText = (EditText) findViewById(R.id.text_setupWarmUpTempSetpoint);
        final SeekBar seekBar2 = (SeekBar) findViewById(R.id.seek_setupPreheaterTempSetpoint);
        final EditText editText2 = (EditText) findViewById(R.id.text_setupPreheaterTempSetpoint);
        final SeekBar seekBar3 = (SeekBar) findViewById(R.id.seek_setupFurnaceTempSetpoint);
        final EditText editText3 = (EditText) findViewById(R.id.text_setupFurnaceTempSetpoint);
        Switch r6 = (Switch) findViewById(R.id.switch_setupSystemCelsius);
        if (r6 == null || seekBar == null || seekBar2 == null || seekBar3 == null || editText == null || editText2 == null || editText3 == null) {
            return;
        }
        if (r6.isChecked()) {
            final String string = getString(R.string.celsiusTemperature);
            InputFilter[] inputFilterArr = {new InputFilter.LengthFilter(4)};
            editText.setFilters(inputFilterArr);
            editText.setText((seekBar.getProgress() + 20) + string);
            editText.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.ddinform.advers.activities.settings.SetupBinar10Activity$$ExternalSyntheticLambda3
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view, boolean z) {
                    this.f$0.m438x215be17e(editText, string, seekBar, view, z);
                }
            });
            editText2.setFilters(inputFilterArr);
            editText2.setText((seekBar2.getProgress() + 20) + string);
            editText2.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.ddinform.advers.activities.settings.SetupBinar10Activity$$ExternalSyntheticLambda4
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view, boolean z) {
                    this.f$0.m439xb59a511d(editText2, string, seekBar2, view, z);
                }
            });
            editText3.setFilters(inputFilterArr);
            editText3.setText((seekBar3.getProgress() + 30) + string);
            editText3.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.ddinform.advers.activities.settings.SetupBinar10Activity$$ExternalSyntheticLambda5
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view, boolean z) {
                    this.f$0.m440x49d8c0bc(editText3, string, seekBar3, view, z);
                }
            });
            return;
        }
        final String string2 = getString(R.string.fahrenheitTemperature);
        InputFilter[] inputFilterArr2 = {new InputFilter.LengthFilter(5)};
        editText.setFilters(inputFilterArr2);
        editText.setText((seekBar.getProgress() + 70) + string2);
        editText.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.ddinform.advers.activities.settings.SetupBinar10Activity$$ExternalSyntheticLambda6
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                this.f$0.m441xde17305b(editText, string2, seekBar, view, z);
            }
        });
        editText2.setFilters(inputFilterArr2);
        editText2.setText((seekBar2.getProgress() + 70) + string2);
        editText2.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.ddinform.advers.activities.settings.SetupBinar10Activity$$ExternalSyntheticLambda7
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                this.f$0.m442x72559ffa(editText2, string2, seekBar2, view, z);
            }
        });
        editText3.setFilters(inputFilterArr2);
        editText3.setText((seekBar3.getProgress() + 90) + string2);
        editText3.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.ddinform.advers.activities.settings.SetupBinar10Activity$$ExternalSyntheticLambda8
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                this.f$0.m443x6940f99(editText3, string2, seekBar3, view, z);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$updateTextSetup$12$com-ddinform-advers-activities-settings-SetupBinar10Activity, reason: not valid java name */
    /* synthetic */ void m438x215be17e(EditText editText, String str, SeekBar seekBar, View view, boolean z) {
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
            Toast.makeText(getApplicationContext(), R.string.toast_range_20_to_90, 0).show();
        }
        if (i > 90) {
            seekBar.setProgress(70);
            editText.setText((seekBar.getProgress() + 20) + str);
            Toast.makeText(getApplicationContext(), R.string.toast_range_20_to_90, 0).show();
        }
    }

    /* JADX INFO: renamed from: lambda$updateTextSetup$13$com-ddinform-advers-activities-settings-SetupBinar10Activity, reason: not valid java name */
    /* synthetic */ void m439xb59a511d(EditText editText, String str, SeekBar seekBar, View view, boolean z) {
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
            Toast.makeText(getApplicationContext(), R.string.toast_range_20_to_90, 0).show();
        }
        if (i > 90) {
            seekBar.setProgress(70);
            editText.setText((seekBar.getProgress() + 20) + str);
            Toast.makeText(getApplicationContext(), R.string.toast_range_20_to_90, 0).show();
        }
    }

    /* JADX INFO: renamed from: lambda$updateTextSetup$14$com-ddinform-advers-activities-settings-SetupBinar10Activity, reason: not valid java name */
    /* synthetic */ void m440x49d8c0bc(EditText editText, String str, SeekBar seekBar, View view, boolean z) {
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
            Toast.makeText(getApplicationContext(), R.string.toast_range_30_to_60, 0).show();
        }
        if (i > 60) {
            seekBar.setProgress(30);
            editText.setText((seekBar.getProgress() + 30) + str);
            Toast.makeText(getApplicationContext(), R.string.toast_range_30_to_60, 0).show();
        }
    }

    /* JADX INFO: renamed from: lambda$updateTextSetup$15$com-ddinform-advers-activities-settings-SetupBinar10Activity, reason: not valid java name */
    /* synthetic */ void m441xde17305b(EditText editText, String str, SeekBar seekBar, View view, boolean z) {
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
            Toast.makeText(getApplicationContext(), R.string.toast_range_70_to_194, 0).show();
        }
        if (i > 194) {
            seekBar.setProgress(124);
            editText.setText((seekBar.getProgress() + 70) + str);
            Toast.makeText(getApplicationContext(), R.string.toast_range_70_to_194, 0).show();
        }
    }

    /* JADX INFO: renamed from: lambda$updateTextSetup$16$com-ddinform-advers-activities-settings-SetupBinar10Activity, reason: not valid java name */
    /* synthetic */ void m442x72559ffa(EditText editText, String str, SeekBar seekBar, View view, boolean z) {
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
            Toast.makeText(getApplicationContext(), R.string.toast_range_70_to_194, 0).show();
        }
        if (i > 194) {
            seekBar.setProgress(124);
            editText.setText((seekBar.getProgress() + 70) + str);
            Toast.makeText(getApplicationContext(), R.string.toast_range_70_to_194, 0).show();
        }
    }

    /* JADX INFO: renamed from: lambda$updateTextSetup$17$com-ddinform-advers-activities-settings-SetupBinar10Activity, reason: not valid java name */
    /* synthetic */ void m443x6940f99(EditText editText, String str, SeekBar seekBar, View view, boolean z) {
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
            Toast.makeText(getApplicationContext(), R.string.toast_range_90_to_140, 0).show();
        }
        if (i > 140) {
            seekBar.setProgress(50);
            editText.setText((seekBar.getProgress() + 90) + str);
            Toast.makeText(getApplicationContext(), R.string.toast_range_90_to_140, 0).show();
        }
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

    public void onClickCheckUpdate(View view) {
        Intent intent = new Intent(this, (Class<?>) CheckUpdateActivity.class);
        intent.putExtra(Intents.INTENT_TYPE_DEVICE, this.typeDevice);
        intent.putExtra("VERSION_PANEL", this.versionPanel);
        intent.putExtra("VERSION_HEATER", this.versionHeater);
        startActivity(intent);
    }

    public void setInfiniteScreenMode(boolean z) {
        if (z) {
            getWindow().addFlags(128);
        }
    }
}

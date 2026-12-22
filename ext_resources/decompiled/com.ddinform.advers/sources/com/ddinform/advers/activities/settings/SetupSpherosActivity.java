package com.ddinform.advers.activities.settings;

import android.content.BroadcastReceiver;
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
import com.budiyev.android.codescanner.BarcodeUtils;
import com.ddinform.advers.Control;
import com.ddinform.advers.R;
import com.ddinform.advers.activities.update.ble.CheckUpdateActivity;
import com.ddinform.advers.utils.domain.Intents;
import com.ddinform.advers.utils.domain.Preferences;
import com.ddinform.advers.utils.extensions.StatusBarUtils;
import java.util.Timer;
import java.util.TimerTask;

/* JADX INFO: loaded from: classes.dex */
public class SetupSpherosActivity extends AppCompatActivity {
    public static final String BROADCAST_ACTION = "com.ddinform.advers.activities.settings.SetupSpherosActivity";
    private static final String TAG = "SetupSpherosActivity";
    public static boolean isAction;
    BroadcastReceiver br;
    boolean isInfiniteScreenPressed;
    int typeDevice;

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }
        StatusBarUtils.setupTransparentStatusBar(this);
        setRequestedOrientation(1);
        setContentView(R.layout.activity_setup_spheros);
        boolean z = getSharedPreferences("user", 0).getBoolean("STATE_INFINITE_SCREEN_PRESSED", false);
        this.isInfiniteScreenPressed = z;
        setInfiniteScreenMode(z);
        intentToSetup(getIntent());
        updateTextSetup();
        EditText editText = (EditText) findViewById(R.id.edit_setupDeviceName);
        if (editText != null) {
            editText.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.ddinform.advers.activities.settings.SetupSpherosActivity$$ExternalSyntheticLambda13
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view, boolean z2) {
                    this.f$0.m526x4a8847da(view, z2);
                }
            });
        }
    }

    /* JADX INFO: renamed from: lambda$onCreate$0$com-ddinform-advers-activities-settings-SetupSpherosActivity, reason: not valid java name */
    /* synthetic */ void m526x4a8847da(View view, boolean z) {
        if (z) {
            final ScrollView scrollView = (ScrollView) findViewById(R.id.setup_scrollView);
            final int[] iArr = {10};
            final Timer timer = new Timer();
            timer.schedule(new TimerTask() { // from class: com.ddinform.advers.activities.settings.SetupSpherosActivity.1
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
        int i5;
        int i6;
        Switch r3;
        int minute;
        try {
            Intent intent = new Intent();
            Switch r1 = (Switch) findViewById(R.id.switch_setupSystemCelsius);
            int i7 = 1;
            boolean zIsChecked = r1 != null ? r1.isChecked() : true;
            Switch r4 = (Switch) findViewById(R.id.switch_setupWorkUnlimited);
            if (r4 != null) {
                if (r4.isChecked()) {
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
            Switch r5 = (Switch) findViewById(R.id.switch_setupWarmUp);
            if (r5 != null) {
                i = r5.isChecked() ? 3 : 0;
            } else {
                i = -1;
            }
            intent.putExtra(Intents.INTENT_WARM_UP_MODE, i);
            SeekBar seekBar = (SeekBar) findViewById(R.id.seek_setupWarmUpTempSetpoint);
            if (seekBar == null) {
                progress = -1;
            } else if (zIsChecked) {
                progress = seekBar.getProgress() + 20;
            } else {
                progress = seekBar.getProgress() + 70;
            }
            intent.putExtra(Intents.INTENT_WARM_UP_SETPOINT, progress);
            SeekBar seekBar2 = (SeekBar) findViewById(R.id.seek_setupPreheaterTempSetpoint);
            if (seekBar2 == null) {
                progress2 = -1;
            } else if (zIsChecked) {
                progress2 = seekBar2.getProgress() + 20;
            } else {
                progress2 = seekBar2.getProgress() + 70;
            }
            intent.putExtra(Intents.INTENT_PREHEATER_SETPOINT, progress2);
            Switch r6 = (Switch) findViewById(R.id.switch_setupPumpInStandby);
            if (r6 != null) {
                i2 = r6.isChecked() ? 1 : 0;
            } else {
                i2 = -1;
            }
            intent.putExtra(Intents.INTENT_PUMP_IN_STANDBY, i2);
            Switch r7 = (Switch) findViewById(R.id.switch_setupPumpOnEngine);
            if (r7 != null) {
                i3 = r7.isChecked() ? 1 : 0;
            } else {
                i3 = -1;
            }
            intent.putExtra(Intents.INTENT_PUMP_ON_ENGINE, i3);
            Switch r8 = (Switch) findViewById(R.id.switch_setupTurnOnFurnace);
            if (r8 != null) {
                i4 = r8.isChecked() ? 1 : 0;
            } else {
                i4 = -1;
            }
            intent.putExtra(Intents.INTENT_FURNACE_ON, i4);
            SeekBar seekBar3 = (SeekBar) findViewById(R.id.seek_setupFurnaceTempSetpoint);
            if (seekBar3 == null) {
                progress3 = -1;
            } else if (zIsChecked) {
                progress3 = seekBar3.getProgress() + 30;
            } else {
                progress3 = seekBar3.getProgress() + 90;
            }
            intent.putExtra(Intents.INTENT_FURNACE_SETPOINT, progress3);
            Switch r9 = (Switch) findViewById(R.id.switch_setupExternalOperating);
            if (r9 != null) {
                i5 = r9.isChecked() ? 1 : 0;
            } else {
                i5 = -1;
            }
            intent.putExtra(Intents.INTENT_SIGNALING_ON, i5);
            if (findViewById(R.id.view_setupEngineInput).getVisibility() != 0 || (r3 = (Switch) findViewById(R.id.switch_setupEngineInput)) == null) {
                i6 = -1;
            } else {
                i6 = r3.isChecked() ? 1 : 0;
            }
            intent.putExtra(Intents.INTENT_ENGINE_ON, i6);
            if (zIsChecked) {
                intent.putExtra(Intents.INTENT_CELSIUS, 1);
            } else {
                intent.putExtra(Intents.INTENT_CELSIUS, 0);
            }
            Switch r2 = (Switch) findViewById(R.id.switch_setupSystem12Hour);
            if (r2 == null) {
                i7 = -1;
            } else if (!r2.isChecked()) {
                i7 = 0;
            }
            intent.putExtra(Intents.INTENT_12_HOUR_FORMAT, i7);
            String string = "";
            EditText editText = (EditText) findViewById(R.id.edit_setupDeviceName);
            if (editText != null) {
                string = editText.getText().toString();
            }
            intent.putExtra("NAME_DEVICE", string);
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
            boolean z = extras.getInt(Intents.INTENT_CELSIUS, -1) != 0;
            int i = extras.getInt(Intents.INTENT_WORK_TIME, 120);
            Switch r6 = (Switch) findViewById(R.id.switch_setupWorkUnlimited);
            if (r6 != null) {
                r6.setChecked(i == 65535);
                r6.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.ddinform.advers.activities.settings.SetupSpherosActivity$$ExternalSyntheticLambda0
                    @Override // android.widget.CompoundButton.OnCheckedChangeListener
                    public final void onCheckedChanged(CompoundButton compoundButton, boolean z2) {
                        this.f$0.m523xeaa66ce8(compoundButton, z2);
                    }
                });
                r6.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.settings.SetupSpherosActivity$$ExternalSyntheticLambda5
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
                timePicker.setOnTimeChangedListener(new TimePicker.OnTimeChangedListener() { // from class: com.ddinform.advers.activities.settings.SetupSpherosActivity$$ExternalSyntheticLambda6
                    @Override // android.widget.TimePicker.OnTimeChangedListener
                    public final void onTimeChanged(TimePicker timePicker2, int i2, int i3) {
                        SetupSpherosActivity.lambda$intentToSetup$3(timePicker2, i2, i3);
                    }
                });
            }
            int i2 = extras.getInt(Intents.INTENT_WARM_UP_MODE, 0);
            Switch r7 = (Switch) findViewById(R.id.switch_setupWarmUp);
            if (r7 != null) {
                r7.setChecked(i2 == 3);
                r7.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.ddinform.advers.activities.settings.SetupSpherosActivity$$ExternalSyntheticLambda7
                    @Override // android.widget.CompoundButton.OnCheckedChangeListener
                    public final void onCheckedChanged(CompoundButton compoundButton, boolean z2) {
                        compoundButton.isPressed();
                    }
                });
                r7.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.settings.SetupSpherosActivity$$ExternalSyntheticLambda8
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        Control.isSettingsChanged = true;
                    }
                });
            }
            int i3 = extras.getInt(Intents.INTENT_WARM_UP_SETPOINT, 88);
            SeekBar seekBar = (SeekBar) findViewById(R.id.seek_setupWarmUpTempSetpoint);
            if (seekBar != null) {
                if (z) {
                    seekBar.setProgress(i3 - 20);
                } else {
                    seekBar.setProgress(i3 - 70);
                }
                seekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { // from class: com.ddinform.advers.activities.settings.SetupSpherosActivity.2
                    @Override // android.widget.SeekBar.OnSeekBarChangeListener
                    public void onStartTrackingTouch(SeekBar seekBar2) {
                    }

                    @Override // android.widget.SeekBar.OnSeekBarChangeListener
                    public void onStopTrackingTouch(SeekBar seekBar2) {
                    }

                    @Override // android.widget.SeekBar.OnSeekBarChangeListener
                    public void onProgressChanged(SeekBar seekBar2, int i4, boolean z2) {
                        SetupSpherosActivity.this.updateTextSetup();
                        Control.isSettingsChanged = true;
                    }
                });
            }
            int i4 = extras.getInt(Intents.INTENT_PREHEATER_SETPOINT, 88);
            SeekBar seekBar2 = (SeekBar) findViewById(R.id.seek_setupPreheaterTempSetpoint);
            if (seekBar2 != null) {
                if (z) {
                    seekBar2.setProgress(i4 - 20);
                } else {
                    seekBar2.setProgress(i4 - 70);
                }
                seekBar2.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { // from class: com.ddinform.advers.activities.settings.SetupSpherosActivity.3
                    @Override // android.widget.SeekBar.OnSeekBarChangeListener
                    public void onStartTrackingTouch(SeekBar seekBar3) {
                    }

                    @Override // android.widget.SeekBar.OnSeekBarChangeListener
                    public void onStopTrackingTouch(SeekBar seekBar3) {
                    }

                    @Override // android.widget.SeekBar.OnSeekBarChangeListener
                    public void onProgressChanged(SeekBar seekBar3, int i5, boolean z2) {
                        SetupSpherosActivity.this.updateTextSetup();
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
            int i7 = extras.getInt(Intents.INTENT_FURNACE_ON, 1);
            Switch r10 = (Switch) findViewById(R.id.switch_setupTurnOnFurnace);
            if (r10 != null) {
                r10.setChecked(i7 == 1);
            }
            int i8 = extras.getInt(Intents.INTENT_FURNACE_SETPOINT, 40);
            SeekBar seekBar3 = (SeekBar) findViewById(R.id.seek_setupFurnaceTempSetpoint);
            if (seekBar3 != null) {
                if (z) {
                    seekBar3.setProgress(i8 - 30);
                } else {
                    seekBar3.setProgress(i8 - 90);
                }
                seekBar3.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { // from class: com.ddinform.advers.activities.settings.SetupSpherosActivity.4
                    @Override // android.widget.SeekBar.OnSeekBarChangeListener
                    public void onStartTrackingTouch(SeekBar seekBar4) {
                    }

                    @Override // android.widget.SeekBar.OnSeekBarChangeListener
                    public void onStopTrackingTouch(SeekBar seekBar4) {
                    }

                    @Override // android.widget.SeekBar.OnSeekBarChangeListener
                    public void onProgressChanged(SeekBar seekBar4, int i9, boolean z2) {
                        SetupSpherosActivity.this.updateTextSetup();
                        Control.isSettingsChanged = true;
                    }
                });
            }
            int i9 = extras.getInt(Intents.INTENT_SIGNALING_ON, 1);
            Switch r11 = (Switch) findViewById(R.id.switch_setupExternalOperating);
            if (r11 != null) {
                r11.setChecked(i9 == 1);
            }
            int i10 = extras.getInt(Intents.INTENT_ENGINE_ON, -1);
            View viewFindViewById = findViewById(R.id.view_setupEngineInput);
            if (i10 != -1) {
                if (viewFindViewById != null) {
                    viewFindViewById.setVisibility(0);
                }
                Switch r2 = (Switch) findViewById(R.id.switch_setupEngineInput);
                if (r2 != null) {
                    r2.setChecked(i10 == 1);
                }
            } else if (viewFindViewById != null) {
                viewFindViewById.setVisibility(8);
            }
            final Switch r3 = (Switch) findViewById(R.id.switch_setupSystemCelsius);
            final Switch r5 = (Switch) findViewById(R.id.switch_setupSystemFahrenheit);
            if (r3 != null) {
                r3.setChecked(z);
                r3.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.ddinform.advers.activities.settings.SetupSpherosActivity$$ExternalSyntheticLambda9
                    @Override // android.widget.CompoundButton.OnCheckedChangeListener
                    public final void onCheckedChanged(CompoundButton compoundButton, boolean z2) {
                        this.f$0.m524xcfde9b03(r5, compoundButton, z2);
                    }
                });
                r3.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.settings.SetupSpherosActivity$$ExternalSyntheticLambda10
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        Control.isSettingsChanged = true;
                    }
                });
            }
            if (r5 != null) {
                r5.setChecked(!z);
                r5.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.ddinform.advers.activities.settings.SetupSpherosActivity$$ExternalSyntheticLambda11
                    @Override // android.widget.CompoundButton.OnCheckedChangeListener
                    public final void onCheckedChanged(CompoundButton compoundButton, boolean z2) {
                        this.f$0.m525xf85b7a41(r3, compoundButton, z2);
                    }
                });
                r5.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.settings.SetupSpherosActivity$$ExternalSyntheticLambda12
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        Control.isSettingsChanged = true;
                    }
                });
            }
            int i11 = extras.getInt(Intents.INTENT_12_HOUR_FORMAT, 0);
            Switch r4 = (Switch) findViewById(R.id.switch_setupSystem12Hour);
            if (r4 != null) {
                r4.setChecked(i11 == 1);
            }
            String string = extras.getString("NAME_DEVICE", "Spheros");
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
            extras.getString("VERSION_HEATER", "-.-.-.-");
            if (textView2 != null) {
                textView2.setText(Control.globalVersionHeater);
            }
            TextView textView3 = (TextView) findViewById(R.id.text_setupInfoPanelSv);
            extras.getString("VERSION_PANEL", "-.-.-.-");
            if (textView3 != null) {
                textView3.setText(Control.globalVersionPanel);
            }
            TextView textView4 = (TextView) findViewById(R.id.text_setupInfoModemSv);
            extras.getString(Intents.INTENT_VERSION_MODEM, "-.-.-.-");
            if (textView4 != null) {
                textView4.setText(Control.globalVersionModem);
            }
            viewWorkTime();
        } catch (Exception e) {
            e.printStackTrace();
            Log.e(TAG, "intentToSetup, exception: " + e);
        }
    }

    /* JADX INFO: renamed from: lambda$intentToSetup$1$com-ddinform-advers-activities-settings-SetupSpherosActivity, reason: not valid java name */
    /* synthetic */ void m523xeaa66ce8(CompoundButton compoundButton, boolean z) {
        viewWorkTime();
    }

    static /* synthetic */ void lambda$intentToSetup$3(TimePicker timePicker, int i, int i2) {
        if ((i * 60) + i2 < 10) {
            timePicker.setMinute(10);
        }
        Control.isSettingsChanged = true;
    }

    /* JADX INFO: renamed from: lambda$intentToSetup$6$com-ddinform-advers-activities-settings-SetupSpherosActivity, reason: not valid java name */
    /* synthetic */ void m524xcfde9b03(Switch r1, CompoundButton compoundButton, boolean z) {
        if (compoundButton.isPressed()) {
            if (r1 != null) {
                r1.setChecked(!z);
            }
            changeUnit();
            updateTextSetup();
        }
    }

    /* JADX INFO: renamed from: lambda$intentToSetup$8$com-ddinform-advers-activities-settings-SetupSpherosActivity, reason: not valid java name */
    /* synthetic */ void m525xf85b7a41(Switch r1, CompoundButton compoundButton, boolean z) {
        if (compoundButton.isPressed()) {
            if (r1 != null) {
                r1.setChecked(!z);
            }
            changeUnit();
            updateTextSetup();
        }
    }

    public static Intent preferencesToIntent(SharedPreferences sharedPreferences) {
        try {
            Intent intent = new Intent();
            if (sharedPreferences.getInt(Preferences.KEY_WORK_TIME_UNLIMITED, 0) != 1) {
                sharedPreferences.getInt(Preferences.KEY_WORK_TIME_HOURS, 0);
                sharedPreferences.getInt(Preferences.KEY_WORK_TIME_MINUTES, 0);
                intent.putExtra(Intents.INTENT_WORK_TIME, Control.workTime);
            } else {
                intent.putExtra(Intents.INTENT_WORK_TIME, 65535);
            }
            intent.putExtra(Intents.INTENT_WARM_UP_MODE, sharedPreferences.getInt(Preferences.KEY_WARM_UP, 0) == 1 ? 3 : 0);
            intent.putExtra(Intents.INTENT_WARM_UP_SETPOINT, sharedPreferences.getInt(Preferences.KEY_WARM_UP_SETPOINT, 88));
            intent.putExtra(Intents.INTENT_PREHEATER_SETPOINT, sharedPreferences.getInt(Preferences.KEY_PREHEATER_TEMP_SETPOINT, 88));
            intent.putExtra(Intents.INTENT_PUMP_IN_STANDBY, sharedPreferences.getInt(Preferences.KEY_PUMP_IN_STANDBY, 0) == 1 ? 1 : 0);
            intent.putExtra(Intents.INTENT_PUMP_ON_ENGINE, sharedPreferences.getInt(Preferences.KEY_PUMP_ON_ENGINE, 0) == 1 ? 1 : 0);
            intent.putExtra(Intents.INTENT_FURNACE_ON, sharedPreferences.getInt(Preferences.KEY_TURN_ON_FURNACE, 0) == 1 ? 1 : 0);
            intent.putExtra(Intents.INTENT_FURNACE_SETPOINT, sharedPreferences.getInt(Preferences.KEY_FURNACE_TEMP_SETPOINT, 40));
            intent.putExtra(Intents.INTENT_SIGNALING_ON, sharedPreferences.getInt(Preferences.KEY_EXTERNAL_OPERATING, 0) == 1 ? 1 : 0);
            intent.putExtra("engine_on", sharedPreferences.getInt(Preferences.KEY_ENGINE_INPUT, -1));
            intent.putExtra(Intents.INTENT_CELSIUS, sharedPreferences.getInt(Preferences.KEY_CELSIUS, 1) == 1 ? 1 : 0);
            intent.putExtra(Intents.INTENT_12_HOUR_FORMAT, sharedPreferences.getInt(Preferences.KEY_12_HOUR_FORMAT, 0) == 1 ? 1 : 0);
            intent.putExtra("VERSION_HEATER", sharedPreferences.getString(Preferences.KEY_INFO_HEATER_SV, Control.globalVersionHeater));
            intent.putExtra("VERSION_PANEL", sharedPreferences.getString(Preferences.KEY_WORK_BY_PANEL, Control.globalVersionPanel));
            intent.putExtra("version_modem", sharedPreferences.getString(Preferences.KEY_INFO_MODEM_SV, Control.globalVersionModem));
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
        Switch r4 = (Switch) findViewById(R.id.switch_setupSystemCelsius);
        if (r4 == null || seekBar == null || seekBar2 == null || editText == null || editText2 == null) {
            return;
        }
        if (r4.isChecked()) {
            final String string = getString(R.string.celsiusTemperature);
            InputFilter[] inputFilterArr = {new InputFilter.LengthFilter(4)};
            editText.setFilters(inputFilterArr);
            editText.setText((seekBar.getProgress() + 80) + string);
            editText.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.ddinform.advers.activities.settings.SetupSpherosActivity$$ExternalSyntheticLambda1
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view, boolean z) {
                    this.f$0.m527x9ce87525(editText, string, seekBar, view, z);
                }
            });
            editText2.setFilters(inputFilterArr);
            editText2.setText((seekBar2.getProgress() + 20) + string);
            editText2.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.ddinform.advers.activities.settings.SetupSpherosActivity$$ExternalSyntheticLambda2
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view, boolean z) {
                    this.f$0.m528x3126e4c4(editText2, string, seekBar2, view, z);
                }
            });
            return;
        }
        final String string2 = getString(R.string.fahrenheitTemperature);
        InputFilter[] inputFilterArr2 = {new InputFilter.LengthFilter(5)};
        editText.setFilters(inputFilterArr2);
        editText.setText((seekBar.getProgress() + BarcodeUtils.ROTATION_180) + string2);
        editText.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.ddinform.advers.activities.settings.SetupSpherosActivity$$ExternalSyntheticLambda3
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                this.f$0.m529xc5655463(editText, string2, seekBar, view, z);
            }
        });
        editText2.setFilters(inputFilterArr2);
        editText2.setText((seekBar2.getProgress() + 70) + string2);
        editText2.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.ddinform.advers.activities.settings.SetupSpherosActivity$$ExternalSyntheticLambda4
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                this.f$0.m530x59a3c402(editText2, string2, seekBar2, view, z);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$updateTextSetup$10$com-ddinform-advers-activities-settings-SetupSpherosActivity, reason: not valid java name */
    /* synthetic */ void m527x9ce87525(EditText editText, String str, SeekBar seekBar, View view, boolean z) {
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
            Toast.makeText(getApplicationContext(), R.string.toast_range_80_to_95, 0).show();
        }
        if (i > 95) {
            seekBar.setProgress(15);
            editText.setText((seekBar.getProgress() + 80) + str);
            Toast.makeText(getApplicationContext(), R.string.toast_range_80_to_95, 0).show();
        }
    }

    /* JADX INFO: renamed from: lambda$updateTextSetup$11$com-ddinform-advers-activities-settings-SetupSpherosActivity, reason: not valid java name */
    /* synthetic */ void m528x3126e4c4(EditText editText, String str, SeekBar seekBar, View view, boolean z) {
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
            Toast.makeText(getApplicationContext(), R.string.toast_range_20_to_95, 0).show();
        }
        if (i > 95) {
            seekBar.setProgress(75);
            editText.setText((seekBar.getProgress() + 20) + str);
            Toast.makeText(getApplicationContext(), R.string.toast_range_20_to_95, 0).show();
        }
    }

    /* JADX INFO: renamed from: lambda$updateTextSetup$12$com-ddinform-advers-activities-settings-SetupSpherosActivity, reason: not valid java name */
    /* synthetic */ void m529xc5655463(EditText editText, String str, SeekBar seekBar, View view, boolean z) {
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
            Toast.makeText(getApplicationContext(), R.string.toast_range_180_to_200, 0).show();
        }
        if (i > 200) {
            seekBar.setProgress(20);
            editText.setText((seekBar.getProgress() + BarcodeUtils.ROTATION_180) + str);
            Toast.makeText(getApplicationContext(), R.string.toast_range_180_to_200, 0).show();
        }
    }

    /* JADX INFO: renamed from: lambda$updateTextSetup$13$com-ddinform-advers-activities-settings-SetupSpherosActivity, reason: not valid java name */
    /* synthetic */ void m530x59a3c402(EditText editText, String str, SeekBar seekBar, View view, boolean z) {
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
            Toast.makeText(getApplicationContext(), R.string.toast_range_70_to_200, 0).show();
        }
        if (i > 200) {
            seekBar.setProgress(130);
            editText.setText((seekBar.getProgress() + 70) + str);
            Toast.makeText(getApplicationContext(), R.string.toast_range_70_to_200, 0).show();
        }
    }

    private void changeUnit() {
        SeekBar seekBar = (SeekBar) findViewById(R.id.seek_setupWarmUpTempSetpoint);
        SeekBar seekBar2 = (SeekBar) findViewById(R.id.seek_setupPreheaterTempSetpoint);
        Switch r2 = (Switch) findViewById(R.id.switch_setupSystemCelsius);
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

    public void onClickCheckUpdate(View view) {
        Intent intent = new Intent(this, (Class<?>) CheckUpdateActivity.class);
        intent.putExtra(Intents.INTENT_TYPE_DEVICE, this.typeDevice);
        startActivity(intent);
    }

    public void setInfiniteScreenMode(boolean z) {
        if (z) {
            getWindow().addFlags(128);
        }
    }
}

package com.ddinform.advers.activities.settings;

import android.content.BroadcastReceiver;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.ScrollView;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.TimePicker;
import androidx.appcompat.app.AppCompatActivity;
import com.ddinform.advers.Control;
import com.ddinform.advers.R;
import com.ddinform.advers.activities.update.ble.CheckUpdateActivity;
import com.ddinform.advers.utils.domain.Intents;
import com.ddinform.advers.utils.domain.Preferences;
import com.ddinform.advers.utils.extensions.StatusBarUtils;
import java.util.Timer;
import java.util.TimerTask;

/* JADX INFO: loaded from: classes.dex */
public class Setup14TCMiniActivity extends AppCompatActivity {
    public static final String BROADCAST_ACTION = "com.ddinform.advers.activities.settings.Setup14TCMiniActivity";
    private static final String TAG = "Setup14TCMiniActivity";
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
        setContentView(R.layout.activity_setup_14tcmini);
        boolean z = getSharedPreferences("user", 0).getBoolean("STATE_INFINITE_SCREEN_PRESSED", false);
        this.isInfiniteScreenPressed = z;
        setInfiniteScreenMode(z);
        intentToSetup(getIntent());
        EditText editText = (EditText) findViewById(R.id.edit_setupDeviceName);
        if (editText != null) {
            editText.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.ddinform.advers.activities.settings.Setup14TCMiniActivity$$ExternalSyntheticLambda0
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view, boolean z2) {
                    this.f$0.m374x3d14ba09(view, z2);
                }
            });
        }
    }

    /* JADX INFO: renamed from: lambda$onCreate$0$com-ddinform-advers-activities-settings-Setup14TCMiniActivity, reason: not valid java name */
    /* synthetic */ void m374x3d14ba09(View view, boolean z) {
        if (z) {
            final ScrollView scrollView = (ScrollView) findViewById(R.id.setup_scrollView);
            final int[] iArr = {10};
            final Timer timer = new Timer();
            timer.schedule(new TimerTask() { // from class: com.ddinform.advers.activities.settings.Setup14TCMiniActivity.1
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
        Control.onClickCloseSettings = false;
        isAction = true;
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

    public static byte[] preferencesToOldProtocolSetup(SharedPreferences sharedPreferences) {
        try {
            byte[] bArr = new byte[20];
            bArr[0] = 1;
            bArr[1] = 1;
            bArr[2] = 1;
            bArr[3] = (byte) sharedPreferences.getInt(Preferences.KEY_WORK_TIME_DAYS, 0);
            bArr[4] = (byte) sharedPreferences.getInt(Preferences.KEY_WORK_TIME_HOURS, 0);
            bArr[5] = (byte) sharedPreferences.getInt(Preferences.KEY_WORK_TIME_MINUTES, 0);
            if (sharedPreferences.getInt(Preferences.KEY_WORK_TIME_UNLIMITED, 0) == 1) {
                bArr[6] = 1;
            } else {
                bArr[6] = 0;
            }
            bArr[7] = (byte) sharedPreferences.getInt(Preferences.KEY_PREHEATER_TEMP_SETPOINT, 80);
            if (sharedPreferences.getInt(Preferences.KEY_ECO_MODE, 0) == 1) {
                bArr[8] = 1;
            } else {
                bArr[8] = 0;
            }
            if (sharedPreferences.getInt(Preferences.KEY_CELSIUS, 1) == 1) {
                bArr[9] = 1;
            } else {
                bArr[9] = 0;
            }
            if (sharedPreferences.getInt(Preferences.KEY_12_HOUR_FORMAT, 0) == 1) {
                bArr[10] = 1;
            } else {
                bArr[10] = 0;
            }
            bArr[11] = 0;
            bArr[12] = 0;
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
        editorEdit.putInt(Preferences.KEY_WORK_TIME_DAYS, iArr[3]);
        editorEdit.putInt(Preferences.KEY_WORK_TIME_HOURS, iArr[4]);
        editorEdit.putInt(Preferences.KEY_WORK_TIME_MINUTES, iArr[5]);
        editorEdit.putInt(Preferences.KEY_WORK_TIME_UNLIMITED, iArr[6] & 1);
        editorEdit.putInt(Preferences.KEY_PREHEATER_TEMP_SETPOINT, iArr[7]);
        editorEdit.putInt(Preferences.KEY_ECO_MODE, iArr[8] & 1);
        editorEdit.putInt(Preferences.KEY_12_HOUR_FORMAT, iArr[10] & 1);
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
            Intent intent = new Intent();
            Switch r1 = (Switch) findViewById(R.id.switch_setupSystemCelsius);
            int i = 1;
            boolean zIsChecked = r1 != null ? r1.isChecked() : true;
            Switch r3 = (Switch) findViewById(R.id.switch_setupWorkUnlimited);
            if (r3 != null) {
                if (r3.isChecked()) {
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
            if (zIsChecked) {
                intent.putExtra(Intents.INTENT_CELSIUS, 1);
            } else {
                intent.putExtra(Intents.INTENT_CELSIUS, 0);
            }
            Switch r2 = (Switch) findViewById(R.id.switch_setupSystem12Hour);
            if (r2 == null) {
                i = -1;
            } else if (!r2.isChecked()) {
                i = 0;
            }
            intent.putExtra(Intents.INTENT_12_HOUR_FORMAT, i);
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
            Switch r5 = (Switch) findViewById(R.id.switch_setupWorkUnlimited);
            if (r5 != null) {
                r5.setChecked(i == 65535);
                r5.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.ddinform.advers.activities.settings.Setup14TCMiniActivity$$ExternalSyntheticLambda1
                    @Override // android.widget.CompoundButton.OnCheckedChangeListener
                    public final void onCheckedChanged(CompoundButton compoundButton, boolean z2) {
                        this.f$0.m373xa0bb36bb(compoundButton, z2);
                    }
                });
                r5.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.settings.Setup14TCMiniActivity$$ExternalSyntheticLambda2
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
                timePicker.setOnTimeChangedListener(new TimePicker.OnTimeChangedListener() { // from class: com.ddinform.advers.activities.settings.Setup14TCMiniActivity$$ExternalSyntheticLambda3
                    @Override // android.widget.TimePicker.OnTimeChangedListener
                    public final void onTimeChanged(TimePicker timePicker2, int i2, int i3) {
                        Setup14TCMiniActivity.lambda$intentToSetup$3(timePicker2, i2, i3);
                    }
                });
            }
            final Switch r4 = (Switch) findViewById(R.id.switch_setupSystemCelsius);
            final Switch r6 = (Switch) findViewById(R.id.switch_setupSystemFahrenheit);
            if (r4 != null) {
                r4.setChecked(z);
                r4.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.ddinform.advers.activities.settings.Setup14TCMiniActivity$$ExternalSyntheticLambda4
                    @Override // android.widget.CompoundButton.OnCheckedChangeListener
                    public final void onCheckedChanged(CompoundButton compoundButton, boolean z2) {
                        Setup14TCMiniActivity.lambda$intentToSetup$4(r6, compoundButton, z2);
                    }
                });
                r4.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.settings.Setup14TCMiniActivity$$ExternalSyntheticLambda5
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        Control.isSettingsChanged = true;
                    }
                });
            }
            if (r6 != null) {
                r6.setChecked(!z);
                r6.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.ddinform.advers.activities.settings.Setup14TCMiniActivity$$ExternalSyntheticLambda6
                    @Override // android.widget.CompoundButton.OnCheckedChangeListener
                    public final void onCheckedChanged(CompoundButton compoundButton, boolean z2) {
                        Setup14TCMiniActivity.lambda$intentToSetup$6(r4, compoundButton, z2);
                    }
                });
                r6.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.settings.Setup14TCMiniActivity$$ExternalSyntheticLambda7
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        Control.isSettingsChanged = true;
                    }
                });
            }
            int i2 = extras.getInt(Intents.INTENT_12_HOUR_FORMAT, 0);
            Switch r7 = (Switch) findViewById(R.id.switch_setupSystem12Hour);
            if (r7 != null) {
                r7.setChecked(i2 == 1);
            }
            String string = extras.getString("NAME_DEVICE", "14TC-Mini");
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

    /* JADX INFO: renamed from: lambda$intentToSetup$1$com-ddinform-advers-activities-settings-Setup14TCMiniActivity, reason: not valid java name */
    /* synthetic */ void m373xa0bb36bb(CompoundButton compoundButton, boolean z) {
        viewWorkTime();
    }

    static /* synthetic */ void lambda$intentToSetup$3(TimePicker timePicker, int i, int i2) {
        if ((i * 60) + i2 < 10) {
            timePicker.setMinute(10);
        }
        Control.isSettingsChanged = true;
    }

    static /* synthetic */ void lambda$intentToSetup$4(Switch r0, CompoundButton compoundButton, boolean z) {
        if (!compoundButton.isPressed() || r0 == null) {
            return;
        }
        r0.setChecked(!z);
    }

    static /* synthetic */ void lambda$intentToSetup$6(Switch r0, CompoundButton compoundButton, boolean z) {
        if (!compoundButton.isPressed() || r0 == null) {
            return;
        }
        r0.setChecked(!z);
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
            intent.putExtra(Intents.INTENT_ECO_MODE, sharedPreferences.getInt(Preferences.KEY_ECO_MODE, 0) == 1 ? 1 : 0);
            intent.putExtra(Intents.INTENT_PREHEATER_SETPOINT, sharedPreferences.getInt(Preferences.KEY_PREHEATER_TEMP_SETPOINT, 80));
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
            int i2 = bundle.getInt(Intents.INTENT_ECO_MODE, -1);
            if (i2 != -1) {
                editorEdit.putInt(Preferences.KEY_ECO_MODE, i2 & 1);
                z = true;
            }
            int i3 = bundle.getInt(Intents.INTENT_PREHEATER_SETPOINT, -1);
            if (i3 != -1) {
                editorEdit.putInt(Preferences.KEY_PREHEATER_TEMP_SETPOINT, i3);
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

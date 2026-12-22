package com.ddinform.advers.activities.timers;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.CompoundButton;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.TimePicker;
import android.widget.Toast;
import android.widget.ToggleButton;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.ddinform.advers.Control;
import com.ddinform.advers.MainActivity;
import com.ddinform.advers.R;
import com.ddinform.advers.dialogs.modal.action.DialogExitTimers;
import com.ddinform.advers.utils.domain.Intents;
import com.ddinform.advers.utils.domain.Preferences;
import com.ddinform.advers.utils.extensions.StatusBarUtils;
import java.util.Calendar;

/* JADX INFO: loaded from: classes.dex */
public class TimersActivity extends AppCompatActivity {
    private static final String TAG = "TimersActivity";
    public static boolean isAction;
    BroadcastReceiver br;
    ImageButton btnDevices;
    ImageButton btnHome;
    ImageButton btnSettings;
    boolean isBLE;
    boolean isDragonflyModem;
    boolean isECO;
    LinearLayout layoutTimer1;
    LinearLayout layoutTimer2;
    LinearLayout layoutTimer3;
    LinearLayout linearDevicesTab;
    LinearLayout linearHomeTab;
    LinearLayout linearSettingsTab;
    TextView selectedOnceTimers;
    TextView selectedRepeatTimers;
    ImageView selectedTimerTypeIcon;
    TextView selectedTimerTypeText;
    TextView textDevicesTab;
    TextView textHomeTab;
    TextView textSettingsTab;
    TextView textTimer1WeekdayFriday;
    TextView textTimer1WeekdayMonday;
    TextView textTimer1WeekdaySaturday;
    TextView textTimer1WeekdaySunday;
    TextView textTimer1WeekdayThursday;
    TextView textTimer1WeekdayTuesday;
    TextView textTimer1WeekdayWednesday;
    TextView textTimer2WeekdayFriday;
    TextView textTimer2WeekdayMonday;
    TextView textTimer2WeekdaySaturday;
    TextView textTimer2WeekdaySunday;
    TextView textTimer2WeekdayThursday;
    TextView textTimer2WeekdayTuesday;
    TextView textTimer2WeekdayWednesday;
    TextView textTimer3WeekdayFriday;
    TextView textTimer3WeekdayMonday;
    TextView textTimer3WeekdaySaturday;
    TextView textTimer3WeekdaySunday;
    TextView textTimer3WeekdayThursday;
    TextView textTimer3WeekdayTuesday;
    TextView textTimer3WeekdayWednesday;
    TextView timeText;
    private Timer[] timer;
    int typeDevice;
    private int numberTimer = -1;
    boolean isInitialTimePicker1 = false;
    boolean isInitialTimePicker2 = false;
    boolean isInitialTimePicker3 = false;

    private class Timer {
        int days;
        int hour;
        boolean isOn;
        int minute;
        boolean unlimited;

        private Timer() {
            this.isOn = false;
            this.unlimited = false;
            this.days = 0;
            this.hour = 7;
            this.minute = 0;
        }
    }

    private void setTabState(boolean z) {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -1, 1.0f);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(0, -1, 1.0f);
        if (z) {
            this.selectedRepeatTimers.setLayoutParams(layoutParams);
            this.selectedRepeatTimers.setBackgroundResource(R.drawable.top_tab_selected);
            this.selectedRepeatTimers.setTextColor(getResources().getColor(R.color.white));
            this.selectedOnceTimers.setLayoutParams(layoutParams2);
            this.selectedOnceTimers.setBackground(null);
            this.selectedOnceTimers.setTextColor(getResources().getColor(R.color.new_text_color));
            return;
        }
        this.selectedRepeatTimers.setLayoutParams(layoutParams);
        this.selectedRepeatTimers.setBackground(null);
        this.selectedRepeatTimers.setTextColor(getResources().getColor(R.color.new_text_color));
        this.selectedOnceTimers.setLayoutParams(layoutParams2);
        this.selectedOnceTimers.setBackgroundResource(R.drawable.top_tab_selected);
        this.selectedOnceTimers.setTextColor(getResources().getColor(R.color.white));
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }
        StatusBarUtils.setupTransparentStatusBar(this);
        SharedPreferences sharedPreferences = getSharedPreferences("user", 0);
        this.isDragonflyModem = sharedPreferences.getBoolean(Preferences.KEY_MODEM_DRAGONFLY, false);
        this.isECO = sharedPreferences.getBoolean(Preferences.KEY_MODEM_ECO_DEVICE, false);
        this.isBLE = sharedPreferences.getBoolean(Preferences.KEY_BLE_DEVICE, false);
        this.layoutTimer1 = (LinearLayout) findViewById(R.id.layout_timer1);
        this.layoutTimer2 = (LinearLayout) findViewById(R.id.layout_timer2);
        this.layoutTimer3 = (LinearLayout) findViewById(R.id.layout_timer3);
        setRequestedOrientation(1);
        if (!this.isECO) {
            setContentView(R.layout.new_activity_timers);
            this.linearDevicesTab = (LinearLayout) findViewById(R.id.linear_layout_devices_tab);
            this.linearHomeTab = (LinearLayout) findViewById(R.id.linear_layout_btn_home);
            this.linearSettingsTab = (LinearLayout) findViewById(R.id.linear_layout_settings_tab);
            this.btnDevices = (ImageButton) findViewById(R.id.btn_devices_tab);
            this.btnHome = (ImageButton) findViewById(R.id.btn_home);
            this.btnSettings = (ImageButton) findViewById(R.id.btn_setup);
            this.textDevicesTab = (TextView) findViewById(R.id.text_btn_devices);
            this.textHomeTab = (TextView) findViewById(R.id.text_btn_home);
            this.textSettingsTab = (TextView) findViewById(R.id.text_btn_settings);
            this.textTimer1WeekdayMonday = (TextView) findViewById(R.id.text_timer1_weekdays_monday);
            this.textTimer1WeekdayTuesday = (TextView) findViewById(R.id.text_timer1_weekdays_tuesday);
            this.textTimer1WeekdayWednesday = (TextView) findViewById(R.id.text_timer1_weekdays_wednesday);
            this.textTimer1WeekdayThursday = (TextView) findViewById(R.id.text_timer1_weekdays_thursday);
            this.textTimer1WeekdayFriday = (TextView) findViewById(R.id.text_timer1_weekdays_friday);
            this.textTimer1WeekdaySaturday = (TextView) findViewById(R.id.text_timer1_weekdays_saturday);
            this.textTimer1WeekdaySunday = (TextView) findViewById(R.id.text_timer1_weekdays_sunday);
            this.textTimer2WeekdayMonday = (TextView) findViewById(R.id.text_timer2_weekdays_monday);
            this.textTimer2WeekdayTuesday = (TextView) findViewById(R.id.text_timer2_weekdays_tuesday);
            this.textTimer2WeekdayWednesday = (TextView) findViewById(R.id.text_timer2_weekdays_wednesday);
            this.textTimer2WeekdayThursday = (TextView) findViewById(R.id.text_timer2_weekdays_thursday);
            this.textTimer2WeekdayFriday = (TextView) findViewById(R.id.text_timer2_weekdays_friday);
            this.textTimer2WeekdaySaturday = (TextView) findViewById(R.id.text_timer2_weekdays_saturday);
            this.textTimer2WeekdaySunday = (TextView) findViewById(R.id.text_timer2_weekdays_sunday);
            this.textTimer3WeekdayMonday = (TextView) findViewById(R.id.text_timer3_weekdays_monday);
            this.textTimer3WeekdayTuesday = (TextView) findViewById(R.id.text_timer3_weekdays_tuesday);
            this.textTimer3WeekdayWednesday = (TextView) findViewById(R.id.text_timer3_weekdays_wednesday);
            this.textTimer3WeekdayThursday = (TextView) findViewById(R.id.text_timer3_weekdays_thursday);
            this.textTimer3WeekdayFriday = (TextView) findViewById(R.id.text_timer3_weekdays_friday);
            this.textTimer3WeekdaySaturday = (TextView) findViewById(R.id.text_timer3_weekdays_saturday);
            this.textTimer3WeekdaySunday = (TextView) findViewById(R.id.text_timer3_weekdays_sunday);
            this.selectedTimerTypeIcon = (ImageView) findViewById(R.id.selected_timer_type_icon);
            this.selectedTimerTypeText = (TextView) findViewById(R.id.selected_timer_type_text);
            this.selectedRepeatTimers = (TextView) findViewById(R.id.tab_timers_repeate);
            this.selectedOnceTimers = (TextView) findViewById(R.id.tab_timers_once);
            this.selectedRepeatTimers.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.timers.TimersActivity$$ExternalSyntheticLambda16
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f$0.m548x516cf0de(view);
                }
            });
            this.selectedOnceTimers.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.timers.TimersActivity$$ExternalSyntheticLambda17
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f$0.m549x6b886f7d(view);
                }
            });
        } else {
            setContentView(R.layout.activity_timers);
        }
        TimePicker timePicker = (TimePicker) findViewById(R.id.timePicker1);
        if (timePicker != null) {
            timePicker.setIs24HourView(true);
        }
        try {
            boolean z = getIntent().getExtras().getBoolean("STATE_CONTRAST_THEME", false);
            if (z) {
                setContrastView(z);
            }
        } catch (Exception e) {
            e.printStackTrace();
            Log.e(TAG, "state_contrast_theme, exception: " + e);
        }
        intentToTimers(getIntent());
        if (isDf4g() && this.timer != null) {
            DragonflyTimersSender.get().attach(this, screenData());
        }
        viewTime();
        updateViewTimers();
        this.btnHome = (ImageButton) findViewById(R.id.btn_home);
        setBroadcast();
    }

    /* JADX INFO: renamed from: lambda$onCreate$0$com-ddinform-advers-activities-timers-TimersActivity, reason: not valid java name */
    /* synthetic */ void m548x516cf0de(View view) {
        this.timer[0].unlimited = true;
        this.timer[1].unlimited = true;
        this.timer[2].unlimited = true;
        setTabState(true);
        int i = this.numberTimer;
        if (i >= 0) {
            this.timer[i].days = 0;
            ToggleButton toggleButton = (ToggleButton) findViewById(R.id.timer_btn_monday);
            ToggleButton toggleButton2 = (ToggleButton) findViewById(R.id.timer_btn_tuesday);
            ToggleButton toggleButton3 = (ToggleButton) findViewById(R.id.timer_btn_wednesday);
            ToggleButton toggleButton4 = (ToggleButton) findViewById(R.id.timer_btn_thursday);
            ToggleButton toggleButton5 = (ToggleButton) findViewById(R.id.timer_btn_friday);
            ToggleButton toggleButton6 = (ToggleButton) findViewById(R.id.timer_btn_saturday);
            ToggleButton toggleButton7 = (ToggleButton) findViewById(R.id.timer_btn_sunday);
            if (toggleButton.isChecked()) {
                this.timer[this.numberTimer].days |= 1;
            }
            if (toggleButton2.isChecked()) {
                this.timer[this.numberTimer].days |= 2;
            }
            if (toggleButton3.isChecked()) {
                this.timer[this.numberTimer].days |= 4;
            }
            if (toggleButton4.isChecked()) {
                this.timer[this.numberTimer].days |= 8;
            }
            if (toggleButton5.isChecked()) {
                this.timer[this.numberTimer].days |= 16;
            }
            if (toggleButton6.isChecked()) {
                this.timer[this.numberTimer].days |= 32;
            }
            if (toggleButton7.isChecked()) {
                this.timer[this.numberTimer].days |= 64;
            }
            TimePicker timePicker = (TimePicker) findViewById(R.id.timePicker1);
            this.timer[this.numberTimer].hour = timePicker.getHour();
            this.timer[this.numberTimer].minute = timePicker.getMinute();
            if (this.isDragonflyModem) {
                Log.i(TAG, "numberTimer: " + this.numberTimer);
                int i2 = this.numberTimer;
                if (i2 == 0) {
                    Control.dragonflyTimer1Monday = toggleButton.isChecked();
                    Control.dragonflyTimer1Tuesday = toggleButton2.isChecked();
                    Control.dragonflyTimer1Wednesday = toggleButton3.isChecked();
                    Control.dragonflyTimer1Thursday = toggleButton4.isChecked();
                    Control.dragonflyTimer1Friday = toggleButton5.isChecked();
                    Control.dragonflyTimer1Saturday = toggleButton6.isChecked();
                    Control.dragonflyTimer1Sunday = toggleButton7.isChecked();
                } else if (i2 == 1) {
                    Control.dragonflyTimer2Monday = toggleButton.isChecked();
                    Control.dragonflyTimer2Tuesday = toggleButton2.isChecked();
                    Control.dragonflyTimer2Wednesday = toggleButton3.isChecked();
                    Control.dragonflyTimer2Thursday = toggleButton4.isChecked();
                    Control.dragonflyTimer2Friday = toggleButton5.isChecked();
                    Control.dragonflyTimer2Saturday = toggleButton6.isChecked();
                    Control.dragonflyTimer2Sunday = toggleButton7.isChecked();
                } else if (i2 == 2) {
                    Control.dragonflyTimer3Monday = toggleButton.isChecked();
                    Control.dragonflyTimer3Tuesday = toggleButton2.isChecked();
                    Control.dragonflyTimer3Wednesday = toggleButton3.isChecked();
                    Control.dragonflyTimer3Thursday = toggleButton4.isChecked();
                    Control.dragonflyTimer3Friday = toggleButton5.isChecked();
                    Control.dragonflyTimer3Saturday = toggleButton6.isChecked();
                    Control.dragonflyTimer3Sunday = toggleButton7.isChecked();
                }
            }
            if (this.isECO) {
                Switch r13 = (Switch) findViewById(R.id.switch_setupWorkUnlimited);
                this.timer[0].unlimited = r13.isChecked();
                this.timer[1].unlimited = r13.isChecked();
                this.timer[2].unlimited = r13.isChecked();
            }
        }
        this.numberTimer = -1;
        updateViewTimers();
        Control.isTimersChanged = true;
        onTimersEdited();
    }

    /* JADX INFO: renamed from: lambda$onCreate$1$com-ddinform-advers-activities-timers-TimersActivity, reason: not valid java name */
    /* synthetic */ void m549x6b886f7d(View view) {
        this.timer[0].unlimited = false;
        this.timer[1].unlimited = false;
        this.timer[2].unlimited = false;
        setTabState(false);
        int i = this.numberTimer;
        if (i >= 0) {
            this.timer[i].days = 0;
            ToggleButton toggleButton = (ToggleButton) findViewById(R.id.timer_btn_monday);
            ToggleButton toggleButton2 = (ToggleButton) findViewById(R.id.timer_btn_tuesday);
            ToggleButton toggleButton3 = (ToggleButton) findViewById(R.id.timer_btn_wednesday);
            ToggleButton toggleButton4 = (ToggleButton) findViewById(R.id.timer_btn_thursday);
            ToggleButton toggleButton5 = (ToggleButton) findViewById(R.id.timer_btn_friday);
            ToggleButton toggleButton6 = (ToggleButton) findViewById(R.id.timer_btn_saturday);
            ToggleButton toggleButton7 = (ToggleButton) findViewById(R.id.timer_btn_sunday);
            if (toggleButton.isChecked()) {
                this.timer[this.numberTimer].days |= 1;
            }
            if (toggleButton2.isChecked()) {
                this.timer[this.numberTimer].days |= 2;
            }
            if (toggleButton3.isChecked()) {
                this.timer[this.numberTimer].days |= 4;
            }
            if (toggleButton4.isChecked()) {
                this.timer[this.numberTimer].days |= 8;
            }
            if (toggleButton5.isChecked()) {
                this.timer[this.numberTimer].days |= 16;
            }
            if (toggleButton6.isChecked()) {
                this.timer[this.numberTimer].days |= 32;
            }
            if (toggleButton7.isChecked()) {
                this.timer[this.numberTimer].days |= 64;
            }
            TimePicker timePicker = (TimePicker) findViewById(R.id.timePicker1);
            this.timer[this.numberTimer].hour = timePicker.getHour();
            this.timer[this.numberTimer].minute = timePicker.getMinute();
            if (this.isDragonflyModem) {
                Log.i(TAG, "numberTimer: " + this.numberTimer);
                int i2 = this.numberTimer;
                if (i2 == 0) {
                    Control.dragonflyTimer1Monday = toggleButton.isChecked();
                    Control.dragonflyTimer1Tuesday = toggleButton2.isChecked();
                    Control.dragonflyTimer1Wednesday = toggleButton3.isChecked();
                    Control.dragonflyTimer1Thursday = toggleButton4.isChecked();
                    Control.dragonflyTimer1Friday = toggleButton5.isChecked();
                    Control.dragonflyTimer1Saturday = toggleButton6.isChecked();
                    Control.dragonflyTimer1Sunday = toggleButton7.isChecked();
                } else if (i2 == 1) {
                    Control.dragonflyTimer2Monday = toggleButton.isChecked();
                    Control.dragonflyTimer2Tuesday = toggleButton2.isChecked();
                    Control.dragonflyTimer2Wednesday = toggleButton3.isChecked();
                    Control.dragonflyTimer2Thursday = toggleButton4.isChecked();
                    Control.dragonflyTimer2Friday = toggleButton5.isChecked();
                    Control.dragonflyTimer2Saturday = toggleButton6.isChecked();
                    Control.dragonflyTimer2Sunday = toggleButton7.isChecked();
                } else if (i2 == 2) {
                    Control.dragonflyTimer3Monday = toggleButton.isChecked();
                    Control.dragonflyTimer3Tuesday = toggleButton2.isChecked();
                    Control.dragonflyTimer3Wednesday = toggleButton3.isChecked();
                    Control.dragonflyTimer3Thursday = toggleButton4.isChecked();
                    Control.dragonflyTimer3Friday = toggleButton5.isChecked();
                    Control.dragonflyTimer3Saturday = toggleButton6.isChecked();
                    Control.dragonflyTimer3Sunday = toggleButton7.isChecked();
                }
            }
            if (this.isECO) {
                Switch r13 = (Switch) findViewById(R.id.switch_setupWorkUnlimited);
                this.timer[0].unlimited = r13.isChecked();
                this.timer[1].unlimited = r13.isChecked();
                this.timer[2].unlimited = r13.isChecked();
            }
        }
        this.numberTimer = -1;
        updateViewTimers();
        Control.isTimersChanged = true;
        onTimersEdited();
    }

    public void setBroadcast() {
        this.br = new BroadcastReceiver() { // from class: com.ddinform.advers.activities.timers.TimersActivity.1
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                Bundle extras = intent.getExtras();
                if (extras == null || !extras.getBoolean(Intents.INTENT_ACCEPT_EXIT_FROM_EDIT_TIMERS, false)) {
                    return;
                }
                TimersActivity.this.isInitialTimePicker1 = false;
                TimersActivity.this.isInitialTimePicker2 = false;
                TimersActivity.this.isInitialTimePicker3 = false;
                Control.isTimersChanged = false;
                TimersActivity.this.findViewById(R.id.linear_timers_picker).setVisibility(8);
                TimersActivity.this.findViewById(R.id.linear_timers_main).setVisibility(0);
                TimersActivity.this.btnHome.setClickable(true);
                if (!TimersActivity.this.isECO) {
                    TimersActivity.this.linearDevicesTab.setClickable(true);
                    TimersActivity.this.linearHomeTab.setClickable(true);
                    TimersActivity.this.linearSettingsTab.setClickable(true);
                    TimersActivity.this.btnDevices.setClickable(true);
                    TimersActivity.this.btnHome.setClickable(true);
                    TimersActivity.this.btnSettings.setClickable(true);
                    TimersActivity.this.textDevicesTab.setClickable(true);
                    TimersActivity.this.textHomeTab.setClickable(true);
                    TimersActivity.this.textSettingsTab.setClickable(true);
                }
                TimersActivity.this.numberTimer = -1;
                TimersActivity.this.dfEditorOpen(false);
            }
        };
        IntentFilter intentFilter = new IntentFilter(Intents.INTENT_HEATER_TIMERS_SCREEN);
        if (Build.VERSION.SDK_INT >= 34) {
            registerReceiver(this.br, intentFilter, 2);
        } else {
            registerReceiver(this.br, intentFilter);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity
    protected void onPostCreate(Bundle bundle) {
        super.onPostCreate(bundle);
    }

    public void onClickSave(View view) {
        dfFlushNow();
        finish();
    }

    public void onClickSettingsAndSave(View view) {
        dfFlushNow();
        Intent intentTimersToIntent = timersToIntent();
        if (intentTimersToIntent != null) {
            intentTimersToIntent.putExtra("view_setup", true);
            setResult(-1, intentTimersToIntent);
        }
        if (view != null) {
            ((InputMethodManager) getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
        finish();
    }

    public void onClickMainFromTimers(View view) {
        dfFlushNow();
        if (view != null) {
            ((InputMethodManager) getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
        Intent intent = new Intent(Intents.MAIN_BROADCAST_ACTION);
        intent.putExtra(Intents.INTENT_BOTTOM_NAV_MAIN, true);
        sendBroadcast(intent);
        Intent intent2 = new Intent(this, (Class<?>) MainActivity.class);
        intent2.setFlags(603979776);
        overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
        startActivity(intent2);
        finish();
    }

    public void onClickListFromTimers(View view) {
        dfFlushNow();
        if (view != null) {
            ((InputMethodManager) getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
        Intent intent = new Intent(Intents.MAIN_BROADCAST_ACTION);
        intent.putExtra(Intents.INTENT_BOTTOM_NAV_DEVICES, true);
        sendBroadcast(intent);
        Intent intent2 = new Intent(this, (Class<?>) MainActivity.class);
        intent2.setFlags(603979776);
        overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
        startActivity(intent2);
        finish();
    }

    public void onClickSettingsAndSaveFromTimers(View view) {
        dfFlushNow();
        if (view != null) {
            ((InputMethodManager) getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
        Intent intentTimersToIntent = timersToIntent();
        if (intentTimersToIntent != null) {
            if (this.isECO) {
                intentTimersToIntent.putExtra("view_setup", true);
                setResult(-1, intentTimersToIntent);
            } else {
                Intent intent = new Intent(Intents.MAIN_BROADCAST_ACTION);
                intent.putExtra(Intents.INTENT_SETUP_FROM_TIMERS, true);
                sendBroadcast(intent);
            }
        }
        finish();
    }

    public void saveTimersOnScreen() {
        TimersSaver.saveAndBroadcast(this, screenData(), this.isBLE);
    }

    private TimersSaver.TimerData[] screenData() {
        TimersSaver.TimerData[] timerDataArr = new TimersSaver.TimerData[3];
        for (int i = 0; i < 3; i++) {
            TimersSaver.TimerData timerData = new TimersSaver.TimerData();
            timerDataArr[i] = timerData;
            timerData.isOn = this.timer[i].isOn;
            timerDataArr[i].unlimited = this.timer[i].unlimited;
            timerDataArr[i].days = this.timer[i].days;
            timerDataArr[i].hour = this.timer[i].hour;
            timerDataArr[i].minute = this.timer[i].minute;
        }
        return timerDataArr;
    }

    private boolean isDf4g() {
        return this.isDragonflyModem && !Control.globalIsOnlineBle;
    }

    private void onTimersEdited() {
        if (isDf4g()) {
            TimersSaver.TimerData[] timerDataArrScreenData = screenData();
            TimersSaver.saveLocal(this, timerDataArrScreenData);
            DragonflyTimersSender.get().onUserChange(this, timerDataArrScreenData);
            return;
        }
        saveTimersOnScreen();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dfEditorOpen(boolean z) {
        if (isDf4g()) {
            DragonflyTimersSender.get().setEditorOpen(z);
        }
    }

    private void dfFlushNow() {
        if (this.isDragonflyModem) {
            DragonflyTimersSender.get().m537xfb40d1fa(this);
        }
    }

    public void onClickCancel(View view) {
        dfFlushNow();
        if (view != null) {
            ((InputMethodManager) getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
        runOnUiThread(new Runnable() { // from class: com.ddinform.advers.activities.timers.TimersActivity$$ExternalSyntheticLambda22
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m539xf81b29ae();
            }
        });
        finish();
    }

    /* JADX INFO: renamed from: lambda$onClickCancel$2$com-ddinform-advers-activities-timers-TimersActivity, reason: not valid java name */
    /* synthetic */ void m539xf81b29ae() {
        Toast.makeText(this, R.string.toast_settings_not_saved, 0).show();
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
        TextView textView = (TextView) findViewById(R.id.text_timer1_time);
        if (textView != null) {
            textView.setTextColor(i2);
        }
        TextView textView2 = (TextView) findViewById(R.id.text_timer2_time);
        if (textView2 != null) {
            textView2.setTextColor(i2);
        }
        TextView textView3 = (TextView) findViewById(R.id.text_timer3_time);
        if (textView3 != null) {
            textView3.setTextColor(i2);
        }
        TextView textView4 = (TextView) findViewById(R.id.text_timer1_weekdays);
        if (textView4 != null) {
            textView4.setTextColor(i2);
        }
        TextView textView5 = (TextView) findViewById(R.id.text_timer2_weekdays);
        if (textView5 != null) {
            textView5.setTextColor(i2);
        }
        TextView textView6 = (TextView) findViewById(R.id.text_timer3_weekdays);
        if (textView6 != null) {
            textView6.setTextColor(i2);
        }
        TextView textView7 = (TextView) findViewById(R.id.text_timerDoNotReset);
        if (textView7 != null) {
            textView7.setTextColor(i2);
        }
        TextView textView8 = (TextView) findViewById(R.id.cancel_timerPicker);
        if (textView8 != null) {
            textView8.setTextColor(i2);
        }
        TextView textView9 = (TextView) findViewById(R.id.save_timerPicker);
        if (textView9 != null) {
            textView9.setTextColor(i2);
        }
        TextView textView10 = (TextView) findViewById(R.id.timers_alwaysRepeats);
        if (textView10 != null) {
            textView10.setTextColor(i2);
        }
        TextView textView11 = (TextView) findViewById(R.id.timers_weekday);
        if (textView11 != null) {
            textView11.setTextColor(i2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v12, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v21, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v3, types: [boolean, int] */
    public static byte[] preferencesToOldProtocolTimers(SharedPreferences sharedPreferences) {
        try {
            byte[] bArr = new byte[20];
            bArr[0] = 6;
            if (sharedPreferences.getInt(Preferences.KEY_TIMERS_UNLIMITED, 0) == 1) {
                bArr[1] = 1;
            } else {
                bArr[1] = 0;
            }
            ?? r3 = sharedPreferences.getBoolean(Preferences.KEY_TIMER_1_MONDAY, false);
            int i = r3;
            if (sharedPreferences.getBoolean(Preferences.KEY_TIMER_1_TUESDAY, false)) {
                i = r3 + 2;
            }
            int i2 = i;
            if (sharedPreferences.getBoolean(Preferences.KEY_TIMER_1_WEDNESDAY, false)) {
                i2 = i + 4;
            }
            int i3 = i2;
            if (sharedPreferences.getBoolean(Preferences.KEY_TIMER_1_THURSDAY, false)) {
                i3 = i2 + 8;
            }
            int i4 = i3;
            if (sharedPreferences.getBoolean(Preferences.KEY_TIMER_1_FRIDAY, false)) {
                i4 = i3 + 16;
            }
            int i5 = i4;
            if (sharedPreferences.getBoolean(Preferences.KEY_TIMER_1_SATURDAY, false)) {
                i5 = i4 + 32;
            }
            int i6 = i5;
            if (sharedPreferences.getBoolean(Preferences.KEY_TIMER_1_SUNDAY, false)) {
                i6 = i5 + 64;
            }
            bArr[2] = (byte) i6;
            ?? r4 = sharedPreferences.getBoolean(Preferences.KEY_TIMER_2_MONDAY, false);
            int i7 = r4;
            if (sharedPreferences.getBoolean(Preferences.KEY_TIMER_2_TUESDAY, false)) {
                i7 = r4 + 2;
            }
            int i8 = i7;
            if (sharedPreferences.getBoolean(Preferences.KEY_TIMER_2_WEDNESDAY, false)) {
                i8 = i7 + 4;
            }
            int i9 = i8;
            if (sharedPreferences.getBoolean(Preferences.KEY_TIMER_2_THURSDAY, false)) {
                i9 = i8 + 8;
            }
            int i10 = i9;
            if (sharedPreferences.getBoolean(Preferences.KEY_TIMER_2_FRIDAY, false)) {
                i10 = i9 + 16;
            }
            int i11 = i10;
            if (sharedPreferences.getBoolean(Preferences.KEY_TIMER_2_SATURDAY, false)) {
                i11 = i10 + 32;
            }
            int i12 = i11;
            if (sharedPreferences.getBoolean(Preferences.KEY_TIMER_2_SUNDAY, false)) {
                i12 = i11 + 64;
            }
            bArr[3] = (byte) i12;
            ?? r5 = sharedPreferences.getBoolean(Preferences.KEY_TIMER_3_MONDAY, false);
            int i13 = r5;
            if (sharedPreferences.getBoolean(Preferences.KEY_TIMER_3_TUESDAY, false)) {
                i13 = r5 + 2;
            }
            int i14 = i13;
            if (sharedPreferences.getBoolean(Preferences.KEY_TIMER_3_WEDNESDAY, false)) {
                i14 = i13 + 4;
            }
            int i15 = i14;
            if (sharedPreferences.getBoolean(Preferences.KEY_TIMER_3_THURSDAY, false)) {
                i15 = i14 + 8;
            }
            int i16 = i15;
            if (sharedPreferences.getBoolean(Preferences.KEY_TIMER_3_FRIDAY, false)) {
                i16 = i15 + 16;
            }
            int i17 = i16;
            if (sharedPreferences.getBoolean(Preferences.KEY_TIMER_3_SATURDAY, false)) {
                i17 = i16 + 32;
            }
            int i18 = i17;
            if (sharedPreferences.getBoolean(Preferences.KEY_TIMER_3_SUNDAY, false)) {
                i18 = i17 + 64;
            }
            bArr[4] = (byte) i18;
            bArr[5] = (byte) sharedPreferences.getInt(Preferences.KEY_TIMER_1_HOUR, 0);
            bArr[6] = (byte) sharedPreferences.getInt(Preferences.KEY_TIMER_2_HOUR, 0);
            bArr[7] = (byte) sharedPreferences.getInt(Preferences.KEY_TIMER_3_HOUR, 0);
            bArr[8] = (byte) sharedPreferences.getInt(Preferences.KEY_TIMER_1_MINUTE, 0);
            bArr[9] = (byte) sharedPreferences.getInt(Preferences.KEY_TIMER_2_MINUTE, 0);
            bArr[10] = (byte) sharedPreferences.getInt(Preferences.KEY_TIMER_3_MINUTE, 0);
            if (sharedPreferences.getBoolean(Preferences.KEY_TIMER_1_ON, false)) {
                bArr[11] = 1;
            } else {
                bArr[11] = 0;
            }
            if (sharedPreferences.getBoolean(Preferences.KEY_TIMER_2_ON, false)) {
                bArr[12] = 1;
            } else {
                bArr[12] = 0;
            }
            if (sharedPreferences.getBoolean(Preferences.KEY_TIMER_3_ON, false)) {
                bArr[13] = 1;
            } else {
                bArr[13] = 0;
            }
            if (sharedPreferences.getBoolean(Preferences.KEY_TIMERS_ON, false)) {
                bArr[14] = 1;
            } else {
                bArr[14] = 0;
            }
            bArr[15] = 0;
            bArr[16] = 0;
            bArr[17] = 0;
            bArr[18] = 0;
            bArr[19] = 0;
            return bArr;
        } catch (Exception e) {
            e.printStackTrace();
            Log.e(TAG, "preferencesToOldProtocolTimers, exception: " + e);
            return null;
        }
    }

    public static void oldProtocolTimersToPreferences(SharedPreferences sharedPreferences, int[] iArr) {
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        Log.i(TAG, "oldProtocolTimersToPreferences...");
        if (iArr.length > 14) {
            editorEdit.putInt(Preferences.KEY_TIMERS_UNLIMITED, iArr[1]);
            editorEdit.putBoolean(Preferences.KEY_TIMER_1_MONDAY, (iArr[2] & 1) == 1);
            editorEdit.putBoolean(Preferences.KEY_TIMER_1_TUESDAY, (iArr[2] & 2) == 2);
            editorEdit.putBoolean(Preferences.KEY_TIMER_1_WEDNESDAY, (iArr[2] & 4) == 4);
            editorEdit.putBoolean(Preferences.KEY_TIMER_1_THURSDAY, (iArr[2] & 8) == 8);
            editorEdit.putBoolean(Preferences.KEY_TIMER_1_FRIDAY, (iArr[2] & 16) == 16);
            editorEdit.putBoolean(Preferences.KEY_TIMER_1_SATURDAY, (iArr[2] & 32) == 32);
            editorEdit.putBoolean(Preferences.KEY_TIMER_1_SUNDAY, (iArr[2] & 64) == 64);
            editorEdit.putBoolean(Preferences.KEY_TIMER_2_MONDAY, (iArr[3] & 1) == 1);
            editorEdit.putBoolean(Preferences.KEY_TIMER_2_TUESDAY, (iArr[3] & 2) == 2);
            editorEdit.putBoolean(Preferences.KEY_TIMER_2_WEDNESDAY, (iArr[3] & 4) == 4);
            editorEdit.putBoolean(Preferences.KEY_TIMER_2_THURSDAY, (iArr[3] & 8) == 8);
            editorEdit.putBoolean(Preferences.KEY_TIMER_2_FRIDAY, (iArr[3] & 16) == 16);
            editorEdit.putBoolean(Preferences.KEY_TIMER_2_SATURDAY, (iArr[3] & 32) == 32);
            editorEdit.putBoolean(Preferences.KEY_TIMER_2_SUNDAY, (iArr[3] & 64) == 64);
            editorEdit.putBoolean(Preferences.KEY_TIMER_3_MONDAY, (iArr[4] & 1) == 1);
            editorEdit.putBoolean(Preferences.KEY_TIMER_3_TUESDAY, (iArr[4] & 2) == 2);
            editorEdit.putBoolean(Preferences.KEY_TIMER_3_WEDNESDAY, (iArr[4] & 4) == 4);
            editorEdit.putBoolean(Preferences.KEY_TIMER_3_THURSDAY, (iArr[4] & 8) == 8);
            editorEdit.putBoolean(Preferences.KEY_TIMER_3_FRIDAY, (iArr[4] & 16) == 16);
            editorEdit.putBoolean(Preferences.KEY_TIMER_3_SATURDAY, (iArr[4] & 32) == 32);
            editorEdit.putBoolean(Preferences.KEY_TIMER_3_SUNDAY, (iArr[4] & 64) == 64);
            editorEdit.putInt(Preferences.KEY_TIMER_1_HOUR, iArr[5]);
            editorEdit.putInt(Preferences.KEY_TIMER_2_HOUR, iArr[6]);
            editorEdit.putInt(Preferences.KEY_TIMER_3_HOUR, iArr[7]);
            editorEdit.putInt(Preferences.KEY_TIMER_1_MINUTE, iArr[8]);
            editorEdit.putInt(Preferences.KEY_TIMER_2_MINUTE, iArr[9]);
            editorEdit.putInt(Preferences.KEY_TIMER_3_MINUTE, iArr[10]);
            editorEdit.putBoolean(Preferences.KEY_TIMER_1_ON, iArr[11] == 1);
            editorEdit.putBoolean(Preferences.KEY_TIMER_2_ON, iArr[12] == 1);
            editorEdit.putBoolean(Preferences.KEY_TIMER_3_ON, iArr[13] == 1);
            editorEdit.putBoolean(Preferences.KEY_TIMERS_ON, iArr[14] == 1);
            editorEdit.apply();
        }
    }

    public Intent timersToIntent() {
        try {
            Intent intent = new Intent();
            intent.putExtra(Intents.INTENT_TIMERS_UNLIMITED, this.timer[0].unlimited ? 1 : 0);
            intent.putExtra(Intents.INTENT_TIMER_1_DAY, this.timer[0].days);
            intent.putExtra(Intents.INTENT_TIMER_2_DAY, this.timer[1].days);
            intent.putExtra(Intents.INTENT_TIMER_3_DAY, this.timer[2].days);
            intent.putExtra(Intents.INTENT_TIMER_1_HOUR, this.timer[0].hour);
            intent.putExtra(Intents.INTENT_TIMER_1_MINUTE, this.timer[0].minute);
            intent.putExtra(Intents.INTENT_TIMER_2_HOUR, this.timer[1].hour);
            intent.putExtra(Intents.INTENT_TIMER_2_MINUTE, this.timer[1].minute);
            intent.putExtra(Intents.INTENT_TIMER_3_HOUR, this.timer[2].hour);
            intent.putExtra(Intents.INTENT_TIMER_3_MINUTE, this.timer[2].minute);
            if (this.timer[0].isOn) {
                intent.putExtra(Intents.INTENT_TIMER_1_ON, 1);
            } else {
                intent.putExtra(Intents.INTENT_TIMER_1_ON, 0);
            }
            if (this.timer[1].isOn) {
                intent.putExtra(Intents.INTENT_TIMER_2_ON, 1);
            } else {
                intent.putExtra(Intents.INTENT_TIMER_2_ON, 0);
            }
            if (this.timer[2].isOn) {
                intent.putExtra(Intents.INTENT_TIMER_3_ON, 1);
                return intent;
            }
            intent.putExtra(Intents.INTENT_TIMER_3_ON, 0);
            return intent;
        } catch (Exception e) {
            e.printStackTrace();
            Log.e(TAG, "timersToIntent, exception: " + e);
            return null;
        }
    }

    public void intentToTimers(Intent intent) {
        try {
            Bundle extras = intent.getExtras();
            extras.getInt(Intents.INTENT_TIMERS_UNLIMITED, -1);
            this.timer = new Timer[3];
            for (int i = 0; i < 3; i++) {
                this.timer[i] = new Timer();
            }
            boolean z = true;
            this.timer[0].unlimited = Control.timersUnlimited == 1;
            this.timer[1].unlimited = Control.timersUnlimited == 1;
            this.timer[2].unlimited = Control.timersUnlimited == 1;
            if (!this.isECO) {
                setTabState(this.timer[0].unlimited);
            }
            this.timer[0].days = Control.timer1Day;
            this.timer[1].days = Control.timer2Day;
            this.timer[2].days = Control.timer3Day;
            this.timer[0].hour = Control.timer1Hour;
            this.timer[0].minute = Control.timer1Minute;
            this.timer[1].hour = Control.timer2Hour;
            this.timer[1].minute = Control.timer2Minute;
            this.timer[2].hour = Control.timer3Hour;
            this.timer[2].minute = Control.timer3Minute;
            this.timer[0].isOn = Control.timer1On == 1;
            this.timer[1].isOn = Control.timer2On == 1;
            Timer timer = this.timer[2];
            if (Control.timer3On != 1) {
                z = false;
            }
            timer.isOn = z;
            this.typeDevice = extras.getInt(Intents.INTENT_TYPE_DEVICE, 0);
            Log.i(TAG, "arguments.getInt(Intents.INTENT_TIMER_3_HOUR): " + extras.getInt(Intents.INTENT_TIMER_3_HOUR));
        } catch (Exception e) {
            e.printStackTrace();
            Log.e(TAG, "intentToTimers, exception: " + e);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v12, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v20, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v4, types: [boolean, int] */
    public static Intent preferencesToIntent(SharedPreferences sharedPreferences) {
        try {
            Intent intent = new Intent();
            int i = sharedPreferences.getInt(Preferences.KEY_TIMERS_UNLIMITED, 0);
            intent.putExtra(Intents.INTENT_TIMERS_UNLIMITED, i);
            Control.timersUnlimited = i;
            ?? r1 = sharedPreferences.getBoolean(Preferences.KEY_TIMER_1_MONDAY, false);
            int i2 = r1;
            if (sharedPreferences.getBoolean(Preferences.KEY_TIMER_1_TUESDAY, false)) {
                i2 = r1 + 2;
            }
            int i3 = i2;
            if (sharedPreferences.getBoolean(Preferences.KEY_TIMER_1_WEDNESDAY, false)) {
                i3 = i2 + 4;
            }
            int i4 = i3;
            if (sharedPreferences.getBoolean(Preferences.KEY_TIMER_1_THURSDAY, false)) {
                i4 = i3 + 8;
            }
            int i5 = i4;
            if (sharedPreferences.getBoolean(Preferences.KEY_TIMER_1_FRIDAY, false)) {
                i5 = i4 + 16;
            }
            int i6 = i5;
            if (sharedPreferences.getBoolean(Preferences.KEY_TIMER_1_SATURDAY, false)) {
                i6 = i5 + 32;
            }
            int i7 = i6;
            if (sharedPreferences.getBoolean(Preferences.KEY_TIMER_1_SUNDAY, false)) {
                i7 = i6 + 64;
            }
            intent.putExtra(Intents.INTENT_TIMER_1_DAY, i7);
            Control.timer1Day = i7;
            ?? r2 = sharedPreferences.getBoolean(Preferences.KEY_TIMER_2_MONDAY, false);
            int i8 = r2;
            if (sharedPreferences.getBoolean(Preferences.KEY_TIMER_2_TUESDAY, false)) {
                i8 = r2 + 2;
            }
            int i9 = i8;
            if (sharedPreferences.getBoolean(Preferences.KEY_TIMER_2_WEDNESDAY, false)) {
                i9 = i8 + 4;
            }
            int i10 = i9;
            if (sharedPreferences.getBoolean(Preferences.KEY_TIMER_2_THURSDAY, false)) {
                i10 = i9 + 8;
            }
            int i11 = i10;
            if (sharedPreferences.getBoolean(Preferences.KEY_TIMER_2_FRIDAY, false)) {
                i11 = i10 + 16;
            }
            int i12 = i11;
            if (sharedPreferences.getBoolean(Preferences.KEY_TIMER_2_SATURDAY, false)) {
                i12 = i11 + 32;
            }
            int i13 = i12;
            if (sharedPreferences.getBoolean(Preferences.KEY_TIMER_2_SUNDAY, false)) {
                i13 = i12 + 64;
            }
            intent.putExtra(Intents.INTENT_TIMER_2_DAY, i13);
            Control.timer2Day = i13;
            ?? r3 = sharedPreferences.getBoolean(Preferences.KEY_TIMER_3_MONDAY, false);
            int i14 = r3;
            if (sharedPreferences.getBoolean(Preferences.KEY_TIMER_3_TUESDAY, false)) {
                i14 = r3 + 2;
            }
            int i15 = i14;
            if (sharedPreferences.getBoolean(Preferences.KEY_TIMER_3_WEDNESDAY, false)) {
                i15 = i14 + 4;
            }
            int i16 = i15;
            if (sharedPreferences.getBoolean(Preferences.KEY_TIMER_3_THURSDAY, false)) {
                i16 = i15 + 8;
            }
            int i17 = i16;
            if (sharedPreferences.getBoolean(Preferences.KEY_TIMER_3_FRIDAY, false)) {
                i17 = i16 + 16;
            }
            int i18 = i17;
            if (sharedPreferences.getBoolean(Preferences.KEY_TIMER_3_SATURDAY, false)) {
                i18 = i17 + 32;
            }
            int i19 = i18;
            if (sharedPreferences.getBoolean(Preferences.KEY_TIMER_3_SUNDAY, false)) {
                i19 = i18 + 64;
            }
            intent.putExtra(Intents.INTENT_TIMER_3_DAY, i19);
            Control.timer3Day = i19;
            int i20 = sharedPreferences.getInt(Preferences.KEY_TIMER_1_HOUR, 0);
            intent.putExtra(Intents.INTENT_TIMER_1_HOUR, i20);
            Control.timer1Hour = i20;
            int i21 = sharedPreferences.getInt(Preferences.KEY_TIMER_2_HOUR, 0);
            intent.putExtra(Intents.INTENT_TIMER_2_HOUR, i21);
            Control.timer2Hour = i21;
            int i22 = sharedPreferences.getInt(Preferences.KEY_TIMER_3_HOUR, 0);
            intent.putExtra(Intents.INTENT_TIMER_3_HOUR, i22);
            Control.timer3Hour = i22;
            int i23 = sharedPreferences.getInt(Preferences.KEY_TIMER_1_MINUTE, 0);
            intent.putExtra(Intents.INTENT_TIMER_1_MINUTE, i23);
            Control.timer1Minute = i23;
            int i24 = sharedPreferences.getInt(Preferences.KEY_TIMER_2_MINUTE, 0);
            intent.putExtra(Intents.INTENT_TIMER_2_MINUTE, i24);
            Control.timer2Minute = i24;
            int i25 = sharedPreferences.getInt(Preferences.KEY_TIMER_3_MINUTE, 0);
            intent.putExtra(Intents.INTENT_TIMER_3_MINUTE, i25);
            Control.timer3Minute = i25;
            boolean z = sharedPreferences.getBoolean(Preferences.KEY_TIMER_1_ON, false);
            intent.putExtra(Intents.INTENT_TIMER_1_ON, z ? 1 : 0);
            Control.timer1On = z ? 1 : 0;
            boolean z2 = sharedPreferences.getBoolean(Preferences.KEY_TIMER_2_ON, false);
            intent.putExtra(Intents.INTENT_TIMER_2_ON, z2 ? 1 : 0);
            Control.timer2On = z2 ? 1 : 0;
            boolean z3 = sharedPreferences.getBoolean(Preferences.KEY_TIMER_3_ON, false);
            intent.putExtra(Intents.INTENT_TIMER_3_ON, z3 ? 1 : 0);
            Control.timer3On = z3 ? 1 : 0;
            return intent;
        } catch (Exception e) {
            e.printStackTrace();
            Log.e(TAG, "preferencesToIntent, exception: " + e);
            return null;
        }
    }

    public static Intent createIntent() {
        try {
            Intent intent = new Intent();
            intent.putExtra(Intents.INTENT_TIMERS_UNLIMITED, 0);
            intent.putExtra(Intents.INTENT_TIMER_1_DAY, 0);
            intent.putExtra(Intents.INTENT_TIMER_2_DAY, 0);
            intent.putExtra(Intents.INTENT_TIMER_3_DAY, 0);
            intent.putExtra(Intents.INTENT_TIMER_1_HOUR, 0);
            intent.putExtra(Intents.INTENT_TIMER_2_HOUR, 0);
            intent.putExtra(Intents.INTENT_TIMER_3_HOUR, 0);
            intent.putExtra(Intents.INTENT_TIMER_1_MINUTE, 0);
            intent.putExtra(Intents.INTENT_TIMER_2_MINUTE, 0);
            intent.putExtra(Intents.INTENT_TIMER_3_MINUTE, 0);
            intent.putExtra(Intents.INTENT_TIMER_1_ON, 0);
            intent.putExtra(Intents.INTENT_TIMER_2_ON, 0);
            intent.putExtra(Intents.INTENT_TIMER_3_ON, 0);
            return intent;
        } catch (Exception e) {
            e.printStackTrace();
            Log.e(TAG, "preferencesToIntent, exception: " + e);
            return null;
        }
    }

    public static boolean intentToPreferences(SharedPreferences sharedPreferences, Bundle bundle) {
        try {
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            int i = bundle.getInt(Intents.INTENT_TIMERS_UNLIMITED, -1);
            if (i != -1) {
                editorEdit.putInt(Preferences.KEY_TIMERS_UNLIMITED, i);
                Control.timersUnlimited = i;
            }
            int i2 = bundle.getInt(Intents.INTENT_TIMER_1_DAY, -1);
            if (i2 != -1) {
                editorEdit.putBoolean(Preferences.KEY_TIMER_1_MONDAY, (i2 & 1) == 1);
                editorEdit.putBoolean(Preferences.KEY_TIMER_1_TUESDAY, (i2 & 2) == 2);
                editorEdit.putBoolean(Preferences.KEY_TIMER_1_WEDNESDAY, (i2 & 4) == 4);
                editorEdit.putBoolean(Preferences.KEY_TIMER_1_THURSDAY, (i2 & 8) == 8);
                editorEdit.putBoolean(Preferences.KEY_TIMER_1_FRIDAY, (i2 & 16) == 16);
                editorEdit.putBoolean(Preferences.KEY_TIMER_1_SATURDAY, (i2 & 32) == 32);
                editorEdit.putBoolean(Preferences.KEY_TIMER_1_SUNDAY, (i2 & 64) == 64);
                Control.timer1Day = i2;
            }
            int i3 = bundle.getInt(Intents.INTENT_TIMER_2_DAY, -1);
            if (i3 != -1) {
                editorEdit.putBoolean(Preferences.KEY_TIMER_2_MONDAY, (i3 & 1) == 1);
                editorEdit.putBoolean(Preferences.KEY_TIMER_2_TUESDAY, (i3 & 2) == 2);
                editorEdit.putBoolean(Preferences.KEY_TIMER_2_WEDNESDAY, (i3 & 4) == 4);
                editorEdit.putBoolean(Preferences.KEY_TIMER_2_THURSDAY, (i3 & 8) == 8);
                editorEdit.putBoolean(Preferences.KEY_TIMER_2_FRIDAY, (i3 & 16) == 16);
                editorEdit.putBoolean(Preferences.KEY_TIMER_2_SATURDAY, (i3 & 32) == 32);
                editorEdit.putBoolean(Preferences.KEY_TIMER_2_SUNDAY, (i3 & 64) == 64);
                Control.timer2Day = i3;
            }
            int i4 = bundle.getInt(Intents.INTENT_TIMER_3_DAY, -1);
            if (i4 != -1) {
                editorEdit.putBoolean(Preferences.KEY_TIMER_3_MONDAY, (i4 & 1) == 1);
                editorEdit.putBoolean(Preferences.KEY_TIMER_3_TUESDAY, (i4 & 2) == 2);
                editorEdit.putBoolean(Preferences.KEY_TIMER_3_WEDNESDAY, (i4 & 4) == 4);
                editorEdit.putBoolean(Preferences.KEY_TIMER_3_THURSDAY, (i4 & 8) == 8);
                editorEdit.putBoolean(Preferences.KEY_TIMER_3_FRIDAY, (i4 & 16) == 16);
                editorEdit.putBoolean(Preferences.KEY_TIMER_3_SATURDAY, (i4 & 32) == 32);
                editorEdit.putBoolean(Preferences.KEY_TIMER_3_SUNDAY, (i4 & 64) == 64);
                Control.timer3Day = i4;
            }
            int i5 = bundle.getInt(Intents.INTENT_TIMER_1_HOUR, -1);
            if (i5 != -1) {
                editorEdit.putInt(Preferences.KEY_TIMER_1_HOUR, i5);
                Control.timer1Hour = i5;
            }
            int i6 = bundle.getInt(Intents.INTENT_TIMER_2_HOUR, -1);
            if (i6 != -1) {
                editorEdit.putInt(Preferences.KEY_TIMER_2_HOUR, i6);
                Control.timer2Hour = i6;
            }
            int i7 = bundle.getInt(Intents.INTENT_TIMER_3_HOUR, -1);
            if (i7 != -1) {
                editorEdit.putInt(Preferences.KEY_TIMER_3_HOUR, i7);
                Control.timer3Hour = i7;
            }
            int i8 = bundle.getInt(Intents.INTENT_TIMER_1_MINUTE, -1);
            if (i8 != -1) {
                editorEdit.putInt(Preferences.KEY_TIMER_1_MINUTE, i8);
                Control.timer1Minute = i8;
            }
            int i9 = bundle.getInt(Intents.INTENT_TIMER_2_MINUTE, -1);
            if (i9 != -1) {
                editorEdit.putInt(Preferences.KEY_TIMER_2_MINUTE, i9);
                Control.timer2Minute = i9;
            }
            int i10 = bundle.getInt(Intents.INTENT_TIMER_3_MINUTE, -1);
            if (i10 != -1) {
                editorEdit.putInt(Preferences.KEY_TIMER_3_MINUTE, i10);
                Control.timer3Minute = i10;
            }
            int i11 = bundle.getInt(Intents.INTENT_TIMER_1_ON, -1);
            if (i11 != -1) {
                editorEdit.putBoolean(Preferences.KEY_TIMER_1_ON, i11 == 1);
                Control.timer1On = i11;
            }
            int i12 = bundle.getInt(Intents.INTENT_TIMER_2_ON, -1);
            if (i12 != -1) {
                editorEdit.putBoolean(Preferences.KEY_TIMER_2_ON, i12 == 1);
                Control.timer2On = i12;
            }
            int i13 = bundle.getInt(Intents.INTENT_TIMER_3_ON, -1);
            if (i13 != -1) {
                editorEdit.putBoolean(Preferences.KEY_TIMER_3_ON, i13 == 1);
                Control.timer3On = i13;
            }
            editorEdit.apply();
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            Log.e(TAG, "intentToPreferences, exception: " + e);
            return false;
        }
    }

    public static boolean checkPreferences(SharedPreferences sharedPreferences) {
        try {
            return sharedPreferences.getBoolean(Preferences.KEY_TIMER_1_ON, false) || sharedPreferences.getBoolean(Preferences.KEY_TIMER_2_ON, false) || sharedPreferences.getBoolean(Preferences.KEY_TIMER_3_ON, false);
        } catch (Exception e) {
            e.printStackTrace();
            Log.e(TAG, "checkPreferences, exception: " + e);
            return false;
        }
    }

    public void updateViewTimers() {
        String str;
        String str2;
        try {
            TextView textView = (TextView) findViewById(R.id.text_timer1_weekdays);
            float f = 1.0f;
            String str3 = "";
            if (textView != null) {
                if (this.isDragonflyModem) {
                    if (Control.dragonflyTimer1Monday) {
                        str2 = "" + getString(R.string.timers_mo);
                    } else {
                        str2 = "";
                    }
                    if (Control.dragonflyTimer1Tuesday) {
                        str2 = str2 + getString(R.string.timers_tu);
                    }
                    if (Control.dragonflyTimer1Wednesday) {
                        str2 = str2 + getString(R.string.timers_we);
                    }
                    if (Control.dragonflyTimer1Thursday) {
                        str2 = str2 + getString(R.string.timers_th);
                    }
                    if (Control.dragonflyTimer1Friday) {
                        str2 = str2 + getString(R.string.timers_fr);
                    }
                    if (Control.dragonflyTimer1Saturday) {
                        str2 = str2 + getString(R.string.timers_sa);
                    }
                    if (Control.dragonflyTimer1Sunday) {
                        str2 = str2 + getString(R.string.timers_su);
                    }
                    updateWeekdayHighlight(this.textTimer1WeekdayMonday, Control.dragonflyTimer1Monday);
                    updateWeekdayHighlight(this.textTimer1WeekdayTuesday, Control.dragonflyTimer1Tuesday);
                    updateWeekdayHighlight(this.textTimer1WeekdayWednesday, Control.dragonflyTimer1Wednesday);
                    updateWeekdayHighlight(this.textTimer1WeekdayThursday, Control.dragonflyTimer1Thursday);
                    updateWeekdayHighlight(this.textTimer1WeekdayFriday, Control.dragonflyTimer1Friday);
                    updateWeekdayHighlight(this.textTimer1WeekdaySaturday, Control.dragonflyTimer1Saturday);
                    updateWeekdayHighlight(this.textTimer1WeekdaySunday, Control.dragonflyTimer1Sunday);
                } else {
                    if ((this.timer[0].days & 1) == 1) {
                        str2 = "" + getString(R.string.timers_mo);
                    } else {
                        str2 = "";
                    }
                    if ((this.timer[0].days & 2) == 2) {
                        str2 = str2 + getString(R.string.timers_tu);
                    }
                    if ((this.timer[0].days & 4) == 4) {
                        str2 = str2 + getString(R.string.timers_we);
                    }
                    if ((this.timer[0].days & 8) == 8) {
                        str2 = str2 + getString(R.string.timers_th);
                    }
                    if ((this.timer[0].days & 16) == 16) {
                        str2 = str2 + getString(R.string.timers_fr);
                    }
                    if ((this.timer[0].days & 32) == 32) {
                        str2 = str2 + getString(R.string.timers_sa);
                    }
                    if ((this.timer[0].days & 64) == 64) {
                        str2 = str2 + getString(R.string.timers_su);
                    }
                    if (this.isBLE) {
                        updateWeekdayHighlight(this.textTimer1WeekdayMonday, (this.timer[0].days & 1) == 1);
                        updateWeekdayHighlight(this.textTimer1WeekdayTuesday, (this.timer[0].days & 2) == 2);
                        updateWeekdayHighlight(this.textTimer1WeekdayWednesday, (this.timer[0].days & 4) == 4);
                        updateWeekdayHighlight(this.textTimer1WeekdayThursday, (this.timer[0].days & 8) == 8);
                        updateWeekdayHighlight(this.textTimer1WeekdayFriday, (this.timer[0].days & 16) == 16);
                        updateWeekdayHighlight(this.textTimer1WeekdaySaturday, (this.timer[0].days & 32) == 32);
                        updateWeekdayHighlight(this.textTimer1WeekdaySunday, (this.timer[0].days & 64) == 64);
                    }
                }
                textView.setText(resolveTimerLabel(str2, this.timer[0]));
                textView.setAlpha(this.timer[0].isOn ? 1.0f : 0.45f);
            }
            TextView textView2 = (TextView) findViewById(R.id.text_timer2_weekdays);
            if (textView2 != null) {
                if (this.isDragonflyModem) {
                    if (Control.dragonflyTimer2Monday) {
                        str = "" + getString(R.string.timers_mo);
                    } else {
                        str = "";
                    }
                    if (Control.dragonflyTimer2Tuesday) {
                        str = str + getString(R.string.timers_tu);
                    }
                    if (Control.dragonflyTimer2Wednesday) {
                        str = str + getString(R.string.timers_we);
                    }
                    if (Control.dragonflyTimer2Thursday) {
                        str = str + getString(R.string.timers_th);
                    }
                    if (Control.dragonflyTimer2Friday) {
                        str = str + getString(R.string.timers_fr);
                    }
                    if (Control.dragonflyTimer2Saturday) {
                        str = str + getString(R.string.timers_sa);
                    }
                    if (Control.dragonflyTimer2Sunday) {
                        str = str + getString(R.string.timers_su);
                    }
                    updateWeekdayHighlight(this.textTimer2WeekdayMonday, Control.dragonflyTimer2Monday);
                    updateWeekdayHighlight(this.textTimer2WeekdayTuesday, Control.dragonflyTimer2Tuesday);
                    updateWeekdayHighlight(this.textTimer2WeekdayWednesday, Control.dragonflyTimer2Wednesday);
                    updateWeekdayHighlight(this.textTimer2WeekdayThursday, Control.dragonflyTimer2Thursday);
                    updateWeekdayHighlight(this.textTimer2WeekdayFriday, Control.dragonflyTimer2Friday);
                    updateWeekdayHighlight(this.textTimer2WeekdaySaturday, Control.dragonflyTimer2Saturday);
                    updateWeekdayHighlight(this.textTimer2WeekdaySunday, Control.dragonflyTimer2Sunday);
                } else {
                    if ((this.timer[1].days & 1) == 1) {
                        str = "" + getString(R.string.timers_mo);
                    } else {
                        str = "";
                    }
                    if ((this.timer[1].days & 2) == 2) {
                        str = str + getString(R.string.timers_tu);
                    }
                    if ((this.timer[1].days & 4) == 4) {
                        str = str + getString(R.string.timers_we);
                    }
                    if ((this.timer[1].days & 8) == 8) {
                        str = str + getString(R.string.timers_th);
                    }
                    if ((this.timer[1].days & 16) == 16) {
                        str = str + getString(R.string.timers_fr);
                    }
                    if ((this.timer[1].days & 32) == 32) {
                        str = str + getString(R.string.timers_sa);
                    }
                    if ((this.timer[1].days & 64) == 64) {
                        str = str + getString(R.string.timers_su);
                    }
                    if (this.isBLE) {
                        updateWeekdayHighlight(this.textTimer2WeekdayMonday, (this.timer[1].days & 1) == 1);
                        updateWeekdayHighlight(this.textTimer2WeekdayTuesday, (this.timer[1].days & 2) == 2);
                        updateWeekdayHighlight(this.textTimer2WeekdayWednesday, (this.timer[1].days & 4) == 4);
                        updateWeekdayHighlight(this.textTimer2WeekdayThursday, (this.timer[1].days & 8) == 8);
                        updateWeekdayHighlight(this.textTimer2WeekdayFriday, (this.timer[1].days & 16) == 16);
                        updateWeekdayHighlight(this.textTimer2WeekdaySaturday, (this.timer[1].days & 32) == 32);
                        updateWeekdayHighlight(this.textTimer2WeekdaySunday, (this.timer[1].days & 64) == 64);
                    }
                }
                textView2.setText(resolveTimerLabel(str, this.timer[1]));
                textView2.setAlpha(this.timer[1].isOn ? 1.0f : 0.45f);
            }
            TextView textView3 = (TextView) findViewById(R.id.text_timer3_weekdays);
            if (textView3 != null) {
                if (this.isDragonflyModem) {
                    if (Control.dragonflyTimer3Monday) {
                        str3 = "" + getString(R.string.timers_mo);
                    }
                    if (Control.dragonflyTimer3Tuesday) {
                        str3 = str3 + getString(R.string.timers_tu);
                    }
                    if (Control.dragonflyTimer3Wednesday) {
                        str3 = str3 + getString(R.string.timers_we);
                    }
                    if (Control.dragonflyTimer3Thursday) {
                        str3 = str3 + getString(R.string.timers_th);
                    }
                    if (Control.dragonflyTimer3Friday) {
                        str3 = str3 + getString(R.string.timers_fr);
                    }
                    if (Control.dragonflyTimer3Saturday) {
                        str3 = str3 + getString(R.string.timers_sa);
                    }
                    if (Control.dragonflyTimer3Sunday) {
                        str3 = str3 + getString(R.string.timers_su);
                    }
                    updateWeekdayHighlight(this.textTimer3WeekdayMonday, Control.dragonflyTimer3Monday);
                    updateWeekdayHighlight(this.textTimer3WeekdayTuesday, Control.dragonflyTimer3Tuesday);
                    updateWeekdayHighlight(this.textTimer3WeekdayWednesday, Control.dragonflyTimer3Wednesday);
                    updateWeekdayHighlight(this.textTimer3WeekdayThursday, Control.dragonflyTimer3Thursday);
                    updateWeekdayHighlight(this.textTimer3WeekdayFriday, Control.dragonflyTimer3Friday);
                    updateWeekdayHighlight(this.textTimer3WeekdaySaturday, Control.dragonflyTimer3Saturday);
                    updateWeekdayHighlight(this.textTimer3WeekdaySunday, Control.dragonflyTimer3Sunday);
                } else {
                    if ((this.timer[2].days & 1) == 1) {
                        str3 = "" + getString(R.string.timers_mo);
                    }
                    if ((this.timer[2].days & 2) == 2) {
                        str3 = str3 + getString(R.string.timers_tu);
                    }
                    if ((this.timer[2].days & 4) == 4) {
                        str3 = str3 + getString(R.string.timers_we);
                    }
                    if ((this.timer[2].days & 8) == 8) {
                        str3 = str3 + getString(R.string.timers_th);
                    }
                    if ((this.timer[2].days & 16) == 16) {
                        str3 = str3 + getString(R.string.timers_fr);
                    }
                    if ((this.timer[2].days & 32) == 32) {
                        str3 = str3 + getString(R.string.timers_sa);
                    }
                    if ((this.timer[2].days & 64) == 64) {
                        str3 = str3 + getString(R.string.timers_su);
                    }
                    if (this.isBLE) {
                        updateWeekdayHighlight(this.textTimer3WeekdayMonday, (this.timer[2].days & 1) == 1);
                        updateWeekdayHighlight(this.textTimer3WeekdayTuesday, (this.timer[2].days & 2) == 2);
                        updateWeekdayHighlight(this.textTimer3WeekdayWednesday, (this.timer[2].days & 4) == 4);
                        updateWeekdayHighlight(this.textTimer3WeekdayThursday, (this.timer[2].days & 8) == 8);
                        updateWeekdayHighlight(this.textTimer3WeekdayFriday, (this.timer[2].days & 16) == 16);
                        updateWeekdayHighlight(this.textTimer3WeekdaySaturday, (this.timer[2].days & 32) == 32);
                        updateWeekdayHighlight(this.textTimer3WeekdaySunday, (this.timer[2].days & 64) == 64);
                    }
                }
                textView3.setText(resolveTimerLabel(str3, this.timer[2]));
                textView3.setAlpha(this.timer[2].isOn ? 1.0f : 0.45f);
            }
            TextView textView4 = (TextView) findViewById(R.id.text_timer1_time);
            if (textView4 != null) {
                String strTimeToString = timeToString(this.timer[0].hour, this.timer[0].minute);
                if (this.timer[0].hour < 10) {
                    strTimeToString = "0" + strTimeToString;
                }
                textView4.setText(strTimeToString);
                textView4.setAlpha(this.timer[0].isOn ? 1.0f : 0.45f);
            }
            TextView textView5 = (TextView) findViewById(R.id.text_timer2_time);
            if (textView5 != null) {
                String strTimeToString2 = timeToString(this.timer[1].hour, this.timer[1].minute);
                if (this.timer[1].hour < 10) {
                    strTimeToString2 = "0" + strTimeToString2;
                }
                textView5.setText(strTimeToString2);
                textView5.setAlpha(this.timer[1].isOn ? 1.0f : 0.45f);
            }
            TextView textView6 = (TextView) findViewById(R.id.text_timer3_time);
            if (textView6 != null) {
                String strTimeToString3 = timeToString(this.timer[2].hour, this.timer[2].minute);
                if (this.timer[2].hour < 10) {
                    strTimeToString3 = "0" + strTimeToString3;
                }
                textView6.setText(strTimeToString3);
                if (!this.timer[2].isOn) {
                    f = 0.45f;
                }
                textView6.setAlpha(f);
            }
            Switch r0 = (Switch) findViewById(R.id.switch_timer1_on);
            if (r0 != null) {
                r0.setChecked(this.timer[0].isOn);
                if (!this.isECO) {
                    ((LinearLayout) findViewById(R.id.layout_timer1)).setBackgroundResource(r0.isChecked() ? R.drawable.timer_on_background : R.drawable.timer_off_background);
                }
                r0.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.timers.TimersActivity$$ExternalSyntheticLambda13
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        Control.isTimersChanged = true;
                    }
                });
            }
            Switch r1 = (Switch) findViewById(R.id.switch_timer2_on);
            if (r1 != null) {
                r1.setChecked(this.timer[1].isOn);
                if (!this.isECO) {
                    ((LinearLayout) findViewById(R.id.layout_timer2)).setBackgroundResource(r1.isChecked() ? R.drawable.timer_on_background : R.drawable.timer_off_background);
                }
                r1.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.timers.TimersActivity$$ExternalSyntheticLambda14
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        Control.isTimersChanged = true;
                    }
                });
            }
            Switch r2 = (Switch) findViewById(R.id.switch_timer3_on);
            if (r2 != null) {
                r2.setChecked(this.timer[2].isOn);
                if (!this.isECO) {
                    ((LinearLayout) findViewById(R.id.layout_timer3)).setBackgroundResource(r2.isChecked() ? R.drawable.timer_on_background : R.drawable.timer_off_background);
                }
                r2.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.timers.TimersActivity$$ExternalSyntheticLambda15
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        Control.isTimersChanged = true;
                    }
                });
            }
        } catch (Exception e) {
            e.printStackTrace();
            Log.e(TAG, "updateViewTimers, exception: " + e);
        }
    }

    private void updateWeekdayHighlight(TextView textView, boolean z) {
        if (z) {
            textView.setTextColor(getResources().getColor(R.color.new_blue_color));
            textView.setTypeface(null, 1);
        } else {
            textView.setTextColor(getResources().getColor(R.color.new_text_color));
            textView.setTextAppearance(R.style.new_timerTextWeekdays);
        }
    }

    private String resolveTimerLabel(String str, Timer timer) {
        String string;
        if (str.length() >= 4) {
            string = str.substring(0, str.length() - 2);
            if (timer.unlimited) {
                if (this.isECO) {
                    string = string + getString(R.string.timers_always);
                }
                if (!this.isECO) {
                    setTabState(true);
                }
            }
        } else if (timer.unlimited) {
            if (!this.isECO) {
                setTabState(true);
            }
            string = "";
        } else if (!this.isECO) {
            if (isClosestTimeTomorrow(timer.hour, timer.minute)) {
                string = getString(R.string.timers_closest_tomorrow);
            } else {
                string = getString(R.string.timers_closest_today);
            }
            setTabState(false);
        } else {
            string = getString(R.string.timers_once);
        }
        if (timer.unlimited && string.isEmpty()) {
            string = getString(R.string.timers_everyday);
            if (!this.isECO) {
                setTabState(true);
            }
        }
        return string;
    }

    public boolean isClosestTimeTomorrow(int i, int i2) {
        Calendar calendar = Calendar.getInstance();
        Calendar calendar2 = Calendar.getInstance();
        calendar2.set(11, i);
        calendar2.set(12, i2);
        return calendar2.before(calendar);
    }

    private void viewTime() {
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.layout_timer1);
        LinearLayout linearLayout2 = (LinearLayout) findViewById(R.id.layout_timer2);
        LinearLayout linearLayout3 = (LinearLayout) findViewById(R.id.layout_timer3);
        onClickTimer1(linearLayout);
        onClickTimer2(linearLayout2);
        onClickTimer3(linearLayout3);
        onClickPickerCancel(findViewById(R.id.cancel_timerPicker));
        onClickPickerSave(findViewById(R.id.save_timerPicker));
        Switch r0 = (Switch) findViewById(R.id.switch_timer1_on);
        r0.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.timers.TimersActivity$$ExternalSyntheticLambda5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Control.isTimersChanged = true;
            }
        });
        r0.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.ddinform.advers.activities.timers.TimersActivity$$ExternalSyntheticLambda6
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                this.f$0.m551xf1de0200(compoundButton, z);
            }
        });
        Switch r1 = (Switch) findViewById(R.id.switch_timer2_on);
        r1.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.timers.TimersActivity$$ExternalSyntheticLambda7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Control.isTimersChanged = true;
            }
        });
        r1.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.ddinform.advers.activities.timers.TimersActivity$$ExternalSyntheticLambda8
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                this.f$0.m552x2614ff3e(compoundButton, z);
            }
        });
        Switch r2 = (Switch) findViewById(R.id.switch_timer3_on);
        r2.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.timers.TimersActivity$$ExternalSyntheticLambda9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Control.isTimersChanged = true;
            }
        });
        r2.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.ddinform.advers.activities.timers.TimersActivity$$ExternalSyntheticLambda10
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                this.f$0.m550x897d986d(compoundButton, z);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$viewTime$7$com-ddinform-advers-activities-timers-TimersActivity, reason: not valid java name */
    /* synthetic */ void m551xf1de0200(CompoundButton compoundButton, boolean z) {
        this.timer[0].isOn = z;
        if (z) {
            Control.timer1On = 1;
            if (!this.isECO) {
                findViewById(R.id.layout_timer1).setBackgroundResource(R.drawable.timer_on_background);
            }
        } else {
            Control.timer1On = 0;
            if (!this.isECO) {
                findViewById(R.id.layout_timer1).setBackgroundResource(R.drawable.timer_off_background);
            }
        }
        updateViewTimers();
        onTimersEdited();
    }

    /* JADX INFO: renamed from: lambda$viewTime$9$com-ddinform-advers-activities-timers-TimersActivity, reason: not valid java name */
    /* synthetic */ void m552x2614ff3e(CompoundButton compoundButton, boolean z) {
        this.timer[1].isOn = z;
        if (z) {
            Control.timer2On = 1;
            if (!this.isECO) {
                findViewById(R.id.layout_timer2).setBackgroundResource(R.drawable.timer_on_background);
            }
        } else {
            Control.timer2On = 0;
            if (!this.isECO) {
                findViewById(R.id.layout_timer2).setBackgroundResource(R.drawable.timer_off_background);
            }
        }
        updateViewTimers();
        onTimersEdited();
    }

    /* JADX INFO: renamed from: lambda$viewTime$11$com-ddinform-advers-activities-timers-TimersActivity, reason: not valid java name */
    /* synthetic */ void m550x897d986d(CompoundButton compoundButton, boolean z) {
        this.timer[2].isOn = z;
        if (z) {
            Control.timer3On = 1;
            if (!this.isECO) {
                findViewById(R.id.layout_timer3).setBackgroundResource(R.drawable.timer_on_background);
            }
        } else {
            Control.timer3On = 0;
            if (!this.isECO) {
                findViewById(R.id.layout_timer3).setBackgroundResource(R.drawable.timer_off_background);
            }
        }
        updateViewTimers();
        onTimersEdited();
    }

    private void onClickTimer1(View view) {
        view.setOnTouchListener(new View.OnTouchListener() { // from class: com.ddinform.advers.activities.timers.TimersActivity$$ExternalSyntheticLambda18
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view2, MotionEvent motionEvent) {
                return this.f$0.m543x93e86314(view2, motionEvent);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$onClickTimer1$13$com-ddinform-advers-activities-timers-TimersActivity, reason: not valid java name */
    /* synthetic */ boolean m543x93e86314(View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            findViewById(R.id.linear_timers_picker).setVisibility(0);
            findViewById(R.id.linear_timers_main).setVisibility(8);
            this.btnHome.setClickable(false);
            if (!this.isECO) {
                setBottomNavClickable(false);
            }
            if (!this.isECO) {
                if (this.timer[0].unlimited) {
                    this.selectedTimerTypeIcon.setBackgroundResource(R.drawable.repeated_timer_icon);
                    this.selectedTimerTypeText.setText(R.string.edit_timers_repat);
                } else {
                    this.selectedTimerTypeIcon.setBackgroundResource(R.drawable.once_timer_icon);
                    this.selectedTimerTypeText.setText(R.string.edit_timers_once);
                }
            }
            Control.isTimersChanged = false;
            this.numberTimer = 0;
            dfEditorOpen(true);
            TimePicker timePicker = (TimePicker) findViewById(R.id.timePicker1);
            timePicker.setHour(this.timer[this.numberTimer].hour);
            timePicker.setMinute(this.timer[this.numberTimer].minute);
            timePicker.setOnTimeChangedListener(new TimePicker.OnTimeChangedListener() { // from class: com.ddinform.advers.activities.timers.TimersActivity$$ExternalSyntheticLambda4
                @Override // android.widget.TimePicker.OnTimeChangedListener
                public final void onTimeChanged(TimePicker timePicker2, int i, int i2) {
                    this.f$0.m542x79cce475(timePicker2, i, i2);
                }
            });
            if (this.isECO) {
                ((Switch) findViewById(R.id.switch_setupWorkUnlimited)).setChecked(this.timer[this.numberTimer].unlimited);
            }
            setupWeekdayButtons(this.numberTimer);
        }
        return false;
    }

    /* JADX INFO: renamed from: lambda$onClickTimer1$12$com-ddinform-advers-activities-timers-TimersActivity, reason: not valid java name */
    /* synthetic */ void m542x79cce475(TimePicker timePicker, int i, int i2) {
        if (this.isInitialTimePicker1) {
            Control.isTimersChanged = true;
        } else {
            this.isInitialTimePicker1 = true;
        }
    }

    private void onClickTimer2(View view) {
        view.setOnTouchListener(new View.OnTouchListener() { // from class: com.ddinform.advers.activities.timers.TimersActivity$$ExternalSyntheticLambda12
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view2, MotionEvent motionEvent) {
                return this.f$0.m545xedb36953(view2, motionEvent);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$onClickTimer2$15$com-ddinform-advers-activities-timers-TimersActivity, reason: not valid java name */
    /* synthetic */ boolean m545xedb36953(View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            findViewById(R.id.linear_timers_picker).setVisibility(0);
            findViewById(R.id.linear_timers_main).setVisibility(8);
            this.btnHome.setClickable(false);
            if (!this.isECO) {
                setBottomNavClickable(false);
            }
            if (!this.isECO) {
                if (this.timer[1].unlimited) {
                    this.selectedTimerTypeIcon.setBackgroundResource(R.drawable.repeated_timer_icon);
                    this.selectedTimerTypeText.setText(R.string.edit_timers_repat);
                } else {
                    this.selectedTimerTypeIcon.setBackgroundResource(R.drawable.once_timer_icon);
                    this.selectedTimerTypeText.setText(R.string.edit_timers_once);
                }
            }
            Control.isTimersChanged = false;
            this.numberTimer = 1;
            dfEditorOpen(true);
            TimePicker timePicker = (TimePicker) findViewById(R.id.timePicker1);
            timePicker.setHour(this.timer[this.numberTimer].hour);
            timePicker.setMinute(this.timer[this.numberTimer].minute);
            timePicker.setOnTimeChangedListener(new TimePicker.OnTimeChangedListener() { // from class: com.ddinform.advers.activities.timers.TimersActivity$$ExternalSyntheticLambda2
                @Override // android.widget.TimePicker.OnTimeChangedListener
                public final void onTimeChanged(TimePicker timePicker2, int i, int i2) {
                    this.f$0.m544xd397eab4(timePicker2, i, i2);
                }
            });
            if (this.isECO) {
                ((Switch) findViewById(R.id.switch_setupWorkUnlimited)).setChecked(this.timer[this.numberTimer].unlimited);
            }
            setupWeekdayButtons(this.numberTimer);
        }
        return false;
    }

    /* JADX INFO: renamed from: lambda$onClickTimer2$14$com-ddinform-advers-activities-timers-TimersActivity, reason: not valid java name */
    /* synthetic */ void m544xd397eab4(TimePicker timePicker, int i, int i2) {
        if (this.isInitialTimePicker2) {
            Control.isTimersChanged = true;
        } else {
            this.isInitialTimePicker2 = true;
        }
    }

    private void onClickTimer3(View view) {
        view.setOnTouchListener(new View.OnTouchListener() { // from class: com.ddinform.advers.activities.timers.TimersActivity$$ExternalSyntheticLambda20
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view2, MotionEvent motionEvent) {
                return this.f$0.m547x477e6f92(view2, motionEvent);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$onClickTimer3$17$com-ddinform-advers-activities-timers-TimersActivity, reason: not valid java name */
    /* synthetic */ boolean m547x477e6f92(View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            findViewById(R.id.linear_timers_picker).setVisibility(0);
            findViewById(R.id.linear_timers_main).setVisibility(8);
            this.btnHome.setClickable(false);
            if (!this.isECO) {
                setBottomNavClickable(false);
            }
            if (!this.isECO) {
                if (this.timer[2].unlimited) {
                    this.selectedTimerTypeIcon.setBackgroundResource(R.drawable.repeated_timer_icon);
                    this.selectedTimerTypeText.setText(R.string.edit_timers_repat);
                } else {
                    this.selectedTimerTypeIcon.setBackgroundResource(R.drawable.once_timer_icon);
                    this.selectedTimerTypeText.setText(R.string.edit_timers_once);
                }
            }
            Control.isTimersChanged = false;
            this.numberTimer = 2;
            dfEditorOpen(true);
            TimePicker timePicker = (TimePicker) findViewById(R.id.timePicker1);
            timePicker.setHour(this.timer[this.numberTimer].hour);
            timePicker.setMinute(this.timer[this.numberTimer].minute);
            timePicker.setOnTimeChangedListener(new TimePicker.OnTimeChangedListener() { // from class: com.ddinform.advers.activities.timers.TimersActivity$$ExternalSyntheticLambda11
                @Override // android.widget.TimePicker.OnTimeChangedListener
                public final void onTimeChanged(TimePicker timePicker2, int i, int i2) {
                    this.f$0.m546x2d62f0f3(timePicker2, i, i2);
                }
            });
            if (this.isECO) {
                ((Switch) findViewById(R.id.switch_setupWorkUnlimited)).setChecked(this.timer[this.numberTimer].unlimited);
            }
            setupWeekdayButtons(this.numberTimer);
        }
        return false;
    }

    /* JADX INFO: renamed from: lambda$onClickTimer3$16$com-ddinform-advers-activities-timers-TimersActivity, reason: not valid java name */
    /* synthetic */ void m546x2d62f0f3(TimePicker timePicker, int i, int i2) {
        if (this.isInitialTimePicker3) {
            Control.isTimersChanged = true;
        } else {
            this.isInitialTimePicker3 = true;
        }
    }

    private void setupWeekdayButtons(int i) {
        ToggleButton toggleButton = (ToggleButton) findViewById(R.id.timer_btn_monday);
        ToggleButton toggleButton2 = (ToggleButton) findViewById(R.id.timer_btn_tuesday);
        ToggleButton toggleButton3 = (ToggleButton) findViewById(R.id.timer_btn_wednesday);
        ToggleButton toggleButton4 = (ToggleButton) findViewById(R.id.timer_btn_thursday);
        ToggleButton toggleButton5 = (ToggleButton) findViewById(R.id.timer_btn_friday);
        ToggleButton toggleButton6 = (ToggleButton) findViewById(R.id.timer_btn_saturday);
        ToggleButton toggleButton7 = (ToggleButton) findViewById(R.id.timer_btn_sunday);
        toggleButton.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.timers.TimersActivity$$ExternalSyntheticLambda23
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Control.isTimersChanged = true;
            }
        });
        toggleButton2.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.timers.TimersActivity$$ExternalSyntheticLambda24
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Control.isTimersChanged = true;
            }
        });
        toggleButton3.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.timers.TimersActivity$$ExternalSyntheticLambda25
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Control.isTimersChanged = true;
            }
        });
        toggleButton4.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.timers.TimersActivity$$ExternalSyntheticLambda26
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Control.isTimersChanged = true;
            }
        });
        toggleButton5.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.timers.TimersActivity$$ExternalSyntheticLambda27
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Control.isTimersChanged = true;
            }
        });
        toggleButton6.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.timers.TimersActivity$$ExternalSyntheticLambda28
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Control.isTimersChanged = true;
            }
        });
        toggleButton7.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.timers.TimersActivity$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Control.isTimersChanged = true;
            }
        });
        if (!this.isDragonflyModem) {
            toggleButton.setChecked((this.timer[i].days & 1) == 1);
            toggleButton2.setChecked((this.timer[i].days & 2) == 2);
            toggleButton3.setChecked((this.timer[i].days & 4) == 4);
            toggleButton4.setChecked((this.timer[i].days & 8) == 8);
            toggleButton5.setChecked((this.timer[i].days & 16) == 16);
            toggleButton6.setChecked((this.timer[i].days & 32) == 32);
            toggleButton7.setChecked((this.timer[i].days & 64) == 64);
            return;
        }
        if (i == 0) {
            toggleButton.setChecked(Control.dragonflyTimer1Monday);
            toggleButton2.setChecked(Control.dragonflyTimer1Tuesday);
            toggleButton3.setChecked(Control.dragonflyTimer1Wednesday);
            toggleButton4.setChecked(Control.dragonflyTimer1Thursday);
            toggleButton5.setChecked(Control.dragonflyTimer1Friday);
            toggleButton6.setChecked(Control.dragonflyTimer1Saturday);
            toggleButton7.setChecked(Control.dragonflyTimer1Sunday);
            return;
        }
        if (i == 1) {
            toggleButton.setChecked(Control.dragonflyTimer2Monday);
            toggleButton2.setChecked(Control.dragonflyTimer2Tuesday);
            toggleButton3.setChecked(Control.dragonflyTimer2Wednesday);
            toggleButton4.setChecked(Control.dragonflyTimer2Thursday);
            toggleButton5.setChecked(Control.dragonflyTimer2Friday);
            toggleButton6.setChecked(Control.dragonflyTimer2Saturday);
            toggleButton7.setChecked(Control.dragonflyTimer2Sunday);
            return;
        }
        if (i != 2) {
            return;
        }
        toggleButton.setChecked(Control.dragonflyTimer3Monday);
        toggleButton2.setChecked(Control.dragonflyTimer3Tuesday);
        toggleButton3.setChecked(Control.dragonflyTimer3Wednesday);
        toggleButton4.setChecked(Control.dragonflyTimer3Thursday);
        toggleButton5.setChecked(Control.dragonflyTimer3Friday);
        toggleButton6.setChecked(Control.dragonflyTimer3Saturday);
        toggleButton7.setChecked(Control.dragonflyTimer3Sunday);
    }

    private void setBottomNavClickable(boolean z) {
        this.linearDevicesTab.setClickable(z);
        this.linearHomeTab.setClickable(z);
        this.linearSettingsTab.setClickable(z);
        this.btnDevices.setClickable(z);
        this.btnHome.setClickable(z);
        this.btnSettings.setClickable(z);
        this.textDevicesTab.setClickable(z);
        this.textHomeTab.setClickable(z);
        this.textSettingsTab.setClickable(z);
    }

    private void savePickerToTimer() {
        int i = this.numberTimer;
        if (i >= 0) {
            this.timer[i].days = 0;
            ToggleButton toggleButton = (ToggleButton) findViewById(R.id.timer_btn_monday);
            ToggleButton toggleButton2 = (ToggleButton) findViewById(R.id.timer_btn_tuesday);
            ToggleButton toggleButton3 = (ToggleButton) findViewById(R.id.timer_btn_wednesday);
            ToggleButton toggleButton4 = (ToggleButton) findViewById(R.id.timer_btn_thursday);
            ToggleButton toggleButton5 = (ToggleButton) findViewById(R.id.timer_btn_friday);
            ToggleButton toggleButton6 = (ToggleButton) findViewById(R.id.timer_btn_saturday);
            ToggleButton toggleButton7 = (ToggleButton) findViewById(R.id.timer_btn_sunday);
            if (toggleButton.isChecked()) {
                this.timer[this.numberTimer].days |= 1;
            }
            if (toggleButton2.isChecked()) {
                this.timer[this.numberTimer].days |= 2;
            }
            if (toggleButton3.isChecked()) {
                this.timer[this.numberTimer].days |= 4;
            }
            if (toggleButton4.isChecked()) {
                this.timer[this.numberTimer].days |= 8;
            }
            if (toggleButton5.isChecked()) {
                this.timer[this.numberTimer].days |= 16;
            }
            if (toggleButton6.isChecked()) {
                this.timer[this.numberTimer].days |= 32;
            }
            if (toggleButton7.isChecked()) {
                this.timer[this.numberTimer].days |= 64;
            }
            TimePicker timePicker = (TimePicker) findViewById(R.id.timePicker1);
            this.timer[this.numberTimer].hour = timePicker.getHour();
            this.timer[this.numberTimer].minute = timePicker.getMinute();
            if (this.isDragonflyModem) {
                Log.i(TAG, "numberTimer: " + this.numberTimer);
                int i2 = this.numberTimer;
                if (i2 == 0) {
                    Control.dragonflyTimer1Monday = toggleButton.isChecked();
                    Control.dragonflyTimer1Tuesday = toggleButton2.isChecked();
                    Control.dragonflyTimer1Wednesday = toggleButton3.isChecked();
                    Control.dragonflyTimer1Thursday = toggleButton4.isChecked();
                    Control.dragonflyTimer1Friday = toggleButton5.isChecked();
                    Control.dragonflyTimer1Saturday = toggleButton6.isChecked();
                    Control.dragonflyTimer1Sunday = toggleButton7.isChecked();
                } else if (i2 == 1) {
                    Control.dragonflyTimer2Monday = toggleButton.isChecked();
                    Control.dragonflyTimer2Tuesday = toggleButton2.isChecked();
                    Control.dragonflyTimer2Wednesday = toggleButton3.isChecked();
                    Control.dragonflyTimer2Thursday = toggleButton4.isChecked();
                    Control.dragonflyTimer2Friday = toggleButton5.isChecked();
                    Control.dragonflyTimer2Saturday = toggleButton6.isChecked();
                    Control.dragonflyTimer2Sunday = toggleButton7.isChecked();
                } else if (i2 == 2) {
                    Control.dragonflyTimer3Monday = toggleButton.isChecked();
                    Control.dragonflyTimer3Tuesday = toggleButton2.isChecked();
                    Control.dragonflyTimer3Wednesday = toggleButton3.isChecked();
                    Control.dragonflyTimer3Thursday = toggleButton4.isChecked();
                    Control.dragonflyTimer3Friday = toggleButton5.isChecked();
                    Control.dragonflyTimer3Saturday = toggleButton6.isChecked();
                    Control.dragonflyTimer3Sunday = toggleButton7.isChecked();
                }
            }
            if (this.isECO) {
                Switch r0 = (Switch) findViewById(R.id.switch_setupWorkUnlimited);
                this.timer[0].unlimited = r0.isChecked();
                this.timer[1].unlimited = r0.isChecked();
                this.timer[2].unlimited = r0.isChecked();
            }
        }
    }

    private void onClickPickerCancel(View view) {
        view.setOnTouchListener(new View.OnTouchListener() { // from class: com.ddinform.advers.activities.timers.TimersActivity$$ExternalSyntheticLambda21
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view2, MotionEvent motionEvent) {
                return this.f$0.m540x2f277faf(view2, motionEvent);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$onClickPickerCancel$25$com-ddinform-advers-activities-timers-TimersActivity, reason: not valid java name */
    /* synthetic */ boolean m540x2f277faf(View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            if (Control.isTimersChanged) {
                viewTimersBottomSheetDialog(getSupportFragmentManager(), new DialogExitTimers(), "DialogExitTimers");
            } else {
                findViewById(R.id.linear_timers_picker).setVisibility(8);
                findViewById(R.id.linear_timers_main).setVisibility(0);
                this.btnHome.setClickable(true);
                if (!this.isECO) {
                    setBottomNavClickable(true);
                }
                this.numberTimer = -1;
                Control.isTimersChanged = false;
                this.isInitialTimePicker1 = false;
                this.isInitialTimePicker2 = false;
                this.isInitialTimePicker3 = false;
                dfEditorOpen(false);
            }
        }
        return false;
    }

    private void onClickPickerSave(View view) {
        view.setOnTouchListener(new View.OnTouchListener() { // from class: com.ddinform.advers.activities.timers.TimersActivity$$ExternalSyntheticLambda3
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view2, MotionEvent motionEvent) {
                return this.f$0.m541x6233ad1(view2, motionEvent);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$onClickPickerSave$26$com-ddinform-advers-activities-timers-TimersActivity, reason: not valid java name */
    /* synthetic */ boolean m541x6233ad1(View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            findViewById(R.id.linear_timers_picker).setVisibility(8);
            findViewById(R.id.linear_timers_main).setVisibility(0);
            this.btnHome.setClickable(true);
            if (!this.isECO) {
                setBottomNavClickable(true);
            }
            savePickerToTimer();
            this.numberTimer = -1;
            Log.i(TAG, "onClickPickerSave");
            updateViewTimers();
            Control.isTimersChanged = true;
            onTimersEdited();
            dfEditorOpen(false);
        }
        return false;
    }

    private String timeToString(int i, int i2) {
        return String.format(getString(R.string.timerTime), Integer.valueOf(i), Integer.valueOf(i2));
    }

    public void viewTimersBottomSheetDialog(final FragmentManager fragmentManager, final DialogFragment dialogFragment, final String str) {
        if (fragmentManager == null || dialogFragment == null) {
            return;
        }
        try {
            if (fragmentManager.isDestroyed()) {
                return;
            }
            if (fragmentManager.isStateSaved()) {
                new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.ddinform.advers.activities.timers.TimersActivity$$ExternalSyntheticLambda19
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.m553xdcada785(fragmentManager, dialogFragment, str);
                    }
                });
                return;
            }
            Fragment fragmentFindFragmentByTag = fragmentManager.findFragmentByTag(str);
            if (fragmentFindFragmentByTag == null || !fragmentFindFragmentByTag.isAdded()) {
                FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager.beginTransaction();
                Fragment fragmentFindFragmentByTag2 = fragmentManager.findFragmentByTag(str);
                if (fragmentFindFragmentByTag2 != null) {
                    fragmentTransactionBeginTransaction.remove(fragmentFindFragmentByTag2);
                }
                fragmentTransactionBeginTransaction.addToBackStack(null);
                dialogFragment.show(fragmentTransactionBeginTransaction, str);
            }
        } catch (Exception e) {
            Log.e("DialogUtils", "Error showing dialog: " + e.getMessage());
        }
    }

    /* JADX INFO: renamed from: lambda$viewTimersBottomSheetDialog$27$com-ddinform-advers-activities-timers-TimersActivity, reason: not valid java name */
    /* synthetic */ void m553xdcada785(FragmentManager fragmentManager, DialogFragment dialogFragment, String str) {
        if (fragmentManager.isDestroyed() || fragmentManager.isStateSaved()) {
            return;
        }
        viewTimersBottomSheetDialog(fragmentManager, dialogFragment, str);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        Control.getTimersState = 0;
        Control.isTimersChanged = false;
        isAction = true;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        isAction = false;
        Control.isTimersChanged = false;
        Log.i(TAG, "TIMERS SCREEN CLOSE");
        dfFlushNow();
        if (this.isDragonflyModem && isFinishing()) {
            Control.dragonflyTimer1Monday = false;
            Control.dragonflyTimer1Tuesday = false;
            Control.dragonflyTimer1Wednesday = false;
            Control.dragonflyTimer1Thursday = false;
            Control.dragonflyTimer1Friday = false;
            Control.dragonflyTimer1Saturday = false;
            Control.dragonflyTimer1Sunday = false;
            Control.dragonflyTimer2Monday = false;
            Control.dragonflyTimer2Tuesday = false;
            Control.dragonflyTimer2Wednesday = false;
            Control.dragonflyTimer2Thursday = false;
            Control.dragonflyTimer2Friday = false;
            Control.dragonflyTimer2Saturday = false;
            Control.dragonflyTimer2Sunday = false;
            Control.dragonflyTimer3Monday = false;
            Control.dragonflyTimer3Tuesday = false;
            Control.dragonflyTimer3Wednesday = false;
            Control.dragonflyTimer3Thursday = false;
            Control.dragonflyTimer3Friday = false;
            Control.dragonflyTimer3Saturday = false;
            Control.dragonflyTimer3Sunday = false;
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        dfFlushNow();
        Intent intentTimersToIntent = timersToIntent();
        if (intentTimersToIntent != null) {
            setResult(-1, intentTimersToIntent);
        }
        finish();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
    }
}

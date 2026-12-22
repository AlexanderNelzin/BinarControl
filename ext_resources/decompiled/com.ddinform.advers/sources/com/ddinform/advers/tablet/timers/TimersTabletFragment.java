package com.ddinform.advers.tablet.timers;

import android.app.Activity;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.CompoundButton;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.TimePicker;
import android.widget.ToggleButton;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import com.ddinform.advers.Control;
import com.ddinform.advers.R;
import com.ddinform.advers.utils.domain.Intents;
import com.ddinform.advers.utils.domain.Preferences;
import java.util.ArrayList;
import java.util.List;
import java.util.TimerTask;

/* JADX INFO: loaded from: classes.dex */
public class TimersTabletFragment extends Fragment {
    public static final String BROADCAST_ACTION = "com.ddinform.advers.tablet.timers.TimersTabletFragment";
    private static final String TAG = "TimersTabletFragment";
    public static boolean isAction;
    Activity activity;
    String idDevice;
    View rootView;
    boolean setTimers;
    TextView timeText;
    private Timer[] timer;
    ToggleButton toggleFriday;
    ToggleButton toggleMonday;
    ToggleButton toggleSaturday;
    ToggleButton toggleSunday;
    ToggleButton toggleThursday;
    ToggleButton toggleTuesday;
    ToggleButton toggleWednesday;
    int typeDevice;
    public List<String> timersActivityName = new ArrayList();
    public List<Integer> timersActivityValue = new ArrayList();
    private int numberTimer = -1;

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

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        boolean z;
        this.rootView = layoutInflater.inflate(R.layout.fragment_timers, viewGroup, false);
        DisplayMetrics displayMetrics = new DisplayMetrics();
        this.activity.getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        int i = displayMetrics.widthPixels;
        int i2 = displayMetrics.heightPixels;
        float f = displayMetrics.density;
        Math.min(i / f, i2 / f);
        float f2 = displayMetrics.heightPixels / displayMetrics.ydpi;
        float f3 = displayMetrics.widthPixels / displayMetrics.xdpi;
        double dSqrt = Math.sqrt((f3 * f3) + (f2 * f2));
        this.toggleMonday = (ToggleButton) this.rootView.findViewById(R.id.timer_btn_monday_fragment_timers);
        this.toggleTuesday = (ToggleButton) this.rootView.findViewById(R.id.timer_btn_tuesday_fragment_timers);
        this.toggleWednesday = (ToggleButton) this.rootView.findViewById(R.id.timer_btn_wednesday_fragment_timers);
        this.toggleThursday = (ToggleButton) this.rootView.findViewById(R.id.timer_btn_thursday_fragment_timers);
        this.toggleFriday = (ToggleButton) this.rootView.findViewById(R.id.timer_btn_friday_fragment_timers);
        this.toggleSaturday = (ToggleButton) this.rootView.findViewById(R.id.timer_btn_saturday_fragment_timers);
        this.toggleSunday = (ToggleButton) this.rootView.findViewById(R.id.timer_btn_sunday_fragment_timers);
        if (dSqrt < 10.0d) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.toggleMonday.getLayoutParams();
            marginLayoutParams.setMargins(0, 0, -80, 0);
            this.toggleMonday.setScaleX(0.7f);
            this.toggleMonday.setScaleY(0.7f);
            this.toggleMonday.setLayoutParams(marginLayoutParams);
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) this.toggleTuesday.getLayoutParams();
            marginLayoutParams2.setMargins(0, 0, -80, 0);
            this.toggleTuesday.setScaleX(0.7f);
            this.toggleTuesday.setScaleY(0.7f);
            this.toggleTuesday.setLayoutParams(marginLayoutParams2);
            ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) this.toggleWednesday.getLayoutParams();
            marginLayoutParams3.setMargins(0, 0, -80, 0);
            this.toggleWednesday.setScaleX(0.7f);
            this.toggleWednesday.setScaleY(0.7f);
            this.toggleTuesday.setLayoutParams(marginLayoutParams3);
            ViewGroup.MarginLayoutParams marginLayoutParams4 = (ViewGroup.MarginLayoutParams) this.toggleThursday.getLayoutParams();
            marginLayoutParams4.setMargins(0, 0, -80, 0);
            this.toggleThursday.setScaleX(0.7f);
            this.toggleThursday.setScaleY(0.7f);
            this.toggleThursday.setLayoutParams(marginLayoutParams4);
            ViewGroup.MarginLayoutParams marginLayoutParams5 = (ViewGroup.MarginLayoutParams) this.toggleFriday.getLayoutParams();
            marginLayoutParams5.setMargins(0, 0, -80, 0);
            this.toggleFriday.setScaleX(0.7f);
            this.toggleFriday.setScaleY(0.7f);
            this.toggleFriday.setLayoutParams(marginLayoutParams5);
            ViewGroup.MarginLayoutParams marginLayoutParams6 = (ViewGroup.MarginLayoutParams) this.toggleSaturday.getLayoutParams();
            marginLayoutParams6.setMargins(0, 0, -80, 0);
            this.toggleSaturday.setScaleX(0.7f);
            this.toggleSaturday.setScaleY(0.7f);
            this.toggleSaturday.setLayoutParams(marginLayoutParams6);
            this.toggleSunday.setScaleX(0.7f);
            this.toggleSunday.setScaleY(0.7f);
        }
        this.activity.getWindow().addFlags(Integer.MIN_VALUE);
        this.activity.getWindow().setStatusBarColor(ContextCompat.getColor(this.activity, R.color.background_light_start));
        this.activity.getWindow().setNavigationBarColor(ContextCompat.getColor(this.activity, R.color.background_light_start));
        if (Build.VERSION.SDK_INT >= 26 && ContextCompat.getColor(this.activity, R.color.background_light_start) != -16777216) {
            this.activity.getWindow().getDecorView().setSystemUiVisibility(16);
        }
        TimePicker timePicker = (TimePicker) this.rootView.findViewById(R.id.timePicker1_fragment_timers);
        if (timePicker != null) {
            timePicker.setIs24HourView(true);
        }
        try {
            Bundle arguments = getArguments();
            if (arguments != null && (z = arguments.getBoolean("STATE_CONTRAST_THEME", false))) {
                setContrastView(z);
            }
        } catch (Exception e) {
            e.printStackTrace();
            Log.e(TAG, "state_contrast_theme, exception: " + e);
        }
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            bundleToTimers(arguments2);
        }
        viewTime();
        updateViewTimers();
        return this.rootView;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
    }

    public TimersTabletFragment(Activity activity) {
        this.activity = activity;
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        isAction = true;
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        isAction = false;
        Control.showLoadTimersToastOnce = true;
        Control.showSendTimersToastOnce = true;
        Control.isCheckTimersSet = false;
        Control.isTimersChanged = false;
        Control.isTimersClosed = true;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        getActivity().getSupportFragmentManager().beginTransaction().remove(this).commit();
    }

    public void onClickSave(final View view) {
        new java.util.Timer().schedule(new TimerTask() { // from class: com.ddinform.advers.tablet.timers.TimersTabletFragment.1
            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                Intent intentTimersToIntent = TimersTabletFragment.this.timersToIntent();
                if (intentTimersToIntent != null) {
                    TimersTabletFragment.this.activity.setResult(-1, intentTimersToIntent);
                    Log.e(TimersTabletFragment.TAG, "ZAHOD");
                }
                if (view != null) {
                    ((InputMethodManager) TimersTabletFragment.this.activity.getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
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
        TextView textView = (TextView) this.rootView.findViewById(R.id.text_timer1_time_fragment_timers);
        if (textView != null) {
            textView.setTextColor(i2);
        }
        TextView textView2 = (TextView) this.rootView.findViewById(R.id.text_timer2_time_fragment_timers);
        if (textView2 != null) {
            textView2.setTextColor(i2);
        }
        TextView textView3 = (TextView) this.rootView.findViewById(R.id.text_timer3_time_fragment_timers);
        if (textView3 != null) {
            textView3.setTextColor(i2);
        }
        TextView textView4 = (TextView) this.rootView.findViewById(R.id.text_timer1_weekdays_fragment_timers);
        if (textView4 != null) {
            textView4.setTextColor(i2);
        }
        TextView textView5 = (TextView) this.rootView.findViewById(R.id.text_timer2_weekdays_fragment_timers);
        if (textView5 != null) {
            textView5.setTextColor(i2);
        }
        TextView textView6 = (TextView) this.rootView.findViewById(R.id.text_timer3_weekdays_fragment_timers);
        if (textView6 != null) {
            textView6.setTextColor(i2);
        }
        TextView textView7 = (TextView) this.rootView.findViewById(R.id.text_timerDoNotReset_fragment_timers);
        if (textView7 != null) {
            textView7.setTextColor(i2);
        }
        TextView textView8 = (TextView) this.rootView.findViewById(R.id.cancel_timerPicker_fragment_timers);
        if (textView8 != null) {
            textView8.setTextColor(i2);
        }
        TextView textView9 = (TextView) this.rootView.findViewById(R.id.save_timerPicker_fragment_timers);
        if (textView9 != null) {
            textView9.setTextColor(i2);
        }
        TextView textView10 = (TextView) this.rootView.findViewById(R.id.timers_alwaysRepeats_fragment_timers);
        if (textView10 != null) {
            textView10.setTextColor(i2);
        }
        TextView textView11 = (TextView) this.rootView.findViewById(R.id.timers_weekday_fragment_timers);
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
            Intent intent = new Intent(Intents.MAIN_BROADCAST_ACTION);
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
            } else {
                intent.putExtra(Intents.INTENT_TIMER_3_ON, 0);
            }
            Log.e(TAG, "RESULT INTENT TIMERS" + intent);
            this.activity.sendBroadcast(intent);
            return intent;
        } catch (Exception e) {
            e.printStackTrace();
            Log.e(TAG, "timersToIntent, exception: " + e);
            return null;
        }
    }

    public void bundleToTimers(Bundle bundle) {
        try {
            boolean z = true;
            boolean z2 = bundle.getInt(Intents.INTENT_TIMERS_UNLIMITED, -1) == 1;
            this.timer = new Timer[3];
            for (int i = 0; i < 3; i++) {
                this.timer[i] = new Timer();
            }
            this.timer[0].unlimited = z2;
            this.timer[1].unlimited = z2;
            this.timer[2].unlimited = z2;
            this.timer[0].days = bundle.getInt(Intents.INTENT_TIMER_1_DAY, 0);
            this.timer[1].days = bundle.getInt(Intents.INTENT_TIMER_2_DAY, 0);
            this.timer[2].days = bundle.getInt(Intents.INTENT_TIMER_3_DAY, 0);
            this.timer[0].hour = bundle.getInt(Intents.INTENT_TIMER_1_HOUR, 7);
            this.timer[0].minute = bundle.getInt(Intents.INTENT_TIMER_1_MINUTE, 0);
            this.timer[1].hour = bundle.getInt(Intents.INTENT_TIMER_2_HOUR, 7);
            this.timer[1].minute = bundle.getInt(Intents.INTENT_TIMER_2_MINUTE, 0);
            this.timer[2].hour = bundle.getInt(Intents.INTENT_TIMER_3_HOUR, 7);
            this.timer[2].minute = bundle.getInt(Intents.INTENT_TIMER_3_MINUTE, 0);
            this.timer[0].isOn = bundle.getInt(Intents.INTENT_TIMER_1_ON, 0) == 1;
            this.timer[1].isOn = bundle.getInt(Intents.INTENT_TIMER_2_ON, 0) == 1;
            Timer timer = this.timer[2];
            if (bundle.getInt(Intents.INTENT_TIMER_3_ON, 0) != 1) {
                z = false;
            }
            timer.isOn = z;
            this.setTimers = bundle.getBoolean(Intents.INTENT_SET_TIMERES);
            this.idDevice = bundle.getString(Intents.INTENT_ID_DEVICE);
            this.timersActivityValue = bundle.getIntegerArrayList(Intents.INTENT_TIMERS_VALUE);
            this.timersActivityName = bundle.getStringArrayList(Intents.INTENT_TIMERS_VALUE);
        } catch (Exception e) {
            e.printStackTrace();
            Log.e(TAG, "bundleToTimers, exception: " + e);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v12, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v20, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v4, types: [boolean, int] */
    public static Bundle preferencesToBundle(SharedPreferences sharedPreferences) {
        try {
            Bundle bundle = new Bundle();
            bundle.putInt(Intents.INTENT_TIMERS_UNLIMITED, sharedPreferences.getInt(Preferences.KEY_TIMERS_UNLIMITED, 0));
            ?? r1 = sharedPreferences.getBoolean(Preferences.KEY_TIMER_1_MONDAY, false);
            int i = r1;
            if (sharedPreferences.getBoolean(Preferences.KEY_TIMER_1_TUESDAY, false)) {
                i = r1 + 2;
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
            bundle.putInt(Intents.INTENT_TIMER_1_DAY, i6);
            ?? r2 = sharedPreferences.getBoolean(Preferences.KEY_TIMER_2_MONDAY, false);
            int i7 = r2;
            if (sharedPreferences.getBoolean(Preferences.KEY_TIMER_2_TUESDAY, false)) {
                i7 = r2 + 2;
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
            bundle.putInt(Intents.INTENT_TIMER_2_DAY, i12);
            ?? r3 = sharedPreferences.getBoolean(Preferences.KEY_TIMER_3_MONDAY, false);
            int i13 = r3;
            if (sharedPreferences.getBoolean(Preferences.KEY_TIMER_3_TUESDAY, false)) {
                i13 = r3 + 2;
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
            bundle.putInt(Intents.INTENT_TIMER_3_DAY, i18);
            bundle.putInt(Intents.INTENT_TIMER_1_HOUR, sharedPreferences.getInt(Preferences.KEY_TIMER_1_HOUR, 0));
            bundle.putInt(Intents.INTENT_TIMER_2_HOUR, sharedPreferences.getInt(Preferences.KEY_TIMER_2_HOUR, 0));
            bundle.putInt(Intents.INTENT_TIMER_3_HOUR, sharedPreferences.getInt(Preferences.KEY_TIMER_3_HOUR, 0));
            bundle.putInt(Intents.INTENT_TIMER_1_MINUTE, sharedPreferences.getInt(Preferences.KEY_TIMER_1_MINUTE, 0));
            bundle.putInt(Intents.INTENT_TIMER_2_MINUTE, sharedPreferences.getInt(Preferences.KEY_TIMER_2_MINUTE, 0));
            bundle.putInt(Intents.INTENT_TIMER_3_MINUTE, sharedPreferences.getInt(Preferences.KEY_TIMER_3_MINUTE, 0));
            bundle.putInt(Intents.INTENT_TIMER_1_ON, sharedPreferences.getBoolean(Preferences.KEY_TIMER_1_ON, false) ? 1 : 0);
            bundle.putInt(Intents.INTENT_TIMER_2_ON, sharedPreferences.getBoolean(Preferences.KEY_TIMER_2_ON, false) ? 1 : 0);
            bundle.putInt(Intents.INTENT_TIMER_3_ON, sharedPreferences.getBoolean(Preferences.KEY_TIMER_3_ON, false) ? 1 : 0);
            return bundle;
        } catch (Exception e) {
            e.printStackTrace();
            Log.e(TAG, "preferencesToBundle, exception: " + e);
            return null;
        }
    }

    public static boolean bundleToPreferences(SharedPreferences sharedPreferences, Bundle bundle) {
        try {
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            int i = bundle.getInt(Intents.INTENT_TIMERS_UNLIMITED, -1);
            if (i != -1) {
                editorEdit.putInt(Preferences.KEY_TIMERS_UNLIMITED, i);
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
            }
            int i5 = bundle.getInt(Intents.INTENT_TIMER_1_HOUR, -1);
            if (i5 != -1) {
                editorEdit.putInt(Preferences.KEY_TIMER_1_HOUR, i5);
            }
            int i6 = bundle.getInt(Intents.INTENT_TIMER_2_HOUR, -1);
            if (i6 != -1) {
                editorEdit.putInt(Preferences.KEY_TIMER_2_HOUR, i6);
            }
            int i7 = bundle.getInt(Intents.INTENT_TIMER_3_HOUR, -1);
            if (i7 != -1) {
                editorEdit.putInt(Preferences.KEY_TIMER_3_HOUR, i7);
            }
            int i8 = bundle.getInt(Intents.INTENT_TIMER_1_MINUTE, -1);
            if (i8 != -1) {
                editorEdit.putInt(Preferences.KEY_TIMER_1_MINUTE, i8);
            }
            int i9 = bundle.getInt(Intents.INTENT_TIMER_2_MINUTE, -1);
            if (i9 != -1) {
                editorEdit.putInt(Preferences.KEY_TIMER_2_MINUTE, i9);
            }
            int i10 = bundle.getInt(Intents.INTENT_TIMER_3_MINUTE, -1);
            if (i10 != -1) {
                editorEdit.putInt(Preferences.KEY_TIMER_3_MINUTE, i10);
            }
            int i11 = bundle.getInt(Intents.INTENT_TIMER_1_ON, -1);
            if (i11 != -1) {
                editorEdit.putBoolean(Preferences.KEY_TIMER_1_ON, i11 == 1);
            }
            int i12 = bundle.getInt(Intents.INTENT_TIMER_2_ON, -1);
            if (i12 != -1) {
                editorEdit.putBoolean(Preferences.KEY_TIMER_2_ON, i12 == 1);
            }
            int i13 = bundle.getInt(Intents.INTENT_TIMER_3_ON, -1);
            if (i13 != -1) {
                editorEdit.putBoolean(Preferences.KEY_TIMER_3_ON, i13 == 1);
            }
            editorEdit.apply();
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            Log.e(TAG, "bundleToPreferences, exception: " + e);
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
        String string;
        String str3;
        String string2;
        try {
            TextView textView = (TextView) this.activity.findViewById(R.id.text_timer1_weekdays_fragment_timers);
            String string3 = "";
            if (textView != null) {
                if ((this.timer[0].days & 1) == 1) {
                    str3 = "" + getString(R.string.timers_mo);
                } else {
                    str3 = "";
                }
                if ((this.timer[0].days & 2) == 2) {
                    str3 = str3 + getString(R.string.timers_tu);
                }
                if ((this.timer[0].days & 4) == 4) {
                    str3 = str3 + getString(R.string.timers_we);
                }
                if ((this.timer[0].days & 8) == 8) {
                    str3 = str3 + getString(R.string.timers_th);
                }
                if ((this.timer[0].days & 16) == 16) {
                    str3 = str3 + getString(R.string.timers_fr);
                }
                if ((this.timer[0].days & 32) == 32) {
                    str3 = str3 + getString(R.string.timers_sa);
                }
                if ((this.timer[0].days & 64) == 64) {
                    str3 = str3 + getString(R.string.timers_su);
                }
                if (str3.length() >= 4) {
                    string2 = str3.substring(0, str3.length() - 2);
                } else if (this.timer[0].unlimited) {
                    string2 = "";
                } else {
                    string2 = getString(R.string.timers_once);
                }
                if (this.timer[0].unlimited) {
                    if (string2.length() == 0) {
                        string2 = string2 + getString(R.string.timers_everyday);
                    } else {
                        string2 = string2 + getString(R.string.timers_always);
                    }
                }
                textView.setText(string2);
                if (this.timer[0].isOn) {
                    textView.setAlpha(1.0f);
                } else {
                    textView.setAlpha(0.45f);
                }
            }
            TextView textView2 = (TextView) this.rootView.findViewById(R.id.text_timer2_weekdays_fragment_timers);
            if (textView2 != null) {
                if ((this.timer[1].days & 1) == 1) {
                    str2 = "" + getString(R.string.timers_mo);
                } else {
                    str2 = "";
                }
                if ((this.timer[1].days & 2) == 2) {
                    str2 = str2 + getString(R.string.timers_tu);
                }
                if ((this.timer[1].days & 4) == 4) {
                    str2 = str2 + getString(R.string.timers_we);
                }
                if ((this.timer[1].days & 8) == 8) {
                    str2 = str2 + getString(R.string.timers_th);
                }
                if ((this.timer[1].days & 16) == 16) {
                    str2 = str2 + getString(R.string.timers_fr);
                }
                if ((this.timer[1].days & 32) == 32) {
                    str2 = str2 + getString(R.string.timers_sa);
                }
                if ((this.timer[1].days & 64) == 64) {
                    str2 = str2 + getString(R.string.timers_su);
                }
                if (str2.length() >= 4) {
                    string = str2.substring(0, str2.length() - 2);
                } else if (this.timer[1].unlimited) {
                    string = "";
                } else {
                    string = getString(R.string.timers_once);
                }
                if (this.timer[1].unlimited) {
                    if (string.length() == 0) {
                        string = string + getString(R.string.timers_everyday);
                    } else {
                        string = string + getString(R.string.timers_always);
                    }
                }
                textView2.setText(string);
                if (this.timer[1].isOn) {
                    textView2.setAlpha(1.0f);
                } else {
                    textView2.setAlpha(0.45f);
                }
            }
            TextView textView3 = (TextView) this.rootView.findViewById(R.id.text_timer3_weekdays_fragment_timers);
            if (textView3 != null) {
                if ((this.timer[2].days & 1) == 1) {
                    str = "" + getString(R.string.timers_mo);
                } else {
                    str = "";
                }
                if ((this.timer[2].days & 2) == 2) {
                    str = str + getString(R.string.timers_tu);
                }
                if ((this.timer[2].days & 4) == 4) {
                    str = str + getString(R.string.timers_we);
                }
                if ((this.timer[2].days & 8) == 8) {
                    str = str + getString(R.string.timers_th);
                }
                if ((this.timer[2].days & 16) == 16) {
                    str = str + getString(R.string.timers_fr);
                }
                if ((this.timer[2].days & 32) == 32) {
                    str = str + getString(R.string.timers_sa);
                }
                if ((this.timer[2].days & 64) == 64) {
                    str = str + getString(R.string.timers_su);
                }
                if (str.length() >= 4) {
                    string3 = str.substring(0, str.length() - 2);
                } else if (!this.timer[2].unlimited) {
                    string3 = getString(R.string.timers_once);
                }
                if (this.timer[2].unlimited) {
                    if (string3.length() == 0) {
                        string3 = string3 + getString(R.string.timers_everyday);
                    } else {
                        string3 = string3 + getString(R.string.timers_always);
                    }
                }
                textView3.setText(string3);
                if (this.timer[2].isOn) {
                    textView3.setAlpha(1.0f);
                } else {
                    textView3.setAlpha(0.45f);
                }
            }
            TextView textView4 = (TextView) this.rootView.findViewById(R.id.text_timer1_time_fragment_timers);
            if (textView4 != null) {
                textView4.setText(timeToString(this.timer[0].hour, this.timer[0].minute));
                if (this.timer[0].isOn) {
                    textView4.setAlpha(1.0f);
                } else {
                    textView4.setAlpha(0.45f);
                }
            }
            TextView textView5 = (TextView) this.rootView.findViewById(R.id.text_timer2_time_fragment_timers);
            if (textView5 != null) {
                textView5.setText(timeToString(this.timer[1].hour, this.timer[1].minute));
                if (this.timer[1].isOn) {
                    textView5.setAlpha(1.0f);
                } else {
                    textView5.setAlpha(0.45f);
                }
            }
            TextView textView6 = (TextView) this.rootView.findViewById(R.id.text_timer3_time_fragment_timers);
            if (textView6 != null) {
                textView6.setText(timeToString(this.timer[2].hour, this.timer[2].minute));
                if (this.timer[2].isOn) {
                    textView6.setAlpha(1.0f);
                } else {
                    textView6.setAlpha(0.45f);
                }
            }
            Switch r0 = (Switch) this.rootView.findViewById(R.id.switch_timer1_on_fragment_timers);
            if (r0 != null) {
                r0.setChecked(this.timer[0].isOn);
                r0.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.tablet.timers.TimersTabletFragment$$ExternalSyntheticLambda0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        Control.isTimersChanged = true;
                    }
                });
            }
            Switch r1 = (Switch) this.rootView.findViewById(R.id.switch_timer2_on_fragment_timers);
            if (r1 != null) {
                r1.setChecked(this.timer[1].isOn);
                r1.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.tablet.timers.TimersTabletFragment$$ExternalSyntheticLambda5
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        Control.isTimersChanged = true;
                    }
                });
            }
            Switch r2 = (Switch) this.rootView.findViewById(R.id.switch_timer3_on_fragment_timers);
            if (r2 != null) {
                r2.setChecked(this.timer[2].isOn);
                r2.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.tablet.timers.TimersTabletFragment$$ExternalSyntheticLambda6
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

    private void viewTime() {
        onClickTimer1(this.rootView.findViewById(R.id.layout_timer1_fragment_timers));
        onClickTimer2(this.rootView.findViewById(R.id.layout_timer2_fragment_timers));
        onClickTimer3(this.rootView.findViewById(R.id.layout_timer3_fragment_timers));
        onClickPickerCancel(this.rootView.findViewById(R.id.cancel_timerPicker_fragment_timers));
        onClickPickerSave(this.rootView.findViewById(R.id.save_timerPicker_fragment_timers));
        Switch r0 = (Switch) this.rootView.findViewById(R.id.switch_timer1_on_fragment_timers);
        r0.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.tablet.timers.TimersTabletFragment$$ExternalSyntheticLambda10
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Control.isTimersChanged = true;
            }
        });
        r0.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.ddinform.advers.tablet.timers.TimersTabletFragment$$ExternalSyntheticLambda11
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                this.f$0.m988x6d98b163(compoundButton, z);
            }
        });
        Switch r1 = (Switch) this.rootView.findViewById(R.id.switch_timer2_on_fragment_timers);
        r1.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.tablet.timers.TimersTabletFragment$$ExternalSyntheticLambda12
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Control.isTimersChanged = true;
            }
        });
        r1.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.ddinform.advers.tablet.timers.TimersTabletFragment$$ExternalSyntheticLambda13
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                this.f$0.m989x70055721(compoundButton, z);
            }
        });
        Switch r2 = (Switch) this.rootView.findViewById(R.id.switch_timer3_on_fragment_timers);
        r2.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.tablet.timers.TimersTabletFragment$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Control.isTimersChanged = true;
            }
        });
        r2.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.ddinform.advers.tablet.timers.TimersTabletFragment$$ExternalSyntheticLambda2
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                this.f$0.m990x7271fcdf(compoundButton, z);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$viewTime$4$com-ddinform-advers-tablet-timers-TimersTabletFragment, reason: not valid java name */
    /* synthetic */ void m988x6d98b163(CompoundButton compoundButton, boolean z) {
        this.timer[0].isOn = z;
        updateViewTimers();
        onClickSave(this.rootView);
    }

    /* JADX INFO: renamed from: lambda$viewTime$6$com-ddinform-advers-tablet-timers-TimersTabletFragment, reason: not valid java name */
    /* synthetic */ void m989x70055721(CompoundButton compoundButton, boolean z) {
        this.timer[1].isOn = z;
        updateViewTimers();
        onClickSave(this.rootView);
    }

    /* JADX INFO: renamed from: lambda$viewTime$8$com-ddinform-advers-tablet-timers-TimersTabletFragment, reason: not valid java name */
    /* synthetic */ void m990x7271fcdf(CompoundButton compoundButton, boolean z) {
        this.timer[2].isOn = z;
        updateViewTimers();
        onClickSave(this.rootView);
    }

    private void onClickTimer1(View view) {
        view.setOnTouchListener(new View.OnTouchListener() { // from class: com.ddinform.advers.tablet.timers.TimersTabletFragment$$ExternalSyntheticLambda3
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view2, MotionEvent motionEvent) {
                return this.f$0.m985x63ee2f75(view2, motionEvent);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$onClickTimer1$9$com-ddinform-advers-tablet-timers-TimersTabletFragment, reason: not valid java name */
    /* synthetic */ boolean m985x63ee2f75(View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            this.rootView.findViewById(R.id.linear_timers_picker_fragment_timers).setVisibility(0);
            this.rootView.findViewById(R.id.linear_timers_main_fragment_timers).setVisibility(8);
            this.numberTimer = 0;
            TimePicker timePicker = (TimePicker) this.rootView.findViewById(R.id.timePicker1_fragment_timers);
            timePicker.setHour(this.timer[this.numberTimer].hour);
            timePicker.setMinute(this.timer[this.numberTimer].minute);
            ((Switch) this.rootView.findViewById(R.id.switch_setupWorkUnlimitedTimers_fragment_timers)).setChecked(this.timer[this.numberTimer].unlimited);
            this.toggleMonday = (ToggleButton) this.rootView.findViewById(R.id.timer_btn_monday_fragment_timers);
            this.toggleTuesday = (ToggleButton) this.rootView.findViewById(R.id.timer_btn_tuesday_fragment_timers);
            this.toggleWednesday = (ToggleButton) this.rootView.findViewById(R.id.timer_btn_wednesday_fragment_timers);
            this.toggleThursday = (ToggleButton) this.rootView.findViewById(R.id.timer_btn_thursday_fragment_timers);
            this.toggleFriday = (ToggleButton) this.rootView.findViewById(R.id.timer_btn_friday_fragment_timers);
            this.toggleSaturday = (ToggleButton) this.rootView.findViewById(R.id.timer_btn_saturday_fragment_timers);
            this.toggleSunday = (ToggleButton) this.rootView.findViewById(R.id.timer_btn_sunday_fragment_timers);
            this.toggleMonday.setChecked((this.timer[this.numberTimer].days & 1) == 1);
            this.toggleTuesday.setChecked((this.timer[this.numberTimer].days & 2) == 2);
            this.toggleWednesday.setChecked((this.timer[this.numberTimer].days & 4) == 4);
            this.toggleThursday.setChecked((this.timer[this.numberTimer].days & 8) == 8);
            this.toggleFriday.setChecked((this.timer[this.numberTimer].days & 16) == 16);
            this.toggleSaturday.setChecked((this.timer[this.numberTimer].days & 32) == 32);
            this.toggleSunday.setChecked((this.timer[this.numberTimer].days & 64) == 64);
        }
        return false;
    }

    private void onClickTimer2(View view) {
        view.setOnTouchListener(new View.OnTouchListener() { // from class: com.ddinform.advers.tablet.timers.TimersTabletFragment$$ExternalSyntheticLambda9
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view2, MotionEvent motionEvent) {
                return this.f$0.m986xc744ea38(view2, motionEvent);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$onClickTimer2$10$com-ddinform-advers-tablet-timers-TimersTabletFragment, reason: not valid java name */
    /* synthetic */ boolean m986xc744ea38(View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            this.rootView.findViewById(R.id.linear_timers_picker_fragment_timers).setVisibility(0);
            this.rootView.findViewById(R.id.linear_timers_main_fragment_timers).setVisibility(8);
            this.numberTimer = 1;
            TimePicker timePicker = (TimePicker) this.rootView.findViewById(R.id.timePicker1_fragment_timers);
            timePicker.setHour(this.timer[this.numberTimer].hour);
            timePicker.setMinute(this.timer[this.numberTimer].minute);
            ((Switch) this.rootView.findViewById(R.id.switch_setupWorkUnlimitedTimers_fragment_timers)).setChecked(this.timer[this.numberTimer].unlimited);
            this.toggleMonday = (ToggleButton) this.rootView.findViewById(R.id.timer_btn_monday_fragment_timers);
            this.toggleTuesday = (ToggleButton) this.rootView.findViewById(R.id.timer_btn_tuesday_fragment_timers);
            this.toggleWednesday = (ToggleButton) this.rootView.findViewById(R.id.timer_btn_wednesday_fragment_timers);
            this.toggleThursday = (ToggleButton) this.rootView.findViewById(R.id.timer_btn_thursday_fragment_timers);
            this.toggleFriday = (ToggleButton) this.rootView.findViewById(R.id.timer_btn_friday_fragment_timers);
            this.toggleSaturday = (ToggleButton) this.rootView.findViewById(R.id.timer_btn_saturday_fragment_timers);
            this.toggleSunday = (ToggleButton) this.rootView.findViewById(R.id.timer_btn_sunday_fragment_timers);
            this.toggleMonday.setChecked((this.timer[this.numberTimer].days & 1) == 1);
            this.toggleTuesday.setChecked((this.timer[this.numberTimer].days & 2) == 2);
            this.toggleWednesday.setChecked((this.timer[this.numberTimer].days & 4) == 4);
            this.toggleThursday.setChecked((this.timer[this.numberTimer].days & 8) == 8);
            this.toggleFriday.setChecked((this.timer[this.numberTimer].days & 16) == 16);
            this.toggleSaturday.setChecked((this.timer[this.numberTimer].days & 32) == 32);
            this.toggleSunday.setChecked((this.timer[this.numberTimer].days & 64) == 64);
        }
        return false;
    }

    private void onClickTimer3(View view) {
        view.setOnTouchListener(new View.OnTouchListener() { // from class: com.ddinform.advers.tablet.timers.TimersTabletFragment$$ExternalSyntheticLambda4
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view2, MotionEvent motionEvent) {
                return this.f$0.m987xd93109d8(view2, motionEvent);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$onClickTimer3$11$com-ddinform-advers-tablet-timers-TimersTabletFragment, reason: not valid java name */
    /* synthetic */ boolean m987xd93109d8(View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            this.rootView.findViewById(R.id.linear_timers_picker_fragment_timers).setVisibility(0);
            this.rootView.findViewById(R.id.linear_timers_main_fragment_timers).setVisibility(8);
            this.numberTimer = 2;
            TimePicker timePicker = (TimePicker) this.rootView.findViewById(R.id.timePicker1_fragment_timers);
            timePicker.setHour(this.timer[this.numberTimer].hour);
            timePicker.setMinute(this.timer[this.numberTimer].minute);
            ((Switch) this.rootView.findViewById(R.id.switch_setupWorkUnlimitedTimers_fragment_timers)).setChecked(this.timer[this.numberTimer].unlimited);
            this.toggleMonday = (ToggleButton) this.rootView.findViewById(R.id.timer_btn_monday_fragment_timers);
            this.toggleTuesday = (ToggleButton) this.rootView.findViewById(R.id.timer_btn_tuesday_fragment_timers);
            this.toggleWednesday = (ToggleButton) this.rootView.findViewById(R.id.timer_btn_wednesday_fragment_timers);
            this.toggleThursday = (ToggleButton) this.rootView.findViewById(R.id.timer_btn_thursday_fragment_timers);
            this.toggleFriday = (ToggleButton) this.rootView.findViewById(R.id.timer_btn_friday_fragment_timers);
            this.toggleSaturday = (ToggleButton) this.rootView.findViewById(R.id.timer_btn_saturday_fragment_timers);
            this.toggleSunday = (ToggleButton) this.rootView.findViewById(R.id.timer_btn_sunday_fragment_timers);
            this.toggleMonday.setChecked((this.timer[this.numberTimer].days & 1) == 1);
            this.toggleTuesday.setChecked((this.timer[this.numberTimer].days & 2) == 2);
            this.toggleWednesday.setChecked((this.timer[this.numberTimer].days & 4) == 4);
            this.toggleThursday.setChecked((this.timer[this.numberTimer].days & 8) == 8);
            this.toggleFriday.setChecked((this.timer[this.numberTimer].days & 16) == 16);
            this.toggleSaturday.setChecked((this.timer[this.numberTimer].days & 32) == 32);
            this.toggleSunday.setChecked((this.timer[this.numberTimer].days & 64) == 64);
        }
        return false;
    }

    private void onClickPickerCancel(View view) {
        view.setOnTouchListener(new View.OnTouchListener() { // from class: com.ddinform.advers.tablet.timers.TimersTabletFragment$$ExternalSyntheticLambda8
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view2, MotionEvent motionEvent) {
                return this.f$0.m983x58e57651(view2, motionEvent);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$onClickPickerCancel$12$com-ddinform-advers-tablet-timers-TimersTabletFragment, reason: not valid java name */
    /* synthetic */ boolean m983x58e57651(View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            this.rootView.findViewById(R.id.linear_timers_picker_fragment_timers).setVisibility(8);
            this.rootView.findViewById(R.id.linear_timers_main_fragment_timers).setVisibility(0);
            Control.isTimersChanged = false;
            this.numberTimer = -1;
        }
        return false;
    }

    private void onClickPickerSave(View view) {
        view.setOnTouchListener(new View.OnTouchListener() { // from class: com.ddinform.advers.tablet.timers.TimersTabletFragment$$ExternalSyntheticLambda7
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view2, MotionEvent motionEvent) {
                return this.f$0.m984x5fdef0f3(view2, motionEvent);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$onClickPickerSave$13$com-ddinform-advers-tablet-timers-TimersTabletFragment, reason: not valid java name */
    /* synthetic */ boolean m984x5fdef0f3(View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            this.rootView.findViewById(R.id.linear_timers_picker_fragment_timers).setVisibility(8);
            this.rootView.findViewById(R.id.linear_timers_main_fragment_timers).setVisibility(0);
            int i = this.numberTimer;
            if (i >= 0) {
                this.timer[i].days = 0;
                this.toggleMonday = (ToggleButton) this.rootView.findViewById(R.id.timer_btn_monday_fragment_timers);
                this.toggleTuesday = (ToggleButton) this.rootView.findViewById(R.id.timer_btn_tuesday_fragment_timers);
                this.toggleWednesday = (ToggleButton) this.rootView.findViewById(R.id.timer_btn_wednesday_fragment_timers);
                this.toggleThursday = (ToggleButton) this.rootView.findViewById(R.id.timer_btn_thursday_fragment_timers);
                this.toggleFriday = (ToggleButton) this.rootView.findViewById(R.id.timer_btn_friday_fragment_timers);
                this.toggleSaturday = (ToggleButton) this.rootView.findViewById(R.id.timer_btn_saturday_fragment_timers);
                this.toggleSunday = (ToggleButton) this.rootView.findViewById(R.id.timer_btn_sunday_fragment_timers);
                if (this.toggleMonday.isChecked()) {
                    this.timer[this.numberTimer].days |= 1;
                }
                if (this.toggleTuesday.isChecked()) {
                    this.timer[this.numberTimer].days |= 2;
                }
                if (this.toggleWednesday.isChecked()) {
                    this.timer[this.numberTimer].days |= 4;
                }
                if (this.toggleThursday.isChecked()) {
                    Timer timer = this.timer[this.numberTimer];
                    timer.days = 8 | timer.days;
                }
                if (this.toggleFriday.isChecked()) {
                    this.timer[this.numberTimer].days |= 16;
                }
                if (this.toggleSaturday.isChecked()) {
                    this.timer[this.numberTimer].days |= 32;
                }
                if (this.toggleSunday.isChecked()) {
                    this.timer[this.numberTimer].days |= 64;
                }
                TimePicker timePicker = (TimePicker) this.rootView.findViewById(R.id.timePicker1_fragment_timers);
                this.timer[this.numberTimer].hour = timePicker.getHour();
                this.timer[this.numberTimer].minute = timePicker.getMinute();
                Switch r5 = (Switch) this.rootView.findViewById(R.id.switch_setupWorkUnlimitedTimers_fragment_timers);
                this.timer[0].unlimited = r5.isChecked();
                this.timer[1].unlimited = r5.isChecked();
                this.timer[2].unlimited = r5.isChecked();
            }
            this.numberTimer = -1;
            updateViewTimers();
            Control.isTimersChanged = true;
            onClickSave(this.rootView);
        }
        return false;
    }

    private String timeToString(int i, int i2) {
        if (!Control.is12H) {
            return String.format(getString(R.string.timerTime), Integer.valueOf(i), Integer.valueOf(i2));
        }
        if (i > 12) {
            return String.format(getString(R.string.timerTime), Integer.valueOf(i - 12), Integer.valueOf(i2)) + " pm";
        }
        return String.format(getString(R.string.timerTime), Integer.valueOf(i), Integer.valueOf(i2)) + " am";
    }

    public void onClickCancel() {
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

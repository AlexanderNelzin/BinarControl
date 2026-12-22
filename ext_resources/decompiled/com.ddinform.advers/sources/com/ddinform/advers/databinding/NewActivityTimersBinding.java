package com.ddinform.advers.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.TimePicker;
import android.widget.ToggleButton;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.ddinform.advers.R;
import com.ddinform.advers.utils.blur.BlurLayout;

/* JADX INFO: loaded from: classes.dex */
public final class NewActivityTimersBinding implements ViewBinding {
    public final View activeTabDevicesIndicator;
    public final View activeTabHomeIndicator;
    public final View activeTabSettingsIndicator;
    public final View activeTabTimersIndicator;
    public final ImageButton btnDevicesTab;
    public final ImageButton btnHome;
    public final ImageButton btnSetup;
    public final ImageButton btnTimer;
    public final TextView cancelTimerPicker;
    public final ImageView chevronBack;
    public final LinearLayout layoutDown;
    public final LinearLayout layoutTimer1;
    public final LinearLayout layoutTimer2;
    public final LinearLayout layoutTimer3;
    public final LinearLayout linearLayoutBtnHome;
    public final LinearLayout linearLayoutDevicesTab;
    public final LinearLayout linearLayoutSettingsTab;
    public final LinearLayout linearTimersMain;
    public final LinearLayout linearTimersPicker;
    private final RelativeLayout rootView;
    public final Button saveTimerPicker;
    public final ImageView selectedTimerTypeIcon;
    public final TextView selectedTimerTypeText;
    public final Switch switchTimer1On;
    public final Switch switchTimer2On;
    public final Switch switchTimer3On;
    public final TextView tabTimersOnce;
    public final TextView tabTimersRepeate;
    public final TextView textBtnDevices;
    public final TextView textBtnHome;
    public final TextView textBtnSettings;
    public final TextView textTimer1Time;
    public final TextView textTimer1Weekdays;
    public final TextView textTimer1WeekdaysFriday;
    public final TextView textTimer1WeekdaysMonday;
    public final TextView textTimer1WeekdaysSaturday;
    public final TextView textTimer1WeekdaysSunday;
    public final TextView textTimer1WeekdaysThursday;
    public final TextView textTimer1WeekdaysTuesday;
    public final TextView textTimer1WeekdaysWednesday;
    public final TextView textTimer2Time;
    public final TextView textTimer2Weekdays;
    public final TextView textTimer2WeekdaysFriday;
    public final TextView textTimer2WeekdaysMonday;
    public final TextView textTimer2WeekdaysSaturday;
    public final TextView textTimer2WeekdaysSunday;
    public final TextView textTimer2WeekdaysThursday;
    public final TextView textTimer2WeekdaysTuesday;
    public final TextView textTimer2WeekdaysWednesday;
    public final TextView textTimer3Time;
    public final TextView textTimer3Weekdays;
    public final TextView textTimer3WeekdaysFriday;
    public final TextView textTimer3WeekdaysMonday;
    public final TextView textTimer3WeekdaysSaturday;
    public final TextView textTimer3WeekdaysSunday;
    public final TextView textTimer3WeekdaysThursday;
    public final TextView textTimer3WeekdaysTuesday;
    public final TextView textTimer3WeekdaysWednesday;
    public final TimePicker timePicker1;
    public final ToggleButton timerBtnFriday;
    public final ToggleButton timerBtnMonday;
    public final ToggleButton timerBtnSaturday;
    public final ToggleButton timerBtnSunday;
    public final ToggleButton timerBtnThursday;
    public final ToggleButton timerBtnTuesday;
    public final ToggleButton timerBtnWednesday;
    public final BlurLayout timersBlurView;
    public final TextView timersWeekday;

    private NewActivityTimersBinding(RelativeLayout relativeLayout, View view, View view2, View view3, View view4, ImageButton imageButton, ImageButton imageButton2, ImageButton imageButton3, ImageButton imageButton4, TextView textView, ImageView imageView, LinearLayout linearLayout, LinearLayout linearLayout2, LinearLayout linearLayout3, LinearLayout linearLayout4, LinearLayout linearLayout5, LinearLayout linearLayout6, LinearLayout linearLayout7, LinearLayout linearLayout8, LinearLayout linearLayout9, Button button, ImageView imageView2, TextView textView2, Switch r24, Switch r25, Switch r26, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7, TextView textView8, TextView textView9, TextView textView10, TextView textView11, TextView textView12, TextView textView13, TextView textView14, TextView textView15, TextView textView16, TextView textView17, TextView textView18, TextView textView19, TextView textView20, TextView textView21, TextView textView22, TextView textView23, TextView textView24, TextView textView25, TextView textView26, TextView textView27, TextView textView28, TextView textView29, TextView textView30, TextView textView31, TextView textView32, TextView textView33, TextView textView34, TimePicker timePicker, ToggleButton toggleButton, ToggleButton toggleButton2, ToggleButton toggleButton3, ToggleButton toggleButton4, ToggleButton toggleButton5, ToggleButton toggleButton6, ToggleButton toggleButton7, BlurLayout blurLayout, TextView textView35) {
        this.rootView = relativeLayout;
        this.activeTabDevicesIndicator = view;
        this.activeTabHomeIndicator = view2;
        this.activeTabSettingsIndicator = view3;
        this.activeTabTimersIndicator = view4;
        this.btnDevicesTab = imageButton;
        this.btnHome = imageButton2;
        this.btnSetup = imageButton3;
        this.btnTimer = imageButton4;
        this.cancelTimerPicker = textView;
        this.chevronBack = imageView;
        this.layoutDown = linearLayout;
        this.layoutTimer1 = linearLayout2;
        this.layoutTimer2 = linearLayout3;
        this.layoutTimer3 = linearLayout4;
        this.linearLayoutBtnHome = linearLayout5;
        this.linearLayoutDevicesTab = linearLayout6;
        this.linearLayoutSettingsTab = linearLayout7;
        this.linearTimersMain = linearLayout8;
        this.linearTimersPicker = linearLayout9;
        this.saveTimerPicker = button;
        this.selectedTimerTypeIcon = imageView2;
        this.selectedTimerTypeText = textView2;
        this.switchTimer1On = r24;
        this.switchTimer2On = r25;
        this.switchTimer3On = r26;
        this.tabTimersOnce = textView3;
        this.tabTimersRepeate = textView4;
        this.textBtnDevices = textView5;
        this.textBtnHome = textView6;
        this.textBtnSettings = textView7;
        this.textTimer1Time = textView8;
        this.textTimer1Weekdays = textView9;
        this.textTimer1WeekdaysFriday = textView10;
        this.textTimer1WeekdaysMonday = textView11;
        this.textTimer1WeekdaysSaturday = textView12;
        this.textTimer1WeekdaysSunday = textView13;
        this.textTimer1WeekdaysThursday = textView14;
        this.textTimer1WeekdaysTuesday = textView15;
        this.textTimer1WeekdaysWednesday = textView16;
        this.textTimer2Time = textView17;
        this.textTimer2Weekdays = textView18;
        this.textTimer2WeekdaysFriday = textView19;
        this.textTimer2WeekdaysMonday = textView20;
        this.textTimer2WeekdaysSaturday = textView21;
        this.textTimer2WeekdaysSunday = textView22;
        this.textTimer2WeekdaysThursday = textView23;
        this.textTimer2WeekdaysTuesday = textView24;
        this.textTimer2WeekdaysWednesday = textView25;
        this.textTimer3Time = textView26;
        this.textTimer3Weekdays = textView27;
        this.textTimer3WeekdaysFriday = textView28;
        this.textTimer3WeekdaysMonday = textView29;
        this.textTimer3WeekdaysSaturday = textView30;
        this.textTimer3WeekdaysSunday = textView31;
        this.textTimer3WeekdaysThursday = textView32;
        this.textTimer3WeekdaysTuesday = textView33;
        this.textTimer3WeekdaysWednesday = textView34;
        this.timePicker1 = timePicker;
        this.timerBtnFriday = toggleButton;
        this.timerBtnMonday = toggleButton2;
        this.timerBtnSaturday = toggleButton3;
        this.timerBtnSunday = toggleButton4;
        this.timerBtnThursday = toggleButton5;
        this.timerBtnTuesday = toggleButton6;
        this.timerBtnWednesday = toggleButton7;
        this.timersBlurView = blurLayout;
        this.timersWeekday = textView35;
    }

    @Override // androidx.viewbinding.ViewBinding
    public RelativeLayout getRoot() {
        return this.rootView;
    }

    public static NewActivityTimersBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static NewActivityTimersBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.new_activity_timers, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static NewActivityTimersBinding bind(View view) {
        View viewFindChildViewById;
        View viewFindChildViewById2;
        View viewFindChildViewById3;
        int i = R.id.active_tab_devices_indicator;
        View viewFindChildViewById4 = ViewBindings.findChildViewById(view, i);
        if (viewFindChildViewById4 != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.active_tab_home_indicator))) != null && (viewFindChildViewById2 = ViewBindings.findChildViewById(view, (i = R.id.active_tab_settings_indicator))) != null && (viewFindChildViewById3 = ViewBindings.findChildViewById(view, (i = R.id.active_tab_timers_indicator))) != null) {
            i = R.id.btn_devices_tab;
            ImageButton imageButton = (ImageButton) ViewBindings.findChildViewById(view, i);
            if (imageButton != null) {
                i = R.id.btn_home;
                ImageButton imageButton2 = (ImageButton) ViewBindings.findChildViewById(view, i);
                if (imageButton2 != null) {
                    i = R.id.btn_setup;
                    ImageButton imageButton3 = (ImageButton) ViewBindings.findChildViewById(view, i);
                    if (imageButton3 != null) {
                        i = R.id.btn_timer;
                        ImageButton imageButton4 = (ImageButton) ViewBindings.findChildViewById(view, i);
                        if (imageButton4 != null) {
                            i = R.id.cancel_timerPicker;
                            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                            if (textView != null) {
                                i = R.id.chevron_back;
                                ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                                if (imageView != null) {
                                    i = R.id.layout_down;
                                    LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                    if (linearLayout != null) {
                                        i = R.id.layout_timer1;
                                        LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                        if (linearLayout2 != null) {
                                            i = R.id.layout_timer2;
                                            LinearLayout linearLayout3 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                            if (linearLayout3 != null) {
                                                i = R.id.layout_timer3;
                                                LinearLayout linearLayout4 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                                if (linearLayout4 != null) {
                                                    i = R.id.linear_layout_btn_home;
                                                    LinearLayout linearLayout5 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                                    if (linearLayout5 != null) {
                                                        i = R.id.linear_layout_devices_tab;
                                                        LinearLayout linearLayout6 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                                        if (linearLayout6 != null) {
                                                            i = R.id.linear_layout_settings_tab;
                                                            LinearLayout linearLayout7 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                                            if (linearLayout7 != null) {
                                                                i = R.id.linear_timers_main;
                                                                LinearLayout linearLayout8 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                                                if (linearLayout8 != null) {
                                                                    i = R.id.linear_timers_picker;
                                                                    LinearLayout linearLayout9 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                                                    if (linearLayout9 != null) {
                                                                        i = R.id.save_timerPicker;
                                                                        Button button = (Button) ViewBindings.findChildViewById(view, i);
                                                                        if (button != null) {
                                                                            i = R.id.selected_timer_type_icon;
                                                                            ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i);
                                                                            if (imageView2 != null) {
                                                                                i = R.id.selected_timer_type_text;
                                                                                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                if (textView2 != null) {
                                                                                    i = R.id.switch_timer1_on;
                                                                                    Switch r26 = (Switch) ViewBindings.findChildViewById(view, i);
                                                                                    if (r26 != null) {
                                                                                        i = R.id.switch_timer2_on;
                                                                                        Switch r27 = (Switch) ViewBindings.findChildViewById(view, i);
                                                                                        if (r27 != null) {
                                                                                            i = R.id.switch_timer3_on;
                                                                                            Switch r28 = (Switch) ViewBindings.findChildViewById(view, i);
                                                                                            if (r28 != null) {
                                                                                                i = R.id.tab_timers_once;
                                                                                                TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                if (textView3 != null) {
                                                                                                    i = R.id.tab_timers_repeate;
                                                                                                    TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                    if (textView4 != null) {
                                                                                                        i = R.id.text_btn_devices;
                                                                                                        TextView textView5 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                        if (textView5 != null) {
                                                                                                            i = R.id.text_btn_home;
                                                                                                            TextView textView6 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                            if (textView6 != null) {
                                                                                                                i = R.id.text_btn_settings;
                                                                                                                TextView textView7 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                if (textView7 != null) {
                                                                                                                    i = R.id.text_timer1_time;
                                                                                                                    TextView textView8 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                    if (textView8 != null) {
                                                                                                                        i = R.id.text_timer1_weekdays;
                                                                                                                        TextView textView9 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                        if (textView9 != null) {
                                                                                                                            i = R.id.text_timer1_weekdays_friday;
                                                                                                                            TextView textView10 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                            if (textView10 != null) {
                                                                                                                                i = R.id.text_timer1_weekdays_monday;
                                                                                                                                TextView textView11 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                if (textView11 != null) {
                                                                                                                                    i = R.id.text_timer1_weekdays_saturday;
                                                                                                                                    TextView textView12 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                    if (textView12 != null) {
                                                                                                                                        i = R.id.text_timer1_weekdays_sunday;
                                                                                                                                        TextView textView13 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                        if (textView13 != null) {
                                                                                                                                            i = R.id.text_timer1_weekdays_thursday;
                                                                                                                                            TextView textView14 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                            if (textView14 != null) {
                                                                                                                                                i = R.id.text_timer1_weekdays_tuesday;
                                                                                                                                                TextView textView15 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                if (textView15 != null) {
                                                                                                                                                    i = R.id.text_timer1_weekdays_wednesday;
                                                                                                                                                    TextView textView16 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                    if (textView16 != null) {
                                                                                                                                                        i = R.id.text_timer2_time;
                                                                                                                                                        TextView textView17 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                        if (textView17 != null) {
                                                                                                                                                            i = R.id.text_timer2_weekdays;
                                                                                                                                                            TextView textView18 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                            if (textView18 != null) {
                                                                                                                                                                i = R.id.text_timer2_weekdays_friday;
                                                                                                                                                                TextView textView19 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                if (textView19 != null) {
                                                                                                                                                                    i = R.id.text_timer2_weekdays_monday;
                                                                                                                                                                    TextView textView20 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                    if (textView20 != null) {
                                                                                                                                                                        i = R.id.text_timer2_weekdays_saturday;
                                                                                                                                                                        TextView textView21 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                        if (textView21 != null) {
                                                                                                                                                                            i = R.id.text_timer2_weekdays_sunday;
                                                                                                                                                                            TextView textView22 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                            if (textView22 != null) {
                                                                                                                                                                                i = R.id.text_timer2_weekdays_thursday;
                                                                                                                                                                                TextView textView23 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                if (textView23 != null) {
                                                                                                                                                                                    i = R.id.text_timer2_weekdays_tuesday;
                                                                                                                                                                                    TextView textView24 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                    if (textView24 != null) {
                                                                                                                                                                                        i = R.id.text_timer2_weekdays_wednesday;
                                                                                                                                                                                        TextView textView25 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                        if (textView25 != null) {
                                                                                                                                                                                            i = R.id.text_timer3_time;
                                                                                                                                                                                            TextView textView26 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                            if (textView26 != null) {
                                                                                                                                                                                                i = R.id.text_timer3_weekdays;
                                                                                                                                                                                                TextView textView27 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                if (textView27 != null) {
                                                                                                                                                                                                    i = R.id.text_timer3_weekdays_friday;
                                                                                                                                                                                                    TextView textView28 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                    if (textView28 != null) {
                                                                                                                                                                                                        i = R.id.text_timer3_weekdays_monday;
                                                                                                                                                                                                        TextView textView29 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                        if (textView29 != null) {
                                                                                                                                                                                                            i = R.id.text_timer3_weekdays_saturday;
                                                                                                                                                                                                            TextView textView30 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                            if (textView30 != null) {
                                                                                                                                                                                                                i = R.id.text_timer3_weekdays_sunday;
                                                                                                                                                                                                                TextView textView31 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                if (textView31 != null) {
                                                                                                                                                                                                                    i = R.id.text_timer3_weekdays_thursday;
                                                                                                                                                                                                                    TextView textView32 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                    if (textView32 != null) {
                                                                                                                                                                                                                        i = R.id.text_timer3_weekdays_tuesday;
                                                                                                                                                                                                                        TextView textView33 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                        if (textView33 != null) {
                                                                                                                                                                                                                            i = R.id.text_timer3_weekdays_wednesday;
                                                                                                                                                                                                                            TextView textView34 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                            if (textView34 != null) {
                                                                                                                                                                                                                                i = R.id.timePicker1;
                                                                                                                                                                                                                                TimePicker timePicker = (TimePicker) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                if (timePicker != null) {
                                                                                                                                                                                                                                    i = R.id.timer_btn_friday;
                                                                                                                                                                                                                                    ToggleButton toggleButton = (ToggleButton) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                    if (toggleButton != null) {
                                                                                                                                                                                                                                        i = R.id.timer_btn_monday;
                                                                                                                                                                                                                                        ToggleButton toggleButton2 = (ToggleButton) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                        if (toggleButton2 != null) {
                                                                                                                                                                                                                                            i = R.id.timer_btn_saturday;
                                                                                                                                                                                                                                            ToggleButton toggleButton3 = (ToggleButton) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                            if (toggleButton3 != null) {
                                                                                                                                                                                                                                                i = R.id.timer_btn_sunday;
                                                                                                                                                                                                                                                ToggleButton toggleButton4 = (ToggleButton) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                if (toggleButton4 != null) {
                                                                                                                                                                                                                                                    i = R.id.timer_btn_thursday;
                                                                                                                                                                                                                                                    ToggleButton toggleButton5 = (ToggleButton) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                    if (toggleButton5 != null) {
                                                                                                                                                                                                                                                        i = R.id.timer_btn_tuesday;
                                                                                                                                                                                                                                                        ToggleButton toggleButton6 = (ToggleButton) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                        if (toggleButton6 != null) {
                                                                                                                                                                                                                                                            i = R.id.timer_btn_wednesday;
                                                                                                                                                                                                                                                            ToggleButton toggleButton7 = (ToggleButton) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                            if (toggleButton7 != null) {
                                                                                                                                                                                                                                                                i = R.id.timers_blur_view;
                                                                                                                                                                                                                                                                BlurLayout blurLayout = (BlurLayout) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                                if (blurLayout != null) {
                                                                                                                                                                                                                                                                    i = R.id.timers_weekday;
                                                                                                                                                                                                                                                                    TextView textView35 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                                    if (textView35 != null) {
                                                                                                                                                                                                                                                                        return new NewActivityTimersBinding((RelativeLayout) view, viewFindChildViewById4, viewFindChildViewById, viewFindChildViewById2, viewFindChildViewById3, imageButton, imageButton2, imageButton3, imageButton4, textView, imageView, linearLayout, linearLayout2, linearLayout3, linearLayout4, linearLayout5, linearLayout6, linearLayout7, linearLayout8, linearLayout9, button, imageView2, textView2, r26, r27, r28, textView3, textView4, textView5, textView6, textView7, textView8, textView9, textView10, textView11, textView12, textView13, textView14, textView15, textView16, textView17, textView18, textView19, textView20, textView21, textView22, textView23, textView24, textView25, textView26, textView27, textView28, textView29, textView30, textView31, textView32, textView33, textView34, timePicker, toggleButton, toggleButton2, toggleButton3, toggleButton4, toggleButton5, toggleButton6, toggleButton7, blurLayout, textView35);
                                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                }
                                                                                                                                                                                                                            }
                                                                                                                                                                                                                        }
                                                                                                                                                                                                                    }
                                                                                                                                                                                                                }
                                                                                                                                                                                                            }
                                                                                                                                                                                                        }
                                                                                                                                                                                                    }
                                                                                                                                                                                                }
                                                                                                                                                                                            }
                                                                                                                                                                                        }
                                                                                                                                                                                    }
                                                                                                                                                                                }
                                                                                                                                                                            }
                                                                                                                                                                        }
                                                                                                                                                                    }
                                                                                                                                                                }
                                                                                                                                                            }
                                                                                                                                                        }
                                                                                                                                                    }
                                                                                                                                                }
                                                                                                                                            }
                                                                                                                                        }
                                                                                                                                    }
                                                                                                                                }
                                                                                                                            }
                                                                                                                        }
                                                                                                                    }
                                                                                                                }
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}

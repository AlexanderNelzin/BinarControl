package com.ddinform.advers.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.TimePicker;
import android.widget.ToggleButton;
import androidx.appcompat.widget.SwitchCompat;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.ddinform.advers.R;

/* JADX INFO: loaded from: classes.dex */
public final class ActivityTimersBinding implements ViewBinding {
    public final ImageButton btnHome;
    public final ImageButton btnSetup;
    public final ImageButton btnTimer;
    public final TextView cancelTimerPicker;
    public final LinearLayout layoutDown;
    public final LinearLayout layoutTimer1;
    public final LinearLayout layoutTimer2;
    public final LinearLayout layoutTimer3;
    public final LinearLayout linearTimersMain;
    public final LinearLayout linearTimersPicker;
    private final RelativeLayout rootView;
    public final TextView saveTimerPicker;
    public final Switch switchSetupWorkUnlimited;
    public final Switch switchTimer1On;
    public final Switch switchTimer2On;
    public final Switch switchTimer3On;
    public final SwitchCompat switchTimerDoNotReset;
    public final TextView textTimer1Time;
    public final TextView textTimer1Weekdays;
    public final TextView textTimer2Time;
    public final TextView textTimer2Weekdays;
    public final TextView textTimer3Time;
    public final TextView textTimer3Weekdays;
    public final TextView textTimerDoNotReset;
    public final TimePicker timePicker1;
    public final ToggleButton timerBtnFriday;
    public final ToggleButton timerBtnMonday;
    public final ToggleButton timerBtnSaturday;
    public final ToggleButton timerBtnSunday;
    public final ToggleButton timerBtnThursday;
    public final ToggleButton timerBtnTuesday;
    public final ToggleButton timerBtnWednesday;
    public final TextView timersAlwaysRepeats;
    public final TextView timersWeekday;
    public final LinearLayout viewTimerDoNotReset;

    private ActivityTimersBinding(RelativeLayout relativeLayout, ImageButton imageButton, ImageButton imageButton2, ImageButton imageButton3, TextView textView, LinearLayout linearLayout, LinearLayout linearLayout2, LinearLayout linearLayout3, LinearLayout linearLayout4, LinearLayout linearLayout5, LinearLayout linearLayout6, TextView textView2, Switch r13, Switch r14, Switch r15, Switch r16, SwitchCompat switchCompat, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7, TextView textView8, TextView textView9, TimePicker timePicker, ToggleButton toggleButton, ToggleButton toggleButton2, ToggleButton toggleButton3, ToggleButton toggleButton4, ToggleButton toggleButton5, ToggleButton toggleButton6, ToggleButton toggleButton7, TextView textView10, TextView textView11, LinearLayout linearLayout7) {
        this.rootView = relativeLayout;
        this.btnHome = imageButton;
        this.btnSetup = imageButton2;
        this.btnTimer = imageButton3;
        this.cancelTimerPicker = textView;
        this.layoutDown = linearLayout;
        this.layoutTimer1 = linearLayout2;
        this.layoutTimer2 = linearLayout3;
        this.layoutTimer3 = linearLayout4;
        this.linearTimersMain = linearLayout5;
        this.linearTimersPicker = linearLayout6;
        this.saveTimerPicker = textView2;
        this.switchSetupWorkUnlimited = r13;
        this.switchTimer1On = r14;
        this.switchTimer2On = r15;
        this.switchTimer3On = r16;
        this.switchTimerDoNotReset = switchCompat;
        this.textTimer1Time = textView3;
        this.textTimer1Weekdays = textView4;
        this.textTimer2Time = textView5;
        this.textTimer2Weekdays = textView6;
        this.textTimer3Time = textView7;
        this.textTimer3Weekdays = textView8;
        this.textTimerDoNotReset = textView9;
        this.timePicker1 = timePicker;
        this.timerBtnFriday = toggleButton;
        this.timerBtnMonday = toggleButton2;
        this.timerBtnSaturday = toggleButton3;
        this.timerBtnSunday = toggleButton4;
        this.timerBtnThursday = toggleButton5;
        this.timerBtnTuesday = toggleButton6;
        this.timerBtnWednesday = toggleButton7;
        this.timersAlwaysRepeats = textView10;
        this.timersWeekday = textView11;
        this.viewTimerDoNotReset = linearLayout7;
    }

    @Override // androidx.viewbinding.ViewBinding
    public RelativeLayout getRoot() {
        return this.rootView;
    }

    public static ActivityTimersBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ActivityTimersBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_timers, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static ActivityTimersBinding bind(View view) {
        int i = R.id.btn_home;
        ImageButton imageButton = (ImageButton) ViewBindings.findChildViewById(view, i);
        if (imageButton != null) {
            i = R.id.btn_setup;
            ImageButton imageButton2 = (ImageButton) ViewBindings.findChildViewById(view, i);
            if (imageButton2 != null) {
                i = R.id.btn_timer;
                ImageButton imageButton3 = (ImageButton) ViewBindings.findChildViewById(view, i);
                if (imageButton3 != null) {
                    i = R.id.cancel_timerPicker;
                    TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                    if (textView != null) {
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
                                        i = R.id.linear_timers_main;
                                        LinearLayout linearLayout5 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                        if (linearLayout5 != null) {
                                            i = R.id.linear_timers_picker;
                                            LinearLayout linearLayout6 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                            if (linearLayout6 != null) {
                                                i = R.id.save_timerPicker;
                                                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                                                if (textView2 != null) {
                                                    i = R.id.switch_setupWorkUnlimited;
                                                    Switch r16 = (Switch) ViewBindings.findChildViewById(view, i);
                                                    if (r16 != null) {
                                                        i = R.id.switch_timer1_on;
                                                        Switch r17 = (Switch) ViewBindings.findChildViewById(view, i);
                                                        if (r17 != null) {
                                                            i = R.id.switch_timer2_on;
                                                            Switch r18 = (Switch) ViewBindings.findChildViewById(view, i);
                                                            if (r18 != null) {
                                                                i = R.id.switch_timer3_on;
                                                                Switch r19 = (Switch) ViewBindings.findChildViewById(view, i);
                                                                if (r19 != null) {
                                                                    i = R.id.switch_timerDoNotReset;
                                                                    SwitchCompat switchCompat = (SwitchCompat) ViewBindings.findChildViewById(view, i);
                                                                    if (switchCompat != null) {
                                                                        i = R.id.text_timer1_time;
                                                                        TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                        if (textView3 != null) {
                                                                            i = R.id.text_timer1_weekdays;
                                                                            TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                            if (textView4 != null) {
                                                                                i = R.id.text_timer2_time;
                                                                                TextView textView5 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                if (textView5 != null) {
                                                                                    i = R.id.text_timer2_weekdays;
                                                                                    TextView textView6 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                    if (textView6 != null) {
                                                                                        i = R.id.text_timer3_time;
                                                                                        TextView textView7 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                        if (textView7 != null) {
                                                                                            i = R.id.text_timer3_weekdays;
                                                                                            TextView textView8 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                            if (textView8 != null) {
                                                                                                i = R.id.text_timerDoNotReset;
                                                                                                TextView textView9 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                if (textView9 != null) {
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
                                                                                                                                    i = R.id.timers_alwaysRepeats;
                                                                                                                                    TextView textView10 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                    if (textView10 != null) {
                                                                                                                                        i = R.id.timers_weekday;
                                                                                                                                        TextView textView11 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                        if (textView11 != null) {
                                                                                                                                            i = R.id.view_timerDoNotReset;
                                                                                                                                            LinearLayout linearLayout7 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                                                                                                                            if (linearLayout7 != null) {
                                                                                                                                                return new ActivityTimersBinding((RelativeLayout) view, imageButton, imageButton2, imageButton3, textView, linearLayout, linearLayout2, linearLayout3, linearLayout4, linearLayout5, linearLayout6, textView2, r16, r17, r18, r19, switchCompat, textView3, textView4, textView5, textView6, textView7, textView8, textView9, timePicker, toggleButton, toggleButton2, toggleButton3, toggleButton4, toggleButton5, toggleButton6, toggleButton7, textView10, textView11, linearLayout7);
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

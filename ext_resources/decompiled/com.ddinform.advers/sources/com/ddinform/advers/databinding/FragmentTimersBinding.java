package com.ddinform.advers.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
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
public final class FragmentTimersBinding implements ViewBinding {
    public final TextView cancelTimerPickerFragmentTimers;
    public final LinearLayout layoutTimer1FragmentTimers;
    public final LinearLayout layoutTimer2FragmentTimers;
    public final LinearLayout layoutTimer3FragmentTimers;
    public final LinearLayout linearTimersMainFragmentTimers;
    public final LinearLayout linearTimersPickerFragmentTimers;
    private final RelativeLayout rootView;
    public final TextView saveTimerPickerFragmentTimers;
    public final Switch switchSetupWorkUnlimitedTimersFragmentTimers;
    public final Switch switchTimer1OnFragmentTimers;
    public final Switch switchTimer2OnFragmentTimers;
    public final Switch switchTimer3OnFragmentTimers;
    public final SwitchCompat switchTimerDoNotResetFragmentTimers;
    public final TextView textTimer1TimeFragmentTimers;
    public final TextView textTimer1WeekdaysFragmentTimers;
    public final TextView textTimer2TimeFragmentTimers;
    public final TextView textTimer2WeekdaysFragmentTimers;
    public final TextView textTimer3TimeFragmentTimers;
    public final TextView textTimer3WeekdaysFragmentTimers;
    public final TextView textTimerDoNotResetFragmentTimers;
    public final TimePicker timePicker1FragmentTimers;
    public final ToggleButton timerBtnFridayFragmentTimers;
    public final ToggleButton timerBtnMondayFragmentTimers;
    public final ToggleButton timerBtnSaturdayFragmentTimers;
    public final ToggleButton timerBtnSundayFragmentTimers;
    public final ToggleButton timerBtnThursdayFragmentTimers;
    public final ToggleButton timerBtnTuesdayFragmentTimers;
    public final ToggleButton timerBtnWednesdayFragmentTimers;
    public final TextView timersAlwaysRepeatsFragmentTimers;
    public final TextView timersWeekdayFragmentTimers;
    public final LinearLayout viewTimerDoNotResetFragmentTimers;

    private FragmentTimersBinding(RelativeLayout relativeLayout, TextView textView, LinearLayout linearLayout, LinearLayout linearLayout2, LinearLayout linearLayout3, LinearLayout linearLayout4, LinearLayout linearLayout5, TextView textView2, Switch r9, Switch r10, Switch r11, Switch r12, SwitchCompat switchCompat, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7, TextView textView8, TextView textView9, TimePicker timePicker, ToggleButton toggleButton, ToggleButton toggleButton2, ToggleButton toggleButton3, ToggleButton toggleButton4, ToggleButton toggleButton5, ToggleButton toggleButton6, ToggleButton toggleButton7, TextView textView10, TextView textView11, LinearLayout linearLayout6) {
        this.rootView = relativeLayout;
        this.cancelTimerPickerFragmentTimers = textView;
        this.layoutTimer1FragmentTimers = linearLayout;
        this.layoutTimer2FragmentTimers = linearLayout2;
        this.layoutTimer3FragmentTimers = linearLayout3;
        this.linearTimersMainFragmentTimers = linearLayout4;
        this.linearTimersPickerFragmentTimers = linearLayout5;
        this.saveTimerPickerFragmentTimers = textView2;
        this.switchSetupWorkUnlimitedTimersFragmentTimers = r9;
        this.switchTimer1OnFragmentTimers = r10;
        this.switchTimer2OnFragmentTimers = r11;
        this.switchTimer3OnFragmentTimers = r12;
        this.switchTimerDoNotResetFragmentTimers = switchCompat;
        this.textTimer1TimeFragmentTimers = textView3;
        this.textTimer1WeekdaysFragmentTimers = textView4;
        this.textTimer2TimeFragmentTimers = textView5;
        this.textTimer2WeekdaysFragmentTimers = textView6;
        this.textTimer3TimeFragmentTimers = textView7;
        this.textTimer3WeekdaysFragmentTimers = textView8;
        this.textTimerDoNotResetFragmentTimers = textView9;
        this.timePicker1FragmentTimers = timePicker;
        this.timerBtnFridayFragmentTimers = toggleButton;
        this.timerBtnMondayFragmentTimers = toggleButton2;
        this.timerBtnSaturdayFragmentTimers = toggleButton3;
        this.timerBtnSundayFragmentTimers = toggleButton4;
        this.timerBtnThursdayFragmentTimers = toggleButton5;
        this.timerBtnTuesdayFragmentTimers = toggleButton6;
        this.timerBtnWednesdayFragmentTimers = toggleButton7;
        this.timersAlwaysRepeatsFragmentTimers = textView10;
        this.timersWeekdayFragmentTimers = textView11;
        this.viewTimerDoNotResetFragmentTimers = linearLayout6;
    }

    @Override // androidx.viewbinding.ViewBinding
    public RelativeLayout getRoot() {
        return this.rootView;
    }

    public static FragmentTimersBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentTimersBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_timers, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static FragmentTimersBinding bind(View view) {
        int i = R.id.cancel_timerPicker_fragment_timers;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
        if (textView != null) {
            i = R.id.layout_timer1_fragment_timers;
            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
            if (linearLayout != null) {
                i = R.id.layout_timer2_fragment_timers;
                LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                if (linearLayout2 != null) {
                    i = R.id.layout_timer3_fragment_timers;
                    LinearLayout linearLayout3 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                    if (linearLayout3 != null) {
                        i = R.id.linear_timers_main_fragment_timers;
                        LinearLayout linearLayout4 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                        if (linearLayout4 != null) {
                            i = R.id.linear_timers_picker_fragment_timers;
                            LinearLayout linearLayout5 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                            if (linearLayout5 != null) {
                                i = R.id.save_timerPicker_fragment_timers;
                                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                                if (textView2 != null) {
                                    i = R.id.switch_setupWorkUnlimitedTimers_fragment_timers;
                                    Switch r12 = (Switch) ViewBindings.findChildViewById(view, i);
                                    if (r12 != null) {
                                        i = R.id.switch_timer1_on_fragment_timers;
                                        Switch r13 = (Switch) ViewBindings.findChildViewById(view, i);
                                        if (r13 != null) {
                                            i = R.id.switch_timer2_on_fragment_timers;
                                            Switch r14 = (Switch) ViewBindings.findChildViewById(view, i);
                                            if (r14 != null) {
                                                i = R.id.switch_timer3_on_fragment_timers;
                                                Switch r15 = (Switch) ViewBindings.findChildViewById(view, i);
                                                if (r15 != null) {
                                                    i = R.id.switch_timerDoNotReset_fragment_timers;
                                                    SwitchCompat switchCompat = (SwitchCompat) ViewBindings.findChildViewById(view, i);
                                                    if (switchCompat != null) {
                                                        i = R.id.text_timer1_time_fragment_timers;
                                                        TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                                                        if (textView3 != null) {
                                                            i = R.id.text_timer1_weekdays_fragment_timers;
                                                            TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i);
                                                            if (textView4 != null) {
                                                                i = R.id.text_timer2_time_fragment_timers;
                                                                TextView textView5 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                if (textView5 != null) {
                                                                    i = R.id.text_timer2_weekdays_fragment_timers;
                                                                    TextView textView6 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                    if (textView6 != null) {
                                                                        i = R.id.text_timer3_time_fragment_timers;
                                                                        TextView textView7 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                        if (textView7 != null) {
                                                                            i = R.id.text_timer3_weekdays_fragment_timers;
                                                                            TextView textView8 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                            if (textView8 != null) {
                                                                                i = R.id.text_timerDoNotReset_fragment_timers;
                                                                                TextView textView9 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                if (textView9 != null) {
                                                                                    i = R.id.timePicker1_fragment_timers;
                                                                                    TimePicker timePicker = (TimePicker) ViewBindings.findChildViewById(view, i);
                                                                                    if (timePicker != null) {
                                                                                        i = R.id.timer_btn_friday_fragment_timers;
                                                                                        ToggleButton toggleButton = (ToggleButton) ViewBindings.findChildViewById(view, i);
                                                                                        if (toggleButton != null) {
                                                                                            i = R.id.timer_btn_monday_fragment_timers;
                                                                                            ToggleButton toggleButton2 = (ToggleButton) ViewBindings.findChildViewById(view, i);
                                                                                            if (toggleButton2 != null) {
                                                                                                i = R.id.timer_btn_saturday_fragment_timers;
                                                                                                ToggleButton toggleButton3 = (ToggleButton) ViewBindings.findChildViewById(view, i);
                                                                                                if (toggleButton3 != null) {
                                                                                                    i = R.id.timer_btn_sunday_fragment_timers;
                                                                                                    ToggleButton toggleButton4 = (ToggleButton) ViewBindings.findChildViewById(view, i);
                                                                                                    if (toggleButton4 != null) {
                                                                                                        i = R.id.timer_btn_thursday_fragment_timers;
                                                                                                        ToggleButton toggleButton5 = (ToggleButton) ViewBindings.findChildViewById(view, i);
                                                                                                        if (toggleButton5 != null) {
                                                                                                            i = R.id.timer_btn_tuesday_fragment_timers;
                                                                                                            ToggleButton toggleButton6 = (ToggleButton) ViewBindings.findChildViewById(view, i);
                                                                                                            if (toggleButton6 != null) {
                                                                                                                i = R.id.timer_btn_wednesday_fragment_timers;
                                                                                                                ToggleButton toggleButton7 = (ToggleButton) ViewBindings.findChildViewById(view, i);
                                                                                                                if (toggleButton7 != null) {
                                                                                                                    i = R.id.timers_alwaysRepeats_fragment_timers;
                                                                                                                    TextView textView10 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                    if (textView10 != null) {
                                                                                                                        i = R.id.timers_weekday_fragment_timers;
                                                                                                                        TextView textView11 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                        if (textView11 != null) {
                                                                                                                            i = R.id.view_timerDoNotReset_fragment_timers;
                                                                                                                            LinearLayout linearLayout6 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                                                                                                            if (linearLayout6 != null) {
                                                                                                                                return new FragmentTimersBinding((RelativeLayout) view, textView, linearLayout, linearLayout2, linearLayout3, linearLayout4, linearLayout5, textView2, r12, r13, r14, r15, switchCompat, textView3, textView4, textView5, textView6, textView7, textView8, textView9, timePicker, toggleButton, toggleButton2, toggleButton3, toggleButton4, toggleButton5, toggleButton6, toggleButton7, textView10, textView11, linearLayout6);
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

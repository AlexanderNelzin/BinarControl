package com.ddinform.advers.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.TimePicker;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.ddinform.advers.R;

/* JADX INFO: loaded from: classes.dex */
public final class FragmentSetupAirBinding implements ViewBinding {
    public final EditText editSetupDeviceNameFragmentAir;
    public final LinearLayout layoutCheckUpdateFragmentAir;
    public final TimePicker pickerSetupWorkTimeFragmentAir;
    private final RelativeLayout rootView;
    public final TextView setupInfoCheckUpdateFragmentAir;
    public final TextView setupWorkTimeFragmentAir;
    public final Switch switchSetupSystem12HourFragmentAir;
    public final Switch switchSetupSystemCelsiusFragmentAir;
    public final Switch switchSetupSystemFahrenheitFragmentAir;
    public final Switch switchSetupVentilationOnStandbyFragmentAir;
    public final Switch switchSetupWorkByHeaterFragmentAir;
    public final Switch switchSetupWorkByOutsideFragmentAir;
    public final Switch switchSetupWorkByPanelFragmentAir;
    public final Switch switchSetupWorkByPowerFragmentAir;
    public final Switch switchSetupWorkUnlimitedFragmentAir;
    public final TextView textSetupInfoHeaterIdFragmentAir;
    public final TextView textSetupInfoHeaterSvFragmentAir;
    public final TextView textSetupInfoModemSvFragmentAir;
    public final TextView textSetupInfoPanelSvFragmentAir;
    public final TextView textSetupInfoTotalHoursFragmentAir;
    public final TextView textViewSetupWorkTimeFragmentAir;

    private FragmentSetupAirBinding(RelativeLayout relativeLayout, EditText editText, LinearLayout linearLayout, TimePicker timePicker, TextView textView, TextView textView2, Switch r7, Switch r8, Switch r9, Switch r10, Switch r11, Switch r12, Switch r13, Switch r14, Switch r15, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7, TextView textView8) {
        this.rootView = relativeLayout;
        this.editSetupDeviceNameFragmentAir = editText;
        this.layoutCheckUpdateFragmentAir = linearLayout;
        this.pickerSetupWorkTimeFragmentAir = timePicker;
        this.setupInfoCheckUpdateFragmentAir = textView;
        this.setupWorkTimeFragmentAir = textView2;
        this.switchSetupSystem12HourFragmentAir = r7;
        this.switchSetupSystemCelsiusFragmentAir = r8;
        this.switchSetupSystemFahrenheitFragmentAir = r9;
        this.switchSetupVentilationOnStandbyFragmentAir = r10;
        this.switchSetupWorkByHeaterFragmentAir = r11;
        this.switchSetupWorkByOutsideFragmentAir = r12;
        this.switchSetupWorkByPanelFragmentAir = r13;
        this.switchSetupWorkByPowerFragmentAir = r14;
        this.switchSetupWorkUnlimitedFragmentAir = r15;
        this.textSetupInfoHeaterIdFragmentAir = textView3;
        this.textSetupInfoHeaterSvFragmentAir = textView4;
        this.textSetupInfoModemSvFragmentAir = textView5;
        this.textSetupInfoPanelSvFragmentAir = textView6;
        this.textSetupInfoTotalHoursFragmentAir = textView7;
        this.textViewSetupWorkTimeFragmentAir = textView8;
    }

    @Override // androidx.viewbinding.ViewBinding
    public RelativeLayout getRoot() {
        return this.rootView;
    }

    public static FragmentSetupAirBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentSetupAirBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_setup_air, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static FragmentSetupAirBinding bind(View view) {
        int i = R.id.edit_setupDeviceName_fragment_air;
        EditText editText = (EditText) ViewBindings.findChildViewById(view, i);
        if (editText != null) {
            i = R.id.layout_check_update_fragment_air;
            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
            if (linearLayout != null) {
                i = R.id.picker_setupWorkTime_fragment_air;
                TimePicker timePicker = (TimePicker) ViewBindings.findChildViewById(view, i);
                if (timePicker != null) {
                    i = R.id.setupInfoCheckUpdate_fragment_air;
                    TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                    if (textView != null) {
                        i = R.id.setupWorkTime_fragment_air;
                        TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                        if (textView2 != null) {
                            i = R.id.switch_setupSystem12Hour_fragment_air;
                            Switch r10 = (Switch) ViewBindings.findChildViewById(view, i);
                            if (r10 != null) {
                                i = R.id.switch_setupSystemCelsius_fragment_air;
                                Switch r11 = (Switch) ViewBindings.findChildViewById(view, i);
                                if (r11 != null) {
                                    i = R.id.switch_setupSystemFahrenheit_fragment_air;
                                    Switch r12 = (Switch) ViewBindings.findChildViewById(view, i);
                                    if (r12 != null) {
                                        i = R.id.switch_setupVentilationOnStandby_fragment_air;
                                        Switch r13 = (Switch) ViewBindings.findChildViewById(view, i);
                                        if (r13 != null) {
                                            i = R.id.switch_setupWorkByHeater_fragment_air;
                                            Switch r14 = (Switch) ViewBindings.findChildViewById(view, i);
                                            if (r14 != null) {
                                                i = R.id.switch_setupWorkByOutside_fragment_air;
                                                Switch r15 = (Switch) ViewBindings.findChildViewById(view, i);
                                                if (r15 != null) {
                                                    i = R.id.switch_setupWorkByPanel_fragment_air;
                                                    Switch r16 = (Switch) ViewBindings.findChildViewById(view, i);
                                                    if (r16 != null) {
                                                        i = R.id.switch_setupWorkByPower_fragment_air;
                                                        Switch r17 = (Switch) ViewBindings.findChildViewById(view, i);
                                                        if (r17 != null) {
                                                            i = R.id.switch_setupWorkUnlimited_fragment_air;
                                                            Switch r18 = (Switch) ViewBindings.findChildViewById(view, i);
                                                            if (r18 != null) {
                                                                i = R.id.text_setupInfoHeaterId_fragment_air;
                                                                TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                if (textView3 != null) {
                                                                    i = R.id.text_setupInfoHeaterSv_fragment_air;
                                                                    TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                    if (textView4 != null) {
                                                                        i = R.id.text_setupInfoModemSv_fragment_air;
                                                                        TextView textView5 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                        if (textView5 != null) {
                                                                            i = R.id.text_setupInfoPanelSv_fragment_air;
                                                                            TextView textView6 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                            if (textView6 != null) {
                                                                                i = R.id.text_setupInfoTotalHours_fragment_air;
                                                                                TextView textView7 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                if (textView7 != null) {
                                                                                    i = R.id.textView_setupWorkTime_fragment_air;
                                                                                    TextView textView8 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                    if (textView8 != null) {
                                                                                        return new FragmentSetupAirBinding((RelativeLayout) view, editText, linearLayout, timePicker, textView, textView2, r10, r11, r12, r13, r14, r15, r16, r17, r18, textView3, textView4, textView5, textView6, textView7, textView8);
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

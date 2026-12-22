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
public final class FragmentSetup14tcminiBinding implements ViewBinding {
    public final EditText editSetupDeviceNameFragment14tcmini;
    public final LinearLayout layoutCheckUpdateFragment14tcmini;
    public final TimePicker pickerSetupWorkTimeFragment14tcmini;
    private final RelativeLayout rootView;
    public final TextView setupInfoCheckUpdateFragment14tcmini;
    public final Switch switchSetupSystem12HourFragment14tcmini;
    public final Switch switchSetupSystemCelsiusFragment14tcmini;
    public final Switch switchSetupSystemFahrenheitFragment14tcmini;
    public final Switch switchSetupWorkUnlimitedFragment14tcmini;
    public final TextView textSetupInfoHeaterIdFragment14tcmini;
    public final TextView textSetupInfoHeaterSvFragment14tcmini;
    public final TextView textSetupInfoModemSvFragment14tcmini;
    public final TextView textSetupInfoPanelSvFragment14tcmini;
    public final TextView textSetupInfoTotalHoursFragment14tcmini;
    public final TextView textViewSetupWorkTimeFragment14tcmini;

    private FragmentSetup14tcminiBinding(RelativeLayout relativeLayout, EditText editText, LinearLayout linearLayout, TimePicker timePicker, TextView textView, Switch r6, Switch r7, Switch r8, Switch r9, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7) {
        this.rootView = relativeLayout;
        this.editSetupDeviceNameFragment14tcmini = editText;
        this.layoutCheckUpdateFragment14tcmini = linearLayout;
        this.pickerSetupWorkTimeFragment14tcmini = timePicker;
        this.setupInfoCheckUpdateFragment14tcmini = textView;
        this.switchSetupSystem12HourFragment14tcmini = r6;
        this.switchSetupSystemCelsiusFragment14tcmini = r7;
        this.switchSetupSystemFahrenheitFragment14tcmini = r8;
        this.switchSetupWorkUnlimitedFragment14tcmini = r9;
        this.textSetupInfoHeaterIdFragment14tcmini = textView2;
        this.textSetupInfoHeaterSvFragment14tcmini = textView3;
        this.textSetupInfoModemSvFragment14tcmini = textView4;
        this.textSetupInfoPanelSvFragment14tcmini = textView5;
        this.textSetupInfoTotalHoursFragment14tcmini = textView6;
        this.textViewSetupWorkTimeFragment14tcmini = textView7;
    }

    @Override // androidx.viewbinding.ViewBinding
    public RelativeLayout getRoot() {
        return this.rootView;
    }

    public static FragmentSetup14tcminiBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentSetup14tcminiBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_setup_14tcmini, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static FragmentSetup14tcminiBinding bind(View view) {
        int i = R.id.edit_setupDeviceName_fragment_14tcmini;
        EditText editText = (EditText) ViewBindings.findChildViewById(view, i);
        if (editText != null) {
            i = R.id.layout_check_update_fragment_14tcmini;
            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
            if (linearLayout != null) {
                i = R.id.picker_setupWorkTime_fragment_14tcmini;
                TimePicker timePicker = (TimePicker) ViewBindings.findChildViewById(view, i);
                if (timePicker != null) {
                    i = R.id.setupInfoCheckUpdate_fragment_14tcmini;
                    TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                    if (textView != null) {
                        i = R.id.switch_setupSystem12Hour_fragment_14tcmini;
                        Switch r9 = (Switch) ViewBindings.findChildViewById(view, i);
                        if (r9 != null) {
                            i = R.id.switch_setupSystemCelsius_fragment_14tcmini;
                            Switch r10 = (Switch) ViewBindings.findChildViewById(view, i);
                            if (r10 != null) {
                                i = R.id.switch_setupSystemFahrenheit_fragment_14tcmini;
                                Switch r11 = (Switch) ViewBindings.findChildViewById(view, i);
                                if (r11 != null) {
                                    i = R.id.switch_setupWorkUnlimited_fragment_14tcmini;
                                    Switch r12 = (Switch) ViewBindings.findChildViewById(view, i);
                                    if (r12 != null) {
                                        i = R.id.text_setupInfoHeaterId_fragment_14tcmini;
                                        TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                                        if (textView2 != null) {
                                            i = R.id.text_setupInfoHeaterSv_fragment_14tcmini;
                                            TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                                            if (textView3 != null) {
                                                i = R.id.text_setupInfoModemSv_fragment_14tcmini;
                                                TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i);
                                                if (textView4 != null) {
                                                    i = R.id.text_setupInfoPanelSv_fragment_14tcmini;
                                                    TextView textView5 = (TextView) ViewBindings.findChildViewById(view, i);
                                                    if (textView5 != null) {
                                                        i = R.id.text_setupInfoTotalHours_fragment_14tcmini;
                                                        TextView textView6 = (TextView) ViewBindings.findChildViewById(view, i);
                                                        if (textView6 != null) {
                                                            i = R.id.textView_setupWorkTime_fragment_14tcmini;
                                                            TextView textView7 = (TextView) ViewBindings.findChildViewById(view, i);
                                                            if (textView7 != null) {
                                                                return new FragmentSetup14tcminiBinding((RelativeLayout) view, editText, linearLayout, timePicker, textView, r9, r10, r11, r12, textView2, textView3, textView4, textView5, textView6, textView7);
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

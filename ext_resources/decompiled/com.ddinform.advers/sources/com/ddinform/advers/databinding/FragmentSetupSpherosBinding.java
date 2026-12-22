package com.ddinform.advers.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.TimePicker;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.ddinform.advers.R;

/* JADX INFO: loaded from: classes.dex */
public final class FragmentSetupSpherosBinding implements ViewBinding {
    public final EditText editSetupDeviceNameFragmentSpheros;
    public final LinearLayout layoutCheckUpdateFragmentSpheros;
    public final TimePicker pickerSetupWorkTimeFragmentSpheros;
    private final RelativeLayout rootView;
    public final SeekBar seekSetupPreheaterTempSetpointFragmentSpheros;
    public final SeekBar seekSetupWarmUpTempSetpointFragmentSpheros;
    public final Button setupInfoCheckUpdateFragmentSpheros;
    public final Switch switchSetupPumpInStandbyFragmentSpheros;
    public final Switch switchSetupPumpOnEngineFragmentSpheros;
    public final Switch switchSetupSystem12HourFragmentSpheros;
    public final Switch switchSetupSystemCelsiusFragmentSpheros;
    public final Switch switchSetupSystemFahrenheitFragmentSpheros;
    public final Switch switchSetupWarmUpFragmentSpheros;
    public final Switch switchSetupWorkUnlimitedFragmentSpheros;
    public final TextView textSetupInfoHeaterIdFragmentSpheros;
    public final TextView textSetupInfoHeaterSvFragmentSpheros;
    public final TextView textSetupInfoModemSvFragmentSpheros;
    public final TextView textSetupInfoPanelSvFragmentSpheros;
    public final TextView textSetupInfoTotalHoursFragmentSpheros;
    public final EditText textSetupPreheaterTempSetpointFragmentSpheros;
    public final EditText textSetupWarmUpTempSetpointFragmentSpheros;
    public final TextView textViewSetupWorkTimeFragmentSpheros;

    private FragmentSetupSpherosBinding(RelativeLayout relativeLayout, EditText editText, LinearLayout linearLayout, TimePicker timePicker, SeekBar seekBar, SeekBar seekBar2, Button button, Switch r8, Switch r9, Switch r10, Switch r11, Switch r12, Switch r13, Switch r14, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, EditText editText2, EditText editText3, TextView textView6) {
        this.rootView = relativeLayout;
        this.editSetupDeviceNameFragmentSpheros = editText;
        this.layoutCheckUpdateFragmentSpheros = linearLayout;
        this.pickerSetupWorkTimeFragmentSpheros = timePicker;
        this.seekSetupPreheaterTempSetpointFragmentSpheros = seekBar;
        this.seekSetupWarmUpTempSetpointFragmentSpheros = seekBar2;
        this.setupInfoCheckUpdateFragmentSpheros = button;
        this.switchSetupPumpInStandbyFragmentSpheros = r8;
        this.switchSetupPumpOnEngineFragmentSpheros = r9;
        this.switchSetupSystem12HourFragmentSpheros = r10;
        this.switchSetupSystemCelsiusFragmentSpheros = r11;
        this.switchSetupSystemFahrenheitFragmentSpheros = r12;
        this.switchSetupWarmUpFragmentSpheros = r13;
        this.switchSetupWorkUnlimitedFragmentSpheros = r14;
        this.textSetupInfoHeaterIdFragmentSpheros = textView;
        this.textSetupInfoHeaterSvFragmentSpheros = textView2;
        this.textSetupInfoModemSvFragmentSpheros = textView3;
        this.textSetupInfoPanelSvFragmentSpheros = textView4;
        this.textSetupInfoTotalHoursFragmentSpheros = textView5;
        this.textSetupPreheaterTempSetpointFragmentSpheros = editText2;
        this.textSetupWarmUpTempSetpointFragmentSpheros = editText3;
        this.textViewSetupWorkTimeFragmentSpheros = textView6;
    }

    @Override // androidx.viewbinding.ViewBinding
    public RelativeLayout getRoot() {
        return this.rootView;
    }

    public static FragmentSetupSpherosBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentSetupSpherosBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_setup_spheros, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static FragmentSetupSpherosBinding bind(View view) {
        int i = R.id.edit_setupDeviceName_fragment_spheros;
        EditText editText = (EditText) ViewBindings.findChildViewById(view, i);
        if (editText != null) {
            i = R.id.layout_check_update_fragment_spheros;
            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
            if (linearLayout != null) {
                i = R.id.picker_setupWorkTime_fragment_spheros;
                TimePicker timePicker = (TimePicker) ViewBindings.findChildViewById(view, i);
                if (timePicker != null) {
                    i = R.id.seek_setupPreheaterTempSetpoint_fragment_spheros;
                    SeekBar seekBar = (SeekBar) ViewBindings.findChildViewById(view, i);
                    if (seekBar != null) {
                        i = R.id.seek_setupWarmUpTempSetpoint_fragment_spheros;
                        SeekBar seekBar2 = (SeekBar) ViewBindings.findChildViewById(view, i);
                        if (seekBar2 != null) {
                            i = R.id.setupInfoCheckUpdate_fragment_spheros;
                            Button button = (Button) ViewBindings.findChildViewById(view, i);
                            if (button != null) {
                                i = R.id.switch_setupPumpInStandby_fragment_spheros;
                                Switch r11 = (Switch) ViewBindings.findChildViewById(view, i);
                                if (r11 != null) {
                                    i = R.id.switch_setupPumpOnEngine_fragment_spheros;
                                    Switch r12 = (Switch) ViewBindings.findChildViewById(view, i);
                                    if (r12 != null) {
                                        i = R.id.switch_setupSystem12Hour_fragment_spheros;
                                        Switch r13 = (Switch) ViewBindings.findChildViewById(view, i);
                                        if (r13 != null) {
                                            i = R.id.switch_setupSystemCelsius_fragment_spheros;
                                            Switch r14 = (Switch) ViewBindings.findChildViewById(view, i);
                                            if (r14 != null) {
                                                i = R.id.switch_setupSystemFahrenheit_fragment_spheros;
                                                Switch r15 = (Switch) ViewBindings.findChildViewById(view, i);
                                                if (r15 != null) {
                                                    i = R.id.switch_setupWarmUp_fragment_spheros;
                                                    Switch r16 = (Switch) ViewBindings.findChildViewById(view, i);
                                                    if (r16 != null) {
                                                        i = R.id.switch_setupWorkUnlimited_fragment_spheros;
                                                        Switch r17 = (Switch) ViewBindings.findChildViewById(view, i);
                                                        if (r17 != null) {
                                                            i = R.id.text_setupInfoHeaterId_fragment_spheros;
                                                            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                                                            if (textView != null) {
                                                                i = R.id.text_setupInfoHeaterSv_fragment_spheros;
                                                                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                if (textView2 != null) {
                                                                    i = R.id.text_setupInfoModemSv_fragment_spheros;
                                                                    TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                    if (textView3 != null) {
                                                                        i = R.id.text_setupInfoPanelSv_fragment_spheros;
                                                                        TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                        if (textView4 != null) {
                                                                            i = R.id.text_setupInfoTotalHours_fragment_spheros;
                                                                            TextView textView5 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                            if (textView5 != null) {
                                                                                i = R.id.text_setupPreheaterTempSetpoint_fragment_spheros;
                                                                                EditText editText2 = (EditText) ViewBindings.findChildViewById(view, i);
                                                                                if (editText2 != null) {
                                                                                    i = R.id.text_setupWarmUpTempSetpoint_fragment_spheros;
                                                                                    EditText editText3 = (EditText) ViewBindings.findChildViewById(view, i);
                                                                                    if (editText3 != null) {
                                                                                        i = R.id.textView_setupWorkTime_fragment_spheros;
                                                                                        TextView textView6 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                        if (textView6 != null) {
                                                                                            return new FragmentSetupSpherosBinding((RelativeLayout) view, editText, linearLayout, timePicker, seekBar, seekBar2, button, r11, r12, r13, r14, r15, r16, r17, textView, textView2, textView3, textView4, textView5, editText2, editText3, textView6);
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

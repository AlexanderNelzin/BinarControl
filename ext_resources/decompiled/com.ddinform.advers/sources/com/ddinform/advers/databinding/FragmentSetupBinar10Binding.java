package com.ddinform.advers.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.TimePicker;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.ddinform.advers.R;

/* JADX INFO: loaded from: classes.dex */
public final class FragmentSetupBinar10Binding implements ViewBinding {
    public final EditText editSetupDeviceNameFragmentBinar10;
    public final TimePicker pickerSetupWorkTimeFragmentBinar10;
    private final RelativeLayout rootView;
    public final SeekBar seekSetupFurnaceTempSetpointFragmentBinar10;
    public final SeekBar seekSetupPreheaterTempSetpointFragmentBinar10;
    public final SeekBar seekSetupWarmUpTempSetpointFragmentBinar10;
    public final TextView setupCelsiusFragmentBinar10;
    public final TextView setupDeviceNameFragmentBinar10;
    public final TextView setupEngineInputFragmentBinar10;
    public final TextView setupExternalOperatingFragmentBinar10;
    public final TextView setupFahrenheitFragmentBinar10;
    public final TextView setupFurnaceTSetPointFragmentBinar10;
    public final TextView setupInfoCheckUpdateFragmentBinar10;
    public final TextView setupInfoFragmentBinar10;
    public final TextView setupInfoHeaterIdFragmentBinar10;
    public final TextView setupInfoHeaterSvFragmentBinar10;
    public final TextView setupInfoModemSvFragmentBinar10;
    public final TextView setupInfoPanelSvFragmentBinar10;
    public final TextView setupInfoTotalHoursFragmentBinar10;
    public final TextView setupPreheaterAndWarmUpFragmentBinar10;
    public final TextView setupPreheaterTSetPointFragmentBinar10;
    public final TextView setupPumpAndVehicleHeaterFragmentBinar10;
    public final TextView setupPumpInStandbyFragmentBinar10;
    public final TextView setupPumpOnEngineFragmentBinar10;
    public final TextView setupSystem12HourFragmentBinar10;
    public final TextView setupSystemFragmentBinar10;
    public final TextView setupTurnOnFurnaceFragmentBinar10;
    public final TextView setupWarmUpAutoFragmentBinar10;
    public final TextView setupWarmUpManualFragmentBinar10;
    public final TextView setupWarmUpTSetPointFragmentBinar10;
    public final TextView setupWorkTimeFragmentBinar10;
    public final TextView setupWorkUnlimitedFragmentBinar10;
    public final Switch switchSetupEngineInputFragmentBinar10;
    public final Switch switchSetupExternalOperatingFragmentBinar10;
    public final Switch switchSetupPumpInStandbyFragmentBinar10;
    public final Switch switchSetupPumpOnEngineFragmentBinar10;
    public final Switch switchSetupSystem12HourFragmentBinar10;
    public final Switch switchSetupSystemCelsiusFragmentBinar10;
    public final Switch switchSetupSystemFahrenheitFragmentBinar10;
    public final Switch switchSetupTurnOnFurnaceFragmentBinar10;
    public final Switch switchSetupWarmUpAutoFragmentBinar10;
    public final Switch switchSetupWarmUpManualFragmentBinar10;
    public final Switch switchSetupWorkUnlimitedFragmentBinar10;
    public final TextView textSetupFurnaceTempSetpointFragmentBinar10;
    public final TextView textSetupInfoHeaterIdFragmentBinar10;
    public final TextView textSetupInfoHeaterSvFragmentBinar10;
    public final TextView textSetupInfoModemSvFragmentBinar10;
    public final TextView textSetupInfoPanelSvFragmentBinar10;
    public final TextView textSetupInfoTotalHoursFragmentBinar10;
    public final EditText textSetupPreheaterTempSetpointFragmentBinar10;
    public final EditText textSetupWarmUpTempSetpointFragmentBinar10;
    public final TextView textViewSetupWorkTimeFragmentBinar10;

    private FragmentSetupBinar10Binding(RelativeLayout relativeLayout, EditText editText, TimePicker timePicker, SeekBar seekBar, SeekBar seekBar2, SeekBar seekBar3, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7, TextView textView8, TextView textView9, TextView textView10, TextView textView11, TextView textView12, TextView textView13, TextView textView14, TextView textView15, TextView textView16, TextView textView17, TextView textView18, TextView textView19, TextView textView20, TextView textView21, TextView textView22, TextView textView23, TextView textView24, TextView textView25, TextView textView26, Switch r33, Switch r34, Switch r35, Switch r36, Switch r37, Switch r38, Switch r39, Switch r40, Switch r41, Switch r42, Switch r43, TextView textView27, TextView textView28, TextView textView29, TextView textView30, TextView textView31, TextView textView32, EditText editText2, EditText editText3, TextView textView33) {
        this.rootView = relativeLayout;
        this.editSetupDeviceNameFragmentBinar10 = editText;
        this.pickerSetupWorkTimeFragmentBinar10 = timePicker;
        this.seekSetupFurnaceTempSetpointFragmentBinar10 = seekBar;
        this.seekSetupPreheaterTempSetpointFragmentBinar10 = seekBar2;
        this.seekSetupWarmUpTempSetpointFragmentBinar10 = seekBar3;
        this.setupCelsiusFragmentBinar10 = textView;
        this.setupDeviceNameFragmentBinar10 = textView2;
        this.setupEngineInputFragmentBinar10 = textView3;
        this.setupExternalOperatingFragmentBinar10 = textView4;
        this.setupFahrenheitFragmentBinar10 = textView5;
        this.setupFurnaceTSetPointFragmentBinar10 = textView6;
        this.setupInfoCheckUpdateFragmentBinar10 = textView7;
        this.setupInfoFragmentBinar10 = textView8;
        this.setupInfoHeaterIdFragmentBinar10 = textView9;
        this.setupInfoHeaterSvFragmentBinar10 = textView10;
        this.setupInfoModemSvFragmentBinar10 = textView11;
        this.setupInfoPanelSvFragmentBinar10 = textView12;
        this.setupInfoTotalHoursFragmentBinar10 = textView13;
        this.setupPreheaterAndWarmUpFragmentBinar10 = textView14;
        this.setupPreheaterTSetPointFragmentBinar10 = textView15;
        this.setupPumpAndVehicleHeaterFragmentBinar10 = textView16;
        this.setupPumpInStandbyFragmentBinar10 = textView17;
        this.setupPumpOnEngineFragmentBinar10 = textView18;
        this.setupSystem12HourFragmentBinar10 = textView19;
        this.setupSystemFragmentBinar10 = textView20;
        this.setupTurnOnFurnaceFragmentBinar10 = textView21;
        this.setupWarmUpAutoFragmentBinar10 = textView22;
        this.setupWarmUpManualFragmentBinar10 = textView23;
        this.setupWarmUpTSetPointFragmentBinar10 = textView24;
        this.setupWorkTimeFragmentBinar10 = textView25;
        this.setupWorkUnlimitedFragmentBinar10 = textView26;
        this.switchSetupEngineInputFragmentBinar10 = r33;
        this.switchSetupExternalOperatingFragmentBinar10 = r34;
        this.switchSetupPumpInStandbyFragmentBinar10 = r35;
        this.switchSetupPumpOnEngineFragmentBinar10 = r36;
        this.switchSetupSystem12HourFragmentBinar10 = r37;
        this.switchSetupSystemCelsiusFragmentBinar10 = r38;
        this.switchSetupSystemFahrenheitFragmentBinar10 = r39;
        this.switchSetupTurnOnFurnaceFragmentBinar10 = r40;
        this.switchSetupWarmUpAutoFragmentBinar10 = r41;
        this.switchSetupWarmUpManualFragmentBinar10 = r42;
        this.switchSetupWorkUnlimitedFragmentBinar10 = r43;
        this.textSetupFurnaceTempSetpointFragmentBinar10 = textView27;
        this.textSetupInfoHeaterIdFragmentBinar10 = textView28;
        this.textSetupInfoHeaterSvFragmentBinar10 = textView29;
        this.textSetupInfoModemSvFragmentBinar10 = textView30;
        this.textSetupInfoPanelSvFragmentBinar10 = textView31;
        this.textSetupInfoTotalHoursFragmentBinar10 = textView32;
        this.textSetupPreheaterTempSetpointFragmentBinar10 = editText2;
        this.textSetupWarmUpTempSetpointFragmentBinar10 = editText3;
        this.textViewSetupWorkTimeFragmentBinar10 = textView33;
    }

    @Override // androidx.viewbinding.ViewBinding
    public RelativeLayout getRoot() {
        return this.rootView;
    }

    public static FragmentSetupBinar10Binding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentSetupBinar10Binding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_setup_binar10, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static FragmentSetupBinar10Binding bind(View view) {
        int i = R.id.edit_setupDeviceName_fragment_binar10;
        EditText editText = (EditText) ViewBindings.findChildViewById(view, i);
        if (editText != null) {
            i = R.id.picker_setupWorkTime_fragment_binar10;
            TimePicker timePicker = (TimePicker) ViewBindings.findChildViewById(view, i);
            if (timePicker != null) {
                i = R.id.seek_setupFurnaceTempSetpoint_fragment_binar10;
                SeekBar seekBar = (SeekBar) ViewBindings.findChildViewById(view, i);
                if (seekBar != null) {
                    i = R.id.seek_setupPreheaterTempSetpoint_fragment_binar10;
                    SeekBar seekBar2 = (SeekBar) ViewBindings.findChildViewById(view, i);
                    if (seekBar2 != null) {
                        i = R.id.seek_setupWarmUpTempSetpoint_fragment_binar10;
                        SeekBar seekBar3 = (SeekBar) ViewBindings.findChildViewById(view, i);
                        if (seekBar3 != null) {
                            i = R.id.setupCelsius_fragment_binar10;
                            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                            if (textView != null) {
                                i = R.id.setupDeviceName_fragment_binar10;
                                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                                if (textView2 != null) {
                                    i = R.id.setupEngineInput_fragment_binar10;
                                    TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                                    if (textView3 != null) {
                                        i = R.id.setupExternalOperating_fragment_binar10;
                                        TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i);
                                        if (textView4 != null) {
                                            i = R.id.setupFahrenheit_fragment_binar10;
                                            TextView textView5 = (TextView) ViewBindings.findChildViewById(view, i);
                                            if (textView5 != null) {
                                                i = R.id.setupFurnaceTSetPoint_fragment_binar10;
                                                TextView textView6 = (TextView) ViewBindings.findChildViewById(view, i);
                                                if (textView6 != null) {
                                                    i = R.id.setupInfoCheckUpdate_fragment_binar10;
                                                    TextView textView7 = (TextView) ViewBindings.findChildViewById(view, i);
                                                    if (textView7 != null) {
                                                        i = R.id.setupInfo_fragment_binar10;
                                                        TextView textView8 = (TextView) ViewBindings.findChildViewById(view, i);
                                                        if (textView8 != null) {
                                                            i = R.id.setupInfoHeaterId_fragment_binar10;
                                                            TextView textView9 = (TextView) ViewBindings.findChildViewById(view, i);
                                                            if (textView9 != null) {
                                                                i = R.id.setupInfoHeaterSv_fragment_binar10;
                                                                TextView textView10 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                if (textView10 != null) {
                                                                    i = R.id.setupInfoModemSv_fragment_binar10;
                                                                    TextView textView11 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                    if (textView11 != null) {
                                                                        i = R.id.setupInfoPanelSv_fragment_binar10;
                                                                        TextView textView12 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                        if (textView12 != null) {
                                                                            i = R.id.setupInfoTotalHours_fragment_binar10;
                                                                            TextView textView13 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                            if (textView13 != null) {
                                                                                i = R.id.setupPreheaterAndWarmUp_fragment_binar10;
                                                                                TextView textView14 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                if (textView14 != null) {
                                                                                    i = R.id.setupPreheaterTSetPoint_fragment_binar10;
                                                                                    TextView textView15 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                    if (textView15 != null) {
                                                                                        i = R.id.setupPumpAndVehicleHeater_fragment_binar10;
                                                                                        TextView textView16 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                        if (textView16 != null) {
                                                                                            i = R.id.setupPumpInStandby_fragment_binar10;
                                                                                            TextView textView17 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                            if (textView17 != null) {
                                                                                                i = R.id.setupPumpOnEngine_fragment_binar10;
                                                                                                TextView textView18 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                if (textView18 != null) {
                                                                                                    i = R.id.setupSystem12Hour_fragment_binar10;
                                                                                                    TextView textView19 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                    if (textView19 != null) {
                                                                                                        i = R.id.setupSystem_fragment_binar10;
                                                                                                        TextView textView20 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                        if (textView20 != null) {
                                                                                                            i = R.id.setupTurnOnFurnace_fragment_binar10;
                                                                                                            TextView textView21 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                            if (textView21 != null) {
                                                                                                                i = R.id.setupWarmUpAuto_fragment_binar10;
                                                                                                                TextView textView22 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                if (textView22 != null) {
                                                                                                                    i = R.id.setupWarmUpManual_fragment_binar10;
                                                                                                                    TextView textView23 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                    if (textView23 != null) {
                                                                                                                        i = R.id.setupWarmUpTSetPoint_fragment_binar10;
                                                                                                                        TextView textView24 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                        if (textView24 != null) {
                                                                                                                            i = R.id.setupWorkTime_fragment_binar10;
                                                                                                                            TextView textView25 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                            if (textView25 != null) {
                                                                                                                                i = R.id.setupWorkUnlimited_fragment_binar10;
                                                                                                                                TextView textView26 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                if (textView26 != null) {
                                                                                                                                    i = R.id.switch_setupEngineInput_fragment_binar10;
                                                                                                                                    Switch r36 = (Switch) ViewBindings.findChildViewById(view, i);
                                                                                                                                    if (r36 != null) {
                                                                                                                                        i = R.id.switch_setupExternalOperating_fragment_binar10;
                                                                                                                                        Switch r37 = (Switch) ViewBindings.findChildViewById(view, i);
                                                                                                                                        if (r37 != null) {
                                                                                                                                            i = R.id.switch_setupPumpInStandby_fragment_binar10;
                                                                                                                                            Switch r38 = (Switch) ViewBindings.findChildViewById(view, i);
                                                                                                                                            if (r38 != null) {
                                                                                                                                                i = R.id.switch_setupPumpOnEngine_fragment_binar10;
                                                                                                                                                Switch r39 = (Switch) ViewBindings.findChildViewById(view, i);
                                                                                                                                                if (r39 != null) {
                                                                                                                                                    i = R.id.switch_setupSystem12Hour_fragment_binar10;
                                                                                                                                                    Switch r40 = (Switch) ViewBindings.findChildViewById(view, i);
                                                                                                                                                    if (r40 != null) {
                                                                                                                                                        i = R.id.switch_setupSystemCelsius_fragment_binar10;
                                                                                                                                                        Switch r41 = (Switch) ViewBindings.findChildViewById(view, i);
                                                                                                                                                        if (r41 != null) {
                                                                                                                                                            i = R.id.switch_setupSystemFahrenheit_fragment_binar10;
                                                                                                                                                            Switch r42 = (Switch) ViewBindings.findChildViewById(view, i);
                                                                                                                                                            if (r42 != null) {
                                                                                                                                                                i = R.id.switch_setupTurnOnFurnace_fragment_binar10;
                                                                                                                                                                Switch r43 = (Switch) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                if (r43 != null) {
                                                                                                                                                                    i = R.id.switch_setupWarmUpAuto_fragment_binar10;
                                                                                                                                                                    Switch r44 = (Switch) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                    if (r44 != null) {
                                                                                                                                                                        i = R.id.switch_setupWarmUpManual_fragment_binar10;
                                                                                                                                                                        Switch r45 = (Switch) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                        if (r45 != null) {
                                                                                                                                                                            i = R.id.switch_setupWorkUnlimited_fragment_binar10;
                                                                                                                                                                            Switch r46 = (Switch) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                            if (r46 != null) {
                                                                                                                                                                                i = R.id.text_setupFurnaceTempSetpoint_fragment_binar10;
                                                                                                                                                                                TextView textView27 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                if (textView27 != null) {
                                                                                                                                                                                    i = R.id.text_setupInfoHeaterId_fragment_binar10;
                                                                                                                                                                                    TextView textView28 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                    if (textView28 != null) {
                                                                                                                                                                                        i = R.id.text_setupInfoHeaterSv_fragment_binar10;
                                                                                                                                                                                        TextView textView29 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                        if (textView29 != null) {
                                                                                                                                                                                            i = R.id.text_setupInfoModemSv_fragment_binar10;
                                                                                                                                                                                            TextView textView30 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                            if (textView30 != null) {
                                                                                                                                                                                                i = R.id.text_setupInfoPanelSv_fragment_binar10;
                                                                                                                                                                                                TextView textView31 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                if (textView31 != null) {
                                                                                                                                                                                                    i = R.id.text_setupInfoTotalHours_fragment_binar10;
                                                                                                                                                                                                    TextView textView32 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                    if (textView32 != null) {
                                                                                                                                                                                                        i = R.id.text_setupPreheaterTempSetpoint_fragment_binar10;
                                                                                                                                                                                                        EditText editText2 = (EditText) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                        if (editText2 != null) {
                                                                                                                                                                                                            i = R.id.text_setupWarmUpTempSetpoint_fragment_binar10;
                                                                                                                                                                                                            EditText editText3 = (EditText) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                            if (editText3 != null) {
                                                                                                                                                                                                                i = R.id.textView_setupWorkTime_fragment_binar10;
                                                                                                                                                                                                                TextView textView33 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                if (textView33 != null) {
                                                                                                                                                                                                                    return new FragmentSetupBinar10Binding((RelativeLayout) view, editText, timePicker, seekBar, seekBar2, seekBar3, textView, textView2, textView3, textView4, textView5, textView6, textView7, textView8, textView9, textView10, textView11, textView12, textView13, textView14, textView15, textView16, textView17, textView18, textView19, textView20, textView21, textView22, textView23, textView24, textView25, textView26, r36, r37, r38, r39, r40, r41, r42, r43, r44, r45, r46, textView27, textView28, textView29, textView30, textView31, textView32, editText2, editText3, textView33);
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

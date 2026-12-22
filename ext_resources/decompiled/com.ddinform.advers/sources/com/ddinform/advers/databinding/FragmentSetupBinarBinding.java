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
public final class FragmentSetupBinarBinding implements ViewBinding {
    public final EditText editSetupDeviceNameFragmentBinar;
    public final LinearLayout layoutCheckUpdateFragmentBinar;
    public final TimePicker pickerSetupWorkTimeFragmentBinar;
    private final RelativeLayout rootView;
    public final SeekBar seekSetupFurnaceTempSetpointFragmentBinar;
    public final SeekBar seekSetupPreheaterTempSetpointFragmentBinar;
    public final SeekBar seekSetupWarmUpTempSetpointFragmentBinar;
    public final TextView setupCelsiusFragmentBinar;
    public final TextView setupDeviceNameFragmentBinar;
    public final TextView setupEngineInputFragmentBinar;
    public final TextView setupExternalOperatingFragmentBinar;
    public final TextView setupFahrenheitFragmentBinar;
    public final TextView setupFurnaceTSetPointFragmentBinar;
    public final Button setupInfoCheckUpdateFragmentBinar;
    public final Button setupInfoDebugFragmentBinar;
    public final TextView setupInfoFragmentBinar;
    public final TextView setupInfoHeaterIdFragmentBinar;
    public final TextView setupInfoHeaterSvFragmentBinar;
    public final TextView setupInfoModemSvFragmentBinar;
    public final TextView setupInfoPanelSvFragmentBinar;
    public final TextView setupInfoTotalHoursFragmentBinar;
    public final TextView setupPreheaterAndWarmUpFragmentBinar;
    public final TextView setupPreheaterTSetPointFragmentBinar;
    public final TextView setupPumpAndVehicleHeaterFragmentBinar;
    public final TextView setupPumpInStandbyFragmentBinar;
    public final TextView setupPumpOnEngineFragmentBinar;
    public final TextView setupSystem12HourFragmentBinar;
    public final TextView setupSystemFragmentBinar;
    public final TextView setupTurnOnFurnaceFragmentBinar;
    public final TextView setupWarmUpAutoFragmentBinar;
    public final TextView setupWarmUpManualFragmentBinar;
    public final TextView setupWarmUpTSetPointFragmentBinar;
    public final TextView setupWorkTimeFragmentBinar;
    public final TextView setupWorkUnlimitedFragmentBinar;
    public final Switch switchSetupEngineInputFragmentBinar;
    public final Switch switchSetupExternalOperatingFragmentBinar;
    public final Switch switchSetupPumpInStandbyFragmentBinar;
    public final Switch switchSetupPumpOnEngineFragmentBinar;
    public final Switch switchSetupSystem12HourFragmentBinar;
    public final Switch switchSetupSystemCelsiusFragmentBinar;
    public final Switch switchSetupSystemFahrenheitFragmentBinar;
    public final Switch switchSetupTurnOnFurnaceFragmentBinar;
    public final Switch switchSetupWarmUpAutoFragmentBinar;
    public final Switch switchSetupWarmUpManualFragmentBinar;
    public final Switch switchSetupWorkUnlimitedFragmentBinar;
    public final EditText textSetupFurnaceTempSetpointFragmentBinar;
    public final EditText textSetupInfoHeaterIdFragmentBinar;
    public final TextView textSetupInfoHeaterSvFragmentBinar;
    public final TextView textSetupInfoModemSvFragmentBinar;
    public final TextView textSetupInfoPanelSvFragmentBinar;
    public final TextView textSetupInfoTotalHoursFragmentBinar;
    public final EditText textSetupPreheaterTempSetpointFragmentBinar;
    public final EditText textSetupWarmUpTempSetpointFragmentBinar;
    public final TextView textViewSetupWorkTimeFragmentBinar;
    public final LinearLayout viewSetupEngineInputFragmentBinar;

    private FragmentSetupBinarBinding(RelativeLayout relativeLayout, EditText editText, LinearLayout linearLayout, TimePicker timePicker, SeekBar seekBar, SeekBar seekBar2, SeekBar seekBar3, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, Button button, Button button2, TextView textView7, TextView textView8, TextView textView9, TextView textView10, TextView textView11, TextView textView12, TextView textView13, TextView textView14, TextView textView15, TextView textView16, TextView textView17, TextView textView18, TextView textView19, TextView textView20, TextView textView21, TextView textView22, TextView textView23, TextView textView24, TextView textView25, Switch r35, Switch r36, Switch r37, Switch r38, Switch r39, Switch r40, Switch r41, Switch r42, Switch r43, Switch r44, Switch r45, EditText editText2, EditText editText3, TextView textView26, TextView textView27, TextView textView28, TextView textView29, EditText editText4, EditText editText5, TextView textView30, LinearLayout linearLayout2) {
        this.rootView = relativeLayout;
        this.editSetupDeviceNameFragmentBinar = editText;
        this.layoutCheckUpdateFragmentBinar = linearLayout;
        this.pickerSetupWorkTimeFragmentBinar = timePicker;
        this.seekSetupFurnaceTempSetpointFragmentBinar = seekBar;
        this.seekSetupPreheaterTempSetpointFragmentBinar = seekBar2;
        this.seekSetupWarmUpTempSetpointFragmentBinar = seekBar3;
        this.setupCelsiusFragmentBinar = textView;
        this.setupDeviceNameFragmentBinar = textView2;
        this.setupEngineInputFragmentBinar = textView3;
        this.setupExternalOperatingFragmentBinar = textView4;
        this.setupFahrenheitFragmentBinar = textView5;
        this.setupFurnaceTSetPointFragmentBinar = textView6;
        this.setupInfoCheckUpdateFragmentBinar = button;
        this.setupInfoDebugFragmentBinar = button2;
        this.setupInfoFragmentBinar = textView7;
        this.setupInfoHeaterIdFragmentBinar = textView8;
        this.setupInfoHeaterSvFragmentBinar = textView9;
        this.setupInfoModemSvFragmentBinar = textView10;
        this.setupInfoPanelSvFragmentBinar = textView11;
        this.setupInfoTotalHoursFragmentBinar = textView12;
        this.setupPreheaterAndWarmUpFragmentBinar = textView13;
        this.setupPreheaterTSetPointFragmentBinar = textView14;
        this.setupPumpAndVehicleHeaterFragmentBinar = textView15;
        this.setupPumpInStandbyFragmentBinar = textView16;
        this.setupPumpOnEngineFragmentBinar = textView17;
        this.setupSystem12HourFragmentBinar = textView18;
        this.setupSystemFragmentBinar = textView19;
        this.setupTurnOnFurnaceFragmentBinar = textView20;
        this.setupWarmUpAutoFragmentBinar = textView21;
        this.setupWarmUpManualFragmentBinar = textView22;
        this.setupWarmUpTSetPointFragmentBinar = textView23;
        this.setupWorkTimeFragmentBinar = textView24;
        this.setupWorkUnlimitedFragmentBinar = textView25;
        this.switchSetupEngineInputFragmentBinar = r35;
        this.switchSetupExternalOperatingFragmentBinar = r36;
        this.switchSetupPumpInStandbyFragmentBinar = r37;
        this.switchSetupPumpOnEngineFragmentBinar = r38;
        this.switchSetupSystem12HourFragmentBinar = r39;
        this.switchSetupSystemCelsiusFragmentBinar = r40;
        this.switchSetupSystemFahrenheitFragmentBinar = r41;
        this.switchSetupTurnOnFurnaceFragmentBinar = r42;
        this.switchSetupWarmUpAutoFragmentBinar = r43;
        this.switchSetupWarmUpManualFragmentBinar = r44;
        this.switchSetupWorkUnlimitedFragmentBinar = r45;
        this.textSetupFurnaceTempSetpointFragmentBinar = editText2;
        this.textSetupInfoHeaterIdFragmentBinar = editText3;
        this.textSetupInfoHeaterSvFragmentBinar = textView26;
        this.textSetupInfoModemSvFragmentBinar = textView27;
        this.textSetupInfoPanelSvFragmentBinar = textView28;
        this.textSetupInfoTotalHoursFragmentBinar = textView29;
        this.textSetupPreheaterTempSetpointFragmentBinar = editText4;
        this.textSetupWarmUpTempSetpointFragmentBinar = editText5;
        this.textViewSetupWorkTimeFragmentBinar = textView30;
        this.viewSetupEngineInputFragmentBinar = linearLayout2;
    }

    @Override // androidx.viewbinding.ViewBinding
    public RelativeLayout getRoot() {
        return this.rootView;
    }

    public static FragmentSetupBinarBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentSetupBinarBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_setup_binar, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static FragmentSetupBinarBinding bind(View view) {
        int i = R.id.edit_setupDeviceName_fragment_binar;
        EditText editText = (EditText) ViewBindings.findChildViewById(view, i);
        if (editText != null) {
            i = R.id.layout_check_update_fragment_binar;
            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
            if (linearLayout != null) {
                i = R.id.picker_setupWorkTime_fragment_binar;
                TimePicker timePicker = (TimePicker) ViewBindings.findChildViewById(view, i);
                if (timePicker != null) {
                    i = R.id.seek_setupFurnaceTempSetpoint_fragment_binar;
                    SeekBar seekBar = (SeekBar) ViewBindings.findChildViewById(view, i);
                    if (seekBar != null) {
                        i = R.id.seek_setupPreheaterTempSetpoint_fragment_binar;
                        SeekBar seekBar2 = (SeekBar) ViewBindings.findChildViewById(view, i);
                        if (seekBar2 != null) {
                            i = R.id.seek_setupWarmUpTempSetpoint_fragment_binar;
                            SeekBar seekBar3 = (SeekBar) ViewBindings.findChildViewById(view, i);
                            if (seekBar3 != null) {
                                i = R.id.setupCelsius_fragment_binar;
                                TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                                if (textView != null) {
                                    i = R.id.setupDeviceName_fragment_binar;
                                    TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                                    if (textView2 != null) {
                                        i = R.id.setupEngineInput_fragment_binar;
                                        TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                                        if (textView3 != null) {
                                            i = R.id.setupExternalOperating_fragment_binar;
                                            TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i);
                                            if (textView4 != null) {
                                                i = R.id.setupFahrenheit_fragment_binar;
                                                TextView textView5 = (TextView) ViewBindings.findChildViewById(view, i);
                                                if (textView5 != null) {
                                                    i = R.id.setupFurnaceTSetPoint_fragment_binar;
                                                    TextView textView6 = (TextView) ViewBindings.findChildViewById(view, i);
                                                    if (textView6 != null) {
                                                        i = R.id.setupInfoCheckUpdate_fragment_binar;
                                                        Button button = (Button) ViewBindings.findChildViewById(view, i);
                                                        if (button != null) {
                                                            i = R.id.setupInfoDebug_fragment_binar;
                                                            Button button2 = (Button) ViewBindings.findChildViewById(view, i);
                                                            if (button2 != null) {
                                                                i = R.id.setupInfo_fragment_binar;
                                                                TextView textView7 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                if (textView7 != null) {
                                                                    i = R.id.setupInfoHeaterId_fragment_binar;
                                                                    TextView textView8 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                    if (textView8 != null) {
                                                                        i = R.id.setupInfoHeaterSv_fragment_binar;
                                                                        TextView textView9 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                        if (textView9 != null) {
                                                                            i = R.id.setupInfoModemSv_fragment_binar;
                                                                            TextView textView10 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                            if (textView10 != null) {
                                                                                i = R.id.setupInfoPanelSv_fragment_binar;
                                                                                TextView textView11 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                if (textView11 != null) {
                                                                                    i = R.id.setupInfoTotalHours_fragment_binar;
                                                                                    TextView textView12 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                    if (textView12 != null) {
                                                                                        i = R.id.setupPreheaterAndWarmUp_fragment_binar;
                                                                                        TextView textView13 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                        if (textView13 != null) {
                                                                                            i = R.id.setupPreheaterTSetPoint_fragment_binar;
                                                                                            TextView textView14 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                            if (textView14 != null) {
                                                                                                i = R.id.setupPumpAndVehicleHeater_fragment_binar;
                                                                                                TextView textView15 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                if (textView15 != null) {
                                                                                                    i = R.id.setupPumpInStandby_fragment_binar;
                                                                                                    TextView textView16 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                    if (textView16 != null) {
                                                                                                        i = R.id.setupPumpOnEngine_fragment_binar;
                                                                                                        TextView textView17 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                        if (textView17 != null) {
                                                                                                            i = R.id.setupSystem12Hour_fragment_binar;
                                                                                                            TextView textView18 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                            if (textView18 != null) {
                                                                                                                i = R.id.setupSystem_fragment_binar;
                                                                                                                TextView textView19 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                if (textView19 != null) {
                                                                                                                    i = R.id.setupTurnOnFurnace_fragment_binar;
                                                                                                                    TextView textView20 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                    if (textView20 != null) {
                                                                                                                        i = R.id.setupWarmUpAuto_fragment_binar;
                                                                                                                        TextView textView21 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                        if (textView21 != null) {
                                                                                                                            i = R.id.setupWarmUpManual_fragment_binar;
                                                                                                                            TextView textView22 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                            if (textView22 != null) {
                                                                                                                                i = R.id.setupWarmUpTSetPoint_fragment_binar;
                                                                                                                                TextView textView23 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                if (textView23 != null) {
                                                                                                                                    i = R.id.setupWorkTime_fragment_binar;
                                                                                                                                    TextView textView24 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                    if (textView24 != null) {
                                                                                                                                        i = R.id.setupWorkUnlimited_fragment_binar;
                                                                                                                                        TextView textView25 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                        if (textView25 != null) {
                                                                                                                                            i = R.id.switch_setupEngineInput_fragment_binar;
                                                                                                                                            Switch r38 = (Switch) ViewBindings.findChildViewById(view, i);
                                                                                                                                            if (r38 != null) {
                                                                                                                                                i = R.id.switch_setupExternalOperating_fragment_binar;
                                                                                                                                                Switch r39 = (Switch) ViewBindings.findChildViewById(view, i);
                                                                                                                                                if (r39 != null) {
                                                                                                                                                    i = R.id.switch_setupPumpInStandby_fragment_binar;
                                                                                                                                                    Switch r40 = (Switch) ViewBindings.findChildViewById(view, i);
                                                                                                                                                    if (r40 != null) {
                                                                                                                                                        i = R.id.switch_setupPumpOnEngine_fragment_binar;
                                                                                                                                                        Switch r41 = (Switch) ViewBindings.findChildViewById(view, i);
                                                                                                                                                        if (r41 != null) {
                                                                                                                                                            i = R.id.switch_setupSystem12Hour_fragment_binar;
                                                                                                                                                            Switch r42 = (Switch) ViewBindings.findChildViewById(view, i);
                                                                                                                                                            if (r42 != null) {
                                                                                                                                                                i = R.id.switch_setupSystemCelsius_fragment_binar;
                                                                                                                                                                Switch r43 = (Switch) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                if (r43 != null) {
                                                                                                                                                                    i = R.id.switch_setupSystemFahrenheit_fragment_binar;
                                                                                                                                                                    Switch r44 = (Switch) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                    if (r44 != null) {
                                                                                                                                                                        i = R.id.switch_setupTurnOnFurnace_fragment_binar;
                                                                                                                                                                        Switch r45 = (Switch) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                        if (r45 != null) {
                                                                                                                                                                            i = R.id.switch_setupWarmUpAuto_fragment_binar;
                                                                                                                                                                            Switch r46 = (Switch) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                            if (r46 != null) {
                                                                                                                                                                                i = R.id.switch_setupWarmUpManual_fragment_binar;
                                                                                                                                                                                Switch r47 = (Switch) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                if (r47 != null) {
                                                                                                                                                                                    i = R.id.switch_setupWorkUnlimited_fragment_binar;
                                                                                                                                                                                    Switch r48 = (Switch) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                    if (r48 != null) {
                                                                                                                                                                                        i = R.id.text_setupFurnaceTempSetpoint_fragment_binar;
                                                                                                                                                                                        EditText editText2 = (EditText) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                        if (editText2 != null) {
                                                                                                                                                                                            i = R.id.text_setupInfoHeaterId_fragment_binar;
                                                                                                                                                                                            EditText editText3 = (EditText) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                            if (editText3 != null) {
                                                                                                                                                                                                i = R.id.text_setupInfoHeaterSv_fragment_binar;
                                                                                                                                                                                                TextView textView26 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                if (textView26 != null) {
                                                                                                                                                                                                    i = R.id.text_setupInfoModemSv_fragment_binar;
                                                                                                                                                                                                    TextView textView27 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                    if (textView27 != null) {
                                                                                                                                                                                                        i = R.id.text_setupInfoPanelSv_fragment_binar;
                                                                                                                                                                                                        TextView textView28 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                        if (textView28 != null) {
                                                                                                                                                                                                            i = R.id.text_setupInfoTotalHours_fragment_binar;
                                                                                                                                                                                                            TextView textView29 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                            if (textView29 != null) {
                                                                                                                                                                                                                i = R.id.text_setupPreheaterTempSetpoint_fragment_binar;
                                                                                                                                                                                                                EditText editText4 = (EditText) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                if (editText4 != null) {
                                                                                                                                                                                                                    i = R.id.text_setupWarmUpTempSetpoint_fragment_binar;
                                                                                                                                                                                                                    EditText editText5 = (EditText) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                    if (editText5 != null) {
                                                                                                                                                                                                                        i = R.id.textView_setupWorkTime_fragment_binar;
                                                                                                                                                                                                                        TextView textView30 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                        if (textView30 != null) {
                                                                                                                                                                                                                            i = R.id.view_setupEngineInput_fragment_binar;
                                                                                                                                                                                                                            LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                            if (linearLayout2 != null) {
                                                                                                                                                                                                                                return new FragmentSetupBinarBinding((RelativeLayout) view, editText, linearLayout, timePicker, seekBar, seekBar2, seekBar3, textView, textView2, textView3, textView4, textView5, textView6, button, button2, textView7, textView8, textView9, textView10, textView11, textView12, textView13, textView14, textView15, textView16, textView17, textView18, textView19, textView20, textView21, textView22, textView23, textView24, textView25, r38, r39, r40, r41, r42, r43, r44, r45, r46, r47, r48, editText2, editText3, textView26, textView27, textView28, textView29, editText4, editText5, textView30, linearLayout2);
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

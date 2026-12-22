package com.ddinform.advers.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.SeekBar;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.TimePicker;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.ddinform.advers.R;

/* JADX INFO: loaded from: classes.dex */
public final class ActivitySetupBinarBinding implements ViewBinding {
    public final ImageButton btnHome;
    public final ImageButton btnSetup;
    public final ImageButton btnTimer;
    public final EditText editSetupDeviceName;
    public final LinearLayout layoutCheckUpdate;
    public final LinearLayout layoutDown;
    public final TimePicker pickerSetupWorkTime;
    private final RelativeLayout rootView;
    public final SeekBar seekSetupFurnaceTempSetpoint;
    public final SeekBar seekSetupPreheaterTempSetpoint;
    public final SeekBar seekSetupWarmUpTempSetpoint;
    public final TextView setupCelsius;
    public final TextView setupDeviceName;
    public final TextView setupEngineInput;
    public final TextView setupExternalOperating;
    public final TextView setupFahrenheit;
    public final TextView setupFurnaceTSetPoint;
    public final TextView setupInfo;
    public final TextView setupInfoCheckUpdate;
    public final TextView setupInfoDebug;
    public final TextView setupInfoHeaterId;
    public final TextView setupInfoHeaterSv;
    public final TextView setupInfoModemSv;
    public final TextView setupInfoPanelSv;
    public final TextView setupInfoTotalHours;
    public final TextView setupPreheaterAndWarmUp;
    public final TextView setupPreheaterTSetPoint;
    public final TextView setupPumpAndVehicleHeater;
    public final TextView setupPumpInStandby;
    public final TextView setupPumpOnEngine;
    public final ScrollView setupScrollView;
    public final TextView setupSystem;
    public final TextView setupSystem12Hour;
    public final TextView setupTurnOnFurnace;
    public final TextView setupWarmUpAuto;
    public final TextView setupWarmUpManual;
    public final TextView setupWarmUpTSetPoint;
    public final TextView setupWorkTime;
    public final TextView setupWorkUnlimited;
    public final Switch switchSetupEngineInput;
    public final Switch switchSetupExternalOperating;
    public final Switch switchSetupPumpInStandby;
    public final Switch switchSetupPumpOnEngine;
    public final Switch switchSetupSystem12Hour;
    public final Switch switchSetupSystemCelsius;
    public final Switch switchSetupSystemFahrenheit;
    public final Switch switchSetupTurnOnFurnace;
    public final Switch switchSetupWarmUpAuto;
    public final Switch switchSetupWarmUpManual;
    public final Switch switchSetupWorkUnlimited;
    public final TextView textSetupFurnaceTempSetpoint;
    public final TextView textSetupInfoHeaterId;
    public final TextView textSetupInfoHeaterSv;
    public final TextView textSetupInfoModemSv;
    public final TextView textSetupInfoPanelSv;
    public final TextView textSetupInfoTotalHours;
    public final TextView textSetupPreheaterTempSetpoint;
    public final TextView textSetupWarmUpTempSetpoint;
    public final TextView textViewSetupWorkTime;
    public final LinearLayout viewSetupEngineInput;

    private ActivitySetupBinarBinding(RelativeLayout relativeLayout, ImageButton imageButton, ImageButton imageButton2, ImageButton imageButton3, EditText editText, LinearLayout linearLayout, LinearLayout linearLayout2, TimePicker timePicker, SeekBar seekBar, SeekBar seekBar2, SeekBar seekBar3, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7, TextView textView8, TextView textView9, TextView textView10, TextView textView11, TextView textView12, TextView textView13, TextView textView14, TextView textView15, TextView textView16, TextView textView17, TextView textView18, TextView textView19, ScrollView scrollView, TextView textView20, TextView textView21, TextView textView22, TextView textView23, TextView textView24, TextView textView25, TextView textView26, TextView textView27, Switch r40, Switch r41, Switch r42, Switch r43, Switch r44, Switch r45, Switch r46, Switch r47, Switch r48, Switch r49, Switch r50, TextView textView28, TextView textView29, TextView textView30, TextView textView31, TextView textView32, TextView textView33, TextView textView34, TextView textView35, TextView textView36, LinearLayout linearLayout3) {
        this.rootView = relativeLayout;
        this.btnHome = imageButton;
        this.btnSetup = imageButton2;
        this.btnTimer = imageButton3;
        this.editSetupDeviceName = editText;
        this.layoutCheckUpdate = linearLayout;
        this.layoutDown = linearLayout2;
        this.pickerSetupWorkTime = timePicker;
        this.seekSetupFurnaceTempSetpoint = seekBar;
        this.seekSetupPreheaterTempSetpoint = seekBar2;
        this.seekSetupWarmUpTempSetpoint = seekBar3;
        this.setupCelsius = textView;
        this.setupDeviceName = textView2;
        this.setupEngineInput = textView3;
        this.setupExternalOperating = textView4;
        this.setupFahrenheit = textView5;
        this.setupFurnaceTSetPoint = textView6;
        this.setupInfo = textView7;
        this.setupInfoCheckUpdate = textView8;
        this.setupInfoDebug = textView9;
        this.setupInfoHeaterId = textView10;
        this.setupInfoHeaterSv = textView11;
        this.setupInfoModemSv = textView12;
        this.setupInfoPanelSv = textView13;
        this.setupInfoTotalHours = textView14;
        this.setupPreheaterAndWarmUp = textView15;
        this.setupPreheaterTSetPoint = textView16;
        this.setupPumpAndVehicleHeater = textView17;
        this.setupPumpInStandby = textView18;
        this.setupPumpOnEngine = textView19;
        this.setupScrollView = scrollView;
        this.setupSystem = textView20;
        this.setupSystem12Hour = textView21;
        this.setupTurnOnFurnace = textView22;
        this.setupWarmUpAuto = textView23;
        this.setupWarmUpManual = textView24;
        this.setupWarmUpTSetPoint = textView25;
        this.setupWorkTime = textView26;
        this.setupWorkUnlimited = textView27;
        this.switchSetupEngineInput = r40;
        this.switchSetupExternalOperating = r41;
        this.switchSetupPumpInStandby = r42;
        this.switchSetupPumpOnEngine = r43;
        this.switchSetupSystem12Hour = r44;
        this.switchSetupSystemCelsius = r45;
        this.switchSetupSystemFahrenheit = r46;
        this.switchSetupTurnOnFurnace = r47;
        this.switchSetupWarmUpAuto = r48;
        this.switchSetupWarmUpManual = r49;
        this.switchSetupWorkUnlimited = r50;
        this.textSetupFurnaceTempSetpoint = textView28;
        this.textSetupInfoHeaterId = textView29;
        this.textSetupInfoHeaterSv = textView30;
        this.textSetupInfoModemSv = textView31;
        this.textSetupInfoPanelSv = textView32;
        this.textSetupInfoTotalHours = textView33;
        this.textSetupPreheaterTempSetpoint = textView34;
        this.textSetupWarmUpTempSetpoint = textView35;
        this.textViewSetupWorkTime = textView36;
        this.viewSetupEngineInput = linearLayout3;
    }

    @Override // androidx.viewbinding.ViewBinding
    public RelativeLayout getRoot() {
        return this.rootView;
    }

    public static ActivitySetupBinarBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ActivitySetupBinarBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_setup_binar, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static ActivitySetupBinarBinding bind(View view) {
        int i = R.id.btn_home;
        ImageButton imageButton = (ImageButton) ViewBindings.findChildViewById(view, i);
        if (imageButton != null) {
            i = R.id.btn_setup;
            ImageButton imageButton2 = (ImageButton) ViewBindings.findChildViewById(view, i);
            if (imageButton2 != null) {
                i = R.id.btn_timer;
                ImageButton imageButton3 = (ImageButton) ViewBindings.findChildViewById(view, i);
                if (imageButton3 != null) {
                    i = R.id.edit_setupDeviceName;
                    EditText editText = (EditText) ViewBindings.findChildViewById(view, i);
                    if (editText != null) {
                        i = R.id.layout_check_update;
                        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                        if (linearLayout != null) {
                            i = R.id.layout_down;
                            LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                            if (linearLayout2 != null) {
                                i = R.id.picker_setupWorkTime;
                                TimePicker timePicker = (TimePicker) ViewBindings.findChildViewById(view, i);
                                if (timePicker != null) {
                                    i = R.id.seek_setupFurnaceTempSetpoint;
                                    SeekBar seekBar = (SeekBar) ViewBindings.findChildViewById(view, i);
                                    if (seekBar != null) {
                                        i = R.id.seek_setupPreheaterTempSetpoint;
                                        SeekBar seekBar2 = (SeekBar) ViewBindings.findChildViewById(view, i);
                                        if (seekBar2 != null) {
                                            i = R.id.seek_setupWarmUpTempSetpoint;
                                            SeekBar seekBar3 = (SeekBar) ViewBindings.findChildViewById(view, i);
                                            if (seekBar3 != null) {
                                                i = R.id.setupCelsius;
                                                TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                                                if (textView != null) {
                                                    i = R.id.setupDeviceName;
                                                    TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                                                    if (textView2 != null) {
                                                        i = R.id.setupEngineInput;
                                                        TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                                                        if (textView3 != null) {
                                                            i = R.id.setupExternalOperating;
                                                            TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i);
                                                            if (textView4 != null) {
                                                                i = R.id.setupFahrenheit;
                                                                TextView textView5 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                if (textView5 != null) {
                                                                    i = R.id.setupFurnaceTSetPoint;
                                                                    TextView textView6 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                    if (textView6 != null) {
                                                                        i = R.id.setupInfo;
                                                                        TextView textView7 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                        if (textView7 != null) {
                                                                            i = R.id.setupInfoCheckUpdate;
                                                                            TextView textView8 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                            if (textView8 != null) {
                                                                                i = R.id.setupInfoDebug;
                                                                                TextView textView9 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                if (textView9 != null) {
                                                                                    i = R.id.setupInfoHeaterId;
                                                                                    TextView textView10 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                    if (textView10 != null) {
                                                                                        i = R.id.setupInfoHeaterSv;
                                                                                        TextView textView11 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                        if (textView11 != null) {
                                                                                            i = R.id.setupInfoModemSv;
                                                                                            TextView textView12 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                            if (textView12 != null) {
                                                                                                i = R.id.setupInfoPanelSv;
                                                                                                TextView textView13 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                if (textView13 != null) {
                                                                                                    i = R.id.setupInfoTotalHours;
                                                                                                    TextView textView14 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                    if (textView14 != null) {
                                                                                                        i = R.id.setupPreheaterAndWarmUp;
                                                                                                        TextView textView15 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                        if (textView15 != null) {
                                                                                                            i = R.id.setupPreheaterTSetPoint;
                                                                                                            TextView textView16 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                            if (textView16 != null) {
                                                                                                                i = R.id.setupPumpAndVehicleHeater;
                                                                                                                TextView textView17 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                if (textView17 != null) {
                                                                                                                    i = R.id.setupPumpInStandby;
                                                                                                                    TextView textView18 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                    if (textView18 != null) {
                                                                                                                        i = R.id.setupPumpOnEngine;
                                                                                                                        TextView textView19 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                        if (textView19 != null) {
                                                                                                                            i = R.id.setup_scrollView;
                                                                                                                            ScrollView scrollView = (ScrollView) ViewBindings.findChildViewById(view, i);
                                                                                                                            if (scrollView != null) {
                                                                                                                                i = R.id.setupSystem;
                                                                                                                                TextView textView20 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                if (textView20 != null) {
                                                                                                                                    i = R.id.setupSystem12Hour;
                                                                                                                                    TextView textView21 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                    if (textView21 != null) {
                                                                                                                                        i = R.id.setupTurnOnFurnace;
                                                                                                                                        TextView textView22 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                        if (textView22 != null) {
                                                                                                                                            i = R.id.setupWarmUpAuto;
                                                                                                                                            TextView textView23 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                            if (textView23 != null) {
                                                                                                                                                i = R.id.setupWarmUpManual;
                                                                                                                                                TextView textView24 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                if (textView24 != null) {
                                                                                                                                                    i = R.id.setupWarmUpTSetPoint;
                                                                                                                                                    TextView textView25 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                    if (textView25 != null) {
                                                                                                                                                        i = R.id.setupWorkTime;
                                                                                                                                                        TextView textView26 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                        if (textView26 != null) {
                                                                                                                                                            i = R.id.setupWorkUnlimited;
                                                                                                                                                            TextView textView27 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                            if (textView27 != null) {
                                                                                                                                                                i = R.id.switch_setupEngineInput;
                                                                                                                                                                Switch r43 = (Switch) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                if (r43 != null) {
                                                                                                                                                                    i = R.id.switch_setupExternalOperating;
                                                                                                                                                                    Switch r44 = (Switch) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                    if (r44 != null) {
                                                                                                                                                                        i = R.id.switch_setupPumpInStandby;
                                                                                                                                                                        Switch r45 = (Switch) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                        if (r45 != null) {
                                                                                                                                                                            i = R.id.switch_setupPumpOnEngine;
                                                                                                                                                                            Switch r46 = (Switch) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                            if (r46 != null) {
                                                                                                                                                                                i = R.id.switch_setupSystem12Hour;
                                                                                                                                                                                Switch r47 = (Switch) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                if (r47 != null) {
                                                                                                                                                                                    i = R.id.switch_setupSystemCelsius;
                                                                                                                                                                                    Switch r48 = (Switch) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                    if (r48 != null) {
                                                                                                                                                                                        i = R.id.switch_setupSystemFahrenheit;
                                                                                                                                                                                        Switch r49 = (Switch) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                        if (r49 != null) {
                                                                                                                                                                                            i = R.id.switch_setupTurnOnFurnace;
                                                                                                                                                                                            Switch r50 = (Switch) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                            if (r50 != null) {
                                                                                                                                                                                                i = R.id.switch_setupWarmUpAuto;
                                                                                                                                                                                                Switch r51 = (Switch) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                if (r51 != null) {
                                                                                                                                                                                                    i = R.id.switch_setupWarmUpManual;
                                                                                                                                                                                                    Switch r52 = (Switch) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                    if (r52 != null) {
                                                                                                                                                                                                        i = R.id.switch_setupWorkUnlimited;
                                                                                                                                                                                                        Switch r53 = (Switch) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                        if (r53 != null) {
                                                                                                                                                                                                            i = R.id.text_setupFurnaceTempSetpoint;
                                                                                                                                                                                                            TextView textView28 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                            if (textView28 != null) {
                                                                                                                                                                                                                i = R.id.text_setupInfoHeaterId;
                                                                                                                                                                                                                TextView textView29 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                if (textView29 != null) {
                                                                                                                                                                                                                    i = R.id.text_setupInfoHeaterSv;
                                                                                                                                                                                                                    TextView textView30 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                    if (textView30 != null) {
                                                                                                                                                                                                                        i = R.id.text_setupInfoModemSv;
                                                                                                                                                                                                                        TextView textView31 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                        if (textView31 != null) {
                                                                                                                                                                                                                            i = R.id.text_setupInfoPanelSv;
                                                                                                                                                                                                                            TextView textView32 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                            if (textView32 != null) {
                                                                                                                                                                                                                                i = R.id.text_setupInfoTotalHours;
                                                                                                                                                                                                                                TextView textView33 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                if (textView33 != null) {
                                                                                                                                                                                                                                    i = R.id.text_setupPreheaterTempSetpoint;
                                                                                                                                                                                                                                    TextView textView34 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                    if (textView34 != null) {
                                                                                                                                                                                                                                        i = R.id.text_setupWarmUpTempSetpoint;
                                                                                                                                                                                                                                        TextView textView35 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                        if (textView35 != null) {
                                                                                                                                                                                                                                            i = R.id.textView_setupWorkTime;
                                                                                                                                                                                                                                            TextView textView36 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                            if (textView36 != null) {
                                                                                                                                                                                                                                                i = R.id.view_setupEngineInput;
                                                                                                                                                                                                                                                LinearLayout linearLayout3 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                if (linearLayout3 != null) {
                                                                                                                                                                                                                                                    return new ActivitySetupBinarBinding((RelativeLayout) view, imageButton, imageButton2, imageButton3, editText, linearLayout, linearLayout2, timePicker, seekBar, seekBar2, seekBar3, textView, textView2, textView3, textView4, textView5, textView6, textView7, textView8, textView9, textView10, textView11, textView12, textView13, textView14, textView15, textView16, textView17, textView18, textView19, scrollView, textView20, textView21, textView22, textView23, textView24, textView25, textView26, textView27, r43, r44, r45, r46, r47, r48, r49, r50, r51, r52, r53, textView28, textView29, textView30, textView31, textView32, textView33, textView34, textView35, textView36, linearLayout3);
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

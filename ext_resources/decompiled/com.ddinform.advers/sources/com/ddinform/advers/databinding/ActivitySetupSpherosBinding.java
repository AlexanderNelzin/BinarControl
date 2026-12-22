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
public final class ActivitySetupSpherosBinding implements ViewBinding {
    public final ImageButton btnHome;
    public final ImageButton btnSetup;
    public final ImageButton btnTimer;
    public final EditText editSetupDeviceName;
    public final LinearLayout layoutCheckUpdate;
    public final LinearLayout layoutDown;
    public final TimePicker pickerSetupWorkTime;
    private final RelativeLayout rootView;
    public final SeekBar seekSetupPreheaterTempSetpoint;
    public final SeekBar seekSetupWarmUpTempSetpoint;
    public final ScrollView setupScrollView;
    public final Switch switchSetupPumpInStandby;
    public final Switch switchSetupPumpOnEngine;
    public final Switch switchSetupSystem12Hour;
    public final Switch switchSetupSystemCelsius;
    public final Switch switchSetupSystemFahrenheit;
    public final Switch switchSetupWarmUp;
    public final Switch switchSetupWorkUnlimited;
    public final TextView textSetupInfoHeaterId;
    public final TextView textSetupInfoHeaterSv;
    public final TextView textSetupInfoModemSv;
    public final TextView textSetupInfoPanelSv;
    public final TextView textSetupInfoTotalHours;
    public final EditText textSetupPreheaterTempSetpoint;
    public final EditText textSetupWarmUpTempSetpoint;
    public final TextView textViewSetupWorkTime;

    private ActivitySetupSpherosBinding(RelativeLayout relativeLayout, ImageButton imageButton, ImageButton imageButton2, ImageButton imageButton3, EditText editText, LinearLayout linearLayout, LinearLayout linearLayout2, TimePicker timePicker, SeekBar seekBar, SeekBar seekBar2, ScrollView scrollView, Switch r12, Switch r13, Switch r14, Switch r15, Switch r16, Switch r17, Switch r18, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, EditText editText2, EditText editText3, TextView textView6) {
        this.rootView = relativeLayout;
        this.btnHome = imageButton;
        this.btnSetup = imageButton2;
        this.btnTimer = imageButton3;
        this.editSetupDeviceName = editText;
        this.layoutCheckUpdate = linearLayout;
        this.layoutDown = linearLayout2;
        this.pickerSetupWorkTime = timePicker;
        this.seekSetupPreheaterTempSetpoint = seekBar;
        this.seekSetupWarmUpTempSetpoint = seekBar2;
        this.setupScrollView = scrollView;
        this.switchSetupPumpInStandby = r12;
        this.switchSetupPumpOnEngine = r13;
        this.switchSetupSystem12Hour = r14;
        this.switchSetupSystemCelsius = r15;
        this.switchSetupSystemFahrenheit = r16;
        this.switchSetupWarmUp = r17;
        this.switchSetupWorkUnlimited = r18;
        this.textSetupInfoHeaterId = textView;
        this.textSetupInfoHeaterSv = textView2;
        this.textSetupInfoModemSv = textView3;
        this.textSetupInfoPanelSv = textView4;
        this.textSetupInfoTotalHours = textView5;
        this.textSetupPreheaterTempSetpoint = editText2;
        this.textSetupWarmUpTempSetpoint = editText3;
        this.textViewSetupWorkTime = textView6;
    }

    @Override // androidx.viewbinding.ViewBinding
    public RelativeLayout getRoot() {
        return this.rootView;
    }

    public static ActivitySetupSpherosBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ActivitySetupSpherosBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_setup_spheros, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static ActivitySetupSpherosBinding bind(View view) {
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
                                    i = R.id.seek_setupPreheaterTempSetpoint;
                                    SeekBar seekBar = (SeekBar) ViewBindings.findChildViewById(view, i);
                                    if (seekBar != null) {
                                        i = R.id.seek_setupWarmUpTempSetpoint;
                                        SeekBar seekBar2 = (SeekBar) ViewBindings.findChildViewById(view, i);
                                        if (seekBar2 != null) {
                                            i = R.id.setup_scrollView;
                                            ScrollView scrollView = (ScrollView) ViewBindings.findChildViewById(view, i);
                                            if (scrollView != null) {
                                                i = R.id.switch_setupPumpInStandby;
                                                Switch r15 = (Switch) ViewBindings.findChildViewById(view, i);
                                                if (r15 != null) {
                                                    i = R.id.switch_setupPumpOnEngine;
                                                    Switch r16 = (Switch) ViewBindings.findChildViewById(view, i);
                                                    if (r16 != null) {
                                                        i = R.id.switch_setupSystem12Hour;
                                                        Switch r17 = (Switch) ViewBindings.findChildViewById(view, i);
                                                        if (r17 != null) {
                                                            i = R.id.switch_setupSystemCelsius;
                                                            Switch r18 = (Switch) ViewBindings.findChildViewById(view, i);
                                                            if (r18 != null) {
                                                                i = R.id.switch_setupSystemFahrenheit;
                                                                Switch r19 = (Switch) ViewBindings.findChildViewById(view, i);
                                                                if (r19 != null) {
                                                                    i = R.id.switch_setupWarmUp;
                                                                    Switch r20 = (Switch) ViewBindings.findChildViewById(view, i);
                                                                    if (r20 != null) {
                                                                        i = R.id.switch_setupWorkUnlimited;
                                                                        Switch r21 = (Switch) ViewBindings.findChildViewById(view, i);
                                                                        if (r21 != null) {
                                                                            i = R.id.text_setupInfoHeaterId;
                                                                            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                                                                            if (textView != null) {
                                                                                i = R.id.text_setupInfoHeaterSv;
                                                                                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                if (textView2 != null) {
                                                                                    i = R.id.text_setupInfoModemSv;
                                                                                    TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                    if (textView3 != null) {
                                                                                        i = R.id.text_setupInfoPanelSv;
                                                                                        TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                        if (textView4 != null) {
                                                                                            i = R.id.text_setupInfoTotalHours;
                                                                                            TextView textView5 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                            if (textView5 != null) {
                                                                                                i = R.id.text_setupPreheaterTempSetpoint;
                                                                                                EditText editText2 = (EditText) ViewBindings.findChildViewById(view, i);
                                                                                                if (editText2 != null) {
                                                                                                    i = R.id.text_setupWarmUpTempSetpoint;
                                                                                                    EditText editText3 = (EditText) ViewBindings.findChildViewById(view, i);
                                                                                                    if (editText3 != null) {
                                                                                                        i = R.id.textView_setupWorkTime;
                                                                                                        TextView textView6 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                        if (textView6 != null) {
                                                                                                            return new ActivitySetupSpherosBinding((RelativeLayout) view, imageButton, imageButton2, imageButton3, editText, linearLayout, linearLayout2, timePicker, seekBar, seekBar2, scrollView, r15, r16, r17, r18, r19, r20, r21, textView, textView2, textView3, textView4, textView5, editText2, editText3, textView6);
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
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

package com.ddinform.advers.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.TimePicker;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.ddinform.advers.R;

/* JADX INFO: loaded from: classes.dex */
public final class ActivitySetup14tcminiBinding implements ViewBinding {
    public final ImageButton btnHome;
    public final ImageButton btnSetup;
    public final ImageButton btnTimer;
    public final EditText editSetupDeviceName;
    public final LinearLayout layoutCheckUpdate;
    public final LinearLayout layoutDown;
    public final TimePicker pickerSetupWorkTime;
    private final RelativeLayout rootView;
    public final ScrollView setupScrollView;
    public final Switch switchSetupSystem12Hour;
    public final Switch switchSetupSystemCelsius;
    public final Switch switchSetupSystemFahrenheit;
    public final Switch switchSetupWorkUnlimited;
    public final TextView textSetupInfoHeaterId;
    public final TextView textSetupInfoHeaterSv;
    public final TextView textSetupInfoModemSv;
    public final TextView textSetupInfoPanelSv;
    public final TextView textSetupInfoTotalHours;
    public final TextView textViewSetupWorkTime;

    private ActivitySetup14tcminiBinding(RelativeLayout relativeLayout, ImageButton imageButton, ImageButton imageButton2, ImageButton imageButton3, EditText editText, LinearLayout linearLayout, LinearLayout linearLayout2, TimePicker timePicker, ScrollView scrollView, Switch r10, Switch r11, Switch r12, Switch r13, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6) {
        this.rootView = relativeLayout;
        this.btnHome = imageButton;
        this.btnSetup = imageButton2;
        this.btnTimer = imageButton3;
        this.editSetupDeviceName = editText;
        this.layoutCheckUpdate = linearLayout;
        this.layoutDown = linearLayout2;
        this.pickerSetupWorkTime = timePicker;
        this.setupScrollView = scrollView;
        this.switchSetupSystem12Hour = r10;
        this.switchSetupSystemCelsius = r11;
        this.switchSetupSystemFahrenheit = r12;
        this.switchSetupWorkUnlimited = r13;
        this.textSetupInfoHeaterId = textView;
        this.textSetupInfoHeaterSv = textView2;
        this.textSetupInfoModemSv = textView3;
        this.textSetupInfoPanelSv = textView4;
        this.textSetupInfoTotalHours = textView5;
        this.textViewSetupWorkTime = textView6;
    }

    @Override // androidx.viewbinding.ViewBinding
    public RelativeLayout getRoot() {
        return this.rootView;
    }

    public static ActivitySetup14tcminiBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ActivitySetup14tcminiBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_setup_14tcmini, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static ActivitySetup14tcminiBinding bind(View view) {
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
                                    i = R.id.setup_scrollView;
                                    ScrollView scrollView = (ScrollView) ViewBindings.findChildViewById(view, i);
                                    if (scrollView != null) {
                                        i = R.id.switch_setupSystem12Hour;
                                        Switch r13 = (Switch) ViewBindings.findChildViewById(view, i);
                                        if (r13 != null) {
                                            i = R.id.switch_setupSystemCelsius;
                                            Switch r14 = (Switch) ViewBindings.findChildViewById(view, i);
                                            if (r14 != null) {
                                                i = R.id.switch_setupSystemFahrenheit;
                                                Switch r15 = (Switch) ViewBindings.findChildViewById(view, i);
                                                if (r15 != null) {
                                                    i = R.id.switch_setupWorkUnlimited;
                                                    Switch r16 = (Switch) ViewBindings.findChildViewById(view, i);
                                                    if (r16 != null) {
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
                                                                            i = R.id.textView_setupWorkTime;
                                                                            TextView textView6 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                            if (textView6 != null) {
                                                                                return new ActivitySetup14tcminiBinding((RelativeLayout) view, imageButton, imageButton2, imageButton3, editText, linearLayout, linearLayout2, timePicker, scrollView, r13, r14, r15, r16, textView, textView2, textView3, textView4, textView5, textView6);
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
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

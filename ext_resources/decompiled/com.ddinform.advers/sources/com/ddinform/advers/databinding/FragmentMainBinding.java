package com.ddinform.advers.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import androidx.viewpager.widget.ViewPager;
import com.ddinform.advers.R;
import com.github.mikephil.charting.charts.LineChart;
import com.jasim.circulargradientseekbar.CircularSeekBar;

/* JADX INFO: loaded from: classes.dex */
public final class FragmentMainBinding implements ViewBinding {
    public final ImageView btnCentral;
    public final ImageButton btnHeater;
    public final ImageButton btnHeaterSimple;
    public final ImageButton btnHome;
    public final ImageButton btnPump;
    public final ImageButton btnPumpSimple;
    public final ImageButton btnRefill;
    public final ImageButton btnSetup;
    public final ImageButton btnStory;
    public final ImageButton btnTimer;
    public final ImageButton btnVentilation;
    public final ImageButton btnVentilationSimple;
    public final TextView cardTextHeading;
    public final TextView cardTextHeading2;
    public final LineChart chart;
    public final TextView controlObjName;
    public final RelativeLayout drawerLayout;
    public final TextView faultText;
    public final TextView heatingIcon;
    public final TextView heatingIconSimple;
    public final ImageView imageMain;
    public final RelativeLayout layoutAnalitic;
    public final RelativeLayout layoutAnaliticSimple;
    public final LinearLayout layoutButton;
    public final LinearLayout layoutButtonClassic;
    public final LinearLayout layoutButtonSimple;
    public final RelativeLayout layoutCentral;
    public final RelativeLayout layoutDiagnostic;
    public final RelativeLayout layoutDiagnosticSimple;
    public final LinearLayout layoutDown;
    public final RelativeLayout layoutHeater;
    public final RelativeLayout layoutHeaterSimple;
    public final RelativeLayout layoutPump;
    public final RelativeLayout layoutPumpSimple;
    public final RelativeLayout layoutRefill;
    public final RelativeLayout layoutStory;
    public final RelativeLayout layoutVentilation;
    public final RelativeLayout layoutVentilationSimple;
    public final LinearLayout linearDiagnosticAnalytics;
    public final LinearLayout linearValue;
    public final TextView nameValue;
    public final ViewPager pagerWeekOld;
    public final TextView pumpText;
    public final TextView pumpTextSimple;
    public final TextView refillText;
    public final RelativeLayout relativeMain;
    public final RelativeLayout ringMain;
    private final RelativeLayout rootView;
    public final CircularSeekBar seekBar;
    public final CircularSeekBar seekHeater;
    public final CircularSeekBar seekHeaterCommandRefill;
    public final CircularSeekBar seekHeaterSimple;
    public final CircularSeekBar seekHeaterWaitCommand;
    public final CircularSeekBar seekPump;
    public final CircularSeekBar seekPumpSimple;
    public final CircularSeekBar seekPumpWaitCommand;
    public final CircularSeekBar seekRefill;
    public final CircularSeekBar seekVentilation;
    public final CircularSeekBar seekVentilationSimple;
    public final CircularSeekBar seekVentilationWaitCommand;
    public final TextView stageValue;
    public final TextView storyText;
    public final TextView textValue;
    public final TextView txtDiagnostic3;
    public final TextView txtDiagnosticAmount;
    public final TextView txtStat1;
    public final TextView txtStat1Simple;
    public final TextView txtStat2;
    public final TextView txtStat2Simple;
    public final TextView txtTitle1Simple;
    public final TextView txtTitle2Simple;
    public final TextView ventilationText;
    public final TextView ventilationTextSimple;

    private FragmentMainBinding(RelativeLayout relativeLayout, ImageView imageView, ImageButton imageButton, ImageButton imageButton2, ImageButton imageButton3, ImageButton imageButton4, ImageButton imageButton5, ImageButton imageButton6, ImageButton imageButton7, ImageButton imageButton8, ImageButton imageButton9, ImageButton imageButton10, ImageButton imageButton11, TextView textView, TextView textView2, LineChart lineChart, TextView textView3, RelativeLayout relativeLayout2, TextView textView4, TextView textView5, TextView textView6, ImageView imageView2, RelativeLayout relativeLayout3, RelativeLayout relativeLayout4, LinearLayout linearLayout, LinearLayout linearLayout2, LinearLayout linearLayout3, RelativeLayout relativeLayout5, RelativeLayout relativeLayout6, RelativeLayout relativeLayout7, LinearLayout linearLayout4, RelativeLayout relativeLayout8, RelativeLayout relativeLayout9, RelativeLayout relativeLayout10, RelativeLayout relativeLayout11, RelativeLayout relativeLayout12, RelativeLayout relativeLayout13, RelativeLayout relativeLayout14, RelativeLayout relativeLayout15, LinearLayout linearLayout5, LinearLayout linearLayout6, TextView textView7, ViewPager viewPager, TextView textView8, TextView textView9, TextView textView10, RelativeLayout relativeLayout16, RelativeLayout relativeLayout17, CircularSeekBar circularSeekBar, CircularSeekBar circularSeekBar2, CircularSeekBar circularSeekBar3, CircularSeekBar circularSeekBar4, CircularSeekBar circularSeekBar5, CircularSeekBar circularSeekBar6, CircularSeekBar circularSeekBar7, CircularSeekBar circularSeekBar8, CircularSeekBar circularSeekBar9, CircularSeekBar circularSeekBar10, CircularSeekBar circularSeekBar11, CircularSeekBar circularSeekBar12, TextView textView11, TextView textView12, TextView textView13, TextView textView14, TextView textView15, TextView textView16, TextView textView17, TextView textView18, TextView textView19, TextView textView20, TextView textView21, TextView textView22, TextView textView23) {
        this.rootView = relativeLayout;
        this.btnCentral = imageView;
        this.btnHeater = imageButton;
        this.btnHeaterSimple = imageButton2;
        this.btnHome = imageButton3;
        this.btnPump = imageButton4;
        this.btnPumpSimple = imageButton5;
        this.btnRefill = imageButton6;
        this.btnSetup = imageButton7;
        this.btnStory = imageButton8;
        this.btnTimer = imageButton9;
        this.btnVentilation = imageButton10;
        this.btnVentilationSimple = imageButton11;
        this.cardTextHeading = textView;
        this.cardTextHeading2 = textView2;
        this.chart = lineChart;
        this.controlObjName = textView3;
        this.drawerLayout = relativeLayout2;
        this.faultText = textView4;
        this.heatingIcon = textView5;
        this.heatingIconSimple = textView6;
        this.imageMain = imageView2;
        this.layoutAnalitic = relativeLayout3;
        this.layoutAnaliticSimple = relativeLayout4;
        this.layoutButton = linearLayout;
        this.layoutButtonClassic = linearLayout2;
        this.layoutButtonSimple = linearLayout3;
        this.layoutCentral = relativeLayout5;
        this.layoutDiagnostic = relativeLayout6;
        this.layoutDiagnosticSimple = relativeLayout7;
        this.layoutDown = linearLayout4;
        this.layoutHeater = relativeLayout8;
        this.layoutHeaterSimple = relativeLayout9;
        this.layoutPump = relativeLayout10;
        this.layoutPumpSimple = relativeLayout11;
        this.layoutRefill = relativeLayout12;
        this.layoutStory = relativeLayout13;
        this.layoutVentilation = relativeLayout14;
        this.layoutVentilationSimple = relativeLayout15;
        this.linearDiagnosticAnalytics = linearLayout5;
        this.linearValue = linearLayout6;
        this.nameValue = textView7;
        this.pagerWeekOld = viewPager;
        this.pumpText = textView8;
        this.pumpTextSimple = textView9;
        this.refillText = textView10;
        this.relativeMain = relativeLayout16;
        this.ringMain = relativeLayout17;
        this.seekBar = circularSeekBar;
        this.seekHeater = circularSeekBar2;
        this.seekHeaterCommandRefill = circularSeekBar3;
        this.seekHeaterSimple = circularSeekBar4;
        this.seekHeaterWaitCommand = circularSeekBar5;
        this.seekPump = circularSeekBar6;
        this.seekPumpSimple = circularSeekBar7;
        this.seekPumpWaitCommand = circularSeekBar8;
        this.seekRefill = circularSeekBar9;
        this.seekVentilation = circularSeekBar10;
        this.seekVentilationSimple = circularSeekBar11;
        this.seekVentilationWaitCommand = circularSeekBar12;
        this.stageValue = textView11;
        this.storyText = textView12;
        this.textValue = textView13;
        this.txtDiagnostic3 = textView14;
        this.txtDiagnosticAmount = textView15;
        this.txtStat1 = textView16;
        this.txtStat1Simple = textView17;
        this.txtStat2 = textView18;
        this.txtStat2Simple = textView19;
        this.txtTitle1Simple = textView20;
        this.txtTitle2Simple = textView21;
        this.ventilationText = textView22;
        this.ventilationTextSimple = textView23;
    }

    @Override // androidx.viewbinding.ViewBinding
    public RelativeLayout getRoot() {
        return this.rootView;
    }

    public static FragmentMainBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentMainBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_main, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static FragmentMainBinding bind(View view) {
        int i = R.id.btn_central;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
        if (imageView != null) {
            i = R.id.btn_heater;
            ImageButton imageButton = (ImageButton) ViewBindings.findChildViewById(view, i);
            if (imageButton != null) {
                i = R.id.btn_heater_simple;
                ImageButton imageButton2 = (ImageButton) ViewBindings.findChildViewById(view, i);
                if (imageButton2 != null) {
                    i = R.id.btn_home;
                    ImageButton imageButton3 = (ImageButton) ViewBindings.findChildViewById(view, i);
                    if (imageButton3 != null) {
                        i = R.id.btn_pump;
                        ImageButton imageButton4 = (ImageButton) ViewBindings.findChildViewById(view, i);
                        if (imageButton4 != null) {
                            i = R.id.btn_pump_simple;
                            ImageButton imageButton5 = (ImageButton) ViewBindings.findChildViewById(view, i);
                            if (imageButton5 != null) {
                                i = R.id.btn_refill;
                                ImageButton imageButton6 = (ImageButton) ViewBindings.findChildViewById(view, i);
                                if (imageButton6 != null) {
                                    i = R.id.btn_setup;
                                    ImageButton imageButton7 = (ImageButton) ViewBindings.findChildViewById(view, i);
                                    if (imageButton7 != null) {
                                        i = R.id.btn_story;
                                        ImageButton imageButton8 = (ImageButton) ViewBindings.findChildViewById(view, i);
                                        if (imageButton8 != null) {
                                            i = R.id.btn_timer;
                                            ImageButton imageButton9 = (ImageButton) ViewBindings.findChildViewById(view, i);
                                            if (imageButton9 != null) {
                                                i = R.id.btn_ventilation;
                                                ImageButton imageButton10 = (ImageButton) ViewBindings.findChildViewById(view, i);
                                                if (imageButton10 != null) {
                                                    i = R.id.btn_ventilation_simple;
                                                    ImageButton imageButton11 = (ImageButton) ViewBindings.findChildViewById(view, i);
                                                    if (imageButton11 != null) {
                                                        i = R.id.card_text_heading;
                                                        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                                                        if (textView != null) {
                                                            i = R.id.card_text_heading2;
                                                            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                                                            if (textView2 != null) {
                                                                i = R.id.chart;
                                                                LineChart lineChart = (LineChart) ViewBindings.findChildViewById(view, i);
                                                                if (lineChart != null) {
                                                                    i = R.id.control_obj_name;
                                                                    TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                    if (textView3 != null) {
                                                                        RelativeLayout relativeLayout = (RelativeLayout) view;
                                                                        i = R.id.faultText;
                                                                        TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                        if (textView4 != null) {
                                                                            i = R.id.heating_icon;
                                                                            TextView textView5 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                            if (textView5 != null) {
                                                                                i = R.id.heating_icon_simple;
                                                                                TextView textView6 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                if (textView6 != null) {
                                                                                    i = R.id.imageMain;
                                                                                    ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i);
                                                                                    if (imageView2 != null) {
                                                                                        i = R.id.layout_analitic;
                                                                                        RelativeLayout relativeLayout2 = (RelativeLayout) ViewBindings.findChildViewById(view, i);
                                                                                        if (relativeLayout2 != null) {
                                                                                            i = R.id.layout_analitic_simple;
                                                                                            RelativeLayout relativeLayout3 = (RelativeLayout) ViewBindings.findChildViewById(view, i);
                                                                                            if (relativeLayout3 != null) {
                                                                                                i = R.id.layout_button;
                                                                                                LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                                                                                if (linearLayout != null) {
                                                                                                    i = R.id.layout_button_classic;
                                                                                                    LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                                                                                    if (linearLayout2 != null) {
                                                                                                        i = R.id.layout_button_simple;
                                                                                                        LinearLayout linearLayout3 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                                                                                        if (linearLayout3 != null) {
                                                                                                            i = R.id.layout_central;
                                                                                                            RelativeLayout relativeLayout4 = (RelativeLayout) ViewBindings.findChildViewById(view, i);
                                                                                                            if (relativeLayout4 != null) {
                                                                                                                i = R.id.layout_diagnostic;
                                                                                                                RelativeLayout relativeLayout5 = (RelativeLayout) ViewBindings.findChildViewById(view, i);
                                                                                                                if (relativeLayout5 != null) {
                                                                                                                    i = R.id.layout_diagnostic_simple;
                                                                                                                    RelativeLayout relativeLayout6 = (RelativeLayout) ViewBindings.findChildViewById(view, i);
                                                                                                                    if (relativeLayout6 != null) {
                                                                                                                        i = R.id.layout_down;
                                                                                                                        LinearLayout linearLayout4 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                                                                                                        if (linearLayout4 != null) {
                                                                                                                            i = R.id.layout_heater;
                                                                                                                            RelativeLayout relativeLayout7 = (RelativeLayout) ViewBindings.findChildViewById(view, i);
                                                                                                                            if (relativeLayout7 != null) {
                                                                                                                                i = R.id.layout_heater_simple;
                                                                                                                                RelativeLayout relativeLayout8 = (RelativeLayout) ViewBindings.findChildViewById(view, i);
                                                                                                                                if (relativeLayout8 != null) {
                                                                                                                                    i = R.id.layout_pump;
                                                                                                                                    RelativeLayout relativeLayout9 = (RelativeLayout) ViewBindings.findChildViewById(view, i);
                                                                                                                                    if (relativeLayout9 != null) {
                                                                                                                                        i = R.id.layout_pump_simple;
                                                                                                                                        RelativeLayout relativeLayout10 = (RelativeLayout) ViewBindings.findChildViewById(view, i);
                                                                                                                                        if (relativeLayout10 != null) {
                                                                                                                                            i = R.id.layout_refill;
                                                                                                                                            RelativeLayout relativeLayout11 = (RelativeLayout) ViewBindings.findChildViewById(view, i);
                                                                                                                                            if (relativeLayout11 != null) {
                                                                                                                                                i = R.id.layout_story;
                                                                                                                                                RelativeLayout relativeLayout12 = (RelativeLayout) ViewBindings.findChildViewById(view, i);
                                                                                                                                                if (relativeLayout12 != null) {
                                                                                                                                                    i = R.id.layout_ventilation;
                                                                                                                                                    RelativeLayout relativeLayout13 = (RelativeLayout) ViewBindings.findChildViewById(view, i);
                                                                                                                                                    if (relativeLayout13 != null) {
                                                                                                                                                        i = R.id.layout_ventilation_simple;
                                                                                                                                                        RelativeLayout relativeLayout14 = (RelativeLayout) ViewBindings.findChildViewById(view, i);
                                                                                                                                                        if (relativeLayout14 != null) {
                                                                                                                                                            i = R.id.linear_diagnostic_analytics;
                                                                                                                                                            LinearLayout linearLayout5 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                                                                                                                                            if (linearLayout5 != null) {
                                                                                                                                                                i = R.id.linear_value;
                                                                                                                                                                LinearLayout linearLayout6 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                if (linearLayout6 != null) {
                                                                                                                                                                    i = R.id.name_value;
                                                                                                                                                                    TextView textView7 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                    if (textView7 != null) {
                                                                                                                                                                        i = R.id.pager_week_old;
                                                                                                                                                                        ViewPager viewPager = (ViewPager) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                        if (viewPager != null) {
                                                                                                                                                                            i = R.id.pump_text;
                                                                                                                                                                            TextView textView8 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                            if (textView8 != null) {
                                                                                                                                                                                i = R.id.pump_text_simple;
                                                                                                                                                                                TextView textView9 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                if (textView9 != null) {
                                                                                                                                                                                    i = R.id.refill_text;
                                                                                                                                                                                    TextView textView10 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                    if (textView10 != null) {
                                                                                                                                                                                        i = R.id.relative_main;
                                                                                                                                                                                        RelativeLayout relativeLayout15 = (RelativeLayout) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                        if (relativeLayout15 != null) {
                                                                                                                                                                                            i = R.id.ringMain;
                                                                                                                                                                                            RelativeLayout relativeLayout16 = (RelativeLayout) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                            if (relativeLayout16 != null) {
                                                                                                                                                                                                i = R.id.seek_bar;
                                                                                                                                                                                                CircularSeekBar circularSeekBar = (CircularSeekBar) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                if (circularSeekBar != null) {
                                                                                                                                                                                                    i = R.id.seek_heater;
                                                                                                                                                                                                    CircularSeekBar circularSeekBar2 = (CircularSeekBar) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                    if (circularSeekBar2 != null) {
                                                                                                                                                                                                        i = R.id.seek_heater_command_refill;
                                                                                                                                                                                                        CircularSeekBar circularSeekBar3 = (CircularSeekBar) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                        if (circularSeekBar3 != null) {
                                                                                                                                                                                                            i = R.id.seek_heater_simple;
                                                                                                                                                                                                            CircularSeekBar circularSeekBar4 = (CircularSeekBar) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                            if (circularSeekBar4 != null) {
                                                                                                                                                                                                                i = R.id.seek_heater_wait_command;
                                                                                                                                                                                                                CircularSeekBar circularSeekBar5 = (CircularSeekBar) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                if (circularSeekBar5 != null) {
                                                                                                                                                                                                                    i = R.id.seek_pump;
                                                                                                                                                                                                                    CircularSeekBar circularSeekBar6 = (CircularSeekBar) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                    if (circularSeekBar6 != null) {
                                                                                                                                                                                                                        i = R.id.seek_pump_simple;
                                                                                                                                                                                                                        CircularSeekBar circularSeekBar7 = (CircularSeekBar) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                        if (circularSeekBar7 != null) {
                                                                                                                                                                                                                            i = R.id.seek_pump_wait_command;
                                                                                                                                                                                                                            CircularSeekBar circularSeekBar8 = (CircularSeekBar) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                            if (circularSeekBar8 != null) {
                                                                                                                                                                                                                                i = R.id.seek_refill;
                                                                                                                                                                                                                                CircularSeekBar circularSeekBar9 = (CircularSeekBar) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                if (circularSeekBar9 != null) {
                                                                                                                                                                                                                                    i = R.id.seek_ventilation;
                                                                                                                                                                                                                                    CircularSeekBar circularSeekBar10 = (CircularSeekBar) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                    if (circularSeekBar10 != null) {
                                                                                                                                                                                                                                        i = R.id.seek_ventilation_simple;
                                                                                                                                                                                                                                        CircularSeekBar circularSeekBar11 = (CircularSeekBar) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                        if (circularSeekBar11 != null) {
                                                                                                                                                                                                                                            i = R.id.seek_ventilation_wait_command;
                                                                                                                                                                                                                                            CircularSeekBar circularSeekBar12 = (CircularSeekBar) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                            if (circularSeekBar12 != null) {
                                                                                                                                                                                                                                                i = R.id.stage_value;
                                                                                                                                                                                                                                                TextView textView11 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                if (textView11 != null) {
                                                                                                                                                                                                                                                    i = R.id.story_text;
                                                                                                                                                                                                                                                    TextView textView12 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                    if (textView12 != null) {
                                                                                                                                                                                                                                                        i = R.id.text_value;
                                                                                                                                                                                                                                                        TextView textView13 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                        if (textView13 != null) {
                                                                                                                                                                                                                                                            i = R.id.txt_diagnostic_3;
                                                                                                                                                                                                                                                            TextView textView14 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                            if (textView14 != null) {
                                                                                                                                                                                                                                                                i = R.id.txt_diagnostic_amount;
                                                                                                                                                                                                                                                                TextView textView15 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                                if (textView15 != null) {
                                                                                                                                                                                                                                                                    i = R.id.txt_stat_1;
                                                                                                                                                                                                                                                                    TextView textView16 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                                    if (textView16 != null) {
                                                                                                                                                                                                                                                                        i = R.id.txt_stat_1_simple;
                                                                                                                                                                                                                                                                        TextView textView17 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                                        if (textView17 != null) {
                                                                                                                                                                                                                                                                            i = R.id.txt_stat_2;
                                                                                                                                                                                                                                                                            TextView textView18 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                                            if (textView18 != null) {
                                                                                                                                                                                                                                                                                i = R.id.txt_stat_2_simple;
                                                                                                                                                                                                                                                                                TextView textView19 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                                                if (textView19 != null) {
                                                                                                                                                                                                                                                                                    i = R.id.txt_title_1_simple;
                                                                                                                                                                                                                                                                                    TextView textView20 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                                                    if (textView20 != null) {
                                                                                                                                                                                                                                                                                        i = R.id.txt_title_2_simple;
                                                                                                                                                                                                                                                                                        TextView textView21 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                                                        if (textView21 != null) {
                                                                                                                                                                                                                                                                                            i = R.id.ventilation_text;
                                                                                                                                                                                                                                                                                            TextView textView22 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                                                            if (textView22 != null) {
                                                                                                                                                                                                                                                                                                i = R.id.ventilation_text_simple;
                                                                                                                                                                                                                                                                                                TextView textView23 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                                                                if (textView23 != null) {
                                                                                                                                                                                                                                                                                                    return new FragmentMainBinding(relativeLayout, imageView, imageButton, imageButton2, imageButton3, imageButton4, imageButton5, imageButton6, imageButton7, imageButton8, imageButton9, imageButton10, imageButton11, textView, textView2, lineChart, textView3, relativeLayout, textView4, textView5, textView6, imageView2, relativeLayout2, relativeLayout3, linearLayout, linearLayout2, linearLayout3, relativeLayout4, relativeLayout5, relativeLayout6, linearLayout4, relativeLayout7, relativeLayout8, relativeLayout9, relativeLayout10, relativeLayout11, relativeLayout12, relativeLayout13, relativeLayout14, linearLayout5, linearLayout6, textView7, viewPager, textView8, textView9, textView10, relativeLayout15, relativeLayout16, circularSeekBar, circularSeekBar2, circularSeekBar3, circularSeekBar4, circularSeekBar5, circularSeekBar6, circularSeekBar7, circularSeekBar8, circularSeekBar9, circularSeekBar10, circularSeekBar11, circularSeekBar12, textView11, textView12, textView13, textView14, textView15, textView16, textView17, textView18, textView19, textView20, textView21, textView22, textView23);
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

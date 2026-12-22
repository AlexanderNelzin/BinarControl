package com.ddinform.advers.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import androidx.viewpager.widget.ViewPager;
import com.ddinform.advers.R;
import com.github.mikephil.charting.charts.LineChart;
import com.jasim.circulargradientseekbar.CircularSeekBar;

/* JADX INFO: loaded from: classes.dex */
public final class NewFragmentMainBinding implements ViewBinding {
    public final ImageView btnCentral;
    public final ImageButton btnHeater;
    public final ImageButton btnHeaterSimple;
    public final ImageButton btnHome;
    public final ImageButton btnPro;
    public final ImageButton btnPump;
    public final ImageButton btnPumpSimple;
    public final ImageButton btnRefill;
    public final ImageButton btnSetup;
    public final ImageButton btnStory;
    public final ImageButton btnTimer;
    public final ImageButton btnVentilation;
    public final ImageButton btnVentilationSimple;
    public final LineChart chart;
    public final TextView controlObjName;
    public final TextView devicesEdit;
    public final TextView devicesSearch;
    public final TextView devicesTitle;
    public final RelativeLayout drawerLayout;
    public final TextView faultText;
    public final TextView heatingIcon;
    public final TextView heatingIconSimple;
    public final ImageButton iconBack;
    public final ImageView imageMain;
    public final LinearLayout imageSearchDevice;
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
    public final RelativeLayout layoutManualSliderControlMinus;
    public final RelativeLayout layoutManualSliderControlPlus;
    public final RelativeLayout layoutPump;
    public final RelativeLayout layoutPumpSimple;
    public final RelativeLayout layoutRefill;
    public final RelativeLayout layoutStory;
    public final RelativeLayout layoutVentilation;
    public final RelativeLayout layoutVentilationSimple;
    public final LinearLayout linearDevices;
    public final LinearLayout linearDiagnosticAnalytics;
    public final LinearLayout linearHeaterError;
    public final LinearLayout linearHeaterStage;
    public final LinearLayout linearManualSliderControl;
    public final LinearLayout linearRedRectangle;
    public final LinearLayout linearTemp;
    public final LinearLayout linearValue;
    public final LinearLayout linearVoltage;
    public final TextView manualSliderControlMinus;
    public final TextView manualSliderControlPlus;
    public final TextView nameValue;
    public final ViewPager pagerWeekOld;
    public final TextView pumpText;
    public final TextView pumpTextSimple;
    public final RecyclerView recyclerView;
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
    public final TextView textHeaterError;
    public final TextView textHeaterStage;
    public final TextView textValue;
    public final TextView txtStat1;
    public final TextView txtStat1Simple;
    public final TextView txtStat2;
    public final TextView txtStat2Simple;
    public final TextView txtTitle1Simple;
    public final TextView txtTitle2Simple;
    public final TextView ventilationText;
    public final TextView ventilationTextSimple;

    private NewFragmentMainBinding(RelativeLayout relativeLayout, ImageView imageView, ImageButton imageButton, ImageButton imageButton2, ImageButton imageButton3, ImageButton imageButton4, ImageButton imageButton5, ImageButton imageButton6, ImageButton imageButton7, ImageButton imageButton8, ImageButton imageButton9, ImageButton imageButton10, ImageButton imageButton11, ImageButton imageButton12, LineChart lineChart, TextView textView, TextView textView2, TextView textView3, TextView textView4, RelativeLayout relativeLayout2, TextView textView5, TextView textView6, TextView textView7, ImageButton imageButton13, ImageView imageView2, LinearLayout linearLayout, RelativeLayout relativeLayout3, RelativeLayout relativeLayout4, LinearLayout linearLayout2, LinearLayout linearLayout3, LinearLayout linearLayout4, RelativeLayout relativeLayout5, RelativeLayout relativeLayout6, RelativeLayout relativeLayout7, LinearLayout linearLayout5, RelativeLayout relativeLayout8, RelativeLayout relativeLayout9, RelativeLayout relativeLayout10, RelativeLayout relativeLayout11, RelativeLayout relativeLayout12, RelativeLayout relativeLayout13, RelativeLayout relativeLayout14, RelativeLayout relativeLayout15, RelativeLayout relativeLayout16, RelativeLayout relativeLayout17, LinearLayout linearLayout6, LinearLayout linearLayout7, LinearLayout linearLayout8, LinearLayout linearLayout9, LinearLayout linearLayout10, LinearLayout linearLayout11, LinearLayout linearLayout12, LinearLayout linearLayout13, LinearLayout linearLayout14, TextView textView8, TextView textView9, TextView textView10, ViewPager viewPager, TextView textView11, TextView textView12, RecyclerView recyclerView, TextView textView13, RelativeLayout relativeLayout18, RelativeLayout relativeLayout19, CircularSeekBar circularSeekBar, CircularSeekBar circularSeekBar2, CircularSeekBar circularSeekBar3, CircularSeekBar circularSeekBar4, CircularSeekBar circularSeekBar5, CircularSeekBar circularSeekBar6, CircularSeekBar circularSeekBar7, CircularSeekBar circularSeekBar8, CircularSeekBar circularSeekBar9, CircularSeekBar circularSeekBar10, CircularSeekBar circularSeekBar11, CircularSeekBar circularSeekBar12, TextView textView14, TextView textView15, TextView textView16, TextView textView17, TextView textView18, TextView textView19, TextView textView20, TextView textView21, TextView textView22, TextView textView23, TextView textView24, TextView textView25, TextView textView26) {
        this.rootView = relativeLayout;
        this.btnCentral = imageView;
        this.btnHeater = imageButton;
        this.btnHeaterSimple = imageButton2;
        this.btnHome = imageButton3;
        this.btnPro = imageButton4;
        this.btnPump = imageButton5;
        this.btnPumpSimple = imageButton6;
        this.btnRefill = imageButton7;
        this.btnSetup = imageButton8;
        this.btnStory = imageButton9;
        this.btnTimer = imageButton10;
        this.btnVentilation = imageButton11;
        this.btnVentilationSimple = imageButton12;
        this.chart = lineChart;
        this.controlObjName = textView;
        this.devicesEdit = textView2;
        this.devicesSearch = textView3;
        this.devicesTitle = textView4;
        this.drawerLayout = relativeLayout2;
        this.faultText = textView5;
        this.heatingIcon = textView6;
        this.heatingIconSimple = textView7;
        this.iconBack = imageButton13;
        this.imageMain = imageView2;
        this.imageSearchDevice = linearLayout;
        this.layoutAnalitic = relativeLayout3;
        this.layoutAnaliticSimple = relativeLayout4;
        this.layoutButton = linearLayout2;
        this.layoutButtonClassic = linearLayout3;
        this.layoutButtonSimple = linearLayout4;
        this.layoutCentral = relativeLayout5;
        this.layoutDiagnostic = relativeLayout6;
        this.layoutDiagnosticSimple = relativeLayout7;
        this.layoutDown = linearLayout5;
        this.layoutHeater = relativeLayout8;
        this.layoutHeaterSimple = relativeLayout9;
        this.layoutManualSliderControlMinus = relativeLayout10;
        this.layoutManualSliderControlPlus = relativeLayout11;
        this.layoutPump = relativeLayout12;
        this.layoutPumpSimple = relativeLayout13;
        this.layoutRefill = relativeLayout14;
        this.layoutStory = relativeLayout15;
        this.layoutVentilation = relativeLayout16;
        this.layoutVentilationSimple = relativeLayout17;
        this.linearDevices = linearLayout6;
        this.linearDiagnosticAnalytics = linearLayout7;
        this.linearHeaterError = linearLayout8;
        this.linearHeaterStage = linearLayout9;
        this.linearManualSliderControl = linearLayout10;
        this.linearRedRectangle = linearLayout11;
        this.linearTemp = linearLayout12;
        this.linearValue = linearLayout13;
        this.linearVoltage = linearLayout14;
        this.manualSliderControlMinus = textView8;
        this.manualSliderControlPlus = textView9;
        this.nameValue = textView10;
        this.pagerWeekOld = viewPager;
        this.pumpText = textView11;
        this.pumpTextSimple = textView12;
        this.recyclerView = recyclerView;
        this.refillText = textView13;
        this.relativeMain = relativeLayout18;
        this.ringMain = relativeLayout19;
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
        this.stageValue = textView14;
        this.storyText = textView15;
        this.textHeaterError = textView16;
        this.textHeaterStage = textView17;
        this.textValue = textView18;
        this.txtStat1 = textView19;
        this.txtStat1Simple = textView20;
        this.txtStat2 = textView21;
        this.txtStat2Simple = textView22;
        this.txtTitle1Simple = textView23;
        this.txtTitle2Simple = textView24;
        this.ventilationText = textView25;
        this.ventilationTextSimple = textView26;
    }

    @Override // androidx.viewbinding.ViewBinding
    public RelativeLayout getRoot() {
        return this.rootView;
    }

    public static NewFragmentMainBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static NewFragmentMainBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.new_fragment_main, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static NewFragmentMainBinding bind(View view) {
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
                        i = R.id.btn_pro;
                        ImageButton imageButton4 = (ImageButton) ViewBindings.findChildViewById(view, i);
                        if (imageButton4 != null) {
                            i = R.id.btn_pump;
                            ImageButton imageButton5 = (ImageButton) ViewBindings.findChildViewById(view, i);
                            if (imageButton5 != null) {
                                i = R.id.btn_pump_simple;
                                ImageButton imageButton6 = (ImageButton) ViewBindings.findChildViewById(view, i);
                                if (imageButton6 != null) {
                                    i = R.id.btn_refill;
                                    ImageButton imageButton7 = (ImageButton) ViewBindings.findChildViewById(view, i);
                                    if (imageButton7 != null) {
                                        i = R.id.btn_setup;
                                        ImageButton imageButton8 = (ImageButton) ViewBindings.findChildViewById(view, i);
                                        if (imageButton8 != null) {
                                            i = R.id.btn_story;
                                            ImageButton imageButton9 = (ImageButton) ViewBindings.findChildViewById(view, i);
                                            if (imageButton9 != null) {
                                                i = R.id.btn_timer;
                                                ImageButton imageButton10 = (ImageButton) ViewBindings.findChildViewById(view, i);
                                                if (imageButton10 != null) {
                                                    i = R.id.btn_ventilation;
                                                    ImageButton imageButton11 = (ImageButton) ViewBindings.findChildViewById(view, i);
                                                    if (imageButton11 != null) {
                                                        i = R.id.btn_ventilation_simple;
                                                        ImageButton imageButton12 = (ImageButton) ViewBindings.findChildViewById(view, i);
                                                        if (imageButton12 != null) {
                                                            i = R.id.chart;
                                                            LineChart lineChart = (LineChart) ViewBindings.findChildViewById(view, i);
                                                            if (lineChart != null) {
                                                                i = R.id.control_obj_name;
                                                                TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                                                                if (textView != null) {
                                                                    i = R.id.devices_edit;
                                                                    TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                    if (textView2 != null) {
                                                                        i = R.id.devices_search;
                                                                        TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                        if (textView3 != null) {
                                                                            i = R.id.devices_title;
                                                                            TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                            if (textView4 != null) {
                                                                                RelativeLayout relativeLayout = (RelativeLayout) view;
                                                                                i = R.id.faultText;
                                                                                TextView textView5 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                if (textView5 != null) {
                                                                                    i = R.id.heating_icon;
                                                                                    TextView textView6 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                    if (textView6 != null) {
                                                                                        i = R.id.heating_icon_simple;
                                                                                        TextView textView7 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                        if (textView7 != null) {
                                                                                            i = R.id.icon_back;
                                                                                            ImageButton imageButton13 = (ImageButton) ViewBindings.findChildViewById(view, i);
                                                                                            if (imageButton13 != null) {
                                                                                                i = R.id.imageMain;
                                                                                                ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i);
                                                                                                if (imageView2 != null) {
                                                                                                    i = R.id.image_searchDevice;
                                                                                                    LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                                                                                    if (linearLayout != null) {
                                                                                                        i = R.id.layout_analitic;
                                                                                                        RelativeLayout relativeLayout2 = (RelativeLayout) ViewBindings.findChildViewById(view, i);
                                                                                                        if (relativeLayout2 != null) {
                                                                                                            i = R.id.layout_analitic_simple;
                                                                                                            RelativeLayout relativeLayout3 = (RelativeLayout) ViewBindings.findChildViewById(view, i);
                                                                                                            if (relativeLayout3 != null) {
                                                                                                                i = R.id.layout_button;
                                                                                                                LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                                                                                                if (linearLayout2 != null) {
                                                                                                                    i = R.id.layout_button_classic;
                                                                                                                    LinearLayout linearLayout3 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                                                                                                    if (linearLayout3 != null) {
                                                                                                                        i = R.id.layout_button_simple;
                                                                                                                        LinearLayout linearLayout4 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                                                                                                        if (linearLayout4 != null) {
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
                                                                                                                                        LinearLayout linearLayout5 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                                                                                                                        if (linearLayout5 != null) {
                                                                                                                                            i = R.id.layout_heater;
                                                                                                                                            RelativeLayout relativeLayout7 = (RelativeLayout) ViewBindings.findChildViewById(view, i);
                                                                                                                                            if (relativeLayout7 != null) {
                                                                                                                                                i = R.id.layout_heater_simple;
                                                                                                                                                RelativeLayout relativeLayout8 = (RelativeLayout) ViewBindings.findChildViewById(view, i);
                                                                                                                                                if (relativeLayout8 != null) {
                                                                                                                                                    i = R.id.layout_manual_slider_control_minus;
                                                                                                                                                    RelativeLayout relativeLayout9 = (RelativeLayout) ViewBindings.findChildViewById(view, i);
                                                                                                                                                    if (relativeLayout9 != null) {
                                                                                                                                                        i = R.id.layout_manual_slider_control_plus;
                                                                                                                                                        RelativeLayout relativeLayout10 = (RelativeLayout) ViewBindings.findChildViewById(view, i);
                                                                                                                                                        if (relativeLayout10 != null) {
                                                                                                                                                            i = R.id.layout_pump;
                                                                                                                                                            RelativeLayout relativeLayout11 = (RelativeLayout) ViewBindings.findChildViewById(view, i);
                                                                                                                                                            if (relativeLayout11 != null) {
                                                                                                                                                                i = R.id.layout_pump_simple;
                                                                                                                                                                RelativeLayout relativeLayout12 = (RelativeLayout) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                if (relativeLayout12 != null) {
                                                                                                                                                                    i = R.id.layout_refill;
                                                                                                                                                                    RelativeLayout relativeLayout13 = (RelativeLayout) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                    if (relativeLayout13 != null) {
                                                                                                                                                                        i = R.id.layout_story;
                                                                                                                                                                        RelativeLayout relativeLayout14 = (RelativeLayout) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                        if (relativeLayout14 != null) {
                                                                                                                                                                            i = R.id.layout_ventilation;
                                                                                                                                                                            RelativeLayout relativeLayout15 = (RelativeLayout) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                            if (relativeLayout15 != null) {
                                                                                                                                                                                i = R.id.layout_ventilation_simple;
                                                                                                                                                                                RelativeLayout relativeLayout16 = (RelativeLayout) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                if (relativeLayout16 != null) {
                                                                                                                                                                                    i = R.id.linear_devices;
                                                                                                                                                                                    LinearLayout linearLayout6 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                    if (linearLayout6 != null) {
                                                                                                                                                                                        i = R.id.linear_diagnostic_analytics;
                                                                                                                                                                                        LinearLayout linearLayout7 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                        if (linearLayout7 != null) {
                                                                                                                                                                                            i = R.id.linear_heater_error;
                                                                                                                                                                                            LinearLayout linearLayout8 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                            if (linearLayout8 != null) {
                                                                                                                                                                                                i = R.id.linear_heater_stage;
                                                                                                                                                                                                LinearLayout linearLayout9 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                if (linearLayout9 != null) {
                                                                                                                                                                                                    i = R.id.linear_manual_slider_control;
                                                                                                                                                                                                    LinearLayout linearLayout10 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                    if (linearLayout10 != null) {
                                                                                                                                                                                                        i = R.id.linear_red_rectangle;
                                                                                                                                                                                                        LinearLayout linearLayout11 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                        if (linearLayout11 != null) {
                                                                                                                                                                                                            i = R.id.linear_temp;
                                                                                                                                                                                                            LinearLayout linearLayout12 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                            if (linearLayout12 != null) {
                                                                                                                                                                                                                i = R.id.linear_value;
                                                                                                                                                                                                                LinearLayout linearLayout13 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                if (linearLayout13 != null) {
                                                                                                                                                                                                                    i = R.id.linear_voltage;
                                                                                                                                                                                                                    LinearLayout linearLayout14 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                    if (linearLayout14 != null) {
                                                                                                                                                                                                                        i = R.id.manual_slider_control_minus;
                                                                                                                                                                                                                        TextView textView8 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                        if (textView8 != null) {
                                                                                                                                                                                                                            i = R.id.manual_slider_control_plus;
                                                                                                                                                                                                                            TextView textView9 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                            if (textView9 != null) {
                                                                                                                                                                                                                                i = R.id.name_value;
                                                                                                                                                                                                                                TextView textView10 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                if (textView10 != null) {
                                                                                                                                                                                                                                    i = R.id.pager_week_old;
                                                                                                                                                                                                                                    ViewPager viewPager = (ViewPager) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                    if (viewPager != null) {
                                                                                                                                                                                                                                        i = R.id.pump_text;
                                                                                                                                                                                                                                        TextView textView11 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                        if (textView11 != null) {
                                                                                                                                                                                                                                            i = R.id.pump_text_simple;
                                                                                                                                                                                                                                            TextView textView12 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                            if (textView12 != null) {
                                                                                                                                                                                                                                                i = R.id.recyclerView;
                                                                                                                                                                                                                                                RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                if (recyclerView != null) {
                                                                                                                                                                                                                                                    i = R.id.refill_text;
                                                                                                                                                                                                                                                    TextView textView13 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                    if (textView13 != null) {
                                                                                                                                                                                                                                                        i = R.id.relative_main;
                                                                                                                                                                                                                                                        RelativeLayout relativeLayout17 = (RelativeLayout) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                        if (relativeLayout17 != null) {
                                                                                                                                                                                                                                                            i = R.id.ringMain;
                                                                                                                                                                                                                                                            RelativeLayout relativeLayout18 = (RelativeLayout) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                            if (relativeLayout18 != null) {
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
                                                                                                                                                                                                                                                                                                                TextView textView14 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                                                                                if (textView14 != null) {
                                                                                                                                                                                                                                                                                                                    i = R.id.story_text;
                                                                                                                                                                                                                                                                                                                    TextView textView15 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                                                                                    if (textView15 != null) {
                                                                                                                                                                                                                                                                                                                        i = R.id.text_heater_error;
                                                                                                                                                                                                                                                                                                                        TextView textView16 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                                                                                        if (textView16 != null) {
                                                                                                                                                                                                                                                                                                                            i = R.id.text_heater_stage;
                                                                                                                                                                                                                                                                                                                            TextView textView17 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                                                                                            if (textView17 != null) {
                                                                                                                                                                                                                                                                                                                                i = R.id.text_value;
                                                                                                                                                                                                                                                                                                                                TextView textView18 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                                                                                                if (textView18 != null) {
                                                                                                                                                                                                                                                                                                                                    i = R.id.txt_stat_1;
                                                                                                                                                                                                                                                                                                                                    TextView textView19 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                                                                                                    if (textView19 != null) {
                                                                                                                                                                                                                                                                                                                                        i = R.id.txt_stat_1_simple;
                                                                                                                                                                                                                                                                                                                                        TextView textView20 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                                                                                                        if (textView20 != null) {
                                                                                                                                                                                                                                                                                                                                            i = R.id.txt_stat_2;
                                                                                                                                                                                                                                                                                                                                            TextView textView21 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                                                                                                            if (textView21 != null) {
                                                                                                                                                                                                                                                                                                                                                i = R.id.txt_stat_2_simple;
                                                                                                                                                                                                                                                                                                                                                TextView textView22 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                                                                                                                if (textView22 != null) {
                                                                                                                                                                                                                                                                                                                                                    i = R.id.txt_title_1_simple;
                                                                                                                                                                                                                                                                                                                                                    TextView textView23 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                                                                                                                    if (textView23 != null) {
                                                                                                                                                                                                                                                                                                                                                        i = R.id.txt_title_2_simple;
                                                                                                                                                                                                                                                                                                                                                        TextView textView24 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                                                                                                                        if (textView24 != null) {
                                                                                                                                                                                                                                                                                                                                                            i = R.id.ventilation_text;
                                                                                                                                                                                                                                                                                                                                                            TextView textView25 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                                                                                                                            if (textView25 != null) {
                                                                                                                                                                                                                                                                                                                                                                i = R.id.ventilation_text_simple;
                                                                                                                                                                                                                                                                                                                                                                TextView textView26 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                                                                                                                                if (textView26 != null) {
                                                                                                                                                                                                                                                                                                                                                                    return new NewFragmentMainBinding(relativeLayout, imageView, imageButton, imageButton2, imageButton3, imageButton4, imageButton5, imageButton6, imageButton7, imageButton8, imageButton9, imageButton10, imageButton11, imageButton12, lineChart, textView, textView2, textView3, textView4, relativeLayout, textView5, textView6, textView7, imageButton13, imageView2, linearLayout, relativeLayout2, relativeLayout3, linearLayout2, linearLayout3, linearLayout4, relativeLayout4, relativeLayout5, relativeLayout6, linearLayout5, relativeLayout7, relativeLayout8, relativeLayout9, relativeLayout10, relativeLayout11, relativeLayout12, relativeLayout13, relativeLayout14, relativeLayout15, relativeLayout16, linearLayout6, linearLayout7, linearLayout8, linearLayout9, linearLayout10, linearLayout11, linearLayout12, linearLayout13, linearLayout14, textView8, textView9, textView10, viewPager, textView11, textView12, recyclerView, textView13, relativeLayout17, relativeLayout18, circularSeekBar, circularSeekBar2, circularSeekBar3, circularSeekBar4, circularSeekBar5, circularSeekBar6, circularSeekBar7, circularSeekBar8, circularSeekBar9, circularSeekBar10, circularSeekBar11, circularSeekBar12, textView14, textView15, textView16, textView17, textView18, textView19, textView20, textView21, textView22, textView23, textView24, textView25, textView26);
                                                                                                                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                }
                                                                                                                                                                                                                            }
                                                                                                                                                                                                                        }
                                                                                                                                                                                                                    }
                                                                                                                                                                                                                }
                                                                                                                                                                                                            }
                                                                                                                                                                                                        }
                                                                                                                                                                                                    }
                                                                                                                                                                                                }
                                                                                                                                                                                            }
                                                                                                                                                                                        }
                                                                                                                                                                                    }
                                                                                                                                                                                }
                                                                                                                                                                            }
                                                                                                                                                                        }
                                                                                                                                                                    }
                                                                                                                                                                }
                                                                                                                                                            }
                                                                                                                                                        }
                                                                                                                                                    }
                                                                                                                                                }
                                                                                                                                            }
                                                                                                                                        }
                                                                                                                                    }
                                                                                                                                }
                                                                                                                            }
                                                                                                                        }
                                                                                                                    }
                                                                                                                }
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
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

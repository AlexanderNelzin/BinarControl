package com.ddinform.advers.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.ToggleButton;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.ddinform.advers.R;
import com.github.mikephil.charting.charts.LineChart;
import com.jasim.circulargradientseekbar.CircularSeekBar;

/* JADX INFO: loaded from: classes.dex */
public final class FragmentAnalyticsBinding implements ViewBinding {
    public final ToggleButton analyticsBtnWeek1FragmentAnalytics;
    public final ToggleButton analyticsBtnWeek2FragmentAnalytics;
    public final ToggleButton analyticsBtnWeek3FragmentAnalytics;
    public final ToggleButton analyticsBtnWeek4FragmentAnalytics;
    public final ToggleButton analyticsBtnWeek5FragmentAnalytics;
    public final ToggleButton analyticsBtnWeek6FragmentAnalytics;
    public final ToggleButton analyticsBtnWeek7FragmentAnalytics;
    public final LinearLayout analyticsHeadingLayoutFragment;
    public final ConstraintLayout bottomSheetAnalytics;
    public final ImageButton btnTemperatureFragmentAnalytics;
    public final ImageButton btnVoltageFragmentAnalytics;
    public final LineChart chartAnalyticsFragmentAnalytics;
    public final ImageButton iconBackFragmentAnalytics;
    public final ImageButton iconClearFragmentAnalytics;
    public final LinearLayout layoutCheckDataGraphCard;
    public final LinearLayout layoutGraphCard;
    public final LinearLayout linearTemperatureCheck;
    public final LinearLayout linearVoltageCheck;
    private final ConstraintLayout rootView;
    public final CircularSeekBar seekLoadingFragmentAnalytics;
    public final TextView textChartDateFragmentAnalytics;
    public final TextView textChartNameFragmentAnalytics;
    public final TextView textChartValueFragmentAnalytics;

    private FragmentAnalyticsBinding(ConstraintLayout constraintLayout, ToggleButton toggleButton, ToggleButton toggleButton2, ToggleButton toggleButton3, ToggleButton toggleButton4, ToggleButton toggleButton5, ToggleButton toggleButton6, ToggleButton toggleButton7, LinearLayout linearLayout, ConstraintLayout constraintLayout2, ImageButton imageButton, ImageButton imageButton2, LineChart lineChart, ImageButton imageButton3, ImageButton imageButton4, LinearLayout linearLayout2, LinearLayout linearLayout3, LinearLayout linearLayout4, LinearLayout linearLayout5, CircularSeekBar circularSeekBar, TextView textView, TextView textView2, TextView textView3) {
        this.rootView = constraintLayout;
        this.analyticsBtnWeek1FragmentAnalytics = toggleButton;
        this.analyticsBtnWeek2FragmentAnalytics = toggleButton2;
        this.analyticsBtnWeek3FragmentAnalytics = toggleButton3;
        this.analyticsBtnWeek4FragmentAnalytics = toggleButton4;
        this.analyticsBtnWeek5FragmentAnalytics = toggleButton5;
        this.analyticsBtnWeek6FragmentAnalytics = toggleButton6;
        this.analyticsBtnWeek7FragmentAnalytics = toggleButton7;
        this.analyticsHeadingLayoutFragment = linearLayout;
        this.bottomSheetAnalytics = constraintLayout2;
        this.btnTemperatureFragmentAnalytics = imageButton;
        this.btnVoltageFragmentAnalytics = imageButton2;
        this.chartAnalyticsFragmentAnalytics = lineChart;
        this.iconBackFragmentAnalytics = imageButton3;
        this.iconClearFragmentAnalytics = imageButton4;
        this.layoutCheckDataGraphCard = linearLayout2;
        this.layoutGraphCard = linearLayout3;
        this.linearTemperatureCheck = linearLayout4;
        this.linearVoltageCheck = linearLayout5;
        this.seekLoadingFragmentAnalytics = circularSeekBar;
        this.textChartDateFragmentAnalytics = textView;
        this.textChartNameFragmentAnalytics = textView2;
        this.textChartValueFragmentAnalytics = textView3;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static FragmentAnalyticsBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentAnalyticsBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_analytics, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static FragmentAnalyticsBinding bind(View view) {
        int i = R.id.analytics_btn_week_1_fragment_analytics;
        ToggleButton toggleButton = (ToggleButton) ViewBindings.findChildViewById(view, i);
        if (toggleButton != null) {
            i = R.id.analytics_btn_week_2_fragment_analytics;
            ToggleButton toggleButton2 = (ToggleButton) ViewBindings.findChildViewById(view, i);
            if (toggleButton2 != null) {
                i = R.id.analytics_btn_week_3_fragment_analytics;
                ToggleButton toggleButton3 = (ToggleButton) ViewBindings.findChildViewById(view, i);
                if (toggleButton3 != null) {
                    i = R.id.analytics_btn_week_4_fragment_analytics;
                    ToggleButton toggleButton4 = (ToggleButton) ViewBindings.findChildViewById(view, i);
                    if (toggleButton4 != null) {
                        i = R.id.analytics_btn_week_5_fragment_analytics;
                        ToggleButton toggleButton5 = (ToggleButton) ViewBindings.findChildViewById(view, i);
                        if (toggleButton5 != null) {
                            i = R.id.analytics_btn_week_6_fragment_analytics;
                            ToggleButton toggleButton6 = (ToggleButton) ViewBindings.findChildViewById(view, i);
                            if (toggleButton6 != null) {
                                i = R.id.analytics_btn_week_7_fragment_analytics;
                                ToggleButton toggleButton7 = (ToggleButton) ViewBindings.findChildViewById(view, i);
                                if (toggleButton7 != null) {
                                    i = R.id.analytics_heading_layout_fragment;
                                    LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                    if (linearLayout != null) {
                                        i = R.id.bottomSheetAnalytics;
                                        ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
                                        if (constraintLayout != null) {
                                            i = R.id.btn_temperature_fragment_analytics;
                                            ImageButton imageButton = (ImageButton) ViewBindings.findChildViewById(view, i);
                                            if (imageButton != null) {
                                                i = R.id.btn_voltage_fragment_analytics;
                                                ImageButton imageButton2 = (ImageButton) ViewBindings.findChildViewById(view, i);
                                                if (imageButton2 != null) {
                                                    i = R.id.chart_analytics_fragment_analytics;
                                                    LineChart lineChart = (LineChart) ViewBindings.findChildViewById(view, i);
                                                    if (lineChart != null) {
                                                        i = R.id.icon_back_fragment_analytics;
                                                        ImageButton imageButton3 = (ImageButton) ViewBindings.findChildViewById(view, i);
                                                        if (imageButton3 != null) {
                                                            i = R.id.icon_clear_fragment_analytics;
                                                            ImageButton imageButton4 = (ImageButton) ViewBindings.findChildViewById(view, i);
                                                            if (imageButton4 != null) {
                                                                i = R.id.layout_check_data_graph_card;
                                                                LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                                                if (linearLayout2 != null) {
                                                                    i = R.id.layout_graph_card;
                                                                    LinearLayout linearLayout3 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                                                    if (linearLayout3 != null) {
                                                                        i = R.id.linear_temperature_check;
                                                                        LinearLayout linearLayout4 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                                                        if (linearLayout4 != null) {
                                                                            i = R.id.linear_voltage_check;
                                                                            LinearLayout linearLayout5 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                                                            if (linearLayout5 != null) {
                                                                                i = R.id.seek_loading_fragment_analytics;
                                                                                CircularSeekBar circularSeekBar = (CircularSeekBar) ViewBindings.findChildViewById(view, i);
                                                                                if (circularSeekBar != null) {
                                                                                    i = R.id.text_chart_date_fragment_analytics;
                                                                                    TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                    if (textView != null) {
                                                                                        i = R.id.text_chart_name_fragment_analytics;
                                                                                        TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                        if (textView2 != null) {
                                                                                            i = R.id.text_chart_value_fragment_analytics;
                                                                                            TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                            if (textView3 != null) {
                                                                                                return new FragmentAnalyticsBinding((ConstraintLayout) view, toggleButton, toggleButton2, toggleButton3, toggleButton4, toggleButton5, toggleButton6, toggleButton7, linearLayout, constraintLayout, imageButton, imageButton2, lineChart, imageButton3, imageButton4, linearLayout2, linearLayout3, linearLayout4, linearLayout5, circularSeekBar, textView, textView2, textView3);
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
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

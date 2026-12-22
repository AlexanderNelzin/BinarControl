package com.ddinform.advers.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.ToggleButton;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.ddinform.advers.R;
import com.github.mikephil.charting.charts.LineChart;
import com.jasim.circulargradientseekbar.CircularSeekBar;

/* JADX INFO: loaded from: classes.dex */
public final class ActivityAnalyticsBinding implements ViewBinding {
    public final ToggleButton analyticsBtnWeek1;
    public final ToggleButton analyticsBtnWeek2;
    public final ToggleButton analyticsBtnWeek3;
    public final ToggleButton analyticsBtnWeek4;
    public final ToggleButton analyticsBtnWeek5;
    public final ToggleButton analyticsBtnWeek6;
    public final ToggleButton analyticsBtnWeek7;
    public final ConstraintLayout bottomSheetAnalytics;
    public final ImageButton btnTemperature;
    public final ImageButton btnVoltage;
    public final LineChart chartAnalytics;
    public final ImageButton iconBack;
    public final LinearLayout linearAnalyticsCard;
    public final TextView loadingAnalyticsText;
    public final ProgressBar progressBar;
    public final RelativeLayout relativeLayoutLoadingAnalytics;
    private final ConstraintLayout rootView;
    public final CircularSeekBar seekLoading;
    public final TextView textChartDate;
    public final TextView textChartName;
    public final TextView textChartValue;

    private ActivityAnalyticsBinding(ConstraintLayout constraintLayout, ToggleButton toggleButton, ToggleButton toggleButton2, ToggleButton toggleButton3, ToggleButton toggleButton4, ToggleButton toggleButton5, ToggleButton toggleButton6, ToggleButton toggleButton7, ConstraintLayout constraintLayout2, ImageButton imageButton, ImageButton imageButton2, LineChart lineChart, ImageButton imageButton3, LinearLayout linearLayout, TextView textView, ProgressBar progressBar, RelativeLayout relativeLayout, CircularSeekBar circularSeekBar, TextView textView2, TextView textView3, TextView textView4) {
        this.rootView = constraintLayout;
        this.analyticsBtnWeek1 = toggleButton;
        this.analyticsBtnWeek2 = toggleButton2;
        this.analyticsBtnWeek3 = toggleButton3;
        this.analyticsBtnWeek4 = toggleButton4;
        this.analyticsBtnWeek5 = toggleButton5;
        this.analyticsBtnWeek6 = toggleButton6;
        this.analyticsBtnWeek7 = toggleButton7;
        this.bottomSheetAnalytics = constraintLayout2;
        this.btnTemperature = imageButton;
        this.btnVoltage = imageButton2;
        this.chartAnalytics = lineChart;
        this.iconBack = imageButton3;
        this.linearAnalyticsCard = linearLayout;
        this.loadingAnalyticsText = textView;
        this.progressBar = progressBar;
        this.relativeLayoutLoadingAnalytics = relativeLayout;
        this.seekLoading = circularSeekBar;
        this.textChartDate = textView2;
        this.textChartName = textView3;
        this.textChartValue = textView4;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ActivityAnalyticsBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ActivityAnalyticsBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_analytics, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static ActivityAnalyticsBinding bind(View view) {
        int i = R.id.analytics_btn_week_1;
        ToggleButton toggleButton = (ToggleButton) ViewBindings.findChildViewById(view, i);
        if (toggleButton != null) {
            i = R.id.analytics_btn_week_2;
            ToggleButton toggleButton2 = (ToggleButton) ViewBindings.findChildViewById(view, i);
            if (toggleButton2 != null) {
                i = R.id.analytics_btn_week_3;
                ToggleButton toggleButton3 = (ToggleButton) ViewBindings.findChildViewById(view, i);
                if (toggleButton3 != null) {
                    i = R.id.analytics_btn_week_4;
                    ToggleButton toggleButton4 = (ToggleButton) ViewBindings.findChildViewById(view, i);
                    if (toggleButton4 != null) {
                        i = R.id.analytics_btn_week_5;
                        ToggleButton toggleButton5 = (ToggleButton) ViewBindings.findChildViewById(view, i);
                        if (toggleButton5 != null) {
                            i = R.id.analytics_btn_week_6;
                            ToggleButton toggleButton6 = (ToggleButton) ViewBindings.findChildViewById(view, i);
                            if (toggleButton6 != null) {
                                i = R.id.analytics_btn_week_7;
                                ToggleButton toggleButton7 = (ToggleButton) ViewBindings.findChildViewById(view, i);
                                if (toggleButton7 != null) {
                                    ConstraintLayout constraintLayout = (ConstraintLayout) view;
                                    i = R.id.btn_temperature;
                                    ImageButton imageButton = (ImageButton) ViewBindings.findChildViewById(view, i);
                                    if (imageButton != null) {
                                        i = R.id.btn_voltage;
                                        ImageButton imageButton2 = (ImageButton) ViewBindings.findChildViewById(view, i);
                                        if (imageButton2 != null) {
                                            i = R.id.chart_analytics;
                                            LineChart lineChart = (LineChart) ViewBindings.findChildViewById(view, i);
                                            if (lineChart != null) {
                                                i = R.id.icon_back;
                                                ImageButton imageButton3 = (ImageButton) ViewBindings.findChildViewById(view, i);
                                                if (imageButton3 != null) {
                                                    i = R.id.linear_analytics_card;
                                                    LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                                    if (linearLayout != null) {
                                                        i = R.id.loading_analytics_text;
                                                        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                                                        if (textView != null) {
                                                            i = R.id.progressBar;
                                                            ProgressBar progressBar = (ProgressBar) ViewBindings.findChildViewById(view, i);
                                                            if (progressBar != null) {
                                                                i = R.id.relative_layout_loading_analytics;
                                                                RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(view, i);
                                                                if (relativeLayout != null) {
                                                                    i = R.id.seek_loading;
                                                                    CircularSeekBar circularSeekBar = (CircularSeekBar) ViewBindings.findChildViewById(view, i);
                                                                    if (circularSeekBar != null) {
                                                                        i = R.id.text_chart_date;
                                                                        TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                        if (textView2 != null) {
                                                                            i = R.id.text_chart_name;
                                                                            TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                            if (textView3 != null) {
                                                                                i = R.id.text_chart_value;
                                                                                TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                if (textView4 != null) {
                                                                                    return new ActivityAnalyticsBinding(constraintLayout, toggleButton, toggleButton2, toggleButton3, toggleButton4, toggleButton5, toggleButton6, toggleButton7, constraintLayout, imageButton, imageButton2, lineChart, imageButton3, linearLayout, textView, progressBar, relativeLayout, circularSeekBar, textView2, textView3, textView4);
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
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

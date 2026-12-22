package com.ddinform.advers.tablet.analytics;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.ToggleButton;
import androidx.core.content.ContextCompat;
import androidx.core.content.res.ResourcesCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import com.ddinform.advers.Control;
import com.ddinform.advers.R;
import com.ddinform.advers.bluetooth.Terminal;
import com.ddinform.advers.utils.domain.Intents;
import com.ddinform.advers.utils.domain.Preferences;
import com.ddinform.advers.utils.extensions.LineChartXAxisValueFormatter;
import com.github.mikephil.charting.charts.LineChart;
import com.github.mikephil.charting.components.XAxis;
import com.github.mikephil.charting.components.YAxis;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.data.LineData;
import com.github.mikephil.charting.data.LineDataSet;
import com.github.mikephil.charting.highlight.Highlight;
import com.github.mikephil.charting.listener.OnChartValueSelectedListener;
import com.jasim.circulargradientseekbar.CircularSeekBar;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.TimeZone;
import java.util.Timer;
import java.util.TimerTask;

/* JADX INFO: loaded from: classes.dex */
public class AnalyticsFragment extends Fragment {
    private static final String ANALYTICS_FRAGMENT_TAG = "ANALYTICS_FRAGMENT_TAG";
    public static final String BROADCAST_ACTION = "com.ddinform.advers.tablet.analytics.AnalyticsFragment";
    static final int GRAPH_MAX = 6192;
    private static final String TAG = "AnalyticsFragment";
    public static GraphArray[] graphArray = null;
    private static GraphArray[] graphDayArray = null;
    public static boolean isAction = false;
    public static boolean isNewData = false;
    private static boolean isTemp = true;
    private static boolean isVoltage;
    public static SharedPreferences sPrefClear;
    private static int startPointGraph;
    Activity activity;
    BroadcastReceiver br;
    private ToggleButton[] btnDays;
    ToggleButton[] btnWeeks;
    Bundle bundle;
    private String graphDate;
    private int graphHourEnd;
    private int graphHourStart;
    private float graphHourStep;
    private LineChart graphView;
    private int graphWeek;
    Intent intentAll;
    boolean[] isDataWeeks;
    LinearLayout layoutCheckDataGraphCard;
    LinearLayout layoutGraphCard;
    LinearLayout linearHeadingLayout;
    Timer mTimer;
    private int modeGraph;
    View rootView;
    CircularSeekBar seekLoading;
    TextView textChartDate;
    TextView textChartName;
    TextView textChartValue;
    ArrayList<Entry> arrayData = new ArrayList<>();
    Calendar calendarMonth = Calendar.getInstance();
    Calendar calendarNow = Calendar.getInstance();
    private int weekdayOld = -1;
    boolean isFirstHandler = true;

    public static class GraphArray {
        public long unix = -1;
        public int week = -1;
        public int hour = -1;
        public int minute = -1;
        public float voltage = -1.0f;
        public int temp = -127;
        public int temp2 = -127;
    }

    private static float celToFar(float f) {
        return (f * 1.8f) + 32.0f;
    }

    private static float farToCel(float f) {
        return (f - 32.0f) * 0.5555556f;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_analytics, viewGroup, false);
        this.rootView = viewInflate;
        this.graphHourStart = 0;
        this.graphHourEnd = 24;
        this.graphHourStep = 0.25f;
        this.linearHeadingLayout = (LinearLayout) viewInflate.findViewById(R.id.analytics_heading_layout_fragment);
        this.linearHeadingLayout = (LinearLayout) this.rootView.findViewById(R.id.analytics_heading_layout_fragment);
        this.linearHeadingLayout = (LinearLayout) this.rootView.findViewById(R.id.analytics_heading_layout_fragment);
        this.textChartName = (TextView) this.rootView.findViewById(R.id.text_chart_name_fragment_analytics);
        this.textChartValue = (TextView) this.rootView.findViewById(R.id.text_chart_value_fragment_analytics);
        this.textChartDate = (TextView) this.rootView.findViewById(R.id.text_chart_date_fragment_analytics);
        DisplayMetrics displayMetrics = new DisplayMetrics();
        this.activity.getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        int i = displayMetrics.widthPixels;
        int i2 = displayMetrics.heightPixels;
        float f = displayMetrics.density;
        Math.min(i / f, i2 / f);
        float f2 = displayMetrics.heightPixels / displayMetrics.ydpi;
        float f3 = displayMetrics.widthPixels / displayMetrics.xdpi;
        if (Math.sqrt((f3 * f3) + (f2 * f2)) < 10.0d) {
            LinearLayout linearLayout = (LinearLayout) this.rootView.findViewById(R.id.layout_check_data_graph_card);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, 220);
            layoutParams.setMargins(0, -27, 0, 0);
            linearLayout.setLayoutParams(layoutParams);
            LinearLayout linearLayout2 = (LinearLayout) this.rootView.findViewById(R.id.linear_temperature_check);
            linearLayout2.setLayoutParams((ViewGroup.MarginLayoutParams) linearLayout2.getLayoutParams());
            LinearLayout linearLayout3 = (LinearLayout) this.rootView.findViewById(R.id.linear_voltage_check);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) linearLayout3.getLayoutParams();
            marginLayoutParams.setMargins(0, 15, 0, 0);
            linearLayout3.setLayoutParams(marginLayoutParams);
            LinearLayout linearLayout4 = (LinearLayout) this.rootView.findViewById(R.id.layout_graph_card);
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, 400);
            layoutParams2.setMargins(0, -27, 0, 0);
            linearLayout4.setLayoutParams(layoutParams2);
        }
        this.activity.getWindow().addFlags(Integer.MIN_VALUE);
        this.activity.getWindow().setStatusBarColor(ContextCompat.getColor(this.activity, R.color.background_light_start));
        this.activity.getWindow().setNavigationBarColor(ContextCompat.getColor(this.activity, R.color.background_light_start));
        if (Build.VERSION.SDK_INT >= 26 && ContextCompat.getColor(this.activity, R.color.background_light_start) != -16777216) {
            this.activity.getWindow().getDecorView().setSystemUiVisibility(16);
        }
        this.seekLoading = (CircularSeekBar) this.rootView.findViewById(R.id.seek_loading_fragment_analytics);
        return this.rootView;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        viewCreated();
        this.intentAll = this.activity.getIntent();
        int i = Calendar.getInstance().get(7);
        int i2 = i < 2 ? 6 : i - 2;
        this.graphWeek = i2;
        Log.i(TAG, "weekday: " + i2);
        isTemp = true;
        isVoltage = false;
        this.textChartName.setText(getString(R.string.chartNameTemperature));
        this.textChartValue.setText("");
        this.textChartDate.setText(getDateString(this.graphWeek));
        ImageButton imageButton = (ImageButton) this.rootView.findViewById(R.id.btn_temperature);
        ImageButton imageButton2 = (ImageButton) this.rootView.findViewById(R.id.btn_voltage);
        if (imageButton != null && imageButton2 != null) {
            imageButton.setBackgroundResource(R.drawable.active_radio);
            imageButton2.setBackgroundResource(R.drawable.inactive_radio);
        }
        this.isFirstHandler = true;
        setHandler();
        ImageButton imageButton3 = (ImageButton) view.findViewById(R.id.icon_back_fragment_analytics);
        ImageButton imageButton4 = (ImageButton) this.rootView.findViewById(R.id.btn_temperature_fragment_analytics);
        ImageButton imageButton5 = (ImageButton) this.rootView.findViewById(R.id.btn_voltage_fragment_analytics);
        ImageButton imageButton6 = (ImageButton) this.rootView.findViewById(R.id.icon_clear_fragment_analytics);
        imageButton3.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.tablet.analytics.AnalyticsFragment$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f$0.m875x38611b7b(view2);
            }
        });
        imageButton5.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.tablet.analytics.AnalyticsFragment$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f$0.m876x39976e5a(view2);
            }
        });
        imageButton4.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.tablet.analytics.AnalyticsFragment$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f$0.m877x3acdc139(view2);
            }
        });
        imageButton6.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.tablet.analytics.AnalyticsFragment$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f$0.m878x3c041418(view2);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$onViewCreated$0$com-ddinform-advers-tablet-analytics-AnalyticsFragment, reason: not valid java name */
    /* synthetic */ void m875x38611b7b(View view) {
        onClickCancel();
    }

    /* JADX INFO: renamed from: lambda$onViewCreated$1$com-ddinform-advers-tablet-analytics-AnalyticsFragment, reason: not valid java name */
    /* synthetic */ void m876x39976e5a(View view) {
        onClickVoltage();
    }

    /* JADX INFO: renamed from: lambda$onViewCreated$2$com-ddinform-advers-tablet-analytics-AnalyticsFragment, reason: not valid java name */
    /* synthetic */ void m877x3acdc139(View view) {
        onClickTemperature();
    }

    /* JADX INFO: renamed from: lambda$onViewCreated$3$com-ddinform-advers-tablet-analytics-AnalyticsFragment, reason: not valid java name */
    /* synthetic */ void m878x3c041418(View view) {
        onClickClear();
    }

    public AnalyticsFragment(Activity activity) {
        this.activity = activity;
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        isAction = true;
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        isAction = false;
    }

    private void setHandler() {
        Timer timer = this.mTimer;
        if (timer != null) {
            timer.cancel();
        }
        Timer timer2 = new Timer();
        this.mTimer = timer2;
        timer2.schedule(new AnonymousClass1(), 100L, 1000L);
    }

    /* JADX INFO: renamed from: com.ddinform.advers.tablet.analytics.AnalyticsFragment$1, reason: invalid class name */
    class AnonymousClass1 extends TimerTask {
        static final /* synthetic */ boolean $assertionsDisabled = false;

        AnonymousClass1() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            if (AnalyticsFragment.isAction) {
                if (AnalyticsFragment.this.isFirstHandler) {
                    AnalyticsFragment.this.isFirstHandler = false;
                    AnalyticsFragment.this.activity.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.tablet.analytics.AnalyticsFragment$1$$ExternalSyntheticLambda0
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f$0.m882x38316fc1();
                        }
                    });
                    Log.i(AnalyticsFragment.TAG, "handlerGraph, intentToGraph...");
                    AnalyticsFragment analyticsFragment = AnalyticsFragment.this;
                    analyticsFragment.bundleToGraph(analyticsFragment.bundle);
                    Log.i(AnalyticsFragment.TAG, "handlerGraph, intentToGraph ok");
                    AnalyticsFragment analyticsFragment2 = AnalyticsFragment.this;
                    analyticsFragment2.graphDate = analyticsFragment2.getDateString(analyticsFragment2.graphWeek);
                    Log.i(AnalyticsFragment.TAG, "handlerGraph, viewGraph...");
                    AnalyticsFragment.this.viewGraph(true);
                    Log.i(AnalyticsFragment.TAG, "handlerGraph, viewGraph ok");
                    AnalyticsFragment.this.textChartName.setText(AnalyticsFragment.this.getString(R.string.chartNameTemperature));
                    AnalyticsFragment.this.textChartValue.setText("");
                    AnalyticsFragment.this.textChartDate.setText(AnalyticsFragment.this.graphDate);
                    Log.i(AnalyticsFragment.TAG, "handlerGraph, checkDataWeeks...");
                    AnalyticsFragment.this.checkDataWeeks();
                    Log.i(AnalyticsFragment.TAG, "handlerGraph, checkDataWeeks ok");
                    AnalyticsFragment.this.viewWeeks();
                    AnalyticsFragment.this.activity.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.tablet.analytics.AnalyticsFragment$1$$ExternalSyntheticLambda1
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f$0.m883xc51e86e0();
                        }
                    });
                    return;
                }
                if (AnalyticsFragment.isNewData) {
                    AnalyticsFragment.isNewData = false;
                    if (AnalyticsFragment.sPrefClear != null) {
                        AnalyticsFragment.this.activity.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.tablet.analytics.AnalyticsFragment$1$$ExternalSyntheticLambda2
                            @Override // java.lang.Runnable
                            public final void run() {
                                this.f$0.m884x520b9dff();
                            }
                        });
                        AnalyticsFragment.this.bundle = AnalyticsFragment.preferencesToBundle(AnalyticsFragment.sPrefClear);
                        Log.i(AnalyticsFragment.TAG, "handlerGraph, intentToGraph...");
                        AnalyticsFragment analyticsFragment3 = AnalyticsFragment.this;
                        analyticsFragment3.bundleToGraph(analyticsFragment3.bundle);
                        Log.i(AnalyticsFragment.TAG, "handlerGraph, intentToGraph ok");
                        AnalyticsFragment analyticsFragment4 = AnalyticsFragment.this;
                        analyticsFragment4.graphDate = analyticsFragment4.getDateString(analyticsFragment4.graphWeek);
                        Log.i(AnalyticsFragment.TAG, "handlerGraph, viewGraph...");
                        AnalyticsFragment.this.viewGraph(true);
                        Log.i(AnalyticsFragment.TAG, "handlerGraph, viewGraph ok");
                        AnalyticsFragment.this.textChartName.setText(AnalyticsFragment.this.getString(R.string.chartNameTemperature));
                        AnalyticsFragment.this.textChartValue.setText("");
                        AnalyticsFragment.this.textChartDate.setText(AnalyticsFragment.this.graphDate);
                        Log.i(AnalyticsFragment.TAG, "handlerGraph, checkDataWeeks...");
                        AnalyticsFragment.this.checkDataWeeks();
                        Log.i(AnalyticsFragment.TAG, "handlerGraph, checkDataWeeks ok");
                        AnalyticsFragment.this.viewWeeks();
                        AnalyticsFragment.this.activity.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.tablet.analytics.AnalyticsFragment$1$$ExternalSyntheticLambda3
                            @Override // java.lang.Runnable
                            public final void run() {
                                this.f$0.m885xdef8b51e();
                            }
                        });
                    }
                }
            }
        }

        /* JADX INFO: renamed from: lambda$run$0$com-ddinform-advers-tablet-analytics-AnalyticsFragment$1, reason: not valid java name */
        /* synthetic */ void m882x38316fc1() {
            if (AnalyticsFragment.this.seekLoading != null) {
                AnalyticsFragment.this.seekLoading.setVisibility(0);
            }
        }

        /* JADX INFO: renamed from: lambda$run$1$com-ddinform-advers-tablet-analytics-AnalyticsFragment$1, reason: not valid java name */
        /* synthetic */ void m883xc51e86e0() {
            if (AnalyticsFragment.this.seekLoading != null) {
                AnalyticsFragment.this.seekLoading.setVisibility(8);
            }
        }

        /* JADX INFO: renamed from: lambda$run$2$com-ddinform-advers-tablet-analytics-AnalyticsFragment$1, reason: not valid java name */
        /* synthetic */ void m884x520b9dff() {
            if (AnalyticsFragment.this.seekLoading != null) {
                AnalyticsFragment.this.seekLoading.setVisibility(0);
            }
        }

        /* JADX INFO: renamed from: lambda$run$3$com-ddinform-advers-tablet-analytics-AnalyticsFragment$1, reason: not valid java name */
        /* synthetic */ void m885xdef8b51e() {
            if (AnalyticsFragment.this.seekLoading != null) {
                AnalyticsFragment.this.seekLoading.setVisibility(8);
            }
        }
    }

    public void viewWeeks() {
        ToggleButton[] toggleButtonArr = new ToggleButton[7];
        this.btnWeeks = toggleButtonArr;
        toggleButtonArr[0] = (ToggleButton) this.rootView.findViewById(R.id.analytics_btn_week_1_fragment_analytics);
        this.btnWeeks[1] = (ToggleButton) this.rootView.findViewById(R.id.analytics_btn_week_2_fragment_analytics);
        this.btnWeeks[2] = (ToggleButton) this.rootView.findViewById(R.id.analytics_btn_week_3_fragment_analytics);
        this.btnWeeks[3] = (ToggleButton) this.rootView.findViewById(R.id.analytics_btn_week_4_fragment_analytics);
        this.btnWeeks[4] = (ToggleButton) this.rootView.findViewById(R.id.analytics_btn_week_5_fragment_analytics);
        this.btnWeeks[5] = (ToggleButton) this.rootView.findViewById(R.id.analytics_btn_week_6_fragment_analytics);
        this.btnWeeks[6] = (ToggleButton) this.rootView.findViewById(R.id.analytics_btn_week_7_fragment_analytics);
        for (int i = 0; i < 7; i++) {
            if (this.isDataWeeks[i]) {
                this.btnWeeks[i].setAlpha(1.0f);
            } else {
                this.btnWeeks[i].setAlpha(0.5f);
            }
            this.btnWeeks[i].setTag(Integer.toString(i));
            this.btnWeeks[i].setChecked(false);
            if (i == this.graphWeek) {
                this.btnWeeks[i].setChecked(true);
            }
            this.btnWeeks[i].setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.ddinform.advers.tablet.analytics.AnalyticsFragment$$ExternalSyntheticLambda5
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                    this.f$0.m881x597bcc01(compoundButton, z);
                }
            });
        }
    }

    /* JADX INFO: renamed from: lambda$viewWeeks$4$com-ddinform-advers-tablet-analytics-AnalyticsFragment, reason: not valid java name */
    /* synthetic */ void m881x597bcc01(CompoundButton compoundButton, boolean z) {
        int i = Integer.parseInt(compoundButton.getTag().toString());
        if (!z) {
            boolean z2 = false;
            for (int i2 = 0; i2 < 7; i2++) {
                if (this.btnWeeks[i2].isChecked()) {
                    z2 = true;
                }
            }
            if (z2) {
                return;
            }
            compoundButton.setChecked(true);
            return;
        }
        for (int i3 = 0; i3 < 7; i3++) {
            if (i3 != i) {
                this.btnWeeks[i3].setChecked(false);
            }
        }
        this.graphWeek = i;
        this.graphDate = getDateString(i);
        viewGraph(false);
        this.textChartValue.setText("");
        this.textChartDate.setText(this.graphDate);
    }

    public void checkDataWeeks() {
        GraphArray[] graphArrayArr;
        GraphArray graphArray2;
        this.isDataWeeks = new boolean[7];
        for (int i = 0; i < 6192 && (graphArrayArr = graphArray) != null && (graphArray2 = graphArrayArr[i]) != null; i++) {
            if (graphArray2.week >= 0 && graphArray[i].week < 7) {
                this.isDataWeeks[graphArray[i].week] = true;
            }
        }
    }

    public String getDateString(int i) {
        Calendar calendar = Calendar.getInstance();
        int i2 = calendar.get(7);
        int i3 = i2 < 2 ? 6 : i2 - 2;
        Log.i(TAG, "getDateString weekday:" + i3 + ", selectWeekday:" + i);
        if (i > i3) {
            calendar.set(5, (calendar.get(5) - 7) + (i - i3));
        } else {
            calendar.set(5, calendar.get(5) - (i3 - i));
        }
        return new SimpleDateFormat("d MMMM yyyyг.").format(calendar.getTime());
    }

    public void viewMonth() {
        ((TextView) this.rootView.findViewById(R.id.story_month)).setText(new SimpleDateFormat("LLLL yyyy").format(this.calendarMonth.getTime()));
    }

    public static int getMaxDaysInMonth(int i, int i2) {
        Calendar calendar = Calendar.getInstance();
        calendar.set(5, 1);
        calendar.set(2, i + 1);
        calendar.set(1, i2);
        calendar.set(5, calendar.get(5) - 1);
        return calendar.get(5);
    }

    public void onClickMonthBack() {
        if ((this.calendarNow.get(2) + (this.calendarNow.get(1) * 12)) - (this.calendarMonth.get(2) + (this.calendarMonth.get(1) * 12)) < 5) {
            TextView textView = (TextView) this.rootView.findViewById(R.id.story_month);
            this.calendarMonth.add(2, -1);
            textView.setText(new SimpleDateFormat("LLLL yyyy").format(this.calendarMonth.getTime()));
            setDays();
            viewGraph(false);
        }
    }

    public void onClickMonthNext() {
        if (this.calendarMonth.get(2) + (this.calendarMonth.get(1) * 12) < this.calendarNow.get(2) + (this.calendarNow.get(1) * 12)) {
            TextView textView = (TextView) this.rootView.findViewById(R.id.story_month);
            this.calendarMonth.add(2, 1);
            textView.setText(new SimpleDateFormat("LLLL yyyy").format(this.calendarMonth.getTime()));
            setDays();
            viewGraph(false);
        }
    }

    public void onClickVoltage() {
        this.textChartName.setText(getString(R.string.chartNameVoltage));
        this.textChartValue.setText("");
        this.textChartDate.setText(getDateString(this.graphWeek));
        ImageButton imageButton = (ImageButton) this.rootView.findViewById(R.id.btn_temperature_fragment_analytics);
        ImageButton imageButton2 = (ImageButton) this.rootView.findViewById(R.id.btn_voltage_fragment_analytics);
        if (imageButton == null || imageButton2 == null || isVoltage) {
            return;
        }
        isTemp = false;
        isVoltage = true;
        imageButton.setBackgroundResource(R.drawable.inactive_radio);
        imageButton2.setBackgroundResource(R.drawable.active_radio);
        viewGraph(false);
    }

    public void onClickTemperature() {
        this.textChartName.setText(getString(R.string.chartNameTemperature));
        this.textChartValue.setText("");
        this.textChartDate.setText(getDateString(this.graphWeek));
        ImageButton imageButton = (ImageButton) this.rootView.findViewById(R.id.btn_temperature_fragment_analytics);
        ImageButton imageButton2 = (ImageButton) this.rootView.findViewById(R.id.btn_voltage_fragment_analytics);
        if (imageButton == null || imageButton2 == null || isTemp) {
            return;
        }
        isTemp = true;
        isVoltage = false;
        imageButton.setBackgroundResource(R.drawable.active_radio);
        imageButton2.setBackgroundResource(R.drawable.inactive_radio);
        viewGraph(false);
    }

    private int setupGradient(LineChart lineChart) {
        Paint paintRender = lineChart.getRenderer().getPaintRender();
        int height = lineChart.getHeight();
        paintRender.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, height, getResources().getColor(android.R.color.holo_green_light), getResources().getColor(android.R.color.holo_red_light), Shader.TileMode.REPEAT));
        return height;
    }

    public void viewCreated() {
        this.modeGraph = -1;
        graphArray = new GraphArray[6192];
        startPointGraph = 0;
        graphDayArray = new GraphArray[6192];
        LineChart lineChart = (LineChart) this.rootView.findViewById(R.id.chart_analytics_fragment_analytics);
        this.graphView = lineChart;
        lineChart.setNoDataText("");
    }

    public void setDays() {
        ToggleButton toggleButton;
        ToggleButton toggleButton2;
        int maxDaysInMonth = getMaxDaysInMonth(this.calendarMonth.get(2), this.calendarMonth.get(1));
        for (int i = 1; i <= maxDaysInMonth; i++) {
            ToggleButton[] toggleButtonArr = this.btnDays;
            if (i < toggleButtonArr.length && (toggleButton2 = toggleButtonArr[i]) != null) {
                toggleButton2.setVisibility(0);
                this.btnDays[i].setChecked(true);
            }
        }
        for (int i2 = maxDaysInMonth + 1; i2 <= 31; i2++) {
            ToggleButton[] toggleButtonArr2 = this.btnDays;
            if (i2 < toggleButtonArr2.length && (toggleButton = toggleButtonArr2[i2]) != null) {
                toggleButton.setVisibility(8);
                this.btnDays[i2].setChecked(false);
            }
        }
        Timer timer = new Timer();
        timer.schedule(new AnonymousClass2(timer), 500L, 1000L);
    }

    /* JADX INFO: renamed from: com.ddinform.advers.tablet.analytics.AnalyticsFragment$2, reason: invalid class name */
    class AnonymousClass2 extends TimerTask {
        final /* synthetic */ Timer val$mTimer;

        AnonymousClass2(Timer timer) {
            this.val$mTimer = timer;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            Activity activity = AnalyticsFragment.this.activity;
            final Timer timer = this.val$mTimer;
            activity.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.tablet.analytics.AnalyticsFragment$2$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    AnalyticsFragment.AnonymousClass2.lambda$run$0(timer);
                }
            });
        }

        static /* synthetic */ void lambda$run$0(Timer timer) {
            timer.cancel();
            timer.purge();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void viewGraph(final boolean z) {
        this.graphView.clear();
        new Thread(new Runnable() { // from class: com.ddinform.advers.tablet.analytics.AnalyticsFragment$$ExternalSyntheticLambda6
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m880xbd487250(z);
            }
        }).start();
    }

    /* JADX INFO: renamed from: lambda$viewGraph$6$com-ddinform-advers-tablet-analytics-AnalyticsFragment, reason: not valid java name */
    /* synthetic */ void m880xbd487250(boolean z) {
        float fFarToCel;
        final float f;
        final float fCeil;
        GraphArray[] graphArrayArr;
        GraphArray graphArray2;
        this.arrayData.clear();
        if (z) {
            int i = 0;
            for (int i2 = 0; i2 < 6192; i2++) {
                GraphArray graphArray3 = graphArray[i2];
                if (graphArray3 == null || graphArray3.week == -1) {
                    break;
                }
                i++;
            }
            quickSort(graphArray, 0, i - 1);
        }
        int i3 = 0;
        while (true) {
            fFarToCel = 0.0f;
            if (i3 >= 6192 || (graphArrayArr = graphArray) == null || (graphArray2 = graphArrayArr[i3]) == null || graphArray2.week == -1) {
                break;
            }
            if (graphArray[i3].week == this.graphWeek && graphArray[i3].hour >= this.graphHourStart && graphArray[i3].hour < this.graphHourEnd) {
                float f2 = graphArray[i3].hour + (graphArray[i3].minute / 60.0f);
                if (isVoltage) {
                    fFarToCel = graphArray[i3].voltage;
                } else if (isTemp) {
                    if (Control.isCelsius) {
                        fFarToCel = farToCel(graphArray[i3].temp);
                    } else {
                        fFarToCel = graphArray[i3].temp;
                    }
                }
                this.arrayData.add(new Entry(f2, fFarToCel));
            }
            i3++;
        }
        ArrayList<Entry> arrayList = this.arrayData;
        if (arrayList != null && arrayList.size() > 0) {
            float y = this.arrayData.get(0).getY();
            float y2 = this.arrayData.get(0).getY();
            for (int i4 = 0; i4 < this.arrayData.size(); i4++) {
                if (this.arrayData.get(i4).getY() < y) {
                    y = this.arrayData.get(i4).getY();
                }
                if (this.arrayData.get(i4).getY() > y2) {
                    y2 = this.arrayData.get(i4).getY();
                }
            }
            float f3 = y == y2 ? 1.0f : (y2 - y) * 0.1f;
            float f4 = y - f3;
            float f5 = y2 + f3;
            final int color = ContextCompat.getColor(this.activity, R.color.text_light);
            final int color2 = ContextCompat.getColor(this.activity, R.color.graph_light);
            if (isVoltage) {
                fCeil = f5 < 16.0f ? 16.0f : f5;
                f = 6.0f;
            } else if (isTemp) {
                fFarToCel = f4 <= 0.0f ? f4 : 0.0f;
                fCeil = (float) Math.ceil(f5 + ((int) (10.0f - (f5 % 10.0f))));
                f = fFarToCel;
            } else {
                f = f4;
                fCeil = f5;
            }
            this.activity.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.tablet.analytics.AnalyticsFragment$$ExternalSyntheticLambda7
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m879xbc121f71(color, f, fCeil, color2);
                }
            });
            return;
        }
        LineChart lineChart = this.graphView;
        if (lineChart != null) {
            lineChart.clear();
            this.graphView.invalidate();
        }
    }

    /* JADX INFO: renamed from: lambda$viewGraph$5$com-ddinform-advers-tablet-analytics-AnalyticsFragment, reason: not valid java name */
    /* synthetic */ void m879xbc121f71(int i, float f, float f2, int i2) {
        LineDataSet lineDataSet = new LineDataSet(this.arrayData, "");
        lineDataSet.setColor(i);
        lineDataSet.setFillColor(i);
        lineDataSet.setDrawCircles(false);
        lineDataSet.setLineWidth(2.0f);
        lineDataSet.setCubicIntensity(2.0f);
        lineDataSet.setMode(LineDataSet.Mode.LINEAR);
        Typeface typefaceCreate = Typeface.create(ResourcesCompat.getFont(this.activity, R.font.inter), 1);
        this.graphView.getDescription().setEnabled(false);
        this.graphView.getLegend().setEnabled(false);
        this.graphView.setExtraBottomOffset(10.0f);
        this.graphView.setExtraLeftOffset(10.0f);
        this.graphView.setExtraRightOffset(20.0f);
        this.graphView.setBorderColor(i);
        this.graphView.getRenderer().getPaintRender().setShader(new LinearGradient(0.0f, 0.0f, 0.0f, this.graphView.getHeight() - 50, getResources().getColor(R.color.chart_gradient_4), getResources().getColor(R.color.chart_gradient_2), Shader.TileMode.REPEAT));
        this.graphView.getAxisLeft().setEnabled(false);
        lineDataSet.setFillAlpha(110);
        lineDataSet.setLineWidth(2.0f);
        this.graphView.clear();
        YAxis axisRight = this.graphView.getAxisRight();
        axisRight.setDrawGridLines(true);
        axisRight.setDrawTopYLabelEntry(true);
        axisRight.setTextColor(ContextCompat.getColor(this.activity, R.color.text_light));
        axisRight.setTextSize(11.0f);
        axisRight.setTypeface(typefaceCreate);
        if (isTemp) {
            axisRight.setGranularity(1.0f);
        } else {
            axisRight.setGranularity(0.1f);
        }
        axisRight.setAxisMinimum(f);
        axisRight.setAxisMaximum(f2);
        YAxis axisLeft = this.graphView.getAxisLeft();
        axisLeft.setDrawGridLines(true);
        axisLeft.setDrawTopYLabelEntry(true);
        axisLeft.setTextColor(ContextCompat.getColor(this.activity, R.color.text_light));
        axisLeft.setTextSize(11.0f);
        axisLeft.setTypeface(typefaceCreate);
        if (isTemp) {
            axisLeft.setGranularity(1.0f);
        } else {
            axisLeft.setGranularity(0.1f);
        }
        axisLeft.setAxisMinimum(f);
        axisLeft.setAxisMaximum(f2);
        axisLeft.setEnabled(false);
        XAxis xAxis = this.graphView.getXAxis();
        xAxis.setPosition(XAxis.XAxisPosition.BOTTOM);
        xAxis.setTextColor(ContextCompat.getColor(this.activity, R.color.text_light));
        xAxis.setTextSize(11.0f);
        xAxis.setTypeface(typefaceCreate);
        xAxis.setGranularity(this.graphHourStep);
        xAxis.setAxisMinimum(this.graphHourStart);
        xAxis.setAxisMaximum(this.graphHourEnd);
        xAxis.setLabelCount(4);
        xAxis.setValueFormatter(new LineChartXAxisValueFormatter());
        lineDataSet.setHighlightLineWidth(2.0f);
        lineDataSet.setHighLightColor(i2);
        lineDataSet.setDrawValues(false);
        lineDataSet.setLineWidth(3.2f);
        this.graphView.setScaleYEnabled(false);
        LineData lineData = new LineData(lineDataSet);
        this.graphView.notifyDataSetChanged();
        this.graphView.setData(lineData);
        this.graphView.invalidate();
        this.graphView.setOnChartValueSelectedListener(new OnChartValueSelectedListener() { // from class: com.ddinform.advers.tablet.analytics.AnalyticsFragment.3
            @Override // com.github.mikephil.charting.listener.OnChartValueSelectedListener
            public void onValueSelected(Entry entry, Highlight highlight) {
                String strTimeToString = AnalyticsFragment.this.timeToString((int) entry.getX(), (int) Math.round(((double) (entry.getX() % 1.0f)) * 60.0d));
                if (!AnalyticsFragment.isTemp) {
                    if (AnalyticsFragment.isVoltage) {
                        AnalyticsFragment.this.textChartDate.setText(AnalyticsFragment.this.graphDate + String.format(AnalyticsFragment.this.getString(R.string.chartTimeVoltage), strTimeToString));
                        AnalyticsFragment.this.textChartValue.setText(entry.getY() + "v");
                        return;
                    }
                    AnalyticsFragment.this.textChartDate.setText("");
                    AnalyticsFragment.this.textChartValue.setText("");
                    return;
                }
                if (Control.isCelsius) {
                    AnalyticsFragment.this.textChartDate.setText(AnalyticsFragment.this.graphDate + String.format(AnalyticsFragment.this.getString(R.string.chartTimeTempCelsiusInt), strTimeToString));
                    AnalyticsFragment.this.textChartValue.setText(Math.round(entry.getY()) + "°С");
                    return;
                }
                AnalyticsFragment.this.textChartDate.setText(AnalyticsFragment.this.graphDate + String.format(AnalyticsFragment.this.getString(R.string.chartTimeTempFahrenheit), strTimeToString));
                AnalyticsFragment.this.textChartValue.setText(Math.round(entry.getY()) + "°F");
            }

            @Override // com.github.mikephil.charting.listener.OnChartValueSelectedListener
            public void onNothingSelected() {
                AnalyticsFragment.this.textChartValue.setText("");
                AnalyticsFragment.this.textChartDate.setText("");
            }
        });
    }

    public static void quickSort(GraphArray[] graphArrayArr, int i, int i2) {
        if (graphArrayArr.length == 0 || i >= i2) {
            return;
        }
        long j = graphArrayArr[((i2 - i) / 2) + i].unix;
        int i3 = i;
        int i4 = i2;
        while (i3 <= i4) {
            while (graphArrayArr[i3].unix < j) {
                i3++;
            }
            while (graphArrayArr[i4].unix > j) {
                i4--;
            }
            if (i3 <= i4) {
                GraphArray graphArray2 = graphArrayArr[i3];
                graphArrayArr[i3] = graphArrayArr[i4];
                graphArrayArr[i4] = graphArray2;
                i3++;
                i4--;
            }
        }
        if (i < i4) {
            quickSort(graphArrayArr, i, i4);
        }
        if (i2 > i3) {
            quickSort(graphArrayArr, i3, i2);
        }
    }

    private void bubbleSorterGraph(int i) {
        for (int i2 = i - 1; i2 >= 1; i2--) {
            int i3 = 0;
            while (i3 < i2) {
                int i4 = (graphArray[i3].week * 1440) + (graphArray[i3].hour * 60) + graphArray[i3].minute;
                Log.i(TAG, "SORT 1");
                int i5 = i3 + 1;
                int i6 = (graphArray[i5].week * 1440) + (graphArray[i5].hour * 60) + graphArray[i5].minute;
                Log.i(TAG, "SORT 2" + i3 + 1);
                if (i4 > i6) {
                    toSwapGraph(i3, i5);
                }
                Log.i(TAG, "SORT 3");
                i3 = i5;
            }
        }
    }

    public static ArrayList<Terminal.GraphList> oldProtocolGraphToPreferences(SharedPreferences sharedPreferences, int[] iArr) {
        int i;
        Calendar calendar;
        int i2;
        ArrayList<Terminal.GraphList> arrayList;
        SharedPreferences.Editor editor;
        SharedPreferences.Editor editor2;
        try {
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            Calendar calendar2 = Calendar.getInstance();
            ArrayList<Terminal.GraphList> arrayList2 = new ArrayList<>();
            int i3 = 0;
            int i4 = 0;
            while (i4 < 16 && ((i = iArr[i4 + 1]) != 0 || iArr[i4 + 2] != 0 || iArr[i4 + 3] != 0 || iArr[i4 + 4] != 0)) {
                int i5 = i >> 5;
                int i6 = i & 31;
                int i7 = iArr[i4 + 2];
                int i8 = calendar2.get(7);
                int i9 = i8 <= 1 ? 6 : i8 - 2;
                calendar2.add(5, i5 > i9 ? (i5 - i9) - 7 : i5 - i9);
                calendar2.set(11, i6);
                calendar2.set(12, i7);
                calendar2.set(13, i3);
                long timeInMillis = (calendar2.getTimeInMillis() + ((long) TimeZone.getDefault().getRawOffset())) / 1000;
                float f = (iArr[i4 + 3] + 60) & 255;
                int i10 = i4 + 4;
                int i11 = (iArr[i10] + 60) & 255;
                if (i11 > 127) {
                    i11 -= 255;
                }
                float f2 = i11;
                int iRound = Math.round(Control.farToCel(f2));
                int iRound2 = Math.round(Control.farToCel(f2));
                int i12 = i3;
                while (true) {
                    calendar = calendar2;
                    i2 = i10;
                    arrayList = arrayList2;
                    String str = Preferences.KEY_GRAPH_UNIX;
                    if (i12 < 6192) {
                        SharedPreferences.Editor editor3 = editorEdit;
                        long j = sharedPreferences.getLong(Preferences.KEY_GRAPH_UNIX + i12, -1L);
                        if (j == -1) {
                            Log.i(TAG, "oldProtocolGraphToPreferences, unix:" + timeInMillis + ", voltage:" + f + ", temp1:" + iRound + ", temp2:" + iRound2);
                            StringBuilder sb = new StringBuilder();
                            sb.append(Preferences.KEY_GRAPH_UNIX);
                            sb.append(i12);
                            editor2 = editor3;
                            editor2.putLong(sb.toString(), timeInMillis);
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(Preferences.KEY_GRAPH_VOLTAGE);
                            sb2.append(i12);
                            editor2.putFloat(sb2.toString(), f);
                            editor2.putInt(Preferences.KEY_GRAPH_TEMP_1 + i12, iRound);
                            editor2.putInt(Preferences.KEY_GRAPH_TEMP_2 + i12, iRound2);
                        } else {
                            editor2 = editor3;
                            if (j == timeInMillis) {
                                float f3 = sharedPreferences.getFloat(Preferences.KEY_GRAPH_VOLTAGE + i12, -1.0f);
                                int i13 = sharedPreferences.getInt(Preferences.KEY_GRAPH_TEMP_1 + i12, -1);
                                int i14 = sharedPreferences.getInt(Preferences.KEY_GRAPH_TEMP_2 + i12, -1);
                                if (f3 == f || i13 == iRound || i14 == iRound2) {
                                }
                            }
                            i12++;
                            editorEdit = editor2;
                            calendar2 = calendar;
                            i10 = i2;
                            arrayList2 = arrayList;
                        }
                        editor = editor2;
                        break;
                    }
                    SharedPreferences.Editor editor4 = editorEdit;
                    long j2 = Long.MAX_VALUE;
                    int i15 = 0;
                    int i16 = 0;
                    while (i16 < 6192) {
                        SharedPreferences.Editor editor5 = editor4;
                        String str2 = str;
                        long j3 = sharedPreferences.getLong(str + i16, -1L);
                        if (j3 < j2) {
                            i15 = i16;
                            j2 = j3;
                        }
                        i16++;
                        str = str2;
                        editor4 = editor5;
                    }
                    SharedPreferences.Editor editor6 = editor4;
                    Log.i(TAG, "oldProtocolGraphToPreferences, change cell:" + i15 + ", unix:" + timeInMillis + ", voltage:" + f + ", temp1:" + iRound + ", temp2:" + iRound2);
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append(str);
                    sb3.append(i15);
                    editor = editor6;
                    editor.putLong(sb3.toString(), timeInMillis);
                    StringBuilder sb4 = new StringBuilder();
                    sb4.append(Preferences.KEY_GRAPH_VOLTAGE);
                    sb4.append(i15);
                    editor.putFloat(sb4.toString(), f);
                    editor.putInt(Preferences.KEY_GRAPH_TEMP_1 + i15, iRound);
                    editor.putInt(Preferences.KEY_GRAPH_TEMP_2 + i15, iRound2);
                    break;
                }
                Terminal.GraphList graphList = new Terminal.GraphList();
                graphList.unix = timeInMillis;
                graphList.voltage = (long) f;
                graphList.temp1 = iRound;
                graphList.temp2 = iRound2;
                arrayList.add(graphList);
                editorEdit = editor;
                i4 = i2;
                i3 = 0;
                arrayList2 = arrayList;
                calendar2 = calendar;
            }
            ArrayList<Terminal.GraphList> arrayList3 = arrayList2;
            editorEdit.apply();
            return arrayList3;
        } catch (Exception e) {
            e.printStackTrace();
            Log.e(TAG, "oldProtocolGraphToPreferences, exception: " + e);
            return null;
        }
    }

    public void bundleToGraph(Bundle bundle) {
        int[] iArr;
        try {
            long[] longArray = bundle.getLongArray(Intents.INTENT_GRAPH_UNIX_ARRAY);
            float[] floatArray = bundle.getFloatArray(Intents.INTENT_GRAPH_VOLTAGE_ARRAY);
            int[] intArray = bundle.getIntArray(Intents.INTENT_GRAPH_TEMP_1_ARRAY);
            int[] intArray2 = bundle.getIntArray(Intents.INTENT_GRAPH_TEMP_2_ARRAY);
            if (longArray == null || floatArray == null || intArray == null || intArray2 == null) {
                return;
            }
            int i = 0;
            for (int i2 = 0; i2 < 6192; i2++) {
                graphArray[i2] = new GraphArray();
            }
            long j = 1000;
            long timeInMillis = (Calendar.getInstance().getTimeInMillis() / 1000) - 432000;
            Calendar calendar = Calendar.getInstance();
            int rawOffset = TimeZone.getDefault().getRawOffset();
            int i3 = -1;
            int i4 = 0;
            while (i < longArray.length) {
                long j2 = j;
                final int length = (i * 100) / longArray.length;
                if (i3 != length) {
                    this.activity.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.tablet.analytics.AnalyticsFragment$$ExternalSyntheticLambda4
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f$0.m874xcb8f44a7(length);
                        }
                    });
                    i3 = length;
                }
                long j3 = longArray[i];
                if (j3 <= timeInMillis || i >= floatArray.length || i >= intArray.length || i >= intArray2.length) {
                    iArr = intArray2;
                } else {
                    iArr = intArray2;
                    calendar.setTimeInMillis((j3 * j2) - ((long) rawOffset));
                    int i5 = calendar.get(7);
                    int i6 = i5 <= 1 ? 6 : i5 - 2;
                    calendar.get(2);
                    Log.i(TAG, "intentToGraph, unix:" + longArray[i] + ", voltage:" + floatArray[i] + ", temp1: " + Arrays.toString(intArray) + " , temp2: + " + Arrays.toString(iArr));
                    graphArray[i4].unix = longArray[i];
                    graphArray[i4].week = i6;
                    graphArray[i4].hour = calendar.get(11);
                    graphArray[i4].minute = calendar.get(12);
                    graphArray[i4].voltage = (float) (((double) floatArray[i]) / 10.0d);
                    int iCelToFar = (int) celToFar((float) intArray[i]);
                    int iCelToFar2 = (int) celToFar((float) iArr[i]);
                    if (iCelToFar2 < iCelToFar && iCelToFar2 > -60) {
                        graphArray[i4].temp = iCelToFar2;
                        graphArray[i4].temp2 = iCelToFar;
                    } else {
                        graphArray[i4].temp = iCelToFar;
                        graphArray[i4].temp2 = iCelToFar2;
                    }
                    i4++;
                    if (i4 >= graphArray.length) {
                        return;
                    }
                }
                i++;
                intArray2 = iArr;
                j = j2;
            }
        } catch (Exception e) {
            e.printStackTrace();
            Log.e(TAG, "intentToGraph, exception: " + e);
        }
    }

    /* JADX INFO: renamed from: lambda$bundleToGraph$7$com-ddinform-advers-tablet-analytics-AnalyticsFragment, reason: not valid java name */
    /* synthetic */ void m874xcb8f44a7(int i) {
        CircularSeekBar circularSeekBar = this.seekLoading;
        if (circularSeekBar != null) {
            circularSeekBar.setProgress(i);
        }
    }

    /* JADX WARN: Code duplicated, block: B:60:0x016c A[Catch: Exception -> 0x024e, TryCatch #0 {Exception -> 0x024e, blocks: (B:3:0x0008, B:7:0x0042, B:12:0x0063, B:14:0x00a6, B:16:0x00bc, B:18:0x00c3, B:20:0x00c9, B:22:0x00cd, B:24:0x00d3, B:37:0x00f3, B:48:0x010d, B:60:0x016c, B:64:0x018c, B:65:0x018f, B:67:0x0211, B:69:0x021b, B:71:0x0226, B:72:0x0239, B:51:0x013b, B:54:0x014b), top: B:77:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:62:0x0187  */
    /* JADX WARN: Code duplicated, block: B:63:0x018a  */
    /* JADX WARN: Code duplicated, block: B:67:0x0211 A[Catch: Exception -> 0x024e, TryCatch #0 {Exception -> 0x024e, blocks: (B:3:0x0008, B:7:0x0042, B:12:0x0063, B:14:0x00a6, B:16:0x00bc, B:18:0x00c3, B:20:0x00c9, B:22:0x00cd, B:24:0x00d3, B:37:0x00f3, B:48:0x010d, B:60:0x016c, B:64:0x018c, B:65:0x018f, B:67:0x0211, B:69:0x021b, B:71:0x0226, B:72:0x0239, B:51:0x013b, B:54:0x014b), top: B:77:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:69:0x021b A[Catch: Exception -> 0x024e, TryCatch #0 {Exception -> 0x024e, blocks: (B:3:0x0008, B:7:0x0042, B:12:0x0063, B:14:0x00a6, B:16:0x00bc, B:18:0x00c3, B:20:0x00c9, B:22:0x00cd, B:24:0x00d3, B:37:0x00f3, B:48:0x010d, B:60:0x016c, B:64:0x018c, B:65:0x018f, B:67:0x0211, B:69:0x021b, B:71:0x0226, B:72:0x0239, B:51:0x013b, B:54:0x014b), top: B:77:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:71:0x0226 A[Catch: Exception -> 0x024e, LOOP:2: B:70:0x0224->B:71:0x0226, LOOP_END, TryCatch #0 {Exception -> 0x024e, blocks: (B:3:0x0008, B:7:0x0042, B:12:0x0063, B:14:0x00a6, B:16:0x00bc, B:18:0x00c3, B:20:0x00c9, B:22:0x00cd, B:24:0x00d3, B:37:0x00f3, B:48:0x010d, B:60:0x016c, B:64:0x018c, B:65:0x018f, B:67:0x0211, B:69:0x021b, B:71:0x0226, B:72:0x0239, B:51:0x013b, B:54:0x014b), top: B:77:0x0008 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:60:0x016c, please report this as an issue */
    public static Bundle preferencesToBundle(SharedPreferences sharedPreferences) {
        String str;
        String str2;
        String str3;
        int i;
        int i2;
        long j;
        int i3;
        int i4;
        long j2;
        float f;
        int i5;
        int i6;
        int i7;
        long[] jArr;
        float[] fArr;
        int[] iArr;
        int[] iArr2;
        int i8;
        long j3;
        long j4;
        int i9;
        boolean z;
        sPrefClear = sharedPreferences;
        try {
            long[] jArr2 = new long[6192];
            float[] fArr2 = new float[6192];
            int[] iArr3 = new int[6192];
            int[] iArr4 = new int[6192];
            Bundle bundle = new Bundle();
            long timeInMillis = (Calendar.getInstance().getTimeInMillis() / 1000) - 432000;
            int i10 = 0;
            int i11 = -1;
            while (true) {
                long[] jArr3 = jArr2;
                float[] fArr3 = fArr2;
                int[] iArr5 = iArr3;
                int[] iArr6 = iArr4;
                if (i10 < 6192) {
                    long j5 = timeInMillis;
                    long j6 = sharedPreferences.getLong(Preferences.KEY_GRAPH_UNIX + i10, -1L);
                    if (j6 != -1) {
                        if (j6 > j5) {
                            float f2 = sharedPreferences.getFloat(Preferences.KEY_GRAPH_VOLTAGE + i10, -1.0f);
                            i = i11;
                            int i12 = sharedPreferences.getInt(Preferences.KEY_GRAPH_TEMP_1 + i10, -1);
                            i9 = i10;
                            int i13 = sharedPreferences.getInt(Preferences.KEY_GRAPH_TEMP_2 + i10, -1);
                            if (i >= 0) {
                                str3 = Preferences.KEY_GRAPH_TEMP_2;
                                double d = f2;
                                float f3 = fArr3[i];
                                str = Preferences.KEY_GRAPH_TEMP_1;
                                str2 = Preferences.KEY_GRAPH_VOLTAGE;
                                if (d >= ((double) f3) - 0.2d && d <= ((double) f3) + 0.2d) {
                                    int i14 = iArr5[i];
                                    if (i12 >= i14 - 1 && i12 <= i14 + 1) {
                                        int i15 = iArr6[i];
                                        if (i13 >= i15 - 1 && i13 <= i15 + 1) {
                                            z = true;
                                        }
                                    }
                                }
                                if (f2 != -1.0f || i12 == -1 || i13 == -1) {
                                    i2 = i;
                                } else {
                                    if (f2 >= 6.0f) {
                                        boolean z2 = z;
                                        if (f2 != 25.5d && i12 <= 250 && i12 != 0 && i13 <= 250 && i13 != 0 && !z2) {
                                            Log.i(TAG, "Graph preferencesToBundle, unix:" + j6 + ", voltage:" + f2 + ", temp1: " + i12 + " , temp2:" + i13);
                                            int i16 = i + 1;
                                            if (i16 >= 6192) {
                                                i2 = i16;
                                            } else {
                                                jArr3[i16] = j6;
                                                fArr3[i16] = f2;
                                                iArr5[i16] = i12;
                                                iArr6[i16] = i13;
                                                i11 = i16;
                                            }
                                        }
                                    }
                                    i10 = i9 + 1;
                                    jArr2 = jArr3;
                                    fArr2 = fArr3;
                                    iArr3 = iArr5;
                                    iArr4 = iArr6;
                                    timeInMillis = j5;
                                }
                            } else {
                                str = Preferences.KEY_GRAPH_TEMP_1;
                                str2 = Preferences.KEY_GRAPH_VOLTAGE;
                                str3 = Preferences.KEY_GRAPH_TEMP_2;
                            }
                            z = false;
                            if (f2 != -1.0f) {
                            }
                            i2 = i;
                        } else {
                            i9 = i10;
                            i = i11;
                        }
                        i11 = i;
                        i10 = i9 + 1;
                        jArr2 = jArr3;
                        fArr2 = fArr3;
                        iArr3 = iArr5;
                        iArr4 = iArr6;
                        timeInMillis = j5;
                    }
                    j = 0;
                    i4 = 0;
                    for (i3 = 0; i3 < 6192; i3++) {
                        j3 = j;
                        j4 = sharedPreferences.getLong(Preferences.KEY_GRAPH_UNIX + i3, -1L);
                        if (j4 > j3) {
                            i4 = i3;
                            j = j4;
                        } else {
                            j = j3;
                        }
                    }
                    j2 = sharedPreferences.getLong(Preferences.KEY_GRAPH_UNIX + i4, -1L);
                    f = sharedPreferences.getFloat(str2 + i4, -1.0f);
                    i5 = sharedPreferences.getInt(str + i4, -1);
                    i6 = sharedPreferences.getInt(str3 + i4, -1);
                    Log.i(TAG, "Graph preferencesToBundle, last unix:" + j2 + ", voltage:" + f + ", temp1: " + i5 + " , temp2:" + i6);
                    i7 = i2 + 1;
                    if (i7 < 6192) {
                        jArr3[i7] = j2;
                        fArr3[i7] = f;
                        iArr5[i7] = i5;
                        iArr6[i7] = i6;
                    }
                    if (i7 > 0) {
                        jArr = new long[i7];
                        fArr = new float[i7];
                        iArr = new int[i7];
                        iArr2 = new int[i7];
                        for (i8 = 0; i8 < i7; i8++) {
                            jArr[i8] = jArr3[i8];
                            fArr[i8] = fArr3[i8];
                            iArr[i8] = iArr5[i8];
                            iArr2[i8] = iArr6[i8];
                        }
                        bundle.putLongArray(Intents.INTENT_GRAPH_UNIX_ARRAY, jArr);
                        bundle.putIntArray(Intents.INTENT_GRAPH_TEMP_1_ARRAY, iArr);
                        bundle.putIntArray(Intents.INTENT_GRAPH_TEMP_2_ARRAY, iArr2);
                        bundle.putFloatArray(Intents.INTENT_GRAPH_VOLTAGE_ARRAY, fArr);
                    }
                    return bundle;
                }
                str = Preferences.KEY_GRAPH_TEMP_1;
                str2 = Preferences.KEY_GRAPH_VOLTAGE;
                str3 = Preferences.KEY_GRAPH_TEMP_2;
                i = i11;
                i2 = i;
                j = 0;
                i4 = 0;
                while (i3 < 6192) {
                    j3 = j;
                    j4 = sharedPreferences.getLong(Preferences.KEY_GRAPH_UNIX + i3, -1L);
                    if (j4 > j3) {
                        i4 = i3;
                        j = j4;
                    } else {
                        j = j3;
                    }
                }
                j2 = sharedPreferences.getLong(Preferences.KEY_GRAPH_UNIX + i4, -1L);
                f = sharedPreferences.getFloat(str2 + i4, -1.0f);
                i5 = sharedPreferences.getInt(str + i4, -1);
                i6 = sharedPreferences.getInt(str3 + i4, -1);
                Log.i(TAG, "Graph preferencesToBundle, last unix:" + j2 + ", voltage:" + f + ", temp1: " + i5 + " , temp2:" + i6);
                i7 = i2 + 1;
                if (i7 < 6192) {
                    jArr3[i7] = j2;
                    fArr3[i7] = f;
                    iArr5[i7] = i5;
                    iArr6[i7] = i6;
                }
                if (i7 > 0) {
                    jArr = new long[i7];
                    fArr = new float[i7];
                    iArr = new int[i7];
                    iArr2 = new int[i7];
                    while (i8 < i7) {
                        jArr[i8] = jArr3[i8];
                        fArr[i8] = fArr3[i8];
                        iArr[i8] = iArr5[i8];
                        iArr2[i8] = iArr6[i8];
                    }
                    bundle.putLongArray(Intents.INTENT_GRAPH_UNIX_ARRAY, jArr);
                    bundle.putIntArray(Intents.INTENT_GRAPH_TEMP_1_ARRAY, iArr);
                    bundle.putIntArray(Intents.INTENT_GRAPH_TEMP_2_ARRAY, iArr2);
                    bundle.putFloatArray(Intents.INTENT_GRAPH_VOLTAGE_ARRAY, fArr);
                }
                return bundle;
            }
        } catch (Exception e) {
            e.printStackTrace();
            Log.e(TAG, "preferencesToBundle, exception: " + e);
            return new Bundle();
        }
    }

    public static void newProtocolGraphToPreferences(SharedPreferences sharedPreferences, long j, float f, int i, int i2) {
        SharedPreferences.Editor editor;
        try {
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            int i3 = 0;
            while (true) {
                String str = Preferences.KEY_GRAPH_UNIX;
                if (i3 >= 6192) {
                    SharedPreferences.Editor editor2 = editorEdit;
                    long j2 = Long.MAX_VALUE;
                    int i4 = 0;
                    int i5 = 0;
                    for (int i6 = 6192; i4 < i6; i6 = 6192) {
                        String str2 = str;
                        SharedPreferences.Editor editor3 = editor2;
                        long j3 = sharedPreferences.getLong(str + i4, -1L);
                        if (j3 < j2) {
                            i5 = i4;
                            j2 = j3;
                        }
                        i4++;
                        str = str2;
                        editor2 = editor3;
                    }
                    Log.i(TAG, "newProtocolGraphToPreferences, change cell:" + i5 + ", unix:" + j + ", voltage:" + f + ", temp1:" + i + ", temp2:" + i2);
                    StringBuilder sb = new StringBuilder();
                    sb.append(str);
                    sb.append(i5);
                    editor = editor2;
                    editor.putLong(sb.toString(), j);
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(Preferences.KEY_GRAPH_VOLTAGE);
                    sb2.append(i5);
                    editor.putFloat(sb2.toString(), f);
                    editor.putInt(Preferences.KEY_GRAPH_TEMP_1 + i5, i);
                    editor.putInt(Preferences.KEY_GRAPH_TEMP_2 + i5, i2);
                    break;
                }
                editor = editorEdit;
                long j4 = sharedPreferences.getLong(Preferences.KEY_GRAPH_UNIX + i3, -1L);
                if (j4 == -1) {
                    Log.i(TAG, "newProtocolGraphToPreferences, unix:" + j + ", voltage:" + f + ", temp1:" + i + ", temp2:" + i2);
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append(Preferences.KEY_GRAPH_UNIX);
                    sb3.append(i3);
                    editor.putLong(sb3.toString(), j);
                    StringBuilder sb4 = new StringBuilder();
                    sb4.append(Preferences.KEY_GRAPH_VOLTAGE);
                    sb4.append(i3);
                    editor.putFloat(sb4.toString(), f);
                    editor.putInt(Preferences.KEY_GRAPH_TEMP_1 + i3, i);
                    editor.putInt(Preferences.KEY_GRAPH_TEMP_2 + i3, i2);
                    break;
                }
                if (j4 == j) {
                    float f2 = sharedPreferences.getFloat(Preferences.KEY_GRAPH_VOLTAGE + i3, -1.0f);
                    int i7 = sharedPreferences.getInt(Preferences.KEY_GRAPH_TEMP_1 + i3, -1);
                    int i8 = sharedPreferences.getInt(Preferences.KEY_GRAPH_TEMP_2 + i3, -1);
                    if (f2 == f || i7 == i || i8 == i2) {
                        break;
                        break;
                        break;
                    }
                }
                i3++;
                editorEdit = editor;
            }
            editor.apply();
        } catch (Exception e) {
            e.printStackTrace();
            Log.e(TAG, "newProtocolGraphToPreferences, exception: " + e);
        }
    }

    private void toSwapGraph(int i, int i2) {
        GraphArray[] graphArrayArr = graphArray;
        GraphArray graphArray2 = graphArrayArr[i];
        graphArrayArr[i] = graphArrayArr[i2];
        graphArrayArr[i2] = graphArray2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String timeToString(int i, int i2) {
        if (!Control.is12H) {
            return String.format(getString(R.string.timerTime), Integer.valueOf(i), Integer.valueOf(i2));
        }
        if (i > 12) {
            return String.format(getString(R.string.timerTime), Integer.valueOf(i - 12), Integer.valueOf(i2)) + "pm";
        }
        return String.format(getString(R.string.timerTime), Integer.valueOf(i), Integer.valueOf(i2)) + "am";
    }

    public void onClickClear() {
        SharedPreferences sharedPreferences = sPrefClear;
        if (sharedPreferences != null) {
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            for (int i = 0; i < 6192; i++) {
                editorEdit.putLong(Preferences.KEY_GRAPH_UNIX + i, -1L);
            }
            editorEdit.apply();
            Intent intent = new Intent(Intents.MAIN_BROADCAST_ACTION);
            intent.putExtra(Intents.INTENT_RELOAD_GRAPH, true);
            this.activity.sendBroadcast(intent);
        }
    }

    public void onClickCancel() {
        View viewFindViewById = this.activity.findViewById(R.id.linear_devices);
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility(0);
        }
        FragmentTransaction fragmentTransactionBeginTransaction = getFragmentManager().beginTransaction();
        fragmentTransactionBeginTransaction.setCustomAnimations(R.anim.slide_in_right, R.anim.slide_out_left);
        fragmentTransactionBeginTransaction.remove(this);
        fragmentTransactionBeginTransaction.setTransition(8194);
        fragmentTransactionBeginTransaction.commit();
    }
}

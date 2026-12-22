package com.ddinform.advers;

import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.SharedPreferences;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.animation.DecelerateInterpolator;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.recyclerview.widget.ItemTouchHelper;
import com.ddinform.advers.bluetooth.Devices;
import com.ddinform.advers.bluetooth.Terminal;
import com.ddinform.advers.utils.domain.Preferences;
import com.jasim.circulargradientseekbar.CircularSeekBar;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import java.util.Timer;
import java.util.TimerTask;

/* JADX INFO: loaded from: classes.dex */
public class Slider {
    private static final double ARC_START_DEG = 130.0d;
    private static final double ARC_SWEEP_DEG = 280.0d;
    public static final String SCALE_LABEL_TAG = "scale_label";
    public static final String SCALE_TICKS_TAG = "scale_ticks";
    private static final long SEND_DELAY = 500;
    private static final String TAG = "Slider";
    public static boolean isChange = false;
    public static boolean isPush = false;
    private static int lastAnimatedTarget = -1;
    public static int mProgress;
    public static CircularSeekBar mSeekBarMain;
    public static int[] mValues;
    private static final Property<CircularSeekBar, Integer> seekBarProperty = new Property<CircularSeekBar, Integer>(Integer.class, TypedValues.Custom.S_COLOR) { // from class: com.ddinform.advers.Slider.5
        @Override // android.util.Property
        public Integer get(CircularSeekBar circularSeekBar) {
            return Integer.valueOf(circularSeekBar != null ? circularSeekBar.getProgress() : 0);
        }

        @Override // android.util.Property
        public void set(CircularSeekBar circularSeekBar, Integer num) {
            if (circularSeekBar != null) {
                circularSeekBar.setProgress(num.intValue());
            }
        }
    };
    public static float stepGrade;
    public static int viewGrade;
    Activity activity;
    View btnCentral;
    Devices devices;
    private boolean lastScaleIsPowerMode;
    private boolean lastTicksIsPowerMode;
    RelativeLayout logoMain;
    private Timer mTimer;
    private final TextView mValueName;
    private final TextView mValueText;
    RelativeLayout ringMain;
    private boolean scaleLabelsCreated;
    private boolean scaleTicksCreated;
    private Runnable sendRunnable;
    TextView stageValue;
    private boolean lastBleScaleMode = false;
    private boolean lastBleScaleModeInitialized = false;
    private View scaleTicksView = null;
    private final Handler sendHandler = new Handler(Looper.getMainLooper());
    long lastClickTimePlus = 0;
    long lastClickTimeMinus = 0;
    private boolean areClickListenersSet = false;
    private final Handler plusHandler = new Handler(Looper.getMainLooper());
    private final Runnable plusRunnable = new Runnable() { // from class: com.ddinform.advers.Slider.1
        @Override // java.lang.Runnable
        public void run() {
            if (Slider.this.devices == null || Slider.this.devices.terminal == null || Slider.this.devices.terminal.slider == null) {
                return;
            }
            Log.d(Slider.TAG, "Executing delayed plus with progress: " + Control.isChangeManualProgress);
            Slider.this.devices.terminal.slider.setManualSliderControlPlus(Control.isChangeManualProgress);
        }
    };
    private final Handler minusHandler = new Handler(Looper.getMainLooper());
    private final Runnable minusRunnable = new Runnable() { // from class: com.ddinform.advers.Slider.2
        @Override // java.lang.Runnable
        public void run() {
            if (Slider.this.devices == null || Slider.this.devices.terminal == null || Slider.this.devices.terminal.slider == null) {
                return;
            }
            Log.d(Slider.TAG, "Executing delayed minus with progress: " + Control.isChangeManualProgress);
            Slider.this.devices.terminal.slider.setManualSliderControlMinus(Control.isChangeManualProgress);
        }
    };
    private final Handler airSetpointsHandler = new Handler();
    private final Runnable airSetpointsRunnable = new Runnable() { // from class: com.ddinform.advers.Slider.3
        @Override // java.lang.Runnable
        public void run() {
            Integer numExtractIntFromString;
            if (Control.isPreheater || Slider.this.devices == null || Slider.this.devices.webSocketManager == null || (numExtractIntFromString = Slider.extractIntFromString(Slider.this.mValueText.getText().toString())) == null) {
                return;
            }
            Slider.this.devices.webSocketManager.setAirSetpoints(numExtractIntFromString.intValue());
        }
    };
    boolean showSliderToastOnce = true;

    public Slider(Activity activity, Devices devices) {
        this.lastScaleIsPowerMode = false;
        this.scaleLabelsCreated = false;
        this.scaleTicksCreated = false;
        this.lastTicksIsPowerMode = false;
        this.activity = activity;
        this.devices = devices;
        this.scaleLabelsCreated = false;
        this.scaleTicksCreated = false;
        this.lastScaleIsPowerMode = false;
        this.lastTicksIsPowerMode = false;
        this.mValueText = (TextView) activity.findViewById(R.id.text_value);
        this.mValueName = (TextView) activity.findViewById(R.id.name_value);
        SharedPreferences sharedPreferences = activity.getSharedPreferences("user", 0);
        sharedPreferences.getBoolean(Preferences.KEY_MODEM_DRAGONFLY, false);
        boolean z = sharedPreferences.getBoolean(Preferences.KEY_MODEM_ECO_DEVICE, false);
        sharedPreferences.getBoolean(Preferences.KEY_BLE_DEVICE, false);
        if (z) {
            mSeekBarMain = (CircularSeekBar) activity.findViewById(R.id.seek_bar);
        } else {
            mSeekBarMain = (CircularSeekBar) activity.findViewById(R.id.new_seek_bar);
        }
        this.stageValue = (TextView) activity.findViewById(R.id.stage_value);
        this.btnCentral = activity.findViewById(R.id.btn_central);
        this.ringMain = (RelativeLayout) activity.findViewById(R.id.ringMain);
        this.logoMain = (RelativeLayout) activity.findViewById(R.id.logoMain);
        setupClickListeners();
    }

    public void handler() {
        Timer timer = this.mTimer;
        if (timer != null) {
            timer.cancel();
        }
        Timer timer2 = new Timer();
        this.mTimer = timer2;
        timer2.schedule(new TimerTask() { // from class: com.ddinform.advers.Slider.4
            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
            }
        }, 100L, 100L);
    }

    public static void animateProgression2(int i, int i2) {
        CircularSeekBar circularSeekBar = mSeekBarMain;
        if (circularSeekBar == null || i2 == lastAnimatedTarget) {
            return;
        }
        lastAnimatedTarget = i2;
        ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(circularSeekBar, seekBarProperty, i, i2);
        objectAnimatorOfInt.setDuration(SEND_DELAY);
        objectAnimatorOfInt.setInterpolator(new DecelerateInterpolator());
        objectAnimatorOfInt.start();
        mSeekBarMain.clearAnimation();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x000e  */
    static boolean checkChangeGrage() {
        int i = 10;
        if (!Control.isCurrentTime) {
            if (Control.isSliderTime) {
                i = 9;
            } else if (Control.isCelsius) {
                if (Control.isPreheater) {
                    if (Control.isBinar10) {
                        i = 9;
                    } else {
                        i = Control.isWarmingUp ? 1 : 2;
                    }
                } else {
                    i = (Control.workBy == 3 || Control.stage == 5) ? 3 : 4;
                }
            } else if (Control.isPreheater) {
                if (!Control.isBinar10) {
                    i = Control.isWarmingUp ? 5 : 6;
                }
            } else {
                i = (Control.workBy == 3 || Control.stage == 5) ? 7 : 8;
            }
        }
        if (i != viewGrade) {
            Log.i(TAG, "checkChangeGrage. oldViewGrade:" + viewGrade + ", newViewGrade:" + i);
        }
        return i != viewGrade;
    }

    public void updateScaleLabels() {
        String str;
        final int[] iArr;
        final int i;
        if (!this.activity.getSharedPreferences("user", 0).getBoolean(Preferences.KEY_MODEM_ECO_DEVICE, false) && this.ringMain != null) {
            final boolean z = !Control.isPreheater && (Control.workBy == 3 || Control.stage == 5);
            if (!this.scaleLabelsCreated || z != this.lastScaleIsPowerMode) {
                this.lastScaleIsPowerMode = z;
                this.scaleLabelsCreated = true;
                final ViewGroup viewGroup = (ViewGroup) this.ringMain.getParent();
                if (viewGroup != null) {
                    for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                        if (SCALE_LABEL_TAG.equals(viewGroup.getChildAt(childCount).getTag())) {
                            viewGroup.removeViewAt(childCount);
                        }
                    }
                    viewGroup.setClipChildren(false);
                    viewGroup.setClipToPadding(false);
                    this.ringMain.setClipChildren(false);
                    this.ringMain.setClipToPadding(false);
                    for (ViewGroup viewGroup2 = (ViewGroup) viewGroup.getParent(); viewGroup2 != null; viewGroup2 = (ViewGroup) viewGroup2.getParent()) {
                        viewGroup2.setClipChildren(false);
                        viewGroup2.setClipToPadding(false);
                        if (!(viewGroup2.getParent() instanceof ViewGroup)) {
                            break;
                        }
                    }
                    int i2 = 30;
                    if (z) {
                        i2 = 100;
                        str = "%";
                        i = 10;
                        iArr = new int[]{10, 30, 50, 70, 100};
                    } else {
                        str = "°C";
                        iArr = new int[]{1, 5, 10, 15, 20, 25, 30};
                        i = 1;
                    }
                    final String str2 = str;
                    final int i3 = i2;
                    final Runnable runnable = new Runnable() { // from class: com.ddinform.advers.Slider$$ExternalSyntheticLambda1
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f$0.m295lambda$updateScaleLabels$0$comddinformadversSlider(z, viewGroup, iArr, i, i3, str2);
                        }
                    };
                    final Runnable runnable2 = new Runnable() { // from class: com.ddinform.advers.Slider$$ExternalSyntheticLambda2
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f$0.m296lambda$updateScaleLabels$1$comddinformadversSlider(viewGroup, z, runnable);
                        }
                    };
                    if (this.ringMain.getWidth() > 0 && this.ringMain.getHeight() > 0) {
                        runnable.run();
                    } else {
                        this.ringMain.post(runnable);
                    }
                    this.ringMain.postDelayed(runnable2, SEND_DELAY);
                    this.ringMain.postDelayed(runnable2, 1500L);
                    this.ringMain.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.ddinform.advers.Slider.6
                        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                        public void onGlobalLayout() {
                            if (Slider.this.ringMain.getWidth() <= 0 || Slider.this.ringMain.getHeight() <= 0) {
                                return;
                            }
                            Slider.this.ringMain.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                            runnable2.run();
                        }
                    });
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x010e  */
    /* JADX INFO: renamed from: lambda$updateScaleLabels$0$com-ddinform-advers-Slider, reason: not valid java name */
    /* synthetic */ void m295lambda$updateScaleLabels$0$comddinformadversSlider(boolean z, ViewGroup viewGroup, int[] iArr, int i, int i2, String str) {
        float f;
        float f2;
        Slider slider = this;
        int[] iArr2 = iArr;
        if (z != slider.lastScaleIsPowerMode) {
            return;
        }
        for (int i3 = 0; i3 < viewGroup.getChildCount(); i3++) {
            if (SCALE_LABEL_TAG.equals(viewGroup.getChildAt(i3).getTag())) {
                return;
            }
        }
        int width = slider.ringMain.getWidth();
        int height = slider.ringMain.getHeight();
        if (width == 0 || height == 0) {
            return;
        }
        float f3 = 2.0f;
        float f4 = width / 2.0f;
        float left = slider.ringMain.getLeft() + f4;
        float top = slider.ringMain.getTop() + (height / 2.0f);
        float f5 = slider.activity.getResources().getDisplayMetrics().density;
        float f6 = f4 + (f5 * 10.0f);
        int i4 = (slider.activity.getResources().getConfiguration().uiMode & 48) == 32 ? -1140850689 : -7434605;
        int length = iArr2.length;
        int i5 = 0;
        while (i5 < length) {
            int i6 = iArr2[i5];
            float f7 = f3;
            int i7 = i4;
            float f8 = f6;
            double radians = Math.toRadians(((((double) (i6 - i)) / ((double) (i2 - i))) * ARC_SWEEP_DEG) + ARC_START_DEG);
            double d = f8;
            float fCos = ((float) (Math.cos(radians) * d)) + left;
            float fSin = ((float) (Math.sin(radians) * d)) + top;
            TextView textView = new TextView(slider.activity);
            textView.setText(i6 + str);
            textView.setTextSize(2, 10.0f);
            textView.setTextColor(i7);
            textView.setTag(SCALE_LABEL_TAG);
            textView.setTypeface(null, 0);
            textView.setSingleLine(true);
            textView.setMaxLines(1);
            textView.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
            int measuredWidth = textView.getMeasuredWidth();
            int measuredHeight = textView.getMeasuredHeight();
            if (z) {
                f = 0.0f;
            } else {
                if (i6 == 5) {
                    f2 = -6.0f;
                } else if (i6 == 10) {
                    f2 = -4.0f;
                } else {
                    f = 0.0f;
                }
                f = f2 * f5;
            }
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams.leftMargin = (int) ((fCos - (measuredWidth / f7)) + 0.0f);
            layoutParams.topMargin = (int) ((fSin - (measuredHeight / f7)) + f);
            viewGroup.addView(textView, layoutParams);
            i5++;
            slider = this;
            iArr2 = iArr;
            f6 = f8;
            i4 = i7;
            f3 = f7;
        }
    }

    /* JADX INFO: renamed from: lambda$updateScaleLabels$1$com-ddinform-advers-Slider, reason: not valid java name */
    /* synthetic */ void m296lambda$updateScaleLabels$1$comddinformadversSlider(ViewGroup viewGroup, boolean z, Runnable runnable) {
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            if (SCALE_LABEL_TAG.equals(viewGroup.getChildAt(i).getTag())) {
                return;
            }
        }
        if (z == this.lastScaleIsPowerMode) {
            runnable.run();
        }
    }

    public void drawScaleTicks() {
        HashSet hashSet;
        final int i;
        final int i2;
        if (this.activity.getSharedPreferences("user", 0).getBoolean(Preferences.KEY_MODEM_ECO_DEVICE, false) || this.ringMain == null) {
            return;
        }
        final int i3 = 5;
        boolean z = !Control.isPreheater && (Control.workBy == 3 || Control.stage == 5);
        if (this.scaleTicksCreated && z == this.lastTicksIsPowerMode) {
            return;
        }
        this.lastTicksIsPowerMode = z;
        this.scaleTicksCreated = true;
        final ViewGroup viewGroup = (ViewGroup) this.ringMain.getParent();
        if (viewGroup == null) {
            return;
        }
        for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
            if (SCALE_TICKS_TAG.equals(viewGroup.getChildAt(childCount).getTag())) {
                viewGroup.removeViewAt(childCount);
            }
        }
        if (z) {
            hashSet = new HashSet(Arrays.asList(10, 30, 50, 70, 100));
            i = 10;
            i2 = 100;
        } else {
            hashSet = new HashSet(Arrays.asList(1, 5, 10, 15, 20, 25, 30));
            i = 1;
            i3 = 1;
            i2 = 30;
        }
        final HashSet hashSet2 = hashSet;
        this.ringMain.post(new Runnable() { // from class: com.ddinform.advers.Slider$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m290lambda$drawScaleTicks$2$comddinformadversSlider(i, i2, i3, hashSet2, viewGroup);
            }
        });
        this.ringMain.postDelayed(new Runnable() { // from class: com.ddinform.advers.Slider$$ExternalSyntheticLambda5
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m291lambda$drawScaleTicks$3$comddinformadversSlider(viewGroup);
            }
        }, SEND_DELAY);
    }

    /* JADX INFO: renamed from: lambda$drawScaleTicks$2$com-ddinform-advers-Slider, reason: not valid java name */
    /* synthetic */ void m290lambda$drawScaleTicks$2$comddinformadversSlider(final int i, final int i2, final int i3, final Set set, ViewGroup viewGroup) {
        int width = this.ringMain.getWidth();
        int height = this.ringMain.getHeight();
        if (width == 0 || height == 0) {
            return;
        }
        float f = width / 2.0f;
        final float left = this.ringMain.getLeft() + f;
        final float top = this.ringMain.getTop() + (height / 2.0f);
        final float f2 = this.activity.getResources().getDisplayMetrics().density;
        final float f3 = f - (2.0f * f2);
        final boolean z = (this.activity.getResources().getConfiguration().uiMode & 48) == 32;
        View view = new View(this.activity) { // from class: com.ddinform.advers.Slider.7
            @Override // android.view.View
            protected void onDraw(Canvas canvas) {
                int i4;
                super.onDraw(canvas);
                Paint paint = new Paint();
                paint.setAntiAlias(true);
                paint.setStrokeCap(Paint.Cap.ROUND);
                int i5 = i;
                while (true) {
                    int i6 = i2;
                    if (i5 > i6) {
                        return;
                    }
                    int i7 = i;
                    double radians = Math.toRadians(((((double) (i5 - i7)) / ((double) (i6 - i7))) * Slider.ARC_SWEEP_DEG) + Slider.ARC_START_DEG);
                    boolean zContains = set.contains(Integer.valueOf(i5));
                    float f4 = f2 * (zContains ? 10.0f : 5.0f);
                    float f5 = f2 * (zContains ? 2.5f : 1.2f);
                    if (zContains) {
                        i4 = z ? -1426063361 : 1711276032;
                    } else {
                        i4 = z ? 1157627903 : 570425344;
                    }
                    paint.setColor(i4);
                    paint.setStrokeWidth(f5);
                    float f6 = f3;
                    double d = f6 - f4;
                    float fCos = left + ((float) (Math.cos(radians) * d));
                    float fSin = top + ((float) (Math.sin(radians) * d));
                    double d2 = f6;
                    float fCos2 = left + ((float) (Math.cos(radians) * d2));
                    float fSin2 = top + ((float) (Math.sin(radians) * d2));
                    Canvas canvas2 = canvas;
                    canvas2.drawLine(fCos, fSin, fCos2, fSin2, paint);
                    i5 += i3;
                    canvas = canvas2;
                }
            }
        };
        view.setTag(SCALE_TICKS_TAG);
        view.setLayerType(1, null);
        viewGroup.addView(view, 0, new RelativeLayout.LayoutParams(viewGroup.getWidth(), viewGroup.getHeight()));
        this.ringMain.bringToFront();
    }

    /* JADX INFO: renamed from: lambda$drawScaleTicks$3$com-ddinform-advers-Slider, reason: not valid java name */
    /* synthetic */ void m291lambda$drawScaleTicks$3$comddinformadversSlider(ViewGroup viewGroup) {
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            if (SCALE_TICKS_TAG.equals(viewGroup.getChildAt(i).getTag())) {
                return;
            }
        }
        if (this.scaleTicksCreated) {
            this.scaleTicksCreated = false;
            drawScaleTicks();
        }
    }

    public void forceUpdateScaleLabels() {
        ViewGroup viewGroup;
        if (this.activity.getSharedPreferences("user", 0).getBoolean(Preferences.KEY_MODEM_ECO_DEVICE, false)) {
            return;
        }
        this.scaleLabelsCreated = false;
        this.scaleTicksCreated = false;
        RelativeLayout relativeLayout = this.ringMain;
        if (relativeLayout != null && (viewGroup = (ViewGroup) relativeLayout.getParent()) != null) {
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                if (SCALE_LABEL_TAG.equals(childAt.getTag()) || SCALE_TICKS_TAG.equals(childAt.getTag())) {
                    viewGroup.removeViewAt(childCount);
                }
            }
        }
        updateScaleLabels();
        drawScaleTicks();
    }

    public void resetScaleState() {
        this.scaleLabelsCreated = false;
        this.scaleTicksCreated = false;
        this.lastScaleIsPowerMode = false;
        this.lastTicksIsPowerMode = false;
        this.lastBleScaleMode = false;
        this.lastBleScaleModeInitialized = false;
    }

    public void reviewGrade() {
        lastAnimatedTarget = -1;
        SharedPreferences sharedPreferences = this.activity.getSharedPreferences("user", 0);
        boolean z = sharedPreferences.getBoolean(Preferences.KEY_MODEM_DRAGONFLY, false);
        sharedPreferences.getBoolean(Preferences.KEY_MODEM_ECO_DEVICE, false);
        boolean z2 = sharedPreferences.getBoolean(Preferences.KEY_BLE_DEVICE, false);
        if (Control.isCurrentTime) {
            new createGrade(2, 68);
            viewGrade = 10;
        } else if (Control.isSliderTime) {
            new createGrade(2, 68);
            viewGrade = 9;
        } else if (Control.isCelsius) {
            if (Control.isPreheater) {
                if (Control.isBinar10) {
                    new createGrade(20, 90);
                    viewGrade = 9;
                } else if (Control.isWarmingUp) {
                    if (Control.typeDevice == 3) {
                        new createGrade(20, 95);
                    } else {
                        new createGrade(80, 95);
                    }
                    viewGrade = 1;
                } else {
                    new createGrade(20, 95);
                    viewGrade = 2;
                }
            } else if (Control.workBy == 3 || Control.stage == 5) {
                if (z || z2) {
                    new createGrade(10, 100);
                } else {
                    new createGrade(1, 10);
                }
                viewGrade = 3;
            } else {
                new createGrade(1, 30);
                viewGrade = 4;
            }
        } else if (Control.isPreheater) {
            if (Control.isBinar10) {
                new createGrade(70, 194);
                viewGrade = 10;
            } else if (Control.isWarmingUp) {
                if (Control.typeDevice == 3) {
                    new createGrade(175, ItemTouchHelper.Callback.DEFAULT_DRAG_ANIMATION_DURATION);
                } else {
                    new createGrade(70, ItemTouchHelper.Callback.DEFAULT_DRAG_ANIMATION_DURATION);
                }
                viewGrade = 5;
            } else {
                new createGrade(70, ItemTouchHelper.Callback.DEFAULT_DRAG_ANIMATION_DURATION);
                viewGrade = 6;
            }
        } else if (Control.workBy == 3 || Control.stage == 5) {
            if (z || z2) {
                new createGrade(10, 100);
            } else {
                new createGrade(1, 10);
            }
            viewGrade = 7;
        } else {
            new createGrade(35, 85);
            viewGrade = 8;
        }
        if (Control.isCurrentTime || Control.isSliderTime) {
            return;
        }
        if (Control.isPreheater) {
            if (!Control.isWarmingUp) {
                Control.tempDefined = Terminal.valueSetpointPreheater;
                setPosition(Control.tempDefined);
                return;
            } else {
                Control.tempDefined = Terminal.valueSetpointWarming;
                setPosition(Control.tempDefined);
                return;
            }
        }
        if (Control.stage == 5) {
            if (this.activity.getSharedPreferences("user", 0).getBoolean(Preferences.KEY_MODEM_DRAGONFLY, false)) {
                Control.tempDefined = Terminal.valueSetpointPower;
            } else {
                Control.tempDefined = Terminal.valueSetpointVentilation;
            }
            setPosition(Control.tempDefined);
            return;
        }
        if (Control.workBy == 3) {
            Control.tempDefined = Terminal.valueSetpointPower;
            setPosition(Control.tempDefined);
        } else if (Control.workBy == 4) {
            Control.tempDefined = Terminal.valueSetpointAir;
            setPosition(Control.tempDefined);
        } else {
            Control.tempDefined = Terminal.valueSetpointAir;
            setPosition(Control.tempDefined);
        }
    }

    public void createCircularSeekBar() {
        CircularSeekBar circularSeekBar = mSeekBarMain;
        if (circularSeekBar == null) {
            return;
        }
        circularSeekBar.setMax(ItemTouchHelper.Callback.DEFAULT_DRAG_ANIMATION_DURATION);
        mSeekBarMain.setOnTouchListener(new View.OnTouchListener() { // from class: com.ddinform.advers.Slider$$ExternalSyntheticLambda6
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return this.f$0.m289lambda$createCircularSeekBar$5$comddinformadversSlider(view, motionEvent);
            }
        });
        mSeekBarMain.setOnSeekBarChangeListener(new AnonymousClass8());
    }

    /* JADX INFO: renamed from: lambda$createCircularSeekBar$5$com-ddinform-advers-Slider, reason: not valid java name */
    /* synthetic */ boolean m289lambda$createCircularSeekBar$5$comddinformadversSlider(View view, MotionEvent motionEvent) {
        boolean z = this.activity.getSharedPreferences("user", 0).getBoolean(Preferences.KEY_MODEM_ECO_DEVICE, false);
        Log.i(TAG, "IS ECO SLIDER: " + z);
        this.showSliderToastOnce = true;
        Devices devices = this.devices;
        if (devices != null && devices.webSocketManager != null && this.devices.webSocketManager.isTimerOccupyingSlider) {
            this.devices.webSocketManager.pauseAirTimerForSlider();
        }
        Devices devices2 = this.devices;
        if (devices2 != null && devices2.terminal != null && this.devices.terminal.control != null && this.devices.terminal.control.bleTimerManager != null && this.devices.terminal.control.bleTimerManager.isTimerOccupyingSlider) {
            this.devices.terminal.control.bleTimerManager.pauseTimerForSlider();
        }
        if (!z || this.devices.terminal.ecoServer == null || !this.devices.terminal.ecoServer.isCommand) {
            return false;
        }
        this.activity.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.Slider$$ExternalSyntheticLambda7
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m288lambda$createCircularSeekBar$4$comddinformadversSlider();
            }
        });
        return true;
    }

    /* JADX INFO: renamed from: lambda$createCircularSeekBar$4$com-ddinform-advers-Slider, reason: not valid java name */
    /* synthetic */ void m288lambda$createCircularSeekBar$4$comddinformadversSlider() {
        if (this.showSliderToastOnce) {
            Toast.makeText(this.activity, R.string.toast_command_is_sending, 0).show();
            this.showSliderToastOnce = false;
        }
    }

    /* JADX INFO: renamed from: com.ddinform.advers.Slider$8, reason: invalid class name */
    class AnonymousClass8 implements CircularSeekBar.OnCircularSeekBarChangeListener {
        AnonymousClass8() {
        }

        @Override // com.jasim.circulargradientseekbar.CircularSeekBar.OnCircularSeekBarChangeListener
        public void onProgressChanged(CircularSeekBar circularSeekBar, int i, boolean z) {
            Slider.isChange = z;
            if (!z) {
                boolean z2 = (Slider.this.devices == null || Slider.this.devices.webSocketManager == null || Slider.this.devices.terminal == null || Slider.this.devices.terminal.deviceType != 0 || !Slider.this.devices.webSocketManager.isAirTimerShouldBeActive()) ? false : true;
                boolean z3 = (Slider.this.devices == null || Slider.this.devices.webSocketManager == null || !Slider.this.devices.webSocketManager.isTimerOccupyingSlider) ? false : true;
                if (z2 || z3) {
                    return;
                }
            }
            if (Slider.checkChangeGrage()) {
                Slider.this.reviewGrade();
            }
            Slider.this.viewValue(i);
            if (z && Slider.this.devices != null && Slider.this.devices.webSocketManager != null) {
                Slider.this.devices.webSocketManager.pauseAirTimerForSlider();
            }
            if (z && Slider.this.devices != null && Slider.this.devices.terminal != null && Slider.this.devices.terminal.control != null && Slider.this.devices.terminal.control.bleTimerManager != null && Slider.this.devices.terminal.control.bleTimerManager.isTimerOccupyingSlider) {
                Slider.this.devices.terminal.control.bleTimerManager.pauseTimerForSlider();
            }
            if (Slider.isChange) {
                Log.i(Slider.TAG, "CHANGED SLIDER");
            }
            if (Slider.mValues == null || Slider.mValues.length <= i) {
                return;
            }
            Log.i(Slider.TAG, "change slider position: " + Slider.mValues[i] + "[" + i + "]");
        }

        @Override // com.jasim.circulargradientseekbar.CircularSeekBar.OnCircularSeekBarChangeListener
        public void onStopTrackingTouch(CircularSeekBar circularSeekBar) {
            Slider.isChange = true;
            Slider.isPush = false;
            Control.isSliderValueManualChanged = false;
            Control.isSliderChanged = false;
            boolean z = Slider.this.activity.getSharedPreferences("user", 0).getBoolean(Preferences.KEY_MODEM_DRAGONFLY, false);
            if (!z) {
                Control.isSettingsChanged = true;
            }
            if (z) {
                new Handler().postDelayed(new Runnable() { // from class: com.ddinform.advers.Slider$8$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.m298lambda$onStopTrackingTouch$0$comddinformadversSlider$8();
                    }
                }, 1000L);
            }
        }

        /* JADX INFO: renamed from: lambda$onStopTrackingTouch$0$com-ddinform-advers-Slider$8, reason: not valid java name */
        /* synthetic */ void m298lambda$onStopTrackingTouch$0$comddinformadversSlider$8() {
            Integer numExtractIntFromString;
            if (Control.isPreheater || Slider.this.devices == null || Slider.this.devices.webSocketManager == null || (numExtractIntFromString = Slider.extractIntFromString(Slider.this.mValueText.getText().toString())) == null) {
                return;
            }
            Slider.this.devices.webSocketManager.setAirSetpoints(numExtractIntFromString.intValue());
        }

        @Override // com.jasim.circulargradientseekbar.CircularSeekBar.OnCircularSeekBarChangeListener
        public void onStartTrackingTouch(CircularSeekBar circularSeekBar) {
            Control.isSliderChanged = true;
            Slider.isPush = true;
        }
    }

    public static Integer extractIntFromString(String str) {
        if (str == null) {
            return null;
        }
        try {
            String strTrim = str.replaceAll("[^0-9-]", "").trim();
            if (!strTrim.isEmpty()) {
                return Integer.valueOf(Integer.parseInt(strTrim));
            }
        } catch (NumberFormatException unused) {
        }
        return null;
    }

    public void setManualSliderControlPlus(int i) {
        int i2;
        Log.i(TAG, "setManualSliderControlPlus RAW: " + i);
        Integer numExtractIntFromString = extractIntFromString(this.mValueText.getText().toString());
        if (numExtractIntFromString == null) {
            Log.w(TAG, "setManualSliderControlPlus: unable to extract value from text");
            return;
        }
        SharedPreferences sharedPreferences = this.activity.getSharedPreferences("user", 0);
        boolean z = sharedPreferences.getBoolean(Preferences.KEY_MODEM_ECO_DEVICE, false);
        sharedPreferences.getBoolean(Preferences.KEY_BLE_DEVICE, false);
        boolean z2 = sharedPreferences.getBoolean(Preferences.KEY_MODEM_DRAGONFLY, false);
        boolean z3 = true;
        boolean z4 = !Control.isPreheater && (Control.workBy == 3 || Control.stage == 5);
        if (!z4 ? numExtractIntFromString.intValue() >= 30 : numExtractIntFromString.intValue() >= 100) {
            z3 = false;
        }
        int[] iArr = mValues;
        if (iArr == null || iArr.length <= i || i > 201 || !z3) {
            return;
        }
        mProgress = i;
        Log.i(TAG, "setManualSliderControlPlus: " + i);
        if (z4) {
            if (z3) {
                if (z) {
                    mProgress += 20;
                } else {
                    int[] iArr2 = mValues;
                    if (iArr2 == null || (i2 = mProgress) < 0 || i2 >= iArr2.length) {
                        return;
                    }
                    int i3 = (((iArr2[i2] + 5) / 10) * 10) + 10;
                    int i4 = i3 <= 100 ? i3 : 100;
                    for (int i5 = 0; i5 < iArr2.length; i5++) {
                        if (iArr2[i5] >= i4) {
                            mProgress = i5;
                            break;
                        }
                    }
                }
            }
        } else if (z3) {
            mProgress += 7;
        }
        if (mProgress > 200) {
            mProgress = ItemTouchHelper.Callback.DEFAULT_DRAG_ANIMATION_DURATION;
        }
        Control.isChangeManualProgress = mProgress;
        mSeekBarMain.setProgress(Control.isChangeManualProgress);
        viewValue(mProgress);
        Devices devices = this.devices;
        if (devices != null && devices.webSocketManager != null) {
            this.devices.webSocketManager.pauseAirTimerForSlider();
        }
        scheduleSend();
        if (z2) {
            this.airSetpointsHandler.removeCallbacks(this.airSetpointsRunnable);
            this.airSetpointsHandler.postDelayed(this.airSetpointsRunnable, 1000L);
        }
    }

    public void setManualSliderControlMinus(int i) {
        int i2;
        int i3;
        Log.i(TAG, "setManualSliderControlMinus RAW: " + i);
        int[] iArr = mValues;
        if (iArr == null || (i2 = mProgress) < 0 || i2 >= iArr.length) {
            return;
        }
        SharedPreferences sharedPreferences = this.activity.getSharedPreferences("user", 0);
        boolean z = sharedPreferences.getBoolean(Preferences.KEY_MODEM_ECO_DEVICE, false);
        boolean z2 = sharedPreferences.getBoolean(Preferences.KEY_BLE_DEVICE, false);
        boolean z3 = sharedPreferences.getBoolean(Preferences.KEY_MODEM_DRAGONFLY, false);
        boolean z4 = true;
        boolean z5 = !Control.isPreheater && (Control.workBy == 3 || Control.stage == 5);
        int i4 = z5 ? z ? 20 : 0 : 10;
        if ((z3 || z2) && z5 ? ((mValues[mProgress] + 5) / 10) * 10 <= 10 : mProgress <= i4) {
            z4 = false;
        }
        int[] iArr2 = mValues;
        if ((iArr2 == null || iArr2.length <= i || !z4) && i < 200) {
            return;
        }
        mProgress = i;
        Log.i(TAG, "setManualSliderControlMinus: " + i);
        if (!z5) {
            mProgress -= 7;
        } else if (z) {
            mProgress -= 20;
        } else {
            int[] iArr3 = mValues;
            if (iArr3 == null || (i3 = mProgress) < 0 || i3 >= iArr3.length) {
                return;
            }
            int i5 = (((iArr3[i3] + 5) / 10) * 10) - 10;
            int i6 = i5 >= 10 ? i5 : 10;
            for (int i7 = 0; i7 < iArr3.length; i7++) {
                if (iArr3[i7] >= i6) {
                    mProgress = i7;
                    break;
                }
            }
        }
        if (mProgress < 0) {
            mProgress = 0;
        }
        Control.isChangeManualProgress = mProgress;
        mSeekBarMain.setProgress(Control.isChangeManualProgress);
        viewValue(mProgress);
        Devices devices = this.devices;
        if (devices != null && devices.webSocketManager != null) {
            this.devices.webSocketManager.pauseAirTimerForSlider();
        }
        scheduleSend();
        if (z3) {
            this.airSetpointsHandler.removeCallbacks(this.airSetpointsRunnable);
            this.airSetpointsHandler.postDelayed(this.airSetpointsRunnable, 1000L);
        }
    }

    private void scheduleSend() {
        Runnable runnable = this.sendRunnable;
        if (runnable != null) {
            this.sendHandler.removeCallbacks(runnable);
        }
        Runnable runnable2 = new Runnable() { // from class: com.ddinform.advers.Slider$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m292lambda$scheduleSend$6$comddinformadversSlider();
            }
        };
        this.sendRunnable = runnable2;
        this.sendHandler.postDelayed(runnable2, SEND_DELAY);
    }

    /* JADX INFO: renamed from: lambda$scheduleSend$6$com-ddinform-advers-Slider, reason: not valid java name */
    /* synthetic */ void m292lambda$scheduleSend$6$comddinformadversSlider() {
        int i;
        Devices devices;
        Integer numExtractIntFromString;
        int[] iArr = mValues;
        if (iArr == null || (i = mProgress) < 0 || i >= iArr.length) {
            Log.w(TAG, "scheduleSend: mValues is null or mProgress out of bounds");
            return;
        }
        Log.i(TAG, "Sending final value after delay: progress=" + mProgress + ", value=" + mValues[mProgress]);
        setPosition();
        if (!this.activity.getSharedPreferences("user", 0).getBoolean(Preferences.KEY_MODEM_DRAGONFLY, false) || Control.isPreheater || (devices = this.devices) == null || devices.webSocketManager == null || (numExtractIntFromString = extractIntFromString(this.mValueText.getText().toString())) == null) {
            return;
        }
        this.devices.webSocketManager.setAirSetpoints(numExtractIntFromString.intValue());
    }

    /* JADX WARN: Code duplicated, block: B:79:0x01ac  */
    public void viewValue(int i) {
        int[] iArr;
        String string;
        int i2;
        int i3;
        Devices devices;
        Devices devices2;
        Devices devices3;
        StringBuilder sb = new StringBuilder("viewValue: progress=");
        sb.append(i);
        sb.append(" wsTimerOccupying=");
        Devices devices4 = this.devices;
        Object objValueOf = "n/a";
        sb.append((devices4 == null || devices4.webSocketManager == null) ? "n/a" : Boolean.valueOf(this.devices.webSocketManager.isTimerOccupyingSlider));
        sb.append(" bleTimerOccupying=");
        Devices devices5 = this.devices;
        if (devices5 != null && devices5.terminal != null && this.devices.terminal.control != null && this.devices.terminal.control.bleTimerManager != null) {
            objValueOf = Boolean.valueOf(this.devices.terminal.control.bleTimerManager.isTimerOccupyingSlider);
        }
        sb.append(objValueOf);
        Log.w("SLIDER", sb.toString());
        Devices devices6 = this.devices;
        if (devices6 == null || devices6.webSocketManager == null || !this.devices.webSocketManager.isTimerOccupyingSlider) {
            Devices devices7 = this.devices;
            if (devices7 == null || devices7.terminal == null || this.devices.terminal.control == null || this.devices.terminal.control.bleTimerManager == null || !this.devices.terminal.control.bleTimerManager.isTimerOccupyingSlider) {
                int i4 = 0;
                SharedPreferences sharedPreferences = this.activity.getSharedPreferences("user", 0);
                final boolean z = sharedPreferences.getBoolean(Preferences.KEY_MODEM_ECO_DEVICE, false);
                final boolean z2 = sharedPreferences.getBoolean(Preferences.KEY_BLE_DEVICE, false);
                boolean z3 = sharedPreferences.getBoolean(Preferences.KEY_MODEM_DRAGONFLY, false);
                if ((!z3 || (devices3 = this.devices) == null || devices3.webSocketManager == null || !this.devices.webSocketManager.isWaitingForServerResponse) && (iArr = mValues) != null && iArr.length > i) {
                    mProgress = i;
                    Control.isChangeManualProgress = i;
                    int i5 = iArr[i];
                    Log.i(TAG, "view slider text: " + i5 + "[" + i + "]");
                    if (!z3 && checkChangeGrage()) {
                        reviewGrade();
                    }
                    boolean z4 = true;
                    if (Control.isCurrentTime) {
                        if (Control.isLeftTime) {
                            int i6 = Control.workTime - Control.workTimeCurrent;
                            if (i6 < 0) {
                                i6 = 0;
                            }
                            int i7 = i6 / 60;
                            int i8 = i6 % 60;
                            if (Control.workTime < 65535) {
                                this.mValueText.setText(String.format(this.activity.getString(R.string.timerTime), Integer.valueOf(i7), Integer.valueOf(i8)));
                            } else {
                                this.mValueText.setText("∞");
                            }
                            this.mValueName.setText(this.activity.getString(R.string.leftOperatingTime));
                            if (Control.workTime > 0) {
                                int i9 = (i6 * ItemTouchHelper.Callback.DEFAULT_DRAG_ANIMATION_DURATION) / Control.workTime;
                                i4 = i9 >= 0 ? i9 : 0;
                                if (i4 > 200) {
                                    i4 = 200;
                                }
                            }
                        } else {
                            this.mValueText.setText(String.format(this.activity.getString(R.string.timerTime), Integer.valueOf(Control.workTimeCurrent / 60), Integer.valueOf(Control.workTimeCurrent % 60)));
                            this.mValueName.setText(this.activity.getString(R.string.currentOperatingTime));
                            if (Control.workTime > 0) {
                                int i10 = (Control.workTimeCurrent * ItemTouchHelper.Callback.DEFAULT_DRAG_ANIMATION_DURATION) / Control.workTime;
                                i4 = i10 >= 0 ? i10 : 0;
                                if (i4 > 200) {
                                    i4 = 200;
                                }
                            }
                        }
                        CircularSeekBar circularSeekBar = mSeekBarMain;
                        if (circularSeekBar != null) {
                            circularSeekBar.setProgress(i4);
                        }
                        mProgress = i4;
                        return;
                    }
                    if (Control.isSliderTime) {
                        if (this.activity.getSharedPreferences("user", 0).getBoolean(Preferences.KEY_MODEM_ECO_DEVICE, false) && !isChange && Control.workTime > 0 && Control.workTime < 65535) {
                            i2 = Control.workTime / 60;
                            i3 = Control.workTime % 60;
                        } else if (i5 < 24) {
                            int i11 = i5 * 5;
                            i2 = i11 / 60;
                            i3 = i11 % 60;
                        } else if (i5 < 68) {
                            int i12 = i5 - 20;
                            i2 = i12 / 2;
                            i3 = (i12 % 2) * 30;
                        } else {
                            i2 = 23;
                            i3 = 55;
                        }
                        if (z3 || z2) {
                            boolean z5 = (!z2 || (devices2 = this.devices) == null || devices2.terminal == null || this.devices.terminal.control == null || this.devices.terminal.control.bleTimerManager == null || (!this.devices.terminal.control.bleTimerManager.isTimerVisible && !this.devices.terminal.control.bleTimerManager.isTimerOccupyingSlider)) ? false : true;
                            if (!z3 || (devices = this.devices) == null || devices.webSocketManager == null || (!this.devices.webSocketManager.isTimerOccupyingSlider && !this.devices.webSocketManager.isLiquidTimerVisible)) {
                                z4 = false;
                            }
                            if (z5 || z4) {
                                return;
                            }
                            RelativeLayout relativeLayout = this.ringMain;
                            if (relativeLayout != null && relativeLayout.getVisibility() != 8) {
                                this.ringMain.setVisibility(8);
                            }
                            RelativeLayout relativeLayout2 = this.logoMain;
                            if (relativeLayout2 != null && relativeLayout2.getVisibility() != 0) {
                                this.logoMain.setVisibility(0);
                            }
                            CircularSeekBar circularSeekBar2 = mSeekBarMain;
                            if (circularSeekBar2 != null && circularSeekBar2.getVisibility() != 8) {
                                mSeekBarMain.setVisibility(8);
                            }
                            View view = this.btnCentral;
                            if (view != null && view.getVisibility() != 8) {
                                this.btnCentral.setVisibility(8);
                            }
                            TextView textView = this.mValueText;
                            if (textView != null && textView.getVisibility() != 8) {
                                this.mValueText.setVisibility(8);
                            }
                            TextView textView2 = this.mValueName;
                            if (textView2 != null && textView2.getVisibility() != 8) {
                                this.mValueName.setVisibility(8);
                            }
                            TextView textView3 = this.stageValue;
                            if (textView3 == null || textView3.getVisibility() == 8) {
                                return;
                            }
                            this.stageValue.setVisibility(8);
                            return;
                        }
                        if (z) {
                            RelativeLayout relativeLayout3 = this.ringMain;
                            if (relativeLayout3 != null && relativeLayout3.getVisibility() != 0) {
                                this.ringMain.setVisibility(0);
                            }
                            RelativeLayout relativeLayout4 = this.logoMain;
                            if (relativeLayout4 != null && relativeLayout4.getVisibility() != 8) {
                                this.logoMain.setVisibility(8);
                            }
                            CircularSeekBar circularSeekBar3 = mSeekBarMain;
                            if (circularSeekBar3 != null && circularSeekBar3.getVisibility() != 0) {
                                mSeekBarMain.setVisibility(0);
                            }
                            View view2 = this.btnCentral;
                            if (view2 != null && view2.getVisibility() != 0) {
                                this.btnCentral.setVisibility(0);
                            }
                            TextView textView4 = this.mValueText;
                            if (textView4 != null && textView4.getVisibility() != 0) {
                                this.mValueText.setVisibility(0);
                            }
                            TextView textView5 = this.mValueName;
                            if (textView5 != null && textView5.getVisibility() != 0) {
                                this.mValueName.setVisibility(0);
                            }
                            TextView textView6 = this.stageValue;
                            if (textView6 != null && textView6.getVisibility() != 0) {
                                this.stageValue.setVisibility(0);
                            }
                            if (Control.workTime < 65535) {
                                TextView textView7 = this.mValueText;
                                if (textView7 != null) {
                                    textView7.setText(String.format(this.activity.getString(R.string.timerTime), Integer.valueOf(i2), Integer.valueOf(i3)));
                                }
                                TextView textView8 = this.mValueName;
                                if (textView8 != null) {
                                    textView8.setText(this.activity.getString(R.string.setOperatingTime));
                                    return;
                                }
                                return;
                            }
                            TextView textView9 = this.mValueText;
                            if (textView9 != null) {
                                textView9.setText("");
                            }
                            TextView textView10 = this.mValueName;
                            if (textView10 != null) {
                                textView10.setText(this.activity.getString(R.string.setupWorkUnlimited));
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    if (z3) {
                        Devices devices8 = this.devices;
                        boolean z6 = (devices8 == null || devices8.webSocketManager == null || (!this.devices.webSocketManager.isTimerOccupyingSlider && !this.devices.webSocketManager.isLiquidTimerVisible)) ? false : true;
                        Devices devices9 = this.devices;
                        if (devices9 != null && devices9.terminal != null && this.devices.terminal.deviceType == 0 && !z6) {
                            LinearLayout linearLayout = (LinearLayout) this.activity.findViewById(R.id.linear_manual_slider_control);
                            RelativeLayout relativeLayout5 = (RelativeLayout) this.activity.findViewById(R.id.layout_manual_slider_control_minus);
                            RelativeLayout relativeLayout6 = (RelativeLayout) this.activity.findViewById(R.id.layout_manual_slider_control_plus);
                            if (linearLayout != null && linearLayout.getVisibility() != 0) {
                                linearLayout.setVisibility(0);
                            }
                            if (relativeLayout5 != null && relativeLayout5.getVisibility() != 0) {
                                relativeLayout5.setVisibility(0);
                            }
                            if (relativeLayout6 != null && relativeLayout6.getVisibility() != 0) {
                                relativeLayout6.setVisibility(0);
                            }
                            if (!isTimerOccupying()) {
                                updateScaleLabels();
                                drawScaleTicks();
                            }
                        }
                    } else {
                        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.ddinform.advers.Slider$$ExternalSyntheticLambda3
                            @Override // java.lang.Runnable
                            public final void run() {
                                this.f$0.m297lambda$viewValue$7$comddinformadversSlider(z2, z);
                            }
                        }, 3000L);
                    }
                    int i13 = 10;
                    if (!Control.isPreheater && (Control.workBy == 3 || Control.stage == 5)) {
                        string = this.activity.getString(R.string.percent);
                        if (z) {
                            i5 *= 10;
                        }
                        if (z3 || z2) {
                            i5 = ((i5 + 5) / 10) * 10;
                            if (i5 < 10) {
                                i5 = 10;
                            }
                            if (i5 > 100) {
                                i5 = 100;
                            }
                        }
                        TextView textView11 = this.mValueName;
                        if (textView11 != null) {
                            textView11.setText(this.activity.getString(R.string.setPower));
                        }
                        if (!isTimerOccupying()) {
                            if (z2) {
                                if (!this.lastBleScaleModeInitialized || true != this.lastBleScaleMode) {
                                    this.lastBleScaleMode = true;
                                    this.lastBleScaleModeInitialized = true;
                                    updateScaleLabels();
                                    drawScaleTicks();
                                }
                            } else {
                                updateScaleLabels();
                                drawScaleTicks();
                            }
                        }
                    } else {
                        if (Control.isCelsius) {
                            string = this.activity.getString(R.string.celsiusTemperature);
                        } else {
                            string = this.activity.getString(R.string.fahrenheitTemperature);
                        }
                        TextView textView12 = this.mValueName;
                        if (textView12 != null) {
                            textView12.setText(this.activity.getString(R.string.setTargetTemperature));
                        }
                        if (!isTimerOccupying()) {
                            if (z2) {
                                if (!this.lastBleScaleModeInitialized || this.lastBleScaleMode) {
                                    this.lastBleScaleMode = false;
                                    this.lastBleScaleModeInitialized = true;
                                    updateScaleLabels();
                                    drawScaleTicks();
                                }
                            } else {
                                updateScaleLabels();
                                drawScaleTicks();
                            }
                        }
                    }
                    if (Control.isPreheater || !(Control.workBy == 3 || Control.stage == 5)) {
                        i13 = i5;
                    } else {
                        int i14 = i5 <= 100 ? i5 : 100;
                        if (i14 >= 10) {
                            i13 = i14;
                        }
                    }
                    TextView textView13 = this.mValueText;
                    if (textView13 != null) {
                        textView13.setText(i13 + string);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: lambda$viewValue$7$com-ddinform-advers-Slider, reason: not valid java name */
    /* synthetic */ void m297lambda$viewValue$7$comddinformadversSlider(boolean z, boolean z2) {
        Devices devices = this.devices;
        if (devices == null || devices.terminal == null || this.devices.terminal.deviceType != 0) {
            return;
        }
        if (z) {
            if (this.devices.terminal.control == null || this.devices.terminal.control.bleTimerManager == null || !(this.devices.terminal.control.bleTimerManager.isTimerVisible || this.devices.terminal.control.bleTimerManager.isTimerOccupyingSlider)) {
                RelativeLayout relativeLayout = this.ringMain;
                if (relativeLayout != null && relativeLayout.getVisibility() != 0) {
                    this.ringMain.setVisibility(0);
                }
                RelativeLayout relativeLayout2 = this.logoMain;
                if (relativeLayout2 != null && relativeLayout2.getVisibility() != 8) {
                    this.logoMain.setVisibility(8);
                }
                LinearLayout linearLayout = (LinearLayout) this.activity.findViewById(R.id.linear_manual_slider_control);
                RelativeLayout relativeLayout3 = (RelativeLayout) this.activity.findViewById(R.id.layout_manual_slider_control_minus);
                RelativeLayout relativeLayout4 = (RelativeLayout) this.activity.findViewById(R.id.layout_manual_slider_control_plus);
                if (linearLayout != null && linearLayout.getVisibility() != 0) {
                    linearLayout.setVisibility(0);
                }
                if (relativeLayout3 != null && relativeLayout3.getVisibility() != 0) {
                    relativeLayout3.setVisibility(0);
                }
                if (relativeLayout4 != null && relativeLayout4.getVisibility() != 0) {
                    relativeLayout4.setVisibility(0);
                }
                CircularSeekBar circularSeekBar = mSeekBarMain;
                if (circularSeekBar != null && circularSeekBar.getVisibility() != 0) {
                    mSeekBarMain.setVisibility(0);
                }
                TextView textView = this.mValueText;
                if (textView != null && textView.getVisibility() != 0) {
                    this.mValueText.setVisibility(0);
                }
                TextView textView2 = this.mValueName;
                if (textView2 == null || textView2.getVisibility() == 0) {
                    return;
                }
                this.mValueName.setVisibility(0);
                return;
            }
            return;
        }
        if (z2) {
            RelativeLayout relativeLayout5 = this.ringMain;
            if (relativeLayout5 != null && relativeLayout5.getVisibility() != 0) {
                this.ringMain.setVisibility(0);
            }
            RelativeLayout relativeLayout6 = this.logoMain;
            if (relativeLayout6 != null && relativeLayout6.getVisibility() != 8) {
                this.logoMain.setVisibility(8);
            }
            CircularSeekBar circularSeekBar2 = mSeekBarMain;
            if (circularSeekBar2 != null && circularSeekBar2.getVisibility() != 0) {
                mSeekBarMain.setVisibility(0);
            }
            View view = this.btnCentral;
            if (view != null && view.getVisibility() != 0) {
                this.btnCentral.setVisibility(0);
            }
            TextView textView3 = this.mValueText;
            if (textView3 != null && textView3.getVisibility() != 0) {
                this.mValueText.setVisibility(0);
            }
            TextView textView4 = this.mValueName;
            if (textView4 != null && textView4.getVisibility() != 0) {
                this.mValueName.setVisibility(0);
            }
            TextView textView5 = this.stageValue;
            if (textView5 == null || textView5.getVisibility() == 0) {
                return;
            }
            this.stageValue.setVisibility(0);
            return;
        }
        RelativeLayout relativeLayout7 = this.ringMain;
        if (relativeLayout7 != null && relativeLayout7.getVisibility() != 8) {
            this.ringMain.setVisibility(8);
        }
        RelativeLayout relativeLayout8 = this.logoMain;
        if (relativeLayout8 != null && relativeLayout8.getVisibility() != 0) {
            this.logoMain.setVisibility(0);
        }
        LinearLayout linearLayout2 = (LinearLayout) this.activity.findViewById(R.id.linear_manual_slider_control);
        RelativeLayout relativeLayout9 = (RelativeLayout) this.activity.findViewById(R.id.layout_manual_slider_control_minus);
        RelativeLayout relativeLayout10 = (RelativeLayout) this.activity.findViewById(R.id.layout_manual_slider_control_plus);
        if (linearLayout2 != null && linearLayout2.getVisibility() != 8) {
            linearLayout2.setVisibility(8);
        }
        if (relativeLayout9 != null && relativeLayout9.getVisibility() != 8) {
            relativeLayout9.setVisibility(8);
        }
        if (relativeLayout10 == null || relativeLayout10.getVisibility() == 8) {
            return;
        }
        relativeLayout10.setVisibility(8);
    }

    private void setupClickListeners() {
        if (this.areClickListenersSet) {
            Log.d(TAG, "Click listeners already set, skipping");
            return;
        }
        RelativeLayout relativeLayout = (RelativeLayout) this.activity.findViewById(R.id.layout_manual_slider_control_plus);
        RelativeLayout relativeLayout2 = (RelativeLayout) this.activity.findViewById(R.id.layout_manual_slider_control_minus);
        if (relativeLayout == null || relativeLayout2 == null) {
            Log.e(TAG, "Manual slider control views not found");
            return;
        }
        final boolean z = this.activity.getSharedPreferences("user", 0).getBoolean(Preferences.KEY_MODEM_DRAGONFLY, false);
        Log.d(TAG, "Setting up click listeners for manual slider control");
        relativeLayout.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.Slider$$ExternalSyntheticLambda8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m293lambda$setupClickListeners$8$comddinformadversSlider(z, view);
            }
        });
        relativeLayout2.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.Slider$$ExternalSyntheticLambda9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m294lambda$setupClickListeners$9$comddinformadversSlider(z, view);
            }
        });
        this.areClickListenersSet = true;
    }

    /* JADX INFO: renamed from: lambda$setupClickListeners$8$com-ddinform-advers-Slider, reason: not valid java name */
    /* synthetic */ void m293lambda$setupClickListeners$8$comddinformadversSlider(boolean z, View view) {
        this.lastClickTimePlus = System.currentTimeMillis();
        int[] iArr = mValues;
        if (iArr == null || iArr.length <= mProgress) {
            return;
        }
        isChange = true;
        isPush = false;
        if (!z) {
            Control.isSettingsChanged = true;
        }
        Control.isSliderValueManualPlus = true;
        Control.isSliderValueManualMinus = false;
        Control.isSliderValueManualChanged = true;
        this.plusHandler.removeCallbacks(this.plusRunnable);
        this.plusHandler.postDelayed(this.plusRunnable, 100L);
        Log.d(TAG, "Plus click scheduled with 100ms delay");
    }

    /* JADX INFO: renamed from: lambda$setupClickListeners$9$com-ddinform-advers-Slider, reason: not valid java name */
    /* synthetic */ void m294lambda$setupClickListeners$9$comddinformadversSlider(boolean z, View view) {
        this.lastClickTimeMinus = System.currentTimeMillis();
        int[] iArr = mValues;
        if (iArr == null || iArr.length <= mProgress) {
            return;
        }
        isChange = true;
        isPush = false;
        if (!z) {
            Control.isSettingsChanged = true;
        }
        Control.isSliderValueManualPlus = false;
        Control.isSliderValueManualMinus = true;
        Control.isSliderValueManualChanged = true;
        this.minusHandler.removeCallbacks(this.minusRunnable);
        this.minusHandler.postDelayed(this.minusRunnable, 100L);
        Log.d(TAG, "Minus click scheduled with 100ms delay");
    }

    public static class createGrade {
        createGrade(int i, int i2) {
            float f = i;
            float f2 = ((i2 - i) + 1) / 201.0f;
            Slider.mValues = new int[201];
            for (int i3 = 0; i3 < 201; i3++) {
                Slider.mValues[i3] = (int) f;
                f += f2;
                float f3 = i2;
                if (f > f3) {
                    f = f3;
                }
            }
        }
    }

    public void setPosition(int i) {
        if (checkChangeGrage()) {
            reviewGrade();
        }
        SharedPreferences sharedPreferences = this.activity.getSharedPreferences("user", 0);
        boolean z = sharedPreferences.getBoolean(Preferences.KEY_MODEM_DRAGONFLY, false);
        boolean z2 = sharedPreferences.getBoolean(Preferences.KEY_BLE_DEVICE, false);
        boolean z3 = !Control.isPreheater && (Control.workBy == 3 || Control.stage == 5);
        if (z2 && z3 && i >= 1 && i <= 10) {
            i *= 10;
            Log.i(TAG, "BLE power normalized: " + i);
        }
        int[] iArr = mValues;
        if (iArr == null || iArr.length <= mProgress) {
            return;
        }
        if ((z2 || z) && z3) {
            int i2 = i < 10 ? 10 : i;
            if (i2 > 100) {
                i2 = 100;
            }
            int iRound = (int) Math.round((((double) (i2 - 10)) * 200.0d) / 90.0d);
            animateProgression2(mProgress, iRound);
            mProgress = iRound;
            Log.i(TAG, "slider power position: " + i + " → progress=" + iRound);
            return;
        }
        if ((z2 || z) && !z3 && !Control.isPreheater) {
            int i3 = i < 1 ? 1 : i;
            if (i3 > 30) {
                i3 = 30;
            }
            int iRound2 = (int) Math.round((((double) (i3 - 1)) * 200.0d) / 29.0d);
            animateProgression2(mProgress, iRound2);
            mProgress = iRound2;
            Log.i(TAG, "slider temp position: " + i + " → progress=" + iRound2);
            return;
        }
        int i4 = mProgress;
        if (iArr[i4] != i) {
            if (iArr[0] == i) {
                Log.i(TAG, "write slider min position: " + i + "[0]");
                animateProgression2(mProgress, 0);
                mProgress = 0;
                return;
            }
            if (iArr[iArr.length - 1] != i) {
                for (int i5 = 0; i5 < 201; i5++) {
                    if (iArr[i5] == i) {
                        Log.i(TAG, "write slider position: " + i + "[" + i5 + "]");
                        animateProgression2(mProgress, i5);
                        mProgress = i5;
                        return;
                    }
                }
                return;
            }
            if (z) {
                if (Terminal.valueSetpointPower == 10) {
                    Log.i(TAG, "write slider DRAGONFLY MIN position: " + i + "[" + (iArr.length - 1) + "]");
                    animateProgression2(mProgress, 0);
                    mProgress = 0;
                    return;
                }
                Log.i(TAG, "write slider max position: " + i + "[" + (iArr.length - 1) + "]");
                animateProgression2(mProgress, iArr.length - 1);
                mProgress = iArr.length - 1;
                return;
            }
            Log.i(TAG, "write slider max position: " + i + "[" + (iArr.length - 1) + "]");
            animateProgression2(mProgress, iArr.length - 1);
            mProgress = iArr.length - 1;
            return;
        }
        viewValue(i4);
    }

    private boolean isTimerOccupying() {
        Devices devices = this.devices;
        return (devices == null || devices.webSocketManager == null || !this.devices.webSocketManager.isTimerOccupyingSlider) ? false : true;
    }

    private int powerToProgress(int i) {
        if (i <= 1) {
            return 0;
        }
        return i >= 10 ? ItemTouchHelper.Callback.DEFAULT_DRAG_ANIMATION_DURATION : (int) Math.round((((double) (i - 1)) * 200.0d) / 9.0d);
    }

    public int progressToPower(int i) {
        if (i <= 0) {
            return 1;
        }
        if (i >= 200) {
            return 10;
        }
        return (int) Math.round(((((double) i) * 9.0d) / 200.0d) + 1.0d);
    }

    private int tempToProgress(int i) {
        if (i <= 1) {
            return 0;
        }
        return i >= 30 ? ItemTouchHelper.Callback.DEFAULT_DRAG_ANIMATION_DURATION : (int) Math.round((((double) (i - 1)) * 200.0d) / 29.0d);
    }

    public int progressToTemp(int i) {
        if (i <= 0) {
            return 1;
        }
        if (i >= 200) {
            return 30;
        }
        return (int) Math.round(((((double) i) * 29.0d) / 200.0d) + 1.0d);
    }

    public void viewDragonflyPowerValue(int i) {
        Devices devices = this.devices;
        if (devices == null || devices.webSocketManager == null || !this.devices.webSocketManager.isTimerOccupyingSlider) {
            int i2 = ((i + 5) / 10) * 10;
            int i3 = i2 >= 10 ? i2 : 10;
            if (i3 > 100) {
                i3 = 100;
            }
            Log.i(TAG, "viewDragonflyPowerValue: server=" + i + " display=" + i3 + "%");
            String string = this.activity.getString(R.string.percent);
            TextView textView = this.mValueName;
            if (textView != null) {
                textView.setText(this.activity.getString(R.string.setPower));
            }
            TextView textView2 = this.mValueText;
            if (textView2 != null) {
                textView2.setText(i3 + string);
            }
            if (isTimerOccupying()) {
                return;
            }
            updateScaleLabels();
            drawScaleTicks();
        }
    }

    public void viewDragonflyTempValue(int i) {
        Devices devices = this.devices;
        if (devices == null || devices.webSocketManager == null || !this.devices.webSocketManager.isTimerOccupyingSlider) {
            int i2 = i >= 1 ? i : 1;
            if (i2 > 30) {
                i2 = 30;
            }
            Log.i(TAG, "viewDragonflyTempValue: server=" + i + " display=" + i2 + "°C");
            String string = this.activity.getString(R.string.celsiusTemperature);
            TextView textView = this.mValueName;
            if (textView != null) {
                textView.setText(this.activity.getString(R.string.setTargetTemperature));
            }
            TextView textView2 = this.mValueText;
            if (textView2 != null) {
                textView2.setText(i2 + string);
            }
            if (isTimerOccupying()) {
                return;
            }
            updateScaleLabels();
            drawScaleTicks();
        }
    }

    public void setDragonflyPowerPosition(int i) {
        int[] iArr = mValues;
        int i2 = 0;
        if (iArr != null) {
            for (int i3 = 0; i3 < iArr.length; i3++) {
                if (iArr[i3] >= i) {
                    i2 = i3;
                    break;
                }
            }
        }
        animateProgression2(mProgress, i2);
        mProgress = i2;
        Log.i(TAG, "setDragonflyPowerPosition: server=" + i + " → progress=" + i2);
    }

    public void setDragonflyTempPosition(int i) {
        int[] iArr = mValues;
        int i2 = 0;
        if (iArr != null) {
            for (int i3 = 0; i3 < iArr.length; i3++) {
                if (iArr[i3] >= i) {
                    i2 = i3;
                    break;
                }
            }
        }
        animateProgression2(mProgress, i2);
        mProgress = i2;
        Log.i(TAG, "setDragonflyTempPosition: temp=" + i + " → progress=" + i2);
    }

    public void setPositionTime(int i, String str) {
        int i2;
        if (isPush) {
            return;
        }
        if (i == 0 || i == 65535) {
            i2 = 68;
        } else if (i < 120) {
            i2 = (i + 2) / 5;
        } else {
            i2 = ((i - 105) / 30) + 24;
        }
        Log.i(TAG, "setPositionTime, " + str + ", time=" + i + " → val=" + i2);
        if (i > 0) {
            setPosition(i2);
        }
    }

    public void setPosition() {
        if (checkChangeGrage()) {
            reviewGrade();
        }
        viewValue(mProgress);
    }
}

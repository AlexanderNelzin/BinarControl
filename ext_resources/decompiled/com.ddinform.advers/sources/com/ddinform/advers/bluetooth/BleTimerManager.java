package com.ddinform.advers.bluetooth;

import android.app.Activity;
import android.content.SharedPreferences;
import android.graphics.Typeface;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import com.ddinform.advers.Control;
import com.ddinform.advers.R;
import com.ddinform.advers.Slider;
import com.ddinform.advers.utils.domain.Preferences;
import com.jasim.circulargradientseekbar.CircularSeekBar;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class BleTimerManager {
    private static final String KEY_STAGE_MODE = "ble_stage_mode";
    private static final String KEY_STAGE_START = "ble_stage_start_unix";
    private static final String PREF_BLE_TIMER = "ble_timer";
    private static final String TAG = "BleTimerManager";
    private final Activity activity;
    private final Devices devices;
    private Runnable tickRunnable;
    private int cachedStageColor = 0;
    private final Handler tickHandler = new Handler(Looper.getMainLooper());
    public volatile boolean isTimerOccupyingSlider = false;
    public volatile boolean isTimerVisible = false;
    public volatile boolean isCleanedUp = false;
    private boolean hasReceivedFirstStage = false;
    private int lastAppliedUITransitionMode = Integer.MIN_VALUE;
    private volatile long stageStartUnix = 0;
    private int currentMode = -1;
    private int previousMode = -1;
    private boolean isUnlimitedMode = false;
    private int operatingTimeMinutes = 30;
    private String cachedTimeText = "";
    private String cachedStageText = "";
    private int cachedTimeColor = 0;
    private boolean isTickerRunning = false;

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isTimerRelevantMode(int i) {
        return i == 3 || i == 11 || i == 5 || i == 12 || i == 4 || i == 13 || i == 14 || i == 10;
    }

    public BleTimerManager(final Activity activity, Devices devices) {
        Log.e("TIMER_BLE", "CONSTRUCTOR called", new Exception("trace"));
        this.activity = activity;
        this.devices = devices;
        loadFromCache();
        loadTimerSettingsFromPrefs();
        activity.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.bluetooth.BleTimerManager$$ExternalSyntheticLambda7
            @Override // java.lang.Runnable
            public final void run() {
                BleTimerManager.lambda$new$0(activity);
            }
        });
    }

    static /* synthetic */ void lambda$new$0(Activity activity) {
        try {
            RelativeLayout relativeLayout = (RelativeLayout) activity.findViewById(R.id.stage_timer_container);
            if (relativeLayout != null) {
                relativeLayout.setVisibility(8);
                relativeLayout.setAlpha(0.0f);
            }
            TextView textView = (TextView) activity.findViewById(R.id.timer_value_text);
            if (textView != null) {
                textView.setText("");
            }
            TextView textView2 = (TextView) activity.findViewById(R.id.timer_status_text);
            if (textView2 != null) {
                textView2.setText("");
            }
            TextView textView3 = (TextView) activity.findViewById(R.id.timer_stage_text);
            if (textView3 != null) {
                textView3.setText("");
            }
            TextView textView4 = (TextView) activity.findViewById(R.id.timer_status_air_text);
            if (textView4 != null) {
                textView4.setVisibility(8);
            }
        } catch (Exception e) {
            Log.e(TAG, "Constructor UI cleanup: " + e.getMessage());
        }
    }

    private boolean isAirHeater() {
        Devices devices = this.devices;
        return (devices == null || devices.terminal == null || this.devices.terminal.deviceType != 0) ? false : true;
    }

    public void onStageChanged(int i) {
        if (this.currentMode == -1 && !this.hasReceivedFirstStage && i != 1) {
            Log.e("TIMER_BLE", "onStageChanged with EMPTY STATE, newMode=" + i, new Exception("who called"));
        }
        Log.w("TIMER_BLE", "onStageChanged: newMode=" + i + " currentMode=" + this.currentMode + " isTimerVisible=" + this.isTimerVisible + " isTimerOccupyingSlider=" + this.isTimerOccupyingSlider + " stageStartUnix=" + this.stageStartUnix + " hasReceivedFirstStage=" + this.hasReceivedFirstStage);
        if (isStageCardInTransitionState()) {
            forceResetTimerByExternalState();
        }
        loadTimerSettings();
        int i2 = this.currentMode;
        if (i == i2 && this.hasReceivedFirstStage) {
            return;
        }
        this.hasReceivedFirstStage = true;
        this.previousMode = i2;
        this.currentMode = i;
        this.tickHandler.removeCallbacksAndMessages(null);
        this.isTickerRunning = false;
        boolean zIsTimerRelevantMode = isTimerRelevantMode(this.previousMode);
        if (!isTimerRelevantMode(i)) {
            stopTicker();
            this.tickHandler.removeCallbacksAndMessages(null);
            this.stageStartUnix = 0L;
            this.isTimerOccupyingSlider = false;
            this.isTimerVisible = false;
            clearCache();
            this.activity.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.bluetooth.BleTimerManager$$ExternalSyntheticLambda3
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m637x4aae21c0();
                }
            });
            this.lastAppliedUITransitionMode = i;
            this.cachedTimeText = "";
            this.cachedStageText = "";
            this.cachedStageColor = 0;
            this.cachedTimeColor = 0;
            Log.d(TAG, "Timer stopped: mode=" + i);
            return;
        }
        if (!zIsTimerRelevantMode) {
            if (this.stageStartUnix <= 0) {
                this.stageStartUnix = System.currentTimeMillis() / 1000;
            }
            saveToCache();
            this.isTimerVisible = true;
            ensureTickerRunning();
            if (this.lastAppliedUITransitionMode != i) {
                this.lastAppliedUITransitionMode = i;
                this.activity.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.bluetooth.BleTimerManager$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.m634xea3faefd();
                    }
                });
            }
            Log.d(TAG, "Timer started: mode=" + i + " stageStart=" + this.stageStartUnix);
            return;
        }
        if (i != 4 || this.previousMode == 4) {
            if (this.stageStartUnix > 0) {
                this.isTimerVisible = true;
                ensureTickerRunning();
                if (this.lastAppliedUITransitionMode != i) {
                    this.lastAppliedUITransitionMode = i;
                    this.activity.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.bluetooth.BleTimerManager$$ExternalSyntheticLambda2
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f$0.m636xd533fb7f();
                        }
                    });
                    return;
                }
                return;
            }
            return;
        }
        this.stageStartUnix = System.currentTimeMillis() / 1000;
        saveToCache();
        this.isTimerVisible = true;
        ensureTickerRunning();
        if (this.lastAppliedUITransitionMode != i) {
            this.lastAppliedUITransitionMode = i;
            this.activity.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.bluetooth.BleTimerManager$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m635x5fb9d53e();
                }
            });
        }
        Log.d(TAG, "Timer reset for STOP: mode=" + i);
    }

    /* JADX INFO: renamed from: lambda$onStageChanged$4$com-ddinform-advers-bluetooth-BleTimerManager, reason: not valid java name */
    /* synthetic */ void m637x4aae21c0() {
        RelativeLayout relativeLayout = (RelativeLayout) this.activity.findViewById(R.id.stage_timer_container);
        if (relativeLayout != null && relativeLayout.getVisibility() != 8) {
            relativeLayout.removeCallbacks(null);
            relativeLayout.clearAnimation();
            relativeLayout.setVisibility(8);
            relativeLayout.setAlpha(0.0f);
        }
        TextView textView = (TextView) this.activity.findViewById(R.id.timer_status_air_text);
        if (textView != null && textView.getVisibility() != 8) {
            textView.setVisibility(8);
        }
        TextView textView2 = (TextView) this.activity.findViewById(R.id.timer_value_text);
        if (textView2 != null) {
            textView2.setText("");
        }
        TextView textView3 = (TextView) this.activity.findViewById(R.id.timer_status_text);
        if (textView3 != null) {
            textView3.setText("");
        }
        TextView textView4 = (TextView) this.activity.findViewById(R.id.timer_stage_text);
        if (textView4 != null) {
            textView4.setText("");
        }
        if (isAirHeater()) {
            restoreSliderValues();
        }
        RelativeLayout relativeLayout2 = (RelativeLayout) this.activity.findViewById(R.id.logoMain);
        if (relativeLayout2 == null || relativeLayout2.getVisibility() == 0) {
            return;
        }
        relativeLayout2.setAlpha(1.0f);
        relativeLayout2.setVisibility(0);
    }

    public void forceStop() {
        Log.e("TIMER_BLE", "forceStop called", new Exception("trace"));
        Log.w("TIMER_BLE", "forceStop: was currentMode=" + this.currentMode + " stageStartUnix=" + this.stageStartUnix);
        stopTicker();
        this.tickHandler.removeCallbacksAndMessages(null);
        this.stageStartUnix = 0L;
        this.isTimerOccupyingSlider = false;
        this.isTimerVisible = false;
        this.hasReceivedFirstStage = true;
        this.previousMode = this.currentMode;
        this.currentMode = -1;
        this.lastAppliedUITransitionMode = Integer.MIN_VALUE;
        clearCache();
        this.cachedTimeText = "";
        this.cachedStageText = "";
        this.cachedStageColor = 0;
        this.cachedTimeColor = 0;
        Log.d(TAG, "forceStop: timer killed, currentMode reset");
    }

    public void forceHideTimer() {
        if (this.isCleanedUp) {
            return;
        }
        this.isCleanedUp = true;
        this.isTimerVisible = false;
        try {
            if (isAirHeater()) {
                restoreSliderValues();
            } else {
                hideLiquidTimer();
                showLogo();
            }
        } catch (Exception e) {
            Log.e(TAG, "forceHideTimer error: " + e.getMessage());
        }
    }

    private void ensureTickerRunning() {
        if (!this.isTickerRunning && this.isTimerVisible) {
            this.isTickerRunning = true;
            Runnable runnable = new Runnable() { // from class: com.ddinform.advers.bluetooth.BleTimerManager.1
                @Override // java.lang.Runnable
                public void run() {
                    if (BleTimerManager.this.isTickerRunning) {
                        BleTimerManager bleTimerManager = BleTimerManager.this;
                        if (bleTimerManager.isTimerRelevantMode(bleTimerManager.currentMode) && BleTimerManager.this.stageStartUnix > 0 && BleTimerManager.this.isTimerVisible) {
                            BleTimerManager.this.m636xd533fb7f();
                            BleTimerManager.this.tickHandler.postDelayed(this, 1000L);
                        }
                    }
                }
            };
            this.tickRunnable = runnable;
            this.tickHandler.postDelayed(runnable, 1000L);
        }
    }

    private void stopTicker() {
        this.isTickerRunning = false;
        Runnable runnable = this.tickRunnable;
        if (runnable != null) {
            this.tickHandler.removeCallbacks(runnable);
        }
        this.tickHandler.removeCallbacksAndMessages(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: tick, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public void m636xd533fb7f() {
        if (this.isTickerRunning && this.isTimerVisible && isTimerRelevantMode(this.currentMode) && this.stageStartUnix > 0) {
            if (isAirHeater()) {
                tickAirHeater();
            } else {
                tickLiquidHeater();
            }
        }
    }

    private void tickAirHeater() {
        String str;
        if (isStageCardInTransitionState()) {
            forceResetTimerByExternalState();
            return;
        }
        if (this.isTimerVisible && isTimerRelevantMode(this.currentMode) && this.stageStartUnix > 0) {
            if (Slider.isPush) {
                this.isTimerOccupyingSlider = false;
                return;
            }
            TextView textView = (TextView) this.activity.findViewById(R.id.text_value);
            TextView textView2 = (TextView) this.activity.findViewById(R.id.name_value);
            TextView textView3 = (TextView) this.activity.findViewById(R.id.stage_value);
            TextView textView4 = (TextView) this.activity.findViewById(R.id.timer_status_air_text);
            if (textView == null || textView2 == null || textView3 == null) {
                return;
            }
            this.isTimerOccupyingSlider = true;
            long elapsedSeconds = getElapsedSeconds() / 60;
            long j = elapsedSeconds / 60;
            long j2 = elapsedSeconds % 60;
            if (j > 0) {
                str = String.format(Locale.getDefault(), "%d:%02d", Long.valueOf(j), Long.valueOf(j2));
            } else {
                str = String.format(Locale.getDefault(), "0:%02d", Long.valueOf(j2));
            }
            String string = this.activity.getString(R.string.dragonfly_timer_in_progress);
            int colorForStage = getColorForStage();
            int textColorForTheme = getTextColorForTheme();
            String stageLabelText = getStageLabelText();
            if (textView4 != null) {
                textView4.setText(string);
                textView4.setTextColor(textColorForTheme);
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) textView4.getLayoutParams();
                if (layoutParams != null) {
                    layoutParams.topMargin = (int) (this.activity.getResources().getDisplayMetrics().density * 25.0f);
                    textView4.setLayoutParams(layoutParams);
                }
            }
            textView.setText(str);
            textView.setTextColor(colorForStage);
            textView.setTypeface(textView.getTypeface(), 1);
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) textView.getLayoutParams();
            if (layoutParams2 != null) {
                layoutParams2.topMargin = 0;
                textView.setLayoutParams(layoutParams2);
            }
            textView3.setText(stageLabelText);
            textView3.setTextColor(colorForStage);
            textView3.setTypeface(textView3.getTypeface(), 1);
            textView3.setTextSize(18.0f);
            RelativeLayout relativeLayout = (RelativeLayout) this.activity.findViewById(R.id.ringMain);
            RelativeLayout relativeLayout2 = (RelativeLayout) this.activity.findViewById(R.id.logoMain);
            if (relativeLayout != null && relativeLayout.getVisibility() != 0) {
                relativeLayout.setVisibility(0);
            }
            if (relativeLayout2 != null && relativeLayout2.getVisibility() != 8) {
                relativeLayout2.setVisibility(8);
            }
            LinearLayout linearLayout = (LinearLayout) this.activity.findViewById(R.id.linear_manual_slider_control);
            if (linearLayout != null && linearLayout.getVisibility() != 0) {
                linearLayout.setVisibility(0);
            }
            CircularSeekBar circularSeekBar = (CircularSeekBar) this.activity.findViewById(R.id.new_seek_bar);
            if (circularSeekBar != null && circularSeekBar.getVisibility() != 0) {
                circularSeekBar.setVisibility(0);
                circularSeekBar.bringToFront();
            }
            if (textView4 != null && textView4.getVisibility() != 0) {
                textView4.setVisibility(0);
            }
            if (textView.getVisibility() != 0) {
                textView.setVisibility(0);
            }
            if (textView2.getVisibility() != 8) {
                textView2.setVisibility(8);
            }
            if (textView3.getVisibility() != 0) {
                textView3.setVisibility(0);
            }
            ensureTickerRunning();
        }
    }

    private void tickLiquidHeater() {
        boolean z;
        int i;
        String string;
        long j;
        String str;
        int i2;
        if (isStageCardInTransitionState()) {
            forceResetTimerByExternalState();
            return;
        }
        if (this.isTimerVisible && isTimerRelevantMode(this.currentMode) && this.stageStartUnix > 0) {
            RelativeLayout relativeLayout = (RelativeLayout) this.activity.findViewById(R.id.logoMain);
            RelativeLayout relativeLayout2 = (RelativeLayout) this.activity.findViewById(R.id.stage_timer_container);
            if (relativeLayout == null || relativeLayout2 == null) {
                return;
            }
            int i3 = Control.workTime;
            if (i3 == 65535) {
                i = 30;
                z = true;
            } else if (i3 > 0) {
                i = i3;
                z = false;
            } else {
                z = this.isUnlimitedMode;
                i = this.operatingTimeMinutes;
            }
            this.isUnlimitedMode = z;
            this.operatingTimeMinutes = i;
            long elapsedSeconds = getElapsedSeconds();
            boolean z2 = z || (i2 = this.currentMode) == 5 || i2 == 10 || i2 == 4;
            if (z2) {
                string = this.activity.getString(R.string.dragonfly_timer_in_progress);
            } else {
                elapsedSeconds = Math.max(0L, (((long) i) * 60) - elapsedSeconds);
                string = this.activity.getString(R.string.dragonfly_timer_remaining);
            }
            if (z2) {
                j = elapsedSeconds / 60;
            } else {
                long j2 = elapsedSeconds / 60;
                j = elapsedSeconds % 60 > 0 ? 1 + j2 : j2;
            }
            long j3 = j / 60;
            long j4 = j % 60;
            if (j3 > 0) {
                str = String.format(Locale.getDefault(), "%d:%02d", Long.valueOf(j3), Long.valueOf(j4));
            } else {
                str = String.format(Locale.getDefault(), "0:%02d", Long.valueOf(j4));
            }
            int textColorForTheme = getTextColorForTheme();
            int colorForStage = getColorForStage();
            int colorForStage2 = getColorForStage();
            String stageLabelText = getStageLabelText();
            TextView textView = (TextView) this.activity.findViewById(R.id.timer_status_text);
            if (textView != null) {
                textView.setText(string);
                textView.setTextColor(textColorForTheme);
            }
            TextView textView2 = (TextView) this.activity.findViewById(R.id.timer_value_text);
            if (textView2 != null) {
                if (!str.equals(this.cachedTimeText)) {
                    textView2.setText(str);
                    this.cachedTimeText = str;
                }
                textView2.setTextColor(colorForStage);
                this.cachedTimeColor = colorForStage;
            }
            TextView textView3 = (TextView) this.activity.findViewById(R.id.timer_hours_text);
            if (textView3 != null) {
                textView3.setVisibility(0);
                textView3.setTextColor(textColorForTheme);
            }
            TextView textView4 = (TextView) this.activity.findViewById(R.id.timer_minutes_text);
            if (textView4 != null) {
                textView4.setVisibility(0);
                textView4.setTextColor(textColorForTheme);
            }
            TextView textView5 = (TextView) this.activity.findViewById(R.id.timer_stage_text);
            if (textView5 != null) {
                textView5.setText(stageLabelText);
                textView5.setTextColor(colorForStage2);
                this.cachedStageText = stageLabelText;
                this.cachedStageColor = colorForStage2;
            }
            if (relativeLayout.getVisibility() != 8) {
                relativeLayout.setVisibility(8);
            }
            if (relativeLayout2.getVisibility() != 0) {
                relativeLayout2.setAlpha(1.0f);
                relativeLayout2.setVisibility(0);
                relativeLayout2.bringToFront();
            }
        }
    }

    private long getElapsedSeconds() {
        if (this.stageStartUnix <= 0) {
            return 0L;
        }
        return Math.max(0L, (System.currentTimeMillis() / 1000) - this.stageStartUnix);
    }

    private String getCacheKey(String str) {
        try {
            return str + "_" + this.activity.getSharedPreferences(Terminal.APP_PREFERENCES, 0).getString(Preferences.KEY_SELECTED_DEVICE, Control.globalSelectedIdDevice);
        } catch (Exception unused) {
            return str;
        }
    }

    private void saveToCache() {
        try {
            this.activity.getSharedPreferences(PREF_BLE_TIMER, 0).edit().putLong(getCacheKey(KEY_STAGE_START), this.stageStartUnix).putInt(getCacheKey(KEY_STAGE_MODE), this.currentMode).apply();
        } catch (Exception e) {
            Log.e(TAG, "saveToCache error: " + e.getMessage());
        }
    }

    private void loadFromCache() {
        try {
            SharedPreferences sharedPreferences = this.activity.getSharedPreferences(PREF_BLE_TIMER, 0);
            long j = sharedPreferences.getLong(getCacheKey(KEY_STAGE_START), 0L);
            int i = sharedPreferences.getInt(getCacheKey(KEY_STAGE_MODE), -1);
            if (j <= 0 || !isTimerRelevantMode(i)) {
                this.stageStartUnix = 0L;
                return;
            }
            this.stageStartUnix = j;
            Log.d(TAG, "Cache loaded (pending): stageStart=" + this.stageStartUnix + " cachedMode=" + i);
        } catch (Exception e) {
            Log.e(TAG, "loadFromCache error: " + e.getMessage());
        }
    }

    private void clearCache() {
        try {
            this.activity.getSharedPreferences(PREF_BLE_TIMER, 0).edit().remove(getCacheKey(KEY_STAGE_START)).remove(getCacheKey(KEY_STAGE_MODE)).apply();
        } catch (Exception e) {
            Log.e(TAG, "clearCache error: " + e.getMessage());
        }
    }

    private void loadTimerSettingsFromPrefs() {
        try {
            SharedPreferences sharedPreferences = this.activity.getSharedPreferences(this.activity.getSharedPreferences(Terminal.APP_PREFERENCES, 0).getString(Preferences.KEY_SELECTED_DEVICE, Control.globalSelectedIdDevice), 0);
            int i = sharedPreferences.getInt(Preferences.KEY_WORK_TIME_UNLIMITED, -1);
            if (i == 1) {
                this.isUnlimitedMode = true;
                this.operatingTimeMinutes = 30;
                Log.d(TAG, "Timer settings from prefs (unlimited flag): unlimited=true");
                return;
            }
            if (i == 0) {
                int i2 = (sharedPreferences.getInt(Preferences.KEY_WORK_TIME_HOURS, 0) * 60) + sharedPreferences.getInt(Preferences.KEY_WORK_TIME_MINUTES, 0);
                if (i2 > 0) {
                    this.isUnlimitedMode = false;
                    this.operatingTimeMinutes = i2;
                    Log.d(TAG, "Timer settings from prefs (h+m): unlimited=false, time=" + i2 + " min");
                    return;
                }
            }
            int i3 = sharedPreferences.getInt("work_time", -1);
            if (i3 == 65535) {
                this.isUnlimitedMode = true;
                this.operatingTimeMinutes = 30;
                Log.d(TAG, "Timer settings from prefs (legacy work_time): unlimited=true");
            } else if (i3 <= 0) {
                this.isUnlimitedMode = false;
                this.operatingTimeMinutes = 30;
                Log.d(TAG, "Timer settings from prefs: no cached value, defaulting to 30 min not-unlimited");
            } else {
                this.isUnlimitedMode = false;
                this.operatingTimeMinutes = i3;
                Log.d(TAG, "Timer settings from prefs (legacy work_time): time=" + i3 + " min");
            }
        } catch (Exception e) {
            Log.e(TAG, "loadTimerSettingsFromPrefs error: " + e.getMessage());
        }
    }

    public void loadTimerSettings() {
        int i = Control.workTime;
        if (i == 65535) {
            this.isUnlimitedMode = true;
            this.operatingTimeMinutes = 30;
        } else if (i > 0) {
            this.isUnlimitedMode = false;
            this.operatingTimeMinutes = i;
        } else {
            loadTimerSettingsFromPrefs();
        }
        Log.d(TAG, "Timer settings: unlimited=" + this.isUnlimitedMode + ", time=" + this.operatingTimeMinutes + " min");
    }

    public void onSettingsChanged() {
        loadTimerSettings();
        Log.d(TAG, "Settings updated: unlimited=" + this.isUnlimitedMode + ", time=" + this.operatingTimeMinutes);
    }

    private void restoreSliderValues() {
        try {
            TextView textView = (TextView) this.activity.findViewById(R.id.timer_status_air_text);
            if (textView != null) {
                textView.setVisibility(8);
            }
            TextView textView2 = (TextView) this.activity.findViewById(R.id.text_value);
            if (textView2 != null) {
                textView2.setTextColor(getTextColorForTheme());
                Typeface typeface = textView2.getTypeface();
                if (typeface != null) {
                    textView2.setTypeface(Typeface.create(typeface, 0));
                } else {
                    textView2.setTypeface(Typeface.DEFAULT);
                }
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) textView2.getLayoutParams();
                if (layoutParams != null) {
                    layoutParams.topMargin = (int) (this.activity.getResources().getDisplayMetrics().density * 30.0f);
                    textView2.setLayoutParams(layoutParams);
                }
            }
            TextView textView3 = (TextView) this.activity.findViewById(R.id.name_value);
            if (textView3 != null) {
                textView3.setVisibility(0);
            }
            TextView textView4 = (TextView) this.activity.findViewById(R.id.stage_value);
            if (textView4 != null) {
                textView4.setTextSize(12.0f);
                Typeface typeface2 = textView4.getTypeface();
                if (typeface2 != null) {
                    textView4.setTypeface(Typeface.create(typeface2, 0));
                } else {
                    textView4.setTypeface(Typeface.DEFAULT);
                }
                textView4.setVisibility(8);
            }
            Devices devices = this.devices;
            if (devices == null || devices.terminal == null || this.devices.terminal.slider == null) {
                return;
            }
            this.devices.terminal.slider.viewValue(Slider.mProgress);
        } catch (Exception e) {
            Log.e(TAG, "restoreSliderValues error: " + e.getMessage());
        }
    }

    private void hideLiquidTimer() {
        RelativeLayout relativeLayout = (RelativeLayout) this.activity.findViewById(R.id.stage_timer_container);
        if (relativeLayout != null) {
            relativeLayout.clearAnimation();
            relativeLayout.setVisibility(8);
            relativeLayout.setAlpha(0.0f);
        }
    }

    private void showLogo() {
        RelativeLayout relativeLayout = (RelativeLayout) this.activity.findViewById(R.id.logoMain);
        if (relativeLayout != null) {
            relativeLayout.setAlpha(1.0f);
            relativeLayout.setVisibility(0);
            relativeLayout.bringToFront();
        }
    }

    private String getStageLabelText() {
        int i = this.currentMode;
        if (i == 3) {
            return this.activity.getString(R.string.dragonfly_modeHeater_work);
        }
        if (i == 4) {
            return this.activity.getString(R.string.dragonfly_modeHeater_stopped);
        }
        if (i == 5) {
            if (isAirHeater()) {
                return this.activity.getString(R.string.dragonfly_modeHeater_ventilation);
            }
            return this.activity.getString(R.string.dragonfly_modeHeater_circulation);
        }
        switch (i) {
            case 10:
                return this.activity.getString(R.string.dragonfly_modeHeater_circulation);
            case 11:
                return this.activity.getString(R.string.dragonfly_modeHeater_wait);
            case 12:
                return this.activity.getString(R.string.dragonfly_modeHeater_work);
            case 13:
                return this.activity.getString(R.string.dragonfly_modeHeater_work);
            case 14:
                return this.activity.getString(R.string.dragonfly_modeHeater_work);
            default:
                return "";
        }
    }

    private int getColorForStage() {
        int i = this.currentMode;
        if (i != 2 && i != 3) {
            if (i != 4) {
                if (i != 5) {
                    switch (i) {
                        case 10:
                            break;
                        case 11:
                            return ContextCompat.getColor(this.activity, R.color.stage_green_color);
                        case 12:
                            break;
                        case 13:
                        case 14:
                            break;
                        default:
                            return getTextColorForTheme();
                    }
                }
                return ContextCompat.getColor(this.activity, R.color.stage_blue_color);
            }
            return ContextCompat.getColor(this.activity, R.color.new_red_error_color);
        }
        return ContextCompat.getColor(this.activity, R.color.stage_orange_color);
    }

    private boolean isDarkTheme() {
        return (this.activity.getResources().getConfiguration().uiMode & 48) == 32;
    }

    private int getTextColorForTheme() {
        if ((this.activity.getResources().getConfiguration().uiMode & 48) == 32) {
            return -1;
        }
        return ViewCompat.MEASURED_STATE_MASK;
    }

    public void onResume() {
        Log.w("TIMER_BLE", "onResume: currentMode=" + this.currentMode + " hasReceivedFirstStage=" + this.hasReceivedFirstStage);
        loadFromCache();
        loadTimerSettings();
        try {
            TextView textView = (TextView) this.activity.findViewById(R.id.text_heater_stage);
            if (textView != null && textView.getText() != null) {
                String strTrim = textView.getText().toString().trim();
                String string = this.activity.getString(R.string.modeHeater_ready);
                String string2 = this.activity.getString(R.string.connect_to_device);
                if (strTrim.equals(string) || strTrim.equals(string2)) {
                    Log.d(TAG, "onResume: stage card shows '" + strTrim + "', skipping timer restore");
                    return;
                }
            }
        } catch (Exception e) {
            Log.w(TAG, "onResume stage card check error: " + e.getMessage());
        }
        if (!isTimerRelevantMode(this.currentMode) || this.stageStartUnix <= 0) {
            return;
        }
        this.isTimerVisible = true;
        ensureTickerRunning();
        if (isActivityAlive()) {
            this.activity.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.bluetooth.BleTimerManager$$ExternalSyntheticLambda8
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m636xd533fb7f();
                }
            });
        }
    }

    public void onPause() {
        Log.w("TIMER_BLE", "onPause: currentMode=" + this.currentMode);
        stopTicker();
    }

    public void onDestroy() {
        Log.w("TIMER_BLE", "onDestroy: currentMode=" + this.currentMode);
        Log.e("TIMER_BLE", "STATE RESET in onDestroy", new Exception("trace"));
        stopTicker();
        this.tickHandler.removeCallbacksAndMessages(null);
        this.hasReceivedFirstStage = false;
        this.isTimerVisible = false;
        this.isTimerOccupyingSlider = false;
        this.lastAppliedUITransitionMode = Integer.MIN_VALUE;
        this.activity.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.bluetooth.BleTimerManager$$ExternalSyntheticLambda5
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m633lambda$onDestroy$5$comddinformadversbluetoothBleTimerManager();
            }
        });
    }

    /* JADX INFO: renamed from: lambda$onDestroy$5$com-ddinform-advers-bluetooth-BleTimerManager, reason: not valid java name */
    /* synthetic */ void m633lambda$onDestroy$5$comddinformadversbluetoothBleTimerManager() {
        try {
            TextView textView = (TextView) this.activity.findViewById(R.id.timer_value_text);
            if (textView != null) {
                textView.setText("");
            }
            TextView textView2 = (TextView) this.activity.findViewById(R.id.timer_status_text);
            if (textView2 != null) {
                textView2.setText("");
            }
            TextView textView3 = (TextView) this.activity.findViewById(R.id.timer_stage_text);
            if (textView3 != null) {
                textView3.setText("");
            }
        } catch (Exception e) {
            Log.e(TAG, "onDestroy UI cleanup: " + e.getMessage());
        }
    }

    public void pauseTimerForSlider() {
        this.isTimerOccupyingSlider = false;
        this.tickHandler.postDelayed(new Runnable() { // from class: com.ddinform.advers.bluetooth.BleTimerManager$$ExternalSyntheticLambda6
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m638x91622eee();
            }
        }, 2000L);
    }

    /* JADX INFO: renamed from: lambda$pauseTimerForSlider$6$com-ddinform-advers-bluetooth-BleTimerManager, reason: not valid java name */
    /* synthetic */ void m638x91622eee() {
        if (!isTimerRelevantMode(this.currentMode) || this.stageStartUnix <= 0) {
            return;
        }
        this.isTimerOccupyingSlider = true;
        m636xd533fb7f();
    }

    private boolean isStageCardInTransitionState() {
        CharSequence text;
        try {
            TextView textView = (TextView) this.activity.findViewById(R.id.text_heater_stage);
            if (textView == null || (text = textView.getText()) == null) {
                return false;
            }
            String strTrim = text.toString().trim();
            if (strTrim.isEmpty()) {
                return false;
            }
            return strTrim.equals(this.activity.getString(R.string.connect_to_device));
        } catch (Exception e) {
            Log.w(TAG, "isStageCardInTransitionState error: " + e.getMessage());
            return false;
        }
    }

    private void forceResetTimerByExternalState() {
        this.activity.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.bluetooth.BleTimerManager$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m632x20e550dc();
            }
        });
    }

    /* JADX INFO: renamed from: lambda$forceResetTimerByExternalState$7$com-ddinform-advers-bluetooth-BleTimerManager, reason: not valid java name */
    /* synthetic */ void m632x20e550dc() {
        try {
            RelativeLayout relativeLayout = (RelativeLayout) this.activity.findViewById(R.id.stage_timer_container);
            if (relativeLayout != null && relativeLayout.getVisibility() != 8) {
                relativeLayout.clearAnimation();
                relativeLayout.setVisibility(8);
                relativeLayout.setAlpha(0.0f);
            }
            TextView textView = (TextView) this.activity.findViewById(R.id.timer_status_air_text);
            if (textView != null && textView.getVisibility() != 8) {
                textView.setVisibility(8);
            }
            RelativeLayout relativeLayout2 = (RelativeLayout) this.activity.findViewById(R.id.logoMain);
            if (relativeLayout2 == null || relativeLayout2.getVisibility() == 0) {
                return;
            }
            relativeLayout2.setAlpha(1.0f);
            relativeLayout2.setVisibility(0);
        } catch (Exception e) {
            Log.e(TAG, "forceResetTimerByExternalState UI error: " + e.getMessage());
        }
    }

    private boolean isActivityAlive() {
        Activity activity = this.activity;
        return (activity == null || activity.isFinishing() || this.activity.isDestroyed()) ? false : true;
    }
}

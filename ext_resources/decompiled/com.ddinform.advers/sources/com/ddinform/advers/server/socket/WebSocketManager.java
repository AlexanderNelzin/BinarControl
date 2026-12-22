package com.ddinform.advers.server.socket;

import android.app.Activity;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Typeface;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.core.content.ContextCompat;
import com.ddinform.advers.Control;
import com.ddinform.advers.R;
import com.ddinform.advers.Slider;
import com.ddinform.advers.bluetooth.Devices;
import com.ddinform.advers.bluetooth.Terminal;
import com.ddinform.advers.server.socket.stages.HeaterStages;
import com.ddinform.advers.utils.domain.Intents;
import com.ddinform.advers.utils.domain.Preferences;
import com.ddinform.advers.utils.network.NetworkUtils;
import com.jasim.circulargradientseekbar.CircularSeekBar;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.Objects;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.WebSocket;
import okhttp3.WebSocketListener;
import okio.ByteString;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class WebSocketManager {
    private static final int MAX_EXECUTE_RETRIES = 50;
    private static final String TAG = "WebSocketManager";
    private static final long TICK_INTERVAL = 1000;
    Activity activity;
    public String airMode;
    Devices devices;
    float socketVoltage;
    String strCommand;
    String strStage;
    int tempIn;
    private Runnable tickRunnable;
    private WebSocket webSocket;
    private final String wsUrl;
    private volatile long sliderShowUntil = 0;
    private long lastStageMessageTime = 0;
    private String lastStageMessageStage = null;
    public volatile boolean isTimerOccupyingSlider = false;
    private volatile long stageStartUnix = 0;
    private volatile String currentStage = null;
    private String previousStage = null;
    public volatile boolean isLiquidTimerVisible = false;
    private volatile boolean hasStage = false;
    private volatile boolean hasTime = false;
    private volatile boolean hasSettings = false;
    private volatile boolean hasSeenWorkingStage = false;
    private volatile boolean isUnlimitedMode = false;
    private volatile int operatingTimeMinutes = 30;
    private volatile String airModeBeforeCirculation = null;
    public volatile boolean isWaitingForServerResponse = false;
    private volatile TimeZone stageTimeZone = null;
    private volatile long sessionElapsedAtSync = 0;
    private volatile long localSyncTimeSeconds = 0;
    private volatile boolean isTickerRunning = false;
    private String cachedTimeText = "";
    private String cachedStatusText = "";
    private String cachedStageText = "";
    private int cachedStageColor = 0;
    private int cachedTimeColor = 0;
    private int cachedStatusColor = 0;
    boolean isModemOnline = false;
    private volatile String pendingCommand = null;
    private final OkHttpClient client = new OkHttpClient();
    private final Handler tickHandler = new Handler(Looper.getMainLooper());

    public WebSocketManager(String str, Activity activity, Devices devices) {
        this.wsUrl = str;
        this.activity = activity;
        this.devices = devices;
        loadTimerSettingsFromCache();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isActivityAlive() {
        Activity activity = this.activity;
        return (activity == null || activity.isFinishing() || this.activity.isDestroyed()) ? false : true;
    }

    private void loadTimerSettingsFromCache() {
        if (isActivityAlive()) {
            try {
                SharedPreferences sharedPreferences = this.activity.getSharedPreferences(this.activity.getSharedPreferences(Terminal.APP_PREFERENCES, 0).getString(Preferences.KEY_SELECTED_DEVICE, Control.globalSelectedIdDevice), 0);
                if (sharedPreferences.getInt(Preferences.KEY_WORK_TIME_UNLIMITED, 0) == 1) {
                    this.isUnlimitedMode = true;
                    this.operatingTimeMinutes = 0;
                } else {
                    int i = (sharedPreferences.getInt(Preferences.KEY_WORK_TIME_HOURS, 0) * 60) + sharedPreferences.getInt(Preferences.KEY_WORK_TIME_MINUTES, 0);
                    if (i <= 0) {
                        i = sharedPreferences.getInt("work_time", 30);
                    }
                    this.isUnlimitedMode = false;
                    this.operatingTimeMinutes = i;
                }
                this.hasSettings = true;
                Log.d(TAG, "Settings loaded: unlimited=" + this.isUnlimitedMode + " minutes=" + this.operatingTimeMinutes);
            } catch (Exception e) {
                Log.e(TAG, "loadTimerSettingsFromCache error: " + e.getMessage());
            }
        }
    }

    private boolean isAirHeater() {
        Devices devices = this.devices;
        return (devices == null || devices.terminal == null || this.devices.terminal.deviceType != 0) ? false : true;
    }

    private boolean isSliderBeingChanged() {
        return Control.isSliderChanged || Control.isSliderTime || System.currentTimeMillis() < this.sliderShowUntil;
    }

    public void requestCurrentState() {
        if (this.webSocket != null) {
            this.isWaitingForServerResponse = true;
            loadTimerSettingsFromCache();
            sendOpenSocketMessageWithFk();
            if (isActivityAlive()) {
                this.activity.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.server.socket.WebSocketManager$$ExternalSyntheticLambda26
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.m838xd961f386();
                    }
                });
            }
            Log.d(TAG, "requestCurrentState: data requested, display blocked until response");
            return;
        }
        Log.d(TAG, "requestCurrentState: ws is null, reconnecting...");
        this.isWaitingForServerResponse = true;
        if (!this.hasSettings) {
            loadTimerSettingsFromCache();
        }
        this.hasStage = false;
        this.hasTime = false;
        connectInternal();
    }

    /* JADX INFO: renamed from: lambda$requestCurrentState$0$com-ddinform-advers-server-socket-WebSocketManager, reason: not valid java name */
    /* synthetic */ void m838xd961f386() {
        if (isActivityAlive()) {
            restartTicker();
            tick();
        }
    }

    public void setUnlimitedMode(boolean z) {
        this.isUnlimitedMode = z;
        this.hasSettings = true;
    }

    public void setOperatingTime(int i) {
        this.operatingTimeMinutes = i;
        this.hasSettings = true;
    }

    private void connectInternal() {
        Log.w("TIMER_WS", "connectInternal called, wsUrl=" + this.wsUrl);
        WebSocket webSocket = this.webSocket;
        if (webSocket != null) {
            try {
                webSocket.close(1000, "Reconnect");
            } catch (Exception e) {
                Log.w(TAG, "Close error: " + e.getMessage());
            }
        }
        this.webSocket = this.client.newWebSocket(new Request.Builder().url(this.wsUrl).build(), new AnonymousClass1());
    }

    /* JADX INFO: renamed from: com.ddinform.advers.server.socket.WebSocketManager$1, reason: invalid class name */
    class AnonymousClass1 extends WebSocketListener {
        @Override // okhttp3.WebSocketListener
        public void onClosed(WebSocket webSocket, int i, String str) {
        }

        @Override // okhttp3.WebSocketListener
        public void onClosing(WebSocket webSocket, int i, String str) {
        }

        @Override // okhttp3.WebSocketListener
        public void onMessage(WebSocket webSocket, ByteString byteString) {
        }

        AnonymousClass1() {
        }

        @Override // okhttp3.WebSocketListener
        public void onOpen(WebSocket webSocket, Response response) {
            Log.d(WebSocketManager.TAG, "WS opened");
            WebSocketManager.this.stageTimeZone = TimeZone.getDefault();
            Handler handler = new Handler(Looper.getMainLooper());
            handler.postDelayed(new Runnable() { // from class: com.ddinform.advers.server.socket.WebSocketManager$1$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m845x4c777537();
                }
            }, 300L);
            handler.postDelayed(new Runnable() { // from class: com.ddinform.advers.server.socket.WebSocketManager$1$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m846x6692f3d6();
                }
            }, 700L);
            handler.postDelayed(new Runnable() { // from class: com.ddinform.advers.server.socket.WebSocketManager$1$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m847x80ae7275();
                }
            }, 500L);
        }

        /* JADX INFO: renamed from: lambda$onOpen$0$com-ddinform-advers-server-socket-WebSocketManager$1, reason: not valid java name */
        /* synthetic */ void m845x4c777537() {
            WebSocketManager.this.sendOpenSocketMessageWithFk();
            WebSocketManager.this.sendTimeZone();
        }

        /* JADX INFO: renamed from: lambda$onOpen$1$com-ddinform-advers-server-socket-WebSocketManager$1, reason: not valid java name */
        /* synthetic */ void m846x6692f3d6() {
            WebSocketManager.this.sendOpenSocketMessageWithFk();
        }

        /* JADX INFO: renamed from: lambda$onOpen$2$com-ddinform-advers-server-socket-WebSocketManager$1, reason: not valid java name */
        /* synthetic */ void m847x80ae7275() {
            try {
                if (WebSocketManager.this.devices == null || WebSocketManager.this.devices.terminal == null || WebSocketManager.this.devices.terminal.dragonflyServer == null) {
                    return;
                }
                Log.d(WebSocketManager.TAG, "onOpen: requesting getSettings via HTTP");
                WebSocketManager.this.devices.terminal.dragonflyServer.getSettings(WebSocketManager.TAG);
            } catch (Exception e) {
                Log.e(WebSocketManager.TAG, "onOpen getSettings error: " + e.getMessage());
            }
        }

        @Override // okhttp3.WebSocketListener
        public void onMessage(WebSocket webSocket, String str) {
            Log.d(WebSocketManager.TAG, "WS msg: " + str);
            if ("{\"Error\": \"Session not found\"}".equals(str)) {
                WebSocketManager.this.resetAllTimerState();
                if (WebSocketManager.this.isActivityAlive()) {
                    WebSocketManager.this.activity.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.server.socket.WebSocketManager$1$$ExternalSyntheticLambda3
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f$0.m844x1e327b2f();
                        }
                    });
                    return;
                }
                return;
            }
            WebSocketManager.this.handleWebSocketMessage(str);
        }

        /* JADX INFO: renamed from: lambda$onMessage$3$com-ddinform-advers-server-socket-WebSocketManager$1, reason: not valid java name */
        /* synthetic */ void m844x1e327b2f() {
            if (WebSocketManager.this.isActivityAlive()) {
                WebSocketManager.this.deleteFinishedSession();
            }
        }

        @Override // okhttp3.WebSocketListener
        public void onFailure(WebSocket webSocket, Throwable th, Response response) {
            StringBuilder sb = new StringBuilder("WS fail: ");
            sb.append(th != null ? th.getMessage() : "null");
            Log.e(WebSocketManager.TAG, sb.toString());
            if (WebSocketManager.this.isActivityAlive() && WebSocketManager.this.devices != null && !NetworkUtils.isInternetAvailable(WebSocketManager.this.activity)) {
                WebSocketManager.this.devices.showOfflineDeviceScreen();
            }
            WebSocketManager.this.reconnect();
        }
    }

    public void connectNewSession() {
        Log.w("TIMER_WS", "connectNewSession called");
        resetAllTimerState();
        loadTimerSettingsFromCache();
        ensureTickerRunning();
        connectInternal();
        Control.isModemConnected = true;
        if (isActivityAlive()) {
            this.activity.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.server.socket.WebSocketManager$$ExternalSyntheticLambda7
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m818x66aed42c();
                }
            });
        }
        Log.d(TAG, "connectNewSession: clean start");
    }

    /* JADX INFO: renamed from: lambda$connectNewSession$1$com-ddinform-advers-server-socket-WebSocketManager, reason: not valid java name */
    /* synthetic */ void m818x66aed42c() {
        if (isActivityAlive() && isAirHeater()) {
            restoreSliderValues();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void reconnect() {
        if (!isActivityAlive()) {
            Log.d(TAG, "reconnect skipped: activity is dead");
        } else {
            new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.ddinform.advers.server.socket.WebSocketManager$$ExternalSyntheticLambda14
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m837xb71001f4();
                }
            }, 5000L);
        }
    }

    /* JADX INFO: renamed from: lambda$reconnect$2$com-ddinform-advers-server-socket-WebSocketManager, reason: not valid java name */
    /* synthetic */ void m837xb71001f4() {
        if (!isActivityAlive()) {
            Log.d(TAG, "reconnect callback skipped: activity is dead");
            return;
        }
        Log.d(TAG, "Reconnecting (timer preserved)...");
        this.hasStage = false;
        this.hasTime = false;
        if (!this.hasSettings) {
            loadTimerSettingsFromCache();
        }
        connectInternal();
        Control.isModemConnected = true;
    }

    public void disconnect() {
        WebSocket webSocket = this.webSocket;
        if (webSocket != null) {
            webSocket.close(1000, "Close");
        }
    }

    public void disconnectAndCleanup() {
        Log.w("TIMER_WS", "disconnectAndCleanup called", new Exception("WHO CALLS"));
        Log.w("TIMER_WS", "disconnectAndCleanup called");
        resetAllTimerState();
        this.isLiquidTimerVisible = false;
        Handler handler = this.tickHandler;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        WebSocket webSocket = this.webSocket;
        if (webSocket != null) {
            try {
                webSocket.close(1000, "Switching device");
            } catch (Exception e) {
                Log.w(TAG, "Close error: " + e.getMessage());
            }
            this.webSocket = null;
        }
        if (isActivityAlive()) {
            this.activity.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.server.socket.WebSocketManager$$ExternalSyntheticLambda3
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m819xc7669b47();
                }
            });
            Log.d(TAG, "WebSocketManager disconnected and cleaned up");
        }
    }

    /* JADX INFO: renamed from: lambda$disconnectAndCleanup$3$com-ddinform-advers-server-socket-WebSocketManager, reason: not valid java name */
    /* synthetic */ void m819xc7669b47() {
        if (isActivityAlive()) {
            try {
                RelativeLayout relativeLayout = (RelativeLayout) this.activity.findViewById(R.id.stage_timer_container);
                if (relativeLayout != null) {
                    relativeLayout.removeCallbacks(null);
                    relativeLayout.clearAnimation();
                    relativeLayout.setVisibility(8);
                    relativeLayout.setAlpha(0.0f);
                }
                TextView textView = (TextView) this.activity.findViewById(R.id.timer_status_air_text);
                if (textView != null) {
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
                TextView textView5 = (TextView) this.activity.findViewById(R.id.timer_hours_text);
                if (textView5 != null) {
                    textView5.setVisibility(8);
                }
                TextView textView6 = (TextView) this.activity.findViewById(R.id.timer_minutes_text);
                if (textView6 != null) {
                    textView6.setVisibility(8);
                }
                RelativeLayout relativeLayout2 = (RelativeLayout) this.activity.findViewById(R.id.ringMain);
                if (relativeLayout2 != null) {
                    if (relativeLayout2.getHandler() != null) {
                        relativeLayout2.getHandler().removeCallbacksAndMessages(null);
                    }
                    relativeLayout2.setVisibility(8);
                    ViewGroup viewGroup = (ViewGroup) relativeLayout2.getParent();
                    if (viewGroup != null) {
                        for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                            Object tag = viewGroup.getChildAt(childCount).getTag();
                            if (Slider.SCALE_LABEL_TAG.equals(tag) || Slider.SCALE_TICKS_TAG.equals(tag)) {
                                viewGroup.removeViewAt(childCount);
                            }
                        }
                    }
                }
                LinearLayout linearLayout = (LinearLayout) this.activity.findViewById(R.id.linear_manual_slider_control);
                if (linearLayout != null) {
                    linearLayout.setVisibility(8);
                }
                Devices devices = this.devices;
                if (devices != null && devices.terminal != null && this.devices.terminal.slider != null) {
                    this.devices.terminal.slider.resetScaleState();
                }
                RelativeLayout relativeLayout3 = (RelativeLayout) this.activity.findViewById(R.id.logoMain);
                if (relativeLayout3 != null) {
                    relativeLayout3.setAlpha(1.0f);
                    relativeLayout3.setVisibility(0);
                }
            } catch (Exception e) {
                Log.e(TAG, "disconnectAndCleanup UI error: " + e.getMessage());
            }
        }
    }

    private void ensureTickerRunning() {
        if (!this.isTickerRunning || this.tickRunnable == null) {
            startTicker();
        }
    }

    private void startTicker() {
        stopTicker();
        this.isTickerRunning = true;
        Runnable runnable = new Runnable() { // from class: com.ddinform.advers.server.socket.WebSocketManager.2
            @Override // java.lang.Runnable
            public void run() {
                if (WebSocketManager.this.isTickerRunning) {
                    if (!WebSocketManager.this.isActivityAlive()) {
                        WebSocketManager.this.isTickerRunning = false;
                        return;
                    }
                    WebSocketManager.this.tick();
                    if (WebSocketManager.this.isTickerRunning) {
                        WebSocketManager.this.tickHandler.postDelayed(this, WebSocketManager.TICK_INTERVAL);
                    }
                }
            }
        };
        this.tickRunnable = runnable;
        this.tickHandler.post(runnable);
    }

    private void stopTicker() {
        this.isTickerRunning = false;
        Runnable runnable = this.tickRunnable;
        if (runnable != null) {
            this.tickHandler.removeCallbacks(runnable);
            this.tickRunnable = null;
        }
    }

    private void restartTicker() {
        stopTicker();
        startTicker();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void tick() {
        if (isActivityAlive()) {
            if (!this.activity.getSharedPreferences("user", 0).getBoolean(Preferences.KEY_MODEM_DRAGONFLY, false)) {
                stopTicker();
                this.activity.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.server.socket.WebSocketManager$$ExternalSyntheticLambda19
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.m843lambda$tick$4$comddinformadversserversocketWebSocketManager();
                    }
                });
            } else if (isAirHeater()) {
                tickAirHeater();
            } else {
                tickLiquidHeater();
            }
        }
    }

    /* JADX INFO: renamed from: lambda$tick$4$com-ddinform-advers-server-socket-WebSocketManager, reason: not valid java name */
    /* synthetic */ void m843lambda$tick$4$comddinformadversserversocketWebSocketManager() {
        RelativeLayout relativeLayout;
        if (isActivityAlive() && (relativeLayout = (RelativeLayout) this.activity.findViewById(R.id.stage_timer_container)) != null) {
            relativeLayout.setVisibility(8);
            relativeLayout.setAlpha(0.0f);
        }
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0067  */
    /* JADX WARN: Code duplicated, block: B:38:0x0069  */
    private void tickAirHeater() {
        boolean z;
        String str;
        LinearLayout.LayoutParams layoutParams;
        LinearLayout.LayoutParams layoutParams2;
        if ((!this.hasStage || !this.hasTime || this.stageStartUnix <= 0 || this.currentStage == null || !isTimerRelevantStage(this.currentStage)) && isStageCardInTransitionState()) {
            forceResetTimerByExternalState();
            return;
        }
        if (Slider.isPush) {
            this.isTimerOccupyingSlider = false;
            return;
        }
        if ("stop".equals(this.currentStage)) {
            long jCurrentTimeMillis = this.stageStartUnix > 0 ? (System.currentTimeMillis() / TICK_INTERVAL) - this.stageStartUnix : Long.MAX_VALUE;
            boolean z2 = jCurrentTimeMillis >= 0 && jCurrentTimeMillis < 1800;
            if (this.hasSeenWorkingStage || z2) {
                z = true;
            } else {
                z = false;
            }
        } else if (this.hasStage && this.currentStage != null && isTimerRelevantStage(this.currentStage)) {
            z = true;
        } else {
            z = false;
        }
        boolean z3 = z && this.hasTime && this.stageStartUnix > 0;
        if (isSliderBeingChanged()) {
            this.isTimerOccupyingSlider = false;
            return;
        }
        if (isActivityAlive()) {
            TextView textView = (TextView) this.activity.findViewById(R.id.text_value);
            TextView textView2 = (TextView) this.activity.findViewById(R.id.name_value);
            TextView textView3 = (TextView) this.activity.findViewById(R.id.stage_value);
            TextView textView4 = (TextView) this.activity.findViewById(R.id.timer_status_air_text);
            if (textView == null || textView2 == null || textView3 == null) {
                return;
            }
            if (!z3) {
                if (!this.hasStage || this.currentStage == null || z || !this.isTimerOccupyingSlider) {
                    return;
                }
                this.isTimerOccupyingSlider = false;
                if (textView4 != null && textView4.getVisibility() != 8) {
                    textView4.setVisibility(8);
                }
                restoreSliderValues();
                Log.d(TAG, "Air timer released, slider restored");
                return;
            }
            if (System.currentTimeMillis() < this.sliderShowUntil) {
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
            int colorForStage2 = getColorForStage();
            if (textView4 != null) {
                if (!string.equals(this.cachedStatusText)) {
                    textView4.setText(string);
                    this.cachedStatusText = string;
                }
                if (textColorForTheme != this.cachedStatusColor) {
                    textView4.setTextColor(textColorForTheme);
                    this.cachedStatusColor = textColorForTheme;
                }
                try {
                    layoutParams2 = (LinearLayout.LayoutParams) textView4.getLayoutParams();
                } catch (ClassCastException unused) {
                    Log.w(TAG, "statusAir has unexpected LayoutParams type");
                    layoutParams2 = null;
                }
                if (layoutParams2 != null) {
                    layoutParams2.topMargin = (int) (this.activity.getResources().getDisplayMetrics().density * 25.0f);
                    textView4.setLayoutParams(layoutParams2);
                }
            }
            if (!str.equals(this.cachedTimeText)) {
                textView.setText(str);
                this.cachedTimeText = str;
            }
            if (colorForStage != this.cachedTimeColor) {
                textView.setTextColor(colorForStage);
                this.cachedTimeColor = colorForStage;
            }
            textView.setTypeface(textView.getTypeface(), 1);
            try {
                layoutParams = (LinearLayout.LayoutParams) textView.getLayoutParams();
            } catch (ClassCastException unused2) {
                Log.w(TAG, "textValue has unexpected LayoutParams type");
                layoutParams = null;
            }
            if (layoutParams != null) {
                layoutParams.topMargin = 0;
                textView.setLayoutParams(layoutParams);
            }
            if (!stageLabelText.equals(this.cachedStageText)) {
                textView3.setText(stageLabelText);
                this.cachedStageText = stageLabelText;
            }
            if (colorForStage2 != this.cachedStageColor) {
                textView3.setTextColor(colorForStage2);
                this.cachedStageColor = colorForStage2;
            }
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
                circularSeekBar.setClickable(true);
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

    private void restoreSliderValues() {
        if (isActivityAlive()) {
            this.activity.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.server.socket.WebSocketManager$$ExternalSyntheticLambda21
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m839xcaccbd57();
                }
            });
        }
    }

    /* JADX INFO: renamed from: lambda$restoreSliderValues$5$com-ddinform-advers-server-socket-WebSocketManager, reason: not valid java name */
    /* synthetic */ void m839xcaccbd57() {
        LinearLayout.LayoutParams layoutParams;
        if (isActivityAlive()) {
            try {
                TextView textView = (TextView) this.activity.findViewById(R.id.timer_status_air_text);
                if (textView != null && textView.getVisibility() != 8) {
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
                    try {
                        layoutParams = (LinearLayout.LayoutParams) textView2.getLayoutParams();
                    } catch (ClassCastException unused) {
                        Log.w(TAG, "textValue has unexpected LayoutParams type");
                        layoutParams = null;
                    }
                    if (layoutParams != null) {
                        layoutParams.topMargin = (int) (this.activity.getResources().getDisplayMetrics().density * 30.0f);
                        textView2.setLayoutParams(layoutParams);
                    }
                }
                TextView textView3 = (TextView) this.activity.findViewById(R.id.name_value);
                if (textView3 != null && textView3.getVisibility() != 0) {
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
                    if (textView4.getVisibility() != 8) {
                        textView4.setVisibility(8);
                    }
                }
                Devices devices = this.devices;
                if (devices == null || devices.terminal == null || this.devices.terminal.slider == null) {
                    return;
                }
                if ("power".equals(this.airMode)) {
                    this.devices.terminal.slider.viewDragonflyPowerValue(Terminal.valueSetpointPower);
                    this.devices.terminal.slider.setDragonflyPowerPosition(Terminal.valueSetpointPower);
                } else {
                    this.devices.terminal.slider.viewDragonflyTempValue(Terminal.valueSetpointAir);
                    this.devices.terminal.slider.setDragonflyTempPosition(Terminal.valueSetpointAir);
                }
                this.devices.terminal.slider.forceUpdateScaleLabels();
            } catch (Exception e) {
                Log.e(TAG, "restoreSliderValues error: " + e.getMessage());
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0080  */
    /* JADX WARN: Code duplicated, block: B:41:0x0082  */
    private void tickLiquidHeater() {
        boolean z;
        if (isActivityAlive()) {
            if ((!this.hasStage || !this.hasTime || this.stageStartUnix <= 0 || this.currentStage == null || !isTimerRelevantStage(this.currentStage)) && isStageCardInTransitionState()) {
                forceResetTimerByExternalState();
                return;
            }
            RelativeLayout relativeLayout = (RelativeLayout) this.activity.findViewById(R.id.logoMain);
            RelativeLayout relativeLayout2 = (RelativeLayout) this.activity.findViewById(R.id.stage_timer_container);
            if (relativeLayout == null || relativeLayout2 == null) {
                return;
            }
            if ("stop".equals(this.currentStage)) {
                long jCurrentTimeMillis = this.stageStartUnix > 0 ? (System.currentTimeMillis() / TICK_INTERVAL) - this.stageStartUnix : Long.MAX_VALUE;
                boolean z2 = jCurrentTimeMillis >= 0 && jCurrentTimeMillis < 1800;
                if (this.hasSeenWorkingStage || z2) {
                    z = true;
                } else {
                    z = false;
                }
            } else if (this.hasStage && this.currentStage != null && isTimerRelevantStage(this.currentStage)) {
                z = true;
            } else {
                z = false;
            }
            boolean z3 = z && this.hasTime && this.stageStartUnix > 0 && this.hasSettings;
            boolean z4 = !(!this.hasStage || this.currentStage == null || z) || (z && !z3);
            if (z && z3) {
                updateTimerContentLiquid();
                if (relativeLayout.getVisibility() != 8) {
                    relativeLayout.clearAnimation();
                    relativeLayout.setVisibility(8);
                    relativeLayout.setAlpha(0.0f);
                }
                if (relativeLayout2.getVisibility() != 0) {
                    relativeLayout2.setAlpha(1.0f);
                    relativeLayout2.setVisibility(0);
                    relativeLayout2.bringToFront();
                    relativeLayout2.setTranslationZ(100.0f);
                }
                this.isLiquidTimerVisible = true;
                ensureTickerRunning();
                return;
            }
            if (z4) {
                if (relativeLayout2.getVisibility() != 8) {
                    relativeLayout2.clearAnimation();
                    relativeLayout2.setVisibility(8);
                    relativeLayout2.setAlpha(0.0f);
                }
                if (relativeLayout.getVisibility() != 0) {
                    relativeLayout.setAlpha(1.0f);
                    relativeLayout.setVisibility(0);
                    relativeLayout.bringToFront();
                    relativeLayout.setTranslationZ(10.0f);
                }
                this.isLiquidTimerVisible = false;
            }
        }
    }

    private void updateTimerContentLiquid() {
        TextView textView;
        String string;
        long j;
        String str;
        if (isActivityAlive() && (textView = (TextView) this.activity.findViewById(R.id.timer_value_text)) != null) {
            long elapsedSeconds = getElapsedSeconds();
            boolean z = this.isUnlimitedMode || HeaterStages.CIRCULATION.equals(this.currentStage) || "stop".equals(this.currentStage);
            if (z) {
                string = this.activity.getString(R.string.dragonfly_timer_in_progress);
            } else {
                elapsedSeconds = Math.max(0L, (((long) this.operatingTimeMinutes) * 60) - elapsedSeconds);
                string = this.activity.getString(R.string.dragonfly_timer_remaining);
            }
            if (z) {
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
            TextView textView2 = (TextView) this.activity.findViewById(R.id.timer_status_text);
            if (textView2 != null) {
                if (!string.equals(this.cachedStatusText)) {
                    textView2.setText(string);
                    this.cachedStatusText = string;
                }
                if (textColorForTheme != this.cachedStatusColor) {
                    textView2.setTextColor(textColorForTheme);
                    this.cachedStatusColor = textColorForTheme;
                }
            }
            if (!str.equals(this.cachedTimeText)) {
                textView.setText(str);
                this.cachedTimeText = str;
            }
            if (colorForStage != this.cachedTimeColor) {
                textView.setTextColor(colorForStage);
                this.cachedTimeColor = colorForStage;
            }
            TextView textView3 = (TextView) this.activity.findViewById(R.id.timer_hours_text);
            TextView textView4 = (TextView) this.activity.findViewById(R.id.timer_minutes_text);
            if (textView3 != null) {
                if (textView3.getVisibility() != 0) {
                    textView3.setVisibility(0);
                }
                textView3.setTextColor(textColorForTheme);
            }
            if (textView4 != null) {
                if (textView4.getVisibility() != 0) {
                    textView4.setVisibility(0);
                }
                textView4.setTextColor(textColorForTheme);
            }
            updateStageLabelLiquid();
        }
    }

    private void updateStageLabelLiquid() {
        TextView textView;
        String string;
        int color;
        if (!isActivityAlive() || (textView = (TextView) this.activity.findViewById(R.id.timer_stage_text)) == null || this.currentStage == null) {
            return;
        }
        String str = this.currentStage;
        str.hashCode();
        switch (str) {
            case "circulation":
                string = this.activity.getString(R.string.dragonfly_modeHeater_circulation);
                color = ContextCompat.getColor(this.activity, R.color.stage_blue_color);
                break;
            case "stop":
                string = this.activity.getString(R.string.dragonfly_modeHeater_stopped);
                color = ContextCompat.getColor(this.activity, R.color.new_red_error_color);
                break;
            case "wait":
                string = this.activity.getString(R.string.dragonfly_modeHeater_wait);
                color = ContextCompat.getColor(this.activity, R.color.stage_green_color);
                break;
            case "work":
                string = this.activity.getString(R.string.dragonfly_modeHeater_work);
                color = ContextCompat.getColor(this.activity, R.color.stage_orange_color);
                break;
            default:
                string = this.currentStage;
                color = getTextColorForTheme();
                break;
        }
        if (!string.equals(this.cachedStageText)) {
            textView.setText(string);
            this.cachedStageText = string;
        }
        if (color != this.cachedStageColor) {
            textView.setTextColor(color);
            this.cachedStageColor = color;
        }
    }

    public void handleWebSocketMessage(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("Response");
            if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.has("Last_activity")) {
                handleLastActivity(jSONObjectOptJSONObject);
            }
            if (jSONObjectOptJSONObject != null) {
                this.strCommand = jSONObjectOptJSONObject.optString("Сommand");
                if (jSONObjectOptJSONObject.has("Stage")) {
                    handleStageMessage(jSONObjectOptJSONObject);
                }
                if (jSONObjectOptJSONObject.has("Stage_time")) {
                    handleStageTimeMessage(jSONObjectOptJSONObject);
                }
                Devices devices = this.devices;
                if (devices != null && devices.terminal != null && this.devices.terminal.deviceType == 0 && jSONObjectOptJSONObject.has("Setpoints")) {
                    handleSetpoints(jSONObjectOptJSONObject);
                }
                if (jSONObjectOptJSONObject.has("State")) {
                    handleStateData(jSONObjectOptJSONObject);
                }
                if (!jSONObjectOptJSONObject.has("Error")) {
                    clearError();
                }
            }
            if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.has("State")) {
                handleNestedState(jSONObjectOptJSONObject);
            }
            if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.has("Error")) {
                handleError(jSONObjectOptJSONObject);
            }
            if (jSONObject.has("Data")) {
                handleData(jSONObject);
            }
        } catch (JSONException e) {
            Log.e(TAG, "JSON parse: " + e.getMessage());
        }
    }

    private void handleStageMessage(final JSONObject jSONObject) {
        final String strOptString = jSONObject.optString("Stage");
        Log.w("TIMER_WS", "handleStageMessage: stage=" + strOptString + " currentStage=" + this.currentStage + " hasSeenWorkingStage=" + this.hasSeenWorkingStage + " isLiquidTimerVisible=" + this.isLiquidTimerVisible + " isTimerOccupyingSlider=" + this.isTimerOccupyingSlider);
        StringBuilder sb = new StringBuilder("Stage: ");
        sb.append(strOptString);
        Log.i(TAG, sb.toString());
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (strOptString != null && strOptString.equals(this.lastStageMessageStage) && jCurrentTimeMillis - this.lastStageMessageTime < 500) {
            Log.d(TAG, "handleStageMessage: debounced duplicate '" + strOptString + "'");
            return;
        }
        this.lastStageMessageTime = jCurrentTimeMillis;
        this.lastStageMessageStage = strOptString;
        this.previousStage = this.currentStage;
        this.currentStage = strOptString;
        this.strStage = strOptString;
        this.hasStage = true;
        if (HeaterStages.WORK.equals(strOptString) || HeaterStages.WAIT.equals(strOptString) || HeaterStages.CIRCULATION.equals(strOptString)) {
            this.hasSeenWorkingStage = true;
        }
        if (HeaterStages.CIRCULATION.equals(strOptString)) {
            String str = this.airMode;
            if (str != null && !"power".equals(str)) {
                this.airModeBeforeCirculation = this.airMode;
                Log.d(TAG, "Saved airMode before circulation: " + this.airModeBeforeCirculation);
            }
            this.airMode = "power";
            Control.workBy = 3;
        }
        if (HeaterStages.CIRCULATION.equals(this.previousStage) && !HeaterStages.CIRCULATION.equals(strOptString) && this.airModeBeforeCirculation != null) {
            String str2 = this.airModeBeforeCirculation;
            this.airMode = str2;
            if ("power".equals(str2)) {
                Control.workBy = 3;
            } else {
                Control.workBy = 4;
            }
            Log.d(TAG, "Restored airMode after circulation: " + this.airMode + " → workBy=" + Control.workBy);
            this.airModeBeforeCirculation = null;
            Devices devices = this.devices;
            if (devices != null && devices.terminal != null && this.devices.terminal.slider != null && isActivityAlive()) {
                this.activity.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.server.socket.WebSocketManager$$ExternalSyntheticLambda15
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.m829x85622d3c();
                    }
                });
            }
        }
        if (!isTimerRelevantStage(strOptString)) {
            this.stageStartUnix = 0L;
            this.hasTime = false;
            this.isTimerOccupyingSlider = false;
            if (isActivityAlive()) {
                this.activity.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.server.socket.WebSocketManager$$ExternalSyntheticLambda16
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.m830xb33ac79b();
                    }
                });
            }
        }
        if (!this.hasSettings) {
            loadTimerSettingsFromCache();
        }
        if (isActivityAlive()) {
            this.activity.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.server.socket.WebSocketManager$$ExternalSyntheticLambda17
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m831xe11361fa();
                }
            });
        }
        if (isActivityAlive()) {
            this.activity.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.server.socket.WebSocketManager$$ExternalSyntheticLambda18
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m832xeebfc59(strOptString, jSONObject);
                }
            });
        }
        Devices devices2 = this.devices;
        if (devices2 == null || devices2.terminal == null || this.devices.terminal.deviceType != 0 || jSONObject.has("Setpoints") || this.airMode == null) {
            return;
        }
        sendBroadcastIfConditionsMet((Objects.equals(strOptString, HeaterStages.CIRCULATION) || "power".equals(this.airMode)) ? 4 : 3);
    }

    /* JADX INFO: renamed from: lambda$handleStageMessage$6$com-ddinform-advers-server-socket-WebSocketManager, reason: not valid java name */
    /* synthetic */ void m829x85622d3c() {
        Devices devices;
        if (!isActivityAlive() || (devices = this.devices) == null || devices.terminal == null || this.devices.terminal.slider == null) {
            return;
        }
        this.devices.terminal.slider.forceUpdateScaleLabels();
    }

    /* JADX INFO: renamed from: lambda$handleStageMessage$7$com-ddinform-advers-server-socket-WebSocketManager, reason: not valid java name */
    /* synthetic */ void m830xb33ac79b() {
        if (isActivityAlive()) {
            if (isAirHeater()) {
                restoreSliderValues();
            } else {
                RelativeLayout relativeLayout = (RelativeLayout) this.activity.findViewById(R.id.stage_timer_container);
                RelativeLayout relativeLayout2 = (RelativeLayout) this.activity.findViewById(R.id.logoMain);
                if (relativeLayout != null && relativeLayout.getVisibility() != 8) {
                    relativeLayout.clearAnimation();
                    relativeLayout.setVisibility(8);
                    relativeLayout.setAlpha(0.0f);
                }
                if (relativeLayout2 != null && relativeLayout2.getVisibility() != 0) {
                    relativeLayout2.setAlpha(1.0f);
                    relativeLayout2.setVisibility(0);
                    relativeLayout2.bringToFront();
                }
            }
            this.cachedTimeText = "";
            this.cachedStatusText = "";
            this.cachedStageText = "";
            this.cachedStageColor = 0;
            this.cachedTimeColor = 0;
            this.cachedStatusColor = 0;
        }
    }

    /* JADX INFO: renamed from: lambda$handleStageMessage$8$com-ddinform-advers-server-socket-WebSocketManager, reason: not valid java name */
    /* synthetic */ void m831xe11361fa() {
        if (isActivityAlive()) {
            restartTicker();
            tick();
        }
    }

    /* JADX INFO: renamed from: lambda$handleStageMessage$9$com-ddinform-advers-server-socket-WebSocketManager, reason: not valid java name */
    /* synthetic */ void m832xeebfc59(String str, JSONObject jSONObject) {
        if (isActivityAlive()) {
            handleStageUIUpdate(str, jSONObject);
        }
    }

    private void handleStageTimeMessage(JSONObject jSONObject) {
        try {
            String string = jSONObject.getString("Stage_time");
            long stageTime = parseStageTime(string);
            Log.i(TAG, "Stage_time: raw='" + string + "' parsed=" + stageTime);
            long jMax = 0;
            if (stageTime > 0) {
                if (this.hasTime && this.stageStartUnix > 0) {
                    String str = this.previousStage;
                    boolean z = false;
                    boolean z2 = str != null && isTimerRelevantStage(str);
                    if (this.currentStage != null && isTimerRelevantStage(this.currentStage)) {
                        z = true;
                    }
                    if (Objects.equals(this.currentStage, this.previousStage)) {
                        Log.d(TAG, "Stage_time ignored: same stage");
                        return;
                    }
                    boolean zEquals = "stop".equals(this.currentStage);
                    if (z2 && z && !zEquals) {
                        Log.d(TAG, "Stage_time ignored: transition " + this.previousStage + " → " + this.currentStage);
                        return;
                    }
                }
                if (!jSONObject.has("Last_activity") || jSONObject.isNull("Last_activity")) {
                    long jCurrentTimeMillis = (System.currentTimeMillis() / TICK_INTERVAL) - stageTime;
                    if (jCurrentTimeMillis >= 0 && jCurrentTimeMillis < 86400) {
                        jMax = jCurrentTimeMillis;
                    }
                } else {
                    long stageTime2 = parseStageTime(jSONObject.getString("Last_activity"));
                    if (stageTime2 > 0) {
                        jMax = Math.max(0L, stageTime2 - stageTime);
                    }
                }
                this.sessionElapsedAtSync = jMax;
                this.localSyncTimeSeconds = System.currentTimeMillis() / TICK_INTERVAL;
                this.stageStartUnix = stageTime;
                this.hasTime = true;
                Log.d(TAG, "Timer sync: serverElapsed=" + jMax + "s");
                if (isActivityAlive()) {
                    this.activity.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.server.socket.WebSocketManager$$ExternalSyntheticLambda13
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f$0.m833xe11d313a();
                        }
                    });
                }
            }
        } catch (JSONException e) {
            Log.e(TAG, "Stage_time parse: " + e.getMessage());
        }
    }

    /* JADX INFO: renamed from: lambda$handleStageTimeMessage$10$com-ddinform-advers-server-socket-WebSocketManager, reason: not valid java name */
    /* synthetic */ void m833xe11d313a() {
        if (isActivityAlive()) {
            restartTicker();
            tick();
        }
    }

    private long parseStageTime(String str) {
        if (str != null && !str.isEmpty()) {
            try {
                String strTruncateToMillis = truncateToMillis(str);
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS", Locale.getDefault());
                simpleDateFormat.setTimeZone(this.stageTimeZone != null ? this.stageTimeZone : TimeZone.getDefault());
                Date date = simpleDateFormat.parse(strTruncateToMillis);
                if (date != null) {
                    return date.getTime() / TICK_INTERVAL;
                }
                return 0L;
            } catch (ParseException e) {
                Log.e(TAG, "parseStageTime error: " + e.getMessage());
            }
        }
        return 0L;
    }

    private String truncateToMillis(String str) {
        int iIndexOf = str.indexOf(46);
        if (iIndexOf < 0) {
            return str + ".000";
        }
        int i = iIndexOf + 1;
        String strSubstring = str.substring(i);
        if (strSubstring.length() > 3) {
            strSubstring = strSubstring.substring(0, 3);
        } else {
            while (strSubstring.length() < 3) {
                strSubstring = strSubstring + "0";
            }
        }
        return str.substring(0, i) + strSubstring;
    }

    private boolean isTimerRelevantStage(String str) {
        if (str != null) {
            return str.equals(HeaterStages.WORK) || str.equals("stop") || str.equals(HeaterStages.CIRCULATION) || str.equals(HeaterStages.WAIT);
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void resetAllTimerState() {
        Log.w("TIMER_WS", "resetAllTimerState: was currentStage=" + this.currentStage + " stageStartUnix=" + this.stageStartUnix, new Exception("WHO CALLS"));
        Log.w("TIMER_WS", "resetAllTimerState: was currentStage=" + this.currentStage + " stageStartUnix=" + this.stageStartUnix);
        stopTicker();
        this.isTimerOccupyingSlider = false;
        this.isLiquidTimerVisible = false;
        this.stageStartUnix = 0L;
        this.currentStage = null;
        this.previousStage = null;
        this.strStage = null;
        this.hasStage = false;
        this.hasTime = false;
        this.hasSettings = false;
        this.hasSeenWorkingStage = false;
        this.cachedTimeText = "";
        this.cachedStatusText = "";
        this.cachedStageText = "";
        this.cachedStageColor = 0;
        this.cachedTimeColor = 0;
        this.cachedStatusColor = 0;
        this.sliderShowUntil = 0L;
        this.airMode = null;
        this.airModeBeforeCirculation = null;
        this.isWaitingForServerResponse = false;
        this.sessionElapsedAtSync = 0L;
        this.localSyncTimeSeconds = 0L;
        this.lastStageMessageTime = 0L;
        this.lastStageMessageStage = null;
        Log.d(TAG, "Timer state reset");
    }

    private long getElapsedSeconds() {
        if (this.localSyncTimeSeconds > 0) {
            return Math.max(0L, this.sessionElapsedAtSync + ((System.currentTimeMillis() / TICK_INTERVAL) - this.localSyncTimeSeconds));
        }
        return Math.max(0L, (System.currentTimeMillis() / TICK_INTERVAL) - this.stageStartUnix);
    }

    private int getColorForStage() {
        String str = this.currentStage;
        str.hashCode();
        switch (str) {
            case "circulation":
                return ContextCompat.getColor(this.activity, R.color.stage_blue_color);
            case "stop":
                return ContextCompat.getColor(this.activity, R.color.new_red_error_color);
            case "wait":
                return ContextCompat.getColor(this.activity, R.color.stage_green_color);
            case "work":
                return ContextCompat.getColor(this.activity, R.color.stage_orange_color);
            default:
                return getTextColorForTheme();
        }
    }

    private int getTextColorForTheme() {
        if (!isActivityAlive()) {
            return -1;
        }
        if (isDarkTheme()) {
            return ContextCompat.getColor(this.activity, android.R.color.white);
        }
        return ContextCompat.getColor(this.activity, android.R.color.black);
    }

    private boolean isDarkTheme() {
        return isActivityAlive() && (this.activity.getResources().getConfiguration().uiMode & 48) == 32;
    }

    private void handleStageUIUpdate(String str, JSONObject jSONObject) {
        Devices devices = this.devices;
        if (devices == null || devices.terminal == null || this.devices.terminal.control == null) {
            return;
        }
        if (Control.isHeatingSocketCommandCanBeSent && Control.isCirculationSocketCommandCanBeSent) {
            if (this.devices.terminal.control.btnHeater != null) {
                this.devices.terminal.control.btnHeater.setAlpha(1.0f);
            }
            if (this.devices.terminal.control.btnPump != null) {
                this.devices.terminal.control.btnPump.setAlpha(1.0f);
            }
            if (this.devices.terminal.control.btnVentilation != null) {
                this.devices.terminal.control.btnVentilation.setAlpha(1.0f);
            }
        }
        this.devices.terminal.control.setStageButtonsSocket(str);
        updateStageCardVisibility();
        if (!Objects.equals(str, Control.socketOldStage)) {
            Control.socketOldStage = str;
            Intent intent = new Intent(Intents.MAIN_BROADCAST_ACTION);
            intent.putExtra(Intents.INTENT_SOCKET_HEATER_STAGE, str);
            this.activity.sendBroadcast(intent);
            updateStageCardVisibility();
        }
        if (!Control.isBackToCurrentConnectionStage || Objects.equals(str, Control.socketOldStage)) {
            return;
        }
        Intent intent2 = new Intent(Intents.MAIN_BROADCAST_ACTION);
        intent2.putExtra(Intents.INTENT_SOCKET_HEATER_STAGE, str);
        this.activity.sendBroadcast(intent2);
        updateStageCardVisibility();
    }

    private void updateStageCardVisibility() {
        if (isActivityAlive()) {
            TextView textView = (TextView) this.activity.findViewById(R.id.text_heater_stage);
            ImageView imageView = (ImageView) this.activity.findViewById(R.id.icon_heater_stage);
            if (textView == null || imageView == null) {
                return;
            }
            int i = this.isModemOnline ? 0 : 8;
            textView.setVisibility(i);
            imageView.setVisibility(i);
        }
    }

    private String getStageLabelText() {
        if (this.currentStage == null) {
            return "";
        }
        if (!isActivityAlive()) {
            return this.currentStage;
        }
        String str = this.currentStage;
        str.hashCode();
        switch (str) {
            case "circulation":
                if (isAirHeater()) {
                    return this.activity.getString(R.string.dragonfly_modeHeater_ventilation);
                }
                return this.activity.getString(R.string.dragonfly_modeHeater_circulation);
            case "stop":
                return this.activity.getString(R.string.dragonfly_modeHeater_stopped);
            case "wait":
                return this.activity.getString(R.string.dragonfly_modeHeater_wait);
            case "work":
                return this.activity.getString(R.string.dragonfly_modeHeater_work);
            default:
                return this.currentStage;
        }
    }

    private void handleLastActivity(JSONObject jSONObject) {
        try {
            String string = jSONObject.getString("Last_activity");
            String str = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSSSSS", Locale.getDefault()).format(new Date());
            final long unixTimestamp = getUnixTimestamp(str);
            final long unixTimestamp2 = getUnixTimestamp(string);
            try {
                if (unixTimestamp >= 0 && unixTimestamp2 >= 0) {
                    if (!isLastActivityMoreThan10Minutes(string, str)) {
                        this.isModemOnline = true;
                        Control.isModemConnected = true;
                        Control.globalIsOnlineWeb = true;
                        Control.isDragonflyOnline = true;
                        if (!isActivityAlive() || this.devices == null) {
                            return;
                        }
                        this.activity.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.server.socket.WebSocketManager$$ExternalSyntheticLambda23
                            @Override // java.lang.Runnable
                            public final void run() {
                                this.f$0.m824x415e5ce1();
                            }
                        });
                        return;
                    }
                    this.isModemOnline = false;
                    Control.globalIsOnlineWeb = false;
                    Control.isModemConnected = true;
                    Control.isDragonflyOnline = false;
                    if (!isActivityAlive() || this.devices == null) {
                        return;
                    }
                    this.activity.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.server.socket.WebSocketManager$$ExternalSyntheticLambda22
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f$0.m823x1385c282(unixTimestamp, unixTimestamp2);
                        }
                    });
                    return;
                    Log.e(TAG, "Last_activity: " + e.getMessage());
                    return;
                }
                Log.e(TAG, "handleLastActivity: invalid timestamps curUnix=" + unixTimestamp + " actUnix=" + unixTimestamp2);
            } catch (JSONException e) {
                e = e;
            }
        } catch (JSONException e2) {
            e = e2;
        }
    }

    /* JADX INFO: renamed from: lambda$handleLastActivity$11$com-ddinform-advers-server-socket-WebSocketManager, reason: not valid java name */
    /* synthetic */ void m823x1385c282(long j, long j2) {
        Devices devices;
        if (!isActivityAlive() || (devices = this.devices) == null) {
            return;
        }
        long j3 = j - j2;
        if (j3 > 0) {
            devices.setTextNameDeviceOfflineDragonflyModem((int) j3);
        } else {
            devices.setTextNameDeviceOfflineDragonflyModemWithNegativeTime();
        }
    }

    /* JADX INFO: renamed from: lambda$handleLastActivity$12$com-ddinform-advers-server-socket-WebSocketManager, reason: not valid java name */
    /* synthetic */ void m824x415e5ce1() {
        if (isActivityAlive()) {
            TextView textView = (TextView) this.activity.findViewById(R.id.dragonfly_modem_offline_text);
            if (textView != null) {
                textView.setVisibility(8);
                textView.setText("");
            }
            Devices devices = this.devices;
            if (devices != null) {
                devices.setTextNameDeviceOnlineDragonfly();
            }
        }
    }

    private void handleStateData(JSONObject jSONObject) {
        if (!jSONObject.isNull("Temp_in")) {
            this.tempIn = jSONObject.optInt("Temp_in");
        }
        if (!jSONObject.isNull("Voltage")) {
            this.socketVoltage = jSONObject.optInt("Voltage");
        }
        Control.tempLiq = this.tempIn;
        Control.tempAir = this.tempIn;
        Control.tempPanel = this.tempIn;
        final float f = this.socketVoltage / 10.0f;
        if (isActivityAlive()) {
            this.activity.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.server.socket.WebSocketManager$$ExternalSyntheticLambda25
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m834x8ba143ec(f);
                }
            });
        }
    }

    /* JADX INFO: renamed from: lambda$handleStateData$13$com-ddinform-advers-server-socket-WebSocketManager, reason: not valid java name */
    /* synthetic */ void m834x8ba143ec(float f) {
        Devices devices;
        if (!isActivityAlive() || (devices = this.devices) == null || devices.terminal == null || this.devices.terminal.control == null) {
            return;
        }
        this.devices.terminal.control.voltage = f;
        if (this.isModemOnline) {
            this.devices.terminal.control.viewTemperatureFix();
            this.devices.terminal.control.viewVoltage();
        } else {
            this.devices.terminal.control.viewDragonflyNoTemp();
            this.devices.terminal.control.viewDragonflyNoVoltage();
        }
    }

    private void handleNestedState(JSONObject jSONObject) {
        try {
            Devices devices = this.devices;
            if (devices == null || devices.listDrawer == null || Terminal.connected == Terminal.Connected.True || this.devices.listDrawer.isEmpty()) {
                return;
            }
            JSONObject jSONObject2 = jSONObject.getJSONObject("State");
            if (!jSONObject2.isNull("Temp_in")) {
                this.tempIn = jSONObject2.optInt("Temp_in");
            }
            if (!jSONObject2.isNull("Voltage")) {
                this.socketVoltage = jSONObject2.optInt("Voltage");
            }
            Control.tempLiq = this.tempIn;
            Control.tempAir = this.tempIn;
            Control.tempPanel = this.tempIn;
            final float f = this.socketVoltage / 10.0f;
            if (isActivityAlive()) {
                this.activity.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.server.socket.WebSocketManager$$ExternalSyntheticLambda4
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.m825x79fa0c4a(f);
                    }
                });
            }
        } catch (Exception e) {
            Log.e(TAG, "NestedState: " + e);
        }
    }

    /* JADX INFO: renamed from: lambda$handleNestedState$14$com-ddinform-advers-server-socket-WebSocketManager, reason: not valid java name */
    /* synthetic */ void m825x79fa0c4a(float f) {
        Devices devices;
        if (!isActivityAlive() || (devices = this.devices) == null || devices.terminal == null || this.devices.terminal.control == null) {
            return;
        }
        this.devices.terminal.control.voltage = f;
        if (this.isModemOnline) {
            this.devices.terminal.control.viewTemperatureFix();
            this.devices.terminal.control.viewVoltage();
        } else {
            this.devices.terminal.control.viewDragonflyNoTemp();
            this.devices.terminal.control.viewDragonflyNoVoltage();
        }
    }

    private void handleSetpoints(JSONObject jSONObject) {
        try {
            final JSONObject jSONObject2 = jSONObject.getJSONObject("Setpoints");
            String airMode = parseAirMode(jSONObject);
            if (airMode != null) {
                if (Objects.equals(this.strStage, HeaterStages.CIRCULATION)) {
                    airMode = "power";
                }
                this.airMode = airMode;
                if ("power".equals(airMode)) {
                    Control.workBy = 3;
                } else {
                    Control.workBy = 4;
                }
                Log.d(TAG, "Air mode updated: " + this.airMode + " → workBy=" + Control.workBy);
                Devices devices = this.devices;
                if (devices != null && devices.terminal != null && this.devices.terminal.slider != null && isActivityAlive()) {
                    this.activity.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.server.socket.WebSocketManager$$ExternalSyntheticLambda9
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f$0.m827xf9ff0f73();
                        }
                    });
                }
            }
            boolean z = jSONObject2.has("Power") && !jSONObject2.isNull("Power");
            boolean z2 = jSONObject2.has("TempAir") && !jSONObject2.isNull("TempAir");
            if (z || z2) {
                if (z) {
                    try {
                        Terminal.valueSetpointPower = jSONObject2.getInt("Power");
                    } catch (JSONException e) {
                        Log.e(TAG, "Setpoints values: " + e.getMessage());
                    }
                }
                if (z2) {
                    Terminal.valueSetpointAir = jSONObject2.getInt("TempAir");
                }
                this.isWaitingForServerResponse = false;
                if (!Control.isSliderChanged) {
                    executeWhenGetInfo(new Runnable() { // from class: com.ddinform.advers.server.socket.WebSocketManager$$ExternalSyntheticLambda10
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f$0.m828x27d7a9d2(jSONObject2);
                        }
                    });
                }
                Control.isSliderTime = false;
                executeWhenGetInfo(new Runnable() { // from class: com.ddinform.advers.server.socket.WebSocketManager$$ExternalSyntheticLambda12
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.showSliderIfNeeded();
                    }
                });
            }
        } catch (Exception e2) {
            Log.i(TAG, "Setpoints: " + e2.getMessage());
        }
    }

    /* JADX INFO: renamed from: lambda$handleSetpoints$16$com-ddinform-advers-server-socket-WebSocketManager, reason: not valid java name */
    /* synthetic */ void m827xf9ff0f73() {
        Devices devices;
        if (!isActivityAlive() || (devices = this.devices) == null || devices.terminal == null || this.devices.terminal.slider == null) {
            return;
        }
        this.devices.terminal.slider.forceUpdateScaleLabels();
        this.tickHandler.postDelayed(new Runnable() { // from class: com.ddinform.advers.server.socket.WebSocketManager$$ExternalSyntheticLambda20
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m826xcc267514();
            }
        }, 500L);
    }

    /* JADX INFO: renamed from: lambda$handleSetpoints$15$com-ddinform-advers-server-socket-WebSocketManager, reason: not valid java name */
    /* synthetic */ void m826xcc267514() {
        Devices devices = this.devices;
        if (devices == null || devices.terminal == null || this.devices.terminal.slider == null) {
            return;
        }
        this.devices.terminal.slider.forceUpdateScaleLabels();
    }

    /* JADX INFO: renamed from: lambda$handleSetpoints$17$com-ddinform-advers-server-socket-WebSocketManager, reason: not valid java name */
    /* synthetic */ void m828x27d7a9d2(JSONObject jSONObject) {
        processSetpoints(jSONObject, this.airMode);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0031  */
    /* JADX WARN: Code duplicated, block: B:28:0x0060  */
    private void handleError(JSONObject jSONObject) {
        int iOptInt;
        final String strOptString;
        try {
            JSONObject jSONObject2 = jSONObject.getJSONObject("Error");
            if (!jSONObject2.has("Code") || jSONObject2.isNull("Code")) {
                iOptInt = 0;
            } else {
                Object obj = jSONObject2.get("Code");
                if (obj instanceof JSONArray) {
                    JSONArray jSONArray = (JSONArray) obj;
                    if (jSONArray.length() > 0) {
                        iOptInt = jSONArray.getInt(0);
                    } else {
                        iOptInt = 0;
                    }
                } else {
                    iOptInt = jSONObject2.optInt("Code", 0);
                }
            }
            if (iOptInt <= 0) {
                iOptInt = 0;
            }
            Control.faultCode = iOptInt;
            if (!jSONObject2.has("Name") || jSONObject2.isNull("Name")) {
                strOptString = "";
            } else {
                Object obj2 = jSONObject2.get("Name");
                if (obj2 instanceof JSONArray) {
                    JSONArray jSONArray2 = (JSONArray) obj2;
                    if (jSONArray2.length() > 0) {
                        strOptString = jSONArray2.getString(0);
                    } else {
                        strOptString = "";
                    }
                } else {
                    strOptString = jSONObject2.optString("Name", "");
                }
            }
            String strOptString2 = jSONObject2.optString("Recommendation", "");
            Control.faultName = strOptString;
            Control.faultRecommendation = strOptString2;
            if (isActivityAlive()) {
                this.activity.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.server.socket.WebSocketManager$$ExternalSyntheticLambda24
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.m822xa03923b4(strOptString);
                    }
                });
            }
        } catch (Exception e) {
            Log.e(TAG, "Error: " + e.getMessage());
        }
    }

    /* JADX INFO: renamed from: lambda$handleError$18$com-ddinform-advers-server-socket-WebSocketManager, reason: not valid java name */
    /* synthetic */ void m822xa03923b4(String str) {
        if (isActivityAlive()) {
            if (Control.faultCode > 0) {
                Intent intent = new Intent(Intents.INTENT_DRAGONFLY_HEATER_ERROR_DIALOG);
                intent.putExtra(Intents.INTENT_HEATER_ERROR_CODE, Control.faultCode);
                intent.putExtra(Intents.INTENT_HEATER_ERROR_NAME, Control.faultName);
                intent.putExtra(Intents.INTENT_HEATER_ERROR_RECOMMENDATION, Control.faultRecommendation);
                this.activity.sendBroadcast(intent);
                Intent intent2 = new Intent(Intents.MAIN_BROADCAST_ACTION);
                intent2.putExtra(Intents.INTENT_SHOW_DRAGONFLY_HEATER_ERROR_MAIN, true);
                intent2.putExtra(Intents.INTENT_HEATER_ERROR_CODE, Control.faultCode);
                intent2.putExtra(Intents.INTENT_HEATER_ERROR_NAME, str);
                this.activity.sendBroadcast(intent2);
                return;
            }
            Intent intent3 = new Intent(Intents.MAIN_BROADCAST_ACTION);
            intent3.putExtra(Intents.INTENT_DRAGONFLY_HEATER_ERROR_HIDE, true);
            intent3.putExtra(Intents.INTENT_SHOW_DRAGONFLY_HEATER_ERROR_MAIN, false);
            this.activity.sendBroadcast(intent3);
        }
    }

    private void clearError() {
        if (Control.faultCode == 0) {
            return;
        }
        Control.faultCode = 0;
        Control.faultName = "";
        Control.faultRecommendation = "";
        if (isActivityAlive()) {
            this.activity.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.server.socket.WebSocketManager$$ExternalSyntheticLambda8
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m817x434fada8();
                }
            });
            Log.d(TAG, "Error cleared: no Error in response");
        }
    }

    /* JADX INFO: renamed from: lambda$clearError$19$com-ddinform-advers-server-socket-WebSocketManager, reason: not valid java name */
    /* synthetic */ void m817x434fada8() {
        if (isActivityAlive()) {
            Intent intent = new Intent(Intents.MAIN_BROADCAST_ACTION);
            intent.putExtra(Intents.INTENT_DRAGONFLY_HEATER_ERROR_HIDE, true);
            intent.putExtra(Intents.INTENT_SHOW_DRAGONFLY_HEATER_ERROR_MAIN, false);
            this.activity.sendBroadcast(intent);
        }
    }

    private void handleData(JSONObject jSONObject) {
        try {
            JSONObject jSONObject2 = jSONObject.getJSONObject("Data");
            int i = jSONObject2.isNull("Code") ? 0 : jSONObject2.getInt("Code");
            final String string = jSONObject2.isNull("Message") ? "" : jSONObject2.getString("Message");
            Control.serverSocketErrorCode = i;
            if ((i < 200 || i >= 300) && isActivityAlive()) {
                this.activity.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.server.socket.WebSocketManager$$ExternalSyntheticLambda5
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.m821x2e42cc9(string);
                    }
                });
            }
        } catch (Exception e) {
            Log.e(TAG, "Data: " + e.getMessage());
        }
    }

    /* JADX INFO: renamed from: lambda$handleData$20$com-ddinform-advers-server-socket-WebSocketManager, reason: not valid java name */
    /* synthetic */ void m821x2e42cc9(String str) {
        if (isActivityAlive()) {
            Activity activity = this.activity;
            if (str.isEmpty()) {
                str = this.activity.getString(R.string.toast_socket_error);
            }
            Toast.makeText(activity, str, 0).show();
        }
    }

    public void sendOpenSocketMessageWithFk() {
        try {
            if (isActivityAlive()) {
                String string = this.activity.getSharedPreferences(Terminal.APP_PREFERENCES, 0).getString(Preferences.KEY_SELECTED_DEVICE, Control.globalSelectedIdDevice);
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("Id", string);
                WebSocket webSocket = this.webSocket;
                if (webSocket != null) {
                    webSocket.send(jSONObject.toString());
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void sendTimeZone() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("Timezone", TimeZone.getDefault().getID());
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("Response", jSONObject);
            WebSocket webSocket = this.webSocket;
            if (webSocket != null) {
                webSocket.send(jSONObject2.toString());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void setCommand(String str, boolean z) {
        StringBuilder sb = new StringBuilder("setCommand called: cmd='");
        sb.append(str);
        sb.append("', enabled=");
        sb.append(z);
        sb.append(", webSocket=");
        sb.append(this.webSocket != null ? "alive" : "NULL");
        Log.i(TAG, sb.toString());
        if (!z || str == null) {
            return;
        }
        if (this.webSocket == null) {
            Log.w(TAG, "setCommand: webSocket is null, buffering '" + str + "' and reconnecting");
            this.pendingCommand = str;
            connectInternal();
            return;
        }
        String str2 = "{\"Response\":{\"Command\":\"" + str + "\"}}";
        boolean zSend = this.webSocket.send(str2);
        Log.i(TAG, "setCommand sent=" + zSend + " payload=" + str2);
        if (zSend) {
            return;
        }
        Log.w(TAG, "setCommand: send returned false, buffering for next connect");
        this.pendingCommand = str;
    }

    public void setAirSetpoints(int i) {
        if (this.webSocket != null && isActivityAlive()) {
            try {
                JSONObject jSONObject = new JSONObject();
                String string = "";
                TextView textView = (TextView) this.activity.findViewById(R.id.text_value);
                if (textView != null && textView.getText() != null) {
                    string = textView.getText().toString();
                }
                boolean zContains = string.contains("%");
                if (zContains) {
                    Integer numExtractIntFromString = Slider.extractIntFromString(string);
                    int iIntValue = numExtractIntFromString != null ? numExtractIntFromString.intValue() : 50;
                    if (iIntValue < 10) {
                        iIntValue = 10;
                    }
                    if (iIntValue > 100) {
                        iIntValue = 100;
                    }
                    jSONObject.put("Power", iIntValue);
                    Terminal.valueSetpointPower = iIntValue;
                    Log.d(TAG, "setAirSetpoints POWER: text='" + string + "' → server=" + iIntValue);
                } else {
                    Integer numExtractIntFromString2 = Slider.extractIntFromString(string);
                    int iIntValue2 = numExtractIntFromString2 != null ? numExtractIntFromString2.intValue() : 20;
                    if (iIntValue2 < 1) {
                        iIntValue2 = 1;
                    }
                    if (iIntValue2 > 30) {
                        iIntValue2 = 30;
                    }
                    jSONObject.put("TempAir", iIntValue2);
                    Terminal.valueSetpointAir = iIntValue2;
                    Log.d(TAG, "setAirSetpoints TEMP: text='" + string + "' → server=" + iIntValue2);
                }
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("Timezone", TimeZone.getDefault().getID());
                jSONObject2.put("Setpoints", jSONObject);
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("Response", jSONObject2);
                this.webSocket.send(jSONObject3.toString());
                Log.d(TAG, "setAirSetpoints sent: isPowerMode=" + zContains + ", mode=" + this.airMode + ", workBy=" + Control.workBy);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public long getUnixTimestamp(String str) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSSSSS", Locale.getDefault());
        simpleDateFormat.setTimeZone(TimeZone.getDefault());
        try {
            Date date = simpleDateFormat.parse(str);
            if (date != null) {
                return date.getTime() / TICK_INTERVAL;
            }
        } catch (ParseException unused) {
        }
        return -1L;
    }

    public boolean isLastActivityMoreThan10Minutes(String str, String str2) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSSSSS", Locale.getDefault());
        try {
            Date date = simpleDateFormat.parse(str);
            Date date2 = simpleDateFormat.parse(str2);
            return (date == null || date2 == null || TimeUnit.MILLISECONDS.toMinutes(Math.abs(date2.getTime() - date.getTime())) < 10) ? false : true;
        } catch (ParseException unused) {
        }
    }

    public void deleteFinishedSession() {
        if (isActivityAlive()) {
            Intent intent = new Intent(Intents.MAIN_BROADCAST_ACTION);
            intent.putExtra(Intents.INTENT_DELETE_FINISHED_SESSION, true);
            this.activity.sendBroadcast(intent);
        }
    }

    private void executeWhenGetInfo(final Runnable runnable) {
        final Handler handler = new Handler(Looper.getMainLooper());
        final int[] iArr = {0};
        handler.postDelayed(new Runnable() { // from class: com.ddinform.advers.server.socket.WebSocketManager.3
            @Override // java.lang.Runnable
            public void run() {
                if (WebSocketManager.this.isActivityAlive()) {
                    if (Control.serverGetHeaterInfoCode == 200 || Control.serverGetHeaterInfoCode == 500 || Control.serverGetHeaterInfoCode == 0) {
                        new Handler(Looper.getMainLooper()).postDelayed(runnable, WebSocketManager.TICK_INTERVAL);
                        return;
                    }
                    int[] iArr2 = iArr;
                    int i = iArr2[0] + 1;
                    iArr2[0] = i;
                    if (i < 50) {
                        handler.postDelayed(this, 100L);
                    } else {
                        Log.w(WebSocketManager.TAG, "executeWhenGetInfo: max retries reached, executing anyway");
                        new Handler(Looper.getMainLooper()).postDelayed(runnable, WebSocketManager.TICK_INTERVAL);
                    }
                }
            }
        }, 2500L);
    }

    private void processSetpoints(JSONObject jSONObject, String str) {
        try {
            if (jSONObject.has("TempAir") && !jSONObject.isNull("TempAir")) {
                Terminal.valueSetpointAir = jSONObject.getInt("TempAir");
            }
            if (jSONObject.has("Power") && !jSONObject.isNull("Power")) {
                Terminal.valueSetpointPower = jSONObject.getInt("Power");
            }
        } catch (JSONException e) {
            Log.e(TAG, "SP: " + e.getMessage());
        }
        boolean zEquals = "sensor".equals(str);
        int i = 4;
        if (zEquals && !Objects.equals(this.strStage, HeaterStages.CIRCULATION)) {
            i = 3;
        }
        sendBroadcastIfConditionsMet(i);
    }

    private void setViewVisibility(View view, int i) {
        if (view == null || view.getVisibility() == i) {
            return;
        }
        view.setVisibility(i);
    }

    private void showSliderViews() {
        if (!this.isTimerOccupyingSlider && isActivityAlive()) {
            setViewVisibility(this.activity.findViewById(R.id.linear_manual_slider_control), 0);
            setViewVisibility(this.activity.findViewById(R.id.layout_manual_slider_control_minus), 0);
            setViewVisibility(this.activity.findViewById(R.id.layout_manual_slider_control_plus), 0);
            setViewVisibility(this.activity.findViewById(R.id.ringMain), 0);
            setViewVisibility(this.activity.findViewById(R.id.logoMain), 8);
            setViewVisibility(this.activity.findViewById(R.id.new_seek_bar), 0);
            setViewVisibility(this.activity.findViewById(R.id.text_value), 0);
            setViewVisibility(this.activity.findViewById(R.id.name_value), 0);
        }
    }

    private void sendBroadcastIfConditionsMet(final int i) {
        if (shouldSendBroadcast() && System.currentTimeMillis() >= this.sliderShowUntil + 5000 && isActivityAlive()) {
            this.activity.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.server.socket.WebSocketManager$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m841xfff4c7e3(i);
                }
            });
        }
    }

    /* JADX INFO: renamed from: lambda$sendBroadcastIfConditionsMet$22$com-ddinform-advers-server-socket-WebSocketManager, reason: not valid java name */
    /* synthetic */ void m841xfff4c7e3(int i) {
        if (isActivityAlive()) {
            Intent intent = new Intent(Intents.MAIN_BROADCAST_ACTION);
            intent.putExtra("AIR_MODE", i);
            this.activity.sendBroadcast(intent);
            Devices devices = this.devices;
            if (devices == null || devices.terminal == null || this.devices.terminal.slider == null) {
                return;
            }
            this.tickHandler.postDelayed(new Runnable() { // from class: com.ddinform.advers.server.socket.WebSocketManager$$ExternalSyntheticLambda28
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m840xd21c2d84();
                }
            }, 200L);
        }
    }

    /* JADX INFO: renamed from: lambda$sendBroadcastIfConditionsMet$21$com-ddinform-advers-server-socket-WebSocketManager, reason: not valid java name */
    /* synthetic */ void m840xd21c2d84() {
        Devices devices = this.devices;
        if (devices == null || devices.terminal == null || this.devices.terminal.slider == null) {
            return;
        }
        this.devices.terminal.slider.forceUpdateScaleLabels();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showSliderIfNeeded() {
        if (isActivityAlive()) {
            this.activity.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.server.socket.WebSocketManager$$ExternalSyntheticLambda27
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m842xe5b81a04();
                }
            });
        }
    }

    /* JADX INFO: renamed from: lambda$showSliderIfNeeded$23$com-ddinform-advers-server-socket-WebSocketManager, reason: not valid java name */
    /* synthetic */ void m842xe5b81a04() {
        Devices devices;
        if (!isActivityAlive() || (devices = this.devices) == null || devices.terminal == null || this.devices.terminal.deviceType != 0 || this.isTimerOccupyingSlider) {
            return;
        }
        RelativeLayout relativeLayout = (RelativeLayout) this.activity.findViewById(R.id.ringMain);
        if (relativeLayout == null || relativeLayout.getVisibility() != 0) {
            showSliderViews();
        }
    }

    private boolean shouldSendBroadcast() {
        Devices devices = this.devices;
        return (devices == null || devices.terminal == null || this.devices.terminal.slider == null || this.devices.terminal.control == null || this.devices.terminal.deviceType != 0 || this.devices.terminal.control.timerNoStatus != 0 || this.devices.terminal.control.isChange_1) ? false : true;
    }

    private String parseAirMode(JSONObject jSONObject) {
        try {
            if (jSONObject.has("Air_mode")) {
                return jSONObject.getString("Air_mode");
            }
            return null;
        } catch (JSONException unused) {
            return null;
        }
    }

    public void pauseAirTimerForSlider() {
        this.isTimerOccupyingSlider = false;
        Handler handler = this.tickHandler;
        if (handler != null) {
            handler.postDelayed(new Runnable() { // from class: com.ddinform.advers.server.socket.WebSocketManager$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m836x91e6ff6c();
                }
            }, 2000L);
        }
    }

    /* JADX INFO: renamed from: lambda$pauseAirTimerForSlider$24$com-ddinform-advers-server-socket-WebSocketManager, reason: not valid java name */
    /* synthetic */ void m836x91e6ff6c() {
        if (this.currentStage == null || !isTimerRelevantStage(this.currentStage) || this.stageStartUnix <= 0) {
            return;
        }
        this.isTimerOccupyingSlider = true;
        this.cachedTimeText = "";
        this.cachedStatusText = "";
        this.cachedStageText = "";
        this.cachedStageColor = 0;
        this.cachedTimeColor = 0;
        this.cachedStatusColor = 0;
        if (isActivityAlive()) {
            this.activity.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.server.socket.WebSocketManager$$ExternalSyntheticLambda6
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.tick();
                }
            });
        }
    }

    public void cleanup() {
        Log.w("TIMER_WS", "cleanup called");
        stopTicker();
        this.isTimerOccupyingSlider = false;
    }

    private boolean isStageCardInTransitionState() {
        CharSequence text;
        if (!isActivityAlive()) {
            return false;
        }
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
        String string;
        try {
            TextView textView = (TextView) this.activity.findViewById(R.id.text_heater_stage);
            string = (textView == null || textView.getText() == null) ? "<null>" : textView.getText().toString();
        } catch (Exception unused) {
            string = "";
        }
        Log.w(TAG, "forceResetTimerByExternalState CALLED, card='" + string + "', currentStage='" + this.strStage + "'");
        if (isActivityAlive()) {
            this.activity.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.server.socket.WebSocketManager$$ExternalSyntheticLambda11
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m820xfdc9e2e0();
                }
            });
        }
    }

    /* JADX INFO: renamed from: lambda$forceResetTimerByExternalState$25$com-ddinform-advers-server-socket-WebSocketManager, reason: not valid java name */
    /* synthetic */ void m820xfdc9e2e0() {
        if (isActivityAlive()) {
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
    }

    public void onSettingsUpdated() {
        Log.d(TAG, "onSettingsUpdated: reloading timer settings from prefs");
        loadTimerSettingsFromCache();
        if (isActivityAlive()) {
            this.activity.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.server.socket.WebSocketManager$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m835x378e77f0();
                }
            });
        }
    }

    /* JADX INFO: renamed from: lambda$onSettingsUpdated$26$com-ddinform-advers-server-socket-WebSocketManager, reason: not valid java name */
    /* synthetic */ void m835x378e77f0() {
        if (isActivityAlive()) {
            tick();
        }
    }

    public boolean isAirTimerShouldBeActive() {
        return this.currentStage != null && isTimerRelevantStage(this.currentStage) && this.stageStartUnix > 0;
    }
}

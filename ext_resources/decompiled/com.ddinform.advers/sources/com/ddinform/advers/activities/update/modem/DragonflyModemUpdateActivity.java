package com.ddinform.advers.activities.update.modem;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.util.Log;
import android.view.View;
import android.view.animation.OvershootInterpolator;
import android.view.animation.ScaleAnimation;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.ddinform.advers.Control;
import com.ddinform.advers.MainActivity;
import com.ddinform.advers.R;
import com.ddinform.advers.server.api.HelperHttp;
import com.ddinform.advers.server.api.URL;
import com.ddinform.advers.utils.domain.Intents;
import com.ddinform.advers.utils.domain.Preferences;
import com.ddinform.advers.utils.extensions.StatusBarUtils;
import java.util.Timer;
import java.util.TimerTask;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class DragonflyModemUpdateActivity extends AppCompatActivity {
    private static final long CLOSE_BUTTON_DELAY = 1200000;
    public static final String TAG = "DragonflyModemUpdateActivity";
    private static final long TIMER_DURATION = 600000;
    private static final long TIMER_TICK_INTERVAL = 30000;
    public static boolean isAction;
    TextView actualSoftwareText;
    private ImageView animatedLogo1;
    private ImageView animatedLogo2;
    private ImageView animatedLogo3;
    private Timer animationTimer;
    private TimerTask animationTimerTask;
    Button backToWorkButton;
    BroadcastReceiver br;
    private ImageView closeButton;
    private CountDownTimer closeButtonTimer;
    private CountDownTimer countDownTimer;
    ImageView failedMarkIcon;
    private boolean isTimerRunning;
    TextView leftSecondsText;
    LinearLayout linearLayoutUpdateStatus;
    TextView modemUpdateStatus;
    ImageView successMarkIcon;
    Button tryAgainButton;
    LinearLayout updateAnimationLayout;
    ImageView updateImageBottom;
    ImageView updateImageTop;
    TextView waitingUpdateHeading1;
    TextView waitingUpdateHeading2;
    private boolean isAnimating = false;
    private int animationSpeed = 1000;
    private int[] imageResources = {R.drawable.update_logo_black, R.drawable.update_logo_black, R.drawable.update_logo_color};
    private int currentIndex = 0;
    private boolean isCloseButtonVisible = false;
    boolean isGotUpdateResult = false;

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }
        StatusBarUtils.setupTransparentStatusBar(this);
        setContentView(R.layout.activity_dragonfly_modem_update);
        this.animatedLogo1 = (ImageView) findViewById(R.id.animated_update_logo_1);
        this.animatedLogo2 = (ImageView) findViewById(R.id.animated_update_logo_2);
        this.animatedLogo3 = (ImageView) findViewById(R.id.animated_update_logo_3);
        this.actualSoftwareText = (TextView) findViewById(R.id.modem_success_software_text);
        this.successMarkIcon = (ImageView) findViewById(R.id.modem_update_success_mark);
        this.failedMarkIcon = (ImageView) findViewById(R.id.modem_update_failed_mark);
        this.modemUpdateStatus = (TextView) findViewById(R.id.modem_update_status);
        this.updateImageTop = (ImageView) findViewById(R.id.update_image_top);
        this.updateAnimationLayout = (LinearLayout) findViewById(R.id.update_animation_layout);
        this.updateImageBottom = (ImageView) findViewById(R.id.update_image_bottom);
        this.linearLayoutUpdateStatus = (LinearLayout) findViewById(R.id.linear_update_result);
        this.waitingUpdateHeading1 = (TextView) findViewById(R.id.waiting_update_heading_1);
        this.waitingUpdateHeading2 = (TextView) findViewById(R.id.waiting_update_heading_2);
        this.backToWorkButton = (Button) findViewById(R.id.back_to_work_button);
        this.tryAgainButton = (Button) findViewById(R.id.try_again_button);
        ImageView imageView = (ImageView) findViewById(R.id.close_update_button);
        this.closeButton = imageView;
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.update.modem.DragonflyModemUpdateActivity$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m628x2abdfd6b(view);
            }
        });
        this.tryAgainButton.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.update.modem.DragonflyModemUpdateActivity$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m629x452ef68a(view);
            }
        });
        this.backToWorkButton.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.update.modem.DragonflyModemUpdateActivity$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m630x5f9fefa9(view);
            }
        });
        getWindow().addFlags(128);
        setBroadcast();
        startCountDownTimer();
        setAnimationInitialImages();
        startUpdateAnimation();
        startCloseButtonTimer();
    }

    /* JADX INFO: renamed from: lambda$onCreate$0$com-ddinform-advers-activities-update-modem-DragonflyModemUpdateActivity, reason: not valid java name */
    /* synthetic */ void m628x2abdfd6b(View view) {
        Intent intent = new Intent(this, (Class<?>) MainActivity.class);
        intent.setFlags(603979776);
        overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
        startActivity(intent);
    }

    /* JADX INFO: renamed from: lambda$onCreate$1$com-ddinform-advers-activities-update-modem-DragonflyModemUpdateActivity, reason: not valid java name */
    /* synthetic */ void m629x452ef68a(View view) {
        retryUpdate();
    }

    /* JADX INFO: renamed from: lambda$onCreate$2$com-ddinform-advers-activities-update-modem-DragonflyModemUpdateActivity, reason: not valid java name */
    /* synthetic */ void m630x5f9fefa9(View view) {
        Intent intent = new Intent(this, (Class<?>) MainActivity.class);
        intent.setFlags(603979776);
        overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
        startActivity(intent);
    }

    private void retryUpdate() {
        stopCountDownTimer();
        stopUpdateAnimation();
        this.isGotUpdateResult = false;
        this.updateImageTop.setVisibility(0);
        this.updateAnimationLayout.setVisibility(0);
        this.updateImageBottom.setVisibility(0);
        this.linearLayoutUpdateStatus.setVisibility(8);
        this.backToWorkButton.setVisibility(8);
        this.tryAgainButton.setVisibility(8);
        this.successMarkIcon.setVisibility(8);
        this.failedMarkIcon.setVisibility(8);
        this.actualSoftwareText.setVisibility(8);
        this.waitingUpdateHeading1.setVisibility(0);
        this.waitingUpdateHeading1.setText(R.string.modem_update_process_description_1);
        this.waitingUpdateHeading2.setVisibility(0);
        this.waitingUpdateHeading2.setText(R.string.modem_update_process_description_2);
        getSharedPreferences("user", 0).edit().putBoolean(Preferences.KEY_MODEM_IS_UPDATING, false).apply();
        getDragonflyUpdate();
        setAnimationInitialImages();
        startUpdateAnimation();
        startCountDownTimer();
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [com.ddinform.advers.activities.update.modem.DragonflyModemUpdateActivity$1] */
    private void startCloseButtonTimer() {
        if (this.isCloseButtonVisible) {
            return;
        }
        stopCloseButtonTimer();
        this.closeButtonTimer = new CountDownTimer(CLOSE_BUTTON_DELAY, 1000L) { // from class: com.ddinform.advers.activities.update.modem.DragonflyModemUpdateActivity.1
            @Override // android.os.CountDownTimer
            public void onTick(long j) {
            }

            @Override // android.os.CountDownTimer
            public void onFinish() {
                if (DragonflyModemUpdateActivity.this.closeButton != null) {
                    DragonflyModemUpdateActivity.this.isCloseButtonVisible = true;
                    DragonflyModemUpdateActivity.this.closeButton.setVisibility(0);
                    ScaleAnimation scaleAnimation = new ScaleAnimation(0.0f, 1.0f, 0.0f, 1.0f, 1, 0.5f, 1, 0.5f);
                    scaleAnimation.setDuration(300L);
                    scaleAnimation.setInterpolator(new OvershootInterpolator());
                    DragonflyModemUpdateActivity.this.closeButton.startAnimation(scaleAnimation);
                }
            }
        }.start();
    }

    private void stopCloseButtonTimer() {
        CountDownTimer countDownTimer = this.closeButtonTimer;
        if (countDownTimer != null) {
            countDownTimer.cancel();
            this.closeButtonTimer = null;
        }
    }

    public void setBroadcast() {
        this.br = new BroadcastReceiver() { // from class: com.ddinform.advers.activities.update.modem.DragonflyModemUpdateActivity.2
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                String string;
                Bundle extras = intent.getExtras();
                if (extras == null || (string = extras.getString(Intents.INTENT_DRAGONFLY_UPDATE_RESULT)) == null) {
                    return;
                }
                DragonflyModemUpdateActivity.this.parsingGetUpdateResult(string);
            }
        };
        IntentFilter intentFilter = new IntentFilter(Intents.INTENT_DRAGONFLY_UPDATE_RESULT_SCREEN);
        if (Build.VERSION.SDK_INT >= 34) {
            registerReceiver(this.br, intentFilter, 2);
        } else {
            registerReceiver(this.br, intentFilter);
        }
    }

    public void parsingGetUpdateResult(String str) {
        if (str == null || str.trim().isEmpty() || str.trim().equals("null")) {
            Log.i(TAG, "parsingGetUpdateResult: результат ещё не готов (null), ждём следующего опроса");
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            Log.i(TAG, "parsingGetUpdateResult: " + str);
            if (!jSONObject.has("success")) {
                Log.i(TAG, "parsingGetUpdateResult: поле 'success' отсутствует, ждём следующего опроса");
                return;
            }
            String strOptString = jSONObject.optString("version", "—");
            if (jSONObject.optBoolean("success")) {
                setSuccessUpdateView(strOptString);
            } else {
                setFailedUpdateView(strOptString);
            }
        } catch (Exception e) {
            Log.e(TAG, "parsingGetUpdateResult: ошибка парсинга JSON: '" + str + "'", e);
        }
    }

    private void setAnimationInitialImages() {
        this.currentIndex = 0;
        this.animatedLogo1.setImageResource(this.imageResources[0]);
        this.animatedLogo2.setImageResource(this.imageResources[1]);
        this.animatedLogo3.setImageResource(this.imageResources[2]);
    }

    private void startUpdateAnimation() {
        if (this.isAnimating) {
            return;
        }
        this.isAnimating = true;
        this.animationTimer = new Timer();
        AnonymousClass3 anonymousClass3 = new AnonymousClass3();
        this.animationTimerTask = anonymousClass3;
        this.animationTimer.schedule(anonymousClass3, 0L, this.animationSpeed);
    }

    /* JADX INFO: renamed from: com.ddinform.advers.activities.update.modem.DragonflyModemUpdateActivity$3, reason: invalid class name */
    class AnonymousClass3 extends TimerTask {
        AnonymousClass3() {
        }

        /* JADX INFO: renamed from: lambda$run$0$com-ddinform-advers-activities-update-modem-DragonflyModemUpdateActivity$3, reason: not valid java name */
        /* synthetic */ void m631xf1de6ac4() {
            DragonflyModemUpdateActivity.this.renewUpdateAnimationImages();
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            DragonflyModemUpdateActivity.this.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.activities.update.modem.DragonflyModemUpdateActivity$3$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m631xf1de6ac4();
                }
            });
        }
    }

    private void stopUpdateAnimation() {
        if (this.isAnimating) {
            this.isAnimating = false;
            Timer timer = this.animationTimer;
            if (timer != null) {
                timer.cancel();
                this.animationTimer = null;
            }
            TimerTask timerTask = this.animationTimerTask;
            if (timerTask != null) {
                timerTask.cancel();
                this.animationTimerTask = null;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void renewUpdateAnimationImages() {
        int i = this.currentIndex;
        int[] iArr = this.imageResources;
        int length = i % iArr.length;
        int length2 = (i + 1) % iArr.length;
        renewUpdateImageWithAnimation(this.animatedLogo1, iArr[(i + 2) % iArr.length]);
        renewUpdateImageWithAnimation(this.animatedLogo2, this.imageResources[length2]);
        renewUpdateImageWithAnimation(this.animatedLogo3, this.imageResources[length]);
        this.currentIndex = (this.currentIndex + 1) % this.imageResources.length;
    }

    private void renewUpdateImageWithAnimation(ImageView imageView, int i) {
        ScaleAnimation scaleAnimation = new ScaleAnimation(0.8f, 1.0f, 0.8f, 1.0f, 1, 0.5f, 1, 0.5f);
        scaleAnimation.setDuration(300L);
        scaleAnimation.setInterpolator(new OvershootInterpolator());
        imageView.setImageResource(i);
        imageView.startAnimation(scaleAnimation);
    }

    public void setSuccessUpdateView(String str) {
        stopCountDownTimer();
        this.modemUpdateStatus.setText(getResources().getString(R.string.modem_update_to_version) + " " + str + " " + getResources().getString(R.string.modem_update_success));
        this.updateImageTop.setVisibility(8);
        this.updateAnimationLayout.setVisibility(8);
        this.updateImageBottom.setVisibility(8);
        this.linearLayoutUpdateStatus.setVisibility(0);
        this.backToWorkButton.setVisibility(0);
        this.tryAgainButton.setVisibility(8);
        this.waitingUpdateHeading1.setVisibility(8);
        this.waitingUpdateHeading2.setVisibility(8);
        this.successMarkIcon.setVisibility(0);
        this.failedMarkIcon.setVisibility(8);
        this.actualSoftwareText.setVisibility(0);
        this.isGotUpdateResult = true;
        stopUpdateAnimation();
        getSharedPreferences("user", 0).edit().putBoolean(Preferences.KEY_MODEM_IS_UPDATING, false).apply();
    }

    public void setFailedUpdateView(String str) {
        stopCountDownTimer();
        this.modemUpdateStatus.setText(getResources().getString(R.string.modem_during_update_to_version) + " " + str + " " + getResources().getString(R.string.modem_update_failed));
        this.updateImageTop.setVisibility(8);
        this.updateAnimationLayout.setVisibility(8);
        this.updateImageBottom.setVisibility(8);
        this.linearLayoutUpdateStatus.setVisibility(0);
        this.waitingUpdateHeading1.setVisibility(8);
        this.waitingUpdateHeading2.setVisibility(8);
        this.isGotUpdateResult = true;
        if (Control.isDragonflyUpdateCancellable) {
            this.backToWorkButton.setVisibility(0);
        } else {
            this.backToWorkButton.setVisibility(8);
        }
        this.tryAgainButton.setVisibility(0);
        this.successMarkIcon.setVisibility(8);
        this.failedMarkIcon.setVisibility(0);
        this.actualSoftwareText.setVisibility(8);
        stopUpdateAnimation();
        getSharedPreferences("user", 0).edit().putBoolean(Preferences.KEY_MODEM_IS_UPDATING, false).apply();
    }

    private void stopCountDownTimer() {
        CountDownTimer countDownTimer = this.countDownTimer;
        if (countDownTimer != null) {
            countDownTimer.cancel();
            this.countDownTimer = null;
        }
        this.isTimerRunning = false;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.ddinform.advers.activities.update.modem.DragonflyModemUpdateActivity$4] */
    public void startCountDownTimer() {
        stopCountDownTimer();
        this.countDownTimer = new CountDownTimer(TIMER_DURATION, TIMER_TICK_INTERVAL) { // from class: com.ddinform.advers.activities.update.modem.DragonflyModemUpdateActivity.4
            @Override // android.os.CountDownTimer
            public void onTick(long j) {
                if (DragonflyModemUpdateActivity.this.isGotUpdateResult) {
                    return;
                }
                DragonflyModemUpdateActivity.this.repeatGetSuccessUpdate();
                DragonflyModemUpdateActivity.this.getSharedPreferences("user", 0).edit().putBoolean(Preferences.KEY_MODEM_IS_UPDATING, true).apply();
            }

            @Override // android.os.CountDownTimer
            public void onFinish() {
                DragonflyModemUpdateActivity.this.isTimerRunning = false;
                if (DragonflyModemUpdateActivity.this.isGotUpdateResult) {
                    return;
                }
                Log.w(DragonflyModemUpdateActivity.TAG, "Таймер опроса истёк, результат не получен");
                DragonflyModemUpdateActivity.this.setFailedUpdateView("—");
            }
        }.start();
        this.isTimerRunning = true;
    }

    private void getDragonflyUpdate() {
        new HelperHttp(this, "", "", "", null).getDragonflyUpdateRequest(URL.DRAGONFLY_UPDATE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void repeatGetSuccessUpdate() {
        new HelperHttp(this, "", "", "", null).getDragonflyUpdateResultRequest(URL.DRAGONFLY_UPDATE_RESULT);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStart() {
        super.onStart();
        isAction = true;
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
        stopCountDownTimer();
        stopCloseButtonTimer();
        stopUpdateAnimation();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        if (!this.isGotUpdateResult) {
            Log.i(TAG, "onResume: обновление ещё не завершено, перезапуск опроса");
            startCountDownTimer();
            setAnimationInitialImages();
            startUpdateAnimation();
        }
        if (this.isCloseButtonVisible) {
            return;
        }
        startCloseButtonTimer();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        stopCountDownTimer();
        stopCloseButtonTimer();
        stopUpdateAnimation();
        BroadcastReceiver broadcastReceiver = this.br;
        if (broadcastReceiver != null) {
            try {
                unregisterReceiver(broadcastReceiver);
            } catch (IllegalArgumentException e) {
                Log.w(TAG, "Receiver already unregistered", e);
            }
            this.br = null;
        }
    }
}

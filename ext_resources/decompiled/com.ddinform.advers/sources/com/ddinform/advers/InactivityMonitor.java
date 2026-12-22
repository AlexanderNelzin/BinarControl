package com.ddinform.advers;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: loaded from: classes.dex */
public class InactivityMonitor {
    private static final long INACTIVITY_TIMEOUT = 3600000;
    private static InactivityMonitor instance;
    private InactivityListener listener;
    private Handler handler = new Handler(Looper.getMainLooper());
    private long lastActivityTime = System.currentTimeMillis();
    private Runnable timeoutRunnable = new Runnable() { // from class: com.ddinform.advers.InactivityMonitor$$ExternalSyntheticLambda0
        @Override // java.lang.Runnable
        public final void run() {
            this.f$0.m241lambda$new$0$comddinformadversInactivityMonitor();
        }
    };

    public interface InactivityListener {
        void onInactivityTimeout();
    }

    private InactivityMonitor() {
        startMonitoring();
    }

    /* JADX INFO: renamed from: lambda$new$0$com-ddinform-advers-InactivityMonitor, reason: not valid java name */
    /* synthetic */ void m241lambda$new$0$comddinformadversInactivityMonitor() {
        InactivityListener inactivityListener = this.listener;
        if (inactivityListener != null) {
            inactivityListener.onInactivityTimeout();
        }
    }

    public static synchronized InactivityMonitor getInstance() {
        if (instance == null) {
            instance = new InactivityMonitor();
        }
        return instance;
    }

    public void setListener(InactivityListener inactivityListener) {
        this.listener = inactivityListener;
    }

    public void userActivityDetected() {
        this.lastActivityTime = System.currentTimeMillis();
        resetTimer();
    }

    private void startMonitoring() {
        resetTimer();
    }

    private void resetTimer() {
        this.handler.removeCallbacks(this.timeoutRunnable);
        this.handler.postDelayed(this.timeoutRunnable, INACTIVITY_TIMEOUT);
    }

    public long getLastActivityTime() {
        return this.lastActivityTime;
    }
}

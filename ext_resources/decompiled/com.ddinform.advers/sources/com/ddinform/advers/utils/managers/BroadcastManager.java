package com.ddinform.advers.utils.managers;

import android.content.Context;
import android.content.Intent;

/* JADX INFO: loaded from: classes.dex */
public class BroadcastManager {
    private static final long MIN_BROADCAST_INTERVAL = 1000;
    private static BroadcastManager instance;
    private long lastBroadcastTime = 0;

    public static synchronized BroadcastManager getInstance() {
        if (instance == null) {
            instance = new BroadcastManager();
        }
        return instance;
    }

    public boolean shouldSendBroadcast() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.lastBroadcastTime <= MIN_BROADCAST_INTERVAL) {
            return false;
        }
        this.lastBroadcastTime = jCurrentTimeMillis;
        return true;
    }

    public void sendBroadcastIfNeeded(Context context, Intent intent) {
        if (shouldSendBroadcast()) {
            context.sendBroadcast(intent);
        }
    }
}

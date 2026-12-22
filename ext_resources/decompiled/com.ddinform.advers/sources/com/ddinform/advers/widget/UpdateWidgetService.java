package com.ddinform.advers.widget;

import android.app.Service;
import android.appwidget.AppWidgetManager;
import android.content.ComponentName;
import android.content.Intent;
import android.os.IBinder;
import android.widget.RemoteViews;
import com.ddinform.advers.R;
import java.util.Random;

/* JADX INFO: loaded from: classes.dex */
public class UpdateWidgetService extends Service {
    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        String str = "R: " + new Random().nextInt(100);
        RemoteViews remoteViews = new RemoteViews(getPackageName(), R.layout.widget_advers);
        remoteViews.setTextViewText(R.id.tvWidget, str);
        AppWidgetManager.getInstance(this).updateAppWidget(new ComponentName(this, (Class<?>) AdversWidget.class), remoteViews);
        return super.onStartCommand(intent, i, i2);
    }
}

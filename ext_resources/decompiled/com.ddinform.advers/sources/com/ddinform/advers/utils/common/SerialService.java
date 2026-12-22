package com.ddinform.advers.utils.common;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.Intent;
import android.os.Binder;
import android.os.Build;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.util.Log;
import androidx.core.app.NotificationCompat;
import androidx.core.content.ContextCompat;
import com.ddinform.advers.MainActivity$$ExternalSyntheticApiModelOutline0;
import com.ddinform.advers.R;
import java.io.IOException;
import java.util.LinkedList;
import java.util.Queue;

/* JADX INFO: loaded from: classes.dex */
public class SerialService extends Service implements SerialListener {
    private static final String TAG = "SerialService";
    private boolean connected;
    private SerialListener listener;
    public SerialSocket socket;
    private final Handler mainLooper = new Handler(Looper.getMainLooper());
    private final IBinder binder = new SerialBinder();
    private final Queue<QueueItem> queue1 = new LinkedList();
    private final Queue<QueueItem> queue2 = new LinkedList();

    private enum QueueType {
        Connect,
        ConnectError,
        Read,
        IoError
    }

    public class SerialBinder extends Binder {
        public SerialBinder() {
        }

        public SerialService getService() {
            return SerialService.this;
        }
    }

    private static class QueueItem {
        byte[] data;
        Exception e;
        QueueType type;

        QueueItem(QueueType queueType, byte[] bArr, Exception exc) {
            this.type = queueType;
            this.data = bArr;
            this.e = exc;
        }
    }

    @Override // android.app.Service
    public void onDestroy() {
        cancelNotification();
        disconnect();
        super.onDestroy();
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return this.binder;
    }

    public void connect(SerialSocket serialSocket) throws IOException {
        Log.d(TAG, "connect ");
        serialSocket.connect(this);
        this.socket = serialSocket;
        this.connected = true;
    }

    public void disconnect() {
        this.connected = false;
        cancelNotification();
        SerialSocket serialSocket = this.socket;
        if (serialSocket != null) {
            serialSocket.disconnect();
            this.socket = null;
        }
    }

    public void write(byte[] bArr) throws IOException {
        if (!this.connected) {
            throw new IOException("not connected");
        }
        this.socket.write(bArr);
    }

    public void attach(SerialListener serialListener) {
        if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
            throw new IllegalArgumentException("not in main thread");
        }
        cancelNotification();
        synchronized (this) {
            this.listener = serialListener;
        }
        for (QueueItem queueItem : this.queue1) {
            int iOrdinal = queueItem.type.ordinal();
            if (iOrdinal == 0) {
                serialListener.onSerialConnect();
            } else if (iOrdinal == 1) {
                serialListener.onSerialConnectError(queueItem.e);
            } else if (iOrdinal == 2) {
                serialListener.onSerialRead(queueItem.data);
            } else if (iOrdinal == 3) {
                serialListener.onSerialIoError(queueItem.e);
            }
        }
        for (QueueItem queueItem2 : this.queue2) {
            int iOrdinal2 = queueItem2.type.ordinal();
            if (iOrdinal2 == 0) {
                serialListener.onSerialConnect();
            } else if (iOrdinal2 == 1) {
                serialListener.onSerialConnectError(queueItem2.e);
            } else if (iOrdinal2 == 2) {
                serialListener.onSerialRead(queueItem2.data);
            } else if (iOrdinal2 == 3) {
                serialListener.onSerialIoError(queueItem2.e);
            }
        }
        this.queue1.clear();
        this.queue2.clear();
    }

    public void detach() {
        if (this.connected) {
            this.listener = null;
        }
    }

    private void createNotification() {
        String str;
        if (Build.VERSION.SDK_INT >= 26) {
            NotificationChannel notificationChannelM = MainActivity$$ExternalSyntheticApiModelOutline0.m(Constants.NOTIFICATION_CHANNEL, "Background service", 2);
            notificationChannelM.setShowBadge(false);
            ((NotificationManager) getSystemService("notification")).createNotificationChannel(notificationChannelM);
        }
        Intent action = new Intent().setAction(Constants.INTENT_ACTION_DISCONNECT);
        Intent intentAddCategory = new Intent().setClassName(this, Constants.INTENT_CLASS_MAIN_ACTIVITY).setAction("android.intent.action.MAIN").addCategory("android.intent.category.LAUNCHER");
        PendingIntent broadcast = PendingIntent.getBroadcast(this, 1, action, 134217728);
        PendingIntent activity = PendingIntent.getActivity(this, 1, intentAddCategory, 134217728);
        NotificationCompat.Builder contentTitle = new NotificationCompat.Builder(this, Constants.NOTIFICATION_CHANNEL).setSmallIcon(R.drawable.ic_notification).setColor(ContextCompat.getColor(this, R.color.colorPrimary)).setContentTitle(getResources().getString(R.string.app_name));
        if (this.socket != null) {
            str = "Connected to " + this.socket.getName();
        } else {
            str = "Background Service";
        }
        startForeground(1001, contentTitle.setContentText(str).setContentIntent(activity).setOngoing(true).addAction(new NotificationCompat.Action(R.drawable.ic_clear_white_24dp, "Disconnect", broadcast)).build());
    }

    private void cancelNotification() {
        stopForeground(true);
    }

    @Override // com.ddinform.advers.utils.common.SerialListener
    public void onSerialConnect() {
        if (this.connected) {
            synchronized (this) {
                if (this.listener != null) {
                    this.mainLooper.post(new Runnable() { // from class: com.ddinform.advers.utils.common.SerialService$$ExternalSyntheticLambda4
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f$0.m1054xbca10edb();
                        }
                    });
                } else {
                    this.queue2.add(new QueueItem(QueueType.Connect, null, null));
                }
            }
        }
    }

    /* JADX INFO: renamed from: lambda$onSerialConnect$0$com-ddinform-advers-utils-common-SerialService, reason: not valid java name */
    /* synthetic */ void m1054xbca10edb() {
        SerialListener serialListener = this.listener;
        if (serialListener != null) {
            serialListener.onSerialConnect();
        } else {
            this.queue1.add(new QueueItem(QueueType.Connect, null, null));
        }
    }

    @Override // com.ddinform.advers.utils.common.SerialListener
    public void onSerialConnectError(final Exception exc) {
        if (this.connected) {
            synchronized (this) {
                if (this.listener != null) {
                    this.mainLooper.post(new Runnable() { // from class: com.ddinform.advers.utils.common.SerialService$$ExternalSyntheticLambda6
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f$0.m1055xcb45a8c6(exc);
                        }
                    });
                } else {
                    this.queue2.add(new QueueItem(QueueType.ConnectError, null, exc));
                    cancelNotification();
                    disconnect();
                }
            }
        }
    }

    /* JADX INFO: renamed from: lambda$onSerialConnectError$1$com-ddinform-advers-utils-common-SerialService, reason: not valid java name */
    /* synthetic */ void m1055xcb45a8c6(Exception exc) {
        SerialListener serialListener = this.listener;
        if (serialListener != null) {
            serialListener.onSerialConnectError(exc);
            return;
        }
        this.queue1.add(new QueueItem(QueueType.ConnectError, null, exc));
        cancelNotification();
        disconnect();
    }

    @Override // com.ddinform.advers.utils.common.SerialListener
    public void onSerialRead(final byte[] bArr) {
        if (this.connected) {
            synchronized (this) {
                if (this.listener != null) {
                    this.mainLooper.post(new Runnable() { // from class: com.ddinform.advers.utils.common.SerialService$$ExternalSyntheticLambda3
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f$0.m1057xd9f4274d(bArr);
                        }
                    });
                } else {
                    this.queue2.add(new QueueItem(QueueType.Read, bArr, null));
                }
            }
        }
    }

    /* JADX INFO: renamed from: lambda$onSerialRead$2$com-ddinform-advers-utils-common-SerialService, reason: not valid java name */
    /* synthetic */ void m1057xd9f4274d(byte[] bArr) {
        SerialListener serialListener = this.listener;
        if (serialListener != null) {
            serialListener.onSerialRead(bArr);
        } else {
            this.queue1.add(new QueueItem(QueueType.Read, bArr, null));
        }
    }

    @Override // com.ddinform.advers.utils.common.SerialListener
    public void onSerialIoError(final Exception exc) {
        if (this.connected) {
            synchronized (this) {
                if (this.listener != null) {
                    this.mainLooper.post(new Runnable() { // from class: com.ddinform.advers.utils.common.SerialService$$ExternalSyntheticLambda5
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f$0.m1056x12fc53e0(exc);
                        }
                    });
                } else {
                    this.queue2.add(new QueueItem(QueueType.IoError, null, exc));
                    cancelNotification();
                    disconnect();
                }
            }
        }
    }

    /* JADX INFO: renamed from: lambda$onSerialIoError$3$com-ddinform-advers-utils-common-SerialService, reason: not valid java name */
    /* synthetic */ void m1056x12fc53e0(Exception exc) {
        SerialListener serialListener = this.listener;
        if (serialListener != null) {
            serialListener.onSerialIoError(exc);
            return;
        }
        this.queue1.add(new QueueItem(QueueType.IoError, null, exc));
        cancelNotification();
        disconnect();
    }
}

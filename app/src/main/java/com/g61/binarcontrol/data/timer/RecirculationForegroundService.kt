package com.g61.binarcontrol.data.timer

import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.Service
import android.content.Context
import android.content.Intent
import android.content.pm.ServiceInfo
import android.os.Build
import android.os.IBinder
import com.g61.binarcontrol.R

interface RecirculationForegroundServiceController {
    fun startWaiting(durationMinutes: Int): Boolean
    fun showCountdown(remainingSeconds: Long)
    fun showStopPending()
    fun stop()
}

object NoOpRecirculationForegroundServiceController :
    RecirculationForegroundServiceController {
    override fun startWaiting(durationMinutes: Int): Boolean = true
    override fun showCountdown(remainingSeconds: Long) = Unit
    override fun showStopPending() = Unit
    override fun stop() = Unit
}

class AndroidRecirculationForegroundServiceController(
    context: Context,
) : RecirculationForegroundServiceController {
    private val appContext = context.applicationContext
    private var serviceStarted = false

    override fun startWaiting(durationMinutes: Int): Boolean {
        val intent = serviceIntent(RecirculationForegroundService.ACTION_WAITING)
            .putExtra(RecirculationForegroundService.EXTRA_DURATION_MINUTES, durationMinutes)
        return runCatching {
            appContext.startForegroundService(intent)
            serviceStarted = true
            true
        }.getOrDefault(false)
    }

    override fun showCountdown(remainingSeconds: Long) {
        sendUpdate(
            RecirculationForegroundService.ACTION_COUNTDOWN,
            RecirculationForegroundService.EXTRA_REMAINING_SECONDS,
            remainingSeconds,
        )
    }

    override fun showStopPending() {
        sendUpdate(RecirculationForegroundService.ACTION_STOP_PENDING)
    }

    override fun stop() {
        if (!serviceStarted) return
        runCatching {
            appContext.stopService(serviceIntent(RecirculationForegroundService.ACTION_STOP))
        }
        serviceStarted = false
    }

    private fun sendUpdate(
        action: String,
        extraKey: String? = null,
        extraValue: Long = 0L,
    ) {
        if (!serviceStarted) return
        val intent = serviceIntent(action)
        if (extraKey != null) intent.putExtra(extraKey, extraValue)
        runCatching { appContext.startService(intent) }
    }

    private fun serviceIntent(action: String) =
        Intent(appContext, RecirculationForegroundService::class.java).setAction(action)
}

class RecirculationForegroundService : Service() {
    private val notificationManager by lazy {
        getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
    }

    override fun onCreate() {
        super.onCreate()
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            notificationManager.createNotificationChannel(
                NotificationChannel(
                    CHANNEL_ID,
                    getString(R.string.recirculation_notification_channel),
                    NotificationManager.IMPORTANCE_LOW,
                ).apply {
                    description = getString(R.string.recirculation_notification_description)
                },
            )
        }
    }

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        when (intent?.action) {
            ACTION_WAITING -> startAsForeground(
                notification(
                    text = getString(
                        R.string.recirculation_waiting_notification,
                        intent.getIntExtra(EXTRA_DURATION_MINUTES, 0),
                    ),
                ),
            )

            ACTION_COUNTDOWN -> notificationManager.notify(
                NOTIFICATION_ID,
                notification(
                    text = getString(
                        R.string.recirculation_remaining_notification,
                        formatRemainingTime(intent.getLongExtra(EXTRA_REMAINING_SECONDS, 0L)),
                    ),
                ),
            )

            ACTION_STOP_PENDING -> notificationManager.notify(
                NOTIFICATION_ID,
                notification(text = getString(R.string.recirculation_stopping_notification)),
            )

            ACTION_STOP -> {
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N) {
                    stopForeground(STOP_FOREGROUND_REMOVE)
                } else {
                    @Suppress("DEPRECATION")
                    stopForeground(true)
                }
                stopSelf(startId)
            }
        }
        return START_NOT_STICKY
    }

    private fun startAsForeground(notification: Notification) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
            startForeground(
                NOTIFICATION_ID,
                notification,
                ServiceInfo.FOREGROUND_SERVICE_TYPE_CONNECTED_DEVICE,
            )
        } else {
            startForeground(NOTIFICATION_ID, notification)
        }
    }

    private fun notification(text: String): Notification =
        Notification.Builder(this, CHANNEL_ID)
            .setSmallIcon(R.drawable.ic_pump_notification)
            .setContentTitle(getString(R.string.recirculation_notification_title))
            .setContentText(text)
            .setCategory(Notification.CATEGORY_SERVICE)
            .setOngoing(true)
            .setOnlyAlertOnce(true)
            .build()

    private fun formatRemainingTime(totalSeconds: Long): String {
        val seconds = totalSeconds.coerceAtLeast(0L)
        return "%02d:%02d".format(seconds / 60L, seconds % 60L)
    }

    override fun onBind(intent: Intent?): IBinder? = null

    companion object {
        const val ACTION_WAITING = "com.g61.binarcontrol.timer.WAITING"
        const val ACTION_COUNTDOWN = "com.g61.binarcontrol.timer.COUNTDOWN"
        const val ACTION_STOP_PENDING = "com.g61.binarcontrol.timer.STOP_PENDING"
        const val ACTION_STOP = "com.g61.binarcontrol.timer.STOP"
        const val EXTRA_DURATION_MINUTES = "duration_minutes"
        const val EXTRA_REMAINING_SECONDS = "remaining_seconds"

        private const val CHANNEL_ID = "recirculation_timer"
        private const val NOTIFICATION_ID = 7401
    }
}

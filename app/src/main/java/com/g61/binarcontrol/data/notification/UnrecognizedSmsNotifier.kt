package com.g61.binarcontrol.data.notification

import android.Manifest
import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.content.pm.PackageManager
import android.os.Build
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import androidx.core.content.ContextCompat
import com.g61.binarcontrol.R

fun interface UnrecognizedSmsNotifier {
    fun show(preview: String)
}

object NoOpUnrecognizedSmsNotifier : UnrecognizedSmsNotifier {
    override fun show(preview: String) = Unit
}

class AndroidUnrecognizedSmsNotifier(context: Context) : UnrecognizedSmsNotifier {
    private val appContext = context.applicationContext
    private val notificationManager = NotificationManagerCompat.from(appContext)

    init {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val systemManager = appContext.getSystemService(NotificationManager::class.java)
            systemManager?.createNotificationChannel(
                NotificationChannel(
                    CHANNEL_ID,
                    appContext.getString(R.string.unrecognized_sms_notification_channel),
                    NotificationManager.IMPORTANCE_DEFAULT,
                ).apply {
                    description = appContext.getString(
                        R.string.unrecognized_sms_notification_channel_description,
                    )
                },
            )
        }
    }

    override fun show(preview: String) {
        if (preview.isBlank() || !hasNotificationPermission()) return
        if (!notificationManager.areNotificationsEnabled()) return

        val body = preview.substringAfter('\n', preview)
        val notification = NotificationCompat.Builder(appContext, CHANNEL_ID)
            .setSmallIcon(R.drawable.ic_pump_notification)
            .setContentTitle(appContext.getString(R.string.unrecognized_sms_notification_title))
            .setContentText(body)
            .setStyle(NotificationCompat.BigTextStyle().bigText(body))
            .setCategory(NotificationCompat.CATEGORY_MESSAGE)
            .setVisibility(NotificationCompat.VISIBILITY_PRIVATE)
            .setAutoCancel(true)
            .build()

        runCatching {
            notificationManager.notify(NOTIFICATION_ID, notification)
        }
    }

    private fun hasNotificationPermission(): Boolean =
        Build.VERSION.SDK_INT < Build.VERSION_CODES.TIRAMISU ||
            ContextCompat.checkSelfPermission(
                appContext,
                Manifest.permission.POST_NOTIFICATIONS,
            ) == PackageManager.PERMISSION_GRANTED

    private companion object {
        const val CHANNEL_ID = "unrecognized_modem_sms"
        const val NOTIFICATION_ID = 7402
    }
}

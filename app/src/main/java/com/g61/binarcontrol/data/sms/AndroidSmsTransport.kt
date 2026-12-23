package com.g61.binarcontrol.data.sms

import android.Manifest
import android.annotation.SuppressLint
import android.app.Activity
import android.app.PendingIntent
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import android.provider.Telephony
import android.telephony.SmsManager
import android.telephony.SubscriptionManager

/**
 * Process-local bridge from manifest receivers (SMS status / incoming SMS) to the
 * active transport listener. Raw SMS text and sender numbers are never persisted.
 */
internal object SmsEventBus {
    private var listener: ((SmsTransportEvent) -> Unit)? = null
    private val queued = ArrayDeque<SmsTransportEvent>()

    @Synchronized
    fun setListener(listener: ((SmsTransportEvent) -> Unit)?) {
        this.listener = listener
        if (listener == null) return
        val pending = queued.toList()
        queued.clear()
        pending.forEach { event -> dispatch(listener, event) }
    }

    @Synchronized
    fun publish(event: SmsTransportEvent) {
        val current = listener
        if (current != null) {
            dispatch(current, event)
        } else {
            if (queued.size >= MAX_QUEUED) queued.removeFirst()
            queued.addLast(event)
        }
    }

    private fun dispatch(listener: ((SmsTransportEvent) -> Unit), event: SmsTransportEvent) {
        listener(event)
    }

    private const val MAX_QUEUED = 16
}

class AndroidSmsTransport(context: Context) : SmsTransport {
    private val appContext = context.applicationContext

    override fun setListener(listener: ((SmsTransportEvent) -> Unit)?) {
        SmsEventBus.setListener(listener)
    }

    @SuppressLint("MissingPermission", "UnspecifiedImmutableFlag")
    override fun send(
        dispatchId: Long,
        phone: String,
        commands: List<String>,
        simSlot: Int,
    ): SmsSendResult {
        if (!hasPermission(Manifest.permission.SEND_SMS) ||
            !hasPermission(Manifest.permission.RECEIVE_SMS)
        ) {
            return SmsSendResult.Rejected(SmsRejectReason.MISSING_PERMISSIONS)
        }
        val normalizedPhone = normalizePhone(phone)
            ?: return SmsSendResult.Rejected(SmsRejectReason.INVALID_PHONE)
        if (commands.isEmpty()) return SmsSendResult.Rejected(SmsRejectReason.UNAVAILABLE)

        val manager = obtainSmsManager(simSlot)
            ?: return SmsSendResult.Rejected(SmsRejectReason.UNAVAILABLE)
        return try {
            commands.forEachIndexed { index, command ->
                val sentIntent = buildPendingIntent(
                    dispatchId = dispatchId,
                    partIndex = index,
                    mode = MODE_SENT,
                    action = ACTION_SMS_SENT,
                )
                val deliveredIntent = buildPendingIntent(
                    dispatchId = dispatchId,
                    partIndex = index,
                    mode = MODE_DELIVERED,
                    action = ACTION_SMS_DELIVERED,
                )
                manager.sendTextMessage(
                    normalizedPhone,
                    null,
                    command,
                    sentIntent,
                    deliveredIntent,
                )
            }
            SmsSendResult.Accepted
        } catch (e: SecurityException) {
            SmsSendResult.Rejected(SmsRejectReason.MISSING_PERMISSIONS)
        } catch (e: IllegalArgumentException) {
            SmsSendResult.Rejected(SmsRejectReason.INVALID_PHONE)
        } catch (e: Exception) {
            SmsSendResult.Rejected(SmsRejectReason.UNAVAILABLE)
        }
    }

    override fun release() {
        SmsEventBus.setListener(null)
    }

    private fun hasPermission(permission: String): Boolean =
        appContext.checkSelfPermission(permission) == PackageManager.PERMISSION_GRANTED

    private fun normalizePhone(phone: String): String? {
        val cleaned = phone.trim().filter { it.isDigit() || it == '+' }
        val digits = cleaned.filter(Char::isDigit)
        if (digits.length !in MIN_PHONE_DIGITS..MAX_PHONE_DIGITS) return null
        if (cleaned.indexOf('+') > 0) return null
        return cleaned
    }

    private fun obtainSmsManager(simSlot: Int): SmsManager? {
        val subscriptionId = findSubscriptionId(simSlot)
        return try {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
                val base = appContext.getSystemService(SmsManager::class.java) ?: return null
                if (subscriptionId != null) base.createForSubscriptionId(subscriptionId) else base
            } else {
                if (subscriptionId != null) {
                    SmsManager.getSmsManagerForSubscriptionId(subscriptionId)
                } else {
                    SmsManager.getDefault()
                }
            }
        } catch (e: Exception) {
            null
        }
    }

    private fun findSubscriptionId(simSlot: Int): Int? {
        if (!hasPermission(Manifest.permission.READ_PHONE_STATE)) return null
        return try {
            val manager = appContext.getSystemService(SubscriptionManager::class.java) ?: return null
            manager.activeSubscriptionInfoList
                ?.firstOrNull { it.simSlotIndex == simSlot - 1 }
                ?.subscriptionId
        } catch (e: SecurityException) {
            null
        }
    }

    private fun buildPendingIntent(
        dispatchId: Long,
        partIndex: Int,
        mode: String,
        action: String,
    ): PendingIntent {
        val intent = Intent(appContext, SmsStatusReceiver::class.java).apply {
            this.action = action
            putExtra(EXTRA_DISPATCH_ID, dispatchId)
            putExtra(EXTRA_PART_INDEX, partIndex)
            putExtra(EXTRA_MODE, mode)
        }
        val flags = PendingIntent.FLAG_UPDATE_CURRENT or
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) PendingIntent.FLAG_MUTABLE else 0
        val requestCode = ((dispatchId * 31L + partIndex * 2L +
            if (mode == MODE_DELIVERED) 1L else 0L) and 0x7fffffff).toInt()
        return PendingIntent.getBroadcast(appContext, requestCode, intent, flags)
    }

    companion object {
        const val ACTION_SMS_SENT = "com.g61.binarcontrol.action.SMS_SENT"
        const val ACTION_SMS_DELIVERED = "com.g61.binarcontrol.action.SMS_DELIVERED"
        const val EXTRA_DISPATCH_ID = "dispatch_id"
        const val EXTRA_PART_INDEX = "part_index"
        const val EXTRA_MODE = "mode"
        const val MODE_SENT = "sent"
        const val MODE_DELIVERED = "delivered"
        private const val MIN_PHONE_DIGITS = 10
        private const val MAX_PHONE_DIGITS = 15
    }
}

/** Receives SMS_SENT / SMS_DELIVERED from explicit PendingIntents. Never exported. */
class SmsStatusReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        val dispatchId = intent.getLongExtra(AndroidSmsTransport.EXTRA_DISPATCH_ID, -1L)
        if (dispatchId < 0L) return
        val partIndex = intent.getIntExtra(AndroidSmsTransport.EXTRA_PART_INDEX, 0)
        when (intent.getStringExtra(AndroidSmsTransport.EXTRA_MODE)) {
            AndroidSmsTransport.MODE_SENT -> {
                SmsEventBus.publish(
                    SmsTransportEvent.Sent(
                        dispatchId = dispatchId,
                        partIndex = partIndex,
                        success = resultCode == Activity.RESULT_OK,
                        resultCode = resultCode,
                    ),
                )
            }

            AndroidSmsTransport.MODE_DELIVERED -> {
                SmsEventBus.publish(
                    SmsTransportEvent.Delivered(
                        dispatchId = dispatchId,
                        partIndex = partIndex,
                        success = resultCode == Activity.RESULT_OK,
                    ),
                )
            }
        }
    }
}

/** Receives incoming SMS. Only the sender and body are forwarded in memory. */
class SmsIncomingReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        if (intent.action != Telephony.Sms.Intents.SMS_RECEIVED_ACTION) return
        val messages = try {
            Telephony.Sms.Intents.getMessagesFromIntent(intent)
        } catch (e: Exception) {
            null
        } ?: return
        if (messages.isEmpty()) return
        val sender = messages.firstNotNullOfOrNull { it.originatingAddress } ?: ""
        val body = messages.joinToString("") { it.messageBody.orEmpty() }
        if (body.isBlank()) return
        SmsEventBus.publish(SmsTransportEvent.Incoming(sender, body))
    }
}

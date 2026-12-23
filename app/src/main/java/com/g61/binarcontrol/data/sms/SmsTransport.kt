package com.g61.binarcontrol.data.sms

enum class SmsRejectReason {
    MISSING_PERMISSIONS,
    INVALID_PHONE,
    UNAVAILABLE,
}

sealed interface SmsSendResult {
    data object Accepted : SmsSendResult
    data class Rejected(val reason: SmsRejectReason) : SmsSendResult
}

sealed interface SmsTransportEvent {
    data class Sent(
        val dispatchId: Long,
        val partIndex: Int,
        val success: Boolean,
        val resultCode: Int,
    ) : SmsTransportEvent

    data class Delivered(
        val dispatchId: Long,
        val partIndex: Int,
        val success: Boolean,
    ) : SmsTransportEvent

    /** Sender and body are delivered only to the in-memory listener and are never logged. */
    data class Incoming(
        val sender: String,
        val body: String,
    ) : SmsTransportEvent
}

interface SmsTransport {
    fun setListener(listener: ((SmsTransportEvent) -> Unit)?)
    fun send(
        dispatchId: Long,
        phone: String,
        commands: List<String>,
        simSlot: Int,
    ): SmsSendResult

    fun release()
}

object UnavailableSmsTransport : SmsTransport {
    override fun setListener(listener: ((SmsTransportEvent) -> Unit)?) = Unit

    override fun send(
        dispatchId: Long,
        phone: String,
        commands: List<String>,
        simSlot: Int,
    ): SmsSendResult = SmsSendResult.Rejected(SmsRejectReason.UNAVAILABLE)

    override fun release() = Unit
}

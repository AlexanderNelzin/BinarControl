package com.g61.binarcontrol

import com.g61.binarcontrol.data.sms.SmsRejectReason
import com.g61.binarcontrol.data.sms.SmsSendResult
import com.g61.binarcontrol.data.sms.SmsTransport
import com.g61.binarcontrol.data.sms.SmsTransportEvent

internal class FakeSmsTransport : SmsTransport {
    data class SentSms(
        val dispatchId: Long,
        val phone: String,
        val commands: List<String>,
        val simSlot: Int,
    )

    var nextResult: SmsSendResult = SmsSendResult.Accepted
    val sent = mutableListOf<SentSms>()
    private var listener: ((SmsTransportEvent) -> Unit)? = null

    override fun setListener(listener: ((SmsTransportEvent) -> Unit)?) {
        this.listener = listener
    }

    override fun send(
        dispatchId: Long,
        phone: String,
        commands: List<String>,
        simSlot: Int,
    ): SmsSendResult {
        sent += SentSms(dispatchId, phone, commands, simSlot)
        return nextResult
    }

    override fun release() {
        listener = null
    }

    fun emitSent(
        dispatchId: Long,
        partIndex: Int = 0,
        success: Boolean = true,
        resultCode: Int = 0,
    ) {
        listener?.invoke(SmsTransportEvent.Sent(dispatchId, partIndex, success, resultCode))
    }

    fun emitDelivered(dispatchId: Long, partIndex: Int = 0, success: Boolean = true) {
        listener?.invoke(SmsTransportEvent.Delivered(dispatchId, partIndex, success))
    }

    fun emitIncoming(sender: String, body: String) {
        listener?.invoke(SmsTransportEvent.Incoming(sender, body))
    }

    fun reject(reason: SmsRejectReason) {
        nextResult = SmsSendResult.Rejected(reason)
    }
}

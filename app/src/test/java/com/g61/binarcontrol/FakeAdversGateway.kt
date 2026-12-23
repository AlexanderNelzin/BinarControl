package com.g61.binarcontrol

import com.g61.binarcontrol.data.DeviceCredentials
import com.g61.binarcontrol.data.InMemoryDeviceCredentialsStore
import com.g61.binarcontrol.data.network.AdversGateway
import com.g61.binarcontrol.data.network.AdversGatewayEvent
import com.g61.binarcontrol.data.network.AdversServerMessage
import com.g61.binarcontrol.data.network.HeaterCommand
import com.g61.binarcontrol.data.network.SessionValidationResult
import com.g61.binarcontrol.ui.BinarControlViewModel

internal class FakeAdversGateway : AdversGateway {
    var validationResult = SessionValidationResult(
        httpCode = 200,
        isValid = true,
        message = "REST-проверка успешна",
    )
    var validatedDeviceId: String? = null
    var validatedSessionToken: String? = null
    var connectedDeviceId: String? = null
    var requestedStateDeviceId: String? = null
    var acceptCommands = true
    val sentCommands = mutableListOf<HeaterCommand>()

    private var listener: ((AdversGatewayEvent) -> Unit)? = null

    override fun validateSession(
        deviceId: String,
        sessionToken: String,
        callback: (SessionValidationResult) -> Unit,
    ) {
        validatedDeviceId = deviceId
        validatedSessionToken = sessionToken
        callback(validationResult)
    }

    override fun connect(deviceId: String, listener: (AdversGatewayEvent) -> Unit) {
        connectedDeviceId = deviceId
        this.listener = listener
        listener(AdversGatewayEvent.Connected)
    }

    override fun requestCurrentState(deviceId: String): Boolean {
        requestedStateDeviceId = deviceId
        return connectedDeviceId != null
    }

    override fun send(command: HeaterCommand): Boolean {
        sentCommands += command
        return acceptCommands
    }

    override fun disconnect() {
        listener = null
        connectedDeviceId = null
    }

    fun emitStage(
        stage: String,
        temperatureC: Int? = null,
        voltageDecivolts: Int? = null,
    ) {
        listener?.invoke(
            AdversGatewayEvent.Message(
                AdversServerMessage(
                    stage = stage,
                    temperatureC = temperatureC,
                    voltageDecivolts = voltageDecivolts,
                ),
            ),
        )
    }

    fun emitDisconnected() {
        listener?.invoke(AdversGatewayEvent.Disconnected)
    }

    fun emitCommandReceived() {
        listener?.invoke(
            AdversGatewayEvent.Message(
                AdversServerMessage(command = "received", dataCode = 200),
            ),
        )
    }
}

internal fun connectedViewModel(gateway: FakeAdversGateway): BinarControlViewModel {
    val credentialsStore = InMemoryDeviceCredentialsStore().apply {
        save(DeviceCredentials(deviceId = "12345", sessionToken = "test-session-token"))
    }
    return BinarControlViewModel(
        credentialsStore = credentialsStore,
        adversGateway = gateway,
    ).also {
        it.connectToDevice()
        gateway.emitStage(stage = "ready")
    }
}

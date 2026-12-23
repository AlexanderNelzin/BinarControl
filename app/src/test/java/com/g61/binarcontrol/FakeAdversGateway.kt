package com.g61.binarcontrol

import com.g61.binarcontrol.data.CommunicationSettingsStore
import com.g61.binarcontrol.data.DeviceCredentials
import com.g61.binarcontrol.data.InMemoryCommunicationSettingsStore
import com.g61.binarcontrol.data.InMemoryDeviceCredentialsStore
import com.g61.binarcontrol.data.CommandScheduler
import com.g61.binarcontrol.data.network.AdversGateway
import com.g61.binarcontrol.data.network.AdversGatewayEvent
import com.g61.binarcontrol.data.network.AdversServerMessage
import com.g61.binarcontrol.data.network.BoilerSettings
import com.g61.binarcontrol.data.network.HeaterCommand
import com.g61.binarcontrol.data.network.SessionValidationResult
import com.g61.binarcontrol.data.network.SettingsFetchResult
import com.g61.binarcontrol.data.sms.SmsTransport
import com.g61.binarcontrol.data.timer.RecirculationForegroundServiceController
import com.g61.binarcontrol.data.timer.NoOpRecirculationForegroundServiceController
import com.g61.binarcontrol.ui.BinarControlViewModel

internal class FakeAdversGateway : AdversGateway {
    var validationResult = SessionValidationResult(
        httpCode = 200,
        isValid = true,
        message = "REST-проверка успешна",
    )
    var settingsResult = SettingsFetchResult(
        httpCode = 200,
        isSuccess = true,
        message = "Настройки котла получены",
        settings = BoilerSettings(
            workTimeMinutes = 20,
            preheaterTemperatureC = 75,
            warmupMode = "auto",
            warmupTemperatureC = 70,
            furnaceTemperatureC = 85,
        ),
    )
    var validatedDeviceId: String? = null
    var validatedSessionToken: String? = null
    var validationAttempts = 0
    var connectAttempts = 0
    var connectedDeviceId: String? = null
    var requestedStateDeviceId: String? = null
    var requestedSettingsDeviceId: String? = null
    var requestedSettingsToken: String? = null
    var settingsRequests = 0
    var acceptCommands = true
    var autoRespondValidation = true
    val sentCommands = mutableListOf<HeaterCommand>()
    val validationCallbacks = mutableListOf<(SessionValidationResult) -> Unit>()
    val settingsCallbacks = mutableListOf<(SettingsFetchResult) -> Unit>()
    val listeners = mutableListOf<(AdversGatewayEvent) -> Unit>()

    private var listener: ((AdversGatewayEvent) -> Unit)? = null

    override fun validateSession(
        deviceId: String,
        sessionToken: String,
        callback: (SessionValidationResult) -> Unit,
    ) {
        validatedDeviceId = deviceId
        validatedSessionToken = sessionToken
        validationAttempts++
        validationCallbacks += callback
        if (autoRespondValidation) callback(validationResult)
    }

    override fun connect(deviceId: String, listener: (AdversGatewayEvent) -> Unit) {
        connectedDeviceId = deviceId
        connectAttempts++
        this.listener = listener
        listeners += listener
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

    override fun requestSettings(
        deviceId: String,
        sessionToken: String,
        callback: (SettingsFetchResult) -> Unit,
    ) {
        settingsRequests++
        requestedSettingsDeviceId = deviceId
        requestedSettingsToken = sessionToken
        settingsCallbacks += callback
        callback(settingsResult)
    }

    override fun disconnect() {
        listener = null
        connectedDeviceId = null
    }

    fun emitStage(
        stage: String,
        temperatureC: Int? = null,
        voltageDecivolts: Int? = null,
        lastActivity: String? = null,
    ) {
        listener?.invoke(
            AdversGatewayEvent.Message(
                AdversServerMessage(
                    stage = stage,
                    temperatureC = temperatureC,
                    voltageDecivolts = voltageDecivolts,
                    lastActivity = lastActivity,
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

internal fun connectedViewModel(
    gateway: FakeAdversGateway,
    smsTransport: SmsTransport? = null,
    scheduler: CommandScheduler? = null,
    communicationStore: CommunicationSettingsStore = InMemoryCommunicationSettingsStore(),
    recirculationServiceController: RecirculationForegroundServiceController =
        NoOpRecirculationForegroundServiceController,
    nowMs: () -> Long = { System.currentTimeMillis() },
): BinarControlViewModel {
    val credentialsStore = InMemoryDeviceCredentialsStore().apply {
        save(DeviceCredentials(deviceId = "12345", sessionToken = "test-session-token"))
    }
    return BinarControlViewModel(
        credentialsStore = credentialsStore,
        communicationStore = communicationStore,
        adversGateway = gateway,
        smsTransport = smsTransport ?: com.g61.binarcontrol.data.sms.UnavailableSmsTransport,
        commandScheduler = scheduler ?: FakeCommandScheduler(),
        recirculationServiceController = recirculationServiceController,
        nowMs = nowMs,
    ).also {
        it.connectToDevice()
        gateway.emitStage(stage = "ready")
    }
}

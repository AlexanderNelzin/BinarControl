package com.g61.binarcontrol.data.network

enum class HeaterCommand(val wireValue: String) {
    START_HEATER("start_heater"),
    START_CIRCULATION("start_circulation"),
    STOP("stop"),
}

data class SessionValidationResult(
    val httpCode: Int,
    val isValid: Boolean,
    val message: String,
    val refreshedSessionToken: String? = null,
)

data class BoilerSettings(
    val workTimeMinutes: Int? = null,
    val workTimeUnlimited: Boolean = false,
    val preheaterTemperatureC: Int? = null,
    val warmupMode: String? = null,
    val warmupTemperatureC: Int? = null,
    val warmupCirculationWait: Int? = null,
    val circulationEngine: Int? = null,
    val furnaceOn: Int? = null,
    val furnaceTemperatureC: Int? = null,
    val airMode: String? = null,
    val airCirculationWait: Int? = null,
    val externalStart: Int? = null,
    val engineStart: Int? = null,
)

data class SettingsFetchResult(
    val httpCode: Int,
    val isSuccess: Boolean,
    val message: String,
    val settings: BoilerSettings? = null,
    val refreshedSessionToken: String? = null,
)

data class AdversServerMessage(
    val stage: String? = null,
    val temperatureC: Int? = null,
    val voltageDecivolts: Int? = null,
    val lastActivity: String? = null,
    val command: String? = null,
    val isOnline: Boolean? = null,
    val dataCode: Int? = null,
    val dataMessage: String? = null,
)

sealed interface AdversGatewayEvent {
    data object Connected : AdversGatewayEvent
    data object Disconnected : AdversGatewayEvent
    data class Message(val value: AdversServerMessage) : AdversGatewayEvent
    data class Failure(val message: String, val httpCode: Int? = null) : AdversGatewayEvent
}

interface AdversGateway {
    fun validateSession(
        deviceId: String,
        sessionToken: String,
        callback: (SessionValidationResult) -> Unit,
    )

    fun connect(
        deviceId: String,
        listener: (AdversGatewayEvent) -> Unit,
    )

    /** Re-sends the device Id on the current socket to request a fresh state push. */
    fun requestCurrentState(deviceId: String): Boolean

    /** Returns true when OkHttp accepted the frame for sending, not when the modem executed it. */
    fun send(command: HeaterCommand): Boolean

    /** Loads the boiler settings over REST; the token never appears in the callback message. */
    fun requestSettings(
        deviceId: String,
        sessionToken: String,
        callback: (SettingsFetchResult) -> Unit,
    ) {
        callback(SettingsFetchResult(0, false, "Получение настроек не поддерживается"))
    }

    fun disconnect()
}

object UnavailableAdversGateway : AdversGateway {
    override fun validateSession(
        deviceId: String,
        sessionToken: String,
        callback: (SessionValidationResult) -> Unit,
    ) {
        callback(SessionValidationResult(0, false, "Сетевой клиент не настроен"))
    }

    override fun connect(deviceId: String, listener: (AdversGatewayEvent) -> Unit) {
        listener(AdversGatewayEvent.Failure("Сетевой клиент не настроен"))
    }

    override fun requestCurrentState(deviceId: String): Boolean = false

    override fun send(command: HeaterCommand): Boolean = false

    override fun requestSettings(
        deviceId: String,
        sessionToken: String,
        callback: (SettingsFetchResult) -> Unit,
    ) {
        callback(SettingsFetchResult(0, false, "Сетевой клиент не настроен"))
    }

    override fun disconnect() = Unit
}

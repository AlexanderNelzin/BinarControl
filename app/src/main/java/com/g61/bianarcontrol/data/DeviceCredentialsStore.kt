package com.g61.bianarcontrol.data

import android.content.Context

/**
 * Данные ручной привязки к серверу Advers (см. docs/API.md):
 * [deviceId] — FK модема (SELECTED_DEVICE), [sessionToken] — session-токен (Pairing).
 */
data class DeviceCredentials(
    val deviceId: String = "",
    val sessionToken: String = "",
)

interface DeviceCredentialsStore {
    fun load(): DeviceCredentials
    fun save(credentials: DeviceCredentials)
}

/** Хранилище в памяти: используется по умолчанию и в unit-тестах. */
class InMemoryDeviceCredentialsStore : DeviceCredentialsStore {
    private var credentials = DeviceCredentials()

    override fun load(): DeviceCredentials = credentials

    override fun save(credentials: DeviceCredentials) {
        this.credentials = credentials
    }
}

/** Локальное хранение на устройстве, чтобы не вводить данные после перезапуска. */
class SharedPreferencesDeviceCredentialsStore(context: Context) : DeviceCredentialsStore {
    private val preferences = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    override fun load(): DeviceCredentials = DeviceCredentials(
        deviceId = preferences.getString(KEY_DEVICE_ID, "").orEmpty(),
        sessionToken = preferences.getString(KEY_SESSION_TOKEN, "").orEmpty(),
    )

    override fun save(credentials: DeviceCredentials) {
        preferences.edit()
            .putString(KEY_DEVICE_ID, credentials.deviceId)
            .putString(KEY_SESSION_TOKEN, credentials.sessionToken)
            .apply()
    }

    private companion object {
        const val PREFS_NAME = "device_credentials"
        const val KEY_DEVICE_ID = "device_id"
        const val KEY_SESSION_TOKEN = "session_token"
    }
}

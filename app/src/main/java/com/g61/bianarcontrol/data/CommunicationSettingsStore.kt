package com.g61.bianarcontrol.data

import android.content.Context

/** Настройки каналов связи и SMS, сохраняемые между запусками приложения. */
data class CommunicationSettings(
    val showRecirculationButton: Boolean = true,
    val smsEconomyEnabled: Boolean = false,
    val incomingSmsCount: Int = 0,
    val remainingSms: String = "",
    val smsPackageSize: String = "",
    val smsResetDay: String = "5",
)

interface CommunicationSettingsStore {
    fun load(): CommunicationSettings
    fun save(settings: CommunicationSettings)
}

class InMemoryCommunicationSettingsStore : CommunicationSettingsStore {
    private var settings = CommunicationSettings()

    override fun load(): CommunicationSettings = settings

    override fun save(settings: CommunicationSettings) {
        this.settings = settings
    }
}

class SharedPreferencesCommunicationSettingsStore(context: Context) : CommunicationSettingsStore {
    private val preferences = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    override fun load(): CommunicationSettings = CommunicationSettings(
        showRecirculationButton = preferences.getBoolean(KEY_SHOW_RECIRCULATION, true),
        smsEconomyEnabled = preferences.getBoolean(KEY_SMS_ECONOMY, false),
        incomingSmsCount = preferences.getInt(KEY_INCOMING_SMS_COUNT, 0),
        remainingSms = preferences.getString(KEY_REMAINING_SMS, "").orEmpty(),
        smsPackageSize = preferences.getString(KEY_SMS_PACKAGE_SIZE, "").orEmpty(),
        smsResetDay = preferences.getString(KEY_SMS_RESET_DAY, "5").orEmpty(),
    )

    override fun save(settings: CommunicationSettings) {
        preferences.edit()
            .putBoolean(KEY_SHOW_RECIRCULATION, settings.showRecirculationButton)
            .putBoolean(KEY_SMS_ECONOMY, settings.smsEconomyEnabled)
            .putInt(KEY_INCOMING_SMS_COUNT, settings.incomingSmsCount)
            .putString(KEY_REMAINING_SMS, settings.remainingSms)
            .putString(KEY_SMS_PACKAGE_SIZE, settings.smsPackageSize)
            .putString(KEY_SMS_RESET_DAY, settings.smsResetDay)
            .apply()
    }

    private companion object {
        const val PREFS_NAME = "communication_settings"
        const val KEY_SHOW_RECIRCULATION = "show_recirculation"
        const val KEY_SMS_ECONOMY = "sms_economy"
        const val KEY_INCOMING_SMS_COUNT = "incoming_sms_count"
        const val KEY_REMAINING_SMS = "remaining_sms"
        const val KEY_SMS_PACKAGE_SIZE = "sms_package_size"
        const val KEY_SMS_RESET_DAY = "sms_reset_day"
    }
}

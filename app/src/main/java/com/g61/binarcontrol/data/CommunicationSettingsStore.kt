package com.g61.binarcontrol.data

import android.content.Context
import android.content.SharedPreferences

data class CommunicationSettings(
    val showRecirculationButton: Boolean = true,
    val smsEconomyEnabled: Boolean = false,
    val incomingSmsCount: Int = 0,
    val remainingSms: String = "",
    val smsPackageSize: String = "",
    val smsResetDay: String = "5",
    val modemPhone: String = "+7 900 000-00-00",
)

interface CommunicationSettingsStore {
    fun load(): CommunicationSettings

    fun save(settings: CommunicationSettings)

    /** Increments the persisted counter only for messages from the configured modem. */
    fun recordIncomingModemSms(sender: String): Int?
}

fun matchesConfiguredModemPhone(sender: String, configuredPhone: String): Boolean {
    val senderDigits = sender.filter(Char::isDigit).takeLast(MODEM_PHONE_MATCH_DIGITS)
    val phoneDigits = configuredPhone.filter(Char::isDigit).takeLast(MODEM_PHONE_MATCH_DIGITS)
    return senderDigits.length == MODEM_PHONE_MATCH_DIGITS &&
        phoneDigits.length == MODEM_PHONE_MATCH_DIGITS &&
        senderDigits == phoneDigits
}

private const val MODEM_PHONE_MATCH_DIGITS = 10
private const val DEFAULT_MODEM_PHONE = "+7 900 000-00-00"

class InMemoryCommunicationSettingsStore : CommunicationSettingsStore {
    private var settings = CommunicationSettings()

    @Synchronized
    override fun load(): CommunicationSettings = settings

    @Synchronized
    override fun save(settings: CommunicationSettings) {
        this.settings = settings.copy(
            incomingSmsCount = maxOf(settings.incomingSmsCount, this.settings.incomingSmsCount),
        )
    }

    @Synchronized
    override fun recordIncomingModemSms(sender: String): Int? {
        if (!matchesConfiguredModemPhone(sender, settings.modemPhone)) return null
        val nextCount = settings.incomingSmsCount + 1
        settings = settings.copy(incomingSmsCount = nextCount)
        return nextCount
    }
}

class SharedPreferencesCommunicationSettingsStore(context: Context) : CommunicationSettingsStore {
    private val preferences = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    override fun load(): CommunicationSettings = synchronized(preferences) {
        CommunicationSettings(
            showRecirculationButton = preferences.getBoolean(KEY_SHOW_RECIRCULATION, true),
            smsEconomyEnabled = preferences.getBoolean(KEY_SMS_ECONOMY, false),
            incomingSmsCount = preferences.getInt(KEY_INCOMING_SMS_COUNT, 0),
            remainingSms = preferences.getString(KEY_REMAINING_SMS, "").orEmpty(),
            smsPackageSize = preferences.getString(KEY_SMS_PACKAGE_SIZE, "").orEmpty(),
            smsResetDay = preferences.getString(KEY_SMS_RESET_DAY, "5").orEmpty(),
            modemPhone = preferences.getString(KEY_MODEM_PHONE, DEFAULT_MODEM_PHONE).orEmpty(),
        )
    }

    override fun save(settings: CommunicationSettings) {
        synchronized(preferences) {
            val incomingSmsCount = maxOf(
                settings.incomingSmsCount,
                preferences.getInt(KEY_INCOMING_SMS_COUNT, 0),
            )
            preferences.edit()
                .putBoolean(KEY_SHOW_RECIRCULATION, settings.showRecirculationButton)
                .putBoolean(KEY_SMS_ECONOMY, settings.smsEconomyEnabled)
                .putInt(KEY_INCOMING_SMS_COUNT, incomingSmsCount)
                .putString(KEY_REMAINING_SMS, settings.remainingSms)
                .putString(KEY_SMS_PACKAGE_SIZE, settings.smsPackageSize)
                .putString(KEY_SMS_RESET_DAY, settings.smsResetDay)
                .putString(KEY_MODEM_PHONE, settings.modemPhone)
                .apply()
        }
    }

    override fun recordIncomingModemSms(sender: String): Int? = synchronized(preferences) {
        val configuredPhone = preferences.getString(KEY_MODEM_PHONE, DEFAULT_MODEM_PHONE).orEmpty()
        if (!matchesConfiguredModemPhone(sender, configuredPhone)) return@synchronized null

        val nextCount = preferences.getInt(KEY_INCOMING_SMS_COUNT, 0) + 1
        if (preferences.edit().putInt(KEY_INCOMING_SMS_COUNT, nextCount).commit()) {
            nextCount
        } else {
            null
        }
    }

    private companion object {
        const val PREFS_NAME = "communication_settings"
        const val KEY_SHOW_RECIRCULATION = "show_recirculation"
        const val KEY_SMS_ECONOMY = "sms_economy"
        const val KEY_INCOMING_SMS_COUNT = "incoming_sms_count"
        const val KEY_REMAINING_SMS = "remaining_sms"
        const val KEY_SMS_PACKAGE_SIZE = "sms_package_size"
        const val KEY_SMS_RESET_DAY = "sms_reset_day"
        const val KEY_MODEM_PHONE = "modem_phone"
    }
}

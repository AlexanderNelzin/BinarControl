package com.g61.binarcontrol.data.sms

import com.g61.binarcontrol.ui.state.ReheaterMode

data class ModemStatusSms(
    val mode: String? = null,
    val voltageV: Float? = null,
    val temperatureC: Int? = null,
    val runTime: String? = null,
    val fault: String? = null,
) {
    fun sanitizedSummary(): String = buildList {
        ModemSmsParser.sanitizeMode(mode)?.let { add("Режим: $it") }
        temperatureC
            ?.takeIf { it in ModemSmsParser.MIN_STATUS_TEMPERATURE_C..ModemSmsParser.MAX_STATUS_TEMPERATURE_C }
            ?.let { add("T=$it°C") }
        voltageV
            ?.takeIf {
                it.isFinite() &&
                    it in ModemSmsParser.MIN_STATUS_VOLTAGE_V..ModemSmsParser.MAX_STATUS_VOLTAGE_V
            }
            ?.let {
                add("U=" + String.format(java.util.Locale.ROOT, "%.1f", it).replace('.', ',') + " В")
            }
        ModemSmsParser.sanitizeRunTime(runTime)?.let { add("Работает $it") }
        ModemSmsParser.sanitizeFault(fault)?.let { add("Неисправность: $it") }
    }.joinToString(" · ").ifBlank { "Ответ модема получен" }
}

data class ModemSettingsSms(
    val targetTemperatureC: Int? = null,
    val reheaterMode: ReheaterMode? = null,
    val reheaterThresholdC: Int? = null,
) {
    fun sanitizedSummary(): String = buildList {
        targetTemperatureC
            ?.takeIf { it in ModemSmsParser.MIN_BOILER_TEMPERATURE_C..ModemSmsParser.MAX_BOILER_TEMPERATURE_C }
            ?.let { add("Тж=$it°C") }
        reheaterMode?.let { mode ->
            val threshold = reheaterThresholdC
                ?.takeIf {
                    it in ModemSmsParser.MIN_BOILER_TEMPERATURE_C..
                        ModemSmsParser.MAX_BOILER_TEMPERATURE_C
                }
                ?.let { " ($it°C)" }
                .orEmpty()
            add("Догр: ${mode.label}$threshold")
        }
    }.joinToString(" · ").ifBlank { "Ответ модема получен" }
}

sealed interface ParsedModemSms {
    data class Status(val value: ModemStatusSms) : ParsedModemSms
    data class Settings(val value: ModemSettingsSms) : ParsedModemSms
    data object Unknown : ParsedModemSms
}

/**
 * Parses only documented modem SMS responses. The raw message never leaves this parser
 * and only recognized values are exposed through sanitized summaries.
 */
object ModemSmsParser {
    private val modeRegex = Regex("(?m)^\\s*Режим\\s*:\\s*(.+?)\\s*$")
    private val voltageRegex = Regex("(?i)U\\s*=\\s*([0-9]+(?:[.,][0-9]+)?)\\s*V")
    private val temperatureRegex = Regex("(?i)T\\s*=\\s*([+-]?\\d+)\\s*[CС]")
    private val runTimeRegex = Regex("(?im)^\\s*Работает\\s*(\\d{1,2}:[0-5]\\d)\\s*$")
    private val faultRegex = Regex(
        "(?im)^\\s*(Ошибка|Неисправность|Неиспр\\.)\\s*:?\\s*(?:№\\s*)?(\\d{1,4})?\\s*$",
    )
    private val firstTargetRegex = Regex("(?i)Тж\\s*=\\s*(\\d+)\\s*[CС]")
    private val reheaterRegex = Regex(
        "(?i)Догр\\s*:\\s*([А-ЯA-Zа-яa-z]+)\\s*,\\s*Тж\\s*=\\s*(\\d+)\\s*[CС]",
    )
    private val safeModes = mapOf(
        "остановлен" to "Остановлен",
        "остановка" to "Остановка",
        "работает" to "Работает",
        "нагрев" to "Нагрев",
        "рециркуляция" to "Рециркуляция",
        "ожидание" to "Ожидание",
        "блокировка" to "Блокировка",
        "розжиг" to "Розжиг",
        "продув" to "Продув",
        "продувка" to "Продувка",
    )

    fun parse(body: String): ParsedModemSms {
        val mode = modeRegex.find(body)?.groupValues?.getOrNull(1)?.let(::sanitizeMode)
        val runtime = runTimeRegex.find(body)?.groupValues?.getOrNull(1)?.let(::sanitizeRunTime)
        val voltage = voltageRegex.find(body)?.groupValues?.getOrNull(1)
            ?.replace(',', '.')
            ?.toFloatOrNull()
            ?.takeIf { it.isFinite() && it in MIN_STATUS_VOLTAGE_V..MAX_STATUS_VOLTAGE_V }
        val temperature = temperatureRegex.find(body)?.groupValues?.getOrNull(1)
            ?.toIntOrNull()
            ?.takeIf { it in MIN_STATUS_TEMPERATURE_C..MAX_STATUS_TEMPERATURE_C }
        val faults = faultRegex.findAll(body)
            .mapNotNull { match ->
                sanitizeFault(
                    buildString {
                        append(match.groupValues[1])
                        match.groupValues.getOrNull(2)
                            ?.takeIf(String::isNotBlank)
                            ?.let { append(' ').append(it) }
                    },
                )
            }
            .toList()
        val hasStatus = mode != null ||
            voltage != null ||
            temperature != null ||
            runtime != null ||
            faults.isNotEmpty()
        if (hasStatus) {
            val status = ModemStatusSms(
                mode = mode,
                voltageV = voltage,
                temperatureC = temperature,
                runTime = runtime,
                fault = faults.takeIf { it.isNotEmpty() }?.joinToString("; "),
            )
            return ParsedModemSms.Status(status)
        }

        val targetTemperature = firstTargetRegex.find(body)
            ?.groupValues
            ?.getOrNull(1)
            ?.toIntOrNull()
            ?.takeIf { it in MIN_BOILER_TEMPERATURE_C..MAX_BOILER_TEMPERATURE_C }
        val reheaterMatch = reheaterRegex.find(body)
        val reheaterMode = reheaterMatch?.groupValues?.getOrNull(1)?.let(::parseReheaterMode)
        val reheaterThreshold = reheaterMatch?.groupValues?.getOrNull(2)
            ?.toIntOrNull()
            ?.takeIf { it in MIN_BOILER_TEMPERATURE_C..MAX_BOILER_TEMPERATURE_C }
        if (targetTemperature != null || (reheaterMode != null && reheaterThreshold != null)) {
            val settings = ModemSettingsSms(
                targetTemperatureC = targetTemperature,
                reheaterMode = reheaterMode,
                reheaterThresholdC = reheaterThreshold,
            )
            return ParsedModemSms.Settings(settings)
        }

        return ParsedModemSms.Unknown
    }

    internal fun sanitizeMode(raw: String?): String? =
        raw?.trim()?.lowercase()?.let(safeModes::get)

    internal fun sanitizeRunTime(raw: String?): String? =
        raw?.takeIf { runTimeRegex.matches("Работает $it") }

    internal fun sanitizeFault(raw: String?): String? {
        val match = raw?.let(faultRegex::matchEntire) ?: return null
        val label = when (match.groupValues[1].lowercase()) {
            "ошибка" -> "Ошибка"
            "неисправность" -> "Неисправность"
            "неиспр." -> "Неиспр."
            else -> return null
        }
        val code = match.groupValues.getOrNull(2).orEmpty()
        return if (code.isBlank()) label else "$label $code"
    }

    private fun parseReheaterMode(raw: String): ReheaterMode? = when (raw.trim().lowercase()) {
        "а", "a", "авто", "auto" -> ReheaterMode.AUTO
        "р", "p", "руч", "ручной", "manual" -> ReheaterMode.MANUAL
        "о", "отк", "откл", "отключен", "отключено", "off", "0" -> ReheaterMode.OFF
        else -> null
    }

    const val MIN_STATUS_TEMPERATURE_C = -80
    const val MAX_STATUS_TEMPERATURE_C = 200
    const val MIN_STATUS_VOLTAGE_V = 0f
    const val MAX_STATUS_VOLTAGE_V = 30f
    const val MIN_BOILER_TEMPERATURE_C = 20
    const val MAX_BOILER_TEMPERATURE_C = 95
}

package com.g61.binarcontrol.data.network

/**
 * Extracts only the known boiler-settings fields from the REST `/api/settings/` response.
 * The raw JSON is never logged or persisted.
 */
object BoilerSettingsParser {
    fun parse(json: String): BoilerSettings? {
        val workTimeUnlimited = hasNullField(json, "work_time") ||
            numberField(json, "work_time")?.toIntOrNull() == UNLIMITED_WORK_TIME
        val workTime = if (workTimeUnlimited) {
            null
        } else {
            numberField(json, "work_time")?.toIntOrNull()?.takeIf { it > 0 }
        }
        val settings = BoilerSettings(
            workTimeMinutes = workTime,
            workTimeUnlimited = workTimeUnlimited,
            preheaterTemperatureC = numberField(json, "preheater_temp")?.toIntOrNull(),
            warmupMode = stringField(json, "warmup_mode") ?: if (hasNullField(json, "warmup_mode")) {
                "off"
            } else {
                null
            },
            warmupTemperatureC = numberField(json, "warmup_temp")?.toIntOrNull(),
            warmupCirculationWait = numberField(json, "warmup_circulation_wait")?.toIntOrNull(),
            circulationEngine = numberField(json, "circulation_engine")?.toIntOrNull(),
            furnaceOn = numberField(json, "furnace_on")?.toIntOrNull(),
            furnaceTemperatureC = numberField(json, "furnace_temp")?.toIntOrNull(),
            airMode = stringOrNumberField(json, "air_mode"),
            airCirculationWait = numberField(json, "air_circulation_wait")?.toIntOrNull(),
            externalStart = numberField(json, "external_start")?.toIntOrNull(),
            engineStart = numberField(json, "engine_start")?.toIntOrNull(),
        )
        val hasKnownField = settings.workTimeMinutes != null ||
            settings.workTimeUnlimited ||
            settings.preheaterTemperatureC != null ||
            settings.warmupMode != null ||
            settings.warmupTemperatureC != null ||
            settings.warmupCirculationWait != null ||
            settings.circulationEngine != null ||
            settings.furnaceOn != null ||
            settings.furnaceTemperatureC != null ||
            settings.airMode != null ||
            settings.airCirculationWait != null ||
            settings.externalStart != null ||
            settings.engineStart != null
        return settings.takeIf { hasKnownField }
    }

    private fun stringField(json: String, key: String): String? =
        Regex("\"${Regex.escape(key)}\"\\s*:\\s*\"((?:\\\\.|[^\"\\\\])*)\"")
            .find(json)
            ?.groupValues
            ?.get(1)
            ?.replace("\\\"", "\"")
            ?.replace("\\\\", "\\")
            ?.takeIf(String::isNotBlank)

    private fun stringOrNumberField(json: String, key: String): String? =
        stringField(json, key)
            ?: numberField(json, key)

    private fun numberField(json: String, key: String): String? =
        Regex("\"${Regex.escape(key)}\"\\s*:\\s*(-?\\d+(?:\\.\\d+)?)")
            .find(json)
            ?.groupValues
            ?.get(1)

    private fun hasNullField(json: String, key: String): Boolean =
        Regex("\"${Regex.escape(key)}\"\\s*:\\s*null").containsMatchIn(json)

    private const val UNLIMITED_WORK_TIME = 65535
}

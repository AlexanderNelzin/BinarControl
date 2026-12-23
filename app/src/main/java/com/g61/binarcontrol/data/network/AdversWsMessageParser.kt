package com.g61.binarcontrol.data.network

/**
 * Extracts only the documented scalar fields from Advers' WS envelope.
 * The parser deliberately does not retain or log the raw server message.
 */
object AdversWsMessageParser {
    fun parse(json: String): AdversServerMessage? {
        val message = AdversServerMessage(
            stage = stringField(json, "Stage"),
            temperatureC = numberField(json, "Temp_in")?.toIntOrNull(),
            voltageDecivolts = numberField(json, "Voltage")?.toIntOrNull(),
            lastActivity = stringField(json, "Last_activity"),
            command = stringField(json, "Command"),
            isOnline = stringField(json, "IsOnline")?.let { value ->
                when {
                    value.equals("true", ignoreCase = true) -> true
                    value.equals("false", ignoreCase = true) -> false
                    else -> null
                }
            } ?: booleanField(json, "IsOnline"),
            dataCode = numberField(json, "Code")?.toIntOrNull(),
            dataMessage = stringField(json, "Message"),
        )
        return message.takeIf {
            it.stage != null ||
                it.temperatureC != null ||
                it.voltageDecivolts != null ||
                it.command != null ||
                it.isOnline != null ||
                it.dataCode != null
        }
    }

    private fun stringField(json: String, key: String): String? {
        val pattern = Regex(
            "\"${Regex.escape(key)}\"\\s*:\\s*\"((?:\\\\.|[^\"\\\\])*)\"",
        )
        return pattern.find(json)?.groupValues?.get(1)
            ?.replace("\\\"", "\"")
            ?.replace("\\\\", "\\")
    }

    private fun numberField(json: String, key: String): String? {
        val pattern = Regex("\"${Regex.escape(key)}\"\\s*:\\s*(-?\\d+(?:\\.\\d+)?)")
        return pattern.find(json)?.groupValues?.get(1)
    }

    private fun booleanField(json: String, key: String): Boolean? {
        val pattern = Regex(
            "\"${Regex.escape(key)}\"\\s*:\\s*(true|false)",
            RegexOption.IGNORE_CASE,
        )
        return pattern.find(json)?.groupValues?.get(1)?.toBooleanStrictOrNull()
    }
}

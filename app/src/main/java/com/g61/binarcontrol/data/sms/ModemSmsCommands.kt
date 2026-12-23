package com.g61.binarcontrol.data.sms

import com.g61.binarcontrol.ui.state.ReheaterMode

object ModemSmsCommands {
    fun start(
        temperatureC: Int,
        durationMinutes: Int,
        installedTargetTemperatureC: Int,
    ): List<String> = buildList {
        // Binar 5S accepts target temperature and work time as separate setup commands
        // (modem firmware 7.5 SMS instruction, sections *7 and *1).
        if (temperatureC != installedTargetTemperatureC) {
            add("${TEMP_PREFIX}$temperatureC#")
        }
        add("${START_PREFIX}$durationMinutes#")
    }

    fun stop(): List<String> = listOf("*3#")

    fun status(): List<String> = listOf("*4#")

    fun recirculation(durationMinutes: Int): List<String> = listOf("*2.T$durationMinutes#")

    fun writeSettings(
        targetTemperatureC: Int,
        reheaterMode: ReheaterMode,
        reheaterThresholdC: Int,
    ): List<String> {
        val reheaterCommand = when (reheaterMode) {
            ReheaterMode.OFF -> "*7.W0#"
            ReheaterMode.AUTO -> "*7.W2N$reheaterThresholdC#"
            ReheaterMode.MANUAL -> "*7.W3N$reheaterThresholdC#"
        }
        return listOf("${TEMP_PREFIX}$targetTemperatureC#", reheaterCommand)
    }

    private const val TEMP_PREFIX = "*7.t"
    private const val START_PREFIX = "*1.T"
}

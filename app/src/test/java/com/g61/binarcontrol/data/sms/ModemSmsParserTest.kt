package com.g61.binarcontrol.data.sms

import com.g61.binarcontrol.ui.state.ReheaterMode
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class ModemSmsParserTest {
    @Test
    fun parsesStatusIncludingCommaVoltageNegativeTemperatureFaultAndRuntime() {
        val parsed = ModemSmsParser.parse(
            "Режим: Остановлен\nU= 12,5V\nT= -2C\nРаботает 00:20\nНеиспр. 17",
        ) as ParsedModemSms.Status

        assertEquals("Остановлен", parsed.value.mode)
        assertEquals(12.5f, parsed.value.voltageV ?: 0f, 0.001f)
        assertEquals(-2, parsed.value.temperatureC)
        assertEquals("00:20", parsed.value.runTime)
        assertEquals("Неиспр. 17", parsed.value.fault)
        val summary = parsed.value.sanitizedSummary()
        assertTrue(summary.contains("Режим: Остановлен"))
        assertTrue(summary.contains("T=-2°C"))
        assertTrue(summary.contains("U=12,5 В"))
        assertTrue(summary.contains("Работает 00:20"))
    }

    @Test
    fun recognizesRuntimeOnlyAndFaultOnlyStatusReplies() {
        val runtime = ModemSmsParser.parse("Работает 0:20") as ParsedModemSms.Status
        assertEquals("0:20", runtime.value.runTime)

        val fault = ModemSmsParser.parse("Неиспр. 17") as ParsedModemSms.Status
        assertEquals("Неиспр. 17", fault.value.fault)
        assertEquals("Неисправность: Неиспр. 17", fault.value.sanitizedSummary())
    }

    @Test
    fun sanitizedSummaryOnlyIncludesWhitelistedModeFaultAndRuntimeValues() {
        val parsed = ModemSmsParser.parse(
            "Режим: Нагрев private-token +79991234567\n" +
                "T= 80C\n" +
                "Работает 0:20 private-payload\n" +
                "Неиспр. private-fault +79991234567",
        ) as ParsedModemSms.Status

        val summary = parsed.value.sanitizedSummary()
        assertEquals("T=80°C", summary)
        assertFalse(summary.contains("private"))
        assertFalse(summary.contains("+79991234567"))
    }

    @Test
    fun parsesSettingsVariants() {
        val auto = ModemSmsParser.parse(
            "Тж=85C\nДогр:А, Тж=70C\nРеле:Вкл, Твкл=62C\nПомпа:РС=П+Д,Ж\nСигн:Вкл.",
        ) as ParsedModemSms.Settings
        assertEquals(85, auto.value.targetTemperatureC)
        assertEquals(ReheaterMode.AUTO, auto.value.reheaterMode)
        assertEquals(70, auto.value.reheaterThresholdC)

        val manual = ModemSmsParser.parse("Тж=80C\nДогр:Р, Тж=75C") as ParsedModemSms.Settings
        assertEquals(ReheaterMode.MANUAL, manual.value.reheaterMode)
        assertEquals(75, manual.value.reheaterThresholdC)

        val off = ModemSmsParser.parse("Тж=88C\nДогр:Отк, Тж=88C") as ParsedModemSms.Settings
        assertEquals(ReheaterMode.OFF, off.value.reheaterMode)
        assertEquals(88, off.value.reheaterThresholdC)
    }

    @Test
    fun unknownMessageStaysUnknownAndDoesNotExposeRawText() {
        assertEquals(ParsedModemSms.Unknown, ModemSmsParser.parse("private text 12345"))
        assertEquals(ParsedModemSms.Unknown, ModemSmsParser.parse("T=79991234567C"))
        assertEquals(ParsedModemSms.Unknown, ModemSmsParser.parse("Тж=79991234567C"))
    }

    @Test
    fun commandBuildersFollowModem75Format() {
        assertEquals(
            listOf("*7.t85#", "*1.T30#"),
            ModemSmsCommands.start(85, 30, installedTargetTemperatureC = 75),
        )
        assertEquals(
            listOf("*1.T20#"),
            ModemSmsCommands.start(75, 20, installedTargetTemperatureC = 75),
        )
        assertEquals(listOf("*4#"), ModemSmsCommands.status())
        assertEquals(listOf("*3#"), ModemSmsCommands.stop())
        assertEquals(listOf("*2.T10#"), ModemSmsCommands.recirculation(10))
        assertEquals(
            listOf("*7.t80#", "*7.W3N72#"),
            ModemSmsCommands.writeSettings(80, ReheaterMode.MANUAL, 72),
        )
        assertEquals(
            listOf("*7.t80#", "*7.W0#"),
            ModemSmsCommands.writeSettings(80, ReheaterMode.OFF, 72),
        )
    }
}

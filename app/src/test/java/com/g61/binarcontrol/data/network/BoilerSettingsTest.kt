package com.g61.binarcontrol.data.network

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class BoilerSettingsTest {
    @Test
    fun parsesRestSettingsAndUnlimitedWorkTime() {
        val parsed = BoilerSettingsParser.parse(
            """{"work_time":65535,"preheater_temp":75,"warmup_mode":"auto","warmup_temp":70,"furnace_temp":85,"engine_start":0}""",
        )

        assertTrue(parsed != null)
        assertTrue(parsed?.workTimeUnlimited == true)
        assertNull(parsed?.workTimeMinutes)
        assertEquals(75, parsed?.preheaterTemperatureC)
        assertEquals("auto", parsed?.warmupMode)
        assertEquals(70, parsed?.warmupTemperatureC)
        assertEquals(85, parsed?.furnaceTemperatureC)
        assertEquals(0, parsed?.engineStart)
    }

    @Test
    fun parsesNullWarmupModeAsOffAndReturnsNullForUnknownJson() {
        val off = BoilerSettingsParser.parse("""{"work_time":20,"warmup_mode":null}""")
        assertEquals("off", off?.warmupMode)
        assertNull(BoilerSettingsParser.parse("""{"foo":"bar"}"""))
    }
}

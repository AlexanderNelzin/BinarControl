package com.g61.binarcontrol.data.network

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class AdversWsMessageParserTest {
    @Test
    fun parsesDocumentedStateAndAcknowledgementFields() {
        val message = AdversWsMessageParser.parse(
            """
                {
                  "Data": {"Code": 200, "Message": "OK"},
                  "Response": {
                    "Last_activity": "2026-12-22 13:41:21",
                    "Stage": "circulation",
                    "Command": "received",
                    "State": {"Temp_in": -6, "Voltage": 122},
                    "IsOnline": "True"
                  }
                }
            """.trimIndent(),
        ) ?: error("Expected a recognized server message")

        assertEquals(200, message.dataCode)
        assertEquals("OK", message.dataMessage)
        assertEquals("circulation", message.stage)
        assertEquals("received", message.command)
        assertEquals(-6, message.temperatureC)
        assertEquals(122, message.voltageDecivolts)
        assertEquals("2026-12-22 13:41:21", message.lastActivity)
        assertTrue(message.isOnline == true)
    }

    @Test
    fun parsesUnquotedBooleanAndIgnoresUnrecognizedMessages() {
        val message = AdversWsMessageParser.parse("""{"Response":{"IsOnline":false}}""")

        assertFalse(message?.isOnline ?: true)
        assertNull(AdversWsMessageParser.parse("""{"Response":{"Other":"value"}}"""))
    }
}

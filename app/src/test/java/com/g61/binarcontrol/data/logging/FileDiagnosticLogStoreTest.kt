package com.g61.binarcontrol.data.logging

import com.g61.binarcontrol.ui.state.InteractionChannel
import com.g61.binarcontrol.ui.state.InteractionDirection
import com.g61.binarcontrol.ui.state.InteractionLogEntry
import java.nio.file.Files
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class FileDiagnosticLogStoreTest {
    @Test
    fun persistsRecentEntriesAndRedactsSecretsAndPersonalData() {
        val directory = Files.createTempDirectory("binar-diagnostics").toFile()
        try {
            val store = FileDiagnosticLogStore(directory)
            store.append(
                InteractionLogEntry(
                    id = 1,
                    channel = InteractionChannel.WEBSOCKET,
                    direction = InteractionDirection.OUTGOING,
                    title = "State update",
                    body = """Pairing: test-session-token {"Id":"1234567890"} +79991234567""",
                    time = "now",
                    status = "Received",
                ),
            )

            val loaded = store.loadRecent().single()
            assertEquals("State update", loaded.title)
            assertEquals(InteractionChannel.WEBSOCKET, loaded.channel)
            assertFalse(loaded.body.contains("test-session-token"))
            assertFalse(loaded.body.contains("1234567890"))
            assertFalse(loaded.body.contains("+79991234567"))
            assertTrue(loaded.body.contains("[скрыто]"))
        } finally {
            directory.deleteRecursively()
        }
    }

    @Test
    fun keepsOnlyCurrentAndOneRotatedFile() {
        val directory = Files.createTempDirectory("binar-diagnostics-rotation").toFile()
        try {
            val store = FileDiagnosticLogStore(directory, maxFileBytes = 1)
            (1..3).forEach { id ->
                store.append(
                    InteractionLogEntry(
                        id = id,
                        channel = InteractionChannel.HTTP,
                        direction = InteractionDirection.OUTGOING,
                        title = "event-$id",
                        body = "",
                        time = "now",
                        status = "OK",
                    ),
                )
            }

            assertEquals(listOf("event-3", "event-2"), store.loadRecent().map { it.title })
        } finally {
            directory.deleteRecursively()
        }
    }
}

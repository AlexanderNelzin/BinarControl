package com.g61.binarcontrol.data.logging

import com.g61.binarcontrol.ui.state.InteractionChannel
import com.g61.binarcontrol.ui.state.InteractionDirection
import com.g61.binarcontrol.ui.state.InteractionLogEntry
import java.io.File
import java.nio.file.Files
import java.io.IOException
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
    fun keepsLastHundredEntriesAcrossRestartAndUpdatesById() {
        val directory = Files.createTempDirectory("binar-diagnostics-snapshot").toFile()
        try {
            val store = FileDiagnosticLogStore(directory)
            (1..105).forEach { id -> store.append(entry(id)) }

            val afterRestart = FileDiagnosticLogStore(directory)
            assertEquals(100, afterRestart.loadRecent(100).size)
            assertEquals("event-105", afterRestart.loadRecent(100).first().title)
            assertEquals("event-6", afterRestart.loadRecent(100).last().title)

            afterRestart.update(entry(105, status = "SMS доставлено"))
            assertEquals(
                "SMS доставлено",
                FileDiagnosticLogStore(directory).loadRecent().first().status,
            )
            assertFalse(File(directory, "${FileDiagnosticLogStore.FILE_NAME}.1").exists())
        } finally {
            directory.deleteRecursively()
        }
    }

    @Test
    fun inMemoryStoreCapsHistoryAtOneHundredAndRedactsBeforeReturning() {
        val store = InMemoryDiagnosticLogStore()
        (1..105).forEach { id ->
            store.append(entry(id, title = "event-$id +79991234567"))
        }

        assertEquals(100, store.loadRecent(100).size)
        assertEquals("event-105 [номер скрыт]", store.loadRecent().first().title)
        assertEquals("event-6 [номер скрыт]", store.loadRecent(100).last().title)
    }

    @Test
    fun appendSurfacesFileIoFailures() {
        val fileInsteadOfDirectory = Files.createTempFile("binar-diagnostics-not-dir", ".tmp").toFile()
        try {
            val store = FileDiagnosticLogStore(fileInsteadOfDirectory)
            try {
                store.append(entry(1))
                throw AssertionError("Expected IOException")
            } catch (_: IOException) {
                // The caller can report a failed snapshot instead of silently losing the event.
            }
        } finally {
            fileInsteadOfDirectory.delete()
        }
    }

    private fun entry(
        id: Int,
        title: String = "event-$id",
        status: String = "OK",
    ) = InteractionLogEntry(
        id = id,
        channel = InteractionChannel.HTTP,
        direction = InteractionDirection.OUTGOING,
        title = title,
        body = "",
        time = "now",
        status = status,
    )
}

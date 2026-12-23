package com.g61.binarcontrol.data.logging

import android.content.Context
import com.g61.binarcontrol.ui.state.InteractionChannel
import com.g61.binarcontrol.ui.state.InteractionDirection
import com.g61.binarcontrol.ui.state.InteractionLogEntry
import java.io.File
import java.nio.charset.StandardCharsets
import java.nio.file.Files
import java.nio.file.StandardCopyOption
import java.util.Base64

interface DiagnosticLogStore {
    fun loadRecent(limit: Int = UI_ENTRY_LIMIT): List<InteractionLogEntry>
    fun append(entry: InteractionLogEntry): List<InteractionLogEntry>

    /** Replaces an existing entry by ID. An unknown ID is not appended. */
    fun update(entry: InteractionLogEntry): List<InteractionLogEntry>

    companion object {
        const val MAX_ENTRIES = 100
        const val UI_ENTRY_LIMIT = MAX_ENTRIES
    }
}

internal fun sanitizeDiagnosticEntry(entry: InteractionLogEntry): InteractionLogEntry = entry.copy(
    title = entry.title.redacted().take(FileDiagnosticLogStore.MAX_FIELD_LENGTH),
    body = entry.body.redacted().take(FileDiagnosticLogStore.MAX_FIELD_LENGTH),
    time = entry.time.redacted().take(FileDiagnosticLogStore.MAX_FIELD_LENGTH),
    status = entry.status.redacted().take(FileDiagnosticLogStore.MAX_FIELD_LENGTH),
)

private fun String.redacted(): String {
    var value = replace(Regex("[\\r\\n\\t]"), " ")
    value = FileDiagnosticLogStore.CREDENTIAL_PATTERN.replace(value, "$1[скрыто]")
    value = FileDiagnosticLogStore.JSON_ID_PATTERN.replace(value, "\"Id\":\"[скрыто]\"")
    value = FileDiagnosticLogStore.PLAIN_ID_PATTERN.replace(value, "Id: [скрыто]")
    value = FileDiagnosticLogStore.PHONE_PATTERN.replace(value, "[номер скрыт]")
    return FileDiagnosticLogStore.LONG_TOKEN_PATTERN.replace(value, "[токен скрыт]")
}

class InMemoryDiagnosticLogStore : DiagnosticLogStore {
    private val entries = mutableListOf<InteractionLogEntry>()

    @Synchronized
    override fun loadRecent(limit: Int): List<InteractionLogEntry> =
        if (limit <= 0) emptyList() else entries.takeLast(limit.coerceAtMost(DiagnosticLogStore.MAX_ENTRIES)).asReversed()

    @Synchronized
    override fun append(entry: InteractionLogEntry): List<InteractionLogEntry> {
        val safeEntry = sanitizeDiagnosticEntry(entry)
        val existingIndex = entries.indexOfFirst { it.id == safeEntry.id }
        if (existingIndex >= 0) entries[existingIndex] = safeEntry else entries += safeEntry
        trimEntries(entries)
        return loadRecent()
    }

    @Synchronized
    override fun update(entry: InteractionLogEntry): List<InteractionLogEntry> {
        val existingIndex = entries.indexOfFirst { it.id == entry.id }
        if (existingIndex >= 0) entries[existingIndex] = sanitizeDiagnosticEntry(entry)
        return loadRecent()
    }
}

/**
 * App-private, non-backed-up event history. Only sanitized summaries are persisted;
 * request headers, credentials, raw SMS and raw server payloads must never be passed here.
 */
class FileDiagnosticLogStore(
    private val directory: File,
) : DiagnosticLogStore {
    private val logFile = File(directory, FILE_NAME)
    private val backupFile = File(directory, "$FILE_NAME.1")

    @Synchronized
    override fun loadRecent(limit: Int): List<InteractionLogEntry> {
        if (limit <= 0) return emptyList()
        return readChronologicalEntries()
            .takeLast(limit.coerceAtMost(DiagnosticLogStore.MAX_ENTRIES))
            .asReversed()
    }

    @Synchronized
    override fun append(entry: InteractionLogEntry): List<InteractionLogEntry> {
        val entries = readChronologicalEntries().toMutableList()
        val safeEntry = sanitizeDiagnosticEntry(entry)
        val existingIndex = entries.indexOfFirst { it.id == safeEntry.id }
        if (existingIndex >= 0) entries[existingIndex] = safeEntry else entries += safeEntry
        trimEntries(entries)
        persistSnapshot(entries)
        return entries.asReversed()
    }

    @Synchronized
    override fun update(entry: InteractionLogEntry): List<InteractionLogEntry> {
        val entries = readChronologicalEntries().toMutableList()
        val existingIndex = entries.indexOfFirst { it.id == entry.id }
        if (existingIndex >= 0) {
            entries[existingIndex] = sanitizeDiagnosticEntry(entry)
            persistSnapshot(entries)
        }
        return entries.asReversed()
    }

    private fun readChronologicalEntries(): List<InteractionLogEntry> {
        val byId = linkedMapOf<Int, InteractionLogEntry>()
        sequenceOf(backupFile, logFile)
            .filter(File::isFile)
            .forEach { file ->
                Files.readAllLines(file.toPath(), StandardCharsets.UTF_8)
                    .mapNotNull(::decode)
                    .forEach { byId[it.id] = it }
            }
        return byId.values.toList().takeLast(DiagnosticLogStore.MAX_ENTRIES)
    }

    private fun persistSnapshot(entries: List<InteractionLogEntry>) {
        Files.createDirectories(directory.toPath())
        val tempFile = Files.createTempFile(directory.toPath(), "$FILE_NAME.", ".tmp")
        try {
            val contents = entries.joinToString(separator = "\n", postfix = if (entries.isEmpty()) "" else "\n") {
                encode(it)
            }
            Files.write(tempFile, contents.toByteArray(StandardCharsets.UTF_8))
            Files.move(
                tempFile,
                logFile.toPath(),
                StandardCopyOption.ATOMIC_MOVE,
                StandardCopyOption.REPLACE_EXISTING,
            )
            Files.deleteIfExists(backupFile.toPath())
        } finally {
            Files.deleteIfExists(tempFile)
        }
    }

    private fun encode(entry: InteractionLogEntry): String =
        listOf(
            "1",
            entry.id.toString(),
            entry.channel.name,
            entry.direction.name,
            entry.title,
            entry.body,
            entry.time,
            entry.status,
            entry.isDemo.toString(),
        ).joinToString("\t", transform = ::base64Encode)

    private fun decode(line: String): InteractionLogEntry? = runCatching {
        val values = line.split('\t').map(::base64Decode)
        require(values.size == 9 && values[0] == "1")
        InteractionLogEntry(
            id = values[1].toInt(),
            channel = InteractionChannel.valueOf(values[2]),
            direction = InteractionDirection.valueOf(values[3]),
            title = values[4],
            body = values[5],
            time = values[6],
            status = values[7],
            isDemo = values[8].toBooleanStrict(),
        )
    }.getOrNull()

    private fun base64Encode(value: String): String =
        Base64.getUrlEncoder().withoutPadding()
            .encodeToString(value.toByteArray(StandardCharsets.UTF_8))

    private fun base64Decode(value: String): String =
        String(Base64.getUrlDecoder().decode(value), StandardCharsets.UTF_8)

    companion object {
        fun inAppPrivateStorage(context: Context): FileDiagnosticLogStore =
            FileDiagnosticLogStore(File(context.noBackupFilesDir, "diagnostics"))

        const val FILE_NAME = "diagnostic-events.log"
        const val MAX_FIELD_LENGTH = 240
        val CREDENTIAL_PATTERN = Regex(
            "(?i)(pairing|session[-_ ]?token|token|authorization)\\s*[:=]\\s*(\"[^\"]*\"|[^\\s,;]+)",
        )
        val JSON_ID_PATTERN = Regex("(?i)\"Id\"\\s*:\\s*\"?\\d+\"?")
        val PLAIN_ID_PATTERN = Regex("(?i)\\bId\\s*[:=]\\s*\\d+")
        val PHONE_PATTERN = Regex("""(?<!\d)\+?\d(?:[\s().-]*\d){9,}(?!\d)""")
        val LONG_TOKEN_PATTERN = Regex("""\b[A-Za-z0-9_-]{32,}\b""")
    }
}

private fun trimEntries(entries: MutableList<InteractionLogEntry>) {
    if (entries.size > DiagnosticLogStore.MAX_ENTRIES) {
        entries.subList(0, entries.size - DiagnosticLogStore.MAX_ENTRIES).clear()
    }
}

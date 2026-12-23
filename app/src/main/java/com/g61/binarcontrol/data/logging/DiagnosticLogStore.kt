package com.g61.binarcontrol.data.logging

import android.content.Context
import com.g61.binarcontrol.ui.state.InteractionChannel
import com.g61.binarcontrol.ui.state.InteractionDirection
import com.g61.binarcontrol.ui.state.InteractionLogEntry
import java.io.File
import java.nio.charset.StandardCharsets
import java.util.Base64

interface DiagnosticLogStore {
    fun loadRecent(limit: Int = UI_ENTRY_LIMIT): List<InteractionLogEntry>
    fun append(entry: InteractionLogEntry): List<InteractionLogEntry>

    companion object {
        const val UI_ENTRY_LIMIT = 8
    }
}

class InMemoryDiagnosticLogStore : DiagnosticLogStore {
    private val entries = mutableListOf<InteractionLogEntry>()

    @Synchronized
    override fun loadRecent(limit: Int): List<InteractionLogEntry> =
        entries.takeLast(limit).asReversed()

    @Synchronized
    override fun append(entry: InteractionLogEntry): List<InteractionLogEntry> {
        entries += entry
        return loadRecent()
    }
}

/**
 * App-private, non-backed-up event history. Only sanitized summaries are persisted;
 * request headers, credentials, raw SMS and raw server payloads must never be passed here.
 */
class FileDiagnosticLogStore(
    private val directory: File,
    private val maxFileBytes: Long = DEFAULT_MAX_FILE_BYTES,
) : DiagnosticLogStore {
    private val logFile = File(directory, FILE_NAME)
    private val backupFile = File(directory, "$FILE_NAME.1")

    @Synchronized
    override fun loadRecent(limit: Int): List<InteractionLogEntry> {
        if (limit <= 0) return emptyList()
        return sequenceOf(backupFile, logFile)
            .filter(File::isFile)
            .flatMap { file ->
                runCatching { file.readLines(StandardCharsets.UTF_8).asSequence() }
                    .getOrDefault(emptySequence())
            }
            .mapNotNull(::decode)
            .toList()
            .takeLast(limit)
            .asReversed()
    }

    @Synchronized
    override fun append(entry: InteractionLogEntry): List<InteractionLogEntry> {
        runCatching {
            if (!directory.exists()) directory.mkdirs()
            val safeEntry = entry.sanitized()
            val line = encode(safeEntry) + "\n"
            val lineBytes = line.toByteArray(StandardCharsets.UTF_8)
            if (logFile.isFile && logFile.length() + lineBytes.size > maxFileBytes) {
                backupFile.delete()
                logFile.renameTo(backupFile)
            }
            logFile.appendBytes(lineBytes)
        }
        return loadRecent()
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

    private fun InteractionLogEntry.sanitized() = copy(
        title = title.redacted().take(MAX_FIELD_LENGTH),
        body = body.redacted().take(MAX_FIELD_LENGTH),
        time = time.redacted().take(MAX_FIELD_LENGTH),
        status = status.redacted().take(MAX_FIELD_LENGTH),
    )

    private fun String.redacted(): String {
        var value = replace(Regex("[\\r\\n\\t]"), " ")
        value = CREDENTIAL_PATTERN.replace(value, "$1[скрыто]")
        value = JSON_ID_PATTERN.replace(value, "\"Id\":\"[скрыто]\"")
        value = PLAIN_ID_PATTERN.replace(value, "Id: [скрыто]")
        value = PHONE_PATTERN.replace(value, "[номер скрыт]")
        value = LONG_TOKEN_PATTERN.replace(value, "[токен скрыт]")
        return value
    }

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
        const val DEFAULT_MAX_FILE_BYTES = 256L * 1024
        val CREDENTIAL_PATTERN = Regex(
            "(?i)(pairing|session[-_ ]?token|token|authorization)\\s*[:=]\\s*(\"[^\"]*\"|[^\\s,;]+)",
        )
        val JSON_ID_PATTERN = Regex("(?i)\"Id\"\\s*:\\s*\"?\\d+\"?")
        val PLAIN_ID_PATTERN = Regex("(?i)\\bId\\s*[:=]\\s*\\d+")
        val PHONE_PATTERN = Regex("""(?<!\d)\+?\d(?:[\s().-]*\d){9,}(?!\d)""")
        val LONG_TOKEN_PATTERN = Regex("""\b[A-Za-z0-9_-]{32,}\b""")
    }
}

package com.g61.binarcontrol.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Call
import androidx.compose.material.icons.rounded.Cloud
import androidx.compose.material.icons.rounded.Settings
import androidx.compose.material.icons.rounded.Sms
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.dp
import com.g61.binarcontrol.ui.state.InteractionChannel
import com.g61.binarcontrol.ui.state.InteractionDirection
import com.g61.binarcontrol.ui.state.InteractionLogEntry
import com.g61.binarcontrol.ui.theme.CardBorder
import com.g61.binarcontrol.ui.theme.HeatingOrange
import com.g61.binarcontrol.ui.theme.HeatingOrangeSoft
import com.g61.binarcontrol.ui.theme.PumpBlue
import com.g61.binarcontrol.ui.theme.PumpBlueSoft
import com.g61.binarcontrol.ui.theme.TextPrimary
import com.g61.binarcontrol.ui.theme.TextSecondary

@Composable
fun InteractionLogCard(
    entries: List<InteractionLogEntry>,
    modifier: Modifier = Modifier,
) {
    BinarCard(modifier = modifier) {
        SectionHeading(title = "Взаимодействия", trailing = "Последние 100")
        Spacer(modifier = Modifier.size(12.dp))
        if (entries.isEmpty()) {
            Text(
                text = "Событий пока нет",
                style = MaterialTheme.typography.bodySmall,
                color = TextSecondary,
            )
        } else {
            entries.take(100).forEachIndexed { index, entry ->
                if (index > 0) Spacer(modifier = Modifier.size(12.dp))
                InteractionLogRow(entry = entry)
            }
        }
    }
}

@Composable
private fun InteractionLogRow(entry: InteractionLogEntry) {
    val accent = if (entry.channel == InteractionChannel.CALL) HeatingOrange else PumpBlue
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.Top,
    ) {
        Box(
            modifier = Modifier
                .size(36.dp)
                .background(
                    color = if (entry.channel == InteractionChannel.CALL) {
                        HeatingOrangeSoft
                    } else {
                        PumpBlueSoft
                    },
                    shape = CircleShape,
                ),
            contentAlignment = Alignment.Center,
        ) {
            Icon(
                imageVector = entry.icon(),
                contentDescription = entry.contentDescription(),
                tint = accent,
                modifier = Modifier.size(18.dp),
            )
        }
        Spacer(modifier = Modifier.width(12.dp))
        Column(modifier = Modifier.weight(1f)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Row(
                    modifier = Modifier.weight(1f),
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Text(
                        text = entry.title,
                        style = MaterialTheme.typography.titleSmall,
                        fontFamily = if (entry.channel == InteractionChannel.SMS &&
                            entry.direction == InteractionDirection.OUTGOING
                        ) {
                            FontFamily.Monospace
                        } else {
                            FontFamily.Default
                        },
                        color = TextPrimary,
                        modifier = Modifier.weight(1f, fill = false),
                    )
                    if (entry.isDemo) {
                        DemoBadge()
                    }
                }
                Text(
                    text = entry.time,
                    style = MaterialTheme.typography.labelMedium,
                    color = TextSecondary,
                )
            }
            if (entry.body.isNotEmpty() || entry.status.isNotEmpty()) {
                Row(
                    modifier = Modifier.padding(top = 2.dp),
                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Text(
                        text = listOf(entry.body, entry.status)
                            .filter(String::isNotBlank)
                            .joinToString(" · "),
                        style = MaterialTheme.typography.bodySmall,
                        color = TextSecondary,
                        modifier = Modifier.weight(1f),
                    )
                }
            }
        }
    }
}

@Composable
private fun DemoBadge() {
    Text(
        text = "Демо",
        style = MaterialTheme.typography.labelSmall,
        color = TextSecondary,
        modifier = Modifier
            .background(CardBorder, RoundedCornerShape(4.dp))
            .padding(horizontal = 5.dp, vertical = 2.dp),
    )
}

private fun InteractionLogEntry.icon(): ImageVector = when (channel) {
    InteractionChannel.SMS -> Icons.Rounded.Sms
    InteractionChannel.CALL -> Icons.Rounded.Call
    InteractionChannel.HTTP -> Icons.Rounded.Cloud
    InteractionChannel.WEBSOCKET -> Icons.Rounded.Cloud
    InteractionChannel.SETTINGS -> Icons.Rounded.Settings
}

private fun InteractionLogEntry.contentDescription(): String = when (channel) {
    InteractionChannel.SMS -> if (direction == InteractionDirection.OUTGOING) {
        "Исходящее SMS"
    } else {
        "Входящее SMS"
    }

    InteractionChannel.CALL -> "Исходящий звонок"
    InteractionChannel.HTTP -> "HTTP-вызов"
    InteractionChannel.WEBSOCKET -> "WebSocket"
    InteractionChannel.SETTINGS -> "Действие в настройках"
}

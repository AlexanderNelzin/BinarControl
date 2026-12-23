package com.g61.bianarcontrol.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AccessTime
import androidx.compose.material.icons.rounded.Schedule
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.selected
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.g61.bianarcontrol.ui.state.ReheaterMode
import com.g61.bianarcontrol.ui.state.SettingsUiState
import com.g61.bianarcontrol.ui.state.WeekDay
import com.g61.bianarcontrol.ui.theme.BatteryGreen
import com.g61.bianarcontrol.ui.theme.CardBackground
import com.g61.bianarcontrol.ui.theme.CardBorder
import com.g61.bianarcontrol.ui.theme.Graphite
import com.g61.bianarcontrol.ui.theme.HeatingOrange
import com.g61.bianarcontrol.ui.theme.PumpBlue
import com.g61.bianarcontrol.ui.theme.PumpBlueSoft
import com.g61.bianarcontrol.ui.theme.TextMuted
import com.g61.bianarcontrol.ui.theme.TextPrimary
import com.g61.bianarcontrol.ui.theme.TextSecondary
import java.util.Locale
import kotlin.math.roundToInt

data class LocalScheduleActions(
    val onEnabledChanged: (Boolean) -> Unit = {},
    val onTimeChanged: (Int, Int) -> Unit = { _, _ -> },
    val onDurationSelected: (Int) -> Unit = {},
    val onDayToggled: (WeekDay) -> Unit = {},
)

@Composable
fun LocalScheduleCard(
    state: SettingsUiState,
    actions: LocalScheduleActions,
    modifier: Modifier = Modifier,
) {
    var showTimeEditor by remember { mutableStateOf(false) }

    BianarCard(modifier = modifier.testTag("local_schedule_card")) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Surface(
                shape = RoundedCornerShape(12.dp),
                color = PumpBlueSoft,
            ) {
                Icon(
                    imageVector = Icons.Rounded.Schedule,
                    contentDescription = null,
                    tint = PumpBlue,
                    modifier = Modifier.padding(10.dp),
                )
            }
            Spacer(modifier = Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "Автозапуск",
                    style = androidx.compose.material3.MaterialTheme.typography.titleMedium,
                    color = TextPrimary,
                )
                Text(
                    text = "Локальное расписание · демо",
                    style = androidx.compose.material3.MaterialTheme.typography.labelMedium,
                    color = TextSecondary,
                )
            }
            Switch(
                checked = state.scheduleEnabled,
                onCheckedChange = actions.onEnabledChanged,
                modifier = Modifier.testTag("local_schedule_enabled"),
                colors = SwitchDefaults.colors(
                    checkedThumbColor = Graphite,
                    checkedTrackColor = BatteryGreen,
                    uncheckedThumbColor = TextSecondary,
                    uncheckedTrackColor = CardBorder,
                ),
            )
        }
        Column(modifier = Modifier.alpha(if (state.scheduleEnabled) 1f else 0.45f)) {
            OutlinedButton(
                onClick = { showTimeEditor = true },
                enabled = state.scheduleEnabled,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 20.dp)
                    .testTag("local_schedule_time")
                    .then(Modifier),
                shape = RoundedCornerShape(16.dp),
                border = BorderStroke(1.dp, CardBorder),
                colors = ButtonDefaults.outlinedButtonColors(contentColor = TextPrimary),
            ) {
                Icon(
                    imageVector = Icons.Rounded.AccessTime,
                    contentDescription = null,
                    tint = PumpBlue,
                )
                Spacer(modifier = Modifier.width(12.dp))
                Text(
                    text = String.format(Locale.ROOT, "%02d:%02d", state.scheduleHour, state.scheduleMinute),
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Bold,
                )
                Spacer(modifier = Modifier.weight(1f))
                Text(
                    text = "Изменить",
                    style = androidx.compose.material3.MaterialTheme.typography.labelMedium,
                    color = PumpBlue,
                )
            }
            Text(
                text = "Дни недели",
                style = androidx.compose.material3.MaterialTheme.typography.labelMedium,
                color = TextSecondary,
                modifier = Modifier.padding(top = 18.dp, bottom = 10.dp),
            )
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(5.dp),
            ) {
                WeekDay.entries.forEach { day ->
                    ScheduleDayChip(
                        day = day,
                        selected = day in state.scheduleDays,
                        enabled = state.scheduleEnabled,
                        onClick = { actions.onDayToggled(day) },
                        modifier = Modifier.weight(1f),
                    )
                }
            }
            Text(
                text = "Длительность запуска",
                style = androidx.compose.material3.MaterialTheme.typography.labelMedium,
                color = TextSecondary,
                modifier = Modifier.padding(top = 18.dp, bottom = 8.dp),
            )
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                listOf(20, 25, 30).forEach { duration ->
                    PresetChip(
                        label = "$duration мин",
                        selected = state.scheduleDuration == duration,
                        onClick = { actions.onDurationSelected(duration) },
                        modifier = Modifier.weight(1f),
                        accent = PumpBlue,
                    )
                }
            }
            Text(
                text = "Демо: расписание не сохраняется и не запускает будильник.",
                style = androidx.compose.material3.MaterialTheme.typography.labelMedium,
                color = TextMuted,
                modifier = Modifier.padding(top = 14.dp),
            )
        }
    }

    if (showTimeEditor) {
        ScheduleTimeDialog(
            initialHour = state.scheduleHour,
            initialMinute = state.scheduleMinute,
            onDismiss = { showTimeEditor = false },
            onConfirm = { hour, minute ->
                actions.onTimeChanged(hour, minute)
                showTimeEditor = false
            },
        )
    }
}

@Composable
private fun ScheduleDayChip(
    day: WeekDay,
    selected: Boolean,
    enabled: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    androidx.compose.foundation.layout.Box(
        modifier = modifier
            .aspectRatio(1f)
            .clip(CircleShape)
            .clickable(enabled = enabled, onClick = onClick)
            .semantics {
                contentDescription = day.fullLabel
                this.selected = selected
            },
        contentAlignment = Alignment.Center,
    ) {
        Surface(
            modifier = Modifier.fillMaxSize(),
            shape = CircleShape,
            color = if (selected) PumpBlueSoft else CardBackground,
            border = BorderStroke(1.dp, if (selected) PumpBlue else CardBorder),
        ) {
            androidx.compose.foundation.layout.Box(contentAlignment = Alignment.Center) {
                Text(
                    text = day.shortLabel,
                    style = androidx.compose.material3.MaterialTheme.typography.labelMedium,
                    fontWeight = if (selected) FontWeight.Bold else FontWeight.Normal,
                    color = if (selected) PumpBlue else TextSecondary,
                )
            }
        }
    }
}

@Composable
private fun ScheduleTimeDialog(
    initialHour: Int,
    initialMinute: Int,
    onDismiss: () -> Unit,
    onConfirm: (Int, Int) -> Unit,
) {
    var hour by remember { mutableIntStateOf(initialHour) }
    var minute by remember { mutableIntStateOf(initialMinute) }

    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = CardBackground,
        titleContentColor = TextPrimary,
        textContentColor = TextSecondary,
        title = { Text("Время автозапуска") },
        text = {
            Column {
                Text(
                    text = String.format(Locale.ROOT, "%02d:%02d", hour, minute),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 16.dp),
                    fontSize = 40.sp,
                    fontWeight = FontWeight.Bold,
                    color = HeatingOrange,
                )
                Text("Часы: $hour", style = androidx.compose.material3.MaterialTheme.typography.labelLarge)
                Slider(
                    value = hour.toFloat(),
                    onValueChange = { hour = it.roundToInt() },
                    valueRange = 0f..23f,
                    colors = SliderDefaults.colors(
                        thumbColor = HeatingOrange,
                        activeTrackColor = HeatingOrange,
                        inactiveTrackColor = CardBorder,
                    ),
                )
                Text("Минуты: $minute", style = androidx.compose.material3.MaterialTheme.typography.labelLarge)
                Slider(
                    value = minute.toFloat(),
                    onValueChange = { minute = it.roundToInt() },
                    valueRange = 0f..59f,
                    colors = SliderDefaults.colors(
                        thumbColor = HeatingOrange,
                        activeTrackColor = HeatingOrange,
                        inactiveTrackColor = CardBorder,
                    ),
                )
            }
        },
        confirmButton = {
            TextButton(onClick = { onConfirm(hour, minute) }) {
                Text("Готово", color = HeatingOrange)
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Отмена", color = TextSecondary)
            }
        },
    )
}

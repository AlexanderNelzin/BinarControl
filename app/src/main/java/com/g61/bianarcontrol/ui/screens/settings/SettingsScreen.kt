package com.g61.bianarcontrol.ui.screens.settings

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.Send
import androidx.compose.material.icons.rounded.AccessTime
import androidx.compose.material.icons.rounded.Call
import androidx.compose.material.icons.rounded.NetworkCheck
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.Schedule
import androidx.compose.material.icons.rounded.SimCard
import androidx.compose.material.icons.rounded.Tag
import androidx.compose.material.icons.rounded.Visibility
import androidx.compose.material.icons.rounded.VisibilityOff
import androidx.compose.material.icons.rounded.VpnKey
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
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
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.g61.bianarcontrol.ui.components.BianarCard
import com.g61.bianarcontrol.ui.components.PresetChip
import com.g61.bianarcontrol.ui.components.SectionHeading
import com.g61.bianarcontrol.ui.state.ReheaterMode
import com.g61.bianarcontrol.ui.state.SettingsUiState
import com.g61.bianarcontrol.ui.state.WeekDay
import com.g61.bianarcontrol.ui.theme.BatteryGreen
import com.g61.bianarcontrol.ui.theme.BianarControlTheme
import com.g61.bianarcontrol.ui.theme.CardBackground
import com.g61.bianarcontrol.ui.theme.CardBorder
import com.g61.bianarcontrol.ui.theme.Graphite
import com.g61.bianarcontrol.ui.theme.HeatingOrange
import com.g61.bianarcontrol.ui.theme.HeatingOrangeSoft
import com.g61.bianarcontrol.ui.theme.PumpBlue
import com.g61.bianarcontrol.ui.theme.PumpBlueSoft
import com.g61.bianarcontrol.ui.theme.TextPrimary
import com.g61.bianarcontrol.ui.theme.TextSecondary
import com.g61.bianarcontrol.ui.theme.TextMuted
import java.util.Locale
import kotlin.math.roundToInt

data class SettingsActions(
    val onDeviceIdChanged: (String) -> Unit = {},
    val onSessionTokenChanged: (String) -> Unit = {},
    val onPhoneChanged: (String) -> Unit = {},
    val onSimSelected: (Int) -> Unit = {},
    val onBoilerTemperatureChanged: (Int) -> Unit = {},
    val onReheaterModeSelected: (ReheaterMode) -> Unit = {},
    val onReheaterThresholdChanged: (Int) -> Unit = {},
    val onReadBoiler: () -> Unit = {},
    val onWriteBoiler: () -> Unit = {},
    val onScheduleEnabledChanged: (Boolean) -> Unit = {},
    val onScheduleTimeChanged: (Int, Int) -> Unit = { _, _ -> },
    val onScheduleDurationSelected: (Int) -> Unit = {},
    val onScheduleDayToggled: (WeekDay) -> Unit = {},
    val onPing: () -> Unit = {},
)

@Composable
fun SettingsScreen(
    state: SettingsUiState,
    actions: SettingsActions,
    modifier: Modifier = Modifier,
) {
    var showTimeEditor by remember { mutableStateOf(false) }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .testTag("settings_list"),
        contentPadding = androidx.compose.foundation.layout.PaddingValues(
            start = 16.dp,
            end = 16.dp,
            top = 8.dp,
            bottom = 28.dp,
        ),
        verticalArrangement = Arrangement.spacedBy(14.dp),
    ) {
        item {
            DeviceLinkCard(state = state, actions = actions)
        }
        item {
            ConnectionCard(state = state, actions = actions)
        }
        item {
            BoilerSettingsCard(state = state, actions = actions)
        }
        item {
            ScheduleCard(
                state = state,
                actions = actions,
                onTimeClick = { showTimeEditor = true },
            )
        }
        item {
            OutlinedButton(
                onClick = actions.onPing,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                shape = RoundedCornerShape(16.dp),
                border = BorderStroke(1.dp, PumpBlue.copy(alpha = 0.4f)),
                colors = ButtonDefaults.outlinedButtonColors(contentColor = PumpBlue),
            ) {
                Icon(Icons.Rounded.NetworkCheck, contentDescription = null)
                Spacer(modifier = Modifier.width(8.dp))
                Text("Проверить связь", style = MaterialTheme.typography.titleMedium)
            }
        }
        item {
            Text(
                text = "UI-каркас · команды и расписание работают в демонстрационном режиме",
                style = MaterialTheme.typography.labelMedium,
                color = TextMuted,
                modifier = Modifier.padding(horizontal = 12.dp),
            )
        }
    }

    if (showTimeEditor) {
        TimeEditorDialog(
            initialHour = state.scheduleHour,
            initialMinute = state.scheduleMinute,
            onDismiss = { showTimeEditor = false },
            onConfirm = { hour, minute ->
                actions.onScheduleTimeChanged(hour, minute)
                showTimeEditor = false
            },
        )
    }
}

@Composable
private fun DeviceLinkCard(state: SettingsUiState, actions: SettingsActions) {
    var showToken by remember { mutableStateOf(false) }

    BianarCard {
        SectionHeading(title = "Привязка устройства", trailing = "rds2.advers.ru")
        Text(
            text = "Ручной ввод вместо привязки у автомобиля. Значения сохраняются на этом устройстве.",
            style = MaterialTheme.typography.labelMedium,
            color = TextSecondary,
            modifier = Modifier.padding(top = 8.dp),
        )
        OutlinedTextField(
            value = state.deviceId,
            onValueChange = actions.onDeviceIdChanged,
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 16.dp)
                .testTag("device_id_input"),
            label = { Text("Id модема") },
            leadingIcon = {
                Icon(Icons.Rounded.Tag, contentDescription = null, tint = PumpBlue)
            },
            singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            shape = RoundedCornerShape(14.dp),
            colors = settingsFieldColors(),
        )
        OutlinedTextField(
            value = state.sessionToken,
            onValueChange = actions.onSessionTokenChanged,
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 12.dp)
                .testTag("session_token_input"),
            label = { Text("Session-токен (Pairing)") },
            leadingIcon = {
                Icon(Icons.Rounded.VpnKey, contentDescription = null, tint = PumpBlue)
            },
            trailingIcon = {
                IconButton(onClick = { showToken = !showToken }) {
                    Icon(
                        imageVector = if (showToken) {
                            Icons.Rounded.VisibilityOff
                        } else {
                            Icons.Rounded.Visibility
                        },
                        contentDescription = if (showToken) "Скрыть токен" else "Показать токен",
                        tint = TextSecondary,
                    )
                }
            },
            visualTransformation = if (showToken) {
                VisualTransformation.None
            } else {
                PasswordVisualTransformation()
            },
            singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
            shape = RoundedCornerShape(14.dp),
            colors = settingsFieldColors(),
        )
        Text(
            text = "Id — SELECTED_DEVICE, токен — из logcat «PAIRING TOKEN … DRAGONFLY».",
            style = MaterialTheme.typography.labelMedium,
            color = TextMuted,
            modifier = Modifier.padding(top = 12.dp),
        )
    }
}

@Composable
private fun settingsFieldColors() = OutlinedTextFieldDefaults.colors(
    focusedBorderColor = PumpBlue,
    unfocusedBorderColor = CardBorder,
    focusedLabelColor = PumpBlue,
    unfocusedLabelColor = TextSecondary,
    focusedTextColor = TextPrimary,
    unfocusedTextColor = TextPrimary,
    cursorColor = PumpBlue,
)

@Composable
private fun ConnectionCard(state: SettingsUiState, actions: SettingsActions) {
    BianarCard {
        SectionHeading(title = "Подключение", trailing = "Адверс-4G")
        OutlinedTextField(
            value = state.modemPhone,
            onValueChange = actions.onPhoneChanged,
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 16.dp),
            label = { Text("Номер SIM-карты модема") },
            leadingIcon = {
                Icon(Icons.Rounded.Call, contentDescription = null, tint = PumpBlue)
            },
            singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
            shape = RoundedCornerShape(14.dp),
            colors = settingsFieldColors(),
        )
        Row(
            modifier = Modifier.padding(top = 18.dp, bottom = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Icon(
                imageVector = Icons.Rounded.SimCard,
                contentDescription = null,
                tint = TextSecondary,
                modifier = Modifier.size(20.dp),
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = "SIM для отправки команд",
                style = MaterialTheme.typography.labelMedium,
                color = TextSecondary,
            )
        }
        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            listOf(1, 2).forEach { sim ->
                PresetChip(
                    label = "SIM $sim",
                    selected = state.selectedSim == sim,
                    onClick = { actions.onSimSelected(sim) },
                    modifier = Modifier.weight(1f),
                    accent = PumpBlue,
                )
            }
        }
    }
}

@Composable
private fun BoilerSettingsCard(state: SettingsUiState, actions: SettingsActions) {
    BianarCard {
        SectionHeading(title = "Параметры котла", trailing = "Демо")
        OutlinedButton(
            onClick = actions.onReadBoiler,
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 16.dp)
                .height(56.dp),
            shape = RoundedCornerShape(14.dp),
            border = BorderStroke(1.dp, CardBorder),
            colors = ButtonDefaults.outlinedButtonColors(contentColor = TextPrimary),
        ) {
            Icon(Icons.Rounded.Refresh, contentDescription = null)
            Spacer(modifier = Modifier.width(8.dp))
            Text("Считать из котла", style = MaterialTheme.typography.labelLarge)
        }
        HorizontalDivider(
            modifier = Modifier.padding(vertical = 20.dp),
            color = CardBorder,
        )
        TemperatureSlider(
            title = "Целевая температура Тж",
            value = state.boilerTargetTemperature,
            valueRange = 65f..85f,
            onValueChange = actions.onBoilerTemperatureChanged,
        )
        HorizontalDivider(
            modifier = Modifier.padding(vertical = 20.dp),
            color = CardBorder,
        )
        Text(
            text = "Режим догревателя",
            style = MaterialTheme.typography.labelLarge,
            color = TextPrimary,
        )
        Row(
            modifier = Modifier.padding(top = 10.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            ReheaterMode.entries.forEach { mode ->
                PresetChip(
                    label = mode.label,
                    selected = state.reheaterMode == mode,
                    onClick = { actions.onReheaterModeSelected(mode) },
                    modifier = Modifier.weight(1f),
                )
            }
        }
        Column(
            modifier = Modifier
                .padding(top = 18.dp)
                .alpha(if (state.reheaterMode == ReheaterMode.OFF) 0.4f else 1f),
        ) {
            TemperatureSlider(
                title = "Порог догрева",
                value = state.reheaterThreshold,
                valueRange = 70f..85f,
                onValueChange = actions.onReheaterThresholdChanged,
                enabled = state.reheaterMode != ReheaterMode.OFF,
            )
        }
        Button(
            onClick = actions.onWriteBoiler,
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 18.dp)
                .height(56.dp),
            shape = RoundedCornerShape(14.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = HeatingOrange,
                contentColor = Graphite,
            ),
        ) {
            Icon(Icons.AutoMirrored.Rounded.Send, contentDescription = null)
            Spacer(modifier = Modifier.width(8.dp))
            Text("Записать в котёл", style = MaterialTheme.typography.titleMedium)
        }
    }
}

@Composable
private fun TemperatureSlider(
    title: String,
    value: Int,
    valueRange: ClosedFloatingPointRange<Float>,
    onValueChange: (Int) -> Unit,
    enabled: Boolean = true,
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(
            text = title,
            style = MaterialTheme.typography.labelLarge,
            color = TextSecondary,
        )
        Text(
            text = "$value °C",
            style = MaterialTheme.typography.titleLarge,
            color = HeatingOrange,
        )
    }
    Slider(
        value = value.toFloat(),
        onValueChange = { onValueChange(it.roundToInt()) },
        modifier = Modifier.padding(top = 6.dp),
        enabled = enabled,
        valueRange = valueRange,
        colors = SliderDefaults.colors(
            thumbColor = HeatingOrange,
            activeTrackColor = HeatingOrange,
            inactiveTrackColor = CardBorder,
            disabledThumbColor = TextMuted,
            disabledActiveTrackColor = TextMuted,
        ),
    )
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
    ) {
        Text(
            text = "${valueRange.start.roundToInt()} °C",
            style = MaterialTheme.typography.labelMedium,
            color = TextMuted,
        )
        Text(
            text = "${valueRange.endInclusive.roundToInt()} °C",
            style = MaterialTheme.typography.labelMedium,
            color = TextMuted,
        )
    }
}

@Composable
private fun ScheduleCard(
    state: SettingsUiState,
    actions: SettingsActions,
    onTimeClick: () -> Unit,
) {
    BianarCard {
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
                    style = MaterialTheme.typography.titleMedium,
                    color = TextPrimary,
                )
                Text(
                    text = "Локальное расписание",
                    style = MaterialTheme.typography.labelMedium,
                    color = TextSecondary,
                )
            }
            Switch(
                checked = state.scheduleEnabled,
                onCheckedChange = actions.onScheduleEnabledChanged,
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
                onClick = onTimeClick,
                enabled = state.scheduleEnabled,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 20.dp)
                    .height(72.dp),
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
                    text = String.format(
                        Locale.ROOT,
                        "%02d:%02d",
                        state.scheduleHour,
                        state.scheduleMinute,
                    ),
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Bold,
                )
                Spacer(modifier = Modifier.weight(1f))
                Text(
                    text = "Изменить",
                    style = MaterialTheme.typography.labelMedium,
                    color = PumpBlue,
                )
            }
            Text(
                text = "Дни недели",
                style = MaterialTheme.typography.labelMedium,
                color = TextSecondary,
                modifier = Modifier.padding(top = 18.dp, bottom = 10.dp),
            )
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(5.dp),
            ) {
                WeekDay.entries.forEach { day ->
                    DayChip(
                        day = day,
                        selected = day in state.scheduleDays,
                        enabled = state.scheduleEnabled,
                        onClick = { actions.onScheduleDayToggled(day) },
                        modifier = Modifier.weight(1f),
                    )
                }
            }
            Text(
                text = "Длительность запуска",
                style = MaterialTheme.typography.labelMedium,
                color = TextSecondary,
                modifier = Modifier.padding(top = 18.dp, bottom = 8.dp),
            )
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                listOf(20, 25, 30).forEach { duration ->
                    PresetChip(
                        label = "$duration мин",
                        selected = state.scheduleDuration == duration,
                        onClick = { actions.onScheduleDurationSelected(duration) },
                        modifier = Modifier.weight(1f),
                        accent = PumpBlue,
                    )
                }
            }
        }
    }
}

@Composable
private fun DayChip(
    day: WeekDay,
    selected: Boolean,
    enabled: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Box(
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
            Box(contentAlignment = Alignment.Center) {
                Text(
                    text = day.shortLabel,
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = if (selected) FontWeight.Bold else FontWeight.Normal,
                    color = if (selected) PumpBlue else TextSecondary,
                )
            }
        }
    }
}

@Composable
private fun TimeEditorDialog(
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
                Text("Часы: $hour", style = MaterialTheme.typography.labelLarge)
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
                Spacer(modifier = Modifier.height(8.dp))
                Text("Минуты: $minute", style = MaterialTheme.typography.labelLarge)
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

@Preview(name = "Настройки", showBackground = true, backgroundColor = 0xFF0E1116, widthDp = 393, heightDp = 852)
@Composable
private fun SettingsScreenPreview() {
    BianarControlTheme {
        SettingsScreen(
            state = SettingsUiState(),
            actions = SettingsActions(),
        )
    }
}

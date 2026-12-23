package com.g61.binarcontrol.ui.screens.control

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Air
import androidx.compose.material.icons.rounded.BatteryFull
import androidx.compose.material.icons.rounded.Call
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.LinkOff
import androidx.compose.material.icons.rounded.LocalFireDepartment
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.Schedule
import androidx.compose.material.icons.rounded.Sms
import androidx.compose.material.icons.rounded.Stop
import androidx.compose.material.icons.rounded.Thermostat
import androidx.compose.material.icons.rounded.Warning
import androidx.compose.material.icons.rounded.Wifi
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.selected
import androidx.compose.ui.semantics.semantics
import com.g61.binarcontrol.ui.components.BinarCard
import com.g61.binarcontrol.ui.components.SectionHeading
import com.g61.binarcontrol.ui.components.InteractionLogCard
import com.g61.binarcontrol.ui.state.CommunicationChannel
import com.g61.binarcontrol.ui.state.ControlUiState
import com.g61.binarcontrol.ui.state.SettingsUiState
import com.g61.binarcontrol.ui.theme.BatteryGreen
import com.g61.binarcontrol.ui.theme.BatteryGreenSoft
import com.g61.binarcontrol.ui.theme.BinarControlTheme
import com.g61.binarcontrol.ui.theme.CardBackground
import com.g61.binarcontrol.ui.theme.CardBorder
import com.g61.binarcontrol.ui.theme.ErrorRed
import com.g61.binarcontrol.ui.theme.ErrorRedSoft
import com.g61.binarcontrol.ui.theme.Graphite
import com.g61.binarcontrol.ui.theme.HeatingOrange
import com.g61.binarcontrol.ui.theme.HeatingOrangeSoft
import com.g61.binarcontrol.ui.theme.PumpBlue
import com.g61.binarcontrol.ui.theme.PumpBlueSoft
import com.g61.binarcontrol.ui.theme.TextPrimary
import com.g61.binarcontrol.ui.theme.TextSecondary
import com.g61.binarcontrol.ui.theme.WarningYellow
import java.util.Locale

private val durations = listOf(5, 10, 15, 20, 25, 30)
private val temperatures = listOf(65, 75, 85)

data class ControlActions(
    val onDurationSelected: (Int) -> Unit = {},
    val onTemperatureSelected: (Int) -> Unit = {},
    val onHeaterToggle: () -> Unit = {},
    val onStatus: () -> Unit = {},
    val onSmsStatus: () -> Unit = {},
    val onRecirculation: () -> Unit = {},
)

@Composable
fun ControlScreen(
    state: ControlUiState,
    actions: ControlActions,
    modifier: Modifier = Modifier,
    settings: SettingsUiState = SettingsUiState(),
    showRecirculationButton: Boolean = true,
) {
    val durationOptions = durations
    val temperatureOptions = temperatures
    Column(modifier = modifier.fillMaxSize()) {
        LazyColumn(
            modifier = Modifier
                .weight(1f)
                .testTag("control_list"),
            contentPadding = androidx.compose.foundation.layout.PaddingValues(
                start = 16.dp,
                end = 16.dp,
                top = 12.dp,
                bottom = 16.dp,
            ),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            item {
                HeroStatusCard(
                    state = state,
                    settings = settings,
                    onStatus = actions.onStatus,
                )
            }
            item {
                BinarCard {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Text(
                            text = "Параметры запуска",
                            style = MaterialTheme.typography.titleMedium,
                            color = TextPrimary,
                            modifier = Modifier.weight(1f),
                        )
                        Text(
                            text = if (state.isStartViaSms) "Запуск через SMS" else "По настройкам котла",
                            style = MaterialTheme.typography.labelMedium,
                            color = TextSecondary,
                        )
                    }
                    Text(
                        text = "Время работы, мин",
                        style = MaterialTheme.typography.bodySmall,
                        color = TextSecondary,
                        modifier = Modifier.padding(top = 8.dp, bottom = 4.dp),
                    )
                    Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                        durationOptions.forEach { duration ->
                            PresetButton(
                                label = duration.toString(),
                                selected = state.selectedDuration == duration,
                                onClick = { actions.onDurationSelected(duration) },
                                modifier = Modifier
                                    .weight(1f)
                                    .testTag("duration_$duration"),
                                contentDescription = "$duration мин",
                            )
                        }
                    }
                    Text(
                        text = "Целевая температура",
                        style = MaterialTheme.typography.bodySmall,
                        color = TextSecondary,
                        modifier = Modifier.padding(top = 8.dp, bottom = 4.dp),
                    )
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        temperatureOptions.forEach { temperature ->
                            PresetButton(
                                label = "$temperature °C",
                                selected = state.selectedTemperature == temperature,
                                onClick = { actions.onTemperatureSelected(temperature) },
                                modifier = Modifier
                                    .weight(1f)
                                    .testTag("temperature_$temperature"),
                            )
                        }
                    }
                }
            }
            item {
                InteractionLogCard(entries = state.interactionLog)
            }
        }
        QuickControlDock(
            state = state,
            settings = settings,
            actions = actions,
            showRecirculationButton = showRecirculationButton,
        )
    }
}

private fun formatRemainingTime(totalSeconds: Long): String {
    val seconds = totalSeconds.coerceAtLeast(0L)
    return "%02d:%02d".format(seconds / 60L, seconds % 60L)
}

@Composable
private fun HeroStatusCard(
    state: ControlUiState,
    settings: SettingsUiState,
    onStatus: () -> Unit,
) {
    val heaterStatus = when {
        state.isConnecting -> "ПОДКЛЮЧЕНИЕ"
        !state.isConnected -> "ОФЛАЙН"
        !state.hasLiveState -> "НЕТ ДАННЫХ"
        state.isHeaterRunning -> "РАБОТАЕТ"
        else -> "ГОТОВ"
    }
    val target = settings.boilerMemoryTemperature
    val duration = when {
        settings.installedWorkTimeUnlimited -> "∞"
        settings.installedBoilerWorkTimeMinutes != null ->
            "${settings.installedBoilerWorkTimeMinutes} мин"
        else -> "— мин"
    }

    BinarCard(
        modifier = Modifier
            .clickable(
                onClick = onStatus,
                role = Role.Button,
            )
            .testTag("hero_status_card"),
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Row(
                modifier = Modifier.weight(1f),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Icon(
                    imageVector = Icons.Rounded.CheckCircle,
                    contentDescription = if (state.error == null) "Ошибок нет" else "Есть ошибка",
                    tint = if (state.error == null) BatteryGreen else ErrorRed,
                    modifier = Modifier.size(18.dp),
                )
                Text(
                    text = "Модем Адверс-4G",
                    style = MaterialTheme.typography.titleMedium,
                    color = TextPrimary,
                    modifier = Modifier.padding(start = 8.dp),
                )
            }
            StatusBadge(state = state, label = heaterStatus)
        }
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 8.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Row(verticalAlignment = Alignment.Bottom) {
                    Text(
                        text = state.temperatureC?.let { "$it°" } ?: "—",
                        fontSize = 32.sp,
                        lineHeight = 36.sp,
                        fontWeight = FontWeight.Bold,
                        color = TextPrimary,
                    )
                    if (state.temperatureC != null) {
                        Text(
                            text = "C",
                            style = MaterialTheme.typography.titleMedium,
                            color = TextSecondary,
                            modifier = Modifier.padding(start = 4.dp, bottom = 3.dp),
                        )
                    }
                }
                Text(
                    text = "Температура ОЖ",
                    style = MaterialTheme.typography.bodySmall,
                    color = TextSecondary,
                )
            }
            Surface(
                modifier = Modifier.weight(1f),
                shape = RoundedCornerShape(12.dp),
                color = if (state.batteryVoltage == null) CardBorder else BatteryGreenSoft,
                border = BorderStroke(1.dp, BatteryGreen.copy(alpha = 0.35f)),
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween,
                ) {
                    Column {
                        Text(
                            text = state.batteryVoltage?.let {
                                String.format(Locale.ROOT, "%.1f V", it)
                            } ?: "—",
                            style = MaterialTheme.typography.titleSmall.copy(
                                fontFamily = FontFamily.Monospace,
                            ),
                            color = state.batteryVoltage?.let(::batteryColor) ?: TextSecondary,
                        )
                        Text(
                            text = "АКБ (≥ 11.8 В)",
                            style = MaterialTheme.typography.bodySmall,
                            color = TextSecondary,
                        )
                    }
                    Icon(
                        imageVector = Icons.Rounded.BatteryFull,
                        contentDescription = "Напряжение аккумулятора",
                        tint = state.batteryVoltage?.let(::batteryColor) ?: TextSecondary,
                        modifier = Modifier.size(20.dp),
                    )
                }
            }
        }
        HorizontalDivider(
            modifier = Modifier.padding(vertical = 8.dp),
            color = CardBorder,
        )
        InfoLine(
            icon = Icons.Rounded.Thermostat,
            label = "Режим котла",
            value = when {
                !state.hasLiveState -> state.mode
                state.isHeaterRunning && state.runTime.isNotBlank() ->
                    "${state.mode} · ${state.runTime}"
                else -> state.mode
            },
            tint = HeatingOrange,
        )
        Spacer(modifier = Modifier.height(4.dp))
        InfoLine(
            icon = Icons.Rounded.Refresh,
            label = "Память котла",
            value = "$target °C · $duration · ${settings.reheaterMode.label}",
            tint = PumpBlue,
        )
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 4.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = Icons.Rounded.Schedule,
                    contentDescription = null,
                    tint = TextSecondary,
                    modifier = Modifier.size(15.dp),
                )
                Text(
                    text = state.lastUpdate,
                    style = MaterialTheme.typography.labelMedium.copy(
                        fontFamily = FontFamily.Monospace,
                    ),
                    color = TextSecondary,
                    modifier = Modifier.padding(start = 6.dp),
                )
            }
            Row(
                modifier = Modifier
                    .background(CardBorder, RoundedCornerShape(50))
                    .padding(horizontal = 8.dp, vertical = 3.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Icon(
                    imageVector = Icons.Rounded.Refresh,
                    contentDescription = null,
                    tint = TextSecondary,
                    modifier = Modifier.size(14.dp),
                )
                Text(
                    text = "Обновить",
                    style = MaterialTheme.typography.labelSmall,
                    color = TextSecondary,
                    modifier = Modifier.padding(start = 4.dp),
                )
            }
        }
        if (state.error != null) {
            Spacer(modifier = Modifier.height(8.dp))
            Surface(
                shape = RoundedCornerShape(12.dp),
                color = ErrorRedSoft,
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 12.dp, vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Warning,
                        contentDescription = null,
                        tint = ErrorRed,
                        modifier = Modifier.size(18.dp),
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = state.error,
                        style = MaterialTheme.typography.labelMedium,
                        color = ErrorRed,
                    )
                }
            }
        }
    }
}

@Composable
private fun PresetButton(
    label: String,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    contentDescription: String = label,
) {
    Surface(
        modifier = modifier
            .height(40.dp)
            .clickable(onClick = onClick, role = Role.RadioButton)
            .semantics {
                this.selected = selected
                this.contentDescription = contentDescription
            },
        shape = RoundedCornerShape(12.dp),
        color = if (selected) HeatingOrangeSoft else Graphite,
        border = BorderStroke(1.dp, if (selected) HeatingOrange else CardBorder),
    ) {
        Box(contentAlignment = Alignment.Center) {
            Text(
                text = label,
                style = MaterialTheme.typography.labelLarge,
                color = if (selected) TextPrimary else TextSecondary,
                fontFamily = FontFamily.Monospace,
            )
        }
    }
}

@Composable
private fun StatusBadge(state: ControlUiState, label: String) {
    val background = when {
        !state.isConnected -> ErrorRedSoft
        state.isHeaterRunning -> HeatingOrangeSoft
        else -> BatteryGreenSoft
    }
    val foreground = when {
        state.isConnecting -> PumpBlue
        !state.isConnected -> ErrorRed
        state.isHeaterRunning -> HeatingOrange
        !state.hasLiveState -> TextSecondary
        else -> BatteryGreen
    }
    Surface(shape = CircleShape, color = background) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            fontWeight = FontWeight.Bold,
            color = foreground,
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
        )
    }
}

@Composable
private fun InfoLine(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    label: String,
    value: String,
    tint: Color,
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Icon(icon, contentDescription = null, tint = tint, modifier = Modifier.size(16.dp))
        Text(
            text = label,
            style = MaterialTheme.typography.bodySmall,
            color = TextSecondary,
            modifier = Modifier
                .weight(1f)
                .padding(start = 6.dp),
        )
        Text(
            text = value,
            style = MaterialTheme.typography.labelMedium,
            color = TextPrimary,
        )
    }
}

@Composable
private fun QuickControlDock(
    state: ControlUiState,
    settings: SettingsUiState,
    actions: ControlActions,
    showRecirculationButton: Boolean,
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(Graphite)
            .padding(horizontal = 16.dp, vertical = 8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text(
                text = "Канал связи",
                style = MaterialTheme.typography.bodySmall,
                color = TextSecondary,
            )
            Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                if (settings.smsEconomyEnabled && settings.remainingSms.isNotBlank()) {
                    Surface(shape = CircleShape, color = CardBackground) {
                        Text(
                            text = "${settings.remainingSms} SMS",
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontFamily = FontFamily.Monospace,
                            ),
                            color = TextSecondary,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 5.dp),
                        )
                    }
                }
                ChannelBadge(
                    channel = if (state.isStartViaSms) CommunicationChannel.SMS
                    else state.communicationChannel,
                    deliveryPending = state.isSmsDeliveryPending,
                )
            }
        }
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            if (showRecirculationButton) {
                Button(
                    onClick = actions.onRecirculation,
                    enabled = state.canControl && !state.isCommandPending && !state.isConnecting,
                    modifier = Modifier
                        .weight(1f)
                        .height(56.dp)
                        .testTag("recirculation_button"),
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = PumpBlueSoft,
                        contentColor = PumpBlue,
                        disabledContainerColor = PumpBlueSoft,
                        disabledContentColor = PumpBlue.copy(alpha = 0.5f),
                    ),
                    border = BorderStroke(1.dp, PumpBlue.copy(alpha = 0.4f)),
                ) {
                    Icon(Icons.Rounded.Air, contentDescription = null, modifier = Modifier.size(20.dp))
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = state.recirculationRemainingSeconds
                            ?.let { "Помпа ${formatRemainingTime(it)}" }
                            ?: "Помпа",
                        style = MaterialTheme.typography.labelLarge,
                    )
                }
            }
            Button(
                onClick = actions.onHeaterToggle,
                enabled = !state.isCommandPending && !state.isConnecting &&
                    if (state.isHeaterRunning) state.canControl
                    else state.canControl || state.isStartViaSms,
                modifier = Modifier
                    .weight(1f)
                    .height(56.dp)
                    .testTag("heater_toggle"),
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (state.isHeaterRunning) ErrorRed else HeatingOrange,
                    contentColor = if (state.isHeaterRunning) Color.White else Graphite,
                ),
            ) {
                Icon(
                    imageVector = if (state.isHeaterRunning) Icons.Rounded.Stop
                    else Icons.Rounded.LocalFireDepartment,
                    contentDescription = null,
                    modifier = Modifier.size(20.dp),
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = when {
                        state.isConnecting -> "Подключение…"
                        state.isCommandPending -> "Ожидание…"
                        state.isHeaterRunning -> "Стоп"
                        else -> "Запуск"
                    },
                    style = MaterialTheme.typography.labelLarge,
                )
            }
        }
    }
}

@Composable
private fun ChannelBadge(
    channel: CommunicationChannel,
    deliveryPending: Boolean,
) {
    val color = when (channel) {
        CommunicationChannel.INTERNET -> PumpBlue
        CommunicationChannel.SMS -> WarningYellow
        CommunicationChannel.CALL -> HeatingOrange
        CommunicationChannel.OFFLINE -> ErrorRed
    }
    val icon = when (channel) {
        CommunicationChannel.INTERNET -> Icons.Rounded.Wifi
        CommunicationChannel.SMS -> Icons.Rounded.Sms
        CommunicationChannel.CALL -> Icons.Rounded.Call
        CommunicationChannel.OFFLINE -> Icons.Rounded.LinkOff
    }
    Surface(
        shape = CircleShape,
        color = color.copy(alpha = 0.12f),
        modifier = Modifier.testTag("channel_indicator"),
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 7.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Icon(
                imageVector = icon,
                contentDescription = "Текущий канал: ${channel.label}",
                tint = color,
                modifier = Modifier.size(16.dp),
            )
            Spacer(modifier = Modifier.width(6.dp))
            Text(
                text = if (deliveryPending) "SMS · доставка…" else channel.label,
                style = MaterialTheme.typography.labelMedium,
                color = color,
            )
        }
    }
}

@Composable
private fun StatusLine(
    icon: @Composable () -> Unit,
    label: String,
    value: String,
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        icon()
        Spacer(modifier = Modifier.width(8.dp))
        Text(
            text = label,
            style = MaterialTheme.typography.bodyMedium,
            color = TextSecondary,
            modifier = Modifier.weight(1f),
        )
        Text(
            text = value,
            style = MaterialTheme.typography.labelLarge,
            color = TextPrimary,
        )
    }
}

private fun batteryColor(voltage: Float): Color =
    if (voltage >= 11.8f) BatteryGreen else WarningYellow

@Preview(name = "Управление", showBackground = true, backgroundColor = 0xFF0E1116, widthDp = 393, heightDp = 852)
@Composable
private fun ControlScreenPreview() {
    BinarControlTheme {
        ControlScreen(
            state = ControlUiState(
                temperatureC = -2,
                batteryVoltage = 12.4f,
                mode = "Остановлен",
                lastUpdate = "16:59:49",
                selectedDuration = 20,
                selectedTemperature = 85,
                communicationChannel = CommunicationChannel.INTERNET,
                isConnected = true,
                hasLiveState = true,
                canControl = true,
                interactionLog = listOf(
                    com.g61.binarcontrol.ui.state.InteractionLogEntry(
                        id = 1,
                        channel = com.g61.binarcontrol.ui.state.InteractionChannel.WEBSOCKET,
                        direction = com.g61.binarcontrol.ui.state.InteractionDirection.INCOMING,
                        title = "Параметры котла",
                        body = "Интернет · Тж 85 °C, 20 мин",
                        time = "16:59",
                        status = "Получено",
                    ),
                    com.g61.binarcontrol.ui.state.InteractionLogEntry(
                        id = 2,
                        channel = com.g61.binarcontrol.ui.state.InteractionChannel.CALL,
                        direction = com.g61.binarcontrol.ui.state.InteractionDirection.OUTGOING,
                        title = "Запуск звонком",
                        body = "Звонок",
                        time = "16:42",
                        status = "звонок не выполнен",
                        isDemo = true,
                    ),
                    com.g61.binarcontrol.ui.state.InteractionLogEntry(
                        id = 3,
                        channel = com.g61.binarcontrol.ui.state.InteractionChannel.SMS,
                        direction = com.g61.binarcontrol.ui.state.InteractionDirection.INCOMING,
                        title = "Ответ модема (SMS)",
                        body = "Остановлен · U=12.4 V · T=-2 °C",
                        time = "16:30",
                        status = "Получено",
                    ),
                ),
            ),
            actions = ControlActions(),
            settings = SettingsUiState(
                boilerMemoryTemperature = 85,
                installedBoilerWorkTimeMinutes = 20,
                installedBoilerTargetTemperature = 85,
            ),
        )
    }
}

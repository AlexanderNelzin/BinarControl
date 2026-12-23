package com.g61.binarcontrol.ui.screens.control

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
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
import androidx.compose.material.icons.rounded.CallEnd
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Error
import androidx.compose.material.icons.rounded.LinkOff
import androidx.compose.material.icons.rounded.LocalFireDepartment
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.Sms
import androidx.compose.material.icons.rounded.Stop
import androidx.compose.material.icons.rounded.Thermostat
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
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.g61.binarcontrol.ui.components.BinarCard
import com.g61.binarcontrol.ui.components.PresetChip
import com.g61.binarcontrol.ui.components.SectionHeading
import com.g61.binarcontrol.ui.components.InteractionLogCard
import com.g61.binarcontrol.ui.state.CommunicationChannel
import com.g61.binarcontrol.ui.state.ControlUiState
import com.g61.binarcontrol.ui.theme.BatteryGreen
import com.g61.binarcontrol.ui.theme.BatteryGreenSoft
import com.g61.binarcontrol.ui.theme.BinarControlTheme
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

private val durations = listOf(20, 25, 30)
private val temperatures = listOf(65, 75, 85)

data class ControlActions(
    val onDurationSelected: (Int) -> Unit = {},
    val onTemperatureSelected: (Int) -> Unit = {},
    val onHeaterToggle: () -> Unit = {},
    val onStatus: () -> Unit = {},
    val onConnect: () -> Unit = {},
    val onSmsStatus: () -> Unit = {},
    val onRecirculation: () -> Unit = {},
    val onCallStart: () -> Unit = {},
    val onCallStop: () -> Unit = {},
)

@Composable
fun ControlScreen(
    state: ControlUiState,
    actions: ControlActions,
    modifier: Modifier = Modifier,
    showRecirculationButton: Boolean = true,
) {
    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .testTag("control_list"),
        contentPadding = androidx.compose.foundation.layout.PaddingValues(
            start = 16.dp,
            end = 16.dp,
            top = 8.dp,
            bottom = 28.dp,
        ),
        verticalArrangement = Arrangement.spacedBy(14.dp),
    ) {
        item {
            HeroStatusCard(state = state, onConnect = actions.onConnect)
        }
        item {
            BinarCard {
                SectionHeading(title = "Параметры запуска", trailing = "SMS · демо")
                Text(
                    text = "Время и температура не передаются командами WebSocket.",
                    style = MaterialTheme.typography.labelMedium,
                    color = TextSecondary,
                    modifier = Modifier.padding(top = 8.dp),
                )
                Text(
                    text = "Время работы",
                    style = MaterialTheme.typography.labelMedium,
                    color = TextSecondary,
                    modifier = Modifier.padding(top = 18.dp, bottom = 8.dp),
                )
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    durations.forEach { duration ->
                        PresetChip(
                            label = "$duration мин",
                            selected = state.selectedDuration == duration,
                            onClick = { actions.onDurationSelected(duration) },
                            modifier = Modifier.weight(1f),
                        )
                    }
                }
                Text(
                    text = "Целевая температура",
                    style = MaterialTheme.typography.labelMedium,
                    color = TextSecondary,
                    modifier = Modifier.padding(top = 14.dp, bottom = 8.dp),
                )
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    temperatures.forEach { temperature ->
                        PresetChip(
                            label = "$temperature°C",
                            selected = state.selectedTemperature == temperature,
                            onClick = { actions.onTemperatureSelected(temperature) },
                            modifier = Modifier.weight(1f),
                        )
                    }
                }
            }
        }
        item {
            Column {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 10.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Text(
                        text = "Канал связи",
                        style = MaterialTheme.typography.labelMedium,
                        color = TextSecondary,
                    )
                    ChannelBadge(
                        channel = state.communicationChannel,
                        deliveryPending = state.isSmsDeliveryPending,
                    )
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
                            ),
                            border = BorderStroke(1.dp, PumpBlue.copy(alpha = 0.35f)),
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Air,
                                contentDescription = null,
                                modifier = Modifier.size(20.dp),
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = "Рециркуляция",
                                style = MaterialTheme.typography.labelLarge.copy(fontSize = 12.sp),
                            )
                        }
                    }
                    Button(
                        onClick = actions.onHeaterToggle,
                        enabled = state.canControl && !state.isCommandPending && !state.isConnecting,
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
                            imageVector = if (state.isHeaterRunning) {
                                Icons.Rounded.Stop
                            } else {
                                Icons.Rounded.LocalFireDepartment
                            },
                            contentDescription = null,
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                        text = when {
                            state.isConnecting -> "Подключение…"
                            state.isCommandPending -> "Ожидание…"
                            state.isHeaterRunning -> "Остановить"
                            else -> "Запустить"
                        },
                            style = MaterialTheme.typography.titleMedium,
                        )
                    }
                }
            }
        }
        item {
            BinarCard {
                SectionHeading(
                    title = "Управление звонком",
                    trailing = if (state.communicationChannel == CommunicationChannel.CALL) {
                        "Активный резерв"
                    } else {
                        "DTMF"
                    },
                )
                Row(
                    modifier = Modifier.padding(top = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    Button(
                        onClick = actions.onCallStart,
                        modifier = Modifier
                            .weight(1f)
                            .height(56.dp),
                        shape = RoundedCornerShape(16.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = HeatingOrangeSoft,
                            contentColor = HeatingOrange,
                        ),
                        border = BorderStroke(1.dp, HeatingOrange.copy(alpha = 0.35f)),
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Call,
                            contentDescription = null,
                            modifier = Modifier.size(20.dp),
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = "Старт звонком",
                            style = MaterialTheme.typography.labelLarge.copy(fontSize = 13.sp),
                        )
                    }
                    OutlinedButton(
                        onClick = actions.onCallStop,
                        modifier = Modifier
                            .weight(1f)
                            .height(56.dp),
                        shape = RoundedCornerShape(16.dp),
                        border = BorderStroke(1.dp, CardBorder),
                        colors = ButtonDefaults.outlinedButtonColors(contentColor = TextPrimary),
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.CallEnd,
                            contentDescription = null,
                            modifier = Modifier.size(20.dp),
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = "Стоп звонком",
                            style = MaterialTheme.typography.labelLarge.copy(fontSize = 13.sp),
                        )
                    }
                }
            }
        }
        item {
            OutlinedButton(
                onClick = actions.onStatus,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                shape = RoundedCornerShape(16.dp),
                border = BorderStroke(1.dp, CardBorder),
                colors = ButtonDefaults.outlinedButtonColors(contentColor = TextPrimary),
            ) {
                Icon(
                    imageVector = Icons.Rounded.Refresh,
                    contentDescription = null,
                    modifier = Modifier.size(20.dp),
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text("Обновить статус", style = MaterialTheme.typography.labelLarge)
            }
        }
        item {
            InteractionLogCard(entries = state.interactionLog)
        }
    }
}

@Composable
private fun HeroStatusCard(
    state: ControlUiState,
    onConnect: () -> Unit,
) {
    BinarCard {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .size(8.dp)
                        .background(
                            if (state.isConnected) BatteryGreen else ErrorRed,
                            CircleShape,
                        ),
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "Модем Адверс-4G",
                    style = MaterialTheme.typography.labelMedium,
                    color = TextSecondary,
                )
            }
            Surface(
                shape = CircleShape,
                color = when {
                    !state.isConnected -> ErrorRedSoft
                    state.isHeaterRunning -> HeatingOrangeSoft
                    else -> BatteryGreenSoft
                },
            ) {
                Text(
                    text = when {
                        state.isConnecting -> "ПОДКЛЮЧЕНИЕ"
                        !state.isConnected -> "ОФЛАЙН"
                        !state.hasLiveState -> "НЕТ ДАННЫХ"
                        state.isHeaterRunning -> "РАБОТАЕТ"
                        else -> "ГОТОВ"
                    },
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.Bold,
                    color = when {
                        state.isConnecting -> PumpBlue
                        !state.isConnected -> ErrorRed
                        !state.hasLiveState -> TextSecondary
                        state.isHeaterRunning -> HeatingOrange
                        else -> BatteryGreen
                    },
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                )
            }
        }
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 20.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Column {
                Row(verticalAlignment = Alignment.Bottom) {
                    Text(
                        text = state.temperatureC?.let { "$it°" } ?: "—",
                        fontSize = 68.sp,
                        lineHeight = 72.sp,
                        fontWeight = FontWeight.Bold,
                        color = if (state.isHeaterRunning) HeatingOrange else TextPrimary,
                    )
                    if (state.temperatureC != null) {
                        Text(
                            text = "C",
                            fontSize = 28.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = TextSecondary,
                            modifier = Modifier.padding(start = 4.dp, bottom = 10.dp),
                        )
                    }
                }
                Text(
                    text = "Температура ОЖ",
                    style = MaterialTheme.typography.bodyMedium,
                    color = TextSecondary,
                )
            }
            Surface(
                shape = RoundedCornerShape(16.dp),
                color = if (state.batteryVoltage == null) CardBorder else BatteryGreenSoft,
            ) {
                Column(
                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp),
                    horizontalAlignment = Alignment.End,
                ) {
                    Icon(
                        imageVector = Icons.Rounded.BatteryFull,
                        contentDescription = null,
                        tint = state.batteryVoltage?.let(::batteryColor) ?: TextSecondary,
                    )
                    Text(
                        text = state.batteryVoltage?.let {
                            String.format(Locale.ROOT, "%.1f V", it)
                        } ?: "—",
                        style = MaterialTheme.typography.titleMedium,
                        color = state.batteryVoltage?.let(::batteryColor) ?: TextSecondary,
                        modifier = Modifier.padding(top = 4.dp),
                    )
                    Text(
                        text = "АКБ",
                        style = MaterialTheme.typography.labelMedium,
                        color = TextSecondary,
                    )
                }
            }
        }
        HorizontalDivider(
            modifier = Modifier.padding(vertical = 18.dp),
            color = CardBorder,
        )
        StatusLine(
            icon = {
                Icon(
                    imageVector = Icons.Rounded.Thermostat,
                    contentDescription = null,
                    tint = HeatingOrange,
                    modifier = Modifier.size(20.dp),
                )
            },
            label = "Режим",
            value = when {
                !state.hasLiveState -> "Нет данных"
                state.isHeaterRunning -> "${state.mode} · ${state.runTime}"
                else -> state.mode
            },
        )
        Spacer(modifier = Modifier.height(12.dp))
        StatusLine(
            icon = {
                Icon(
                    imageVector = Icons.Rounded.Refresh,
                    contentDescription = null,
                    tint = TextSecondary,
                    modifier = Modifier.size(18.dp),
                )
            },
            label = "Обновлено",
            value = state.lastUpdate,
        )
        Spacer(modifier = Modifier.height(16.dp))
        Surface(
            shape = RoundedCornerShape(12.dp),
                color = when {
                    state.error != null -> ErrorRedSoft
                    state.hasLiveState -> BatteryGreenSoft
                    else -> CardBorder
                },
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp, vertical = 10.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Icon(
                    imageVector = if (state.error != null) {
                        Icons.Rounded.Error
                    } else if (state.hasLiveState) {
                        Icons.Rounded.CheckCircle
                    } else {
                        Icons.Rounded.LinkOff
                    },
                    contentDescription = null,
                    tint = when {
                        state.error != null -> ErrorRed
                        state.hasLiveState -> BatteryGreen
                        else -> TextSecondary
                    },
                    modifier = Modifier.size(18.dp),
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = state.error ?: when {
                        state.isConnecting -> "Проверка токена и подключение"
                        !state.isConnected -> "Подключите модем для получения состояния"
                        !state.hasLiveState -> "Ожидается состояние от модема"
                        else -> "Ошибок нет"
                    },
                    style = MaterialTheme.typography.labelMedium,
                    color = when {
                        state.error != null -> ErrorRed
                        state.hasLiveState -> BatteryGreen
                        else -> TextSecondary
                    },
                )
            }
        }
        if (!state.isConnected) {
            OutlinedButton(
                onClick = onConnect,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 12.dp)
                    .testTag("connect_device_button"),
                shape = RoundedCornerShape(12.dp),
                border = BorderStroke(1.dp, PumpBlue.copy(alpha = 0.4f)),
                colors = ButtonDefaults.outlinedButtonColors(contentColor = PumpBlue),
            ) {
                Icon(
                    imageVector = Icons.Rounded.Wifi,
                    contentDescription = null,
                    modifier = Modifier.size(18.dp),
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text("Подключить модем", style = MaterialTheme.typography.labelLarge)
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
            state = ControlUiState(),
            actions = ControlActions(),
        )
    }
}

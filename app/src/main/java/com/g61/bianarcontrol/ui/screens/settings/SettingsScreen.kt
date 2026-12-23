package com.g61.bianarcontrol.ui.screens.settings

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.Send
import androidx.compose.material.icons.rounded.Call
import androidx.compose.material.icons.rounded.NetworkCheck
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.SimCard
import androidx.compose.material.icons.rounded.Sms
import androidx.compose.material.icons.rounded.Tag
import androidx.compose.material.icons.rounded.Visibility
import androidx.compose.material.icons.rounded.VisibilityOff
import androidx.compose.material.icons.rounded.VpnKey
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
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.g61.bianarcontrol.ui.components.BianarCard
import com.g61.bianarcontrol.ui.components.PresetChip
import com.g61.bianarcontrol.ui.components.SectionHeading
import com.g61.bianarcontrol.ui.state.ReheaterMode
import com.g61.bianarcontrol.ui.state.SettingsUiState
import com.g61.bianarcontrol.ui.theme.BatteryGreen
import com.g61.bianarcontrol.ui.theme.BianarControlTheme
import com.g61.bianarcontrol.ui.theme.CardBorder
import com.g61.bianarcontrol.ui.theme.Graphite
import com.g61.bianarcontrol.ui.theme.HeatingOrange
import com.g61.bianarcontrol.ui.theme.HeatingOrangeSoft
import com.g61.bianarcontrol.ui.theme.PumpBlue
import com.g61.bianarcontrol.ui.theme.PumpBlueSoft
import com.g61.bianarcontrol.ui.theme.TextPrimary
import com.g61.bianarcontrol.ui.theme.TextSecondary
import com.g61.bianarcontrol.ui.theme.TextMuted
import kotlin.math.roundToInt

data class SettingsActions(
    val onDeviceIdChanged: (String) -> Unit = {},
    val onSessionTokenChanged: (String) -> Unit = {},
    val onPhoneChanged: (String) -> Unit = {},
    val onSimSelected: (Int) -> Unit = {},
    val onShowRecirculationChanged: (Boolean) -> Unit = {},
    val onSmsEconomyChanged: (Boolean) -> Unit = {},
    val onRemainingSmsChanged: (String) -> Unit = {},
    val onSmsPackageSizeChanged: (String) -> Unit = {},
    val onSmsResetDayChanged: (String) -> Unit = {},
    val onBoilerTemperatureChanged: (Int) -> Unit = {},
    val onReheaterModeSelected: (ReheaterMode) -> Unit = {},
    val onReheaterThresholdChanged: (Int) -> Unit = {},
    val onReadBoiler: () -> Unit = {},
    val onWriteBoiler: () -> Unit = {},
    val onCheckConnection: () -> Unit = {},
)

@Composable
fun SettingsScreen(
    state: SettingsUiState,
    actions: SettingsActions,
    modifier: Modifier = Modifier,
) {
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
            CommunicationSettingsCard(state = state, actions = actions)
        }
        item {
            BoilerSettingsCard(state = state, actions = actions)
        }
        item {
            OutlinedButton(
                onClick = actions.onCheckConnection,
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
private fun CommunicationSettingsCard(state: SettingsUiState, actions: SettingsActions) {
    BianarCard {
        SectionHeading(title = "Управление и SMS", trailing = "Резервные каналы")
        Text(
            text = "Приоритет: интернет → SMS с подтверждением доставки → звонок.",
            style = MaterialTheme.typography.labelMedium,
            color = TextSecondary,
            modifier = Modifier.padding(top = 8.dp, bottom = 6.dp),
        )
        SettingSwitchRow(
            title = "Кнопка рециркуляции",
            subtitle = "Показывать слева от кнопки нагрева",
            checked = state.showRecirculationButton,
            onCheckedChange = actions.onShowRecirculationChanged,
            modifier = Modifier.testTag("recirculation_setting"),
        )
        HorizontalDivider(
            modifier = Modifier.padding(vertical = 14.dp),
            color = CardBorder,
        )
        SettingSwitchRow(
            title = "Экономия SMS",
            subtitle = if (state.smsEconomyEnabled) {
                "Без ответных SMS и автоматического запроса статуса. Обновление — только вручную."
            } else {
                "Ответные SMS разрешены. Период автоматического обновления будет выбран позже."
            },
            checked = state.smsEconomyEnabled,
            onCheckedChange = actions.onSmsEconomyChanged,
            modifier = Modifier.testTag("sms_economy_setting"),
        )
        HorizontalDivider(
            modifier = Modifier.padding(vertical = 16.dp),
            color = CardBorder,
        )
        Surface(
            shape = RoundedCornerShape(14.dp),
            color = PumpBlueSoft,
            modifier = Modifier
                .fillMaxWidth()
                .testTag("incoming_sms_counter"),
        ) {
            Row(
                modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Icon(
                    imageVector = Icons.Rounded.Sms,
                    contentDescription = null,
                    tint = PumpBlue,
                    modifier = Modifier.size(20.dp),
                )
                Spacer(modifier = Modifier.width(10.dp))
                Text(
                    text = "Входящие SMS",
                    style = MaterialTheme.typography.labelLarge,
                    color = TextPrimary,
                    modifier = Modifier.weight(1f),
                )
                Text(
                    text = state.incomingSmsCount.toString(),
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = PumpBlue,
                )
            }
        }
        OutlinedTextField(
            value = state.remainingSms,
            onValueChange = actions.onRemainingSmsChanged,
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 12.dp)
                .testTag("remaining_sms_input"),
            label = { Text("Остаток SMS") },
            placeholder = { Text("Введите текущий остаток") },
            singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            shape = RoundedCornerShape(14.dp),
            colors = settingsFieldColors(),
        )
        if (state.smsEconomyEnabled) {
            OutlinedTextField(
                value = state.smsPackageSize,
                onValueChange = actions.onSmsPackageSizeChanged,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 12.dp)
                    .testTag("sms_package_size_input"),
                label = { Text("Размер SMS-пакета") },
                placeholder = { Text("Например, 100") },
                singleLine = true,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                shape = RoundedCornerShape(14.dp),
                colors = settingsFieldColors(),
            )
            OutlinedTextField(
                value = state.smsResetDay,
                onValueChange = actions.onSmsResetDayChanged,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 12.dp)
                    .testTag("sms_reset_day_input"),
                label = { Text("День ежемесячного сброса") },
                placeholder = { Text("1–31") },
                singleLine = true,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                shape = RoundedCornerShape(14.dp),
                colors = settingsFieldColors(),
            )
            Text(
                text = "Демо: пакет и день сброса сохраняются, автоматический расчёт и сброс не выполняются.",
                style = MaterialTheme.typography.labelMedium,
                color = TextMuted,
                modifier = Modifier.padding(top = 10.dp),
            )
        }
        Text(
            text = "Остаток по тарифу вводится вручную. Счётчик входящих SMS пополняется при ответах модема.",
            style = MaterialTheme.typography.labelMedium,
            color = TextMuted,
            modifier = Modifier.padding(top = 10.dp),
        )
    }
}

@Composable
private fun SettingSwitchRow(
    title: String,
    subtitle: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = title,
                style = MaterialTheme.typography.labelLarge,
                color = TextPrimary,
            )
            Text(
                text = subtitle,
                style = MaterialTheme.typography.labelMedium,
                color = TextSecondary,
                modifier = Modifier.padding(top = 4.dp, end = 12.dp),
            )
        }
        Switch(
            checked = checked,
            onCheckedChange = onCheckedChange,
            modifier = modifier,
            colors = SwitchDefaults.colors(
                checkedThumbColor = Graphite,
                checkedTrackColor = BatteryGreen,
                uncheckedThumbColor = TextSecondary,
                uncheckedTrackColor = CardBorder,
            ),
        )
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
@Preview(name = "Настройки", showBackground = true, backgroundColor = 0xFF0E1116, widthDp = 393, heightDp = 852)
private fun SettingsScreenPreview() {
    BianarControlTheme {
        SettingsScreen(
            state = SettingsUiState(),
            actions = SettingsActions(),
        )
    }
}

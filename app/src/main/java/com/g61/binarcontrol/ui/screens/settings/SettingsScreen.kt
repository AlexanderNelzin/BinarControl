package com.g61.binarcontrol.ui.screens.settings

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
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.Send
import androidx.compose.material.icons.rounded.Call
import androidx.compose.material.icons.rounded.NetworkCheck
import androidx.compose.material.icons.rounded.Sms
import androidx.compose.material.icons.rounded.Tag
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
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
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.g61.binarcontrol.ui.components.BinarCard
import com.g61.binarcontrol.ui.components.PresetChip
import com.g61.binarcontrol.ui.components.SectionHeading
import com.g61.binarcontrol.ui.state.ReheaterMode
import com.g61.binarcontrol.ui.state.SettingsUiState
import com.g61.binarcontrol.ui.theme.BatteryGreen
import com.g61.binarcontrol.ui.theme.BinarControlTheme
import com.g61.binarcontrol.ui.theme.CardBorder
import com.g61.binarcontrol.ui.theme.Graphite
import com.g61.binarcontrol.ui.theme.HeatingOrange
import com.g61.binarcontrol.ui.theme.HeatingOrangeSoft
import com.g61.binarcontrol.ui.theme.PumpBlue
import com.g61.binarcontrol.ui.theme.PumpBlueSoft
import com.g61.binarcontrol.ui.theme.TextPrimary
import com.g61.binarcontrol.ui.theme.TextSecondary
import com.g61.binarcontrol.ui.theme.TextMuted
import kotlin.math.roundToInt

data class SettingsActions(
    val onDeviceIdChanged: (String) -> Unit = {},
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
            top = 12.dp,
            bottom = 112.dp,
        ),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        item {
            BoilerSettingsCard(state = state, actions = actions)
        }
        item {
            CommunicationSettingsCard(state = state, actions = actions)
        }
        item {
            ConnectionCard(state = state, actions = actions)
        }
        item {
            InterfaceSettingsCard(state = state, actions = actions)
        }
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
    BinarCard {
        SectionHeading(title = "Подключение и модем", trailing = "rds2.advers.ru")
        OutlinedTextField(
            value = state.deviceId,
            onValueChange = actions.onDeviceIdChanged,
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 12.dp)
                .testTag("device_id_input"),
            label = { Text("ID модема") },
            supportingText = { Text("Токен обновляется автоматически и не отображается") },
            leadingIcon = {
                Icon(Icons.Rounded.Tag, contentDescription = null, tint = PumpBlue)
            },
            singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            shape = RoundedCornerShape(14.dp),
            colors = settingsFieldColors(),
        )
        OutlinedTextField(
            value = state.modemPhone,
            onValueChange = actions.onPhoneChanged,
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 4.dp),
            label = { Text("Номер SIM-карты модема") },
            leadingIcon = {
                Icon(Icons.Rounded.Call, contentDescription = null, tint = PumpBlue)
            },
            singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
            shape = RoundedCornerShape(14.dp),
            colors = settingsFieldColors(),
        )
        Text(
            text = "SIM для отправки команд",
            style = MaterialTheme.typography.labelMedium,
            color = TextSecondary,
            modifier = Modifier.padding(top = 12.dp, bottom = 4.dp),
        )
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
        OutlinedButton(
            onClick = actions.onCheckConnection,
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 12.dp)
                .height(56.dp)
                .testTag("check_connection"),
            shape = RoundedCornerShape(16.dp),
            border = BorderStroke(1.dp, PumpBlue.copy(alpha = 0.4f)),
            colors = ButtonDefaults.outlinedButtonColors(
                containerColor = PumpBlueSoft,
                contentColor = PumpBlue,
            ),
        ) {
            Icon(Icons.Rounded.NetworkCheck, contentDescription = null)
            Spacer(modifier = Modifier.width(8.dp))
            Text("Подключить и проверить", style = MaterialTheme.typography.titleMedium)
        }
    }
}

@Composable
private fun CommunicationSettingsCard(state: SettingsUiState, actions: SettingsActions) {
    BinarCard {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = "Экономия SMS",
                        style = MaterialTheme.typography.titleMedium,
                        color = TextPrimary,
                    )
                    if (state.smsEconomyEnabled) {
                        Surface(
                            shape = RoundedCornerShape(50),
                            color = PumpBlueSoft,
                            modifier = Modifier.padding(start = 8.dp),
                        ) {
                            Text(
                                text = "${state.remainingSms.ifBlank { "0" }} / ${state.smsPackageSize.ifBlank { "0" }}",
                                style = MaterialTheme.typography.labelSmall,
                                color = PumpBlue,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                            )
                        }
                    }
                }
                Text(
                    text = "Без автоопроса · учёт входящих ответов",
                    style = MaterialTheme.typography.bodySmall,
                    color = TextSecondary,
                    modifier = Modifier.padding(top = 2.dp),
                )
            }
            Switch(
                checked = state.smsEconomyEnabled,
                onCheckedChange = actions.onSmsEconomyChanged,
                modifier = Modifier.testTag("sms_economy_setting"),
                colors = SwitchDefaults.colors(
                    checkedThumbColor = Graphite,
                    checkedTrackColor = BatteryGreen,
                    uncheckedThumbColor = TextSecondary,
                    uncheckedTrackColor = CardBorder,
                ),
            )
        }
        if (state.smsEconomyEnabled) {
            HorizontalDivider(
                modifier = Modifier.padding(vertical = 12.dp),
                color = CardBorder,
            )
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 8.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(
                    text = "Счётчики пакета",
                    style = MaterialTheme.typography.labelLarge,
                    color = TextPrimary,
                )
                Surface(
                    shape = RoundedCornerShape(50),
                    color = PumpBlueSoft,
                    modifier = Modifier.testTag("incoming_sms_counter"),
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Sms,
                            contentDescription = null,
                            tint = PumpBlue,
                            modifier = Modifier.size(14.dp),
                        )
                        Text(
                            text = "Входящих: ${state.incomingSmsCount}",
                            style = MaterialTheme.typography.labelSmall,
                            color = PumpBlue,
                            modifier = Modifier.padding(start = 5.dp),
                        )
                    }
                }
            }
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                SmsCounterField(
                    label = "Остаток",
                    value = state.remainingSms,
                    onValueChange = actions.onRemainingSmsChanged,
                    modifier = Modifier.weight(1f).testTag("remaining_sms_input"),
                    inputTestTag = "remaining_sms_text_field",
                )
                SmsCounterField(
                    label = "Пакет",
                    value = state.smsPackageSize,
                    onValueChange = actions.onSmsPackageSizeChanged,
                    modifier = Modifier.weight(1f).testTag("sms_package_size_input"),
                    inputTestTag = "sms_package_size_text_field",
                )
                SmsCounterField(
                    label = "Сброс (день)",
                    value = state.smsResetDay,
                    onValueChange = actions.onSmsResetDayChanged,
                    modifier = Modifier.weight(1f).testTag("sms_reset_day_input"),
                    inputTestTag = "sms_reset_day_text_field",
                )
            }
            Text(
                text = "Остаток задаётся вручную; счётчик входящих пополняется при ответах модема.",
                style = MaterialTheme.typography.bodySmall,
                color = TextSecondary,
                modifier = Modifier.padding(top = 10.dp),
            )
        }
    }
}

@Composable
private fun SmsCounterField(
    label: String,
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    inputTestTag: String,
) {
    Column(modifier = modifier) {
        Text(
            text = label,
            style = MaterialTheme.typography.bodySmall,
            color = TextSecondary,
            maxLines = 1,
        )
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 4.dp)
                .height(44.dp),
            shape = RoundedCornerShape(12.dp),
            color = Graphite,
            border = BorderStroke(1.dp, CardBorder),
        ) {
            Row(
                modifier = Modifier.padding(horizontal = 12.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                BasicTextField(
                    value = value,
                    onValueChange = onValueChange,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag(inputTestTag),
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    textStyle = TextStyle(
                        color = TextPrimary,
                        fontFamily = androidx.compose.ui.text.font.FontFamily.Monospace,
                        fontSize = MaterialTheme.typography.bodyMedium.fontSize,
                    ),
                )
            }
        }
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
    BinarCard {
        SectionHeading(title = "Параметры котла", trailing = "Из модема")
        Column(modifier = Modifier.padding(top = 16.dp)) {
            TemperatureSlider(
                title = "Целевая температура Тж",
                value = state.boilerTargetTemperature,
                valueRange = 20f..95f,
                onValueChange = actions.onBoilerTemperatureChanged,
                modifier = Modifier.testTag("target_temperature_slider"),
            )
        }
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
                valueRange = 70f..95f,
                onValueChange = actions.onReheaterThresholdChanged,
                enabled = state.reheaterMode != ReheaterMode.OFF,
                modifier = Modifier.testTag("reheater_threshold_slider"),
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
private fun InterfaceSettingsCard(state: SettingsUiState, actions: SettingsActions) {
    BinarCard {
        SectionHeading(title = "Интерфейс", trailing = "Интернет → SMS → Звонок")
        Column(modifier = Modifier.padding(top = 12.dp)) {
            SettingSwitchRow(
                title = "Кнопка рециркуляции",
                subtitle = "Показывать «Помпу» на главном экране",
                checked = state.showRecirculationButton,
                onCheckedChange = actions.onShowRecirculationChanged,
                modifier = Modifier.testTag("recirculation_setting"),
            )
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
    modifier: Modifier = Modifier,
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
        modifier = modifier.padding(top = 6.dp),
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
    BinarControlTheme {
        SettingsScreen(
            state = SettingsUiState(
                deviceId = "74123",
                modemPhone = "+7 (9••) •••-••-46",
                smsEconomyEnabled = true,
                remainingSms = "125",
                smsPackageSize = "150",
                smsResetDay = "3",
                boilerMemoryTemperature = 85,
                boilerTargetTemperature = 85,
                reheaterMode = ReheaterMode.MANUAL,
                reheaterThreshold = 70,
            ),
            actions = SettingsActions(),
        )
    }
}

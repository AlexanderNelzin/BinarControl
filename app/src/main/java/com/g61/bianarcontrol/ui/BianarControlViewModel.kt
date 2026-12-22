package com.g61.bianarcontrol.ui

import androidx.lifecycle.ViewModel
import com.g61.bianarcontrol.data.DeviceCredentials
import com.g61.bianarcontrol.data.DeviceCredentialsStore
import com.g61.bianarcontrol.data.InMemoryDeviceCredentialsStore
import com.g61.bianarcontrol.ui.state.AppTab
import com.g61.bianarcontrol.ui.state.AppUiState
import com.g61.bianarcontrol.ui.state.ControlUiState
import com.g61.bianarcontrol.ui.state.InteractionChannel
import com.g61.bianarcontrol.ui.state.InteractionDirection
import com.g61.bianarcontrol.ui.state.InteractionLogEntry
import com.g61.bianarcontrol.ui.state.ReheaterMode
import com.g61.bianarcontrol.ui.state.WeekDay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class BianarControlViewModel(
    private val credentialsStore: DeviceCredentialsStore = InMemoryDeviceCredentialsStore(),
) : ViewModel() {
    private val _uiState = MutableStateFlow(AppUiState())
    val uiState: StateFlow<AppUiState> = _uiState.asStateFlow()

    init {
        val credentials = credentialsStore.load()
        _uiState.update {
            it.copy(
                settings = it.settings.copy(
                    deviceId = credentials.deviceId,
                    sessionToken = credentials.sessionToken,
                ),
            )
        }
    }

    fun selectTab(tab: AppTab) {
        _uiState.update { it.copy(selectedTab = tab) }
    }

    fun selectDuration(minutes: Int) {
        _uiState.update {
            it.copy(control = it.control.copy(selectedDuration = minutes))
        }
    }

    fun selectTemperature(temperature: Int) {
        _uiState.update {
            it.copy(control = it.control.copy(selectedTemperature = temperature))
        }
    }

    fun startHeater() {
        val state = _uiState.value
        val commands = buildList {
            if (state.control.selectedTemperature != state.settings.boilerMemoryTemperature) {
                add("*7.t${state.control.selectedTemperature}#")
            }
            add("*1.T${state.control.selectedDuration}#")
        }
        addDemoCommands(
            commands = commands,
            message = "Демо: запуск показан в интерфейсе, SMS не отправлены",
        ) {
            it.copy(
                isHeaterRunning = true,
                mode = "Нагрев",
                runTime = "0:00",
                lastUpdate = "только что · демо",
            )
        }
    }

    fun stopHeater() {
        addDemoCommands(
            commands = listOf("*3#"),
            message = "Демо: команда остановки не отправлена",
        ) {
            it.copy(
                isHeaterRunning = false,
                mode = "Остановлен",
                runTime = "0:00",
                lastUpdate = "только что · демо",
            )
        }
    }

    fun requestStatus() {
        addDemoCommands(listOf("*4#"), "Демо: запрос статуса не отправлен")
    }

    fun startPump() {
        addDemoCommands(
            commands = listOf("*2.T${_uiState.value.control.selectedDuration}#"),
            message = "Демо: команда помпы не отправлена",
        )
    }

    fun startHeaterByCall() {
        addDemoCall(
            title = "Запуск котла",
            dtmf = "1",
            message = "Демо: звонок для запуска не выполнен",
        ) {
            it.copy(
                isHeaterRunning = true,
                mode = "Нагрев",
                runTime = "0:00",
                lastUpdate = "только что · демо",
            )
        }
    }

    fun stopHeaterByCall() {
        addDemoCall(
            title = "Остановка котла",
            dtmf = "0",
            message = "Демо: звонок для остановки не выполнен",
        ) {
            it.copy(
                isHeaterRunning = false,
                mode = "Остановлен",
                runTime = "0:00",
                lastUpdate = "только что · демо",
            )
        }
    }

    fun toggleHeaterByCall() {
        if (_uiState.value.control.isHeaterRunning) {
            stopHeaterByCall()
        } else {
            startHeaterByCall()
        }
    }

    fun updateDeviceId(value: String) {
        _uiState.update {
            it.copy(settings = it.settings.copy(deviceId = value.filter(Char::isDigit)))
        }
        persistCredentials()
    }

    fun updateSessionToken(value: String) {
        _uiState.update {
            it.copy(
                settings = it.settings.copy(
                    sessionToken = value.replace("\"", "").trim(),
                ),
            )
        }
        persistCredentials()
    }

    private fun persistCredentials() {
        val settings = _uiState.value.settings
        credentialsStore.save(
            DeviceCredentials(
                deviceId = settings.deviceId,
                sessionToken = settings.sessionToken,
            ),
        )
    }

    fun updateModemPhone(phone: String) {
        _uiState.update {
            it.copy(settings = it.settings.copy(modemPhone = phone))
        }
    }

    fun selectSim(simSlot: Int) {
        _uiState.update {
            it.copy(
                control = it.control.copy(selectedSim = simSlot),
                settings = it.settings.copy(selectedSim = simSlot),
            )
        }
    }

    fun updateBoilerTargetTemperature(temperature: Int) {
        _uiState.update {
            it.copy(settings = it.settings.copy(boilerTargetTemperature = temperature))
        }
    }

    fun selectReheaterMode(mode: ReheaterMode) {
        _uiState.update {
            it.copy(settings = it.settings.copy(reheaterMode = mode))
        }
    }

    fun updateReheaterThreshold(temperature: Int) {
        _uiState.update {
            it.copy(settings = it.settings.copy(reheaterThreshold = temperature))
        }
    }

    fun readBoilerSettings() {
        addDemoCommands(listOf("*7#"), "Демо: запрос настроек котла не отправлен")
    }

    fun writeBoilerSettings() {
        val settings = _uiState.value.settings
        val reheaterCommand = when (settings.reheaterMode) {
            ReheaterMode.OFF -> "*7.W0#"
            ReheaterMode.AUTO -> "*7.W2N${settings.reheaterThreshold}#"
            ReheaterMode.MANUAL -> "*7.W3N${settings.reheaterThreshold}#"
        }
        addDemoCommands(
            commands = listOf("*7.t${settings.boilerTargetTemperature}#", reheaterCommand),
            message = "Демо: настройки сохранены только в интерфейсе",
        )
        _uiState.update {
            it.copy(
                settings = it.settings.copy(
                    boilerMemoryTemperature = settings.boilerTargetTemperature,
                ),
            )
        }
    }

    fun setScheduleEnabled(enabled: Boolean) {
        _uiState.update {
            it.copy(settings = it.settings.copy(scheduleEnabled = enabled))
        }
    }

    fun updateScheduleTime(hour: Int, minute: Int) {
        _uiState.update {
            it.copy(settings = it.settings.copy(scheduleHour = hour, scheduleMinute = minute))
        }
    }

    fun selectScheduleDuration(minutes: Int) {
        _uiState.update {
            it.copy(settings = it.settings.copy(scheduleDuration = minutes))
        }
    }

    fun toggleScheduleDay(day: WeekDay) {
        _uiState.update {
            val days = it.settings.scheduleDays
            it.copy(
                settings = it.settings.copy(
                    scheduleDays = if (day in days) days - day else days + day,
                ),
            )
        }
    }

    fun pingModem() {
        addDemoCommands(listOf("ping"), "Демо: проверка связи не выполнялась")
    }

    fun consumeDemoMessage() {
        _uiState.update { it.copy(demoMessage = null) }
    }

    private fun addDemoCommands(
        commands: List<String>,
        message: String,
        transform: (ControlUiState) -> ControlUiState = { it },
    ) {
        val entries = commands.map { command ->
            InteractionLogEntry(
                id = 0,
                channel = InteractionChannel.SMS,
                direction = InteractionDirection.OUTGOING,
                title = command,
                body = "",
                time = "Сейчас",
                status = "Демо · не отправлено",
            )
        }
        addDemoInteractions(entries, message, transform)
    }

    private fun addDemoCall(
        title: String,
        dtmf: String,
        message: String,
        transform: (ControlUiState) -> ControlUiState,
    ) {
        val phone = _uiState.value.settings.modemPhone.filter { it.isDigit() || it == '+' }
        addDemoInteractions(
            entries = listOf(
                InteractionLogEntry(
                    id = 0,
                    channel = InteractionChannel.CALL,
                    direction = InteractionDirection.OUTGOING,
                    title = title,
                    body = "$phone,,$dtmf",
                    time = "Сейчас",
                    status = "Демо · звонок не выполнен",
                ),
            ),
            message = message,
            transform = transform,
        )
    }

    private fun addDemoInteractions(
        entries: List<InteractionLogEntry>,
        message: String,
        transform: (ControlUiState) -> ControlUiState = { it },
    ) {
        _uiState.update { state ->
            val firstId = (state.control.interactionLog.maxOfOrNull(InteractionLogEntry::id) ?: 0) + 1
            val identifiedEntries = entries.asReversed().mapIndexed { index, entry ->
                entry.copy(id = firstId + index)
            }
            val transformedControl = transform(state.control)
            state.copy(
                control = transformedControl.copy(
                    interactionLog = (identifiedEntries + transformedControl.interactionLog)
                        .take(MAX_LOG_ENTRIES),
                ),
                demoMessage = message,
            )
        }
    }

    private companion object {
        const val MAX_LOG_ENTRIES = 8
    }
}

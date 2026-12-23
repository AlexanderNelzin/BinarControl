package com.g61.bianarcontrol.ui

import androidx.lifecycle.ViewModel
import com.g61.bianarcontrol.data.CommunicationSettings
import com.g61.bianarcontrol.data.CommunicationSettingsStore
import com.g61.bianarcontrol.data.DeviceCredentials
import com.g61.bianarcontrol.data.DeviceCredentialsStore
import com.g61.bianarcontrol.data.InMemoryCommunicationSettingsStore
import com.g61.bianarcontrol.data.InMemoryDeviceCredentialsStore
import com.g61.bianarcontrol.ui.state.AppTab
import com.g61.bianarcontrol.ui.state.AppUiState
import com.g61.bianarcontrol.ui.state.CommunicationChannel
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
    private val communicationStore: CommunicationSettingsStore = InMemoryCommunicationSettingsStore(),
) : ViewModel() {
    private val _uiState = MutableStateFlow(AppUiState())
    val uiState: StateFlow<AppUiState> = _uiState.asStateFlow()

    private var pendingSmsAction: PendingSmsAction? = null

    init {
        val credentials = credentialsStore.load()
        val communication = communicationStore.load()
        _uiState.update {
            it.copy(
                settings = it.settings.copy(
                    deviceId = credentials.deviceId,
                    sessionToken = credentials.sessionToken,
                    showRecirculationButton = communication.showRecirculationButton,
                    smsEconomyEnabled = communication.smsEconomyEnabled,
                    incomingSmsCount = communication.incomingSmsCount,
                    remainingSms = communication.remainingSms,
                    smsPackageSize = communication.smsPackageSize,
                    smsResetDay = communication.smsResetDay,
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

    fun toggleHeater() {
        if (_uiState.value.control.isHeaterRunning) stopHeater() else startHeater()
    }

    fun startHeater() {
        val state = _uiState.value
        val commands = buildList {
            if (state.control.selectedTemperature != state.settings.boilerMemoryTemperature) {
                add("*7.t${state.control.selectedTemperature}#")
            }
            add("*1.T${state.control.selectedDuration}#")
        }
        dispatchControl(
            commands = commands,
            message = "Демо: запуск показан в интерфейсе, команда не отправлена",
        ) {
            it.copy(
                isHeaterRunning = true,
                mode = "Нагрев",
                runTime = "0:00",
            )
        }
    }

    fun stopHeater() {
        dispatchControl(
            commands = listOf("*3#"),
            message = "Демо: команда остановки не отправлена",
        ) {
            it.copy(
                isHeaterRunning = false,
                mode = "Остановлен",
                runTime = "0:00",
            )
        }
    }

    fun startRecirculation() {
        dispatchControl(
            commands = listOf("*2.T${_uiState.value.control.selectedDuration}#"),
            message = "Демо: команда рециркуляции не отправлена",
        ) {
            it.copy(mode = "Рециркуляция")
        }
    }

    /** Старый публичный метод оставлен для совместимости с существующими вызовами. */
    fun startPump() = startRecirculation()

    fun requestStatus() {
        val control = _uiState.value.control
        if (control.internetAvailable && control.isConnected) {
            addDemoInteractions(
                entries = listOf(
                    demoEntry(
                        channel = InteractionChannel.HTTP,
                        title = "get_state",
                        status = "Демо · интернет, не отправлено",
                    ),
                ),
                message = "Демо: статус обновлён локально, сетевой запрос не выполнен",
            ) {
                it.copy(
                    communicationChannel = CommunicationChannel.INTERNET,
                    error = null,
                    lastUpdate = "только что · демо",
                )
            }
        } else {
            requestStatusBySms()
        }
    }

    /** Ручной запрос разрешён даже при включённой экономии SMS. */
    fun requestStatusBySms() {
        dispatchSms(
            commands = listOf("*4#"),
            kind = PendingSmsKind.STATUS,
            message = "Демо: SMS статуса не отправлено, ожидается результат доставки",
        ) {
            it.copy(lastUpdate = "только что · демо")
        }
    }

    private fun dispatchControl(
        commands: List<String>,
        message: String,
        transform: (ControlUiState) -> ControlUiState,
    ) {
        val control = _uiState.value.control
        when {
            pendingSmsAction != null -> notifyDemo("Дождитесь подтверждения доставки предыдущей SMS")

            control.internetAvailable && control.isConnected -> addDemoInteractions(
                entries = commands.map {
                    demoEntry(
                        channel = InteractionChannel.HTTP,
                        title = it,
                        status = "Демо · интернет, не отправлено",
                    )
                },
                message = message,
            ) {
                transform(it).copy(
                    communicationChannel = CommunicationChannel.INTERNET,
                    error = null,
                    lastUpdate = "только что · демо",
                )
            }

            control.isConnected -> dispatchSms(commands, PendingSmsKind.CONTROL, message, transform)

            else -> notifyDemo("Нет связи с модемом. Обновите статус по SMS")
        }
    }

    private fun dispatchSms(
        commands: List<String>,
        kind: PendingSmsKind,
        message: String,
        transform: (ControlUiState) -> ControlUiState,
    ) {
        if (pendingSmsAction != null) {
            notifyDemo("Дождитесь подтверждения доставки предыдущей SMS")
            return
        }
        pendingSmsAction = PendingSmsAction(kind, transform)
        addDemoInteractions(
            entries = commands.map {
                demoEntry(
                    channel = InteractionChannel.SMS,
                    title = it,
                    status = SMS_PENDING_STATUS,
                )
            },
            message = message,
        ) {
            it.copy(
                communicationChannel = CommunicationChannel.SMS,
                isSmsDeliveryPending = true,
                error = "Ожидается подтверждение доставки SMS",
            )
        }
    }

    /** Точка подключения будущего delivery report; сейчас позволяет проверить демо-автомат. */
    fun onSmsDeliveryResult(delivered: Boolean) {
        val pending = pendingSmsAction ?: return
        pendingSmsAction = null

        if (!delivered) {
            _uiState.update { state ->
                state.copy(
                    control = state.control.copy(
                        communicationChannel = CommunicationChannel.CALL,
                        isConnected = true,
                        isSmsDeliveryPending = false,
                        error = "SMS не доставлено · активирован режим звонка",
                        interactionLog = state.control.interactionLog.mapPendingSms(
                            "Демо · не доставлено",
                        ),
                    ),
                    demoMessage = "SMS не доставлено. Повторите команду звонком",
                )
            }
            return
        }

        val shouldReceiveResponse = pending.kind == PendingSmsKind.STATUS ||
            !_uiState.value.settings.smsEconomyEnabled
        _uiState.update { state ->
            val transformed = pending.transform(state.control)
            state.copy(
                control = transformed.copy(
                    communicationChannel = CommunicationChannel.SMS,
                    isConnected = true,
                    isSmsDeliveryPending = false,
                    error = null,
                    lastUpdate = if (shouldReceiveResponse) {
                        "только что · демо"
                    } else {
                        transformed.lastUpdate
                    },
                    interactionLog = transformed.interactionLog.mapPendingSms(
                        "Демо · доставлено",
                    ),
                ),
                demoMessage = if (shouldReceiveResponse) {
                    "Демо: SMS доставлено, получен ответ модема"
                } else {
                    "Демо: SMS доставлено без ответного сообщения (экономия SMS)"
                },
            )
        }
        if (shouldReceiveResponse) {
            recordIncomingSms(body = "Команда принята модемом (демо)")
        }
    }

    /** Точка подключения будущего ConnectivityManager/WS-клиента. */
    fun onInternetAvailabilityChanged(available: Boolean) {
        _uiState.update { state ->
            state.copy(
                control = state.control.copy(
                    communicationChannel = if (available) {
                        CommunicationChannel.INTERNET
                    } else {
                        CommunicationChannel.SMS
                    },
                    internetAvailable = available,
                    isConnected = true,
                    error = if (available) null else "Интернет недоступен · резервный канал SMS",
                ),
                demoMessage = if (available) {
                    "Демо: выбран приоритетный канал «Интернет»"
                } else {
                    "Демо: интернет недоступен, выбран резервный канал SMS"
                },
            )
        }
    }

    /** Точка подключения будущего мониторинга связи с модемом. */
    fun onConnectionLost() {
        pendingSmsAction = null
        _uiState.update { state ->
            state.copy(
                control = state.control.copy(
                    communicationChannel = CommunicationChannel.OFFLINE,
                    internetAvailable = false,
                    isConnected = false,
                    isSmsDeliveryPending = false,
                    error = "Нет связи с модемом",
                    interactionLog = state.control.interactionLog.mapPendingSms(
                        "Демо · нет связи",
                    ),
                ),
                demoMessage = "Демо: связь потеряна, доступно ручное обновление по SMS",
            )
        }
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

    fun setShowRecirculationButton(show: Boolean) {
        _uiState.update {
            it.copy(settings = it.settings.copy(showRecirculationButton = show))
        }
        persistCommunicationSettings()
    }

    fun setSmsEconomyEnabled(enabled: Boolean) {
        _uiState.update {
            it.copy(settings = it.settings.copy(smsEconomyEnabled = enabled))
        }
        persistCommunicationSettings()
    }

    fun updateRemainingSms(value: String) {
        _uiState.update {
            it.copy(settings = it.settings.copy(remainingSms = value.filter(Char::isDigit)))
        }
        persistCommunicationSettings()
    }

    fun updateSmsPackageSize(value: String) {
        _uiState.update {
            it.copy(settings = it.settings.copy(smsPackageSize = value.filter(Char::isDigit)))
        }
        persistCommunicationSettings()
    }

    fun updateSmsResetDay(value: String) {
        val digits = value.filter(Char::isDigit).take(2)
        val normalized = digits.toIntOrNull()?.coerceIn(1, 31)?.toString().orEmpty()
        _uiState.update {
            it.copy(settings = it.settings.copy(smsResetDay = normalized))
        }
        persistCommunicationSettings()
    }

    /** Точка подключения будущего SMS receiver; счётчик сохраняется между запусками. */
    fun onIncomingSmsReceived(body: String = "Ответ модема (демо)") {
        recordIncomingSms(body)
    }

    private fun recordIncomingSms(body: String) {
        _uiState.update { state ->
            val firstId = (state.control.interactionLog.maxOfOrNull(InteractionLogEntry::id) ?: 0) + 1
            val entry = InteractionLogEntry(
                id = firstId,
                channel = InteractionChannel.SMS,
                direction = InteractionDirection.INCOMING,
                title = "Ответ модема",
                body = body,
                time = "Сейчас",
                status = "Получено · демо",
            )
            state.copy(
                settings = state.settings.copy(
                    incomingSmsCount = state.settings.incomingSmsCount + 1,
                ),
                control = state.control.copy(
                    interactionLog = (listOf(entry) + state.control.interactionLog)
                        .take(MAX_LOG_ENTRIES),
                ),
            )
        }
        persistCommunicationSettings()
    }

    private fun persistCommunicationSettings() {
        val settings = _uiState.value.settings
        communicationStore.save(
            CommunicationSettings(
                showRecirculationButton = settings.showRecirculationButton,
                smsEconomyEnabled = settings.smsEconomyEnabled,
                incomingSmsCount = settings.incomingSmsCount,
                remainingSms = settings.remainingSms,
                smsPackageSize = settings.smsPackageSize,
                smsResetDay = settings.smsResetDay,
            ),
        )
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

    fun checkConnectionBySms() {
        requestStatusBySms()
    }

    fun consumeDemoMessage() {
        _uiState.update { it.copy(demoMessage = null) }
    }

    private fun notifyDemo(message: String) {
        _uiState.update { it.copy(demoMessage = message) }
    }

    private fun addDemoCommands(
        commands: List<String>,
        message: String,
        transform: (ControlUiState) -> ControlUiState = { it },
    ) {
        val entries = commands.map { command ->
            demoEntry(
                channel = InteractionChannel.SMS,
                title = command,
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
        pendingSmsAction = null
        val phone = _uiState.value.settings.modemPhone.filter { it.isDigit() || it == '+' }
        addDemoInteractions(
            entries = listOf(
                demoEntry(
                    channel = InteractionChannel.CALL,
                    title = title,
                    body = "$phone,,$dtmf",
                    status = "Демо · звонок не выполнен",
                ),
            ),
            message = message,
        ) {
            transform(it).copy(
                communicationChannel = CommunicationChannel.CALL,
                isConnected = true,
                isSmsDeliveryPending = false,
                error = null,
                interactionLog = it.interactionLog.mapPendingSms("Демо · заменено звонком"),
            )
        }
    }

    private fun demoEntry(
        channel: InteractionChannel,
        title: String,
        body: String = "",
        status: String,
    ) = InteractionLogEntry(
        id = 0,
        channel = channel,
        direction = InteractionDirection.OUTGOING,
        title = title,
        body = body,
        time = "Сейчас",
        status = status,
    )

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

    private fun List<InteractionLogEntry>.mapPendingSms(status: String) = map { entry ->
        if (entry.status == SMS_PENDING_STATUS) entry.copy(status = status) else entry
    }

    private enum class PendingSmsKind {
        CONTROL,
        STATUS,
    }

    private data class PendingSmsAction(
        val kind: PendingSmsKind,
        val transform: (ControlUiState) -> ControlUiState,
    )

    private companion object {
        const val MAX_LOG_ENTRIES = 8
        const val SMS_PENDING_STATUS = "Демо · ожидается доставка"
    }
}

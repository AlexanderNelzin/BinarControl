package com.g61.binarcontrol.ui

import androidx.lifecycle.ViewModel
import com.g61.binarcontrol.data.CommunicationSettings
import com.g61.binarcontrol.data.CommunicationSettingsStore
import com.g61.binarcontrol.data.DeviceCredentials
import com.g61.binarcontrol.data.DeviceCredentialsStore
import com.g61.binarcontrol.data.InMemoryCommunicationSettingsStore
import com.g61.binarcontrol.data.InMemoryDeviceCredentialsStore
import com.g61.binarcontrol.data.logging.DiagnosticLogStore
import com.g61.binarcontrol.data.logging.InMemoryDiagnosticLogStore
import com.g61.binarcontrol.data.network.AdversGateway
import com.g61.binarcontrol.data.network.AdversGatewayEvent
import com.g61.binarcontrol.data.network.HeaterCommand
import com.g61.binarcontrol.data.network.SessionValidationResult
import com.g61.binarcontrol.data.network.UnavailableAdversGateway
import com.g61.binarcontrol.ui.state.AppTab
import com.g61.binarcontrol.ui.state.AppUiState
import com.g61.binarcontrol.ui.state.CommunicationChannel
import com.g61.binarcontrol.ui.state.ControlUiState
import com.g61.binarcontrol.ui.state.InteractionChannel
import com.g61.binarcontrol.ui.state.InteractionDirection
import com.g61.binarcontrol.ui.state.InteractionLogEntry
import com.g61.binarcontrol.ui.state.ReheaterMode
import com.g61.binarcontrol.ui.state.WeekDay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.concurrent.atomic.AtomicInteger

class BinarControlViewModel(
    private val credentialsStore: DeviceCredentialsStore = InMemoryDeviceCredentialsStore(),
    private val communicationStore: CommunicationSettingsStore = InMemoryCommunicationSettingsStore(),
    private val adversGateway: AdversGateway = UnavailableAdversGateway,
    private val diagnosticLogStore: DiagnosticLogStore = InMemoryDiagnosticLogStore(),
) : ViewModel() {
    private val _uiState = MutableStateFlow(AppUiState())
    val uiState: StateFlow<AppUiState> = _uiState.asStateFlow()

    private var pendingSmsAction: PendingSmsAction? = null
    private val interactionIds = AtomicInteger()
    private var pendingCommand: HeaterCommand? = null

    init {
        val credentials = credentialsStore.load()
        val communication = communicationStore.load()
        val savedInteractions = diagnosticLogStore.loadRecent()
        interactionIds.set(savedInteractions.maxOfOrNull(InteractionLogEntry::id) ?: 0)
        _uiState.update {
            it.copy(
                control = it.control.copy(interactionLog = savedInteractions),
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
        val control = _uiState.value.control
        if (!control.canControl) {
            reportControlUnavailable()
        } else if (control.isHeaterRunning) {
            stopHeater()
        } else {
            startHeater()
        }
    }

    fun startHeater() {
        sendHeaterCommand(HeaterCommand.START_HEATER)
    }

    fun stopHeater() {
        sendHeaterCommand(HeaterCommand.STOP)
    }

    fun startRecirculation() {
        sendHeaterCommand(HeaterCommand.START_CIRCULATION)
    }

    /** Старый публичный метод оставлен для совместимости с существующими вызовами. */
    fun startPump() = startRecirculation()

    fun requestStatus() {
        val deviceId = _uiState.value.settings.deviceId
        if (!_uiState.value.control.isConnected) {
            connectToDevice()
            return
        }
        val accepted = adversGateway.requestCurrentState(deviceId)
        if (accepted) {
            recordInteraction(
                channel = InteractionChannel.WEBSOCKET,
                direction = InteractionDirection.OUTGOING,
                title = "Запросить состояние",
                status = "Запрос отправлен · ожидается ответ",
            )
        } else {
            reportControlUnavailable("Нет WebSocket-соединения для запроса состояния")
        }
    }

    /**
     * Validates the saved Pairing token over REST, then opens the state WebSocket using the modem Id.
     * Neither a successful REST response nor a WebSocket handshake is treated as heater state.
     */
    fun connectToDevice() {
        val settings = _uiState.value.settings
        if (settings.deviceId.isBlank()) {
            val message = "Введите Id модема в настройках"
            _uiState.update {
                it.copy(control = it.control.copy(isConnecting = false, error = message))
            }
            recordInteraction(
                channel = InteractionChannel.HTTP,
                direction = InteractionDirection.OUTGOING,
                title = "Проверка подключения",
                status = "Не выполнена · отсутствует Id",
            )
            return
        }
        if (_uiState.value.control.isConnecting) return

        pendingCommand = null
        _uiState.update {
            it.copy(
                control = it.control.copy(
                    communicationChannel = CommunicationChannel.OFFLINE,
                    isConnecting = true,
                    isConnected = false,
                    canControl = false,
                    isCommandPending = false,
                    error = null,
                ),
            )
        }
        recordInteraction(
            channel = InteractionChannel.HTTP,
            direction = InteractionDirection.OUTGOING,
            title = "GET /api/heaters/info/",
            status = "Проверка Pairing-токена",
        )
        adversGateway.validateSession(settings.deviceId, settings.sessionToken) { result ->
            handleSessionValidation(settings.deviceId, settings.sessionToken, result)
        }
    }

    private fun handleSessionValidation(
        deviceId: String,
        sessionTokenAtRequest: String,
        result: SessionValidationResult,
    ) {
        val currentSettings = _uiState.value.settings
        if (currentSettings.deviceId != deviceId ||
            currentSettings.sessionToken != sessionTokenAtRequest
        ) {
            _uiState.update {
                it.copy(
                    control = it.control.copy(
                        isConnecting = false,
                        isConnected = false,
                        canControl = false,
                        error = "Данные подключения изменились; повторите попытку",
                    ),
                )
            }
            return
        }
        result.refreshedSessionToken
            ?.takeIf(String::isNotBlank)
            ?.let(::updateSessionToken)

        recordInteraction(
            channel = InteractionChannel.HTTP,
            direction = InteractionDirection.INCOMING,
            title = "GET /api/heaters/info/",
            body = "HTTP ${result.httpCode}",
            status = result.message,
        )
        if (!result.isValid) {
            _uiState.update {
                it.copy(
                    control = it.control.copy(
                        communicationChannel = CommunicationChannel.OFFLINE,
                        isConnecting = false,
                        isConnected = false,
                        canControl = false,
                        error = result.message,
                    ),
                )
            }
            return
        }
        _uiState.update {
            it.copy(
                control = it.control.copy(
                    isConnecting = true,
                    error = "REST проверен · подключение WebSocket",
                ),
            )
        }
        adversGateway.connect(deviceId, ::handleGatewayEvent)
    }

    private fun handleGatewayEvent(event: AdversGatewayEvent) {
        when (event) {
            AdversGatewayEvent.Connected -> {
                _uiState.update { state ->
                    val control = state.control
                    state.copy(
                        control = control.copy(
                            communicationChannel = CommunicationChannel.INTERNET,
                            isConnecting = false,
                            isConnected = true,
                            canControl = control.heaterStage in CONTROL_ALLOWED_STAGES,
                            error = null,
                        ),
                    )
                }
                recordInteraction(
                    channel = InteractionChannel.WEBSOCKET,
                    direction = InteractionDirection.INCOMING,
                    title = "WebSocket",
                    status = "Соединение установлено · ожидается состояние модема",
                )
            }

            AdversGatewayEvent.Disconnected -> {
                pendingCommand = null
                _uiState.update {
                    it.copy(
                        control = it.control.copy(
                            communicationChannel = CommunicationChannel.OFFLINE,
                            isConnecting = false,
                            isConnected = false,
                            canControl = false,
                            isCommandPending = false,
                            error = "WebSocket-соединение закрыто",
                        ),
                    )
                }
                recordInteraction(
                    channel = InteractionChannel.WEBSOCKET,
                    direction = InteractionDirection.INCOMING,
                    title = "WebSocket",
                    status = "Соединение закрыто",
                )
            }

            is AdversGatewayEvent.Failure -> {
                pendingCommand = null
                _uiState.update {
                    it.copy(
                        control = it.control.copy(
                            communicationChannel = CommunicationChannel.OFFLINE,
                            isConnecting = false,
                            isConnected = false,
                            canControl = false,
                            isCommandPending = false,
                            error = event.message,
                        ),
                    )
                }
                recordInteraction(
                    channel = InteractionChannel.WEBSOCKET,
                    direction = InteractionDirection.INCOMING,
                    title = "WebSocket",
                    status = event.message,
                )
            }

            is AdversGatewayEvent.Message -> applyServerMessage(event.value)
        }
    }

    private fun applyServerMessage(message: com.g61.binarcontrol.data.network.AdversServerMessage) {
        val mappedStage = message.stage?.let(::mapStage)
        val hasStateFields = message.stage != null ||
            message.temperatureC != null ||
            message.voltageDecivolts != null
        _uiState.update { state ->
            val old = state.control
            val newStage = mappedStage?.first ?: old.mode
            val knownStage = message.stage?.lowercase() ?: old.heaterStage?.lowercase()
            val stageCanControl = knownStage in CONTROL_ALLOWED_STAGES
            val online = message.isOnline
            state.copy(
                control = old.copy(
                    temperatureC = message.temperatureC ?: old.temperatureC,
                    batteryVoltage = message.voltageDecivolts?.div(10f) ?: old.batteryVoltage,
                    mode = newStage,
                    heaterStage = message.stage ?: old.heaterStage,
                    isHeaterRunning = mappedStage?.second ?: old.isHeaterRunning,
                    lastUpdate = message.lastActivity ?: if (hasStateFields) nowLabel() else old.lastUpdate,
                    communicationChannel = CommunicationChannel.INTERNET,
                    isConnecting = false,
                    isConnected = online != false,
                    hasLiveState = old.hasLiveState || hasStateFields,
                    canControl = old.isConnected && online != false && stageCanControl,
                    isCommandPending = if (message.command == "received" || hasStateFields) {
                        false
                    } else {
                        old.isCommandPending
                    },
                    error = when {
                        message.dataCode != null && message.dataCode != 200 ->
                            "Сервер отклонил сообщение (код ${message.dataCode})"
                        online == false -> "Модем не в сети"
                        hasStateFields -> null
                        else -> old.error
                    },
                ),
            )
        }
        if (message.command == "received") {
            pendingCommand = null
            recordInteraction(
                channel = InteractionChannel.WEBSOCKET,
                direction = InteractionDirection.INCOMING,
                title = "Подтверждение команды",
                status = "Сервер принял команду · ожидается обновление состояния",
            )
        }
        if (hasStateFields || message.isOnline != null || message.dataCode != null) {
            val safeBody = buildList {
                message.stage?.let { add("Stage=$it") }
                message.temperatureC?.let { add("Temp_in=${it}°C") }
                message.voltageDecivolts?.let { add("Voltage=${"%.1f".format(Locale.ROOT, it / 10f)}V") }
            }.joinToString(" · ")
            recordInteraction(
                channel = InteractionChannel.WEBSOCKET,
                direction = InteractionDirection.INCOMING,
                title = "Состояние модема",
                body = safeBody,
                status = if (message.dataCode == null || message.dataCode == 200) {
                    "Обновлено по WebSocket"
                } else {
                    "Ошибка сервера · код ${message.dataCode}"
                },
            )
        }
    }

    private fun sendHeaterCommand(command: HeaterCommand) {
        val control = _uiState.value.control
        if (!control.canControl || !control.isConnected) {
            reportControlUnavailable()
            return
        }
        if (pendingCommand != null) {
            reportControlUnavailable("Дождитесь ответа на предыдущую команду")
            return
        }
        val accepted = adversGateway.send(command)
        if (!accepted) {
            recordInteraction(
                channel = InteractionChannel.WEBSOCKET,
                direction = InteractionDirection.OUTGOING,
                title = command.wireValue,
                status = "Не отправлена · WebSocket недоступен",
            )
            _uiState.update {
                it.copy(control = it.control.copy(canControl = false, error = "WebSocket недоступен"))
            }
            return
        }
        pendingCommand = command
        _uiState.update { it.copy(control = it.control.copy(isCommandPending = true)) }
        recordInteraction(
            channel = InteractionChannel.WEBSOCKET,
            direction = InteractionDirection.OUTGOING,
            title = command.wireValue,
            status = "Отправлена · ожидается подтверждение сервера",
        )
    }

    private fun reportControlUnavailable(message: String = "Подключитесь к модему и дождитесь его состояния") {
        _uiState.update { it.copy(control = it.control.copy(error = message)) }
        recordInteraction(
            channel = InteractionChannel.WEBSOCKET,
            direction = InteractionDirection.OUTGOING,
            title = "Команда управления",
            status = "Не отправлена · $message",
        )
    }

    private fun mapStage(stage: String): Pair<String, Boolean> = when (stage.lowercase()) {
        "work" -> "Нагрев" to true
        "circulation" -> "Рециркуляция" to true
        "ready", "stop" -> "Остановлен" to false
        "wait" -> "Ожидание" to false
        "blocking" -> "Блокировка" to false
        else -> "Неизвестный режим" to false
    }

    private fun nowLabel(): String =
        SimpleDateFormat("HH:mm:ss", Locale.getDefault()).format(Date())

    private fun recordInteraction(
        channel: InteractionChannel,
        direction: InteractionDirection,
        title: String,
        body: String = "",
        status: String,
        isDemo: Boolean = false,
    ) {
        val entry = InteractionLogEntry(
            id = interactionIds.incrementAndGet(),
            channel = channel,
            direction = direction,
            title = title,
            body = body,
            time = nowLabel(),
            status = status,
            isDemo = isDemo,
        )
        val recent = diagnosticLogStore.append(entry)
        _uiState.update { state ->
            state.copy(control = state.control.copy(interactionLog = recent))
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
        ) { it }
    }

    fun stopHeaterByCall() {
        addDemoCall(
            title = "Остановка котла",
            dtmf = "0",
            message = "Демо: звонок для остановки не выполнен",
        ) { it }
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
        val entry = InteractionLogEntry(
            id = interactionIds.incrementAndGet(),
            channel = InteractionChannel.SMS,
            direction = InteractionDirection.INCOMING,
            title = "Ответ модема",
            body = body,
            time = "Сейчас",
            status = "Получено · демо",
            isDemo = true,
        )
        val recent = diagnosticLogStore.append(entry.copy(body = "Содержимое SMS не сохраняется"))
        _uiState.update { state ->
            state.copy(
                settings = state.settings.copy(
                    incomingSmsCount = state.settings.incomingSmsCount + 1,
                ),
                control = state.control.copy(interactionLog = recent),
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
        connectToDevice()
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
                isSmsDeliveryPending = false,
                canControl = it.canControl,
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
        isDemo = true,
    )

    private fun addDemoInteractions(
        entries: List<InteractionLogEntry>,
        message: String,
        transform: (ControlUiState) -> ControlUiState = { it },
    ) {
        var recent = _uiState.value.control.interactionLog
        val identifiedEntries = entries.map { entry ->
            entry.copy(
                id = interactionIds.incrementAndGet(),
                isDemo = true,
            )
        }
        identifiedEntries.forEach { recent = diagnosticLogStore.append(it) }
        _uiState.update { state ->
            val transformedControl = transform(state.control)
            state.copy(
                control = transformedControl.copy(
                    interactionLog = recent,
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
        val CONTROL_ALLOWED_STAGES = setOf("ready", "stop", "work", "circulation")
    }

    override fun onCleared() {
        adversGateway.disconnect()
        super.onCleared()
    }
}

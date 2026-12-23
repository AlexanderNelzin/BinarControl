package com.g61.binarcontrol.ui

import androidx.lifecycle.ViewModel
import com.g61.binarcontrol.data.AndroidCommandScheduler
import com.g61.binarcontrol.data.Cancellable
import com.g61.binarcontrol.data.CommandScheduler
import com.g61.binarcontrol.data.CommunicationSettings
import com.g61.binarcontrol.data.CommunicationSettingsStore
import com.g61.binarcontrol.data.DeviceCredentials
import com.g61.binarcontrol.data.DeviceCredentialsStore
import com.g61.binarcontrol.data.InMemoryCommunicationSettingsStore
import com.g61.binarcontrol.data.InMemoryDeviceCredentialsStore
import com.g61.binarcontrol.data.logging.DiagnosticLogStore
import com.g61.binarcontrol.data.logging.InMemoryDiagnosticLogStore
import com.g61.binarcontrol.data.logging.sanitizeDiagnosticEntry
import com.g61.binarcontrol.data.notification.NoOpUnrecognizedSmsNotifier
import com.g61.binarcontrol.data.notification.UnrecognizedSmsNotifier
import com.g61.binarcontrol.data.network.AdversGateway
import com.g61.binarcontrol.data.network.AdversGatewayEvent
import com.g61.binarcontrol.data.network.AdversServerMessage
import com.g61.binarcontrol.data.network.BoilerSettings
import com.g61.binarcontrol.data.network.HeaterCommand
import com.g61.binarcontrol.data.network.SessionValidationResult
import com.g61.binarcontrol.data.network.SettingsFetchResult
import com.g61.binarcontrol.data.network.UnavailableAdversGateway
import com.g61.binarcontrol.data.sms.ModemSmsCommands
import com.g61.binarcontrol.data.sms.ModemSmsParser
import com.g61.binarcontrol.data.sms.ParsedModemSms
import com.g61.binarcontrol.data.sms.SmsRejectReason
import com.g61.binarcontrol.data.sms.SmsSendResult
import com.g61.binarcontrol.data.sms.SmsTransport
import com.g61.binarcontrol.data.sms.SmsTransportEvent
import com.g61.binarcontrol.data.sms.UnavailableSmsTransport
import com.g61.binarcontrol.data.timer.RecirculationForegroundServiceController
import com.g61.binarcontrol.data.timer.NoOpRecirculationForegroundServiceController
import com.g61.binarcontrol.ui.state.AppTab
import com.g61.binarcontrol.ui.state.AppUiState
import com.g61.binarcontrol.ui.state.CommunicationChannel
import com.g61.binarcontrol.ui.state.ControlUiState
import com.g61.binarcontrol.ui.state.InteractionChannel
import com.g61.binarcontrol.ui.state.InteractionDirection
import com.g61.binarcontrol.ui.state.InteractionLogEntry
import com.g61.binarcontrol.ui.state.ReheaterMode
import com.g61.binarcontrol.ui.state.SettingsUiState
import com.g61.binarcontrol.ui.state.WeekDay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import java.io.IOException
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.concurrent.atomic.AtomicInteger
import java.util.concurrent.atomic.AtomicLong

class BinarControlViewModel(
    private val credentialsStore: DeviceCredentialsStore = InMemoryDeviceCredentialsStore(),
    private val communicationStore: CommunicationSettingsStore = InMemoryCommunicationSettingsStore(),
    private val adversGateway: AdversGateway = UnavailableAdversGateway,
    private val diagnosticLogStore: DiagnosticLogStore = InMemoryDiagnosticLogStore(),
    private val smsTransport: SmsTransport = UnavailableSmsTransport,
    private val commandScheduler: CommandScheduler = AndroidCommandScheduler,
    private val nowMs: () -> Long = { System.currentTimeMillis() },
    private val recirculationServiceController: RecirculationForegroundServiceController =
        NoOpRecirculationForegroundServiceController,
    private val unrecognizedSmsNotifier: UnrecognizedSmsNotifier = NoOpUnrecognizedSmsNotifier,
) : ViewModel() {
    private val _uiState = MutableStateFlow(AppUiState())
    val uiState: StateFlow<AppUiState> = _uiState.asStateFlow()

    private val interactionIds = AtomicInteger()
    private val dispatchIds = AtomicLong()
    private val pendingSmsDispatches = mutableMapOf<Long, PendingSmsDispatch>()
    private var commandLock: ActiveCommandLock? = null
    private var commandLockTimeout: Cancellable? = null
    private var lockSequence = 0L
    private var pendingRecirculationDurationMinutes: Int? = null
    private var recirculationDeadlineMs: Long? = null
    private var recirculationCountdownTask: Cancellable? = null
    private var recirculationServiceActive = false
    private var automaticRecirculationStopPending = false
    private var automaticRecirculationStopAttempts = 0
    private var recirculationStopRetryTask: Cancellable? = null
    private var recirculationSmsFallbackStarted = false
    private var webSocketActive = false
    private var appInForeground = false
    private var reconnectTask: Cancellable? = null
    private var reconnectAttempt = 0
    private var connectionAttemptId = 0L
    private var durationSelectedByUser = false
    private var temperatureSelectedByUser = false
    private var pendingSmsPermissionRetry: (() -> Unit)? = null
    private var diagnosticStorageUnavailable = false

    init {
        val credentials = credentialsStore.load()
        val communication = communicationStore.load()
        val savedInteractions = try {
            diagnosticLogStore.loadRecent()
        } catch (_: IOException) {
            diagnosticStorageUnavailable = true
            emptyList()
        }
        interactionIds.set(savedInteractions.maxOfOrNull(InteractionLogEntry::id) ?: 0)
        _uiState.update {
            it.copy(
                control = it.control.copy(
                    interactionLog = savedInteractions,
                    error = if (diagnosticStorageUnavailable) {
                        "Не удалось прочитать диагностический журнал"
                    } else {
                        it.control.error
                    },
                ),
                settings = it.settings.copy(
                    deviceId = credentials.deviceId,
                    sessionToken = credentials.sessionToken,
                    modemPhone = communication.modemPhone,
                    showRecirculationButton = communication.showRecirculationButton,
                    smsEconomyEnabled = communication.smsEconomyEnabled,
                    incomingSmsCount = communication.incomingSmsCount,
                    remainingSms = communication.remainingSms,
                    smsPackageSize = communication.smsPackageSize,
                    smsResetDay = communication.smsResetDay,
                ),
            )
        }
        smsTransport.setListener(::handleSmsTransportEvent)
    }

    fun selectTab(tab: AppTab) {
        val previous = _uiState.value.selectedTab
        _uiState.update { it.copy(selectedTab = tab) }
        if (previous != tab) {
            recordSettingsAction(
                title = "Открыт раздел",
                body = when (tab) {
                    AppTab.CONTROL -> "Управление"
                    AppTab.TIMERS -> "Таймеры"
                    AppTab.SETTINGS -> "Настройки"
                },
            )
        }
    }

    fun selectDuration(minutes: Int) {
        val changed = _uiState.value.control.selectedDuration != minutes
        durationSelectedByUser = true
        _uiState.update { state ->
            val control = state.control.copy(selectedDuration = minutes)
            state.copy(
                control = control.copy(
                    isStartViaSms = computeIsStartViaSms(control, state.settings),
                ),
            )
        }
        if (changed) recordSettingsAction("Выбрана длительность", "${minutes} мин")
    }

    fun selectTemperature(temperature: Int) {
        val changed = _uiState.value.control.selectedTemperature != temperature
        temperatureSelectedByUser = true
        _uiState.update { state ->
            val control = state.control.copy(selectedTemperature = temperature)
            state.copy(
                control = control.copy(
                    isStartViaSms = computeIsStartViaSms(control, state.settings),
                ),
            )
        }
        if (changed) recordSettingsAction("Выбрана температура", "$temperature°C")
    }

    fun toggleHeater() {
        val control = _uiState.value.control
        if (!ensureNoPendingCommand()) return
        if (control.isHeaterRunning) {
            if (!control.canControl) {
                reportControlUnavailable()
            } else {
                stopHeater()
            }
        } else if (control.isStartViaSms) {
            startHeater()
        } else if (control.canControl) {
            startHeater()
        } else {
            reportControlUnavailable()
        }
    }

    fun startHeater() {
        if (!ensureNoPendingCommand()) return
        val state = _uiState.value
        val control = state.control
        if (control.isStartViaSms) {
            val commands = ModemSmsCommands.start(
                temperatureC = control.selectedTemperature,
                durationMinutes = control.selectedDuration,
                installedTargetTemperatureC = state.settings.installedBoilerTargetTemperature,
            )
            dispatchOutgoingSms(
                commands = commands,
                expectedStages = setOf("work"),
                lockLabel = "Запуск котла по SMS",
            )
        } else {
            sendWsCommand(
                command = HeaterCommand.START_HEATER,
                expectedStages = setOf("work"),
                lockLabel = "Запуск котла",
            )
        }
    }

    fun stopHeater() {
        sendWsCommand(
            command = HeaterCommand.STOP,
            expectedStages = setOf("ready", "stop"),
            lockLabel = "Остановка котла",
        )
    }

    fun startRecirculation() {
        if (!_uiState.value.settings.showRecirculationButton) {
            reportControlUnavailable("Помпа отключена в настройках")
            return
        }
        if (!ensureNoPendingCommand()) return
        val control = _uiState.value.control
        if (!control.isConnected || !control.canControl) {
            reportControlUnavailable()
            return
        }

        val durationMinutes = control.selectedDuration
        if (!recirculationServiceController.startWaiting(durationMinutes)) {
            reportControlUnavailable("Не удалось запустить уведомление таймера помпы")
            return
        }
        recirculationServiceActive = true
        pendingRecirculationDurationMinutes = durationMinutes
        automaticRecirculationStopPending = false
        automaticRecirculationStopAttempts = 0
        recirculationSmsFallbackStarted = false
        if (!sendWsCommand(
                command = HeaterCommand.START_CIRCULATION,
                expectedStages = setOf("circulation"),
                lockLabel = "Запуск помпы",
            )
        ) {
            pendingRecirculationDurationMinutes = null
            stopRecirculationService()
        }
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
     * Restores a lost WebSocket connection when the application becomes active again.
     * Skipped when no modem Id is saved, a connection attempt is already running,
     * or the live WebSocket connection is already active.
     */
    fun onAppResumed() {
        appInForeground = true
        val state = _uiState.value
        if (state.settings.deviceId.isBlank()) return
        val control = state.control
        if (control.isConnecting) return
        if (webSocketActive) return
        connectToDevice()
    }

    /** Stops scheduled reconnect attempts while the application is in the background. */
    fun onAppStopped() {
        appInForeground = false
        if (!recirculationServiceActive) {
            reconnectTask?.cancel()
            reconnectTask = null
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

        reconnectTask?.cancel()
        reconnectTask = null
        val attemptId = ++connectionAttemptId
        webSocketActive = false
        _uiState.update {
            it.copy(
                control = it.control.copy(
                    communicationChannel = CommunicationChannel.OFFLINE,
                    isConnecting = true,
                    isConnected = false,
                    canControl = false,
                    isCommandPending = commandLock != null,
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
            handleSessionValidation(
                attemptId = attemptId,
                deviceId = settings.deviceId,
                sessionTokenAtRequest = settings.sessionToken,
                result = result,
            )
        }
    }

    private fun handleSessionValidation(
        attemptId: Long,
        deviceId: String,
        sessionTokenAtRequest: String,
        result: SessionValidationResult,
    ) {
        val isStale = attemptId != connectionAttemptId
        val currentSettings = _uiState.value.settings
        val settingsChanged = currentSettings.deviceId != deviceId ||
            currentSettings.sessionToken != sessionTokenAtRequest
        recordInteraction(
            channel = InteractionChannel.HTTP,
            direction = InteractionDirection.INCOMING,
            title = "GET /api/heaters/info/",
            body = "HTTP ${result.httpCode}",
            status = if (isStale || settingsChanged) {
                "Устаревший ответ · HTTP ${result.httpCode} · состояние не изменено"
            } else {
                httpResultSummary(result.httpCode, result.isValid)
            },
        )
        if (isStale) return
        if (settingsChanged) {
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
            if (result.httpCode == 0 || result.httpCode == 408 || result.httpCode == 429 ||
                result.httpCode >= 500
            ) {
                scheduleReconnect()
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
        adversGateway.connect(deviceId) { event ->
            handleGatewayEvent(event, isCurrent = attemptId == connectionAttemptId)
        }
    }

    private fun handleGatewayEvent(event: AdversGatewayEvent, isCurrent: Boolean = true) {
        if (!isCurrent) {
            recordStaleGatewayEvent(event)
            return
        }
        when (event) {
            AdversGatewayEvent.Connected -> {
                webSocketActive = true
                reconnectAttempt = 0
                reconnectTask?.cancel()
                reconnectTask = null
                _uiState.update { state ->
                    val control = state.control
                    state.copy(
                        control = control.copy(
                            communicationChannel = CommunicationChannel.INTERNET,
                            isConnecting = false,
                            isConnected = true,
                            canControl = control.heaterStage in CONTROL_ALLOWED_STAGES,
                            isCommandPending = commandLock != null,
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
                requestBoilerSettings()
            }

            AdversGatewayEvent.Disconnected -> {
                webSocketActive = false
                _uiState.update {
                    it.copy(
                        control = it.control.copy(
                            communicationChannel = CommunicationChannel.OFFLINE,
                            isConnecting = false,
                            isConnected = false,
                            canControl = false,
                            isCommandPending = commandLock != null,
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
                scheduleReconnect()
            }

            is AdversGatewayEvent.Failure -> {
                webSocketActive = false
                _uiState.update {
                    it.copy(
                        control = it.control.copy(
                            communicationChannel = CommunicationChannel.OFFLINE,
                            isConnecting = false,
                            isConnected = false,
                            canControl = false,
                            isCommandPending = commandLock != null,
                            error = event.message,
                        ),
                    )
                }
                recordInteraction(
                    channel = InteractionChannel.WEBSOCKET,
                    direction = InteractionDirection.INCOMING,
                    title = "WebSocket",
                    body = event.httpCode?.let { "HTTP $it" }.orEmpty(),
                    status = event.httpCode?.let { "HTTP $it · ошибка WebSocket" }
                        ?: "Ошибка WebSocket",
                )
                scheduleReconnect()
            }

            is AdversGatewayEvent.Message -> applyServerMessage(event.value)
        }
    }

    private fun applyServerMessage(message: AdversServerMessage) {
        val mappedStage = message.stage?.let(::mapStage)
        val hasStateFields = message.stage != null ||
            message.temperatureC != null ||
            message.voltageDecivolts != null
        val confirmedStage = message.stage?.lowercase()
        releaseCommandLockOnConfirmedStage(confirmedStage)
        if (confirmedStage != null) handleRecirculationStage(confirmedStage)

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
                    lastUpdate = message.lastActivity
                        ?.withoutFractionalSeconds()
                        ?: if (hasStateFields) nowLabel() else old.lastUpdate,
                    communicationChannel = CommunicationChannel.INTERNET,
                    isConnecting = false,
                    isConnected = online != false,
                    hasLiveState = old.hasLiveState || hasStateFields,
                    canControl = old.isConnected && online != false && stageCanControl,
                    isCommandPending = commandLock != null,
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
            // "received" only confirms the command reached the server, not that the modem executed it.
            recordInteraction(
                channel = InteractionChannel.WEBSOCKET,
                direction = InteractionDirection.INCOMING,
                title = "Подтверждение команды",
                status = "Сервер принял команду · ожидается обновление состояния",
            )
        }
        if (hasStateFields || message.isOnline != null || message.dataCode != null) {
            val safeBody = buildList {
                message.stage?.let { add("Stage=${mapStage(it).first}") }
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

    private fun recordStaleGatewayEvent(event: AdversGatewayEvent) {
        val (title, body, status) = when (event) {
            AdversGatewayEvent.Connected ->
                Triple("WebSocket", "", "Устаревшее подключение · состояние не изменено")
            AdversGatewayEvent.Disconnected ->
                Triple("WebSocket", "", "Устаревшее отключение · состояние не изменено")
            is AdversGatewayEvent.Failure ->
                Triple(
                    "WebSocket",
                    event.httpCode?.let { "HTTP $it" }.orEmpty(),
                    event.httpCode?.let {
                        "Устаревшая ошибка WebSocket · HTTP $it · состояние не изменено"
                    } ?: "Устаревшая ошибка WebSocket · состояние не изменено",
                )
            is AdversGatewayEvent.Message -> {
                val message = event.value
                val safeBody = buildList {
                    message.stage?.let { stage ->
                        add(mapStage(stage).first)
                    }
                    message.temperatureC?.let { add("Температура=${it}°C") }
                    message.voltageDecivolts?.let {
                        add("Напряжение=${"%.1f".format(Locale.ROOT, it / 10f)}V")
                    }
                    message.dataCode?.let { add("Код=$it") }
                }.joinToString(" · ")
                Triple(
                    "Ответ WebSocket",
                    safeBody,
                    "Устаревшее событие · состояние не изменено",
                )
            }
        }
        recordInteraction(
            channel = InteractionChannel.WEBSOCKET,
            direction = InteractionDirection.INCOMING,
            title = title,
            body = body,
            status = status,
        )
    }

    private fun requestBoilerSettings() {
        val settings = _uiState.value.settings
        if (settings.deviceId.isBlank()) return
        recordInteraction(
            channel = InteractionChannel.HTTP,
            direction = InteractionDirection.OUTGOING,
            title = "GET /api/settings/",
            status = "Запрос установленных параметров котла",
        )
        adversGateway.requestSettings(settings.deviceId, settings.sessionToken) { result ->
            handleBoilerSettingsResult(
                deviceId = settings.deviceId,
                sessionTokenAtRequest = settings.sessionToken,
                result = result,
            )
        }
    }

    private fun handleBoilerSettingsResult(
        deviceId: String,
        sessionTokenAtRequest: String,
        result: SettingsFetchResult,
    ) {
        val currentSettings = _uiState.value.settings
        val isStale = currentSettings.deviceId != deviceId ||
            currentSettings.sessionToken != sessionTokenAtRequest
        recordInteraction(
            channel = InteractionChannel.HTTP,
            direction = InteractionDirection.INCOMING,
            title = "GET /api/settings/",
            body = "HTTP ${result.httpCode}",
            status = if (isStale) {
                "Устаревший ответ · HTTP ${result.httpCode} · состояние не изменено"
            } else {
                httpResultSummary(result.httpCode, result.isSuccess)
            },
        )
        if (isStale) return
        result.refreshedSessionToken
            ?.takeIf(String::isNotBlank)
            ?.let(::updateSessionToken)
        val settings = result.settings
        if (!result.isSuccess || settings == null) {
            _uiState.update { state ->
                state.copy(
                    control = state.control.copy(
                        error = state.control.error ?: result.message,
                    ),
                )
            }
            return
        }
        applyBoilerSettings(settings)
    }

    private fun applyBoilerSettings(settings: BoilerSettings) {
        val unlimited = settings.workTimeUnlimited
        val installedWorkTime = if (unlimited) {
            null
        } else {
            settings.workTimeMinutes ?: DEFAULT_WORK_TIME_MINUTES
        }
        _uiState.update { state ->
            val oldSettings = state.settings
            val targetBaseline = settings.preheaterTemperatureC
                ?: oldSettings.installedBoilerTargetTemperature
            val mappedMode = mapWarmupMode(settings.warmupMode)
            val newSettings = oldSettings.copy(
                boilerTargetTemperature = targetBaseline,
                boilerMemoryTemperature = settings.furnaceTemperatureC
                    ?: oldSettings.boilerMemoryTemperature,
                reheaterMode = mappedMode ?: oldSettings.reheaterMode,
                reheaterThreshold = settings.warmupTemperatureC
                    ?: oldSettings.reheaterThreshold,
                installedBoilerWorkTimeMinutes = installedWorkTime,
                installedWorkTimeUnlimited = unlimited,
                installedBoilerTargetTemperature = targetBaseline,
            )
            val newControl = state.control.copy(
                selectedDuration = if (durationSelectedByUser) {
                    state.control.selectedDuration
                } else {
                    installedWorkTime ?: state.control.selectedDuration
                },
                selectedTemperature = if (temperatureSelectedByUser) {
                    state.control.selectedTemperature
                } else {
                    settings.preheaterTemperatureC ?: state.control.selectedTemperature
                },
            )
            state.copy(
                settings = newSettings,
                control = newControl.copy(isStartViaSms = computeIsStartViaSms(newControl, newSettings)),
            )
        }
    }

    private fun scheduleReconnect() {
        if ((!appInForeground && !recirculationServiceActive) || webSocketActive || reconnectTask != null) return
        if (_uiState.value.settings.deviceId.isBlank() || _uiState.value.control.isConnecting) return

        val delayMs = RECONNECT_DELAYS_MS[
            reconnectAttempt.coerceAtMost(RECONNECT_DELAYS_MS.lastIndex)
        ]
        reconnectAttempt++
        reconnectTask = commandScheduler.schedule(delayMs) {
            reconnectTask = null
            if ((appInForeground || recirculationServiceActive) &&
                !webSocketActive &&
                !_uiState.value.control.isConnecting
            ) {
                connectToDevice()
            }
        }
    }

    private fun mapWarmupMode(raw: String?): ReheaterMode? = when (raw?.trim()?.lowercase()) {
        "auto", "авто", "a", "а" -> ReheaterMode.AUTO
        "manual", "ручной", "p", "р" -> ReheaterMode.MANUAL
        "off", "откл", "o", "о", "0" -> ReheaterMode.OFF
        else -> null
    }

    private fun computeIsStartViaSms(
        control: ControlUiState,
        settings: SettingsUiState,
    ): Boolean {
        val durationDiffers = settings.installedWorkTimeUnlimited ||
            settings.installedBoilerWorkTimeMinutes != control.selectedDuration
        val temperatureDiffers =
            settings.installedBoilerTargetTemperature != control.selectedTemperature
        return durationDiffers || temperatureDiffers
    }

    private fun sendWsCommand(
        command: HeaterCommand,
        expectedStages: Set<String>,
        lockLabel: String,
    ): Boolean {
        if (!ensureNoPendingCommand()) return false
        val control = _uiState.value.control
        if (!control.canControl || !control.isConnected) {
            reportControlUnavailable()
            return false
        }
        val accepted = adversGateway.send(command)
        if (!accepted) {
            webSocketActive = false
            recordInteraction(
                channel = InteractionChannel.WEBSOCKET,
                direction = InteractionDirection.OUTGOING,
                title = command.wireValue,
                status = "Не отправлена · WebSocket недоступен",
            )
            _uiState.update {
                it.copy(control = it.control.copy(canControl = false, error = "WebSocket недоступен"))
            }
            scheduleReconnect()
            return false
        }
        activateCommandLock(expectedStages, lockLabel)
        recordInteraction(
            channel = InteractionChannel.WEBSOCKET,
            direction = InteractionDirection.OUTGOING,
            title = command.wireValue,
            status = "Отправлена · ожидается подтверждение состояния",
        )
        return true
    }

    private fun handleRecirculationStage(stage: String) {
        if (stage == "circulation") {
            if (recirculationDeadlineMs != null) return
            val durationMinutes = pendingRecirculationDurationMinutes ?: return
            pendingRecirculationDurationMinutes = null
            recirculationDeadlineMs = nowMs() + durationMinutes * 60_000L
            updateRecirculationCountdown()
            return
        }

        if (recirculationDeadlineMs != null) {
            clearRecirculationTimer()
        }
    }

    private fun updateRecirculationCountdown() {
        val deadline = recirculationDeadlineMs ?: return
        val remainingMs = (deadline - nowMs()).coerceAtLeast(0L)
        val remainingSeconds = (remainingMs + 999L) / 1_000L
        _uiState.update {
            it.copy(control = it.control.copy(recirculationRemainingSeconds = remainingSeconds))
        }
        recirculationServiceController.showCountdown(remainingSeconds)
        if (remainingSeconds == 0L) {
            recirculationCountdownTask = null
            requestAutomaticRecirculationStop()
        } else {
            recirculationCountdownTask?.cancel()
            recirculationCountdownTask = commandScheduler.schedule(RECIRCULATION_TICK_MS) {
                updateRecirculationCountdown()
            }
        }
    }

    private fun requestAutomaticRecirculationStop() {
        automaticRecirculationStopPending = true
        recirculationServiceController.showStopPending()
        automaticRecirculationStopAttempts = 0
        attemptAutomaticRecirculationStop()
    }

    private fun attemptAutomaticRecirculationStop() {
        if (!automaticRecirculationStopPending || recirculationSmsFallbackStarted) return
        if (recirculationDeadlineMs == null) return
        val activeLock = commandLock
        if (activeLock != null && activeLock.label != AUTO_RECIRCULATION_STOP_LABEL) {
            scheduleRecirculationStopRetry(::attemptAutomaticRecirculationStop)
            return
        }
        if (automaticRecirculationStopAttempts >= MAX_RECIRCULATION_WS_STOP_ATTEMPTS) {
            scheduleRecirculationStopRetry(::startRecirculationSmsFallback)
            return
        }

        recirculationStopRetryTask?.cancel()
        recirculationStopRetryTask = null
        automaticRecirculationStopAttempts++
        val attempt = automaticRecirculationStopAttempts
        val control = _uiState.value.control
        val accepted = webSocketActive &&
            control.isConnected &&
            control.canControl &&
            adversGateway.send(HeaterCommand.STOP)
        if (accepted) {
            if (commandLock == null) {
                activateCommandLock(
                    expectedStages = setOf("ready", "stop"),
                    label = AUTO_RECIRCULATION_STOP_LABEL,
                )
            }
            recordInteraction(
                channel = InteractionChannel.WEBSOCKET,
                direction = InteractionDirection.OUTGOING,
                title = HeaterCommand.STOP.wireValue,
                body = "Автоостановка помпы · попытка $attempt/$MAX_RECIRCULATION_WS_STOP_ATTEMPTS",
                status = "Отправлена · ожидается подтверждение состояния",
            )
        } else {
            recordInteraction(
                channel = InteractionChannel.WEBSOCKET,
                direction = InteractionDirection.OUTGOING,
                title = HeaterCommand.STOP.wireValue,
                body = "Автоостановка помпы · попытка $attempt/$MAX_RECIRCULATION_WS_STOP_ATTEMPTS",
                status = "Не отправлена · WebSocket недоступен",
            )
            webSocketActive = false
            _uiState.update {
                it.copy(control = it.control.copy(canControl = false, error = "WebSocket недоступен"))
            }
            scheduleReconnect()
        }

        scheduleRecirculationStopRetry {
            if (automaticRecirculationStopAttempts >= MAX_RECIRCULATION_WS_STOP_ATTEMPTS) {
                startRecirculationSmsFallback()
            } else {
                attemptAutomaticRecirculationStop()
            }
        }
    }

    private fun scheduleRecirculationStopRetry(action: () -> Unit) {
        recirculationStopRetryTask?.cancel()
        recirculationStopRetryTask = commandScheduler.schedule(RECIRCULATION_STOP_RETRY_INTERVAL_MS) {
            recirculationStopRetryTask = null
            action()
        }
    }

    private fun startRecirculationSmsFallback() {
        if (!automaticRecirculationStopPending || recirculationSmsFallbackStarted) return
        if (recirculationDeadlineMs == null) return
        val activeLock = commandLock
        if (activeLock != null && activeLock.label != AUTO_RECIRCULATION_STOP_LABEL) {
            scheduleRecirculationStopRetry(::startRecirculationSmsFallback)
            return
        }

        recirculationSmsFallbackStarted = true
        recirculationStopRetryTask?.cancel()
        recirculationStopRetryTask = null
        clearCommandLockForRecirculationSmsFallback()
        recordInteraction(
            channel = InteractionChannel.SMS,
            direction = InteractionDirection.OUTGOING,
            title = "Автоостановка помпы",
            status = "WebSocket не подтвердил остановку после $MAX_RECIRCULATION_WS_STOP_RETRIES повторов · отправляется SMS *3#",
        )
        dispatchOutgoingSms(
            commands = ModemSmsCommands.stop(),
            expectedStages = setOf("ready", "stop"),
            lockLabel = "Автоостановка помпы по SMS",
            permissionRetryGuard = {
                recirculationDeadlineMs != null && recirculationSmsFallbackStarted
            },
        )
        automaticRecirculationStopPending = false
    }

    private fun clearCommandLockForRecirculationSmsFallback() {
        if (commandLock?.label != AUTO_RECIRCULATION_STOP_LABEL) return
        commandLock = null
        commandLockTimeout?.cancel()
        commandLockTimeout = null
        _uiState.update {
            it.copy(control = it.control.copy(isCommandPending = false))
        }
    }

    private fun clearRecirculationTimer() {
        pendingRecirculationDurationMinutes = null
        recirculationDeadlineMs = null
        recirculationCountdownTask?.cancel()
        recirculationCountdownTask = null
        recirculationStopRetryTask?.cancel()
        recirculationStopRetryTask = null
        automaticRecirculationStopPending = false
        automaticRecirculationStopAttempts = 0
        recirculationSmsFallbackStarted = false
        _uiState.update {
            it.copy(control = it.control.copy(recirculationRemainingSeconds = null))
        }
        stopRecirculationService()
    }

    private fun stopRecirculationService() {
        if (!recirculationServiceActive) return
        recirculationServiceController.stop()
        recirculationServiceActive = false
        if (!appInForeground) {
            reconnectTask?.cancel()
            reconnectTask = null
        }
    }

    private fun reportControlUnavailable(message: String = "Подключитесь к модему и дождитесь его состояния") {
        _uiState.update {
            it.copy(
                control = it.control.copy(error = message),
                demoMessage = message,
            )
        }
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

    private fun String.withoutFractionalSeconds(): String =
        replace(Regex("(?<=\\d{2}:\\d{2}:\\d{2})[.,]\\d+"), "")

    private fun recordInteraction(
        channel: InteractionChannel,
        direction: InteractionDirection,
        title: String,
        body: String = "",
        status: String,
        isDemo: Boolean = false,
    ) {
        appendInteraction(channel, direction, title, body, status, isDemo)
    }

    private fun recordSettingsAction(title: String, body: String = "") {
        recordInteraction(
            channel = InteractionChannel.SETTINGS,
            direction = InteractionDirection.OUTGOING,
            title = title,
            body = body,
            status = "Изменено пользователем",
        )
    }

    private fun httpResultSummary(httpCode: Int, succeeded: Boolean): String = when {
        httpCode == 0 -> "Ошибка соединения"
        succeeded -> "HTTP $httpCode · успешно"
        else -> "HTTP $httpCode · ошибка"
    }

    private fun appendInteraction(
        channel: InteractionChannel,
        direction: InteractionDirection,
        title: String,
        body: String = "",
        status: String,
        isDemo: Boolean = false,
    ): Int {
        val entry = sanitizeDiagnosticEntry(InteractionLogEntry(
            id = interactionIds.incrementAndGet(),
            channel = channel,
            direction = direction,
            title = title,
            body = body,
            time = nowLabel(),
            status = status,
            isDemo = isDemo,
        ))
        val persisted = try {
            diagnosticLogStore.append(entry).also { diagnosticStorageUnavailable = false }
        } catch (_: IOException) {
            diagnosticStorageUnavailable = true
            null
        }
        _uiState.update { state ->
            val entries = persisted ?: (listOf(entry) + state.control.interactionLog.filterNot {
                it.id == entry.id
            }).take(DiagnosticLogStore.MAX_ENTRIES)
            state.copy(
                control = state.control.copy(
                    interactionLog = entries,
                    error = diagnosticStorageError(state.control.error),
                ),
            )
        }
        return entry.id
    }

    private fun updateInteraction(entry: InteractionLogEntry) {
        val safeEntry = sanitizeDiagnosticEntry(entry)
        val persisted = try {
            diagnosticLogStore.update(safeEntry).also { diagnosticStorageUnavailable = false }
        } catch (_: IOException) {
            diagnosticStorageUnavailable = true
            null
        }
        _uiState.update { state ->
            val updated = persisted ?: state.control.interactionLog.map {
                if (it.id == safeEntry.id) safeEntry else it
            }
            state.copy(
                control = state.control.copy(
                    interactionLog = updated,
                    error = diagnosticStorageError(state.control.error),
                ),
            )
        }
    }

    private fun diagnosticStorageError(currentError: String?): String? = when {
        !diagnosticStorageUnavailable &&
            currentError in DIAGNOSTIC_STORAGE_ERRORS -> null
        diagnosticStorageUnavailable && currentError == null ->
            "Не удалось сохранить диагностический журнал"
        else -> currentError
    }

    /** Ручной запрос статуса разрешён даже при включённой экономии SMS. */
    fun requestStatusBySms() {
        dispatchOutgoingSms(
            commands = ModemSmsCommands.status(),
            expectedStages = ALL_KNOWN_STAGES,
            lockLabel = "Запрос статуса по SMS",
        )
    }

    private fun dispatchOutgoingSms(
        commands: List<String>,
        expectedStages: Set<String>,
        lockLabel: String,
        allowPermissionRequest: Boolean = true,
        permissionRetryGuard: (() -> Boolean)? = null,
    ) {
        if (commands.isEmpty()) return
        if (!ensureNoPendingCommand()) return
        val settings = _uiState.value.settings
        val dispatchId = dispatchIds.incrementAndGet()
        val entryIds = commands.mapIndexed { index, _ ->
            appendInteraction(
                channel = InteractionChannel.SMS,
                direction = InteractionDirection.OUTGOING,
                title = lockLabel,
                body = if (commands.size > 1) "Сообщение ${index + 1} из ${commands.size}" else "",
                status = SMS_SENDING_STATUS,
            )
        }
        val dispatch = PendingSmsDispatch(dispatchId, entryIds)
        pendingSmsDispatches[dispatchId] = dispatch
        dispatch.timeout = commandScheduler.schedule(SMS_DISPATCH_TIMEOUT_MS) {
            handleSmsDispatchTimeout(dispatchId)
        }
        val result = smsTransport.send(
            dispatchId = dispatchId,
            phone = settings.modemPhone,
            commands = commands,
            simSlot = settings.selectedSim,
        )
        when (result) {
            SmsSendResult.Accepted -> {
                activateCommandLock(expectedStages, lockLabel)
                recomputeSmsPending()
                _uiState.update { state ->
                    state.copy(
                        control = state.control.copy(
                            communicationChannel = CommunicationChannel.SMS,
                            error = null,
                        ),
                    )
                }
            }

            is SmsSendResult.Rejected -> {
                pendingSmsDispatches.remove(dispatchId)
                dispatch.timeout?.cancel()
                val status = when (result.reason) {
                    SmsRejectReason.MISSING_PERMISSIONS -> "SMS не отправлено · нет разрешения"
                    SmsRejectReason.INVALID_PHONE -> "SMS не отправлено · проверьте номер модема"
                    SmsRejectReason.UNAVAILABLE -> "SMS не отправлено · транспорт недоступен"
                }
                entryIds.forEach { entryId -> updateSmsEntry(entryId, status) }
                recomputeSmsPending()
                val message = when (result.reason) {
                    SmsRejectReason.MISSING_PERMISSIONS -> "Нужно разрешение на отправку и приём SMS"
                    SmsRejectReason.INVALID_PHONE -> "Проверьте номер SIM-карты модема"
                    SmsRejectReason.UNAVAILABLE -> "SMS-транспорт недоступен"
                }
                _uiState.update { state ->
                    state.copy(
                        control = state.control.copy(error = message),
                        demoMessage = message,
                    )
                }
                if (result.reason == SmsRejectReason.MISSING_PERMISSIONS) {
                    if (allowPermissionRequest) {
                        pendingSmsPermissionRetry = {
                            if (permissionRetryGuard?.invoke() != false) {
                                dispatchOutgoingSms(
                                    commands = commands,
                                    expectedStages = expectedStages,
                                    lockLabel = lockLabel,
                                    allowPermissionRequest = false,
                                    permissionRetryGuard = permissionRetryGuard,
                                )
                            }
                        }
                        _uiState.update { state ->
                            state.copy(smsPermissionRequestId = state.smsPermissionRequestId + 1)
                        }
                    } else {
                        pendingSmsPermissionRetry = null
                    }
                }
            }
        }
    }

    fun onSmsPermissionResult(granted: Boolean) {
        val retry = pendingSmsPermissionRetry
        pendingSmsPermissionRetry = null
        if (granted) {
            retry?.invoke()
        } else {
            val message = "Разрешение на SMS не выдано"
            _uiState.update { state ->
                state.copy(
                    control = state.control.copy(error = message),
                    demoMessage = message,
                )
            }
            recordInteraction(
                channel = InteractionChannel.SMS,
                direction = InteractionDirection.OUTGOING,
                title = "Разрешение SMS",
                status = "Отклонено пользователем",
            )
        }
    }

    private fun handleSmsTransportEvent(event: SmsTransportEvent) {
        when (event) {
            is SmsTransportEvent.Sent -> handleSmsSent(event)
            is SmsTransportEvent.Delivered -> handleSmsDelivered(event)
            is SmsTransportEvent.Incoming -> onIncomingSmsReceived(event.sender, event.body)
        }
    }

    private fun handleSmsSent(event: SmsTransportEvent.Sent) {
        val dispatch = pendingSmsDispatches[event.dispatchId] ?: return
        val entryId = dispatch.entryIds.getOrNull(event.partIndex) ?: return
        if (event.success) {
            updateSmsEntry(entryId, "SMS отправлено · ожидается доставка")
        } else {
            updateSmsEntry(entryId, "Ошибка отправки SMS (код ${event.resultCode})")
            finishSmsDispatch(
                dispatchId = event.dispatchId,
                remainingStatus = "SMS не отправлено · отменено после ошибки",
            )
            val message = "Не удалось отправить SMS (код ${event.resultCode})"
            _uiState.update { state ->
                state.copy(
                    control = state.control.copy(error = message),
                    demoMessage = message,
                )
            }
        }
    }

    private fun handleSmsDelivered(event: SmsTransportEvent.Delivered) {
        val dispatch = pendingSmsDispatches[event.dispatchId] ?: return
        val entryId = dispatch.entryIds.getOrNull(event.partIndex) ?: return
        if (event.success) {
            dispatch.deliveredParts += event.partIndex
            updateSmsEntry(entryId, "SMS доставлено")
            if (dispatch.deliveredParts.size >= dispatch.entryIds.size) {
                finishSmsDispatch(event.dispatchId, "")
            }
        } else {
            updateSmsEntry(entryId, "SMS не доставлено")
            finishSmsDispatch(
                dispatchId = event.dispatchId,
                remainingStatus = "SMS не доставлено",
            )
            val message = "SMS не доставлено · команда не применена"
            _uiState.update { state ->
                state.copy(
                    control = state.control.copy(error = message),
                    demoMessage = message,
                )
            }
        }
    }

    private fun handleSmsDispatchTimeout(dispatchId: Long) {
        val dispatch = pendingSmsDispatches[dispatchId] ?: return
        dispatch.timeout = null
        finishSmsDispatch(
            dispatchId = dispatchId,
            remainingStatus = "SMS · статус доставки не получен",
        )
        _uiState.update { state ->
            state.copy(
                control = state.control.copy(
                    error = state.control.error ?: "Не получен статус доставки SMS",
                ),
            )
        }
    }

    private fun finishSmsDispatch(dispatchId: Long, remainingStatus: String) {
        val dispatch = pendingSmsDispatches.remove(dispatchId) ?: return
        dispatch.timeout?.cancel()
        dispatch.timeout = null
        if (remainingStatus.isNotBlank()) {
            val pendingEntryIds = _uiState.value.control.interactionLog
                .filter { it.id in dispatch.entryIds && it.status.isPendingSmsStatus() }
                .map(InteractionLogEntry::id)
            pendingEntryIds.forEach { updateSmsEntry(it, remainingStatus) }
        }
        recomputeSmsPending()
    }

    private fun updateSmsEntry(entryId: Int, status: String) {
        val entry = _uiState.value.control.interactionLog.firstOrNull { it.id == entryId } ?: return
        updateInteraction(entry.copy(status = status))
    }

    private fun recomputeSmsPending() {
        _uiState.update { state ->
            state.copy(
                control = state.control.copy(
                    isSmsDeliveryPending = pendingSmsDispatches.isNotEmpty(),
                ),
            )
        }
    }

    private fun String.isPendingSmsStatus(): Boolean =
        startsWith("SMS") && !contains("доставлено") && !contains("не отправлено") &&
            !contains("Ошибка") && !contains("не получен")

    private fun ensureNoPendingCommand(): Boolean {
        val lock = commandLock ?: return true
        val remainingSeconds = ((lock.expiresAtMs - nowMs()).coerceAtLeast(0L) + 999L) / 1000L
        val message = if (remainingSeconds > 0L) {
            "Предыдущая команда ещё выполняется (осталось $remainingSeconds с)"
        } else {
            "Предыдущая команда ещё выполняется"
        }
        _uiState.update { state ->
            state.copy(
                control = state.control.copy(error = message),
                demoMessage = message,
            )
        }
        recordInteraction(
            channel = InteractionChannel.WEBSOCKET,
            direction = InteractionDirection.OUTGOING,
            title = "Повторная команда",
            status = "Отклонена · $message",
        )
        return false
    }

    private fun activateCommandLock(expectedStages: Set<String>, label: String) {
        commandLockTimeout?.cancel()
        val token = ++lockSequence
        commandLock = ActiveCommandLock(
            token = token,
            expectedStages = expectedStages,
            label = label,
            expiresAtMs = nowMs() + COMMAND_LOCK_TIMEOUT_MS,
        )
        commandLockTimeout = commandScheduler.schedule(COMMAND_LOCK_TIMEOUT_MS) {
            handleCommandLockTimeout(token)
        }
        _uiState.update { state ->
            state.copy(control = state.control.copy(isCommandPending = true))
        }
    }

    private fun releaseCommandLockOnConfirmedStage(stage: String?) {
        val lock = commandLock ?: return
        if (stage == null || stage !in lock.expectedStages) return
        commandLock = null
        commandLockTimeout?.cancel()
        commandLockTimeout = null
        _uiState.update { state ->
            state.copy(control = state.control.copy(isCommandPending = false))
        }
        recordInteraction(
            channel = InteractionChannel.WEBSOCKET,
            direction = InteractionDirection.INCOMING,
            title = "Команда подтверждена",
            body = "Stage=$stage",
            status = "Блокировка снята · состояние котла подтверждено",
        )
    }

    private fun handleCommandLockTimeout(token: Long) {
        if (commandLock?.token != token) return
        val lock = commandLock
        commandLock = null
        commandLockTimeout = null
        _uiState.update { state ->
            state.copy(
                control = state.control.copy(
                    isCommandPending = false,
                    error = "Истекло время ожидания подтверждения команды (90 с)",
                ),
            )
        }
        recordInteraction(
            channel = InteractionChannel.WEBSOCKET,
            direction = InteractionDirection.OUTGOING,
            title = "Таймаут команды",
            body = lock?.label.orEmpty(),
            status = "Блокировка снята по таймауту 90 с",
        )
        if (lock?.label == "Запуск помпы") {
            pendingRecirculationDurationMinutes = null
            stopRecirculationService()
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
        persistCommunicationSettings()
    }

    fun selectSim(simSlot: Int) {
        val changed = _uiState.value.settings.selectedSim != simSlot
        _uiState.update {
            it.copy(
                control = it.control.copy(selectedSim = simSlot),
                settings = it.settings.copy(selectedSim = simSlot),
            )
        }
        if (changed) recordSettingsAction("Выбрана SIM", "Слот $simSlot")
    }

    fun setShowRecirculationButton(show: Boolean) {
        val changed = _uiState.value.settings.showRecirculationButton != show
        _uiState.update {
            it.copy(settings = it.settings.copy(showRecirculationButton = show))
        }
        persistCommunicationSettings()
        if (changed) {
            recordSettingsAction(
                title = "Кнопка рециркуляции",
                body = if (show) "Включена" else "Выключена",
            )
        }
    }

    fun setSmsEconomyEnabled(enabled: Boolean) {
        val changed = _uiState.value.settings.smsEconomyEnabled != enabled
        _uiState.update {
            it.copy(settings = it.settings.copy(smsEconomyEnabled = enabled))
        }
        persistCommunicationSettings()
        if (changed) {
            recordSettingsAction(
                title = "Экономия SMS",
                body = if (enabled) "Включена" else "Выключена",
            )
        }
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

    /** Обработка входящего SMS от модема; сырой текст не сохраняется и не логируется. */
    fun onIncomingSmsReceived(sender: String, body: String) {
        val state = _uiState.value
        if (!isFromModem(sender, state.settings.modemPhone)) {
            recordInteraction(
                channel = InteractionChannel.SMS,
                direction = InteractionDirection.INCOMING,
                title = "Входящее SMS",
                status = "Отклонено · номер отправителя не совпадает с модемом",
            )
            return
        }
        val parsed = ModemSmsParser.parse(body)
        val unrecognizedPreview = if (parsed == ParsedModemSms.Unknown) {
            formatUnrecognizedSmsPreview(body)
        } else {
            null
        }
        val title = when (parsed) {
            is ParsedModemSms.Status -> "Ответ модема"
            is ParsedModemSms.Settings -> "Параметры котла по SMS"
            ParsedModemSms.Unknown -> "Ответ модема"
        }
        val summary = when (parsed) {
            is ParsedModemSms.Status -> parsed.value.sanitizedSummary()
            is ParsedModemSms.Settings -> parsed.value.sanitizedSummary()
            ParsedModemSms.Unknown -> "Получено сообщение от модема (нераспознанный формат)"
        }
        _uiState.update { current ->
            var updatedControl = applyIncomingSmsToControl(current.control, parsed)
            val updatedSettings = applyIncomingSmsToSettings(current.settings, parsed)
            val incomingTarget = (parsed as? ParsedModemSms.Settings)
                ?.value
                ?.targetTemperatureC
            if (!temperatureSelectedByUser && incomingTarget != null) {
                updatedControl = updatedControl.copy(selectedTemperature = incomingTarget)
            }
            current.copy(
                control = updatedControl.copy(
                    isStartViaSms = computeIsStartViaSms(updatedControl, updatedSettings),
                    interactionLog = current.control.interactionLog,
                ),
                settings = updatedSettings.copy(
                    incomingSmsCount = updatedSettings.incomingSmsCount + 1,
                ),
                demoMessage = unrecognizedPreview ?: current.demoMessage,
            )
        }
        unrecognizedPreview?.let(unrecognizedSmsNotifier::show)
        persistCommunicationSettings()
        recordInteraction(
            channel = InteractionChannel.SMS,
            direction = InteractionDirection.INCOMING,
            title = title,
            body = summary,
            status = "Получено по SMS",
        )
    }

    private fun formatUnrecognizedSmsPreview(body: String): String {
        val displayText = body
            .filter { it == '\n' || !it.isISOControl() }
            .trim()
        val preview = displayText.take(MAX_UNRECOGNIZED_SMS_PREVIEW_CHARS)
            .ifBlank { "(пустое сообщение)" }
        val truncationNotice = if (displayText.length > MAX_UNRECOGNIZED_SMS_PREVIEW_CHARS) {
            "\n… текст обрезан"
        } else {
            ""
        }
        return "$UNRECOGNIZED_SMS_PREVIEW_TITLE\n$preview$truncationNotice"
    }

    private fun applyIncomingSmsToControl(
        old: ControlUiState,
        parsed: ParsedModemSms,
    ): ControlUiState {
        return when (parsed) {
            is ParsedModemSms.Status -> {
                val value = parsed.value
                val running = when {
                    value.mode == null -> old.isHeaterRunning
                    value.mode.contains("Останов", ignoreCase = true) -> false
                    value.mode.contains("Продув", ignoreCase = true) -> false
                    value.mode.contains("Розжиг", ignoreCase = true) -> true
                    value.mode.contains("Нагрев", ignoreCase = true) -> true
                    value.mode.contains("Работа", ignoreCase = true) -> true
                    else -> old.isHeaterRunning
                }
                old.copy(
                    temperatureC = value.temperatureC ?: old.temperatureC,
                    batteryVoltage = value.voltageV ?: old.batteryVoltage,
                    mode = value.mode ?: old.mode,
                    runTime = value.runTime ?: old.runTime,
                    isHeaterRunning = running,
                    lastUpdate = "только что · SMS",
                    communicationChannel = if (webSocketActive) {
                        old.communicationChannel
                    } else {
                        CommunicationChannel.SMS
                    },
                    isConnected = true,
                    hasLiveState = true,
                    error = value.fault,
                )
            }

            is ParsedModemSms.Settings -> old.copy(
                lastUpdate = "только что · SMS",
                isConnected = true,
                communicationChannel = if (webSocketActive) {
                    old.communicationChannel
                } else {
                    CommunicationChannel.SMS
                },
            )

            ParsedModemSms.Unknown -> old
        }
    }

    private fun applyIncomingSmsToSettings(
        old: SettingsUiState,
        parsed: ParsedModemSms,
    ): SettingsUiState {
        if (parsed !is ParsedModemSms.Settings) return old
        val value = parsed.value
        val target = value.targetTemperatureC
        return old.copy(
            boilerTargetTemperature = target ?: old.boilerTargetTemperature,
            boilerMemoryTemperature = target ?: old.boilerMemoryTemperature,
            reheaterMode = value.reheaterMode ?: old.reheaterMode,
            reheaterThreshold = value.reheaterThresholdC ?: old.reheaterThreshold,
            installedBoilerTargetTemperature = target
                ?: old.installedBoilerTargetTemperature,
        )
    }

    private fun isFromModem(sender: String, modemPhone: String): Boolean {
        val senderDigits = sender.filter(Char::isDigit).takeLast(MODEM_PHONE_MATCH_DIGITS)
        val modemDigits = modemPhone.filter(Char::isDigit).takeLast(MODEM_PHONE_MATCH_DIGITS)
        return senderDigits.length == MODEM_PHONE_MATCH_DIGITS && senderDigits == modemDigits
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
                modemPhone = settings.modemPhone,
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

    fun writeBoilerSettings() {
        val settings = _uiState.value.settings
        val commands = ModemSmsCommands.writeSettings(
            targetTemperatureC = settings.boilerTargetTemperature,
            reheaterMode = settings.reheaterMode,
            reheaterThresholdC = settings.reheaterThreshold,
        )
        dispatchOutgoingSms(
            commands = commands,
            expectedStages = emptySet(),
            lockLabel = "Запись параметров котла",
        )
    }

    fun setScheduleEnabled(enabled: Boolean) {
        val changed = _uiState.value.settings.scheduleEnabled != enabled
        _uiState.update {
            it.copy(settings = it.settings.copy(scheduleEnabled = enabled))
        }
        if (changed) {
            recordSettingsAction(
                title = "Расписание",
                body = if (enabled) "Включено" else "Выключено",
            )
        }
    }

    fun updateScheduleTime(hour: Int, minute: Int) {
        val changed = _uiState.value.settings.scheduleHour != hour ||
            _uiState.value.settings.scheduleMinute != minute
        _uiState.update {
            it.copy(settings = it.settings.copy(scheduleHour = hour, scheduleMinute = minute))
        }
        if (changed) {
            recordSettingsAction(
                title = "Время расписания",
                body = "%02d:%02d".format(Locale.ROOT, hour, minute),
            )
        }
    }

    fun selectScheduleDuration(minutes: Int) {
        val changed = _uiState.value.settings.scheduleDuration != minutes
        _uiState.update {
            it.copy(settings = it.settings.copy(scheduleDuration = minutes))
        }
        if (changed) recordSettingsAction("Длительность расписания", "${minutes} мин")
    }

    fun toggleScheduleDay(day: WeekDay) {
        val selected = day !in _uiState.value.settings.scheduleDays
        _uiState.update {
            val days = it.settings.scheduleDays
            it.copy(
                settings = it.settings.copy(
                    scheduleDays = if (day in days) days - day else days + day,
                ),
            )
        }
        recordSettingsAction(
            title = "День расписания",
            body = "${day.name} ${if (selected) "добавлен" else "удалён"}",
        )
    }

    fun checkConnectionBySms() {
        connectToDevice()
    }

    fun consumeDemoMessage() {
        _uiState.update { it.copy(demoMessage = null) }
    }

    /** Точка подключения мониторинга сети; активная блокировка команд не сбрасывается. */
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
                    isCommandPending = commandLock != null,
                    error = if (available) null else "Интернет недоступен · резервный канал SMS",
                ),
                demoMessage = if (available) {
                    "Выбран приоритетный канал «Интернет»"
                } else {
                    "Интернет недоступен · выбран резервный канал SMS"
                },
            )
        }
    }

    /** Точка подключения мониторинга связи; блокировка команд сохраняется до подтверждения или таймаута. */
    fun onConnectionLost() {
        _uiState.update { state ->
            state.copy(
                control = state.control.copy(
                    communicationChannel = CommunicationChannel.OFFLINE,
                    internetAvailable = false,
                    isConnected = false,
                    canControl = false,
                    isCommandPending = commandLock != null,
                    error = "Нет связи с модемом",
                ),
                demoMessage = "Связь потеряна, доступно ручное обновление по SMS",
            )
        }
    }

    fun startHeaterByCall() {
        addDemoCall(
            title = "Запуск котла",
            dtmf = "1",
            expectedStages = setOf("work"),
            message = "Демо: звонок для запуска не выполнен",
        )
    }

    fun stopHeaterByCall() {
        addDemoCall(
            title = "Остановка котла",
            dtmf = "0",
            expectedStages = setOf("ready", "stop"),
            message = "Демо: звонок для остановки не выполнен",
        )
    }

    fun toggleHeaterByCall() {
        if (_uiState.value.control.isHeaterRunning) {
            stopHeaterByCall()
        } else {
            startHeaterByCall()
        }
    }

    private fun addDemoCall(
        title: String,
        dtmf: String,
        expectedStages: Set<String>,
        message: String,
    ) {
        if (!ensureNoPendingCommand()) return
        appendInteraction(
            channel = InteractionChannel.CALL,
            direction = InteractionDirection.OUTGOING,
            title = title,
            body = "DTMF $dtmf",
            status = "Демо · звонок не выполнен",
            isDemo = true,
        )
        activateCommandLock(expectedStages, title)
        _uiState.update { state ->
            state.copy(
                control = state.control.copy(
                    communicationChannel = CommunicationChannel.CALL,
                    error = null,
                ),
                demoMessage = message,
            )
        }
    }

    private data class ActiveCommandLock(
        val token: Long,
        val expectedStages: Set<String>,
        val label: String,
        val expiresAtMs: Long,
    )

    private class PendingSmsDispatch(
        val dispatchId: Long,
        val entryIds: List<Int>,
    ) {
        val deliveredParts = mutableSetOf<Int>()
        var timeout: Cancellable? = null
    }

    private companion object {
        const val COMMAND_LOCK_TIMEOUT_MS = 90_000L
        const val SMS_DISPATCH_TIMEOUT_MS = 90_000L
        const val RECIRCULATION_TICK_MS = 1_000L
        const val RECIRCULATION_STOP_RETRY_INTERVAL_MS = 15_000L
        const val MAX_RECIRCULATION_WS_STOP_RETRIES = 3
        const val MAX_RECIRCULATION_WS_STOP_ATTEMPTS = MAX_RECIRCULATION_WS_STOP_RETRIES + 1
        const val AUTO_RECIRCULATION_STOP_LABEL = "Автоостановка помпы"
        const val DEFAULT_WORK_TIME_MINUTES = 20
        const val MODEM_PHONE_MATCH_DIGITS = 10
        const val SMS_SENDING_STATUS = "SMS · отправка…"
        const val UNRECOGNIZED_SMS_PREVIEW_TITLE = "Нераспознанный ответ модема:"
        const val MAX_UNRECOGNIZED_SMS_PREVIEW_CHARS = 500
        val DIAGNOSTIC_STORAGE_ERRORS = setOf(
            "Не удалось прочитать диагностический журнал",
            "Не удалось сохранить диагностический журнал",
        )
        val RECONNECT_DELAYS_MS = longArrayOf(2_000L, 5_000L, 10_000L, 20_000L, 30_000L)
        val CONTROL_ALLOWED_STAGES = setOf("ready", "stop", "work", "circulation")
        val ALL_KNOWN_STAGES = setOf("ready", "stop", "work", "circulation", "wait", "blocking")
    }

    override fun onCleared() {
        appInForeground = false
        reconnectTask?.cancel()
        reconnectTask = null
        commandLockTimeout?.cancel()
        commandLockTimeout = null
        commandLock = null
        recirculationCountdownTask?.cancel()
        recirculationCountdownTask = null
        recirculationStopRetryTask?.cancel()
        recirculationStopRetryTask = null
        if (recirculationDeadlineMs == null) stopRecirculationService()
        pendingSmsDispatches.values.forEach { it.timeout?.cancel() }
        pendingSmsDispatches.clear()
        smsTransport.release()
        adversGateway.disconnect()
        super.onCleared()
    }
}

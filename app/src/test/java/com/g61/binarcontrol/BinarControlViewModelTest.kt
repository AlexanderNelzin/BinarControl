package com.g61.binarcontrol

import com.g61.binarcontrol.data.DeviceCredentials
import com.g61.binarcontrol.data.InMemoryCommunicationSettingsStore
import com.g61.binarcontrol.data.InMemoryDeviceCredentialsStore
import com.g61.binarcontrol.data.logging.FileDiagnosticLogStore
import com.g61.binarcontrol.data.logging.InMemoryDiagnosticLogStore
import com.g61.binarcontrol.data.notification.UnrecognizedSmsNotifier
import com.g61.binarcontrol.data.network.SessionValidationResult
import com.g61.binarcontrol.data.network.SettingsFetchResult
import com.g61.binarcontrol.data.network.BoilerSettings
import com.g61.binarcontrol.data.network.AdversGatewayEvent
import com.g61.binarcontrol.data.network.HeaterCommand
import com.g61.binarcontrol.data.sms.SmsRejectReason
import com.g61.binarcontrol.ui.BinarControlViewModel
import com.g61.binarcontrol.ui.state.AppTab
import com.g61.binarcontrol.ui.state.CommunicationChannel
import com.g61.binarcontrol.ui.state.InteractionChannel
import com.g61.binarcontrol.ui.state.ReheaterMode
import com.g61.binarcontrol.ui.state.WeekDay
import java.nio.file.Files
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class BinarControlViewModelTest {
    @Test
    fun startHeater_sendsWebSocketCommandAndWaitsForServerStage() {
        val gateway = FakeAdversGateway()
        val scheduler = FakeCommandScheduler()
        val viewModel = connectedViewModel(gateway, scheduler = scheduler)

        viewModel.startHeater()

        assertEquals(listOf(HeaterCommand.START_HEATER), gateway.sentCommands)
        assertFalse(viewModel.uiState.value.control.isHeaterRunning)
        assertTrue(viewModel.uiState.value.control.isCommandPending)

        gateway.emitCommandReceived()
        assertTrue(viewModel.uiState.value.control.isCommandPending)

        gateway.emitStage("work", temperatureC = -6, voltageDecivolts = 122)

        val state = viewModel.uiState.value.control
        assertTrue(state.isHeaterRunning)
        assertEquals("work", state.heaterStage)
        assertEquals(-6, state.temperatureC)
        assertEquals(12.2f, state.batteryVoltage ?: 0f, 0.001f)
        assertFalse(state.isCommandPending)
        assertEquals(InteractionChannel.WEBSOCKET, state.interactionLog.first().channel)
    }

    @Test
    fun stopHeater_waitsForServerStageBeforeUpdatingState() {
        val gateway = FakeAdversGateway()
        val viewModel = connectedViewModel(gateway)
        viewModel.startHeater()
        gateway.emitCommandReceived()
        gateway.emitStage("work")
        assertTrue(viewModel.uiState.value.control.isHeaterRunning)

        viewModel.stopHeater()

        assertEquals(
            listOf(HeaterCommand.START_HEATER, HeaterCommand.STOP),
            gateway.sentCommands,
        )
        assertTrue(viewModel.uiState.value.control.isHeaterRunning)

        gateway.emitCommandReceived()
        assertTrue(viewModel.uiState.value.control.isCommandPending)
        gateway.emitStage("ready")

        val state = viewModel.uiState.value.control
        assertFalse(state.isHeaterRunning)
        assertEquals("Остановлен", state.mode)
        assertEquals("ready", state.heaterStage)
        assertFalse(state.isCommandPending)
    }

    @Test
    fun nonstandardStart_routesViaSmsAndReturnsToWebSocketAtInstalledSettings() {
        val gateway = FakeAdversGateway()
        val transport = FakeSmsTransport()
        val scheduler = FakeCommandScheduler()
        val viewModel = connectedViewModel(gateway, transport, scheduler)

        viewModel.selectDuration(30)
        viewModel.selectTemperature(85)
        assertTrue(viewModel.uiState.value.control.isStartViaSms)

        viewModel.startHeater()

        assertEquals(
            listOf("*7.t85#", "*1.T30#"),
            transport.sent.single().commands,
        )
        assertTrue(gateway.sentCommands.isEmpty())
        assertTrue(viewModel.uiState.value.control.isCommandPending)
        assertTrue(viewModel.uiState.value.control.isSmsDeliveryPending)

        scheduler.fireLast(90_000L)
        assertFalse(viewModel.uiState.value.control.isCommandPending)
        assertTrue(viewModel.uiState.value.control.error?.contains("90") == true)

        viewModel.selectDuration(20)
        viewModel.selectTemperature(75)
        assertFalse(viewModel.uiState.value.control.isStartViaSms)

        viewModel.startHeater()
        assertEquals(listOf(HeaterCommand.START_HEATER), gateway.sentCommands)
        assertEquals(1, transport.sent.size)
    }

    @Test
    fun nonstandardTemperatureOnly_sendsTemperatureSetupBeforeStart() {
        val gateway = FakeAdversGateway()
        val transport = FakeSmsTransport()
        val viewModel = connectedViewModel(gateway, transport, FakeCommandScheduler())
        viewModel.selectTemperature(65)

        viewModel.startHeater()

        assertEquals(
            listOf("*7.t65#", "*1.T20#"),
            transport.sent.single().commands,
        )
    }

    @Test
    fun nonstandardDurationOnly_sendsDurationWithoutTemperatureSetup() {
        val gateway = FakeAdversGateway()
        val transport = FakeSmsTransport()
        val viewModel = connectedViewModel(gateway, transport, FakeCommandScheduler())
        viewModel.selectDuration(30)

        viewModel.startHeater()

        assertEquals(listOf("*1.T30#"), transport.sent.single().commands)
        assertTrue(gateway.sentCommands.isEmpty())
    }

    @Test
    fun toggleHeater_nonstandardParametersUsesSmsWithoutWebSocketState() {
        val gateway = FakeAdversGateway()
        val transport = FakeSmsTransport()
        val viewModel = BinarControlViewModel(
            adversGateway = gateway,
            smsTransport = transport,
            commandScheduler = FakeCommandScheduler(),
        )
        viewModel.selectTemperature(85)

        viewModel.toggleHeater()

        assertFalse(viewModel.uiState.value.control.isConnected)
        assertEquals(listOf("*7.t85#", "*1.T20#"), transport.sent.single().commands)
        assertTrue(gateway.sentCommands.isEmpty())
        assertTrue(viewModel.uiState.value.control.isCommandPending)
    }

    @Test
    fun boilerSettings_areFetchedAutomaticallyAfterWebSocketConnectsAndMappedToUi() {
        val gateway = FakeAdversGateway().apply {
            settingsResult = SettingsFetchResult(
                httpCode = 200,
                isSuccess = true,
                message = "Настройки котла получены",
                settings = BoilerSettings(
                    workTimeMinutes = null,
                    workTimeUnlimited = true,
                    preheaterTemperatureC = 80,
                    warmupMode = "manual",
                    warmupTemperatureC = 73,
                    furnaceTemperatureC = 86,
                ),
            )
        }
        val viewModel = connectedViewModel(gateway)

        assertEquals(1, gateway.settingsRequests)
        assertEquals("12345", gateway.requestedSettingsDeviceId)
        val state = viewModel.uiState.value
        assertTrue(state.settings.installedWorkTimeUnlimited)
        assertNull(state.settings.installedBoilerWorkTimeMinutes)
        assertEquals(80, state.settings.installedBoilerTargetTemperature)
        assertEquals(80, state.settings.boilerTargetTemperature)
        assertEquals(86, state.settings.boilerMemoryTemperature)
        assertEquals(ReheaterMode.MANUAL, state.settings.reheaterMode)
        assertEquals(73, state.settings.reheaterThreshold)
        assertEquals(20, state.control.selectedDuration)
        assertEquals(80, state.control.selectedTemperature)
        assertTrue(state.control.isStartViaSms)

        viewModel.selectTemperature(80)
        assertTrue(viewModel.uiState.value.control.isStartViaSms)
    }

    @Test
    fun boilerSettings_selectInstalledValuesForWebSocketAndRouteReturnsAfterChanges() {
        val gateway = FakeAdversGateway().apply {
            settingsResult = SettingsFetchResult(
                httpCode = 200,
                isSuccess = true,
                message = "Настройки котла получены",
                settings = BoilerSettings(
                    workTimeMinutes = 30,
                    preheaterTemperatureC = 85,
                    warmupMode = "off",
                ),
            )
        }
        val viewModel = connectedViewModel(gateway)

        assertEquals(ReheaterMode.OFF, viewModel.uiState.value.settings.reheaterMode)
        assertFalse(viewModel.uiState.value.control.isStartViaSms)

        viewModel.selectDuration(25)
        assertTrue(viewModel.uiState.value.control.isStartViaSms)
        viewModel.selectDuration(30)
        viewModel.selectTemperature(85)
        assertFalse(viewModel.uiState.value.control.isStartViaSms)
    }

    @Test
    fun boilerSettings_becomeInitialLaunchSelectionsAndRemainAfterReconnect() {
        val gateway = FakeAdversGateway().apply {
            settingsResult = SettingsFetchResult(
                httpCode = 200,
                isSuccess = true,
                message = "Настройки котла получены",
                settings = BoilerSettings(
                    workTimeMinutes = 30,
                    preheaterTemperatureC = 85,
                ),
            )
        }
        val scheduler = FakeCommandScheduler()
        val viewModel = connectedViewModel(gateway, scheduler = scheduler)

        assertEquals(30, viewModel.uiState.value.control.selectedDuration)
        assertEquals(85, viewModel.uiState.value.control.selectedTemperature)
        assertFalse(viewModel.uiState.value.control.isStartViaSms)

        viewModel.selectDuration(25)
        viewModel.selectTemperature(65)
        viewModel.onAppResumed()
        gateway.emitDisconnected()
        scheduler.fireLast(2_000L)

        val control = viewModel.uiState.value.control
        assertEquals(25, control.selectedDuration)
        assertEquals(65, control.selectedTemperature)
        assertTrue(control.isStartViaSms)
        assertEquals(2, gateway.connectAttempts)
    }

    @Test
    fun websocketDisconnect_retriesTransientRestFailureWhileAppIsForeground() {
        val gateway = FakeAdversGateway()
        val scheduler = FakeCommandScheduler()
        val viewModel = BinarControlViewModel(
            credentialsStore = InMemoryDeviceCredentialsStore().apply {
                save(DeviceCredentials(deviceId = "12345", sessionToken = "test-session-token"))
            },
            adversGateway = gateway,
            commandScheduler = scheduler,
        )

        viewModel.onAppResumed()
        assertEquals(1, gateway.connectAttempts)
        gateway.emitDisconnected()

        assertFalse(viewModel.uiState.value.control.isConnected)
        assertEquals(1, scheduler.activeTasks(2_000L).size)

        gateway.validationResult = SessionValidationResult(
            httpCode = 503,
            isValid = false,
            message = "Сервер временно недоступен",
        )
        scheduler.fireLast(2_000L)

        assertEquals(2, gateway.validationAttempts)
        assertEquals(1, gateway.connectAttempts)
        assertFalse(viewModel.uiState.value.control.isConnected)
        assertEquals(1, scheduler.activeTasks(5_000L).size)

        gateway.validationResult = SessionValidationResult(
            httpCode = 200,
            isValid = true,
            message = "REST-проверка успешна",
        )
        scheduler.fireLast(5_000L)

        assertEquals(3, gateway.validationAttempts)
        assertEquals(2, gateway.connectAttempts)
        assertTrue(viewModel.uiState.value.control.isConnected)
        assertEquals(CommunicationChannel.INTERNET, viewModel.uiState.value.control.communicationChannel)
    }

    @Test
    fun websocketReconnect_isCancelledWhenAppStops() {
        val gateway = FakeAdversGateway()
        val scheduler = FakeCommandScheduler()
        val viewModel = BinarControlViewModel(
            credentialsStore = InMemoryDeviceCredentialsStore().apply {
                save(DeviceCredentials(deviceId = "12345", sessionToken = "test-session-token"))
            },
            adversGateway = gateway,
            commandScheduler = scheduler,
        )

        viewModel.onAppResumed()
        gateway.emitDisconnected()
        viewModel.onAppStopped()
        scheduler.fireAll(2_000L)

        assertEquals(1, gateway.connectAttempts)
        assertFalse(viewModel.uiState.value.control.isConnected)
    }

    @Test
    fun commandLock_blocksRepeatedCommandsAcrossChannelsUntilStageConfirmed() {
        val gateway = FakeAdversGateway()
        val transport = FakeSmsTransport()
        val scheduler = FakeCommandScheduler()
        val viewModel = connectedViewModel(gateway, transport, scheduler)
        viewModel.selectTemperature(65)
        viewModel.startHeater()
        assertEquals(1, transport.sent.size)

        viewModel.startHeater()
        viewModel.requestStatusBySms()
        viewModel.startHeaterByCall()

        assertEquals(1, transport.sent.size)
        assertTrue(viewModel.uiState.value.control.interactionLog.none { it.channel == InteractionChannel.CALL })
        assertTrue(viewModel.uiState.value.control.error?.contains("Предыдущая команда") == true)

        gateway.emitCommandReceived()
        assertTrue(viewModel.uiState.value.control.isCommandPending)

        gateway.emitStage("work")
        assertFalse(viewModel.uiState.value.control.isCommandPending)

        viewModel.startHeaterByCall()
        assertTrue(viewModel.uiState.value.control.interactionLog.any { it.channel == InteractionChannel.CALL })
        assertTrue(viewModel.uiState.value.control.isCommandPending)
    }

    @Test
    fun commandLock_timeoutReleasesAfter90Seconds() {
        val gateway = FakeAdversGateway()
        val scheduler = FakeCommandScheduler()
        val viewModel = connectedViewModel(gateway, scheduler = scheduler)
        viewModel.startHeater()
        assertTrue(viewModel.uiState.value.control.isCommandPending)
        assertEquals(90_000L, scheduler.activeTasks(90_000L).single().delayMs)

        scheduler.fireLast(90_000L)

        val control = viewModel.uiState.value.control
        assertFalse(control.isCommandPending)
        assertTrue(control.error?.contains("90") == true)
        assertTrue(control.interactionLog.any { it.title == "Таймаут команды" })
    }

    @Test
    fun smsDeliveryEvents_updateEachCommandStatusWithoutOptimisticHeaterState() {
        val gateway = FakeAdversGateway()
        val transport = FakeSmsTransport()
        val scheduler = FakeCommandScheduler()
        val viewModel = connectedViewModel(gateway, transport, scheduler)
        viewModel.selectTemperature(65)
        viewModel.startHeater()
        val dispatchId = transport.sent.single().dispatchId
        assertTrue(viewModel.uiState.value.control.isSmsDeliveryPending)
        assertFalse(viewModel.uiState.value.control.isHeaterRunning)

        transport.emitSent(dispatchId, partIndex = 0, success = true)
        assertTrue(viewModel.uiState.value.control.interactionLog
            .any { it.title == "Запуск котла по SMS" && it.status.contains("ожидается доставка") })
        transport.emitDelivered(dispatchId, partIndex = 0, success = true)
        transport.emitSent(dispatchId, partIndex = 1, success = true)
        transport.emitDelivered(dispatchId, partIndex = 1, success = true)

        val control = viewModel.uiState.value.control
        assertFalse(control.isSmsDeliveryPending)
        assertEquals(
            2,
            control.interactionLog.count {
                it.title == "Запуск котла по SMS" && it.status == "SMS доставлено"
            },
        )
        assertFalse(control.interactionLog.any { it.title.startsWith("*") })
        assertTrue(control.isCommandPending)
        assertFalse(control.isHeaterRunning)

        gateway.emitStage("work")
        assertFalse(viewModel.uiState.value.control.isCommandPending)
    }

    @Test
    fun smsDeliveryFailure_doesNotApplyCommandOrReleaseLock() {
        val gateway = FakeAdversGateway()
        val transport = FakeSmsTransport()
        val scheduler = FakeCommandScheduler()
        val viewModel = connectedViewModel(gateway, transport, scheduler)
        viewModel.selectTemperature(65)
        viewModel.startHeater()
        val dispatchId = transport.sent.single().dispatchId

        transport.emitSent(dispatchId, partIndex = 0, success = true)
        transport.emitDelivered(dispatchId, partIndex = 0, success = false)

        val control = viewModel.uiState.value.control
        assertTrue(control.isCommandPending)
        assertFalse(control.isSmsDeliveryPending)
        assertFalse(control.isHeaterRunning)
        assertTrue(control.error?.contains("не доставлено") == true)
        assertTrue(control.interactionLog.any { it.status == "SMS не доставлено" })

        viewModel.startHeater()
        assertEquals(1, transport.sent.size)
    }

    @Test
    fun smsPermissionRequest_retriesActionOncePermissionGranted() {
        val gateway = FakeAdversGateway()
        val transport = FakeSmsTransport().apply { reject(SmsRejectReason.MISSING_PERMISSIONS) }
        val viewModel = connectedViewModel(gateway, transport, FakeCommandScheduler())
        viewModel.selectTemperature(65)

        viewModel.startHeater()

        assertFalse(viewModel.uiState.value.control.isCommandPending)
        assertTrue(viewModel.uiState.value.smsPermissionRequestId > 0L)
        assertEquals(1, transport.sent.size)

        transport.nextResult = com.g61.binarcontrol.data.sms.SmsSendResult.Accepted
        viewModel.onSmsPermissionResult(true)

        assertEquals(2, transport.sent.size)
        assertTrue(viewModel.uiState.value.control.isCommandPending)
        assertEquals(listOf("*7.t65#", "*1.T20#"), transport.sent.last().commands)
    }

    @Test
    fun smsPermissionDenied_reportsErrorWithoutSending() {
        val gateway = FakeAdversGateway()
        val transport = FakeSmsTransport().apply { reject(SmsRejectReason.MISSING_PERMISSIONS) }
        val viewModel = connectedViewModel(gateway, transport, FakeCommandScheduler())
        viewModel.selectTemperature(65)
        viewModel.startHeater()

        viewModel.onSmsPermissionResult(false)

        assertFalse(viewModel.uiState.value.control.isCommandPending)
        assertTrue(viewModel.uiState.value.control.error?.contains("Разрешение") == true)
        assertTrue(viewModel.uiState.value.control.interactionLog.any { it.status == "Отклонено пользователем" })
    }

    @Test
    fun writeBoilerSettings_sendsRealSmsCommandsWithoutOptimisticMemoryUpdate() {
        val gateway = FakeAdversGateway()
        val transport = FakeSmsTransport()
        val scheduler = FakeCommandScheduler()
        val viewModel = connectedViewModel(gateway, transport, scheduler)
        viewModel.updateBoilerTargetTemperature(80)
        viewModel.selectReheaterMode(ReheaterMode.AUTO)
        viewModel.updateReheaterThreshold(72)

        viewModel.writeBoilerSettings()

        assertEquals(
            listOf("*7.t80#", "*7.W2N72#"),
            transport.sent.single().commands,
        )
        val state = viewModel.uiState.value
        assertEquals(85, state.settings.boilerMemoryTemperature)
        assertEquals(80, state.settings.boilerTargetTemperature)
        assertTrue(state.control.isCommandPending)
        assertTrue(state.control.interactionLog.any { it.title == "Запись параметров котла" })
        assertFalse(state.control.interactionLog.any { it.title.startsWith("*") })
    }

    @Test
    fun writeBoilerSettings_offModeUsesW0Command() {
        val transport = FakeSmsTransport()
        val viewModel = BinarControlViewModel(
            smsTransport = transport,
            commandScheduler = FakeCommandScheduler(),
        )
        viewModel.selectReheaterMode(ReheaterMode.OFF)

        viewModel.writeBoilerSettings()

        assertTrue("*7.W0#" in transport.sent.single().commands)
    }

    @Test
    fun recirculation_requiresEnabledSettingAndConfirmsByCirculationStage() {
        val gateway = FakeAdversGateway()
        val transport = FakeSmsTransport()
        val scheduler = FakeCommandScheduler()
        val timerService = FakeRecirculationForegroundServiceController()
        var nowMs = 10_000L
        val viewModel = connectedViewModel(
            gateway = gateway,
            smsTransport = transport,
            scheduler = scheduler,
            recirculationServiceController = timerService,
            nowMs = { nowMs },
        )
        viewModel.selectDuration(10)

        viewModel.setShowRecirculationButton(false)
        viewModel.startRecirculation()
        assertTrue(gateway.sentCommands.isEmpty())
        assertTrue(viewModel.uiState.value.control.error?.contains("отключена") == true)
        assertTrue(transport.sent.isEmpty())
        assertTrue(timerService.waitingDurations.isEmpty())

        viewModel.setShowRecirculationButton(true)
        viewModel.startRecirculation()
        assertEquals(listOf(HeaterCommand.START_CIRCULATION), gateway.sentCommands)
        assertTrue(transport.sent.isEmpty())
        assertEquals(listOf(10), timerService.waitingDurations)
        assertTrue(viewModel.uiState.value.control.isCommandPending)
        assertNull(viewModel.uiState.value.control.recirculationRemainingSeconds)
        assertTrue(scheduler.activeTasks(1_000L).isEmpty())

        gateway.emitCommandReceived()
        assertTrue(viewModel.uiState.value.control.isCommandPending)
        gateway.emitStage("circulation")
        assertTrue(viewModel.uiState.value.control.isHeaterRunning)
        assertFalse(viewModel.uiState.value.control.isCommandPending)
        assertEquals(600L, viewModel.uiState.value.control.recirculationRemainingSeconds)
        assertEquals(600L, timerService.countdownUpdates.last())
        assertEquals(1, scheduler.activeTasks(1_000L).size)

        nowMs += 600_000L
        scheduler.fireLast(1_000L)
        assertEquals(listOf(HeaterCommand.START_CIRCULATION, HeaterCommand.STOP), gateway.sentCommands)
        assertEquals(1, timerService.stopPendingCount)
        assertTrue(viewModel.uiState.value.control.isCommandPending)

        repeat(4) {
            scheduler.fireLast(15_000L)
        }
        assertEquals(
            listOf(
                HeaterCommand.START_CIRCULATION,
                HeaterCommand.STOP,
                HeaterCommand.STOP,
                HeaterCommand.STOP,
                HeaterCommand.STOP,
            ),
            gateway.sentCommands,
        )
        assertEquals(listOf("*3#"), transport.sent.single().commands)

        gateway.emitStage("ready")
        assertNull(viewModel.uiState.value.control.recirculationRemainingSeconds)
        assertEquals(1, timerService.stopCount)
        assertTrue(scheduler.activeTasks(1_000L).isEmpty())
    }

    @Test
    fun recirculation_backgroundReconnectContinuesWhileTimerServiceIsActive() {
        val gateway = FakeAdversGateway()
        val scheduler = FakeCommandScheduler()
        val timerService = FakeRecirculationForegroundServiceController()
        val viewModel = connectedViewModel(
            gateway = gateway,
            scheduler = scheduler,
            recirculationServiceController = timerService,
        )

        viewModel.startRecirculation()
        gateway.emitStage("circulation")
        viewModel.onAppStopped()
        gateway.emitDisconnected()

        assertEquals(1, scheduler.activeTasks(2_000L).size)
        scheduler.fireLast(2_000L)

        assertEquals(2, gateway.connectAttempts)
        assertTrue(viewModel.uiState.value.control.isConnected)
        assertEquals(1, timerService.waitingDurations.size)
        assertEquals(1, scheduler.activeTasks(1_000L).size)
    }

    @Test
    fun voiceCalls_buildStartAndStopDtmfProtocolsAndShareLock() {
        val scheduler = FakeCommandScheduler()
        val viewModel = BinarControlViewModel(commandScheduler = scheduler)
        viewModel.updateModemPhone("+7 999 123-45-67")

        viewModel.startHeaterByCall()

        var state = viewModel.uiState.value
        var call = state.control.interactionLog.first()
        assertFalse(state.control.isHeaterRunning)
        assertEquals(InteractionChannel.CALL, call.channel)
        assertEquals("Запуск котла", call.title)
        assertEquals("DTMF 1", call.body)
        assertEquals("Демо · звонок не выполнен", call.status)
        assertTrue(state.control.isCommandPending)

        viewModel.stopHeaterByCall()
        assertTrue(viewModel.uiState.value.control.interactionLog.any { it.title == "Запуск котла" })
        assertFalse(viewModel.uiState.value.control.interactionLog.any { it.title == "Остановка котла" })

        scheduler.fireLast(90_000L)
        viewModel.stopHeaterByCall()
        state = viewModel.uiState.value
        call = state.control.interactionLog.first()
        assertEquals("Остановка котла", call.title)
        assertEquals("DTMF 0", call.body)
    }

    @Test
    fun simSelection_isSharedBetweenScreens() {
        val viewModel = BinarControlViewModel()

        viewModel.selectSim(2)

        val state = viewModel.uiState.value
        assertEquals(2, state.control.selectedSim)
        assertEquals(2, state.settings.selectedSim)
    }

    @Test
    fun deviceCredentials_areSanitizedPersistedAndRestored() {
        val store = InMemoryDeviceCredentialsStore()
        val viewModel = BinarControlViewModel(store)
        assertEquals("", viewModel.uiState.value.settings.deviceId)
        assertEquals("", viewModel.uiState.value.settings.sessionToken)

        viewModel.updateDeviceId(" id 12-34 ")
        viewModel.updateSessionToken(" \"token-abc\" ")

        val state = viewModel.uiState.value
        assertEquals("1234", state.settings.deviceId)
        assertEquals("token-abc", state.settings.sessionToken)

        val restored = BinarControlViewModel(store)
        assertEquals("1234", restored.uiState.value.settings.deviceId)
        assertEquals("token-abc", restored.uiState.value.settings.sessionToken)
    }

    @Test
    fun scheduleAndNavigation_changeOnlyUiState() {
        val viewModel = BinarControlViewModel()

        viewModel.selectTab(AppTab.SETTINGS)
        viewModel.setScheduleEnabled(false)
        viewModel.toggleScheduleDay(WeekDay.MONDAY)
        viewModel.updateScheduleTime(6, 45)

        val state = viewModel.uiState.value
        assertEquals(AppTab.SETTINGS, state.selectedTab)
        assertFalse(state.settings.scheduleEnabled)
        assertFalse(WeekDay.MONDAY in state.settings.scheduleDays)
        assertEquals(6, state.settings.scheduleHour)
        assertEquals(45, state.settings.scheduleMinute)
        assertNull(state.demoMessage)
    }

    @Test
    fun heaterToggle_sendsCommandsAndWaitsForServerStage() {
        val gateway = FakeAdversGateway()
        val viewModel = connectedViewModel(gateway)

        viewModel.toggleHeater()

        assertEquals(listOf(HeaterCommand.START_HEATER), gateway.sentCommands)
        assertFalse(viewModel.uiState.value.control.isHeaterRunning)
        assertTrue(viewModel.uiState.value.control.isCommandPending)

        gateway.emitCommandReceived()
        gateway.emitStage(stage = "work", temperatureC = -5, voltageDecivolts = 121)
        assertTrue(viewModel.uiState.value.control.isHeaterRunning)

        viewModel.toggleHeater()
        assertEquals(
            listOf(HeaterCommand.START_HEATER, HeaterCommand.STOP),
            gateway.sentCommands,
        )
        assertTrue(viewModel.uiState.value.control.isHeaterRunning)

        gateway.emitCommandReceived()
        gateway.emitStage(stage = "ready", temperatureC = -5, voltageDecivolts = 121)
        assertFalse(viewModel.uiState.value.control.isHeaterRunning)
    }

    @Test
    fun internetFailure_doesNotFallbackToSmsForHeaterCommand() {
        val gateway = FakeAdversGateway()
        val transport = FakeSmsTransport()
        val viewModel = BinarControlViewModel(
            adversGateway = gateway,
            smsTransport = transport,
            commandScheduler = FakeCommandScheduler(),
        )
        viewModel.onInternetAvailabilityChanged(false)

        viewModel.startHeater()

        val control = viewModel.uiState.value.control
        assertTrue(gateway.sentCommands.isEmpty())
        assertTrue(transport.sent.isEmpty())
        assertFalse(control.isSmsDeliveryPending)
        assertFalse(control.isHeaterRunning)
        assertFalse(control.interactionLog.any { it.channel == InteractionChannel.SMS })
    }

    @Test
    fun connectionLoss_doesNotFallbackToSmsForHeaterCommand() {
        val gateway = FakeAdversGateway()
        val viewModel = connectedViewModel(gateway)
        gateway.emitDisconnected()
        viewModel.startHeater()

        val control = viewModel.uiState.value.control
        assertTrue(gateway.sentCommands.isEmpty())
        assertEquals(CommunicationChannel.OFFLINE, control.communicationChannel)
        assertFalse(control.isHeaterRunning)
        assertFalse(control.interactionLog.any { it.channel == InteractionChannel.SMS })
    }

    @Test
    fun smsEconomy_allowsExplicitManualStatusRequestViaRealTransport() {
        val transport = FakeSmsTransport()
        val scheduler = FakeCommandScheduler()
        val viewModel = BinarControlViewModel(
            smsTransport = transport,
            commandScheduler = scheduler,
        )
        viewModel.updateModemPhone("+7 999 123-45-67")
        viewModel.setSmsEconomyEnabled(true)

        viewModel.requestStatusBySms()

        assertEquals("*4#", transport.sent.single().commands.single())
        assertEquals("Запрос статуса по SMS", viewModel.uiState.value.control.interactionLog.first().title)
        assertTrue(viewModel.uiState.value.control.isSmsDeliveryPending)
        val dispatchId = transport.sent.single().dispatchId
        transport.emitSent(dispatchId)
        transport.emitDelivered(dispatchId)
        assertFalse(viewModel.uiState.value.control.isSmsDeliveryPending)
        assertTrue(viewModel.uiState.value.control.interactionLog.any { it.status == "SMS доставлено" })

        viewModel.onIncomingSmsReceived(
            "+79991234567",
            "Режим: Остановлен\nU= 12,4V\nT= 54C\nРаботает 00:20",
        )

        val state = viewModel.uiState.value
        assertEquals(1, state.settings.incomingSmsCount)
        assertEquals(54, state.control.temperatureC)
        assertEquals(12.4f, state.control.batteryVoltage ?: 0f, 0.001f)
        assertEquals("только что · SMS", state.control.lastUpdate)
    }

    @Test
    fun offlineStatus_canBeRestoredByManualSmsFromModemPhone() {
        val transport = FakeSmsTransport()
        val viewModel = BinarControlViewModel(
            smsTransport = transport,
            commandScheduler = FakeCommandScheduler(),
        )
        viewModel.updateModemPhone("+7 999 123-45-67")
        viewModel.onConnectionLost()
        assertEquals(CommunicationChannel.OFFLINE, viewModel.uiState.value.control.communicationChannel)
        assertFalse(viewModel.uiState.value.control.isConnected)

        viewModel.requestStatusBySms()
        assertEquals("*4#", transport.sent.single().commands.single())
        transport.emitIncoming(
            "+79991234567",
            "Режим: Остановлен\nU= 12,4V\nT= -2C\nРаботает 00:20",
        )

        val control = viewModel.uiState.value.control
        assertEquals(CommunicationChannel.SMS, control.communicationChannel)
        assertTrue(control.isConnected)
        assertTrue(control.hasLiveState)
        assertEquals(-2, control.temperatureC)
        assertEquals("Остановлен", control.mode)
    }

    @Test
    fun incomingSms_ignoresUnknownSenderAndNeverStoresRawBody() {
        val viewModel = BinarControlViewModel()
        viewModel.updateModemPhone("+7 999 123-45-67")

        viewModel.onIncomingSmsReceived(
            "+79990000000",
            "Режим: Работает\nT= 80C",
        )
        assertEquals(0, viewModel.uiState.value.settings.incomingSmsCount)
        assertFalse(viewModel.uiState.value.control.interactionLog.first().body.contains("+7999"))

        val raw = "Режим: Остановлен\nU= 12,4V\nT= -2C\nРаботает 00:20\nНеиспр. 17\nЛишняя строка"
        viewModel.onIncomingSmsReceived("+79991234567", raw)

        val state = viewModel.uiState.value
        assertEquals(1, state.settings.incomingSmsCount)
        assertEquals(-2, state.control.temperatureC)
        assertEquals(12.4f, state.control.batteryVoltage ?: 0f, 0.001f)
        assertEquals("Остановлен", state.control.mode)
        assertEquals("00:20", state.control.runTime)
        assertTrue(state.control.error?.contains("Неиспр. 17") == true)
        val logText = state.control.interactionLog.joinToString(" ") { "${it.title} ${it.body} ${it.status}" }
        assertFalse(logText.contains(raw))
        assertFalse(logText.contains("Лишняя строка"))
        assertFalse(logText.contains("+79991234567"))
        assertEquals("Получено по SMS", state.control.interactionLog.first().status)
        assertFalse(state.control.interactionLog.first().isDemo)
    }

    @Test
    fun incomingSms_unknownPayloadDoesNotCreateLiveStateOrPersistUntrustedText() {
        val directory = Files.createTempDirectory("binar-incoming-sms").toFile()
        try {
            val logStore = FileDiagnosticLogStore(directory)
            val viewModel = BinarControlViewModel(diagnosticLogStore = logStore)
            viewModel.updateModemPhone("+7 999 123-45-67")
            val raw = "Режим: Нагрев private-token +79991234567\n" +
                "T= private-temperature\n" +
                "Работает 0:20 private-payload\n" +
                "Неиспр. private-fault +79991234567"

            viewModel.onIncomingSmsReceived("+79991234567", raw)

            val control = viewModel.uiState.value.control
            assertFalse(control.isConnected)
            assertFalse(control.hasLiveState)
            assertEquals(CommunicationChannel.OFFLINE, control.communicationChannel)
            assertEquals("Нет данных", control.mode)
            assertNull(control.temperatureC)
            assertEquals(1, viewModel.uiState.value.settings.incomingSmsCount)
            assertTrue(
                viewModel.uiState.value.demoMessage?.contains(raw.take(100)) == true,
            )
            assertTrue(
                viewModel.uiState.value.demoMessage
                    ?.startsWith("Нераспознанный ответ модема:") == true,
            )

            val persisted = logStore.loadRecent().single().body
            assertEquals("Получено сообщение от модема (нераспознанный формат)", persisted)
            assertFalse(persisted.contains("private"))
            assertFalse(persisted.contains("+79991234567"))
        } finally {
            directory.deleteRecursively()
        }
    }

    @Test
    fun incomingSms_unknownResponsePreviewIsSanitizedAndTruncated() {
        val notifier = RecordingUnrecognizedSmsNotifier()
        val viewModel = BinarControlViewModel(unrecognizedSmsNotifier = notifier)
        viewModel.updateModemPhone("+7 999 123-45-67")
        val raw = "unknown\u0000".repeat(100)

        viewModel.onIncomingSmsReceived("+79991234567", raw)

        val preview = viewModel.uiState.value.demoMessage.orEmpty()
        assertTrue(preview.startsWith("Нераспознанный ответ модема:\n"))
        assertTrue(preview.contains("unknown"))
        assertFalse(preview.contains('\u0000'))
        assertTrue(preview.endsWith("… текст обрезан"))
        assertEquals(listOf(preview), notifier.previews)
        assertEquals(
            "Получено сообщение от модема (нераспознанный формат)",
            viewModel.uiState.value.control.interactionLog.first().body,
        )
    }

    @Test
    fun incomingSms_notifiesOnlyForUnknownMessagesFromConfiguredModem() {
        val notifier = RecordingUnrecognizedSmsNotifier()
        val viewModel = BinarControlViewModel(unrecognizedSmsNotifier = notifier)
        viewModel.updateModemPhone("+7 999 123-45-67")

        viewModel.onIncomingSmsReceived("+79991234567", "Режим: Остановлен\nT= 20C")
        viewModel.onIncomingSmsReceived("+79990000000", "unknown from another sender")

        assertTrue(notifier.previews.isEmpty())

        viewModel.onIncomingSmsReceived("+79991234567", "unknown from configured modem")

        assertEquals(1, notifier.previews.size)
        assertTrue(notifier.previews.single().contains("unknown from configured modem"))
    }

    @Test
    fun incomingSms_persistsOnlyWhitelistedStatusSummary() {
        val directory = Files.createTempDirectory("binar-incoming-sms-summary").toFile()
        try {
            val logStore = FileDiagnosticLogStore(directory)
            val viewModel = BinarControlViewModel(diagnosticLogStore = logStore)
            viewModel.updateModemPhone("+7 999 123-45-67")

            viewModel.onIncomingSmsReceived(
                "+79991234567",
                "Режим: Нагрев private-token +79991234567\n" +
                    "T= 80C\n" +
                    "Работает 0:20 private-payload\n" +
                    "Неиспр. private-fault +79991234567",
            )

            val persisted = logStore.loadRecent().single().body
            assertEquals("T=80°C", persisted)
            assertFalse(persisted.contains("private"))
            assertFalse(persisted.contains("+79991234567"))
        } finally {
            directory.deleteRecursively()
        }
    }

    @Test
    fun incomingSms_acceptsConfiguredNumberInNationalFormatAndRejectsOtherSenders() {
        val viewModel = BinarControlViewModel()
        viewModel.updateModemPhone("+7 999 123-45-67")

        viewModel.onIncomingSmsReceived(
            "8 (999) 123-45-67",
            "Режим: Остановлен\nT= 42C",
        )

        var state = viewModel.uiState.value
        assertEquals(1, state.settings.incomingSmsCount)
        assertEquals(42, state.control.temperatureC)
        assertEquals("Остановлен", state.control.mode)

        val rejectedBody = "Режим: Работает\nT= 99C\nprivate-sender-payload"
        viewModel.onIncomingSmsReceived("+7 999 000-00-00", rejectedBody)

        state = viewModel.uiState.value
        assertEquals(1, state.settings.incomingSmsCount)
        assertEquals(42, state.control.temperatureC)
        assertEquals("Остановлен", state.control.mode)
        val logText = state.control.interactionLog.joinToString(" ") {
            "${it.title} ${it.body} ${it.status}"
        }
        assertFalse(logText.contains(rejectedBody))
        assertFalse(logText.contains("+7 999 000-00-00"))
        assertTrue(state.control.interactionLog.any {
            it.status == "Отклонено · номер отправителя не совпадает с модемом"
        })
    }

    @Test
    fun incomingSms_isRejectedWhenNoModemPhoneIsConfigured() {
        val viewModel = BinarControlViewModel()

        viewModel.onIncomingSmsReceived("+79991234567", "Режим: Работает\nT= 80C")

        assertEquals(0, viewModel.uiState.value.settings.incomingSmsCount)
        assertNull(viewModel.uiState.value.control.temperatureC)
        assertFalse(viewModel.uiState.value.control.isHeaterRunning)
    }

    @Test
    fun incomingSettingsSms_updatesBoilerSettingsAndRoute() {
        val viewModel = BinarControlViewModel()
        viewModel.updateModemPhone("+7 999 123-45-67")

        viewModel.onIncomingSmsReceived(
            "+79991234567",
            "Тж=85C\nДогр:Р, Тж=72C\nРеле:Вкл, Твкл=40C\nПомпа:РС=П\nСигн:Вкл.",
        )

        var state = viewModel.uiState.value
        assertEquals(85, state.settings.boilerTargetTemperature)
        assertEquals(85, state.settings.installedBoilerTargetTemperature)
        assertEquals(ReheaterMode.MANUAL, state.settings.reheaterMode)
        assertEquals(72, state.settings.reheaterThreshold)
        assertEquals(85, state.control.selectedTemperature)
        assertFalse(state.control.isStartViaSms)
        assertTrue(state.control.isConnected)
        assertFalse(state.control.hasLiveState)

        viewModel.selectTemperature(65)
        assertTrue(viewModel.uiState.value.control.isStartViaSms)
        viewModel.selectTemperature(85)
        assertFalse(viewModel.uiState.value.control.isStartViaSms)
        viewModel.selectDuration(20)
        assertFalse(viewModel.uiState.value.control.isStartViaSms)

        viewModel.onIncomingSmsReceived(
            "+79991234567",
            "Тж=88C\nДогр:Отк, Тж=88C\nРеле:Отк, Твкл=40C",
        )
        state = viewModel.uiState.value
        assertEquals(88, state.settings.installedBoilerTargetTemperature)
        assertEquals(ReheaterMode.OFF, state.settings.reheaterMode)
        assertEquals(2, state.settings.incomingSmsCount)
    }

    @Test
    fun communicationSettings_areSanitizedPersistedAndRestored() {
        val store = InMemoryCommunicationSettingsStore()
        val viewModel = BinarControlViewModel(communicationStore = store)
        viewModel.updateModemPhone("+7 999 123-45-67")

        viewModel.setShowRecirculationButton(false)
        viewModel.setSmsEconomyEnabled(true)
        viewModel.updateRemainingSms(" 12 SMS ")
        repeat(2) {
            viewModel.onIncomingSmsReceived(
                "+79991234567",
                "Режим: Остановлен\nU= 12,4V\nT= 5C",
            )
        }

        val restored = BinarControlViewModel(communicationStore = store)
        val settings = restored.uiState.value.settings
        assertEquals("+7 999 123-45-67", settings.modemPhone)
        assertFalse(settings.showRecirculationButton)
        assertTrue(settings.smsEconomyEnabled)
        assertEquals("12", settings.remainingSms)
        assertEquals(2, settings.incomingSmsCount)
    }

    @Test
    fun smsPackageAndResetDay_areSanitizedPersistedAndRestored() {
        val store = InMemoryCommunicationSettingsStore()
        val viewModel = BinarControlViewModel(communicationStore = store)

        viewModel.updateSmsPackageSize(" 300 SMS ")
        viewModel.updateSmsResetDay("5th")
        var settings = viewModel.uiState.value.settings
        assertEquals("300", settings.smsPackageSize)
        assertEquals("5", settings.smsResetDay)

        viewModel.updateSmsResetDay("99")
        assertEquals("31", viewModel.uiState.value.settings.smsResetDay)

        val restored = BinarControlViewModel(communicationStore = store)
        settings = restored.uiState.value.settings
        assertEquals("300", settings.smsPackageSize)
        assertEquals("31", settings.smsResetDay)
    }

    @Test
    fun checkConnection_validatesCredentialsAndConnectsWebSocket() {
        val credentialsStore = InMemoryDeviceCredentialsStore().apply {
            save(DeviceCredentials(deviceId = "12345", sessionToken = "test-session-token"))
        }
        val gateway = FakeAdversGateway()
        val viewModel = BinarControlViewModel(
            credentialsStore = credentialsStore,
            adversGateway = gateway,
            commandScheduler = FakeCommandScheduler(),
        )

        viewModel.checkConnectionBySms()

        assertEquals("12345", gateway.validatedDeviceId)
        assertEquals("test-session-token", gateway.validatedSessionToken)
        assertEquals("12345", gateway.connectedDeviceId)
        assertEquals(1, gateway.settingsRequests)
        assertTrue(viewModel.uiState.value.control.isConnected)
        assertFalse(viewModel.uiState.value.control.hasLiveState)
        assertFalse(viewModel.uiState.value.control.canControl)

        gateway.emitStage(stage = "ready", temperatureC = -6, voltageDecivolts = 122)
        val control = viewModel.uiState.value.control
        assertTrue(control.hasLiveState)
        assertTrue(control.canControl)
        assertEquals("ready", control.heaterStage)
        assertEquals(-6, control.temperatureC)
        assertEquals(12.2f, control.batteryVoltage ?: 0f, 0.001f)
    }

    @Test
    fun staleHttpAndWebSocket502CallbacksAreLoggedWithoutChangingCurrentState() {
        val directory = Files.createTempDirectory("binar-stale-502").toFile()
        try {
            val credentialsStore = InMemoryDeviceCredentialsStore().apply {
                save(DeviceCredentials(deviceId = "12345", sessionToken = "test-session-token"))
            }
            val gateway = FakeAdversGateway()
            val logStore = FileDiagnosticLogStore(directory)
            val viewModel = BinarControlViewModel(
                credentialsStore = credentialsStore,
                adversGateway = gateway,
                diagnosticLogStore = logStore,
                commandScheduler = FakeCommandScheduler(),
            )
            viewModel.connectToDevice()
            val oldSocketListener = gateway.listeners.single()

            gateway.autoRespondValidation = false
            viewModel.connectToDevice()
            val stateBeforeStaleCallbacks =
                viewModel.uiState.value.control.copy(interactionLog = emptyList())
            gateway.validationCallbacks.first()(
                SessionValidationResult(
                    httpCode = 502,
                    isValid = false,
                    message = "Bad Gateway",
                ),
            )
            oldSocketListener(AdversGatewayEvent.Failure("WebSocket lost", httpCode = 502))
            viewModel.updateDeviceId("67890")
            gateway.settingsCallbacks.first()(
                SettingsFetchResult(
                    httpCode = 502,
                    isSuccess = false,
                    message = "Bad Gateway",
                ),
            )

            val control = viewModel.uiState.value.control
            assertEquals(stateBeforeStaleCallbacks, control.copy(interactionLog = emptyList()))
            assertTrue(
                control.interactionLog.any {
                    it.body == "HTTP 502" && it.status.contains("Устаревший ответ")
                },
            )
            assertTrue(
                control.interactionLog.any {
                    it.body == "HTTP 502" && it.status.contains("Устаревшая ошибка WebSocket")
                },
            )
            assertTrue(
                control.interactionLog.any {
                    it.title == "GET /api/settings/" && it.body == "HTTP 502" &&
                        it.status.contains("Устаревший ответ")
                },
            )
            val reloaded = FileDiagnosticLogStore(directory).loadRecent()
            assertTrue(reloaded.any { it.body == "HTTP 502" && it.status.contains("Устаревшая ошибка") })
        } finally {
            directory.deleteRecursively()
        }
    }

    @Test
    fun smsDeliveryStatusIsPersistedByUpdatingTheExistingEntry() {
        val directory = Files.createTempDirectory("binar-sms-status").toFile()
        try {
            val logStore = FileDiagnosticLogStore(directory)
            val transport = FakeSmsTransport()
            val viewModel = BinarControlViewModel(
                diagnosticLogStore = logStore,
                smsTransport = transport,
                commandScheduler = FakeCommandScheduler(),
            )
            viewModel.requestStatusBySms()
            val dispatchId = transport.sent.single().dispatchId
            val originalId = viewModel.uiState.value.control.interactionLog.first().id
            transport.emitSent(dispatchId)
            transport.emitDelivered(dispatchId)

            val persisted = FileDiagnosticLogStore(directory).loadRecent()
            assertEquals(1, persisted.size)
            assertEquals(originalId, persisted.single().id)
            assertEquals("SMS доставлено", persisted.single().status)
        } finally {
            directory.deleteRecursively()
        }
    }

    @Test
    fun appResume_reconnectsLostWebSocketUsingSavedDeviceId() {
        val credentialsStore = InMemoryDeviceCredentialsStore().apply {
            save(DeviceCredentials(deviceId = "12345", sessionToken = "test-session-token"))
        }
        val gateway = FakeAdversGateway()
        val viewModel = BinarControlViewModel(
            credentialsStore = credentialsStore,
            adversGateway = gateway,
            commandScheduler = FakeCommandScheduler(),
        )

        viewModel.onAppResumed()

        assertEquals(1, gateway.validationAttempts)
        assertEquals(1, gateway.connectAttempts)
        assertEquals("12345", gateway.validatedDeviceId)
        assertEquals("test-session-token", gateway.validatedSessionToken)
        assertEquals(CommunicationChannel.INTERNET, viewModel.uiState.value.control.communicationChannel)
        assertTrue(viewModel.uiState.value.control.isConnected)

        gateway.emitDisconnected()
        assertFalse(viewModel.uiState.value.control.isConnected)
        assertEquals(CommunicationChannel.OFFLINE, viewModel.uiState.value.control.communicationChannel)

        viewModel.onAppResumed()

        assertEquals(2, gateway.validationAttempts)
        assertEquals(2, gateway.connectAttempts)
        assertEquals("12345", gateway.connectedDeviceId)
        assertTrue(viewModel.uiState.value.control.isConnected)
        assertFalse(viewModel.uiState.value.control.isConnecting)
    }

    @Test
    fun appResume_retriesConnectionAfterFailedValidation() {
        val credentialsStore = InMemoryDeviceCredentialsStore().apply {
            save(DeviceCredentials(deviceId = "12345", sessionToken = "test-session-token"))
        }
        val gateway = FakeAdversGateway().apply {
            validationResult = SessionValidationResult(
                httpCode = 401,
                isValid = false,
                message = "Токен отклонён сервером (HTTP 401)",
            )
        }
        val viewModel = BinarControlViewModel(
            credentialsStore = credentialsStore,
            adversGateway = gateway,
            commandScheduler = FakeCommandScheduler(),
        )

        viewModel.onAppResumed()
        assertFalse(viewModel.uiState.value.control.isConnected)
        assertEquals(1, gateway.validationAttempts)
        assertEquals(0, gateway.connectAttempts)

        gateway.validationResult = SessionValidationResult(
            httpCode = 200,
            isValid = true,
            message = "REST-проверка успешна",
        )
        viewModel.onAppResumed()

        assertEquals(2, gateway.validationAttempts)
        assertEquals(1, gateway.connectAttempts)
        assertTrue(viewModel.uiState.value.control.isConnected)
    }

    @Test
    fun appResume_doesNotReconnectWhenWebSocketIsAlreadyActive() {
        val gateway = FakeAdversGateway()
        val viewModel = connectedViewModel(gateway)
        assertEquals(1, gateway.validationAttempts)
        assertEquals(1, gateway.connectAttempts)

        viewModel.onAppResumed()

        assertEquals(1, gateway.validationAttempts)
        assertEquals(1, gateway.connectAttempts)
        assertTrue(viewModel.uiState.value.control.isConnected)
    }

    @Test
    fun appResume_doesNotTreatSmsChannelAsActiveWebSocket() {
        val gateway = FakeAdversGateway()
        val viewModel = connectedViewModel(gateway)
        gateway.emitDisconnected()
        viewModel.onIncomingSmsReceived("+79000000000", "Режим: Остановлен\nT= 10C")
        assertEquals(CommunicationChannel.SMS, viewModel.uiState.value.control.communicationChannel)

        viewModel.onAppResumed()

        assertEquals(2, gateway.validationAttempts)
        assertEquals(2, gateway.connectAttempts)
    }

    @Test
    fun appResume_doesNothingWithoutSavedDeviceId() {
        val gateway = FakeAdversGateway()
        val viewModel = BinarControlViewModel(
            adversGateway = gateway,
            commandScheduler = FakeCommandScheduler(),
        )

        viewModel.onAppResumed()

        assertEquals(0, gateway.validationAttempts)
        assertEquals(0, gateway.connectAttempts)
        val control = viewModel.uiState.value.control
        assertNull(control.error)
        assertTrue(control.interactionLog.isEmpty())
        assertEquals(CommunicationChannel.OFFLINE, control.communicationChannel)
    }

    @Test
    fun serverLastActivity_isDisplayedWithoutFractionalSeconds() {
        val gateway = FakeAdversGateway()
        val viewModel = connectedViewModel(gateway)

        gateway.emitStage(
            stage = "ready",
            lastActivity = "2026-12-22 13:41:21.987654",
        )

        assertEquals("2026-12-22 13:41:21", viewModel.uiState.value.control.lastUpdate)
    }

    @Test
    fun checkConnection_persistsRefreshedSessionTokenWithoutExposingItInLog() {
        val credentialsStore = InMemoryDeviceCredentialsStore().apply {
            save(DeviceCredentials(deviceId = "12345", sessionToken = "expired-session-token"))
        }
        val gateway = FakeAdversGateway().apply {
            validationResult = SessionValidationResult(
                httpCode = 200,
                isValid = true,
                message = "Session-токен обновлён, REST-проверка успешна",
                refreshedSessionToken = "fresh-session-token",
            )
        }
        val logStore = InMemoryDiagnosticLogStore()
        val viewModel = BinarControlViewModel(
            credentialsStore = credentialsStore,
            adversGateway = gateway,
            diagnosticLogStore = logStore,
            commandScheduler = FakeCommandScheduler(),
        )

        viewModel.checkConnectionBySms()

        assertEquals("fresh-session-token", credentialsStore.load().sessionToken)
        assertEquals("fresh-session-token", viewModel.uiState.value.settings.sessionToken)
        assertEquals("12345", gateway.connectedDeviceId)
        val logText = logStore.loadRecent().joinToString(" ") { "${it.title} ${it.body} ${it.status}" }
        assertFalse(logText.contains("fresh-session-token"))
        assertFalse(logText.contains("expired-session-token"))
    }

    @Test
    fun timersTab_canBeSelectedWithoutSchedulingARealAlarm() {
        val viewModel = BinarControlViewModel()

        viewModel.selectTab(AppTab.TIMERS)
        viewModel.setScheduleEnabled(false)

        assertEquals(AppTab.TIMERS, viewModel.uiState.value.selectedTab)
        assertFalse(viewModel.uiState.value.settings.scheduleEnabled)
        assertNull(viewModel.uiState.value.demoMessage)
    }
}

private class RecordingUnrecognizedSmsNotifier : UnrecognizedSmsNotifier {
    val previews = mutableListOf<String>()

    override fun show(preview: String) {
        previews += preview
    }
}

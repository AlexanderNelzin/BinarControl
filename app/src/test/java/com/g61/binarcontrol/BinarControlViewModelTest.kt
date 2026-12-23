package com.g61.binarcontrol

import com.g61.binarcontrol.data.InMemoryCommunicationSettingsStore
import com.g61.binarcontrol.data.DeviceCredentials
import com.g61.binarcontrol.data.InMemoryDeviceCredentialsStore
import com.g61.binarcontrol.data.network.AdversGateway
import com.g61.binarcontrol.data.network.AdversGatewayEvent
import com.g61.binarcontrol.data.network.AdversServerMessage
import com.g61.binarcontrol.data.network.HeaterCommand
import com.g61.binarcontrol.data.network.SessionValidationResult
import com.g61.binarcontrol.data.logging.InMemoryDiagnosticLogStore
import com.g61.binarcontrol.ui.BinarControlViewModel
import com.g61.binarcontrol.ui.state.AppTab
import com.g61.binarcontrol.ui.state.CommunicationChannel
import com.g61.binarcontrol.ui.state.InteractionChannel
import com.g61.binarcontrol.ui.state.ReheaterMode
import com.g61.binarcontrol.ui.state.WeekDay
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class BinarControlViewModelTest {
    @Test
    fun startHeater_sendsWebSocketCommandAndWaitsForServerStage() {
        val gateway = FakeAdversGateway()
        val viewModel = connectedViewModel(gateway)

        viewModel.selectTemperature(65)
        viewModel.selectDuration(30)
        viewModel.startHeater()

        assertEquals(listOf(HeaterCommand.START_HEATER), gateway.sentCommands)
        assertFalse(viewModel.uiState.value.control.isHeaterRunning)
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
        gateway.emitStage("ready")

        val state = viewModel.uiState.value.control
        assertFalse(state.isHeaterRunning)
        assertEquals("Остановлен", state.mode)
        assertEquals("ready", state.heaterStage)
    }

    @Test
    fun voiceCalls_buildStartAndStopDtmfProtocols() {
        val viewModel = BinarControlViewModel()
        viewModel.updateModemPhone("+7 999 123-45-67")

        viewModel.startHeaterByCall()

        var state = viewModel.uiState.value
        var call = state.control.interactionLog.first()
        assertFalse(state.control.isHeaterRunning)
        assertEquals(InteractionChannel.CALL, call.channel)
        assertEquals("Запуск котла", call.title)
        assertEquals("+79991234567,,1", call.body)
        assertEquals("Демо · звонок не выполнен", call.status)

        viewModel.stopHeaterByCall()

        state = viewModel.uiState.value
        call = state.control.interactionLog.first()
        assertFalse(state.control.isHeaterRunning)
        assertEquals(InteractionChannel.CALL, call.channel)
        assertEquals("Остановка котла", call.title)
        assertEquals("+79991234567,,0", call.body)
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
    fun writeBoilerSettings_updatesLocalDemoMemoryAndReheaterCommand() {
        val viewModel = BinarControlViewModel()
        viewModel.updateBoilerTargetTemperature(80)
        viewModel.selectReheaterMode(ReheaterMode.AUTO)
        viewModel.updateReheaterThreshold(72)

        viewModel.writeBoilerSettings()

        val state = viewModel.uiState.value
        assertEquals(80, state.settings.boilerMemoryTemperature)
        assertEquals("*7.W2N72#", state.control.interactionLog[0].title)
        assertEquals("*7.t80#", state.control.interactionLog[1].title)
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
        val viewModel = BinarControlViewModel(adversGateway = gateway)
        viewModel.onInternetAvailabilityChanged(false)

        viewModel.startHeater()

        val control = viewModel.uiState.value.control
        assertTrue(gateway.sentCommands.isEmpty())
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
    fun smsEconomy_allowsExplicitManualStatusRequest() {
        val viewModel = BinarControlViewModel()
        viewModel.setSmsEconomyEnabled(true)

        viewModel.requestStatusBySms()

        assertEquals("*4#", viewModel.uiState.value.control.interactionLog.first().title)
        assertTrue(viewModel.uiState.value.control.isSmsDeliveryPending)
        viewModel.onSmsDeliveryResult(true)

        assertEquals(1, viewModel.uiState.value.settings.incomingSmsCount)
        assertEquals("только что · демо", viewModel.uiState.value.control.lastUpdate)
    }

    @Test
    fun offlineStatus_canBeRestoredByManualSms() {
        val viewModel = BinarControlViewModel()
        viewModel.onConnectionLost()

        assertEquals(CommunicationChannel.OFFLINE, viewModel.uiState.value.control.communicationChannel)
        assertFalse(viewModel.uiState.value.control.isConnected)

        viewModel.requestStatusBySms()
        viewModel.onSmsDeliveryResult(true)

        val control = viewModel.uiState.value.control
        assertEquals(CommunicationChannel.SMS, control.communicationChannel)
        assertTrue(control.isConnected)
        assertFalse(control.isSmsDeliveryPending)
    }

    @Test
    fun communicationSettings_areSanitizedPersistedAndRestored() {
        val store = InMemoryCommunicationSettingsStore()
        val viewModel = BinarControlViewModel(communicationStore = store)

        viewModel.setShowRecirculationButton(false)
        viewModel.setSmsEconomyEnabled(true)
        viewModel.updateRemainingSms(" 12 SMS ")
        viewModel.onIncomingSmsReceived()
        viewModel.onIncomingSmsReceived()

        val restored = BinarControlViewModel(communicationStore = store)
        val settings = restored.uiState.value.settings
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
        )

        viewModel.checkConnectionBySms()

        assertEquals("12345", gateway.validatedDeviceId)
        assertEquals("test-session-token", gateway.validatedSessionToken)
        assertEquals("12345", gateway.connectedDeviceId)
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

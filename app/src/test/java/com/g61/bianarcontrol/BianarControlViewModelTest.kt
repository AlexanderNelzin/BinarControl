package com.g61.bianarcontrol

import com.g61.bianarcontrol.data.InMemoryCommunicationSettingsStore
import com.g61.bianarcontrol.data.InMemoryDeviceCredentialsStore
import com.g61.bianarcontrol.ui.BianarControlViewModel
import com.g61.bianarcontrol.ui.state.AppTab
import com.g61.bianarcontrol.ui.state.CommunicationChannel
import com.g61.bianarcontrol.ui.state.InteractionChannel
import com.g61.bianarcontrol.ui.state.ReheaterMode
import com.g61.bianarcontrol.ui.state.WeekDay
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class BianarControlViewModelTest {
    @Test
    fun startHeater_buildsPresetCommandsAndMarksThemAsDemo() {
        val viewModel = BianarControlViewModel()

        viewModel.selectTemperature(65)
        viewModel.selectDuration(30)
        viewModel.startHeater()

        val state = viewModel.uiState.value
        assertTrue(state.control.isHeaterRunning)
        assertEquals("Нагрев", state.control.mode)
        assertEquals("*1.T30#", state.control.interactionLog[0].title)
        assertEquals("*7.t65#", state.control.interactionLog[1].title)
        assertEquals(InteractionChannel.HTTP, state.control.interactionLog[0].channel)
        assertEquals("Демо · интернет, не отправлено", state.control.interactionLog[0].status)
    }

    @Test
    fun stopHeater_restoresStoppedState() {
        val viewModel = BianarControlViewModel()
        viewModel.startHeater()

        viewModel.stopHeater()

        val state = viewModel.uiState.value
        assertFalse(state.control.isHeaterRunning)
        assertEquals("Остановлен", state.control.mode)
        assertEquals("*3#", state.control.interactionLog.first().title)
    }

    @Test
    fun voiceCalls_buildStartAndStopDtmfProtocols() {
        val viewModel = BianarControlViewModel()
        viewModel.updateModemPhone("+7 999 123-45-67")

        viewModel.startHeaterByCall()

        var state = viewModel.uiState.value
        var call = state.control.interactionLog.first()
        assertTrue(state.control.isHeaterRunning)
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
        val viewModel = BianarControlViewModel()

        viewModel.selectSim(2)

        val state = viewModel.uiState.value
        assertEquals(2, state.control.selectedSim)
        assertEquals(2, state.settings.selectedSim)
    }

    @Test
    fun writeBoilerSettings_updatesLocalDemoMemoryAndReheaterCommand() {
        val viewModel = BianarControlViewModel()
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
        val viewModel = BianarControlViewModel(store)
        assertEquals("", viewModel.uiState.value.settings.deviceId)
        assertEquals("", viewModel.uiState.value.settings.sessionToken)

        viewModel.updateDeviceId(" id 12-34 ")
        viewModel.updateSessionToken(" \"token-abc\" ")

        val state = viewModel.uiState.value
        assertEquals("1234", state.settings.deviceId)
        assertEquals("token-abc", state.settings.sessionToken)

        val restored = BianarControlViewModel(store)
        assertEquals("1234", restored.uiState.value.settings.deviceId)
        assertEquals("token-abc", restored.uiState.value.settings.sessionToken)
    }

    @Test
    fun scheduleAndNavigation_changeOnlyUiState() {
        val viewModel = BianarControlViewModel()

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
    fun heaterToggle_startsAndStopsFromOneAction() {
        val viewModel = BianarControlViewModel()

        viewModel.toggleHeater()
        assertTrue(viewModel.uiState.value.control.isHeaterRunning)

        viewModel.toggleHeater()
        assertFalse(viewModel.uiState.value.control.isHeaterRunning)
    }

    @Test
    fun internetFailure_switchesToSmsAndDeliveredCommandIsApplied() {
        val viewModel = BianarControlViewModel()
        viewModel.onInternetAvailabilityChanged(false)

        viewModel.toggleHeater()

        var control = viewModel.uiState.value.control
        assertEquals(CommunicationChannel.SMS, control.communicationChannel)
        assertTrue(control.isSmsDeliveryPending)
        assertFalse(control.isHeaterRunning)

        viewModel.onSmsDeliveryResult(true)

        control = viewModel.uiState.value.control
        assertEquals(CommunicationChannel.SMS, control.communicationChannel)
        assertFalse(control.isSmsDeliveryPending)
        assertTrue(control.isHeaterRunning)
        assertEquals(1, viewModel.uiState.value.settings.incomingSmsCount)
    }

    @Test
    fun undeliveredSms_activatesCallFallbackWithoutApplyingCommand() {
        val viewModel = BianarControlViewModel()
        viewModel.onInternetAvailabilityChanged(false)
        viewModel.toggleHeater()

        viewModel.onSmsDeliveryResult(false)

        val control = viewModel.uiState.value.control
        assertEquals(CommunicationChannel.CALL, control.communicationChannel)
        assertFalse(control.isSmsDeliveryPending)
        assertFalse(control.isHeaterRunning)
        assertTrue(control.error.orEmpty().contains("режим звонка"))
    }

    @Test
    fun smsEconomy_skipsResponseButAllowsManualStatusUpdate() {
        val viewModel = BianarControlViewModel()
        viewModel.setSmsEconomyEnabled(true)
        viewModel.onInternetAvailabilityChanged(false)
        viewModel.toggleHeater()
        viewModel.onSmsDeliveryResult(true)

        assertEquals(0, viewModel.uiState.value.settings.incomingSmsCount)
        assertEquals("12:42 · демо", viewModel.uiState.value.control.lastUpdate)

        viewModel.requestStatusBySms()
        viewModel.onSmsDeliveryResult(true)

        assertEquals(1, viewModel.uiState.value.settings.incomingSmsCount)
        assertEquals("только что · демо", viewModel.uiState.value.control.lastUpdate)
    }

    @Test
    fun offlineStatus_canBeRestoredByManualSms() {
        val viewModel = BianarControlViewModel()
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
        val viewModel = BianarControlViewModel(communicationStore = store)

        viewModel.setShowRecirculationButton(false)
        viewModel.setSmsEconomyEnabled(true)
        viewModel.updateRemainingSms(" 12 SMS ")
        viewModel.onIncomingSmsReceived()
        viewModel.onIncomingSmsReceived()

        val restored = BianarControlViewModel(communicationStore = store)
        val settings = restored.uiState.value.settings
        assertFalse(settings.showRecirculationButton)
        assertTrue(settings.smsEconomyEnabled)
        assertEquals("12", settings.remainingSms)
        assertEquals(2, settings.incomingSmsCount)
    }

    @Test
    fun smsPackageAndResetDay_areSanitizedPersistedAndRestored() {
        val store = InMemoryCommunicationSettingsStore()
        val viewModel = BianarControlViewModel(communicationStore = store)

        viewModel.updateSmsPackageSize(" 300 SMS ")
        viewModel.updateSmsResetDay("5th")
        var settings = viewModel.uiState.value.settings
        assertEquals("300", settings.smsPackageSize)
        assertEquals("5", settings.smsResetDay)

        viewModel.updateSmsResetDay("99")
        assertEquals("31", viewModel.uiState.value.settings.smsResetDay)

        val restored = BianarControlViewModel(communicationStore = store)
        settings = restored.uiState.value.settings
        assertEquals("300", settings.smsPackageSize)
        assertEquals("31", settings.smsResetDay)
    }

    @Test
    fun checkConnectionBySms_requestsManualStatusWithFourHash() {
        val viewModel = BianarControlViewModel()

        viewModel.checkConnectionBySms()

        val control = viewModel.uiState.value.control
        assertEquals("*4#", control.interactionLog.first().title)
        assertEquals(InteractionChannel.SMS, control.interactionLog.first().channel)
        assertTrue(control.isSmsDeliveryPending)
    }

    @Test
    fun timersTab_canBeSelectedWithoutSchedulingARealAlarm() {
        val viewModel = BianarControlViewModel()

        viewModel.selectTab(AppTab.TIMERS)
        viewModel.setScheduleEnabled(false)

        assertEquals(AppTab.TIMERS, viewModel.uiState.value.selectedTab)
        assertFalse(viewModel.uiState.value.settings.scheduleEnabled)
        assertNull(viewModel.uiState.value.demoMessage)
    }
}

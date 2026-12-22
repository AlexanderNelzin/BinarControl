package com.g61.bianarcontrol

import com.g61.bianarcontrol.data.InMemoryDeviceCredentialsStore
import com.g61.bianarcontrol.ui.BianarControlViewModel
import com.g61.bianarcontrol.ui.state.AppTab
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
        assertEquals("Демо · не отправлено", state.control.interactionLog[0].status)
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
}

package com.g61.binarcontrol.ui.state

enum class AppTab {
    CONTROL,
    TIMERS,
    SETTINGS,
}

enum class InteractionChannel {
    SMS,
    CALL,
    HTTP,
    WEBSOCKET,
    SETTINGS,
}

enum class InteractionDirection {
    INCOMING,
    OUTGOING,
}

enum class CommunicationChannel(val label: String) {
    INTERNET("Интернет"),
    SMS("SMS"),
    CALL("Звонок"),
    OFFLINE("Нет связи"),
}

data class InteractionLogEntry(
    val id: Int,
    val channel: InteractionChannel,
    val direction: InteractionDirection,
    val title: String,
    val body: String,
    val time: String,
    val status: String,
    val isDemo: Boolean = false,
)

data class ControlUiState(
    val temperatureC: Int? = null,
    val batteryVoltage: Float? = null,
    val mode: String = "Нет данных",
    val runTime: String = "",
    val isHeaterRunning: Boolean = false,
    val lastUpdate: String = "Нет данных",
    val error: String? = null,
    val heaterStage: String? = null,
    val selectedDuration: Int = 20,
    val selectedTemperature: Int = 75,
    val selectedSim: Int = 1,
    val communicationChannel: CommunicationChannel = CommunicationChannel.OFFLINE,
    val internetAvailable: Boolean = true,
    val isConnected: Boolean = false,
    val isConnecting: Boolean = false,
    val hasLiveState: Boolean = false,
    val canControl: Boolean = false,
    val isCommandPending: Boolean = false,
    val isSmsDeliveryPending: Boolean = false,
    val isStartViaSms: Boolean = false,
    val recirculationRemainingSeconds: Long? = null,
    val interactionLog: List<InteractionLogEntry> = emptyList(),
)

enum class ReheaterMode(val label: String) {
    OFF("Откл"),
    AUTO("Авто"),
    MANUAL("Ручной"),
}

enum class WeekDay(val shortLabel: String, val fullLabel: String) {
    MONDAY("Пн", "Понедельник"),
    TUESDAY("Вт", "Вторник"),
    WEDNESDAY("Ср", "Среда"),
    THURSDAY("Чт", "Четверг"),
    FRIDAY("Пт", "Пятница"),
    SATURDAY("Сб", "Суббота"),
    SUNDAY("Вс", "Воскресенье"),
}

data class SettingsUiState(
    val deviceId: String = "",
    val sessionToken: String = "",
    val modemPhone: String = "+7 900 000-00-00",
    val selectedSim: Int = 1,
    val showRecirculationButton: Boolean = true,
    val smsEconomyEnabled: Boolean = false,
    val incomingSmsCount: Int = 0,
    val remainingSms: String = "",
    val smsPackageSize: String = "",
    val smsResetDay: String = "5",
    val boilerMemoryTemperature: Int = 85,
    val boilerTargetTemperature: Int = 75,
    val reheaterMode: ReheaterMode = ReheaterMode.AUTO,
    val reheaterThreshold: Int = 70,
    val installedBoilerWorkTimeMinutes: Int? = 20,
    val installedWorkTimeUnlimited: Boolean = false,
    val installedBoilerTargetTemperature: Int = 75,
    val scheduleEnabled: Boolean = true,
    val scheduleHour: Int = 7,
    val scheduleMinute: Int = 30,
    val scheduleDuration: Int = 20,
    val scheduleDays: Set<WeekDay> = setOf(
        WeekDay.MONDAY,
        WeekDay.TUESDAY,
        WeekDay.WEDNESDAY,
        WeekDay.THURSDAY,
        WeekDay.FRIDAY,
    ),
)

data class AppUiState(
    val selectedTab: AppTab = AppTab.CONTROL,
    val control: ControlUiState = ControlUiState(),
    val settings: SettingsUiState = SettingsUiState(),
    val demoMessage: String? = null,
    val smsPermissionRequestId: Long = 0,
)

package com.g61.bianarcontrol.ui.state

enum class AppTab {
    CONTROL,
    TIMERS,
    SETTINGS,
}

enum class InteractionChannel {
    SMS,
    CALL,
    HTTP,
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
)

data class ControlUiState(
    val temperatureC: Int = -2,
    val batteryVoltage: Float = 12.4f,
    val mode: String = "Остановлен",
    val runTime: String = "0:00",
    val isHeaterRunning: Boolean = false,
    val lastUpdate: String = "12:42 · демо",
    val error: String? = null,
    val selectedDuration: Int = 20,
    val selectedTemperature: Int = 75,
    val selectedSim: Int = 1,
    val communicationChannel: CommunicationChannel = CommunicationChannel.INTERNET,
    val internetAvailable: Boolean = true,
    val isConnected: Boolean = true,
    val isSmsDeliveryPending: Boolean = false,
    val interactionLog: List<InteractionLogEntry> = listOf(
        InteractionLogEntry(
            id = 3,
            channel = InteractionChannel.CALL,
            direction = InteractionDirection.OUTGOING,
            title = "Запуск котла",
            body = "+79000000000,,1",
            time = "12:43",
            status = "Демо · звонок не выполнен",
        ),
        InteractionLogEntry(
            id = 2,
            channel = InteractionChannel.SMS,
            direction = InteractionDirection.INCOMING,
            title = "Ответ модема",
            body = "Режим: Остановлен\nU= 12.4V · T= -2C",
            time = "12:42",
            status = "Получено",
        ),
        InteractionLogEntry(
            id = 1,
            channel = InteractionChannel.SMS,
            direction = InteractionDirection.OUTGOING,
            title = "*4#",
            body = "",
            time = "12:41",
            status = "Доставлено",
        ),
    ),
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
)

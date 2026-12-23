package com.g61.binarcontrol.ui

import android.Manifest
import android.content.pm.PackageManager
import android.os.Build
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.content.ContextCompat
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Call
import androidx.compose.material.icons.rounded.LinkOff
import androidx.compose.material.icons.rounded.Schedule
import androidx.compose.material.icons.rounded.Sms
import androidx.compose.material.icons.rounded.Settings
import androidx.compose.material.icons.rounded.SimCard
import androidx.compose.material.icons.rounded.Thermostat
import androidx.compose.material.icons.rounded.Wifi
import androidx.compose.foundation.BorderStroke
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Snackbar
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.compose.LifecycleEventEffect
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.g61.binarcontrol.data.SharedPreferencesCommunicationSettingsStore
import com.g61.binarcontrol.data.SharedPreferencesDeviceCredentialsStore
import com.g61.binarcontrol.data.logging.FileDiagnosticLogStore
import com.g61.binarcontrol.data.notification.AndroidUnrecognizedSmsNotifier
import com.g61.binarcontrol.data.network.OkHttpAdversGateway
import com.g61.binarcontrol.data.sms.AndroidSmsTransport
import com.g61.binarcontrol.data.timer.AndroidRecirculationForegroundServiceController
import com.g61.binarcontrol.ui.screens.control.ControlActions
import com.g61.binarcontrol.ui.screens.control.ControlScreen
import com.g61.binarcontrol.ui.screens.settings.SettingsActions
import com.g61.binarcontrol.ui.screens.settings.SettingsScreen
import com.g61.binarcontrol.ui.screens.timers.TimersScreen
import com.g61.binarcontrol.ui.components.LocalScheduleActions
import com.g61.binarcontrol.ui.state.AppTab
import com.g61.binarcontrol.ui.state.CommunicationChannel
import com.g61.binarcontrol.ui.state.ControlUiState
import com.g61.binarcontrol.ui.state.SettingsUiState
import com.g61.binarcontrol.ui.theme.BinarControlTheme
import com.g61.binarcontrol.ui.theme.BatteryGreen
import com.g61.binarcontrol.ui.theme.CardBackground
import com.g61.binarcontrol.ui.theme.CardBorder
import com.g61.binarcontrol.ui.theme.ErrorRed
import com.g61.binarcontrol.ui.theme.HeatingOrange
import com.g61.binarcontrol.ui.theme.HeatingOrangeSoft
import com.g61.binarcontrol.ui.theme.PumpBlue
import com.g61.binarcontrol.ui.theme.PumpBlueSoft
import com.g61.binarcontrol.ui.theme.TextPrimary
import com.g61.binarcontrol.ui.theme.TextSecondary
import com.g61.binarcontrol.ui.theme.WarningYellow

@Composable
fun BinarControlApp(viewModel: BinarControlViewModel = persistentViewModel()) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    val context = LocalContext.current
    val snackbarHostState = remember { SnackbarHostState() }
    var handledSmsPermissionRequest by remember { mutableLongStateOf(0L) }
    val smsPermissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestMultiplePermissions(),
    ) { permissions ->
        val granted = permissions[Manifest.permission.SEND_SMS] == true &&
            permissions[Manifest.permission.RECEIVE_SMS] == true
        viewModel.onSmsPermissionResult(granted)
    }
    val recirculationNotificationPermissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission(),
    ) {
        viewModel.startRecirculation()
    }
    val startRecirculation = {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU &&
            ContextCompat.checkSelfPermission(
                context,
                Manifest.permission.POST_NOTIFICATIONS,
            ) != PackageManager.PERMISSION_GRANTED
        ) {
            recirculationNotificationPermissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
        } else {
            viewModel.startRecirculation()
        }
    }

    LaunchedEffect(state.demoMessage) {
        state.demoMessage?.let { message ->
            snackbarHostState.showSnackbar(message)
            viewModel.consumeDemoMessage()
        }
    }

    LaunchedEffect(state.smsPermissionRequestId) {
        val requestId = state.smsPermissionRequestId
        if (requestId > 0L && requestId != handledSmsPermissionRequest) {
            handledSmsPermissionRequest = requestId
            smsPermissionLauncher.launch(
                arrayOf(
                    Manifest.permission.SEND_SMS,
                    Manifest.permission.RECEIVE_SMS,
                    Manifest.permission.READ_PHONE_STATE,
                ),
            )
        }
    }

    LifecycleEventEffect(Lifecycle.Event.ON_RESUME) {
        viewModel.onAppResumed()
    }
    LifecycleEventEffect(Lifecycle.Event.ON_STOP) {
        viewModel.onAppStopped()
    }

    BinarControlTheme {
        Scaffold(
            modifier = Modifier.fillMaxSize(),
            topBar = {
                BinarTopBar(
                    selectedTab = state.selectedTab,
                    selectedSim = state.settings.selectedSim,
                    isHeaterRunning = state.control.isHeaterRunning,
                    isConnected = state.control.isConnected,
                    smsEconomyEnabled = state.settings.smsEconomyEnabled,
                    remainingSms = state.settings.remainingSms,
                    communicationChannel = if (state.control.isStartViaSms) {
                        CommunicationChannel.SMS
                    } else {
                        state.control.communicationChannel
                    },
                    connectionStatus = when {
                        state.control.isConnecting -> "Адверс-4G · подключение…"
                        state.control.isConnected -> "Адверс-4G · подключено"
                        else -> "Адверс-4G · не подключено"
                    },
                    onCall = viewModel::toggleHeaterByCall,
                )
            },
            bottomBar = {
                BinarNavigationBar(
                    selectedTab = state.selectedTab,
                    onTabSelected = viewModel::selectTab,
                )
            },
            snackbarHost = {
                SnackbarHost(hostState = snackbarHostState) { data ->
                    Snackbar(
                        snackbarData = data,
                        containerColor = CardBackground,
                        contentColor = TextPrimary,
                        actionColor = HeatingOrange,
                    )
                }
            },
            containerColor = MaterialTheme.colorScheme.background,
        ) { innerPadding ->
            when (state.selectedTab) {
                AppTab.CONTROL -> ControlScreen(
                    state = state.control,
                    settings = state.settings,
                    actions = ControlActions(
                        onDurationSelected = viewModel::selectDuration,
                        onTemperatureSelected = viewModel::selectTemperature,
                        onHeaterToggle = viewModel::toggleHeater,
                        onStatus = viewModel::requestStatus,
                        onSmsStatus = viewModel::requestStatusBySms,
                        onRecirculation = startRecirculation,
                    ),
                    modifier = Modifier.padding(innerPadding),
                    showRecirculationButton = state.settings.showRecirculationButton,
                )

                AppTab.SETTINGS -> SettingsScreen(
                    state = state.settings,
                    actions = SettingsActions(
                        onDeviceIdChanged = viewModel::updateDeviceId,
                        onPhoneChanged = viewModel::updateModemPhone,
                        onSimSelected = viewModel::selectSim,
                        onShowRecirculationChanged = viewModel::setShowRecirculationButton,
                        onSmsEconomyChanged = viewModel::setSmsEconomyEnabled,
                        onRemainingSmsChanged = viewModel::updateRemainingSms,
                        onSmsPackageSizeChanged = viewModel::updateSmsPackageSize,
                        onSmsResetDayChanged = viewModel::updateSmsResetDay,
                        onBoilerTemperatureChanged = viewModel::updateBoilerTargetTemperature,
                        onReheaterModeSelected = viewModel::selectReheaterMode,
                        onReheaterThresholdChanged = viewModel::updateReheaterThreshold,
                        onWriteBoiler = viewModel::writeBoilerSettings,
                        onCheckConnection = viewModel::connectToDevice,
                    ),
                    modifier = Modifier.padding(innerPadding),
                )

                AppTab.TIMERS -> TimersScreen(
                    state = state.settings,
                    scheduleActions = LocalScheduleActions(
                        onEnabledChanged = viewModel::setScheduleEnabled,
                        onTimeChanged = viewModel::updateScheduleTime,
                        onDurationSelected = viewModel::selectScheduleDuration,
                        onDayToggled = viewModel::toggleScheduleDay,
                    ),
                    modifier = Modifier.padding(innerPadding),
                )
            }
        }
    }
}

@Composable
private fun persistentViewModel(): BinarControlViewModel {
    val context = LocalContext.current.applicationContext
    return viewModel(
        factory = viewModelFactory {
            initializer {
                BinarControlViewModel(
                    credentialsStore = SharedPreferencesDeviceCredentialsStore(context),
                    communicationStore = SharedPreferencesCommunicationSettingsStore(context),
                    adversGateway = OkHttpAdversGateway(),
                    diagnosticLogStore = FileDiagnosticLogStore.inAppPrivateStorage(context),
                    smsTransport = AndroidSmsTransport(context),
                    recirculationServiceController = AndroidRecirculationForegroundServiceController(context),
                    unrecognizedSmsNotifier = AndroidUnrecognizedSmsNotifier(context),
                )
            }
        },
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun BinarTopBar(
    selectedTab: AppTab,
    selectedSim: Int,
    isHeaterRunning: Boolean,
    isConnected: Boolean,
    smsEconomyEnabled: Boolean,
    remainingSms: String,
    communicationChannel: CommunicationChannel,
    connectionStatus: String,
    onCall: () -> Unit,
) {
    TopAppBar(
        title = {
            Column {
                Text(
                    text = if (selectedTab == AppTab.CONTROL) {
                        "Golf 8 • Бинар 5S"
                    } else if (selectedTab == AppTab.TIMERS) {
                        "Таймеры"
                    } else {
                        "Настройки"
                    },
                    style = MaterialTheme.typography.titleLarge,
                    color = TextPrimary,
                )
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Surface(
                        modifier = Modifier.size(8.dp),
                        shape = CircleShape,
                        color = if (isConnected) BatteryGreen
                        else TextSecondary,
                    ) {}
                    Text(
                        text = connectionStatus,
                        style = MaterialTheme.typography.bodySmall,
                        color = TextSecondary,
                        modifier = Modifier.padding(start = 4.dp),
                    )
                }
            }
        },
        actions = {
            if (selectedTab == AppTab.CONTROL) {
                Row(
                    modifier = Modifier.padding(end = 8.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                ) {
                    if (smsEconomyEnabled && remainingSms.isNotBlank()) {
                        Surface(
                            shape = CircleShape,
                            color = CardBackground,
                            modifier = Modifier.testTag("topbar_sms_balance_badge"),
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.Sms,
                                    contentDescription = null,
                                    tint = PumpBlue,
                                    modifier = Modifier.size(14.dp),
                                )
                                Spacer(modifier = Modifier.width(4.dp))
                                Text(
                                    text = "$remainingSms SMS",
                                    style = MaterialTheme.typography.labelSmall.copy(
                                        fontFamily = FontFamily.Monospace,
                                    ),
                                    color = TextSecondary,
                                )
                            }
                        }
                    }
                    val channelColor = when (communicationChannel) {
                        CommunicationChannel.INTERNET -> PumpBlue
                        CommunicationChannel.SMS -> WarningYellow
                        CommunicationChannel.CALL -> HeatingOrange
                        CommunicationChannel.OFFLINE -> ErrorRed
                    }
                    val channelIcon = when (communicationChannel) {
                        CommunicationChannel.INTERNET -> Icons.Rounded.Wifi
                        CommunicationChannel.SMS -> Icons.Rounded.Sms
                        CommunicationChannel.CALL -> Icons.Rounded.Call
                        CommunicationChannel.OFFLINE -> Icons.Rounded.LinkOff
                    }
                    Surface(
                        shape = CircleShape,
                        color = channelColor.copy(alpha = 0.12f),
                        modifier = Modifier
                            .size(32.dp)
                            .testTag("topbar_channel_badge")
                            .semantics {
                                contentDescription =
                                    "Канал связи: ${communicationChannel.label}"
                            },
                    ) {
                        Box(
                            modifier = Modifier.fillMaxSize(),
                            contentAlignment = Alignment.Center,
                        ) {
                            Icon(
                                imageVector = channelIcon,
                                contentDescription = null,
                                tint = channelColor,
                                modifier = Modifier.size(16.dp),
                            )
                        }
                    }
                }
            } else if (selectedTab == AppTab.SETTINGS) {
                Surface(
                    shape = CircleShape,
                    color = PumpBlueSoft,
                    modifier = Modifier.testTag("topbar_sim_badge"),
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 7.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.SimCard,
                            contentDescription = null,
                            tint = PumpBlue,
                            modifier = Modifier.size(15.dp),
                        )
                        Spacer(modifier = Modifier.width(5.dp))
                        Text(
                            text = "SIM $selectedSim",
                            style = MaterialTheme.typography.labelMedium,
                            color = PumpBlue,
                        )
                    }
                }
                IconButton(
                    onClick = onCall,
                    modifier = Modifier.testTag("topbar_call_action"),
                ) {
                    Surface(
                        shape = CircleShape,
                        color = HeatingOrangeSoft,
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Call,
                            contentDescription = if (isHeaterRunning) {
                                "Остановить котёл звонком"
                            } else {
                                "Запустить котёл звонком"
                            },
                            tint = HeatingOrange,
                            modifier = Modifier.padding(10.dp),
                        )
                    }
                }
            }
        },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = MaterialTheme.colorScheme.background,
            titleContentColor = TextPrimary,
        ),
    )
}

@Composable
private fun BinarNavigationBar(
    selectedTab: AppTab,
    onTabSelected: (AppTab) -> Unit,
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color(0xFF12161D))
            .navigationBarsPadding(),
    ) {
        HorizontalDivider(color = CardBorder)
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 4.dp),
            horizontalArrangement = Arrangement.spacedBy(4.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            BinarNavigationItem(
                modifier = Modifier.weight(1f),
                selected = selectedTab == AppTab.CONTROL,
                onClick = { onTabSelected(AppTab.CONTROL) },
                icon = Icons.Rounded.Thermostat,
                label = "Управление",
                testTag = "control_tab",
            )
            BinarNavigationItem(
                modifier = Modifier.weight(1f),
                selected = selectedTab == AppTab.TIMERS,
                onClick = { onTabSelected(AppTab.TIMERS) },
                icon = Icons.Rounded.Schedule,
                label = "Таймеры",
                testTag = "timers_tab",
            )
            BinarNavigationItem(
                modifier = Modifier.weight(1f),
                selected = selectedTab == AppTab.SETTINGS,
                onClick = { onTabSelected(AppTab.SETTINGS) },
                icon = Icons.Rounded.Settings,
                label = "Настройки",
                testTag = "settings_tab",
            )
        }
    }
}

@Composable
private fun BinarNavigationItem(
    modifier: Modifier,
    selected: Boolean,
    onClick: () -> Unit,
    icon: ImageVector,
    label: String,
    testTag: String,
) {
    Surface(
        modifier = modifier
            .height(40.dp)
            .testTag(testTag)
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(12.dp),
        color = if (selected) MaterialTheme.colorScheme.primaryContainer else Color.Transparent,
        border = if (selected) {
            BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.3f))
        } else {
            null
        },
    ) {
        Row(
            modifier = Modifier.fillMaxSize(),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = if (selected) MaterialTheme.colorScheme.onPrimaryContainer else TextSecondary,
                modifier = Modifier.size(18.dp),
            )
            Spacer(modifier = Modifier.width(6.dp))
            Text(
                text = label,
                style = MaterialTheme.typography.labelMedium,
                color = if (selected) MaterialTheme.colorScheme.onPrimaryContainer else TextSecondary,
            )
        }
    }
}

@Preview(
    name = "Управление · полный экран",
    showBackground = true,
    backgroundColor = 0xFF0E1116,
    widthDp = 393,
    heightDp = 852,
)
@Composable
private fun BinarControlScreenPreview() {
    val controlState = ControlUiState(
        temperatureC = -2,
        batteryVoltage = 12.4f,
        mode = "Остановлен",
        lastUpdate = "16:59:49",
        selectedDuration = 20,
        selectedTemperature = 85,
        communicationChannel = CommunicationChannel.INTERNET,
        isConnected = true,
        hasLiveState = true,
        canControl = true,
    )
    val settingsState = SettingsUiState(
        smsEconomyEnabled = true,
        remainingSms = "125",
        boilerMemoryTemperature = 85,
        installedBoilerWorkTimeMinutes = 20,
        installedBoilerTargetTemperature = 85,
    )

    BinarControlTheme {
        Scaffold(
            topBar = {
                BinarTopBar(
                    selectedTab = AppTab.CONTROL,
                    selectedSim = 1,
                    isHeaterRunning = false,
                    isConnected = true,
                    smsEconomyEnabled = settingsState.smsEconomyEnabled,
                    remainingSms = settingsState.remainingSms,
                    communicationChannel = CommunicationChannel.INTERNET,
                    connectionStatus = "Адверс-4G · подключено",
                    onCall = {},
                )
            },
            bottomBar = {
                BinarNavigationBar(
                    selectedTab = AppTab.CONTROL,
                    onTabSelected = {},
                )
            },
            containerColor = MaterialTheme.colorScheme.background,
        ) { innerPadding ->
            ControlScreen(
                state = controlState,
                settings = settingsState,
                actions = ControlActions(),
                modifier = Modifier.padding(innerPadding),
            )
        }
    }
}

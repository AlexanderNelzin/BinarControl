package com.g61.bianarcontrol.ui.screens.timers

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.CloudOff
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.g61.bianarcontrol.ui.components.BianarCard
import com.g61.bianarcontrol.ui.components.LocalScheduleActions
import com.g61.bianarcontrol.ui.components.LocalScheduleCard
import com.g61.bianarcontrol.ui.components.SectionHeading
import com.g61.bianarcontrol.ui.state.SettingsUiState
import com.g61.bianarcontrol.ui.theme.PumpBlue
import com.g61.bianarcontrol.ui.theme.TextMuted
import com.g61.bianarcontrol.ui.theme.TextSecondary

@Composable
fun TimersScreen(
    state: SettingsUiState,
    scheduleActions: LocalScheduleActions,
    modifier: Modifier = Modifier,
) {
    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .testTag("timers_list"),
        contentPadding = androidx.compose.foundation.layout.PaddingValues(
            start = 16.dp,
            end = 16.dp,
            top = 8.dp,
            bottom = 28.dp,
        ),
        verticalArrangement = Arrangement.spacedBy(14.dp),
    ) {
        item {
            LocalScheduleCard(
                state = state,
                actions = scheduleActions,
            )
        }
        item {
            BianarCard(modifier = Modifier.testTag("modem_timers_card")) {
                SectionHeading(title = "Таймеры модема", trailing = "Только чтение")
                Icon(
                    imageVector = Icons.Rounded.CloudOff,
                    contentDescription = null,
                    tint = PumpBlue,
                    modifier = Modifier.padding(top = 18.dp),
                )
                Column(modifier = Modifier.padding(top = 8.dp)) {
                    Text(
                        text = "Демо · получение данных не подключено",
                        style = MaterialTheme.typography.titleSmall,
                        color = TextSecondary,
                    )
                    Text(
                        text = "Данные таймеров модема не загружены",
                        style = MaterialTheme.typography.labelMedium,
                        color = TextMuted,
                        modifier = Modifier.padding(top = 6.dp),
                    )
                }
            }
        }
    }
}

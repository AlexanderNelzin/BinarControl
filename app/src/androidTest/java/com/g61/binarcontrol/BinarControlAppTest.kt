package com.g61.binarcontrol

import android.content.Context
import androidx.compose.ui.test.assertCountEquals
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.hasText
import androidx.compose.ui.test.junit4.v2.createAndroidComposeRule
import androidx.compose.ui.test.onAllNodesWithTag
import androidx.compose.ui.test.onAllNodesWithText
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTextInput
import androidx.compose.ui.test.performScrollTo
import androidx.compose.ui.test.performScrollToNode
import androidx.compose.ui.test.performTouchInput
import androidx.compose.ui.test.click
import androidx.compose.ui.semantics.SemanticsProperties
import androidx.compose.ui.state.ToggleableState
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import org.junit.Rule
import org.junit.Test
import org.junit.rules.ExternalResource
import org.junit.rules.RuleChain
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class BinarControlAppTest {
    private val composeRule = createAndroidComposeRule<MainActivity>()

    @get:Rule
    val rules: RuleChain = RuleChain
        .outerRule(object : ExternalResource() {
            override fun before() {
                val context = InstrumentationRegistry.getInstrumentation().targetContext
                context.getSharedPreferences("device_credentials", Context.MODE_PRIVATE)
                    .edit()
                    .clear()
                    .commit()
                context.getSharedPreferences("communication_settings", Context.MODE_PRIVATE)
                    .edit()
                    .clear()
                    .commit()
            }
        })
        .around(composeRule)

    @Test
    fun controlScreen_hidesTelemetryUntilServerStateArrives() {
        composeRule.onNodeWithText("Golf 8 • Бинар 5S").assertIsDisplayed()
        composeRule.onNodeWithTag("topbar_channel_badge").assertIsDisplayed()
        composeRule.onAllNodesWithTag("topbar_sms_balance_badge").assertCountEquals(0)
        composeRule.onAllNodesWithTag("topbar_sim_badge").assertCountEquals(0)
        composeRule.onAllNodesWithTag("topbar_call_action").assertCountEquals(0)
        composeRule.onNodeWithContentDescription("Ошибок нет").assertIsDisplayed()
        composeRule.onAllNodesWithText("Ошибок нет").assertCountEquals(0)
        composeRule.onAllNodesWithText("Подключить модем").assertCountEquals(0)
        composeRule.onAllNodesWithText("Управление звонком").assertCountEquals(0)
        composeRule.onAllNodesWithText("Старт звонком").assertCountEquals(0)
        composeRule.onNodeWithTag("heater_toggle").assertIsDisplayed().performClick()

        composeRule.onAllNodesWithText("РАБОТАЕТ").assertCountEquals(0)
    }

    @Test
    fun controlTopBarShowsSmsBalanceWhenSmsEconomyIsEnabled() {
        composeRule.onNodeWithTag("settings_tab").performClick()
        composeRule.onNodeWithTag("settings_list").performScrollToNode(hasText("Экономия SMS"))
        composeRule.onNodeWithTag("sms_economy_setting").performClick()
        composeRule.onNodeWithTag("settings_list").performScrollToNode(hasText("Счётчики пакета"))
        composeRule.onNodeWithTag("remaining_sms_input").performScrollTo()
        composeRule.onNodeWithTag("remaining_sms_text_field").performTextInput("125")

        composeRule.onNodeWithTag("control_tab").performClick()

        composeRule.onNodeWithTag("topbar_sms_balance_badge").assertIsDisplayed()
        composeRule.onNodeWithText("125 SMS").assertIsDisplayed()
    }

    @Test
    fun startupParameters_switchToSmsRouteWhenDifferentFromInstalledAndBackToWebSocket() {
        composeRule.onNodeWithTag("control_list")
            .performScrollToNode(hasText("Целевая температура"))
        composeRule.onAllNodesWithText("Время и температура не передаются командами WebSocket.")
            .assertCountEquals(0)
        listOf(5, 10, 15, 20, 25, 30).forEach { duration ->
            composeRule.onNodeWithTag("duration_$duration").assertExists()
        }
        composeRule.onNodeWithText("Помпа").assertExists()

        composeRule.onNodeWithTag("temperature_65").performClick()
        composeRule.onNodeWithText("Запуск").assertIsDisplayed()

        composeRule.onNodeWithTag("temperature_75").performClick()
        composeRule.onAllNodesWithText("Запустить").assertCountEquals(0)
        composeRule.onNodeWithText("Запуск").assertExists()
        composeRule.onNodeWithTag("heater_toggle").assertIsDisplayed()
    }

    @Test
    fun controlScreen_hasStatusButtonWithoutServiceCommands() {
        composeRule.onNodeWithTag("hero_status_card").assertIsDisplayed().performClick()
        composeRule.onNodeWithText("Обновить").assertIsDisplayed()
        composeRule.onAllNodesWithText("Статус  *4#").assertCountEquals(0)
        composeRule.onAllNodesWithText("Помпа  *2#").assertCountEquals(0)
        composeRule.onAllNodesWithText("Стоп звонком").assertCountEquals(0)
    }

    @Test
    fun settingsScreenShowsSettingsAndTimersHaveTheirOwnTab() {
        composeRule.onNodeWithTag("settings_tab").performClick()

        composeRule.onNodeWithTag("settings_list").performScrollToNode(hasText("ID модема"))
        composeRule.onNodeWithText("ID модема").assertIsDisplayed()
        composeRule.onNodeWithText("Токен обновляется автоматически и не отображается").assertIsDisplayed()
        composeRule.onAllNodesWithText("Session-токен (Pairing)").assertCountEquals(0)
        composeRule.onNodeWithTag("topbar_call_action").assertIsDisplayed()
        composeRule.onNodeWithTag("topbar_sim_badge").assertIsDisplayed()
        composeRule.onNodeWithTag("settings_list")
            .performScrollToNode(hasText("Номер SIM-карты модема"))
        composeRule.onNodeWithText("Номер SIM-карты модема").assertIsDisplayed()
        composeRule.onNodeWithTag("settings_list").performScrollToNode(hasText("Экономия SMS"))
        composeRule.onNodeWithText("Экономия SMS").assertIsDisplayed()
        composeRule.onNodeWithTag("sms_economy_setting").performClick()
        composeRule.onNodeWithTag("settings_list").performScrollToNode(hasText("Счётчики пакета"))
        composeRule.onNodeWithTag("incoming_sms_counter").performScrollTo().assertIsDisplayed()
        composeRule.onNodeWithTag("remaining_sms_input").performScrollTo().assertIsDisplayed()
        composeRule.onNodeWithTag("settings_list").performScrollToNode(hasText("Параметры котла"))
        composeRule.onNodeWithText("Параметры котла").assertIsDisplayed()
        composeRule.onAllNodesWithText("Считать из котла").assertCountEquals(0)

        composeRule.onNodeWithTag("timers_tab").performClick()
        composeRule.onNodeWithText("Автозапуск").assertIsDisplayed()
        composeRule.onNodeWithText("Таймеры модема").assertIsDisplayed()
        composeRule.onNodeWithText("Демо · получение данных не подключено").assertIsDisplayed()
        composeRule.onNodeWithText("Данные таймеров модема не загружены").assertIsDisplayed()
    }

    @Test
    fun smsPackageFieldsAppearOnlyWhenSmsEconomyIsEnabled() {
        composeRule.onNodeWithTag("settings_tab").performClick()
        composeRule.onNodeWithTag("settings_list").performScrollToNode(hasText("Экономия SMS"))
        val smsEconomySwitch = composeRule.onNodeWithTag("sms_economy_setting")
        if (smsEconomySwitch.fetchSemanticsNode().config[SemanticsProperties.ToggleableState] == ToggleableState.On) {
            smsEconomySwitch.performClick()
        }
        composeRule.onAllNodesWithTag("sms_package_size_input").assertCountEquals(0)
        composeRule.onAllNodesWithTag("sms_reset_day_input").assertCountEquals(0)

        smsEconomySwitch.performScrollTo().performTouchInput { click() }
        composeRule.waitUntil(timeoutMillis = 5_000) {
            composeRule.onAllNodesWithTag("sms_package_size_input").fetchSemanticsNodes().isNotEmpty()
        }
        composeRule.onNodeWithTag("sms_package_size_input").performScrollTo().assertIsDisplayed()
        composeRule.onNodeWithText("Пакет").assertIsDisplayed()
        composeRule.onNodeWithTag("sms_reset_day_input").performScrollTo().assertIsDisplayed()
        composeRule.onNodeWithText("Сброс (день)").assertIsDisplayed()
    }

    @Test
    fun recirculationButton_visibilityFollowsSettingInBoilerParameters() {
        composeRule.onNodeWithTag("settings_tab").performClick()
        composeRule.onNodeWithTag("settings_list")
            .performScrollToNode(hasText("Параметры котла"))
        composeRule.onNodeWithTag("settings_list")
            .performScrollToNode(hasText("Кнопка рециркуляции"))
        val recirculationSwitch = composeRule.onNodeWithTag("recirculation_setting")
        if (recirculationSwitch.fetchSemanticsNode().config[SemanticsProperties.ToggleableState] == ToggleableState.Off) {
            recirculationSwitch.performClick()
        }
        composeRule.onNodeWithTag("control_tab").performClick()
        composeRule.onNodeWithTag("recirculation_button").assertIsDisplayed()

        composeRule.onNodeWithTag("settings_tab").performClick()
        composeRule.onNodeWithTag("settings_list")
            .performScrollToNode(hasText("Параметры котла"))
        composeRule.onNodeWithTag("settings_list")
            .performScrollToNode(hasText("Кнопка рециркуляции"))
        composeRule.onNodeWithTag("recirculation_setting").performClick()

        composeRule.onNodeWithTag("control_tab").performClick()

        composeRule.onAllNodesWithTag("recirculation_button").assertCountEquals(0)
        composeRule.onNodeWithTag("heater_toggle").assertIsDisplayed()
    }
}

package com.g61.bianarcontrol

import androidx.compose.ui.test.assertCountEquals
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.hasText
import androidx.compose.ui.test.junit4.v2.createAndroidComposeRule
import androidx.compose.ui.test.onAllNodesWithText
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollTo
import androidx.compose.ui.test.performScrollToNode
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class BianarControlAppTest {
    @get:Rule
    val composeRule = createAndroidComposeRule<MainActivity>()

    @Test
    fun controlScreen_startsHeaterInDemoMode() {
        composeRule.onNodeWithText("Golf 8 • Бинар 5S").assertIsDisplayed()
        composeRule.onNodeWithText("Старт").performScrollTo().performClick()

        composeRule.onNodeWithText("РАБОТАЕТ").performScrollTo().assertIsDisplayed()
        composeRule.onNodeWithTag("control_list").performScrollToNode(hasText("*1.T20#"))
        composeRule.onNodeWithText("*1.T20#").assertIsDisplayed()
    }

    @Test
    fun voiceCall_addsDtmfInteractionAndButtonsHaveNoServiceCommands() {
        composeRule.onNodeWithTag("control_list").performScrollToNode(hasText("Статус"))
        composeRule.onNodeWithText("Статус").assertIsDisplayed()
        composeRule.onAllNodesWithText("Статус  *4#").assertCountEquals(0)
        composeRule.onNodeWithText("Помпа").assertIsDisplayed()
        composeRule.onAllNodesWithText("Помпа  *2#").assertCountEquals(0)

        composeRule.onNodeWithTag("control_list").performScrollToNode(hasText("Старт звонком"))
        composeRule.onNodeWithText("Старт звонком").performClick()

        composeRule.onNodeWithTag("control_list").performScrollToNode(hasText("РАБОТАЕТ"))
        composeRule.onNodeWithText("РАБОТАЕТ").assertIsDisplayed()
        composeRule.onNodeWithTag("control_list")
            .performScrollToNode(hasText("+79000000000,,1"))
        composeRule.onAllNodesWithText("Запуск котла").assertCountEquals(2)
        composeRule.onAllNodesWithText("+79000000000,,1").assertCountEquals(2)
        composeRule.onAllNodesWithText("Звонок · запуск").assertCountEquals(0)
    }

    @Test
    fun settingsScreen_showsDeviceLinkBoilerAndScheduleControls() {
        composeRule.onNodeWithTag("settings_tab").performClick()

        composeRule.onNodeWithText("Id модема").assertIsDisplayed()
        composeRule.onNodeWithText("Session-токен (Pairing)").assertIsDisplayed()
        composeRule.onNodeWithTag("settings_list")
            .performScrollToNode(hasText("Номер SIM-карты модема"))
        composeRule.onNodeWithText("Номер SIM-карты модема").assertIsDisplayed()
        composeRule.onNodeWithTag("settings_list").performScrollToNode(hasText("Параметры котла"))
        composeRule.onNodeWithText("Параметры котла").assertIsDisplayed()
        composeRule.onNodeWithTag("settings_list").performScrollToNode(hasText("Автозапуск"))
        composeRule.onNodeWithText("Автозапуск").assertIsDisplayed()
    }
}

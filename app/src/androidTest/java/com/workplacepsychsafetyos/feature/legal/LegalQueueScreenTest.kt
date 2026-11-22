package com.workplacepsychsafetyos.feature.legal

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.onNodeWithText
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.workplacepsychsafetyos.androidtest.createWpsoComposeRule
import com.workplacepsychsafetyos.ui.theme.WorkplacePsychSafetyOSTheme
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class LegalQueueScreenTest {
    @get:Rule
    val composeRule = createWpsoComposeRule()

    @Test
    fun emptyQueue_showsMessage() {
        composeRule.setContent {
            WorkplacePsychSafetyOSTheme {
                LegalQueueScreen(
                    uiState = LegalQueueUiState(isLoading = false, cases = emptyList()),
                    onSwitchProfile = {},
                    onToggleHold = { _, _ -> },
                )
            }
        }
        composeRule.onNodeWithText("No escalated Legal cases for this tenant.").assertIsDisplayed()
    }
}

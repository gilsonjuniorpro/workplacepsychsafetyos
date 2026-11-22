package com.workplacepsychsafetyos.feature.hr

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.onNodeWithText
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.workplacepsychsafetyos.androidtest.createWpsoComposeRule
import com.workplacepsychsafetyos.ui.theme.WorkplacePsychSafetyOSTheme
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class HrCaseInboxScreenTest {
    @get:Rule
    val composeRule = createWpsoComposeRule()

    @Test
    fun emptyInbox_showsMessage() {
        composeRule.setContent {
            WorkplacePsychSafetyOSTheme {
                HrCaseInboxScreen(
                    uiState = HrCaseInboxUiState(isLoading = false, cases = emptyList()),
                    onSwitchProfile = {},
                    onOpenCase = {},
                )
            }
        }
        composeRule.onNodeWithText("No HR cases for this tenant yet.").assertIsDisplayed()
    }
}

package com.workplacepsychsafetyos.feature.employee.concern

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.onNodeWithText
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.workplacepsychsafetyos.androidtest.createWpsoComposeRule
import com.workplacepsychsafetyos.ui.theme.WorkplacePsychSafetyOSTheme
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class RaiseConcernScreenTest {
    @get:Rule
    val composeRule = createWpsoComposeRule()

    @Test
    fun showsRaiseConcernForm() {
        composeRule.setContent {
            WorkplacePsychSafetyOSTheme {
                RaiseConcernScreen(
                    uiState = RaiseConcernUiState(),
                    onNarrative = {},
                    onCategory = {},
                    onSubmit = {},
                    onBack = {},
                )
            }
        }
        composeRule.onNodeWithText("Raise a concern").assertIsDisplayed()
        composeRule.onNodeWithText("Submit concern").assertIsDisplayed()
    }
}

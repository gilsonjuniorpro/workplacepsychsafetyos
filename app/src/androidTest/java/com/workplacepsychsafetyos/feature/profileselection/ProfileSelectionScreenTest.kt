package com.workplacepsychsafetyos.feature.profileselection

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.google.common.truth.Truth.assertThat
import com.workplacepsychsafetyos.androidtest.createWpsoComposeRule
import com.workplacepsychsafetyos.core.demo.domain.DemoProfile
import com.workplacepsychsafetyos.ui.theme.WorkplacePsychSafetyOSTheme
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class ProfileSelectionScreenTest {
    @get:Rule
    val composeRule = createWpsoComposeRule()

    @Test
    fun readyState_showsFourRoles() {
        composeRule.setContent {
            WorkplacePsychSafetyOSTheme {
                ProfileSelectionScreen(
                    uiState = ProfileSelectionUiState(isLoading = false),
                    onProfileClick = {},
                    onResetDemo = {},
                )
            }
        }
        composeRule.onNodeWithText("Choose a demo profile").assertIsDisplayed()
        composeRule.onNodeWithText("Employee").assertIsDisplayed()
        composeRule.onNodeWithText("Manager").assertIsDisplayed()
        composeRule.onNodeWithText("HR").assertIsDisplayed()
        composeRule.onNodeWithText("Legal").assertIsDisplayed()
    }

    @Test
    fun employeeClick_invokesCallback() {
        var selected: DemoProfile? = null
        composeRule.setContent {
            WorkplacePsychSafetyOSTheme {
                ProfileSelectionScreen(
                    uiState = ProfileSelectionUiState(isLoading = false),
                    onProfileClick = { selected = it },
                    onResetDemo = {},
                )
            }
        }
        composeRule.onNodeWithText("Employee").performClick()
        assertThat(selected).isEqualTo(DemoProfile.EMPLOYEE)
    }
}

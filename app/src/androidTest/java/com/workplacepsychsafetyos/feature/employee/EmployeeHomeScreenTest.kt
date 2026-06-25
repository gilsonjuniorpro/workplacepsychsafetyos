package com.workplacepsychsafetyos.feature.employee

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.google.common.truth.Truth.assertThat
import com.workplacepsychsafetyos.androidtest.createWpsoComposeRule
import com.workplacepsychsafetyos.core.pulse.domain.PulseCampaign
import com.workplacepsychsafetyos.core.pulse.domain.PulseCampaignStatus
import com.workplacepsychsafetyos.core.pulse.domain.PulseDue
import com.workplacepsychsafetyos.ui.theme.WorkplacePsychSafetyOSTheme
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class EmployeeHomeScreenTest {
    @get:Rule
    val composeRule = createWpsoComposeRule()

    @Test
    fun dueCard_showsStartAction() {
        var started: String? = null
        val due = PulseDue(
            campaign = PulseCampaign(
                id = "campaign-tech-weekly",
                tenantId = "tenant-tech-scaleup",
                teamId = "team-platform",
                title = "Weekly psychological safety pulse",
                status = PulseCampaignStatus.OPEN,
                dueLabel = "Due this Friday",
            ),
            alreadySubmitted = false,
        )
        composeRule.setContent {
            WorkplacePsychSafetyOSTheme {
                EmployeeHomeScreen(
                    uiState = EmployeeHomeUiState(isLoading = false, pulseDue = due),
                    onSwitchProfile = {},
                    onStartPulse = { started = it },
                    onOpenHistory = {},
                )
            }
        }
        composeRule.onNodeWithText("Pulse due").assertIsDisplayed()
        composeRule.onNodeWithText("Start anonymous pulse").performClick()
        assertThat(started).isEqualTo("campaign-tech-weekly")
    }
}

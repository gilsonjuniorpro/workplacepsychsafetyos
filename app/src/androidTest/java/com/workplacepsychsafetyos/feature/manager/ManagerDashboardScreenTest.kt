package com.workplacepsychsafetyos.feature.manager

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.onNodeWithText
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.workplacepsychsafetyos.androidtest.createWpsoComposeRule
import com.workplacepsychsafetyos.core.anonymity.domain.AggregationResult
import com.workplacepsychsafetyos.ui.theme.WorkplacePsychSafetyOSTheme
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class ManagerDashboardScreenTest {
    @get:Rule
    val composeRule = createWpsoComposeRule()

    @Test
    fun belowK_showsThresholdMessage() {
        composeRule.setContent {
            WorkplacePsychSafetyOSTheme {
                ManagerDashboardScreen(
                    uiState = ManagerDashboardUiState(
                        isLoading = false,
                        aggregation = AggregationResult.BelowThreshold(2, 5),
                    ),
                    onSwitchProfile = {},
                )
            }
        }
        composeRule.onNodeWithText("Not enough responses yet (2 of k=5). Metrics stay hidden.")
            .assertIsDisplayed()
    }
}

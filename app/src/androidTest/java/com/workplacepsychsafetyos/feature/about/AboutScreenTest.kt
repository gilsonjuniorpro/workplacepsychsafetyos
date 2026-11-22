package com.workplacepsychsafetyos.feature.about

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.onNodeWithText
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.workplacepsychsafetyos.androidtest.createWpsoComposeRule
import com.workplacepsychsafetyos.ui.theme.WorkplacePsychSafetyOSTheme
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class AboutScreenTest {
    @get:Rule
    val composeRule = createWpsoComposeRule()

    @Test
    fun showsDisclaimer() {
        composeRule.setContent {
            WorkplacePsychSafetyOSTheme { AboutScreen(onBack = {}) }
        }
        composeRule.onNodeWithText("About this demo").assertIsDisplayed()
        composeRule.onNodeWithText("Educational demo only. Not a medical, legal, or compliance product. Not for real workplace investigations or clinical use.", substring = true).assertIsDisplayed()
    }
}

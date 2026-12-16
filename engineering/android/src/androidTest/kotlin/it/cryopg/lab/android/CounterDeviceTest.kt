package it.cryopg.lab.android

import android.content.pm.ActivityInfo
import android.content.res.Configuration
import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class CounterDeviceTest {
    @get:Rule val rule = createAndroidComposeRule<MainActivity>()

    @Test fun stateSurvivesRecreationAndResets() {
        rule.onNodeWithText("Increment").performClick()
        rule.onNodeWithText("Count: 1").assertExists()
        rule.activityRule.scenario.recreate()
        rule.onNodeWithText("Count: 1").assertExists()
        rule.onNodeWithText("Reset").performClick()
        rule.onNodeWithText("Count: 0").assertExists()
    }

    @Test fun stateSurvivesRotation() {
        val starting = rule.activity.resources.configuration.orientation
        val target = if (starting == Configuration.ORIENTATION_LANDSCAPE)
            Configuration.ORIENTATION_PORTRAIT else Configuration.ORIENTATION_LANDSCAPE
        val requested = if (target == Configuration.ORIENTATION_LANDSCAPE)
            ActivityInfo.SCREEN_ORIENTATION_LANDSCAPE else ActivityInfo.SCREEN_ORIENTATION_PORTRAIT
        rule.onNodeWithText("Increment").performClick()
        try {
            rule.activityRule.scenario.onActivity { it.requestedOrientation = requested }
            rule.waitUntil(15_000) { rule.activity.resources.configuration.orientation == target }
            rule.onNodeWithText("Count: 1").assertExists()
        } finally {
            rule.activityRule.scenario.onActivity { it.requestedOrientation = ActivityInfo.SCREEN_ORIENTATION_UNSPECIFIED }
        }
    }
}

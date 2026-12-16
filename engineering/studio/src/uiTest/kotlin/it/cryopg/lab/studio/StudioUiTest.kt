package it.cryopg.lab.studio

import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createComposeRule
import org.junit.Rule
import org.junit.Test

class StudioUiTest {
    @get:Rule val rule = createComposeRule()

    @Test fun counterAndLanguageInteraction() {
        rule.setContent { Studio() }
        rule.onNodeWithText("Increment").performClick()
        rule.onNodeWithText("1", substring = false).assertExists()
        rule.onNodeWithText("Deutsch").performClick()
        rule.onNodeWithText("Gemeinsamer Engineering-Kern").assertExists()
        rule.onNodeWithText("Zurücksetzen").performClick()
        rule.onNodeWithText("0", substring = false).assertExists()
    }
}

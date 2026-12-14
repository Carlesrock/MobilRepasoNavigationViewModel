package net.iesseveroochoa.carlesmorajavaloyes.pruebakebab

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class OrderDetailNavigationTest {
    @get:Rule
    val composeRule = createAndroidComposeRule<MainActivity>()

    @Test
    fun openingOrderDisplaysItsDetails() {
        composeRule.onNodeWithText("Pedido #1 · Lucía").performClick()

        composeRule.onNodeWithText("Dürüm").assertIsDisplayed()
    }
}
package com.example.oblig3

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import org.junit.Rule
import org.junit.Test

class BikeRentalAppTest {

    @get:Rule
    val composeTestRule = createAndroidComposeRule<MainActivity>()

    @Test
    fun startBooking_navigatesToCustomerInfoScreen() {
        composeTestRule.onNodeWithTag("start_booking_button").performClick()

        composeTestRule.onNodeWithText("Dato og kundeinformasjon").assertIsDisplayed()
    }

    @Test
    fun nextButton_navigatesThroughScreens() {
        composeTestRule.onNodeWithTag("start_booking_button").performClick()
        composeTestRule.onNodeWithTag("next_button").performClick()

        composeTestRule.onNodeWithText("Velg sykkelkategori").assertIsDisplayed()
    }

    @Test
    fun payButton_returnsToHomeScreen() {
        composeTestRule.onNodeWithTag("start_booking_button").performClick()
        composeTestRule.onNodeWithTag("next_button").performClick()
        composeTestRule.onNodeWithTag("next_button").performClick()
        composeTestRule.onNodeWithTag("next_button").performClick()
        composeTestRule.onNodeWithTag("next_button").performClick()

        composeTestRule.onNodeWithTag("pay_button").performClick()

        composeTestRule.onNodeWithText("Start bestilling").assertIsDisplayed()
    }
}
package com.example.oblig3

import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test

class BikeRentalViewModelTest {

    private lateinit var viewModel: BikeRentalViewModel

    @Before
    fun setup() {
        viewModel = BikeRentalViewModel()
    }

    @Test
    fun calculateTotalPrice_oneDayNormalBike_returnsCorrectPrice() {
        val result = viewModel.calculateTotalPrice(
            pricePerDay = 200.0,
            numberOfDays = 1
        )

        assertEquals(200.0, result, 0.001)
    }

    @Test
    fun calculateTotalPrice_threeDaysElectricBike_returnsCorrectPrice() {
        val result = viewModel.calculateTotalPrice(
            pricePerDay = 450.0,
            numberOfDays = 3
        )

        assertEquals(1350.0, result, 0.001)
    }

    @Test
    fun calculateTotalPrice_fiveDaysBike_returnsCorrectPrice() {
        val result = viewModel.calculateTotalPrice(
            pricePerDay = 320.0,
            numberOfDays = 5
        )

        assertEquals(1600.0, result, 0.001)
    }
}
package com.example.oblig3

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.oblig3.data.DataSource
import com.example.oblig3.model.Bike
import com.example.oblig3.model.BikeCategory
import com.example.oblig3.model.BikeSize
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import java.util.Date

class BikeRentalViewModel : ViewModel() {

    val dataSource: DataSource = DataSource()

    private val _uiState = MutableStateFlow(BikeRentalUiState())
    val uiState: StateFlow<BikeRentalUiState> = _uiState.asStateFlow()

    init {
        refreshData()
    }

    fun updateCustomerType(isAdult: Boolean) {
        val defaultHeight = if (isAdult) 175 else 120
        val defaultCategory = if (isAdult) BikeCategory.Hybrid else BikeCategory.KidsBike

        _uiState.update { currentState ->
            currentState.copy(
                customerSelection = currentState.customerSelection.copy(
                    isAdult = isAdult,
                    age = 6,
                    height = defaultHeight,
                    category = defaultCategory,
                    showBikesOfType = 0
                )
            )
        }
        refreshData()
    }

    fun updateAge(age: Int) {
        _uiState.update { currentState ->
            currentState.copy(
                customerSelection = currentState.customerSelection.copy(age = age)
            )
        }
        refreshData()
    }

    fun updateHeight(height: Int) {
        _uiState.update { currentState ->
            currentState.copy(
                customerSelection = currentState.customerSelection.copy(height = height)
            )
        }
        refreshData()
    }

    fun updateNumberOfDays(days: Int) {
        val safeDays = if (days < 1) 1 else days
        _uiState.update { currentState ->
            currentState.copy(
                customerSelection = currentState.customerSelection.copy(numberOfDays = safeDays)
            )
        }
        calculatePrice()
    }

    fun updateStartDate(date: Date) {
        _uiState.update { currentState ->
            currentState.copy(
                customerSelection = currentState.customerSelection.copy(startDate = date)
            )
        }
    }

    fun updateCategory(category: BikeCategory) {
        _uiState.update { currentState ->
            currentState.copy(
                customerSelection = currentState.customerSelection.copy(category = category)
            )
        }
        refreshData()
    }

    fun updateBikeFilter(filter: Int) {
        _uiState.update { currentState ->
            currentState.copy(
                customerSelection = currentState.customerSelection.copy(showBikesOfType = filter)
            )
        }
        refreshData()
    }

    fun updateSelectedBike(bike: Bike) {
        _uiState.update { currentState ->
            currentState.copy(
                customerSelection = currentState.customerSelection.copy(bike = bike)
            )
        }
        calculatePrice()
    }

    fun updateBikeSize(size: BikeSize) {
        _uiState.update { currentState ->
            currentState.copy(
                customerSelection = currentState.customerSelection.copy(bikeSize = size)
            )
        }
    }

    private fun refreshData() {
        val currentSelection = _uiState.value.customerSelection

        val availableCategories = getAvailableCategories(currentSelection.isAdult)
        val availableBikeSizes = getSizesForCategory(currentSelection.category)
        val recommendedSize = findRecommendedSize(
            category = currentSelection.category,
            height = currentSelection.height
        )
        val availableBikes = getFilteredBikes(
            category = currentSelection.category,
            filter = currentSelection.showBikesOfType
        )

        val selectedBike = if (availableBikes.contains(currentSelection.bike)) {
            currentSelection.bike
        } else {
            availableBikes.firstOrNull() ?: currentSelection.bike
        }

        val selectedSize = if (availableBikeSizes.contains(currentSelection.bikeSize)) {
            currentSelection.bikeSize
        } else {
            recommendedSize
        }

        _uiState.update { currentState ->
            currentState.copy(
                currentCategories = availableCategories,
                currentBikeSizes = availableBikeSizes,
                currentBikes = availableBikes,
                recommendedBikeSize = recommendedSize,
                customerSelection = currentState.customerSelection.copy(
                    bike = selectedBike,
                    bikeSize = selectedSize
                ),
                priceTotal = selectedBike.pricePerDay * currentState.customerSelection.numberOfDays
            )
        }
    }

    private fun getAvailableCategories(isAdult: Boolean): List<BikeCategory> {
        return if (isAdult) {
            listOf(
                BikeCategory.Road,
                BikeCategory.Mountain,
                BikeCategory.Hybrid,
                BikeCategory.Gravel
            )
        } else {
            listOf(BikeCategory.KidsBike)
        }
    }

    private fun getSizesForCategory(category: BikeCategory): List<BikeSize> {
        return when (category) {
            BikeCategory.Road -> dataSource.roadBikeSizes
            BikeCategory.Mountain -> dataSource.mountainBikeSizes
            BikeCategory.Hybrid -> dataSource.hybridBikeSizes
            BikeCategory.Gravel -> dataSource.gravelBikeSizes
            BikeCategory.KidsBike -> dataSource.kidsBikeSizes
        }
    }

    private fun getFilteredBikes(category: BikeCategory, filter: Int): List<Bike> {
        val bikes = when (category) {
            BikeCategory.Road -> dataSource.roadBikes
            BikeCategory.Mountain -> dataSource.mountainBikes
            BikeCategory.Hybrid -> dataSource.hybridBikes
            BikeCategory.Gravel -> dataSource.gravelBikes
            BikeCategory.KidsBike -> dataSource.kidsBikes
        }

        return when (filter) {
            1 -> bikes.filter { !it.electric }
            2 -> bikes.filter { it.electric }
            else -> bikes
        }
    }

    private fun findRecommendedSize(category: BikeCategory, height: Int): BikeSize {
        val sizes = getSizesForCategory(category)
        return sizes.firstOrNull { height in it.heightFrom..it.heightTo } ?: sizes.first()
    }

    private fun calculatePrice() {
        val currentSelection = _uiState.value.customerSelection
        val totalPrice = currentSelection.bike.pricePerDay * currentSelection.numberOfDays

        _uiState.update { currentState ->
            currentState.copy(priceTotal = totalPrice)
        }
    }
    fun calculateTotalPrice(pricePerDay: Double, numberOfDays: Int): Double {
        return pricePerDay * numberOfDays
    }

    fun resetAll() {
        _uiState.value = BikeRentalUiState()
        refreshData()
    }

    companion object Factory : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            return BikeRentalViewModel() as T
        }
    }
}
package com.example.oblig3.ui.screens.bike

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.oblig3.BikeRentalUiState
import com.example.oblig3.R
import com.example.oblig3.model.Bike
import com.example.oblig3.model.BikeCategory
import com.example.oblig3.model.BikeSize
import com.example.oblig3.ui.components.BikeListSelector
import com.example.oblig3.ui.components.BikeSizeDropdown
import com.example.oblig3.ui.components.BikeTypeFilterSelector
import com.example.oblig3.ui.components.NavigationButtons

@Composable
fun BikeSelectionScreen(
    uiState: BikeRentalUiState,
    onBikeFilterChange: (Int) -> Unit,
    onBikeSelected: (Bike) -> Unit,
    onBikeSizeSelected: (BikeSize) -> Unit,
    onNextClick: () -> Unit,
    onBackClick: () -> Unit,
    onHomeClick: () -> Unit
) {
    val selection = uiState.customerSelection

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp)
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        Column {
            Text(
                text = screenTitle(selection.category),
                modifier = Modifier.padding(bottom = 8.dp)
            )

            Text(
                text = stringResource(R.string.choose_type_model_size),
                modifier = Modifier.padding(bottom = 8.dp)
            )

            BikeTypeFilterSelector(
                selectedFilter = selection.showBikesOfType,
                onFilterSelected = onBikeFilterChange
            )

            BikeListSelector(
                bikes = uiState.currentBikes,
                selectedBike = selection.bike,
                onBikeSelected = onBikeSelected
            )

            Text(
                text = stringResource(R.string.recommended_size_title),
                modifier = Modifier.padding(top = 18.dp, bottom = 4.dp)
            )

            Text(
                text = recommendedSizeText(uiState.recommendedBikeSize),
                modifier = Modifier.padding(bottom = 6.dp)
            )

            BikeSizeDropdown(
                sizes = uiState.currentBikeSizes,
                selectedSize = selection.bikeSize,
                onSizeSelected = onBikeSizeSelected
            )
        }

        NavigationButtons(
            onHomeClick = onHomeClick,
            onBackClick = onBackClick,
            onNextClick = onNextClick,
            nextLabel = stringResource(R.string.next)
        )
    }
}

@Composable
private fun screenTitle(category: BikeCategory): String {
    return when (category) {
        BikeCategory.Road -> stringResource(R.string.road_bikes_title)
        BikeCategory.Mountain -> stringResource(R.string.mountain_bikes_title)
        BikeCategory.Hybrid -> stringResource(R.string.hybrid_bikes_title)
        BikeCategory.Gravel -> stringResource(R.string.gravel_bikes_title)
        BikeCategory.KidsBike -> stringResource(R.string.kids_bikes_title)
    }
}

@Composable
private fun recommendedSizeText(size: BikeSize): String {
    return if (size.wheelSize > 0) {
        stringResource(R.string.wheel_size, size.wheelSize)
    } else {
        stringResource(
            R.string.frame_short_value,
            size.frameSizeFrom,
            size.frameSizeTo,
            size.label
        )
    }
}
package com.example.oblig3.ui.screens.category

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
import com.example.oblig3.model.BikeCategory
import com.example.oblig3.ui.components.CategorySelector
import com.example.oblig3.ui.components.NavigationButtons

@Composable
fun CategoryScreen(
    uiState: BikeRentalUiState,
    onCategorySelected: (BikeCategory) -> Unit,
    onNextClick: () -> Unit,
    onBackClick: () -> Unit,
    onHomeClick: () -> Unit
) {
    val selection = uiState.customerSelection
    val categories = uiState.currentCategories

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp)
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        Column {
            Text(
                text = stringResource(R.string.choose_bike_category),
                modifier = Modifier.padding(bottom = 16.dp)
            )

            CategorySelector(
                categories = categories,
                selectedCategory = selection.category,
                onCategorySelected = onCategorySelected
            )
        }

        NavigationButtons(
            onHomeClick = onHomeClick,
            onBackClick = onBackClick,
            onNextClick = onNextClick
        )
    }
}
package com.example.oblig3.ui.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.selection.selectable
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.oblig3.R
import com.example.oblig3.model.BikeCategory

@Composable
fun CategorySelector(
    categories: List<BikeCategory>,
    selectedCategory: BikeCategory,
    onCategorySelected: (BikeCategory) -> Unit
) {
    Column(modifier = Modifier.fillMaxWidth()) {
        categories.forEach { category ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .selectable(
                        selected = category == selectedCategory,
                        onClick = { onCategorySelected(category) }
                    )
                    .padding(vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                RadioButton(
                    selected = category == selectedCategory,
                    onClick = { onCategorySelected(category) }
                )

                Text(
                    text = categoryLabel(category),
                    modifier = Modifier.padding(start = 8.dp)
                )
            }
        }
    }
}

@Composable
private fun categoryLabel(category: BikeCategory): String {
    return when (category) {
        BikeCategory.Road -> stringResource(R.string.road_bike)
        BikeCategory.Mountain -> stringResource(R.string.mountain_bike)
        BikeCategory.Hybrid -> stringResource(R.string.hybrid_bike)
        BikeCategory.Gravel -> stringResource(R.string.gravel_bike)
        BikeCategory.KidsBike -> stringResource(R.string.kids_bike)
    }
}
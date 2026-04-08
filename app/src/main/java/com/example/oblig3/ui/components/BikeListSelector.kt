package com.example.oblig3.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.oblig3.model.Bike

@Composable
fun BikeListSelector(
    bikes: List<Bike>,
    selectedBike: Bike,
    onBikeSelected: (Bike) -> Unit
) {
    Column(modifier = Modifier.fillMaxWidth()) {
        bikes.forEach { bike ->
            val isSelected = bike == selectedBike

            Text(
                text = bikeRowText(bike),
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        if (isSelected) {
                            MaterialTheme.colorScheme.secondaryContainer
                        } else {
                            MaterialTheme.colorScheme.surface
                        }
                    )
                    .border(1.dp, MaterialTheme.colorScheme.outlineVariant)
                    .clickable { onBikeSelected(bike) }
                    .padding(horizontal = 6.dp, vertical = 4.dp),
                style = MaterialTheme.typography.bodySmall
            )
        }
    }
}

private fun bikeRowText(bike: Bike): String {
    return "${bike.brand.name}, ${bike.brandModel} (${bike.modelYear})"
}
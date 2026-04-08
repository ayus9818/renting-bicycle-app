package com.example.oblig3.ui.components

import androidx.compose.foundation.layout.Arrangement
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

@Composable
fun BikeTypeFilterSelector(
    selectedFilter: Int,
    onFilterSelected: (Int) -> Unit
) {
    val options = listOf(
        0 to stringResource(R.string.all_bikes),
        1 to stringResource(R.string.non_electric_bikes),
        2 to stringResource(R.string.electric_bikes)
    )

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 8.dp),
        horizontalArrangement = Arrangement.Start
    ) {
        options.forEach { (value, label) ->
            Row(
                modifier = Modifier
                    .padding(end = 10.dp)
                    .selectable(
                        selected = selectedFilter == value,
                        onClick = { onFilterSelected(value) }
                    ),
                verticalAlignment = Alignment.CenterVertically
            ) {
                RadioButton(
                    selected = selectedFilter == value,
                    onClick = { onFilterSelected(value) }
                )
                Text(text = label)
            }
        }
    }
}
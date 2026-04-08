package com.example.oblig3.ui.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.oblig3.R
import com.example.oblig3.model.BikeSize

@Composable
fun BikeSizeDropdown(
    sizes: List<BikeSize>,
    selectedSize: BikeSize,
    onSizeSelected: (BikeSize) -> Unit
) {
    var expanded by remember { mutableStateOf(false) }

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 6.dp)
    ) {
        OutlinedButton(
            onClick = { expanded = true },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(dropdownLabel(selectedSize))
        }

        DropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false }
        ) {
            sizes.forEach { size ->
                DropdownMenuItem(
                    text = { Text(dropdownLabel(size)) },
                    onClick = {
                        onSizeSelected(size)
                        expanded = false
                    }
                )
            }
        }
    }
}

@Composable
private fun dropdownLabel(size: BikeSize): String {
    return if (size.wheelSize > 0) {
        stringResource(R.string.wheel_size, size.wheelSize)
    } else {
        stringResource(
            R.string.frame_size_value,
            size.frameSizeFrom,
            size.frameSizeTo,
            size.label
        )
    }
}
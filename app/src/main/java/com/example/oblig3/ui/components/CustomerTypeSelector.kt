package com.example.oblig3.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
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
fun CustomerTypeSelector(
    isAdult: Boolean,
    onAdultSelected: () -> Unit,
    onChildSelected: () -> Unit
) {
    Row(
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier.padding(top = 8.dp)
    ) {
        Row(
            modifier = Modifier
                .padding(end = 12.dp)
                .selectable(
                    selected = isAdult,
                    onClick = onAdultSelected
                ),
            verticalAlignment = Alignment.CenterVertically
        ) {
            RadioButton(
                selected = isAdult,
                onClick = onAdultSelected
            )
            Text(
                text = stringResource(R.string.adult),
                modifier = Modifier.padding(start = 2.dp)
            )
        }

        Row(
            modifier = Modifier.selectable(
                selected = !isAdult,
                onClick = onChildSelected
            ),
            verticalAlignment = Alignment.CenterVertically
        ) {
            RadioButton(
                selected = !isAdult,
                onClick = onChildSelected
            )
            Text(
                text = stringResource(R.string.child),
                modifier = Modifier.padding(start = 2.dp)
            )
        }
    }
}
package com.example.oblig3.ui.screens.customerinfo

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.oblig3.BikeRentalUiState
import com.example.oblig3.R
import com.example.oblig3.ui.components.CustomerTypeSelector
import com.example.oblig3.ui.components.DatePickerField
import com.example.oblig3.ui.components.LabeledNumberField
import com.example.oblig3.ui.components.NavigationButtons
import java.util.Date

@Composable
fun CustomerInfoScreen(
    uiState: BikeRentalUiState,
    onAdultSelected: () -> Unit,
    onChildSelected: () -> Unit,
    onAgeChange: (Int) -> Unit,
    onHeightChange: (Int) -> Unit,
    onDaysChange: (Int) -> Unit,
    onDateChange: (Date) -> Unit,
    onNextClick: () -> Unit,
    onBackClick: () -> Unit,
    onHomeClick: () -> Unit
) {
    val selection = uiState.customerSelection

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 22.dp, vertical = 20.dp)
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = stringResource(R.string.date_and_customer_info),
            style = MaterialTheme.typography.headlineSmall,
            modifier = Modifier.padding(bottom = 18.dp)
        )

        Text(
            text = "Leie fra dato",
            modifier = Modifier.padding(bottom = 4.dp)
        )

        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            DatePickerField(
                selectedDate = selection.startDate,
                onDateSelected = onDateChange
            )

            LabeledNumberField(
                label = stringResource(R.string.number_of_days),
                value = selection.numberOfDays.toString(),
                onValueChange = {
                    onDaysChange(it.toIntOrNull() ?: 1)
                }
            )

            CustomerTypeSelector(
                isAdult = selection.isAdult,
                onAdultSelected = onAdultSelected,
                onChildSelected = onChildSelected
            )

            LabeledNumberField(
                label = stringResource(R.string.height_cm),
                value = selection.height.toString(),
                onValueChange = {
                    onHeightChange(it.toIntOrNull() ?: 0)
                }
            )

            if (!selection.isAdult) {
                LabeledNumberField(
                    label = stringResource(R.string.age_years),
                    value = selection.age.toString(),
                    onValueChange = {
                        onAgeChange(it.toIntOrNull() ?: 6)
                    }
                )
            }

            NavigationButtons(
                onHomeClick = onHomeClick,
                onBackClick = onBackClick,
                onNextClick = onNextClick
            )
        }
    }
}
package com.example.oblig3.ui.screens.summary

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.oblig3.BikeRentalUiState
import com.example.oblig3.R
import com.example.oblig3.model.BikeSize
import com.example.oblig3.ui.components.NavigationButtons
import com.example.oblig3.ui.theme.CardBackground
import java.text.SimpleDateFormat
import java.util.Locale

@Composable
fun SummaryScreen(
    uiState: BikeRentalUiState,
    onNextClick: () -> Unit,
    onBackClick: () -> Unit,
    onHomeClick: () -> Unit
) {
    val selection = uiState.customerSelection
    val formatter = SimpleDateFormat("dd-MM-yyyy", Locale.getDefault())

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 22.dp, vertical = 20.dp)
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        Column {
            Text(
                text = stringResource(R.string.your_choices),
                style = MaterialTheme.typography.headlineSmall,
                modifier = Modifier.padding(bottom = 10.dp)
            )

            Text(
                text = stringResource(R.string.review_choices_message),
                style = MaterialTheme.typography.bodyMedium,
                modifier = Modifier.padding(bottom = 20.dp)
            )

            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = CardBackground
                )
            ) {
                Column(
                    modifier = Modifier.padding(16.dp)
                ) {
                    SummaryItem(
                        label = stringResource(R.string.bike_brand_label),
                        value = selection.bike.brand.name.trim()
                    )

                    SummaryItem(
                        label = stringResource(R.string.bike_model_label),
                        value = selection.bike.brandModel
                    )

                    SummaryItem(
                        label = stringResource(R.string.electric_label),
                        value = if (selection.bike.electric) {
                            stringResource(R.string.yes)
                        } else {
                            stringResource(R.string.no)
                        }
                    )

                    SummaryItem(
                        label = stringResource(R.string.size_label),
                        value = sizeText(selection.bikeSize)
                    )

                    SummaryItem(
                        label = stringResource(R.string.start_date_label),
                        value = formatter.format(selection.startDate)
                    )

                    SummaryItem(
                        label = stringResource(R.string.days_label),
                        value = selection.numberOfDays.toString()
                    )

                    Spacer(modifier = Modifier.height(12.dp))
                    HorizontalDivider()
                    Spacer(modifier = Modifier.height(8.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = stringResource(R.string.total_price_label),
                            style = MaterialTheme.typography.bodyLarge
                        )
                        Text(
                            text = String.format(Locale.getDefault(), "%.2f kr", uiState.priceTotal),
                            style = MaterialTheme.typography.bodyLarge
                        )
                    }
                }
            }
        }

        NavigationButtons(
            onHomeClick = onHomeClick,
            onBackClick = onBackClick,
            onNextClick = onNextClick,
            nextLabel = stringResource(R.string.payment)
        )
    }
}

@Composable
private fun SummaryItem(
    label: String,
    value: String
) {
    Column(
        modifier = Modifier.padding(bottom = 10.dp)
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.bodyLarge
        )
        Text(
            text = value,
            style = MaterialTheme.typography.bodyMedium
        )
    }
}

private fun sizeText(size: BikeSize): String {
    return if (size.wheelSize > 0) {
        "Hjulstørrelse: ${size.wheelSize}\""
    } else {
        "Rammestørrelse: ${size.frameSizeFrom} - ${size.frameSizeTo} cm (${size.label})"
    }
}
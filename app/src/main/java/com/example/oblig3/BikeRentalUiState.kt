package com.example.oblig3

import com.example.oblig3.data.DataSource
import com.example.oblig3.model.Bike
import com.example.oblig3.model.BikeCategory
import com.example.oblig3.model.BikeSize
import java.util.Date

/**
 * UiState for sykkelutleie-skjermbildene. Inneholder alle valg som brukeren gjør i de ulike skjermbildene,
 * samt temporære lister og verdier som endres etter hvert som brukeren gjør valg i de ulike skjermbildene.
 * Brukes som stateflow-objekt i BikeRentalViewModel.
 */
data class BikeRentalUiState(
    val customerSelection: CustomerSelection = CustomerSelection(),
    val currentCategories: List<BikeCategory> = emptyList(),
    val currentBikeSizes: List<BikeSize> = emptyList(),
    val currentBikes: List<Bike> = emptyList(),
    val recommendedBikeSize: BikeSize = BikeSize(),
    val priceTotal: Double = 0.0,
)

/**
 * Hjelpeklasse til BikeRentalUiState som inneholder alle valg som brukeren gjør i de ulike skjermbildene.
 */
data class CustomerSelection(
    val isAdult: Boolean = true,
    val age: Int = 6,
    val height: Int = 175,
    val category: BikeCategory = BikeCategory.Hybrid,
    val bikeSize: BikeSize = DataSource().hybridBikeSizes[2],
    val startDate: Date = Date(),
    val numberOfDays: Int = 1,
    val showBikesOfType: Int = 0,    // 0=Alle, 1=Vanlig, 2=Elektrisk
    val bike: Bike = DataSource().hybridBikes[0]
)
package com.example.oblig3

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.oblig3.ui.components.AppTopBar
import com.example.oblig3.ui.screens.bike.BikeSelectionScreen
import com.example.oblig3.ui.screens.category.CategoryScreen
import com.example.oblig3.ui.screens.customerinfo.CustomerInfoScreen
import com.example.oblig3.ui.screens.home.HomeScreen
import com.example.oblig3.ui.screens.payment.PaymentScreen
import com.example.oblig3.ui.screens.summary.SummaryScreen
import java.util.Date

@Composable
fun MyBikeApp(
    bikeRentalViewModel: BikeRentalViewModel = viewModel(factory = BikeRentalViewModel.Factory)
) {
    val navController = rememberNavController()
    val uiState by bikeRentalViewModel.uiState.collectAsState()

    Scaffold(
        topBar = {
            AppTopBar()
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = BikeRoutes.HOME,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(BikeRoutes.HOME) {
                HomeScreen(
                    onStartClick = {
                        navController.navigate(BikeRoutes.CUSTOMER_INFO)
                    },
                    onExitClick = {}
                )
            }

            composable(BikeRoutes.CUSTOMER_INFO) {
                CustomerInfoScreen(
                    uiState = uiState,
                    onAdultSelected = { bikeRentalViewModel.updateCustomerType(true) },
                    onChildSelected = { bikeRentalViewModel.updateCustomerType(false) },
                    onAgeChange = { bikeRentalViewModel.updateAge(it) },
                    onHeightChange = { bikeRentalViewModel.updateHeight(it) },
                    onDaysChange = { bikeRentalViewModel.updateNumberOfDays(it) },
                    onDateChange = { selectedDate: java.util.Date ->
                        bikeRentalViewModel.updateStartDate(selectedDate)
                    },
                    onNextClick = { navController.navigate(BikeRoutes.CATEGORY) },
                    onBackClick = { navController.popBackStack() },
                    onHomeClick = {
                        bikeRentalViewModel.resetAll()
                        navController.navigate(BikeRoutes.HOME) {
                            popUpTo(BikeRoutes.HOME) { inclusive = true }
                        }
                    }
                )
            }

            composable(BikeRoutes.CATEGORY) {
                CategoryScreen(
                    uiState = uiState,
                    onCategorySelected = { bikeRentalViewModel.updateCategory(it) },
                    onNextClick = { navController.navigate(BikeRoutes.BIKE_SELECTION) },
                    onBackClick = { navController.popBackStack() },
                    onHomeClick = {
                        bikeRentalViewModel.resetAll()
                        navController.navigate(BikeRoutes.HOME) {
                            popUpTo(BikeRoutes.HOME) { inclusive = true }
                        }
                    }
                )
            }

            composable(BikeRoutes.BIKE_SELECTION) {
                BikeSelectionScreen(
                    uiState = uiState,
                    onBikeFilterChange = { bikeRentalViewModel.updateBikeFilter(it) },
                    onBikeSelected = { bikeRentalViewModel.updateSelectedBike(it) },
                    onBikeSizeSelected = { bikeRentalViewModel.updateBikeSize(it) },
                    onNextClick = { navController.navigate(BikeRoutes.SUMMARY) },
                    onBackClick = { navController.popBackStack() },
                    onHomeClick = {
                        bikeRentalViewModel.resetAll()
                        navController.navigate(BikeRoutes.HOME) {
                            popUpTo(BikeRoutes.HOME) { inclusive = true }
                        }
                    }
                )
            }

            composable(BikeRoutes.SUMMARY) {
                SummaryScreen(
                    uiState = uiState,
                    onNextClick = { navController.navigate(BikeRoutes.PAYMENT) },
                    onBackClick = { navController.popBackStack() },
                    onHomeClick = {
                        bikeRentalViewModel.resetAll()
                        navController.navigate(BikeRoutes.HOME) {
                            popUpTo(BikeRoutes.HOME) { inclusive = true }
                        }
                    }
                )
            }

            composable(BikeRoutes.PAYMENT) {
                PaymentScreen(
                    uiState = uiState,
                    onBackClick = { navController.popBackStack() },
                    onHomeClick = {
                        bikeRentalViewModel.resetAll()
                        navController.navigate(BikeRoutes.HOME) {
                            popUpTo(BikeRoutes.HOME) { inclusive = true }
                        }
                    },
                    onPayClick = {
                        bikeRentalViewModel.resetAll()
                        navController.navigate(BikeRoutes.HOME) {
                            popUpTo(BikeRoutes.HOME) { inclusive = true }
                        }
                    }
                )
            }
        }
    }
}
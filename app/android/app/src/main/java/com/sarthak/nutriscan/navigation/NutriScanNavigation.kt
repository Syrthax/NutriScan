package com.sarthak.nutriscan.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.sarthak.nutriscan.data.repository.ProductRepository
import com.sarthak.nutriscan.presentation.history.HistoryScreen
import com.sarthak.nutriscan.presentation.history.HistoryViewModel
import com.sarthak.nutriscan.presentation.history.HistoryViewModelFactory
import com.sarthak.nutriscan.presentation.home.HomeScreen
import com.sarthak.nutriscan.presentation.result.ResultScreen
import com.sarthak.nutriscan.presentation.result.ResultViewModel
import com.sarthak.nutriscan.presentation.result.ResultViewModelFactory
import com.sarthak.nutriscan.presentation.scan.ScanScreen
import com.sarthak.nutriscan.presentation.starred.StarredScreen
import com.sarthak.nutriscan.presentation.starred.StarredViewModel
import com.sarthak.nutriscan.presentation.starred.StarredViewModelFactory

@Composable
fun NutriScanNavigation(
    navController: NavHostController,
    repository: ProductRepository,
    modifier: Modifier = Modifier
) {
    NavHost(
        navController = navController,
        startDestination = Screen.Home.route,
        modifier = modifier
    ) {
        composable(Screen.Home.route) {
            HomeScreen(
                onNavigateToScan = {
                    navController.navigate(Screen.Scan.route)
                },
                onNavigateToHistory = {
                    navController.navigate(Screen.History.route)
                },
                onNavigateToStarred = {
                    navController.navigate(Screen.Starred.route)
                }
            )
        }
        
        composable(Screen.Scan.route) {
            ScanScreen(
                onBarcodeScanned = { barcode ->
                    navController.navigate(Screen.Result.createRoute(barcode)) {
                        popUpTo(Screen.Home.route)
                    }
                },
                onBackPressed = {
                    navController.popBackStack()
                }
            )
        }
        
        composable(
            route = Screen.Result.route,
            arguments = listOf(
                navArgument("barcode") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            val barcode = backStackEntry.arguments?.getString("barcode") ?: return@composable
            val viewModel: ResultViewModel = viewModel(
                factory = ResultViewModelFactory(repository)
            )
            
            ResultScreen(
                barcode = barcode,
                onBackPressed = {
                    navController.popBackStack()
                },
                viewModel = viewModel
            )
        }
        
        composable(Screen.History.route) {
            val viewModel: HistoryViewModel = viewModel(
                factory = HistoryViewModelFactory(repository)
            )
            
            HistoryScreen(
                onItemClick = { barcode ->
                    navController.navigate(Screen.Result.createRoute(barcode))
                },
                onBackPressed = {
                    navController.popBackStack()
                },
                viewModel = viewModel
            )
        }
        
        composable(Screen.Starred.route) {
            val viewModel: StarredViewModel = viewModel(
                factory = StarredViewModelFactory(repository)
            )
            
            StarredScreen(
                onItemClick = { barcode ->
                    navController.navigate(Screen.Result.createRoute(barcode))
                },
                onBackPressed = {
                    navController.popBackStack()
                },
                viewModel = viewModel
            )
        }
    }
}

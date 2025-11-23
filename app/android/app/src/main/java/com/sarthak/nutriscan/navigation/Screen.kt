package com.sarthak.nutriscan.navigation

sealed class Screen(val route: String) {
    data object Home : Screen("home")
    data object Scan : Screen("scan")
    data object Result : Screen("result/{barcode}") {
        fun createRoute(barcode: String) = "result/$barcode"
    }
    data object History : Screen("history")
    data object Starred : Screen("starred")
}

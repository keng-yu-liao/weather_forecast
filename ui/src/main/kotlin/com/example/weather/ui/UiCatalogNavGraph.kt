package com.example.weather.ui

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.weather.ui.catalog.CityItemCatalogScreen
import com.example.weather.ui.catalog.ComponentCatalogScreen
import com.example.weather.ui.catalog.FeedbackCatalogScreen
import com.example.weather.ui.catalog.ForecastCardCatalogScreen
import com.example.weather.ui.catalog.IconsCatalogScreen
import com.example.weather.ui.catalog.StatRowCatalogScreen

private object CatalogRoute {
    const val Home = "home"
    const val Icons = "icons"
    const val Stats = "stats"
    const val ForecastCards = "forecast_cards"
    const val CityItems = "city_items"
    const val Feedback = "feedback"
}

@Composable
fun UiCatalogNavGraph() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = CatalogRoute.Home) {
        composable(CatalogRoute.Home) {
            ComponentCatalogScreen(
                onOpenIcons = { navController.navigate(CatalogRoute.Icons) },
                onOpenStats = { navController.navigate(CatalogRoute.Stats) },
                onOpenForecastCards = { navController.navigate(CatalogRoute.ForecastCards) },
                onOpenCityItems = { navController.navigate(CatalogRoute.CityItems) },
                onOpenFeedback = { navController.navigate(CatalogRoute.Feedback) }
            )
        }
        composable(CatalogRoute.Icons) {
            IconsCatalogScreen(onNavigateBack = navController::navigateUp)
        }
        composable(CatalogRoute.Stats) {
            StatRowCatalogScreen(onNavigateBack = navController::navigateUp)
        }
        composable(CatalogRoute.ForecastCards) {
            ForecastCardCatalogScreen(onNavigateBack = navController::navigateUp)
        }
        composable(CatalogRoute.CityItems) {
            CityItemCatalogScreen(onNavigateBack = navController::navigateUp)
        }
        composable(CatalogRoute.Feedback) {
            FeedbackCatalogScreen(onNavigateBack = navController::navigateUp)
        }
    }
}

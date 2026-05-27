package com.example.weather.navigation

import android.net.Uri
import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.weather.feature.cities.presentation.CityListScreen
import com.example.weather.feature.today.presentation.TodayWeatherScreen
import com.example.weather.feature.week.presentation.WeeklyForecastScreen

private object AppRoute {
    const val Cities = "cities"
    const val Today = "today/{city}"
    const val Week = "week/{city}"

    fun today(city: String) = "today/${Uri.encode(city)}"
    fun week(city: String) = "week/${Uri.encode(city)}"
}

@Composable
fun AppNavGraph() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = AppRoute.Cities
    ) {
        composable(AppRoute.Cities) {
            CityListScreen(
                onCitySelected = { city -> navController.navigate(AppRoute.today(city)) }
            )
        }
        composable(
            route = AppRoute.Today,
            arguments = listOf(navArgument("city") { type = NavType.StringType })
        ) { backStackEntry ->
            val city = backStackEntry.arguments?.getString("city").orEmpty()
            TodayWeatherScreen(
                cityName = city,
                onOpenWeekForecast = { navController.navigate(AppRoute.week(city)) },
                onChangeCity = { navController.popBackStack(AppRoute.Cities, false) }
            )
        }
        composable(
            route = AppRoute.Week,
            arguments = listOf(navArgument("city") { type = NavType.StringType })
        ) { backStackEntry ->
            val city = backStackEntry.arguments?.getString("city").orEmpty()
            WeeklyForecastScreen(
                cityName = city,
                onNavigateBack = { navController.navigateUp() },
                onChangeCity = { navController.popBackStack(AppRoute.Cities, false) }
            )
        }
    }
}

package com.lab6.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.lab6.ui.screens.current.WeatherScreen
import com.lab6.ui.screens.forecast.WeatherForecastScreen
import com.lab6.ui.screens.manu.MenuScreen

const val SCREEN_MENU_SCREEN = "menuScreen"
const val SCREEN_WEATHER_SCREEN = "weatherScreen"
const val SCREEN_WEATHER_FORECAST_SCREEN = "weatherForecastScreen"

@Composable
fun NavigationGraph(
    modifier: Modifier = Modifier,
    navController: NavHostController = rememberNavController(),
) {

    NavHost(
        modifier = modifier,
        navController = navController,
        startDestination = SCREEN_MENU_SCREEN
    ) {

        composable(
            route = SCREEN_MENU_SCREEN
        ) {
            MenuScreen(
                onWeather = { cityName ->
                    navController.navigate("$SCREEN_WEATHER_SCREEN/$cityName")
                },
                onWeatherForecast = { cityName ->
                    navController.navigate("$SCREEN_WEATHER_FORECAST_SCREEN/$cityName")
                },
            )
        }
        composable(
            route = "$SCREEN_WEATHER_SCREEN/{cityName}",
            arguments = listOf(navArgument("cityName") { type = NavType.StringType })
        ) { backStackEntry ->
            val cityName = backStackEntry.arguments?.getString("cityName") ?: ""
            WeatherScreen(cityName = cityName)
        }
        composable(
            route = "$SCREEN_WEATHER_FORECAST_SCREEN/{cityName}",
            arguments = listOf(navArgument("cityName") { type = NavType.StringType })
        ) { backStackEntry ->
            val cityName = backStackEntry.arguments?.getString("cityName") ?: ""
            WeatherForecastScreen(cityName = cityName)
        }
    }
}
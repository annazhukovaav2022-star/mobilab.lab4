package com.lab3.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.lab3.ui.screens.placeDetails.PlaceDetailsScreen
import com.lab3.ui.screens.placesList.PlacesListScreen

@Composable
fun NavigationGraph(navController: NavHostController)
{
    NavHost(navController = navController, startDestination = "placesList")
    {
        composable("placesList") { PlacesListScreen(navController) }
        composable("placeDetails/{placeId}") { backStackEntry ->
            val placeId = backStackEntry.arguments?.getString("placeId")

            PlaceDetailsScreen(navController, placeId)
        }
    }
}
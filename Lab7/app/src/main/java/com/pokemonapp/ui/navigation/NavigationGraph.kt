package com.pokemonapp.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.pokemonapp.ui.screens.StartScreen
import com.pokemonapp.ui.screens.menu.MenuScreen
import com.pokemonapp.ui.screens.poke.PokemonScreen

const val SCREEN_START_SCREEN = "startScreen"
const val SCREEN_MENU_SCREEN = "menuScreen"
const val SCREEN_POKEMON_SCREEN = "pokemonScreen"

@Composable
fun NavigationGraph(
    modifier: Modifier = Modifier,
    navController: NavHostController = rememberNavController(),
) {

    NavHost(
        modifier = modifier,
        navController = navController,
        startDestination = SCREEN_START_SCREEN
    ) {

        composable(
            route = SCREEN_START_SCREEN
        ) {
            StartScreen(
                onMenu = { navController.navigate(SCREEN_MENU_SCREEN) },
            )
        }
        composable(
            route = SCREEN_MENU_SCREEN
        ) {
            MenuScreen(
                onPokemon = { pokemonId ->
                    navController.navigate("$SCREEN_POKEMON_SCREEN/$pokemonId") }
            )
        }
        composable(
            route = "$SCREEN_POKEMON_SCREEN/{pokemonId}",
            arguments = listOf(navArgument("pokemonId") { type = NavType.IntType })
        ) { backStackEntry ->
            val pokemonId = backStackEntry.arguments?.getInt("pokemonId") ?: 0
            PokemonScreen(pokemonId = pokemonId)
        }
    }
}


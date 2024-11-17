package com.pokemonapp.ui.screens.poke

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.pokemonapp.ui.components.PokemonMainCustomView
import org.koin.androidx.compose.getViewModel

@Composable
fun PokemonScreen(
    pokemonId: Int,
    viewModel: PokemonScreenViewModel = getViewModel()
) {
    val pokemonResponseState = viewModel.pokemonResponseStateFlow.collectAsState()

    LaunchedEffect(pokemonId) {
        viewModel.fetchPokemonDetails(pokemonId)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFECEFF1))
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(10.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            pokemonResponseState.value?.let { pokemon ->
                PokemonMainCustomView(pokemonMain = pokemon)
            }
        }
    }
}
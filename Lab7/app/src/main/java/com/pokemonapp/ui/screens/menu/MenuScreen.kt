package com.pokemonapp.ui.screens.menu

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.unit.dp
import com.pokemonapp.ui.components.MenuMainCustomView
import org.koin.androidx.compose.getViewModel

@Composable
fun MenuScreen(
    onPokemon: (Int) -> Unit,
    viewModel: MenuScreenViewModel = getViewModel()
) {
    val menuResponseState = viewModel.menuResponseStateFlow.collectAsState()
    val pokemons = menuResponseState.value ?: emptyList()

    val screenWidth = LocalConfiguration.current.screenWidthDp.dp
    val itemWidth = 200.dp
    val itemsPerRow = (screenWidth / itemWidth).toInt()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFECEFF1))
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(10.dp),
            verticalArrangement = Arrangement.spacedBy(5.dp)
        ) {
            val rows = pokemons.chunked(itemsPerRow)

            items(rows.size) { rowIndex ->
                Row(
                    horizontalArrangement = Arrangement.spacedBy(5.dp),
                    modifier = Modifier
                        .fillMaxSize()
                ) {
                    val row = rows[rowIndex]
                    row.forEach { pokemon ->
                        MenuMainCustomView(
                            menuMain = pokemon,
                            onPokemon = { onPokemon(pokemon.id) },
                            modifier = Modifier.weight(1f)
                        )
                    }
                    repeat(itemsPerRow - row.size) {
                        Spacer(Modifier.weight(1f))
                    }
                }
            }
        }
    }
}

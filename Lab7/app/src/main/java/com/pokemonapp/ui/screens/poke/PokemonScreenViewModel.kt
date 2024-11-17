package com.pokemonapp.ui.screens.poke

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.pokemonapp.data.ServerApi
import com.pokemonapp.data.entity.PokemonMain
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch


class PokemonScreenViewModel(
    private val serverModule: ServerApi
) : ViewModel() {
    private val _pokemonResponseStateFlow = MutableStateFlow<PokemonMain?>(null)
    val pokemonResponseStateFlow: StateFlow<PokemonMain?>
        get() = _pokemonResponseStateFlow
    fun fetchPokemonDetails(pokemonId: Int) {
        viewModelScope.launch {
            try {
                val pokemonDetails = serverModule.getDetailsPokemon2(pokemonId)
                _pokemonResponseStateFlow.value = pokemonDetails
            } catch (e: Exception) {
                Log.e("PokemonScreenViewModel", "Error fetching pokemon details", e)
            }
        }
    }
}
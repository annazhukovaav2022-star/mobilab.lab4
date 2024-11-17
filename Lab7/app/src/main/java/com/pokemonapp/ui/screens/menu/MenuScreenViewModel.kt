package com.pokemonapp.ui.screens.menu

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.pokemonapp.data.ServerApi
import com.pokemonapp.data.db.PokemonDatabase
import com.pokemonapp.data.entity.MenuMain
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class MenuScreenViewModel (
    private val serverModule: ServerApi,
    private val database: PokemonDatabase
) :  ViewModel() {
    private val _menuResponseStateFlow = MutableStateFlow<List<MenuMain>?>(null)
    val menuResponseStateFlow: StateFlow<List<MenuMain>?>
        get() = _menuResponseStateFlow
    init {
        viewModelScope.launch {
            try {
                val cachedPokemons = database.pokemonDao().getAllPokemons()
                if (cachedPokemons.isNotEmpty()) {
                    _menuResponseStateFlow.value = database.pokemonDao().getAllPokemons()
                } else {
                    val menuResponse = serverModule.getListPokemon()
                    val detailedPokemons = menuResponse.results.map { basicInfo ->
                        val id = basicInfo.url.split("/").dropLast(1).last().toInt()
                        serverModule.getDetailsPokemon(id)
                    }
                    _menuResponseStateFlow.value = detailedPokemons
                }
            } catch (e: Exception) {
                Log.e("MenuScreenViewModel", "Error fetching pokemons", e)
            }
        }
    }
}
package com.pokemonapp.data.dao

import androidx.room.Dao
import androidx.room.Query
import com.pokemonapp.data.entity.MenuMain

@Dao
interface PokemonDao {
    @Query("SELECT * FROM pokemon")
    suspend fun getAllPokemons(): List<MenuMain>
}
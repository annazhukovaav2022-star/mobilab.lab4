package com.pokemonapp.data.db

import androidx.room.Database
import androidx.room.RoomDatabase
import com.pokemonapp.data.dao.PokemonDao
import com.pokemonapp.data.entity.MenuMain

@Database(entities = [MenuMain::class], version = 1)
abstract class PokemonDatabase : RoomDatabase() {
    abstract fun pokemonDao(): PokemonDao
}
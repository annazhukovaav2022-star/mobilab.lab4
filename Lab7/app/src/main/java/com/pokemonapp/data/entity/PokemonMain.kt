package com.pokemonapp.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

data class PokemonMain(
    val id: Int,
    val name: String,
    val height: Int,
    val weight: Int,
    val front_default: String,
    val stats: List<Stat>,
    val types: List<Type>
)

@Entity(tableName = "pokemon")
data class MenuMain(
    @PrimaryKey val id: Int,
    val name: String,
    val front_default: String
)

data class BasicInfo(
    val name: String,
    val url: String
)

data class Stat(
    val stat: StatDetail,
    val base_stat: Int
)

data class StatDetail(
    val name: String
)

data class Type(
    val type: TypeDetail,
)

data class TypeDetail(
    val name: String
)
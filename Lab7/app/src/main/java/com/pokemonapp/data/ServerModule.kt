package com.pokemonapp.data

import com.pokemonapp.data.entity.MenuMain
import com.pokemonapp.data.entity.PokemonMain
import com.pokemonapp.data.entity.response.PokemonResponse
import retrofit2.http.GET
import retrofit2.http.Path

interface ServerApi {
    @GET("/api/v2/pokemon/{id}")
    suspend fun getDetailsPokemon(
        @Path("id") id: Int
    ): MenuMain

    @GET("/api/v2/pokemon/{id}")
    suspend fun getDetailsPokemon2(
        @Path("id") id: Int
    ): PokemonMain

    @GET("/api/v2/pokemon?limit=30")
    suspend fun getListPokemon(
    ): PokemonResponse
}


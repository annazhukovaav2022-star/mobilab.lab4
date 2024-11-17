package com.pokemonapp.di

import androidx.room.Room
import com.pokemonapp.data.ServerApi
import com.pokemonapp.data.db.PokemonDatabase
import com.pokemonapp.ui.screens.menu.MenuScreenViewModel
import com.pokemonapp.ui.screens.poke.PokemonScreenViewModel
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import org.koin.android.ext.koin.androidContext
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

private const val BASE_URL = "https://pokeapi.co"

val appModule = module {
    single {
        Room.databaseBuilder(androidContext(), PokemonDatabase::class.java, "PokemonDatabase")
            .fallbackToDestructiveMigration()
            .build()
    }
    single { get<PokemonDatabase>().pokemonDao() }

    single<ServerApi> {
        val client = OkHttpClient()
        val interceptor = HttpLoggingInterceptor().setLevel(HttpLoggingInterceptor.Level.BODY)
        val clientBuilder: OkHttpClient.Builder = client.newBuilder().addInterceptor(interceptor)

        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .client(clientBuilder.build())
            .build()
            .create(ServerApi::class.java)
    }
    viewModel {  MenuScreenViewModel(get(), get()) }
    viewModel {  PokemonScreenViewModel(get()) }
}
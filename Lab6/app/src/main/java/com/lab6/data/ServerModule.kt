package com.lab6.data

import com.lab6.data.entity.response.WeatherForecastResponse
import com.lab6.data.entity.response.WeatherResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface ServerApi {
    @GET("/data/2.5/weather")
    suspend fun getCurrentWeather(
        @Query("q") cityName: String,
        @Query("units") units: String = "metric",
        @Query("appid") apiId: String = "1418a48ad0680883e6a31f6fba3ca30e"
    ): WeatherResponse

    @GET("/data/2.5/forecast")
    suspend fun getWeatherForecast(
        @Query("q") cityName: String,
        @Query("units") units: String = "metric",
        @Query("appid") apiId: String = "1418a48ad0680883e6a31f6fba3ca30e",
    ): WeatherForecastResponse
}
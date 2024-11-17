package com.lab6.data.entity.response

import com.lab6.data.entity.Coordinates
import com.lab6.data.entity.WeatherMain

data class WeatherResponse(
    val name: String,
    val coord: Coordinates,
    val main: WeatherMain
)


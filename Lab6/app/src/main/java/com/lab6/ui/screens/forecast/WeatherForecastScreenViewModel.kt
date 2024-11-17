package com.lab6.ui.screens.forecast

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.lab6.data.ServerApi
import com.lab6.data.entity.response.WeatherForecastResponse
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class WeatherForecastScreenViewModel(
    private val serverModule: ServerApi,
    private val cityName: String
) : ViewModel() {

    private val _weatherForecastResponseStateFlow = MutableStateFlow<WeatherForecastResponse?>(null)
    val weatherForecastResponseStateFlow: StateFlow<WeatherForecastResponse?>
        get() = _weatherForecastResponseStateFlow

    init {
        viewModelScope.launch {
            try {
                val weatherForecastResponse = serverModule.getWeatherForecast(
                    cityName = cityName
                )
                Log.e("WeatherForecastScreenViewModel", "$weatherForecastResponse")
                _weatherForecastResponseStateFlow.value = weatherForecastResponse
            } catch (e: Exception) {
                Log.e("WeatherScreenViewModel", "Error", e)
            }

        }
    }
}
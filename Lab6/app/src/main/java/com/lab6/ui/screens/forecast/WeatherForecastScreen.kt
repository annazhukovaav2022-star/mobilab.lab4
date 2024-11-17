package com.lab6.ui.screens.forecast

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.lab6.R
import com.lab6.ui.components.WeatherMainCustomView
import org.koin.androidx.compose.getViewModel
import org.koin.core.parameter.parametersOf
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WeatherForecastScreen(
    cityName: String,
    viewModel: WeatherForecastScreenViewModel = getViewModel() { parametersOf(cityName) }
) {
    val weatherForecastResponseState = viewModel.weatherForecastResponseStateFlow.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                modifier = Modifier
                    .background(Color.White)
                    .padding(end = 10.dp, top = 10.dp, bottom = 10.dp),
                title = {
                    Text(
                        text = "Weather Forecast Screen",
                        fontSize = 25.sp,
                        color = Color.White,
                        modifier = Modifier
                            .background(colorResource(id = R.color.pink))
                            .padding(horizontal = 50.dp, vertical = 10.dp)
                            .fillMaxWidth()
                    )
                }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .background(Color(0xFFECEFF1))
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(25.dp)
                    .background(Color.White),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = "City: ${weatherForecastResponseState.value?.name ?: cityName}",
                    fontSize = 20.sp,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(start = 15.dp, top = 15.dp)
                )
                weatherForecastResponseState.value?.list?.let { weatherForecastList ->
                    LazyColumn {
                        items(weatherForecastList) { weatherForecast ->
                            Text(
                                text = "Date: ${
                                    SimpleDateFormat(
                                        "dd-MM-yyyy HH:mm",
                                        Locale.getDefault()
                                    ).format(Date(weatherForecast.dt * 1000))
                                }",
                                fontSize = 20.sp,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(start = 15.dp, end = 15.dp, top = 15.dp)
                            )
                            WeatherMainCustomView(weatherMain = weatherForecast.main)
                        }
                    }
                }
            }
        }
    }
}

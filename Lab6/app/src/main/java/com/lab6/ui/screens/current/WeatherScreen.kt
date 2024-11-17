package com.lab6.ui.screens.current

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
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

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WeatherScreen(
    cityName: String,
    viewModel: WeatherScreenViewModel = getViewModel { parametersOf(cityName) }
) {
    val weatherResponseState = viewModel.weatherResponseStateFlow.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                modifier = Modifier
                    .background(Color.White)
                    .padding(end = 10.dp, top = 10.dp, bottom = 10.dp),
                title = {
                    Text(
                        text = "Weather Screen",
                        fontSize = 25.sp,
                        color = Color.White,
                        modifier = Modifier
                            .background(colorResource(id = R.color.pink))
                            .padding(horizontal = 80.dp, vertical = 10.dp)
                            .fillMaxWidth()
                    )
                }
            )
        }
    ) {innerPadding ->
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
                    text = "City: ${weatherResponseState.value?.name ?: cityName}",
                    fontSize = 20.sp,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(start = 15.dp, top = 15.dp)
                )
                Text(
                    text = "Coordinates: lat=${weatherResponseState.value?.coord?.lat}, lon=${weatherResponseState.value?.coord?.lon}",
                    fontSize = 20.sp,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(start = 15.dp, end = 15.dp, top = 10.dp)
                )
                weatherResponseState.value?.main?.let { weatherMain ->
                    WeatherMainCustomView(weatherMain = weatherMain)
                }
            }
        }
    }
}
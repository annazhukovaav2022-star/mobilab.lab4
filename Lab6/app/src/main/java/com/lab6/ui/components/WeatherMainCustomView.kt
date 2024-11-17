package com.lab6.ui.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.lab6.data.entity.WeatherMain

@Composable
fun WeatherMainCustomView(weatherMain: WeatherMain, modifier: Modifier = Modifier) {
    Card(modifier = modifier.padding(15.dp))
    {
        Column(modifier = Modifier.padding(5.dp))
        {
            Text(
                "temperature: ${weatherMain.temp}",
                fontSize = 15.sp,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = 10.dp, top = 10.dp)
            )
            Text(
                "feels like: ${weatherMain.feels_like}",
                fontSize = 15.sp,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = 10.dp, top = 10.dp)
            )
            Text(
                "humidity: ${weatherMain.humidity}",
                fontSize = 15.sp,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = 10.dp, top = 10.dp)
            )
            Text(
                "pressure: ${weatherMain.pressure}",
                fontSize = 15.sp,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = 10.dp, top = 10.dp, bottom = 10.dp)
            )
        }
    }
}

@Preview
@Composable
private fun WeatherMainCustomViewPreview() {
    WeatherMainCustomView(
        weatherMain = WeatherMain(
            temp = 322.0,
            feels_like = 321.0,
            pressure = 322,
            humidity = 322
        )
    )
}
package com.lab3.ui.screens.placesList

import android.annotation.SuppressLint
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.lab3.data.ItemsData

@SuppressLint("RememberReturnType")
@Composable
fun PlacesListScreen(navController: NavController) {
    val places = remember { ItemsData.getPlaces() }
    val context = LocalContext.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFECEFF1))
    ) {
        Text(
            text = "Популярні туристичні напрямки в Україні",
            fontSize = 20.sp,
            color = Color.White,
            modifier = Modifier
                .background(Color.Black)
                .padding(horizontal = 8.dp, vertical = 20.dp)
                .fillMaxWidth()
        )
        LazyColumn (
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier
                .padding(16.dp)
                .weight(1f)
        ) {
            items(places.size) { index ->
                val place = places[index]
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(8.dp)
                        .background(Color.White),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = place.name,
                        fontSize = 17.sp,
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable {
                                navController.navigate("placeDetails/${place.id}")
                            }
                            .padding(top = 27.dp, start = 27.dp)
                    )

                    val imageResId = context.resources.getIdentifier(
                        "city_${place.id}", "drawable", context.packageName
                    )
                    if (imageResId != 0) {
                        Image(
                            painter = painterResource(id = imageResId),
                            contentDescription = place.name,
                            modifier = Modifier
                                .padding(27.dp)
                        )
                    }
                }
            }
        }
    }
}

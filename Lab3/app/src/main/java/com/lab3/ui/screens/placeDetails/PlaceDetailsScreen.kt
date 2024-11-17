package com.lab3.ui.screens.placeDetails

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.lab3.data.ItemsData

@Composable
fun PlaceDetailsScreen(navController: NavController, placeId: String?) {
    val place = ItemsData.getPlaceById(placeId)
    val context = LocalContext.current

    if (place != null) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFFECEFF1))
        ) {
            val imageResId = context.resources.getIdentifier(
                "city_${place.id}", "drawable", context.packageName
            )
            if (imageResId != 0) {
                Image(
                    painter = painterResource(id = imageResId),
                    contentDescription = place.name,
                    modifier = Modifier
                        .padding(horizontal = 50.dp, vertical = 30.dp)
                        .align(Alignment.CenterHorizontally)
                )
            }

            Text(
                text = place.name,
                fontSize = 20.sp,
                color = Color.Black,
                modifier = Modifier
                    .background(Color.White)
                    .padding(start = 50.dp, top = 8.dp, bottom = 8.dp)
                    .fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(20.dp))

            Text(
                text = place.description,
                fontSize = 17.sp,
                color = Color.Black,
                modifier = Modifier
                    .padding(start = 50.dp, end = 50.dp)
                    .fillMaxWidth()
            )
        }
    }
}


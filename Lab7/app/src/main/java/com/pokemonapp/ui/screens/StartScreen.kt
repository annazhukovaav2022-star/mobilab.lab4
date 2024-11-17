package com.pokemonapp.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.offset
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.pokemonapp.R
import kotlinx.coroutines.delay

@Composable
fun StartScreen(
    onMenu: () -> Unit)
{
    val textWidth = 100.dp
    val screenWidth = LocalConfiguration.current.screenWidthDp.dp

    val textWidthPx = with(LocalDensity.current) { textWidth.toPx() }
    val screenWidthPx = with(LocalDensity.current) { screenWidth.toPx() }

    var offsetX by remember { mutableStateOf(-textWidthPx) }

    Box(
        modifier = Modifier
            .fillMaxSize()
    ) {
        Image(
            painter = painterResource(id = R.drawable.start),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .fillMaxSize()
                .align(Alignment.TopCenter)
                .clickable { onMenu() }
        )
        Text(
            text = "Tap the screen",
            fontSize = 24.sp,
            color = Color.White,
            modifier = Modifier
                .offset(x = offsetX.dp)
                .align(Alignment.Center)
        )
        LaunchedEffect(Unit) {
            while (true) {
                offsetX += 4f
                if (offsetX > screenWidthPx) {
                    offsetX = -textWidthPx
                }
                delay(5)
            }
        }
    }
}
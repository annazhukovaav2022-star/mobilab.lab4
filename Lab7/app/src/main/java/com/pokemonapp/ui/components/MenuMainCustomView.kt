package com.pokemonapp.ui.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.pokemonapp.data.entity.MenuMain

@Composable
fun MenuMainCustomView(
    menuMain: MenuMain,
    modifier: Modifier = Modifier,
    onPokemon: (Int) -> Unit
) {
    Card(
        modifier = modifier
            .padding(15.dp)
    ) {
        Column(
            modifier = Modifier.padding(5.dp)
        ) {
            AsyncImage(
                model = "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/other/home/${menuMain.id}.png",
                //model = "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/other/official-artwork/${menuMain.id}.png",
                contentDescription = null,
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { onPokemon(menuMain.id) }
            )
            Text(
                "№ ${menuMain.id}",
                fontSize = 15.sp,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = 10.dp, top = 10.dp)
            )
            Text(
                "Name: ${menuMain.name}",
                fontSize = 15.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = 10.dp, bottom = 10.dp)
            )
        }
    }
}

@Preview
@Composable
private fun MenuMainCustomViewPreview() {
    MenuMainCustomView(
        menuMain = MenuMain(
            id = 1,
            name = "",
            front_default = ""
        ),
        onPokemon = {}
    )
}
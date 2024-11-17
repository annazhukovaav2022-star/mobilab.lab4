package com.pokemonapp.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.pokemonapp.R
import com.pokemonapp.data.entity.PokemonMain
import com.pokemonapp.data.entity.Stat
import com.pokemonapp.data.entity.StatDetail
import com.pokemonapp.data.entity.Type
import com.pokemonapp.data.entity.TypeDetail

@Composable
fun PokemonMainCustomView(
    pokemonMain: PokemonMain,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.padding(15.dp)
    ) {
        LazyColumn(
            modifier = Modifier.padding(10.dp)
        ) {
            item {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                ) {
                    Text(
                        "№: ${pokemonMain.id}",
                        fontSize = 20.sp,
                        modifier = Modifier
                            .padding(top = 10.dp)
                            .align(Alignment.CenterHorizontally)
                    )
                    Text(
                        "Name: ${pokemonMain.name}",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier
                            .padding(top = 5.dp)
                            .align(Alignment.CenterHorizontally)
                    )
                    AsyncImage(
                        model = "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/other/home/${pokemonMain.id}.png",
                        contentDescription = null,
                        modifier = Modifier
                            .size(200.dp)
                            .fillMaxWidth()
                            .align(Alignment.CenterHorizontally)
                    )
                }

                Column(
                    modifier = Modifier
                        .padding(10.dp),
                ) {
                    Text(
                        "Height: ${pokemonMain.height}",
                        fontSize = 15.sp,
                        modifier = Modifier
                            .padding(top = 10.dp)
                    )
                    Text(
                        "Weight: ${pokemonMain.weight}",
                        fontSize = 15.sp,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(bottom = 10.dp)
                    )
                }

                Column(
                    modifier = Modifier
                        .padding(10.dp)
                        .fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "Stats",
                        fontWeight = FontWeight.Bold,
                        fontSize = 20.sp,
                        modifier = Modifier
                            .padding(bottom = 20.dp)
                    )

                    val maxStatValue = 255
                    val statColors = listOf(
                        Color.Red, colorResource(id = R.color.orange), Color.Yellow, Color.Green, Color.Blue, Color.Magenta
                    )

                    Row(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.Bottom
                    ) {
                        pokemonMain.stats.forEachIndexed { index, stat ->
                            val barHeight = (stat.base_stat.toFloat() / maxStatValue) * 150f
                            Column(
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                Box(
                                    modifier = Modifier
                                        .width(45.dp)
                                        .height(barHeight.dp)
                                        .background(statColors.getOrElse(index) { Color.Gray })
                                )
                                Text(
                                    text = "${index + 1}",
                                    fontSize = 10.sp,
                                    modifier = Modifier.padding(top = 2.dp)
                                )
                            }
                        }
                    }
                }

                Column(
                    modifier = Modifier
                        .padding(10.dp)
                        .fillMaxWidth()
                ) {
                    pokemonMain.stats.forEachIndexed { index, stat ->
                        Text(
                            text = "${index + 1}. ${stat.stat.name.capitalize()}: ${stat.base_stat}",
                            fontSize = 15.sp
                        )
                    }
                }

                Column(
                    modifier = Modifier
                        .padding(10.dp)
                        .fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "Type",
                        fontWeight = FontWeight.Bold,
                        fontSize = 20.sp,
                            modifier = Modifier
                                .padding(bottom = 20.dp)
                    )
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(15.dp)
                    ) {
                        pokemonMain.types.forEach { type ->
                            Text(
                                text = "${type.type.name.capitalize()}",
                                color = Color.White,
                                fontSize = 15.sp,
                                modifier = Modifier
                                    .background(colorResource(id = R.color.red))
                                    .padding(top = 5.dp, bottom = 5.dp, start = 50.dp, end = 50.dp)
                            )
                        }
                    }
                }
            }
        }
    }
}

@Preview
@Composable
private fun PokemonMainCustomViewPreview() {
    PokemonMainCustomView(
        pokemonMain = PokemonMain(
            id = 1,
            name = "",
            height = 1,
            weight = 1,
            front_default = "",
            stats = listOf(
                Stat(stat = StatDetail(name = ""), base_stat = 1),
                Stat(stat = StatDetail(name = ""), base_stat = 1),
                Stat(stat = StatDetail(name = ""), base_stat = 1),
                Stat(stat = StatDetail(name = ""), base_stat = 1),
                Stat(stat = StatDetail(name = ""), base_stat = 1),
                Stat(stat = StatDetail(name = ""), base_stat = 1)
            ),
            types = listOf(
                Type(type = TypeDetail(name = ""))
            )
        )
    )
}

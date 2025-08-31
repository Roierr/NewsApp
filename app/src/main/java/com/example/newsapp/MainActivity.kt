package com.example.newsapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width

import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AddCircle
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color

import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.newsapp.ui.theme.NewsAppTheme
import com.example.newsapp.composables.NewsCards
import com.example.newsapp.composables.Noticia
import com.example.newsapp.composables.WorldNewsCard


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            NewsAppTheme {
                // Para mostrar en el emulador, simplemente llama a tu Composable principal aquí.
                // Scaffold ya no es necesario aquí si MainScreen maneja su propio Scaffold o si no lo necesitas.
                MainScreen()
            }
        }
    }
}

@Composable
fun MainScreen(){
    Column(modifier = Modifier
        .fillMaxSize()
        .padding(15.dp)
    ) {

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp)
        ) {
            OutlinedTextField(
                value = "",
                onValueChange = {},
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp),
                shape = RoundedCornerShape(20.dp),
                placeholder = {
                    Text(text = "Buscar =)",
                        fontWeight = FontWeight.ExtraBold,
                        modifier = Modifier
                            .align(Alignment.CenterVertically)
                    )},
                leadingIcon =  {
                    Icon(
                        imageVector = Icons.Default.AddCircle,
                        contentDescription = "ADD",
                        modifier = Modifier
                            .align(Alignment.CenterVertically)

                    )

                }
            )
        }
        //ROW de SECCIONES
        var selectedTabIndex by remember { mutableStateOf(0) }
        val tabs = listOf("Noticias", "Eventos", "Clima")
        Row (
            modifier = Modifier
                .fillMaxWidth()
                .padding(15.dp),
                horizontalArrangement = Arrangement.SpaceEvenly
        ){
            tabs.forEachIndexed { index, title ->
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier.clickable(enabled = index == 0) { selectedTabIndex = index }
                ) {
                    Text(
                        text = title,
                        fontWeight = FontWeight.ExtraBold,
                        fontSize =25.sp,
                        color = if (selectedTabIndex == index) Color.Black else Color.Gray
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    if (selectedTabIndex == index) {
                        Box(
                            modifier = Modifier
                                .width(50.dp)
                                .height(5.dp)
                                .background(Color.Magenta, shape = RoundedCornerShape(1.5.dp))
                        )
                    } else {
                        Spacer(modifier = Modifier.height(3.dp))
                    }
                }

            }
        }

        //ULTIMAS NOTICIAS
        Text(text = "Ultimas Noticias",
            fontWeight = FontWeight.ExtraBold,
            fontSize = 25.sp,
            modifier = Modifier
                .padding(vertical = 15.dp)
        )


        val noticias = listOf(
            Noticia("Se filtro el nuevo modelo del Iphone 18!!! pero... la gente lo odia?", "10/01/2023"),
            Noticia("Cientificos de la Universidad Panamericana de Ecuador descubren la cura de la calvicie!!!", "11/01/2023"),
            Noticia("Peru es el pais mas rico del mundo!!!", "12/01/2023"),
        )
        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            contentPadding = PaddingValues(horizontal =0.dp)
        ) {
            items(noticias.size) { idx ->
                NewsCards(noticia = noticias[idx])
            }
        }



        //ALREDEDOR DEL MUNDO
        Text(text = "Alrededor del Mundo",
            fontWeight = FontWeight.ExtraBold,
            fontSize = 25.sp,
            modifier = Modifier
                .padding(vertical = 15.dp)
        )
        val mundoNoticias = listOf(
            Noticia("Descubren agua en Marte", "14/01/2023"),
            Noticia("Nueva especie encontrada en el Amazonas", "15/01/2023"),
            Noticia("Crisis energética en Europa", "16/01/2023"),
            Noticia("Avance en inteligencia artificial", "17/01/2023"),
        )
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            modifier = Modifier
                .fillMaxSize()
                .padding(8.dp),
            horizontalArrangement = Arrangement.spacedBy(14.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp),

        ) {
            items(items = mundoNoticias) { noticiaItem ->
                WorldNewsCard(noticia = noticiaItem)
            }
        }


    }
}



@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    NewsAppTheme {
        MainScreen()

    }
}
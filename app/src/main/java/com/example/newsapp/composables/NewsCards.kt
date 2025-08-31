package com.example.newsapp.composables

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ModifierLocalBeyondBoundsLayout
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.em
import androidx.compose.ui.unit.sp


//val noticias = listOf(
//    Noticia("Se filtro el nuevo modelo del Iphone 18!!!", "10/01/2023"),
//    Noticia("Cientificos de la Universidad Panamericana de Ecuador descubren la cura de la calvicie!!!", "11/01/2023"),
//    Noticia("Noticia 3", "12/01/2023"),
//    Noticia("Noticia 4", "13/01/2023")
//)
data class Noticia( val titulo: String, val fecha: String)
//Una data class es una clase que solo contiene datos y no tiene ninguna funcionalidad adicional.


@Composable
fun NewsCards (noticia: Noticia){
    Card(
        modifier = Modifier

            .width(300.dp)
            .height(200.dp)
            .padding( 8.dp),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFF592DFA)
        )
    ) {
        Column(modifier = Modifier
            .fillMaxSize()
            .padding(15.dp),
            verticalArrangement = Arrangement.Bottom

        ) {
            Text(text = noticia.titulo,
                fontWeight = FontWeight.ExtraBold,
                color = Color.White,
                fontSize = 25.sp,
                lineHeight = 0.85.em // Ajusta este valor para controlar el espacio entre párrafos

            )
            Text(text = noticia.fecha,
                modifier = Modifier
                    .padding(top = 5.dp),
                fontSize = 10.sp,
                color = Color.White,
                fontWeight = FontWeight.ExtraBold,


            )
        }

    }
}

@Preview(showBackground = true)
@Composable
fun NewsPreview(){
    NewsCards(noticia = Noticia("Se filtro el nuevo modelo del Iphone 18!!!", "10/01/2023"))
}

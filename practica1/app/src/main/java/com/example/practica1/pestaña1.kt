// ✨ CORRECCIÓN PRINCIPAL: El paquete debe ser 'com.example.practica1'
package com.example.practica1

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
// Esta importación ya es correcta, ¡muy bien!
import com.example.practica1.R

@Composable
fun Pestaña1() {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF2E2E48)),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.padding(horizontal = 16.dp) // Añadido para que el texto no toque los bordes
        ) {

            Image(

                painter = painterResource(R.drawable.images),
                contentDescription = "Imagen de fútbol",
                modifier = Modifier
                    .fillMaxWidth()
                    .height(250.dp), // Quité el padding de aquí para que ocupe todo el ancho
                contentScale = ContentScale.Crop
            )

            Spacer(modifier = Modifier.height(20.dp))

            Text(
                text = "⚽ Bienvenido a la app de fútbol",
                color = Color.White,
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Explora noticias, equipos y partidos destacados.",
                color = Color.LightGray,
                fontSize = 16.sp
            )
        }
    }
}

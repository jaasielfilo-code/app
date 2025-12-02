package com.example.tarea

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp

@Composable
fun InicioScreen() {
    // Usamos un Box para poder poner el fondo de imagen
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center // Centramos el contenido del Box
    ) {
        // 👇 1. IMAGEN DE FONDO 👇
        // La imagen ocupa toda la pantalla y se estira para cubrirla (ContentScale.Crop).
        Image(
            painter = painterResource(id = R.drawable.italia), // ¡ASEGÚRATE DE QUE ESTE NOMBRE COINCIDA CON TU IMAGEN!
            contentDescription = "Fondo de Italia",
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop // Esto asegura que la imagen cubra todo el espacio sin deformarse
        )

        // 👇 2. CONTENIDO SOBRE LA IMAGEN 👇
        // He añadido un Surface semitransparente para que el texto sea más legible.
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .padding(32.dp), // Damos más espacio para que no quede pegado a los bordes
            color = Color.Black.copy(alpha = 0.5f), // Fondo negro con 50% de transparencia
            shape = MaterialTheme.shapes.medium // Bordes redondeados
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "Benvenuto!",
                    style = MaterialTheme.typography.headlineLarge,
                    color = Color.White, // Cambiamos el color a blanco para que contraste con el fondo oscuro
                    textAlign = TextAlign.Center
                )
                Spacer(Modifier.height(16.dp))
                Text(
                    text = "Tu guía personal para descubrir las maravillas de Italia.\nUsa el menú lateral para explorar.",
                    style = MaterialTheme.typography.bodyLarge,
                    color = Color.White, // También en blanco
                    textAlign = TextAlign.Center
                )
            }
        }
    }
}

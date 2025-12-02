// ✨ CORRECCIÓN 1: El paquete debe ser 'com.example.practica1.ui.theme'
package com.example.practica1.ui.theme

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
// ✨ CORRECCIÓN 2: Importar la clase R correcta para acceder a las imágenes
import com.example.practica1.R

@Composable
fun Pestana2() {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF1F1B24)), // Fondo oscuro para la pantalla de ajustes
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.padding(16.dp)
        ) {
            Image(
                painter = painterResource(id = R.drawable.descarga),
                contentDescription = "Icono de Ajustes",
                modifier = Modifier
                    .size(150.dp), // Un tamaño fijo para un icono o imagen decorativa
                contentScale = ContentScale.Fit // 'Fit' para que la imagen se vea completa sin cortarse
            )

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                "⚙ Pantalla de Ajustes",
                color = Color.White,
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                "Aquí podrás configurar tus preferencias.",
                color = Color.LightGray,
                fontSize = 16.sp
            )
        }
    }
}

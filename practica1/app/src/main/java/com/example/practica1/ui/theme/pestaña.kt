package com.example.tarea

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun Pestana() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF3E1E68))
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            "🎮 Lista de Juegos Populares",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = Color.White
        )
        Spacer(Modifier.height(16.dp))
        JuegoItem("The Legend of Zelda: Tears of the Kingdom")
        JuegoItem("God of War: Ragnarök")
        JuegoItem("Cyberpunk 2077")
        JuegoItem("GTA VI (Próximamente)")
    }
}

@Composable
fun JuegoItem(nombre: String) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF5A4FCF))
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(nombre, color = Color.White, fontSize = 18.sp)
        }
    }
}
package com.example.tarea

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController

// Usamos el ID para la navegación
data class Lugar(val id: String, val nombre: String, val descripcionCorta: String, val imagenResId: Int)

// Datos de Lugares
val lugaresData = listOf(
    Lugar("coliseo", "Coliseo de Roma", "Símbolo del Imperio Romano.", R.drawable.lugar_roma),
    Lugar("venecia", "Canales de Venecia", "Paseos en góndola inolvidables.", R.drawable.lugar_venecia),
    Lugar("florencia", "Catedral de Florencia", "Cúpula de Brunelleschi.", R.drawable.lugar_florencia),
    Lugar("milan", "Duomo de Milán", "Majestuosa catedral gótica.", R.drawable.lugar_milan)
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LugaresScreen(navController: NavHostController) {
    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Text("Lugares Imperdibles", style = MaterialTheme.typography.headlineMedium, modifier = Modifier.padding(bottom = 8.dp))
        }
        items(lugaresData) { lugar ->
            Card(
                modifier = Modifier.fillMaxWidth(),
                elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
                onClick = { navController.navigate("lugar_detalle/${lugar.id}") } // Navegación al detalle
            ) {
                Column {
                    Image(
                        painter = painterResource(id = lugar.imagenResId),
                        contentDescription = lugar.nombre,
                        modifier = Modifier.fillMaxWidth().height(150.dp),
                        contentScale = ContentScale.Crop
                    )
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(text = lugar.nombre, style = MaterialTheme.typography.titleLarge)
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(text = lugar.descripcionCorta, style = MaterialTheme.typography.bodyMedium)
                    }
                }
            }
        }
    }
}

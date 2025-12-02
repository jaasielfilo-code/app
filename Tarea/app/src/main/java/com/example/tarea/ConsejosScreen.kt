package com.example.tarea

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController

data class Consejo(val id: String, val titulo: String, val resumen: String, val imagenResId: Int)

val consejosData = listOf(
    Consejo("frases", "Aprende Frases Básicas", "Un 'grazie' te abrirá puertas.", R.drawable.frase),
    Consejo("transporte", "Usa el Transporte Público", "Eficiente y económico en ciudades.", R.drawable.transporte),
    Consejo("seguridad", "Cuidado con los Carteristas", "Mantén tus pertenencias a la vista.", R.drawable.seguridad)
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ConsejosScreen(navController: NavHostController) {
    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Text("Consejos para tu Viaje", style = MaterialTheme.typography.headlineMedium, modifier = Modifier.padding(bottom = 8.dp))
        }
        items(consejosData) { consejo ->
            Card(
                modifier = Modifier.fillMaxWidth(),
                elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
                onClick = { navController.navigate("consejo_detalle/${consejo.id}") }
            ) {
                Column {
                    Image(
                        painter = painterResource(id = consejo.imagenResId),
                        contentDescription = consejo.titulo,
                        modifier = Modifier.fillMaxWidth().height(150.dp),
                        contentScale = ContentScale.Crop
                    )
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(text = consejo.titulo, style = MaterialTheme.typography.titleLarge)
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(text = consejo.resumen, style = MaterialTheme.typography.bodyMedium)
                    }
                }
            }
        }
    }
}

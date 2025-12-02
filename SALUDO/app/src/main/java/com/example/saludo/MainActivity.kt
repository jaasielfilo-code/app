package com.example.saludo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.tooling.preview.Preview


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
           SaludoApp()
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SaludoApp() {
    // Estado mutable para guardar el texto del saludo
    var mensaje by remember { mutableStateOf("¡Hola, estudiante!") }
// Estructura de la pantalla
    Scaffold(
        topBar = {
            TopAppBar(title = { Text("App de Saludo") })
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = mensaje,
                fontSize = 24.sp,
                color = MaterialTheme.colorScheme.primary
            )
            Spacer(modifier = Modifier.height(24.dp))
            Button(onClick = { mensaje = "¡Que tengas un gran día!" }) {
                Text("Cambiar saludo")
            }
        }
    }
}
@Preview(showBackground = true)
@Composable
fun SaludoAppPreview() {
    SaludoApp()}
// ✨ CORRECCIÓN1: El paquete debe coincidir con la ubicación del archivo.
package com.example.practica1

import android.net.http.SslCertificate.restoreState
import android.net.http.SslCertificate.saveState
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
// ✨ CORRECCIÓN 2: Importar el tema correcto de tu proyecto.
import com.example.practica1.ui.theme.Practica1Theme

// ✨ CORRECCIÓN 3: El nombre de la clase debe ser MainActivity.
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            // Usa el tema de "practica1"
            Practica1Theme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    AppPrincipal()
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppPrincipal() {
    val navController = rememberNavController()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("App de Pestañas", color = Color.White) },
                colors = TopAppBarDefaults.mediumTopAppBarColors(
                    containerColor = Color(0xFF1E1E2C)
                )
            )
        },
        bottomBar = { BarraInferior(navController) }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = "pestana1",
            modifier = Modifier.padding(innerPadding)
        ) {
            composable("pestana1") { Pestana1() }
            composable("pestana") { Pestana() }
            composable("pestana2") { Pestana2() }
        }
    }
}

@Composable
fun BarraInferior(navController: NavHostController) {
    val items = listOf(
        NavegacionItem("Inicio", "pestana1", Icons.Filled.Home),
        NavegacionItem("Juegos", "pestana", Icons.Filled.List),
        NavegacionItem("Ajustes", "pestana2", Icons.Filled.Settings)
    )

    NavigationBar(containerColor = Color(0xFF1E1E2C)) {
        val navBackStackEntry by navController.currentBackStackEntryAsState()
        val rutaActual = navBackStackEntry?.destination?.route

        items.forEach { item ->
            NavigationBarItem(
                selected = rutaActual == item.ruta,
                onClick = {
                    navController.navigate(item.ruta) {
                        popUpTo(navController.graph.findStartDestination().id) {
                            saveState = true
                        }
                        var launchSingleTop = true
                        restoreState = true
                    }
                },
                icon = { Icon(item.icono, contentDescription = item.nombre) },
                label = { Text(item.nombre) },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = Color.Cyan,
                    selectedTextColor = Color.Cyan,
                    unselectedIconColor = Color.Gray,
                    unselectedTextColor = Color.Gray,
                    indicatorColor = Color(0xFF2E2E48)
                )
            )
        }
    }
}



data class NavegacionItem(
    val nombre: String,
    val ruta: String,
    val icono: ImageVector
)

// ✨ CORRECCIÓN 4: He añadido versiones básicas de las pantallas que faltaban.
//    Puedes mover cada una a su propio archivo .kt si lo prefieres.

@Composable
fun Pestana1() {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Text("Pantalla de Inicio (Pestaña 1)")
    }
}

@Composable
fun Pestana() {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Text("Pantalla de Juegos (Pestaña 2)")
    }
}

@Composable
fun Pestana2() {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Text("Pantalla de Ajustes (Pestaña 3)")
    }
}

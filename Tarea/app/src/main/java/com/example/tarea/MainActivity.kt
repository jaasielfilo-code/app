package com.example.tarea

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import com.example.tarea.ui.UserScreen
import androidx.compose.material3.*
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation.NavType
import androidx.navigation.compose.*
import androidx.navigation.navArgument
import com.example.tarea.ui.theme.AppTheme
import kotlinx.coroutines.launch

// --- Definición de Colores ---
val BlancoHueso = Color(0xFFF5F5DC)
val GrisClaroFondo = Color(0xFFEEEEEE)

// --- Estructuras de Datos ---
data class MenuItem(val route: String, val title: String, val icon: ImageVector)
enum class ScreenType { LUGAR, COMIDA, CONSEJO }

@OptIn(ExperimentalMaterial3Api::class)
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            AppTheme { // Asegúrate que tu tema envuelve todo
                val navController = rememberNavController()
                val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
                val scope = rememberCoroutineScope()

                val menuItems = listOf(
                    MenuItem("inicio", "Inicio", Icons.Default.Home),
                    MenuItem("lugares", "Lugares", Icons.Default.Place),
                    MenuItem("comida", "Comida", Icons.Default.Restaurant),
                    MenuItem("consejos", "Consejos", Icons.Default.Info),
                    MenuItem("usuarios", "Usuarios (Admin)", Icons.Default.People)
                )

                Box(modifier = Modifier.fillMaxSize().background(Brush.verticalGradient(listOf(BlancoHueso, GrisClaroFondo)))) {
                    ModalNavigationDrawer(
                        drawerState = drawerState,
                        drawerContent = {
                            ModalDrawerSheet {
                                val currentRoute = navController.currentBackStackEntryAsState().value?.destination?.route
                                menuItems.forEach { item ->
                                    NavigationDrawerItem(
                                        label = { Text(item.title) },
                                        icon = { Icon(item.icon, contentDescription = item.title) },
                                        selected = currentRoute == item.route,
                                        onClick = {
                                            scope.launch { drawerState.close() }
                                            navController.navigate(item.route) { launchSingleTop = true }
                                        }
                                    )
                                }
                            }
                        }
                    ) {
                        Scaffold(
                            topBar = {
                                TopAppBar(
                                    title = { Text("Guida d'Italia 🇮🇹") },
                                    navigationIcon = {
                                        IconButton(onClick = { scope.launch { drawerState.open() } }) {
                                            Icon(Icons.Filled.Menu, contentDescription = "Abrir Menú")
                                        }
                                    },
                                    colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.Transparent)
                                )
                            },
                            containerColor = Color.Transparent
                        ) { innerPadding ->
                            NavHost(navController = navController, startDestination = "inicio", modifier = Modifier.padding(innerPadding)) {
                                // Pantallas Principales
                                composable("inicio") { /* Tu InicioScreen() */ }
                                composable("lugares") { /* Tu LugaresScreen() */ }
                                composable("comida") { /* Tu ComidaScreen() */ }
                                composable("consejos") { /* Tu ConsejosScreen() */ }

                                composable("usuarios") {
                                    UserScreen()
                                }

                                // Pantallas de Detalle
                                composable("detalle/{type}/{id}", arguments = listOf(
                                    navArgument("type") { type = NavType.StringType },
                                    navArgument("id") { type = NavType.StringType }
                                )) { backStackEntry ->
                                    // ... tu lógica de DetailScreen
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
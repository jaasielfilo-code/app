package com.example.tarea

import android.os.Build
import androidx.compose.foundation.Image
import androidx.compose.foundation.isSystemInDarkTheme

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.example.tarea.ui.theme.Pink40
import com.example.tarea.ui.theme.Pink80
import com.example.tarea.ui.theme.Purple40
import com.example.tarea.ui.theme.Purple80
import com.example.tarea.ui.theme.PurpleGrey40
import com.example.tarea.ui.theme.PurpleGrey80
import com.example.tarea.ui.theme.Typography

data class Platillo(val id: String, val nombre: String, val descripcionCorta: String, val imagenResId: Int)

val comidaData = listOf(
    Platillo("pizza", "Pizza Napolitana", "La auténtica pizza de Italia.", R.drawable.pizza),
    Platillo("pasta", "Pasta Carbonara", "Cremosa y tradicional.", R.drawable.pasta),
    Platillo("lasagna", "Lasagna alla Bolognese", "Capas de sabor intenso.", R.drawable.lasania),
    Platillo("gelato", "Gelato Artesanal", "El postre perfecto.", R.drawable.gelato)
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ComidaScreen(navController: NavHostController) {
    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Text("Sabores de Italia", style = MaterialTheme.typography.headlineMedium, modifier = Modifier.padding(bottom = 8.dp))
        }
        items(comidaData) { platillo ->
            Card(
                modifier = Modifier.fillMaxWidth(),
                elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
                onClick = { navController.navigate("comida_detalle/${platillo.id}") }
            ) {
                Column {
                    Image(
                        painter = painterResource(id = platillo.imagenResId),
                        contentDescription = platillo.nombre,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(150.dp),
                        contentScale = ContentScale.Crop
                    )
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(text = platillo.nombre, style = MaterialTheme.typography.titleLarge)
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(text = platillo.descripcionCorta, style = MaterialTheme.typography.bodyMedium)
                    }
                }
            }
        }
    }
}

private val DarkColorScheme = darkColorScheme(
    primary = Purple80,
    secondary = PurpleGrey80,
    tertiary = Pink80
)

private val LightColorScheme = lightColorScheme(
    primary = Purple40,
    secondary = PurpleGrey40,
    tertiary = Pink40

    /* Other default colors to override
    background = Color(0xFFFFFBFE),
    surface = Color(0xFFFFFBFE),
    onPrimary = Color.White,
    onSecondary = Color.White,
    onTertiary = Color.White,
    onBackground = Color(0xFF1C1B1F),
    onSurface = Color(0xFF1C1B1F),
    */
)

@Composable
fun TareaTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    // Dynamic color is available on Android 12+
    dynamicColor: Boolean = true,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }

        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
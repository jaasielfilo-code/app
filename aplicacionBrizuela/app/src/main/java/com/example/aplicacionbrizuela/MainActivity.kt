package com.example.aplicacionbrizuela

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.aplicacionbrizuela.ui.theme.AplicacionBrizuelaTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            AplicacionBrizuelaTheme {
                // Usamos un Surface para darle un fondo a nuestra app
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    ContadorScreen() // Llamamos a nuestro nuevo Composable principal
                }
            }
        }
    }
}

@Composable
fun ContadorScreen() {
    // 1. Guardamos el estado del contador. `remember` hace que el valor no se pierda.
    // `mutableStateOf` permite que Compose "reaccione" a los cambios de valor.
    var contador by remember { mutableStateOf(0) }

    // 2. Definimos los límites del contador
    val limiteSuperior = 10
    val limiteInferior = -10

    // 3. Determinamos el color del texto basado en el valor del contador
    val colorDelNumero = when {
        contador > 0 -> Color(0xFF4CAF50) // Verde para números positivos
        contador < 0 -> Color(0xFFF44336) // Rojo para números negativos
        else -> Color.Black // Negro para el cero
    }

    // Usamos una Columna para apilar los elementos verticalmente
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center, // Centra todo verticalmente
        horizontalAlignment = Alignment.CenterHorizontally // Centra todo horizontalmente
    ) {
        Text(
            text = "Contador Numerico",
            fontSize = 32.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(24.dp)) // Un espacio vertical

        // El texto que muestra el número del contador
        Text(
            text = "$contador",
            fontSize = 48.sp,
            fontWeight = FontWeight.ExtraBold,
            color = colorDelNumero // Aplicamos el color dinámico
        )

        Spacer(modifier = Modifier.height(24.dp)) // Otro espacio vertical

        // Usamos una Fila para poner los botones uno al lado del otro
        Row {
            // Botón para disminuir
            Button(
                onClick = {
                    if (contador > limiteInferior) {
                        contador-- // Disminuye el valor
                    }
                },
                // 4. El botón se deshabilita si el contador llega al límite inferior
                enabled = contador > limiteInferior
            ) {
                Text(text = "-", fontSize = 24.sp)
            }

            Spacer(modifier = Modifier.width(16.dp)) // Un espacio horizontal entre botones

            // Botón para aumentar
            Button(
                onClick = {
                    if (contador < limiteSuperior) {
                        contador++ // Aumenta el valor
                    }
                },
                // 5. El botón se deshabilita si el contador llega al límite superior
                enabled = contador < limiteSuperior
            ) {
                Text(text = "+", fontSize = 24.sp)
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ContadorPreview() {
    AplicacionBrizuelaTheme {
        ContadorScreen()
    }
}

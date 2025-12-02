package com.example.appPipino

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.Divider
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.tooling.preview.Preview

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            CalculadoraPropinaApp_V3()
        }
    }
}

// 🔹 Función para calcular la propina
fun calcularPropina(monto: String, porcentaje: Int): Double {
    val montoDouble = monto.toDoubleOrNull() ?: 0.0
    return montoDouble * porcentaje / 100
}

@Composable
fun CalculadoraPropinaApp_V3() {
    var montoCuenta by remember { mutableStateOf("") }
    var propina by remember { mutableStateOf(0.0) }
    var porcentajeSeleccionado by remember { mutableStateOf(0) }

    // 🔹 Fondo con degradado diagonal y desenfoque suave
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush.linearGradient(
                    colors = listOf(Color(0xFFFFF9C4), Color(0xFFFFECB3))
                )
            )
            .blur(4.dp)
            .padding(18.dp)
    ) {
        // 🔹 Contenedor principal con clip y borde decorativo
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .align(Alignment.Center)
                .clip(RoundedCornerShape(28.dp))
                .border(
                    width = 3.dp,
                    brush = Brush.linearGradient(
                        listOf(Color(0xFFFFD54F), Color(0xFFFFA000))
                    ),
                    shape = RoundedCornerShape(28.dp)
                )
                .shadow(12.dp, RoundedCornerShape(28.dp))
                .background(Color.White.copy(alpha = 0.9f))
                .padding(26.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            // 🔹 Título con degradado en el texto
            Text(
                text = "🍯 Calculadora de Propinas",
                fontSize = 28.sp,
                fontWeight = FontWeight.ExtraBold,
                color = Color(0xFFFF8F00),
                modifier = Modifier
                    .graphicsLayer(rotationZ = -0.8f)
                    .shadow(6.dp)
            )

            // 🔹 Campo de texto con clip, sombra y borde interior
            OutlinedTextField(
                value = montoCuenta,
                onValueChange = { montoCuenta = it },
                label = { Text("Monto de la cuenta") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                singleLine = true,
                modifier = Modifier
                    .fillMaxWidth(0.9f)
                    .clip(RoundedCornerShape(20.dp))
                    .border(2.dp, Color(0xFFFFB300), RoundedCornerShape(20.dp))
                    .background(Color.White)
                    .shadow(5.dp)
            )

            // 🔹 Texto con inclinación y transparencia
            Text(
                text = "Selecciona tu porcentaje de propina:",
                fontWeight = FontWeight.SemiBold,
                color = Color(0xFFF57C00),
                modifier = Modifier
                    .graphicsLayer(rotationZ = 1.2f)
                    .alpha(0.85f)
            )

            // 🔹 Botones en dos filas (2 y 2) con sombra suave y rotación ligera
            val filas = listOf(listOf(10, 15), listOf(20, 25))
            Column(
                verticalArrangement = Arrangement.spacedBy(14.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                filas.forEachIndexed { index, fila ->
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(20.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        fila.forEach { porcentaje ->
                            Button(
                                onClick = {
                                    porcentajeSeleccionado = porcentaje
                                    propina = calcularPropina(montoCuenta, porcentaje)
                                },
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = if (porcentaje == porcentajeSeleccionado)
                                        Color(0xFFFF8F00)
                                    else Color(0xFFFFCC80)
                                ),
                                shape = RoundedCornerShape(40),
                                modifier = Modifier
                                    .size(80.dp)
                                    .graphicsLayer {
                                        rotationZ = if (index == 0) -3f else 3f
                                        shadowElevation = 10f
                                    }
                                    .shadow(10.dp, RoundedCornerShape(40))
                            ) {
                                Text(
                                    "$porcentaje%",
                                    color = Color.White,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }
                }
            }

            // 🔹 Caja del resultado con transparencia y efecto brillante
            if (propina > 0) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(16.dp))
                        .background(Color(0xFFFFF3E0))
                        .border(
                            2.dp,
                            brush = Brush.linearGradient(
                                listOf(Color(0xFFFFD54F), Color(0xFFFFB300))
                            ),
                            shape = RoundedCornerShape(16.dp)
                        )
                        .padding(16.dp)
                        .graphicsLayer {
                            rotationZ = -0.5f
                            shadowElevation = 8f
                        }
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(
                            text = "Propina: $%.2f".format(propina),
                            fontSize = 22.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFFF57C00)
                        )
                        val total = propina + (montoCuenta.toDoubleOrNull() ?: 0.0)
                        Text(
                            text = "Total a pagar: $%.2f".format(total),
                            fontSize = 18.sp,
                            color = Color.Black,
                            modifier = Modifier.padding(top = 6.dp)
                        )
                    }
                }
            }

            // 🔹 Separador con color cálido
            Divider(
                color = Color(0xFFFFE082),
                thickness = 2.dp,
                modifier = Modifier
                    .fillMaxWidth(0.7f)
                    .padding(vertical = 10.dp)
            )

            // 🔹 Texto final rotado y con sombra de color
            Text(
                text = "Hecho con ☀️ Jetpack Compose ☀️",
                fontSize = 14.sp,
                color = Color(0xFF6D4C41),
                modifier = Modifier
                    .graphicsLayer(rotationZ = 2f)
                    .shadow(4.dp)
                    .alpha(0.8f),
                textAlign = TextAlign.Center
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun CalculadoraPreview() {
    CalculadoraPropinaApp_V3()
}

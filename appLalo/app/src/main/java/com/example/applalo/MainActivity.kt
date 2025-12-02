package com.example.applalo

import androidx.compose.runtime.Composable
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.*
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity: ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            CalculadoraPropinaApp()
        }
    }
}

@Composable
fun CalculadoraPropinaApp() {
    var montoCuenta by remember { mutableStateOf("") }
    var propina by remember { mutableStateOf(0.0) }
    var porcentajeSeleccionado by remember { mutableStateOf(0) }

    // 🔹 Fondo general
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFE1F5FE))
            .graphicsLayer(rotationZ = 0.5f)
            .padding(20.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .align(Alignment.Center)
                .shadow(10.dp, RoundedCornerShape(20.dp))
                .background(Color.White)
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            // 🔹 Título
            Text(
                text = "💵 Calculadora de Propinas",
                fontSize = 26.sp,
                color = Color(0xFF01579B),
                fontWeight = FontWeight.Bold,
                textDecoration = TextDecoration.Underline,
                modifier = Modifier.graphicsLayer(scaleX = 1.05f, scaleY = 1.05f)
            )

            // 🔹 Campo de texto
            OutlinedTextField(
                value = montoCuenta,
                onValueChange = { montoCuenta = it },
                label = { Text("Monto de la cuenta") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                singleLine = true,
                modifier = Modifier
                    .fillMaxWidth(0.85f)
                    .border(2.dp, Color(0xFF4FC3F7), RoundedCornerShape(16.dp))
                    .shadow(6.dp, RoundedCornerShape(16.dp))
                    .background(Color.White, RoundedCornerShape(16.dp))
            )

            Text(
                text = "Selecciona el porcentaje de propina:",
                fontWeight = FontWeight.Medium,
                color = Color(0xFF0277BD),
                modifier = Modifier.alpha(0.9f)
            )

            // 🔹 Fila 1: 10% y 15%
            Row(
                horizontalArrangement = Arrangement.spacedBy(20.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                listOf(10, 15).forEach { porcentaje ->
                    Button(
                        onClick = {
                            porcentajeSeleccionado = porcentaje
                            propina = calcularPropina(montoCuenta, porcentaje)
                        },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = if (porcentaje == porcentajeSeleccionado)
                                Color(0xFF0288D1) else Color(0xFF4FC3F7)
                        ),
                        shape = CircleShape,
                        modifier = Modifier
                            .size(80.dp)
                            .shadow(8.dp, CircleShape)
                    ) {
                        Text(
                            "$porcentaje%",
                            color = Color.White,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }

            // 🔹 Fila 2: 20% y 25%
            Row(
                horizontalArrangement = Arrangement.spacedBy(20.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                listOf(20, 25).forEach { porcentaje ->
                    Button(
                        onClick = {
                            porcentajeSeleccionado = porcentaje
                            propina = calcularPropina(montoCuenta, porcentaje)
                        },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = if (porcentaje == porcentajeSeleccionado)
                                Color(0xFF0288D1) else Color(0xFF4FC3F7)
                        ),
                        shape = CircleShape,
                        modifier = Modifier
                            .size(80.dp)
                            .shadow(8.dp, CircleShape)
                    ) {
                        Text(
                            "$porcentaje%",
                            color = Color.White,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }

            // 🔹 Resultado
            if (propina > 0) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .border(3.dp, Color(0xFF0277BD), RoundedCornerShape(12.dp))
                        .background(Color(0xFFE3F2FD), RoundedCornerShape(12.dp))
                        .padding(16.dp)
                        .shadow(8.dp, RoundedCornerShape(12.dp))
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(
                            text = "Propina: $%.2f".format(propina),
                            fontSize = 22.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF01579B)
                        )
                        val total = propina + (montoCuenta.toDoubleOrNull() ?: 0.0)
                        Text(
                            text = "Total a pagar: $%.2f".format(total),
                            fontSize = 18.sp,
                            color = Color.Black,
                            modifier = Modifier.padding(top = 8.dp)
                        )
                    }
                }
            }

            Divider(
                color = Color(0xFFB3E5FC),
                thickness = 2.dp,
                modifier = Modifier
                    .fillMaxWidth(0.7f)
                    .padding(vertical = 8.dp)
            )

            Text(
                text = "Hecho con ✨ Jetpack Compose ✨",
                fontSize = 14.sp,
                color = Color.Gray,
                modifier = Modifier
                    .alpha(0.7f)
                    .graphicsLayer(rotationZ = 1.5f)
                    .padding(8.dp),
                textAlign = TextAlign.Center
            )
        }
    }
}

// 🔹 Función para calcular propina
fun calcularPropina(monto: String, porcentaje: Int): Double {
    val montoDouble = monto.toDoubleOrNull() ?: 0.0
    return montoDouble * porcentaje / 100
}

@Preview(showBackground = true)
@Composable
fun CalculadoraPreview() {
    CalculadoraPropinaApp()

}

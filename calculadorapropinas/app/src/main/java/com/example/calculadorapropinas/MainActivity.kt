package com.example.calculadorapropinas

import androidx.compose.runtime.Composable
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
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

    // Fondo con degradado actualizado a tonos más modernos
    val fondoDegradado = Brush.linearGradient(
        colors = listOf(Color(0xFF2196F3), Color(0xFF64B5F6))
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(fondoDegradado)
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        // Título con sombra más grande y color más oscuro
        Text(
            text = " Calculadora de Propinas",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF0B3D91),
            textAlign = TextAlign.Center,
            modifier = Modifier
                .shadow(6.dp, RoundedCornerShape(16.dp)) // Sombra más marcada
                .padding(8.dp)
        )

        Spacer(modifier = Modifier.height(24.dp))

        // Caja de texto con borde y fondo más visible
        OutlinedTextField(
            value = montoCuenta,
            onValueChange = { montoCuenta = it },
            label = { Text("Monto de la cuenta") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            singleLine = true,
            modifier = Modifier
                .fillMaxWidth(0.8f)
                .clip(RoundedCornerShape(14.dp))
                .background(Color.White.copy(alpha = 0.9f)) // Fondo más sólido
                .border(1.5.dp, Color(0xFF1565C0), RoundedCornerShape(14.dp)) // Borde azul oscuro
        )

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "Selecciona el porcentaje de propina:",
            fontWeight = FontWeight.Medium,
            color = Color(0xFF0B3D91)
        )

        Spacer(modifier = Modifier.height(8.dp))

        // Botones con nuevos colores y sombras
        Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            val botones = listOf(10, 15, 20, 25)

            botones.forEach { porcentaje ->
                Button(
                    onClick = {
                        porcentajeSeleccionado = porcentaje
                        propina = calcularPropina(montoCuenta, porcentaje)
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = when (porcentaje) {
                            10 -> Color(0xFF64B5F6) // Azul claro
                            15 -> Color(0xFF42A5F5) // Azul medio
                            20 -> Color(0xFF1976D2) // Azul oscuro
                            else -> Color(0xFF0D47A1) // Azul muy oscuro
                        }
                    ),
                    modifier = Modifier
                        .weight(1f)
                        .clip(RoundedCornerShape(18.dp))
                        .shadow(4.dp, RoundedCornerShape(18.dp))
                        .padding(vertical = 4.dp)
                ) {
                    Text(
                        text = "$porcentaje%",
                        fontWeight = FontWeight.Bold,
                        color = Color.White,
                        fontSize = 16.sp
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(32.dp))

        // Caja de resultados con sombra más suave y fondo azul claro
        if (propina > 0) {
            Box(
                modifier = Modifier
                    .fillMaxWidth(0.9f)
                    .background(Color(0xFFE3F2FD), RoundedCornerShape(16.dp)) // Fondo azul muy claro
                    .padding(16.dp)
                    .shadow(8.dp, RoundedCornerShape(16.dp)),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = "Propina: $%.2f".format(propina),
                        fontSize = 22.sp,
                        color = Color(0xFF0B3D91),
                        fontWeight = FontWeight.Medium
                    )

                    val total = propina + (montoCuenta.toDoubleOrNull() ?: 0.0)
                    Text(
                        text = "Total a pagar: $%.2f".format(total),
                        fontSize = 18.sp,
                        color = Color.Black,
                        textAlign = TextAlign.Center
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(40.dp))

        Text(
            text = "Hecho con Compose",
            color = Color.DarkGray,
            fontSize = 14.sp,
            fontWeight = FontWeight.Light,
            modifier = Modifier.alpha(0.9f)
        )
    }
}

fun calcularPropina(monto: String, porcentaje: Int): Double {
    val montoDouble = monto.toDoubleOrNull() ?: 0.0
    return montoDouble * porcentaje / 100
}

@Preview(showBackground = true)
@Composable
fun CalculadoraPreview() {
    CalculadoraPropinaApp()
}

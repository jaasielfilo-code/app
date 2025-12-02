// Define el paquete al que pertenece este archivo.
package com.example.examen

// Importa todas las clases necesarias de Android y Jetpack Compose.
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// Define la clase de la actividad principal, el punto de entrada de la app.
class MainActivity : ComponentActivity() {
    // Este método se llama cuando la actividad es creada por primera vez.
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Establece el contenido de la pantalla usando Jetpack Compose.
        setContent {
            // Llama al Composable que contiene la pantalla principal del examen.
            ExamenScreen()
        }
    }
}

// --- Composable Principal que construye toda la pantalla ---
@OptIn(ExperimentalMaterial3Api::class) // Se necesita para usar Scaffold y TopAppBar
@Composable
fun ExamenScreen() {
    // --- Paleta de Colores definida en el examen ---
    val azulOscuro   = Color(0xFF1976D2)
    val azulClaro    = Color(0xFFE3F2FD)
    val verdeOscuro  = Color(0xFF2E7D32)
    val naranja      = Color(0xFFF57C00)
    val grisOscuro   = Color.DarkGray
    val grisClaro    = Color.LightGray

    // Obtiene el contexto actual, necesario para mostrar el Toast.
    val contexto = LocalContext.current

    // --- Variables de Estado para almacenar los valores de los campos ---
    var nombre by remember { mutableStateOf("") }
    var correo by remember { mutableStateOf("") }
    var descripcion by remember { mutableStateOf("") }
    var adeudoTxt by remember { mutableStateOf("") }
    var abonoTxt by remember { mutableStateOf("") }
    var saldo by remember { mutableStateOf(0.0) }

    // --- Estructura General con Scaffold y TopAppBar ---
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Perfil y Estado de Cuenta",
                        fontWeight = FontWeight.Bold,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.fillMaxWidth() // Centra el título en el TopAppBar
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = azulOscuro, // Fondo del TopAppBar
                    titleContentColor = Color.White // Color del texto del título
                )
            )
        }
    ) { paddingValues -> // `paddingValues` contiene el padding necesario para que el contenido no quede debajo del TopAppBar.

        // Columna principal que permite scroll vertical y aplica el padding del Scaffold.
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues) // Aplica el padding del Scaffold
                .padding(16.dp) // Aplica el padding general de 16.dp
                .verticalScroll(rememberScrollState()) // Permite desplazar si el contenido es muy largo
                .background(Color.White),
            horizontalAlignment = Alignment.CenterHorizontally // Centra todos los elementos hijos horizontalmente
        ) {

            // --- SECCIÓN 1: PERFIL DE USUARIO ---
            Text(
                text = "Información del usuario",
                fontSize = 18.sp,
                color = grisOscuro,
                fontWeight = FontWeight.Bold
            )
            Spacer(Modifier.height(8.dp)) // Espacio vertical

            // Imagen de perfil
            // NOTA: Debes agregar una imagen llamada 'user_profile.png' en tu carpeta 'res/drawable'.

            Spacer(Modifier.height(16.dp))

            // Campos de texto para el perfil
            TextField(
                value = nombre,
                onValueChange = { nombre = it },
                label = { Text("Nombre del usuario") },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(8.dp),
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = azulClaro,
                    unfocusedContainerColor = azulClaro,
                    disabledContainerColor = azulClaro,
                    unfocusedIndicatorColor = Color.Transparent, // Oculta la línea inferior
                    focusedIndicatorColor = Color.Transparent
                )
            )
            Spacer(Modifier.height(8.dp))

            TextField(
                value = correo,
                onValueChange = { correo = it },
                label = { Text("Correo electrónico") },
                modifier = Modifier.fillMaxWidth(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
                shape = RoundedCornerShape(8.dp),
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = azulClaro,
                    unfocusedContainerColor = azulClaro,
                    disabledContainerColor = azulClaro,
                    unfocusedIndicatorColor = Color.Transparent,
                    focusedIndicatorColor = Color.Transparent
                )
            )
            Spacer(Modifier.height(8.dp))

            TextField(
                value = descripcion,
                onValueChange = { descripcion = it },
                label = { Text("Descripción breve") },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(8.dp),
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = azulClaro,
                    unfocusedContainerColor = azulClaro,
                    disabledContainerColor = azulClaro,
                    unfocusedIndicatorColor = Color.Transparent,
                    focusedIndicatorColor = Color.Transparent
                )
            )
            Spacer(Modifier.height(16.dp))

            // Botón para guardar perfil
            Button(
                onClick = {
                    Toast.makeText(contexto, "Datos del perfil guardados", Toast.LENGTH_SHORT).show()
                },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(8.dp),
                colors = ButtonDefaults.buttonColors(containerColor = azulOscuro)
            ) {
                Text(text = "Guardar perfil", fontWeight = FontWeight.Bold, color = Color.White)
            }
            Spacer(Modifier.height(12.dp))

            // --- SEPARADOR VISUAL ---
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(2.dp)
                    .background(grisClaro)
            )
            Spacer(Modifier.height(12.dp))

            // --- SECCIÓN 2: ESTADO DE CUENTA ---
            Text(
                text = "Estado de cuenta",
                fontSize = 18.sp,
                color = grisOscuro,
                fontWeight = FontWeight.Bold
            )
            Spacer(Modifier.height(8.dp))

            // Campos para Adeudo y Abono
            OutlinedTextField(
                value = adeudoTxt,
                onValueChange = { adeudoTxt = it },
                label = { Text("Adeudo: cantidad total a pagar") },
                modifier = Modifier.fillMaxWidth(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                shape = RoundedCornerShape(8.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = naranja, // Borde naranja cuando está seleccionado
                    unfocusedBorderColor = naranja // Borde naranja siempre
                )
            )
            Spacer(Modifier.height(8.dp))

            OutlinedTextField(
                value = abonoTxt,
                onValueChange = { abonoTxt = it },
                label = { Text("Abono: cantidad pagada") },
                modifier = Modifier.fillMaxWidth(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                shape = RoundedCornerShape(8.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = naranja,
                    unfocusedBorderColor = naranja
                )
            )
            Spacer(Modifier.height(16.dp))

            // Botón para calcular saldo
            Button(
                onClick = {
                    val adeudo = adeudoTxt.toDoubleOrNull() ?: 0.0
                    val abono = abonoTxt.toDoubleOrNull() ?: 0.0
                    saldo = adeudo - abono
                },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp), // Bordes más redondeados
                colors = ButtonDefaults.buttonColors(containerColor = verdeOscuro)
            ) {
                Text(text = "Calcular saldo", fontWeight = FontWeight.Bold, color = Color.White)
            }
            Spacer(Modifier.height(16.dp))

            // Texto de resultado
            Text(
                text = "Saldo restante: $${"%.2f".format(saldo)}",
                fontSize = 22.sp,
                color = verdeOscuro,
                fontWeight = FontWeight.Bold,
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color(0xFFE8F5E9), shape = RoundedCornerShape(8.dp)) // Fondo verde claro
                    .padding(8.dp),
                textAlign = TextAlign.Center
            )
        }
    }
}

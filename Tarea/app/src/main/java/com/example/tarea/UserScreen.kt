@file:OptIn(ExperimentalMaterial3Api::class) // <-- AÑADE ESTA LÍNEA EXACTA
package com.example.tarea.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.tarea.data.User // ¡Esta es la importación correcta!

@Composable
fun UserScreen(userViewModel: UserViewModel = viewModel()) {
    // 1. Recolectamos el estado de la lista de usuarios
    val users by userViewModel.allUsers.collectAsState()

    // 2. Estados para los campos de texto
    var name by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }

    Scaffold(
        topBar = { TopAppBar(title = { Text("Gestión de Usuarios") }) }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp)
        ) {
            // Sección para añadir usuarios
            Text("Añadir Nuevo Usuario", style = MaterialTheme.typography.headlineSmall)
            Spacer(modifier = Modifier.height(8.dp))
            OutlinedTextField(
                value = name,
                onValueChange = { name = it },
                label = { Text("Nombre") },
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(8.dp))
            OutlinedTextField(
                value = email,
                onValueChange = { email = it },
                label = { Text("Email") },
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(16.dp))
            Button(
                onClick = {
                    // 3. Llamamos al ViewModel para añadir el usuario
                    userViewModel.addUser(name, email)
                    // Limpiamos los campos
                    name = ""
                    email = ""
                },
                modifier = Modifier.align(Alignment.End)
            ) {
                Text("Guardar Usuario")
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Sección para listar usuarios
            Text("Usuarios Registrados", style = MaterialTheme.typography.headlineSmall)
            Spacer(modifier = Modifier.height(8.dp))
            LazyColumn(modifier = Modifier.fillMaxSize()) {
                // 4. Mostramos la lista de usuarios
                items(users) { user ->
                    UserItem(user = user, onDelete = { userViewModel.deleteUser(user) })
                    Divider()
                }
            }
        }
    }
}

@Composable
fun UserItem(user: User, onDelete: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(modifier = Modifier.weight(1f)) {
            // Ahora 'user.name' y 'user.email' se referirán a los campos
            // de nuestra clase User de Room y los errores desaparecerán.
            Text(text = user.name, style = MaterialTheme.typography.bodyLarge)
            Text(text = user.email, style = MaterialTheme.typography.bodySmall)
        }
        IconButton(onClick = onDelete) {
            Icon(Icons.Default.Delete, contentDescription = "Borrar usuario")
        }
    }
}


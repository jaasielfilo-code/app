package com.example.tarea.ui // O tu paquete de UI

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.tarea.MyApplication
import com.example.tarea.data.User
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class UserViewModel : ViewModel() {

    // 1. Obtenemos una instancia del DAO
    private val userDao = MyApplication.database.userDao()

    // 2. Exponemos la lista de usuarios como un StateFlow
    val allUsers: StateFlow<List<User>> = userDao.getAllUsers()
        .stateIn(
            scope = viewModelScope, // 3. El ciclo de vida del ViewModel
            started = SharingStarted.WhileSubscribed(5000), // 4. Cómo y cuándo empezar a recolectar
            initialValue = emptyList() // 5. Valor inicial mientras se cargan los datos
        )

    // 6. Función para añadir un nuevo usuario
    fun addUser(name: String, email: String) {
        // Validar que los campos no estén vacíos
        if (name.isNotBlank() && email.isNotBlank()) {
            // 7. Usamos viewModelScope para lanzar una corrutina
            viewModelScope.launch {
                userDao.insertUser(User(name = name, email = email))
            }
        }
    }

    // 8. Función para borrar un usuario
    fun deleteUser(user: User) {
        viewModelScope.launch {
            userDao.deleteUser(user)
        }
    }
}

package com.example.tarea.data // Asegúrate de que este sea tu nombre de paquete

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "users") // 1. Anotación que marca esta clase como una tabla
data class User(
    @PrimaryKey(autoGenerate = true) // 2. Anotación para la clave primaria que se autoincrementa
    val id: Int = 0, // 3. Columna para el ID del usuario

    val name: String, // 4. Columna para el nombre del usuario

    val email: String // 5. Columna para el email del usuario
)

package com.example.tarea.data

import androidx.room.Database
import androidx.room.RoomDatabase

// 1. Anotación que define la base de datos
@Database(
    entities = [User::class], //2. Lista de todas las tablas (entidades)
    version = 1,              // 3. Versión de la base de datos
    exportSchema = false      // 4. Opcional: para no exportar el esquema
)
abstract class AppDatabase : RoomDatabase() { // 5. Debe ser abstracta y heredar de RoomDatabase

    // 6. Un método abstracto por cada DAO
    abstract fun userDao(): UserDao
}

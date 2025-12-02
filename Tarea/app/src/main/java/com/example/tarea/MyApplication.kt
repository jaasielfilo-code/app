package com.example.tarea

import android.app.Application
import androidx.room.Room
import com.example.tarea.data.AppDatabase // Importa tu clase AppDatabase

class MyApplication : Application() {

    // 1. companion object para que la instancia sea accesible globalmente
    companion object {
        lateinit var database: AppDatabase
            private set // 2. private set para que solo se pueda asignar aquí
    }

    override fun onCreate() {
        super.onCreate()

        // 3. Construimos la base de datos cuando la app se inicia
        database = Room.databaseBuilder(
            applicationContext,
            AppDatabase::class.java,
            "tarea-db" // 4. Nombre del archivo de la base de datos
        ).build()
    }
}

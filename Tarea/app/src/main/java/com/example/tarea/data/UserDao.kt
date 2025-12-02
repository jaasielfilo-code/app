package com.example.tarea.data // Mismo paquete que la entidad

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao // 1. Anotación que lo identifica como un DAO
interface UserDao {

    // 2. Insertar o actualizar un usuario
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertUser(user: User)

    // 3. Borrar un usuario
    @Delete
    suspend fun deleteUser(user: User)

    // 4. Obtener todos los usuarios, ordenados por nombre
    @Query("SELECT * FROM users ORDER BY name ASC")
    fun getAllUsers(): Flow<List<User>>

    // 5. Obtener un usuario por su ID
    @Query("SELECT * FROM users WHERE id = :userId")
    fun getUserById(userId: Int): Flow<User?>
}

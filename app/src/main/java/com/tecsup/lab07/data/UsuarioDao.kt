package com.tecsup.lab07.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

@Dao
interface UsuarioDao {

    @Insert
    suspend fun insertar(usuario: Usuario)

    @Query("SELECT * FROM Usuario WHERE username = :username AND password = :password LIMIT 1")
    suspend fun buscarPorCredenciales(username: String, password: String): Usuario?

    @Query("SELECT * FROM Usuario WHERE id = :id LIMIT 1")
    suspend fun buscarPorId(id: Int): Usuario?

    @Query("SELECT * FROM Usuario WHERE username = :username LIMIT 1")
    suspend fun buscarPorUsername(username: String): Usuario?

    @Query("SELECT COUNT(*) FROM Rutina WHERE usuarioId = :id")
    suspend fun contarRutinas(id: Int): Int

    @Query("SELECT SUM(pesoKg * series * repeticiones) FROM Rutina WHERE usuarioId = :id")
    suspend fun calcularVolumenTotal(id: Int): Double?
}

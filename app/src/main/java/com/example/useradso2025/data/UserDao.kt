package com.example.useradso2025.data

// Importa la anotación @Dao de Room para definir que esta interfaz es un Data Access Object
import androidx.room.Dao
// Importa la anotación @Delete para marcar métodos que eliminan datos de la base de datos
import androidx.room.Delete
// Importa la anotación @Insert para marcar métodos que insertan datos en la base de datos
import androidx.room.Insert
// Importa la estrategia OnConflictStrategy para manejar conflictos en inserciones
import androidx.room.OnConflictStrategy
// Importa la anotación @Query para escribir consultas SQL personalizadas
import androidx.room.Query
// Importa Flow para manejar flujos de datos reactivos
import kotlinx.coroutines.flow.Flow

// Declara esta interfaz como un DAO de Room
@Dao
interface UserDao {

    // Inserta un usuario en la base de datos. Si ya existe con el mismo id o email, lo reemplaza.
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(user: User)

    // Devuelve la cantidad total de usuarios registrados
    @Query("SELECT COUNT(*) FROM users")
    suspend fun getUserCount(): Int

    // Obtiene un usuario por su email. Devuelve null si no existe.
    @Query("SELECT * FROM users WHERE email = :email LIMIT 1")
    suspend fun getUserByEmail(email: String): User?

    // Verifica las credenciales de inicio de sesión y devuelve el usuario si coincide email y contraseña
    @Query("SELECT * FROM users WHERE email = :email AND password = :password LIMIT 1")
    suspend fun login(email: String, password: String): User?

    // Devuelve un flujo (Flow) que emite la lista de todos los usuarios ordenados por id de forma ascendente
    @Query("SELECT * FROM users ORDER BY id ASC")
    fun getAllUsers(): Flow<List<User>>

    // Elimina un usuario específico de la base de datos
    @Delete
    suspend fun delete(user: User)
}

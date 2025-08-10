package com.example.useradso2025.data // Indica el paquete donde se encuentra esta clase

// Importa la anotación @Entity de Room para marcar esta clase como una tabla en la base de datos
import androidx.room.Entity
// Importa la anotación @PrimaryKey para definir la clave primaria de la tabla
import androidx.room.PrimaryKey

// Marca la clase como una entidad de base de datos de Room, con el nombre de la tabla "users"
@Entity(tableName = "users")
data class User( // Define la clase User como un data class (clase de datos) para almacenar la información de un usuario
    // Define la clave primaria 'id', que se genera automáticamente (autoGenerate = true)
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    // Campo para el nombre del usuario
    val name: String,
    // Campo para el correo electrónico del usuario
    val email: String,
    // Campo para la contraseña del usuario
    val password: String
)

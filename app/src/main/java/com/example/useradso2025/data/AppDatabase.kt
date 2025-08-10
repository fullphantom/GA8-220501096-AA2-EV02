package com.example.useradso2025.data

// Importa la clase Context, necesaria para obtener el contexto de la aplicación.
import android.content.Context

// Importa la clase Log, que permite escribir mensajes en la consola para depuración.
import android.util.Log

// Importa la anotación @Database de Room, que se usa para definir la base de datos.
import androidx.room.Database

// Importa la clase Room, que se usa para crear la base de datos.
import androidx.room.Room

// Importa la clase RoomDatabase, clase base que toda base de datos de Room debe extender.
import androidx.room.RoomDatabase

// Anotación que define esta clase como una base de datos Room.
@Database(entities = [User::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    // Método abstracto para obtener el DAO que gestiona la entidad User.
    abstract fun userDao(): UserDao

    companion object {
        // Variable para almacenar la instancia única de la base de datos.
        // @Volatile asegura que todos los hilos vean el valor actualizado inmediatamente.
        @Volatile
        private var INSTANCE: AppDatabase? = null

        // Método para obtener o crear la instancia de la base de datos
        fun getDatabase(context: Context): AppDatabase {
            Log.d("Database", "Intentando crear la base de datos...") // Mensaje de depuración.
            return INSTANCE ?: synchronized(this) {
                // synchronized evita que múltiples hilos creen la base de datos al mismo tiempo.
                val instance = Room.databaseBuilder(
                    context.applicationContext, // Contexto de la aplicación (evita fugas de memoria).
                    AppDatabase::class.java,    // Clase que define la base de datos.
                    "user_database"             // Nombre del archivo físico de la base de datos.
                ).build()
                INSTANCE = instance // Guardamos la instancia creada.
                Log.d("Database", "Base de datos creada con éxito") // Mensaje de depuración.
                instance // Retornamos la instancia.
            }
        }
    }
}

package com.example.useradso2025.viewmodel // Paquete donde está esta clase

import android.app.Application
import android.util.Log
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.useradso2025.data.AppDatabase
import com.example.useradso2025.data.User
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch

// ViewModel que maneja la lógica y comunicación con la base de datos de usuarios
class UserViewModel(application: Application) : AndroidViewModel(application) {

    private val db = AppDatabase.getDatabase(application) // Obtiene la instancia de la base de datos
    private val userDao = db.userDao() // Acceso al DAO de usuarios

    // Función para agregar un usuario a la base de datos
    fun addUser(name: String, email: String, password: String) {
        viewModelScope.launch { // Ejecuta en una corrutina para no bloquear la UI
            val existingUser = userDao.getUserByEmail(email) // Verifica si el usuario ya existe

            if (existingUser == null) { // Si no existe, lo crea
                val newUser = User(name = name, email = email, password = password)
                userDao.insert(newUser) // Inserta en la base de datos
                Log.d("Database", "Usuario insertado: ${newUser.name}") // Mensaje en consola
            } else { // Si ya existe, avisa en el log
                Log.d("Database", "El usuario con este email ya existe.")
            }
        }
    }

    // Función para validar el login de un usuario
    fun validateLogin(email: String, password: String, onResult: (Boolean) -> Unit) {
        viewModelScope.launch { // Se ejecuta en segundo plano
            val user = userDao.login(email, password) // Busca el usuario con esos datos
            onResult(user != null) // Retorna true si lo encontró, false si no
        }
    }

    // Flujo que contiene la lista de todos los usuarios (se actualiza automáticamente)
    val users: Flow<List<User>> = userDao.getAllUsers()

    // Función para eliminar un usuario
    fun deleteUser(user: User) {
        viewModelScope.launch { // Corrutina para la operación. Corrutina es una forma de ejecutar tareas de forma asíncrona o en segundo plano,
                                // sin bloquear el hilo principal (UI)
            userDao.delete(user) // Elimina el usuario en la base de datos
            Log.d("Database", "Usuario eliminado: ${user.name}") // Log para verificar
        }
    }
}

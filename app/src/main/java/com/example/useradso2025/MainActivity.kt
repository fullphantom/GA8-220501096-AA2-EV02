package com.example.useradso2025 // Define el paquete donde está ubicada esta clase

// Importaciones necesarias para la actividad y las funciones usadas
import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity // Actividad base para usar Compose
import androidx.activity.compose.setContent // Permite establecer el contenido en Compose
import androidx.activity.enableEdgeToEdge // Ajusta el diseño para ocupar toda la pantalla
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold // Componente base para organizar pantallas con barra y contenido
import androidx.compose.runtime.* // Para variables reactivas y funciones composables
import androidx.compose.ui.Modifier // Para modificar vistas en Compose
import androidx.lifecycle.lifecycleScope // Permite usar corrutinas vinculadas al ciclo de vida
import androidx.lifecycle.viewmodel.compose.viewModel // Crea y usa ViewModels en Compose
import com.example.useradso2025.data.AppDatabase // Clase de base de datos
import com.example.useradso2025.data.User // Entidad de usuario
import com.example.useradso2025.ui.screen.HomeScreen // Pantalla de inicio
import com.example.useradso2025.ui.screen.LoginScreen // Pantalla de inicio de sesión
import com.example.useradso2025.ui.screen.ProtectedScreen // Pantalla protegida después de iniciar sesión
import com.example.useradso2025.ui.screen.UserScreen // Pantalla de registro de usuario
import com.example.useradso2025.ui.theme.UserAdso2025Theme // Tema de la app
import com.example.useradso2025.viewmodel.UserViewModel // ViewModel para usuarios
import kotlinx.coroutines.launch // Para ejecutar corrutinas

// Clase principal de la aplicación
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Inicializa la base de datos y obtiene el DAO de usuario
        val db = AppDatabase.getDatabase(applicationContext)
        val userDao = db.userDao()

        // Inserta un usuario de prueba si la base de datos está vacía
        lifecycleScope.launch {
            val userCount = userDao.getUserCount() // Obtiene la cantidad de usuarios
            if (userCount == 0) { // Si no hay usuarios, crea uno nuevo
                val newUser = User(
                    name = "Rafael",
                    email = "rafael@correo.com",
                    password = "1234"
                )
                userDao.insert(newUser) // Inserta el usuario en la base de datos
                Log.d("Database", "Usuario insertado: ${newUser.name}")
            } else {
                Log.d("Database", "La base de datos ya tiene usuarios, no se insertó nada.")
            }
        }

        // Habilita el diseño de borde a borde
        enableEdgeToEdge()

        // Establece el contenido principal de la aplicación
        setContent {
            UserAdso2025Theme { // Aplica el tema definido para la app
                var currentScreen by remember { mutableStateOf("home") } // Pantalla actual

                // Crea un ViewModel compartido entre pantallas
                val userViewModel: UserViewModel = viewModel()

                // Navegación condicional según la pantalla actual
                when (currentScreen) {
                    "home" -> Scaffold( // Pantalla de inicio
                        modifier = Modifier.fillMaxSize()
                    ) { innerPadding ->
                        HomeScreen(
                            modifier = Modifier.padding(innerPadding),
                            onLoginClick = { currentScreen = "login" }, // Ir a login
                            onRegisterClick = { currentScreen = "register" } // Ir a registro
                        )
                    }

                    "login" -> Scaffold( // Pantalla de login
                        modifier = Modifier.fillMaxSize()
                    ) { innerPadding ->
                        LoginScreen(
                            viewModel = userViewModel,
                            modifier = Modifier.padding(innerPadding),
                            onLoginSuccess = { currentScreen = "protected" }, // Si inicia sesión, ir a protegida
                            onBack = { currentScreen = "home" } // Volver a inicio
                        )
                    }

                    "register" -> Scaffold( // Pantalla de registro
                        modifier = Modifier.fillMaxSize()
                    ) { innerPadding ->
                        UserScreen(
                            modifier = Modifier.padding(innerPadding),
                            onBack = { currentScreen = "home" } // Volver a inicio
                        )
                    }

                    "protected" -> ProtectedScreen( // Pantalla protegida
                        onLogout = { currentScreen = "home" } // Cerrar sesión y volver a inicio
                    )
                }
            }
        }
    }
}

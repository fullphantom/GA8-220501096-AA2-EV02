package com.example.useradso2025.ui.screen // Paquete donde se ubica esta pantalla

// Importaciones necesarias para el diseño y funcionalidad de la pantalla
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.useradso2025.viewmodel.UserViewModel

@Composable // Indica que esta función define una interfaz de usuario en Jetpack Compose
fun ProtectedScreen( // Función que representa la pantalla protegida
    onLogout: () -> Unit, // Función que se ejecuta al cerrar sesión
    viewModel: UserViewModel = viewModel() // ViewModel que maneja los datos de usuarios
) {
    val users by viewModel.users.collectAsState(initial = emptyList()) // Observa la lista de usuarios y la convierte en estado de Compose

    Column( // Contenedor en columna para organizar los elementos verticalmente
        modifier = Modifier
            .fillMaxSize() // Ocupa todo el tamaño de la pantalla
            .padding(16.dp), // Aplica un margen interno de 16dp
        verticalArrangement = Arrangement.Center, // Centra los elementos verticalmente
        horizontalAlignment = Alignment.CenterHorizontally // Centra los elementos horizontalmente
    ) {
        Text( // Muestra un título en la parte superior
            "Bienvenido a la vista protegida",
            style = MaterialTheme.typography.headlineMedium // Usa un estilo de texto grande
        )

        Spacer(modifier = Modifier.height(16.dp)) // Espacio vertical de 16dp

        Text("Usuarios Registrados", fontWeight = FontWeight.Bold) // Texto en negrita como subtítulo

        users.forEach { user -> // Recorre la lista de usuarios para mostrarlos uno por uno
            Column(
                modifier = Modifier.fillMaxWidth(), // Ocupa todo el ancho disponible
                horizontalAlignment = Alignment.CenterHorizontally // Centra horizontalmente el contenido
            ) {
                Text(text = "${user.name} - ${user.email}") // Muestra el nombre y correo del usuario

                Button( // Botón para eliminar el usuario
                    onClick = { viewModel.deleteUser(user) }, // Llama a la función del ViewModel para borrar
                    modifier = Modifier.fillMaxWidth() // Ocupa todo el ancho
                ) {
                    Text("Eliminar") // Texto dentro del botón
                }
                Spacer(modifier = Modifier.height(8.dp)) // Espacio entre usuarios
            }
        }

        Spacer(modifier = Modifier.height(24.dp)) // Espacio antes del botón de cerrar sesión

        Button(onClick = onLogout, modifier = Modifier.fillMaxWidth()) { // Botón para cerrar sesión
            Text("Cerrar Sesión") // Texto dentro del botón
        }
    }
}

package com.example.useradso2025.ui.screen // Paquete donde se encuentra esta pantalla

import androidx.compose.foundation.layout.* // Importa funciones y modificadores para gestionar el layout
import androidx.compose.material3.Button // Componente de botón de Material 3
import androidx.compose.material3.Text // Componente de texto de Material 3
import androidx.compose.material3.TextField // Componente de campo de texto de Material 3
import androidx.compose.runtime.* // Soporte para estados y funciones composables
import androidx.compose.ui.Alignment // Alineación de elementos
import androidx.compose.ui.Modifier // Modificador para cambiar apariencia/comportamiento
import androidx.compose.ui.text.input.PasswordVisualTransformation // Oculta el texto del campo de contraseña
import androidx.compose.ui.unit.dp // Unidades de medida (density-independent pixels)
import androidx.compose.ui.text.font.FontWeight // Grosor de fuente
import androidx.lifecycle.viewmodel.compose.viewModel // Permite obtener ViewModels en Compose
import com.example.useradso2025.viewmodel.UserViewModel // ViewModel que maneja la lógica de usuarios

@Composable // Indica que esta función define una interfaz de usuario en Jetpack Compose
fun UserScreen(
    modifier: Modifier = Modifier, // Parámetro opcional para modificar el diseño del componente
    onBack: () -> Unit, // Función lambda para manejar la acción de retroceso
    viewModel: UserViewModel = viewModel() // Obtiene una instancia de UserViewModel
) {
    var name by remember { mutableStateOf("") } // Estado para almacenar el nombre ingresado
    var email by remember { mutableStateOf("") } // Estado para almacenar el email ingresado
    var password by remember { mutableStateOf("") } // Estado para almacenar la contraseña ingresada
    val users by viewModel.users.collectAsState(initial = emptyList()) // Lista de usuarios observada desde el ViewModel

    Column( // Contenedor en columna para organizar elementos verticalmente
        modifier = modifier
            .padding(25.dp) // Márgenes externos de 25 dp
            .paddingFromBaseline(top = 120.dp), // Desplaza desde la línea base superior
        verticalArrangement = Arrangement.Top, // Alinea elementos al inicio verticalmente
        horizontalAlignment = Alignment.Start // Alinea elementos al inicio horizontalmente
    ) {
        TextField( // Campo de texto para el nombre
            value = name, // Valor actual del campo
            onValueChange = { name = it }, // Actualiza el estado al cambiar el texto
            label = { Text("Nombre") }, // Etiqueta del campo
            modifier = Modifier.fillMaxWidth() // Ocupa todo el ancho disponible
        )

        Spacer(modifier = Modifier.height(8.dp)) // Espacio vertical entre campos

        TextField( // Campo de texto para el email
            value = email,
            onValueChange = { email = it },
            label = { Text("Email") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(8.dp))

        TextField( // Campo de texto para la contraseña
            value = password,
            onValueChange = { password = it },
            label = { Text("Contraseña") },
            modifier = Modifier.fillMaxWidth(),
            visualTransformation = PasswordVisualTransformation() // Oculta el texto con puntos
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button( // Botón para agregar usuario
            onClick = {
                if (name.isNotEmpty() && email.isNotEmpty() && password.isNotEmpty()) { // Verifica que los campos no estén vacíos
                    viewModel.addUser(name, email, password) // Agrega usuario al ViewModel
                    name = "" // Limpia el campo nombre
                    email = "" // Limpia el campo email
                    password = "" // Limpia el campo contraseña
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Agregar Usuario") // Texto del botón
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button( // Botón para volver a la pantalla anterior
            onClick = onBack, // Ejecuta la función de retroceso
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Volver") // Texto del botón
        }

        Spacer(modifier = Modifier.height(16.dp)) // Espacio final
    }
}

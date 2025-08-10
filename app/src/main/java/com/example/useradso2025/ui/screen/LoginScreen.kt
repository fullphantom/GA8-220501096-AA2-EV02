package com.example.useradso2025.ui.screen // Paquete donde se ubica la pantalla LoginScreen

// Importa los componentes y funciones necesarias de Jetpack Compose y Material3
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import com.example.useradso2025.viewmodel.UserViewModel // Importa el ViewModel que maneja la lógica del usuario

@Composable // Anotación que indica que esta función dibuja una interfaz con Jetpack Compose
fun LoginScreen( // Función que representa la pantalla de inicio de sesión
    viewModel: UserViewModel, // ViewModel para manejar la lógica de validación del login
    modifier: Modifier = Modifier, // Parámetro opcional para modificar la apariencia/espaciado del contenedor
    onLoginSuccess: () -> Unit, // Función que se ejecuta cuando el login es exitoso
    onBack: () -> Unit // Función que se ejecuta al presionar el botón "Volver"
) {
    var email by remember { mutableStateOf("") } // Estado para almacenar el correo ingresado
    var password by remember { mutableStateOf("") } // Estado para almacenar la contraseña ingresada
    var loginError by remember { mutableStateOf(false) } // Estado para mostrar si hubo error de login

    Column( // Contenedor que organiza elementos en columna
        modifier = modifier
            .fillMaxSize() // Ocupa todo el alto y ancho disponible
            .padding(16.dp), // Aplica margen interno de 16dp
        verticalArrangement = Arrangement.Center // Centra el contenido verticalmente
    ) {
        Text("Iniciar Sesión", style = MaterialTheme.typography.headlineMedium) // Título de la pantalla

        Spacer(modifier = Modifier.height(16.dp)) // Espacio vertical de 16dp

        TextField( // Campo de texto para el email
            value = email, // Valor actual del campo
            onValueChange = { email = it }, // Acción al cambiar el texto
            label = { Text("Email") }, // Etiqueta que aparece sobre el campo
            modifier = Modifier.fillMaxWidth() // Ocupa todo el ancho disponible
        )

        Spacer(modifier = Modifier.height(8.dp)) // Espacio vertical de 8dp

        TextField( // Campo de texto para la contraseña
            value = password, // Valor actual del campo
            onValueChange = { password = it }, // Acción al cambiar el texto
            label = { Text("Contraseña") }, // Etiqueta del campo
            modifier = Modifier.fillMaxWidth(), // Ocupa todo el ancho disponible
            visualTransformation = PasswordVisualTransformation() // Oculta el texto con puntos
        )

        Spacer(modifier = Modifier.height(16.dp)) // Espacio vertical de 16dp

        Button( // Botón para iniciar sesión
            onClick = { // Acción cuando se presiona el botón
                viewModel.validateLogin(email, password) { isValid -> // Llama al ViewModel para validar credenciales
                    if (isValid) { // Si es válido
                        onLoginSuccess() // Llama a la función de éxito
                    } else { // Si es inválido
                        loginError = true // Activa el mensaje de error
                    }
                }
            },
            modifier = Modifier.fillMaxWidth() // Ocupa todo el ancho
        ) {
            Text("Entrar") // Texto dentro del botón
        }

        if (loginError) { // Si hubo error de login
            Text("Email o contraseña incorrectos", color = MaterialTheme.colorScheme.error) // Muestra mensaje en rojo
        }

        Spacer(modifier = Modifier.height(16.dp)) // Espacio vertical de 16dp

        Button(onClick = onBack, modifier = Modifier.fillMaxWidth()) { // Botón para volver atrás
            Text("Volver") // Texto del botón
        }
    }
}

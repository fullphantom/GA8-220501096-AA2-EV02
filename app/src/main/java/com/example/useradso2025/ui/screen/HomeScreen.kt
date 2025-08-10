package com.example.useradso2025.ui.screen

// Importa componentes de layout como Column, Spacer, etc.
import androidx.compose.foundation.layout.*

// Importa los componentes Material 3 como Button, Text, MaterialTheme
import androidx.compose.material3.*

// Importa la anotación @Composable para declarar funciones componibles
import androidx.compose.runtime.Composable

// Importa para alinear elementos dentro de un contenedor (Alignment)
import androidx.compose.ui.Alignment

// Importa el tipo Modifier para aplicar modificaciones visuales y de comportamiento
import androidx.compose.ui.Modifier

// Importa la unidad de medida dp para definir márgenes, padding, tamaños, etc.
import androidx.compose.ui.unit.dp

@Composable // Indica que la función construye una parte de la interfaz de usuario usando Jetpack Compose
            // y que puede reaccionar automáticamente a cambios de estado.
fun HomeScreen( // Función que define la pantalla principal de bienvenida, recibiendo acciones para iniciar sesión y registrarse,
                // y un modificador opcional para personalizar el diseño.

    modifier: Modifier = Modifier,  // Modifier por defecto vacío
    onLoginClick: () -> Unit,       // Acción para el botón de login
    onRegisterClick: () -> Unit     // Acción para el botón de registro
) {
    Column(
        modifier = modifier
            .fillMaxSize() // El Column ocupa toda la pantalla
            .padding(horizontal = 20.dp), // Margen horizontal
        verticalArrangement = Arrangement.Center,       // Centra verticalmente
        horizontalAlignment = Alignment.CenterHorizontally // Centra horizontalmente
    ) {
        // Título de bienvenida
        Text("Bienvenido Rafael y Valentina", style = MaterialTheme.typography.headlineMedium)

        Spacer(modifier = Modifier.height(16.dp)) // Espacio entre el título y el primer botón

        // Botón de inicio de sesión
        Button(
            onClick = onLoginClick,
            modifier = Modifier.fillMaxWidth()  // Botón ocupa todo el ancho disponible
        ) {
            Text("Iniciar Sesión")
        }

        Spacer(modifier = Modifier.height(8.dp)) // Espacio entre botones

        // Botón de registro
        Button(
            onClick = onRegisterClick,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Registrarse")
        }
    }
}

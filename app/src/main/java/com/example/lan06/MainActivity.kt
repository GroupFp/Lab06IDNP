package com.example.lan06 // Asegúrate de que este sea el nombre de tu paquete

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.animation.core.animateFloatAsState // Para animar valores flotantes
import androidx.compose.animation.core.tween // Para definir la duración y tipo de animación
import androidx.compose.foundation.Canvas // Para dibujar formas personalizadas como círculos
import androidx.compose.foundation.layout.* // Para Column, Button, Spacer
import androidx.compose.material3.* // Para Button, Text, Surface
import androidx.compose.runtime.* // Para remember, mutableStateOf, by, Composable
import androidx.compose.ui.Alignment // Para alinear elementos
import androidx.compose.ui.Modifier // Para modificar el tamaño, padding, etc.
import androidx.compose.ui.geometry.Offset // Para la posición del centro del círculo
import androidx.compose.ui.graphics.Color // Para definir el color del círculo
import androidx.compose.ui.tooling.preview.Preview // Para la vista previa en Android Studio
import androidx.compose.ui.unit.dp // Unidades de densidad de píxeles
import com.example.lan06.ui.theme.Lan06Theme // Importa el tema de tu proyecto

// -------------------------------------------------------------------
// MainActivity: El punto de entrada de tu aplicación Android
// -------------------------------------------------------------------
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Lan06Theme { //
                // Una superficie que usa el color de fondo del tema
                Surface(
                    modifier = Modifier.fillMaxSize(), // Ocupa todo el espacio disponible
                    color = MaterialTheme.colorScheme.background // Usa el color de fondo definido en tu tema
                ) {
                    // Llama a la Composable principal de tu aplicación "Gamarrita"
                    GamarritaAppScreen()
                }
            }
        }
    }
}

// -------------------------------------------------------------------
// GamarritaAppScreen: La pantalla principal de tu aplicativo
// -------------------------------------------------------------------
@Composable
fun GamarritaAppScreen() {
    // 1. ESTADO PARA LA ANIMACIÓN:
    // Define una variable de estado booleana para controlar si el círculo está "expandido" o no.
    // Inicialmente, el círculo no estará expandido.
    var isExpanded by remember { mutableStateOf(false) }

    // Define el radio objetivo del círculo.
    // Si isExpanded es true, el radio será 200f. Si es false, será 50f.
    val targetRadius = if (isExpanded) 200f else 50f

    // Usa animateFloatAsState para animar suavemente el radio del círculo entre los valores.
    // Cada vez que targetRadius cambie, 'animatedRadius' se actualizará con un valor animado.
    val animatedRadius by animateFloatAsState(
        targetValue = targetRadius,
        animationSpec = tween(durationMillis = 500), // La animación durará 500 milisegundos
        label = "CircleRadiusAnimation" // Una etiqueta para depuración (opcional)
    )

    // Contenedor principal de la pantalla
    Column(
        modifier = Modifier
            .fillMaxSize() // Ocupa todo el tamaño de la pantalla
            .padding(16.dp), // Relleno alrededor de la columna
        horizontalAlignment = Alignment.CenterHorizontally, // Centra los elementos horizontalmente
        verticalArrangement = Arrangement.Center // Centra los elementos verticalmente
    ) {
        // --- Área de dibujo del círculo ---
        // El componente Canvas permite dibujar gráficos personalizados.
        Canvas(
            modifier = Modifier
                .size(300.dp) // Define un tamaño fijo para el área de dibujo del Canvas
                .padding(16.dp)
        ) {
            // Dibuja un círculo.
            drawCircle(
                color = Color.Red, // Color del círculo
                radius = animatedRadius, // Usa el radio animado
                center = Offset(size.width / 2, size.height / 2) // Centra el círculo en el Canvas
            )
        }

        Spacer(modifier = Modifier.height(32.dp)) // Espacio vertical entre el círculo y el botón

        // --- Botón de animación ---
        Button(
            onClick = {
                // Al hacer clic, invierte el estado de 'isExpanded', lo que disparará la animación.
                isExpanded = !isExpanded
            },
            modifier = Modifier.fillMaxWidth() // El botón ocupa todo el ancho disponible
        ) {
            Text(
                if (isExpanded) "Encoger Círculo" else "Expandir Círculo" // Texto dinámico en el botón
            )
        }

        Spacer(modifier = Modifier.height(16.dp)) // Espacio vertical

        // --- Título de la tienda ---
        Text(
            text = "¡Bienvenido a Gamarrita!",
            style = MaterialTheme.typography.headlineMedium, // Estilo de texto más grande y llamativo
            color = MaterialTheme.colorScheme.primary // Usa el color primario de tu tema
        )
        Text(
            text = "Tu tienda de ropa favorita",
            style = MaterialTheme.typography.bodyLarge
        )
    }
}

// -------------------------------------------------------------------
// Previsualización en Android Studio
// -------------------------------------------------------------------
@Preview(showBackground = true)
@Composable
fun GamarritaAppScreenPreview() {
    Lan06Theme {
        GamarritaAppScreen()
    }
}
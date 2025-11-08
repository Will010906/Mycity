package com.example.mycity

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.windowsizeclass.ExperimentalMaterial3WindowSizeClassApi
import androidx.compose.material3.windowsizeclass.calculateWindowSizeClass
import com.example.mycity.ui.MyCityApp
import com.example.mycity.ui.themes.MyCityTheme

class MainActivity : ComponentActivity() {
    @OptIn(ExperimentalMaterial3WindowSizeClassApi::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        // setContent define la raíz de tu IU de Compose
        setContent {
            // 1. Calcular la clase de tamaño de ventana (Diseño Adaptable)
            val windowSizeClass = calculateWindowSizeClass(this)

            // 2. Aplicar el tema de tu aplicación
            MyCityTheme {
                // 3. Llamar al Composable principal, pasándole la clase de tamaño
                MyCityApp(
                    // Pasamos solo el ancho, que es lo que define el diseño Compacto/Expandido
                    windowSizeClass = windowSizeClass.widthSizeClass
                )
            }
        }
    }
}
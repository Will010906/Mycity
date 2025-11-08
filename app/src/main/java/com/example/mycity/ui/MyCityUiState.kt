package com.example.mycity.ui

import com.example.mycity.model.MyCity

/**
 * Representa el estado actual de la UI de la aplicación.
 * Este objeto será observado por los composables para dibujar la pantalla.
 */
data class MyCityUiState(
    // 1. Lista de Categorías (Pantalla principal)
    val categoryList: List<Int> = emptyList(), // Lista de IDs de recursos de string (R.string.cafeteria, etc.)

    // 2. Lista de Recomendaciones (Pantalla de lista de lugares)
    val currentRecommendations: List<MyCity> = emptyList(),

    // 3. Recomendación Seleccionada (Pantalla de detalles)
    val currentRecommendation: MyCity? = null,

    // 4. Categoría Activa (Usada para navegar y filtrar)
    val currentCategory: Int? = null
)
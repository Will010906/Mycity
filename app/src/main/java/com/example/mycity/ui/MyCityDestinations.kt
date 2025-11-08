package com.example.mycity.ui

/**
 * Rutas seguras de navegación para la aplicación My City.
 */
sealed class MyCityDestinations(val route: String) {
    // 1. Pantalla principal: Lista de categorías
    object Category : MyCityScreen("category")

    // 2. Pantalla de lista: Muestra las recomendaciones de una categoría
    // No necesita argumentos aquí si pasamos la selección a través del ViewModel
    object RecommendationList : MyCityScreen("recommendation_list")

    // 3. Pantalla de detalle: Muestra un lugar específico
    // No necesita argumentos aquí si pasamos la selección a través del ViewModel
    object Detail : MyCityScreen("detail")
}
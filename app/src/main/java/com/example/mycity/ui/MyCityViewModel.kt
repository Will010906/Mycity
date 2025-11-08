package com.example.mycity.ui

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class MyCityViewModel: ViewModel() {
    // 1. Estado Mutable (MutableStateFlow)
    // El estado que el ViewModel puede modificar.
    private val _uiState = MutableStateFlow(MyCityUiState())

    // 2. Estado Inmutable (StateFlow)
    // El estado que la UI (Composables) puede leer. Sigue el patrón de flujo unidireccional.
    val uiState: StateFlow<MyCityUiState> = _uiState.asStateFlow()

    init {
        // Inicializa el estado con la lista de categorías al arrancar.
        initializeUiState()
    }

    private fun initializeUiState() {
        val categories = LocalMyCityDataProvider.getCategories()
        _uiState.value = MyCityUiState(
            categoryList = categories
        )
    }

    /**
     * Lógica para cuando el usuario selecciona una categoría de la lista (Pantalla 1 -> Pantalla 2).
     */
    fun selectCategory(categoryResourceId: Int) {
        val recommendations = LocalMyCityDataProvider.getRecommendationsByCategory(categoryResourceId)
        _uiState.value = _uiState.value.copy(
            currentCategory = categoryResourceId,
            currentRecommendations = recommendations,
            currentRecommendation = recommendations.firstOrNull() // Opcional: selecciona el primero por defecto
        )
    }

    /**
     * Lógica para cuando el usuario selecciona una recomendación específica (Pantalla 2 -> Pantalla 3).
     */
    fun selectRecommendation(recommendationId: Int) {
        val selectedRecommendation = LocalMyCityDataProvider.allRecommendations.find {
            it.id == recommendationId
        }
        _uiState.value = _uiState.value.copy(
            currentRecommendation = selectedRecommendation
        )
    }
}

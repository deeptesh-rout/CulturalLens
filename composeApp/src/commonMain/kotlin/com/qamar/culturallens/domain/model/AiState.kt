package com.qamar.culturallens.domain.model

sealed interface AiState {
    data object Idle : AiState
    data object Loading : AiState
    data class Success(val insight: CulturalInsight) : AiState
    data class Error(val message: String) : AiState
}


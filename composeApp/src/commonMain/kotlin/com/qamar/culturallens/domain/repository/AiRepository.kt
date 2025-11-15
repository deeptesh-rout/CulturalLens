package com.qamar.culturallens.domain.repository

import com.qamar.culturallens.domain.model.CulturalInsight

interface AiRepository {
    suspend fun analyzeImage(imageBytes: ByteArray, contextPrompt: String): CulturalInsight
}


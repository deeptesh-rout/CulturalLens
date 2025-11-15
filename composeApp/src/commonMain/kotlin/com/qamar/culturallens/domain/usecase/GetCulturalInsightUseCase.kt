package com.qamar.culturallens.domain.usecase

import com.qamar.culturallens.domain.model.CulturalInsight
import com.qamar.culturallens.domain.repository.AiRepository

class GetCulturalInsightUseCase(
    private val repository: AiRepository,
) {
    suspend operator fun invoke(imageBytes: ByteArray, subjectName: String): Result<CulturalInsight> {
        if (imageBytes.isEmpty()) {
            return Result.failure(IllegalArgumentException("Image data is empty"))
        }
        return runCatching {
            repository.analyzeImage(imageBytes, subjectName)
        }
    }
}


package com.qamar.culturallens.domain.model

data class CulturalInsight(
    val headline: String,
    val narrative: String,
    val tags: List<String> = emptyList(),
)


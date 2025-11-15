package com.qamar.culturallens.data

import com.qamar.culturallens.domain.model.CulturalInsight
import com.qamar.culturallens.domain.repository.AiRepository
import dev.shreyaspatil.ai.client.generativeai.GenerativeModel
import dev.shreyaspatil.ai.client.generativeai.type.PlatformImage
import dev.shreyaspatil.ai.client.generativeai.type.content

class GeminiAiRepository(
    private val apiKey: String,
    private val modelName: String = DEFAULT_MODEL,
) : AiRepository {

    private val model: GenerativeModel by lazy {
        require(apiKey.isNotBlank()) {
            "Gemini API key is empty. Provide your key before analyzing images."
        }
        GenerativeModel(
            modelName = modelName,
            apiKey = apiKey,
        )
    }

    override suspend fun analyzeImage(imageBytes: ByteArray, subjectName: String): CulturalInsight {
        val response = model.generateContent(
            content {
                image(PlatformImage(imageBytes))
                text(
                    """
                    You are CultureLens, a thoughtful cultural historian.
                    Analyze the uploaded photo and explain:
                    1. What the subject likely represents.
                    2. The cultural or historical significance.
                    3. Notable materials, motifs, or regional context.
                
                    Focus on: $subjectName
                    Respond in exactly this format:
                    Headline: <5-7 word cultural title that mentions the subject and, when possible, its location or era in a simple words>
                    Narrative: <Friendly summary under 250 words covering the three points above>
                    """.trimIndent()
                )
            }
        )

        val rawText = response.text?.trim().orEmpty()
        if (rawText.isBlank()) {
            error("Gemini returned an empty insight.")
        }

        val (headline, narrative) = extractHeadlineAndNarrative(rawText, subjectName)

        val tags = response.candidates
            ?.flatMap { candidate ->
                candidate.safetyRatings?.mapNotNull { it.category?.name } ?: emptyList()
            }.orEmpty()

        return CulturalInsight(
            headline = headline,
            narrative = narrative,
            tags = tags.distinct()
        )
    }

    private fun extractHeadlineAndNarrative(
        rawResponse: String,
        subjectName: String
    ): Pair<String, String> {
        val headlineRegex = Regex("(?i)headline:\\s*(.+)")
        val narrativeRegex = Regex(
            pattern = "(?i)narrative:\\s*(.+)",
            options = setOf(RegexOption.MULTILINE)
        )

        val headline = headlineRegex.find(rawResponse)
            ?.groupValues
            ?.getOrNull(1)
            ?.trim()
            .takeUnless { it.isNullOrBlank() }
            ?: subjectName.ifBlank { "Cultural Insight" }

        val narrative = narrativeRegex.find(rawResponse)
            ?.groupValues
            ?.getOrNull(1)
            ?.trim()
            .takeUnless { it.isNullOrBlank() }
            ?: rawResponse

        return headline to narrative
    }

    companion object {
        const val DEFAULT_MODEL = "gemini-2.5-pro"
    }
}


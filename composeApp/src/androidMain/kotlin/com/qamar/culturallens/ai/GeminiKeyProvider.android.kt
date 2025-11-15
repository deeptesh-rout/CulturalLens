package com.qamar.culturallens.ai


private var storedApiKey: String = BuildConfig.GEMINI_API_KEY

actual object GeminiKeyProvider {
    actual val apiKey: String
        get() = storedApiKey
}


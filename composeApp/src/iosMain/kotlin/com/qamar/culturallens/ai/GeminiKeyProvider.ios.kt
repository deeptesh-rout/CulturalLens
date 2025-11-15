package com.qamar.culturallens.ai

import platform.Foundation.NSBundle

private fun defaultApiKey(): String =
    NSBundle.mainBundle.objectForInfoDictionaryKey("GEMINI_API_KEY") as? String ?: ""

private var storedApiKey: String = defaultApiKey()

actual object GeminiKeyProvider {
    actual val apiKey: String
        get() = storedApiKey
}
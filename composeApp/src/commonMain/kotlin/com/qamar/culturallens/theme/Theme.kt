package com.qamar.culturallens.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val Background = Color(0xFFFCFAF7)
private val TextColor = Color(0xFF1C140D)
private val Primary = Color(0xFFE5801A)
private val Secondary = Color(0xFFF2EDE8)
private val Accent = Color(0xFFE8DBD1)

private val CulturalLightColors = lightColorScheme(
    primary = Primary,
    onPrimary = TextColor,
    primaryContainer = Accent,
    onPrimaryContainer = TextColor,
    secondary = Secondary,
    onSecondary = TextColor,
    secondaryContainer = Accent,
    onSecondaryContainer = TextColor,
    background = Background,
    onBackground = TextColor,
    surface = Background,
    onSurface = TextColor,
    surfaceVariant = Secondary,
    onSurfaceVariant = TextColor,
    outline = TextColor.copy(alpha = 0.4f),
    inverseOnSurface = Background,
    inverseSurface = TextColor,
    tertiary = Accent,
    onTertiary = TextColor,
    error = Color(0xFFB3261E),
    onError = Background,
)

@Composable
fun CulturalLensTheme(
    content: @Composable () -> Unit,
) {
    MaterialTheme(
        typography = pJSTypography(),
        colorScheme = CulturalLightColors,
        content = content
    )
}
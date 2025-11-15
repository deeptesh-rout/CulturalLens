package com.qamar.culturallens.theme

import androidx.compose.material3.Typography
import androidx.compose.runtime.Composable
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import culturallens.composeapp.generated.resources.PlusJakartaSans_Bold
import culturallens.composeapp.generated.resources.PlusJakartaSans_Light
import culturallens.composeapp.generated.resources.PlusJakartaSans_Medium
import culturallens.composeapp.generated.resources.PlusJakartaSans_Regular
import culturallens.composeapp.generated.resources.PlusJakartaSans_SemiBold
import culturallens.composeapp.generated.resources.Res
import org.jetbrains.compose.resources.ExperimentalResourceApi
import org.jetbrains.compose.resources.Font

@OptIn(ExperimentalResourceApi::class)
@Composable
fun pJSFontFamily() = FontFamily(
    Font(Res.font.PlusJakartaSans_Light, weight = FontWeight.Light),
    Font(Res.font.PlusJakartaSans_Regular, weight = FontWeight.Normal),
    Font(Res.font.PlusJakartaSans_Medium, weight = FontWeight.Medium),
    Font(Res.font.PlusJakartaSans_SemiBold, weight = FontWeight.SemiBold),
    Font(Res.font.PlusJakartaSans_Bold, weight = FontWeight.Bold)
)

@Composable
fun pJSTypography() = Typography().run {
    val fontFamily = pJSFontFamily()
    copy(
        displayLarge = displayLarge.copy(fontFamily = fontFamily),
        displayMedium = displayMedium.copy(fontFamily = fontFamily),
        displaySmall = displaySmall.copy(fontFamily = fontFamily),
        headlineLarge = headlineLarge.copy(fontFamily = fontFamily),
        headlineMedium = headlineMedium.copy(fontFamily = fontFamily),
        headlineSmall = headlineSmall.copy(fontFamily = fontFamily),
        titleLarge = titleLarge.copy(fontFamily = fontFamily),
        titleMedium = titleMedium.copy(fontFamily = fontFamily),
        titleSmall = titleSmall.copy(fontFamily = fontFamily),
        bodyLarge = bodyLarge.copy(fontFamily =  fontFamily),
        bodyMedium = bodyMedium.copy(fontFamily = fontFamily),
        bodySmall = bodySmall.copy(fontFamily = fontFamily),
        labelLarge = labelLarge.copy(fontFamily = fontFamily),
        labelMedium = labelMedium.copy(fontFamily = fontFamily),
        labelSmall = labelSmall.copy(fontFamily = fontFamily)
    )
}
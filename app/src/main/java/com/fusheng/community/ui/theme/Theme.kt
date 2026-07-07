package com.fusheng.community.ui.theme

import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

val FushengBlue = Color(0xFF4F7CFF)
val FushengGreen = Color(0xFF20B486)
val FushengPurple = Color(0xFF7C5CFF)
val FushengSurface = Color(0xFFFFFFFF)
val FushengCard = Color(0xFFF7F9FC)
val FushengBlueSoft = Color(0xFFEEF4FF)
val FushengGreenSoft = Color(0xFFEAFBF4)
val FushengPurpleSoft = Color(0xFFF1EEFF)
val FushengText = Color(0xFF121C2A)
val FushengMuted = Color(0xFF667085)
val FushengLine = Color(0xFFE5EAF2)

private val FushengColorScheme: ColorScheme = lightColorScheme(
    primary = FushengBlue,
    secondary = FushengPurple,
    tertiary = FushengGreen,
    background = FushengSurface,
    surface = FushengSurface,
    surfaceVariant = FushengCard,
    onPrimary = Color.White,
    onSecondary = Color.White,
    onBackground = FushengText,
    onSurface = FushengText
)

@Composable
fun FushengTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = FushengColorScheme,
        typography = MaterialTheme.typography,
        content = content
    )
}

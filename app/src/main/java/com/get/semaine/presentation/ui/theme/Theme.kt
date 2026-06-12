package com.get.semaine.presentation.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.graphics.Color

private val DarkColorScheme = darkColorScheme(
    primary              = VioletPrimary,
    onPrimary            = Color.White,
    primaryContainer     = VioletContainer,
    onPrimaryContainer   = VioletLight,
    secondary            = StatGreen,
    onSecondary          = Color.White,
    secondaryContainer   = Color(0xFF003D35),
    onSecondaryContainer = Color(0xFF80FFE8),
    tertiary             = StatOrange,
    onTertiary           = Color.White,
    background           = DarkBg,
    onBackground         = DarkTextPrimary,
    surface              = DarkSurface,
    onSurface            = DarkTextPrimary,
    surfaceVariant       = DarkCard,
    onSurfaceVariant     = DarkTextSecondary,
    outline              = DarkBorder,
    error                = ErrorRed,
    onError              = Color.White
)

private val LightColorScheme = lightColorScheme(
    primary              = VioletPrimary,
    onPrimary            = Color.White,
    primaryContainer     = VioletSoft,
    onPrimaryContainer   = VioletDeep,
    secondary            = StatGreen,
    onSecondary          = Color.White,
    secondaryContainer   = Color(0xFFD0FFF5),
    onSecondaryContainer = Color(0xFF003D35),
    tertiary             = StatOrange,
    onTertiary           = Color.White,
    background           = LightBg,
    onBackground         = LightTextPrimary,
    surface              = LightSurface,
    onSurface            = LightTextPrimary,
    surfaceVariant       = LightCardAlt,
    onSurfaceVariant     = LightTextSecondary,
    outline              = LightBorder,
    error                = ErrorRed,
    onError              = Color.White
)

val LocalDarkTheme = staticCompositionLocalOf { false }

@Composable
fun SemaineGETTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme
    CompositionLocalProvider(LocalDarkTheme provides darkTheme) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography  = Typography,
            content     = content
        )
    }
}
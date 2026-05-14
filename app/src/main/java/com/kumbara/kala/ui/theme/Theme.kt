package com.kumbara.kala.ui.theme

import android.app.Activity
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

private val LightColorScheme = lightColorScheme(
    primary = Terracotta600,
    onPrimary = EarthCream,
    primaryContainer = Terracotta100,
    onPrimaryContainer = Terracotta900,
    secondary = EarthSienna,
    onSecondary = EarthCream,
    secondaryContainer = EarthSand,
    onSecondaryContainer = EarthBrown,
    tertiary = EarthOchre,
    onTertiary = EarthBrown,
    tertiaryContainer = Terracotta50,
    onTertiaryContainer = Terracotta800,
    background = BackgroundLight,
    onBackground = TextPrimaryLight,
    surface = SurfaceLight,
    onSurface = TextPrimaryLight,
    surfaceVariant = EarthSand,
    onSurfaceVariant = TextSecondaryLight,
    error = ErrorRed,
    onError = EarthCream,
    outline = EarthClay,
    outlineVariant = Terracotta200,
)

private val DarkColorScheme = darkColorScheme(
    primary = Terracotta400,
    onPrimary = Terracotta900,
    primaryContainer = Terracotta800,
    onPrimaryContainer = Terracotta100,
    secondary = EarthClay,
    onSecondary = EarthUmber,
    secondaryContainer = EarthBrown,
    onSecondaryContainer = EarthSand,
    tertiary = EarthGold,
    onTertiary = EarthBrown,
    tertiaryContainer = Terracotta900,
    onTertiaryContainer = Terracotta200,
    background = BackgroundDark,
    onBackground = TextPrimaryDark,
    surface = SurfaceDark,
    onSurface = TextPrimaryDark,
    surfaceVariant = CardDark,
    onSurfaceVariant = TextSecondaryDark,
    error = ErrorRed,
    onError = EarthCream,
    outline = EarthSienna,
    outlineVariant = EarthUmber,
)

@Composable
fun KumbaraKalaTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            window.statusBarColor = colorScheme.background.toArgb()
            WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = !darkTheme
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = KumbaraTypography,
        shapes = KumbaraShapes,
        content = content
    )
}

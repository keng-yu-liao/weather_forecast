package com.example.weather.core.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val LightColorScheme = lightColorScheme(
    primary = DeepRed,
    onPrimary = Color.White,
    secondary = CrimsonRed,
    tertiary = BloodOrange,
    background = SurfaceLight,
    surface = SurfaceLight,
    onBackground = DeepRed,
    onSurface = DeepRed
)

private val DarkColorScheme = darkColorScheme(
    primary = CrimsonRed,
    onPrimary = DarkMaroon,
    secondary = DeepRed,
    tertiary = BloodOrange,
    background = SurfaceDark,
    surface = SurfaceDark,
    onBackground = CrimsonRed,
    onSurface = CrimsonRed
)

@Composable
fun WeatherTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme
    MaterialTheme(
        colorScheme = colorScheme,
        typography = WeatherTypography,
        content = content
    )
}

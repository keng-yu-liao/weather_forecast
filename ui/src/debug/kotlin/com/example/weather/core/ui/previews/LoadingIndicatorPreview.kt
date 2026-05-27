package com.example.weather.core.ui.previews

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.PreviewLightDark
import com.example.weather.core.ui.components.LoadingIndicator
import com.example.weather.core.ui.theme.WeatherTheme

@PreviewLightDark
@Composable
private fun LoadingIndicatorPreview() {
    WeatherTheme { LoadingIndicator() }
}

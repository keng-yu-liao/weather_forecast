package com.example.weather.core.ui.previews

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.PreviewLightDark
import com.example.weather.core.ui.components.DailyForecastCard
import com.example.weather.core.ui.theme.WeatherTheme

@PreviewLightDark
@Composable
private fun DailyForecastCardPreview() {
    WeatherTheme {
        DailyForecastCard(
            date = 1716220800L,
            iconCode = "10d",
            minTemp = 18.0,
            maxTemp = 26.0,
            description = "Light rain"
        )
    }
}

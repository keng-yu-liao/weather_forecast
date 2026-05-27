package com.example.weather.core.ui.previews

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.PreviewLightDark
import com.example.weather.core.ui.components.WeatherStat
import com.example.weather.core.ui.components.WeatherStatRow
import com.example.weather.core.ui.theme.WeatherTheme

@PreviewLightDark
@Composable
private fun WeatherStatRowPreview() {
    WeatherTheme {
        WeatherStatRow(
            stats = listOf(
                WeatherStat("Feels Like", "22°C"),
                WeatherStat("Humidity", "65%"),
                WeatherStat("Wind", "5 m/s")
            )
        )
    }
}

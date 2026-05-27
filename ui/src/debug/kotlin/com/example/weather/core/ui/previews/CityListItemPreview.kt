package com.example.weather.core.ui.previews

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.PreviewLightDark
import com.example.weather.core.ui.components.CityListItem
import com.example.weather.core.ui.theme.WeatherTheme

@PreviewLightDark
@Composable
private fun CityListItemPreview() {
    WeatherTheme { CityListItem(cityName = "Tokyo", country = "JP", onClick = {}) }
}

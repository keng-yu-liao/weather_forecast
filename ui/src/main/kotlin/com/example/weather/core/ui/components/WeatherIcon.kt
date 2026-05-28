package com.example.weather.core.ui.components

import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage

@Composable
fun WeatherIcon(
    iconCode: String,
    modifier: Modifier = Modifier,
    size: Dp = 64.dp,
    contentDescription: String = "Weather icon"
) {
    AsyncImage(
        model = "https://openweathermap.org/img/wn/${iconCode}@4x.png",
        contentDescription = contentDescription,
        modifier = modifier.size(size)
    )
}

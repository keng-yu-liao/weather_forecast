package com.example.weather.core.ui.components

import androidx.compose.foundation.clickable
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.ListItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
fun CityListItem(
    cityName: String,
    country: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    ListItem(
        headlineContent = { Text(cityName) },
        supportingContent = {
            Text(
                text = country,
                style = MaterialTheme.typography.labelSmall
            )
        },
        modifier = modifier.clickable(onClick = onClick)
    )
    HorizontalDivider()
}

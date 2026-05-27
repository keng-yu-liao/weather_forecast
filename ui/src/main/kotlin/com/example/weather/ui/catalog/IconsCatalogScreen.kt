package com.example.weather.ui.catalog

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ListItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.weather.core.ui.components.WeatherIcon

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun IconsCatalogScreen(onNavigateBack: () -> Unit) {
    val iconCodes = listOf("01d", "01n", "02d", "03d", "04d", "09d", "10d", "11d", "13d", "50d")

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Weather Icons") },
                navigationIcon = {
                    TextButton(onClick = onNavigateBack) {
                        Text("Back")
                    }
                }
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            items(iconCodes) { code ->
                ListItem(
                    headlineContent = { Text(code) },
                    supportingContent = {
                        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                            WeatherIcon(iconCode = code)
                            Text("OpenWeatherMap icon preview")
                        }
                    }
                )
            }
        }
    }
}

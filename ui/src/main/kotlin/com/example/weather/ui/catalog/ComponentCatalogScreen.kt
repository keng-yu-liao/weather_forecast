package com.example.weather.ui.catalog

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ListItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

data class CatalogEntry(
    val title: String,
    val subtitle: String,
    val onClick: () -> Unit
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ComponentCatalogScreen(
    onOpenIcons: () -> Unit,
    onOpenStats: () -> Unit,
    onOpenForecastCards: () -> Unit,
    onOpenCityItems: () -> Unit,
    onOpenFeedback: () -> Unit
) {
    val entries = listOf(
        CatalogEntry("Weather Icons", "OpenWeatherMap icon samples", onOpenIcons),
        CatalogEntry("Stat Rows", "Common weather stat combinations", onOpenStats),
        CatalogEntry("Forecast Cards", "Daily forecast card variations", onOpenForecastCards),
        CatalogEntry("City Items", "Selectable city list rows", onOpenCityItems),
        CatalogEntry("Feedback States", "Loading and error components", onOpenFeedback)
    )

    Scaffold(
        topBar = { TopAppBar(title = { Text("UI Catalog") }) }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
        ) {
            items(entries) { entry ->
                ListItem(
                    headlineContent = { Text(entry.title) },
                    supportingContent = { Text(entry.subtitle) },
                    modifier = Modifier.clickable(onClick = entry.onClick)
                )
            }
        }
    }
}

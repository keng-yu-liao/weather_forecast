package com.example.weather.ui.catalog

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.weather.core.ui.components.CityListItem

private data class CitySample(val name: String, val country: String)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CityItemCatalogScreen(onNavigateBack: () -> Unit) {
    val cities = listOf(
        CitySample("Tokyo", "JP"),
        CitySample("Cape Town", "ZA"),
        CitySample("Reykjavík", "IS"),
        CitySample("San Francisco", "US")
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("City Items") },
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
            items(cities) { city ->
                CityListItem(
                    cityName = city.name,
                    country = city.country,
                    onClick = {}
                )
            }
        }
    }
}

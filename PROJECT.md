# 🌤️ Weather Forecast App — Android

> Home Assignment: Android weather forecast app built with Kotlin, Jetpack Compose, Coroutines, and Clean Architecture.

---

## 📋 Table of Contents

1. [Overview](#overview)
2. [Tech Stack](#tech-stack)
3. [Project Structure](#project-structure)
4. [Architecture](#architecture)
5. [Module Breakdown](#module-breakdown)
6. [API Setup](#api-setup)
7. [Implementation Guide](#implementation-guide)
8. [How to Build & Run](#how-to-build--run)
9. [AI Tools Used](#ai-tools-used)

---

## Overview

An Android app that displays weather forecasts using a modular Clean Architecture approach. Key features:

- 🌡️ **Today's Forecast** — current weather conditions for a selected city
- 📅 **Weekly Forecast** — 7-day weather outlook
- 🏙️ **City List** — browse and select cities to view their forecasts

---

## Tech Stack

| Layer | Technology |
|---|---|
| Language | Kotlin |
| UI | Jetpack Compose + Material 3 |
| Async | Kotlin Coroutines + Flow |
| DI | Hilt |
| Networking | Retrofit + OkHttp |
| Image Loading | Coil |
| Navigation | Compose Navigation |
| Architecture | Clean Architecture + MVVM |
| API | OpenWeatherMap (free tier) |

---

## Project Structure

```
WeatherForecastApp/
├── app/                          # App entry point, DI setup, Navigation host
│   ├── src/main/
│   │   ├── AndroidManifest.xml
│   │   └── kotlin/com/example/weather/
│   │       ├── MainActivity.kt
│   │       ├── WeatherApplication.kt
│   │       └── navigation/
│   │           └── AppNavGraph.kt
│   └── build.gradle.kts
│
├── core/
│   ├── network/                  # Retrofit client, API interceptors, base DTOs
│   │   ├── src/main/kotlin/com/example/weather/core/network/
│   │   │   ├── WeatherApiService.kt
│   │   │   ├── NetworkModule.kt   (Hilt)
│   │   │   └── dto/
│   │   │       ├── WeatherResponseDto.kt
│   │   │       └── ForecastResponseDto.kt
│   │   └── build.gradle.kts
│   │
│   ├── ui/                       # Shared Compose components, theme, typography, previews
│   │   ├── src/main/kotlin/com/example/weather/core/ui/
│   │   │   ├── theme/
│   │   │   │   ├── Theme.kt          # MaterialTheme setup (light + dark)
│   │   │   │   ├── Color.kt          # Palette tokens
│   │   │   │   └── Type.kt           # Typography scale
│   │   │   └── components/
│   │   │       ├── WeatherIcon.kt         # Coil async icon from OWM code
│   │   │       ├── WeatherStatRow.kt      # Label/value stat chip row
│   │   │       ├── DailyForecastCard.kt   # Card used in weekly list
│   │   │       ├── CityListItem.kt        # Row item for city selection
│   │   │       ├── LoadingIndicator.kt    # Centered CircularProgressIndicator
│   │   │       └── ErrorMessage.kt        # Centered error text + retry button
│   │   ├── src/debug/kotlin/com/example/weather/core/ui/
│   │   │   └── previews/
│   │   │       ├── WeatherIconPreview.kt
│   │   │       ├── WeatherStatRowPreview.kt
│   │   │       ├── DailyForecastCardPreview.kt
│   │   │       ├── CityListItemPreview.kt
│   │   │       ├── LoadingIndicatorPreview.kt
│   │   │       └── ErrorMessagePreview.kt
│   │   └── build.gradle.kts
│   │
│   └── domain/                   # Shared domain models and base interfaces
│       ├── src/main/kotlin/com/example/weather/core/domain/
│       │   ├── model/
│       │   │   ├── Weather.kt
│       │   │   ├── DailyForecast.kt
│       │   │   └── City.kt
│       │   └── repository/
│       │       └── WeatherRepository.kt
│       └── build.gradle.kts
│
├── feature/
│   ├── today/                    # Feature module: today's weather
│   │   ├── src/main/kotlin/com/example/weather/feature/today/
│   │   │   ├── data/
│   │   │   │   ├── TodayWeatherRepositoryImpl.kt
│   │   │   │   └── mapper/
│   │   │   │       └── WeatherMapper.kt
│   │   │   ├── domain/
│   │   │   │   └── usecase/
│   │   │   │       └── GetTodayWeatherUseCase.kt
│   │   │   └── presentation/
│   │   │       ├── TodayWeatherViewModel.kt
│   │   │       ├── TodayWeatherScreen.kt
│   │   │       └── TodayWeatherUiState.kt
│   │   └── build.gradle.kts
│   │
│   ├── week/                     # Feature module: weekly forecast
│   │   ├── src/main/kotlin/com/example/weather/feature/week/
│   │   │   ├── data/
│   │   │   │   ├── WeeklyForecastRepositoryImpl.kt
│   │   │   │   └── mapper/
│   │   │   │       └── ForecastMapper.kt
│   │   │   ├── domain/
│   │   │   │   └── usecase/
│   │   │   │       └── GetWeeklyForecastUseCase.kt
│   │   │   └── presentation/
│   │   │       ├── WeeklyForecastViewModel.kt
│   │   │       ├── WeeklyForecastScreen.kt
│   │   │       └── WeeklyForecastUiState.kt
│   │   └── build.gradle.kts
│   │
│   └── cities/                   # Feature module: city selection
│       ├── src/main/kotlin/com/example/weather/feature/cities/
│       │   ├── data/
│       │   │   └── CityRepositoryImpl.kt
│       │   ├── domain/
│       │   │   └── usecase/
│       │   │       ├── GetCitiesUseCase.kt
│       │   │       └── SearchCitiesUseCase.kt
│       │   └── presentation/
│       │       ├── CityListViewModel.kt
│       │       ├── CityListScreen.kt
│       │       └── CityListUiState.kt
│       └── build.gradle.kts
│
├── ui/                           # Standalone component catalog app (NOT shipped to users)
│   ├── src/main/
│   │   ├── AndroidManifest.xml
│   │   └── kotlin/com/example/weather/ui/
│   │       ├── UiCatalogActivity.kt      # Entry point — full-screen catalog launcher
│   │       ├── UiCatalogNavGraph.kt      # Nav routes for each component group
│   │       ├── catalog/
│   │       │   ├── ComponentCatalogScreen.kt   # Root grid/list of all component groups
│   │       │   ├── IconsCatalogScreen.kt        # WeatherIcon with every OWM icon code
│   │       │   ├── StatRowCatalogScreen.kt      # WeatherStatRow variants
│   │       │   ├── ForecastCardCatalogScreen.kt # DailyForecastCard with sample data
│   │       │   ├── CityItemCatalogScreen.kt     # CityListItem examples
│   │       │   └── FeedbackCatalogScreen.kt     # LoadingIndicator + ErrorMessage
│   │       └── theme/
│   │           └── CatalogTheme.kt              # Wraps WeatherTheme; adds catalog chrome
│   └── build.gradle.kts
│
├── build.gradle.kts              # Root build file
├── settings.gradle.kts           # Module declarations
└── gradle/
    └── libs.versions.toml        # Version catalog
```

---

## Architecture

The project follows **Clean Architecture** layered within each feature module:

```
┌─────────────────────────────────────────┐
│           Presentation Layer            │
│   Compose Screen ← ViewModel ← UiState │
│         (Jetpack Compose + MVVM)        │
├─────────────────────────────────────────┤
│             Domain Layer                │
│      UseCase → Repository (interface)  │
│            Domain Models               │
├─────────────────────────────────────────┤
│              Data Layer                 │
│   RepositoryImpl → API Service / Cache │
│          DTO → Domain Mapper           │
└─────────────────────────────────────────┘
```

**Data flow:**
```
UI Event → ViewModel → UseCase → Repository → API
                                            ↓
UI State ← ViewModel ← UseCase ← Repository ← DTO Mapped to Domain Model
```

**Key principles:**
- Domain layer has **zero Android/framework dependencies**
- Data flows **unidirectionally** via `StateFlow`
- Each feature module is **self-contained** with its own data/domain/presentation layers
- Shared code lives in `core/` modules

---

## Module Breakdown

### `app` module
- Hosts `MainActivity` and the root `NavHost`
- Wires feature-module composable destinations together
- Hilt `@HiltAndroidApp` application class

### `ui` module *(component catalog — debug/development only)*
- A **separate runnable Android application** module used purely during development
- Has its own `applicationId` (`com.example.weather.ui.catalog`) and is **never shipped** to users
- Depends on `core:ui` and renders every component in an interactive catalog
- Organised into catalog screens, one per component group, reachable via a root menu
- Lets developers iterate on components in isolation without touching the main app
- All screens support **live theme switching** (light ↔ dark) via a toggle in the toolbar

### `core:network`
- Retrofit instance with OkHttp logging interceptor
- `WeatherApiService` interface with suspend functions
- Response DTOs (data classes mapping JSON → Kotlin)

### `core:ui`
- **Theme:** Material 3 `Theme.kt` (light/dark), `Color.kt` palette tokens, `Type.kt` typography scale
- **Components (`src/main`):** Pure, stateless composables consumed by all feature modules:
  - `WeatherIcon` — async icon loaded via Coil from OpenWeatherMap icon URL
  - `WeatherStatRow` — horizontal row of labelled stat chips (temp, humidity, wind)
  - `DailyForecastCard` — card with date, icon, min/max temp; used in weekly list
  - `CityListItem` — single-row city name + country for the city list
  - `LoadingIndicator` — centred `CircularProgressIndicator`
  - `ErrorMessage` — centred error text with an optional retry callback button
- **Previews (`src/debug`):** Every component has a dedicated `@Preview` file in `src/debug` so preview classes are excluded from release builds. Both light and dark previews are provided via `@PreviewLightDark`.

### `core:domain`
- Pure Kotlin domain models: `Weather`, `DailyForecast`, `City`
- `WeatherRepository` interface (implemented per feature)

### `feature:today`
- `GetTodayWeatherUseCase` — fetches current weather by city name
- `TodayWeatherViewModel` — exposes `StateFlow<TodayWeatherUiState>`
- `TodayWeatherScreen` — Compose screen showing temperature, humidity, wind, condition icon

### `feature:week`
- `GetWeeklyForecastUseCase` — fetches 7-day forecast
- `WeeklyForecastViewModel` — list of daily summaries
- `WeeklyForecastScreen` — lazy column with day-by-day cards

### `feature:cities`
- `GetCitiesUseCase` / `SearchCitiesUseCase` — static list + search filter
- `CityListViewModel` — filtered city list via `StateFlow`
- `CityListScreen` — searchable list; selecting a city triggers navigation to forecast screens

---

## API Setup

This project uses [OpenWeatherMap](https://openweathermap.org/api) (free tier).

1. Register at https://openweathermap.org and get a free API key.
2. Add your key to `local.properties` (never commit this file):
   ```properties
   WEATHER_API_KEY=your_api_key_here
   ```
3. In `build.gradle.kts` (app module), expose it as a `BuildConfig` field:
   ```kotlin
   android {
       buildFeatures { buildConfig = true }
       defaultConfig {
           val apiKey = project.findProperty("WEATHER_API_KEY") as String? ?: ""
           buildConfigField("String", "WEATHER_API_KEY", "\"$apiKey\"")
       }
   }
   ```
4. Endpoints used:
   - **Current weather:** `GET /data/2.5/weather?q={city}&appid={key}&units=metric`
   - **5-day / 3-hour forecast:** `GET /data/2.5/forecast?q={city}&appid={key}&units=metric`

---

## Implementation Guide

### Step 1 — Project Setup

```bash
# Create project via Android Studio or CLI
# Minimum SDK: 24 (Android 7.0)
# Target SDK: 35
```

**`settings.gradle.kts`**
```kotlin
rootProject.name = "WeatherForecastApp"
include(
    ":app",
    ":ui",                 // Component catalog app
    ":core:network",
    ":core:ui",
    ":core:domain",
    ":feature:today",
    ":feature:week",
    ":feature:cities"
)
```

**`gradle/libs.versions.toml`** (version catalog)
```toml
[versions]
kotlin = "2.0.0"
compose-bom = "2024.06.00"
hilt = "2.51"
retrofit = "2.11.0"
coroutines = "1.8.1"
coil = "2.7.0"

[libraries]
compose-bom = { group = "androidx.compose", name = "compose-bom", version.ref = "compose-bom" }
compose-ui = { group = "androidx.compose.ui", name = "ui" }
compose-material3 = { group = "androidx.compose.material3", name = "material3" }
hilt-android = { group = "com.google.dagger", name = "hilt-android", version.ref = "hilt" }
hilt-compiler = { group = "com.google.dagger", name = "hilt-android-compiler", version.ref = "hilt" }
retrofit-core = { group = "com.squareup.retrofit2", name = "retrofit", version.ref = "retrofit" }
retrofit-gson = { group = "com.squareup.retrofit2", name = "converter-gson", version.ref = "retrofit" }
coroutines-android = { group = "org.jetbrains.kotlinx", name = "kotlinx-coroutines-android", version.ref = "coroutines" }
coil-compose = { group = "io.coil-kt", name = "coil-compose", version.ref = "coil" }
```

---

### Step 2 — `ui` Catalog Module

The `ui` module is a **standalone Android application** that runs independently of `:app`. Its sole purpose is to develop, render, and inspect every component from `core:ui` in a live, interactive environment — no business logic, no network calls.

#### `ui/build.gradle.kts`

```kotlin
plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace   = "com.example.weather.ui.catalog"
    compileSdk  = 35

    defaultConfig {
        applicationId = "com.example.weather.ui.catalog"
        minSdk        = 24
        targetSdk     = 35
        versionCode   = 1
        versionName   = "1.0"
    }

    buildFeatures { compose = true }
    composeOptions {
        kotlinCompilerExtensionVersion = libs.versions.composeCompiler.get()
    }
}

dependencies {
    implementation(project(":core:ui"))           // All shared components & theme

    implementation(platform(libs.compose.bom))
    implementation(libs.compose.ui)
    implementation(libs.compose.ui.tooling)       // Needed to render previews at runtime
    implementation(libs.compose.ui.tooling.preview)
    implementation(libs.compose.material3)
    implementation(libs.androidx.activity.compose)
    implementation(libs.androidx.navigation.compose)
    implementation(libs.coil.compose)
}
```

> `:ui` only depends on `:core:ui` — it intentionally has **no dependency** on `:core:network`, `:core:domain`, or any feature module. All data is hardcoded stubs.

---

#### Entry Point

**`ui/AndroidManifest.xml`**
```xml
<manifest xmlns:android="http://schemas.android.com/apk/res/android">
    <application
        android:label="UI Catalog"
        android:theme="@style/Theme.AppCompat">
        <activity
            android:name=".UiCatalogActivity"
            android:exported="true">
            <intent-filter>
                <action android:name="android.intent.action.MAIN" />
                <category android:name="android.intent.category.LAUNCHER" />
            </intent-filter>
        </activity>
    </application>
</manifest>
```

**`ui/UiCatalogActivity.kt`**
```kotlin
package com.example.weather.ui.catalog

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.weather.core.ui.theme.WeatherTheme

class UiCatalogActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            WeatherTheme {
                UiCatalogNavGraph()
            }
        }
    }
}
```

---

#### Navigation

**`ui/UiCatalogNavGraph.kt`**
```kotlin
package com.example.weather.ui.catalog

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.weather.ui.catalog.catalog.*

@Composable
fun UiCatalogNavGraph() {
    val navController = rememberNavController()
    NavHost(navController, startDestination = "catalog") {
        composable("catalog")       { ComponentCatalogScreen(navController) }
        composable("icons")         { IconsCatalogScreen() }
        composable("stat_row")      { StatRowCatalogScreen() }
        composable("forecast_card") { ForecastCardCatalogScreen() }
        composable("city_item")     { CityItemCatalogScreen() }
        composable("feedback")      { FeedbackCatalogScreen() }
    }
}
```

---

#### Root Catalog Screen

**`ui/catalog/ComponentCatalogScreen.kt`**
```kotlin
package com.example.weather.ui.catalog.catalog

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

private val catalogEntries = listOf(
    "icons"         to "Weather Icons",
    "stat_row"      to "Stat Row",
    "forecast_card" to "Forecast Card",
    "city_item"     to "City List Item",
    "feedback"      to "Loading & Error"
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ComponentCatalogScreen(navController: NavController) {
    Scaffold(
        topBar = { TopAppBar(title = { Text("🌤️ UI Catalog") }) }
    ) { padding ->
        LazyVerticalGrid(
            columns             = GridCells.Fixed(2),
            modifier            = Modifier.padding(padding).fillMaxSize(),
            contentPadding      = PaddingValues(16.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(catalogEntries) { (route, label) ->
                CatalogTile(label = label, onClick = { navController.navigate(route) })
            }
        }
    }
}

@Composable
private fun CatalogTile(label: String, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .aspectRatio(1f)
            .clickable(onClick = onClick)
    ) {
        Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Text(label, style = MaterialTheme.typography.titleMedium)
        }
    }
}
```

---

#### Individual Catalog Screens

**`ui/catalog/IconsCatalogScreen.kt`**
```kotlin
package com.example.weather.ui.catalog.catalog

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.weather.core.ui.components.WeatherIcon

// All day/night OWM icon codes
private val iconCodes = listOf(
    "01d","01n","02d","02n","03d","03n","04d","04n",
    "09d","09n","10d","10n","11d","11n","13d","13n","50d","50n"
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun IconsCatalogScreen() {
    Scaffold(topBar = { TopAppBar(title = { Text("Weather Icons") }) }) { padding ->
        LazyVerticalGrid(
            columns        = GridCells.Fixed(3),
            modifier       = Modifier.padding(padding).fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement   = Arrangement.spacedBy(8.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(iconCodes) { code ->
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    WeatherIcon(iconCode = code, size = 64.dp)
                    Text(code, style = MaterialTheme.typography.labelSmall)
                }
            }
        }
    }
}
```

---

**`ui/catalog/StatRowCatalogScreen.kt`**
```kotlin
package com.example.weather.ui.catalog.catalog

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.weather.core.ui.components.WeatherStat
import com.example.weather.core.ui.components.WeatherStatRow

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StatRowCatalogScreen() {
    Scaffold(topBar = { TopAppBar(title = { Text("Stat Row") }) }) { padding ->
        Column(
            modifier = Modifier.padding(padding).fillMaxSize().padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            SectionLabel("3 stats — typical weather card")
            WeatherStatRow(
                stats = listOf(
                    WeatherStat("Feels Like", "22°C"),
                    WeatherStat("Humidity",   "65%"),
                    WeatherStat("Wind",       "5 m/s")
                )
            )

            SectionLabel("2 stats")
            WeatherStatRow(
                stats = listOf(
                    WeatherStat("Humidity", "80%"),
                    WeatherStat("UV Index", "3")
                )
            )

            SectionLabel("Long values")
            WeatherStatRow(
                stats = listOf(
                    WeatherStat("Feels Like",  "−12°C"),
                    WeatherStat("Visibility",  "10 km"),
                    WeatherStat("Pressure",    "1013 hPa")
                )
            )
        }
    }
}
```

---

**`ui/catalog/ForecastCardCatalogScreen.kt`**
```kotlin
package com.example.weather.ui.catalog.catalog

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.weather.core.ui.components.DailyForecastCard

private data class StubForecast(
    val date: Long, val icon: String, val min: Double, val max: Double, val desc: String
)

private val stubForecasts = listOf(
    StubForecast(1716220800, "01d", 18.0, 28.0, "Clear sky"),
    StubForecast(1716307200, "02d", 17.0, 25.0, "Few clouds"),
    StubForecast(1716393600, "10d", 15.0, 21.0, "Light rain"),
    StubForecast(1716480000, "11d", 13.0, 18.0, "Thunderstorm"),
    StubForecast(1716566400, "13d",  2.0,  8.0, "Snow"),
    StubForecast(1716652800, "50d", 14.0, 19.0, "Mist"),
    StubForecast(1716739200, "01n", 16.0, 24.0, "Clear night")
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ForecastCardCatalogScreen() {
    Scaffold(topBar = { TopAppBar(title = { Text("Forecast Card") }) }) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            stubForecasts.forEach { f ->
                DailyForecastCard(
                    date        = f.date,
                    iconCode    = f.icon,
                    minTemp     = f.min,
                    maxTemp     = f.max,
                    description = f.desc
                )
            }
        }
    }
}
```

---

**`ui/catalog/CityItemCatalogScreen.kt`**
```kotlin
package com.example.weather.ui.catalog.catalog

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.weather.core.ui.components.CityListItem

private val stubCities = listOf(
    "Tokyo" to "JP", "London" to "GB", "New York" to "US",
    "Paris" to "FR", "Sydney" to "AU", "Dubai" to "AE",
    "Singapore" to "SG", "Hong Kong" to "HK"
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CityItemCatalogScreen() {
    Scaffold(topBar = { TopAppBar(title = { Text("City List Item") }) }) { padding ->
        LazyColumn(modifier = Modifier.padding(padding).fillMaxSize()) {
            items(stubCities) { (city, country) ->
                CityListItem(cityName = city, country = country, onClick = {})
            }
        }
    }
}
```

---

**`ui/catalog/FeedbackCatalogScreen.kt`**
```kotlin
package com.example.weather.ui.catalog.catalog

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.weather.core.ui.components.ErrorMessage
import com.example.weather.core.ui.components.LoadingIndicator

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FeedbackCatalogScreen() {
    var showLoading by remember { mutableStateOf(true) }

    Scaffold(topBar = { TopAppBar(title = { Text("Loading & Error") }) }) { padding ->
        Column(
            modifier            = Modifier.padding(padding).fillMaxSize().padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                Button(onClick = { showLoading = true })  { Text("Loading") }
                Button(onClick = { showLoading = false }) { Text("Error") }
            }
            Spacer(Modifier.height(32.dp))
            if (showLoading) {
                LoadingIndicator()
            } else {
                ErrorMessage(
                    message = "Could not load weather data.\nCheck your connection.",
                    onRetry = { showLoading = true }
                )
            }
        }
    }
}
```

---

#### Shared Helper

**`ui/catalog/SectionLabel.kt`** *(used across catalog screens)*
```kotlin
package com.example.weather.ui.catalog.catalog

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable

@Composable
fun SectionLabel(text: String) {
    Text(text, style = MaterialTheme.typography.labelSmall,
        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f))
}
```

---

### Step 3 — Core Domain Models

**`core/domain/model/Weather.kt`**
```kotlin
data class Weather(
    val cityName: String,
    val temperature: Double,       // Celsius
    val feelsLike: Double,
    val humidity: Int,             // %
    val windSpeed: Double,         // m/s
    val description: String,
    val iconCode: String           // e.g. "01d"
)

data class DailyForecast(
    val date: Long,                // Unix timestamp
    val minTemp: Double,
    val maxTemp: Double,
    val iconCode: String,
    val description: String
)

data class City(
    val name: String,
    val country: String
)
```

---

### Step 4 — Repository Interface

**`core/domain/repository/WeatherRepository.kt`**
```kotlin
interface WeatherRepository {
    suspend fun getCurrentWeather(cityName: String): Result<Weather>
    suspend fun getWeeklyForecast(cityName: String): Result<List<DailyForecast>>
}
```

---

### Step 5 — Network Layer

**`core/network/WeatherApiService.kt`**
```kotlin
interface WeatherApiService {
    @GET("data/2.5/weather")
    suspend fun getCurrentWeather(
        @Query("q") cityName: String,
        @Query("appid") apiKey: String = BuildConfig.WEATHER_API_KEY,
        @Query("units") units: String = "metric"
    ): WeatherResponseDto

    @GET("data/2.5/forecast")
    suspend fun getFiveDayForecast(
        @Query("q") cityName: String,
        @Query("appid") apiKey: String = BuildConfig.WEATHER_API_KEY,
        @Query("units") units: String = "metric"
    ): ForecastResponseDto
}
```

**`core/network/NetworkModule.kt`** (Hilt)
```kotlin
@Module
@InstallIn(SingletonComponent::class)
object NetworkModule {
    @Provides @Singleton
    fun provideRetrofit(): Retrofit = Retrofit.Builder()
        .baseUrl("https://api.openweathermap.org/")
        .addConverterFactory(GsonConverterFactory.create())
        .client(OkHttpClient.Builder()
            .addInterceptor(HttpLoggingInterceptor().apply {
                level = HttpLoggingInterceptor.Level.BODY
            }).build())
        .build()

    @Provides @Singleton
    fun provideApiService(retrofit: Retrofit): WeatherApiService =
        retrofit.create(WeatherApiService::class.java)
}
```

---

### Step 6 — `core:ui` Module

#### `build.gradle.kts` (core:ui)

```kotlin
plugins {
    id("com.android.library")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "com.example.weather.core.ui"
    compileSdk = 35

    sourceSets {
        // Previews live in src/debug so they are stripped from release builds
        getByName("debug") {
            kotlin.srcDirs("src/debug/kotlin")
        }
    }
}

dependencies {
    implementation(platform(libs.compose.bom))
    implementation(libs.compose.ui)
    implementation(libs.compose.ui.tooling.preview)   // @Preview runtime
    implementation(libs.compose.material3)
    implementation(libs.coil.compose)

    debugImplementation(libs.compose.ui.tooling)       // Preview renderer (debug only)
}
```

> **Why `src/debug`?** Placing all `@Preview` files under the `debug` source set means they are compiled only for debug builds. Release APKs are not bloated with preview annotations or stub data.

---

#### Theme

**`core/ui/theme/Color.kt`**
```kotlin
package com.example.weather.core.ui.theme

import androidx.compose.ui.graphics.Color

val SkyBlue      = Color(0xFF4FC3F7)
val DeepBlue     = Color(0xFF0277BD)
val SunnyYellow  = Color(0xFFFDD835)
val CloudGrey    = Color(0xFFB0BEC5)
val NightNavy    = Color(0xFF1A237E)
```

**`core/ui/theme/Type.kt`**
```kotlin
package com.example.weather.core.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

val WeatherTypography = Typography(
    displayLarge  = TextStyle(fontWeight = FontWeight.Bold,   fontSize = 57.sp),
    headlineLarge = TextStyle(fontWeight = FontWeight.SemiBold, fontSize = 32.sp),
    titleMedium   = TextStyle(fontWeight = FontWeight.Medium, fontSize = 16.sp),
    bodyMedium    = TextStyle(fontWeight = FontWeight.Normal, fontSize = 14.sp),
    labelSmall    = TextStyle(fontWeight = FontWeight.Normal, fontSize = 11.sp)
)
```

**`core/ui/theme/Theme.kt`**
```kotlin
package com.example.weather.core.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.*
import androidx.compose.runtime.Composable

private val LightColors = lightColorScheme(
    primary   = DeepBlue,
    secondary = SkyBlue,
    background = Color.White,
    surface    = Color.White
)

private val DarkColors = darkColorScheme(
    primary   = SkyBlue,
    secondary = DeepBlue,
    background = NightNavy,
    surface    = NightNavy
)

@Composable
fun WeatherTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = if (darkTheme) DarkColors else LightColors,
        typography  = WeatherTypography,
        content     = content
    )
}
```

---

#### Components

**`core/ui/components/WeatherIcon.kt`**
```kotlin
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
    size: Dp = 64.dp
) {
    AsyncImage(
        model     = "https://openweathermap.org/img/wn/${iconCode}@2x.png",
        contentDescription = "Weather condition icon",
        modifier  = modifier.size(size)
    )
}
```

---

**`core/ui/components/WeatherStatRow.kt`**
```kotlin
package com.example.weather.core.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

data class WeatherStat(val label: String, val value: String)

@Composable
fun WeatherStatRow(
    stats: List<WeatherStat>,
    modifier: Modifier = Modifier
) {
    Row(
        modifier            = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceEvenly
    ) {
        stats.forEach { stat ->
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(
                    text  = stat.value,
                    style = MaterialTheme.typography.titleMedium
                )
                Spacer(Modifier.height(2.dp))
                Text(
                    text  = stat.label,
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                )
            }
        }
    }
}
```

---

**`core/ui/components/DailyForecastCard.kt`**
```kotlin
package com.example.weather.core.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import java.text.SimpleDateFormat
import java.util.*

@Composable
fun DailyForecastCard(
    date: Long,
    iconCode: String,
    minTemp: Double,
    maxTemp: Double,
    description: String,
    modifier: Modifier = Modifier
) {
    val dayLabel = SimpleDateFormat("EEE, d MMM", Locale.getDefault())
        .format(Date(date * 1000L))

    Card(modifier = modifier.fillMaxWidth()) {
        Row(
            modifier              = Modifier.padding(horizontal = 16.dp, vertical = 12.dp),
            verticalAlignment     = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(dayLabel, style = MaterialTheme.typography.bodyMedium, modifier = Modifier.weight(1f))
            WeatherIcon(iconCode = iconCode, size = 40.dp)
            Spacer(Modifier.width(8.dp))
            Text(
                text  = "${minTemp.toInt()}° / ${maxTemp.toInt()}°",
                style = MaterialTheme.typography.titleMedium
            )
        }
    }
}
```

---

**`core/ui/components/CityListItem.kt`**
```kotlin
package com.example.weather.core.ui.components

import androidx.compose.material3.*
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
        headlineContent   = { Text(cityName) },
        supportingContent = { Text(country, style = MaterialTheme.typography.labelSmall) },
        modifier          = modifier.clickable(onClick = onClick)  // requires Modifier.clickable extension
    )
    HorizontalDivider()
}
```

---

**`core/ui/components/LoadingIndicator.kt`**
```kotlin
package com.example.weather.core.ui.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier

@Composable
fun LoadingIndicator(modifier: Modifier = Modifier) {
    Box(
        modifier         = modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        CircularProgressIndicator()
    }
}
```

---

**`core/ui/components/ErrorMessage.kt`**
```kotlin
package com.example.weather.core.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun ErrorMessage(
    message: String,
    modifier: Modifier = Modifier,
    onRetry: (() -> Unit)? = null
) {
    Column(
        modifier              = modifier.fillMaxSize(),
        verticalArrangement   = Arrangement.Center,
        horizontalAlignment   = Alignment.CenterHorizontally
    ) {
        Text(
            text  = message,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.error
        )
        if (onRetry != null) {
            Spacer(Modifier.height(12.dp))
            Button(onClick = onRetry) { Text("Retry") }
        }
    }
}
```

---

#### Previews (`src/debug`)

> Each preview file wraps its component in `WeatherTheme` and uses `@PreviewLightDark` to show both light and dark variants side-by-side in Android Studio.

**`previews/WeatherIconPreview.kt`**
```kotlin
package com.example.weather.core.ui.previews

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.PreviewLightDark
import com.example.weather.core.ui.components.WeatherIcon
import com.example.weather.core.ui.theme.WeatherTheme

@PreviewLightDark
@Composable
private fun WeatherIconPreview() {
    WeatherTheme {
        WeatherIcon(iconCode = "02d")
    }
}
```

**`previews/WeatherStatRowPreview.kt`**
```kotlin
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
                WeatherStat("Humidity",   "65%"),
                WeatherStat("Wind",       "5 m/s")
            )
        )
    }
}
```

**`previews/DailyForecastCardPreview.kt`**
```kotlin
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
            date        = 1716220800L,
            iconCode    = "10d",
            minTemp     = 18.0,
            maxTemp     = 26.0,
            description = "Light rain"
        )
    }
}
```

**`previews/CityListItemPreview.kt`**
```kotlin
package com.example.weather.core.ui.previews

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.PreviewLightDark
import com.example.weather.core.ui.components.CityListItem
import com.example.weather.core.ui.theme.WeatherTheme

@PreviewLightDark
@Composable
private fun CityListItemPreview() {
    WeatherTheme {
        CityListItem(cityName = "Tokyo", country = "JP", onClick = {})
    }
}
```

**`previews/LoadingIndicatorPreview.kt`**
```kotlin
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
```

**`previews/ErrorMessagePreview.kt`**
```kotlin
package com.example.weather.core.ui.previews

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.PreviewLightDark
import com.example.weather.core.ui.components.ErrorMessage
import com.example.weather.core.ui.theme.WeatherTheme

@PreviewLightDark
@Composable
private fun ErrorMessagePreview() {
    WeatherTheme {
        ErrorMessage(
            message = "Could not load weather data.",
            onRetry = {}
        )
    }
}
```

---

### Step 7 — Feature: Today's Weather

**`feature/today/domain/usecase/GetTodayWeatherUseCase.kt`**
```kotlin
class GetTodayWeatherUseCase @Inject constructor(
    private val repository: WeatherRepository
) {
    suspend operator fun invoke(cityName: String): Result<Weather> =
        repository.getCurrentWeather(cityName)
}
```

**`feature/today/presentation/TodayWeatherUiState.kt`**
```kotlin
sealed interface TodayWeatherUiState {
    object Loading : TodayWeatherUiState
    data class Success(val weather: Weather) : TodayWeatherUiState
    data class Error(val message: String) : TodayWeatherUiState
}
```

**`feature/today/presentation/TodayWeatherViewModel.kt`**
```kotlin
@HiltViewModel
class TodayWeatherViewModel @Inject constructor(
    private val getTodayWeather: GetTodayWeatherUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow<TodayWeatherUiState>(TodayWeatherUiState.Loading)
    val uiState: StateFlow<TodayWeatherUiState> = _uiState.asStateFlow()

    fun loadWeather(cityName: String) {
        viewModelScope.launch {
            _uiState.value = TodayWeatherUiState.Loading
            getTodayWeather(cityName)
                .onSuccess { _uiState.value = TodayWeatherUiState.Success(it) }
                .onFailure { _uiState.value = TodayWeatherUiState.Error(it.message ?: "Unknown error") }
        }
    }
}
```

**`feature/today/presentation/TodayWeatherScreen.kt`**
```kotlin
@Composable
fun TodayWeatherScreen(
    cityName: String,
    viewModel: TodayWeatherViewModel = hiltViewModel()
) {
    LaunchedEffect(cityName) { viewModel.loadWeather(cityName) }

    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    when (val state = uiState) {
        is TodayWeatherUiState.Loading -> LoadingIndicator()
        is TodayWeatherUiState.Error   -> ErrorMessage(state.message)
        is TodayWeatherUiState.Success -> TodayWeatherContent(state.weather)
    }
}

@Composable
private fun TodayWeatherContent(weather: Weather) {
    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(weather.cityName, style = MaterialTheme.typography.headlineLarge)
        Spacer(Modifier.height(8.dp))
        WeatherIcon(iconCode = weather.iconCode, size = 96.dp)
        Text("${weather.temperature.toInt()}°C", style = MaterialTheme.typography.displayLarge)
        Text(weather.description.replaceFirstChar { it.uppercase() })
        Spacer(Modifier.height(16.dp))
        // Reuse shared WeatherStatRow from core:ui
        WeatherStatRow(
            stats = listOf(
                WeatherStat("Feels Like", "${weather.feelsLike.toInt()}°C"),
                WeatherStat("Humidity",   "${weather.humidity}%"),
                WeatherStat("Wind",       "${weather.windSpeed} m/s")
            )
        )
    }
}
```

---

### Step 8 — Feature: Weekly Forecast

**`feature/week/presentation/WeeklyForecastScreen.kt`** *(key snippet)*
```kotlin
@Composable
fun WeeklyForecastScreen(
    cityName: String,
    viewModel: WeeklyForecastViewModel = hiltViewModel()
) {
    LaunchedEffect(cityName) { viewModel.loadForecast(cityName) }
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    when (val state = uiState) {
        is WeeklyForecastUiState.Loading -> LoadingIndicator()
        is WeeklyForecastUiState.Error   -> ErrorMessage(state.message)
        is WeeklyForecastUiState.Success -> LazyColumn(
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            // Reuse shared DailyForecastCard from core:ui
            items(state.forecasts) { day ->
                DailyForecastCard(
                    date        = day.date,
                    iconCode    = day.iconCode,
                    minTemp     = day.minTemp,
                    maxTemp     = day.maxTemp,
                    description = day.description
                )
            }
        }
    }
}
```

> **Note:** OpenWeatherMap's free `/forecast` endpoint returns 3-hour intervals for 5 days. Group entries by date and compute daily min/max temperatures in the mapper.

---

### Step 9 — Feature: City List

**`feature/cities/presentation/CityListScreen.kt`** *(key snippet)*
```kotlin
@Composable
fun CityListScreen(
    onCitySelected: (String) -> Unit,
    viewModel: CityListViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    Column {
        OutlinedTextField(
            value = uiState.searchQuery,
            onValueChange = viewModel::onSearchQueryChanged,
            label = { Text("Search city") },
            modifier = Modifier.fillMaxWidth().padding(16.dp)
        )
        LazyColumn {
            items(uiState.cities) { city ->
                // Reuse shared CityListItem from core:ui
                CityListItem(
                    cityName = city.name,
                    country  = city.country,
                    onClick  = { onCitySelected(city.name) }
                )
            }
        }
    }
}
```

---

### Step 10 — Navigation

**`app/navigation/AppNavGraph.kt`**
```kotlin
@Composable
fun AppNavGraph() {
    val navController = rememberNavController()

    NavHost(navController, startDestination = "cities") {
        composable("cities") {
            CityListScreen { cityName ->
                navController.navigate("weather/$cityName")
            }
        }
        composable(
            route = "weather/{cityName}",
            arguments = listOf(navArgument("cityName") { type = NavType.StringType })
        ) { backStackEntry ->
            val cityName = backStackEntry.arguments?.getString("cityName") ?: return@composable
            WeatherTabScreen(cityName = cityName)
        }
    }
}

// Tab host switching between Today and Week screens
@Composable
fun WeatherTabScreen(cityName: String) {
    var selectedTab by remember { mutableIntStateOf(0) }
    Column {
        TabRow(selectedTabIndex = selectedTab) {
            Tab(selected = selectedTab == 0, onClick = { selectedTab = 0 }, text = { Text("Today") })
            Tab(selected = selectedTab == 1, onClick = { selectedTab = 1 }, text = { Text("This Week") })
        }
        when (selectedTab) {
            0 -> TodayWeatherScreen(cityName)
            1 -> WeeklyForecastScreen(cityName)
        }
    }
}
```

---

## How to Build & Run

### Prerequisites
- Android Studio Hedgehog (2023.1.1) or newer
- JDK 17+
- Android SDK API 35

### Steps

```bash
# 1. Clone the repository
git clone https://github.com/your-username/WeatherForecastApp.git
cd WeatherForecastApp

# 2. Add your API key to local.properties
echo "WEATHER_API_KEY=your_openweathermap_key" >> local.properties

# 3. Open in Android Studio and sync Gradle
# 4. Run on emulator or physical device (API 24+)
./gradlew assembleDebug
```

### Run tests
```bash
./gradlew test                 # Unit tests
./gradlew connectedAndroidTest # Instrumentation tests
```

---

## AI Tools Used

| Tool | Purpose |
|---|---|
| **GitHub Copilot** | Code scaffolding, boilerplate generation for ViewModels, UseCases, and Compose screens |
| **ChatGPT / Claude** | Architecture decisions, Clean Architecture layer guidance, project structure planning |

> All generated code was reviewed, understood, and adapted to fit the app's specific requirements. The implementation logic, data flow design, and module boundaries were determined independently.

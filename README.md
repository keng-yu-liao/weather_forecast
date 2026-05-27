# Weather Forecast App

An Android weather forecast app built with Kotlin, Jetpack Compose, and Clean Architecture.

## Features
- 🌡️ Today's weather forecast for any city
- 📅 Weekly (5-day) weather forecast
- 🏙️ Searchable city list with 30 cities

## Tech Stack
- **Language:** Kotlin
- **UI:** Jetpack Compose + Material 3
- **Architecture:** Clean Architecture + MVVM
- **DI:** Hilt
- **Async:** Coroutines + Flow
- **Networking:** Retrofit + OkHttp
- **Images:** Coil
- **API:** OpenWeatherMap (free tier)

## Modules
| Module | Purpose |
|---|---|
| `:app` | Entry point, navigation, DI setup |
| `:ui` | Standalone UI component catalog (dev only) |
| `:core:domain` | Domain models, repository interfaces |
| `:core:network` | Retrofit API, DTOs, WeatherRepository impl |
| `:core:ui` | Shared Compose components + theme |
| `:feature:today` | Today's weather screen |
| `:feature:week` | Weekly forecast screen |
| `:feature:cities` | City selection screen |

## Setup

1. Get a free API key at https://openweathermap.org
2. Add to `local.properties`:
   ```properties
   WEATHER_API_KEY=your_key_here
   ```
3. Build and run

## Build
```bash
./gradlew assembleDebug
```

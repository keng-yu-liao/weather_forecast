# Weather Forecast App

An Android weather forecast app built as a home assignment for ON Android Engineer position.

## Features

- **Today's Weather** — current conditions for any city (temperature, feels-like, humidity, wind, pressure)
- **Weekly Forecast** — 7-day daily forecast with min/max temps and precipitation probability
- **City List** — searchable list of 30 preset cities; tap any city to load its weather

## Tech Stack

| Layer | Technology |
|-------|-----------|
| Language | Kotlin |
| Async | Coroutines |
| UI | Jetpack Compose + Material 3 |
| Architecture | Clean Architecture (domain / data / presentation) |
| DI | Hilt |
| Networking | Retrofit + OkHttp |
| Image loading | Coil |
| Navigation | Navigation Compose |

## Project Structure

```
WeatherForecastApp/
├── app/                        # App shell: DI wiring (API key), navigation
│   └── di/                     # AppModule — provides WEATHER_API_KEY from BuildConfig
├── core/                       # :core module — shared domain models, repo interfaces, API service & networking infra
│   └── core/
│       ├── domain/             # Weather, DailyForecast models + WeatherRepository interface
│       └── network/            # WeatherApiService, DTOs, NetworkModule, WeatherApiKey qualifier
├── feature/
│   ├── cities/                 # :feature:cities — city list feature
│   │   ├── data/               # CityRepositoryImpl
│   │   ├── di/                 # Hilt module
│   │   ├── domain/             # City model, CityRepository, use cases
│   │   └── presentation/       # CityListScreen, ViewModel, UiState
│   ├── today/                  # :feature:today — today weather feature
│   │   ├── data/               # TodayWeatherRepositoryImpl + mapper
│   │   ├── domain/             # GetTodayWeatherUseCase
│   │   └── presentation/       # TodayWeatherScreen, ViewModel, UiState
│   └── week/                   # :feature:week — weekly forecast feature
│       ├── data/               # WeeklyForecastRepositoryImpl + mapper
│       ├── domain/             # GetWeeklyForecastUseCase
│       └── presentation/       # WeeklyForecastScreen, ViewModel, UiState
└── ui/                         # :ui module — shared Compose components & theme
    └── core/ui/
        ├── components/         # DailyForecastCard, WeatherIcon, CityListItem, …
        └── theme/              # Colors, Typography, Theme
```

## Setup

### 1. Get an OpenWeatherMap API key

1. Create a free account at [openweathermap.org](https://openweathermap.org/)
2. Go to **API Keys** in your account dashboard and copy the key

### 2. Add the API key to `local.properties`

```properties
WEATHER_API_KEY=your_api_key_here
```

### 3. Build & run

Open the project in Android Studio and run the `app` configuration on an emulator or device (API 24+).

## Architecture

The app follows **Clean Architecture** layered within each feature:

```
Presentation (ViewModel + Compose Screen)
     ↓
Domain (UseCase → Repository interface)
     ↓
Data (RepositoryImpl → Retrofit API service)
```

The `:feature:cities` module demonstrates **feature modularisation**: it owns its own domain models, use cases, repository implementation, and UI, and is consumed by the `:app` shell via Hilt component injection.

All network infrastructure (Retrofit, OkHttp, `NetworkModule`, `WeatherApiKey` qualifier) lives in `:core`, keeping it co-located with the API service and DTOs. The `:app` module only provides the API key string via `AppModule` using `BuildConfig`.

## API

Weather data is fetched from [OpenWeatherMap](https://openweathermap.org/api):
- `GET /data/2.5/weather` — current weather
- `GET /data/2.5/forecast` — 5-day / 3-hour forecast (aggregated to daily)

## Unit Tests

Unit tests cover the `:feature:today` module across all layers:

| Test file | Coverage |
|-----------|---------|
| `WeatherMapperTest` | DTO → domain mapping, edge cases (empty weather list, null fields) |
| `TodayWeatherRepositoryImplTest` | Success/failure from API, correct city passed, `getWeeklyForecast` stub |
| `GetTodayWeatherUseCaseTest` | Delegation to repository, failure propagation |
| `TodayWeatherViewModelTest` | Loading state, success/error states, fallback message, skip-if-loading, force refresh, retry after failure, city switching |

Run with:
```bash
./gradlew :feature:today:test
```

## AI Tools Used

> See [`ai-tools.md`](./ai-tools.md) for full details.

**GitHub Copilot CLI** (powered by Claude Sonnet) was used throughout this project:

- **Requirements analysis** — Read and summarised the PDF to identify required features and architectural constraints.
- **Gap analysis** — Identified the missing `:feature:cities` Gradle module and scaffolded it (build files, manifests, DI wiring, module registration).
- **Documentation** — Generated this README with setup instructions, architecture overview, and project structure diagram.
- **Unit tests** — Designed and wrote 19 unit tests for the `:feature:today` module covering mapper, repository, use case, and ViewModel layers using JUnit 4, MockK, and `kotlinx-coroutines-test`.
- **Refactoring** — Moved `NetworkModule` and `WeatherApiKey` from `:app` into `:core` to consolidate all network-related code in one module, updated `build.gradle.kts` files accordingly.

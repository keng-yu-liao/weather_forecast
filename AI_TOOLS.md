# AI Tools Used

This project was scaffolded and implemented with the assistance of the following AI tools:

| Tool | How it helped |
|---|---|
| **GitHub Copilot CLI** | Generated the full project structure, module build files, all Kotlin source files, and Compose UI components based on the assignment requirements |
| **Claude (Anthropic)** | Assisted with architecture decisions, Clean Architecture layer design, Hilt multi-module DI setup, and Gradle version catalog configuration |

## What was AI-generated
- Project structure and module breakdown
- All `build.gradle.kts` files and `libs.versions.toml`
- Domain models, repository interfaces, and use cases
- `WeatherRepositoryImpl` with DTO-to-domain mappers
- All Compose screens (CityList, TodayWeather, WeeklyForecast)
- Shared UI components and theme
- Navigation graph setup
- UI catalog module screens and navigation

## What was reviewed/decided independently
- Architecture choices (unified repository in `core:network` vs. per-feature repos)
- Module dependency boundaries (feature modules depend only on `:core:domain` and `:core:ui`)
- API key injection strategy using `@WeatherApiKey` Hilt qualifier
- Grouping of 3-hour forecast slots into daily forecasts
- Decision to use `src/debug` for Compose preview files to exclude from release builds

# AI Tools Used

## GitHub Copilot CLI

**Tool:** GitHub Copilot CLI (powered by Claude Sonnet)

**How it helped:**

- **Assignment analysis** — Read and summarised the PDF requirements to identify which features and architectural constraints needed to be implemented.
- **Gap analysis** — Compared the existing codebase against the assignment requirements and flagged the missing feature-module (`:feature:cities` Gradle module).
- **Feature module extraction** — Scaffolded the `:feature:cities` module: created `build.gradle.kts`, `AndroidManifest.xml`, directory structure, and moved the relevant domain/data/presentation files from `:app` while keeping the same package names so no import changes were needed in the consuming module.
- **Build file updates** — Updated `settings.gradle.kts` and `app/build.gradle.kts` to register and depend on the new module.
- **Unit tests** — Designed and wrote unit tests for the `:feature:today` module. This included: selecting the right test libraries (JUnit 4, MockK, `kotlinx-coroutines-test`), adding them to the version catalog and `build.gradle.kts`, creating the test directory structure, and writing 19 tests across mapper, repository, use case, and ViewModel layers. Used `StandardTestDispatcher` + `advanceUntilIdle()` for deterministic coroutine testing, and a rubber-duck review pass to catch edge cases (loading-state skip, retry-after-failure).
- **Refactoring** — Moved `NetworkModule` and `WeatherApiKey` from `:app` into `:core` to consolidate all network-related code (service, DTOs, Hilt wiring) in one place. Added Hilt/KSP plugins and `okhttp-logging`/`retrofit-gson` dependencies to `:core/build.gradle.kts`, and removed the now-redundant networking deps from `:app`. No import changes were needed since the package name (`com.example.weather.core.network.di`) stayed the same.
- **Documentation** — Generated and kept `README.md` up to date across all changes: project structure tree, architecture description, unit test table, and AI tools summary.

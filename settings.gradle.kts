pluginManagement {
    repositories {
        google()
        mavenCentral()
        gradlePluginPortal()
    }
}
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
    }
}

rootProject.name = "WeatherForecastApp"
include(
    ":app",
    ":core",
    ":ui",
    ":feature:cities",
    ":feature:today",
    ":feature:week"
)

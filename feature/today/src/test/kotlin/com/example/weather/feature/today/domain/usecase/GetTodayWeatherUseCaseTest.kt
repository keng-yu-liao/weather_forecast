package com.example.weather.feature.today.domain.usecase

import com.example.weather.core.domain.model.Weather
import com.example.weather.feature.today.data.TodayWeatherRepositoryImpl
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

class GetTodayWeatherUseCaseTest {

    private lateinit var repository: TodayWeatherRepositoryImpl
    private lateinit var useCase: GetTodayWeatherUseCase

    @Before
    fun setUp() {
        repository = mockk()
        useCase = GetTodayWeatherUseCase(repository)
    }

    private fun buildWeather(cityName: String = "Paris") = Weather(
        cityName = cityName,
        countryCode = "FR",
        temperature = 18.0,
        feelsLike = 17.0,
        tempMin = 14.0,
        tempMax = 22.0,
        pressure = 1008,
        humidity = 70,
        windSpeed = 4.0,
        windDeg = 270,
        visibility = 8000,
        description = "overcast clouds",
        iconCode = "04d",
        sunrise = 1000L,
        sunset = 2000L,
        timestamp = 1500L
    )

    @Test
    fun `invoke delegates to repository and returns success`() = runTest {
        coEvery { repository.getCurrentWeather("Paris") } returns Result.success(buildWeather())

        val result = useCase("Paris")

        assertTrue(result.isSuccess)
        assertEquals("Paris", result.getOrNull()?.cityName)
        coVerify(exactly = 1) { repository.getCurrentWeather("Paris") }
    }

    @Test
    fun `invoke propagates failure from repository`() = runTest {
        coEvery { repository.getCurrentWeather("Paris") } returns Result.failure(RuntimeException("API error"))

        val result = useCase("Paris")

        assertTrue(result.isFailure)
        assertEquals("API error", result.exceptionOrNull()?.message)
    }
}

package com.example.weather.feature.today.data

import com.example.weather.core.network.WeatherApiService
import com.example.weather.core.network.dto.MainDto
import com.example.weather.core.network.dto.SysDto
import com.example.weather.core.network.dto.WeatherConditionDto
import com.example.weather.core.network.dto.WeatherResponseDto
import com.example.weather.core.network.dto.WindDto
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

class TodayWeatherRepositoryImplTest {

    private lateinit var apiService: WeatherApiService
    private lateinit var repository: TodayWeatherRepositoryImpl

    @Before
    fun setUp() {
        apiService = mockk()
        repository = TodayWeatherRepositoryImpl(apiService)
    }

    private fun buildDto() = WeatherResponseDto(
        cityName = "Tokyo",
        sys = SysDto(country = "JP", sunrise = 1000L, sunset = 2000L),
        main = MainDto(temp = 22.0, feelsLike = 21.0, tempMin = 18.0, tempMax = 26.0, pressure = 1010, humidity = 60),
        wind = WindDto(speed = 3.0, deg = 90),
        weather = listOf(WeatherConditionDto(id = 800, main = "Clear", description = "clear sky", icon = "01d")),
        visibility = 9000,
        timestamp = 3000L
    )

    @Test
    fun `getCurrentWeather returns success with mapped domain model`() = runTest {
        coEvery { apiService.getCurrentWeather("Tokyo") } returns buildDto()

        val result = repository.getCurrentWeather("Tokyo")

        assertTrue(result.isSuccess)
        assertEquals("Tokyo", result.getOrNull()?.cityName)
        assertEquals("JP", result.getOrNull()?.countryCode)
        assertEquals(22.0, result.getOrNull()?.temperature)
    }

    @Test
    fun `getCurrentWeather calls api with the correct city name`() = runTest {
        coEvery { apiService.getCurrentWeather("Tokyo") } returns buildDto()

        repository.getCurrentWeather("Tokyo")

        coVerify(exactly = 1) { apiService.getCurrentWeather("Tokyo") }
    }

    @Test
    fun `getCurrentWeather returns failure when api throws`() = runTest {
        coEvery { apiService.getCurrentWeather(any()) } throws RuntimeException("Network error")

        val result = repository.getCurrentWeather("Tokyo")

        assertTrue(result.isFailure)
        assertEquals("Network error", result.exceptionOrNull()?.message)
    }

    @Test
    fun `getWeeklyForecast always returns failure with UnsupportedOperationException`() = runTest {
        val result = repository.getWeeklyForecast("Tokyo")

        assertTrue(result.isFailure)
        assertTrue(result.exceptionOrNull() is UnsupportedOperationException)
    }
}

package com.example.weather.feature.today.presentation

import com.example.weather.core.domain.model.Weather
import com.example.weather.feature.today.domain.usecase.GetTodayWeatherUseCase
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class TodayWeatherViewModelTest {

    private val testDispatcher = StandardTestDispatcher()
    private lateinit var useCase: GetTodayWeatherUseCase
    private lateinit var viewModel: TodayWeatherViewModel

    @Before
    fun setUp() {
        Dispatchers.setMain(testDispatcher)
        useCase = mockk()
        viewModel = TodayWeatherViewModel(useCase)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    private fun buildWeather(cityName: String = "Berlin") = Weather(
        cityName = cityName,
        countryCode = "DE",
        temperature = 12.0,
        feelsLike = 10.0,
        tempMin = 8.0,
        tempMax = 16.0,
        pressure = 1015,
        humidity = 65,
        windSpeed = 6.0,
        windDeg = 45,
        visibility = 7000,
        description = "light rain",
        iconCode = "10d",
        sunrise = 1000L,
        sunset = 2000L,
        timestamp = 1500L
    )

    @Test
    fun `initial state is default`() {
        val state = viewModel.uiState.value

        assertFalse(state.isLoading)
        assertNull(state.weather)
        assertNull(state.errorMessage)
    }

    @Test
    fun `loadWeather sets loading state before coroutine completes`() = runTest {
        coEvery { useCase("Berlin") } returns Result.success(buildWeather())

        viewModel.loadWeather("Berlin")

        // Before advancing: loading should be true
        assertTrue(viewModel.uiState.value.isLoading)
    }

    @Test
    fun `loadWeather emits success state after completion`() = runTest {
        coEvery { useCase("Berlin") } returns Result.success(buildWeather())

        viewModel.loadWeather("Berlin")
        advanceUntilIdle()

        val state = viewModel.uiState.value
        assertFalse(state.isLoading)
        assertNotNull(state.weather)
        assertEquals("Berlin", state.weather?.cityName)
        assertNull(state.errorMessage)
    }

    @Test
    fun `loadWeather emits error state on failure`() = runTest {
        coEvery { useCase("Berlin") } returns Result.failure(RuntimeException("Connection timeout"))

        viewModel.loadWeather("Berlin")
        advanceUntilIdle()

        val state = viewModel.uiState.value
        assertFalse(state.isLoading)
        assertNull(state.weather)
        assertEquals("Connection timeout", state.errorMessage)
    }

    @Test
    fun `loadWeather uses fallback message when exception has no message`() = runTest {
        coEvery { useCase("Berlin") } returns Result.failure(RuntimeException())

        viewModel.loadWeather("Berlin")
        advanceUntilIdle()

        assertEquals("Could not load weather data.", viewModel.uiState.value.errorMessage)
    }

    @Test
    fun `loadWeather skips reload when same city is already loaded`() = runTest {
        coEvery { useCase("Berlin") } returns Result.success(buildWeather())

        viewModel.loadWeather("Berlin")
        advanceUntilIdle()
        viewModel.loadWeather("Berlin") // second call should be skipped
        advanceUntilIdle()

        coVerify(exactly = 1) { useCase("Berlin") }
    }

    @Test
    fun `loadWeather skips reload when same city is already loading`() = runTest {
        coEvery { useCase("Berlin") } returns Result.success(buildWeather())

        viewModel.loadWeather("Berlin")
        // Do NOT advance: coroutine is still in-flight (isLoading = true)
        viewModel.loadWeather("Berlin") // should be skipped
        advanceUntilIdle()

        coVerify(exactly = 1) { useCase("Berlin") }
    }

    @Test
    fun `loadWeather with forceRefresh bypasses cache and reloads`() = runTest {
        coEvery { useCase("Berlin") } returns Result.success(buildWeather())

        viewModel.loadWeather("Berlin")
        advanceUntilIdle()
        viewModel.loadWeather("Berlin", forceRefresh = true)
        advanceUntilIdle()

        coVerify(exactly = 2) { useCase("Berlin") }
    }

    @Test
    fun `loadWeather retries same city after previous failure`() = runTest {
        coEvery { useCase("Berlin") } returnsMany listOf(
            Result.failure(RuntimeException("Timeout")),
            Result.success(buildWeather())
        )

        viewModel.loadWeather("Berlin")
        advanceUntilIdle()
        // After failure, same city should be retryable (loadedCity is set but weather is null)
        viewModel.loadWeather("Berlin")
        advanceUntilIdle()

        coVerify(exactly = 2) { useCase("Berlin") }
        assertNotNull(viewModel.uiState.value.weather)
    }

    @Test
    fun `loadWeather loads new city after different city is loaded`() = runTest {
        coEvery { useCase("Berlin") } returns Result.success(buildWeather("Berlin"))
        coEvery { useCase("Munich") } returns Result.success(buildWeather("Munich"))

        viewModel.loadWeather("Berlin")
        advanceUntilIdle()
        viewModel.loadWeather("Munich")
        advanceUntilIdle()

        assertEquals("Munich", viewModel.uiState.value.weather?.cityName)
        coVerify(exactly = 1) { useCase("Berlin") }
        coVerify(exactly = 1) { useCase("Munich") }
    }
}

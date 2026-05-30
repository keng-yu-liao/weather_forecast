package com.example.weather.feature.today.data.mapper

import com.example.weather.core.network.dto.MainDto
import com.example.weather.core.network.dto.SysDto
import com.example.weather.core.network.dto.WeatherConditionDto
import com.example.weather.core.network.dto.WeatherResponseDto
import com.example.weather.core.network.dto.WindDto
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class WeatherMapperTest {

    private fun buildDto(
        cityName: String = "London",
        country: String = "GB",
        temp: Double = 15.0,
        feelsLike: Double = 13.0,
        tempMin: Double = 10.0,
        tempMax: Double = 20.0,
        pressure: Int = 1013,
        humidity: Int = 80,
        windSpeed: Double = 5.0,
        windDeg: Int? = 180,
        visibility: Int? = 10000,
        weatherConditions: List<WeatherConditionDto> = listOf(
            WeatherConditionDto(id = 800, main = "Clear", description = "clear sky", icon = "01d")
        ),
        sunrise: Long = 1700000000L,
        sunset: Long = 1700040000L,
        timestamp: Long = 1700020000L
    ) = WeatherResponseDto(
        cityName = cityName,
        sys = SysDto(country = country, sunrise = sunrise, sunset = sunset),
        main = MainDto(
            temp = temp, feelsLike = feelsLike, tempMin = tempMin, tempMax = tempMax,
            pressure = pressure, humidity = humidity
        ),
        wind = WindDto(speed = windSpeed, deg = windDeg),
        weather = weatherConditions,
        visibility = visibility,
        timestamp = timestamp
    )

    @Test
    fun `toDomain maps all fields correctly`() {
        val domain = buildDto().toDomain()

        assertEquals("London", domain.cityName)
        assertEquals("GB", domain.countryCode)
        assertEquals(15.0, domain.temperature, 0.0)
        assertEquals(13.0, domain.feelsLike, 0.0)
        assertEquals(10.0, domain.tempMin, 0.0)
        assertEquals(20.0, domain.tempMax, 0.0)
        assertEquals(1013, domain.pressure)
        assertEquals(80, domain.humidity)
        assertEquals(5.0, domain.windSpeed, 0.0)
        assertEquals(180, domain.windDeg)
        assertEquals(10000, domain.visibility)
        assertEquals("clear sky", domain.description)
        assertEquals("01d", domain.iconCode)
        assertEquals(1700000000L, domain.sunrise)
        assertEquals(1700040000L, domain.sunset)
        assertEquals(1700020000L, domain.timestamp)
    }

    @Test
    fun `toDomain uses empty description when weather list is empty`() {
        val domain = buildDto(weatherConditions = emptyList()).toDomain()
        assertEquals("", domain.description)
    }

    @Test
    fun `toDomain uses default icon 01d when weather list is empty`() {
        val domain = buildDto(weatherConditions = emptyList()).toDomain()
        assertEquals("01d", domain.iconCode)
    }

    @Test
    fun `toDomain handles null visibility`() {
        val domain = buildDto(visibility = null).toDomain()
        assertNull(domain.visibility)
    }

    @Test
    fun `toDomain handles null windDeg`() {
        val domain = buildDto(windDeg = null).toDomain()
        assertNull(domain.windDeg)
    }

    @Test
    fun `toDomain takes first weather condition when multiple present`() {
        val conditions = listOf(
            WeatherConditionDto(id = 800, main = "Clear", description = "clear sky", icon = "01d"),
            WeatherConditionDto(id = 801, main = "Clouds", description = "few clouds", icon = "02d")
        )
        val domain = buildDto(weatherConditions = conditions).toDomain()

        assertEquals("clear sky", domain.description)
        assertEquals("01d", domain.iconCode)
    }
}

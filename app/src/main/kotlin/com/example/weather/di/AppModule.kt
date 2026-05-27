package com.example.weather.di

import com.example.weather.BuildConfig
import com.example.weather.core.network.di.WeatherApiKey
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @WeatherApiKey
    fun provideWeatherApiKey(): String = BuildConfig.WEATHER_API_KEY
}

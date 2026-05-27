package com.example.weather.feature.week.data;

import com.example.weather.core.network.WeatherApiService;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata("javax.inject.Singleton")
@QualifierMetadata("com.example.weather.core.network.di.WeatherApiKey")
@DaggerGenerated
@Generated(
    value = "dagger.internal.codegen.ComponentProcessor",
    comments = "https://dagger.dev"
)
@SuppressWarnings({
    "unchecked",
    "rawtypes",
    "KotlinInternal",
    "KotlinInternalInJava",
    "cast",
    "deprecation"
})
public final class WeeklyForecastRepositoryImpl_Factory implements Factory<WeeklyForecastRepositoryImpl> {
  private final Provider<WeatherApiService> apiServiceProvider;

  private final Provider<String> apiKeyProvider;

  public WeeklyForecastRepositoryImpl_Factory(Provider<WeatherApiService> apiServiceProvider,
      Provider<String> apiKeyProvider) {
    this.apiServiceProvider = apiServiceProvider;
    this.apiKeyProvider = apiKeyProvider;
  }

  @Override
  public WeeklyForecastRepositoryImpl get() {
    return newInstance(apiServiceProvider.get(), apiKeyProvider.get());
  }

  public static WeeklyForecastRepositoryImpl_Factory create(
      Provider<WeatherApiService> apiServiceProvider, Provider<String> apiKeyProvider) {
    return new WeeklyForecastRepositoryImpl_Factory(apiServiceProvider, apiKeyProvider);
  }

  public static WeeklyForecastRepositoryImpl newInstance(WeatherApiService apiService,
      String apiKey) {
    return new WeeklyForecastRepositoryImpl(apiService, apiKey);
  }
}

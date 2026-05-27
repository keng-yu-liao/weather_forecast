package com.example.weather.core.network;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata("com.example.weather.core.network.WeatherApiKey")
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
public final class WeatherRepositoryImpl_Factory implements Factory<WeatherRepositoryImpl> {
  private final Provider<WeatherApiService> apiServiceProvider;

  private final Provider<String> apiKeyProvider;

  public WeatherRepositoryImpl_Factory(Provider<WeatherApiService> apiServiceProvider,
      Provider<String> apiKeyProvider) {
    this.apiServiceProvider = apiServiceProvider;
    this.apiKeyProvider = apiKeyProvider;
  }

  @Override
  public WeatherRepositoryImpl get() {
    return newInstance(apiServiceProvider.get(), apiKeyProvider.get());
  }

  public static WeatherRepositoryImpl_Factory create(Provider<WeatherApiService> apiServiceProvider,
      Provider<String> apiKeyProvider) {
    return new WeatherRepositoryImpl_Factory(apiServiceProvider, apiKeyProvider);
  }

  public static WeatherRepositoryImpl newInstance(WeatherApiService apiService, String apiKey) {
    return new WeatherRepositoryImpl(apiService, apiKey);
  }
}

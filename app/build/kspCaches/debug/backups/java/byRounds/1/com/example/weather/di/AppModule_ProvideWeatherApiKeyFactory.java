package com.example.weather.di;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;

@ScopeMetadata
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
public final class AppModule_ProvideWeatherApiKeyFactory implements Factory<String> {
  @Override
  public String get() {
    return provideWeatherApiKey();
  }

  public static AppModule_ProvideWeatherApiKeyFactory create() {
    return InstanceHolder.INSTANCE;
  }

  public static String provideWeatherApiKey() {
    return Preconditions.checkNotNullFromProvides(AppModule.INSTANCE.provideWeatherApiKey());
  }

  private static final class InstanceHolder {
    private static final AppModule_ProvideWeatherApiKeyFactory INSTANCE = new AppModule_ProvideWeatherApiKeyFactory();
  }
}

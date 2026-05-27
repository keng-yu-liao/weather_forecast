package com.example.weather.feature.today.presentation;

import com.example.weather.feature.today.domain.usecase.GetTodayWeatherUseCase;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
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
public final class TodayWeatherViewModel_Factory implements Factory<TodayWeatherViewModel> {
  private final Provider<GetTodayWeatherUseCase> getTodayWeatherProvider;

  public TodayWeatherViewModel_Factory(Provider<GetTodayWeatherUseCase> getTodayWeatherProvider) {
    this.getTodayWeatherProvider = getTodayWeatherProvider;
  }

  @Override
  public TodayWeatherViewModel get() {
    return newInstance(getTodayWeatherProvider.get());
  }

  public static TodayWeatherViewModel_Factory create(
      Provider<GetTodayWeatherUseCase> getTodayWeatherProvider) {
    return new TodayWeatherViewModel_Factory(getTodayWeatherProvider);
  }

  public static TodayWeatherViewModel newInstance(GetTodayWeatherUseCase getTodayWeather) {
    return new TodayWeatherViewModel(getTodayWeather);
  }
}

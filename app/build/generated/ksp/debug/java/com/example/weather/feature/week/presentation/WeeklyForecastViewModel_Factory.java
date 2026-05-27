package com.example.weather.feature.week.presentation;

import com.example.weather.feature.week.domain.usecase.GetWeeklyForecastUseCase;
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
public final class WeeklyForecastViewModel_Factory implements Factory<WeeklyForecastViewModel> {
  private final Provider<GetWeeklyForecastUseCase> getWeeklyForecastProvider;

  public WeeklyForecastViewModel_Factory(
      Provider<GetWeeklyForecastUseCase> getWeeklyForecastProvider) {
    this.getWeeklyForecastProvider = getWeeklyForecastProvider;
  }

  @Override
  public WeeklyForecastViewModel get() {
    return newInstance(getWeeklyForecastProvider.get());
  }

  public static WeeklyForecastViewModel_Factory create(
      Provider<GetWeeklyForecastUseCase> getWeeklyForecastProvider) {
    return new WeeklyForecastViewModel_Factory(getWeeklyForecastProvider);
  }

  public static WeeklyForecastViewModel newInstance(GetWeeklyForecastUseCase getWeeklyForecast) {
    return new WeeklyForecastViewModel(getWeeklyForecast);
  }
}

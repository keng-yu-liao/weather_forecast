package com.example.weather.feature.week.domain.usecase;

import com.example.weather.feature.week.data.WeeklyForecastRepositoryImpl;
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
public final class GetWeeklyForecastUseCase_Factory implements Factory<GetWeeklyForecastUseCase> {
  private final Provider<WeeklyForecastRepositoryImpl> repositoryProvider;

  public GetWeeklyForecastUseCase_Factory(
      Provider<WeeklyForecastRepositoryImpl> repositoryProvider) {
    this.repositoryProvider = repositoryProvider;
  }

  @Override
  public GetWeeklyForecastUseCase get() {
    return newInstance(repositoryProvider.get());
  }

  public static GetWeeklyForecastUseCase_Factory create(
      Provider<WeeklyForecastRepositoryImpl> repositoryProvider) {
    return new GetWeeklyForecastUseCase_Factory(repositoryProvider);
  }

  public static GetWeeklyForecastUseCase newInstance(WeeklyForecastRepositoryImpl repository) {
    return new GetWeeklyForecastUseCase(repository);
  }
}

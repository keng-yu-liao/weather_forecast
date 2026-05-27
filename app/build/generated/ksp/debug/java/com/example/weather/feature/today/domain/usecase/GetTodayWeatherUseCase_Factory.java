package com.example.weather.feature.today.domain.usecase;

import com.example.weather.feature.today.data.TodayWeatherRepositoryImpl;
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
public final class GetTodayWeatherUseCase_Factory implements Factory<GetTodayWeatherUseCase> {
  private final Provider<TodayWeatherRepositoryImpl> repositoryProvider;

  public GetTodayWeatherUseCase_Factory(Provider<TodayWeatherRepositoryImpl> repositoryProvider) {
    this.repositoryProvider = repositoryProvider;
  }

  @Override
  public GetTodayWeatherUseCase get() {
    return newInstance(repositoryProvider.get());
  }

  public static GetTodayWeatherUseCase_Factory create(
      Provider<TodayWeatherRepositoryImpl> repositoryProvider) {
    return new GetTodayWeatherUseCase_Factory(repositoryProvider);
  }

  public static GetTodayWeatherUseCase newInstance(TodayWeatherRepositoryImpl repository) {
    return new GetTodayWeatherUseCase(repository);
  }
}

package com.example.weather.feature.cities.domain.usecase;

import com.example.weather.core.domain.repository.CityRepository;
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
public final class GetCitiesUseCase_Factory implements Factory<GetCitiesUseCase> {
  private final Provider<CityRepository> cityRepositoryProvider;

  public GetCitiesUseCase_Factory(Provider<CityRepository> cityRepositoryProvider) {
    this.cityRepositoryProvider = cityRepositoryProvider;
  }

  @Override
  public GetCitiesUseCase get() {
    return newInstance(cityRepositoryProvider.get());
  }

  public static GetCitiesUseCase_Factory create(Provider<CityRepository> cityRepositoryProvider) {
    return new GetCitiesUseCase_Factory(cityRepositoryProvider);
  }

  public static GetCitiesUseCase newInstance(CityRepository cityRepository) {
    return new GetCitiesUseCase(cityRepository);
  }
}

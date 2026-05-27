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
public final class SearchCitiesUseCase_Factory implements Factory<SearchCitiesUseCase> {
  private final Provider<CityRepository> cityRepositoryProvider;

  public SearchCitiesUseCase_Factory(Provider<CityRepository> cityRepositoryProvider) {
    this.cityRepositoryProvider = cityRepositoryProvider;
  }

  @Override
  public SearchCitiesUseCase get() {
    return newInstance(cityRepositoryProvider.get());
  }

  public static SearchCitiesUseCase_Factory create(
      Provider<CityRepository> cityRepositoryProvider) {
    return new SearchCitiesUseCase_Factory(cityRepositoryProvider);
  }

  public static SearchCitiesUseCase newInstance(CityRepository cityRepository) {
    return new SearchCitiesUseCase(cityRepository);
  }
}

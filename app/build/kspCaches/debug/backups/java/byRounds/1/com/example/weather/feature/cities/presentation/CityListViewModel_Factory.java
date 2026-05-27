package com.example.weather.feature.cities.presentation;

import com.example.weather.feature.cities.domain.usecase.GetCitiesUseCase;
import com.example.weather.feature.cities.domain.usecase.SearchCitiesUseCase;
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
public final class CityListViewModel_Factory implements Factory<CityListViewModel> {
  private final Provider<GetCitiesUseCase> getCitiesProvider;

  private final Provider<SearchCitiesUseCase> searchCitiesProvider;

  public CityListViewModel_Factory(Provider<GetCitiesUseCase> getCitiesProvider,
      Provider<SearchCitiesUseCase> searchCitiesProvider) {
    this.getCitiesProvider = getCitiesProvider;
    this.searchCitiesProvider = searchCitiesProvider;
  }

  @Override
  public CityListViewModel get() {
    return newInstance(getCitiesProvider.get(), searchCitiesProvider.get());
  }

  public static CityListViewModel_Factory create(Provider<GetCitiesUseCase> getCitiesProvider,
      Provider<SearchCitiesUseCase> searchCitiesProvider) {
    return new CityListViewModel_Factory(getCitiesProvider, searchCitiesProvider);
  }

  public static CityListViewModel newInstance(GetCitiesUseCase getCities,
      SearchCitiesUseCase searchCities) {
    return new CityListViewModel(getCities, searchCities);
  }
}

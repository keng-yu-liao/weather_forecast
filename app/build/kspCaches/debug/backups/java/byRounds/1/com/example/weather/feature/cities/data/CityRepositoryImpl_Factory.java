package com.example.weather.feature.cities.data;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;

@ScopeMetadata("javax.inject.Singleton")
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
public final class CityRepositoryImpl_Factory implements Factory<CityRepositoryImpl> {
  @Override
  public CityRepositoryImpl get() {
    return newInstance();
  }

  public static CityRepositoryImpl_Factory create() {
    return InstanceHolder.INSTANCE;
  }

  public static CityRepositoryImpl newInstance() {
    return new CityRepositoryImpl();
  }

  private static final class InstanceHolder {
    private static final CityRepositoryImpl_Factory INSTANCE = new CityRepositoryImpl_Factory();
  }
}

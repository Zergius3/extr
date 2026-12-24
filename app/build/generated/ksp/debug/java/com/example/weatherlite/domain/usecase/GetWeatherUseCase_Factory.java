package com.example.weatherlite.domain.usecase;

import com.example.weatherlite.domain.repository.WeatherRepository;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Provider;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;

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
    "deprecation",
    "nullness:initialization.field.uninitialized"
})
public final class GetWeatherUseCase_Factory implements Factory<GetWeatherUseCase> {
  private final Provider<WeatherRepository> repositoryProvider;

  private GetWeatherUseCase_Factory(Provider<WeatherRepository> repositoryProvider) {
    this.repositoryProvider = repositoryProvider;
  }

  @Override
  public GetWeatherUseCase get() {
    return newInstance(repositoryProvider.get());
  }

  public static GetWeatherUseCase_Factory create(Provider<WeatherRepository> repositoryProvider) {
    return new GetWeatherUseCase_Factory(repositoryProvider);
  }

  public static GetWeatherUseCase newInstance(WeatherRepository repository) {
    return new GetWeatherUseCase(repository);
  }
}

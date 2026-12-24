package com.example.weatherlite.presentation.weather;

import com.example.weatherlite.domain.usecase.GetWeatherUseCase;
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
public final class WeatherViewModel_Factory implements Factory<WeatherViewModel> {
  private final Provider<GetWeatherUseCase> getWeatherProvider;

  private WeatherViewModel_Factory(Provider<GetWeatherUseCase> getWeatherProvider) {
    this.getWeatherProvider = getWeatherProvider;
  }

  @Override
  public WeatherViewModel get() {
    return newInstance(getWeatherProvider.get());
  }

  public static WeatherViewModel_Factory create(Provider<GetWeatherUseCase> getWeatherProvider) {
    return new WeatherViewModel_Factory(getWeatherProvider);
  }

  public static WeatherViewModel newInstance(GetWeatherUseCase getWeather) {
    return new WeatherViewModel(getWeather);
  }
}

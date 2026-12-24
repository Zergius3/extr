package com.example.weatherlite.data.remote;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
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
public final class FakeWeatherApi_Factory implements Factory<FakeWeatherApi> {
  @Override
  public FakeWeatherApi get() {
    return newInstance();
  }

  public static FakeWeatherApi_Factory create() {
    return InstanceHolder.INSTANCE;
  }

  public static FakeWeatherApi newInstance() {
    return new FakeWeatherApi();
  }

  private static final class InstanceHolder {
    static final FakeWeatherApi_Factory INSTANCE = new FakeWeatherApi_Factory();
  }
}

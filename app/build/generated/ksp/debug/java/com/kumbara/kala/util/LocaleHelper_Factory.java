package com.kumbara.kala.util;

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
    "deprecation",
    "nullness:initialization.field.uninitialized"
})
public final class LocaleHelper_Factory implements Factory<LocaleHelper> {
  @Override
  public LocaleHelper get() {
    return newInstance();
  }

  public static LocaleHelper_Factory create() {
    return InstanceHolder.INSTANCE;
  }

  public static LocaleHelper newInstance() {
    return new LocaleHelper();
  }

  private static final class InstanceHolder {
    private static final LocaleHelper_Factory INSTANCE = new LocaleHelper_Factory();
  }
}

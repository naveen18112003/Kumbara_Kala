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
public final class FallbackBenefits_Factory implements Factory<FallbackBenefits> {
  @Override
  public FallbackBenefits get() {
    return newInstance();
  }

  public static FallbackBenefits_Factory create() {
    return InstanceHolder.INSTANCE;
  }

  public static FallbackBenefits newInstance() {
    return new FallbackBenefits();
  }

  private static final class InstanceHolder {
    private static final FallbackBenefits_Factory INSTANCE = new FallbackBenefits_Factory();
  }
}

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
public final class StoryCardRenderer_Factory implements Factory<StoryCardRenderer> {
  @Override
  public StoryCardRenderer get() {
    return newInstance();
  }

  public static StoryCardRenderer_Factory create() {
    return InstanceHolder.INSTANCE;
  }

  public static StoryCardRenderer newInstance() {
    return new StoryCardRenderer();
  }

  private static final class InstanceHolder {
    private static final StoryCardRenderer_Factory INSTANCE = new StoryCardRenderer_Factory();
  }
}

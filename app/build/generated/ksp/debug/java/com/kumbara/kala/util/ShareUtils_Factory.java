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
public final class ShareUtils_Factory implements Factory<ShareUtils> {
  @Override
  public ShareUtils get() {
    return newInstance();
  }

  public static ShareUtils_Factory create() {
    return InstanceHolder.INSTANCE;
  }

  public static ShareUtils newInstance() {
    return new ShareUtils();
  }

  private static final class InstanceHolder {
    private static final ShareUtils_Factory INSTANCE = new ShareUtils_Factory();
  }
}

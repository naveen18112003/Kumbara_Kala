package com.kumbara.kala.di;

import android.content.Context;
import com.kumbara.kala.data.local.file.FileStorageManager;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata("javax.inject.Singleton")
@QualifierMetadata("dagger.hilt.android.qualifiers.ApplicationContext")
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
public final class AppModule_ProvideFileStorageManagerFactory implements Factory<FileStorageManager> {
  private final Provider<Context> contextProvider;

  public AppModule_ProvideFileStorageManagerFactory(Provider<Context> contextProvider) {
    this.contextProvider = contextProvider;
  }

  @Override
  public FileStorageManager get() {
    return provideFileStorageManager(contextProvider.get());
  }

  public static AppModule_ProvideFileStorageManagerFactory create(
      Provider<Context> contextProvider) {
    return new AppModule_ProvideFileStorageManagerFactory(contextProvider);
  }

  public static FileStorageManager provideFileStorageManager(Context context) {
    return Preconditions.checkNotNullFromProvides(AppModule.INSTANCE.provideFileStorageManager(context));
  }
}

package com.kumbara.kala.ui.screen.settings;

import com.kumbara.kala.data.local.datastore.PreferencesManager;
import com.kumbara.kala.data.local.file.FileStorageManager;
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
    "deprecation",
    "nullness:initialization.field.uninitialized"
})
public final class SettingsViewModel_Factory implements Factory<SettingsViewModel> {
  private final Provider<PreferencesManager> preferencesManagerProvider;

  private final Provider<FileStorageManager> fileStorageManagerProvider;

  public SettingsViewModel_Factory(Provider<PreferencesManager> preferencesManagerProvider,
      Provider<FileStorageManager> fileStorageManagerProvider) {
    this.preferencesManagerProvider = preferencesManagerProvider;
    this.fileStorageManagerProvider = fileStorageManagerProvider;
  }

  @Override
  public SettingsViewModel get() {
    return newInstance(preferencesManagerProvider.get(), fileStorageManagerProvider.get());
  }

  public static SettingsViewModel_Factory create(
      Provider<PreferencesManager> preferencesManagerProvider,
      Provider<FileStorageManager> fileStorageManagerProvider) {
    return new SettingsViewModel_Factory(preferencesManagerProvider, fileStorageManagerProvider);
  }

  public static SettingsViewModel newInstance(PreferencesManager preferencesManager,
      FileStorageManager fileStorageManager) {
    return new SettingsViewModel(preferencesManager, fileStorageManager);
  }
}

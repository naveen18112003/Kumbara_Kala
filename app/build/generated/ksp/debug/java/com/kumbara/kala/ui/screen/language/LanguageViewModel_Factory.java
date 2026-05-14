package com.kumbara.kala.ui.screen.language;

import com.kumbara.kala.data.local.datastore.PreferencesManager;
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
public final class LanguageViewModel_Factory implements Factory<LanguageViewModel> {
  private final Provider<PreferencesManager> preferencesManagerProvider;

  public LanguageViewModel_Factory(Provider<PreferencesManager> preferencesManagerProvider) {
    this.preferencesManagerProvider = preferencesManagerProvider;
  }

  @Override
  public LanguageViewModel get() {
    return newInstance(preferencesManagerProvider.get());
  }

  public static LanguageViewModel_Factory create(
      Provider<PreferencesManager> preferencesManagerProvider) {
    return new LanguageViewModel_Factory(preferencesManagerProvider);
  }

  public static LanguageViewModel newInstance(PreferencesManager preferencesManager) {
    return new LanguageViewModel(preferencesManager);
  }
}

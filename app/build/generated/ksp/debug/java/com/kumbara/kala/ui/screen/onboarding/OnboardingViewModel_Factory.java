package com.kumbara.kala.ui.screen.onboarding;

import com.kumbara.kala.data.local.datastore.PreferencesManager;
import com.kumbara.kala.domain.repository.ArtisanRepository;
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
public final class OnboardingViewModel_Factory implements Factory<OnboardingViewModel> {
  private final Provider<ArtisanRepository> artisanRepositoryProvider;

  private final Provider<PreferencesManager> preferencesManagerProvider;

  public OnboardingViewModel_Factory(Provider<ArtisanRepository> artisanRepositoryProvider,
      Provider<PreferencesManager> preferencesManagerProvider) {
    this.artisanRepositoryProvider = artisanRepositoryProvider;
    this.preferencesManagerProvider = preferencesManagerProvider;
  }

  @Override
  public OnboardingViewModel get() {
    return newInstance(artisanRepositoryProvider.get(), preferencesManagerProvider.get());
  }

  public static OnboardingViewModel_Factory create(
      Provider<ArtisanRepository> artisanRepositoryProvider,
      Provider<PreferencesManager> preferencesManagerProvider) {
    return new OnboardingViewModel_Factory(artisanRepositoryProvider, preferencesManagerProvider);
  }

  public static OnboardingViewModel newInstance(ArtisanRepository artisanRepository,
      PreferencesManager preferencesManager) {
    return new OnboardingViewModel(artisanRepository, preferencesManager);
  }
}

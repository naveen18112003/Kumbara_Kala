package com.kumbara.kala.data.repository;

import com.kumbara.kala.data.local.datastore.PreferencesManager;
import com.kumbara.kala.data.remote.api.GeminiApiService;
import com.kumbara.kala.util.FallbackBenefits;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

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
public final class AiBenefitRepositoryImpl_Factory implements Factory<AiBenefitRepositoryImpl> {
  private final Provider<GeminiApiService> geminiApiServiceProvider;

  private final Provider<PreferencesManager> preferencesManagerProvider;

  private final Provider<FallbackBenefits> fallbackBenefitsProvider;

  public AiBenefitRepositoryImpl_Factory(Provider<GeminiApiService> geminiApiServiceProvider,
      Provider<PreferencesManager> preferencesManagerProvider,
      Provider<FallbackBenefits> fallbackBenefitsProvider) {
    this.geminiApiServiceProvider = geminiApiServiceProvider;
    this.preferencesManagerProvider = preferencesManagerProvider;
    this.fallbackBenefitsProvider = fallbackBenefitsProvider;
  }

  @Override
  public AiBenefitRepositoryImpl get() {
    return newInstance(geminiApiServiceProvider.get(), preferencesManagerProvider.get(), fallbackBenefitsProvider.get());
  }

  public static AiBenefitRepositoryImpl_Factory create(
      Provider<GeminiApiService> geminiApiServiceProvider,
      Provider<PreferencesManager> preferencesManagerProvider,
      Provider<FallbackBenefits> fallbackBenefitsProvider) {
    return new AiBenefitRepositoryImpl_Factory(geminiApiServiceProvider, preferencesManagerProvider, fallbackBenefitsProvider);
  }

  public static AiBenefitRepositoryImpl newInstance(GeminiApiService geminiApiService,
      PreferencesManager preferencesManager, FallbackBenefits fallbackBenefits) {
    return new AiBenefitRepositoryImpl(geminiApiService, preferencesManager, fallbackBenefits);
  }
}

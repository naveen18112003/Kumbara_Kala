package com.kumbara.kala.ui.screen.benefit;

import com.kumbara.kala.data.local.datastore.PreferencesManager;
import com.kumbara.kala.data.local.file.FileStorageManager;
import com.kumbara.kala.domain.repository.AiBenefitRepository;
import com.kumbara.kala.domain.repository.AnalyticsRepository;
import com.kumbara.kala.domain.repository.ArtisanRepository;
import com.kumbara.kala.domain.repository.ProductRepository;
import com.kumbara.kala.domain.repository.StoryCardRepository;
import com.kumbara.kala.util.NetworkMonitor;
import com.kumbara.kala.util.StoryCardRenderer;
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
public final class BenefitGeneratorViewModel_Factory implements Factory<BenefitGeneratorViewModel> {
  private final Provider<ProductRepository> productRepositoryProvider;

  private final Provider<ArtisanRepository> artisanRepositoryProvider;

  private final Provider<AiBenefitRepository> aiBenefitRepositoryProvider;

  private final Provider<StoryCardRepository> storyCardRepositoryProvider;

  private final Provider<AnalyticsRepository> analyticsRepositoryProvider;

  private final Provider<StoryCardRenderer> storyCardRendererProvider;

  private final Provider<FileStorageManager> fileStorageManagerProvider;

  private final Provider<NetworkMonitor> networkMonitorProvider;

  private final Provider<PreferencesManager> preferencesManagerProvider;

  public BenefitGeneratorViewModel_Factory(Provider<ProductRepository> productRepositoryProvider,
      Provider<ArtisanRepository> artisanRepositoryProvider,
      Provider<AiBenefitRepository> aiBenefitRepositoryProvider,
      Provider<StoryCardRepository> storyCardRepositoryProvider,
      Provider<AnalyticsRepository> analyticsRepositoryProvider,
      Provider<StoryCardRenderer> storyCardRendererProvider,
      Provider<FileStorageManager> fileStorageManagerProvider,
      Provider<NetworkMonitor> networkMonitorProvider,
      Provider<PreferencesManager> preferencesManagerProvider) {
    this.productRepositoryProvider = productRepositoryProvider;
    this.artisanRepositoryProvider = artisanRepositoryProvider;
    this.aiBenefitRepositoryProvider = aiBenefitRepositoryProvider;
    this.storyCardRepositoryProvider = storyCardRepositoryProvider;
    this.analyticsRepositoryProvider = analyticsRepositoryProvider;
    this.storyCardRendererProvider = storyCardRendererProvider;
    this.fileStorageManagerProvider = fileStorageManagerProvider;
    this.networkMonitorProvider = networkMonitorProvider;
    this.preferencesManagerProvider = preferencesManagerProvider;
  }

  @Override
  public BenefitGeneratorViewModel get() {
    return newInstance(productRepositoryProvider.get(), artisanRepositoryProvider.get(), aiBenefitRepositoryProvider.get(), storyCardRepositoryProvider.get(), analyticsRepositoryProvider.get(), storyCardRendererProvider.get(), fileStorageManagerProvider.get(), networkMonitorProvider.get(), preferencesManagerProvider.get());
  }

  public static BenefitGeneratorViewModel_Factory create(
      Provider<ProductRepository> productRepositoryProvider,
      Provider<ArtisanRepository> artisanRepositoryProvider,
      Provider<AiBenefitRepository> aiBenefitRepositoryProvider,
      Provider<StoryCardRepository> storyCardRepositoryProvider,
      Provider<AnalyticsRepository> analyticsRepositoryProvider,
      Provider<StoryCardRenderer> storyCardRendererProvider,
      Provider<FileStorageManager> fileStorageManagerProvider,
      Provider<NetworkMonitor> networkMonitorProvider,
      Provider<PreferencesManager> preferencesManagerProvider) {
    return new BenefitGeneratorViewModel_Factory(productRepositoryProvider, artisanRepositoryProvider, aiBenefitRepositoryProvider, storyCardRepositoryProvider, analyticsRepositoryProvider, storyCardRendererProvider, fileStorageManagerProvider, networkMonitorProvider, preferencesManagerProvider);
  }

  public static BenefitGeneratorViewModel newInstance(ProductRepository productRepository,
      ArtisanRepository artisanRepository, AiBenefitRepository aiBenefitRepository,
      StoryCardRepository storyCardRepository, AnalyticsRepository analyticsRepository,
      StoryCardRenderer storyCardRenderer, FileStorageManager fileStorageManager,
      NetworkMonitor networkMonitor, PreferencesManager preferencesManager) {
    return new BenefitGeneratorViewModel(productRepository, artisanRepository, aiBenefitRepository, storyCardRepository, analyticsRepository, storyCardRenderer, fileStorageManager, networkMonitor, preferencesManager);
  }
}

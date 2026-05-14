package com.kumbara.kala.ui.screen.analytics;

import com.kumbara.kala.domain.repository.AnalyticsRepository;
import com.kumbara.kala.domain.repository.ProductRepository;
import com.kumbara.kala.domain.repository.StoryCardRepository;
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
public final class AnalyticsViewModel_Factory implements Factory<AnalyticsViewModel> {
  private final Provider<AnalyticsRepository> analyticsRepositoryProvider;

  private final Provider<ProductRepository> productRepositoryProvider;

  private final Provider<StoryCardRepository> storyCardRepositoryProvider;

  public AnalyticsViewModel_Factory(Provider<AnalyticsRepository> analyticsRepositoryProvider,
      Provider<ProductRepository> productRepositoryProvider,
      Provider<StoryCardRepository> storyCardRepositoryProvider) {
    this.analyticsRepositoryProvider = analyticsRepositoryProvider;
    this.productRepositoryProvider = productRepositoryProvider;
    this.storyCardRepositoryProvider = storyCardRepositoryProvider;
  }

  @Override
  public AnalyticsViewModel get() {
    return newInstance(analyticsRepositoryProvider.get(), productRepositoryProvider.get(), storyCardRepositoryProvider.get());
  }

  public static AnalyticsViewModel_Factory create(
      Provider<AnalyticsRepository> analyticsRepositoryProvider,
      Provider<ProductRepository> productRepositoryProvider,
      Provider<StoryCardRepository> storyCardRepositoryProvider) {
    return new AnalyticsViewModel_Factory(analyticsRepositoryProvider, productRepositoryProvider, storyCardRepositoryProvider);
  }

  public static AnalyticsViewModel newInstance(AnalyticsRepository analyticsRepository,
      ProductRepository productRepository, StoryCardRepository storyCardRepository) {
    return new AnalyticsViewModel(analyticsRepository, productRepository, storyCardRepository);
  }
}

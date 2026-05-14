package com.kumbara.kala.ui.screen.home;

import com.kumbara.kala.domain.repository.AnalyticsRepository;
import com.kumbara.kala.domain.repository.ArtisanRepository;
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
public final class HomeViewModel_Factory implements Factory<HomeViewModel> {
  private final Provider<ArtisanRepository> artisanRepositoryProvider;

  private final Provider<ProductRepository> productRepositoryProvider;

  private final Provider<StoryCardRepository> storyCardRepositoryProvider;

  private final Provider<AnalyticsRepository> analyticsRepositoryProvider;

  public HomeViewModel_Factory(Provider<ArtisanRepository> artisanRepositoryProvider,
      Provider<ProductRepository> productRepositoryProvider,
      Provider<StoryCardRepository> storyCardRepositoryProvider,
      Provider<AnalyticsRepository> analyticsRepositoryProvider) {
    this.artisanRepositoryProvider = artisanRepositoryProvider;
    this.productRepositoryProvider = productRepositoryProvider;
    this.storyCardRepositoryProvider = storyCardRepositoryProvider;
    this.analyticsRepositoryProvider = analyticsRepositoryProvider;
  }

  @Override
  public HomeViewModel get() {
    return newInstance(artisanRepositoryProvider.get(), productRepositoryProvider.get(), storyCardRepositoryProvider.get(), analyticsRepositoryProvider.get());
  }

  public static HomeViewModel_Factory create(Provider<ArtisanRepository> artisanRepositoryProvider,
      Provider<ProductRepository> productRepositoryProvider,
      Provider<StoryCardRepository> storyCardRepositoryProvider,
      Provider<AnalyticsRepository> analyticsRepositoryProvider) {
    return new HomeViewModel_Factory(artisanRepositoryProvider, productRepositoryProvider, storyCardRepositoryProvider, analyticsRepositoryProvider);
  }

  public static HomeViewModel newInstance(ArtisanRepository artisanRepository,
      ProductRepository productRepository, StoryCardRepository storyCardRepository,
      AnalyticsRepository analyticsRepository) {
    return new HomeViewModel(artisanRepository, productRepository, storyCardRepository, analyticsRepository);
  }
}

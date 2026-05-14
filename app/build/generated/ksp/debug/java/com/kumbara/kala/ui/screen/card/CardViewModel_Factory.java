package com.kumbara.kala.ui.screen.card;

import android.app.Application;
import com.kumbara.kala.data.local.datastore.PreferencesManager;
import com.kumbara.kala.data.local.file.FileStorageManager;
import com.kumbara.kala.domain.repository.AnalyticsRepository;
import com.kumbara.kala.domain.repository.ProductRepository;
import com.kumbara.kala.domain.repository.StoryCardRepository;
import com.kumbara.kala.util.ShareUtils;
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
public final class CardViewModel_Factory implements Factory<CardViewModel> {
  private final Provider<Application> applicationProvider;

  private final Provider<StoryCardRepository> storyCardRepositoryProvider;

  private final Provider<ProductRepository> productRepositoryProvider;

  private final Provider<AnalyticsRepository> analyticsRepositoryProvider;

  private final Provider<FileStorageManager> fileStorageManagerProvider;

  private final Provider<StoryCardRenderer> storyCardRendererProvider;

  private final Provider<ShareUtils> shareUtilsProvider;

  private final Provider<PreferencesManager> preferencesManagerProvider;

  public CardViewModel_Factory(Provider<Application> applicationProvider,
      Provider<StoryCardRepository> storyCardRepositoryProvider,
      Provider<ProductRepository> productRepositoryProvider,
      Provider<AnalyticsRepository> analyticsRepositoryProvider,
      Provider<FileStorageManager> fileStorageManagerProvider,
      Provider<StoryCardRenderer> storyCardRendererProvider,
      Provider<ShareUtils> shareUtilsProvider,
      Provider<PreferencesManager> preferencesManagerProvider) {
    this.applicationProvider = applicationProvider;
    this.storyCardRepositoryProvider = storyCardRepositoryProvider;
    this.productRepositoryProvider = productRepositoryProvider;
    this.analyticsRepositoryProvider = analyticsRepositoryProvider;
    this.fileStorageManagerProvider = fileStorageManagerProvider;
    this.storyCardRendererProvider = storyCardRendererProvider;
    this.shareUtilsProvider = shareUtilsProvider;
    this.preferencesManagerProvider = preferencesManagerProvider;
  }

  @Override
  public CardViewModel get() {
    return newInstance(applicationProvider.get(), storyCardRepositoryProvider.get(), productRepositoryProvider.get(), analyticsRepositoryProvider.get(), fileStorageManagerProvider.get(), storyCardRendererProvider.get(), shareUtilsProvider.get(), preferencesManagerProvider.get());
  }

  public static CardViewModel_Factory create(Provider<Application> applicationProvider,
      Provider<StoryCardRepository> storyCardRepositoryProvider,
      Provider<ProductRepository> productRepositoryProvider,
      Provider<AnalyticsRepository> analyticsRepositoryProvider,
      Provider<FileStorageManager> fileStorageManagerProvider,
      Provider<StoryCardRenderer> storyCardRendererProvider,
      Provider<ShareUtils> shareUtilsProvider,
      Provider<PreferencesManager> preferencesManagerProvider) {
    return new CardViewModel_Factory(applicationProvider, storyCardRepositoryProvider, productRepositoryProvider, analyticsRepositoryProvider, fileStorageManagerProvider, storyCardRendererProvider, shareUtilsProvider, preferencesManagerProvider);
  }

  public static CardViewModel newInstance(Application application,
      StoryCardRepository storyCardRepository, ProductRepository productRepository,
      AnalyticsRepository analyticsRepository, FileStorageManager fileStorageManager,
      StoryCardRenderer storyCardRenderer, ShareUtils shareUtils,
      PreferencesManager preferencesManager) {
    return new CardViewModel(application, storyCardRepository, productRepository, analyticsRepository, fileStorageManager, storyCardRenderer, shareUtils, preferencesManager);
  }
}

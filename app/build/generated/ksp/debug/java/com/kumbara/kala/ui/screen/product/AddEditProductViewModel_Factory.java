package com.kumbara.kala.ui.screen.product;

import android.app.Application;
import com.kumbara.kala.data.local.file.FileStorageManager;
import com.kumbara.kala.domain.repository.AnalyticsRepository;
import com.kumbara.kala.domain.repository.ProductRepository;
import com.kumbara.kala.util.ImageCompressor;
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
public final class AddEditProductViewModel_Factory implements Factory<AddEditProductViewModel> {
  private final Provider<Application> applicationProvider;

  private final Provider<ProductRepository> productRepositoryProvider;

  private final Provider<AnalyticsRepository> analyticsRepositoryProvider;

  private final Provider<FileStorageManager> fileStorageManagerProvider;

  private final Provider<ImageCompressor> imageCompressorProvider;

  public AddEditProductViewModel_Factory(Provider<Application> applicationProvider,
      Provider<ProductRepository> productRepositoryProvider,
      Provider<AnalyticsRepository> analyticsRepositoryProvider,
      Provider<FileStorageManager> fileStorageManagerProvider,
      Provider<ImageCompressor> imageCompressorProvider) {
    this.applicationProvider = applicationProvider;
    this.productRepositoryProvider = productRepositoryProvider;
    this.analyticsRepositoryProvider = analyticsRepositoryProvider;
    this.fileStorageManagerProvider = fileStorageManagerProvider;
    this.imageCompressorProvider = imageCompressorProvider;
  }

  @Override
  public AddEditProductViewModel get() {
    return newInstance(applicationProvider.get(), productRepositoryProvider.get(), analyticsRepositoryProvider.get(), fileStorageManagerProvider.get(), imageCompressorProvider.get());
  }

  public static AddEditProductViewModel_Factory create(Provider<Application> applicationProvider,
      Provider<ProductRepository> productRepositoryProvider,
      Provider<AnalyticsRepository> analyticsRepositoryProvider,
      Provider<FileStorageManager> fileStorageManagerProvider,
      Provider<ImageCompressor> imageCompressorProvider) {
    return new AddEditProductViewModel_Factory(applicationProvider, productRepositoryProvider, analyticsRepositoryProvider, fileStorageManagerProvider, imageCompressorProvider);
  }

  public static AddEditProductViewModel newInstance(Application application,
      ProductRepository productRepository, AnalyticsRepository analyticsRepository,
      FileStorageManager fileStorageManager, ImageCompressor imageCompressor) {
    return new AddEditProductViewModel(application, productRepository, analyticsRepository, fileStorageManager, imageCompressor);
  }
}

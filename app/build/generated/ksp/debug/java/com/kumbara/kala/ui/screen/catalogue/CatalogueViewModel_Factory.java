package com.kumbara.kala.ui.screen.catalogue;

import com.kumbara.kala.domain.repository.ProductRepository;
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
public final class CatalogueViewModel_Factory implements Factory<CatalogueViewModel> {
  private final Provider<ProductRepository> productRepositoryProvider;

  public CatalogueViewModel_Factory(Provider<ProductRepository> productRepositoryProvider) {
    this.productRepositoryProvider = productRepositoryProvider;
  }

  @Override
  public CatalogueViewModel get() {
    return newInstance(productRepositoryProvider.get());
  }

  public static CatalogueViewModel_Factory create(
      Provider<ProductRepository> productRepositoryProvider) {
    return new CatalogueViewModel_Factory(productRepositoryProvider);
  }

  public static CatalogueViewModel newInstance(ProductRepository productRepository) {
    return new CatalogueViewModel(productRepository);
  }
}

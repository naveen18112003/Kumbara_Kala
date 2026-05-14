package com.kumbara.kala.data.repository;

import com.kumbara.kala.data.local.db.dao.ArtisanDao;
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
public final class ArtisanRepositoryImpl_Factory implements Factory<ArtisanRepositoryImpl> {
  private final Provider<ArtisanDao> artisanDaoProvider;

  public ArtisanRepositoryImpl_Factory(Provider<ArtisanDao> artisanDaoProvider) {
    this.artisanDaoProvider = artisanDaoProvider;
  }

  @Override
  public ArtisanRepositoryImpl get() {
    return newInstance(artisanDaoProvider.get());
  }

  public static ArtisanRepositoryImpl_Factory create(Provider<ArtisanDao> artisanDaoProvider) {
    return new ArtisanRepositoryImpl_Factory(artisanDaoProvider);
  }

  public static ArtisanRepositoryImpl newInstance(ArtisanDao artisanDao) {
    return new ArtisanRepositoryImpl(artisanDao);
  }
}

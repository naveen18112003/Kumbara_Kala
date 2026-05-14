package com.kumbara.kala.di;

import com.kumbara.kala.data.local.db.KumbaraDatabase;
import com.kumbara.kala.data.local.db.dao.ArtisanDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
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
public final class DatabaseModule_ProvideArtisanDaoFactory implements Factory<ArtisanDao> {
  private final Provider<KumbaraDatabase> dbProvider;

  public DatabaseModule_ProvideArtisanDaoFactory(Provider<KumbaraDatabase> dbProvider) {
    this.dbProvider = dbProvider;
  }

  @Override
  public ArtisanDao get() {
    return provideArtisanDao(dbProvider.get());
  }

  public static DatabaseModule_ProvideArtisanDaoFactory create(
      Provider<KumbaraDatabase> dbProvider) {
    return new DatabaseModule_ProvideArtisanDaoFactory(dbProvider);
  }

  public static ArtisanDao provideArtisanDao(KumbaraDatabase db) {
    return Preconditions.checkNotNullFromProvides(DatabaseModule.INSTANCE.provideArtisanDao(db));
  }
}

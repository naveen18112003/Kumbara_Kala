package com.kumbara.kala.di;

import com.kumbara.kala.data.local.db.KumbaraDatabase;
import com.kumbara.kala.data.local.db.dao.StoryCardDao;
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
public final class DatabaseModule_ProvideStoryCardDaoFactory implements Factory<StoryCardDao> {
  private final Provider<KumbaraDatabase> dbProvider;

  public DatabaseModule_ProvideStoryCardDaoFactory(Provider<KumbaraDatabase> dbProvider) {
    this.dbProvider = dbProvider;
  }

  @Override
  public StoryCardDao get() {
    return provideStoryCardDao(dbProvider.get());
  }

  public static DatabaseModule_ProvideStoryCardDaoFactory create(
      Provider<KumbaraDatabase> dbProvider) {
    return new DatabaseModule_ProvideStoryCardDaoFactory(dbProvider);
  }

  public static StoryCardDao provideStoryCardDao(KumbaraDatabase db) {
    return Preconditions.checkNotNullFromProvides(DatabaseModule.INSTANCE.provideStoryCardDao(db));
  }
}

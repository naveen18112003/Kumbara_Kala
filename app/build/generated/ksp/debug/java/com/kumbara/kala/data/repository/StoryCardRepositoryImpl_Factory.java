package com.kumbara.kala.data.repository;

import com.kumbara.kala.data.local.db.dao.StoryCardDao;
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
public final class StoryCardRepositoryImpl_Factory implements Factory<StoryCardRepositoryImpl> {
  private final Provider<StoryCardDao> storyCardDaoProvider;

  public StoryCardRepositoryImpl_Factory(Provider<StoryCardDao> storyCardDaoProvider) {
    this.storyCardDaoProvider = storyCardDaoProvider;
  }

  @Override
  public StoryCardRepositoryImpl get() {
    return newInstance(storyCardDaoProvider.get());
  }

  public static StoryCardRepositoryImpl_Factory create(
      Provider<StoryCardDao> storyCardDaoProvider) {
    return new StoryCardRepositoryImpl_Factory(storyCardDaoProvider);
  }

  public static StoryCardRepositoryImpl newInstance(StoryCardDao storyCardDao) {
    return new StoryCardRepositoryImpl(storyCardDao);
  }
}

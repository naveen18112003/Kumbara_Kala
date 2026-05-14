package com.kumbara.kala.ui.screen.savedcards;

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
public final class SavedCardsViewModel_Factory implements Factory<SavedCardsViewModel> {
  private final Provider<StoryCardRepository> storyCardRepositoryProvider;

  public SavedCardsViewModel_Factory(Provider<StoryCardRepository> storyCardRepositoryProvider) {
    this.storyCardRepositoryProvider = storyCardRepositoryProvider;
  }

  @Override
  public SavedCardsViewModel get() {
    return newInstance(storyCardRepositoryProvider.get());
  }

  public static SavedCardsViewModel_Factory create(
      Provider<StoryCardRepository> storyCardRepositoryProvider) {
    return new SavedCardsViewModel_Factory(storyCardRepositoryProvider);
  }

  public static SavedCardsViewModel newInstance(StoryCardRepository storyCardRepository) {
    return new SavedCardsViewModel(storyCardRepository);
  }
}

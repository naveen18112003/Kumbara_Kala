package com.kumbara.kala.di

import com.kumbara.kala.data.repository.*
import com.kumbara.kala.domain.repository.*
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds @Singleton
    abstract fun bindArtisanRepository(impl: ArtisanRepositoryImpl): ArtisanRepository

    @Binds @Singleton
    abstract fun bindProductRepository(impl: ProductRepositoryImpl): ProductRepository

    @Binds @Singleton
    abstract fun bindStoryCardRepository(impl: StoryCardRepositoryImpl): StoryCardRepository

    @Binds @Singleton
    abstract fun bindAiBenefitRepository(impl: AiBenefitRepositoryImpl): AiBenefitRepository

    @Binds @Singleton
    abstract fun bindAnalyticsRepository(impl: AnalyticsRepositoryImpl): AnalyticsRepository
}

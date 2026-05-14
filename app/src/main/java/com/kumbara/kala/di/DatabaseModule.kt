package com.kumbara.kala.di

import android.content.Context
import androidx.room.Room
import com.kumbara.kala.data.local.db.KumbaraDatabase
import com.kumbara.kala.data.local.db.dao.*
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): KumbaraDatabase {
        return Room.databaseBuilder(
            context,
            KumbaraDatabase::class.java,
            KumbaraDatabase.DATABASE_NAME
        ).fallbackToDestructiveMigration().build()
    }

    @Provides fun provideArtisanDao(db: KumbaraDatabase): ArtisanDao = db.artisanDao()
    @Provides fun provideProductDao(db: KumbaraDatabase): ProductDao = db.productDao()
    @Provides fun provideStoryCardDao(db: KumbaraDatabase): StoryCardDao = db.storyCardDao()
    @Provides fun provideAnalyticsDao(db: KumbaraDatabase): AnalyticsDao = db.analyticsDao()
}

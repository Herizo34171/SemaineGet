package com.get.semaine.di

import android.content.Context
import com.get.semaine.data.local.dao.EventDao
import com.get.semaine.data.local.database.AppDatabase
import com.get.semaine.data.repository.EventRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides @Singleton
    fun provideDatabase(@ApplicationContext ctx: Context): AppDatabase =
        AppDatabase.getDatabase(ctx)

    @Provides @Singleton
    fun provideEventDao(db: AppDatabase): EventDao = db.eventDao()

    @Provides @Singleton
    fun provideEventRepository(dao: EventDao): EventRepository = EventRepository(dao)
}
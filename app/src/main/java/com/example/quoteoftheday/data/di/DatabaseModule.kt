package com.example.quoteoftheday.data.di

import android.content.Context
import androidx.room.Room
import com.example.quoteoftheday.data.db.QuoteDatabase
import com.example.quoteoftheday.data.db.entity.QuoteDao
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
    fun provideQuoteDatabase(@ApplicationContext context: Context): QuoteDatabase = Room.databaseBuilder(
            context,
            QuoteDatabase::class.java, "quote.db"
        ).fallbackToDestructiveMigration().build()

    @Provides
    fun provideQuoteDao(db: QuoteDatabase): QuoteDao = db.quoteDao()
}
package com.example.quoteoftheday.ui

import com.example.quoteoftheday.domain.usecases.QuoteInteractor
import com.example.quoteoftheday.domain.usecases.QuoteUseCase
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton


@Module
@InstallIn(SingletonComponent::class)
abstract class AppModule {

    @Binds
    @Singleton
    abstract fun provideQuoteUseCase(quoteInteractor: QuoteInteractor) : QuoteUseCase
}
package com.example.quoteoftheday.data.di

import com.example.quoteoftheday.data.db.entity.QuoteDao
import com.example.quoteoftheday.data.remote.ApiService
import com.example.quoteoftheday.data.remote.responses.QuoteDto
import com.example.quoteoftheday.data.repoImpl.QuoteRepositoryImpl
import com.example.quoteoftheday.data.utils.ApiMapper
import com.example.quoteoftheday.data.utils.mapper.QuoteApiMapperImpl
import com.example.quoteoftheday.domain.model.Quote
import com.example.quoteoftheday.domain.repository.IQuoteRepository
import com.jakewharton.retrofit2.converter.kotlinx.serialization.asConverterFactory
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object QuoteModule {

    private val json = Json {
        coerceInputValues = true
        ignoreUnknownKeys = true
    }

    private val loggingInterceptor =
        HttpLoggingInterceptor().setLevel(HttpLoggingInterceptor.Level.BODY)

    private val client = OkHttpClient.Builder()
        .addInterceptor(loggingInterceptor)
        .build()

    @Provides
    @Singleton
    fun provideQuoteApiService(): ApiService {
        val contentType = "application/json".toMediaType()
        return Retrofit.Builder()
            .baseUrl("https://favqs.com/api/")
            .addConverterFactory(json.asConverterFactory(contentType))
            .client(client)
            .build()
            .create(ApiService::class.java)
    }

    @Provides
    @Singleton
    fun provideQuoteApiRepoImpl(
        apiService: ApiService,
        apiMapper: ApiMapper<Quote, QuoteDto>,
        quoteDao: QuoteDao
    ): IQuoteRepository = QuoteRepositoryImpl(apiService, apiMapper, quoteDao)

    @Provides
    @Singleton
    fun provideQuoteApiMapperImpl(): ApiMapper<Quote, QuoteDto> = QuoteApiMapperImpl()
}
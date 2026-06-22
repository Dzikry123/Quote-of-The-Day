package com.example.quoteoftheday.domain.usecases

import com.example.quoteoftheday.data.utils.Response
import com.example.quoteoftheday.domain.model.Quote
import kotlinx.coroutines.flow.Flow

interface QuoteUseCase {
    suspend fun getQuoteOfTheDay(): Flow<Response<Quote>>
    suspend fun saveFavoriteQuote(
        quote: Quote
    )
    fun getFavoriteQuotes(): Flow<Response<List<Quote>>>
    suspend fun deleteFavoriteQuote(
        quote: Quote
    )
}
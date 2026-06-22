package com.example.quoteoftheday.domain.usecases

import com.example.quoteoftheday.data.utils.Response
import com.example.quoteoftheday.domain.model.Quote
import com.example.quoteoftheday.domain.repository.IQuoteRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class QuoteInteractor @Inject constructor(
    private val repository: IQuoteRepository
): QuoteUseCase {
    override suspend fun getQuoteOfTheDay(): Flow<Response<Quote>> {
        return repository.getQuoteOfTheDay()
    }

    override suspend fun saveFavoriteQuote(
        quote: Quote
    ) {
        repository.saveFavoriteQuote(quote)
    }

    override fun getFavoriteQuotes(): Flow<Response<List<Quote>>> {
        return repository.getFavoriteQuotes()
    }

    override suspend fun deleteFavoriteQuote(
        quote: Quote
    ) {
        repository.deleteFavoriteQuote(quote)
    }
}
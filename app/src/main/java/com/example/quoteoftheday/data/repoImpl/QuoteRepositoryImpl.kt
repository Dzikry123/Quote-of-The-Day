package com.example.quoteoftheday.data.repoImpl

import android.util.Log
import com.example.quoteoftheday.data.db.entity.QuoteDao
import com.example.quoteoftheday.data.remote.ApiService
import com.example.quoteoftheday.data.remote.responses.QuoteDto
import com.example.quoteoftheday.data.utils.ApiMapper
import com.example.quoteoftheday.data.utils.Response
import com.example.quoteoftheday.data.utils.mapper.toDomain
import com.example.quoteoftheday.data.utils.mapper.toEntity
import com.example.quoteoftheday.domain.model.Quote
import com.example.quoteoftheday.domain.repository.IQuoteRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

class QuoteRepositoryImpl @Inject constructor(
    private val apiService: ApiService,
    private val apiMapper: ApiMapper<Quote, QuoteDto>,
    private val quoteDao: QuoteDao
): IQuoteRepository {
    override suspend fun getQuoteOfTheDay(): Flow<Response<Quote>> = flow {
        emit(Response.Loading())
        try {
            val result = apiService.getQuoteOfTheDay()
            apiMapper.mapToDomain(result).apply {
                emit(Response.Success(this))
            Log.d("success get data", "data : $this")
            }
        } catch (e: Exception) {
            emit(Response.Error(e))
        }
    }

    override suspend fun saveFavoriteQuote(
        quote: Quote
    ) {
        quoteDao.insertFavoriteQuote(
            quote.toEntity()
        )
    }

    override fun getFavoriteQuotes(): Flow<Response<List<Quote>>> = flow {
            emit(Response.Loading())
            try {
                quoteDao.getAllFavoriteQuotes().collect { entities ->
                        emit(
                            Response.Success(
                                entities.map {
                                    it.toDomain()
                                }
                            )
                        )
                    }
            } catch (e: Exception) {
                emit(Response.Error(e))
            }
        }

    override suspend fun deleteFavoriteQuote(
        quote: Quote
    ) {
        quoteDao.deleteFavoriteQuote(
            quote.toEntity()
        )
    }

}
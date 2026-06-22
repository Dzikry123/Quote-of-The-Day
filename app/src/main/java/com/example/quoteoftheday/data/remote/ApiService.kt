package com.example.quoteoftheday.data.remote

import com.example.quoteoftheday.data.remote.responses.QuoteDto
import retrofit2.http.GET

private const val URL = "qotd"

interface ApiService {
    @GET(URL)
    suspend fun getQuoteOfTheDay(): QuoteDto
}
package com.example.quoteoftheday.data.remote.responses

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class QuoteDto(
    @SerialName("quote")
    val quote: DetailResponse
)

@Serializable
data class DetailResponse(
    @SerialName("author")
    val author: String = "",
    @SerialName("body")
    val body: String = "",
    @SerialName("id")
    val id: Int = 0
)
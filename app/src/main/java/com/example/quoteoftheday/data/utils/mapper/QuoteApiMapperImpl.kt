package com.example.quoteoftheday.data.utils.mapper

import com.example.quoteoftheday.data.db.entity.QuoteEntity
import com.example.quoteoftheday.data.remote.responses.QuoteDto
import com.example.quoteoftheday.data.utils.ApiMapper
import com.example.quoteoftheday.domain.model.Quote

class QuoteApiMapperImpl: ApiMapper<Quote, QuoteDto> {
    override fun mapToDomain(apiDto: QuoteDto): Quote {
        return Quote(
            id = apiDto.quote.id,
            author = apiDto.quote.author,
            body = apiDto.quote.body,
        )
    }
}

fun Quote.toEntity(): QuoteEntity {
    return QuoteEntity(
        id = id,
        author = author,
        body = body
    )
}

fun QuoteEntity.toDomain(): Quote {
    return Quote(
        id = id,
        author = author,
        body = body
    )
}
package com.example.quoteoftheday.data.utils

interface ApiMapper<Domain, Entity> {
    fun mapToDomain(apiDto: Entity): Domain
}
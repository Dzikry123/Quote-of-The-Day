package com.example.quoteoftheday.data.db.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "quote")
data class QuoteEntity(
    @PrimaryKey
    val id: Int = 0,
    @ColumnInfo("author")
    val author: String = "",
    @ColumnInfo("body")
    val body: String = "",
    @ColumnInfo("created_at")
    val createdAt: Long = System.currentTimeMillis()
)
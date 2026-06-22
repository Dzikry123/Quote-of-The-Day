package com.example.quoteoftheday.data.db.entity

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface QuoteDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertFavoriteQuote(quote: QuoteEntity)

    @Query("SELECT * FROM quote ORDER BY created_at DESC")
    fun getAllFavoriteQuotes(): Flow<List<QuoteEntity>>

    @Delete
    suspend fun deleteFavoriteQuote(quote: QuoteEntity)
}
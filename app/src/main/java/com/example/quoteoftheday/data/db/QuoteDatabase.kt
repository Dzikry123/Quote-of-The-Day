package com.example.quoteoftheday.data.db

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.quoteoftheday.data.db.entity.QuoteDao
import com.example.quoteoftheday.data.db.entity.QuoteEntity

@Database(entities = [QuoteEntity::class], version = 1, exportSchema = false)
abstract class QuoteDatabase: RoomDatabase() {
    abstract fun quoteDao(): QuoteDao
}
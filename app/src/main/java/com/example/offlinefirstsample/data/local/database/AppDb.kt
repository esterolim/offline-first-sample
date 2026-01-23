package com.example.offlinefirstsample.data.local.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.offlinefirstsample.data.local.dao.TransactionDao
import com.example.offlinefirstsample.data.local.entity.TransactionEntity

@Database(
    entities = [
        TransactionEntity::class
    ],
    version = 1,
    exportSchema = true  // Exports schema for migration testing
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun transactionDao(): TransactionDao

    companion object {
        const val DATABASE_NAME = "offline_first_db"
    }
}
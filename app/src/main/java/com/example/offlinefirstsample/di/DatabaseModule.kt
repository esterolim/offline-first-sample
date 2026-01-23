package com.example.offlinefirstsample.di

import android.content.Context
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.offlinefirstsample.data.local.dao.TransactionDao
import com.example.offlinefirstsample.data.local.database.AppDatabase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Singleton
    @Provides
    fun provideAppDatabase(
        @ApplicationContext context: Context
    ): AppDatabase {
        return Room.databaseBuilder(
            context,
            AppDatabase::class.java,
            AppDatabase.DATABASE_NAME
        )
            // DEVELOPMENT ONLY: Deletes database on schema change
            // In PRODUCTION: Remove this and use migrations!
            .fallbackToDestructiveMigration()

            // Performance optimization
            .setJournalMode(RoomDatabase.JournalMode.AUTOMATIC)

            .build()
    }

    @Provides
    fun provideTransactionDao(database: AppDatabase): TransactionDao {
        return database.transactionDao()
    }
}
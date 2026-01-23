package com.example.offlinefirstsample.di

import com.example.offlinefirstsample.data.local.dao.TransactionDao
import com.example.offlinefirstsample.data.remote.api.TransactionApi
import com.example.offlinefirstsample.data.repository.TransactionRepositoryImpl
import com.example.offlinefirstsample.domain.repository.TransactionRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object RepositoryModule {

    @Singleton
    @Provides
    fun provideTransactionRepository(
        transactionDao: TransactionDao,
        transactionApi: TransactionApi
    ): TransactionRepository {
        return TransactionRepositoryImpl(
            dao = transactionDao,
            api = transactionApi
        )
    }
}
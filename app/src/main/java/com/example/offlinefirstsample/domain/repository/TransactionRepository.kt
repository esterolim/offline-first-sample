package com.example.offlinefirstsample.domain.repository

import com.example.offlinefirstsample.domain.model.Transaction
import kotlinx.coroutines.flow.Flow


interface TransactionRepository {

    fun observeTransactions(): Flow<List<Transaction>>
    suspend fun syncTransactions(): kotlin.Result<Unit>
    suspend fun getTransactionsById(id: String): Transaction?

}
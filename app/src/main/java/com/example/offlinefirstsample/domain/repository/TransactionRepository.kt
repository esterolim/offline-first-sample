package com.example.offlinefirstsample.domain.repository

import com.example.offlinefirstsample.domain.model.Transaction
import kotlinx.coroutines.flow.Flow


interface TransactionRepository {

    fun observeTransactions(): Flow<List<Transaction>>
    suspend fun syncTransactions(): Result<Unit>
    suspend fun getTransactionsById(id: String): Transaction?

}

sealed class Result<out T> {
    data class Success<T>(val data: T) : Result<T>()
    data class Error(val exception: DomainException) : Result<Nothing>()
}

sealed class DomainException : Exception() {

    data class NetworkError(override val message: String) : DomainException()
    data class DatabaseError(override val message: String) : DomainException()
    data object NoInternetConnection : DomainException()
}


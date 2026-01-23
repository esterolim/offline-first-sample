package com.example.offlinefirstsample.domain.usecase

import com.example.offlinefirstsample.domain.model.Transaction
import com.example.offlinefirstsample.domain.repository.TransactionRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetTransactionsUseCase @Inject constructor(
    private val repository: TransactionRepository
) {

    operator fun invoke(): Flow<List<Transaction>> {
        return repository.observeTransactions()
    }
}

class SyncTransactionsUseCase @Inject constructor(
    private val repository: TransactionRepository
) {
    suspend operator fun invoke(): Result<Unit> {
        return repository.syncTransactions()
    }
}

class GetTransactionDetailUseCase @Inject constructor(
    private val repository: TransactionRepository
) {
    suspend operator fun invoke(transactionId: String): Transaction? {
        return repository.getTransactionsById(transactionId)
    }
}
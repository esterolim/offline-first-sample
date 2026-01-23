package com.example.offlinefirstsample.data.repository

import com.example.offlinefirstsample.data.local.dao.TransactionDao
import com.example.offlinefirstsample.data.local.entity.toDomain
import com.example.offlinefirstsample.data.local.entity.toEntity
import com.example.offlinefirstsample.data.remote.api.TransactionApi
import com.example.offlinefirstsample.data.remote.dto.toDomain
import com.example.offlinefirstsample.domain.model.Transaction
import com.example.offlinefirstsample.domain.repository.TransactionRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.io.IOException
import javax.inject.Inject
import kotlin.Result


class TransactionRepositoryImpl @Inject constructor(
    private val dao: TransactionDao,
    private val api: TransactionApi
) : TransactionRepository {

    override fun observeTransactions(): Flow<List<Transaction>> {
        return dao.observeAll().map { entities ->
            entities.toDomain()
        }
    }

    override suspend fun syncTransactions(): Result<Unit> {
        return try {
            // 1. Fetch from API
            val dtos = api.getTransactions()

            // 2. Convert to domain models
            val transactions = dtos.toDomain()

            // 3. Convert to entities and persist
            dao.insertAll(transactions.toEntity())

            // 4. Return success
            // Room will automatically emit new data to observers
            Result.success(Unit)

        } catch (e: IOException) {
            // Network error (no internet, timeout, etc)
            Result.failure(e)

        } catch (e: Exception) {
            // Unexpected error (parsing, database, etc)
            Result.failure(e)
        }
    }

    override suspend fun getTransactionsById(id: String): Transaction? {
        return dao.getById(id).toDomain()
    }
}
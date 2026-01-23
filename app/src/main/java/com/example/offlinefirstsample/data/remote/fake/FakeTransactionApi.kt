package com.example.offlinefirstsample.data.remote.fake

import com.example.offlinefirstsample.data.remote.api.TransactionApi
import com.example.offlinefirstsample.data.remote.dto.TransactionDto
import kotlinx.coroutines.delay
import java.io.IOException


class FakeTransactionApi(
    private val shouldFail: Boolean = false,
    private val delayMillis: Long = 0
) : TransactionApi {

    override suspend fun getTransactions(): List<TransactionDto> {

        if (delayMillis > 0) {
            delay(delayMillis)
        }

        if (shouldFail) {
            throw IOException("Network error")
        }

        return listOf(
            TransactionDto(
                id = "1",
                description = "Starbucks Coffee",
                amountCents = 1599, // R$ 15.99
                type = "debit",
                timestamp = "2026-01-21T09:30:00Z",
                category = "food",
                isPending = false
            ),
            TransactionDto(
                id = "2",
                description = "Salary Deposit",
                amountCents = 500000, // R$ 5000.00
                type = "credit",
                timestamp = "2026-01-20T08:00:00Z",
                category = "income",
                isPending = false
            ),
            TransactionDto(
                id = "3",
                description = "Uber Ride",
                amountCents = 2850, // R$ 28.50
                type = "debit",
                timestamp = "2026-01-19T18:45:00Z",
                category = "transportation",
                isPending = true
            ),
            TransactionDto(
                id = "4",
                description = "Netflix Subscription",
                amountCents = 3990, // R$ 39.90
                type = "debit",
                timestamp = "2026-01-18T12:00:00Z",
                category = "entertainment",
                isPending = false
            )
        )
    }
}
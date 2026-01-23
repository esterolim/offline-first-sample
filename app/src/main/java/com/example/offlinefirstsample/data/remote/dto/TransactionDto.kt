package com.example.offlinefirstsample.data.remote.dto

import com.example.offlinefirstsample.domain.model.SyncStatus
import com.example.offlinefirstsample.domain.model.Transaction
import com.example.offlinefirstsample.domain.model.TransactionType
import com.google.gson.annotations.SerializedName
import java.math.BigDecimal
import java.time.Instant
import java.time.LocalDateTime
import java.time.ZoneOffset

data class TransactionDto(
    @SerializedName("transaction_id")
    val id: String,

    @SerializedName("description")
    val description: String,

    @SerializedName("amount_cents")
    val amountCents: Long, // Amount in cents (avoids float precision issues)

    @SerializedName("type")
    val type: String,

    @SerializedName("timestamp")
    val timestamp: String, // ISO 8601 format

    @SerializedName("category")
    val category: String,

    @SerializedName("is_pending")
    val isPending: Boolean
)

fun TransactionDto.toDomain(): Transaction {
    return Transaction(
        id = id,
        description = description,
        amount = BigDecimal(amountCents).divide(BigDecimal(100)), // cents to decimal
        type = when (type.lowercase()) {
            "debit" -> TransactionType.DEBIT
            "credit" -> TransactionType.CREDIT
            else -> TransactionType.DEBIT // fallback
        },
        date = LocalDateTime.ofInstant(
            Instant.parse(timestamp),
            ZoneOffset.UTC
        ),
        category = category,
        isPending = isPending,
        syncStatus = SyncStatus.SYNCED // Data from server is always synced
    )
}

fun List<TransactionDto>.toDomain(): List<Transaction> = map { it.toDomain() }
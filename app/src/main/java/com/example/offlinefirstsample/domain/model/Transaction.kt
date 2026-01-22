package com.example.offlinefirstsample.domain.model

import java.math.BigDecimal
import java.time.LocalDateTime


data class Transaction(
    val id: String,
    val description: String,
    val amount: BigDecimal,
    val type: TransactionType,
    val date: LocalDateTime,
    val category: String,
    val isPending: Boolean = false,
    val syncStatus: SyncStatus = SyncStatus.SYNCED
)

enum class TransactionType {
    DEBIT,
    CREDIT
}

enum class SyncStatus {
    SYNCED,
    PENDING_SYNC,
    SYNC_FAILED
}
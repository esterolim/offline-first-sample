package com.example.offlinefirstsample.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.offlinefirstsample.domain.model.SyncStatus
import com.example.offlinefirstsample.domain.model.Transaction
import com.example.offlinefirstsample.domain.model.TransactionType
import java.math.BigDecimal
import java.time.LocalDateTime
import java.time.ZoneOffset


@Entity(tableName = "transactions")
data class TransactionEntity(
    @PrimaryKey
    val id: String,
    val description: String,
    val amount: String,
    val type: String,
    val dateMillis: Long,
    val category: String,
    val isPending: Boolean,
    val syncStatus: String
)

// Mapper: Domain Model ↔ Database Entity

fun TransactionEntity.toDomain(): Transaction {
    return Transaction(
        id = id,
        description = description,
        amount = BigDecimal(amount),
        type = TransactionType.valueOf(type),
        date = LocalDateTime.ofEpochSecond(dateMillis / 100, 0, ZoneOffset.UTC),
        category = category,
        isPending = isPending,
        syncStatus = SyncStatus.valueOf(syncStatus)
    )
}

fun Transaction.toEntity(): TransactionEntity {
    return TransactionEntity(
        id = id,
        description = description,
        amount = amount.toString(),
        type = type.name,
        dateMillis = date.toEpochSecond(ZoneOffset.UTC) * 1000,
        category = category,
        isPending = isPending,
        syncStatus = syncStatus.name

    )
}


// Extension for lists (common operation in repositories)
fun List<TransactionEntity>.toDomain(): List<Transaction> = map { it.toDomain() }
fun List<Transaction>.toEntity(): List<TransactionEntity> = map { it.toEntity() }

package com.example.moneymate.domain.repository

import com.example.moneymate.domain.model.Transaction
import kotlinx.coroutines.flow.Flow
import java.util.UUID

interface TransactionRepository {
    fun getTransactions(): Flow<List<Transaction>>
    suspend fun refreshTransactions(): Result<Unit>
    suspend fun createTransaction(transaction: Transaction): Result<Unit>
    suspend fun deleteTransaction(id: UUID): Result<Unit>
}

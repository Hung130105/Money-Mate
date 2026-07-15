package com.example.moneymate.data.repository

import com.example.moneymate.data.remote.MoneyMateApi
import com.example.moneymate.data.remote.dto.TransactionRequest
import com.example.moneymate.data.remote.dto.TransactionResponse
import com.example.moneymate.domain.model.CategoryType
import com.example.moneymate.domain.model.Transaction
import com.example.moneymate.domain.repository.TransactionRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import java.math.BigDecimal
import java.time.LocalDate
import java.util.UUID
import javax.inject.Inject

class TransactionRepositoryImpl @Inject constructor(
    private val api: MoneyMateApi
) : TransactionRepository {

    private val _transactions = MutableStateFlow<List<Transaction>>(emptyList())

    override fun getTransactions(): Flow<List<Transaction>> = _transactions.asStateFlow()

    override suspend fun refreshTransactions(): Result<Unit> {
        return try {
            val response = api.getTransactions()
            _transactions.value = response.map { it.toDomain() }
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun createTransaction(transaction: Transaction): Result<Unit> {
        return try {
            api.createTransaction(transaction.toRequest())
            refreshTransactions()
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun deleteTransaction(id: UUID): Result<Unit> {
        return Result.failure(NotImplementedError())
    }

    private fun TransactionResponse.toDomain() = Transaction(
        id = UUID.fromString(id),
        walletId = UUID.fromString(walletId),
        categoryId = UUID.fromString(categoryId),
        amount = BigDecimal.valueOf(amount),
        type = CategoryType.valueOf(type),
        description = description,
        transactionDate = LocalDate.parse(transactionDate),
        monthYear = monthYear,
        recurringRule = recurringRule,
        metadata = metadata
    )

    private fun Transaction.toRequest() = TransactionRequest(
        walletId = walletId.toString(),
        categoryId = categoryId.toString(),
        amount = amount.toDouble(),
        type = type.name,
        description = description,
        transactionDate = transactionDate.toString(),
        recurringRule = recurringRule,
        metadata = metadata
    )
}

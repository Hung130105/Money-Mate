package com.example.moneymate.service

import com.example.moneymate.dto.TransactionRequest
import com.example.moneymate.dto.TransactionResponse
import com.example.moneymate.entity.TransactionEntity
import com.example.moneymate.entity.UserEntity
import com.example.moneymate.repository.TransactionRepository
import com.example.moneymate.repository.UserRepository
import org.springframework.security.core.context.SecurityContextHolder
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import java.util.UUID

@Service
class TransactionService(
    private val transactionRepository: TransactionRepository,
    private val userRepository: UserRepository
) {

    private fun getCurrentUser(): UserEntity {
        val email = SecurityContextHolder.getContext().authentication.name
        return userRepository.findByEmail(email).orElseThrow { RuntimeException("User not found") }
    }

    fun getAllTransactions(): List<TransactionResponse> {
        val user = getCurrentUser()
        return transactionRepository.findByUserIdAndDeletedAtIsNullOrderByTransactionDateDesc(user.id!!)
            .map { it.toResponse() }
    }

    @Transactional
    fun createTransaction(request: TransactionRequest): TransactionResponse {
        val user = getCurrentUser()
        val transaction = TransactionEntity(
            userId = user.id!!,
            walletId = request.walletId,
            categoryId = request.categoryId,
            amount = request.amount,
            type = request.type,
            description = request.description,
            transactionDate = request.transactionDate,
            recurringRule = request.recurringRule,
            metadata = request.metadata
        )
        // Wallet balance will be updated by PostgreSQL Trigger trigger_update_wallet_balance
        return transactionRepository.save(transaction).toResponse()
    }

    private fun TransactionEntity.toResponse() = TransactionResponse(
        id = id!!,
        walletId = walletId,
        categoryId = categoryId,
        amount = amount,
        type = type,
        description = description,
        transactionDate = transactionDate,
        monthYear = monthYear,
        recurringRule = recurringRule,
        metadata = metadata
    )
}

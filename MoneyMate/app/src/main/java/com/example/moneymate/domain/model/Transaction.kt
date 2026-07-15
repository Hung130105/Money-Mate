package com.example.moneymate.domain.model

import java.math.BigDecimal
import java.time.LocalDate
import java.util.UUID

data class Transaction(
    val id: UUID,
    val walletId: UUID,
    val categoryId: UUID,
    val amount: BigDecimal,
    val type: CategoryType,
    val description: String?,
    val transactionDate: LocalDate,
    val monthYear: String?,
    val recurringRule: String?, // Simplified for now
    val metadata: String? // Simplified for now
)

package com.example.moneymate.dto

import com.fasterxml.jackson.databind.JsonNode
import java.math.BigDecimal
import java.time.LocalDate
import java.util.UUID

data class TransactionResponse(
    val id: UUID,
    val walletId: UUID,
    val categoryId: UUID,
    val amount: BigDecimal,
    val type: String,
    val description: String?,
    val transactionDate: LocalDate,
    val monthYear: String?,
    val recurringRule: JsonNode?,
    val metadata: JsonNode?
)

data class TransactionRequest(
    val walletId: UUID,
    val categoryId: UUID,
    val amount: BigDecimal,
    val type: String,
    val description: String?,
    val transactionDate: LocalDate = LocalDate.now(),
    val recurringRule: JsonNode? = null,
    val metadata: JsonNode? = null
)

package com.example.moneymate.data.remote.dto

import kotlinx.serialization.Serializable

@Serializable
data class TransactionResponse(
    val id: String,
    val walletId: String,
    val categoryId: String,
    val amount: Double,
    val type: String,
    val description: String?,
    val transactionDate: String,
    val monthYear: String?,
    val recurringRule: String?,
    val metadata: String?
)

@Serializable
data class TransactionRequest(
    val walletId: String,
    val categoryId: String,
    val amount: Double,
    val type: String,
    val description: String?,
    val transactionDate: String,
    val recurringRule: String? = null,
    val metadata: String? = null
)

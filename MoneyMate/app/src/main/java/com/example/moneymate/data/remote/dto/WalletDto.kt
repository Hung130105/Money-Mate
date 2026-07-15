package com.example.moneymate.data.remote.dto

import kotlinx.serialization.Serializable
import java.math.BigDecimal

@Serializable
data class WalletResponse(
    val id: String,
    val name: String,
    val type: String,
    val currency: String,
    val currentBalance: Double // Backend BigDecimal often serialized to Double/String in JSON
)

@Serializable
data class WalletRequest(
    val name: String,
    val type: String,
    val currency: String = "VND",
    val initialBalance: Double = 0.0
)

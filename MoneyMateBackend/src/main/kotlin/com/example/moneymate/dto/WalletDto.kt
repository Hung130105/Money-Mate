package com.example.moneymate.dto

import java.math.BigDecimal
import java.util.UUID

data class WalletResponse(
    val id: UUID,
    val name: String,
    val type: String,
    val currency: String,
    val currentBalance: BigDecimal
)

data class WalletRequest(
    val name: String,
    val type: String,
    val currency: String = "VND",
    val initialBalance: BigDecimal = BigDecimal.ZERO
)

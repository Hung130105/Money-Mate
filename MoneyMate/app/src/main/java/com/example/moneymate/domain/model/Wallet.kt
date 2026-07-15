package com.example.moneymate.domain.model

import java.math.BigDecimal
import java.util.UUID

data class Wallet(
    val id: UUID,
    val name: String,
    val type: WalletType,
    val currency: String,
    val currentBalance: BigDecimal
)

enum class WalletType {
    CASH, CARD, E_WALLET, BANK
}

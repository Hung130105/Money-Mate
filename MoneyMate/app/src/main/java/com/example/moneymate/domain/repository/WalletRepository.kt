package com.example.moneymate.domain.repository

import com.example.moneymate.domain.model.Wallet
import kotlinx.coroutines.flow.Flow
import java.util.UUID

interface WalletRepository {
    fun getWallets(): Flow<List<Wallet>>
    suspend fun refreshWallets(): Result<Unit>
    suspend fun getWalletById(id: UUID): Result<Wallet>
    suspend fun createWallet(wallet: Wallet): Result<Unit>
    suspend fun updateWallet(wallet: Wallet): Result<Unit>
    suspend fun deleteWallet(id: UUID): Result<Unit>
}

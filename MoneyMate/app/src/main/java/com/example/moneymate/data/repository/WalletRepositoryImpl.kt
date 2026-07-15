package com.example.moneymate.data.repository

import com.example.moneymate.data.local.dao.WalletDao
import com.example.moneymate.data.local.entity.WalletEntity
import com.example.moneymate.data.remote.MoneyMateApi
import com.example.moneymate.domain.model.Wallet
import com.example.moneymate.domain.model.WalletType
import com.example.moneymate.domain.repository.WalletRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.math.BigDecimal
import java.util.UUID
import javax.inject.Inject

class WalletRepositoryImpl @Inject constructor(
    private val api: MoneyMateApi,
    private val dao: WalletDao
) : WalletRepository {

    override fun getWallets(): Flow<List<Wallet>> {
        return dao.getAllWallets().map { entities ->
            entities.map { it.toDomain() }
        }
    }

    override suspend fun refreshWallets(): Result<Unit> {
        return try {
            val response = api.getWallets()
            dao.deleteAllWallets()
            dao.insertWallets(response.map { it.toEntity() })
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun getWalletById(id: UUID): Result<Wallet> {
        // Implementation for single wallet
        return Result.failure(NotImplementedError())
    }

    override suspend fun createWallet(wallet: Wallet): Result<Unit> {
        return Result.failure(NotImplementedError())
    }

    override suspend fun updateWallet(wallet: Wallet): Result<Unit> {
        return Result.failure(NotImplementedError())
    }

    override suspend fun deleteWallet(id: UUID): Result<Unit> {
        return Result.failure(NotImplementedError())
    }

    private fun WalletEntity.toDomain() = Wallet(
        id = UUID.fromString(id),
        name = name,
        type = WalletType.valueOf(type),
        currency = currency,
        currentBalance = BigDecimal.valueOf(currentBalance)
    )

    private fun com.example.moneymate.data.remote.dto.WalletResponse.toEntity() = WalletEntity(
        id = id,
        name = name,
        type = type,
        currency = currency,
        currentBalance = currentBalance
    )
}

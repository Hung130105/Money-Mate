package com.example.moneymate.domain.usecase

import com.example.moneymate.domain.model.Wallet
import com.example.moneymate.domain.repository.WalletRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetWalletsUseCase @Inject constructor(
    private val repository: WalletRepository
) {
    operator fun invoke(): Flow<List<Wallet>> {
        return repository.getWallets()
    }
}

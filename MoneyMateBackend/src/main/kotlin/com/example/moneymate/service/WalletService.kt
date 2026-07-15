package com.example.moneymate.service

import com.example.moneymate.dto.WalletRequest
import com.example.moneymate.dto.WalletResponse
import com.example.moneymate.entity.UserEntity
import com.example.moneymate.entity.WalletEntity
import com.example.moneymate.repository.UserRepository
import com.example.moneymate.repository.WalletRepository
import org.springframework.security.core.context.SecurityContextHolder
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import java.util.UUID

@Service
class WalletService(
    private val walletRepository: WalletRepository,
    private val userRepository: UserRepository
) {

    private fun getCurrentUser(): UserEntity {
        val email = SecurityContextHolder.getContext().authentication.name
        return userRepository.findByEmail(email).orElseThrow { RuntimeException("User not found") }
    }

    fun getAllWallets(): List<WalletResponse> {
        val user = getCurrentUser()
        return walletRepository.findByUserIdAndDeletedAtIsNull(user.id!!)
            .map { it.toResponse() }
    }

    @Transactional
    fun createWallet(request: WalletRequest): WalletResponse {
        val user = getCurrentUser()
        val wallet = WalletEntity(
            user = user,
            name = request.name,
            type = request.type,
            currency = request.currency,
            currentBalance = request.initialBalance
        )
        return walletRepository.save(wallet).toResponse()
    }

    private fun WalletEntity.toResponse() = WalletResponse(
        id = id!!,
        name = name,
        type = type,
        currency = currency,
        currentBalance = currentBalance
    )
}

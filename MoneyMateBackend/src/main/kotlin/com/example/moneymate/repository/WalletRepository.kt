package com.example.moneymate.repository

import com.example.moneymate.entity.WalletEntity
import org.springframework.data.jpa.repository.JpaRepository
import java.util.UUID

interface WalletRepository : JpaRepository<WalletEntity, UUID> {
    fun findByUserIdAndDeletedAtIsNull(userId: UUID): List<WalletEntity>
}

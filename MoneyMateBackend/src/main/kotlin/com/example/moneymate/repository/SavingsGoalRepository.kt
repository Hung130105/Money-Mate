package com.example.moneymate.repository

import com.example.moneymate.entity.SavingsGoalEntity
import org.springframework.data.jpa.repository.JpaRepository
import java.util.UUID

interface SavingsGoalRepository : JpaRepository<SavingsGoalEntity, UUID> {
    fun findByUserIdAndDeletedAtIsNull(userId: UUID): List<SavingsGoalEntity>
}

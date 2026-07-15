package com.example.moneymate.repository

import com.example.moneymate.entity.BudgetEntity
import org.springframework.data.jpa.repository.JpaRepository
import java.util.UUID

interface BudgetRepository : JpaRepository<BudgetEntity, UUID> {
    fun findByUserIdAndMonthYearAndDeletedAtIsNull(userId: UUID, monthYear: String): List<BudgetEntity>
}

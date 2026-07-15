package com.example.moneymate.repository

import com.example.moneymate.entity.TransactionEntity
import com.example.moneymate.entity.TransactionId
import org.springframework.data.jpa.repository.JpaRepository
import java.util.UUID

interface TransactionRepository : JpaRepository<TransactionEntity, TransactionId> {
    fun findByUserIdAndDeletedAtIsNullOrderByTransactionDateDesc(userId: UUID): List<TransactionEntity>
}

package com.example.moneymate.repository

import com.example.moneymate.entity.NotificationEntity
import org.springframework.data.jpa.repository.JpaRepository
import java.util.UUID

interface NotificationRepository : JpaRepository<NotificationEntity, UUID> {
    fun findByUserIdOrderBySentAtDesc(userId: UUID): List<NotificationEntity>
    fun countByUserIdAndIsReadFalse(userId: UUID): Long
}

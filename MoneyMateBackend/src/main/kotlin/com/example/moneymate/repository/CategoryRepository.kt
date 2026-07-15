package com.example.moneymate.repository

import com.example.moneymate.entity.CategoryEntity
import org.springframework.data.jpa.repository.JpaRepository
import java.util.UUID

interface CategoryRepository : JpaRepository<CategoryEntity, UUID> {
    fun findByUserIdOrIsSystemTrueAndDeletedAtIsNull(userId: UUID): List<CategoryEntity>
}

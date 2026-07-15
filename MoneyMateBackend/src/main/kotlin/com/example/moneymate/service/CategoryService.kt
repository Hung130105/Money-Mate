package com.example.moneymate.service

import com.example.moneymate.dto.CategoryRequest
import com.example.moneymate.dto.CategoryResponse
import com.example.moneymate.entity.CategoryEntity
import com.example.moneymate.entity.UserEntity
import com.example.moneymate.repository.CategoryRepository
import com.example.moneymate.repository.UserRepository
import org.springframework.security.core.context.SecurityContextHolder
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import java.util.UUID

@Service
class CategoryService(
    private val categoryRepository: CategoryRepository,
    private val userRepository: UserRepository
) {

    private fun getCurrentUser(): UserEntity {
        val email = SecurityContextHolder.getContext().authentication.name
        return userRepository.findByEmail(email).orElseThrow { RuntimeException("User not found") }
    }

    fun getAllCategories(): List<CategoryResponse> {
        val user = getCurrentUser()
        return categoryRepository.findByUserIdOrIsSystemTrueAndDeletedAtIsNull(user.id!!)
            .map { it.toResponse() }
    }

    @Transactional
    fun createCategory(request: CategoryRequest): CategoryResponse {
        val user = getCurrentUser()
        val category = CategoryEntity(
            user = user,
            parent = request.parentId?.let { categoryRepository.findById(it).orElse(null) },
            name = request.name,
            type = request.type,
            icon = request.icon,
            isSystem = false
        )
        return categoryRepository.save(category).toResponse()
    }

    private fun CategoryEntity.toResponse() = CategoryResponse(
        id = id!!,
        parentId = parent?.id,
        name = name,
        type = type,
        icon = icon,
        isSystem = isSystem
    )
}

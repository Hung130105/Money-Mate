package com.example.moneymate.domain.model

import java.util.UUID

data class Category(
    val id: UUID,
    val parentId: UUID?,
    val name: String,
    val type: CategoryType,
    val icon: String,
    val isSystem: Boolean
)

enum class CategoryType {
    IN, OUT
}

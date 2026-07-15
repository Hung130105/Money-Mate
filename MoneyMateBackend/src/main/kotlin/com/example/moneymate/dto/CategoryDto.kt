package com.example.moneymate.dto

import java.util.UUID

data class CategoryResponse(
    val id: UUID,
    val parentId: UUID?,
    val name: String,
    val type: String,
    val icon: String,
    val isSystem: Boolean
)

data class CategoryRequest(
    val parentId: UUID? = null,
    val name: String,
    val type: String,
    val icon: String = "💰"
)

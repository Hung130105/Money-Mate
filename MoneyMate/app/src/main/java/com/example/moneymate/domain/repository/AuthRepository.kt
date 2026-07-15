package com.example.moneymate.domain.repository

import com.example.moneymate.domain.model.User
import kotlinx.coroutines.flow.Flow

interface AuthRepository {
    suspend fun login(email: String, password: String): Result<Unit>
    suspend fun register(email: String, password: String, fullName: String): Result<Unit>
    suspend fun logout(): Result<Unit>
    fun getIsAuthenticated(): Flow<Boolean>
    suspend fun getCurrentUser(): Result<User>
}

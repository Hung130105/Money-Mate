package com.example.moneymate.data.repository

import com.example.moneymate.data.local.SessionManager
import com.example.moneymate.data.remote.MoneyMateApi
import com.example.moneymate.data.remote.dto.LoginRequest
import com.example.moneymate.data.remote.dto.RegisterRequest
import com.example.moneymate.domain.model.User
import com.example.moneymate.domain.repository.AuthRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.util.UUID
import javax.inject.Inject

class AuthRepositoryImpl @Inject constructor(
    private val api: MoneyMateApi,
    private val sessionManager: SessionManager
) : AuthRepository {

    override suspend fun login(email: String, password: String): Result<Unit> {
        return try {
            val response = api.login(LoginRequest(email, password))
            sessionManager.saveSession(response.token, response.email, response.fullName)
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun register(email: String, password: String, fullName: String): Result<Unit> {
        return try {
            api.register(RegisterRequest(email, password, fullName))
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun logout(): Result<Unit> {
        sessionManager.clearSession()
        return Result.success(Unit)
    }

    override fun getIsAuthenticated(): Flow<Boolean> {
        return sessionManager.token.map { it != null }
    }

    override suspend fun getCurrentUser(): Result<User> {
        // This would typically call a "me" endpoint or return info from local storage
        // For simplicity, we'll implement it when needed or return a dummy for now
        return Result.failure(NotImplementedError())
    }
}

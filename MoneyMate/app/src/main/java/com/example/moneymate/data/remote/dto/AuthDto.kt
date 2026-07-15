package com.example.moneymate.data.remote.dto

import kotlinx.serialization.Serializable

@Serializable
data class LoginRequest(
    val email: String,
    val password: String
)

@Serializable
data class RegisterRequest(
    val email: String,
    val password: String,
    val fullName: String,
    val timezone: String = "Asia/Ho_Chi_Minh",
    val currency: String = "VND"
)

@Serializable
data class JwtResponse(
    val token: String,
    val type: String,
    val email: String,
    val fullName: String
)

package com.example.moneymate.dto

import jakarta.validation.constraints.Email
import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.Size

data class LoginRequest(
    @field:NotBlank
    @field:Email
    val email: String,

    @field:NotBlank
    val password: String
)

data class RegisterRequest(
    @field:NotBlank
    @field:Email
    @field:Size(max = 255)
    val email: String,

    @field:NotBlank
    @field:Size(min = 6, max = 100)
    val password: String,

    @field:NotBlank
    @field:Size(max = 100)
    val fullName: String,

    val timezone: String? = "Asia/Ho_Chi_Minh",
    val currency: String? = "VND"
)

data class JwtResponse(
    val token: String,
    val type: String = "Bearer",
    val email: String,
    val fullName: String
)

data class MessageResponse(
    val message: String
)

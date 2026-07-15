package com.example.moneymate.domain.model

import java.util.UUID

data class User(
    val id: UUID,
    val email: String,
    val fullName: String,
    val timezone: String,
    val currency: String
)

package com.example.moneymate.controller

import com.example.moneymate.dto.JwtResponse
import com.example.moneymate.dto.LoginRequest
import com.example.moneymate.dto.MessageResponse
import com.example.moneymate.dto.RegisterRequest
import com.example.moneymate.service.AuthService
import jakarta.validation.Valid
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/auth")
class AuthController(private val authService: AuthService) {

    @PostMapping("/login")
    fun authenticateUser(@Valid @RequestBody loginRequest: LoginRequest): ResponseEntity<JwtResponse> {
        return ResponseEntity.ok(authService.login(loginRequest))
    }

    @PostMapping("/register")
    fun registerUser(@Valid @RequestBody signUpRequest: RegisterRequest): ResponseEntity<MessageResponse> {
        authService.register(signUpRequest)
        return ResponseEntity.ok(MessageResponse("User registered successfully!"))
    }
}

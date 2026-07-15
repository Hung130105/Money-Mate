package com.example.moneymate.service

import com.example.moneymate.dto.JwtResponse
import com.example.moneymate.dto.LoginRequest
import com.example.moneymate.dto.RegisterRequest
import com.example.moneymate.entity.UserEntity
import com.example.moneymate.repository.UserRepository
import com.example.moneymate.security.JwtUtils
import org.springframework.security.authentication.AuthenticationManager
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken
import org.springframework.security.core.context.SecurityContextHolder
import org.springframework.security.crypto.password.PasswordEncoder
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
class AuthService(
    private val authenticationManager: AuthenticationManager,
    private val userRepository: UserRepository,
    private val passwordEncoder: PasswordEncoder,
    private val jwtUtils: JwtUtils
) {

    @Transactional
    fun register(request: RegisterRequest) {
        if (userRepository.existsByEmail(request.email)) {
            throw RuntimeException("Error: Email is already in use!")
        }

        val user = UserEntity(
            email = request.email,
            passwordHash = passwordEncoder.encode(request.password),
            fullName = request.fullName,
            timezone = request.timezone ?: "Asia/Ho_Chi_Minh",
            currency = request.currency ?: "VND"
        )

        userRepository.save(user)
    }

    fun login(request: LoginRequest): JwtResponse {
        val authentication = authenticationManager.authenticate(
            UsernamePasswordAuthenticationToken(request.email, request.password)
        )

        SecurityContextHolder.getContext().authentication = authentication
        val jwt = jwtUtils.generateToken(authentication.principal as org.springframework.security.core.userdetails.UserDetails)
        
        val user = userRepository.findByEmail(request.email).get()

        return JwtResponse(
            token = jwt,
            email = user.email,
            fullName = user.fullName
        )
    }
}

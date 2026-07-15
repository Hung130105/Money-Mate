package com.example.moneymate.data.remote

import com.example.moneymate.data.remote.dto.*
import retrofit2.http.*

interface MoneyMateApi {
    @POST("api/auth/login")
    suspend fun login(@Body request: LoginRequest): JwtResponse

    @POST("api/auth/register")
    suspend fun register(@Body request: RegisterRequest)

    @GET("api/wallets")
    suspend fun getWallets(): List<WalletResponse>

    @POST("api/wallets")
    suspend fun createWallet(@Body request: WalletRequest): WalletResponse

    @GET("api/transactions")
    suspend fun getTransactions(): List<TransactionResponse>

    @POST("api/transactions")
    suspend fun createTransaction(@Body request: TransactionRequest): TransactionResponse
}

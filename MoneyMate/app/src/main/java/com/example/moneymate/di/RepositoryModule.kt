package com.example.moneymate.di

import com.example.moneymate.data.repository.AuthRepositoryImpl
import com.example.moneymate.data.repository.TransactionRepositoryImpl
import com.example.moneymate.data.repository.WalletRepositoryImpl
import com.example.moneymate.domain.repository.AuthRepository
import com.example.moneymate.domain.repository.TransactionRepository
import com.example.moneymate.domain.repository.WalletRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindAuthRepository(
        authRepositoryImpl: AuthRepositoryImpl
    ): AuthRepository

    @Binds
    @Singleton
    abstract fun bindWalletRepository(
        walletRepositoryImpl: WalletRepositoryImpl
    ): WalletRepository

    @Binds
    @Singleton
    abstract fun bindTransactionRepository(
        transactionRepositoryImpl: TransactionRepositoryImpl
    ): TransactionRepository
}

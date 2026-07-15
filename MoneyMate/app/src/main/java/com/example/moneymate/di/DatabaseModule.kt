package com.example.moneymate.di

import android.content.Context
import androidx.room.Room
import com.example.moneymate.data.local.MoneyMateDatabase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): MoneyMateDatabase {
        return Room.databaseBuilder(
            context,
            MoneyMateDatabase::class.java,
            "moneymate.db"
        ).build()
    }

    @Provides
    @Singleton
    fun provideWalletDao(db: MoneyMateDatabase) = db.walletDao
}

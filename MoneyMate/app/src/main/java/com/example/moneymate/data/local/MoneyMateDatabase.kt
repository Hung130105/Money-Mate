package com.example.moneymate.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.moneymate.data.local.dao.WalletDao
import com.example.moneymate.data.local.entity.WalletEntity

@Database(
    entities = [WalletEntity::class],
    version = 1,
    exportSchema = false
)
abstract class MoneyMateDatabase : RoomDatabase() {
    abstract val walletDao: WalletDao
}

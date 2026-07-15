package com.example.moneymate.data.local.dao

import androidx.room.*
import com.example.moneymate.data.local.entity.WalletEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface WalletDao {
    @Query("SELECT * FROM wallets")
    fun getAllWallets(): Flow<List<WalletEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertWallets(wallets: List<WalletEntity>)

    @Query("DELETE FROM wallets")
    suspend fun deleteAllWallets()
}

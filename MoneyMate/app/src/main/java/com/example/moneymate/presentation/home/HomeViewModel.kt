package com.example.moneymate.presentation.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.moneymate.domain.model.Transaction
import com.example.moneymate.domain.model.Wallet
import com.example.moneymate.domain.repository.TransactionRepository
import com.example.moneymate.domain.repository.WalletRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import java.math.BigDecimal
import javax.inject.Inject

data class HomeUiState(
    val wallets: List<Wallet> = emptyList(),
    val recentTransactions: List<Transaction> = emptyList(),
    val totalBalance: BigDecimal = BigDecimal.ZERO,
    val totalIncome: BigDecimal = BigDecimal.ZERO,
    val totalExpense: BigDecimal = BigDecimal.ZERO,
    val isLoading: Boolean = false,
    val error: String? = null
)

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val walletRepository: WalletRepository,
    private val transactionRepository: TransactionRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState = _uiState.asStateFlow()

    init {
        loadData()
    }

    private fun loadData() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }
            
            // Collect wallets
            launch {
                walletRepository.getWallets().collect { wallets ->
                    val totalBalance = wallets.sumOf { it.currentBalance }
                    _uiState.update { it.copy(wallets = wallets, totalBalance = totalBalance) }
                }
            }

            // Collect transactions
            launch {
                transactionRepository.getTransactions().collect { transactions ->
                    val income = transactions.filter { it.type.name == "IN" }.sumOf { it.amount }
                    val expense = transactions.filter { it.type.name == "OUT" }.sumOf { it.amount }
                    _uiState.update { 
                        it.copy(
                            recentTransactions = transactions.take(5),
                            totalIncome = income,
                            totalExpense = expense
                        ) 
                    }
                }
            }

            // Trigger refresh
            walletRepository.refreshWallets()
            transactionRepository.refreshTransactions()
            
            _uiState.update { it.copy(isLoading = false) }
        }
    }
}

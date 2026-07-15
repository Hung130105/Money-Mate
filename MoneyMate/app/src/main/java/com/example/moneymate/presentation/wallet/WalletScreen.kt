package com.example.moneymate.presentation.wallet

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.moneymate.domain.model.Wallet
import com.example.moneymate.domain.model.WalletType
import com.example.moneymate.presentation.theme.PrimaryGreen
import java.math.BigDecimal
import java.util.UUID

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WalletScreen(onBack: () -> Unit) {
    val dummyWallets = listOf(
        Wallet(UUID.randomUUID(), "Tiền mặt", WalletType.CASH, "VND", BigDecimal(5000000)),
        Wallet(UUID.randomUUID(), "Thẻ MB Bank", WalletType.BANK, "VND", BigDecimal(15000000)),
        Wallet(UUID.randomUUID(), "Ví Momo", WalletType.E_WALLET, "VND", BigDecimal(2000000))
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Ví của tôi", fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                },
                actions = {
                    IconButton(onClick = { /* TODO */ }) {
                        Icon(Icons.Default.Add, contentDescription = "Add Wallet", tint = PrimaryGreen)
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .background(Color(0xFFF8F8F8))
                .padding(16.dp)
        ) {
            TotalBalanceSection(dummyWallets.sumOf { it.currentBalance })
            
            Spacer(modifier = Modifier.height(24.dp))
            
            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                items(dummyWallets) { wallet ->
                    WalletItem(wallet)
                }
            }
        }
    }
}

@Composable
fun TotalBalanceSection(total: BigDecimal) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color.White, shape = RoundedCornerShape(16.dp))
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = "Tổng số dư", color = Color.Gray, fontSize = 14.sp)
        Text(
            text = "${String.format("%,.0f", total.toDouble())} đ",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            color = Color.Black
        )
    }
}

@Composable
fun WalletItem(wallet: Wallet) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Row(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .size(48.dp)
                        .background(PrimaryGreen.copy(alpha = 0.1f), shape = RoundedCornerShape(12.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    Text(text = when(wallet.type) {
                        WalletType.CASH -> "💵"
                        WalletType.BANK -> "🏦"
                        WalletType.E_WALLET -> "📱"
                        WalletType.CARD -> "💳"
                    }, fontSize = 24.sp)
                }
                Spacer(modifier = Modifier.width(16.dp))
                Column {
                    Text(text = wallet.name, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                    Text(text = wallet.type.name, color = Color.Gray, fontSize = 12.sp)
                }
            }
            Text(
                text = "${String.format("%,.0f", wallet.currentBalance.toDouble())} đ",
                fontWeight = FontWeight.Bold,
                color = PrimaryGreen
            )
        }
    }
}

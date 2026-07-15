package com.example.moneymate.presentation.home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.moneymate.presentation.theme.PrimaryGreen
import com.example.moneymate.presentation.theme.SecondaryGreen
import java.math.BigDecimal

@Composable
fun HomeScreen(
    viewModel: HomeViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()

    Scaffold(
        topBar = { HomeTopBar() },
        bottomBar = { /* TODO: Bottom Navigation */ },
        floatingActionButton = {
            FloatingActionButton(
                onClick = { /* TODO */ },
                containerColor = PrimaryGreen,
                contentColor = Color.White,
                shape = CircleShape
            ) {
                Icon(Icons.Default.Add, contentDescription = "Add")
            }
        },
        floatingActionButtonPosition = FabPosition.Center
    ) { padding ->
        if (uiState.isLoading) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator(color = PrimaryGreen)
            }
        } else {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .background(Color(0xFFF8F8F8))
                    .verticalScroll(rememberScrollState())
                    .padding(16.dp)
            ) {
                BalanceCard(
                    totalBalance = uiState.totalBalance,
                    income = uiState.totalIncome,
                    expense = uiState.totalExpense
                )
                Spacer(modifier = Modifier.height(24.dp))
                AIInsightCard()
                Spacer(modifier = Modifier.height(24.dp))
                SectionHeader(title = "Chi tiêu tháng này")
                SpendingTrendCard()
                Spacer(modifier = Modifier.height(24.dp))
                SectionHeader(title = "Giao dịch gần đây")
                // TODO: Render uiState.recentTransactions
            }
        }
    }
}

@Composable
fun HomeTopBar() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Column {
            Text(text = "Xin chào, Mạnh Hùng 👋", color = Color.Gray, fontSize = 14.sp)
            Text(text = "Chào mừng quay trở lại!", fontWeight = FontWeight.Bold, fontSize = 18.sp)
        }
        IconButton(onClick = { /* TODO */ }) {
            Icon(Icons.Default.Notifications, contentDescription = "Notifications", tint = Color.Black)
        }
    }
}

@Composable
fun BalanceCard(
    totalBalance: BigDecimal,
    income: BigDecimal,
    expense: BigDecimal
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = PrimaryGreen)
    ) {
        Column(modifier = Modifier.padding(24.dp)) {
            Text(text = "Tổng số dư", color = Color.White.copy(alpha = 0.8f), fontSize = 14.sp)
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = "${String.format("%,.0f", totalBalance.toDouble())} đ",
                    color = Color.White,
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Bold
                )
            }
            
            Spacer(modifier = Modifier.height(24.dp))
            
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                BalanceItem(label = "Thu nhập", amount = String.format("%,.0f", income.toDouble()), isIncome = true)
                VerticalDivider(color = Color.White.copy(alpha = 0.3f), modifier = Modifier.height(40.dp))
                BalanceItem(label = "Chi tiêu", amount = String.format("%,.0f", expense.toDouble()), isIncome = false)
            }
        }
    }
}

@Composable
fun BalanceItem(label: String, amount: String, isIncome: Boolean) {
    Column {
        Text(text = label, color = Color.White.copy(alpha = 0.8f), fontSize = 12.sp)
        Text(
            text = "${if (isIncome) "+" else "-"}$amount",
            color = Color.White,
            fontWeight = FontWeight.Bold,
            fontSize = 16.sp
        )
    }
}

@Composable
fun AIInsightCard() {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = SecondaryGreen)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(text = "🤖", fontSize = 32.sp)
            Spacer(modifier = Modifier.width(12.dp))
            Column {
                Text(text = "AI Insight", fontWeight = FontWeight.Bold, color = PrimaryGreen)
                Text(
                    text = "Bạn đã tiêu nhiều hơn 15% so với tháng trước. Hãy hạn chế ăn uống bên ngoài nhé!",
                    fontSize = 12.sp,
                    color = Color.Black
                )
            }
        }
    }
}

@Composable
fun SectionHeader(title: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(text = title, fontWeight = FontWeight.Bold, fontSize = 16.sp)
        TextButton(onClick = { /* TODO */ }) {
            Text(text = "Xem tất cả", color = PrimaryGreen, fontSize = 12.sp)
        }
    }
}

@Composable
fun SpendingTrendCard() {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(200.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Box(contentAlignment = Alignment.Center, modifier = Modifier.fillMaxSize()) {
            Text(text = "Chart Placeholder (Vico)", color = Color.LightGray)
        }
    }
}

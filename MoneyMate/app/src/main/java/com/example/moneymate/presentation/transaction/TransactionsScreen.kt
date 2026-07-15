package com.example.moneymate.presentation.transaction

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.moneymate.domain.model.CategoryType
import com.example.moneymate.domain.model.Transaction
import com.example.moneymate.presentation.theme.PrimaryGreen
import java.math.BigDecimal
import java.time.LocalDate
import java.util.UUID

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TransactionsScreen(onBack: () -> Unit) {
    val dummyTransactions = listOf(
        Transaction(UUID.randomUUID(), UUID.randomUUID(), UUID.randomUUID(), BigDecimal(50000), CategoryType.OUT, "Ăn sáng", LocalDate.now(), "2026-07", null, null),
        Transaction(UUID.randomUUID(), UUID.randomUUID(), UUID.randomUUID(), BigDecimal(15000000), CategoryType.IN, "Lương công ty", LocalDate.now(), "2026-07", null, null),
        Transaction(UUID.randomUUID(), UUID.randomUUID(), UUID.randomUUID(), BigDecimal(30000), CategoryType.OUT, "Cafe", LocalDate.now().minusDays(1), "2026-07", null, null),
        Transaction(UUID.randomUUID(), UUID.randomUUID(), UUID.randomUUID(), BigDecimal(250000), CategoryType.OUT, "Siêu thị", LocalDate.now().minusDays(1), "2026-07", null, null)
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Giao dịch", fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                },
                actions = {
                    IconButton(onClick = { /* TODO */ }) {
                        Icon(Icons.Default.Search, contentDescription = "Search")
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
        ) {
            TransactionFilterBar()
            
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // Simplified: Grouping logic would go here
                val grouped = dummyTransactions.groupBy { it.transactionDate }
                grouped.forEach { (date, transactions) ->
                    item {
                        Text(
                            text = if (date == LocalDate.now()) "Hôm nay" else date.toString(),
                            fontWeight = FontWeight.Bold,
                            color = Color.Gray,
                            fontSize = 14.sp,
                            modifier = Modifier.padding(bottom = 8.dp)
                        )
                    }
                    items(transactions) { transaction ->
                        TransactionItem(transaction)
                    }
                }
            }
        }
    }
}

@Composable
fun TransactionFilterBar() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        FilterChip(selected = true, onClick = {}, label = { Text("Tất cả") })
        FilterChip(selected = false, onClick = {}, label = { Text("Thu nhập") })
        FilterChip(selected = false, onClick = {}, label = { Text("Chi tiêu") })
    }
}

@Composable
fun TransactionItem(transaction: Transaction) {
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
                        .size(40.dp)
                        .background(
                            if (transaction.type == CategoryType.IN) Color(0xFFE8F5E9) else Color(0xFFFFEBEE),
                            shape = CircleShape
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Text(text = if (transaction.type == CategoryType.IN) "💰" else "💸", fontSize = 20.sp)
                }
                Spacer(modifier = Modifier.width(12.dp))
                Column {
                    Text(text = transaction.description ?: "Giao dịch", fontWeight = FontWeight.Bold, fontSize = 16.sp)
                    Text(text = if (transaction.type == CategoryType.IN) "Thu nhập" else "Chi tiêu", color = Color.Gray, fontSize = 12.sp)
                }
            }
            Text(
                text = "${if (transaction.type == CategoryType.IN) "+" else "-"}${String.format("%,.0f", transaction.amount.toDouble())} đ",
                fontWeight = FontWeight.Bold,
                color = if (transaction.type == CategoryType.IN) PrimaryGreen else Color.Red
            )
        }
    }
}

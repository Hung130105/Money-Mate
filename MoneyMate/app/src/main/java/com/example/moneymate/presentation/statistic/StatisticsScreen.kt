package com.example.moneymate.presentation.statistic

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.moneymate.presentation.theme.PrimaryGreen

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StatisticsScreen(onBack: () -> Unit) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Báo cáo", fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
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
                .verticalScroll(rememberScrollState())
                .padding(16.dp)
        ) {
            MonthSelector()
            Spacer(modifier = Modifier.height(24.dp))
            ReportCard(title = "Chi tiêu theo danh mục") {
                DonutChartPlaceholder()
            }
            Spacer(modifier = Modifier.height(24.dp))
            ReportCard(title = "Xu hướng chi tiêu") {
                BarChartPlaceholder()
            }
            Spacer(modifier = Modifier.height(24.dp))
            CategorySpendingList()
        }
    }
}

@Composable
fun MonthSelector() {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(text = "<", color = PrimaryGreen, fontSize = 20.sp, fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.width(24.dp))
        Text(text = "Tháng 6/2026", fontWeight = FontWeight.Bold, fontSize = 18.sp)
        Spacer(modifier = Modifier.width(24.dp))
        Text(text = ">", color = PrimaryGreen, fontSize = 20.sp, fontWeight = FontWeight.Bold)
    }
}

@Composable
fun ReportCard(title: String, content: @Composable () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = title, fontWeight = FontWeight.Bold, fontSize = 16.sp)
            Spacer(modifier = Modifier.height(16.dp))
            content()
        }
    }
}

@Composable
fun DonutChartPlaceholder() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(180.dp),
        contentAlignment = Alignment.Center
    ) {
        // Simple circle to represent donut chart
        CircularProgressIndicator(
            progress = { 0.7f },
            modifier = Modifier.size(120.dp),
            color = PrimaryGreen,
            strokeWidth = 20.dp,
            trackColor = Color.LightGray.copy(alpha = 0.3f),
        )
        Text(text = "65%", fontWeight = FontWeight.Bold, fontSize = 20.sp)
    }
}

@Composable
fun BarChartPlaceholder() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(150.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(text = "Bar Chart (Vico)", color = Color.LightGray)
    }
}

@Composable
fun CategorySpendingList() {
    val items = listOf(
        Triple("Ăn uống", "35%", "4.375.000 đ"),
        Triple("Mua sắm", "25%", "3.125.000 đ"),
        Triple("Di chuyển", "15%", "1.875.000 đ")
    )
    
    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
        items.forEach { (name, percent, amount) ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color.White, shape = RoundedCornerShape(12.dp))
                    .padding(16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(modifier = Modifier.size(12.dp).background(PrimaryGreen, shape = CircleShape))
                    Spacer(modifier = Modifier.width(12.dp))
                    Text(text = name, fontWeight = FontWeight.Medium)
                }
                Row {
                    Text(text = percent, color = Color.Gray, modifier = Modifier.padding(end = 16.dp))
                    Text(text = amount, fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}

package com.example.moneymate.presentation.onboarding

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.moneymate.presentation.common.components.MMButton
import com.example.moneymate.presentation.theme.PrimaryGreen

@Composable
fun SetupHabitScreen(onFinish: () -> Unit) {
    val habits = listOf("Ăn ngoài", "Cafe", "Mua sắm", "Du lịch", "Học tập", "Khác")
    val selectedHabits = remember { mutableStateListOf<String>() }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(40.dp))
        
        Text(
            text = "Thói quen chi tiêu của bạn?",
            style = MaterialTheme.typography.headlineSmall.copy(
                fontWeight = FontWeight.Bold,
                color = Color.Black
            )
        )
        
        Text(
            text = "Chọn những thói quen của bạn (chọn nhiều lựa chọn)",
            style = MaterialTheme.typography.bodyMedium.copy(color = Color.Gray),
            modifier = Modifier.padding(horizontal = 24.dp)
        )
        
        Spacer(modifier = Modifier.height(40.dp))
        
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            modifier = Modifier.weight(1f)
        ) {
            items(habits) { habit ->
                HabitCard(
                    name = habit,
                    isSelected = selectedHabits.contains(habit),
                    onClick = {
                        if (selectedHabits.contains(habit)) {
                            selectedHabits.remove(habit)
                        } else {
                            selectedHabits.add(habit)
                        }
                    }
                )
            }
        }
        
        MMButton(text = "Hoàn tất", onClick = onFinish)
    }
}

@Composable
fun HabitCard(name: String, isSelected: Boolean, onClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(64.dp)
            .border(
                width = 1.dp,
                color = if (isSelected) PrimaryGreen else Color.LightGray,
                shape = RoundedCornerShape(16.dp)
            )
            .background(
                color = if (isSelected) PrimaryGreen.copy(alpha = 0.05f) else Color.Transparent,
                shape = RoundedCornerShape(16.dp)
            )
            .clickable { onClick() }
            .padding(horizontal = 16.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = name,
            fontSize = 14.sp,
            color = if (isSelected) PrimaryGreen else Color.Black
        )
        if (isSelected) {
            Icon(
                imageVector = Icons.Default.Check,
                contentDescription = null,
                tint = PrimaryGreen,
                modifier = Modifier.size(16.dp)
            )
        } else {
            Box(modifier = Modifier.size(16.dp).border(1.dp, Color.LightGray, shape = RoundedCornerShape(4.dp)))
        }
    }
}

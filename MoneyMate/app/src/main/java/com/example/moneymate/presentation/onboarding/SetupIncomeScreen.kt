package com.example.moneymate.presentation.onboarding

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.moneymate.presentation.common.components.MMButton
import com.example.moneymate.presentation.theme.PrimaryGreen

@Composable
fun SetupIncomeScreen(onNext: () -> Unit) {
    var income by remember { mutableStateOf("15.000.000") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(40.dp))
        
        Text(
            text = "Mức thu nhập hàng tháng",
            style = MaterialTheme.typography.headlineSmall.copy(
                fontWeight = FontWeight.Bold,
                color = Color.Black
            )
        )
        
        Text(
            text = "Nhập mức thu nhập của bạn",
            style = MaterialTheme.typography.bodyMedium.copy(color = Color.Gray)
        )
        
        Spacer(modifier = Modifier.height(80.dp))
        
        Text(
            text = "$income đ",
            fontSize = 32.sp,
            fontWeight = FontWeight.Bold,
            color = PrimaryGreen,
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth()
        )
        
        Spacer(modifier = Modifier.height(16.dp))
        Divider(color = Color.LightGray, thickness = 1.dp, modifier = Modifier.padding(horizontal = 40.dp))
        
        Spacer(modifier = Modifier.height(40.dp))
        
        // Custom Slider Placeholder
        Slider(
            value = 0.3f,
            onValueChange = {},
            colors = SliderDefaults.colors(thumbColor = PrimaryGreen, activeTrackColor = PrimaryGreen)
        )
        
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text("1.000.000", color = Color.Gray, fontSize = 12.sp)
            Text("100.000.000", color = Color.Gray, fontSize = 12.sp)
        }
        
        Spacer(modifier = Modifier.weight(1f))
        
        MMButton(text = "Tiếp tục", onClick = onNext)
    }
}

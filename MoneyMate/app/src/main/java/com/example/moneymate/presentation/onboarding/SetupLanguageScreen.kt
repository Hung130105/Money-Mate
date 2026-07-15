package com.example.moneymate.presentation.onboarding

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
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
fun SetupLanguageScreen(onNext: () -> Unit) {
    var selectedLanguage by remember { mutableStateOf("Vietnamese") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(40.dp))
        
        Text(
            text = "Chọn ngôn ngữ",
            style = MaterialTheme.typography.headlineMedium.copy(
                fontWeight = FontWeight.Bold,
                color = Color.Black
            )
        )
        
        Spacer(modifier = Modifier.height(40.dp))
        
        LanguageOption(
            name = "Tiếng Việt",
            isSelected = selectedLanguage == "Vietnamese",
            onClick = { selectedLanguage = "Vietnamese" }
        )
        
        Spacer(modifier = Modifier.height(16.dp))
        
        LanguageOption(
            name = "English",
            isSelected = selectedLanguage == "English",
            onClick = { selectedLanguage = "English" }
        )
        
        Spacer(modifier = Modifier.weight(1f))
        
        MMButton(text = "Tiếp tục", onClick = onNext)
    }
}

@Composable
fun LanguageOption(name: String, isSelected: Boolean, onClick: () -> Unit) {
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
            .padding(horizontal = 24.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = name,
            fontSize = 16.sp,
            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
            color = if (isSelected) PrimaryGreen else Color.Black
        )
        RadioButton(
            selected = isSelected,
            onClick = onClick,
            colors = RadioButtonDefaults.colors(selectedColor = PrimaryGreen)
        )
    }
}

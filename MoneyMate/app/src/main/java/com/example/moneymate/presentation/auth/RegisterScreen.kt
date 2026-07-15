package com.example.moneymate.presentation.auth

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.moneymate.presentation.common.components.MMButton
import com.example.moneymate.presentation.common.components.MMTextField
import com.example.moneymate.presentation.theme.PrimaryGreen
import kotlinx.coroutines.flow.collectLatest

@Composable
fun RegisterScreen(
    onRegisterSuccess: () -> Unit,
    onNavigateToLogin: () -> Unit,
    viewModel: AuthViewModel = hiltViewModel()
) {
    var fullName by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var confirmPassword by remember { mutableStateOf("") }
    var agreeToTerms by remember { mutableStateOf(false) }
    val isLoading by viewModel.isLoading.collectAsState()
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(Unit) {
        viewModel.error.collectLatest {
            snackbarHostState.showSnackbar(it)
        }
    }

    Scaffold(
        snackbarHost = { SnackbarHost(snackbarHostState) }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.White)
                .padding(padding)
                .padding(24.dp)
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(40.dp))
            
            Text(
                text = "Đăng ký",
                style = MaterialTheme.typography.headlineLarge.copy(
                    fontWeight = FontWeight.Bold,
                    color = Color.Black
                )
            )
            
            Spacer(modifier = Modifier.height(32.dp))
            
            MMTextField(
                value = fullName,
                onValueChange = { fullName = it },
                label = "Họ và tên"
            )
            
            Spacer(modifier = Modifier.height(16.dp))
            
            MMTextField(
                value = email,
                onValueChange = { email = it },
                label = "Email"
            )
            
            Spacer(modifier = Modifier.height(16.dp))
            
            MMTextField(
                value = phone,
                onValueChange = { phone = it },
                label = "Số điện thoại"
            )
            
            Spacer(modifier = Modifier.height(16.dp))
            
            MMTextField(
                value = password,
                onValueChange = { password = it },
                label = "Mật khẩu",
                isPassword = true
            )
            
            Spacer(modifier = Modifier.height(16.dp))
            
            MMTextField(
                value = confirmPassword,
                onValueChange = { confirmPassword = it },
                label = "Xác nhận mật khẩu",
                isPassword = true
            )
            
            Spacer(modifier = Modifier.height(16.dp))
            
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Checkbox(
                    checked = agreeToTerms,
                    onCheckedChange = { agreeToTerms = it },
                    colors = CheckboxDefaults.colors(checkedColor = PrimaryGreen)
                )
                Text(
                    text = "Tôi đồng ý với Điều khoản sử dụng và Chính sách bảo mật",
                    fontSize = 12.sp,
                    color = Color.Gray
                )
            }
            
            Spacer(modifier = Modifier.height(32.dp))
            
            if (isLoading) {
                CircularProgressIndicator(color = PrimaryGreen)
            } else {
                MMButton(
                    text = "Đăng ký",
                    onClick = {
                        if (password == confirmPassword && agreeToTerms) {
                            viewModel.register(email, password, fullName)
                        } else if (password != confirmPassword) {
                            // Show error snackbar
                        }
                    }
                )
            }
            
            Spacer(modifier = Modifier.height(24.dp))
            
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(text = "Đã có tài khoản?", color = Color.Gray)
                TextButton(onClick = onNavigateToLogin) {
                    Text("Đăng nhập", color = PrimaryGreen, fontWeight = FontWeight.Bold)
                }
            }
            
            Spacer(modifier = Modifier.height(40.dp))
        }
    }
}

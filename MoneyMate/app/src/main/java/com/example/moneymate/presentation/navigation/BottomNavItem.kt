package com.example.moneymate.presentation.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.ui.graphics.vector.ImageVector

sealed class BottomNavItem(
    val route: String,
    val title: String,
    val icon: ImageVector
) {
    object Home : BottomNavItem(Screen.Home.route, "Trang chủ", Icons.Default.Home)
    object Transactions : BottomNavItem(Screen.Transactions.route, "Giao dịch", Icons.Default.List)
    object Add : BottomNavItem("add_transaction", "Thêm", Icons.Default.Add)
    object Statistics : BottomNavItem(Screen.Statistics.route, "Báo cáo", Icons.Default.Info) // Placeholder for Chart icon
    object Profile : BottomNavItem(Screen.Profile.route, "Hồ sơ", Icons.Default.Person)
}

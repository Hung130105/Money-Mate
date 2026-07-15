package com.example.moneymate.presentation.navigation

sealed class Screen(val route: String) {
    object Splash : Screen("splash")
    object Onboarding : Screen("onboarding")
    object Login : Screen("login")
    object Register : Screen("register")
    object SetupLanguage : Screen("setup_language")
    object SetupCurrency : Screen("setup_currency")
    object SetupIncome : Screen("setup_income")
    object SetupGoal : Screen("setup_goal")
    object SetupHabit : Screen("setup_habit")
    object Home : Screen("home")
    object Wallet : Screen("wallet")
    object Transactions : Screen("transactions")
    object Budget : Screen("budget")
    object Statistics : Screen("statistics")
    object Profile : Screen("profile")
}

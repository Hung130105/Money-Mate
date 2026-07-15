package com.example.moneymate.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.moneymate.presentation.auth.LoginScreen
import com.example.moneymate.presentation.auth.RegisterScreen
import com.example.moneymate.presentation.home.HomeScreen
import com.example.moneymate.presentation.onboarding.OnboardingScreen
import com.example.moneymate.presentation.onboarding.SplashScreen
import com.example.moneymate.presentation.onboarding.SetupLanguageScreen
import com.example.moneymate.presentation.onboarding.SetupIncomeScreen
import com.example.moneymate.presentation.onboarding.SetupHabitScreen

import com.example.moneymate.presentation.profile.ProfileScreen
import com.example.moneymate.presentation.statistic.StatisticsScreen
import com.example.moneymate.presentation.transaction.TransactionsScreen
import com.example.moneymate.presentation.wallet.WalletScreen

@Composable
fun NavGraph(navController: NavHostController) {
    NavHost(
        navController = navController,
        startDestination = Screen.Splash.route
    ) {
        composable(Screen.Splash.route) {
            SplashScreen(onNext = {
                navController.navigate(Screen.Onboarding.route) {
                    popUpTo(Screen.Splash.route) { inclusive = true }
                }
            })
        }
        composable(Screen.Onboarding.route) {
            OnboardingScreen(onFinish = {
                navController.navigate(Screen.Login.route) {
                    popUpTo(Screen.Onboarding.route) { inclusive = true }
                }
            })
        }
        composable(Screen.Login.route) {
            LoginScreen(
                onLoginSuccess = {
                    navController.navigate(Screen.SetupLanguage.route) {
                        popUpTo(Screen.Login.route) { inclusive = true }
                    }
                },
                onNavigateToRegister = {
                    navController.navigate(Screen.Register.route)
                },
                onNavigateToForgotPassword = {
                    // TODO
                }
            )
        }
        composable(Screen.Register.route) {
            RegisterScreen(
                onRegisterSuccess = {
                    navController.navigate(Screen.Login.route)
                },
                onNavigateToLogin = {
                    navController.navigate(Screen.Login.route)
                }
            )
        }
        composable(Screen.SetupLanguage.route) {
            SetupLanguageScreen(onNext = {
                navController.navigate(Screen.SetupIncome.route)
            })
        }
        composable(Screen.SetupIncome.route) {
            SetupIncomeScreen(onNext = {
                navController.navigate(Screen.SetupHabit.route)
            })
        }
        composable(Screen.SetupHabit.route) {
            SetupHabitScreen(onFinish = {
                navController.navigate(Screen.Home.route) {
                    popUpTo(Screen.SetupLanguage.route) { inclusive = true }
                }
            })
        }
        composable(Screen.Wallet.route) {
            WalletScreen(onBack = {
                navController.popBackStack()
            })
        }
        composable(Screen.Transactions.route) {
            TransactionsScreen(onBack = {
                navController.popBackStack()
            })
        }
        composable(Screen.Statistics.route) {
            StatisticsScreen(onBack = {
                navController.popBackStack()
            })
        }
        composable(Screen.Profile.route) {
            ProfileScreen(
                onLogout = {
                    navController.navigate(Screen.Login.route) {
                        popUpTo(Screen.Home.route) { inclusive = true }
                    }
                },
                onNavigateToWallet = {
                    navController.navigate(Screen.Wallet.route)
                },
                onNavigateToSavingGoal = {
                    // TODO
                }
            )
        }
        composable(Screen.Home.route) {
            HomeScreen()
        }
    }
}

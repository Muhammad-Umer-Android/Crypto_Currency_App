package com.application.crypto_currency_app.presentation

/**
 * @Author: Umer Dev
 * @Created: 30/08/2025
 * @File: Screen.kt
 */
sealed class Screen(val route: String) {
    object CoinListScreen: Screen("coin_list_screen")
    object CoinDetailScreen: Screen("coin_detail_screen")
}
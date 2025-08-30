package com.application.crypto_currency_app.presentation.coin_list

import com.application.crypto_currency_app.domain.model.Coin

/**
 * @Author: Umer Dev
 * @Created: 30/08/2025
 * @File: CoinListState.kt
 */
data class CoinListState(
    val isLoading: Boolean = false,
    val coins: List<Coin> = emptyList(),
    val error: String = ""
)
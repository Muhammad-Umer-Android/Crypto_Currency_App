package com.application.crypto_currency_app.presentation.coin_detail

import com.application.crypto_currency_app.domain.model.CoinDetail

/**
 * @Author: Umer Dev
 * @Created: 30/08/2025
 * @File: CoinDetailState.kt
 */
data class CoinDetailState(
    val isLoading: Boolean = false,
    val coin: CoinDetail? = null,
    val error: String = ""
)
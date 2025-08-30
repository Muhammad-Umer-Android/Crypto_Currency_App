package com.application.crypto_currency_app.domain.model

/**
 * @Author: Umer Dev
 * @Created: 30/08/2025
 * @File: Coin.kt
 */
data class Coin(
    val id: String,
    val isActive: Boolean,
    val name: String,
    val rank: Int,
    val symbol: String,
)
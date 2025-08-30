package com.application.crypto_currency_app.domain.repository

import com.application.crypto_currency_app.domain.model.Coin
import com.application.crypto_currency_app.domain.model.CoinDetail

/**
 * @Author: Umer Dev
 * @Created: 30/08/2025
 * @File: CoinRepository.kt
 */
interface CoinRepository {

    suspend fun getCoins(): List<Coin>

    suspend fun getCoinById(coinId: String): CoinDetail
}
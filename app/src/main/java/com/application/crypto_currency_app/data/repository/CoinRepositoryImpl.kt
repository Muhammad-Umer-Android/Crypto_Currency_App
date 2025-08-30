package com.application.crypto_currency_app.data.repository

import com.application.crypto_currency_app.data.remote.CoinPaprikaApi
import com.application.crypto_currency_app.data.remote.mapper.toCoin
import com.application.crypto_currency_app.data.remote.mapper.toCoinDetail
import com.application.crypto_currency_app.domain.model.Coin
import com.application.crypto_currency_app.domain.model.CoinDetail
import com.application.crypto_currency_app.domain.repository.CoinRepository
import javax.inject.Inject

/**
 * @Author: Umer Dev
 * @Created: 30/08/2025
 * @File: CoinRepositoryImpl.kt
 */
class CoinRepositoryImpl @Inject constructor(
    private val api: CoinPaprikaApi
) : CoinRepository {

    override suspend fun getCoins(): List<Coin> {
        return api.getCoins().map { it.toCoin() }
    }

    override suspend fun getCoinById(coinId: String): CoinDetail {
        return api.getCoinById(coinId).toCoinDetail()
    }
}
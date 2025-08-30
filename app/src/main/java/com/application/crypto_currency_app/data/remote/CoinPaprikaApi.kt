package com.application.crypto_currency_app.data.remote

import com.application.crypto_currency_app.data.remote.dto.CoinDetailDto
import com.application.crypto_currency_app.data.remote.dto.CoinDto
import retrofit2.http.GET
import retrofit2.http.Path

/**
 * @Author: Umer Dev
 * @Created: 30/08/2025
 * @File: CoinPaprikaApi.kt
 */
interface CoinPaprikaApi {

    @GET("/v1/coins")
    suspend fun getCoins(): List<CoinDto>

    @GET("/v1/coins/{coinId}")
    suspend fun getCoinById(@Path("coinId") coinId: String): CoinDetailDto
}
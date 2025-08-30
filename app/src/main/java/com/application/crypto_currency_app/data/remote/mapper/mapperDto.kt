package com.application.crypto_currency_app.data.remote.mapper

import com.application.crypto_currency_app.data.remote.dto.CoinDetailDto
import com.application.crypto_currency_app.data.remote.dto.CoinDto
import com.application.crypto_currency_app.domain.model.Coin
import com.application.crypto_currency_app.domain.model.CoinDetail

/**
 * @Author: Umer Dev
 * @Created: 30/08/2025
 * @File: mapperDto.kt
 */

fun CoinDetailDto.toCoinDetail(): CoinDetail {
    return CoinDetail(
        coinId = id,
        name = name,
        description = description,
        symbol = symbol,
        rank = rank,
        isActive = isActive,
        tags = tags.map { it.name },
        team = team
    )
}

fun CoinDto.toCoin(): Coin {
    return Coin(
        id = id,
        isActive = isActive,
        name = name,
        rank = rank,
        symbol = symbol
    )
}
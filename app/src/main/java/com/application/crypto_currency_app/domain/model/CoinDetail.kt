package com.application.crypto_currency_app.domain.model

import com.application.crypto_currency_app.data.remote.dto.TeamMember

/**
 * @Author: Umer Dev
 * @Created: 30/08/2025
 * @File: CoinDetail.kt
 */
data class CoinDetail(
    val coinId: String,
    val name: String,
    val description: String,
    val symbol: String,
    val rank: Int,
    val isActive: Boolean,
    val tags: List<String>,
    val team: List<TeamMember>
)
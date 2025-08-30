package com.application.crypto_currency_app.data.remote.dto

import com.google.gson.annotations.SerializedName

/**
 * @Author: Umer Dev
 * @Created: 30/08/2025
 * @File: CoinDto.kt
 */
data class CoinDto(
    val id: String,
    @SerializedName("is_active")
    val isActive: Boolean,
    @SerializedName("is_new")
    val isNew: Boolean,
    val name: String,
    val rank: Int,
    val symbol: String,
    val type: String
)
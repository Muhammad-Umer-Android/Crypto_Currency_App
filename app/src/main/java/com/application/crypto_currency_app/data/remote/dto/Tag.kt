package com.application.crypto_currency_app.data.remote.dto

import com.google.gson.annotations.SerializedName

/**
 * @Author: Umer Dev
 * @Created: 30/08/2025
 * @File: Tag.kt
 */
data class Tag(
    @SerializedName("coin_counter")
    val coinCounter: Int,
    @SerializedName("ico_counter")
    val icoCounter: Int,
    val id: String,
    val name: String
)
package com.application.crypto_currency_app.data.remote.dto

import com.google.gson.annotations.SerializedName

/**
 * @Author: Umer Dev
 * @Created: 30/08/2025
 * @File: Links.kt
 */
data class Links(
    val explorer: List<String>,
    val facebook: List<String>,
    val reddit: List<String>,
    @SerializedName("source_code")
    val sourceCode: List<String>,
    val website: List<String>,
    val youtube: List<String>
)
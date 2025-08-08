package com.example.cryptodash.domain.models

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.ui.graphics.vector.ImageVector


data class CryptoValue(
    val name: String,
    val value: Double,
    val change: Double,
    val currency: String,
    val icon: ImageVector = (Icons.Default.Add)
)

fun getCryptoValues(): List<CryptoValue> {
    return listOf(
        CryptoValue(
            name = "Bitcoin",
            value = 3600000.50,
            change = 2.5,
            currency = "₹",
        ), CryptoValue(
            name = "Ethereum",
            value = 250000.75,
            change = -1.2,
            currency = "₹",
        ), CryptoValue(
            name = "Cardano",
            value = 85.25,
            change = 3.8,
            currency = "₹",
        )
    )
}
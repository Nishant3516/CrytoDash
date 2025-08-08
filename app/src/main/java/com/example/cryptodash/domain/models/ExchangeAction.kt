package com.example.cryptodash.domain.models

data class ExchangeAction(
    val iconRes: Int,
    val onClick: () -> Unit
)

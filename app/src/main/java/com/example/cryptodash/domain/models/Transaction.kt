package com.example.cryptodash.domain.models

import com.example.cryptodash.core.enumerations.TransactionType
import java.util.Date

data class Transaction(
    val transactionType: TransactionType,
    val date: Date,
    val amount: Double,
    val currency: String
)

fun getTransactions(): List<Transaction> {
    return listOf(
        Transaction(TransactionType.RECEIVE, Date(2025 - 1900, 7, 1), 1500.0, "BTC"),
        Transaction(TransactionType.SEND, Date(2025 - 1900, 7, 2), 300.0, "ETH"),
        Transaction(TransactionType.RECEIVE, Date(2025 - 1900, 7, 3), 500.0, "LTC"),
        Transaction(TransactionType.SEND, Date(2025 - 1900, 7, 4), 100.5, "BTC"),
        Transaction(TransactionType.RECEIVE, Date(2025 - 1900, 7, 5), 220.0, "ETH")
    )
}
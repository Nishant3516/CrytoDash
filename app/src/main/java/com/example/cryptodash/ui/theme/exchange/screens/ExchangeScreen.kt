package com.example.cryptodash.ui.theme.exchange.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.cryptodash.R
import com.example.cryptodash.domain.models.ExchangeAction
import com.example.cryptodash.domain.models.getTransactions
import com.example.cryptodash.ui.theme.analytics.components.TransactionCard
import com.example.cryptodash.ui.theme.exchange.components.AmountCard
import com.example.cryptodash.ui.theme.exchange.components.ExchangeActionButton

@Composable
fun ExchangeScreen(modifier: Modifier = Modifier) {
    val icons = listOf(
        ExchangeAction(R.drawable.ic_arrowup) { println("Arrow Up clicked") },
        ExchangeAction(R.drawable.ic_plus) { println("Plus clicked") },
        ExchangeAction(R.drawable.ic_arrowdown) { println("Arrow Down clicked") },
    )
    val transactions= getTransactions()

    LazyColumn(modifier = modifier) {
        item { AmountCard() }
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center

            ) {
                icons.forEach { action ->
                    ExchangeActionButton(
                        icon = action.iconRes,
                        onClick = action.onClick,
                    )
                }
            }
        }
        items(transactions) { transaction ->
            TransactionCard(
                modifier = Modifier.fillParentMaxWidth(), transaction = transaction
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ExchangePreviewScreen() {
    ExchangeScreen()
}
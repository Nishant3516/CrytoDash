package com.example.cryptodash.ui.theme.exchange.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.HorizontalDivider
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.cryptodash.ui.theme.exchange.screens.ExchangeDetailRow


@Composable
fun ExchangeDetails(
    rate: String,
    spread: String,
    gasFee: String,
    youWillReceive: String
) {
    Column(
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        ExchangeDetailRow("Rate", rate)
        ExchangeDetailRow("Spread", spread)
        ExchangeDetailRow("Gas fee", gasFee)
        HorizontalDivider(
            modifier = Modifier.padding(vertical = 4.dp),
            color = Color(0xFF2A2A2A)
        )
        ExchangeDetailRow(
            "You will receive",
            youWillReceive,
            valueColor = Color.White,
            isHighlighted = true
        )
    }
}

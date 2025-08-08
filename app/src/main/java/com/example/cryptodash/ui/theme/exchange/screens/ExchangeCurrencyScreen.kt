package com.example.cryptodash.ui.theme.exchange.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowLeft
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.cryptodash.domain.models.Currency
import com.example.cryptodash.ui.theme.exchange.components.CurrencyCard
import com.example.cryptodash.ui.theme.exchange.components.ExchangeDetails
import com.example.cryptodash.ui.theme.exchange.components.SwapIcon


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ExchangeCurrencyScreen(
    onBackClick: () -> Unit = {}
) {
    var fromCurrency by remember {
        mutableStateOf(
            Currency("ETH", "Ethereum", "2.640", "10.254")
        )
    }

    var toCurrency by remember {
        mutableStateOf(
            Currency("INR", "Indian Rupee", "₹ 4,65,006.44", "4,35,804")
        )
    }

    var fromAmount by remember { mutableStateOf("2.640") }

    val exchangeRate = "1 ETH = ₹ 1,76,138.80"
    val spread = "0.2%"
    val gasFee = "₹ 422.73"
    val youWillReceive = "₹ 1,75,716.07"

    Scaffold(containerColor = Color.Black, topBar = {
        TopAppBar(
            colors = TopAppBarDefaults.topAppBarColors(
                containerColor = Color.Black,
                titleContentColor = Color.White,
                navigationIconContentColor = Color.White
            ),
            navigationIcon = {
                IconButton(onClick = onBackClick) {
                    Icon(Icons.AutoMirrored.Filled.KeyboardArrowLeft, contentDescription = "Back")
                }
            },
            title = {
                Text(
                    "Exchange", fontSize = 20.sp, fontWeight = FontWeight.Medium
                )
            },
        )
    }) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            CurrencyCard(currency = fromCurrency,
                amount = fromAmount,
                label = "Send",
                onAmountChange = { fromAmount = it },
                onCurrencyClick = { /* Handle currency selection */ })
            SwapIcon(fromCurrency, toCurrency)
            CurrencyCard(currency = toCurrency,
                amount = toCurrency.balance.replace("₹ ", "").replace(",", ""),
                label = "Receive",
                isReadOnly = true,
                onCurrencyClick = { /* Handle currency selection */ })
            Spacer(modifier = Modifier.weight(1f))
            Spacer(modifier = Modifier.height(24.dp))
            ExchangeDetails(
                rate = exchangeRate,
                spread = spread,
                gasFee = gasFee,
                youWillReceive = youWillReceive
            )
        }
    }
}


@Preview(showBackground = true)
@Composable
fun ExchangeCurrencyScreenPreview() {
    ExchangeCurrencyScreen()
}

package com.example.cryptodash.ui.theme.analytics.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.cryptodash.domain.models.generateSampleData
import com.example.cryptodash.domain.models.getCryptoValues
import com.example.cryptodash.domain.models.getTransactions
import com.example.cryptodash.ui.theme.analytics.components.CryptoValuesComponent
import com.example.cryptodash.ui.theme.analytics.components.FinancialChart
import com.example.cryptodash.ui.theme.analytics.components.PortfolioValueComponent
import com.example.cryptodash.ui.theme.analytics.components.TransactionCard

@Composable
fun AnalyticsScreen(modifier: Modifier = Modifier) {
    val cryptoValues = getCryptoValues()
    val transactions = getTransactions()
    val sampleData = generateSampleData()
    var selectedPeriod by remember { mutableStateOf("6m") }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp), verticalArrangement = Arrangement.Top
    ) {
        item {
            PortfolioValueComponent(modifier = Modifier.fillMaxWidth())
        }
        item {
            FinancialChart(modifier = Modifier.fillMaxWidth(),
                data = sampleData,
                selectedPeriod = selectedPeriod,
                onPeriodSelected = { selectedPeriod = it })
        }
        item {
            Spacer(modifier = Modifier.height(16.dp))
        }

        item {
            LazyRow(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                items(cryptoValues) { crypto ->
                    CryptoValuesComponent(
                        modifier = Modifier.fillParentMaxWidth(0.5f), cryptoValue = crypto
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
fun AnalyticsScreenPreview() {
    AnalyticsScreen()
}
package com.example.cryptodash.ui.theme.exchange.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.cryptodash.domain.models.Currency

@Composable
fun SwapIcon(fromCurrency: Currency, toCurrency: Currency) {
    Box(
        modifier = Modifier.fillMaxWidth(),
        contentAlignment = Alignment.Center
    ) {
        IconButton(
            onClick = {
                val temp = fromCurrency
                fromCurrency = toCurrency
                toCurrency = temp
            },
            modifier = Modifier
                .size(48.dp)
                .background(
                    Color(0xFF2A2A2A),
                    CircleShape
                )
                .border(
                    1.dp,
                    Color(0xFF404040),
                    CircleShape
                )
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Icon(
                    Icons.Default.KeyboardArrowUp,
                    contentDescription = "Swap",
                    tint = Color.White,
                    modifier = Modifier.size(12.dp)
                )
                Icon(
                    Icons.Default.ArrowDropDown,
                    contentDescription = "Swap",
                    tint = Color.White,
                    modifier = Modifier.size(12.dp)
                )
            }
        }
    }

}
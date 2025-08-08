package com.example.cryptodash.ui.theme.analytics.components

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.cryptodash.domain.models.CryptoValue
import com.example.cryptodash.ui.theme.analytics.screens.AnalyticsScreen

@Composable
fun CryptoValuesComponent(modifier: Modifier = Modifier, cryptoValue: CryptoValue) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .border(
                width = 1.dp,
                shape = RoundedCornerShape(12.dp),
                color = Color(0xFF2B2B2B)
            )
            .padding(16.dp)
    ) {
        Column {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
            ) {
                Icon(
                    cryptoValue.icon,
                    contentDescription = "Crypto Icon",
                    modifier = Modifier.size(42.dp)
                )
                Text(
                    cryptoValue.name,
                    fontSize = 14.sp,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }
            Spacer(modifier = Modifier.height(16.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
            ) {
                Text(
                    "${cryptoValue.currency} ${cryptoValue.value}",
                    fontSize = 16.sp,
                    lineHeight = 1.28.sp,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    "${if (cryptoValue.change >= 0) "+" else ""}${cryptoValue.change}%",
                    fontSize = 12.sp,
                    maxLines = 1,
                    color = if (cryptoValue.change >= 0) Color.Green else Color.Red
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun CryptoValuesComponentPreview() {
    CryptoValuesComponent(
        modifier = Modifier, cryptoValue = CryptoValue(
            name = "Bitcoin",
            value = 3600000.50,
            change = 2.5,
            currency = "₹",
        )
    )
}
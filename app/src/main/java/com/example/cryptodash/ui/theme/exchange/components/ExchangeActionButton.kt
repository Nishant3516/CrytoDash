package com.example.cryptodash.ui.theme.exchange.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.cryptodash.R

@Composable
fun ExchangeActionButton(icon: Int, onClick: () -> Unit) {
    IconButton(
        onClick = onClick, modifier = Modifier
            .padding(8.dp)
            .shadow(
                elevation = 4.dp,
                shape = CircleShape,
                clip = false,
                ambientColor = Color(0x3C3C3C40),
                spotColor = Color(0x3C3C3C40)
            )
            .clip(CircleShape)
            .background(
                brush = Brush.linearGradient(
                    colors = listOf(
                        Color(0xFF1A191B), Color(0xFF0E0E10),
                    )
                )
            )
            .border(
                width = 1.dp,
                shape = CircleShape,
                brush = Brush.linearGradient(
                    colors = listOf(
                        Color(0xFFFFFFFF), Color(0xFF999999),
                    )
                )
            )
    ) {
        Icon(painter = painterResource(icon), contentDescription = null, tint = Color.White)
    }
}

@Preview(showBackground = true)
@Composable
fun ExchangeActionButtonPreview() {
    ExchangeActionButton(icon = R.drawable.ic_arrowup, onClick = {})
}
package com.example.cryptodash

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.cryptodash.core.utils.BaseScaffold
import com.example.cryptodash.ui.theme.CryptoDashTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CryptoDashTheme(darkTheme = true) {
                BaseScaffold()
            }
        }
    }
}


package com.example.cryptodash.core.utils

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.*
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.cryptodash.ui.theme.CryptoDashTheme
import com.example.cryptodash.ui.theme.analytics.screens.AnalyticsScreen
import com.example.cryptodash.ui.theme.exchange.screens.ExchangeScreen

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BaseScaffold() {
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentPage = navBackStackEntry?.destination?.route ?: "Analytics"

    Scaffold(topBar = {
        TopAppBar(navigationIcon = {
            IconButton(onClick = {}) {
                Icon(Icons.Default.Menu, contentDescription = "Menu")
            }
        }, title = {}, actions = {
            IconButton(onClick = {}) {
                Icon(Icons.Default.Notifications, contentDescription = "Notifications")
            }
        })
    }, bottomBar = {
        BottomNavigationBar(
            currentPage = currentPage, navController = navController
        )
    }) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = "analytics",
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            composable("analytics") {
                AnalyticsScreen()
            }
            composable("exchange") {
                ExchangeScreen()
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun BaseScaffoldPreview() {
    CryptoDashTheme(darkTheme = true) {
        BaseScaffold()
    }
}
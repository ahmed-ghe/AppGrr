package com.example.appgreen

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.navigation.compose.rememberNavController
import com.example.appgreen.core.ui.navigation.AppNavGraph
import com.example.appgreen.core.ui.navigation.Screen
import com.example.appgreen.ui.screens.menu.ProfileMenuScreen
import com.example.appgreen.ui.theme.AppGreenTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            AppGreenTheme {
                val navController = rememberNavController()
                var isMenuOpen by remember { mutableStateOf(false) }

                Surface(modifier = Modifier.fillMaxSize()) {
                    Box(modifier = Modifier.fillMaxSize()) {
                        AppNavGraph(
                            navController = navController,
                            onMenuToggle = { isMenuOpen = !isMenuOpen }
                        )

                        if (isMenuOpen) {
                            ProfileMenuScreen(
                                onCloseDrawer = { isMenuOpen = false },
                                onHomeClick = {
                                    isMenuOpen = false
                                    navController.navigate(Screen.Home.route) {
                                        popUpTo(0) { inclusive = true }
                                    }
                                },
                                onMapClick = {
                                    isMenuOpen = false
                                    navController.navigate(Screen.CampaignMap.route)
                                },
                                onMarketClick = {
                                    isMenuOpen = false
                                    navController.navigate(Screen.Market.route)
                                },
                                onOrdersClick = {
                                    isMenuOpen = false
                                    navController.navigate(Screen.Orders.route)
                                },
                                onCampaignsClick = {
                                    isMenuOpen = false
                                    navController.navigate(Screen.Campaigns.route)
                                },
                                onProfileClick = {
                                    isMenuOpen = false
                                    navController.navigate(Screen.Profile.route)
                                },
                                onDonationsClick = {
                                    isMenuOpen = false
                                    navController.navigate(Screen.Donations.route)
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}

package com.example.appgreen.core.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.appgreen.RegisterScreen
import com.example.appgreen.ui.screens.campaigns.CampaignsScreen
import com.example.appgreen.ui.screens.donations.DonationsScreen
import com.example.appgreen.ui.screens.home.HomeScreen
import com.example.appgreen.ui.screens.map.CampaignMapScreen
import com.example.appgreen.ui.screens.market.AddProductScreen
import com.example.appgreen.ui.screens.market.MarketProduct
import com.example.appgreen.ui.screens.market.MarketScreen
import com.example.appgreen.ui.screens.market.ProductDetailScreen
import com.example.appgreen.ui.screens.orders.OrdersScreen
import com.example.appgreen.ui.screens.profile.PersonalInfoScreen
import com.example.appgreen.ui.screens.seller.SellerProfileScreen

@Composable
fun AppNavGraph(
    navController: NavHostController,
    onMenuToggle: () -> Unit = {}
) {
    NavHost(
        navController = navController,
        startDestination = Screen.Home.route
    ) {
        composable(Screen.Home.route) {
            HomeScreen(
                onMenuClick = onMenuToggle,
                onMarketClick = { navController.navigate(Screen.Market.route) },
                onMapClick = { navController.navigate(Screen.CampaignMap.route) },
                onCampaignsClick = { navController.navigate(Screen.Campaigns.route) },
                onOrdersClick = { navController.navigate(Screen.Orders.route) },
                onDonationsClick = { navController.navigate(Screen.Donations.route) }
            )
        }
        composable(Screen.Register.route) {
            RegisterScreen(
                onLoginClick = { navController.popBackStack() }
            )
        }
        composable(Screen.Market.route) {
            MarketScreen(
                onBackClick = { navController.popBackStack() },
                onHomeClick = {
                    navController.navigate(Screen.Home.route) {
                        popUpTo(Screen.Home.route) { inclusive = true }
                    }
                },
                onAddProductClick = { navController.navigate(Screen.AddProduct.route) },
                onProductClick = { product ->
                    navController.navigate(Screen.ProductDetail.createRoute(product.id.toString()))
                }
            )
        }
        composable(Screen.AddProduct.route) {
            AddProductScreen(
                onBackClick = { navController.popBackStack() },
                onSubmit = { navController.popBackStack() }
            )
        }
        composable(Screen.ProductDetail.route) {
            ProductDetailScreen(
                product = MarketProduct(
                    id = 1, title = "", price = "", imageUrl = "",
                    isRent = false, wilaya = "", rating = 0f, commission = 0f, category = ""
                ),
                onBackClick = { navController.popBackStack() },
                onContactSeller = { navController.navigate(Screen.SellerProfile.createRoute("1")) }
            )
        }
        composable(Screen.SellerProfile.route) {
            SellerProfileScreen(
                onBackClick = { navController.popBackStack() },
                onHomeClick = {
                    navController.navigate(Screen.Home.route) {
                        popUpTo(Screen.Home.route) { inclusive = true }
                    }
                }
            )
        }
        composable(Screen.Campaigns.route) {
            CampaignsScreen(
                onBackClick = { navController.popBackStack() }
            )
        }
        composable(Screen.CampaignMap.route) {
            CampaignMapScreen(
                onBackClick = { navController.popBackStack() },
                onJoinClick = { navController.navigate(Screen.Campaigns.route) }
            )
        }
        composable(Screen.Orders.route) {
            OrdersScreen(
                onBackClick = { navController.popBackStack() }
            )
        }
        composable(Screen.Donations.route) {
            DonationsScreen(
                onBackClick = { navController.popBackStack() }
            )
        }
        composable(Screen.Profile.route) {
            PersonalInfoScreen(
                onBackClick = { navController.popBackStack() }
            )
        }
    }
}

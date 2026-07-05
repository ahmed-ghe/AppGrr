package com.example.appgreen.core.ui.navigation

sealed class Screen(val route: String) {
    data object Home : Screen("home")
    data object Register : Screen("register")
    data object Market : Screen("market")
    data object AddProduct : Screen("add-product")
    data object ProductDetail : Screen("product/{productId}") {
        fun createRoute(productId: String) = "product/$productId"
    }
    data object SellerProfile : Screen("seller/{sellerId}") {
        fun createRoute(sellerId: String) = "seller/$sellerId"
    }
    data object Campaigns : Screen("campaigns")
    data object CampaignMap : Screen("campaign-map")
    data object Orders : Screen("orders")
    data object Donations : Screen("donations")
    data object Profile : Screen("profile")
}

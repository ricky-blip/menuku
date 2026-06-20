package com.ricky.rinaldy.menuku.core.navigation

sealed class Screen(val route: String) {
    // Auth
    object Welcome : Screen("welcome")
    object Login : Screen("login")
    object Register : Screen("register")
    
    // Customer
    object CustomerHome : Screen("customer_home")
    object CustomerDetail : Screen("customer_detail/{sellerId}") {
        fun createRoute(sellerId: String) = "customer_detail/$sellerId"
    }
    
    // Seller
    object SellerDashboard : Screen("seller_dashboard")
    object SellerEditMenu : Screen("seller_edit_menu")
}

package com.example.coffeepeekapp.presentation.navigation

/**
 * Navigation routes for the app
 */
object NavRoutes {
    const val FEED = "feed"
    const val DETAIL = "detail/{shopId}"
    
    fun detailRoute(shopId: Int) = "detail/$shopId"
}




package com.example.coffeepeekapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.coffeepeekapp.presentation.feature.detail.DetailScreen
import com.example.coffeepeekapp.presentation.feature.feed.FeedScreen
import com.example.coffeepeekapp.presentation.navigation.NavRoutes
import com.example.coffeepeekapp.presentation.theme.CoffeePeekAppTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CoffeePeekAppTheme {
                val navController = rememberNavController()
                
                NavHost(
                    navController = navController,
                    startDestination = NavRoutes.FEED
                ) {
                    composable(NavRoutes.FEED) {
                        FeedScreen(
                            onNavigateToDetail = { shopId ->
                                navController.navigate(NavRoutes.detailRoute(shopId))
                            }
                        )
                    }
                    
                    composable(
                        route = NavRoutes.DETAIL,
                        arguments = listOf(
                            navArgument("shopId") {
                                type = NavType.IntType
                            }
                        )
                    ) { backStackEntry ->
                        val shopId = backStackEntry.arguments?.getInt("shopId") ?: 0
                        DetailScreen(
                            shopId = shopId,
                            onNavigateBack = {
                                navController.popBackStack()
                            }
                        )
                    }
                }
            }
        }
    }
}

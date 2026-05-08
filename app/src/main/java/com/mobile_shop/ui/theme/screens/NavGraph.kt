package com.mobile_shop.ui.theme.screens

import androidx.compose.animation.*
import androidx.compose.animation.core.tween
import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.mobile_shop.ui.theme.ShopViewModel

sealed class Screen(val route: String) {
    object Shop : Screen("shop")
    object Cart : Screen("cart")
}

@OptIn(ExperimentalAnimationApi::class)
@Composable
fun ShopNavGraph() {
    val navController = rememberNavController()
    val viewModel: ShopViewModel = viewModel()

    NavHost(navController = navController, startDestination = Screen.Shop.route) {
        composable(
            route = Screen.Shop.route,
            enterTransition = { slideInHorizontally(initialOffsetX = { -it }, animationSpec = tween(300)) + fadeIn(tween(300)) },
            exitTransition  = { slideOutHorizontally(targetOffsetX = { -it }, animationSpec = tween(300)) + fadeOut(tween(300)) }
        ) {
            ShopScreen(viewModel = viewModel,
                onCartClick = { navController.navigate(Screen.Cart.route) })
        }
        composable(
            route = Screen.Cart.route,
            enterTransition = { slideInHorizontally(initialOffsetX = { it }, animationSpec = tween(300)) + fadeIn(tween(300)) },
            exitTransition  = { slideOutHorizontally(targetOffsetX = { it }, animationSpec = tween(300)) + fadeOut(tween(300)) }
        ) {
            CartScreen(viewModel = viewModel, onBack = { navController.popBackStack() })
        }
    }
}
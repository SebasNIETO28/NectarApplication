package co.nietodev.nectar.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import co.nietodev.nectar.features.account.AccountScreen
import co.nietodev.nectar.features.auth.LoginScreen
import co.nietodev.nectar.features.auth.SignUpScreen
import co.nietodev.nectar.features.beverages.BeveragesScreen
import co.nietodev.nectar.features.cart.MyCartScreen
import co.nietodev.nectar.features.explore.ExploreScreen
import co.nietodev.nectar.features.favorites.FavoritesScreen
import co.nietodev.nectar.features.filters.FiltersScreen
import co.nietodev.nectar.features.home.HomeScreen
import co.nietodev.nectar.features.onbording.OnbordingScreen
import co.nietodev.nectar.features.order.OrderAcceptedScreen
import co.nietodev.nectar.features.product.ProductDetailScreen
import co.nietodev.nectar.features.search.SearchScreen
import co.nietodev.nectar.features.splash.splashScreen


object Routes {
    const val SPLASH_SCREEN = "splash_screen"
    const val ONBORDING_SCREEN = "onbording_screen"
    const val LOGIN = "login"
    const val SIGN_UP = "sign_up"

    const val HOME = "home"
    const val EXPLORE = "explore"
    const val BEVERAGES = "beverages"
    const val SEARCH = "search"
    const val FILTERS = "filters"
    const val CART = "cart"
    const val FAVORITES = "favorites"
    const val ACCOUNT = "account"
    const val CHECKOUT = "checkout"
    const val ORDER_ACCEPTED = "order_accepted"




    const val PRODUCT_DETAIL = "product_detail"
    fun productDetail(id: String) = "$PRODUCT_DETAIL/$id"
}

@Composable
fun NectarNavGraph(
    navController: NavHostController,
    startDestination: String = Routes.SPLASH_SCREEN
) {
    NavHost(
        navController = navController,
        startDestination = startDestination
    ) {
        // SPLASH
        composable(Routes.SPLASH_SCREEN) {
            splashScreen(
                onNavigatonToOnbording = {
                    navController.navigate(Routes.ONBORDING_SCREEN) {
                        popUpTo(Routes.SPLASH_SCREEN) { inclusive = true }
                    }
                }
            )
        }

        // ONBOARDING
        composable(Routes.ONBORDING_SCREEN) {
            OnbordingScreen(
                onGetStarted = {
                    navController.navigate(Routes.LOGIN) {
                        popUpTo(Routes.ONBORDING_SCREEN) { inclusive = true }
                    }
                }
            )
        }

        // LOGIN
        composable(Routes.LOGIN) {
            LoginScreen(
                onNavigateToSignUp = { navController.navigate(Routes.SIGN_UP) },
                onLoginSuccess = {
                    navController.navigate(Routes.HOME) {
                        popUpTo(Routes.LOGIN) { inclusive = true }
                        launchSingleTop = true
                    }
                }
            )
        }

        // SIGN UP
        composable(Routes.SIGN_UP) {
            SignUpScreen(
                onNavigateToLogin = { navController.popBackStack() },
                onSignUpSuccess = {
                    navController.navigate(Routes.HOME) {
                        popUpTo(Routes.SIGN_UP) { inclusive = true }
                        launchSingleTop = true
                    }
                }
            )
        }

        // HOME (Shop)
        composable(Routes.HOME) {
            HomeScreen(
                onTapSeeAll = { /* ... */ },
                onTapProduct = { product ->
                    navController.navigate(Routes.productDetail(id = product.id))
                },
                onTapAdd = { /* ... */ },
                onBottomItemSelected = { index: Int ->
                    when (index) {
                        0 -> Unit
                        1 -> navController.navigate(Routes.EXPLORE) {
                            launchSingleTop = true
                            restoreState = true
                        }
                        2 -> navController.navigate(Routes.CART) {
                            launchSingleTop = true
                            restoreState = true
                        }
                        3 -> navController.navigate(Routes.FAVORITES) {
                            launchSingleTop = true
                            restoreState = true
                        }
                        4 -> navController.navigate(Routes.ACCOUNT) {
                            launchSingleTop = true
                            restoreState = true
                        }
                    }
                }
            )
        }


        // EXPLORE
        composable(Routes.EXPLORE) {
            ExploreScreen(
                onCategoryClick = { category ->
                    if (category.title.contains("Beverages", ignoreCase = true)) {
                        navController.navigate(Routes.BEVERAGES)
                    }
                },
                onSearchClick = {
                    navController.navigate(Routes.SEARCH)
                },
                onBottomItemSelected = { index ->
                    when (index) {
                        0 -> navController.navigate(Routes.HOME) {
                            launchSingleTop = true; restoreState = true
                        }
                        1 -> Unit
                        2 -> navController.navigate(Routes.CART) {
                            launchSingleTop = true; restoreState = true
                        }
                        3 -> navController.navigate(Routes.FAVORITES) {
                            launchSingleTop = true; restoreState = true
                        }
                        4 -> navController.navigate(Routes.ACCOUNT){
                            launchSingleTop = true; restoreState = true
                        }
                    }
                }
            )
        }

        // BEVERAGES
        composable(Routes.BEVERAGES) {
            BeveragesScreen(
                onBack = { navController.popBackStack() },
                onBottomItemSelected = { index ->
                    when (index) {
                        0 -> navController.navigate(Routes.HOME) {
                            launchSingleTop = true; restoreState = true
                        }
                        1 -> navController.navigate(Routes.EXPLORE) {
                            launchSingleTop = true; restoreState = true
                        }
                        2 -> navController.navigate(Routes.CART) {
                            launchSingleTop = true; restoreState = true
                        }
                        3 -> navController.navigate(Routes.FAVORITES) {
                            launchSingleTop = true; restoreState = true
                        }
                        4 -> navController.navigate(Routes.ACCOUNT){
                            launchSingleTop = true; restoreState = true
                        }
                    }
                },
                onOpenFilters = { navController.navigate(Routes.FILTERS) },
                onTapProduct = { /* TODO detalle */ },
                onAdd = { /* TODO add */ }
            )
        }

        // SEARCH
        composable(Routes.SEARCH) {
            SearchScreen(
                initialQuery = "Egg",
                onOpenFilters = { navController.navigate(Routes.FILTERS) },
                onBottomItemSelected = { index ->
                    when (index) {
                        0 -> navController.navigate(Routes.HOME) {
                            launchSingleTop = true; restoreState = true
                        }
                        1 -> navController.navigate(Routes.EXPLORE) {
                            launchSingleTop = true; restoreState = true
                        }
                        2 -> navController.navigate(Routes.CART) {
                            launchSingleTop = true; restoreState = true
                        }
                        3 -> navController.navigate(Routes.FAVORITES) {
                            launchSingleTop = true; restoreState = true
                        }
                        4 -> navController.navigate(Routes.ACCOUNT){
                            launchSingleTop = true; restoreState = true
                        }
                    }
                },
                onTapProduct = { /* TODO detalle */ },
                onAdd = { /* TODO add */ }
            )
        }

        // FILTERS
        composable(Routes.FILTERS) {
            FiltersScreen(
                onClose = { navController.popBackStack() },
                onApplyFilters = {  }
            )
        }

        // CART (My Cart)
        composable(Routes.CART) {
            MyCartScreen(
                onBottomItemSelected = { index ->
                    when (index) {
                        0 -> navController.navigate(Routes.HOME) {
                            launchSingleTop = true
                            restoreState = true
                        }
                        1 -> navController.navigate(Routes.EXPLORE) {
                            launchSingleTop = true
                            restoreState = true
                        }
                        2 -> Unit
                        3 -> navController.navigate(Routes.FAVORITES) {
                            launchSingleTop = true
                            restoreState = true
                        }
                        4 -> navController.navigate(Routes.ACCOUNT) {
                            launchSingleTop = true
                            restoreState = true
                        }
                    }
                },
                onPlaceOrder = {

                    navController.navigate(Routes.ORDER_ACCEPTED)
                }
            )
        }


        // FAVORITES
        composable(Routes.FAVORITES) {
            FavoritesScreen(
                onBack = { navController.popBackStack() },
                onBottomItemSelected = { index ->
                    when (index) {
                        0 -> navController.navigate(Routes.HOME) {
                            launchSingleTop = true; restoreState = true
                        }
                        1 -> navController.navigate(Routes.EXPLORE) {
                            launchSingleTop = true; restoreState = true
                        }
                        2 -> navController.navigate(Routes.CART) {
                            launchSingleTop = true; restoreState = true
                        }
                        3 -> Unit
                        4 -> navController.navigate(Routes.ACCOUNT)


                    }
                }
            )
        }

        // PRODUCT DETAIL
        composable(
            route = "${Routes.PRODUCT_DETAIL}/{productId}",
            arguments = listOf(
                navArgument("productId") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            val id = backStackEntry.arguments?.getString("productId") ?: ""
            ProductDetailScreen(
                productId = id,
                onBack = { navController.popBackStack() },
                onAddToBasket = { /* TODO */ }
            )
        }




                composable(Routes.ORDER_ACCEPTED) {
                    OrderAcceptedScreen(
                        onBackToHome = {
                            navController.navigate(Routes.HOME) {
                                popUpTo(Routes.HOME) { inclusive = true }
                            }
                        }
                    )
                }


        composable(Routes.ACCOUNT) {
            AccountScreen(
                onBottomItemSelected = { index ->
                    when (index) {
                        0 -> navController.navigate(Routes.HOME)
                        1 -> navController.navigate(Routes.EXPLORE)
                        2 -> navController.navigate(Routes.CART)
                        3 -> navController.navigate(Routes.FAVORITES)
                        4 -> { /* ya estás en Account */ }
                    }
                },
                onLogout = {
                    navController.navigate(Routes.LOGIN) {
                     popUpTo(0) { inclusive = true }
                     }
                }
            )
        }




    }
}


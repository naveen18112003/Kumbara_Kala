package com.kumbara.kala.ui.navigation

import androidx.compose.animation.*
import androidx.compose.animation.core.tween
import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.kumbara.kala.ui.screen.analytics.AnalyticsScreen
import com.kumbara.kala.ui.screen.benefit.BenefitGeneratorScreen
import com.kumbara.kala.ui.screen.card.CardEditorScreen
import com.kumbara.kala.ui.screen.card.CardPreviewScreen
import com.kumbara.kala.ui.screen.catalogue.CatalogueScreen
import com.kumbara.kala.ui.screen.home.HomeScreen
import com.kumbara.kala.ui.screen.language.LanguageScreen
import com.kumbara.kala.ui.screen.onboarding.OnboardingScreen
import com.kumbara.kala.ui.screen.product.AddEditProductScreen
import com.kumbara.kala.ui.screen.savedcards.SavedCardsScreen
import com.kumbara.kala.ui.screen.settings.SettingsScreen
import com.kumbara.kala.ui.screen.splash.SplashScreen

@Composable
fun KumbaraNavGraph() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Screen.Splash.route,
        enterTransition = { fadeIn(tween(300)) + slideInHorizontally(tween(300)) { it / 4 } },
        exitTransition = { fadeOut(tween(300)) },
        popEnterTransition = { fadeIn(tween(300)) + slideInHorizontally(tween(300)) { -it / 4 } },
        popExitTransition = { fadeOut(tween(300)) + slideOutHorizontally(tween(300)) { it / 4 } }
    ) {
        composable(Screen.Splash.route) {
            SplashScreen(
                onNavigateToLanguage = {
                    navController.navigate(Screen.Language.route) {
                        popUpTo(Screen.Splash.route) { inclusive = true }
                    }
                },
                onNavigateToHome = {
                    navController.navigate(Screen.Home.route) {
                        popUpTo(Screen.Splash.route) { inclusive = true }
                    }
                },
                onNavigateToOnboarding = {
                    navController.navigate(Screen.Onboarding.route) {
                        popUpTo(Screen.Splash.route) { inclusive = true }
                    }
                }
            )
        }

        composable(Screen.Language.route) {
            LanguageScreen(
                onLanguageSelected = {
                    navController.navigate(Screen.Onboarding.route) {
                        popUpTo(Screen.Language.route) { inclusive = true }
                    }
                }
            )
        }

        composable(Screen.Onboarding.route) {
            OnboardingScreen(
                onOnboardingComplete = {
                    navController.navigate(Screen.Home.route) {
                        popUpTo(Screen.Onboarding.route) { inclusive = true }
                    }
                }
            )
        }

        composable(Screen.Home.route) {
            HomeScreen(
                onNavigateToCatalogue = { navController.navigate(Screen.Catalogue.route) },
                onNavigateToAddProduct = { navController.navigate(Screen.AddProduct.route) },
                onNavigateToSavedCards = { navController.navigate(Screen.SavedCards.route) },
                onNavigateToSettings = { navController.navigate(Screen.Settings.route) },
                onNavigateToAnalytics = { navController.navigate(Screen.Analytics.route) },
                onNavigateToProduct = { id -> navController.navigate(Screen.BenefitGenerator.createRoute(id)) }
            )
        }

        composable(Screen.Catalogue.route) {
            CatalogueScreen(
                onNavigateBack = { navController.popBackStack() },
                onNavigateToAddProduct = { navController.navigate(Screen.AddProduct.route) },
                onNavigateToEditProduct = { id -> navController.navigate(Screen.EditProduct.createRoute(id)) },
                onNavigateToBenefit = { id -> navController.navigate(Screen.BenefitGenerator.createRoute(id)) }
            )
        }

        composable(Screen.AddProduct.route) {
            AddEditProductScreen(
                productId = null,
                onNavigateBack = { navController.popBackStack() },
                onProductSaved = { navController.popBackStack() }
            )
        }

        composable(
            route = Screen.EditProduct.route,
            arguments = listOf(navArgument("productId") { type = NavType.LongType })
        ) { backStackEntry ->
            val productId = backStackEntry.arguments?.getLong("productId")
            AddEditProductScreen(
                productId = productId,
                onNavigateBack = { navController.popBackStack() },
                onProductSaved = { navController.popBackStack() }
            )
        }

        composable(
            route = Screen.BenefitGenerator.route,
            arguments = listOf(navArgument("productId") { type = NavType.LongType })
        ) { backStackEntry ->
            val productId = backStackEntry.arguments?.getLong("productId") ?: return@composable
            BenefitGeneratorScreen(
                productId = productId,
                onNavigateBack = { navController.popBackStack() },
                onNavigateToCardPreview = { cardId ->
                    navController.navigate(Screen.CardPreview.createRoute(cardId))
                }
            )
        }

        composable(
            route = Screen.CardPreview.route,
            arguments = listOf(navArgument("cardId") { type = NavType.LongType })
        ) { backStackEntry ->
            val cardId = backStackEntry.arguments?.getLong("cardId") ?: return@composable
            CardPreviewScreen(
                cardId = cardId,
                onNavigateBack = { navController.popBackStack() },
                onNavigateToEditor = { navController.navigate(Screen.CardEditor.createRoute(cardId)) },
                onNavigateToHome = {
                    navController.navigate(Screen.Home.route) {
                        popUpTo(Screen.Home.route) { inclusive = true }
                    }
                }
            )
        }

        composable(
            route = Screen.CardEditor.route,
            arguments = listOf(navArgument("cardId") { type = NavType.LongType })
        ) { backStackEntry ->
            val cardId = backStackEntry.arguments?.getLong("cardId") ?: return@composable
            CardEditorScreen(
                cardId = cardId,
                onNavigateBack = { navController.popBackStack() },
                onSaved = { navController.popBackStack() }
            )
        }

        composable(Screen.SavedCards.route) {
            SavedCardsScreen(
                onNavigateBack = { navController.popBackStack() },
                onNavigateToCardPreview = { cardId ->
                    navController.navigate(Screen.CardPreview.createRoute(cardId))
                }
            )
        }

        composable(Screen.Settings.route) {
            SettingsScreen(onNavigateBack = { navController.popBackStack() })
        }

        composable(Screen.Analytics.route) {
            AnalyticsScreen(onNavigateBack = { navController.popBackStack() })
        }
    }
}

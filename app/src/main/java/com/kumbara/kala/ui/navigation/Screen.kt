package com.kumbara.kala.ui.navigation

sealed class Screen(val route: String) {
    data object Splash : Screen("splash")
    data object Language : Screen("language")
    data object Onboarding : Screen("onboarding")
    data object Home : Screen("home")
    data object Catalogue : Screen("catalogue")
    data object AddProduct : Screen("add_product")
    data object EditProduct : Screen("edit_product/{productId}") {
        fun createRoute(productId: Long) = "edit_product/$productId"
    }
    data object BenefitGenerator : Screen("benefit_generator/{productId}") {
        fun createRoute(productId: Long) = "benefit_generator/$productId"
    }
    data object CardPreview : Screen("card_preview/{cardId}") {
        fun createRoute(cardId: Long) = "card_preview/$cardId"
    }
    data object CardEditor : Screen("card_editor/{cardId}") {
        fun createRoute(cardId: Long) = "card_editor/$cardId"
    }
    data object SavedCards : Screen("saved_cards")
    data object Settings : Screen("settings")
    data object Analytics : Screen("analytics")
}

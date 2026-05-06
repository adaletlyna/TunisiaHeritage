package com.example.lynaadalet.navigation

/**
 * Sealed class representing all navigation routes in the quiz app
 */
sealed class QuizRoute(val route: String) {
    object CategorySelection : QuizRoute("category_selection")
    object Home : QuizRoute("home")
    object Quiz : QuizRoute("quiz/{difficulty}") {
        fun createRoute(difficulty: String) = "quiz/$difficulty"
    }
    object Results : QuizRoute("results")
}

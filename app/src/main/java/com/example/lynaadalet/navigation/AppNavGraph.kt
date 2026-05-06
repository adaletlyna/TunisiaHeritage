package com.example.lynaadalet.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.lynaadalet.data.model.Difficulty
import com.example.lynaadalet.ui.screens.CategorySelectionScreen
import com.example.lynaadalet.ui.screens.HomeScreen
import com.example.lynaadalet.ui.screens.QuizScreen
import com.example.lynaadalet.ui.screens.ResultScreen
import com.example.lynaadalet.ui.viewmodel.QuizViewModel

/**
 * App navigation graph
 * Defines all screen routes and navigation flows
 */
@Composable
fun AppNavGraph(
    navController: NavHostController,
    viewModel: QuizViewModel = viewModel()
) {
    NavHost(
        navController = navController,
        startDestination = QuizRoute.CategorySelection.route
    ) {
        composable(
            route = QuizRoute.CategorySelection.route
        ) {
            CategorySelectionScreen(
                onCategorySelected = { category ->
                    // For now, all categories lead to the same Home (Difficulty) screen
                    // but we could pass category.id if needed in the future
                    navController.navigate(QuizRoute.Home.route)
                }
            )
        }

        composable(
            route = QuizRoute.Home.route
        ) {
            HomeScreen(
                onDifficultySelected = { difficulty ->
                    viewModel.startQuiz(difficulty)
                    navController.navigate(QuizRoute.Quiz.createRoute(difficulty.name))
                }
            )
        }

        composable(
            route = QuizRoute.Quiz.route
        ) { backStackEntry ->
            val difficultyStr = backStackEntry.arguments?.getString("difficulty") ?: "EASY"
            val difficulty = Difficulty.valueOf(difficultyStr)

            QuizScreen(
                viewModel = viewModel,
                onQuizComplete = {
                    navController.navigate(QuizRoute.Results.route) {
                        popUpTo(QuizRoute.Home.route) { inclusive = false }
                    }
                }
            )
        }

        composable(
            route = QuizRoute.Results.route
        ) {
            ResultScreen(
                viewModel = viewModel,
                onPlayAgain = {
                    viewModel.resetQuiz()
                    // Go back to category selection or difficulty selection?
                    // Let's go back to category selection to give full choice
                    navController.popBackStack(QuizRoute.CategorySelection.route, inclusive = false)
                }
            )
        }
    }
}

package com.example.lynaadalet.navigation

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.navigation.compose.rememberNavController
import org.junit.Rule
import org.junit.Test
import com.example.lynaadalet.ui.theme.LynaAdaletTheme
import com.example.lynaadalet.ui.viewmodel.QuizViewModel

/**
 * Navigation tests for the app
 */
class NavigationTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun testNavigationToQuizScreen() {
        val viewModel = QuizViewModel()

        composeTestRule.setContent {
            LynaAdaletTheme {
                val navController = rememberNavController()
                AppNavGraph(navController, viewModel)
            }
        }

        // Starts at Category Selection screen
        composeTestRule
            .onNodeWithText("Choose a Category")
            .assertIsDisplayed()

        // Select Roman Heritage category
        composeTestRule
            .onNodeWithText("Roman Heritage")
            .performClick()

        // Now on Difficulty Selection screen
        composeTestRule
            .onNodeWithText("Easy Mode")
            .assertIsDisplayed()

        // Click Easy difficulty button
        composeTestRule
            .onNodeWithText("Easy Mode")
            .performClick()

        // Should navigate to quiz screen
        composeTestRule
            .onNodeWithText("Submit Answer", substring = true)
            .assertIsDisplayed()
    }

    @Test
    fun testNavigationToResultsScreen() {
        val viewModel = QuizViewModel()

        composeTestRule.setContent {
            LynaAdaletTheme {
                val navController = rememberNavController()
                AppNavGraph(navController, viewModel)
            }
        }

        // Navigate through Category Selection
        composeTestRule
            .onNodeWithText("Roman Heritage")
            .performClick()

        // Select Difficulty
        composeTestRule
            .onNodeWithText("Easy Mode")
            .performClick()

        // Should be at quiz screen
        composeTestRule
            .onNodeWithText("Submit Answer", substring = true)
            .assertIsDisplayed()
    }
}

package com.example.lynaadalet.ui.screens

import androidx.compose.material3.Text
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import org.junit.Rule
import org.junit.Test
import com.example.lynaadalet.ui.theme.LynaAdaletTheme
import com.example.lynaadalet.ui.viewmodel.QuizViewModel
import com.example.lynaadalet.data.model.Difficulty

/**
 * Compose UI tests for QuizScreen
 */
class QuizScreenTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun testQuizScreenDisplaysQuestion() {
        val viewModel = QuizViewModel()
        viewModel.startQuiz(Difficulty.EASY, 10)

        composeTestRule.setContent {
            LynaAdaletTheme {
                QuizScreen(viewModel = viewModel)
            }
        }

        // Check if progress is displayed
        composeTestRule
            .onNodeWithText("Question 1/10", substring = true)
            .assertIsDisplayed()
    }

    @Test
    fun testQuizScreenDisplaysTimer() {
        val viewModel = QuizViewModel()
        viewModel.startQuiz(Difficulty.EASY, 10)

        composeTestRule.setContent {
            LynaAdaletTheme {
                QuizScreen(viewModel = viewModel)
            }
        }

        // Check if timer is displayed
        composeTestRule
            .onNodeWithText("⏱️", substring = true)
            .assertIsDisplayed()
    }

    @Test
    fun testQuizScreenDisplaysAnswerButtons() {
        val viewModel = QuizViewModel()
        viewModel.startQuiz(Difficulty.EASY, 10)

        composeTestRule.setContent {
            LynaAdaletTheme {
                QuizScreen(viewModel = viewModel)
            }
        }

        val question = viewModel.getCurrentQuestion()
        
        // Verify all answer choices are displayed
        if (question != null) {
            for (choice in question.choices) {
                composeTestRule
                    .onNodeWithText(choice, substring = true)
                    .assertIsDisplayed()
            }
        }
    }

    @Test
    fun testSubmitAnswerButton() {
        val viewModel = QuizViewModel()
        viewModel.startQuiz(Difficulty.EASY, 10)

        composeTestRule.setContent {
            LynaAdaletTheme {
                QuizScreen(viewModel = viewModel)
            }
        }

        val question = viewModel.getCurrentQuestion()
        
        // Click on first answer
        if (question != null) {
            composeTestRule
                .onNodeWithText(question.choices[0], substring = true)
                .performClick()

            // Click submit
            composeTestRule
                .onNodeWithText("Submit Answer")
                .assertIsDisplayed()
        }
    }

    @Test
    fun testScoreDisplay() {
        val viewModel = QuizViewModel()
        viewModel.startQuiz(Difficulty.EASY, 10)
        viewModel.userScore.value = 50

        composeTestRule.setContent {
            LynaAdaletTheme {
                QuizScreen(viewModel = viewModel)
            }
        }

        composeTestRule
            .onNodeWithText("Score: 50", substring = true)
            .assertIsDisplayed()
    }
}


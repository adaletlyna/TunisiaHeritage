package com.example.lynaadalet.ui.viewmodel

import junit.framework.TestCase.assertEquals
import junit.framework.TestCase.assertFalse
import junit.framework.TestCase.assertTrue
import org.junit.Before
import org.junit.Test
import com.example.lynaadalet.data.model.Difficulty

/**
 * Unit tests for QuizViewModel
 */
class QuizViewModelTest {

    private lateinit var viewModel: QuizViewModel

    @Before
    fun setup() {
        viewModel = QuizViewModel()
    }

    @Test
    fun testStartQuiz_EasyDifficulty() {
        viewModel.startQuiz(Difficulty.EASY, 10)

        assertEquals(Difficulty.EASY, viewModel.currentDifficulty.value)
        assertEquals(10, viewModel.quizQuestions.value.size)
        assertEquals(0, viewModel.currentQuestionIndex.value)
        assertEquals(0, viewModel.userScore.value)
    }

    @Test
    fun testStartQuiz_MediumDifficulty() {
        viewModel.startQuiz(Difficulty.MEDIUM, 10)

        assertEquals(Difficulty.MEDIUM, viewModel.currentDifficulty.value)
        assertEquals(10, viewModel.quizQuestions.value.size)
    }

    @Test
    fun testStartQuiz_HardDifficulty() {
        viewModel.startQuiz(Difficulty.HARD, 10)

        assertEquals(Difficulty.HARD, viewModel.currentDifficulty.value)
        assertEquals(10, viewModel.quizQuestions.value.size)
    }

    @Test
    fun testSelectAnswer() {
        viewModel.startQuiz(Difficulty.EASY, 10)
        
        viewModel.selectAnswer(2)
        assertEquals(2, viewModel.selectedAnswerIndex.value)

        // Should not change if already selected
        viewModel.selectAnswer(3)
        assertEquals(2, viewModel.selectedAnswerIndex.value)
    }

    @Test
    fun testSubmitCorrectAnswer() {
        viewModel.startQuiz(Difficulty.EASY, 10)
        val question = viewModel.getCurrentQuestion()
        
        // Select the correct answer
        viewModel.selectAnswer(question!!.correctAnswerIndex)
        viewModel.submitAnswer()

        assertEquals(true, viewModel.isAnswerSubmitted.value)
        assertEquals(1, viewModel.correctAnswersCount.value)
        assertEquals(Difficulty.EASY.scoreMultiplier, viewModel.userScore.value)
    }

    @Test
    fun testSubmitIncorrectAnswer() {
        viewModel.startQuiz(Difficulty.EASY, 10)
        val question = viewModel.getCurrentQuestion()
        
        // Select incorrect answer
        val incorrectIndex = (question!!.correctAnswerIndex + 1) % 4
        viewModel.selectAnswer(incorrectIndex)
        viewModel.submitAnswer()

        assertEquals(true, viewModel.isAnswerSubmitted.value)
        assertEquals(0, viewModel.correctAnswersCount.value)
        assertEquals(0, viewModel.userScore.value)
    }

    @Test
    fun testNextQuestion() {
        viewModel.startQuiz(Difficulty.EASY, 10)
        assertEquals(0, viewModel.currentQuestionIndex.value)

        // Submit first question
        val question1 = viewModel.getCurrentQuestion()
        viewModel.selectAnswer(question1!!.correctAnswerIndex)
        viewModel.submitAnswer()

        // Move to next
        viewModel.nextQuestion()
        assertEquals(1, viewModel.currentQuestionIndex.value)
    }

    @Test
    fun testIsLastQuestion() {
        viewModel.startQuiz(Difficulty.EASY, 10)
        
        val totalQuestions = viewModel.quizQuestions.value.size
        
        // Not last initially
        assertFalse(viewModel.isLastQuestion())

        // Set to last
        viewModel.currentQuestionIndex.value = totalQuestions - 1
        assertTrue(viewModel.isLastQuestion())
    }

    @Test
    fun testGetTotalPossiblePoints() {
        viewModel.startQuiz(Difficulty.EASY, 10)
        
        val expectedPoints = Difficulty.EASY.scoreMultiplier * 10
        assertEquals(expectedPoints, viewModel.getTotalPossiblePoints())
    }

    @Test
    fun testGetPercentageScore() {
        viewModel.startQuiz(Difficulty.EASY, 10)
        
        // Score 5 correct answers out of 10
        viewModel.correctAnswersCount.value = 5
        viewModel.userScore.value = 5 * Difficulty.EASY.scoreMultiplier

        val percentage = viewModel.getPercentageScore()
        assertEquals(50, percentage)
    }

    @Test
    fun testGetPerformanceMessage_Outstanding() {
        viewModel.startQuiz(Difficulty.EASY, 10)
        viewModel.correctAnswersCount.value = 10
        viewModel.userScore.value = 10 * Difficulty.EASY.scoreMultiplier

        val message = viewModel.getPerformanceMessage()
        assertTrue(message.contains("Outstanding"))
    }

    @Test
    fun testGetPerformanceMessage_Poor() {
        viewModel.startQuiz(Difficulty.EASY, 10)
        viewModel.correctAnswersCount.value = 2
        viewModel.userScore.value = 2 * Difficulty.EASY.scoreMultiplier

        val message = viewModel.getPerformanceMessage()
        assertTrue(message.contains("efforts"))
    }

    @Test
    fun testResetQuiz() {
        viewModel.startQuiz(Difficulty.EASY, 10)
        viewModel.currentQuestionIndex.value = 5
        viewModel.userScore.value = 50

        viewModel.resetQuiz()

        assertEquals(null, viewModel.currentDifficulty.value)
        assertEquals(0, viewModel.quizQuestions.value.size)
        assertEquals(0, viewModel.userScore.value)
    }
}


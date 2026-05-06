package com.example.lynaadalet.ui.viewmodel

import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import com.example.lynaadalet.data.model.Difficulty
import com.example.lynaadalet.data.model.Question
import com.example.lynaadalet.data.repository.QuestionRepository
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

/**
 * ViewModel for managing the quiz state and logic
 * Handles questions, scoring, timer, and navigation state
 */
class QuizViewModel : ViewModel() {

    private val repository = QuestionRepository()

    // Quiz State
    val currentDifficulty: MutableState<Difficulty?> = mutableStateOf(null)
    val quizQuestions: MutableState<List<Question>> = mutableStateOf(emptyList())
    val currentQuestionIndex: MutableState<Int> = mutableIntStateOf(0)
    val userScore: MutableState<Int> = mutableIntStateOf(0)
    val correctAnswersCount: MutableState<Int> = mutableIntStateOf(0)

    // UI State
    val selectedAnswerIndex: MutableState<Int?> = mutableStateOf(null)
    val isAnswerSubmitted: MutableState<Boolean> = mutableStateOf(false)
    val timerSeconds: MutableState<Int> = mutableIntStateOf(15)
    val isTimerActive: MutableState<Boolean> = mutableStateOf(false)

    /**
     * Start a new quiz with the given difficulty level
     */
    fun startQuiz(difficulty: Difficulty, numQuestions: Int = 10) {
        currentDifficulty.value = difficulty
        val questions = repository.getQuizQuestions(difficulty, numQuestions)
        quizQuestions.value = questions
        resetQuizState()
        startTimer()
    }

    /**
     * Reset quiz state but keep questions
     */
    private fun resetQuizState() {
        currentQuestionIndex.value = 0
        userScore.value = 0
        correctAnswersCount.value = 0
        selectedAnswerIndex.value = null
        isAnswerSubmitted.value = false
        timerSeconds.value = 15
    }

    /**
     * Select an answer for the current question
     */
    fun selectAnswer(index: Int) {
        if (selectedAnswerIndex.value == null) {
            selectedAnswerIndex.value = index
        }
    }

    /**
     * Submit the selected answer and calculate score
     */
    fun submitAnswer() {
        val currentQuestion = getCurrentQuestion() ?: return
        val selectedIdx = selectedAnswerIndex.value ?: return

        isAnswerSubmitted.value = true

        // Check if answer is correct
        if (selectedIdx == currentQuestion.correctAnswerIndex) {
            correctAnswersCount.value += 1
            val points = currentDifficulty.value?.scoreMultiplier ?: 10
            userScore.value += points
        }

        stopTimer()
    }

    /**
     * Move to the next question
     */
    fun nextQuestion() {
        if (currentQuestionIndex.value < quizQuestions.value.size - 1) {
            currentQuestionIndex.value += 1
            selectedAnswerIndex.value = null
            isAnswerSubmitted.value = false
            timerSeconds.value = 15
            startTimer()
        }
    }

    /**
     * Check if this is the last question
     */
    fun isLastQuestion(): Boolean {
        return currentQuestionIndex.value >= quizQuestions.value.size - 1
    }

    /**
     * Get the current question
     */
    fun getCurrentQuestion(): Question? {
        return if (currentQuestionIndex.value < quizQuestions.value.size) {
            quizQuestions.value[currentQuestionIndex.value]
        } else {
            null
        }
    }

    /**
     * Get total possible points
     */
    fun getTotalPossiblePoints(): Int {
        return (currentDifficulty.value?.scoreMultiplier ?: 10) * quizQuestions.value.size
    }

    /**
     * Get percentage score
     */
    fun getPercentageScore(): Int {
        val totalPoints = getTotalPossiblePoints()
        return if (totalPoints > 0) {
            (userScore.value * 100) / totalPoints
        } else {
            0
        }
    }

    /**
     * Get performance message based on percentage
     */
    fun getPerformanceMessage(): String {
        return when (val percentage = getPercentageScore()) {
            in 90..100 -> "Outstanding! Vous êtes un expert en patrimoine tunisien! 🏆"
            in 80..89 -> "Excellent! Très bonne connaissance des monuments! 👏"
            in 70..79 -> "Bien joué! Vous connaissez bien l'histoire tunisienne! 👍"
            in 60..69 -> "Pas mal! Continuez à en apprendre plus! 📚"
            else -> "Continuez vos efforts! Essayez à nouveau! 💪"
        }
    }

    /**
     * Reset quiz completely
     */
    fun resetQuiz() {
        currentDifficulty.value = null
        quizQuestions.value = emptyList()
        resetQuizState()
        stopTimer()
    }

    /**
     * Start the countdown timer
     */
    private fun startTimer() {
        isTimerActive.value = true
        CoroutineScope(Dispatchers.Main).launch {
            while (timerSeconds.value > 0 && isTimerActive.value) {
                delay(1000)
                timerSeconds.value -= 1
            }
            if (isTimerActive.value && timerSeconds.value <= 0) {
                // Time's up, auto-submit empty answer
                isTimerActive.value = false
                if (!isAnswerSubmitted.value) {
                    isAnswerSubmitted.value = true
                    stopTimer()
                }
            }
        }
    }

    /**
     * Stop the timer
     */
    private fun stopTimer() {
        isTimerActive.value = false
    }

    /**
     * Pause the timer (for lifecycle management)
     */
    fun pauseTimer() {
        stopTimer()
    }

    /**
     * Resume the timer
     */
    fun resumeTimer() {
        if (!isAnswerSubmitted.value && timerSeconds.value > 0) {
            startTimer()
        }
    }

    override fun onCleared() {
        super.onCleared()
        stopTimer()
    }
}


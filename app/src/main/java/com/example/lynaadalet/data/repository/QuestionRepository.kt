package com.example.lynaadalet.data.repository

import com.example.lynaadalet.data.model.Difficulty
import com.example.lynaadalet.data.model.Question

/**
 * Repository for managing quiz questions
 * Provides sample questions about Tunisian heritage monuments
 */
class QuestionRepository {

    /**
     * Get all questions
     */
    fun getAllQuestions(): List<Question> = sampleQuestions

    /**
     * Get questions filtered by difficulty
     */
    fun getQuestionsByDifficulty(difficulty: Difficulty): List<Question> {
        return sampleQuestions.filter { it.difficulty == difficulty }
    }

    /**
     * Get a quiz session with specified number of questions for given difficulty
     */
    fun getQuizQuestions(difficulty: Difficulty, count: Int = 10): List<Question> {
        val questionsByDifficulty = getQuestionsByDifficulty(difficulty)
        return questionsByDifficulty.shuffled().take(count)
    }

    /**
     * Calculate score based on number of correct answers and difficulty
     */
    fun calculateScore(difficulty: Difficulty, correctAnswers: Int): Int {
        return difficulty.scoreMultiplier * correctAnswers
    }

    /**
     * Calculate percentage score
     */
    fun calculatePercentage(score: Int, totalPoints: Int): Int {
        return if (totalPoints > 0) (score * 100) / totalPoints else 0
    }

    companion object {
        /**
         * Sample questions about Tunisian Roman heritage monuments
         * Each question includes an image resource name, question text, 4 choices, and correct answer index
         */
        private val sampleQuestions = listOf(
            Question(
                id = 1,
                imageResourceName = "el_jem",
                questionText = "What is this ancient amphitheater known as?",
                choices = listOf(
                    "El Jem Amphitheater",
                    "Tunis Colosseum",
                    "Carthage Theatre",
                    "Sbeitla Arena"
                ),
                correctAnswerIndex = 0,
                difficulty = Difficulty.EASY,
                category = "Roman Heritage"
            ),
            Question(
                id = 2,
                imageResourceName = "carthage_ruins",
                questionText = "Which ancient city was a major rival to Rome?",
                choices = listOf(
                    "Alexandria",
                    "Carthage",
                    "Baghdad",
                    "Damascus"
                ),
                correctAnswerIndex = 1,
                difficulty = Difficulty.EASY,
                category = "Roman Heritage"
            ),
            Question(
                id = 3,
                imageResourceName = "dougga_ruins",
                questionText = "What is the name of this well-preserved Roman town?",
                choices = listOf(
                    "Thugga (Dougga)",
                    "Leptis Magna",
                    "Timgad",
                    "Volubilis"
                ),
                correctAnswerIndex = 0,
                difficulty = Difficulty.EASY,
                category = "Roman Heritage"
            ),
            Question(
                id = 4,
                imageResourceName = "sbeitla_forums",
                questionText = "Sbeitla is known for its well-preserved what?",
                choices = listOf(
                    "Temples",
                    "Forums",
                    "Baths",
                    "Markets"
                ),
                correctAnswerIndex = 1,
                difficulty = Difficulty.MEDIUM,
                category = "Roman Heritage"
            ),
            Question(
                id = 5,
                imageResourceName = "bulla_regia",
                questionText = "What architectural feature made Bulla Regia unique among Roman cities?",
                choices = listOf(
                    "Underground houses",
                    "Elevated structures",
                    "Floating platforms",
                    "Glass buildings"
                ),
                correctAnswerIndex = 0,
                difficulty = Difficulty.MEDIUM,
                category = "Roman Heritage"
            ),
            Question(
                id = 6,
                imageResourceName = "amphitheater_detail",
                questionText = "In which century was the El Jem Amphitheater built?",
                choices = listOf(
                    "1st century AD",
                    "2nd century AD",
                    "3rd century AD",
                    "4th century AD"
                ),
                correctAnswerIndex = 2,
                difficulty = Difficulty.HARD,
                category = "Roman Heritage"
            ),
            Question(
                id = 7,
                imageResourceName = "capital_column",
                questionText = "What artifact depicts the goddess Minerva in Tunisian museums?",
                choices = listOf(
                    "Marble statues",
                    "Mosaic tiles",
                    "Bronze coins",
                    "Stone tablets"
                ),
                correctAnswerIndex = 1,
                difficulty = Difficulty.HARD,
                category = "Roman Heritage"
            ),
            Question(
                id = 8,
                imageResourceName = "tunis_bardo",
                questionText = "The Bardo Museum houses which famous mosaic?",
                choices = listOf(
                    "Alexander the Great",
                    "Lord of the Animals",
                    "Battle of the Gods",
                    "Triumph of Dionysus"
                ),
                correctAnswerIndex = 1,
                difficulty = Difficulty.HARD,
                category = "Roman Heritage"
            ),
            Question(
                id = 9,
                imageResourceName = "roman_arch",
                questionText = "Which Roman emperor visited Carthage in the 2nd century?",
                choices = listOf(
                    "Augustus",
                    "Hadrian",
                    "Nero",
                    "Caligula"
                ),
                correctAnswerIndex = 1,
                difficulty = Difficulty.MEDIUM,
                category = "Roman Heritage"
            ),
            Question(
                id = 10,
                imageResourceName = "numidian_fortress",
                questionText = "What was the primary language spoken in Roman Tunisia?",
                choices = listOf(
                    "Greek",
                    "Punic",
                    "Latin",
                    "Berber"
                ),
                correctAnswerIndex = 2,
                difficulty = Difficulty.EASY,
                category = "Roman Heritage"
            ),
            Question(
                id = 11,
                imageResourceName = "market_remains",
                questionText = "How many UNESCO World Heritage Sites are there in Tunisia?",
                choices = listOf(
                    "2",
                    "4",
                    "6",
                    "8"
                ),
                correctAnswerIndex = 2,
                difficulty = Difficulty.HARD,
                category = "Roman Heritage"
            ),
            Question(
                id = 12,
                imageResourceName = "temple_stones",
                questionText = "Which city was known as the 'Jewel of North Africa' in Roman times?",
                choices = listOf(
                    "Carthage",
                    "Leptis Magna",
                    "Thysdrus",
                    "Kerkouane"
                ),
                correctAnswerIndex = 0,
                difficulty = Difficulty.MEDIUM,
                category = "Roman Heritage"
            )
        )
    }
}


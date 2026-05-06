package com.example.lynaadalet.data.model

/**
 * Data class representing a quiz question about Tunisian heritage
 *
 * @param id Unique identifier for the question
 * @param imageResourceName Name of the drawable resource (e.g., "el_jem")
 * @param questionText The question to display
 * @param choices List of 4 answer options
 * @param correctAnswerIndex Index (0-3) of the correct answer in choices list
 * @param difficulty The difficulty level of this question
 * @param category Category of the monument (e.g., "Roman Heritage")
 */
data class Question(
    val id: Int,
    val imageResourceName: String,
    val questionText: String,
    val choices: List<String>,
    val correctAnswerIndex: Int,
    val difficulty: Difficulty,
    val category: String = "Roman Heritage"
)


package com.example.lynaadalet.data.model

/**
 * Enum representing difficulty levels in the quiz
 * Each level has an associated score multiplier for correct answers
 */
enum class Difficulty(val displayName: String, val scoreMultiplier: Int) {
    EASY("Easy", 10),
    MEDIUM("Medium", 15),
    HARD("Hard", 25)
}


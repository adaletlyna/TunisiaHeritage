package com.example.lynaadalet.data.model

import androidx.compose.ui.graphics.Color

/**
 * Data class representing a heritage category
 */
data class Category(
    val id: String,
    val nameResId: Int,
    val description: String,
    val icon: String,
    val color: Color,
    val isAvailable: Boolean = false
)

package com.example.lynaadalet.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.lynaadalet.R
import com.example.lynaadalet.data.model.Difficulty
import com.example.lynaadalet.ui.theme.LynaAdaletTheme

/**
 * Home screen - Main menu with difficulty selection
 */
@Composable
fun HomeScreen(
    onDifficultySelected: (Difficulty) -> Unit = {}
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceEvenly
    ) {
        // Header Section
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.padding(vertical = 20.dp)
        ) {
            Text(
                text = "🏛️",
                fontSize = 64.sp,
                modifier = Modifier.padding(bottom = 16.dp)
            )
            Text(
                text = stringResource(R.string.home_title),
                fontSize = 32.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary,
                textAlign = TextAlign.Center
            )
            Text(
                text = stringResource(R.string.home_subtitle),
                fontSize = 16.sp,
                color = MaterialTheme.colorScheme.onBackground,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(top = 8.dp)
            )
        }

        // Description
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(MaterialTheme.colorScheme.surface, shape = RoundedCornerShape(12.dp))
                .padding(16.dp)
        ) {
            Text(
                text = stringResource(R.string.home_description),
                fontSize = 14.sp,
                color = MaterialTheme.colorScheme.onSurface,
                textAlign = TextAlign.Center
            )
        }

        // Difficulty Selection
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                text = stringResource(R.string.select_difficulty),
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary,
                modifier = Modifier.align(Alignment.CenterHorizontally)
            )

            DifficultyButton(
                difficulty = Difficulty.EASY,
                emoji = "🟢",
                onClick = { onDifficultySelected(Difficulty.EASY) }
            )

            DifficultyButton(
                difficulty = Difficulty.MEDIUM,
                emoji = "🟡",
                onClick = { onDifficultySelected(Difficulty.MEDIUM) }
            )

            DifficultyButton(
                difficulty = Difficulty.HARD,
                emoji = "🔴",
                onClick = { onDifficultySelected(Difficulty.HARD) }
            )
        }

        // Footer
        Text(
            text = stringResource(R.string.each_question_info),
            fontSize = 12.sp,
            color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.7f),
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(vertical = 16.dp)
        )
    }
}

@Composable
fun DifficultyButton(
    difficulty: Difficulty,
    emoji: String,
    onClick: () -> Unit
) {
    val buttonColor = when (difficulty) {
        Difficulty.EASY -> Color(0xFF27AE60)
        Difficulty.MEDIUM -> Color(0xFFF39C12)
        Difficulty.HARD -> Color(0xFFE74C3C)
    }

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                color = buttonColor,
                shape = RoundedCornerShape(12.dp)
            )
            .clickable(onClick = onClick)
            .padding(16.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = emoji,
                fontSize = 32.sp,
                modifier = Modifier.padding(bottom = 8.dp)
            )
            Text(
                text = stringResource(
                    when(difficulty) {
                        Difficulty.EASY -> R.string.easy_mode
                        Difficulty.MEDIUM -> R.string.medium_mode
                        Difficulty.HARD -> R.string.hard_mode
                    }
                ),
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )
            Text(
                text = stringResource(R.string.points_per_answer, difficulty.scoreMultiplier),
                fontSize = 12.sp,
                color = Color.White.copy(alpha = 0.8f)
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun HomeScreenPreview() {
    LynaAdaletTheme {
        HomeScreen()
    }
}

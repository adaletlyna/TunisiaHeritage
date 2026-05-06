package com.example.lynaadalet.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.lynaadalet.R
import com.example.lynaadalet.ui.theme.LynaAdaletTheme
import com.example.lynaadalet.ui.viewmodel.QuizViewModel

/**
 * Quiz screen - Displays questions with image, choices, timer, and progress
 */
@Composable
fun QuizScreen(
    viewModel: QuizViewModel,
    onQuizComplete: () -> Unit = {}
) {
    val currentQuestionIndex = viewModel.currentQuestionIndex.value
    val totalQuestions = viewModel.quizQuestions.value.size
    val timerSeconds = viewModel.timerSeconds.value
    val selectedAnswer = viewModel.selectedAnswerIndex.value
    val isAnswerSubmitted = viewModel.isAnswerSubmitted.value
    val context = LocalContext.current

    LaunchedEffect(currentQuestionIndex) {
        if (currentQuestionIndex >= totalQuestions && totalQuestions > 0) {
            onQuizComplete()
        }
    }

    val question = viewModel.getCurrentQuestion()
    if (question == null) {
        if (totalQuestions > 0 && currentQuestionIndex >= totalQuestions) {
            onQuizComplete()
        }
        return
    }

    // Resolve image resource ID from name
    val imageResId = context.resources.getIdentifier(
        question.imageResourceName,
        "drawable",
        context.packageName
    ).let { if (it == 0) R.drawable.ic_launcher_background else it }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .verticalScroll(rememberScrollState())
            .padding(12.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // Header with Progress and Timer
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(MaterialTheme.colorScheme.surface, shape = RoundedCornerShape(8.dp))
                .padding(12.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(
                    text = stringResource(R.string.question_progress, currentQuestionIndex + 1, totalQuestions),
                    fontSize = 14.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Text(
                    text = stringResource(R.string.score_label, viewModel.userScore.value),
                    fontSize = 14.sp,
                    color = MaterialTheme.colorScheme.primary,
                    fontWeight = FontWeight.Bold
                )
            }

            Box(
                modifier = Modifier
                    .background(
                        color = when {
                            timerSeconds > 5 -> Color(0xFF27AE60)
                            timerSeconds > 2 -> Color(0xFFF39C12)
                            else -> Color(0xFFE74C3C)
                        },
                        shape = RoundedCornerShape(8.dp)
                    )
                    .padding(12.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = stringResource(R.string.timer_label, timerSeconds),
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
            }
        }

        // Progress Bar
        LinearProgressIndicator(
            progress = { if (totalQuestions > 0) (currentQuestionIndex + 1).toFloat() / totalQuestions else 0f },
            modifier = Modifier
                .fillMaxWidth()
                .height(8.dp),
            color = MaterialTheme.colorScheme.primary,
            trackColor = MaterialTheme.colorScheme.surfaceVariant
        )

        // Question Image
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(250.dp)
                .clip(RoundedCornerShape(12.dp))
                .background(MaterialTheme.colorScheme.surface),
            contentAlignment = Alignment.Center
        ) {
            Image(
                painter = painterResource(id = imageResId),
                contentDescription = "Heritage Monument",
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop
            )
        }

        // Question Text
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(MaterialTheme.colorScheme.primary, shape = RoundedCornerShape(8.dp))
                .padding(12.dp)
        ) {
            Text(
                text = question.questionText,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onPrimary,
                textAlign = TextAlign.Center
            )
        }

        // Answer Choices
        Column(
            verticalArrangement = Arrangement.spacedBy(10.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            question.choices.forEachIndexed { index, choice ->
                AnswerButton(
                    text = choice,
                    isSelected = selectedAnswer == index,
                    isCorrect = when {
                        !isAnswerSubmitted -> null
                        index == question.correctAnswerIndex -> true
                        index == selectedAnswer -> false
                        else -> null
                    },
                    onClick = {
                        if (!isAnswerSubmitted) {
                            viewModel.selectAnswer(index)
                        }
                    }
                )
            }
        }

        // Submit/Next Button
        if (!isAnswerSubmitted) {
            Button(
                onClick = {
                    viewModel.submitAnswer()
                },
                enabled = selectedAnswer != null,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    disabledContainerColor = MaterialTheme.colorScheme.surfaceVariant
                ),
                shape = RoundedCornerShape(8.dp)
            ) {
                Text(
                    text = stringResource(R.string.submit_answer),
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onPrimary
                )
            }
        } else {
            Button(
                onClick = {
                    if (viewModel.isLastQuestion()) {
                        onQuizComplete()
                    } else {
                        viewModel.nextQuestion()
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp),
                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary),
                shape = RoundedCornerShape(8.dp)
            ) {
                Text(
                    text = if (viewModel.isLastQuestion()) stringResource(R.string.see_results) else stringResource(R.string.next_question),
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onPrimary
                )
            }
        }

        // Feedback
        if (isAnswerSubmitted) {
            val isCorrect = selectedAnswer == question.correctAnswerIndex
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        if (isCorrect) Color(0xFF27AE60) else Color(0xFFE74C3C),
                        shape = RoundedCornerShape(8.dp)
                    )
                    .padding(12.dp)
            ) {
                Text(
                    text = if (isCorrect) 
                        stringResource(R.string.correct_answer) 
                    else 
                        stringResource(R.string.incorrect_answer, question.choices[question.correctAnswerIndex]),
                    fontSize = 14.sp,
                    color = Color.White,
                    textAlign = TextAlign.Center,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

@Composable
fun AnswerButton(
    text: String,
    isSelected: Boolean,
    isCorrect: Boolean? = null,
    onClick: () -> Unit
) {
    val backgroundColor = when {
        isCorrect == true -> Color(0xFF27AE60)
        isCorrect == false -> Color(0xFFE74C3C)
        isSelected -> MaterialTheme.colorScheme.secondary
        else -> MaterialTheme.colorScheme.surface
    }

    val textColor = when {
        isCorrect != null || isSelected -> Color.White
        else -> MaterialTheme.colorScheme.onSurface
    }

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(backgroundColor, shape = RoundedCornerShape(8.dp))
            .clickable(
                enabled = isCorrect == null && !isSelected,
                onClick = onClick
            )
            .padding(12.dp),
        contentAlignment = Alignment.CenterStart
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = when {
                    isCorrect == true -> "✓"
                    isCorrect == false -> "✗"
                    else -> "○"
                },
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = textColor,
                modifier = Modifier.padding(end = 12.dp)
            )
            Text(
                text = text,
                fontSize = 14.sp,
                color = textColor,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun QuizScreenPreview() {
    LynaAdaletTheme {
        // Preview with a mock ViewModel
        QuizScreen(viewModel = QuizViewModel())
    }
}

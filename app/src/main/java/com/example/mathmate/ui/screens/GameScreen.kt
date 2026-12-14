package com.example.mathmate.ui.screens

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.mathmate.theme.*
import com.example.mathmate.ui.components.FeedbackPanel
import com.example.mathmate.ui.components.GradientScreen
import com.example.mathmate.ui.components.Header
import com.example.mathmate.ui.components.accent
import com.example.mathmate.viewmodel.FeedbackType
import com.example.mathmate.viewmodel.QuizUiState
import com.example.mathmate.viewmodel.Screen

@Composable
fun GameScreen(
    state: QuizUiState,
    onNavigate: (Screen) -> Unit,
    onOptionSelected: (Int) -> Unit,
    onNextQuestion: () -> Unit
) {
    val level = state.selectedLevel
    val accent = level?.accent() ?: GreenAccent
    val answered = state.feedbackType != FeedbackType.NONE
    val question = state.currentQuestion
    val progress by animateFloatAsState(
        targetValue = (state.currentQuestionIndex + if (answered) 1 else 0).toFloat() / state.totalQuestions,
        label = "progress"
    )

    GradientScreen {
        Column(modifier = Modifier.fillMaxSize().padding(horizontal = 24.dp)) {
            Header(title = level?.title ?: "", onBackClick = { onNavigate(Screen.HOME) })

            Row(
                modifier = Modifier.fillMaxWidth().padding(top = 8.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Question ${state.currentQuestionIndex + 1} of ${state.totalQuestions}",
                    style = MaterialTheme.typography.bodyLarge,
                    color = MutedText
                )
                Text(
                    text = "Score ${state.score}",
                    style = MaterialTheme.typography.titleMedium,
                    color = accent,
                    fontWeight = FontWeight.Bold
                )
            }

            LinearProgressIndicator(
                progress = { progress },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 12.dp)
                    .height(8.dp)
                    .clip(RoundedCornerShape(4.dp)),
                color = accent,
                trackColor = CardElevated
            )

            Row(
                modifier = Modifier.fillMaxWidth().height(36.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                if (state.streak >= 2) {
                    Chip(Icons.Default.LocalFireDepartment, "${state.streak} streak", OrangeAccent)
                } else {
                    Spacer(modifier = Modifier.width(1.dp))
                }
                state.timeLeft?.let { left ->
                    Chip(
                        Icons.Default.Timer,
                        "${left}s",
                        if (left <= 5) RedAccent else BlueAccent
                    )
                }
            }

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = question?.display ?: "",
                    style = MaterialTheme.typography.displayLarge.copy(fontSize = 52.sp),
                    color = White,
                    fontWeight = FontWeight.ExtraBold,
                    textAlign = TextAlign.Center
                )
            }

            val options = question?.options ?: emptyList()
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                options.chunked(2).forEach { rowOptions ->
                    Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        rowOptions.forEach { option ->
                            OptionButton(
                                text = option.toString(),
                                onClick = { onOptionSelected(option) },
                                isCorrect = answered && option == question?.correctAnswer,
                                isWrongPick = answered && option == state.selectedAnswer && option != question?.correctAnswer,
                                dimmed = answered,
                                modifier = Modifier.weight(1f)
                            )
                        }
                    }
                }
            }

            // Leave room for the feedback panel so the highlighted answers stay visible above it.
            val bottomSpace by animateDpAsState(
                targetValue = if (answered) 230.dp else 24.dp,
                label = "bottomSpace"
            )
            Spacer(modifier = Modifier.height(bottomSpace))
        }

        FeedbackPanel(
            type = state.feedbackType,
            correctAnswer = question?.correctAnswer ?: 0,
            points = level?.pointsPerCorrect ?: 0,
            streak = state.streak,
            isLastQuestion = state.currentQuestionIndex + 1 >= state.totalQuestions,
            onNextClick = onNextQuestion,
            modifier = Modifier.align(Alignment.BottomCenter)
        )
    }
}

@Composable
private fun Chip(icon: androidx.compose.ui.graphics.vector.ImageVector, text: String, color: Color) {
    Row(
        modifier = Modifier
            .clip(RoundedCornerShape(18.dp))
            .background(color.copy(alpha = 0.18f))
            .padding(horizontal = 12.dp, vertical = 6.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(icon, contentDescription = null, tint = color, modifier = Modifier.size(18.dp))
        Spacer(modifier = Modifier.width(6.dp))
        Text(text = text, color = color, style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.Bold)
    }
}

@Composable
fun OptionButton(
    text: String,
    onClick: () -> Unit,
    isCorrect: Boolean,
    isWrongPick: Boolean,
    dimmed: Boolean,
    modifier: Modifier = Modifier
) {
    val background by animateColorAsState(
        targetValue = when {
            isCorrect -> GreenAccent
            isWrongPick -> RedAccent
            else -> CardElevated
        },
        label = "optionBackground"
    )
    val shape = RoundedCornerShape(24.dp)
    Box(
        modifier = modifier
            .height(84.dp)
            .clip(shape)
            .background(background)
            .border(2.dp, if (isCorrect || isWrongPick) Color.Transparent else CardBackground, shape)
            .clickable(enabled = !dimmed, onClick = onClick),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.headlineLarge,
            fontWeight = FontWeight.ExtraBold,
            color = if (isCorrect) Background else White
        )
    }
}

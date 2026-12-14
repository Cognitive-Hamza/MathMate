package com.example.mathmate.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.mathmate.theme.*
import com.example.mathmate.viewmodel.FeedbackType

private data class FeedbackStyle(val title: String, val icon: ImageVector, val color: Color, val subtitle: String)

/** Bottom sheet style panel that slides in after an answer. Answer buttons stay visible above it. */
@Composable
fun FeedbackPanel(
    type: FeedbackType,
    correctAnswer: Int,
    points: Int,
    streak: Int,
    isLastQuestion: Boolean,
    onNextClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    AnimatedVisibility(
        visible = type != FeedbackType.NONE,
        enter = slideInVertically(initialOffsetY = { it }) + fadeIn(),
        exit = slideOutVertically(targetOffsetY = { it }) + fadeOut(),
        modifier = modifier
    ) {
        val style = when (type) {
            FeedbackType.CORRECT -> FeedbackStyle(
                "Correct!", Icons.Default.Check, GreenAccent,
                if (streak >= 2) "+$points points  •  $streak in a row!" else "+$points points"
            )
            FeedbackType.INCORRECT -> FeedbackStyle(
                "Not quite", Icons.Default.Close, RedAccent, "The answer is $correctAnswer"
            )
            else -> FeedbackStyle(
                "Time's up!", Icons.Default.Schedule, OrangeAccent, "The answer is $correctAnswer"
            )
        }

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(CardElevated, RoundedCornerShape(topStart = 32.dp, topEnd = 32.dp))
                .padding(horizontal = 24.dp, vertical = 24.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier.size(52.dp).background(style.color, CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(style.icon, contentDescription = null, tint = Background, modifier = Modifier.size(30.dp))
                }
                Spacer(modifier = Modifier.width(16.dp))
                Column {
                    Text(
                        text = style.title,
                        style = MaterialTheme.typography.headlineMedium,
                        color = style.color,
                        fontWeight = FontWeight.ExtraBold
                    )
                    Text(
                        text = style.subtitle,
                        style = MaterialTheme.typography.bodyLarge,
                        color = White
                    )
                }
            }
            PrimaryButton(
                text = if (isLastQuestion) "SEE RESULTS" else "NEXT QUESTION",
                onClick = onNextClick,
                containerColor = style.color,
                icon = Icons.AutoMirrored.Filled.ArrowForward
            )
        }
    }
}

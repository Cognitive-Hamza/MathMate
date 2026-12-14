package com.example.mathmate.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.StarBorder
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.mathmate.theme.*
import com.example.mathmate.ui.components.*
import com.example.mathmate.viewmodel.QuizUiState

@Composable
fun ResultsScreen(
    state: QuizUiState,
    onPlayAgain: () -> Unit,
    onHome: () -> Unit
) {
    val level = state.selectedLevel
    val accent = level?.accent() ?: GreenAccent
    val maxScore = level?.maxScore ?: 0
    val message = when (state.stars) {
        3 -> "Outstanding!"
        2 -> "Great job!"
        1 -> "Good effort!"
        else -> "Keep practising!"
    }

    GradientScreen {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Column(
                modifier = Modifier
                    .weight(1f)
                    .verticalScroll(rememberScrollState()),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.Bottom) {
                    for (i in 1..3) {
                        val filled = i <= state.stars
                        Icon(
                            imageVector = if (filled) Icons.Default.Star else Icons.Default.StarBorder,
                            contentDescription = null,
                            tint = if (filled) OrangeAccent else CardElevated,
                            modifier = Modifier.size(if (i == 2) 76.dp else 56.dp)
                        )
                    }
                }
                Spacer(modifier = Modifier.height(12.dp))
                Text(
                    text = message,
                    style = MaterialTheme.typography.displayLarge,
                    color = White,
                    fontWeight = FontWeight.ExtraBold
                )
                if (state.isNewBest) {
                    Spacer(modifier = Modifier.height(10.dp))
                    Row(
                        modifier = Modifier
                            .clip(RoundedCornerShape(20.dp))
                            .background(OrangeAccent.copy(alpha = 0.2f))
                            .padding(horizontal = 14.dp, vertical = 6.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(Icons.Default.EmojiEvents, null, tint = OrangeAccent, modifier = Modifier.size(20.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("New personal best!", color = OrangeAccent, fontWeight = FontWeight.Bold)
                    }
                }

                Spacer(modifier = Modifier.height(28.dp))

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(28.dp))
                        .background(CardBackground)
                        .padding(vertical = 24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text("YOUR SCORE", style = MaterialTheme.typography.labelLarge, color = MutedText)
                    Text(
                        text = "${state.score}",
                        style = MaterialTheme.typography.displayLarge.copy(fontSize = 72.sp),
                        color = accent,
                        fontWeight = FontWeight.ExtraBold
                    )
                    Text("out of $maxScore", style = MaterialTheme.typography.bodyLarge, color = MutedText)
                }

                Spacer(modifier = Modifier.height(14.dp))

                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    StatTile("${state.correctCount}/${state.totalQuestions}", "Correct", GreenAccent, Modifier.weight(1f))
                    StatTile("${state.bestStreakThisGame}", "Best streak", OrangeAccent, Modifier.weight(1f))
                    StatTile("${state.stats.bestFor(level ?: com.example.mathmate.model.GameLevel.LEVEL_0)}", "Mode best", BlueAccent, Modifier.weight(1f))
                }
            }

            Spacer(modifier = Modifier.height(16.dp))
            PrimaryButton(text = "PLAY AGAIN", icon = Icons.Default.Refresh, onClick = onPlayAgain, containerColor = accent)
            Spacer(modifier = Modifier.height(12.dp))
            SecondaryButton(text = "Home", icon = Icons.Default.Home, onClick = onHome)
        }
    }
}

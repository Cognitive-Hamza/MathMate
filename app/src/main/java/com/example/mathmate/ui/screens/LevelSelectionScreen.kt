package com.example.mathmate.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.mathmate.model.GameLevel
import com.example.mathmate.model.PlayerStats
import com.example.mathmate.theme.*
import com.example.mathmate.ui.components.*
import com.example.mathmate.viewmodel.Screen

@Composable
fun LevelSelectionScreen(
    selectedLevel: GameLevel?,
    stats: PlayerStats,
    onLevelSelected: (GameLevel) -> Unit,
    onNavigate: (Screen) -> Unit,
    onStartQuiz: () -> Unit
) {
    GradientScreen {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp)
        ) {
            Header(title = "Choose a mode", onBackClick = { onNavigate(Screen.HOME) })
            Text(
                text = "10 questions per round. Faster modes earn more points.",
                style = MaterialTheme.typography.bodyLarge,
                color = MutedText,
                modifier = Modifier.padding(top = 4.dp, bottom = 20.dp)
            )

            Column(
                modifier = Modifier
                    .weight(1f)
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                GameLevel.entries.forEach { level ->
                    LevelCard(
                        level = level,
                        isSelected = selectedLevel == level,
                        bestScore = stats.bestFor(level),
                        onClick = { onLevelSelected(level) }
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))
            PrimaryButton(
                text = "START",
                icon = Icons.Default.PlayArrow,
                enabled = selectedLevel != null,
                onClick = onStartQuiz,
                containerColor = selectedLevel?.accent() ?: GreenAccent
            )
        }
    }
}

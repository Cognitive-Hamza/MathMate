package com.example.mathmate.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.VolumeOff
import androidx.compose.material.icons.filled.VolumeUp
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.mathmate.model.PlayerStats
import com.example.mathmate.theme.*
import com.example.mathmate.ui.components.*
import com.example.mathmate.viewmodel.Screen

@Composable
fun HomeScreen(
    isSoundEnabled: Boolean,
    stats: PlayerStats,
    onToggleSound: () -> Unit,
    onNavigate: (Screen) -> Unit
) {
    GradientScreen {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.TopEnd) {
                IconButton(
                    onClick = onToggleSound,
                    modifier = Modifier.size(44.dp).background(CardElevated, CircleShape)
                ) {
                    Icon(
                        imageVector = if (isSoundEnabled) Icons.Default.VolumeUp else Icons.Default.VolumeOff,
                        contentDescription = if (isSoundEnabled) "Mute sound" else "Unmute sound",
                        tint = White
                    )
                }
            }

            Spacer(modifier = Modifier.weight(1f))

            LogoTile(size = 112)
            Spacer(modifier = Modifier.height(20.dp))
            MathMateLogo()
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "Sharpen your mental maths",
                style = MaterialTheme.typography.titleMedium,
                color = MutedText
            )

            Spacer(modifier = Modifier.weight(1f))

            if (stats.gamesPlayed > 0) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    StatTile("${stats.gamesPlayed}", "Games", BlueAccent, Modifier.weight(1f))
                    StatTile("${stats.accuracyPercent}%", "Accuracy", GreenAccent, Modifier.weight(1f))
                    StatTile("${stats.bestStreak}", "Best streak", OrangeAccent, Modifier.weight(1f))
                }
                Spacer(modifier = Modifier.height(24.dp))
            }

            PrimaryButton(
                text = "PLAY",
                icon = Icons.Default.PlayArrow,
                onClick = { onNavigate(Screen.LEVEL_SELECTION) }
            )
            Spacer(modifier = Modifier.height(12.dp))
            SecondaryButton(
                text = "How to play",
                icon = Icons.Default.Info,
                onClick = { onNavigate(Screen.INSTRUCTIONS) }
            )
            Spacer(modifier = Modifier.height(8.dp))
        }
    }
}

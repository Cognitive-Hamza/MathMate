package com.example.mathmate.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.mathmate.model.GameLevel
import com.example.mathmate.theme.*

fun GameLevel.accent(): Color = when (this) {
    GameLevel.LEVEL_0 -> GreenAccent
    GameLevel.LEVEL_1 -> PurpleAccent
    GameLevel.LEVEL_2 -> OrangeAccent
}

fun GameLevel.icon(): ImageVector = when (this) {
    GameLevel.LEVEL_0 -> Icons.Default.School
    GameLevel.LEVEL_1 -> Icons.Default.Timer
    GameLevel.LEVEL_2 -> Icons.Default.Bolt
}

@Composable
fun LevelCard(
    level: GameLevel,
    isSelected: Boolean,
    bestScore: Int,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val accent = level.accent()
    val shape = RoundedCornerShape(24.dp)

    Row(
        modifier = modifier
            .fillMaxWidth()
            .clip(shape)
            .background(if (isSelected) accent.copy(alpha = 0.16f) else CardBackground)
            .border(2.dp, if (isSelected) accent else Color.Transparent, shape)
            .clickable(onClick = onClick)
            .padding(18.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(56.dp)
                .background(accent.copy(alpha = 0.22f), CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Icon(level.icon(), contentDescription = null, tint = accent, modifier = Modifier.size(30.dp))
        }
        Spacer(modifier = Modifier.width(16.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = level.title,
                style = MaterialTheme.typography.titleLarge,
                color = White,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = level.description,
                style = MaterialTheme.typography.bodyMedium,
                color = MutedText
            )
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = "${level.pointsPerCorrect} pts per answer  •  Best $bestScore/${level.maxScore}",
                style = MaterialTheme.typography.labelLarge,
                color = accent
            )
        }
        if (isSelected) {
            Icon(Icons.Default.CheckCircle, contentDescription = "Selected", tint = accent)
        }
    }
}

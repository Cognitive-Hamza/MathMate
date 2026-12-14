package com.example.mathmate.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.Calculate
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.Star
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
import com.example.mathmate.theme.*
import com.example.mathmate.ui.components.GradientScreen
import com.example.mathmate.ui.components.Header
import com.example.mathmate.ui.components.PrimaryButton
import com.example.mathmate.viewmodel.Screen

@Composable
fun InstructionsScreen(onNavigate: (Screen) -> Unit) {
    GradientScreen {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp)
        ) {
            Header(title = "How to play", onBackClick = { onNavigate(Screen.HOME) })

            Column(
                modifier = Modifier
                    .weight(1f)
                    .verticalScroll(rememberScrollState())
                    .padding(vertical = 16.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                InfoCard(Icons.Default.Calculate, GreenAccent, "Solve 10 sums",
                    "Addition, subtraction, multiplication and division with numbers from 1 to 12. Pick the right answer from four choices.")
                InfoCard(Icons.Default.Bolt, OrangeAccent, "Beat the clock",
                    "Practice has no timer. Challenge gives you 20 seconds and Lightning only 10 seconds per question, but pays more points.")
                InfoCard(Icons.Default.LocalFireDepartment, RedAccent, "Build a streak",
                    "Answer correctly several times in a row to build a streak. Your best streak is saved.")
                InfoCard(Icons.Default.Star, BlueAccent, "Earn stars",
                    "Get 90% right for three stars, 70% for two and 40% for one. Your best score for each mode is saved on your device.")
            }

            PrimaryButton(text = "GOT IT", onClick = { onNavigate(Screen.HOME) })
        }
    }
}

@Composable
private fun InfoCard(icon: ImageVector, accent: Color, title: String, body: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(24.dp))
            .background(CardBackground)
            .padding(18.dp),
        verticalAlignment = Alignment.Top
    ) {
        Box(
            modifier = Modifier.size(48.dp).background(accent.copy(alpha = 0.2f), CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Icon(icon, contentDescription = null, tint = accent)
        }
        Spacer(modifier = Modifier.width(16.dp))
        Column {
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium,
                color = White,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(text = body, style = MaterialTheme.typography.bodyMedium, color = MutedText)
        }
    }
}

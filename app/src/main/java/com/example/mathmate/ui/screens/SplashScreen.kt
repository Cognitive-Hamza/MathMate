package com.example.mathmate.ui.screens

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.*
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.scale
import androidx.compose.ui.unit.dp
import com.example.mathmate.theme.*
import com.example.mathmate.ui.components.GradientScreen
import com.example.mathmate.ui.components.LogoTile
import com.example.mathmate.ui.components.MathMateLogo

@Composable
fun SplashScreen() {
    val progress = remember { Animatable(0f) }
    LaunchedEffect(Unit) {
        progress.animateTo(1f, tween(durationMillis = 1500, easing = FastOutSlowInEasing))
    }

    GradientScreen {
        Column(
            modifier = Modifier.align(Alignment.Center),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            LogoTile(
                size = 120,
                modifier = Modifier
                    .scale(0.7f + 0.3f * progress.value)
                    .alpha(progress.value)
            )
            Spacer(modifier = Modifier.height(24.dp))
            MathMateLogo(modifier = Modifier.alpha(progress.value))
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "Train your brain, one sum at a time",
                style = MaterialTheme.typography.bodyLarge,
                color = MutedText
            )
            Spacer(modifier = Modifier.height(40.dp))
            LinearProgressIndicator(
                progress = { progress.value },
                modifier = Modifier.width(160.dp),
                color = GreenAccent,
                trackColor = CardElevated
            )
        }
    }
}

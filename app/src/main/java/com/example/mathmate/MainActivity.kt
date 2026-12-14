package com.example.mathmate

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.enableEdgeToEdge
import androidx.activity.compose.setContent
import androidx.compose.animation.Crossfade
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.mathmate.audio.QuizSoundEffects
import com.example.mathmate.theme.MathMateTheme
import com.example.mathmate.ui.screens.*
import com.example.mathmate.viewmodel.FeedbackType
import com.example.mathmate.viewmodel.QuizViewModel
import com.example.mathmate.viewmodel.Screen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)
        setContent {
            MathMateTheme {
                val viewModel: QuizViewModel = viewModel()
                val state by viewModel.uiState.collectAsState()
                val context = LocalContext.current

                LaunchedEffect(state.feedbackType) {
                    if (state.feedbackType == FeedbackType.CORRECT && state.isSoundEnabled) {
                        QuizSoundEffects.playCorrect(context)
                    } else if ((state.feedbackType == FeedbackType.INCORRECT || state.feedbackType == FeedbackType.TIME_UP) && state.isSoundEnabled) {
                        QuizSoundEffects.playIncorrect(context)
                    }
                }

                BackHandler(enabled = state.currentScreen != Screen.SPLASH && state.currentScreen != Screen.HOME) {
                    when (state.currentScreen) {
                        Screen.LEVEL_SELECTION, Screen.INSTRUCTIONS -> viewModel.navigateTo(Screen.HOME)
                        else -> viewModel.resetQuiz()
                    }
                }

                Crossfade(targetState = state.currentScreen, label = "screen") { screen ->
                when (screen) {
                    Screen.SPLASH -> SplashScreen()
                    Screen.HOME -> HomeScreen(
                        isSoundEnabled = state.isSoundEnabled,
                        stats = state.stats,
                        onToggleSound = viewModel::toggleSound,
                        onNavigate = viewModel::navigateTo
                    )
                    Screen.LEVEL_SELECTION -> LevelSelectionScreen(
                        selectedLevel = state.selectedLevel,
                        stats = state.stats,
                        onLevelSelected = viewModel::selectLevel,
                        onNavigate = viewModel::navigateTo,
                        onStartQuiz = viewModel::startQuiz
                    )
                    Screen.INSTRUCTIONS -> InstructionsScreen(
                        onNavigate = viewModel::navigateTo
                    )
                    Screen.GAME -> GameScreen(
                        state = state,
                        onNavigate = viewModel::navigateTo,
                        onOptionSelected = viewModel::onOptionSelected,
                        onNextQuestion = viewModel::nextQuestion
                    )
                    Screen.RESULTS -> ResultsScreen(
                        state = state,
                        onPlayAgain = viewModel::startQuiz,
                        onHome = viewModel::resetQuiz
                    )
                }
                }
            }
        }
    }
}

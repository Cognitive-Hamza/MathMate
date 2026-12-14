package com.example.mathmate.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.mathmate.data.GameStore
import com.example.mathmate.model.GameLevel
import com.example.mathmate.model.PlayerStats
import com.example.mathmate.model.Question
import com.example.mathmate.model.QuestionGenerator
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

enum class Screen {
    SPLASH, HOME, LEVEL_SELECTION, INSTRUCTIONS, GAME, RESULTS
}

enum class FeedbackType {
    NONE, CORRECT, INCORRECT, TIME_UP
}

data class QuizUiState(
    val currentScreen: Screen = Screen.SPLASH,
    val selectedLevel: GameLevel? = GameLevel.LEVEL_0,
    val questions: List<Question> = emptyList(),
    val currentQuestionIndex: Int = 0,
    val score: Int = 0,
    val correctCount: Int = 0,
    val streak: Int = 0,
    val bestStreakThisGame: Int = 0,
    val selectedAnswer: Int? = null,
    val timeLeft: Int? = null,
    val feedbackType: FeedbackType = FeedbackType.NONE,
    val isSoundEnabled: Boolean = true,
    val stats: PlayerStats = PlayerStats(),
    val isNewBest: Boolean = false
) {
    val currentQuestion: Question? get() = questions.getOrNull(currentQuestionIndex)
    val totalQuestions: Int = QUESTIONS_PER_GAME

    /** 0..3 stars based on accuracy of the finished game. */
    val stars: Int
        get() {
            val percent = correctCount * 100 / totalQuestions
            return when {
                percent >= 90 -> 3
                percent >= 70 -> 2
                percent >= 40 -> 1
                else -> 0
            }
        }

    companion object {
        const val QUESTIONS_PER_GAME = 10
    }
}

class QuizViewModel(application: Application) : AndroidViewModel(application) {
    private val store = GameStore(application)
    private val _uiState = MutableStateFlow(
        QuizUiState(isSoundEnabled = store.isSoundEnabled, stats = store.loadStats())
    )
    val uiState: StateFlow<QuizUiState> = _uiState.asStateFlow()

    private var timerJob: Job? = null

    init {
        viewModelScope.launch {
            delay(1800) // Splash screen delay
            _uiState.update { it.copy(currentScreen = Screen.HOME) }
        }
    }

    fun navigateTo(screen: Screen) {
        if (screen != Screen.GAME) stopTimer()
        _uiState.update { it.copy(currentScreen = screen) }
    }

    fun toggleSound() {
        val enabled = !_uiState.value.isSoundEnabled
        store.isSoundEnabled = enabled
        _uiState.update { it.copy(isSoundEnabled = enabled) }
    }

    fun selectLevel(level: GameLevel) {
        _uiState.update { it.copy(selectedLevel = level) }
    }

    fun startQuiz() {
        val level = _uiState.value.selectedLevel ?: GameLevel.LEVEL_0
        _uiState.update {
            it.copy(
                currentScreen = Screen.GAME,
                selectedLevel = level,
                questions = QuestionGenerator.generateQuiz(QuizUiState.QUESTIONS_PER_GAME),
                currentQuestionIndex = 0,
                score = 0,
                correctCount = 0,
                streak = 0,
                bestStreakThisGame = 0,
                selectedAnswer = null,
                isNewBest = false,
                feedbackType = FeedbackType.NONE
            )
        }
        resetTimer()
    }

    fun onOptionSelected(answer: Int) {
        val state = _uiState.value
        if (state.feedbackType != FeedbackType.NONE) return

        stopTimer()
        val isCorrect = answer == state.currentQuestion?.correctAnswer
        handleAnswer(isCorrect, if (isCorrect) FeedbackType.CORRECT else FeedbackType.INCORRECT, answer)
    }

    private fun handleAnswer(isCorrect: Boolean, type: FeedbackType, answer: Int?) {
        _uiState.update { state ->
            val newStreak = if (isCorrect) state.streak + 1 else 0
            state.copy(
                score = if (isCorrect) state.score + (state.selectedLevel?.pointsPerCorrect ?: 0) else state.score,
                correctCount = if (isCorrect) state.correctCount + 1 else state.correctCount,
                streak = newStreak,
                bestStreakThisGame = maxOf(state.bestStreakThisGame, newStreak),
                selectedAnswer = answer,
                feedbackType = type
            )
        }
    }

    fun nextQuestion() {
        val state = _uiState.value
        if (state.currentQuestionIndex + 1 < state.totalQuestions) {
            _uiState.update {
                it.copy(
                    currentQuestionIndex = it.currentQuestionIndex + 1,
                    selectedAnswer = null,
                    feedbackType = FeedbackType.NONE
                )
            }
            resetTimer()
        } else {
            finishGame()
        }
    }

    private fun finishGame() {
        val state = _uiState.value
        val level = state.selectedLevel ?: GameLevel.LEVEL_0
        val oldStats = state.stats
        val isNewBest = state.score > oldStats.bestFor(level)
        val newStats = oldStats.copy(
            bestScores = oldStats.bestScores + (level to maxOf(state.score, oldStats.bestFor(level))),
            gamesPlayed = oldStats.gamesPlayed + 1,
            totalCorrect = oldStats.totalCorrect + state.correctCount,
            totalAnswered = oldStats.totalAnswered + state.totalQuestions,
            bestStreak = maxOf(oldStats.bestStreak, state.bestStreakThisGame)
        )
        store.saveStats(newStats)
        _uiState.update { it.copy(currentScreen = Screen.RESULTS, stats = newStats, isNewBest = isNewBest) }
    }

    private fun resetTimer() {
        stopTimer()
        val limit = _uiState.value.selectedLevel?.timeLimitSeconds
        if (limit != null) {
            _uiState.update { it.copy(timeLeft = limit) }
            timerJob = viewModelScope.launch {
                while ((_uiState.value.timeLeft ?: 0) > 0) {
                    delay(1000)
                    _uiState.update { it.copy(timeLeft = (it.timeLeft ?: 0) - 1) }
                }
                onTimeUp()
            }
        } else {
            _uiState.update { it.copy(timeLeft = null) }
        }
    }

    private fun onTimeUp() {
        if (_uiState.value.feedbackType == FeedbackType.NONE) {
            handleAnswer(false, FeedbackType.TIME_UP, null)
        }
    }

    private fun stopTimer() {
        timerJob?.cancel()
        timerJob = null
    }

    fun resetQuiz() {
        stopTimer()
        _uiState.update { it.copy(currentScreen = Screen.HOME) }
    }
}

package com.example.mathmate.model

/** Progress that survives app restarts. */
data class PlayerStats(
    val bestScores: Map<GameLevel, Int> = emptyMap(),
    val gamesPlayed: Int = 0,
    val totalCorrect: Int = 0,
    val totalAnswered: Int = 0,
    val bestStreak: Int = 0
) {
    val accuracyPercent: Int
        get() = if (totalAnswered == 0) 0 else (totalCorrect * 100) / totalAnswered

    fun bestFor(level: GameLevel): Int = bestScores[level] ?: 0
}

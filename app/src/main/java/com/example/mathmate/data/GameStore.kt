package com.example.mathmate.data

import android.content.Context
import com.example.mathmate.model.GameLevel
import com.example.mathmate.model.PlayerStats

class GameStore(context: Context) {
    private val prefs = context.applicationContext
        .getSharedPreferences("mathmate_progress", Context.MODE_PRIVATE)

    var isSoundEnabled: Boolean
        get() = prefs.getBoolean(KEY_SOUND, true)
        set(value) = prefs.edit().putBoolean(KEY_SOUND, value).apply()

    fun loadStats(): PlayerStats = PlayerStats(
        bestScores = GameLevel.entries.associateWith { prefs.getInt("best_${it.name}", 0) },
        gamesPlayed = prefs.getInt("games_played", 0),
        totalCorrect = prefs.getInt("total_correct", 0),
        totalAnswered = prefs.getInt("total_answered", 0),
        bestStreak = prefs.getInt("best_streak", 0)
    )

    fun saveStats(stats: PlayerStats) {
        prefs.edit().apply {
            stats.bestScores.forEach { (level, score) -> putInt("best_${level.name}", score) }
            putInt("games_played", stats.gamesPlayed)
            putInt("total_correct", stats.totalCorrect)
            putInt("total_answered", stats.totalAnswered)
            putInt("best_streak", stats.bestStreak)
        }.apply()
    }

    private companion object {
        const val KEY_SOUND = "sound_enabled"
    }
}

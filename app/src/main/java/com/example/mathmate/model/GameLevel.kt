package com.example.mathmate.model

enum class GameLevel(
    val title: String,
    val description: String,
    val timeLimitSeconds: Int?,
    val pointsPerCorrect: Int
) {
    LEVEL_0(
        title = "Practice",
        description = "No timer, learn at your pace",
        timeLimitSeconds = null,
        pointsPerCorrect = 10
    ),
    LEVEL_1(
        title = "Challenge",
        description = "20 seconds per question",
        timeLimitSeconds = 20,
        pointsPerCorrect = 20
    ),
    LEVEL_2(
        title = "Lightning",
        description = "10 seconds per question",
        timeLimitSeconds = 10,
        pointsPerCorrect = 30
    );

    val maxScore: Int = 10 * pointsPerCorrect
}

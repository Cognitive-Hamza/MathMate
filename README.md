# MathMate

A colourful mental-maths trainer for Android. Solve 10 quick sums per round, build streaks, earn stars and beat your personal best.

## Screenshots

<table>
  <tr>
    <td align="center"><img src="screenshots/02_home.png" width="230" alt="Home" /><br /><sub>Home</sub></td>
    <td align="center"><img src="screenshots/03_modes.png" width="230" alt="Choose a mode" /><br /><sub>Choose a mode</sub></td>
    <td align="center"><img src="screenshots/04_game.png" width="230" alt="Question" /><br /><sub>Question with timer</sub></td>
  </tr>
  <tr>
    <td align="center"><img src="screenshots/05_correct.png" width="230" alt="Correct answer" /><br /><sub>Correct answer</sub></td>
    <td align="center"><img src="screenshots/06_streak.png" width="230" alt="Streak" /><br /><sub>Streak chip</sub></td>
    <td align="center"><img src="screenshots/07_wrong.png" width="230" alt="Wrong answer" /><br /><sub>Wrong answer</sub></td>
  </tr>
  <tr>
    <td align="center"><img src="screenshots/08_results.png" width="230" alt="Results" /><br /><sub>Results and stars</sub></td>
    <td align="center"><img src="screenshots/09_home_stats.png" width="230" alt="Home with stats" /><br /><sub>Saved stats</sub></td>
    <td align="center"><img src="screenshots/10_how_to_play.png" width="230" alt="How to play" /><br /><sub>How to play</sub></td>
  </tr>
</table>

## Features
- **Three modes**: Practice (no timer), Challenge (20 s per question) and Lightning (10 s per question). Faster modes pay more points.
- **Four operations**: addition, subtraction, multiplication and division, with numbers from 1 to 12 and whole-number answers only.
- **Instant feedback**: the correct answer lights up green, a wrong pick turns red, plus sound effects.
- **Streaks and stars**: build a streak of correct answers and earn up to three stars per round.
- **Saved progress**: best score per mode, games played, accuracy and best streak are stored on the device. The sound setting is remembered too.
- **Polished UI**: edge-to-edge dark theme, gradient backgrounds, animated splash and transitions, back-button support.

## Tech
Kotlin, Jetpack Compose (Material 3), MVVM with `AndroidViewModel` and `StateFlow`, SharedPreferences for storage. No network, no accounts, no ads.

## Run it
1. Open this folder in **Android Studio** (a recent version with AGP 9 support).
2. Let Gradle sync.
3. Run on an emulator or a device with Android 8.0 (API 26) or newer.

## Project layout
```
app/src/main/java/com/example/mathmate
  data/        GameStore (saved progress)
  model/       GameLevel, Question, QuestionGenerator, PlayerStats
  viewmodel/   QuizViewModel (game state, timer, scoring)
  audio/       Generated sound effects
  theme/       Colours, typography, Material theme
  ui/          Screens (splash, home, modes, how to play, game, results) and shared components
```

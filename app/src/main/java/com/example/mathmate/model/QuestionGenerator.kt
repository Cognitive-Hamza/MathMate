package com.example.mathmate.model

import kotlin.random.Random

object QuestionGenerator {
    fun generateQuiz(count: Int = 10): List<Question> {
        return List(count) { generateQuestion() }
    }

    private fun generateQuestion(): Question {
        val ops = Operation.entries
        val op = ops[Random.nextInt(ops.size)]
        val left = Random.nextInt(1, 13)
        val right = Random.nextInt(1, 13)

        val correctAnswer = when (op) {
            Operation.ADDITION -> left + right
            Operation.SUBTRACTION -> {
                val max = maxOf(left, right)
                val min = minOf(left, right)
                max - min
            }
            Operation.MULTIPLICATION -> left * right
            Operation.DIVISION -> {
                right
            }
        }

        val l = when (op) {
            Operation.SUBTRACTION -> maxOf(left, right)
            Operation.DIVISION -> left * right
            else -> left
        }
        val r = when (op) {
            Operation.SUBTRACTION -> minOf(left, right)
            Operation.DIVISION -> left
            else -> right
        }

        return Question(l, r, op, correctAnswer, generateOptions(correctAnswer))
    }

    private fun generateOptions(correctAnswer: Int): List<Int> {
        val options = mutableSetOf(correctAnswer)
        while (options.size < 4) {
            val distractor = if (correctAnswer <= 10) {
                Random.nextInt(0, 21)
            } else {
                val range = (correctAnswer * 0.5).toInt()..(correctAnswer * 1.5).toInt()
                Random.nextInt(range.first.coerceAtLeast(1), range.last + 5)
            }
            options.add(distractor)
        }
        return options.toList().shuffled()
    }
}

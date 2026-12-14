package com.example.mathmate.model

enum class Operation(val symbol: String) {
    ADDITION("+"),
    SUBTRACTION("−"),
    MULTIPLICATION("×"),
    DIVISION("÷")
}

data class Question(
    val left: Int,
    val right: Int,
    val operation: Operation,
    val correctAnswer: Int,
    val options: List<Int>
) {
    val display: String = "$left ${operation.symbol} $right = ?"
}

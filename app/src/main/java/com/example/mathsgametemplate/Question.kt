package com.example.mathsgametemplate

enum class Operator() {
    MULTIPLY, SUBTRACT, DIVIDE, ADD
}

class Question(var left: Int, var right: Int, var answer: Int, var operator: Operator) {
    companion object {
        fun create(operator: Operator): Question {
            // Create 2 random numbers, between 0 and 12
            var left = (0..12).random()
            var right = (0..12).random()
            var answer = 0

            when (operator) {
                Operator.MULTIPLY -> answer = left * right
                Operator.ADD -> answer = left + right
                Operator.SUBTRACT -> {
                    // Put the bigger number first so the answer is never negative
                    if (right > left) {
                        val temp = left
                        left = right
                        right = temp
                    }
                    answer = left - right
                }
                Operator.DIVIDE -> {
                    // Work backwards from the answer so the division is always exact.
                    // The divisor is never 0, which avoids a divide-by-zero crash.
                    right = (1..12).random()
                    answer = (0..12).random()
                    left = right * answer
                }
            }

            return Question(left, right, answer, operator)
        }
    }

    // Get string representation for user display
    override fun toString(): String {
        return "${this.left} ${this.getOperatorStr()} ${this.right}"
    }

    // Get the chosen operator, as a string
    fun getOperatorStr(): String {
        when (this.operator) {
            Operator.MULTIPLY -> return "*"
            Operator.SUBTRACT -> return "-"
            Operator.ADD -> return "+"
            Operator.DIVIDE -> return "/"
        }
    }
}
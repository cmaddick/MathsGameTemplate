package com.example.mathsgametemplate

enum class Operator() {
    MULTIPLY, SUBTRACT, DIVIDE, ADD
}

class Question(var left: Int, var right: Int, var answer: Int, var operator: Operator) {
    companion object {
        fun create(operator: Operator): Question {
            // Create 2 random numbers, between 1 and 12
            var left = (0..12).random()
            var right = (0..12).random()
            var answer = 0

            when (operator) {
                Operator.MULTIPLY -> answer = left * right
                Operator.ADD -> answer = left + right
                Operator.SUBTRACT -> answer = left - right
                Operator.DIVIDE -> answer = left / right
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
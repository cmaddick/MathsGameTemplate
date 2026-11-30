package com.example.mathsgametemplate

object Score {
    // Count how many answers are correct - 1 point per correct answer.
    // Blank or non-number answers count as wrong instead of crashing.
    fun countCorrect(questions: List<Question>, answers: List<String>): Int {
        var score = 0
        for (i in questions.indices) {
            val answer = answers.getOrNull(i)?.trim()?.toIntOrNull()
            if (answer == questions[i].answer) {
                score++
            }
        }
        return score
    }

    // A score is good if it is 50% or more of the total
    fun isGood(score: Int, total: Int): Boolean {
        return score * 2 >= total
    }
}

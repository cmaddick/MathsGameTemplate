package com.example.mathsgametemplate

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class ScoreTest {
    private val questions = listOf(
        Question(2, 3, 5, Operator.ADD),
        Question(8, 2, 4, Operator.DIVIDE),
        Question(3, 4, 12, Operator.MULTIPLY),
        Question(9, 4, 5, Operator.SUBTRACT),
    )

    @Test
    fun allCorrectScoresFull() {
        assertEquals(4, Score.countCorrect(questions, listOf("5", "4", "12", "5")))
    }

    @Test
    fun onePointPerCorrectAnswer() {
        assertEquals(2, Score.countCorrect(questions, listOf("5", "0", "12", "1")))
    }

    @Test
    fun blankAndInvalidAnswersCountAsWrong() {
        assertEquals(1, Score.countCorrect(questions, listOf("", "abc", " 12 ", "-")))
    }

    @Test
    fun fiftyPercentOrMoreIsGood() {
        assertTrue(Score.isGood(2, 4))
        assertTrue(Score.isGood(4, 4))
        assertFalse(Score.isGood(1, 4))
        assertFalse(Score.isGood(0, 4))
    }
}

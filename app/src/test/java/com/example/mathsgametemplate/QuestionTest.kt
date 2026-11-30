package com.example.mathsgametemplate

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class QuestionTest {
    private val repeats = 5000

    @Test
    fun answersAreNeverNegative() {
        for (operator in Operator.entries) {
            repeat(repeats) {
                val q = Question.create(operator)
                assertTrue("Negative answer for $q", q.answer >= 0)
            }
        }
    }

    @Test
    fun questionNumbersAreBetween0And12() {
        for (operator in Operator.entries) {
            repeat(repeats) {
                val q = Question.create(operator)
                assertTrue("Left out of range: $q", q.left in 0..12)
                assertTrue("Right out of range: $q", q.right in 0..12)
            }
        }
    }

    @Test
    fun subtractAnswerIsCorrect() {
        repeat(repeats) {
            val q = Question.create(Operator.SUBTRACT)
            assertEquals(q.left - q.right, q.answer)
        }
    }

    @Test
    fun divideIsExactAndNeverByZero() {
        repeat(repeats) {
            val q = Question.create(Operator.DIVIDE)
            assertNotEquals("Divide by zero: $q", 0, q.right)
            assertEquals("Not exact: $q", 0, q.left % q.right)
            assertEquals(q.left / q.right, q.answer)
        }
    }
}

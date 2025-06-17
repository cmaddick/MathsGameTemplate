package com.example.mathsgametemplate

import android.os.Bundle
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class QuestionsActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_questions)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Find UI elements
        // Question Labels
        val q1_text = findViewById<TextView>(R.id.txtQuestion1)
        val q2_text = findViewById<TextView>(R.id.txtQuestion2)
        val q3_text = findViewById<TextView>(R.id.txtQuestion3)
        val q4_text = findViewById<TextView>(R.id.txtQuestion4)

        // Answer boxes
        val q1_answer = findViewById<EditText>(R.id.txtAnswerQ1)
        val q2_answer = findViewById<EditText>(R.id.txtAnswerQ2)
        val q3_answer = findViewById<EditText>(R.id.txtAnswerQ3)
        val q4_answer = findViewById<EditText>(R.id.txtAnswerQ4)

        // Timer box
        val timer_text = findViewById<TextView>(R.id.txtTimer)

        // Generate questions
        val question_list: List<Question> = listOf(Question.create(Operator.ADD), Question.create(Operator.DIVIDE),
            Question.create(Operator.MULTIPLY), Question.create(Operator.SUBTRACT))

        // Set question text
        q1_text.setText(question_list[0].toString())
        q2_text.setText(question_list[1].toString())
        q3_text.setText(question_list[2].toString())
        q4_text.setText(question_list[3].toString())

        // TODO: For the list of questions, check if the answers are correct, and show as success
        // popup if successful

        // TODO: Implement a timer for level 2 and 3, with different time limits
        // The current level is stored in intent.getIntExtra("level")

        // Check to see if wer are on level 2 or 3
        if (intent.getIntExtra("level", 1) == 2 || intent.getIntExtra("level", 1) == 3) {
            // TODO: Enable the timer - your timer code goes here
        }

    }
}
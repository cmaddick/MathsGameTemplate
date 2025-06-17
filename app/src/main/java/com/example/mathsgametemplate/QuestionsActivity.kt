package com.example.mathsgametemplate

import android.content.Intent
import android.os.Bundle
import android.os.CountDownTimer
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.mathsgametemplate.MenuActivity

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

        // Submit
        val submit_button = findViewById<Button>(R.id.btnSubmit)

        // Set question text
        q1_text.setText(question_list[0].toString())
        q2_text.setText(question_list[1].toString())
        q3_text.setText(question_list[2].toString())
        q4_text.setText(question_list[3].toString())

        // TODO: For the list of questions, check if the answers are correct, and show as success
        // popup if successful

        submit_button.setOnClickListener {
            if (q1_answer.text.toString().toInt() == question_list[0].answer &&
                q2_answer.text.toString().toInt() == question_list[1].answer &&
                q3_answer.text.toString().toInt() == question_list[2].answer &&
                q4_answer.text.toString().toInt() == question_list[3].answer) {

                val intent = Intent(this@QuestionsActivity, MenuActivity::class.java)
                startActivity(intent)
            }
        }


        // TODO: Implement a timer for level 2 and 3, with different time limits
        // The current level is stored in intent.getIntExtra("level")

        var level = intent.getIntExtra("level", 1)

        // Check to see if wer are on level 2 or 3
        if (level == 2 || level == 3) {
            // TODO: Enable the timer - your timer code goes here
            timer_text.visibility = View.VISIBLE

            var time_limit = 30000L

            // Timer length depends on the level
            if (level == 2){
                time_limit = 20000L
            } else {
                time_limit = 10000L
            }

            val timer = object: CountDownTimer(time_limit, 1000){
                override fun onTick(millisUntilFinished: Long) {
                    timer_text.setText("Seconds remaining: " + millisUntilFinished / 1000)

                    if (millisUntilFinished < 20000L) {
                        timer_text.setTextColor(getColor(R.color.level3_color))
                    }
                }

                override fun onFinish() {
                    timer_text.setText("You ran out of time!")
                    val intent = Intent(this@QuestionsActivity, MenuActivity::class.java)
                    startActivity(intent)
                }
            }

            timer.start()
        }

    }
}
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
    // The timer (only used on levels 2 and 3), kept so it can be cancelled
    private var timer: CountDownTimer? = null

    // Stops the quiz being finished twice (e.g. submit pressed as the timer runs out)
    private var finished = false

    // Mark the answers and show the results page
    private fun finishQuiz(question_list: List<Question>, answer_boxes: List<EditText>) {
        if (finished) return
        finished = true
        timer?.cancel()

        val answers = answer_boxes.map { it.text.toString() }
        val score = Score.countCorrect(question_list, answers)

        val intent = Intent(this@QuestionsActivity, ResultsActivity::class.java)
        intent.putExtra("score", score)
        intent.putExtra("total", question_list.size)
        startActivity(intent)
        finish()
    }

    override fun onDestroy() {
        timer?.cancel()
        super.onDestroy()
    }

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

        val answer_boxes = listOf(q1_answer, q2_answer, q3_answer, q4_answer)

        // Score the answers (1 point each) and go to the results page
        submit_button.setOnClickListener {
            finishQuiz(question_list, answer_boxes)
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

            timer = object: CountDownTimer(time_limit, 1000){
                override fun onTick(millisUntilFinished: Long) {
                    timer_text.setText("Seconds remaining: " + millisUntilFinished / 1000)

                    if (millisUntilFinished < 20000L) {
                        timer_text.setTextColor(getColor(R.color.level3_color))
                    }
                }

                override fun onFinish() {
                    timer_text.setText("You ran out of time!")
                    // Score whatever has been answered so far
                    finishQuiz(question_list, answer_boxes)
                }
            }

            timer?.start()
        }

    }
}
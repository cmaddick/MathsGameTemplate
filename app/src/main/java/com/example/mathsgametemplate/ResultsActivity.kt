package com.example.mathsgametemplate

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class ResultsActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_results)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Find UI elements
        val score_text = findViewById<TextView>(R.id.txtScore)
        val verdict_text = findViewById<TextView>(R.id.txtVerdict)
        val menu_button = findViewById<Button>(R.id.btnMenu)

        // Get the score sent from QuestionsActivity
        val score = intent.getIntExtra("score", 0)
        val total = intent.getIntExtra("total", 0)

        score_text.text = getString(R.string.score_text, score, total)

        // Good if 50% or more, otherwise bad
        if (Score.isGood(score, total)) {
            verdict_text.text = getString(R.string.result_good)
            verdict_text.setTextColor(getColor(R.color.level1_color))
        } else {
            verdict_text.text = getString(R.string.result_bad)
            verdict_text.setTextColor(getColor(R.color.level3_color))
        }

        // Go back to the level menu
        menu_button.setOnClickListener {
            val intent = Intent(this@ResultsActivity, MenuActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
            startActivity(intent)
            finish()
        }
    }
}

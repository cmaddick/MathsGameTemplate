package com.example.mathsgametemplate

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MenuActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_menu)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Get level buttons
        val level1_button = findViewById<Button>(R.id.btnLevel1)
        val level2_button = findViewById<Button>(R.id.btnLevel2)
        val level3_button = findViewById<Button>(R.id.btnLevel3)

        // Set button on click listeners
        level1_button.setOnClickListener() {
            val intent = Intent(this@MenuActivity, QuestionsActivity::class.java)
            intent.putExtra("level", 1)
            startActivity(intent)
        }

        level2_button.setOnClickListener() {
            val intent = Intent(this@MenuActivity, QuestionsActivity::class.java)
            intent.putExtra("level", 2)
            startActivity(intent)
        }

        level3_button.setOnClickListener() {
            val intent = Intent(this@MenuActivity, QuestionsActivity::class.java)
            intent.putExtra("level", 3)
            startActivity(intent)
        }
    }
}
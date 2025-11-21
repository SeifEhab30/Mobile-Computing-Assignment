package com.example.mobile

import Fcard
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.launch


class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    private fun saveToDatabase() {

        val Question = findViewById<EditText>(R.id.firsttext)
        val Answer = findViewById<EditText>(R.id.secondtext)
        val Category = findViewById<EditText>(R.id.thirdtext)

        val question = Question.text.toString()
        val answer = Answer.text.toString()
        val category = Category.text.toString()

        if (question.isNotEmpty() && answer.isNotEmpty() && category.isNotEmpty()) {

            lifecycleScope.launch {

                val newCard = Fcard(
                    question = question,
                    answer = answer,
                    category = category
                )

                FcardDatabase.getInstance(this@MainActivity).fcardDao().insertQuiz(newCard)

                Toast.makeText(this@MainActivity, "Saved Successfully!", Toast.LENGTH_SHORT).show()

                Question.text.clear()
                Answer.text.clear()
                Category.text.clear()
            }

        } else {
            Toast.makeText(this, "Please fill in all fields", Toast.LENGTH_SHORT).show()
        }
    }
}
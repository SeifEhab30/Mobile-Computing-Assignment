package com.example.mobile

import android.os.Bundle
import android.view.View
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.Spinner
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.launch

class MainActivity2 : AppCompatActivity() {

    private var currentAnswer: String = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main2)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        setupSpinner()

        val ShowQuestion = findViewById<Button>(R.id.Flash2)
        ShowQuestion.setOnClickListener {
            runRandomFcard()
        }

        val ShowAnswer = findViewById<Button>(R.id.Quiz2)
        ShowAnswer.setOnClickListener {
            loadAnswer()
        }
    }

    private fun setupSpinner() {
        val spinner = findViewById<Spinner>(R.id.spinner)
        val db = FcardDatabase.getInstance(this)

        lifecycleScope.launch {
            // Calling your specific DAO method: loadcateg()
            val categories = db.fcardDao().Loadcateg()

            if (categories.isNotEmpty()) {
                val adapter = ArrayAdapter(
                    this@MainActivity2,
                    android.R.layout.simple_spinner_dropdown_item,
                    categories
                )
                spinner.adapter = adapter
            } else {
                Toast.makeText(this@MainActivity2, "No categories found. Add cards first!", Toast.LENGTH_LONG).show()
            }
        }
    }

    private fun runRandomFcard() {
        val spinner = findViewById<Spinner>(R.id.spinner)
        val question = findViewById<TextView>(R.id.firsttextview)
        val answer = findViewById<TextView>(R.id.secondtextview)
        val selectedCategory = spinner.selectedItem?.toString()

        if (selectedCategory != null) {
            lifecycleScope.launch {
                val fcard = FcardDatabase.getInstance(this@MainActivity2)
                    .fcardDao()
                    .randomFcard(selectedCategory)

                if (fcard != null) {
                    question.text = fcard.question

                    currentAnswer = fcard.answer

                    answer.text = ""
                    answer.visibility = View.INVISIBLE
                } else {
                    Toast.makeText(this@MainActivity2, "No questions in this category", Toast.LENGTH_SHORT).show()
                }
            }
        } else {
            Toast.makeText(this, "Please select a category first", Toast.LENGTH_SHORT).show()
        }
    }

    private fun loadAnswer() {
        val tvAnswer = findViewById<TextView>(R.id.secondtextview)

        if (currentAnswer.isNotEmpty()) {
            tvAnswer.text = currentAnswer
            tvAnswer.visibility = View.VISIBLE
        } else {
            Toast.makeText(this, "Please show a question first", Toast.LENGTH_SHORT).show()
        }
    }
}
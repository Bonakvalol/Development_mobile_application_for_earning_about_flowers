package com.example.floral_charm

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class TestResultsActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_test_results)

        val score = intent.getIntExtra("SCORE", 0)
        val totalQuestions = intent.getIntExtra("TOTAL_QUESTIONS", 0)

        val scoreText = findViewById<TextView>(R.id.scoreText)
        val resultMessage = findViewById<TextView>(R.id.resultMessage)
        val restartButton = findViewById<Button>(R.id.restartButton)
        val mainMenuButton = findViewById<Button>(R.id.mainMenuButton)

        scoreText.text = "Ваш результат: $score/$totalQuestions"

        val percentage = (score.toDouble() / totalQuestions.toDouble()) * 100
        resultMessage.text = when {
            percentage >= 80 -> "Отличный результат! Вы настоящий эксперт!"
            percentage >= 60 -> "Хороший результат! Продолжайте в том же духе!"
            percentage >= 40 -> "Неплохо, но есть куда расти!"
            else -> "Попробуйте еще раз, у вас обязательно получится!"
        }

        restartButton.setOnClickListener {
            // Перезапуск теста с теми же параметрами
            val previousIntent = intent
            val newIntent = Intent(this, FlowerTestActivity::class.java).apply {
                putExtra("FLOWER_TYPE_ID", previousIntent.getIntExtra("FLOWER_TYPE_ID", -1))
                putExtra("CATEGORY_ID", previousIntent.getIntExtra("CATEGORY_ID", -1))
            }
            startActivity(newIntent)
            finish()
        }

        mainMenuButton.setOnClickListener {
            startActivity(Intent(this, MainActivity::class.java))
            finish()
        }
    }
}
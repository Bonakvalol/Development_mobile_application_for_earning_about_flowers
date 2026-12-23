package com.example.floral_charm

import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.LinearLayout
import android.widget.ProgressBar
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.setPadding

class FlowerTestActivity : AppCompatActivity() {

    private lateinit var dbHelper: TestDatabaseHelper
    private lateinit var questions: List<TestQuestion>
    private var currentQuestionIndex = 0
    private var score = 0
    private var selectedAnswerIndex = -1

    private lateinit var progressBar: ProgressBar
    private lateinit var progressText: TextView
    private lateinit var questionText: TextView
    private lateinit var optionsContainer: LinearLayout
    private lateinit var nextButton: Button
    private lateinit var explanationText: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_flower_test)

        dbHelper = TestDatabaseHelper(this)
        initViews()
        loadQuestions()
        showQuestion()
    }

    private fun initViews() {
        progressBar = findViewById(R.id.progressBar)
        progressText = findViewById(R.id.progressText)
        questionText = findViewById(R.id.questionText)
        optionsContainer = findViewById(R.id.optionsContainer)
        nextButton = findViewById(R.id.nextButton)
        explanationText = findViewById(R.id.explanationText)

        nextButton.setOnClickListener {
            if (currentQuestionIndex < questions.size - 1) {
                currentQuestionIndex++
                showQuestion()
            } else {
                showResults()
            }
        }
    }

    private fun loadQuestions() {
        val flowerTypeId = intent.getIntExtra("FLOWER_TYPE_ID", -1)
        val categoryId = intent.getIntExtra("CATEGORY_ID", -1)

        questions = when {
            categoryId != -1 -> {
                val categoryQuestions = dbHelper.getQuestionsByCategory(categoryId)
                if (categoryQuestions.isEmpty()) {
                    // Если нет вопросов для категории, берем вопросы для типа цветов
                    dbHelper.getQuestionsByFlowerType(flowerTypeId)
                } else {
                    categoryQuestions
                }
            }
            flowerTypeId != -1 -> dbHelper.getQuestionsByFlowerType(flowerTypeId)
            else -> dbHelper.getAllQuestions()
        }.shuffled().take(10) // Берем 10 случайных вопросов

        // Если вопросов все еще нет, создаем заглушку
        if (questions.isEmpty()) {
            questions = listOf(TestQuestion(
                id = 999,
                flowerTypeId = flowerTypeId,
                question = "Вопросы для этого раздела готовятся",
                options = listOf("Скоро появятся", "Новые вопросы", "В разработке", "Запуск скоро"),
                correctAnswerIndex = 0,
                explanation = "Раздел в разработке. Вопросы появятся в следующем обновлении.",
                difficulty = "easy"
            ))
        }

        progressBar.max = questions.size
    }

    private fun showQuestion() {
        if (questions.isEmpty()) {
            finish()
            return
        }

        val question = questions[currentQuestionIndex]

        // Сброс состояния
        selectedAnswerIndex = -1
        nextButton.visibility = View.GONE
        explanationText.visibility = View.GONE

        // Обновление прогресса
        progressBar.progress = currentQuestionIndex + 1
        progressText.text = "${currentQuestionIndex + 1}/${questions.size}"

        // Вопрос
        questionText.text = question.question

        // Очистка и создание вариантов ответов
        optionsContainer.removeAllViews()
        question.options.forEachIndexed { index, option ->
            val optionButton = createOptionButton(option, index)
            optionsContainer.addView(optionButton)
        }
    }

    private fun createOptionButton(option: String, index: Int): Button {
        return Button(this).apply {
            text = option
            setBackgroundResource(R.drawable.item_background)
            setTextColor(Color.parseColor("#2E7D32"))
            setPadding(resources.getDimensionPixelSize(R.dimen.option_padding))
            layoutParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            ).apply {
                bottomMargin = resources.getDimensionPixelSize(R.dimen.option_margin)
            }

            setOnClickListener {
                if (selectedAnswerIndex == -1) { // Только если ответ еще не выбран
                    checkAnswer(index)
                }
            }
        }
    }

    private fun checkAnswer(selectedIndex: Int) {
        selectedAnswerIndex = selectedIndex
        val question = questions[currentQuestionIndex]
        val isCorrect = selectedIndex == question.correctAnswerIndex

        // Подсветка правильного и неправильного ответов
        for (i in 0 until optionsContainer.childCount) {
            val button = optionsContainer.getChildAt(i) as Button
            when {
                i == question.correctAnswerIndex -> {
                    button.setBackgroundColor(Color.parseColor("#4CAF50")) // Зеленый для правильного
                    button.setTextColor(Color.WHITE)
                }
                i == selectedIndex && !isCorrect -> {
                    button.setBackgroundColor(Color.parseColor("#F44336")) // Красный для неправильного
                    button.setTextColor(Color.WHITE)
                }
                else -> {
                    button.isEnabled = false
                    button.setBackgroundColor(Color.parseColor("#F5F5F5"))
                    button.setTextColor(Color.parseColor("#999999"))
                }
            }
        }

        if (isCorrect) {
            score++
        }

        // Показать объяснение
        explanationText.text = question.explanation
        explanationText.visibility = View.VISIBLE

        // Активировать кнопку "Далее"
        nextButton.visibility = View.VISIBLE
    }

    private fun showResults() {
        val intent = Intent(this, TestResultsActivity::class.java).apply {
            putExtra("SCORE", score)
            putExtra("TOTAL_QUESTIONS", questions.size)
        }
        startActivity(intent)
        finish()
    }
}
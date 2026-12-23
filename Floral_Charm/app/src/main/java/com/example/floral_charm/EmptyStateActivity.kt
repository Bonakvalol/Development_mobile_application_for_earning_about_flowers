package com.example.floral_charm

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.View
import android.widget.Button
import android.widget.ImageView
import android.widget.ProgressBar
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

public class EmptyStateActivity : AppCompatActivity() {

    public companion object {
        public const val EXTRA_STATE_TYPE: String = "state_type"
        public const val STATE_EMPTY: String = "empty"
        public const val STATE_LOADING: String = "loading"
        public const val STATE_ERROR: String = "error"
        public const val STATE_NO_NETWORK: String = "no_network"
    }

    private lateinit var emptyStateIcon: ImageView
    private lateinit var emptyStateTitle: TextView
    private lateinit var emptyStateDescription: TextView
    private lateinit var emptyStateActionButton: Button
    private lateinit var loadingProgressBar: ProgressBar

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_empty_state)

        initViews()
        setupState()
    }

    private fun initViews() {
        emptyStateIcon = findViewById(R.id.emptyStateIcon)
        emptyStateTitle = findViewById(R.id.emptyStateTitle)
        emptyStateDescription = findViewById(R.id.emptyStateDescription)
        emptyStateActionButton = findViewById(R.id.emptyStateActionButton)
        loadingProgressBar = findViewById(R.id.loadingProgressBar)

        // Настройка кнопки действия
        emptyStateActionButton.setOnClickListener {
            handleActionButtonClick()
        }
    }

    private fun setupState() {
        val stateType = intent.getStringExtra(EXTRA_STATE_TYPE) ?: STATE_EMPTY

        when (stateType) {
            STATE_LOADING -> showLoadingState()
            STATE_ERROR -> showErrorState()
            STATE_NO_NETWORK -> showNoNetworkState()
            else -> showEmptyState()
        }
    }

    private fun showLoadingState() {
        emptyStateIcon.visibility = View.GONE
        loadingProgressBar.visibility = View.VISIBLE
        emptyStateActionButton.visibility = View.GONE

        emptyStateTitle.text = "Загрузка..."
        emptyStateDescription.text = "Пожалуйста, подождите\nИдет загрузка данных о розах"

        // Симуляция загрузки
        Handler(Looper.getMainLooper()).postDelayed({
            // После загрузки возвращаемся в MainActivity
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
            finish()
        }, 2000)
    }

    private fun showEmptyState() {
        emptyStateIcon.visibility = View.VISIBLE
        loadingProgressBar.visibility = View.GONE
        emptyStateActionButton.visibility = View.VISIBLE

        emptyStateIcon.setImageResource(R.drawable.ic_flower_placeholder)
        emptyStateTitle.text = "Нет данных"
        emptyStateDescription.text = "К сожалению, данные о розах временно недоступны"
        emptyStateActionButton.text = "Обновить"
    }

    private fun showErrorState() {
        emptyStateIcon.visibility = View.VISIBLE
        loadingProgressBar.visibility = View.GONE
        emptyStateActionButton.visibility = View.VISIBLE

        emptyStateIcon.setImageResource(R.drawable.ic_error_placeholder)
        emptyStateTitle.text = "Произошла ошибка"
        emptyStateDescription.text = "Не удалось загрузить данные.\nПопробуйте еще раз"
        emptyStateActionButton.text = "Повторить"
    }

    private fun showNoNetworkState() {
        emptyStateIcon.visibility = View.VISIBLE
        loadingProgressBar.visibility = View.GONE
        emptyStateActionButton.visibility = View.VISIBLE

        emptyStateIcon.setImageResource(R.drawable.ic_error_placeholder)
        emptyStateTitle.text = "Нет подключения"
        emptyStateDescription.text = "Проверьте подключение к интернету\nи попробуйте снова"
        emptyStateActionButton.text = "Повторить"
    }

    private fun handleActionButtonClick() {
        when (intent.getStringExtra(EXTRA_STATE_TYPE)) {
            STATE_LOADING -> showLoadingState()
            STATE_ERROR, STATE_NO_NETWORK, STATE_EMPTY -> {
                // Переход к состоянию загрузки при нажатии на кнопку
                val intent = Intent(this, EmptyStateActivity::class.java).apply {
                    putExtra(EXTRA_STATE_TYPE, STATE_LOADING)
                }
                startActivity(intent)
                finish()
            }
        }
    }

    override fun onBackPressed() {
        // При нажатии назад возвращаемся в MainActivity
        val intent = Intent(this, MainActivity::class.java)
        startActivity(intent)
        finish()

        // Вызываем super.onBackPressed()
        super.onBackPressed()
    }
}
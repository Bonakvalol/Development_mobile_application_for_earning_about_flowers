package com.example.floral_charm

import android.content.Intent
import android.net.ConnectivityManager
import android.net.NetworkCapabilities
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

public class MainActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var backButton: ImageView
    private lateinit var titleText: TextView
    private lateinit var subtitleText: TextView
    private lateinit var generalTestButton: Button

    private lateinit var flowerTypeAdapter: FlowerTypeAdapter
    private lateinit var categoryAdapter: RoseCategoryAdapter
    private lateinit var varietyAdapter: RoseVarietyAdapter

    private var currentFlowerType: FlowerType? = null
    private var currentCategory: FlowerCategory? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Проверяем соединение с интернетом
        if (!isNetworkAvailable()) {
            showNoNetworkState()
            return
        }

        setContentView(R.layout.activity_main)

        // Восстановление состояния после поворота/перезапуска
        if (savedInstanceState != null) {
            val flowerTypeId = savedInstanceState.getInt("currentFlowerTypeId", -1)
            val categoryId = savedInstanceState.getInt("currentCategoryId", -1)

            if (flowerTypeId != -1) {
                currentFlowerType = FlowerDataSource.getFlowerTypes().find { it.id == flowerTypeId }
            }
            if (categoryId != -1 && currentFlowerType != null) {
                currentCategory = currentFlowerType!!.categories.find { it.id == categoryId }
            }
        }

        initViews()
        setupRecyclerView()

        // Симуляция проверки данных
        checkDataAvailability()
    }

    private fun checkDataAvailability() {
        val flowerTypes = FlowerDataSource.getFlowerTypes()

        if (flowerTypes.isEmpty()) {
            showEmptyState()
        } else {
            when {
                currentCategory != null -> showVarieties(currentCategory!!)
                currentFlowerType != null -> showCategories(currentFlowerType!!)
                else -> showFlowerTypes()
            }
        }
    }

    private fun isNetworkAvailable(): Boolean {
        val connectivityManager = getSystemService(ConnectivityManager::class.java)
        val network = connectivityManager.activeNetwork ?: return false
        val activeNetwork = connectivityManager.getNetworkCapabilities(network) ?: return false

        return when {
            activeNetwork.hasTransport(NetworkCapabilities.TRANSPORT_WIFI) -> true
            activeNetwork.hasTransport(NetworkCapabilities.TRANSPORT_CELLULAR) -> true
            activeNetwork.hasTransport(NetworkCapabilities.TRANSPORT_ETHERNET) -> true
            else -> false
        }
    }

    private fun showLoadingState() {
        val intent = Intent(this, EmptyStateActivity::class.java).apply {
            putExtra(EmptyStateActivity.EXTRA_STATE_TYPE, EmptyStateActivity.STATE_LOADING)
        }
        startActivity(intent)
        finish()
    }

    private fun showEmptyState() {
        val intent = Intent(this, EmptyStateActivity::class.java).apply {
            putExtra(EmptyStateActivity.EXTRA_STATE_TYPE, EmptyStateActivity.STATE_EMPTY)
        }
        startActivity(intent)
        finish()
    }

    private fun showNoNetworkState() {
        val intent = Intent(this, EmptyStateActivity::class.java).apply {
            putExtra(EmptyStateActivity.EXTRA_STATE_TYPE, EmptyStateActivity.STATE_NO_NETWORK)
        }
        startActivity(intent)
        finish()
    }

    private fun showErrorState() {
        val intent = Intent(this, EmptyStateActivity::class.java).apply {
            putExtra(EmptyStateActivity.EXTRA_STATE_TYPE, EmptyStateActivity.STATE_ERROR)
        }
        startActivity(intent)
        finish()
    }

    private fun initViews() {
        recyclerView = findViewById(R.id.flowersRecyclerView)
        backButton = findViewById(R.id.backButton)
        titleText = findViewById(R.id.titleText)
        subtitleText = findViewById(R.id.subtitleText)
        generalTestButton = findViewById(R.id.generalTestButton)

        // Обработчик для кнопки общего теста
        generalTestButton.setOnClickListener {
            startGeneralTest()
        }

        backButton.setOnClickListener {
            onBackPressed()
        }
    }

    override fun onBackPressed() {
        when {
            currentCategory != null -> {
                currentCategory = null
                showCategories(currentFlowerType!!)
            }
            currentFlowerType != null -> {
                currentFlowerType = null
                showFlowerTypes()
            }
            else -> super.onBackPressed()
        }
    }

    private fun setupRecyclerView() {
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.setHasFixedSize(true)
    }

    private fun showFlowerTypes() {
        currentFlowerType = null
        currentCategory = null
        titleText.text = "Floral Charm"
        subtitleText.text = "Выберите тип цветов"
        backButton.visibility = View.GONE

        val flowerTypes = FlowerDataSource.getFlowerTypes()
        flowerTypeAdapter = FlowerTypeAdapter(flowerTypes,
            onFlowerTypeClick = { flowerType ->
                showCategories(flowerType)
            },
            onTestClick = { flowerType ->
                startFlowerTypeTest(flowerType)
            }
        )
        recyclerView.adapter = flowerTypeAdapter
    }

    private fun showCategories(flowerType: FlowerType) {
        currentFlowerType = flowerType
        currentCategory = null
        titleText.text = flowerType.name
        subtitleText.text = flowerType.description
        backButton.visibility = View.VISIBLE

        categoryAdapter = RoseCategoryAdapter(flowerType.categories,
            onCategoryClick = { category ->
                showVarieties(category)
            },
            onTestClick = { category ->
                startCategoryTest(category)
            }
        )
        recyclerView.adapter = categoryAdapter
    }

    private fun showVarieties(category: FlowerCategory) {
        currentCategory = category
        titleText.text = category.name
        subtitleText.text = category.description
        backButton.visibility = View.VISIBLE

        varietyAdapter = RoseVarietyAdapter(category.varieties) { variety ->
            showVarietyDetails(variety)
        }
        recyclerView.adapter = varietyAdapter
    }

    private fun showVarietyDetails(variety: FlowerVariety) {
        val shortDetails = "🌸 ${variety.name}\n💐 ${variety.color} • ${variety.fragrance}"
        Toast.makeText(this, shortDetails, Toast.LENGTH_SHORT).show()
    }

    // Методы для запуска тестов
    private fun startFlowerTypeTest(flowerType: FlowerType) {
        val intent = Intent(this, FlowerTestActivity::class.java).apply {
            putExtra("FLOWER_TYPE_ID", flowerType.id)
            putExtra("TEST_TITLE", "Тест: ${flowerType.name}")
        }
        startActivity(intent)
    }

    private fun startCategoryTest(category: FlowerCategory) {
        val intent = Intent(this, FlowerTestActivity::class.java).apply {
            putExtra("CATEGORY_ID", category.id)
            putExtra("FLOWER_TYPE_ID", currentFlowerType?.id ?: -1)
            putExtra("TEST_TITLE", "Тест: ${category.name}")
        }
        startActivity(intent)
    }

    private fun startGeneralTest() {
        val intent = Intent(this, FlowerTestActivity::class.java).apply {
            putExtra("TEST_TITLE", "Общий тест по всем цветам")
        }
        startActivity(intent)
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        currentFlowerType?.let {
            outState.putInt("currentFlowerTypeId", it.id)
        }
        currentCategory?.let {
            outState.putInt("currentCategoryId", it.id)
        }
    }
}
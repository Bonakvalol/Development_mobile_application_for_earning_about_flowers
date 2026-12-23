package com.example.floral_charm

data class TestQuestion(
    val id: Int,
    val flowerTypeId: Int,
    val flowerCategoryId: Int? = null,
    val flowerVarietyId: Int? = null,
    val question: String,
    val options: List<String>,
    val correctAnswerIndex: Int,
    val explanation: String,
    val difficulty: String = "medium" // easy, medium, hard
)
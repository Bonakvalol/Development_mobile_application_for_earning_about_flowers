package com.example.floral_charm

public data class FlowerType(
    public val id: Int,
    public val name: String,
    public val description: String,
    public val imageUrl: String,
    public val categories: List<FlowerCategory>
)
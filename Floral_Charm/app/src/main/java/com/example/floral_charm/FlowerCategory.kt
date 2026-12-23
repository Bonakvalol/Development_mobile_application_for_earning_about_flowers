package com.example.floral_charm

public data class FlowerCategory(
    public val id: Int,
    public val name: String,
    public val description: String,
    public val imageUrl: String,
    public val varieties: List<FlowerVariety>
)
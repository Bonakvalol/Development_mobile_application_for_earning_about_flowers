package com.example.floral_charm

public data class FlowerVariety(
    public val id: Int,
    public val name: String,
    public val description: String,
    public val imageUrl: String,
    public val color: String,
    public val characteristics: List<String>,
    public val flowering: String,
    public val fragrance: String,
    public val resistance: String
)
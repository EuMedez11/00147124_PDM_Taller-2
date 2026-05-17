package com.example.taller2.model

data class Restaurant(
    val id: Int,
    val name: String,
    val description: String,
    val imageUrl: String,
    val rating: Double,
    val categories: List<String>,
    val menu: List<Dish>
)
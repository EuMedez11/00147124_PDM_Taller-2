package com.example.taller2.data.repositories

import com.example.taller2.model.Restaurant

interface RestaurantRepository{
    suspend fun getRestaurants(): List<Restaurant>

    suspend fun getRestaurantsById(id: Int): Restaurant?

    suspend fun getRestaurantByReference(reference: String): List<Restaurant>
}
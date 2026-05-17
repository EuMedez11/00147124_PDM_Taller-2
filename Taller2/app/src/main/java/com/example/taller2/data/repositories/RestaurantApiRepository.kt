package com.example.taller2.data.repositories

import com.example.taller2.model.Restaurant
import kotlinx.coroutines.delay

class RestaurantApiRepository : RestaurantRepository {
    override suspend fun getRestaurants(): List<Restaurant> {
        delay(2000)
        return dummyRestaurants
    }

    override suspend fun getRestaurantsById(id: Int): Restaurant? {
        delay(2000)
        return dummyRestaurants.find { it.id == id }
    }
    override suspend fun getRestaurantByReference(reference: String): List<Restaurant> {
        if (reference.isBlank()) return emptyList()
        return dummyRestaurants.filter { restaurant ->
            val matchesName = restaurant.name.contains(reference, ignoreCase = true)
            val matchesDish = restaurant.menu.any { dish ->
                dish.name.contains(reference, ignoreCase = true)
            }
            matchesName || matchesDish
        }
    }
}
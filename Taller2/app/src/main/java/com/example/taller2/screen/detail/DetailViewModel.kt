package com.example.taller2.screen.detail

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.taller2.data.repositories.RestaurantApiRepository
import com.example.taller2.data.repositories.RestaurantRepository
import com.example.taller2.model.Restaurant
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class DetailViewModel : ViewModel() {

    private val restaurantRepository: RestaurantRepository = RestaurantApiRepository()

    private val _restaurant = MutableStateFlow<Restaurant?>(null)
    val restaurant = _restaurant.asStateFlow()

    private val _loading = MutableStateFlow(false)
    val loading = _loading.asStateFlow()

    fun loadRestaurantById(id: Int) {

        viewModelScope.launch {

            _loading.value = true
            _restaurant.value = restaurantRepository.getRestaurantsById(id)
            _loading.value = false
        }
    }
}
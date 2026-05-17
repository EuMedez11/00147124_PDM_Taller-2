package com.example.taller2.screen.search

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.taller2.data.repositories.RestaurantApiRepository
import com.example.taller2.data.repositories.RestaurantRepository
import com.example.taller2.model.Restaurant
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class SearchViewModel : ViewModel() {
    private val restaurantRepository: RestaurantRepository = RestaurantApiRepository()
    private val _restaurants =
        MutableStateFlow<List<Restaurant?>>(emptyList())

    val restaurants = _restaurants.asStateFlow()
    private val _loading = MutableStateFlow(false)

    val loading = _loading.asStateFlow()

    fun loadRestaurants() {

        viewModelScope.launch {

            _loading.value = true

            _restaurants.value = restaurantRepository.getRestaurants()

            _loading.value = false
        }
    }
}
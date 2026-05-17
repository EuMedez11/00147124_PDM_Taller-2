package com.example.taller2.screen.home

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.taller2.components.AppScaffold
import com.example.taller2.components.FilasRestaurants

@Composable
fun HomeScreen(
    viewModel: RestaurantHomeViewModel = viewModel(),
    navigationToDetailRestaurant: (Int) -> Unit,
    navigationToSearch: () -> Unit
) {

    val restaurants by viewModel.restaurants.collectAsState()
    val loading by viewModel.loading.collectAsState()

    LaunchedEffect(Unit) {
        viewModel.loadRestaurants()
    }

    val restaurantsGroup = restaurants
        .flatMap { restaurant ->

            restaurant?.categories?.map { category ->
                category to restaurant
            } ?: emptyList()

        }
        .groupBy(
            { it.first },
            { it.second }
        )

    if (loading) {

        AppScaffold(
            title = "Restaurantes",
            onIconClick = navigationToSearch
        ) { padding ->

            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding),

                contentAlignment = Alignment.Center
            ) {

                CircularProgressIndicator()
            }
        }

        return
    }

    AppScaffold(
        title = "Restaurantes",
        onIconClick = navigationToSearch
    ) { padding ->

        LazyColumn(
            contentPadding = padding
        ) {

            restaurantsGroup.forEach { (category, restaurants) ->

                item {

                    FilasRestaurants(

                        categoryName = category,

                        restaurants = restaurants,

                        onRestaurantClick = { id ->

                            navigationToDetailRestaurant(id)
                        }
                    )
                }
            }
        }
    }
}



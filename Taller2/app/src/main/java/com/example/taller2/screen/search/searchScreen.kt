package com.example.taller2.screen.search

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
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
import com.example.taller2.components.CardRestaurants
import com.example.taller2.screen.home.RestaurantHomeViewModel

@Composable
fun SearchScreen(

    viewModel: SearchViewModel = viewModel(),

    SearchonBack: () -> Unit,

    navigationToDetailRestaurant: (Int) -> Unit

) {

    val restaurants by
    viewModel.restaurants.collectAsState()

    val loading by
    viewModel.loading.collectAsState()

    var searchQuery by remember {
        mutableStateOf("")
    }

    LaunchedEffect(Unit) {

        viewModel.loadRestaurants()
    }

    val filteredRestaurants =
        restaurants.filter { restaurant ->

            restaurant?.name?.contains(
                searchQuery,
                ignoreCase = true
            ) == true ||

                    restaurant?.menu?.any { dish ->

                        dish.name.contains(
                            searchQuery,
                            ignoreCase = true
                        )
                    } == true
        }

    AppScaffold(

        title = "Buscar",

        icon = Icons.Default.ArrowBack,

        onIconClick = SearchonBack,

        searchQuery = searchQuery,

        onSearchQueryChange = {
            searchQuery = it
        },

        showSearchBar = true

    ) { padding ->

        if (loading) {

            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding),

                contentAlignment = Alignment.Center
            ) {

                CircularProgressIndicator()
            }

        } else if (

            filteredRestaurants.isEmpty()
            && searchQuery.isNotEmpty()

        ) {

            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding),

                contentAlignment = Alignment.Center
            ) {

                Text(
                    "No se encontraron resultados"
                )
            }

        } else {

            LazyColumn(

                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)

            ) {

                items(filteredRestaurants) { restaurant ->

                    restaurant?.let {

                        CardRestaurants(

                            restaurant = it,

                            onClick =
                                navigationToDetailRestaurant
                        )
                    }
                }
            }
        }
    }
}
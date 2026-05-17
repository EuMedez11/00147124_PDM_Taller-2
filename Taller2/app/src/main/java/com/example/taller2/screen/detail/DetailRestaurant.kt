package com.example.taller2.screen.detail

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.taller2.components.DishItem

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RestaurantDetailScreen(
    restaurantId: Int,
    viewModel: DetailViewModel = viewModel(),
    RestaurantonToBack: () -> Unit
) {

    val restaurant by viewModel.restaurant.collectAsState()
    val loading by viewModel.loading.collectAsState()

    LaunchedEffect(restaurantId) {
        viewModel.loadRestaurantById(restaurantId)
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text("Detalle")
                },
                navigationIcon = {
                    IconButton(onClick = RestaurantonToBack) {
                        Icon(
                            imageVector = Icons.Default.ArrowBack,
                            contentDescription = "Volver"
                        )
                    }
                }
            )
        }
    ) { padding ->

        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {

            if (loading) {

                CircularProgressIndicator(
                    modifier = Modifier.align(Alignment.Center)
                )

            } else if (restaurant == null) {

                Text(
                    text = "No se encontró el restaurante",
                    modifier = Modifier.align(Alignment.Center)
                )

            } else {

                LazyColumn(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(16.dp)
                ) {

                    item {

                        Text(
                            text = restaurant!!.name,
                            style = MaterialTheme.typography.headlineMedium
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        Text(
                            text = restaurant!!.description
                        )

                        Spacer(modifier = Modifier.height(16.dp))
                    }

                    items(restaurant!!.menu) { dish ->

                        DishItem(dish = dish)
                    }
                }
            }
        }
    }
}
package com.example.taller2.navigation

import androidx.compose.runtime.Composable
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import com.example.taller2.screen.detail.RestaurantDetailScreen
import com.example.taller2.screen.home.HomeScreen
import com.example.taller2.screen.search.SearchScreen


@Composable
fun MainNavegation() {

    val backStack =
        rememberNavBackStack(Router.HomeListaRestaurant)

    NavDisplay(

        backStack = backStack,
        onBack = {backStack.removeLastOrNull() },

        entryProvider = entryProvider {

            entry<Router.HomeListaRestaurant> {

                HomeScreen(

                    navigationToDetailRestaurant = { id -> backStack.add(Router.DetalleRestaurant(id))
                    },

                    navigationToSearch = { backStack.add(Router.BusquedaGeneral)
                    }
                )
            }

            entry<Router.DetalleRestaurant> {

                RestaurantDetailScreen(

                    restaurantId = it.id,

                    RestaurantonToBack = {backStack.removeLastOrNull() }
                )
            }

            entry<Router.BusquedaGeneral> {

                SearchScreen(

                    SearchonBack = {backStack.removeLastOrNull() },

                    navigationToDetailRestaurant = { id -> backStack.add(Router.DetalleRestaurant(id))
                    }
                )
            }
        }
    )
}
package com.example.taller2.navigation

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

sealed class Router: NavKey{
    @Serializable
    data object HomeListaRestaurant : Router()
    @Serializable
    data class DetalleRestaurant(
        val id : Int
    ): Router()
    @Serializable
    data object BusquedaGeneral :Router ()
}


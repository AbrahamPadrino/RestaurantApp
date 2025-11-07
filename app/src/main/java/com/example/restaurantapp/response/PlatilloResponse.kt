package com.example.restaurantapp.response

import com.example.restaurantapp.models.Platillo

data class PlatilloResponse(
    val codigo: String,
    val mensaje: String,
    val datos: List<Platillo>
)

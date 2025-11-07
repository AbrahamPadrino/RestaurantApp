package com.example.restaurantapp.response

import com.example.restaurantapp.models.Categoria

data class CategoriaResponse(
    val codigo: String,
    val mensaje: String,
    val datos: List<Categoria>
)

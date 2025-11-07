package com.example.restaurantapp.network

import com.example.restaurantapp.response.CategoriaResponse
import com.example.restaurantapp.response.PlatilloResponse
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Path

interface WebService {
    // Categorias
    @GET("/categorias")
    suspend fun obtenerCategorias()
    : Response<CategoriaResponse>

    // Platillos
    @GET("/platillos")
    suspend fun obtenerPlatillos()
    : Response<PlatilloResponse>

    // Platillos por categoría
    @GET("/platillos/find/{nomCategoria}")
    suspend fun obtenerPlatillosCategoria(
        @Path("nomCategoria") nomCategoria: String)
    : Response<PlatilloResponse>
}
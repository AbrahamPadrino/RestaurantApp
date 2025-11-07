package com.example.restaurantapp.navigate

sealed class Views (
    val route: String
) {
    object SplashView: Views("splash_view")
    object CategoriasView: Views("categorias_view")
    object PlatillosCategoriaView: Views("platillos_view")

}
package com.example.restaurantapp.navigate

import android.annotation.SuppressLint
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.restaurantapp.viewmodels.CategoriaViewModel
import com.example.restaurantapp.views.CategoriasView
import com.example.restaurantapp.views.PlatillosCategoriaView
import com.example.restaurantapp.views.SplashView

@SuppressLint("ViewModelConstructorInComposable")
@Composable
fun NavManager() {
    val navController = rememberNavController()

    val categoriasViewModel = CategoriaViewModel()

    NavHost(
        navController = navController,
        startDestination = Views.SplashView.route
    ) {
        composable(Views.SplashView.route) {
            SplashView(navController)
        }
        composable(Views.CategoriasView.route) {
            CategoriasView(navController, categoriasViewModel)
        }
        composable(Views.PlatillosCategoriaView.route) {
            PlatillosCategoriaView(navController, categoriasViewModel)
        }

    }
}
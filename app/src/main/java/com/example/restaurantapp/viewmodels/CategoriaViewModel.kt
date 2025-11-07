package com.example.restaurantapp.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.restaurantapp.models.Categoria
import com.example.restaurantapp.models.Platillo
import com.example.restaurantapp.network.Retrofit
import com.example.restaurantapp.response.CategoriaResponse
import com.example.restaurantapp.response.PlatilloResponse
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import retrofit2.Response

class CategoriaViewModel: ViewModel() {
    private var _listaCategorias = MutableStateFlow<List<Categoria>>(emptyList())
    val listaCategorias = _listaCategorias.asStateFlow()

    private var _listaPlatillosCategoria = MutableStateFlow<List<Platillo>>(emptyList())
    val listaPlatillosCategoria = _listaPlatillosCategoria.asStateFlow()

    private lateinit var response: Response<CategoriaResponse>
    private lateinit var response2: Response<PlatilloResponse>


    init {
        viewModelScope.launch(Dispatchers.IO) {
            response = Retrofit.webService.obtenerCategorias()
            withContext(Dispatchers.Main) {
                if (response.body()!!.codigo == "200") {
                    _listaCategorias.value = response.body()?.datos ?: emptyList()
                }
            }
        }
    }

    fun obtenerPlatillosCategoria(nomCategoria: String) {
        viewModelScope.launch(Dispatchers.IO) {
            response2 = Retrofit.webService.obtenerPlatillosCategoria(nomCategoria)
            withContext(Dispatchers.Main) {
                if (response2.body()!!.codigo == "200") {
                    _listaPlatillosCategoria.value = response2.body()?.datos ?: emptyList()
                }
            }
        }
    }

    // Función para limpiar el estado de la lista
    fun limpiarPlatillos() {
        _listaPlatillosCategoria.value = emptyList()
    }
}
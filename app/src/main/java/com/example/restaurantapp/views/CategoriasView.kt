package com.example.restaurantapp.views

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.bumptech.glide.integration.compose.ExperimentalGlideComposeApi
import com.bumptech.glide.integration.compose.GlideImage
import com.example.restaurantapp.R
import com.example.restaurantapp.utils.Constantes
import com.example.restaurantapp.viewmodels.CategoriaViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CategoriasView(
    navController: NavController,
    viewModel: CategoriaViewModel
) {
    val showDialogAdd = remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text(text = "CATEGORIAS DEL MENÚ")
                },
                navigationIcon = {
                    IconButton(
                        onClick = {
                            null
                        },
                        colors = IconButtonDefaults.iconButtonColors(
                            contentColor = colorResource(id = R.color.amor_secreto)
                        )
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Home,
                            contentDescription = "home"
                        )
                    }
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                    containerColor = colorResource(id = R.color.valle_dorado),
                    titleContentColor = colorResource(id = R.color.amor_secreto)
                )
            )
        }
    ) {

        CategoriaScreen(
            it,
            viewModel,
            navController
        )
    }
}

@OptIn(ExperimentalGlideComposeApi::class)
@Composable
fun CategoriaScreen(
    paddingValues: PaddingValues,
    viewModel: CategoriaViewModel,
    navController: NavController
) {
    val listaCategorias by viewModel.listaCategorias.collectAsState()

    Box {
        Image(
            painter = painterResource(R.drawable.bg_comida),
            contentDescription = "background",
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.FillBounds
        )
        LazyVerticalGrid(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            columns = GridCells.Fixed(2)
        ) {
            items(listaCategorias) {
                Card(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(12.dp),
                    shape = RoundedCornerShape(12.dp),
                    elevation = CardDefaults.elevatedCardElevation(
                        defaultElevation = 8.dp
                    ),
                    colors = CardDefaults.cardColors(
                        containerColor = colorResource(id = R.color.valle_dorado)
                    ),
                    onClick = {
                        viewModel.obtenerPlatillosCategoria(it.nomCategoria)  //PENDIENTE
                        navController.navigate("platillos_view")

                    }
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                    ) {

                        Column(
                            modifier = Modifier
                                .fillMaxSize()
                        ) {
                            GlideImage(
                                modifier = Modifier
                                    .width(220.dp)
                                    .height(170.dp)
                                    .padding(8.dp),
                                contentScale = ContentScale.Fit,
                                model = "${Constantes.PATH_IMG_CATEGORIAS}${it.imagenCategoria}",
                                contentDescription = "categoria",
                                alignment = Alignment.Center
                            )

                            Text(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .background(color = colorResource(id = R.color.gris_oscuro))
                                    .padding(12.dp),
                                text = it.nomCategoria.toUpperCase(),
                                textAlign = TextAlign.Center,
                                style = androidx.compose.ui.text.TextStyle(
                                    fontSize = 26.sp,
                                    color = colorResource(id = R.color.amor_secreto)
                                )
                            )
                        }
                    }
                }
            }
        }
    }

}
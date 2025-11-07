package com.example.restaurantapp.views

import android.annotation.SuppressLint
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.restaurantapp.R
import com.example.restaurantapp.viewmodels.CategoriaViewModel

@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@OptIn(ExperimentalMaterial3Api::class)

@Composable
fun PlatillosCategoriaView(
    navController: NavController,
    viewModel: CategoriaViewModel
) {
    /*
    Este efecto se ejecuta cuando el Composable entra en la composición y proporciona un
    bloque onDispose que se ejecuta cuando el Composable la abandona
    */
    DisposableEffect(Unit) {
        onDispose {
            viewModel.limpiarPlatillos()
        }
    }
    //

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text(text = "PRODUCTOS DISPONIBLES")
                },
                navigationIcon = {
                    IconButton(
                        onClick = {
                            navController.popBackStack()

                        },
                        colors = IconButtonDefaults.iconButtonColors(
                            contentColor = colorResource(id = R.color.amor_secreto)
                        )
                    ) {
                        Icon(
                            imageVector = Icons.Filled.ArrowBack,
                            contentDescription = "back"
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
        Box {
            Image(
                painter = painterResource(R.drawable.bg_comida),
                contentDescription = "background",
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.FillBounds
            )
        }
        PlatillosCategoriaScreen(
            it,
            viewModel,
            navController
        )
    }
}

@Composable
fun PlatillosCategoriaScreen(
    paddingValues: PaddingValues,
    viewModel: CategoriaViewModel,
    navController: NavController
) {
    val listaPlatillos by viewModel.listaPlatillosCategoria.collectAsState()

    LazyVerticalGrid(
        modifier = Modifier
            .fillMaxSize()
            .padding(paddingValues),
        columns = GridCells.Fixed(1)
    ) {
        items(listaPlatillos) {
            Card(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp),
                shape = RoundedCornerShape(12.dp),
                elevation = CardDefaults.elevatedCardElevation(
                    defaultElevation = 8.dp
                ),
                colors = CardDefaults.cardColors(
                    containerColor = colorResource(id = R.color.gris_oscuro)
                )
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                ) {
                    Column(
                        modifier = Modifier
                            .padding(16.dp)
                            .fillMaxSize(),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = it.nomPlatillo,
                            color = colorResource(id = R.color.amor_secreto),
                            fontWeight = FontWeight.Bold,
                            fontSize = 24.sp
                        )
                        HorizontalDivider(thickness = 2.dp)
                        Text(
                            text = it.descPlatillo,
                            color = colorResource(id = R.color.amor_secreto)
                        )
                        Text(
                            text = "$ " + it.precio.toString(),
                            color = colorResource(id = R.color.amor_secreto),
                            fontWeight = FontWeight.Bold
                        )

                    }

                }

            }

        }

    }
}
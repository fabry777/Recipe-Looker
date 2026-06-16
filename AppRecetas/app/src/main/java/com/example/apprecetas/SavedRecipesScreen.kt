package com.example.apprecetas

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SavedRecipesScreen(
    recipeViewModel: RecipeViewModel,
    favoritesViewModel: FavoritesViewModel,
    onRecipeClick: (String) -> Unit,
    onBack: () -> Unit
) {
    var busqueda by remember { mutableStateOf("") }

    LaunchedEffect(Unit) {
        favoritesViewModel.cargarFavoritos()

        if (recipeViewModel.recetas.isEmpty()) {
            recipeViewModel.cargarRecetas()
        }
    }

    val favoritosIds = favoritesViewModel.favoritosIds
    val cargandoFavs = favoritesViewModel.cargandoFavoritos
    val errorFavs = favoritesViewModel.errorFavoritos

    val cargandoRecetas = recipeViewModel.cargandoRecetas
    val errorRecetas = recipeViewModel.error

    val recetasGuardadas = remember(
        recipeViewModel.recetas,
        favoritosIds,
        busqueda
    ) {
        recipeViewModel.recetas
            .filter { favoritosIds.contains(it.id) }
            .filter {
                it.nombre.contains(busqueda, ignoreCase = true) ||
                        it.categoria.contains(busqueda, ignoreCase = true) ||
                        it.dificultad.contains(busqueda, ignoreCase = true)
            }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Favoritos",
                        color = TextoOscuro,
                        fontWeight = FontWeight.Bold
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Volver",
                            tint = RosaOscuro
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Blanco
                )
            )
        }
    ) { paddingValues ->

        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .background(RosaFondo)
        ) {
            when {
                cargandoFavs -> {
                    CircularProgressIndicator(
                        modifier = Modifier.align(Alignment.Center),
                        color = RosaPrincipal
                    )
                }

                errorFavs.isNotEmpty() -> {
                    Text(
                        text = errorFavs,
                        modifier = Modifier.align(Alignment.Center),
                        color = TextoOscuro
                    )
                }

                favoritosIds.isEmpty() -> {
                    Text(
                        text = "No tienes recetas guardadas.",
                        modifier = Modifier.align(Alignment.Center),
                        color = TextoOscuro
                    )
                }

                cargandoRecetas && recipeViewModel.recetas.isEmpty() -> {
                    CircularProgressIndicator(
                        modifier = Modifier.align(Alignment.Center),
                        color = RosaPrincipal
                    )
                }

                errorRecetas.isNotEmpty() && recipeViewModel.recetas.isEmpty() -> {
                    Text(
                        text = errorRecetas,
                        modifier = Modifier.align(Alignment.Center),
                        color = TextoOscuro
                    )
                }

                else -> {
                    LazyColumn(
                        modifier = Modifier.fillMaxSize(),
                        contentPadding = PaddingValues(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        item {
                            OutlinedTextField(
                                value = busqueda,
                                onValueChange = { busqueda = it },
                                modifier = Modifier.fillMaxWidth(),
                                placeholder = {
                                    Text("Busca en favoritos...")
                                },
                                leadingIcon = {
                                    Icon(
                                        Icons.Default.Search,
                                        contentDescription = "Buscar",
                                        tint = RosaPrincipal
                                    )
                                },
                                singleLine = true,
                                shape = RoundedCornerShape(16.dp),
                                colors = OutlinedTextFieldDefaults.colors(
                                    focusedBorderColor = RosaPrincipal,
                                    unfocusedBorderColor = RosaPrincipal,
                                    focusedContainerColor = Blanco,
                                    unfocusedContainerColor = Blanco,
                                    focusedTextColor = TextoOscuro,
                                    unfocusedTextColor = TextoOscuro,
                                    cursorColor = RosaPrincipal
                                )
                            )
                        }

                        if (recetasGuardadas.isEmpty()) {
                            item {
                                Text(
                                    text = "No se encontraron recetas guardadas.",
                                    color = TextoOscuro,
                                    modifier = Modifier.padding(top = 12.dp)
                                )
                            }
                        } else {
                            items(recetasGuardadas) { receta ->
                                val procesando =
                                    favoritesViewModel.estaProcesando(receta.id)

                                Card(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clickable {
                                            if (receta.id.isNotBlank()) {
                                                onRecipeClick(receta.id)
                                            }
                                        },
                                    shape = RoundedCornerShape(18.dp),
                                    colors = CardDefaults.cardColors(
                                        containerColor = Blanco
                                    ),
                                    elevation = CardDefaults.cardElevation(
                                        defaultElevation = 4.dp
                                    )
                                ) {
                                    Row(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(8.dp),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        val imagen = imagenLocal(receta.imagenurl)

                                        if (imagen != null) {
                                            Image(
                                                painter = imagen,
                                                contentDescription = receta.nombre,
                                                modifier = Modifier
                                                    .size(95.dp)
                                                    .clip(RoundedCornerShape(12.dp)),
                                                contentScale = ContentScale.Crop
                                            )
                                        }

                                        Spacer(modifier = Modifier.width(12.dp))

                                        Column(
                                            modifier = Modifier.weight(1f)
                                        ) {
                                            Row(
                                                modifier = Modifier.fillMaxWidth(),
                                                horizontalArrangement = Arrangement.SpaceBetween,
                                                verticalAlignment = Alignment.CenterVertically
                                            ) {
                                                Text(
                                                    text = receta.nombre,
                                                    fontWeight = FontWeight.Bold,
                                                    color = TextoOscuro,
                                                    style = MaterialTheme.typography.titleMedium
                                                )

                                                IconButton(
                                                    onClick = {
                                                        favoritesViewModel.eliminarFavorito(
                                                            receta.id
                                                        )
                                                    },
                                                    enabled = !procesando
                                                ) {
                                                    Icon(
                                                        imageVector = Icons.Default.Favorite,
                                                        contentDescription = "Eliminar favorito",
                                                        tint = RosaOscuro
                                                    )
                                                }
                                            }

                                            Spacer(modifier = Modifier.height(4.dp))

                                            Text(
                                                text = receta.descripcion,
                                                maxLines = 2,
                                                color = TextoOscuro.copy(alpha = 0.75f),
                                                style = MaterialTheme.typography.bodySmall
                                            )

                                            Spacer(modifier = Modifier.height(6.dp))

                                            Row(
                                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                                            ) {
                                                AssistChip(
                                                    onClick = {},
                                                    label = { Text(receta.categoria) },
                                                    colors = AssistChipDefaults.assistChipColors(
                                                        containerColor = ColorCategoriaSeleccionada,
                                                        labelColor = Blanco
                                                    )
                                                )

                                                AssistChip(
                                                    onClick = {},
                                                    label = {
                                                        Text("${receta.tiempo} min")
                                                    },
                                                    colors = AssistChipDefaults.assistChipColors(
                                                        containerColor = ColorCategoriaSeleccionada,
                                                        labelColor = Blanco
                                                    )
                                                )
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
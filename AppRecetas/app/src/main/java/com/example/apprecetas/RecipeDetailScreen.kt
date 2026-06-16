package com.example.apprecetas

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.Image

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RecipeDetailScreen(
    recipeId: String,
    recipeViewModel: RecipeViewModel,
    favoritesViewModel: FavoritesViewModel,
    estaAutenticado: Boolean = false,
    onBack: () -> Unit
) {
    val context = LocalContext.current
    val receta = recipeViewModel.recetaSeleccionada
    val cargando = recipeViewModel.cargandoDetalle
    val error = recipeViewModel.error
    
    val esFavorita = favoritesViewModel.esFavorita(recipeId)
    val cargandoFavs = favoritesViewModel.cargandoFavoritos
    val errorFavs = favoritesViewModel.errorFavoritos
    val procesandoFav = favoritesViewModel.estaProcesando(recipeId)

    LaunchedEffect(recipeId) {
        recipeViewModel.cargarRecetaPorId(recipeId)
        if (estaAutenticado) {
            favoritesViewModel.cargarFavoritos()
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Detalle de Receta", color = TextoOscuro) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(
                            imageVector = Icons.Default.ArrowBack,
                            contentDescription = "Volver",
                            tint = RosaOscuro
                        )
                    }
                },
                actions = {
                    if (receta != null) {
                        if (estaAutenticado) {
                            IconButton(
                                onClick = { favoritesViewModel.alternarFavorito(recipeId) },
                                enabled = recipeId.isNotEmpty() && !cargandoFavs && !procesandoFav
                            ) {
                                Icon(
                                    imageVector = if (esFavorita) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                                    contentDescription = if (esFavorita) "Eliminar de recetas guardadas" else "Guardar receta",
                                    tint = RosaOscuro
                                )
                            }
                        }
                        
                        IconButton(onClick = {
                            val shareText = buildString {
                                append("¡Mira esta receta: ${receta.nombre}!\n\n")
                                append("Descripción: ${receta.descripcion}\n")
                                append("Categoría: ${receta.categoria}\n")
                                append("Dificultad: ${receta.dificultad}\n")
                                append("Tiempo: ${receta.tiempo} min\n")
                                append("Porciones: ${receta.porciones}\n\n")
                                if (receta.ingredientes.isNotEmpty()) {
                                    append("Ingredientes:\n")
                                    receta.ingredientes.forEach { append("- $it\n") }
                                }
                                append("\nAbrir receta:\n")
                                // El ID ya viene de Firestore, no inventamos.
                                append("apprecetas://recipe/${Uri.encode(recipeId)}")
                            }
                            val sendIntent: Intent = Intent().apply {
                                action = Intent.ACTION_SEND
                                putExtra(Intent.EXTRA_TEXT, shareText)
                                type = "text/plain"
                            }
                            val shareIntent = Intent.createChooser(sendIntent, "Compartir receta")
                            context.startActivity(shareIntent)
                        }) {
                            Icon(
                                imageVector = Icons.Default.Share,
                                contentDescription = "Compartir",
                                tint = RosaOscuro
                            )
                        }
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
            if (cargando) {
                CircularProgressIndicator(
                    modifier = Modifier.align(Alignment.Center),
                    color = RosaPrincipal
                )
            } else if (error.isNotEmpty()) {
                Text(
                    text = error,
                    modifier = Modifier.align(Alignment.Center),
                    color = TextoOscuro
                )
            } else if (receta == null) {
                Text(
                    text = "La receta no existe",
                    modifier = Modifier.align(Alignment.Center),
                    color = TextoOscuro
                )
            } else {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .verticalScroll(rememberScrollState())
                ) {
                    val imagen = imagenLocal(receta.imagenurl)

                    if (imagen != null) {
                        Image(
                            painter = imagen,
                            contentDescription = receta.nombre,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(250.dp),
                            contentScale = ContentScale.Crop
                        )
                    }

                    Column(modifier = Modifier.padding(16.dp)) {
                        if (estaAutenticado && errorFavs.isNotEmpty()) {
                            Text(
                                text = errorFavs,
                                color = MaterialTheme.colorScheme.error,
                                style = MaterialTheme.typography.labelSmall,
                                modifier = Modifier.padding(bottom = 8.dp)
                            )
                        }

                        Text(
                            text = receta.nombre,
                            style = MaterialTheme.typography.headlineMedium,
                            fontWeight = FontWeight.Bold,
                            color = TextoOscuro
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        Text(
                            text = receta.descripcion,
                            style = MaterialTheme.typography.bodyLarge,
                            color = TextoOscuro
                        )

                        Spacer(modifier = Modifier.height(16.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            InfoItem(label = "Categoría", value = receta.categoria)
                            InfoItem(label = "Dificultad", value = receta.dificultad)
                        }

                        Spacer(modifier = Modifier.height(8.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            InfoItem(label = "Tiempo", value = "${receta.tiempo} min")
                            InfoItem(label = "Porciones", value = receta.porciones.toString())
                        }

                        Spacer(modifier = Modifier.height(24.dp))

                        Text(
                            text = "Ingredientes",
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold,
                            color = TextoOscuro
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        if (receta.ingredientes.isEmpty()) {
                            Text("No hay ingredientes registrados.", color = TextoOscuro)
                        } else {
                            receta.ingredientes.forEach { ingrediente ->
                                Text(text = "• $ingrediente", color = TextoOscuro, modifier = Modifier.padding(vertical = 2.dp))
                            }
                        }

                        Spacer(modifier = Modifier.height(24.dp))

                        Text(
                            text = "Pasos de preparación",
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold,
                            color = TextoOscuro
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        if (receta.pasos.isEmpty()) {
                            Text("No hay pasos de preparación registrados.", color = TextoOscuro)
                        } else {
                            receta.pasos.forEachIndexed { index, paso ->
                                Text(
                                    text = "${index + 1}. $paso",
                                    color = TextoOscuro,
                                    modifier = Modifier.padding(vertical = 4.dp)
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun InfoItem(label: String, value: String) {
    Column {
        Text(
            text = label,
            style = MaterialTheme.typography.labelMedium,
            color = RosaOscuro,
            fontWeight = FontWeight.Bold
        )
        Text(
            text = value,
            style = MaterialTheme.typography.bodyMedium,
            color = TextoOscuro
        )
    }
}
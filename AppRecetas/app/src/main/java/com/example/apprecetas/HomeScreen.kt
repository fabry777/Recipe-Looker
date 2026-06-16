package com.example.apprecetas

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    navController: NavController,
    authViewModel: AuthViewModel,
    recipeViewModel: RecipeViewModel,
    favoritesViewModel: FavoritesViewModel,
    onRecipeClick: (String) -> Unit
) {
    var busqueda by remember { mutableStateOf("") }
    var categoria by remember { mutableStateOf("") }
    var dificultad by remember { mutableStateOf("") }
    var tiempoMaximo by remember { mutableStateOf(0) }

    val estaAutenticado = authViewModel.usuarioActual() != null

    LaunchedEffect(Unit) {
        recipeViewModel.cargarRecetas()
    }

    val listaRecetas = recipeViewModel.recetas
    val cargando = recipeViewModel.cargandoRecetas
    val error = recipeViewModel.error

    val recetasFiltradas = listaRecetas.filter { receta ->
        val coincideNombre = receta.nombre.contains(busqueda, ignoreCase = true)
        val coincideCategoria = categoria.isEmpty() || receta.categoria == categoria
        val coincideDificultad = dificultad.isEmpty() || receta.dificultad == dificultad
        val coincideTiempo = tiempoMaximo == 0 || receta.tiempo <= tiempoMaximo.toLong()

        coincideNombre && coincideCategoria && coincideDificultad && coincideTiempo
    }
    val chipColors = FilterChipDefaults.filterChipColors(
        selectedContainerColor = ColorCategoriaSeleccionada,
        selectedLabelColor = Blanco,

        containerColor = RosaOscuro,
        labelColor = Blanco
    )

    Scaffold(
        bottomBar = {
            BottomBar(
                navController = navController,
                estaAutenticado = estaAutenticado
            )
        }
    ) { paddingValues ->

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .background(RosaFondo)
                .padding(paddingValues),
            contentPadding = PaddingValues(
                start = 16.dp,
                end = 16.dp,
                top = 12.dp,
                bottom = 20.dp
            ),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            // Encabezado: logo + buscador
            item {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            color = Blanco,
                            shape = RoundedCornerShape(18.dp)
                        )
                        .padding(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.recipe_looker_logo),
                        contentDescription = "Logo Recipe Looker",
                        modifier = Modifier.size(46.dp)
                    )

                    Spacer(modifier = Modifier.width(8.dp))

                    OutlinedTextField(
                        value = busqueda,
                        onValueChange = {
                            if (it.matches(Regex("[a-zA-ZáéíóúÁÉÍÓÚñÑ ]*"))) {
                                busqueda = it
                            }
                        },
                        modifier = Modifier
                            .weight(1f)
                            .height(56.dp),
                        placeholder = {
                            Text(
                                text = "Encontrar recetas...",
                                color = TextoOscuro.copy(alpha = 0.55f)
                            )
                        },
                        leadingIcon = {
                            Icon(
                                Icons.Default.Search,
                                contentDescription = "Buscar",
                                tint = RosaOscuro
                            )
                        },
                        singleLine = true,
                        shape = RoundedCornerShape(20.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = RosaPrincipal,
                            unfocusedBorderColor = RosaFondo,
                            focusedContainerColor = Blanco,
                            unfocusedContainerColor = Blanco,
                            focusedTextColor = TextoOscuro,
                            unfocusedTextColor = TextoOscuro,
                            cursorColor = RosaPrincipal
                        )
                    )
                }
            }

            // Recetas de la semana
            item {
                Text(
                    text = "Recetas de la semana",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = TextoOscuro
                )
            }

            item {
                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(listaRecetas.take(5)) { receta ->
                        Card(
                            modifier = Modifier
                                .width(150.dp)
                                .clickable {
                                    if (receta.id.isNotBlank()) {
                                        onRecipeClick(receta.id)
                                    }
                                },
                            shape = RoundedCornerShape(16.dp),
                            colors = CardDefaults.cardColors(containerColor = Blanco),
                            elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
                        ) {
                            val imagen = imagenLocal(receta.imagenurl)

                            Column {
                                if (imagen != null) {
                                    Image(
                                        painter = imagen,
                                        contentDescription = receta.nombre,
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .height(105.dp),
                                        contentScale = ContentScale.Crop
                                    )
                                } else {
                                    Box(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .height(105.dp)
                                            .background(GrisSuave),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Text("Sin imagen", color = TextoOscuro)
                                    }
                                }

                                Text(
                                    text = receta.nombre,
                                    modifier = Modifier.padding(10.dp),
                                    fontWeight = FontWeight.Bold,
                                    color = TextoOscuro,
                                    maxLines = 1
                                )
                            }
                        }
                    }
                }
            }

            // Categorías
            item {
                Text(
                    text = "Categorías",
                    fontWeight = FontWeight.Bold,
                    color = TextoOscuro,
                    style = MaterialTheme.typography.titleMedium
                )

                Spacer(modifier = Modifier.height(8.dp))



                Column(
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        FilterChip(
                            selected = categoria == "Mexicana",
                            onClick = { categoria = if (categoria == "Mexicana") "" else "Mexicana" },
                            label = { Text("Mexicana") },
                            colors = chipColors
                        )

                        FilterChip(
                            selected = categoria == "Argentina",
                            onClick = { categoria = if (categoria == "Argentina") "" else "Argentina" },
                            label = { Text("Argentina") },
                            colors = chipColors
                        )

                        FilterChip(
                            selected = categoria == "Saludable",
                            onClick = { categoria = if (categoria == "Saludable") "" else "Saludable" },
                            label = { Text("Saludable") },
                            colors = chipColors
                        )
                    }

                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        FilterChip(
                            selected = categoria == "Italiana",
                            onClick = { categoria = if (categoria == "Italiana") "" else "Italiana" },
                            label = { Text("Italiana") },
                            colors = chipColors
                        )

                        FilterChip(
                            selected = categoria == "Japonesa",
                            onClick = { categoria = if (categoria == "Japonesa") "" else "Japonesa" },
                            label = { Text("Japonesa") },
                            colors = chipColors
                        )
                    }
                }
            }

            // Dificultad
            item {
                Text(
                    text = "Dificultad",
                    fontWeight = FontWeight.Bold,
                    color = TextoOscuro,
                    style = MaterialTheme.typography.titleMedium
                )

                Spacer(modifier = Modifier.height(8.dp))

                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    FilterChip(
                        selected = dificultad == "Fácil",
                        onClick = { dificultad = if (dificultad == "Fácil") "" else "Fácil" },
                        label = { Text("Fácil") },
                                colors = chipColors
                    )

                    FilterChip(
                        selected = dificultad == "Media",
                        onClick = { dificultad = if (dificultad == "Media") "" else "Media" },
                        label = { Text("Media")},
                            colors = chipColors

                    )

                    FilterChip(
                        selected = dificultad == "Difícil",
                        onClick = { dificultad = if (dificultad == "Difícil") "" else "Difícil" },
                        label = { Text("Difícil") },
                        colors = chipColors
                    )
                }
            }

            // Tiempo máximo
            item {
                Text(
                    text = "Tiempo máximo",
                    fontWeight = FontWeight.Bold,
                    color = TextoOscuro,
                    style = MaterialTheme.typography.titleMedium
                )

                Slider(
                    value = tiempoMaximo.toFloat(),
                    onValueChange = { tiempoMaximo = it.toInt() },
                    valueRange = 0f..120f
                )

                Text(
                    text = if (tiempoMaximo == 0) "Sin límite" else "$tiempoMaximo minutos",
                    color = TextoOscuro
                )
            }

            // Botón quitar filtros + título resultados
            item {
                Button(
                    onClick = {
                        busqueda = ""
                        categoria = ""
                        dificultad = ""
                        tiempoMaximo = 0
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = RosaPrincipal),
                    shape = RoundedCornerShape(18.dp)
                ) {
                    Text("Quitar filtros", color = Blanco)
                }

                Spacer(modifier = Modifier.height(12.dp))

                Text(
                    text = "Resultados",
                    fontWeight = FontWeight.Bold,
                    color = TextoOscuro,
                    style = MaterialTheme.typography.titleLarge
                )
            }

            // Estado de carga / error / vacío / lista
            if (cargando && listaRecetas.isEmpty()) {
                item {
                    Box(
                        modifier = Modifier.fillMaxWidth(),
                        contentAlignment = Alignment.Center
                    ) {
                        CircularProgressIndicator(color = RosaPrincipal)
                    }
                }
            } else if (error.isNotEmpty() && listaRecetas.isEmpty()) {
                item {
                    Text(
                        text = error,
                        color = TextoOscuro
                    )
                }
            } else if (!cargando && error.isEmpty() && recetasFiltradas.isEmpty()) {
                item {
                    Text(
                        text = "No se encontró recetas",
                        color = TextoOscuro
                    )
                }
            } else {
                items(recetasFiltradas) { receta ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable {
                                if (receta.id.isNotBlank()) {
                                    onRecipeClick(receta.id)
                                }
                            },
                        shape = RoundedCornerShape(20.dp),
                        colors = CardDefaults.cardColors(containerColor = Blanco),
                        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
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
                                    modifier = Modifier.size(105.dp),
                                    contentScale = ContentScale.Crop
                                )
                            } else {
                                Box(
                                    modifier = Modifier
                                        .size(105.dp)
                                        .background(GrisSuave),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text("Sin imagen", color = TextoOscuro)
                                }
                            }

                            Spacer(modifier = Modifier.width(12.dp))

                            Column(
                                modifier = Modifier.weight(1f)
                            ) {
                                Text(
                                    text = receta.nombre,
                                    fontWeight = FontWeight.Bold,
                                    color = TextoOscuro,
                                    style = MaterialTheme.typography.titleMedium
                                )

                                Spacer(modifier = Modifier.height(4.dp))

                                Text(
                                    text = receta.descripcion,
                                    color = TextoOscuro.copy(alpha = 0.75f),
                                    style = MaterialTheme.typography.bodySmall,
                                    maxLines = 2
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
                                        label = { Text(receta.dificultad) },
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

            if (!estaAutenticado) {
                item {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(containerColor = RosaPrincipal),
                        shape = RoundedCornerShape(16.dp)
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(10.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "¿Todavía no tienes cuenta? Únete!",
                                color = Blanco,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.weight(1f)
                            )

                            Button(
                                onClick = { navController.navigate("login") },
                                colors = ButtonDefaults.buttonColors(containerColor = Blanco),
                                shape = RoundedCornerShape(14.dp)
                            ) {
                                Text(
                                    text = "Iniciar",
                                    color = RosaPrincipal
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

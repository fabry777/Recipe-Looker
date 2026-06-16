package com.example.apprecetas

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.Image
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.google.firebase.firestore.FirebaseFirestore

@Composable
fun ProfileScreen(
    navController: NavController,
    authViewModel: AuthViewModel,
    favoritesViewModel: FavoritesViewModel,
    recipeViewModel: RecipeViewModel
) {
    val usuario = authViewModel.usuarioActual()
    val db = FirebaseFirestore.getInstance()

    var nombre by remember { mutableStateOf("Usuario") }
    var favoritosIds by remember { mutableStateOf<Set<String>>(emptySet()) }

    LaunchedEffect(Unit) {
        val uid = usuario?.uid

        if (uid != null) {
            db.collection("usuarios")
                .document(uid)
                .get()
                .addOnSuccessListener { doc ->
                    nombre = doc.getString("nombre") ?: "Usuario"
                }

            db.collection("usuarios")
                .document(uid)
                .collection("favoritos")
                .get()
                .addOnSuccessListener { resultado ->
                    favoritosIds = resultado.documents.map { it.id }.toSet()
                }

            if (recipeViewModel.recetas.isEmpty()) {
                recipeViewModel.cargarRecetas()
            }
        }
    }

    val recetasGuardadas = recipeViewModel.recetas.filter {
        favoritosIds.contains(it.id)
    }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(RosaFondo),
        contentPadding = PaddingValues(18.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Start
            ) {
                IconButton(onClick = { navController.popBackStack() }) {
                    Icon(
                        Icons.Default.ArrowBack,
                        contentDescription = "Volver",
                        tint = TextoOscuro
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            Surface(
                modifier = Modifier.size(120.dp),
                shape = CircleShape,
                color = RosaPrincipal
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Text(
                        text = nombre.firstOrNull()?.uppercase() ?: "U",
                        color = Blanco,
                        style = MaterialTheme.typography.headlineLarge,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = nombre,
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
                color = TextoOscuro
            )

            Text(
                text = usuario?.email ?: "@usuario",
                color = RosaOscuro,
                style = MaterialTheme.typography.bodyMedium
            )

            Spacer(modifier = Modifier.height(18.dp))

            Row(
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Button(
                    onClick = { navController.navigate("editProfile") },
                    colors = ButtonDefaults.buttonColors(containerColor = RosaPrincipal),
                    shape = RoundedCornerShape(10.dp)
                ) {
                    Text("Editar perfil", color = Blanco)
                }

                Button(
                    onClick = {
                        favoritesViewModel.limpiarEstado()
                        authViewModel.cerrarSesion()
                        navController.navigate("home") {
                            popUpTo("home") { inclusive = true }
                        }
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = RosaPrincipal),
                    shape = RoundedCornerShape(10.dp)
                ) {
                    Text("Cerrar sesión", color = Blanco)
                }
            }

            Spacer(modifier = Modifier.height(18.dp))

            Text(
                text = "Mis recetas",
                fontWeight = FontWeight.Bold,
                color = TextoOscuro,
                style = MaterialTheme.typography.titleLarge
            )
        }

        if (recetasGuardadas.isEmpty()) {
            item {
                Text(
                    text = "No tienes recetas guardadas.",
                    color = TextoOscuro
                )
            }
        } else {
            items(recetasGuardadas) { receta ->
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(14.dp),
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
                                modifier = Modifier
                                    .size(90.dp)
                                    .clip(RoundedCornerShape(10.dp)),
                                contentScale = ContentScale.Crop
                            )
                        }

                        Spacer(modifier = Modifier.width(10.dp))

                        Column(
                            modifier = Modifier.weight(1f)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(
                                    text = receta.nombre,
                                    fontWeight = FontWeight.Bold,
                                    color = TextoOscuro
                                )

                                Icon(
                                    Icons.Default.Favorite,
                                    contentDescription = "Favorito",
                                    tint = RosaOscuro,
                                    modifier = Modifier.size(18.dp)
                                )
                            }

                            Spacer(modifier = Modifier.height(4.dp))

                            Text(
                                text = receta.descripcion,
                                maxLines = 2,
                                style = MaterialTheme.typography.bodySmall,
                                color = TextoOscuro.copy(alpha = 0.75f)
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
    }
}
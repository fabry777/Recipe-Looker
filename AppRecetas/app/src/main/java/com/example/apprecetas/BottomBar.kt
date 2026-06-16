package com.example.apprecetas

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.navigation.NavController

@Composable
fun BottomBar(
    navController: NavController,
    estaAutenticado: Boolean
) {
    NavigationBar(
        containerColor = Blanco
    ) {
        NavigationBarItem(
            selected = false,
            onClick = { navController.navigate("home") },
            icon = { Icon(Icons.Default.Home, contentDescription = "Inicio") },
            label = { Text("Inicio") }
        )

        NavigationBarItem(
            selected = false,
            onClick = {
                if (estaAutenticado) {
                    navController.navigate("savedRecipes")
                } else {
                    navController.navigate("login")
                }
            },
            icon = { Icon(Icons.Default.Bookmark, contentDescription = "Guardadas") },
            label = { Text("Guardadas") }
        )

        NavigationBarItem(
            selected = false,
            onClick = {
                if (estaAutenticado) {
                    navController.navigate("profile")
                } else {
                    navController.navigate("login")
                }
            },
            icon = { Icon(Icons.Default.Person, contentDescription = "Perfil") },
            label = { Text("Perfil") }
        )

        NavigationBarItem(
            selected = false,
            onClick = { navController.navigate("about") },
            icon = { Icon(Icons.Default.Info, contentDescription = "Acerca") },
            label = { Text("Acerca") }
        )
    }
}
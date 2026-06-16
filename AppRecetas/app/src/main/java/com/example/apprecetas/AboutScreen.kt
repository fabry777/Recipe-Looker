package com.example.apprecetas

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.Image
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@Composable
fun AboutScreen(navController: NavController) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(RosaFondo)
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(28.dp),
            colors = CardDefaults.cardColors(containerColor = Blanco),
            elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
        ) {
            Column(
                modifier = Modifier.padding(26.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Image(
                    painter = painterResource(id = R.drawable.recipe_looker_logo),
                    contentDescription = "Logo Recipe Looker",
                    modifier = Modifier.size(120.dp)
                )

                Text(
                    text = "Recipe Looker",
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.Bold,
                    color = RosaOscuro
                )

                Text(
                    text = "Versión 1.0",
                    color = TextoOscuro
                )

                Spacer(modifier = Modifier.height(20.dp))

                Text(
                    text = "Aplicación móvil desarrollada para buscar, filtrar y guardar recetas de forma rápida y sencilla.",
                    color = TextoOscuro
                )

                Spacer(modifier = Modifier.height(18.dp))

                Text(
                    text = "Funciones principales",
                    fontWeight = FontWeight.Bold,
                    color = RosaOscuro
                )

                Spacer(modifier = Modifier.height(10.dp))

                FuncionItem("Buscar recetas")
                FuncionItem("Filtrar por categoría")
                FuncionItem("Ver detalles de preparación")
                FuncionItem("Guardar recetas favoritas")
                FuncionItem("Perfil de usuario")

                Spacer(modifier = Modifier.height(20.dp))

                Text(
                    text = "Desarrollado por",
                    fontWeight = FontWeight.Bold,
                    color = RosaOscuro
                )

                Text(
                    text = "Wholsoms Group",
                    color = TextoOscuro
                )

                Spacer(modifier = Modifier.height(22.dp))

                Button(
                    onClick = { navController.popBackStack() },
                    shape = RoundedCornerShape(18.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = RosaPrincipal)
                ) {
                    Text("Volver", color = Blanco)
                }
            }
        }
    }
}

@Composable
fun FuncionItem(texto: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 3.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = Icons.Default.CheckCircle,
            contentDescription = null,
            tint = RosaOscuro,
            modifier = Modifier.size(18.dp)
        )

        Spacer(modifier = Modifier.width(8.dp))

        Text(
            text = texto,
            color = TextoOscuro,
            style = MaterialTheme.typography.bodyMedium
        )
    }
}
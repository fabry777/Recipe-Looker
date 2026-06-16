package com.example.apprecetas

import androidx.compose.runtime.Composable
import androidx.compose.ui.res.painterResource

@Composable
fun imagenLocal(nombre: String) = when (nombre) {
    "pizza" -> painterResource(id = R.drawable.pizza)
    "ramen" -> painterResource(id = R.drawable.ramen)
    "tacos" -> painterResource(id = R.drawable.tacos)
    "ensalada" -> painterResource(id = R.drawable.ensalada)
    else -> null
}
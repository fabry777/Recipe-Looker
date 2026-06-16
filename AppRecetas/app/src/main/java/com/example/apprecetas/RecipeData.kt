package com.example.apprecetas

data class Receta(
    val id: String = "",
    val nombre: String = "",
    val descripcion: String = "",
    val categoria: String = "",
    val tiempo: Long = 0,
    val dificultad: String = "",
    val ingredientes: List<String> = emptyList(),
    val pasos: List<String> = emptyList(),
    val porciones: Long = 0,
    val imagenurl: String = ""
)
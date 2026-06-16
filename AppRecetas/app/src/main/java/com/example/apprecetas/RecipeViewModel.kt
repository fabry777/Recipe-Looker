package com.example.apprecetas

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.google.firebase.firestore.FirebaseFirestore

class RecipeViewModel : ViewModel() {

    private val db = FirebaseFirestore.getInstance()

    var recetas by mutableStateOf<List<Receta>>(emptyList())
        private set

    var cargandoRecetas by mutableStateOf(false)
        private set

    var recetaSeleccionada by mutableStateOf<Receta?>(null)
        private set

    var cargandoDetalle by mutableStateOf(false)
        private set

    var error by mutableStateOf("")
        private set

    fun cargarRecetas() {
        cargandoRecetas = true
        error = ""

        db.collection("recetas")
            .get()
            .addOnSuccessListener { resultado ->
                recetas = resultado.documents.mapNotNull { documento ->
                    documento.toObject(Receta::class.java)?.copy(id = documento.id)
                }
                cargandoRecetas = false
            }
            .addOnFailureListener {
                error = "No se pudieron cargar las recetas"
                cargandoRecetas = false
            }
    }

    fun cargarRecetaPorId(recipeId: String) {
        if (recipeId.isEmpty()) return

        cargandoDetalle = true
        recetaSeleccionada = null
        error = ""

        db.collection("recetas").document(recipeId).get()
            .addOnSuccessListener { documento ->
                if (documento.exists()) {
                    recetaSeleccionada = documento.toObject(Receta::class.java)?.copy(id = documento.id)
                } else {
                    error = "La receta no existe"
                }
                cargandoDetalle = false
            }
            .addOnFailureListener {
                error = "Error al cargar el detalle de la receta"
                cargandoDetalle = false
            }
    }
}
package com.example.apprecetas

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FieldValue
import com.google.firebase.firestore.FirebaseFirestore

class FavoritesViewModel : ViewModel() {

    private val db = FirebaseFirestore.getInstance()
    private val auth = FirebaseAuth.getInstance()

    var favoritosIds by mutableStateOf<Set<String>>(emptySet())
        private set

    var cargandoFavoritos by mutableStateOf(false)
        private set

    var errorFavoritos by mutableStateOf("")
        private set

    var operacionesEnCurso by mutableStateOf<Set<String>>(emptySet())
        private set

    fun cargarFavoritos() {
        val uid = auth.currentUser?.uid
        
        favoritosIds = emptySet()
        errorFavoritos = ""
        
        if (uid == null) {
            cargandoFavoritos = false
            errorFavoritos = "No hay un usuario autenticado."
            return
        }

        cargandoFavoritos = true

        db.collection("usuarios")
            .document(uid)
            .collection("favoritos")
            .get()
            .addOnSuccessListener { resultado ->
                favoritosIds = resultado.documents.map { it.id }.toSet()
                cargandoFavoritos = false
            }
            .addOnFailureListener {
                errorFavoritos = "No se pudieron cargar las recetas guardadas."
                cargandoFavoritos = false
            }
    }

    fun esFavorita(recetaId: String): Boolean {
        if (recetaId.isBlank()) return false
        return favoritosIds.contains(recetaId)
    }

    fun estaProcesando(recetaId: String): Boolean {
        return operacionesEnCurso.contains(recetaId)
    }

    fun guardarFavorito(recetaId: String) {
        if (recetaId.isBlank() || estaProcesando(recetaId)) return
        val uid = auth.currentUser?.uid ?: run {
            errorFavoritos = "No hay un usuario autenticado."
            return
        }

        operacionesEnCurso = operacionesEnCurso + recetaId

        val datos = hashMapOf(
            "recetaId" to recetaId,
            "fechaGuardado" to FieldValue.serverTimestamp()
        )

        db.collection("usuarios")
            .document(uid)
            .collection("favoritos")
            .document(recetaId)
            .set(datos)
            .addOnSuccessListener {
                favoritosIds = favoritosIds + recetaId
                errorFavoritos = ""
                operacionesEnCurso = operacionesEnCurso - recetaId
            }
            .addOnFailureListener {
                errorFavoritos = "No se pudo guardar la receta."
                operacionesEnCurso = operacionesEnCurso - recetaId
            }
    }

    fun eliminarFavorito(recetaId: String) {
        if (recetaId.isBlank() || estaProcesando(recetaId)) return
        val uid = auth.currentUser?.uid ?: run {
            errorFavoritos = "No hay un usuario autenticado."
            return
        }

        operacionesEnCurso = operacionesEnCurso + recetaId

        db.collection("usuarios")
            .document(uid)
            .collection("favoritos")
            .document(recetaId)
            .delete()
            .addOnSuccessListener {
                favoritosIds = favoritosIds - recetaId
                errorFavoritos = ""
                operacionesEnCurso = operacionesEnCurso - recetaId
            }
            .addOnFailureListener {
                errorFavoritos = "No se pudo eliminar la receta guardada."
                operacionesEnCurso = operacionesEnCurso - recetaId
            }
    }

    fun alternarFavorito(recetaId: String) {
        if (esFavorita(recetaId)) {
            eliminarFavorito(recetaId)
        } else {
            guardarFavorito(recetaId)
        }
    }

    fun limpiarEstado() {
        favoritosIds = emptySet()
        operacionesEnCurso = emptySet()
        errorFavoritos = ""
        cargandoFavoritos = false
    }
}
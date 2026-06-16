package com.example.apprecetas

import androidx.lifecycle.ViewModel
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

class AuthViewModel : ViewModel() {

    private val auth = FirebaseAuth.getInstance()
    private val db = FirebaseFirestore.getInstance()

    fun usuarioActual() = auth.currentUser

    fun registrar(
        nombre: String,
        correo: String,
        password: String,
        onSuccess: () -> Unit,
        onError: (String) -> Unit
    ) {
        auth.createUserWithEmailAndPassword(correo.trim(), password.trim())            .addOnSuccessListener { resultado ->

                val uid = resultado.user?.uid

                if (uid == null) {
                    onError("No se pudo obtener UID")
                    return@addOnSuccessListener
                }

                val usuario = hashMapOf(
                    "uid" to uid,
                    "nombre" to nombre,
                    "correo" to correo.trim()                )

                db.collection("usuarios")
                    .document(uid)
                    .set(usuario)
                    .addOnSuccessListener {
                        onSuccess()
                    }
                    .addOnFailureListener {
                        onError("Firestore falló: ${it.message}")
                    }
            }
            .addOnFailureListener {
                onError("Auth falló: ${it.message}")
            }
    }

    fun login(
        correo: String,
        password: String,
        onSuccess: () -> Unit,
        onError: (String) -> Unit
    ) {
        auth.signInWithEmailAndPassword(correo, password)
            .addOnSuccessListener {
                onSuccess()
            }
            .addOnFailureListener {
                onError(it.message ?: "Error al iniciar sesión")
            }
    }

    fun cerrarSesion() {
        auth.signOut()
    }
}
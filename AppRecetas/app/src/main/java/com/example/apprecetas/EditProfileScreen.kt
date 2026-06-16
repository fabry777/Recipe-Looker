package com.example.apprecetas

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Save
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

@Composable
fun EditProfileScreen(
    navController: NavController
) {
    val auth = FirebaseAuth.getInstance()
    val db = FirebaseFirestore.getInstance()
    val usuario = auth.currentUser

    var nombre by remember { mutableStateOf("") }
    var mensaje by remember { mutableStateOf("") }

    LaunchedEffect(Unit) {
        val uid = usuario?.uid
        if (uid != null) {
            db.collection("usuarios")
                .document(uid)
                .get()
                .addOnSuccessListener { doc ->
                    nombre = doc.getString("nombre") ?: ""
                }
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(RosaFondo)
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(30.dp))

        Text(
            text = "Editar perfil",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold,
            color = TextoOscuro
        )

        Spacer(modifier = Modifier.height(24.dp))

        OutlinedTextField(
            value = nombre,
            onValueChange = { nombre = it },
            label = { Text("Nombre de usuario") },
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = RosaPrincipal,
                unfocusedBorderColor = Blanco,
                focusedContainerColor = Blanco,
                unfocusedContainerColor = Blanco,
                focusedTextColor = TextoOscuro,
                unfocusedTextColor = TextoOscuro,
                focusedLabelColor = RosaOscuro,
                unfocusedLabelColor = TextoOscuro,
                cursorColor = RosaPrincipal
            )
        )

        Spacer(modifier = Modifier.height(12.dp))

        Text(
            text = usuario?.email ?: "",
            color = TextoOscuro
        )

        if (mensaje.isNotEmpty()) {
            Spacer(modifier = Modifier.height(10.dp))
            Text(mensaje, color = RosaOscuro)
        }

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = {
                val uid = usuario?.uid

                if (uid == null) {
                    mensaje = "No hay usuario iniciado"
                    return@Button
                }

                if (nombre.isBlank()) {
                    mensaje = "El nombre no puede estar vacío"
                    return@Button
                }

                db.collection("usuarios")
                    .document(uid)
                    .update("nombre", nombre)
                    .addOnSuccessListener {
                        mensaje = "Perfil actualizado"
                    }
                    .addOnFailureListener {
                        mensaje = "No se pudo actualizar el perfil"
                    }
            },
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = ButtonDefaults.buttonColors(containerColor = RosaPrincipal)
        ) {
            Icon(Icons.Default.Save, contentDescription = null)
            Spacer(modifier = Modifier.width(8.dp))
            Text("Guardar cambios")
        }

        Spacer(modifier = Modifier.height(10.dp))

        OutlinedButton(
            onClick = { navController.popBackStack() },
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp)
        ) {
            Icon(Icons.Default.ArrowBack, contentDescription = null)
            Spacer(modifier = Modifier.width(8.dp))
            Text("Volver")
        }
    }
}
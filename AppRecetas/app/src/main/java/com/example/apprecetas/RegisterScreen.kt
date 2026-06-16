package com.example.apprecetas

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.compose.foundation.Image
import androidx.compose.ui.res.painterResource
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
@Composable
fun RegisterScreen(
    navController: NavController,
    authViewModel: AuthViewModel
) {
    var nombre by remember { mutableStateOf("") }
    var correo by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var repetirPassword by remember { mutableStateOf("") }
    var error by remember { mutableStateOf("") }

    var verPassword by remember { mutableStateOf(false) }
    var verRepetirPassword by remember { mutableStateOf(false) }

    val tieneMayuscula = password.any { it.isUpperCase() }
    val tieneMinuscula = password.any { it.isLowerCase() }
    val tieneNumero = password.any { it.isDigit() }
    val tieneEspecial = password.any { !it.isLetterOrDigit() }
    val tieneLongitud = password.length >= 8

    val passwordValida =
        tieneMayuscula &&
                tieneMinuscula &&
                tieneNumero &&
                tieneEspecial &&
                tieneLongitud

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(RosaFondo)
            .verticalScroll(rememberScrollState())
            .padding(28.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Image(
            painter = painterResource(R.drawable.recipe_looker_logo),
            contentDescription = "Recipe Looker",
            modifier = Modifier.size(150.dp)
        )
        Text(
            text = "Recipe Looker",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold,
            color = TextoOscuro
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text("Regístrate", color = TextoOscuro)

        Spacer(modifier = Modifier.height(20.dp))
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(
                containerColor = Blanco
            ),
            elevation = CardDefaults.cardElevation(
                defaultElevation = 8.dp
            )
        ) {
            Column(
                modifier = Modifier.padding(20.dp)
            ) {
                OutlinedTextField(
                    value = nombre,
                    onValueChange = { nombre = it },
                    label = { Text("Nombre de usuario") },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = RosaPrincipal,
                        unfocusedBorderColor = RosaOscuro,
                        focusedContainerColor = Blanco,
                        unfocusedContainerColor = Blanco,

                        focusedTextColor = TextoOscuro,
                        unfocusedTextColor = TextoOscuro,

                        focusedLabelColor = RosaOscuro,
                        unfocusedLabelColor = TextoOscuro,

                        focusedPlaceholderColor = TextoOscuro,
                        unfocusedPlaceholderColor = TextoOscuro,

                        cursorColor = RosaPrincipal
                    )

                )

                Spacer(modifier = Modifier.height(10.dp))

                OutlinedTextField(
                    value = correo,
                    onValueChange = { correo = it },
                    label = { Text("Correo electrónico") },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = RosaPrincipal,
                        unfocusedBorderColor = RosaOscuro,
                        focusedContainerColor = Blanco,
                        unfocusedContainerColor = Blanco,

                        focusedTextColor = TextoOscuro,
                        unfocusedTextColor = TextoOscuro,

                        focusedLabelColor = RosaOscuro,
                        unfocusedLabelColor = TextoOscuro,

                        focusedPlaceholderColor = TextoOscuro,
                        unfocusedPlaceholderColor = TextoOscuro,

                        cursorColor = RosaPrincipal
                    )

                )

                Spacer(modifier = Modifier.height(10.dp))

                OutlinedTextField(
                    value = password,
                    onValueChange = { password = it },
                    label = { Text("Contraseña") },
                    visualTransformation = if (verPassword) {
                        VisualTransformation.None
                    } else {
                        PasswordVisualTransformation()
                    },
                    trailingIcon = {
                        IconButton(onClick = { verPassword = !verPassword }) {
                            Icon(
                                imageVector = if (verPassword) {
                                    Icons.Default.VisibilityOff
                                } else {
                                    Icons.Default.Visibility
                                },
                                contentDescription = "Ver contraseña"
                            )
                        }
                    },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = RosaPrincipal,
                        unfocusedBorderColor = RosaOscuro,
                        focusedContainerColor = Blanco,
                        unfocusedContainerColor = Blanco,

                        focusedTextColor = TextoOscuro,
                        unfocusedTextColor = TextoOscuro,

                        focusedLabelColor = RosaOscuro,
                        unfocusedLabelColor = TextoOscuro,

                        focusedPlaceholderColor = TextoOscuro,
                        unfocusedPlaceholderColor = TextoOscuro,

                        cursorColor = RosaPrincipal
                    )

                )

                Spacer(modifier = Modifier.height(10.dp))

                OutlinedTextField(
                    value = repetirPassword,
                    onValueChange = { repetirPassword = it },
                    label = { Text("Repetir contraseña") },
                    visualTransformation = if (verRepetirPassword) {
                        VisualTransformation.None
                    } else {
                        PasswordVisualTransformation()
                    },
                    trailingIcon = {
                        IconButton(onClick = { verRepetirPassword = !verRepetirPassword }) {
                            Icon(
                                imageVector = if (verRepetirPassword) {
                                    Icons.Default.VisibilityOff
                                } else {
                                    Icons.Default.Visibility
                                },
                                contentDescription = "Ver contraseña repetida"
                            )
                        }
                    },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = RosaPrincipal,
                        unfocusedBorderColor = RosaOscuro,
                        focusedContainerColor = Blanco,
                        unfocusedContainerColor = Blanco,

                        focusedTextColor = TextoOscuro,
                        unfocusedTextColor = TextoOscuro,

                        focusedLabelColor = RosaOscuro,
                        unfocusedLabelColor = TextoOscuro,

                        focusedPlaceholderColor = TextoOscuro,
                        unfocusedPlaceholderColor = TextoOscuro,

                        cursorColor = RosaPrincipal
                    )

                )

                Spacer(modifier = Modifier.height(10.dp))

                Text("Requisitos de contraseña:", fontWeight = FontWeight.Bold, color = TextoOscuro)
                Text(if (tieneLongitud) "✅ Mínimo 8 caracteres" else "❌ Mínimo 8 caracteres", color = TextoOscuro)
                Text(if (tieneMayuscula) "✅ Una mayúscula" else "❌ Una mayúscula", color = TextoOscuro)
                Text(if (tieneMinuscula) "✅ Una minúscula" else "❌ Una minúscula", color = TextoOscuro)
                Text(if (tieneNumero) "✅ Un número" else "❌ Un número", color = TextoOscuro)
                Text(if (tieneEspecial) "✅ Un carácter especial" else "❌ Un carácter especial", color = TextoOscuro)

                if (error.isNotEmpty()) {
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(error, color = MaterialTheme.colorScheme.error)
                }

                Spacer(modifier = Modifier.height(18.dp))

                Button(
                    onClick = {
                        error = "Validando datos..."

                        if (nombre.isBlank()) {
                            error = "El nombre está vacío"
                            return@Button
                        }

                        if (correo.isBlank()) {
                            error = "El correo está vacío"
                            return@Button
                        }

                        if (password.isBlank()) {
                            error = "La contraseña está vacía"
                            return@Button
                        }

                        if (repetirPassword.isBlank()) {
                            error = "Debes repetir la contraseña"
                            return@Button
                        }

                        if (password != repetirPassword) {
                            error = "Las contraseñas no coinciden"
                            return@Button
                        }

                        error = "Enviando a Firebase..."

                        authViewModel.registrar(
                            nombre = nombre,
                            correo = correo.trim(),
                            password = password,
                            onSuccess = {
                                error = "Cuenta creada correctamente"
                                navController.navigate("home") {
                                    popUpTo("register") { inclusive = true }
                                }
                            },
                            onError = {
                                error = "ERROR FIREBASE: $it"
                            }
                        )
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp),
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = RosaPrincipal)
                ) {
                    Text("Registrarme", color = Blanco)
                }

                TextButton(
                    onClick = {
                        // Evita crear múltiples pantallas login repetidas
                        navController.navigate("login") {
                            popUpTo("login") { inclusive = true }
                        }
                    }
                ) {
                    Text("Ya tengo cuenta", color = RosaOscuro)
                }
            }
        }
    }
}
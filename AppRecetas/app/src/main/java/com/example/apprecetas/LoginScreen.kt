package com.example.apprecetas

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.compose.ui.res.painterResource
@Composable
fun LoginScreen(
    navController: NavController,
    authViewModel: AuthViewModel
) {
    var correo by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var error by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(RosaFondo)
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

        Text("Inicia sesión", color = TextoOscuro)

        Spacer(modifier = Modifier.height(24.dp))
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
                    visualTransformation = PasswordVisualTransformation(),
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

                if (error.isNotEmpty()) {
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(error, color = MaterialTheme.colorScheme.error)
                }

                Spacer(modifier = Modifier.height(18.dp))

                Button(
                    onClick = {
                        if (correo.isBlank() || password.isBlank()) {
                            error = "Completa todos los campos"
                        } else {
                            authViewModel.login(
                                correo,
                                password,
                                onSuccess = {
                                    navController.navigate("home") {
                                        popUpTo("login") { inclusive = true }
                                    }
                                },
                                onError = { error = it }
                            )
                        }
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp),
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = RosaPrincipal)
                ) {
                    Text("Entrar", color = Blanco)
                }

                TextButton(
                    onClick = { navController.navigate("register") }
                ) {
                    Text("Crear cuenta", color = RosaOscuro)
                }
            }
        }
    }
}
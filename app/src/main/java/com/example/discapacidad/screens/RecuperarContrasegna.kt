package com.example.discapacidad.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.*
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RecuperarContrasegna(navController: NavController) {
    var email by remember { mutableStateOf("") }
    var message by remember { mutableStateOf("") }
    var isSuccess by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp)
            .verticalScroll(rememberScrollState())
            .semantics {
                contentDescription = "Pantalla para recuperar contraseña olvidada"
            },
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Icon(
            Icons.Default.VpnKey,
            contentDescription = "Icono de recuperación de contraseña",
            modifier = Modifier
                .size(64.dp)
                .padding(bottom = 24.dp),
            tint = MaterialTheme.colorScheme.primary
        )

        Text(
            text = "Recuperar Contraseña",
            style = MaterialTheme.typography.headlineLarge,
            modifier = Modifier
                .padding(bottom = 16.dp)
                .semantics {
                    contentDescription = "Título: Recuperar Contraseña de la aplicación"
                }
        )

        Text(
            text = "Ingrese su correo electrónico para recibir un código de recuperación.",
            style = MaterialTheme.typography.bodyMedium,
            modifier = Modifier
                .padding(bottom = 24.dp)
                .semantics {
                    contentDescription = "Instrucciones para recuperar contraseña"
                }
        )

        OutlinedTextField(
            value = email,
            onValueChange = {
                email = it
                message = ""
            },
            label = { Text("Correo electrónico") },
            leadingIcon = {
                Icon(Icons.Default.Email, contentDescription = "Icono de correo")
            },
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 16.dp)
                .semantics {
                    contentDescription = "Campo para ingresar correo electrónico"
                },
            singleLine = true,
            placeholder = { Text("ejemplo@correo.com") }
        )

        if (message.isNotEmpty()) {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 16.dp),
                colors = CardDefaults.cardColors(
                    containerColor = if (isSuccess)
                        MaterialTheme.colorScheme.primaryContainer
                    else
                        MaterialTheme.colorScheme.errorContainer
                )
            ) {
                Text(
                    text = message,
                    modifier = Modifier
                        .padding(16.dp)
                        .semantics {
                            contentDescription = if (isSuccess) "Éxito: $message" else "Error: $message"
                            liveRegion = LiveRegionMode.Assertive
                        },
                    color = if (isSuccess)
                        MaterialTheme.colorScheme.onPrimaryContainer
                    else
                        MaterialTheme.colorScheme.onErrorContainer
                )
            }
        }

        Button(
            onClick = {
                when {
                    email.trim().isEmpty() -> {
                        message = "Por favor ingrese su correo electrónico"
                        isSuccess = false
                    }
                    !email.contains("@") -> {
                        message = "Ingrese un correo electrónico válido"
                        isSuccess = false
                    }
                    else -> {
                        message = "✓ Se ha enviado un código de recuperación a su correo electrónico"
                        isSuccess = true
                    }
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 16.dp)
                .semantics {
                    contentDescription = "Enviar código de recuperación al correo"
                },
            contentPadding = PaddingValues(16.dp)
        ) {
            Icon(
                Icons.Default.Send,
                contentDescription = null,
                modifier = Modifier.padding(end = 8.dp)
            )
            Text(
                "Enviar Código",
                style = MaterialTheme.typography.labelLarge
            )
        }

        // Botón para volver al login
        TextButton(
            onClick = { navController.popBackStack() },
            modifier = Modifier.semantics {
                contentDescription = "Volver a la pantalla de inicio de sesión"
            }
        ) {
            Icon(
                Icons.Default.ArrowBack,
                contentDescription = null,
                modifier = Modifier.padding(end = 8.dp)
            )
            Text("Volver al inicio de sesión")
        }
    }
}
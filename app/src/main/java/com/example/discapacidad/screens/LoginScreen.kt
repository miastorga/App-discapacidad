package com.example.accessibilityapp.views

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
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.discapacidad.data.UserRepository

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LoginScreen(navController: NavController) {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var showPassword by remember { mutableStateOf(false) }
    var loginError by remember { mutableStateOf("") }
    var rememberMe by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp)
            .verticalScroll(rememberScrollState())
            .semantics {
                contentDescription = "Pantalla de inicio de sesión para personas con discapacidad visual"
            },
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Acceso Seguro",
            style = MaterialTheme.typography.headlineLarge,
            modifier = Modifier
                .padding(bottom = 32.dp)
                .semantics {
                    contentDescription = "Título principal: Acceso Seguro a la aplicación de accesibilidad"
                }
        )

        OutlinedTextField(
            value = email,
            onValueChange = {
                email = it
                loginError = ""
            },
            label = { Text("Correo electrónico") },
            leadingIcon = {
                Icon(
                    Icons.Default.Email,
                    contentDescription = "Icono de correo electrónico"
                )
            },
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 16.dp)
                .semantics {
                    contentDescription = "Campo para ingresar correo electrónico. Campo obligatorio."
                    stateDescription = if (email.isEmpty()) "Campo vacío" else "Campo completado"
                },
            singleLine = true,
            supportingText = {
                if (email.isNotEmpty() && !email.contains("@")) {
                    Text(
                        "Ingrese un correo válido",
                        color = MaterialTheme.colorScheme.error
                    )
                }
            }
        )

        OutlinedTextField(
            value = password,
            onValueChange = {
                password = it
                loginError = ""
            },
            label = { Text("Contraseña") },
            leadingIcon = {
                Icon(
                    Icons.Default.Lock,
                    contentDescription = "Icono de contraseña"
                )
            },
            trailingIcon = {
                IconButton(
                    onClick = { showPassword = !showPassword },
                    modifier = Modifier.semantics {
                        contentDescription = if (showPassword)
                            "Ocultar contraseña por seguridad"
                        else
                            "Mostrar contraseña"
                    }
                ) {
                    Icon(
                        if (showPassword) Icons.Default.VisibilityOff else Icons.Default.Visibility,
                        contentDescription = null
                    )
                }
            },
            visualTransformation = if (showPassword) VisualTransformation.None else PasswordVisualTransformation(),
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 16.dp)
                .semantics {
                    contentDescription = "Campo para ingresar contraseña. Campo obligatorio y privado."
                    stateDescription = if (password.isEmpty()) "Campo vacío" else "${password.length} caracteres ingresados"
                },
            singleLine = true
        )

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Checkbox(
                checked = rememberMe,
                onCheckedChange = { rememberMe = it },
                modifier = Modifier.semantics {
                    contentDescription = "Casilla para recordar sesión. " +
                            if (rememberMe) "Activada" else "Desactivada"
                }
            )
            Text(
                text = "Recordar mi sesión",
                modifier = Modifier
                    .padding(start = 8.dp)
                    .semantics {
                        contentDescription = "Mantener sesión iniciada en próximas visitas"
                    }
            )
        }

        if (loginError.isNotEmpty()) {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 16.dp),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.errorContainer
                )
            ) {
                Text(
                    text = loginError,
                    modifier = Modifier
                        .padding(16.dp)
                        .semantics {
                            contentDescription = "Error de inicio de sesión: $loginError"
                            liveRegion = LiveRegionMode.Assertive
                        },
                    color = MaterialTheme.colorScheme.onErrorContainer
                )
            }
        }

        Button(
            onClick = {
                when {
                    email.isEmpty() || password.isEmpty() -> {
                        loginError = "Por favor complete todos los campos obligatorios"
                    }
                    !email.contains("@") -> {
                        loginError = "Ingrese un correo electrónico válido"
                    }
                    password.length < 6 -> {
                        loginError = "La contraseña debe tener al menos 6 caracteres"
                    }
                    else -> {
                        val user = UserRepository.findUser(email, password)
                        if (user != null) {
                            navController.navigate("main") {
                                popUpTo("login") { inclusive = true }
                            }
                        } else {
                            loginError = "Credenciales incorrectas. Verifique su correo y contraseña."
                        }
                    }
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 24.dp)
                .semantics {
                    contentDescription = "Botón para iniciar sesión en la aplicación"
                },
            contentPadding = PaddingValues(16.dp)
        ) {
            Icon(
                Icons.Default.Login,
                contentDescription = null,
                modifier = Modifier.padding(end = 8.dp)
            )
            Text(
                "Iniciar Sesión",
                style = MaterialTheme.typography.labelLarge
            )
        }

        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            TextButton(
                onClick = { navController.navigate("register") },
                modifier = Modifier
                    .padding(bottom = 8.dp)
                    .semantics {
                        contentDescription = "Ir a pantalla de registro para crear nueva cuenta"
                    }
            ) {
                Icon(
                    Icons.Default.PersonAdd,
                    contentDescription = null,
                    modifier = Modifier.padding(end = 8.dp)
                )
                Text("Crear nueva cuenta")
            }

            TextButton(
                onClick = { navController.navigate("forgot_password") },
                modifier = Modifier.semantics {
                    contentDescription = "Ir a pantalla de recuperación de contraseña"
                }
            ) {
                Icon(
                    Icons.Default.VpnKey,
                    contentDescription = null,
                    modifier = Modifier.padding(end = 8.dp)
                )
                Text("¿Olvidó su contraseña?")
            }
        }
    }
}
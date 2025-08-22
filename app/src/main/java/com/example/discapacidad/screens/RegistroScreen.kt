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
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.discapacidad.models.User
import com.example.discapacidad.data.UserRepository


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RegistroScreen (navController: NavController) {
    var name by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var confirmPassword by remember { mutableStateOf("") }

    var showPassword by remember { mutableStateOf(false) }
    var registerError by remember { mutableStateOf("") }
    var registerSuccess by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp)
            .verticalScroll(rememberScrollState())
            .semantics {
                contentDescription = "Pantalla de registro para crear nueva cuenta de usuario"
            },
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Crear Nueva Cuenta",
            style = MaterialTheme.typography.headlineLarge,
            modifier = Modifier
                .padding(bottom = 24.dp)
                .semantics {
                    contentDescription = "Título: Crear Nueva Cuenta en aplicación de accesibilidad"
                }
        )

        OutlinedTextField(
            value = name,
            onValueChange = {
                name = it
                registerError = ""
            },
            label = { Text("Nombre completo *") },
            leadingIcon = {
                Icon(Icons.Default.Person, contentDescription = "Icono de persona")
            },
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 16.dp)
                .semantics {
                    contentDescription = "Campo obligatorio para nombre completo del usuario"
                    stateDescription = if (name.isEmpty()) "Campo vacío" else "Campo completado"
                },
            singleLine = true,
            supportingText = {
                Text("Campo obligatorio")
            }
        )

        OutlinedTextField(
            value = email,
            onValueChange = {
                email = it
                registerError = ""
            },
            label = { Text("Correo electrónico *") },
            leadingIcon = {
                Icon(Icons.Default.Email, contentDescription = "Icono de correo electrónico")
            },
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 16.dp)
                .semantics {
                    contentDescription = "Campo obligatorio para correo electrónico"
                    stateDescription = when {
                        email.isEmpty() -> "Campo vacío"
                        !email.contains("@") -> "Correo inválido"
                        else -> "Correo válido ingresado"
                    }
                },
            singleLine = true,
            supportingText = {
                if (email.isNotEmpty() && !email.contains("@")) {
                    Text(
                        "Ingrese un correo válido",
                        color = MaterialTheme.colorScheme.error
                    )
                } else {
                    Text("Será usado para iniciar sesión")
                }
            }
        )

        OutlinedTextField(
            value = password,
            onValueChange = {
                password = it
                registerError = ""
            },
            label = { Text("Contraseña *") },
            leadingIcon = {
                Icon(Icons.Default.Lock, contentDescription = "Icono de contraseña")
            },
            trailingIcon = {
                IconButton(onClick = { showPassword = !showPassword }) {
                    Icon(
                        if (showPassword) Icons.Default.VisibilityOff else Icons.Default.Visibility,
                        contentDescription = if (showPassword) "Ocultar contraseña" else "Mostrar contraseña"
                    )
                }
            },
            visualTransformation = if (showPassword) VisualTransformation.None else PasswordVisualTransformation(),
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 16.dp)
                .semantics {
                    contentDescription = "Campo obligatorio para contraseña"
                    stateDescription = when {
                        password.isEmpty() -> "Campo vacío"
                        password.length < 6 -> "Contraseña muy corta, mínimo 6 caracteres"
                        else -> "Contraseña válida ingresada"
                    }
                },
            singleLine = true,
            supportingText = {
                Text(
                    "Mínimo 6 caracteres",
                    color = if (password.length >= 6 || password.isEmpty())
                        MaterialTheme.colorScheme.onSurface
                    else
                        MaterialTheme.colorScheme.error
                )
            }
        )

        OutlinedTextField(
            value = confirmPassword,
            onValueChange = {
                confirmPassword = it
                registerError = ""
            },
            label = { Text("Confirmar contraseña *") },
            leadingIcon = {
                Icon(Icons.Default.Lock, contentDescription = "Icono de confirmación")
            },
            visualTransformation = PasswordVisualTransformation(),
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 16.dp)
                .semantics {
                    contentDescription = "Campo para confirmar contraseña"
                    stateDescription = when {
                        confirmPassword.isEmpty() -> "Campo vacío"
                        password != confirmPassword -> "Las contraseñas no coinciden"
                        else -> "Contraseñas coinciden"
                    }
                },
            singleLine = true,
            supportingText = {
                if (confirmPassword.isNotEmpty() && password != confirmPassword) {
                    Text(
                        "Las contraseñas no coinciden",
                        color = MaterialTheme.colorScheme.error
                    )
                }
            }
        )

        if (registerError.isNotEmpty()) {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 16.dp),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.errorContainer
                )
            ) {
                Text(
                    text = registerError,
                    modifier = Modifier
                        .padding(16.dp)
                        .semantics {
                            contentDescription = "Error en registro: $registerError"
                            liveRegion = LiveRegionMode.Assertive
                        },
                    color = MaterialTheme.colorScheme.onErrorContainer
                )
            }
        }

        if (registerSuccess) {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 16.dp),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer
                )
            ) {
                Text(
                    text = "¡Registro exitoso! Ya puede iniciar sesión con sus credenciales.",
                    modifier = Modifier
                        .padding(16.dp)
                        .semantics {
                            contentDescription = "Éxito: Usuario registrado correctamente"
                            liveRegion = LiveRegionMode.Assertive
                        },
                    color = MaterialTheme.colorScheme.onPrimaryContainer
                )
            }
        }

        Button(
            onClick = {
                when {
                    name.trim().isEmpty() -> {
                        registerError = "El nombre completo es obligatorio"
                    }
                    email.trim().isEmpty() -> {
                        registerError = "El correo electrónico es obligatorio"
                    }
                    !email.contains("@") -> {
                        registerError = "Ingrese un correo electrónico válido"
                    }
                    password.isEmpty() -> {
                        registerError = "La contraseña es obligatoria"
                    }
                    password.length < 6 -> {
                        registerError = "La contraseña debe tener al menos 6 caracteres"
                    }
                    password != confirmPassword -> {
                        registerError = "Las contraseñas no coinciden"
                    }

                    UserRepository.emailExists(email.trim()) -> {
                        registerError = "Este correo electrónico ya está registrado"
                    }
                    else -> {
                        val newUser = User(
                            email = email.trim(),
                            password = password,
                            name = name.trim()
                        )
                        UserRepository.addUser(newUser)
                        registerSuccess = true
                        registerError = ""

                        name = ""
                        email = ""
                        password = ""
                        confirmPassword = ""
                    }
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 16.dp)
                .semantics {
                    contentDescription = "Botón para registrar nueva cuenta de usuario"
                },
            contentPadding = PaddingValues(16.dp)
        ) {
            Icon(
                Icons.Default.PersonAdd,
                contentDescription = null,
                modifier = Modifier.padding(end = 8.dp)
            )
            Text(
                "Registrar Cuenta",
                style = MaterialTheme.typography.labelLarge
            )
        }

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
            Text("Ya tengo una cuenta")
        }
    }
}
package com.example.discapacidad.screens

import android.speech.tts.TextToSpeech
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import java.util.*

@Composable
fun HablarScreen(navController: NavController) {
    var texto by remember { mutableStateOf("") }
    val context = LocalContext.current

    DisposableEffect(Unit) {
        onDispose {  }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp)
            .semantics { contentDescription = "Pantalla de texto a voz" }
    ) {
        Text(
            text = "TEXTO A VOZ",
            fontSize = 28.sp,
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier.padding(bottom = 24.dp)
        )

        OutlinedTextField(
            value = texto,
            onValueChange = { texto = it },
            modifier = Modifier
                .fillMaxWidth()
                .height(200.dp)
                .semantics { contentDescription = "Campo para texto a voz" },
            placeholder = { Text("Escribe para escuchar", fontSize = 22.sp) },
            textStyle = LocalTextStyle.current.copy(fontSize = 22.sp)
        )

        Button(
            onClick = {

            },
            modifier = Modifier
                .fillMaxWidth()
                .height(70.dp)
                .padding(top = 16.dp)
                .semantics { contentDescription = "Reproducir texto en voz" },
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF2196F3))
        ) {
            Text("HABLAR", fontSize = 20.sp)
        }

        Button(
            onClick = { navController.popBackStack() },
            modifier = Modifier
                .fillMaxWidth()
                .height(70.dp)
                .padding(top = 24.dp)
                .semantics { contentDescription = "Volver al menú" },
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF757575))
        ) {
            Text("VOLVER", fontSize = 20.sp)
        }
    }
}
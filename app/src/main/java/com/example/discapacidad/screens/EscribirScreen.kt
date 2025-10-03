import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

@Composable
fun EscribirScreen(navController: NavController) {
    var texto by remember { mutableStateOf("") }
    var textoGuardado by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp)
            .semantics { contentDescription = "Pantalla para escribir texto" }
    ) {
        Text(
            text = "ESCRIBIR",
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
                .semantics { contentDescription = "Campo para escribir mensaje" },
            placeholder = { Text("Escribe aquí...", fontSize = 22.sp) },
            textStyle = LocalTextStyle.current.copy(fontSize = 22.sp)
        )

        Button(
            onClick = {
                textoGuardado = "Guardado: $texto"
                texto = ""
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(70.dp)
                .padding(top = 16.dp)
                .semantics { contentDescription = "Guardar texto" },
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF4CAF50))
        ) {
            Text("GUARDAR", fontSize = 20.sp)
        }

        Text(
            text = textoGuardado,
            fontSize = 18.sp,
            modifier = Modifier.padding(top = 24.dp)
        )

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
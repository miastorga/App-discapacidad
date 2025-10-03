package com.example.discapacidad.screens

import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.navigation.NavController
import org.junit.Rule
import org.junit.Test
import org.mockito.Mockito.mock
import org.mockito.Mockito.verify

class RecuperarContrasegnaTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    private val navController = mock(NavController::class.java)

    @Test
    fun pantalla_muestraElementosPrincipales() {
        composeTestRule.setContent {
            RecuperarContrasegna(navController)
        }

        composeTestRule.onNodeWithText("Recuperar Contraseña").assertIsDisplayed()
        composeTestRule.onNodeWithText("Correo electrónico").assertIsDisplayed()
        composeTestRule.onNodeWithText("Enviar Código").assertIsDisplayed()
        composeTestRule.onNodeWithText("Volver al inicio de sesión").assertIsDisplayed()
    }

    @Test
    fun campoEmail_aceptaTexto() {
        composeTestRule.setContent {
            RecuperarContrasegna(navController)
        }

        composeTestRule.onNodeWithText("Correo electrónico")
            .performTextInput("test@ejemplo.com")

        composeTestRule.onNodeWithText("test@ejemplo.com").assertExists()
    }

    @Test
    fun enviarCodigo_conEmailVacio_muestraError() {
        composeTestRule.setContent {
            RecuperarContrasegna(navController)
        }

        composeTestRule.onNodeWithText("Enviar Código").performClick()

        composeTestRule.onNodeWithText("Por favor ingrese su correo electrónico")
            .assertIsDisplayed()
    }

    @Test
    fun enviarCodigo_conEmailInvalido_muestraError() {
        composeTestRule.setContent {
            RecuperarContrasegna(navController)
        }

        composeTestRule.onNodeWithText("Correo electrónico")
            .performTextInput("emailinvalido")

        composeTestRule.onNodeWithText("Enviar Código").performClick()

        composeTestRule.onNodeWithText("Ingrese un correo electrónico válido")
            .assertIsDisplayed()
    }

    @Test
    fun enviarCodigo_conEmailValido_muestraExito() {
        composeTestRule.setContent {
            RecuperarContrasegna(navController)
        }

        composeTestRule.onNodeWithText("Correo electrónico")
            .performTextInput("usuario@ejemplo.com")

        composeTestRule.onNodeWithText("Enviar Código").performClick()

        composeTestRule.onNodeWithText("✓ Se ha enviado un código de recuperación a su correo electrónico")
            .assertIsDisplayed()
    }

    @Test
    fun botonVolver_navegaAtras() {
        composeTestRule.setContent {
            RecuperarContrasegna(navController)
        }

        composeTestRule.onNodeWithText("Volver al inicio de sesión").performClick()

        verify(navController).popBackStack()
    }

    @Test
    fun mensajeError_desapareceAlEscribir() {
        composeTestRule.setContent {
            RecuperarContrasegna(navController)
        }

        // Provocar error
        composeTestRule.onNodeWithText("Enviar Código").performClick()
        composeTestRule.onNodeWithText("Por favor ingrese su correo electrónico")
            .assertIsDisplayed()

        // Escribir en el campo
        composeTestRule.onNodeWithText("Correo electrónico")
            .performTextInput("test@ejemplo.com")

        // Verificar que el error desapareció
        composeTestRule.onNodeWithText("Por favor ingrese su correo electrónico")
            .assertDoesNotExist()
    }
}
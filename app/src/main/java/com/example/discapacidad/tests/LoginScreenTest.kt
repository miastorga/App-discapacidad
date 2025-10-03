package com.example.accessibilityapp.views

import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.navigation.NavController
import com.example.discapacidad.data.UserRepository
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.mockito.Mockito.*

class LoginScreenTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    private val navController = mock(NavController::class.java)

    @Before
    fun setup() {
        // Resetear UserRepository si es necesario
    }

    @Test
    fun pantalla_muestraElementosPrincipales() {
        composeTestRule.setContent {
            LoginScreen(navController)
        }

        composeTestRule.onNodeWithText("Acceso Seguro").assertIsDisplayed()
        composeTestRule.onNodeWithText("Correo electrónico").assertIsDisplayed()
        composeTestRule.onNodeWithText("Contraseña").assertIsDisplayed()
        composeTestRule.onNodeWithText("Recordar mi sesión").assertIsDisplayed()
        composeTestRule.onNodeWithText("Iniciar Sesión").assertIsDisplayed()
    }

    @Test
    fun camposTexto_aceptanEntrada() {
        composeTestRule.setContent {
            LoginScreen(navController)
        }

        composeTestRule.onNodeWithText("Correo electrónico")
            .performTextInput("usuario@test.com")
        composeTestRule.onNodeWithText("Contraseña")
            .performTextInput("password123")

        composeTestRule.onNodeWithText("usuario@test.com").assertExists()
    }

    @Test
    fun login_conCamposVacios_muestraError() {
        composeTestRule.setContent {
            LoginScreen(navController)
        }

        composeTestRule.onNodeWithText("Iniciar Sesión").performClick()

        composeTestRule.onNodeWithText("Por favor complete todos los campos obligatorios")
            .assertIsDisplayed()
    }

    @Test
    fun login_conEmailInvalido_muestraError() {
        composeTestRule.setContent {
            LoginScreen(navController)
        }

        composeTestRule.onNodeWithText("Correo electrónico")
            .performTextInput("emailinvalido")
        composeTestRule.onNodeWithText("Contraseña")
            .performTextInput("password123")

        composeTestRule.onNodeWithText("Iniciar Sesión").performClick()

        composeTestRule.onNodeWithText("Ingrese un correo electrónico válido")
            .assertIsDisplayed()
    }

    @Test
    fun login_conPasswordCorta_muestraError() {
        composeTestRule.setContent {
            LoginScreen(navController)
        }

        composeTestRule.onNodeWithText("Correo electrónico")
            .performTextInput("usuario@test.com")
        composeTestRule.onNodeWithText("Contraseña")
            .performTextInput("123")

        composeTestRule.onNodeWithText("Iniciar Sesión").performClick()

        composeTestRule.onNodeWithText("La contraseña debe tener al menos 6 caracteres")
            .assertIsDisplayed()
    }

    @Test
    fun botonMostrarPassword_cambiaVisibilidad() {
        composeTestRule.setContent {
            LoginScreen(navController)
        }

        // Verificar que existe el botón de visibilidad
        composeTestRule.onNodeWithContentDescription("Mostrar contraseña")
            .assertExists()
            .performClick()

        // Después de hacer clic, debe cambiar a "Ocultar contraseña"
        composeTestRule.onNodeWithContentDescription("Ocultar contraseña por seguridad")
            .assertExists()
    }

    @Test
    fun checkboxRecordarme_cambiaEstado() {
        composeTestRule.setContent {
            LoginScreen(navController)
        }

        val checkbox = composeTestRule.onNode(hasClickAction())
            .filterToOne(hasContentDescription(containsSubstring("Casilla para recordar sesión")))

        checkbox.assertExists()
        checkbox.performClick()

        // Verificar que el estado cambió
        composeTestRule.onNodeWithContentDescription(containsSubstring("Activada"))
            .assertExists()
    }

    @Test
    fun botonCrearCuenta_navegaARegistro() {
        composeTestRule.setContent {
            LoginScreen(navController)
        }

        composeTestRule.onNodeWithText("Crear nueva cuenta").performClick()

        verify(navController).navigate("register")
    }

    @Test
    fun botonOlvidoPassword_navegaARecuperacion() {
        composeTestRule.setContent {
            LoginScreen(navController)
        }

        composeTestRule.onNodeWithText("¿Olvidó su contraseña?").performClick()

        verify(navController).navigate("forgot_password")
    }

    @Test
    fun mensajeError_desapareceAlEscribir() {
        composeTestRule.setContent {
            LoginScreen(navController)
        }

        // Provocar error
        composeTestRule.onNodeWithText("Iniciar Sesión").performClick()
        composeTestRule.onNodeWithText("Por favor complete todos los campos obligatorios")
            .assertIsDisplayed()

        // Escribir en el campo de email
        composeTestRule.onNodeWithText("Correo electrónico")
            .performTextInput("test@test.com")

        // Verificar que el error desapareció
        composeTestRule.onNodeWithText("Por favor complete todos los campos obligatorios")
            .assertDoesNotExist()
    }

    @Test
    fun emailInvalido_muestraMensajeAyuda() {
        composeTestRule.setContent {
            LoginScreen(navController)
        }

        composeTestRule.onNodeWithText("Correo electrónico")
            .performTextInput("emailsinArroba")

        composeTestRule.onNodeWithText("Ingrese un correo válido")
            .assertIsDisplayed()
    }
}
package com.example.sistemanotas

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import com.example.sistemanotas.ui.LoginScreen
import com.example.sistemanotas.ui.NotasScreen
import com.example.sistemanotas.ui.RegistroScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            SistemaNotasApp()
        }
    }
}

@Composable
fun SistemaNotasApp() {
    var pantallaActual by remember { mutableStateOf("login") }

    val usuariosRegistrados = remember {
        mutableStateMapOf<String, String>()
    }

    MaterialTheme {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = MaterialTheme.colorScheme.background
        ) {
            when (pantallaActual) {
                "login" -> LoginScreen(
                    usuariosRegistrados = usuariosRegistrados,
                    onLoginSuccess = {
                        pantallaActual = "notas"
                    },
                    onIrRegistro = {
                        pantallaActual = "registro"
                    }
                )

                "registro" -> RegistroScreen(
                    usuariosRegistrados = usuariosRegistrados,
                    onRegistrarExitoso = {
                        pantallaActual = "login"
                    },
                    onVolverLogin = {
                        pantallaActual = "login"
                    }
                )

                "notas" -> NotasScreen(
                    onCerrarSesion = {
                        pantallaActual = "login"
                    }
                )
            }
        }
    }
}
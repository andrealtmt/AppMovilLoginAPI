package com.example.comunicacion.ui

import android.content.Context
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Surface
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.comunicacion.models.UsuarioModel
import com.example.comunicacion.ui.theme.AppTheme
import com.example.comunicacion.utils.SessionManager

class HomeActivity : ComponentActivity() {
    lateinit var sessionManager: SessionManager
    lateinit var contexto: Context
    lateinit var usuarioSesion: UsuarioModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        contexto = this
        sessionManager = SessionManager(this)
        
        setContent {
            AppTheme {
                Surface(
                    color = MaterialTheme.colors.background
                ) {
                    pantalla()
                }
            }
        }
    }

    @Preview(showBackground = true)
    @Composable
    fun pantalla() {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            val usuario = sessionManager.getUser()
            if (usuario != null) {
                Text(
                    text = "Bienvenido ${usuario.usuario}",
                    style = MaterialTheme.typography.h5,
                    color = MaterialTheme.colors.onBackground
                )
            } else {
                Text(
                    text = "No hay sesión iniciada",
                    style = MaterialTheme.typography.h5,
                    color = MaterialTheme.colors.onBackground
                )
            }
        }
    }
}
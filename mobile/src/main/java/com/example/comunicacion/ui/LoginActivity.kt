package com.example.comunicacion.ui

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.Button
import androidx.compose.material.MaterialTheme
import androidx.compose.material.OutlinedTextField
import androidx.compose.material.Surface
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import com.example.comunicacion.dao.UsuariosDao
import com.example.comunicacion.ui.theme.AppTheme
import com.example.comunicacion.utils.SessionManager

class LoginActivity : ComponentActivity() {
    lateinit var sessionManager: SessionManager
    lateinit var contexto: Context
    private lateinit var usuariosDao: UsuariosDao

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        contexto = this
        usuariosDao = UsuariosDao(this)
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
    fun pantallaPreview() {
        AppTheme {
            pantalla()
        }
    }    @Composable
    fun pantalla() {
        var usr by remember { mutableStateOf("") }
        var pss by remember { mutableStateOf("") }
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Iniciar Sesión",
                style = MaterialTheme.typography.h5,
                color = MaterialTheme.colors.onBackground,
                modifier = Modifier.padding(bottom = 16.dp)
            )
            OutlinedTextField(
                value = usr,
                onValueChange = { usr = it },
                label = { Text("Usuario", color = MaterialTheme.colors.onBackground.copy(alpha = 0.7f)) },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp),
                singleLine = true,
                textStyle = androidx.compose.ui.text.TextStyle(color = MaterialTheme.colors.onBackground)
            )
            OutlinedTextField(
                value = pss,
                onValueChange = { pss = it },
                label = { Text("Contraseña", color = MaterialTheme.colors.onBackground.copy(alpha = 0.7f)) },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp),
                singleLine = true,
                textStyle = androidx.compose.ui.text.TextStyle(color = MaterialTheme.colors.onBackground)
            )

            Button(
                onClick = {
                    val existe = usuariosDao.getByUsername(usr)
                    if (existe != null && existe.contrasena == pss){
                        Toast.makeText(contexto,"Inicio exitoso",Toast.LENGTH_SHORT).show()
                        sessionManager.saveUser(existe)
                        val intent = Intent(contexto, HomeActivity::class.java)
                        startActivity(intent)
                        finish() // Cierra la actividad actual
                    } else{
                        Toast.makeText(contexto,"Datos incorrectos",Toast.LENGTH_SHORT).show()
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 16.dp)
            ){
                Text(
                    "Iniciar sesión",
                    color = MaterialTheme.colors.onPrimary
                )
            }
        }
    }
}
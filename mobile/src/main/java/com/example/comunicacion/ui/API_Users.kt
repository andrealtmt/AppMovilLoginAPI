package com.example.comunicacion.ui

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.*
import androidx.compose.foundation.layout.Box
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.comunicacion.ui.theme.AppTheme
import com.example.comunicacion.api.RetrofitClient
import com.example.comunicacion.models.UsuarioModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class HttpExampleActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        RetrofitClient.initialize(this, useExternal = true)
        setContent {
            AppTheme {
                Surface(
                    color = MaterialTheme.colors.background
                ) {
                    SimpleHttpExampleScreen()
                }
            }
        }
    }
}

@Composable
fun SimpleHttpExampleScreen() {
    val scope = rememberCoroutineScope()
    var usuario by remember { mutableStateOf("") }
    var contrasena by remember { mutableStateOf("") }
    var usuarios by remember { mutableStateOf(listOf<UsuarioModel>()) }
    var isLoading by remember { mutableStateOf(false) }
    var status by remember { mutableStateOf("") }
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 24.dp, vertical = 16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "API de Usuarios",
            style = MaterialTheme.typography.h5,
            color = MaterialTheme.colors.onBackground,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        OutlinedTextField(
            value = usuario,
            onValueChange = { usuario = it },
            label = {
                Text(
                    "Usuario",
                    color = MaterialTheme.colors.onBackground.copy(alpha = 0.7f)
                )
            },
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp),
            singleLine = true,
            textStyle = androidx.compose.ui.text.TextStyle(color = MaterialTheme.colors.onBackground)
        )

        OutlinedTextField(
            value = contrasena,
            onValueChange = { contrasena = it },
            label = {
                Text(
                    "Contraseña",
                    color = MaterialTheme.colors.onBackground.copy(alpha = 0.7f)
                )
            },
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp),
            singleLine = true,
            textStyle = androidx.compose.ui.text.TextStyle(color = MaterialTheme.colors.onBackground)
        )
        Spacer(modifier = Modifier.height(16.dp))
        Button(
            onClick = {
                isLoading = true
                status = "Enviando..."
                scope.launch {
                    val api = RetrofitClient.apiService
                    val user = UsuarioModel(0, usuario, contrasena)
                    val result = withContext(Dispatchers.IO) {
                        api.createUserExternal(user)
                    }
                    isLoading = false
                    if (result.isSuccessful) {
                        status = "Usuario creado exitosamente con ID: ${result.body()?.id}"
                        usuario = ""
                        contrasena = ""
                    } else {
                        status = "Error al crear usuario: ${result.code()}"
                    }
                }
            },
            enabled = !isLoading && usuario.isNotEmpty() && contrasena.isNotEmpty(),
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp),
            colors = ButtonDefaults.buttonColors(
                backgroundColor = MaterialTheme.colors.primary,
                contentColor = MaterialTheme.colors.onPrimary,
                disabledBackgroundColor = MaterialTheme.colors.primary.copy(alpha = 0.3f),
                disabledContentColor = MaterialTheme.colors.onPrimary.copy(alpha = 0.3f)
            )
        ) {
            Text(
                "Crear Usuario",
                style = MaterialTheme.typography.button
            )
        }

        Button(
            onClick = {
                isLoading = true
                status = "Cargando usuarios..."
                scope.launch {
                    val api = RetrofitClient.apiService
                    val result = withContext(Dispatchers.IO) {
                        api.getUsersExternal()
                    }
                    isLoading = false
                    if (result.isSuccessful && result.body() != null) {
                        usuarios = result.body()!!
                        status = "Se encontraron ${usuarios.size} usuarios"
                    } else {
                        status = "Error al cargar usuarios: ${result.code()}"
                    }
                }
            },
            enabled = !isLoading,
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp),
            colors = ButtonDefaults.buttonColors(
                backgroundColor = MaterialTheme.colors.primary,
                contentColor = MaterialTheme.colors.onPrimary,
                disabledBackgroundColor = MaterialTheme.colors.primary.copy(alpha = 0.3f),
                disabledContentColor = MaterialTheme.colors.onPrimary.copy(alpha = 0.3f)
            )
        ) {
            Text(
                "Ver Todos los Usuarios",
                style = MaterialTheme.typography.button
            )
        }

        if (status.isNotEmpty()) {
            Text(
                text = status,
                style = MaterialTheme.typography.body2,
                color = if (status.contains("Error"))
                    MaterialTheme.colors.error
                else
                    MaterialTheme.colors.onBackground,
                modifier = Modifier.padding(vertical = 8.dp),
                textAlign = TextAlign.Center
            )
        }
        Spacer(modifier = Modifier.height(16.dp))
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(max = 300.dp)
        ) {
            LazyColumn {
                items(usuarios) { user ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 4.dp),
                        elevation = 4.dp,
                        backgroundColor = MaterialTheme.colors.surface
                    ) {
                        Column(Modifier.padding(16.dp)) {
                            Text(
                                text = "ID: ${user.id}",
                                style = MaterialTheme.typography.body1,
                                color = MaterialTheme.colors.onSurface
                            )
                            Text(
                                text = "Usuario: ${user.usuario}",
                                style = MaterialTheme.typography.body1,
                                color = MaterialTheme.colors.onSurface
                            )
                            Text(
                                text = "Contraseña: ${user.contrasena}",
                                style = MaterialTheme.typography.body1,
                                color = MaterialTheme.colors.onSurface
                            )
                        }
                    }
                }
            }
        }
    }
}

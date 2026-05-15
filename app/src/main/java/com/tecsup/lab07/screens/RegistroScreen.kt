package com.tecsup.lab07.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.tecsup.lab07.data.Usuario
import com.tecsup.lab07.data.UsuarioDao
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RegistroScreen(navController: NavController, usuarioDao: UsuarioDao) {

    var nombre by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var username by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    Scaffold(
        topBar = { TopAppBar(title = { Text("Crear cuenta") }) },
        snackbarHost = { SnackbarHost(snackbarHostState) }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(24.dp)
                .verticalScroll(rememberScrollState())
        ) {
            OutlinedTextField(value = nombre, onValueChange = { nombre = it },
                label = { Text("Nombre completo") }, modifier = Modifier.fillMaxWidth())
            Spacer(Modifier.height(12.dp))

            OutlinedTextField(value = email, onValueChange = { email = it },
                label = { Text("Email") }, modifier = Modifier.fillMaxWidth())
            Spacer(Modifier.height(12.dp))

            OutlinedTextField(value = username, onValueChange = { username = it },
                label = { Text("Nombre de usuario") }, modifier = Modifier.fillMaxWidth())
            Spacer(Modifier.height(12.dp))

            OutlinedTextField(value = password, onValueChange = { password = it },
                label = { Text("Contraseña") },
                visualTransformation = PasswordVisualTransformation(),
                modifier = Modifier.fillMaxWidth())
            Spacer(Modifier.height(24.dp))

            Button(
                onClick = {
                    scope.launch {
                        if (nombre.isBlank() || email.isBlank() || username.isBlank() || password.isBlank()) {
                            snackbarHostState.showSnackbar("Completa todos los campos")
                            return@launch
                        }
                        if (!email.contains("@")) {
                            snackbarHostState.showSnackbar("Email inválido")
                            return@launch
                        }
                        val existe = usuarioDao.buscarPorUsername(username)
                        if (existe != null) {
                            snackbarHostState.showSnackbar("El usuario ya existe")
                            return@launch
                        }
                        usuarioDao.insertar(Usuario(
                            nombre = nombre, email = email,
                            username = username, password = password
                        ))
                        snackbarHostState.showSnackbar("Cuenta creada ✓")
                        navController.popBackStack()
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Registrarse")
            }
        }
    }
}

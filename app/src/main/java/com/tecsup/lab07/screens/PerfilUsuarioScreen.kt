package com.tecsup.lab07.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.tecsup.lab07.data.Usuario
import com.tecsup.lab07.data.UsuarioDao

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PerfilUsuarioScreen(navController: NavController, usuarioId: Int, usuarioDao: UsuarioDao) {

    var usuario by remember { mutableStateOf<Usuario?>(null) }
    var totalRutinas by remember { mutableStateOf(0) }
    var volumenTotal by remember { mutableStateOf(0.0) }

    LaunchedEffect(Unit) {
        usuario = usuarioDao.buscarPorId(usuarioId)
        totalRutinas = usuarioDao.contarRutinas(usuarioId)
        volumenTotal = usuarioDao.calcularVolumenTotal(usuarioId) ?: 0.0
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Mi Perfil") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, "Volver")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            usuario?.let { u ->
                Card(modifier = Modifier.fillMaxWidth()) {
                    Column(Modifier.padding(16.dp)) {
                        Text(u.nombre, style = MaterialTheme.typography.headlineSmall)
                        Text("@${u.username}", style = MaterialTheme.typography.bodyMedium)
                        Text(u.email, style = MaterialTheme.typography.bodySmall)
                    }
                }

                Card(modifier = Modifier.fillMaxWidth()) {
                    Column(Modifier.padding(16.dp)) {
                        Text("Estadísticas", style = MaterialTheme.typography.titleMedium)
                        Spacer(Modifier.height(8.dp))
                        Text("Total rutinas: $totalRutinas")
                        Text("Volumen total levantado: ${"%.1f".format(volumenTotal)} kg")
                    }
                }
            }

            Spacer(Modifier.weight(1f))

            Button(
                onClick = {
                    navController.navigate("login") {
                        popUpTo("login") { inclusive = true }
                    }
                },
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.error
                ),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Cerrar Sesión")
            }
        }
    }
}

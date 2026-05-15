package com.tecsup.lab07.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.tecsup.lab07.data.Rutina
import com.tecsup.lab07.data.RutinaDao
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ListaRutinasScreen(navController: NavController, usuarioId: Int, rutinaDao: RutinaDao) {

    var rutinas by remember { mutableStateOf<List<Rutina>>(emptyList()) }
    var rutinaAEliminar by remember { mutableStateOf<Rutina?>(null) }

    val scope = rememberCoroutineScope()

    LaunchedEffect(true) {
        rutinas = rutinaDao.listarPorUsuario(usuarioId)
    }

    if (rutinaAEliminar != null) {
        AlertDialog(
            onDismissRequest = { rutinaAEliminar = null },
            title = { Text("Eliminar rutina") },
            text = { Text("¿Seguro que deseas eliminar '${rutinaAEliminar!!.nombre}'?") },
            confirmButton = {
                TextButton(onClick = {
                    scope.launch {
                        rutinaDao.eliminar(rutinaAEliminar!!)
                        rutinas = rutinaDao.listarPorUsuario(usuarioId)
                        rutinaAEliminar = null
                    }
                }) { Text("Eliminar", color = MaterialTheme.colorScheme.error) }
            },
            dismissButton = {
                TextButton(onClick = { rutinaAEliminar = null }) { Text("Cancelar") }
            }
        )
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Mis Rutinas") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, "Volver")
                    }
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = { navController.navigate("agregar/$usuarioId") }) {
                Icon(Icons.Default.Add, "Agregar rutina")
            }
        }
    ) { padding ->
        if (rutinas.isEmpty()) {
            Box(modifier = Modifier.fillMaxSize().padding(padding),
                contentAlignment = Alignment.Center) {
                Text("No tienes rutinas aún.\nToca + para agregar una.")
            }
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxSize().padding(padding),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(rutinas) { rutina ->
                    Card(modifier = Modifier.fillMaxWidth()) {
                        Row(
                            modifier = Modifier.padding(12.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(rutina.nombre, style = MaterialTheme.typography.titleMedium)
                                Text("${rutina.ejercicio} • ${rutina.series}x${rutina.repeticiones} • ${rutina.pesoKg}kg",
                                    style = MaterialTheme.typography.bodySmall)
                                Text(rutina.fecha, style = MaterialTheme.typography.bodySmall)
                            }
                            IconButton(onClick = {
                                navController.navigate("detalle/${rutina.id}/$usuarioId")
                            }) {
                                Icon(Icons.Default.Edit, "Editar")
                            }
                            IconButton(onClick = { rutinaAEliminar = rutina }) {
                                Icon(Icons.Default.Delete, "Eliminar",
                                    tint = MaterialTheme.colorScheme.error)
                            }
                        }
                    }
                }
            }
        }
    }
}

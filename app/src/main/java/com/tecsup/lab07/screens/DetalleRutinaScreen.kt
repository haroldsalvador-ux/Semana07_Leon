package com.tecsup.lab07.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.tecsup.lab07.data.RutinaDao
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetalleRutinaScreen(
    navController: NavController,
    rutinaId: Int,
    usuarioId: Int,
    rutinaDao: RutinaDao
) {
    var nombre by remember { mutableStateOf("") }
    var ejercicio by remember { mutableStateOf("") }
    var series by remember { mutableStateOf("") }
    var repeticiones by remember { mutableStateOf("") }
    var pesoKg by remember { mutableStateOf("") }
    var mostrarConfirmDelete by remember { mutableStateOf(false) }

    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    LaunchedEffect(Unit) {
        val rutina = rutinaDao.buscarPorId(rutinaId)
        if (rutina != null) {
            nombre = rutina.nombre
            ejercicio = rutina.ejercicio
            series = rutina.series.toString()
            repeticiones = rutina.repeticiones.toString()
            pesoKg = rutina.pesoKg.toString()
        }
    }

    if (mostrarConfirmDelete) {
        AlertDialog(
            onDismissRequest = { mostrarConfirmDelete = false },
            title = { Text("Eliminar rutina") },
            text = { Text("¿Seguro que deseas eliminar esta rutina?") },
            confirmButton = {
                TextButton(onClick = {
                    scope.launch {
                        val rutina = rutinaDao.buscarPorId(rutinaId)
                        if (rutina != null) rutinaDao.eliminar(rutina)
                        navController.navigate("lista/$usuarioId") {
                            popUpTo("lista/$usuarioId") { inclusive = true }
                        }
                    }
                }) { Text("Eliminar", color = MaterialTheme.colorScheme.error) }
            },
            dismissButton = {
                TextButton(onClick = { mostrarConfirmDelete = false }) { Text("Cancelar") }
            }
        )
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Editar Rutina") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, "Volver")
                    }
                },
                actions = {
                    IconButton(onClick = { mostrarConfirmDelete = true }) {
                        Icon(Icons.Default.Delete, "Eliminar",
                            tint = MaterialTheme.colorScheme.error)
                    }
                }
            )
        },
        snackbarHost = { SnackbarHost(snackbarHostState) }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            OutlinedTextField(value = nombre, onValueChange = { nombre = it },
                label = { Text("Nombre") }, modifier = Modifier.fillMaxWidth())

            OutlinedTextField(value = ejercicio, onValueChange = { ejercicio = it },
                label = { Text("Ejercicio") }, modifier = Modifier.fillMaxWidth())

            OutlinedTextField(value = series, onValueChange = { series = it },
                label = { Text("Series") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.fillMaxWidth())

            OutlinedTextField(value = repeticiones, onValueChange = { repeticiones = it },
                label = { Text("Repeticiones") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.fillMaxWidth())

            OutlinedTextField(value = pesoKg, onValueChange = { pesoKg = it },
                label = { Text("Peso (kg)") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                modifier = Modifier.fillMaxWidth())

            Spacer(Modifier.height(8.dp))

            Button(
                onClick = {
                    scope.launch {
                        val s = series.toIntOrNull()
                        val r = repeticiones.toIntOrNull()
                        val p = pesoKg.toDoubleOrNull()

                        if (nombre.isBlank() || ejercicio.isBlank() || s == null || r == null || p == null) {
                            snackbarHostState.showSnackbar("Revisa los campos")
                            return@launch
                        }

                        val rutina = rutinaDao.buscarPorId(rutinaId)!!
                        rutinaDao.actualizar(rutina.copy(
                            nombre = nombre, ejercicio = ejercicio,
                            series = s, repeticiones = r, pesoKg = p
                        ))
                        snackbarHostState.showSnackbar("Rutina actualizada ✓")
                        navController.popBackStack()
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Guardar cambios")
            }
        }
    }
}

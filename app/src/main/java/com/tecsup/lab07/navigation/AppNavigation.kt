package com.tecsup.lab07.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.tecsup.lab07.data.RutinaDao
import com.tecsup.lab07.data.UsuarioDao
import com.tecsup.lab07.screens.AgregarRutinaScreen
import com.tecsup.lab07.screens.DetalleRutinaScreen
import com.tecsup.lab07.screens.ListaRutinasScreen
import com.tecsup.lab07.screens.LoginScreen
import com.tecsup.lab07.screens.MenuPrincipalScreen
import com.tecsup.lab07.screens.PerfilUsuarioScreen
import com.tecsup.lab07.screens.RegistroScreen

// ============================================================
// AQUÍ VIVE TODA LA NAVEGACIÓN DE LA APP
// ============================================================
// Esta función recibe los DAOs y los reparte entre las pantallas
// que los necesitan.
@Composable
fun AppNavigation(
    usuarioDao: UsuarioDao,
    rutinaDao: RutinaDao
) {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "login") {

        // ---------- LOGIN ----------
        composable("login") {
            LoginScreen(navController, usuarioDao)
        }

        // ---------- REGISTRO ----------
        composable("registro") {
            RegistroScreen(navController, usuarioDao)
        }

        // ---------- MENU PRINCIPAL ----------
        composable(
            route = "menu/{usuarioId}",
            arguments = listOf(navArgument("usuarioId") { type = NavType.IntType })
        ) { backStackEntry ->
            val usuarioId = backStackEntry.arguments?.getInt("usuarioId") ?: 0
            MenuPrincipalScreen(navController, usuarioId)
        }

        // ---------- AGREGAR RUTINA ----------
        composable(
            route = "agregar/{usuarioId}",
            arguments = listOf(navArgument("usuarioId") { type = NavType.IntType })
        ) { backStackEntry ->
            val usuarioId = backStackEntry.arguments?.getInt("usuarioId") ?: 0
            AgregarRutinaScreen(navController, usuarioId, rutinaDao)
        }

        // ---------- LISTA DE RUTINAS ----------
        composable(
            route = "lista/{usuarioId}",
            arguments = listOf(navArgument("usuarioId") { type = NavType.IntType })
        ) { backStackEntry ->
            val usuarioId = backStackEntry.arguments?.getInt("usuarioId") ?: 0
            ListaRutinasScreen(navController, usuarioId, rutinaDao)
        }

        // ---------- DETALLE / EDITAR RUTINA ----------
        composable(
            route = "detalle/{rutinaId}/{usuarioId}",
            arguments = listOf(
                navArgument("rutinaId") { type = NavType.IntType },
                navArgument("usuarioId") { type = NavType.IntType }
            )
        ) { backStackEntry ->
            val rutinaId = backStackEntry.arguments?.getInt("rutinaId") ?: 0
            val usuarioId = backStackEntry.arguments?.getInt("usuarioId") ?: 0
            DetalleRutinaScreen(navController, rutinaId, usuarioId, rutinaDao)
        }

        // ---------- PERFIL DE USUARIO ----------
        composable(
            route = "perfil/{usuarioId}",
            arguments = listOf(navArgument("usuarioId") { type = NavType.IntType })
        ) { backStackEntry ->
            val usuarioId = backStackEntry.arguments?.getInt("usuarioId") ?: 0
            PerfilUsuarioScreen(navController, usuarioId, usuarioDao)
        }
    }
}

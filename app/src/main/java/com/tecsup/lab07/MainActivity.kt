package com.tecsup.lab07

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.tecsup.lab07.data.AppDatabase
import com.tecsup.lab07.navigation.AppNavigation

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val db = AppDatabase.getDatabase(this)
        setContent {
            AppNavigation(
                usuarioDao = db.usuarioDao(),
                rutinaDao = db.rutinaDao()
            )
        }
    }
}
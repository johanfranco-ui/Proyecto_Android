package com.example.swin_pro

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.swin_pro.ui.screens.*
import com.example.swin_pro.ui.theme.SwinProTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            SwinProTheme {
                val navController = rememberNavController()

                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    NavHost(
                        navController = navController,
                        startDestination = "login", // 👈 Empieza en Login
                        modifier = Modifier.padding(innerPadding)
                    ) {
                        // 🔹 Login
                        composable("login") {
                            LoginScreen(
                                onLoginSuccess = {
                                    navController.navigate("home") {
                                        popUpTo("login") { inclusive = true } // 🔙 evita volver a login
                                    }
                                }
                            )
                        }

                        // 🔹 Home
                        composable("home") {
                            HomeScreen(
                                onNavigateToPerfil = { navController.navigate("perfil") },
                                onNavigateToEntrenamientos = { navController.navigate("entrenamientos") },
                                onNavigateToEstadisticas = { navController.navigate("estadisticas") },
                                onNavigateToAjustes = { navController.navigate("ajustes") }
                            )
                        }

                        // 🔹 Perfil
                        composable("perfil") {
                            PerfilScreen()
                        }

                        // 🔹 Entrenamientos
                        composable("entrenamientos") {
                            EntrenamientosScreen()
                        }

                        // 🔹 Estadísticas
                        composable("estadisticas") {
                            EstadisticasScreen()
                        }

                        // 🔹 Ajustes
                        composable("ajustes") {
                            AjustesScreen()
                        }
                    }
                }
            }
        }
    }
}
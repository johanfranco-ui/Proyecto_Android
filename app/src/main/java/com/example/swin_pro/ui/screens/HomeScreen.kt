package com.example.swin_pro.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.swin_pro.ui.theme.SwinProTheme

@Composable
fun HomeScreen(
    onNavigateToPerfil: () -> Unit,
    onNavigateToEntrenamientos: () -> Unit,
    onNavigateToEstadisticas: () -> Unit,
    onNavigateToAjustes: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center
    ) {
        Text(text = "🏊 Bienvenido a SwinPro")

        Spacer(modifier = Modifier.height(16.dp))

        Button(onClick = onNavigateToPerfil) {
            Text("Ir al Perfil")
        }

        Spacer(modifier = Modifier.height(8.dp))

        Button(onClick = onNavigateToEntrenamientos) {
            Text("Ver Entrenamientos")
        }

        Spacer(modifier = Modifier.height(8.dp))

        Button(onClick = onNavigateToEstadisticas) {
            Text("Ver Estadísticas")
        }

        Spacer(modifier = Modifier.height(8.dp))

        Button(onClick = onNavigateToAjustes) {
            Text("Ajustes")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun HomeScreenPreview() {
    SwinProTheme {
        HomeScreen({}, {}, {}, {})
    }
}

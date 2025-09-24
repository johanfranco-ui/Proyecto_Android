package com.example.swin_pro.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.swin_pro.ui.theme.SwinProTheme

@Composable
fun EntrenamientosScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(text = "🏋️ Lista de Entrenamientos", style = MaterialTheme.typography.headlineSmall)

        Spacer(modifier = Modifier.height(8.dp))

        Text("• Entrenamiento 1: Resistencia en piscina")
        Text("• Entrenamiento 2: Velocidad en 100m")
        Text("• Entrenamiento 3: Técnica de brazada")
    }
}

@Preview(showBackground = true)
@Composable
fun EntrenamientosScreenPreview() {
    SwinProTheme {
        EntrenamientosScreen()
    }
}
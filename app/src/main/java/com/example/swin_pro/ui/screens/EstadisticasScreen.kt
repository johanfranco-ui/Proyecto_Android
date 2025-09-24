package com.example.swin_pro.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.swin_pro.ui.theme.SwinProTheme

@Composable
fun EstadisticasScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text("📊 Estadísticas de Entrenamiento", style = MaterialTheme.typography.headlineSmall)
        Spacer(modifier = Modifier.height(8.dp))
        Text("Tiempo promedio: 1:05 min/100m")
        Text("Sesiones completadas: 45")
        Text("Metas alcanzadas: 80%")
    }
}

@Preview(showBackground = true)
@Composable
fun EstadisticasScreenPreview() {
    SwinProTheme {
        EstadisticasScreen()
    }
}
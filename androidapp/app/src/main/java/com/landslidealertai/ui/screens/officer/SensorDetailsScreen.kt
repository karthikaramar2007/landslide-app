package com.landslidealertai.ui.screens.officer

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.landslidealertai.data.repository.LandslideRepository
import com.landslidealertai.ui.components.SensorCard
import com.landslidealertai.ui.theme.*
import kotlinx.coroutines.launch

@Composable
fun SensorDetailsScreen(
    repository: LandslideRepository,
    onBack: () -> Unit
) {
    val sensors by repository.sensors.collectAsState(initial = emptyList())
    val coroutineScope = rememberCoroutineScope()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(AppBackground)
            .padding(16.dp)
    ) {
        Text(
            text = "NEARBY IoT SENSOR NETWORK",
            style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.Bold),
            color = ForestGreen
        )
        Text(
            text = "Telemetry monitoring for Tawang Pass Sector",
            style = MaterialTheme.typography.bodyMedium,
            color = SecondaryText
        )

        Spacer(modifier = Modifier.height(16.dp))

        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(sensors, key = { it.sensorId }) { sensor ->
                SensorCard(
                    sensor = sensor,
                    onReportMaintenance = { sensorId ->
                        coroutineScope.launch {
                            repository.reportSensorMaintenance(sensorId)
                        }
                    }
                )
            }
        }
    }
}

package com.landslidealertai.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.Sensors
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.landslidealertai.domain.model.Sensor
import com.landslidealertai.ui.theme.*

@Composable
fun SensorCard(
    sensor: Sensor,
    onReportMaintenance: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val statusColor = if (sensor.status == "WARNING") RiskHigh else ForestGreen

    Card(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(8.dp))
            .border(1.dp, BorderLight, RoundedCornerShape(8.dp)),
        colors = CardDefaults.cardColors(containerColor = AppSurface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.Sensors, contentDescription = null, tint = statusColor)
                    Spacer(modifier = Modifier.width(8.dp))
                    Column {
                        Text(
                            text = sensor.name,
                            style = MaterialTheme.typography.bodyLarge.copy(fontSize = 16.sp),
                            color = PrimaryText
                        )
                        Text(
                            text = sensor.type,
                            style = MaterialTheme.typography.labelSmall,
                            color = SecondaryText
                        )
                    }
                }

                StatusChip(
                    text = sensor.status,
                    backgroundColor = if (sensor.status == "WARNING") Color(0xFFFFE0B2) else MintAccent,
                    textColor = statusColor
                )
            }

            Spacer(modifier = Modifier.height(12.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(text = "Telemetry Output:", style = MaterialTheme.typography.bodyMedium, color = SecondaryText)
                Text(text = sensor.value, style = MaterialTheme.typography.bodyMedium, color = statusColor)
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(text = "Battery: ${sensor.batteryPercent}%", style = MaterialTheme.typography.labelSmall, color = SecondaryText)
                Text(text = "Signal: ${sensor.signalStrength}", style = MaterialTheme.typography.labelSmall, color = SecondaryText)
            }

            if (sensor.needsMaintenance) {
                Spacer(modifier = Modifier.height(8.dp))
                OutlinedButton(
                    onClick = { onReportMaintenance(sensor.sensorId) },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(6.dp)
                ) {
                    Icon(Icons.Default.Build, contentDescription = null, tint = RiskHigh)
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("REPORT MAINTENANCE", color = RiskHigh)
                }
            }
        }
    }
}

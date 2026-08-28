package com.landslidealertai.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Sync
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.landslidealertai.domain.model.Report
import com.landslidealertai.domain.model.SyncStatus
import com.landslidealertai.ui.theme.*
import java.text.SimpleDateFormat
import java.util.*

@Composable
fun ReportCard(
    report: Report,
    modifier: Modifier = Modifier
) {
    val dateFormat = SimpleDateFormat("dd MMM yyyy, hh:mm a", Locale.getDefault())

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
                Text(
                    text = report.incidentType.displayName,
                    style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.Bold),
                    color = PrimaryText
                )

                StatusChip(
                    text = report.status.displayName,
                    backgroundColor = MintAccent,
                    textColor = ForestGreen
                )
            }

            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = dateFormat.format(Date(report.timestamp)),
                style = MaterialTheme.typography.labelSmall,
                color = SecondaryText
            )

            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = report.description.ifEmpty { "Incident observation registered." },
                style = MaterialTheme.typography.bodyMedium,
                color = PrimaryText
            )

            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "GPS: ${String.format(Locale.US, "%.4f, %.4f", report.latitude, report.longitude)}",
                style = MaterialTheme.typography.labelSmall,
                color = SecondaryText
            )

            Spacer(modifier = Modifier.height(8.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                val (syncText, syncColor, icon) = when (report.syncStatus) {
                    SyncStatus.SYNCED -> Triple("Synced to Cloud", ForestGreen, Icons.Default.Check)
                    SyncStatus.PENDING -> Triple("Saved Offline (Pending Sync)", RiskHigh, Icons.Default.Sync)
                    SyncStatus.SYNCING -> Triple("Syncing...", SecondaryMint, Icons.Default.Sync)
                    SyncStatus.FAILED -> Triple("Sync Failed - Retrying", RiskCritical, Icons.Default.Warning)
                }

                Icon(icon, contentDescription = null, tint = syncColor, modifier = Modifier.size(14.dp))
                Spacer(modifier = Modifier.width(4.dp))
                Text(
                    text = syncText,
                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                    color = syncColor
                )
            }
        }
    }
}

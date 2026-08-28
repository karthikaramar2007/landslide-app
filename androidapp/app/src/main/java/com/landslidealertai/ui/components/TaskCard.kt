package com.landslidealertai.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.landslidealertai.domain.model.Task
import com.landslidealertai.domain.model.TaskState
import com.landslidealertai.ui.theme.*

@Composable
fun TaskCard(
    task: Task,
    onStartTask: (String) -> Unit,
    onCompleteTask: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val levelColor = when (task.riskLevel) {
        com.landslidealertai.domain.model.RiskLevel.CRITICAL -> RiskCritical
        com.landslidealertai.domain.model.RiskLevel.HIGH -> RiskHigh
        com.landslidealertai.domain.model.RiskLevel.MODERATE -> RiskModerate
        com.landslidealertai.domain.model.RiskLevel.LOW -> RiskLow
    }

    Card(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(8.dp))
            .border(1.dp, BorderLight, RoundedCornerShape(8.dp)),
        colors = CardDefaults.cardColors(containerColor = AppSurface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(modifier = Modifier.fillMaxWidth().height(IntrinsicSize.Min)) {
            Box(
                modifier = Modifier
                    .fillMaxHeight()
                    .width(6.dp)
                    .background(levelColor)
            )

            Column(modifier = Modifier.padding(16.dp).fillMaxWidth()) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "PRIORITY ${task.priority}",
                        style = MaterialTheme.typography.labelSmall,
                        color = levelColor
                    )
                    RiskBadge(riskLevel = task.riskLevel)
                }

                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = task.title,
                    style = MaterialTheme.typography.headlineMedium.copy(fontSize = 18.sp),
                    color = PrimaryText
                )

                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "Reason: ${task.reason}",
                    style = MaterialTheme.typography.bodyMedium,
                    color = SecondaryText
                )

                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "Distance: ${task.distanceKm} km",
                    style = MaterialTheme.typography.labelSmall,
                    color = SecondaryText
                )

                Spacer(modifier = Modifier.height(12.dp))

                when (task.status) {
                    TaskState.ASSIGNED -> {
                        Button(
                            onClick = { onStartTask(task.taskId) },
                            modifier = Modifier.fillMaxWidth(),
                            colors = ButtonDefaults.buttonColors(containerColor = ForestGreen),
                            shape = RoundedCornerShape(6.dp)
                        ) {
                            Icon(Icons.Default.PlayArrow, contentDescription = null, tint = AppSurface)
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("START INSPECTION", color = AppSurface)
                        }
                    }
                    TaskState.IN_PROGRESS -> {
                        Button(
                            onClick = { onCompleteTask(task.taskId) },
                            modifier = Modifier.fillMaxWidth(),
                            colors = ButtonDefaults.buttonColors(containerColor = SecondaryMint),
                            shape = RoundedCornerShape(6.dp)
                        ) {
                            Icon(Icons.Default.CheckCircle, contentDescription = null, tint = AppSurface)
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("COMPLETE TASK", color = AppSurface)
                        }
                    }
                    TaskState.COMPLETED -> {
                        Surface(
                            color = MintAccent,
                            shape = RoundedCornerShape(6.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                modifier = Modifier.padding(10.dp),
                                horizontalArrangement = Arrangement.Center,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(Icons.Default.CheckCircle, contentDescription = null, tint = ForestGreen)
                                Spacer(modifier = Modifier.width(6.dp))
                                Text("COMPLETED", style = MaterialTheme.typography.bodyMedium, color = ForestGreen)
                            }
                        }
                    }
                }
            }
        }
    }
}

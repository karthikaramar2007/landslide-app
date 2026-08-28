package com.landslidealertai.ui.screens.officer

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.landslidealertai.data.repository.LandslideRepository
import com.landslidealertai.domain.model.VerificationStatus
import com.landslidealertai.ui.theme.*
import kotlinx.coroutines.launch

@Composable
fun VerificationScreen(
    taskId: String,
    repository: LandslideRepository,
    onVerificationComplete: () -> Unit
) {
    var selectedStatus by remember { mutableStateOf(VerificationStatus.CONFIRMED) }
    var isSubmitted by remember { mutableStateOf(false) }
    val coroutineScope = rememberCoroutineScope()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(AppBackground)
            .padding(16.dp)
            .verticalScroll(rememberScrollState())
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(Icons.Default.Verified, contentDescription = null, tint = ForestGreen)
            Spacer(modifier = Modifier.width(8.dp))
            Text("FIELD VERIFICATION & GROUND TRUTH", style = MaterialTheme.typography.headlineMedium.copy(fontSize = 18.sp, fontWeight = FontWeight.Bold), color = PrimaryText)
        }

        Spacer(modifier = Modifier.height(16.dp))

        if (isSubmitted) {
            Card(
                modifier = Modifier.fillMaxWidth().padding(top = 24.dp),
                colors = CardDefaults.cardColors(containerColor = AppSurface),
                elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
            ) {
                Column(
                    modifier = Modifier.padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Icon(Icons.Default.CheckCircle, contentDescription = null, tint = ForestGreen, modifier = Modifier.size(64.dp))
                    Spacer(modifier = Modifier.height(16.dp))
                    Text("GROUND TRUTH SAVED", style = MaterialTheme.typography.headlineLarge.copy(fontSize = 22.sp, fontWeight = FontWeight.Bold), color = ForestGreen)
                    Spacer(modifier = Modifier.height(8.dp))
                    Text("This field verification will be ingested into the AI model evaluation pipeline for ground truth training.", style = MaterialTheme.typography.bodyMedium, color = SecondaryText)
                    Spacer(modifier = Modifier.height(20.dp))
                    Button(
                        onClick = onVerificationComplete,
                        colors = ButtonDefaults.buttonColors(containerColor = ForestGreen),
                        shape = RoundedCornerShape(8.dp)
                    ) {
                        Text("RETURN TO TASKS", color = AppSurface)
                    }
                }
            }
        } else {
            // AI Prediction Summary
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = AppSurface)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("AI PREDICTION MODEL", style = MaterialTheme.typography.labelSmall, color = SecondaryText)
                    Spacer(modifier = Modifier.height(4.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text("RISK SCORE: 89 / 100", style = MaterialTheme.typography.headlineLarge.copy(fontSize = 20.sp, fontWeight = FontWeight.Bold), color = RiskHigh)
                        Text("HIGH RISK", style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.Bold), color = RiskHigh)
                    }

                    Spacer(modifier = Modifier.height(8.dp))
                    Text("MAIN PREDICTION FACTORS:", style = MaterialTheme.typography.labelSmall, color = SecondaryText)
                    Text("• Heavy rainfall (120mm/24h)\n• High soil moisture (85%)\n• Increasing slope tilt (+3.4°/hr)\n• Steep slope angle (42°)", style = MaterialTheme.typography.bodyMedium, color = PrimaryText)
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Field Observation Summary
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = AppSurface)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("FIELD OBSERVATION DATA", style = MaterialTheme.typography.labelSmall, color = SecondaryText)
                    Spacer(modifier = Modifier.height(4.dp))
                    Text("• Ground crack visible (Width: 14 cm)\n• Active soil movement observed\n• NH-228 road shoulder affected", style = MaterialTheme.typography.bodyMedium, color = PrimaryText)
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Text("VERIFICATION GROUND TRUTH CHOICE:", style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold), color = SecondaryText)
            Spacer(modifier = Modifier.height(8.dp))

            VerificationStatus.entries.forEach { statusOption ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp)
                        .clip(RoundedCornerShape(8.dp))
                        .border(
                            1.dp,
                            if (selectedStatus == statusOption) ForestGreen else BorderLight,
                            RoundedCornerShape(8.dp)
                        )
                        .clickable { selectedStatus = statusOption },
                    colors = CardDefaults.cardColors(
                        containerColor = if (selectedStatus == statusOption) MintAccent else AppSurface
                    )
                ) {
                    Row(
                        modifier = Modifier.padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        RadioButton(
                            selected = selectedStatus == statusOption,
                            onClick = { selectedStatus = statusOption },
                            colors = RadioButtonDefaults.colors(selectedColor = ForestGreen)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(statusOption.displayName, style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.Bold), color = PrimaryText)
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            Button(
                onClick = {
                    coroutineScope.launch {
                        repository.submitVerification(
                            taskId = taskId,
                            zoneId = "LS-021",
                            officerId = "OFF-9042",
                            status = selectedStatus
                        )
                        isSubmitted = true
                    }
                },
                modifier = Modifier.fillMaxWidth().height(50.dp),
                colors = ButtonDefaults.buttonColors(containerColor = ForestGreen),
                shape = RoundedCornerShape(8.dp)
            ) {
                Text("SUBMIT VERIFICATION", style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.Bold), color = AppSurface)
            }
        }
    }
}

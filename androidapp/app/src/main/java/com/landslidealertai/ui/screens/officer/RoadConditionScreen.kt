package com.landslidealertai.ui.screens.officer

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AddAPhoto
import androidx.compose.material.icons.filled.AltRoute
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.landslidealertai.data.repository.LandslideRepository
import com.landslidealertai.domain.model.RoadStatus
import com.landslidealertai.ui.theme.*
import kotlinx.coroutines.launch

@Composable
fun RoadConditionScreen(
    repository: LandslideRepository,
    onBack: () -> Unit
) {
    var roadName by remember { mutableStateOf("NH-228 Tawang Pass Highway") }
    var selectedStatus by remember { mutableStateOf(RoadStatus.PARTIALLY_BLOCKED) }
    var description by remember { mutableStateOf("Small debris slip blocking eastbound lane. One lane operational.") }
    var isSaved by remember { mutableStateOf(false) }

    val coroutineScope = rememberCoroutineScope()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(AppBackground)
            .padding(16.dp)
            .verticalScroll(rememberScrollState())
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(Icons.Default.AltRoute, contentDescription = null, tint = ForestGreen)
            Spacer(modifier = Modifier.width(8.dp))
            Text("ROAD CONDITION INSPECTION", style = MaterialTheme.typography.headlineMedium.copy(fontSize = 18.sp, fontWeight = FontWeight.Bold), color = PrimaryText)
        }

        Spacer(modifier = Modifier.height(16.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = AppSurface)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                OutlinedTextField(
                    value = roadName,
                    onValueChange = { roadName = it },
                    label = { Text("Road / Highway Name") },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(8.dp)
                )

                Spacer(modifier = Modifier.height(16.dp))

                Text("ROAD STATUS:", style = MaterialTheme.typography.labelSmall, color = SecondaryText)
                Spacer(modifier = Modifier.height(8.dp))

                RoadStatus.entries.forEach { statusOption ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 4.dp),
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

                Spacer(modifier = Modifier.height(16.dp))

                OutlinedTextField(
                    value = description,
                    onValueChange = { description = it },
                    label = { Text("Description & Detour Advice") },
                    modifier = Modifier.fillMaxWidth().height(100.dp),
                    shape = RoundedCornerShape(8.dp)
                )

                Spacer(modifier = Modifier.height(16.dp))

                Button(
                    onClick = { },
                    modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.buttonColors(containerColor = SecondaryMint),
                    shape = RoundedCornerShape(6.dp)
                ) {
                    Icon(Icons.Default.AddAPhoto, contentDescription = null, tint = AppSurface)
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("ATTACH ROAD EVIDENCE PHOTO", color = AppSurface)
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        if (isSaved) {
            Surface(color = MintAccent, shape = RoundedCornerShape(8.dp), modifier = Modifier.fillMaxWidth()) {
                Text(
                    text = "Road status updated and published to GIS map layer ✓",
                    modifier = Modifier.padding(16.dp),
                    style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold),
                    color = ForestGreen
                )
            }
            Spacer(modifier = Modifier.height(12.dp))
        }

        Button(
            onClick = {
                coroutineScope.launch {
                    repository.updateRoadCondition(
                        roadId = "ROAD-${System.currentTimeMillis()}",
                        name = roadName,
                        status = selectedStatus,
                        lat = 27.5861,
                        lng = 91.8590,
                        description = description,
                        photoPath = null
                    )
                    isSaved = true
                }
            },
            modifier = Modifier.fillMaxWidth().height(50.dp),
            colors = ButtonDefaults.buttonColors(containerColor = ForestGreen),
            shape = RoundedCornerShape(8.dp)
        ) {
            Text("UPDATE ROAD STATUS", style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.Bold), color = AppSurface)
        }
    }
}

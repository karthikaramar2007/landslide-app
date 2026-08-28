package com.landslidealertai.ui.screens.officer

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.landslidealertai.R
import com.landslidealertai.data.repository.LandslideRepository
import com.landslidealertai.domain.model.RiskLevel
import com.landslidealertai.ui.components.*
import com.landslidealertai.ui.theme.*

import com.landslidealertai.services.LocationService
import android.location.Geocoder
import java.util.Locale
import kotlinx.coroutines.launch

@Composable
fun OfficerHomeScreen(
    repository: LandslideRepository,
    locationService: LocationService,
    onStartPriorityTask: () -> Unit,
    onViewSensors: () -> Unit,
    onOpenSyncCenter: () -> Unit
) {
    val isOnline by repository.isOnline.collectAsState()
    val pendingCount by repository.pendingSyncCount.collectAsState(initial = 0)
    val riskZones by repository.riskZones.collectAsState(initial = emptyList())
    val reports by repository.reports.collectAsState(initial = emptyList())
    val sensors by repository.sensors.collectAsState(initial = emptyList())

    val context = androidx.compose.ui.platform.LocalContext.current
    var locationName by remember { mutableStateOf("Locating...") }
    val scope = rememberCoroutineScope()

    LaunchedEffect(Unit) {
        scope.launch {
            try {
                val (lat, lng) = locationService.getCurrentLocation()
                val geocoder = Geocoder(context, Locale.getDefault())
                val addresses = geocoder.getFromLocation(lat, lng, 1)
                if (!addresses.isNullOrEmpty()) {
                    val address = addresses[0]
                    locationName = "${address.subAdminArea ?: address.locality ?: "Unknown"}, ${address.adminArea ?: "Unknown"}"
                } else {
                    locationName = "${lat}, ${lng}"
                }
            } catch (e: Exception) {
                locationName = "Location available"
            }
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(AppBackground)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
                .verticalScroll(rememberScrollState())
        ) {
            // Header Greeting
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = stringResource(R.string.greeting_officer),
                        style = MaterialTheme.typography.headlineLarge.copy(fontSize = 20.sp, fontWeight = FontWeight.Bold),
                        color = ForestGreen
                    )
                    Text(
                        text = stringResource(R.string.location_district),
                        style = MaterialTheme.typography.bodyMedium,
                        color = SecondaryText
                    )
                }

                Surface(
                    color = SurfaceContainerLow,
                    shape = RoundedCornerShape(16.dp),
                    border = androidx.compose.foundation.BorderStroke(1.dp, BorderLight)
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(Icons.Default.LocationOn, contentDescription = null, tint = ForestGreen, modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(text = locationName, style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold), color = PrimaryText)
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // KPI Stat Cards Grid (2-column layout)
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                KpiStatCard(
                    title = stringResource(R.string.active_alerts),
                    value = "3",
                    subtitle = "2 Critical • 1 High",
                    icon = Icons.Default.NotificationsActive,
                    accentColor = RiskCritical,
                    modifier = Modifier.weight(1f)
                )

                KpiStatCard(
                    title = stringResource(R.string.high_risk_zones),
                    value = "${riskZones.count { it.riskLevel == RiskLevel.CRITICAL || it.riskLevel == RiskLevel.HIGH }}",
                    subtitle = "Tawang Pass & Subansiri",
                    icon = Icons.Default.Warning,
                    accentColor = RiskHigh,
                    modifier = Modifier.weight(1f)
                )
            }

            Spacer(modifier = Modifier.height(10.dp))

            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                KpiStatCard(
                    title = stringResource(R.string.active_iot_sensors),
                    value = "${sensors.size}",
                    subtitle = "Tilt, Rain & Soil Moisture",
                    icon = Icons.Default.Sensors,
                    accentColor = ForestGreen,
                    modifier = Modifier.weight(1f),
                    onClick = onViewSensors
                )

                KpiStatCard(
                    title = stringResource(R.string.field_reports_count),
                    value = "${reports.size}",
                    subtitle = "$pendingCount pending room sync",
                    icon = Icons.Default.Assignment,
                    accentColor = SecondaryMint,
                    modifier = Modifier.weight(1f),
                    onClick = onOpenSyncCenter
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Main Risk Assessment Card
            RiskCard(
                riskLevel = RiskLevel.HIGH,
                riskScore = 87,
                rainfall = "HIGH (120mm/24h)",
                soilMoisture = "HIGH (85%)",
                groundMovement = "INCREASING (+3.4°/hr)",
                slope = "STEEP (42°)"
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Monitoring Table of Risk Zones using CleanTable
            Text(
                text = "MONITORED RISK ZONES (NORTH-EAST INDIA)",
                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                color = SecondaryText
            )
            Spacer(modifier = Modifier.height(8.dp))

            val tableHeaders = listOf("Zone Name", "Risk Score", "Rainfall", "Movement", "Action")
            val tableRows = riskZones.map { zone ->
                listOf(
                    @Composable { Text(zone.name, fontWeight = FontWeight.Bold, color = PrimaryText) },
                    @Composable { StatusBadge(riskLevel = zone.riskLevel) },
                    @Composable { Text(zone.rainfall, style = MaterialTheme.typography.bodySmall) },
                    @Composable { Text(zone.groundMovement, style = MaterialTheme.typography.bodySmall, color = riskColor(zone.riskScore)) },
                    @Composable {
                        TextButton(onClick = onStartPriorityTask) {
                            Text("INSPECT", color = ForestGreen, fontWeight = FontWeight.Bold, fontSize = 11.sp)
                        }
                    }
                )
            }

            CleanTable(headers = tableHeaders, rows = tableRows)

            Spacer(modifier = Modifier.height(20.dp))

            PrimaryButton(
                text = stringResource(R.string.start_priority_task),
                onClick = onStartPriorityTask,
                icon = Icons.Default.PlayArrow
            )
        }
    }
}

package com.landslidealertai.ui.screens.citizen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AddAlert
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material.icons.filled.Warning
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
fun CitizenHomeScreen(
    repository: LandslideRepository,
    locationService: LocationService,
    onReportIncident: () -> Unit,
    onViewAlerts: () -> Unit
) {
    val isOnline by repository.isOnline.collectAsState()
    val pendingCount by repository.pendingSyncCount.collectAsState(initial = 0)
    var dangerWarningActive by remember { mutableStateOf(true) }

    val context = androidx.compose.ui.platform.LocalContext.current
    var locationName by remember { mutableStateOf("Locating...") }
    var locationState by remember { mutableStateOf("Locating...") }
    val scope = rememberCoroutineScope()

    LaunchedEffect(Unit) {
        scope.launch {
            try {
                val (lat, lng) = locationService.getCurrentLocation()
                val geocoder = Geocoder(context, Locale.getDefault())
                val addresses = geocoder.getFromLocation(lat, lng, 1)
                if (!addresses.isNullOrEmpty()) {
                    val address = addresses[0]
                    locationName = "${address.subAdminArea ?: address.locality ?: "Unknown"}"
                    locationState = "${address.adminArea ?: "Unknown"}"
                } else {
                    locationName = "$lat"
                    locationState = "$lng"
                }
            } catch (e: Exception) {
                locationName = "Location available"
                locationState = ""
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
            // Location Header
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = stringResource(R.string.citizen_location_title),
                        style = MaterialTheme.typography.labelSmall,
                        color = SecondaryText
                    )
                    Text(
                        text = locationName,
                        style = MaterialTheme.typography.headlineLarge.copy(fontSize = 20.sp, fontWeight = FontWeight.Bold),
                        color = PrimaryText
                    )
                }

                Surface(color = SurfaceContainerLow, shape = RoundedCornerShape(16.dp), border = androidx.compose.foundation.BorderStroke(1.dp, BorderLight)) {
                    Row(modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp), verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.LocationOn, contentDescription = null, tint = ForestGreen, modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(locationState, style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold), color = PrimaryText)
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // "Am I in danger?" Primary Status Banner
            CleanCard(
                backgroundColor = if (dangerWarningActive) Color(0xFFFFEBEE) else MintAccent,
                borderColor = if (dangerWarningActive) RiskCritical.copy(alpha = 0.4f) else ForestGreen.copy(alpha = 0.4f),
                elevation = 2.dp
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = if (dangerWarningActive) Icons.Default.Warning else Icons.Default.Shield,
                            contentDescription = null,
                            tint = if (dangerWarningActive) RiskCritical else ForestGreen
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = stringResource(R.string.am_i_in_danger),
                            style = MaterialTheme.typography.headlineMedium.copy(fontSize = 18.sp, fontWeight = FontWeight.Bold),
                            color = if (dangerWarningActive) RiskCritical else ForestGreen
                        )
                    }

                    StatusBadge(riskLevel = if (dangerWarningActive) RiskLevel.CRITICAL else RiskLevel.LOW)
                }

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = if (dangerWarningActive)
                        "HIGH LANDSLIDE RISK DETECTED NEAR YOUR VILLAGE.\nReason: Heavy rainfall (120mm) + Ground displacement.\nAvoid Tawang Pass Cut Road (NH-13). Follow authority instructions."
                    else
                        stringResource(R.string.no_active_warning),
                    style = MaterialTheme.typography.bodyLarge,
                    color = PrimaryText
                )

                if (dangerWarningActive) {
                    Spacer(modifier = Modifier.height(14.dp))
                    DangerButton(
                        text = "VIEW EMERGENCY WARNING & SAFETY GUIDELINES",
                        onClick = onViewAlerts,
                        icon = Icons.Default.AddAlert
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Local Weather & Sensor Telemetry
            CleanCard {
                Text("LOCAL WEATHER & TELEMETRY", style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold), color = SecondaryText)
                Spacer(modifier = Modifier.height(8.dp))
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    Text("Rainfall Rate:", style = MaterialTheme.typography.bodyMedium, color = SecondaryText)
                    Text("Heavy (120 mm/24h)", style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold), color = RiskHigh)
                }
                Spacer(modifier = Modifier.height(4.dp))
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    Text("Soil Saturation:", style = MaterialTheme.typography.bodyMedium, color = SecondaryText)
                    Text("High (85%)", style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold), color = RiskHigh)
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            // Primary Incident Reporting Button
            PrimaryButton(
                text = stringResource(R.string.report_an_incident),
                onClick = onReportIncident
            )
        }
    }
}

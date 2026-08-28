package com.landslidealertai.ui.screens.citizen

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
import com.landslidealertai.ui.components.AlertCard
import com.landslidealertai.ui.theme.*

@Composable
fun CitizenAlertsScreen(
    repository: LandslideRepository,
    onOpenSafetyInstructions: () -> Unit
) {
    val alerts by repository.alerts.collectAsState(initial = emptyList())

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(AppBackground)
            .padding(16.dp)
    ) {
        Text(
            text = "DISASTER ALERTS & WARNINGS",
            style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.Bold),
            color = ForestGreen
        )
        Text(
            text = "Official early warnings issued by AI monitoring center",
            style = MaterialTheme.typography.bodyMedium,
            color = SecondaryText
        )

        Spacer(modifier = Modifier.height(16.dp))

        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(alerts, key = { it.alertId }) { alert ->
                AlertCard(
                    alert = alert,
                    onActionClick = onOpenSafetyInstructions
                )
            }
        }
    }
}

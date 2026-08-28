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
import com.landslidealertai.ui.components.ReportCard
import com.landslidealertai.ui.theme.*

@Composable
fun CitizenMyReportsScreen(
    repository: LandslideRepository
) {
    val reports by repository.reports.collectAsState(initial = emptyList())

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(AppBackground)
            .padding(16.dp)
    ) {
        Text(
            text = "MY SUBMITTED REPORTS",
            style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.Bold),
            color = ForestGreen
        )
        Text(
            text = "Live tracking & authority verification status",
            style = MaterialTheme.typography.bodyMedium,
            color = SecondaryText
        )

        Spacer(modifier = Modifier.height(16.dp))

        if (reports.isEmpty()) {
            Box(
                modifier = Modifier.fillMaxSize().padding(24.dp),
                contentAlignment = androidx.compose.ui.Alignment.Center
            ) {
                Text(
                    text = "No reports submitted yet.",
                    style = MaterialTheme.typography.bodyLarge,
                    color = SecondaryText
                )
            }
        } else {
            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(reports, key = { it.reportId }) { report ->
                    ReportCard(report = report)
                }
            }
        }
    }
}

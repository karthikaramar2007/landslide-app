package com.landslidealertai.ui.screens.citizen

import androidx.compose.runtime.Composable
import com.landslidealertai.data.repository.LandslideRepository
import com.landslidealertai.domain.model.IncidentType
import com.landslidealertai.services.LocationService
import com.landslidealertai.ui.screens.officer.OfficerReportScreen

@Composable
fun CitizenReportScreen(
    repository: LandslideRepository,
    locationService: LocationService,
    initialIncidentType: IncidentType? = null,
    onReportSubmitted: () -> Unit
) {
    OfficerReportScreen(
        repository = repository,
        locationService = locationService,
        initialIncidentType = initialIncidentType,
        onReportSubmitted = onReportSubmitted
    )
}

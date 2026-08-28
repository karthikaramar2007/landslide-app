package com.landslidealertai.ui.screens.officer

import android.Manifest
import android.content.pm.PackageManager
import android.graphics.Bitmap
import android.net.Uri
import android.provider.MediaStore
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.activity.result.launch
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.ContextCompat
import com.landslidealertai.R
import com.landslidealertai.data.repository.LandslideRepository
import com.landslidealertai.domain.model.IncidentType
import com.landslidealertai.domain.model.Report
import com.landslidealertai.services.LocationService
import com.landslidealertai.ui.components.*
import com.landslidealertai.ui.theme.*
import kotlinx.coroutines.launch
import java.util.Locale

@Composable
fun OfficerReportScreen(
    repository: LandslideRepository,
    locationService: LocationService,
    initialIncidentType: IncidentType? = null,
    onReportSubmitted: () -> Unit
) {
    val context = LocalContext.current
    val coroutineScope = rememberCoroutineScope()
    val isOnline by repository.isOnline.collectAsState()

    var currentStep by remember { mutableStateOf(1) }
    var selectedIncident by remember { mutableStateOf(initialIncidentType ?: IncidentType.LANDSLIDE) }
    var description by remember { mutableStateOf("") }

    // Camera State
    var photoBitmap by remember { mutableStateOf<Bitmap?>(null) }
    var photoConfirmed by remember { mutableStateOf(false) }
    var cameraPermissionDenied by remember { mutableStateOf(false) }

    // GPS State
    var latitude by remember { mutableStateOf(27.5861) }
    var longitude by remember { mutableStateOf(91.8590) }
    var placeName by remember { mutableStateOf("Tawang Pass Sector, Arunachal Pradesh") }
    var locationPermissionDenied by remember { mutableStateOf(false) }
    var isFetchingLocation by remember { mutableStateOf(false) }

    var isSubmitted by remember { mutableStateOf(false) }

    // Camera Capture Launcher
    val cameraLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.TakePicturePreview()
    ) { bitmap ->
        if (bitmap != null) {
            photoBitmap = bitmap
            photoConfirmed = false
            cameraPermissionDenied = false
        }
    }

    // Camera Permission Launcher
    val cameraPermissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { isGranted ->
        if (isGranted) {
            cameraPermissionDenied = false
            cameraLauncher.launch()
        } else {
            cameraPermissionDenied = true
        }
    }

    // Location Permission Launcher
    val locationPermissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestMultiplePermissions()
    ) { permissions ->
        val granted = permissions[Manifest.permission.ACCESS_FINE_LOCATION] == true ||
                permissions[Manifest.permission.ACCESS_COARSE_LOCATION] == true
        if (granted) {
            locationPermissionDenied = false
            coroutineScope.launch {
                isFetchingLocation = true
                val (lat, lng) = locationService.getCurrentLocation()
                latitude = lat
                longitude = lng
                placeName = locationService.getPlaceName(lat, lng)
                isFetchingLocation = false
            }
        } else {
            locationPermissionDenied = true
        }
    }

    // Fetch initial location
    LaunchedEffect(Unit) {
        val hasFine = ContextCompat.checkSelfPermission(context, Manifest.permission.ACCESS_FINE_LOCATION) == PackageManager.PERMISSION_GRANTED
        val hasCoarse = ContextCompat.checkSelfPermission(context, Manifest.permission.ACCESS_COARSE_LOCATION) == PackageManager.PERMISSION_GRANTED

        if (hasFine || hasCoarse) {
            isFetchingLocation = true
            val (lat, lng) = locationService.getCurrentLocation()
            latitude = lat
            longitude = lng
            placeName = locationService.getPlaceName(lat, lng)
            isFetchingLocation = false
        } else {
            locationPermissionLauncher.launch(
                arrayOf(Manifest.permission.ACCESS_FINE_LOCATION, Manifest.permission.ACCESS_COARSE_LOCATION)
            )
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(AppBackground)
            .padding(16.dp)
            .verticalScroll(rememberScrollState())
    ) {
        // Step Indicator Bar
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            StepChip(stepNumber = 1, title = stringResource(R.string.step_observation), isActive = currentStep == 1, isDone = currentStep > 1)
            StepChip(stepNumber = 2, title = stringResource(R.string.step_evidence), isActive = currentStep == 2, isDone = currentStep > 2)
            StepChip(stepNumber = 3, title = stringResource(R.string.step_confirm), isActive = currentStep == 3, isDone = false)
        }

        Spacer(modifier = Modifier.height(16.dp))

        if (isSubmitted) {
            CleanCard(elevation = 4.dp) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Icon(Icons.Default.CheckCircle, contentDescription = null, tint = ForestGreen, modifier = Modifier.size(64.dp))
                    Spacer(modifier = Modifier.height(16.dp))
                    Text(
                        stringResource(R.string.report_submitted_success),
                        style = MaterialTheme.typography.headlineMedium.copy(fontSize = 18.sp, fontWeight = FontWeight.Bold),
                        color = ForestGreen
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = if (isOnline) "Your field report has been synced to cloud disaster platform." else "You are offline. Report saved to Room DB queue and will sync automatically when network restores.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = SecondaryText
                    )
                    Spacer(modifier = Modifier.height(20.dp))
                    PrimaryButton(
                        text = "BACK TO DASHBOARD",
                        onClick = {
                            currentStep = 1
                            isSubmitted = false
                            photoBitmap = null
                            photoConfirmed = false
                            description = ""
                            onReportSubmitted()
                        }
                    )
                }
            }
        } else {
            when (currentStep) {
                1 -> {
                    // STEP 1: Incident Type Selection
                    Text("STEP 1: SELECT OBSERVED INCIDENT TYPE", style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold), color = SecondaryText)
                    Spacer(modifier = Modifier.height(12.dp))

                    val incidentOptions = IncidentType.entries
                    incidentOptions.forEach { option ->
                        val isSelected = selectedIncident == option
                        CleanCard(
                            modifier = Modifier
                                .padding(vertical = 4.dp)
                                .clickable { selectedIncident = option },
                            backgroundColor = if (isSelected) MintAccent else AppSurface,
                            borderColor = if (isSelected) ForestGreen else BorderLight
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    RadioButton(
                                        selected = isSelected,
                                        onClick = { selectedIncident = option },
                                        colors = RadioButtonDefaults.colors(selectedColor = ForestGreen)
                                    )
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text(
                                        text = option.displayName,
                                        style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.Bold),
                                        color = PrimaryText
                                    )
                                }
                                Icon(Icons.Default.ChevronRight, contentDescription = null, tint = SecondaryText)
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(20.dp))

                    PrimaryButton(
                        text = "NEXT: CAPTURE EVIDENCE & GPS",
                        onClick = { currentStep = 2 }
                    )
                }

                2 -> {
                    // STEP 2: Evidence Capture & GPS Location
                    Text("STEP 2: EVIDENCE CAPTURE & LOCATION", style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold), color = SecondaryText)
                    Spacer(modifier = Modifier.height(12.dp))

                    // Camera Section
                    CleanCard {
                        Text("PHOTO EVIDENCE", style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold), color = SecondaryText)
                        Spacer(modifier = Modifier.height(8.dp))

                        if (cameraPermissionDenied) {
                            Surface(color = RiskCritical.copy(alpha = 0.1f), shape = RoundedCornerShape(8.dp), modifier = Modifier.fillMaxWidth()) {
                                Column(modifier = Modifier.padding(12.dp)) {
                                    Text(stringResource(R.string.camera_permission_denied), color = RiskCritical, style = MaterialTheme.typography.bodySmall)
                                    Spacer(modifier = Modifier.height(6.dp))
                                    SecondaryButton(
                                        text = stringResource(R.string.retry_permission),
                                        onClick = { cameraPermissionLauncher.launch(Manifest.permission.CAMERA) }
                                    )
                                }
                            }
                        } else if (photoBitmap != null) {
                            Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.fillMaxWidth()) {
                                Image(
                                    bitmap = photoBitmap!!.asImageBitmap(),
                                    contentDescription = "Captured Evidence Photo",
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(180.dp)
                                        .clip(RoundedCornerShape(8.dp))
                                )
                                Spacer(modifier = Modifier.height(10.dp))
                                Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
                                    SecondaryButton(
                                        text = stringResource(R.string.retake_photo),
                                        onClick = {
                                            if (ContextCompat.checkSelfPermission(context, Manifest.permission.CAMERA) == PackageManager.PERMISSION_GRANTED) {
                                                cameraLauncher.launch()
                                            } else {
                                                cameraPermissionLauncher.launch(Manifest.permission.CAMERA)
                                            }
                                        },
                                        modifier = Modifier.weight(1f)
                                    )
                                    PrimaryButton(
                                        text = if (photoConfirmed) "CONFIRMED ✓" else stringResource(R.string.confirm_photo),
                                        onClick = { photoConfirmed = true },
                                        modifier = Modifier.weight(1f)
                                    )
                                }
                            }
                        } else {
                            PrimaryButton(
                                text = stringResource(R.string.take_photo),
                                onClick = {
                                    if (ContextCompat.checkSelfPermission(context, Manifest.permission.CAMERA) == PackageManager.PERMISSION_GRANTED) {
                                        cameraLauncher.launch()
                                    } else {
                                        cameraPermissionLauncher.launch(Manifest.permission.CAMERA)
                                    }
                                },
                                icon = Icons.Default.CameraAlt
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(14.dp))

                    // GPS Location Section with Preview Map
                    CleanCard {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text("GPS COORDINATES & PLACE", style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold), color = SecondaryText)
                            if (isFetchingLocation) {
                                CircularProgressIndicator(modifier = Modifier.size(16.dp), strokeWidth = 2.dp, color = ForestGreen)
                            }
                        }
                        Spacer(modifier = Modifier.height(8.dp))

                        if (locationPermissionDenied) {
                            Surface(color = RiskCritical.copy(alpha = 0.1f), shape = RoundedCornerShape(8.dp), modifier = Modifier.fillMaxWidth()) {
                                Column(modifier = Modifier.padding(12.dp)) {
                                    Text(stringResource(R.string.gps_permission_denied), color = RiskCritical, style = MaterialTheme.typography.bodySmall)
                                    Spacer(modifier = Modifier.height(6.dp))
                                    SecondaryButton(
                                        text = stringResource(R.string.retry_permission),
                                        onClick = {
                                            locationPermissionLauncher.launch(
                                                arrayOf(Manifest.permission.ACCESS_FINE_LOCATION, Manifest.permission.ACCESS_COARSE_LOCATION)
                                            )
                                        }
                                    )
                                }
                            }
                        } else {
                            Surface(color = SurfaceContainerLow, shape = RoundedCornerShape(8.dp), modifier = Modifier.fillMaxWidth()) {
                                Column(modifier = Modifier.padding(12.dp)) {
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Icon(Icons.Default.LocationOn, contentDescription = null, tint = ForestGreen, modifier = Modifier.size(20.dp))
                                        Spacer(modifier = Modifier.width(8.dp))
                                        Column {
                                            Text(placeName, style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.Bold), color = PrimaryText)
                                            Text(
                                                text = String.format(Locale.US, "Lat: %.4f, Lng: %.4f", latitude, longitude),
                                                style = MaterialTheme.typography.bodySmall,
                                                color = SecondaryText
                                            )
                                        }
                                    }

                                    Spacer(modifier = Modifier.height(10.dp))

                                    // Embedded Location Map Preview
                                    Box(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .height(100.dp)
                                            .clip(RoundedCornerShape(6.dp))
                                            .background(BorderLight),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Canvas(modifier = Modifier.fillMaxSize()) {
                                            val w = size.width
                                            val h = size.height
                                            // Grid lines
                                            drawLine(AppSurface, androidx.compose.ui.geometry.Offset(0f, h / 2), androidx.compose.ui.geometry.Offset(w, h / 2), strokeWidth = 2f)
                                            drawLine(AppSurface, androidx.compose.ui.geometry.Offset(w / 2, 0f), androidx.compose.ui.geometry.Offset(w / 2, h), strokeWidth = 2f)
                                        }
                                        Icon(Icons.Default.LocationOn, contentDescription = null, tint = RiskCritical, modifier = Modifier.size(32.dp))
                                    }
                                }
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(14.dp))

                    // Field Notes Form
                    FormFieldClean(
                        value = description,
                        onValueChange = { description = it },
                        label = stringResource(R.string.field_notes),
                        placeholder = "Enter ground observations, slope movement scale, blocked routes...",
                        singleLine = false,
                        modifier = Modifier.height(100.dp)
                    )

                    Spacer(modifier = Modifier.height(20.dp))

                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        SecondaryButton(
                            text = "BACK",
                            onClick = { currentStep = 1 },
                            modifier = Modifier.weight(1f)
                        )

                        PrimaryButton(
                            text = "NEXT: CONFIRM",
                            onClick = { currentStep = 3 },
                            modifier = Modifier.weight(1f)
                        )
                    }
                }

                3 -> {
                    // STEP 3: Confirm & Submit
                    Text("STEP 3: CONFIRM & SUBMIT REPORT", style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold), color = SecondaryText)
                    Spacer(modifier = Modifier.height(12.dp))

                    CleanCard {
                        SummaryRow(label = "INCIDENT TYPE", value = selectedIncident.displayName)
                        SummaryRow(label = "LOCATION NAME", value = placeName)
                        SummaryRow(label = "GPS COORDINATES", value = String.format(Locale.US, "%.4f, %.4f", latitude, longitude))
                        SummaryRow(label = "PHOTO EVIDENCE", value = if (photoBitmap != null) "Attached ✓" else "None")
                        SummaryRow(label = "FIELD NOTES", value = description.ifEmpty { "N/A" })
                    }

                    Spacer(modifier = Modifier.height(20.dp))

                    PrimaryButton(
                        text = stringResource(R.string.submit_report),
                        onClick = {
                            coroutineScope.launch {
                                val report = Report(
                                    reportId = "REP-${System.currentTimeMillis()}",
                                    userId = "OFFICER-402",
                                    incidentType = selectedIncident,
                                    latitude = latitude,
                                    longitude = longitude,
                                    locationName = placeName,
                                    timestamp = System.currentTimeMillis(),
                                    description = description,
                                    photoPath = if (photoBitmap != null) "captured_photo_${System.currentTimeMillis()}.jpg" else null
                                )
                                repository.createReport(report)
                                isSubmitted = true
                            }
                        },
                        icon = Icons.Default.Send
                    )
                }
            }
        }
    }
}

@Composable
private fun StepChip(stepNumber: Int, title: String, isActive: Boolean, isDone: Boolean) {
    Surface(
        color = if (isDone) MintAccent else if (isActive) ForestGreen else SurfaceContainerLow,
        shape = RoundedCornerShape(16.dp)
    ) {
        Text(
            text = title,
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold, fontSize = 10.sp),
            color = if (isDone) ForestGreen else if (isActive) AppSurface else SecondaryText
        )
    }
}

@Composable
private fun SummaryRow(label: String, value: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(text = label, style = MaterialTheme.typography.labelSmall, color = SecondaryText)
        Text(text = value, style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold), color = PrimaryText)
    }
}

package com.landslidealertai.ui.screens.officer

import android.graphics.drawable.GradientDrawable
import android.view.MotionEvent
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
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
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import com.landslidealertai.R
import com.landslidealertai.data.repository.LandslideRepository
import com.landslidealertai.domain.model.RiskZone
import com.landslidealertai.ui.components.*
import com.landslidealertai.ui.theme.*
import kotlinx.coroutines.launch
import org.osmdroid.config.Configuration
import org.osmdroid.events.MapListener
import org.osmdroid.events.ScrollEvent
import org.osmdroid.events.ZoomEvent
import org.osmdroid.tileprovider.tilesource.TileSourceFactory
import org.osmdroid.util.BoundingBox
import org.osmdroid.util.GeoPoint
import org.osmdroid.views.MapView
import org.osmdroid.views.overlay.Marker

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun OfficerMapScreen(
    repository: LandslideRepository,
    onInspectZone: (String) -> Unit
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val configuration = LocalConfiguration.current
    val isTablet = configuration.screenWidthDp >= 600

    val riskZones by repository.riskZones.collectAsState(initial = emptyList())
    var selectedZoneId by remember { mutableStateOf<String?>(null) }
    var showBottomSheet by remember { mutableStateOf(false) }
    var showLayerPicker by remember { mutableStateOf(false) }
    var visibleZones by remember { mutableStateOf<List<RiskZone>>(emptyList()) }

    val selectedZone = riskZones.find { it.id == selectedZoneId }
    val listState = rememberLazyListState()

    // osmdroid configuration
    LaunchedEffect(Unit) {
        Configuration.getInstance().userAgentValue = context.packageName
    }

    // MapView reference
    var mapViewRef by remember { mutableStateOf<MapView?>(null) }

    // Layer state
    var currentTileSource by remember { mutableStateOf("street") }

    // Function to update visible zones based on map bounds
    fun updateVisibleZones(mapView: MapView) {
        val bounds = mapView.boundingBox
        val zoom = mapView.zoomLevelDouble
        visibleZones = if (zoom >= 5.5) {
            riskZones.filter { zone ->
                bounds.contains(GeoPoint(zone.latitude, zone.longitude))
            }
        } else {
            emptyList()
        }
    }

    // Function to add/update markers on the map
    fun refreshMarkers(mapView: MapView) {
        val zoom = mapView.zoomLevelDouble
        // Remove old risk markers
        mapView.overlays.removeAll { it is Marker && (it.id?.startsWith("risk-") == true) }

        if (zoom >= 5.5) {
            riskZones.forEach { zone ->
                val marker = Marker(mapView).apply {
                    id = "risk-${zone.id}"
                    position = GeoPoint(zone.latitude, zone.longitude)
                    setAnchor(Marker.ANCHOR_CENTER, Marker.ANCHOR_CENTER)
                    title = zone.name

                    // Create colored circle drawable as icon
                    val color = riskColor(zone.riskScore)
                    val size = if (selectedZoneId == zone.id) 40 else 28
                    val drawable = GradientDrawable().apply {
                        shape = GradientDrawable.OVAL
                        setSize(size, size)
                        setColor(color.toArgb())
                        setStroke(3, Color.White.toArgb())
                    }
                    icon = drawable

                    // Show snippet only at higher zoom
                    if (zoom >= 9.0) {
                        snippet = "${zone.id} · Score: ${zone.riskScore}"
                    }

                    setOnMarkerClickListener { _, _ ->
                        selectedZoneId = zone.id
                        showBottomSheet = true
                        // Scroll panel to this zone
                        val idx = visibleZones.indexOfFirst { it.id == zone.id }
                        if (idx >= 0) {
                            scope.launch { listState.animateScrollToItem(idx) }
                        }
                        true
                    }
                }
                mapView.overlays.add(marker)
            }
        }
        mapView.invalidate()
    }

    // Animate camera to a zone
    fun animateToZone(mapView: MapView, zone: RiskZone) {
        mapView.controller.animateTo(GeoPoint(zone.latitude, zone.longitude), 11.0, 800L)
    }

    // Main layout
    if (isTablet) {
        // Tablet: Row layout — map 70%, panel 30%
        Row(modifier = Modifier.fillMaxSize()) {
            Box(modifier = Modifier.weight(0.7f).fillMaxHeight()) {
                MapContent(
                    riskZones = riskZones,
                    selectedZoneId = selectedZoneId,
                    currentTileSource = currentTileSource,
                    onMapViewCreated = { mapView ->
                        mapViewRef = mapView
                        refreshMarkers(mapView)
                        updateVisibleZones(mapView)
                    },
                    onCameraMove = { mapView ->
                        updateVisibleZones(mapView)
                        refreshMarkers(mapView)
                    },
                    onShowLayerPicker = { showLayerPicker = true }
                )
            }
            LiveRiskZonesPanel(
                visibleZones = visibleZones,
                selectedZoneId = selectedZoneId,
                listState = listState,
                onZoneSelected = { zone ->
                    selectedZoneId = zone.id
                    showBottomSheet = true
                    mapViewRef?.let { animateToZone(it, zone) }
                },
                modifier = Modifier.weight(0.3f).fillMaxHeight()
            )
        }
    } else {
        // Phone: Column layout — map top, panel bottom
        Column(modifier = Modifier.fillMaxSize()) {
            Box(modifier = Modifier.weight(0.55f).fillMaxWidth()) {
                MapContent(
                    riskZones = riskZones,
                    selectedZoneId = selectedZoneId,
                    currentTileSource = currentTileSource,
                    onMapViewCreated = { mapView ->
                        mapViewRef = mapView
                        refreshMarkers(mapView)
                        updateVisibleZones(mapView)
                    },
                    onCameraMove = { mapView ->
                        updateVisibleZones(mapView)
                        refreshMarkers(mapView)
                    },
                    onShowLayerPicker = { showLayerPicker = true }
                )
            }
            LiveRiskZonesPanel(
                visibleZones = visibleZones,
                selectedZoneId = selectedZoneId,
                listState = listState,
                onZoneSelected = { zone ->
                    selectedZoneId = zone.id
                    showBottomSheet = true
                    mapViewRef?.let { animateToZone(it, zone) }
                },
                modifier = Modifier.weight(0.45f).fillMaxWidth()
            )
        }
    }

    // Layer Picker Dialog
    if (showLayerPicker) {
        AlertDialog(
            onDismissRequest = { showLayerPicker = false },
            title = { Text("GIS Map Layer Controls", fontWeight = FontWeight.Bold) },
            text = {
                Column {
                    listOf(
                        "street" to stringResource(R.string.layer_street),
                        "satellite" to stringResource(R.string.layer_terrain)
                    ).forEach { (key, label) ->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable {
                                    currentTileSource = key
                                    mapViewRef?.let { mv ->
                                        mv.setTileSource(
                                            if (key == "satellite") TileSourceFactory.OpenTopo
                                            else TileSourceFactory.MAPNIK
                                        )
                                    }
                                }
                                .padding(vertical = 12.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            RadioButton(
                                selected = currentTileSource == key,
                                onClick = {
                                    currentTileSource = key
                                    mapViewRef?.let { mv ->
                                        mv.setTileSource(
                                            if (key == "satellite") TileSourceFactory.OpenTopo
                                            else TileSourceFactory.MAPNIK
                                        )
                                    }
                                },
                                colors = RadioButtonDefaults.colors(selectedColor = ForestGreen)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(label, style = MaterialTheme.typography.bodyLarge, color = PrimaryText)
                        }
                    }
                }
            },
            confirmButton = {
                TextButton(onClick = { showLayerPicker = false }) {
                    Text("APPLY", color = ForestGreen, fontWeight = FontWeight.Bold)
                }
            }
        )
    }

    // Detail Bottom Sheet
    if (showBottomSheet && selectedZone != null) {
        val zone = selectedZone!!
        val zoneColor = riskColor(zone.riskScore)

        ModalBottomSheet(
            onDismissRequest = {
                showBottomSheet = false
            },
            containerColor = AppSurface
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp)
                    .verticalScroll(rememberScrollState())
            ) {
                // Header
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = zone.name,
                            style = MaterialTheme.typography.headlineMedium.copy(fontSize = 20.sp, fontWeight = FontWeight.Bold),
                            color = PrimaryText
                        )
                        Text(
                            text = "Zone ID: ${zone.id} • ${getStateFromZone(zone)}",
                            style = MaterialTheme.typography.bodySmall,
                            color = SecondaryText
                        )
                    }
                    StatusBadge(riskLevel = zone.riskLevel)
                }

                Spacer(modifier = Modifier.height(16.dp))

                // AI Risk Score & Confidence
                CleanCard(backgroundColor = MintAccent.copy(alpha = 0.4f)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column {
                            Text("AI RISK SCORE", style = MaterialTheme.typography.labelSmall, color = SecondaryText)
                            Text(
                                text = "${zone.riskScore} / 100",
                                style = MaterialTheme.typography.headlineLarge.copy(fontSize = 28.sp, fontWeight = FontWeight.Bold),
                                color = zoneColor
                            )
                        }
                        Column(horizontalAlignment = Alignment.End) {
                            Text("PREDICTION CONFIDENCE", style = MaterialTheme.typography.labelSmall, color = SecondaryText)
                            Text(
                                text = "${(85 + zone.riskScore % 13)}% (High)",
                                style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.Bold),
                                color = ForestGreen
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                // Environmental Metrics Grid
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    DetailTile(title = "RAINFALL", value = zone.rainfall, modifier = Modifier.weight(1f))
                    DetailTile(title = "SOIL MOISTURE", value = zone.soilMoisture, modifier = Modifier.weight(1f))
                }
                Spacer(modifier = Modifier.height(10.dp))
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    DetailTile(title = "SLOPE TILT", value = zone.slope, modifier = Modifier.weight(1f))
                    DetailTile(title = "MOVEMENT", value = zone.groundMovement, modifier = Modifier.weight(1f))
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Impact Assessment
                Text("IMPACT ASSESSMENT", style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold), color = SecondaryText)
                Spacer(modifier = Modifier.height(6.dp))
                Text("• Affected Roads: ${zone.affectedRoads.joinToString(", ")}", style = MaterialTheme.typography.bodyMedium, color = PrimaryText)
                Text("• At-Risk Villages: ${zone.affectedVillages.joinToString(", ")}", style = MaterialTheme.typography.bodyMedium, color = PrimaryText)
                Text("• Critical Infra: Highway Bridge, Power Station", style = MaterialTheme.typography.bodyMedium, color = PrimaryText)

                Spacer(modifier = Modifier.height(16.dp))

                Text("RECOMMENDED ACTION", style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold), color = SecondaryText)
                Spacer(modifier = Modifier.height(4.dp))
                Surface(color = SurfaceContainerLow, shape = RoundedCornerShape(6.dp), modifier = Modifier.fillMaxWidth()) {
                    Text(
                        text = "Issue immediate vehicular advisory. Initiate sensor calibration and dispatch field inspection team.",
                        modifier = Modifier.padding(12.dp),
                        style = MaterialTheme.typography.bodyMedium,
                        color = PrimaryText
                    )
                }

                Spacer(modifier = Modifier.height(20.dp))

                PrimaryButton(
                    text = "INSPECT & VERIFY ZONE",
                    onClick = {
                        showBottomSheet = false
                        onInspectZone(zone.id)
                    },
                    icon = Icons.Default.Assignment
                )
            }
        }
    }
}

// ─── Map Content Composable ───────────────────────────────

@Composable
private fun MapContent(
    riskZones: List<RiskZone>,
    selectedZoneId: String?,
    currentTileSource: String,
    onMapViewCreated: (MapView) -> Unit,
    onCameraMove: (MapView) -> Unit,
    onShowLayerPicker: () -> Unit
) {
    val context = LocalContext.current

    Box(modifier = Modifier.fillMaxSize()) {
        AndroidView(
            factory = { ctx ->
                MapView(ctx).apply {
                    setTileSource(TileSourceFactory.MAPNIK)
                    setMultiTouchControls(true)
                    minZoomLevel = 3.0
                    maxZoomLevel = 18.0

                    // Initial camera: Asia/India overview
                    controller.setZoom(3.0)
                    controller.setCenter(GeoPoint(20.0, 78.0))

                    // Listen for camera movements
                    addMapListener(object : MapListener {
                        override fun onScroll(event: ScrollEvent?): Boolean {
                            onCameraMove(this@apply)
                            return true
                        }
                        override fun onZoom(event: ZoomEvent?): Boolean {
                            onCameraMove(this@apply)
                            return true
                        }
                    })

                    onMapViewCreated(this)
                }
            },
            update = { mapView ->
                // Update tile source on layer change
                mapView.setTileSource(
                    if (currentTileSource == "satellite") TileSourceFactory.OpenTopo
                    else TileSourceFactory.MAPNIK
                )
            },
            modifier = Modifier.fillMaxSize()
        )

        // Title Banner
        Surface(
            color = AppSurface.copy(alpha = 0.92f),
            shape = RoundedCornerShape(8.dp),
            shadowElevation = 4.dp,
            modifier = Modifier
                .align(Alignment.TopStart)
                .padding(12.dp)
        ) {
            Row(
                modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(Icons.Default.Map, contentDescription = null, tint = ForestGreen, modifier = Modifier.size(18.dp))
                Spacer(modifier = Modifier.width(6.dp))
                Column {
                    Text(
                        text = stringResource(R.string.map_title),
                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold, fontSize = 11.sp),
                        color = PrimaryText
                    )
                    Text(
                        text = "AR • AS • MN • ML • MZ • NL • SK • TR",
                        style = MaterialTheme.typography.labelSmall.copy(fontSize = 9.sp),
                        color = SecondaryText
                    )
                }
            }
        }

        // Map Legend
        MapLegend(
            modifier = Modifier
                .align(Alignment.BottomStart)
                .padding(12.dp)
        )

        // Map Controls (Layers button)
        Column(
            modifier = Modifier
                .align(Alignment.TopEnd)
                .padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Surface(
                shape = RoundedCornerShape(8.dp),
                color = AppSurface,
                shadowElevation = 4.dp
            ) {
                IconButton(onClick = onShowLayerPicker) {
                    Icon(Icons.Default.Layers, contentDescription = "Layers", tint = PrimaryText)
                }
            }
        }
    }
}

// ─── Live Risk Zones Panel ────────────────────────────────

@Composable
private fun LiveRiskZonesPanel(
    visibleZones: List<RiskZone>,
    selectedZoneId: String?,
    listState: androidx.compose.foundation.lazy.LazyListState,
    onZoneSelected: (RiskZone) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .background(AppBackground)
            .padding(horizontal = 12.dp, vertical = 8.dp)
    ) {
        // Panel Header
        Row(
            modifier = Modifier.fillMaxWidth().padding(bottom = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(Icons.Default.Warning, contentDescription = null, tint = ForestGreen, modifier = Modifier.size(18.dp))
            Spacer(modifier = Modifier.width(6.dp))
            Text(
                text = "LIVE RISK ZONES",
                style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold, letterSpacing = 1.sp),
                color = PrimaryText
            )
            Spacer(modifier = Modifier.weight(1f))
            Surface(
                shape = RoundedCornerShape(12.dp),
                color = if (visibleZones.isNotEmpty()) MintAccent else BorderLight
            ) {
                Text(
                    text = "${visibleZones.size}",
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp),
                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                    color = if (visibleZones.isNotEmpty()) ForestGreen else SecondaryText
                )
            }
        }

        if (visibleZones.isEmpty()) {
            // Empty state
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Icon(
                        Icons.Default.Explore,
                        contentDescription = null,
                        tint = TextMuted,
                        modifier = Modifier.size(40.dp)
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "No active risk zones detected in this area.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = TextMuted
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "Zoom into North-East India to see risk data.",
                        style = MaterialTheme.typography.bodySmall,
                        color = TextMuted
                    )
                }
            }
        } else {
            LazyColumn(
                state = listState,
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(visibleZones, key = { it.id }) { zone ->
                    RiskZoneCard(
                        zone = zone,
                        isSelected = selectedZoneId == zone.id,
                        onClick = { onZoneSelected(zone) }
                    )
                }
            }
        }
    }
}

// ─── Risk Zone Card ───────────────────────────────────────

@Composable
private fun RiskZoneCard(
    zone: RiskZone,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    val color = riskColor(zone.riskScore)
    val borderColor = if (isSelected) color else BorderLight

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(10.dp))
            .border(if (isSelected) 2.dp else 1.dp, borderColor, RoundedCornerShape(10.dp))
            .clickable { onClick() },
        colors = CardDefaults.cardColors(
            containerColor = if (isSelected) color.copy(alpha = 0.08f) else AppSurface
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = if (isSelected) 4.dp else 1.dp)
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Risk dot
            Box(
                modifier = Modifier
                    .size(14.dp)
                    .clip(CircleShape)
                    .background(color)
                    .border(1.dp, Color.White, CircleShape)
            )
            Spacer(modifier = Modifier.width(10.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = zone.name,
                    style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.SemiBold),
                    color = PrimaryText,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = "${getStateFromZone(zone)} • ${zone.id}",
                    style = MaterialTheme.typography.labelSmall,
                    color = SecondaryText
                )
            }

            Column(horizontalAlignment = Alignment.End) {
                Text(
                    text = "${zone.riskScore}",
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                    color = color
                )
                StatusBadge(riskLevel = zone.riskLevel)
            }
        }
    }
}

// ─── Detail Tile ──────────────────────────────────────────

@Composable
private fun DetailTile(title: String, value: String, modifier: Modifier = Modifier) {
    CleanCard(modifier = modifier, elevation = 1.dp) {
        Text(text = title, style = MaterialTheme.typography.labelSmall, color = SecondaryText)
        Spacer(modifier = Modifier.height(4.dp))
        Text(text = value, style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.Bold), color = PrimaryText)
    }
}

// ─── Helper: Get state name from zone coordinates ────────

private fun getStateFromZone(zone: RiskZone): String {
    return when {
        zone.latitude >= 27.0 && zone.longitude >= 91.0 && zone.longitude < 95.5 -> "Arunachal Pradesh"
        zone.latitude >= 27.0 && zone.longitude < 89.5 -> "Sikkim"
        zone.latitude in 25.5..27.0 && zone.longitude >= 93.5 -> "Nagaland"
        zone.latitude in 25.0..27.0 && zone.longitude in 90.0..93.5 -> "Assam"
        zone.latitude in 25.0..26.0 && zone.longitude in 90.0..92.5 -> "Meghalaya"
        zone.latitude in 24.0..25.5 && zone.longitude >= 93.0 -> "Manipur"
        zone.latitude in 22.0..24.5 && zone.longitude in 92.0..94.0 -> "Mizoram"
        zone.latitude in 23.0..25.0 && zone.longitude in 91.0..92.5 -> "Tripura"
        else -> "North-East India"
    }
}

package com.landslidealertai.ui.screens.profile

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.landslidealertai.R
import com.landslidealertai.data.repository.LandslideRepository
import com.landslidealertai.ui.components.*
import com.landslidealertai.ui.theme.*
import com.landslidealertai.utils.AppLanguage
import com.landslidealertai.utils.LanguageManager
import com.landslidealertai.domain.model.RiskLevel
import kotlinx.coroutines.launch

// ----------------------------------------------------
// 1. Language Selection Screen
// ----------------------------------------------------
@Composable
fun LanguageSelectionScreen(
    onBack: () -> Unit
) {
    val context = LocalContext.current
    val currentLang by LanguageManager.currentLanguage

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(AppBackground)
            .padding(16.dp)
            .verticalScroll(rememberScrollState())
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(bottom = 16.dp)
        ) {
            IconButton(onClick = onBack) {
                Icon(Icons.Default.ArrowBack, contentDescription = "Back", tint = PrimaryText)
            }
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = stringResource(R.string.profile_app_language),
                style = MaterialTheme.typography.headlineMedium.copy(fontSize = 18.sp, fontWeight = FontWeight.Bold),
                color = PrimaryText
            )
        }

        CleanCard {
            Text("Select Application Language", style = MaterialTheme.typography.labelSmall, color = SecondaryText)
            Spacer(modifier = Modifier.height(12.dp))

            AppLanguage.entries.forEachIndexed { index, lang ->
                val isSelected = currentLang == lang
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { LanguageManager.setLanguage(context, lang) }
                        .padding(vertical = 12.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        RadioButton(
                            selected = isSelected,
                            onClick = { LanguageManager.setLanguage(context, lang) },
                            colors = RadioButtonDefaults.colors(selectedColor = ForestGreen)
                        )
                        Spacer(modifier = Modifier.width(12.dp))
                        Column {
                            Text(
                                text = lang.nativeName,
                                style = MaterialTheme.typography.bodyLarge.copy(
                                    fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal
                                ),
                                color = PrimaryText
                            )
                            Text(
                                text = lang.displayName,
                                style = MaterialTheme.typography.bodySmall,
                                color = SecondaryText
                            )
                        }
                    }

                    if (isSelected) {
                        StatusBadge(text = "ACTIVE", color = ForestGreen, icon = Icons.Default.Check)
                    }
                }
                if (index < AppLanguage.entries.size - 1) {
                    HorizontalDivider(color = BorderLight)
                }
            }
        }
    }
}

// ----------------------------------------------------
// 2. Settings Screen
// ----------------------------------------------------
@Composable
fun SettingsScreen(
    onBack: () -> Unit
) {
    var darkMode by remember { mutableStateOf(false) }
    var highAccuracyGps by remember { mutableStateOf(true) }
    var autoSyncWifiOnly by remember { mutableStateOf(false) }
    var backgroundMonitoring by remember { mutableStateOf(true) }
    var dataCompression by remember { mutableStateOf(true) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(AppBackground)
            .padding(16.dp)
            .verticalScroll(rememberScrollState())
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(bottom = 16.dp)
        ) {
            IconButton(onClick = onBack) {
                Icon(Icons.Default.ArrowBack, contentDescription = "Back", tint = PrimaryText)
            }
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = stringResource(R.string.settings_title),
                style = MaterialTheme.typography.headlineMedium.copy(fontSize = 18.sp, fontWeight = FontWeight.Bold),
                color = PrimaryText
            )
        }

        CleanCard {
            SettingToggleRow(
                title = stringResource(R.string.setting_appearance),
                subtitle = "Force Light / Clean Government Theme",
                checked = darkMode,
                onCheckedChange = { darkMode = it }
            )
            HorizontalDivider(color = BorderLight)
            SettingToggleRow(
                title = stringResource(R.string.setting_location_services),
                subtitle = "Use high-precision Fused Location Client",
                checked = highAccuracyGps,
                onCheckedChange = { highAccuracyGps = it }
            )
            HorizontalDivider(color = BorderLight)
            SettingToggleRow(
                title = stringResource(R.string.setting_auto_sync),
                subtitle = "Sync pending Room DB reports automatically",
                checked = autoSyncWifiOnly,
                onCheckedChange = { autoSyncWifiOnly = it }
            )
            HorizontalDivider(color = BorderLight)
            SettingToggleRow(
                title = "Background Hazard Warning Service",
                subtitle = "Receive notifications when approaching high-risk zones",
                checked = backgroundMonitoring,
                onCheckedChange = { backgroundMonitoring = it }
            )
            HorizontalDivider(color = BorderLight)
            SettingToggleRow(
                title = stringResource(R.string.setting_data_usage),
                subtitle = "Compress photo evidence before cloud sync",
                checked = dataCompression,
                onCheckedChange = { dataCompression = it }
            )
        }
    }
}

@Composable
private fun SettingToggleRow(
    title: String,
    subtitle: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onCheckedChange(!checked) }
            .padding(vertical = 12.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(title, style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.Bold), color = PrimaryText)
            Text(subtitle, style = MaterialTheme.typography.bodySmall, color = SecondaryText)
        }
        Switch(
            checked = checked,
            onCheckedChange = onCheckedChange,
            colors = SwitchDefaults.colors(checkedThumbColor = AppSurface, checkedTrackColor = ForestGreen)
        )
    }
}

// ----------------------------------------------------
// 3. Notifications Screen
// ----------------------------------------------------
data class NotificationItem(
    val id: String,
    val title: String,
    val description: String,
    val time: String,
    val riskLevel: RiskLevel,
    var isRead: Boolean = false
)

@Composable
fun NotificationsScreen(
    onBack: () -> Unit
) {
    val notificationList = remember {
        mutableStateListOf(
            NotificationItem("N1", "Critical Alert: Tawang Sector NH-13", "AI Soil moisture exceeded 88%. High risk of slope displacement in 2 hours.", "10 mins ago", RiskLevel.CRITICAL),
            NotificationItem("N2", "Sensor Sensor S-021 Maintenance", "Battery level low (14%) at Sela Pass telemetry node.", "1 hour ago", RiskLevel.HIGH),
            NotificationItem("N3", "Field Inspection Verification Assigned", "Task TSK-101 requires ground truth verification.", "3 hours ago", RiskLevel.MODERATE),
            NotificationItem("N4", "Sync Completed Successfully", "12 offline field reports synced to central disaster registry.", "Yesterday", RiskLevel.LOW, isRead = true)
        )
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(AppBackground)
            .padding(16.dp)
            .verticalScroll(rememberScrollState())
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(bottom = 16.dp)
        ) {
            IconButton(onClick = onBack) {
                Icon(Icons.Default.ArrowBack, contentDescription = "Back", tint = PrimaryText)
            }
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = stringResource(R.string.profile_notifications),
                style = MaterialTheme.typography.headlineMedium.copy(fontSize = 18.sp, fontWeight = FontWeight.Bold),
                color = PrimaryText
            )
        }

        notificationList.forEach { item ->
            CleanCard(
                modifier = Modifier
                    .padding(vertical = 4.dp)
                    .clickable { item.isRead = true },
                backgroundColor = if (item.isRead) SurfaceContainerLow else AppSurface
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.Top
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(item.title, style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.Bold), color = PrimaryText)
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(item.description, style = MaterialTheme.typography.bodyMedium, color = SecondaryText)
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(item.time, style = MaterialTheme.typography.labelSmall, color = TextMuted)
                    }
                    Spacer(modifier = Modifier.width(8.dp))
                    StatusBadge(riskLevel = item.riskLevel)
                }
            }
        }
    }
}

// ----------------------------------------------------
// 4. Help & Protocol Guide Screen (Expandable Accordions)
// ----------------------------------------------------
@Composable
fun HelpScreen(
    onBack: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(AppBackground)
            .padding(16.dp)
            .verticalScroll(rememberScrollState())
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(bottom = 16.dp)
        ) {
            IconButton(onClick = onBack) {
                Icon(Icons.Default.ArrowBack, contentDescription = "Back", tint = PrimaryText)
            }
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = "Help & Support",
                style = MaterialTheme.typography.headlineMedium.copy(fontSize = 18.sp, fontWeight = FontWeight.Bold),
                color = PrimaryText
            )
        }

        AccordionCard(
            title = "App Features",
            content = "Use the map to view risk zones. Tap 'Report' to submit incidents with photos and GPS. Ensure you have network connectivity for real-time sync, otherwise it saves offline."
        )

        Spacer(modifier = Modifier.height(10.dp))

        AccordionCard(
            title = "Location Services",
            content = "Ensure Location Services (GPS) are enabled. The app utilizes Fused Location Provider Client with reverse geocoding to resolve exact place names."
        )
    }
}

@Composable
fun ProtocolGuideScreen(
    onBack: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(AppBackground)
            .padding(16.dp)
            .verticalScroll(rememberScrollState())
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(bottom = 16.dp)
        ) {
            IconButton(onClick = onBack) {
                Icon(Icons.Default.ArrowBack, contentDescription = "Back", tint = PrimaryText)
            }
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = "Protocol Guide",
                style = MaterialTheme.typography.headlineMedium.copy(fontSize = 18.sp, fontWeight = FontWeight.Bold),
                color = PrimaryText
            )
        }

        AccordionCard(
            title = "Field Incident Reporting SOP",
            content = "Select the observed hazard type (Landslide, Crack, Road Blockage, Flooding). Capture clear photo evidence using camera, ensure GPS signal lock, and submit report. If offline, the report saves automatically to local Room DB queue."
        )

        Spacer(modifier = Modifier.height(10.dp))

        AccordionCard(
            title = "AI Risk Score & Thresholds Explained",
            content = "Risk scores are generated via real-time telemetry:\n• 80-100: CRITICAL (Red) - Immediate evacuation & route closure advisory\n• 60-79: HIGH (Orange) - Dispatch field inspection team\n• 40-59: MODERATE (Yellow) - Monitor rainfall & soil moisture sensors\n• Under 40: LOW (Green) - Normal operations"
        )

        Spacer(modifier = Modifier.height(10.dp))

        AccordionCard(
            title = "Emergency Helplines & Field Safety Protocol",
            content = "National Disaster Management Helpline: 1070\nState Disaster Control Room: 1077\nTawang District Helpline: +91-3694-222201\nDo not approach active slope failures without protective gear."
        )
    }
}

@Composable
private fun AccordionCard(title: String, content: String) {
    var expanded by remember { mutableStateOf(false) }

    CleanCard(
        modifier = Modifier
            .clickable { expanded = !expanded }
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(title, style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.Bold), color = PrimaryText)
            Icon(
                if (expanded) Icons.Default.ExpandLess else Icons.Default.ExpandMore,
                contentDescription = null,
                tint = ForestGreen
            )
        }

        AnimatedVisibility(visible = expanded) {
            Column {
                Spacer(modifier = Modifier.height(10.dp))
                HorizontalDivider(color = BorderLight)
                Spacer(modifier = Modifier.height(10.dp))
                Text(content, style = MaterialTheme.typography.bodyMedium, color = SecondaryText)
            }
        }
    }
}

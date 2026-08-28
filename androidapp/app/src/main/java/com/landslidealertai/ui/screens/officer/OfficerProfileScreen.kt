package com.landslidealertai.ui.screens.officer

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
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.landslidealertai.R
import com.landslidealertai.data.repository.LandslideRepository
import com.landslidealertai.ui.components.CleanCard
import com.landslidealertai.ui.components.DangerButton
import com.landslidealertai.ui.components.NetworkStatusChip
import com.landslidealertai.ui.theme.*
import com.landslidealertai.utils.LanguageManager

@Composable
fun OfficerProfileScreen(
    repository: LandslideRepository,
    onOpenSyncCenter: () -> Unit,
    onOpenLanguage: () -> Unit,
    onOpenSettings: () -> Unit,
    onOpenNotifications: () -> Unit,
    onOpenHelp: () -> Unit,
    onOpenProtocol: () -> Unit,
    onLogout: () -> Unit
) {
    val isOnline by repository.isOnline.collectAsState()
    val currentLang by LanguageManager.currentLanguage

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(AppBackground)
            .padding(16.dp)
            .verticalScroll(rememberScrollState())
    ) {
        // Profile Header Card
        CleanCard {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Surface(
                        color = MintAccent,
                        shape = RoundedCornerShape(24.dp),
                        modifier = Modifier.size(48.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(Icons.Default.Person, contentDescription = null, tint = ForestGreen)
                        }
                    }
                    Spacer(modifier = Modifier.width(12.dp))
                    Column {
                        Text(stringResource(R.string.role_field_officer), style = MaterialTheme.typography.labelSmall, color = SecondaryText)
                        Text("Officer Rajesh Kumar", style = MaterialTheme.typography.headlineMedium.copy(fontSize = 18.sp, fontWeight = FontWeight.Bold), color = PrimaryText)
                        Text("Officer ID: OFF-9042 • Tawang, Arunachal", style = MaterialTheme.typography.bodyMedium, color = SecondaryText)
                    }
                }

                NetworkStatusChip(isOnline = isOnline)
            }

            Spacer(modifier = Modifier.height(16.dp))
            HorizontalDivider(color = BorderLight)
            Spacer(modifier = Modifier.height(16.dp))

            // Officer Statistics Grid
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceAround
            ) {
                StatBox(count = "24", label = "INSPECTIONS")
                StatBox(count = "37", label = "REPORTS")
                StatBox(count = "19", label = "VERIFICATIONS")
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Options List
        CleanCard {
            ProfileOptionRow(
                icon = Icons.Default.Sync,
                title = stringResource(R.string.profile_sync_center),
                subtitle = "Manage offline reports & Room DB pending queue",
                onClick = onOpenSyncCenter
            )

            HorizontalDivider(color = BorderLight)

            ProfileOptionRow(
                icon = Icons.Default.Language,
                title = stringResource(R.string.profile_app_language),
                subtitle = "${currentLang.nativeName} (${currentLang.displayName})",
                onClick = onOpenLanguage
            )

            HorizontalDivider(color = BorderLight)

            ProfileOptionRow(
                icon = Icons.Default.Settings,
                title = stringResource(R.string.profile_settings),
                subtitle = "Map options, location services & auto sync",
                onClick = onOpenSettings
            )

            HorizontalDivider(color = BorderLight)

            ProfileOptionRow(
                icon = Icons.Default.Notifications,
                title = stringResource(R.string.profile_notifications),
                subtitle = "Hazard warnings & system alerts",
                onClick = onOpenNotifications
            )

            HorizontalDivider(color = BorderLight)

            ProfileOptionRow(
                icon = Icons.Default.HelpCenter,
                title = stringResource(R.string.help_support),
                subtitle = "FAQs & User Guide",
                onClick = onOpenHelp
            )
            HorizontalDivider(color = BorderLight)
            ProfileOptionRow(
                icon = Icons.Default.MenuBook,
                title = stringResource(R.string.protocol_guide),
                subtitle = "SOPs & Emergency Helplines",
                onClick = onOpenProtocol
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        DangerButton(
            text = stringResource(R.string.logout),
            onClick = onLogout,
            icon = Icons.Default.ExitToApp
        )
    }
}

@Composable
fun StatBox(count: String, label: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(
            text = count,
            style = MaterialTheme.typography.headlineLarge.copy(fontSize = 24.sp, fontWeight = FontWeight.Bold),
            color = ForestGreen
        )
        Text(text = label, style = MaterialTheme.typography.labelSmall, color = SecondaryText)
    }
}

@Composable
fun ProfileOptionRow(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    title: String,
    subtitle: String,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .padding(vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(icon, contentDescription = null, tint = ForestGreen)
        Spacer(modifier = Modifier.width(16.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(title, style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.Bold), color = PrimaryText)
            Text(subtitle, style = MaterialTheme.typography.bodyMedium, color = SecondaryText)
        }
        Icon(Icons.Default.ChevronRight, contentDescription = null, tint = SecondaryText)
    }
}

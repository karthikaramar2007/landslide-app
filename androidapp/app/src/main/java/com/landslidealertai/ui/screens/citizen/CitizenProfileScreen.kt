package com.landslidealertai.ui.screens.citizen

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
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.landslidealertai.R
import com.landslidealertai.data.repository.LandslideRepository
import com.landslidealertai.ui.components.CleanCard
import com.landslidealertai.ui.components.DangerButton
import com.landslidealertai.ui.components.NetworkStatusChip
import com.landslidealertai.ui.screens.officer.ProfileOptionRow
import com.landslidealertai.ui.theme.*
import com.landslidealertai.utils.LanguageManager

@Composable
fun CitizenProfileScreen(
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
                        Text(stringResource(R.string.role_citizen), style = MaterialTheme.typography.labelSmall, color = SecondaryText)
                        Text("Pema Norbu", style = MaterialTheme.typography.headlineMedium.copy(fontSize = 18.sp, fontWeight = FontWeight.Bold), color = PrimaryText)
                        Text("Lhobrang Village • Tawang, Arunachal", style = MaterialTheme.typography.bodyMedium, color = SecondaryText)
                    }
                }

                NetworkStatusChip(isOnline = isOnline)
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        CleanCard {
            ProfileOptionRow(
                icon = Icons.Default.Sync,
                title = stringResource(R.string.profile_sync_center),
                subtitle = "Offline submission status & Room DB queue",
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
                subtitle = "App preferences & location settings",
                onClick = onOpenSettings
            )

            HorizontalDivider(color = BorderLight)

            ProfileOptionRow(
                icon = Icons.Default.Notifications,
                title = stringResource(R.string.profile_notifications),
                subtitle = "Emergency warning sirens & weather alerts",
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

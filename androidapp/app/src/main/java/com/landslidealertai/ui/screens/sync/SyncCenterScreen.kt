package com.landslidealertai.ui.screens.sync

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CloudSync
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.landslidealertai.data.repository.LandslideRepository
import com.landslidealertai.sync.SyncManager
import com.landslidealertai.ui.components.NetworkStatusChip
import com.landslidealertai.ui.theme.*
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.*

@Composable
fun SyncCenterScreen(
    repository: LandslideRepository,
    onBack: () -> Unit
) {
    val context = LocalContext.current
    val isOnline by repository.isOnline.collectAsState()
    val pendingCount by repository.pendingSyncCount.collectAsState(initial = 0)
    val syncedCount by repository.syncedCount.collectAsState(initial = 12)
    val coroutineScope = rememberCoroutineScope()

    val timeFormat = SimpleDateFormat("hh:mm a", Locale.getDefault())
    var lastSyncTime by remember { mutableStateOf(timeFormat.format(Date())) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(AppBackground)
            .padding(16.dp)
            .verticalScroll(rememberScrollState())
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.CloudSync, contentDescription = null, tint = ForestGreen)
                Spacer(modifier = Modifier.width(8.dp))
                Text("SYNC CENTER", style = MaterialTheme.typography.headlineMedium.copy(fontSize = 18.sp, fontWeight = FontWeight.Bold), color = PrimaryText)
            }

            NetworkStatusChip(isOnline = isOnline)
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Status Card
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = AppSurface),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
        ) {
            Column(modifier = Modifier.padding(20.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceAround
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text("$syncedCount", style = MaterialTheme.typography.headlineLarge.copy(fontSize = 28.sp, fontWeight = FontWeight.Bold), color = ForestGreen)
                        Text("Reports Synced", style = MaterialTheme.typography.labelSmall, color = SecondaryText)
                    }

                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text("$pendingCount", style = MaterialTheme.typography.headlineLarge.copy(fontSize = 28.sp, fontWeight = FontWeight.Bold), color = if (pendingCount > 0) RiskHigh else SecondaryText)
                        Text("Reports Waiting", style = MaterialTheme.typography.labelSmall, color = SecondaryText)
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))
                HorizontalDivider(color = BorderLight)
                Spacer(modifier = Modifier.height(16.dp))

                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    Text("Last Sync:", style = MaterialTheme.typography.bodyMedium, color = SecondaryText)
                    Text(lastSyncTime, style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold), color = PrimaryText)
                }

                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    Text("Network:", style = MaterialTheme.typography.bodyMedium, color = SecondaryText)
                    Text(if (isOnline) "Connected (Cellular / Wi-Fi)" else "Disconnected (Room Queue Active)", style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold), color = if (isOnline) ForestGreen else RiskCritical)
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        if (!isOnline) {
            Surface(color = Color(0xFFFFEBEE), shape = RoundedCornerShape(8.dp), modifier = Modifier.fillMaxWidth()) {
                Text(
                    text = "OFFLINE\n$pendingCount report(s) waiting in local Room DB.\nYour data is safely stored and will sync automatically when internet restores.",
                    modifier = Modifier.padding(16.dp),
                    style = MaterialTheme.typography.bodyMedium,
                    color = RiskCritical
                )
            }
            Spacer(modifier = Modifier.height(16.dp))
        }

        Button(
            onClick = {
                coroutineScope.launch {
                    val syncManager = SyncManager(context)
                    syncManager.scheduleImmediateSync()
                    repository.performSync()
                    lastSyncTime = timeFormat.format(Date())
                }
            },
            modifier = Modifier.fillMaxWidth().height(50.dp),
            colors = ButtonDefaults.buttonColors(containerColor = ForestGreen),
            shape = RoundedCornerShape(8.dp)
        ) {
            Icon(Icons.Default.Refresh, contentDescription = null, tint = AppSurface)
            Spacer(modifier = Modifier.width(8.dp))
            Text("SYNC NOW", style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.Bold), color = AppSurface)
        }
    }
}

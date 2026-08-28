package com.landslidealertai.ui.screens.citizen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.landslidealertai.R
import com.landslidealertai.ui.theme.*

@Composable
fun SafetyInstructionsScreen(
    onBack: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(AppBackground)
            .padding(16.dp)
            .verticalScroll(rememberScrollState())
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(Icons.Default.Shield, contentDescription = null, tint = ForestGreen)
            Spacer(modifier = Modifier.width(8.dp))
            Text(stringResource(R.string.safety_instructions), style = MaterialTheme.typography.headlineMedium.copy(fontSize = 18.sp, fontWeight = FontWeight.Bold), color = PrimaryText)
        }

        Spacer(modifier = Modifier.height(16.dp))

        // What to do during landslide warning
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = AppSurface)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("WHAT TO DO DURING LANDSLIDE WARNINGS", style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold), color = RiskHigh)
                Spacer(modifier = Modifier.height(8.dp))
                Text("1. Stay alert during heavy rainfall. Watch out for sudden changes in stream water flow or muddy water.\n2. Listen for unusual sounds like trees cracking or boulders knocking together.\n3. Move quickly away from the path of a landslide or slope flow.\n4. Avoid steep slopes, river valleys, and low-lying gullies.", style = MaterialTheme.typography.bodyLarge, color = PrimaryText)
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Roads to avoid
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = Color(0xFFFFEBEE))
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.Warning, contentDescription = null, tint = RiskCritical)
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("ROADS & SECTORS TO AVOID NOW", style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold), color = RiskCritical)
                }
                Spacer(modifier = Modifier.height(8.dp))
                Text("• NH-228 Tawang Pass Sector (KM 42 to 48)\n• Sela Tunnel Ridge Cut Road\n• Lumla Feeder Bridge Area", style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold), color = PrimaryText)
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Safe Shelter Locations
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = AppSurface)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("DESIGNATED SAFE EVACUATION SHELTERS", style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold), color = ForestGreen)
                Spacer(modifier = Modifier.height(8.dp))
                Text("• Tawang Town Hall Relief Center (3.2 km)\n• Lhobrang Community School Shelter (1.8 km)\n• District High Ground Helipad Area", style = MaterialTheme.typography.bodyMedium, color = PrimaryText)
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Emergency Helpline Numbers
        Surface(color = MintAccent, shape = RoundedCornerShape(8.dp), modifier = Modifier.fillMaxWidth()) {
            Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.Call, contentDescription = null, tint = ForestGreen)
                Spacer(modifier = Modifier.width(12.dp))
                Column {
                    Text("EMERGENCY HELPLINE NUMBERS", style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold), color = ForestGreen)
                    Text("National Disaster Response Force (NDRF): 1078\nDistrict Emergency Operation Center: 0360-221234", style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold), color = PrimaryText)
                }
            }
        }
    }
}

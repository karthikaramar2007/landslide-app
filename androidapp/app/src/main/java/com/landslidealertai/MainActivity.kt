package com.landslidealertai

import android.Manifest
import android.content.Context
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.core.content.ContextCompat
import androidx.navigation.compose.rememberNavController
import com.landslidealertai.data.repository.LandslideRepository
import com.landslidealertai.services.LocationService
import com.landslidealertai.services.NotificationHelper
import com.landslidealertai.sync.SyncManager
import com.landslidealertai.ui.navigation.AppNavGraph
import com.landslidealertai.ui.theme.LandslideAlertAITheme
import com.landslidealertai.utils.LanguageManager

class MainActivity : ComponentActivity() {

    private lateinit var repository: LandslideRepository
    private lateinit var locationService: LocationService
    private lateinit var notificationHelper: NotificationHelper

    private val requestPermissionLauncher = registerForActivityResult(
        ActivityResultContracts.RequestMultiplePermissions()
    ) { permissions ->
        // Handle granted permissions
    }

    override fun attachBaseContext(newBase: Context) {
        val contextWithLocale = LanguageManager.setAppLocale(newBase, LanguageManager.currentLanguage.value.code)
        super.attachBaseContext(contextWithLocale)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        LanguageManager.init(this)

        repository = LandslideRepository.getInstance(applicationContext)
        locationService = LocationService(applicationContext)
        notificationHelper = NotificationHelper(applicationContext)

        val syncManager = SyncManager(applicationContext)
        syncManager.schedulePeriodicSync()

        requestRequiredPermissions()

        setContent {
            LandslideAlertAITheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    val navController = rememberNavController()
                    AppNavGraph(
                        navController = navController,
                        repository = repository,
                        locationService = locationService
                    )
                }
            }
        }
    }

    private fun requestRequiredPermissions() {
        val permissionsToRequest = mutableListOf(
            Manifest.permission.ACCESS_FINE_LOCATION,
            Manifest.permission.ACCESS_COARSE_LOCATION,
            Manifest.permission.CAMERA
        )

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            permissionsToRequest.add(Manifest.permission.POST_NOTIFICATIONS)
        }

        val ungrantedPermissions = permissionsToRequest.filter {
            ContextCompat.checkSelfPermission(this, it) != PackageManager.PERMISSION_GRANTED
        }

        if (ungrantedPermissions.isNotEmpty()) {
            requestPermissionLauncher.launch(ungrantedPermissions.toTypedArray())
        }
    }
}

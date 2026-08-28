package com.landslidealertai.ui.navigation

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.*
import androidx.navigation.navArgument
import com.landslidealertai.R
import com.landslidealertai.data.repository.LandslideRepository
import com.landslidealertai.domain.model.UserRole
import com.landslidealertai.services.LocationService
import com.landslidealertai.ui.screens.auth.LoginScreen
import com.landslidealertai.ui.screens.citizen.*
import com.landslidealertai.ui.screens.officer.*
import com.landslidealertai.ui.screens.profile.*
import com.landslidealertai.ui.screens.splash.SplashScreen
import com.landslidealertai.ui.screens.sync.SyncCenterScreen
import com.landslidealertai.ui.theme.*

data class BottomNavItem(
    val route: String,
    val titleRes: Int,
    val icon: ImageVector
)

val officerBottomNavItems = listOf(
    BottomNavItem(Screen.OfficerHome.route, R.string.nav_home, Icons.Default.Dashboard),
    BottomNavItem(Screen.OfficerMap.route, R.string.nav_map, Icons.Default.Map),
    BottomNavItem(Screen.OfficerTasks.route, R.string.nav_tasks, Icons.Default.Assignment),
    BottomNavItem(Screen.OfficerReport.route, R.string.nav_report, Icons.Default.AddChart),
    BottomNavItem(Screen.OfficerProfile.route, R.string.nav_profile, Icons.Default.Person)
)

val citizenBottomNavItems = listOf(
    BottomNavItem(Screen.CitizenHome.route, R.string.nav_home, Icons.Default.Home),
    BottomNavItem(Screen.CitizenAlerts.route, R.string.nav_alerts, Icons.Default.Notifications),
    BottomNavItem(Screen.CitizenReport.route, R.string.nav_report, Icons.Default.AddCircle),
    BottomNavItem(Screen.CitizenMyReports.route, R.string.nav_my_reports, Icons.Default.ListAlt),
    BottomNavItem(Screen.CitizenProfile.route, R.string.nav_profile, Icons.Default.Person)
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppNavGraph(
    navController: NavHostController,
    repository: LandslideRepository,
    locationService: LocationService
) {
    val currentUserRoleState = androidx.compose.runtime.saveable.rememberSaveable { mutableStateOf<String?>(null) }
    val currentUserRole = currentUserRoleState.value?.let { UserRole.valueOf(it) }
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    val configuration = LocalConfiguration.current
    val isTablet = configuration.screenWidthDp >= 600

    val isTopLevelScreen = currentRoute in listOf(
        Screen.OfficerHome.route, Screen.OfficerMap.route, Screen.OfficerTasks.route, Screen.OfficerReport.route, Screen.OfficerProfile.route,
        Screen.CitizenHome.route, Screen.CitizenAlerts.route, Screen.CitizenReport.route, Screen.CitizenMyReports.route, Screen.CitizenProfile.route
    )

    val navItems = if (currentUserRole == UserRole.FIELD_OFFICER) officerBottomNavItems else citizenBottomNavItems

    Row(modifier = Modifier.fillMaxSize()) {
        // Tablet Side Navigation Rail / Drawer
        if (isTablet && isTopLevelScreen && currentUserRole != null) {
            NavigationRail(
                containerColor = AppSurface,
                header = {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier.padding(vertical = 16.dp)
                    ) {
                        Image(
                            painter = painterResource(id = R.drawable.ic_logo),
                            contentDescription = null,
                            modifier = Modifier.size(36.dp)
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text("ALERT AI", style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold), color = ForestGreen)
                    }
                }
            ) {
                navItems.forEach { item ->
                    val selected = currentRoute == item.route
                    NavigationRailItem(
                        selected = selected,
                        onClick = {
                            if (currentRoute != item.route) {
                                navController.navigate(item.route) {
                                    popUpTo(navController.graph.startDestinationId) { saveState = true }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            }
                        },
                        icon = { Icon(item.icon, contentDescription = stringResource(item.titleRes)) },
                        label = { Text(stringResource(item.titleRes), fontSize = 10.sp, fontWeight = if (selected) FontWeight.Bold else FontWeight.Normal) },
                        colors = NavigationRailItemDefaults.colors(
                            selectedIconColor = ForestGreen,
                            selectedTextColor = ForestGreen,
                            indicatorColor = MintAccent,
                            unselectedIconColor = SecondaryText,
                            unselectedTextColor = SecondaryText
                        )
                    )
                }
            }
        }

        Scaffold(
            topBar = {
                if (isTopLevelScreen) {
                    TopAppBar(
                        title = {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Image(
                                    painter = painterResource(id = R.drawable.ic_logo),
                                    contentDescription = null,
                                    modifier = Modifier.size(32.dp)
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    text = "LANDSLIDE ALERT AI",
                                    style = MaterialTheme.typography.headlineMedium.copy(fontSize = 18.sp, fontWeight = FontWeight.Bold),
                                    color = ForestGreen
                                )
                            }
                        },
                        actions = {
                            IconButton(onClick = { navController.navigate(Screen.SyncCenter.route) }) {
                                Icon(Icons.Default.Sync, contentDescription = "Sync Center", tint = ForestGreen)
                            }
                        },
                        colors = TopAppBarDefaults.topAppBarColors(containerColor = AppSurface)
                    )
                }
            },
            bottomBar = {
                if (!isTablet && isTopLevelScreen && currentUserRole != null) {
                    NavigationBar(
                        containerColor = AppSurface,
                        tonalElevation = 8.dp
                    ) {
                        navItems.forEach { item ->
                            val selected = currentRoute == item.route
                            NavigationBarItem(
                                selected = selected,
                                onClick = {
                                    if (currentRoute != item.route) {
                                        navController.navigate(item.route) {
                                            popUpTo(navController.graph.startDestinationId) { saveState = true }
                                            launchSingleTop = true
                                            restoreState = true
                                        }
                                    }
                                },
                                icon = { Icon(item.icon, contentDescription = stringResource(item.titleRes)) },
                                label = { Text(stringResource(item.titleRes), fontSize = 10.sp, fontWeight = if (selected) FontWeight.Bold else FontWeight.Normal) },
                                colors = NavigationBarItemDefaults.colors(
                                    selectedIconColor = ForestGreen,
                                    selectedTextColor = ForestGreen,
                                    indicatorColor = MintAccent,
                                    unselectedIconColor = SecondaryText,
                                    unselectedTextColor = SecondaryText
                                )
                            )
                        }
                    }
                }
            }
        ) { innerPadding ->
            NavHost(
                navController = navController,
                startDestination = Screen.Splash.route,
                modifier = Modifier.padding(innerPadding)
            ) {
                composable(Screen.Splash.route) {
                    SplashScreen(
                        onSplashComplete = {
                            navController.navigate(Screen.Login.route) {
                                popUpTo(Screen.Splash.route) { inclusive = true }
                            }
                        }
                    )
                }

                composable(Screen.Login.route) {
                    LoginScreen(
                        repository = repository,
                        onLoginSuccess = { role ->
                            currentUserRoleState.value = role.name
                            val targetRoute = if (role == UserRole.FIELD_OFFICER) Screen.OfficerHome.route else Screen.CitizenHome.route
                            navController.navigate(targetRoute) {
                                popUpTo(Screen.Login.route) { inclusive = true }
                            }
                        }
                    )
                }

                // Officer Screens
                composable(Screen.OfficerHome.route) {
                    OfficerHomeScreen(
                        repository = repository,
                        locationService = locationService,
                        onStartPriorityTask = { navController.navigate(Screen.OfficerTasks.route) },
                        onViewSensors = { navController.navigate(Screen.SensorDetails.createRoute("S-021")) },
                        onOpenSyncCenter = { navController.navigate(Screen.SyncCenter.route) }
                    )
                }

                composable(Screen.OfficerMap.route) {
                    OfficerMapScreen(
                        repository = repository,
                        onInspectZone = { zoneId -> navController.navigate(Screen.OfficerTasks.route) }
                    )
                }

                composable(Screen.OfficerTasks.route) {
                    OfficerTasksScreen(
                        repository = repository,
                        locationService = locationService,
                        onOpenVerification = { taskId -> navController.navigate(Screen.Verification.createRoute(taskId)) }
                    )
                }

                composable(Screen.OfficerReport.route) {
                    OfficerReportScreen(
                        repository = repository,
                        locationService = locationService,
                        onReportSubmitted = { navController.navigate(Screen.OfficerHome.route) }
                    )
                }

                composable(Screen.OfficerProfile.route) {
                    OfficerProfileScreen(
                        repository = repository,
                        onOpenSyncCenter = { navController.navigate(Screen.SyncCenter.route) },
                        onOpenLanguage = { navController.navigate(Screen.ProfileLanguage.route) },
                        onOpenSettings = { navController.navigate(Screen.ProfileSettings.route) },
                        onOpenNotifications = { navController.navigate(Screen.ProfileNotifications.route) },
                        onOpenHelp = { navController.navigate(Screen.ProfileHelp.route) },
                        onOpenProtocol = { navController.navigate(Screen.ProfileProtocol.route) },
                        onLogout = {
                            currentUserRoleState.value = null
                            navController.navigate(Screen.Login.route) {
                                popUpTo(0)
                            }
                        }
                    )
                }

                // Citizen Screens
                composable(Screen.CitizenHome.route) {
                    CitizenHomeScreen(
                        repository = repository,
                        locationService = locationService,
                        onReportIncident = { navController.navigate(Screen.CitizenReport.route) },
                        onViewAlerts = { navController.navigate(Screen.CitizenAlerts.route) }
                    )
                }

                composable(Screen.CitizenAlerts.route) {
                    CitizenAlertsScreen(
                        repository = repository,
                        onOpenSafetyInstructions = { navController.navigate(Screen.SafetyInstructions.route) }
                    )
                }

                composable(Screen.CitizenReport.route) {
                    CitizenReportScreen(
                        repository = repository,
                        locationService = locationService,
                        onReportSubmitted = { navController.navigate(Screen.CitizenMyReports.route) }
                    )
                }

                composable(Screen.CitizenMyReports.route) {
                    CitizenMyReportsScreen(repository = repository)
                }

                composable(Screen.CitizenProfile.route) {
                    CitizenProfileScreen(
                        repository = repository,
                        onOpenSyncCenter = { navController.navigate(Screen.SyncCenter.route) },
                        onOpenLanguage = { navController.navigate(Screen.ProfileLanguage.route) },
                        onOpenSettings = { navController.navigate(Screen.ProfileSettings.route) },
                        onOpenNotifications = { navController.navigate(Screen.ProfileNotifications.route) },
                        onOpenHelp = { navController.navigate(Screen.ProfileHelp.route) },
                        onOpenProtocol = { navController.navigate(Screen.ProfileProtocol.route) },
                        onLogout = {
                            currentUserRoleState.value = null
                            navController.navigate(Screen.Login.route) {
                                popUpTo(0)
                            }
                        }
                    )
                }

                // Profile Sub-Screens
                composable(Screen.ProfileLanguage.route) {
                    LanguageSelectionScreen(onBack = { navController.popBackStack() })
                }

                composable(Screen.ProfileSettings.route) {
                    SettingsScreen(onBack = { navController.popBackStack() })
                }

                composable(Screen.ProfileNotifications.route) {
                    NotificationsScreen(onBack = { navController.popBackStack() })
                }

                composable(Screen.ProfileHelp.route) {
                    HelpScreen(onBack = { navController.popBackStack() })
                }

                composable(Screen.ProfileProtocol.route) {
                    ProtocolGuideScreen(onBack = { navController.popBackStack() })
                }

                // Sub-flow composables
                composable(
                    route = Screen.Verification.route,
                    arguments = listOf(navArgument("taskId") { type = NavType.StringType })
                ) { backStackEntry ->
                    val taskId = backStackEntry.arguments?.getString("taskId") ?: "TSK-101"
                    VerificationScreen(
                        taskId = taskId,
                        repository = repository,
                        onVerificationComplete = { navController.navigate(Screen.OfficerTasks.route) }
                    )
                }

                composable(Screen.RoadCondition.route) {
                    RoadConditionScreen(
                        repository = repository,
                        onBack = { navController.popBackStack() }
                    )
                }

                composable(
                    route = Screen.SensorDetails.route,
                    arguments = listOf(navArgument("sensorId") { type = NavType.StringType })
                ) {
                    SensorDetailsScreen(
                        repository = repository,
                        onBack = { navController.popBackStack() }
                    )
                }

                composable(Screen.SafetyInstructions.route) {
                    SafetyInstructionsScreen(
                        onBack = { navController.popBackStack() }
                    )
                }

                composable(Screen.SyncCenter.route) {
                    SyncCenterScreen(
                        repository = repository,
                        onBack = { navController.popBackStack() }
                    )
                }
            }
        }
    }
}

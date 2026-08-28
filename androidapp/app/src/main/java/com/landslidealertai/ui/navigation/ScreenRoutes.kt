package com.landslidealertai.ui.navigation

sealed class Screen(val route: String) {
    object Splash : Screen("splash")
    object Login : Screen("login")

    // Officer Top-Level Navigation
    object OfficerHome : Screen("officer_home")
    object OfficerMap : Screen("officer_map")
    object OfficerTasks : Screen("officer_tasks")
    object OfficerReport : Screen("officer_report")
    object OfficerProfile : Screen("officer_profile")

    // Citizen Top-Level Navigation
    object CitizenHome : Screen("citizen_home")
    object CitizenAlerts : Screen("citizen_alerts")
    object CitizenReport : Screen("citizen_report")
    object CitizenMyReports : Screen("citizen_my_reports")
    object CitizenProfile : Screen("citizen_profile")

    // Sub-screens & Profile destinations
    object Verification : Screen("verification/{taskId}") {
        fun createRoute(taskId: String) = "verification/$taskId"
    }
    object RoadCondition : Screen("road_condition")
    object SensorDetails : Screen("sensor_details/{sensorId}") {
        fun createRoute(sensorId: String) = "sensor_details/$sensorId"
    }
    object SafetyInstructions : Screen("safety_instructions")
    object SyncCenter : Screen("sync_center")

    // Profile Sub-screens
    object ProfileLanguage : Screen("profile_language")
    object ProfileSettings : Screen("profile_settings")
    object ProfileNotifications : Screen("profile_notifications")
    object ProfileHelp : Screen("profile_help")
    object ProfileProtocol : Screen("profile_protocol")
}

package com.landslidealertai.domain.model

enum class UserRole {
    FIELD_OFFICER,
    CITIZEN
}

enum class RiskLevel {
    LOW,
    MODERATE,
    HIGH,
    CRITICAL
}

enum class IncidentType(val displayName: String) {
    LANDSLIDE("Landslide"),
    CRACK("Crack"),
    SLOPE_MOVEMENT("Slope Movement"),
    ROAD_BLOCKAGE("Road Blockage"),
    ROCKFALL("Rockfall"),
    FLOODING("Flooding")
}

enum class RoadStatus(val displayName: String) {
    OPEN("Open"),
    PARTIALLY_BLOCKED("Partially Blocked"),
    BLOCKED("Blocked"),
    SEVERELY_DAMAGED("Severely Damaged")
}

enum class VerificationStatus(val displayName: String) {
    CONFIRMED("Confirmed"),
    NOT_CONFIRMED("Not Confirmed"),
    NEEDS_INVESTIGATION("Needs Investigation")
}

enum class SyncStatus {
    PENDING,
    SYNCING,
    SYNCED,
    FAILED
}

enum class ReportStatus(val displayName: String) {
    SUBMITTED("Submitted"),
    UNDER_REVIEW("Under Review"),
    VERIFIED("Verified"),
    CLOSED("Closed")
}

data class User(
    val userId: String,
    val name: String,
    val email: String,
    val role: UserRole,
    val district: String,
    val village: String,
    val officerId: String? = null
)

data class RiskZone(
    val id: String,
    val name: String,
    val latitude: Double,
    val longitude: Double,
    val riskScore: Int,
    val riskLevel: RiskLevel,
    val rainfall: String,
    val soilMoisture: String,
    val groundMovement: String,
    val slope: String,
    val affectedRoads: List<String>,
    val affectedVillages: List<String>,
    val distanceKm: Double = 2.4
)

data class Task(
    val taskId: String,
    val priority: Int,
    val title: String,
    val zoneId: String,
    val riskScore: Int,
    val riskLevel: RiskLevel,
    val reason: String,
    val distanceKm: Double,
    val status: TaskState,
    val startTime: Long? = null,
    val latitude: Double? = null,
    val longitude: Double? = null
)

enum class TaskState {
    ASSIGNED,
    IN_PROGRESS,
    COMPLETED
}

data class Report(
    val reportId: String,
    val userId: String,
    val incidentType: IncidentType,
    val latitude: Double,
    val longitude: Double,
    val locationName: String = "Tawang Pass Sector, Arunachal Pradesh",
    val timestamp: Long,
    val description: String,
    val photoPath: String? = null,
    val videoPath: String? = null,
    val syncStatus: SyncStatus = SyncStatus.SYNCED,
    val status: ReportStatus = ReportStatus.SUBMITTED
)

data class Verification(
    val verificationId: String,
    val taskId: String,
    val zoneId: String,
    val officerId: String,
    val aiRiskScore: Int,
    val aiRiskLevel: RiskLevel,
    val aiFactors: List<String>,
    val fieldObservations: List<String>,
    val status: VerificationStatus,
    val timestamp: Long,
    val syncStatus: SyncStatus = SyncStatus.SYNCED
)

data class Sensor(
    val sensorId: String,
    val name: String,
    val type: String,
    val status: String,
    val value: String,
    val latitude: Double,
    val longitude: Double,
    val batteryPercent: Int,
    val signalStrength: String,
    val needsMaintenance: Boolean = false
)

data class RoadCondition(
    val roadId: String,
    val name: String,
    val status: RoadStatus,
    val latitude: Double,
    val longitude: Double,
    val description: String,
    val photoPath: String? = null,
    val timestamp: Long
)

data class Alert(
    val alertId: String,
    val title: String,
    val riskScore: Int,
    val riskLevel: RiskLevel,
    val location: String,
    val zoneId: String,
    val factors: List<String>,
    val actionText: String,
    val timestamp: Long,
    val isCritical: Boolean = false
)

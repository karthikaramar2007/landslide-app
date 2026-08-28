package com.landslidealertai.data.local.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "users")
data class UserEntity(
    @PrimaryKey val userId: String,
    val name: String,
    val email: String,
    val role: String,
    val district: String,
    val village: String,
    val officerId: String?
)

@Entity(tableName = "risk_zones")
data class RiskZoneEntity(
    @PrimaryKey val id: String,
    val name: String,
    val latitude: Double,
    val longitude: Double,
    val riskScore: Int,
    val riskLevel: String,
    val rainfall: String,
    val soilMoisture: String,
    val groundMovement: String,
    val slope: String,
    val affectedRoads: String, // comma separated
    val affectedVillages: String,
    val distanceKm: Double
)

@Entity(tableName = "tasks")
data class TaskEntity(
    @PrimaryKey val taskId: String,
    val priority: Int,
    val title: String,
    val zoneId: String,
    val riskScore: Int,
    val riskLevel: String,
    val reason: String,
    val distanceKm: Double,
    val status: String,
    val startTime: Long?,
    val latitude: Double?,
    val longitude: Double?
)

@Entity(tableName = "reports")
data class ReportEntity(
    @PrimaryKey val reportId: String,
    val userId: String,
    val incidentType: String,
    val latitude: Double,
    val longitude: Double,
    val timestamp: Long,
    val description: String,
    val photoPath: String?,
    val videoPath: String?,
    val syncStatus: String,
    val status: String
)

@Entity(tableName = "verifications")
data class VerificationEntity(
    @PrimaryKey val verificationId: String,
    val taskId: String,
    val zoneId: String,
    val officerId: String,
    val aiRiskScore: Int,
    val aiRiskLevel: String,
    val aiFactors: String, // comma separated
    val fieldObservations: String, // comma separated
    val status: String,
    val timestamp: Long,
    val syncStatus: String
)

@Entity(tableName = "sensors")
data class SensorEntity(
    @PrimaryKey val sensorId: String,
    val name: String,
    val type: String,
    val status: String,
    val value: String,
    val latitude: Double,
    val longitude: Double,
    val batteryPercent: Int,
    val signalStrength: String,
    val needsMaintenance: Boolean
)

@Entity(tableName = "road_conditions")
data class RoadConditionEntity(
    @PrimaryKey val roadId: String,
    val name: String,
    val status: String,
    val latitude: Double,
    val longitude: Double,
    val description: String,
    val photoPath: String?,
    val timestamp: Long
)

@Entity(tableName = "alerts")
data class AlertEntity(
    @PrimaryKey val alertId: String,
    val title: String,
    val riskScore: Int,
    val riskLevel: String,
    val location: String,
    val zoneId: String,
    val factors: String, // comma separated
    val actionText: String,
    val timestamp: Long,
    val isCritical: Boolean
)

@Entity(tableName = "sync_queue")
data class SyncQueueEntity(
    @PrimaryKey(autoGenerate = true) val queueId: Long = 0,
    val itemType: String, // "REPORT", "VERIFICATION", "ROAD_STATUS"
    val itemId: String,
    val payloadJson: String,
    val timestamp: Long,
    val retryCount: Int = 0,
    val status: String // "PENDING", "SYNCING", "FAILED"
)

package com.landslidealertai.data.remote

import com.google.gson.annotations.SerializedName
import retrofit2.Response
import retrofit2.http.*

interface ApiService {
    
    @GET("/health")
    suspend fun checkHealth(): Response<GenericResponseDto>

    @POST("auth/login")
    suspend fun login(@Body request: LoginRequestDto): Response<LoginResponseDto>

    @GET("risk/zones")
    suspend fun getRiskZones(): Response<List<RiskZoneDto>>

    @GET("risk/{zoneId}")
    suspend fun getRiskZoneById(@Path("zoneId") zoneId: String): Response<RiskZoneDto>

    @GET("sensors/nearby")
    suspend fun getNearbySensors(
        @Query("lat") latitude: Double,
        @Query("lng") longitude: Double
    ): Response<List<SensorDto>>

    @GET("tasks")
    suspend fun getTasks(): Response<List<TaskDto>>

    @POST("reports")
    suspend fun submitReport(@Body report: ReportDto): Response<ReportSubmitResponseDto>

    @POST("verifications")
    suspend fun submitVerification(@Body verification: VerificationDto): Response<GenericResponseDto>

    @POST("road-condition")
    suspend fun updateRoadCondition(@Body roadCondition: RoadConditionDto): Response<GenericResponseDto>

    @GET("alerts")
    suspend fun getAlerts(): Response<List<AlertDto>>
}

data class LoginRequestDto(
    @SerializedName("email") val email: String,
    @SerializedName("password") val pass: String,
    @SerializedName("role") val role: String
)

data class LoginResponseDto(
    @SerializedName("token") val token: String,
    @SerializedName("userId") val userId: String,
    @SerializedName("name") val name: String,
    @SerializedName("role") val role: String,
    @SerializedName("district") val district: String,
    @SerializedName("village") val village: String,
    @SerializedName("officerId") val officerId: String?
)

data class RiskZoneDto(
    @SerializedName("id") val id: String,
    @SerializedName("name") val name: String,
    @SerializedName("latitude") val latitude: Double,
    @SerializedName("longitude") val longitude: Double,
    @SerializedName("riskScore") val riskScore: Int,
    @SerializedName("riskLevel") val riskLevel: String,
    @SerializedName("rainfall") val rainfall: String,
    @SerializedName("soilMoisture") val soilMoisture: String,
    @SerializedName("groundMovement") val groundMovement: String,
    @SerializedName("slope") val slope: String,
    @SerializedName("affectedRoads") val affectedRoads: List<String>,
    @SerializedName("affectedVillages") val affectedVillages: List<String>
)

data class TaskDto(
    @SerializedName("taskId") val taskId: String,
    @SerializedName("priority") val priority: Int,
    @SerializedName("title") val title: String,
    @SerializedName("zoneId") val zoneId: String,
    @SerializedName("riskScore") val riskScore: Int,
    @SerializedName("riskLevel") val riskLevel: String,
    @SerializedName("reason") val reason: String,
    @SerializedName("distanceKm") val distanceKm: Double,
    @SerializedName("status") val status: String
)

data class ReportDto(
    @SerializedName("report_id") val reportId: String,
    @SerializedName("state") val state: String,
    @SerializedName("district") val district: String,
    @SerializedName("incident_type") val incidentType: String,
    @SerializedName("latitude") val latitude: Double?,
    @SerializedName("longitude") val longitude: Double?,
    @SerializedName("description") val description: String?,
    @SerializedName("image_url") val imageUrl: String? = null,
    @SerializedName("video_url") val videoUrl: String? = null,
    @SerializedName("reporter_name") val reporterName: String? = null,
    @SerializedName("status") val status: String = "PENDING"
)

data class ReportSubmitResponseDto(
    @SerializedName("success") val success: Boolean,
    @SerializedName("data") val data: Any?
)

data class VerificationDto(
    @SerializedName("verificationId") val verificationId: String,
    @SerializedName("taskId") val taskId: String,
    @SerializedName("zoneId") val zoneId: String,
    @SerializedName("officerId") val officerId: String,
    @SerializedName("status") val status: String,
    @SerializedName("timestamp") val timestamp: Long
)

data class SensorDto(
    @SerializedName("sensorId") val sensorId: String,
    @SerializedName("name") val name: String,
    @SerializedName("type") val type: String,
    @SerializedName("status") val status: String,
    @SerializedName("value") val value: String,
    @SerializedName("latitude") val latitude: Double,
    @SerializedName("longitude") val longitude: Double,
    @SerializedName("batteryPercent") val batteryPercent: Int,
    @SerializedName("signalStrength") val signalStrength: String
)

data class RoadConditionDto(
    @SerializedName("roadId") val roadId: String,
    @SerializedName("name") val name: String,
    @SerializedName("status") val status: String,
    @SerializedName("latitude") val latitude: Double,
    @SerializedName("longitude") val longitude: Double,
    @SerializedName("description") val description: String,
    @SerializedName("timestamp") val timestamp: Long
)

data class AlertDto(
    @SerializedName("alertId") val alertId: String,
    @SerializedName("title") val title: String,
    @SerializedName("riskScore") val riskScore: Int,
    @SerializedName("riskLevel") val riskLevel: String,
    @SerializedName("location") val location: String,
    @SerializedName("zoneId") val zoneId: String,
    @SerializedName("factors") val factors: List<String>,
    @SerializedName("actionText") val actionText: String,
    @SerializedName("timestamp") val timestamp: Long,
    @SerializedName("isCritical") val isCritical: Boolean
)

data class GenericResponseDto(
    @SerializedName("success") val success: Boolean,
    @SerializedName("message") val message: String
)

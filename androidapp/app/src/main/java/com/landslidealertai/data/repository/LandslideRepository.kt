package com.landslidealertai.data.repository

import android.content.Context
import com.google.gson.Gson
import com.landslidealertai.data.local.AppDatabase
import com.landslidealertai.data.local.entities.*
import com.landslidealertai.data.mock.MockDataProvider
import com.landslidealertai.domain.model.*
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import com.landslidealertai.data.remote.ReportDto

class LandslideRepository private constructor(context: Context) {

    private val database = AppDatabase.getDatabase(context)
    private val riskZoneDao = database.riskZoneDao()
    private val taskDao = database.taskDao()
    private val reportDao = database.reportDao()
    private val verificationDao = database.verificationDao()
    private val sensorDao = database.sensorDao()
    private val roadConditionDao = database.roadConditionDao()
    private val alertDao = database.alertDao()
    private val syncQueueDao = database.syncQueueDao()
    private val gson = Gson()

    private val _isOnline = MutableStateFlow(true)
    val isOnline: StateFlow<Boolean> = _isOnline.asStateFlow()

    private val scope = CoroutineScope(Dispatchers.IO)

    init {
        scope.launch {
            seedDatabaseIfEmpty()
            fetchLiveData()
        }
    }

    private suspend fun fetchLiveData() {
        try {
            val api = com.landslidealertai.data.remote.RetrofitClient.instance
            // Fetch tasks
            val tasksRes = api.getTasks()
            if (tasksRes.isSuccessful) {
                tasksRes.body()?.let { dtos ->
                    val taskEntities = dtos.map { dto ->
                        TaskEntity(
                            taskId = dto.taskId, priority = dto.priority, title = dto.title,
                            zoneId = dto.zoneId, riskScore = dto.riskScore, riskLevel = dto.riskLevel,
                            reason = dto.reason, distanceKm = dto.distanceKm, status = dto.status,
                            startTime = 0, latitude = 0.0, longitude = 0.0
                        )
                    }
                    taskDao.insertAll(taskEntities)
                }
            }
            // Add more fetches if needed
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    fun setNetworkStatus(online: Boolean) {
        _isOnline.value = online
    }

    private suspend fun seedDatabaseIfEmpty() {
        val initialZones = MockDataProvider.getInitialRiskZones()
        riskZoneDao.insertAll(initialZones)

        val initialTasks = MockDataProvider.getInitialTasks()
        taskDao.insertAll(initialTasks)

        val initialSensors = MockDataProvider.getInitialSensors()
        sensorDao.insertAll(initialSensors)

        val initialAlerts = MockDataProvider.getInitialAlerts()
        alertDao.insertAll(initialAlerts)
    }

    val riskZones: Flow<List<RiskZone>> = riskZoneDao.getAllRiskZones().map { list ->
        list.map { entity ->
            RiskZone(
                id = entity.id,
                name = entity.name,
                latitude = entity.latitude,
                longitude = entity.longitude,
                riskScore = entity.riskScore,
                riskLevel = RiskLevel.valueOf(entity.riskLevel),
                rainfall = entity.rainfall,
                soilMoisture = entity.soilMoisture,
                groundMovement = entity.groundMovement,
                slope = entity.slope,
                affectedRoads = entity.affectedRoads.split(", "),
                affectedVillages = entity.affectedVillages.split(", "),
                distanceKm = entity.distanceKm
            )
        }
    }

    val tasks: Flow<List<Task>> = taskDao.getAllTasks().map { list ->
        list.map { entity ->
            Task(
                taskId = entity.taskId,
                priority = entity.priority,
                title = entity.title,
                zoneId = entity.zoneId,
                riskScore = entity.riskScore,
                riskLevel = RiskLevel.valueOf(entity.riskLevel),
                reason = entity.reason,
                distanceKm = entity.distanceKm,
                status = TaskState.valueOf(entity.status),
                startTime = entity.startTime,
                latitude = entity.latitude,
                longitude = entity.longitude
            )
        }
    }

    val reports: Flow<List<Report>> = reportDao.getAllReports().map { list ->
        list.map { entity ->
            Report(
                reportId = entity.reportId,
                userId = entity.userId,
                incidentType = IncidentType.valueOf(entity.incidentType),
                latitude = entity.latitude,
                longitude = entity.longitude,
                timestamp = entity.timestamp,
                description = entity.description,
                photoPath = entity.photoPath,
                videoPath = entity.videoPath,
                syncStatus = SyncStatus.valueOf(entity.syncStatus),
                status = ReportStatus.valueOf(entity.status)
            )
        }
    }

    val sensors: Flow<List<Sensor>> = sensorDao.getAllSensors().map { list ->
        list.map { entity ->
            Sensor(
                sensorId = entity.sensorId,
                name = entity.name,
                type = entity.type,
                status = entity.status,
                value = entity.value,
                latitude = entity.latitude,
                longitude = entity.longitude,
                batteryPercent = entity.batteryPercent,
                signalStrength = entity.signalStrength,
                needsMaintenance = entity.needsMaintenance
            )
        }
    }

    val alerts: Flow<List<Alert>> = alertDao.getAllAlerts().map { list ->
        list.map { entity ->
            Alert(
                alertId = entity.alertId,
                title = entity.title,
                riskScore = entity.riskScore,
                riskLevel = RiskLevel.valueOf(entity.riskLevel),
                location = entity.location,
                zoneId = entity.zoneId,
                factors = entity.factors.split(", "),
                actionText = entity.actionText,
                timestamp = entity.timestamp,
                isCritical = entity.isCritical
            )
        }
    }

    val pendingSyncCount: Flow<Int> = syncQueueDao.getPendingCount()
    val syncedCount: Flow<Int> = syncQueueDao.getSyncedCount()

    suspend fun getTaskById(taskId: String): Task? {
        val entity = taskDao.getTaskById(taskId) ?: return null
        return Task(
            taskId = entity.taskId,
            priority = entity.priority,
            title = entity.title,
            zoneId = entity.zoneId,
            riskScore = entity.riskScore,
            riskLevel = RiskLevel.valueOf(entity.riskLevel),
            reason = entity.reason,
            distanceKm = entity.distanceKm,
            status = TaskState.valueOf(entity.status),
            startTime = entity.startTime,
            latitude = entity.latitude,
            longitude = entity.longitude
        )
    }

    suspend fun startTask(taskId: String, lat: Double, lng: Double) {
        taskDao.updateTaskStatus(
            taskId = taskId,
            status = TaskState.IN_PROGRESS.name,
            startTime = System.currentTimeMillis(),
            lat = lat,
            lng = lng
        )
    }

    suspend fun completeTask(taskId: String) {
        val task = taskDao.getTaskById(taskId)
        if (task != null) {
            taskDao.updateTaskStatus(
                taskId = taskId,
                status = TaskState.COMPLETED.name,
                startTime = task.startTime,
                lat = task.latitude,
                lng = task.longitude
            )
        }
    }

    suspend fun createReport(report: Report) {
        withContext(Dispatchers.IO) {
            val syncState = if (_isOnline.value) SyncStatus.SYNCED else SyncStatus.PENDING
            val reportEntity = ReportEntity(
                reportId = report.reportId,
                userId = report.userId,
                incidentType = report.incidentType.name,
                latitude = report.latitude,
                longitude = report.longitude,
                timestamp = report.timestamp,
                description = report.description,
                photoPath = report.photoPath,
                videoPath = report.videoPath,
                syncStatus = syncState.name,
                status = report.status.name
            )
            reportDao.insertReport(reportEntity)

            if (!isOnline.value) {
                val payloadJson = gson.toJson(report)
                syncQueueDao.enqueue(
                    SyncQueueEntity(
                        itemType = "REPORT",
                        itemId = report.reportId,
                        payloadJson = payloadJson,
                        timestamp = report.timestamp,
                        status = "PENDING"
                    )
                )
            }
        }
    }

    suspend fun submitVerification(
        taskId: String,
        zoneId: String,
        officerId: String,
        status: VerificationStatus
    ) {
        withContext(Dispatchers.IO) {
            val verificationId = "VER-${System.currentTimeMillis()}"
            val entity = VerificationEntity(
                verificationId = verificationId,
                taskId = taskId,
                zoneId = zoneId,
                officerId = officerId,
                aiRiskScore = 89,
                aiRiskLevel = "HIGH",
                aiFactors = "Heavy rainfall, High soil moisture, Increasing tilt, Steep slope",
                fieldObservations = "Ground crack visible, Soil movement observed, Road affected",
                status = status.name,
                timestamp = System.currentTimeMillis(),
                syncStatus = if (_isOnline.value) SyncStatus.SYNCED.name else SyncStatus.PENDING.name
            )
            verificationDao.insertVerification(entity)
            completeTask(taskId)
        }
    }

    suspend fun reportSensorMaintenance(sensorId: String) {
        sensorDao.updateMaintenance(sensorId, true)
    }

    suspend fun updateRoadCondition(roadId: String, name: String, status: RoadStatus, lat: Double, lng: Double, description: String, photoPath: String?) {
        val entity = RoadConditionEntity(
            roadId = roadId,
            name = name,
            status = status.name,
            latitude = lat,
            longitude = lng,
            description = description,
            photoPath = photoPath,
            timestamp = System.currentTimeMillis()
        )
        roadConditionDao.insertRoadCondition(entity)
    }

    suspend fun performSync() {
        withContext(Dispatchers.IO) {
            val pendingItems = syncQueueDao.getPendingItems()
            for (item in pendingItems) {
                try {
                    if (item.itemType == "REPORT") {
                        val report = gson.fromJson(item.payloadJson, ReportDto::class.java)
                        val response = com.landslidealertai.data.remote.RetrofitClient.instance.submitReport(report)
                        if (response.isSuccessful) {
                            syncQueueDao.updateStatus(item.queueId, "SYNCED")
                            reportDao.updateSyncStatus(item.itemId, SyncStatus.SYNCED.name)
                        } else {
                            // handle error or retry
                        }
                    }
                } catch (e: Exception) {
                    e.printStackTrace()
                }
            }
        }
    }

    suspend fun login(email: String, pass: String, role: String): com.landslidealertai.data.remote.LoginResponseDto? {
        return try {
            val response = com.landslidealertai.data.remote.RetrofitClient.instance.login(
                com.landslidealertai.data.remote.LoginRequestDto(email, pass, role)
            )
            if (response.isSuccessful) response.body() else null
        } catch (e: Exception) {
            null
        }
    }

    companion object {
        @Volatile
        private var INSTANCE: LandslideRepository? = null

        fun getInstance(context: Context): LandslideRepository {
            return INSTANCE ?: synchronized(this) {
                val instance = LandslideRepository(context)
                INSTANCE = instance
                instance
            }
        }
    }
}

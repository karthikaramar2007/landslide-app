package com.landslidealertai.data.local.dao

import androidx.room.*
import com.landslidealertai.data.local.entities.*
import kotlinx.coroutines.flow.Flow

@Dao
interface UserDao {
    @Query("SELECT * FROM users WHERE userId = :userId LIMIT 1")
    suspend fun getUserById(userId: String): UserEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertUser(user: UserEntity)
}

@Dao
interface RiskZoneDao {
    @Query("SELECT * FROM risk_zones")
    fun getAllRiskZones(): Flow<List<RiskZoneEntity>>

    @Query("SELECT * FROM risk_zones WHERE id = :id LIMIT 1")
    suspend fun getRiskZoneById(id: String): RiskZoneEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(zones: List<RiskZoneEntity>)
}

@Dao
interface TaskDao {
    @Query("SELECT * FROM tasks ORDER BY priority ASC")
    fun getAllTasks(): Flow<List<TaskEntity>>

    @Query("SELECT * FROM tasks WHERE taskId = :taskId LIMIT 1")
    suspend fun getTaskById(taskId: String): TaskEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTask(task: TaskEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(tasks: List<TaskEntity>)

    @Query("UPDATE tasks SET status = :status, startTime = :startTime, latitude = :lat, longitude = :lng WHERE taskId = :taskId")
    suspend fun updateTaskStatus(taskId: String, status: String, startTime: Long?, lat: Double?, lng: Double?)
}

@Dao
interface ReportDao {
    @Query("SELECT * FROM reports ORDER BY timestamp DESC")
    fun getAllReports(): Flow<List<ReportEntity>>

    @Query("SELECT * FROM reports WHERE userId = :userId ORDER BY timestamp DESC")
    fun getReportsByUser(userId: String): Flow<List<ReportEntity>>

    @Query("SELECT * FROM reports WHERE syncStatus = 'PENDING'")
    suspend fun getPendingReports(): List<ReportEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertReport(report: ReportEntity)

    @Query("UPDATE reports SET syncStatus = :syncStatus WHERE reportId = :reportId")
    suspend fun updateSyncStatus(reportId: String, syncStatus: String)
}

@Dao
interface VerificationDao {
    @Query("SELECT * FROM verifications ORDER BY timestamp DESC")
    fun getAllVerifications(): Flow<List<VerificationEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertVerification(verification: VerificationEntity)
}

@Dao
interface SensorDao {
    @Query("SELECT * FROM sensors")
    fun getAllSensors(): Flow<List<SensorEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(sensors: List<SensorEntity>)

    @Query("UPDATE sensors SET needsMaintenance = :needsMaintenance WHERE sensorId = :sensorId")
    suspend fun updateMaintenance(sensorId: String, needsMaintenance: Boolean)
}

@Dao
interface RoadConditionDao {
    @Query("SELECT * FROM road_conditions ORDER BY timestamp DESC")
    fun getAllRoadConditions(): Flow<List<RoadConditionEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertRoadCondition(roadCondition: RoadConditionEntity)
}

@Dao
interface AlertDao {
    @Query("SELECT * FROM alerts ORDER BY timestamp DESC")
    fun getAllAlerts(): Flow<List<AlertEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(alerts: List<AlertEntity>)
}

@Dao
interface SyncQueueDao {
    @Query("SELECT * FROM sync_queue WHERE status = 'PENDING' ORDER BY timestamp ASC")
    suspend fun getPendingItems(): List<SyncQueueEntity>

    @Query("SELECT COUNT(*) FROM sync_queue WHERE status = 'PENDING'")
    fun getPendingCount(): Flow<Int>

    @Query("SELECT COUNT(*) FROM sync_queue WHERE status = 'SYNCED'")
    fun getSyncedCount(): Flow<Int>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun enqueue(item: SyncQueueEntity)

    @Query("UPDATE sync_queue SET status = :status WHERE queueId = :queueId")
    suspend fun updateStatus(queueId: Long, status: String)

    @Query("DELETE FROM sync_queue WHERE queueId = :queueId")
    suspend fun delete(queueId: Long)
}

package com.landslidealertai.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.landslidealertai.data.local.dao.*
import com.landslidealertai.data.local.entities.*

@Database(
    entities = [
        UserEntity::class,
        RiskZoneEntity::class,
        TaskEntity::class,
        ReportEntity::class,
        VerificationEntity::class,
        SensorEntity::class,
        RoadConditionEntity::class,
        AlertEntity::class,
        SyncQueueEntity::class
    ],
    version = 2,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun userDao(): UserDao
    abstract fun riskZoneDao(): RiskZoneDao
    abstract fun taskDao(): TaskDao
    abstract fun reportDao(): ReportDao
    abstract fun verificationDao(): VerificationDao
    abstract fun sensorDao(): SensorDao
    abstract fun roadConditionDao(): RoadConditionDao
    abstract fun alertDao(): AlertDao
    abstract fun syncQueueDao(): SyncQueueDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "landslide_alert_ai_db"
                ).fallbackToDestructiveMigration().build()
                INSTANCE = instance
                instance
            }
        }
    }
}

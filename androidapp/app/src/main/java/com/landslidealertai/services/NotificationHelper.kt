package com.landslidealertai.services

import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.os.Build
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import com.landslidealertai.MainActivity
import com.landslidealertai.R

class NotificationHelper(private val context: Context) {

    companion object {
        const val CHANNEL_CRITICAL_ALERTS = "channel_critical_alerts"
        const val CHANNEL_TASKS = "channel_tasks"
        const val NOTIF_ID_CRITICAL = 1001
        const val NOTIF_ID_TASK = 1002
    }

    init {
        createNotificationChannels()
    }

    private fun createNotificationChannels() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val criticalChannel = NotificationChannel(
                CHANNEL_CRITICAL_ALERTS,
                "Critical Landslide Alerts",
                NotificationManager.IMPORTANCE_HIGH
            ).apply {
                description = "Emergency warnings for high landslide risk zones"
                enableVibration(true)
            }

            val taskChannel = NotificationChannel(
                CHANNEL_TASKS,
                "Field Priority Tasks",
                NotificationManager.IMPORTANCE_DEFAULT
            ).apply {
                description = "Assigned field tasks and inspection updates"
            }

            val manager = context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
            manager.createNotificationChannel(criticalChannel)
            manager.createNotificationChannel(taskChannel)
        }
    }

    fun showCriticalWarningNotification(
        title: String,
        riskScore: Int,
        location: String,
        factors: String
    ) {
        val intent = Intent(context, MainActivity::class.java).apply {
            flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            putExtra("navigate_to", "map")
        }
        val pendingIntent = PendingIntent.getActivity(
            context, 0, intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        val builder = NotificationCompat.Builder(context, CHANNEL_CRITICAL_ALERTS)
            .setSmallIcon(R.drawable.ic_logo)
            .setContentTitle(title)
            .setContentText("Risk: $riskScore/100 • $location\n$factors")
            .setStyle(
                NotificationCompat.BigTextStyle()
                    .bigText("Risk: $riskScore/100 • $location\nFactors: $factors\n\nACTION: Inspect slope or follow evacuation instructions immediately.")
            )
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .setAutoCancel(true)
            .setContentIntent(pendingIntent)
            .addAction(R.drawable.ic_logo, "VIEW MAP", pendingIntent)

        try {
            with(NotificationManagerCompat.from(context)) {
                notify(NOTIF_ID_CRITICAL, builder.build())
            }
        } catch (e: SecurityException) {
            e.printStackTrace()
        }
    }

    fun showTaskAssignedNotification(taskTitle: String, zoneId: String, distanceKm: Double) {
        val intent = Intent(context, MainActivity::class.java).apply {
            flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            putExtra("navigate_to", "tasks")
        }
        val pendingIntent = PendingIntent.getActivity(
            context, 1, intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        val builder = NotificationCompat.Builder(context, CHANNEL_TASKS)
            .setSmallIcon(R.drawable.ic_logo)
            .setContentTitle("NEW PRIORITY TASK: $taskTitle")
            .setContentText("Zone $zoneId • Distance: ${distanceKm} km")
            .setPriority(NotificationCompat.PRIORITY_DEFAULT)
            .setAutoCancel(true)
            .setContentIntent(pendingIntent)

        try {
            with(NotificationManagerCompat.from(context)) {
                notify(NOTIF_ID_TASK, builder.build())
            }
        } catch (e: SecurityException) {
            e.printStackTrace()
        }
    }
}

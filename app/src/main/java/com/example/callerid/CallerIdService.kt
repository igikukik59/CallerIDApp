package com.example.callerid

import android.app.*
import android.content.Context
import android.content.Intent
import android.content.pm.ServiceInfo
import android.os.Build
import android.os.IBinder
import androidx.core.app.NotificationCompat

class CallerIdService : Service() {

    companion object {
        const val SERVICE_CHANNEL_ID = "CallerIdServiceChannel"
        const val CALL_CHANNEL_ID = "CallNotificationChannel"
        const val NOTIFICATION_ID = 1
    }

    override fun onCreate() {
        super.onCreate()
        createNotificationChannels()
    }

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        val notification = NotificationCompat.Builder(this, SERVICE_CHANNEL_ID)
            .setContentTitle(getString(R.string.app_name))
            .setContentText(getString(R.string.service_running))
            .setSmallIcon(android.R.drawable.ic_menu_call)
            .setOngoing(true)
            .build()

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.UPSIDE_DOWN_CAKE) {
            startForeground(NOTIFICATION_ID, notification, ServiceInfo.FOREGROUND_SERVICE_TYPE_SPECIAL_USE)
        } else {
            startForeground(NOTIFICATION_ID, notification)
        }

        return START_STICKY
    }

    override fun onBind(intent: Intent?): IBinder? = null

    private fun createNotificationChannels() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val manager = getSystemService(NotificationManager::class.java)

            // Service Channel
            val serviceChannel = NotificationChannel(
                SERVICE_CHANNEL_ID,
                "Caller ID Service Status",
                NotificationManager.IMPORTANCE_LOW
            )
            manager.createNotificationChannel(serviceChannel)

            // Call Identification Channel
            val callChannel = NotificationChannel(
                CALL_CHANNEL_ID,
                "Incoming Call Identification",
                NotificationManager.IMPORTANCE_HIGH
            ).apply {
                description = "Displays the name of the caller when a call is detected."
                enableVibration(true)
                setVibrationPattern(longArrayOf(100, 200, 300, 400, 500, 400, 300, 200, 400))
            }
            manager.createNotificationChannel(callChannel)
        }
    }
}

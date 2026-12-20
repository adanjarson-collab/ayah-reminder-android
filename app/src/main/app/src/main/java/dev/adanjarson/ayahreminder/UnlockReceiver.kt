package dev.adanjarson.ayahreminder

import android.Manifest
import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build

class UnlockReceiver : BroadcastReceiver() {

    override fun onReceive(context: Context, intent: Intent) {

        if (intent.action != Intent.ACTION_USER_PRESENT) return

        if (Build.VERSION.SDK_INT >= 33 &&
            context.checkSelfPermission(Manifest.permission.POST_NOTIFICATIONS)
            != PackageManager.PERMISSION_GRANTED
        ) return

        val prefs = context.getSharedPreferences("ayah_settings", Context.MODE_PRIVATE)
        val now = System.currentTimeMillis()
        val lastShown = prefs.getLong("last_notification", 0L)

        // Wait 30 minutes between reminders.
        if (now - lastShown < 30 * 60 * 1000L) return

        val manager = context.getSystemService(
            Context.NOTIFICATION_SERVICE
        ) as NotificationManager

        val channelId = "ayah_reminders"

        if (Build.VERSION.SDK_INT >= 26) {
            val channel = NotificationChannel(
                channelId,
                "Ayah Reminders",
                NotificationManager.IMPORTANCE_DEFAULT
            )
            manager.createNotificationChannel(channel)
        }

        val notification = if (Build.VERSION.SDK_INT >= 26) {
            Notification.Builder(context, channelId)
        } else {
            Notification.Builder(context)
                .setPriority(Notification.PRIORITY_DEFAULT)
        }
            .setSmallIcon(android.R.drawable.ic_dialog_info)
            .setContentTitle("Ayah Reminder")
            .setContentText("Indeed, with hardship comes ease.")
            .setStyle(
                Notification.BigTextStyle().bigText(
                    "فَإِنَّ مَعَ الْعُسْرِ يُسْرًا\n\n" +
                    "Indeed, with hardship comes ease.\n" +
                    "Surah Ash-Sharh 94:5"
                )
            )
            .setAutoCancel(true)
            .build()

        manager.notify(1001, notification)

        prefs.edit()
            .putLong("last_notification", now)
            .apply()
    }
}

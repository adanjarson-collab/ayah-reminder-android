
package dev.adanjarson.ayahreminder

import android.Manifest
import android.app.AlarmManager
import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import java.util.Calendar

class ReminderReceiver : BroadcastReceiver() {

    override fun onReceive(context: Context, intent: Intent) {
        val id = intent.getIntExtra("reminder_id", 0)
        val ayah = AyahData.ayahs.random()

        if (Build.VERSION.SDK_INT < 33 ||
            context.checkSelfPermission(Manifest.permission.POST_NOTIFICATIONS)
            == PackageManager.PERMISSION_GRANTED
        ) {
            val manager = context.getSystemService(
                Context.NOTIFICATION_SERVICE
            ) as NotificationManager

            val channelId = "ayah_reminders_high"

            if (Build.VERSION.SDK_INT >= 26) {
                val channel = NotificationChannel(
                    channelId,
                    "Ayah Reminders",
                    NotificationManager.IMPORTANCE_HIGH
                )
                manager.createNotificationChannel(channel)
            }

            val builder = if (Build.VERSION.SDK_INT >= 26) {
                Notification.Builder(context, channelId)
            } else {
                Notification.Builder(context)
                    .setPriority(Notification.PRIORITY_HIGH)
            }

            val notification = builder
                .setSmallIcon(android.R.drawable.ic_dialog_info)
                .setContentTitle("Ayah Moments")
                .setContentText(ayah.translation)
                .setStyle(
                    Notification.BigTextStyle().bigText(
                        ayah.arabic + "\n\n" +
                        ayah.translation + "\n\n" +
                        ayah.reference
                    )
                )
                .setAutoCancel(true)
                .build()

            manager.notify(2000 + id, notification)
        }

        scheduleAlarm(context, id)
    }

    companion object {

        private val reminderTimes = listOf(
            7 to 0,
            10 to 0,
            13 to 0,
            16 to 0,
            19 to 0
        )

        fun scheduleAll(context: Context) {
            for (id in reminderTimes.indices) {
                scheduleAlarm(context, id)
            }
        }

        private fun scheduleAlarm(context: Context, id: Int) {
            val (hour, minute) = reminderTimes[id]

            val calendar = Calendar.getInstance().apply {
                set(Calendar.HOUR_OF_DAY, hour)
                set(Calendar.MINUTE, minute)
                set(Calendar.SECOND, 0)
                set(Calendar.MILLISECOND, 0)

                if (timeInMillis <= System.currentTimeMillis()) {
                    add(Calendar.DAY_OF_YEAR, 1)
                }
            }

            val alarmIntent = Intent(
                context,
                ReminderReceiver::class.java
            ).putExtra("reminder_id", id)

            val pendingIntent = PendingIntent.getBroadcast(
                context,
                id,
                alarmIntent,
                PendingIntent.FLAG_UPDATE_CURRENT or
                    PendingIntent.FLAG_IMMUTABLE
            )

            val alarmManager = context.getSystemService(
                Context.ALARM_SERVICE
            ) as AlarmManager

            alarmManager.setAndAllowWhileIdle(
                AlarmManager.RTC_WAKEUP,
                calendar.timeInMillis,
                pendingIntent
            )
        }
    }
}

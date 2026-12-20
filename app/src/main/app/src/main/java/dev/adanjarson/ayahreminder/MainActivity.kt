package dev.adanjarson.ayahreminder

import android.Manifest
import android.app.Activity
import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.os.Build
import android.os.Bundle
import android.content.pm.PackageManager
import android.graphics.Typeface
import android.view.Gravity
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {

    private var currentAyah = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER_HORIZONTAL
            setPadding(40, 60, 40, 40)
            setBackgroundColor(0xFF102B24.toInt())
        }

        val title = TextView(this).apply {
            text = "Ayah Reminder"
            textSize = 28f
            setTextColor(0xFFC9A64B.toInt())
            gravity = Gravity.CENTER
        }

        val description = TextView(this).apply {
            text = "A quiet moment with the words of Allah."
            textSize = 16f
            setTextColor(0xFFFFFFFF.toInt())
            gravity = Gravity.CENTER
        }

        val arabic = TextView(this).apply {
            textSize = 30f
            setTextColor(0xFFF6F4EB.toInt())
            gravity = Gravity.CENTER
            typeface = Typeface.SERIF
            setPadding(0, 40, 0, 30)
        }

        val translation = TextView(this).apply {
            textSize = 17f
            setTextColor(0xFFF6F4EB.toInt())
            gravity = Gravity.CENTER
            setPadding(0, 0, 0, 20)
        }

        val reference = TextView(this).apply {
            textSize = 14f
            setTextColor(0xFFD9BD78.toInt())
            gravity = Gravity.CENTER
        }

        val counter = TextView(this).apply {
            textSize = 12f
            setTextColor(0xFFB7C5BC.toInt())
            gravity = Gravity.CENTER
            setPadding(0, 20, 0, 20)
        }

        fun displayAyah() {
            val ayah = AyahData.ayahs[currentAyah]
            arabic.text = ayah.arabic
            translation.text = ayah.translation
            reference.text = ayah.reference
            counter.text = "Ayah ${currentAyah + 1} of ${AyahData.ayahs.size}"
        }

        val nextButton = Button(this).apply {
            text = "Next Ayah"
            setOnClickListener {
                currentAyah = (currentAyah + 1) % AyahData.ayahs.size
                displayAyah()
            }
        }

        val testButton = Button(this).apply {
            text = "Test Notification"
            setOnClickListener {
                if (Build.VERSION.SDK_INT >= 33 &&
                    checkSelfPermission(Manifest.permission.POST_NOTIFICATIONS)
                    != PackageManager.PERMISSION_GRANTED
                ) {
                    requestPermissions(
                        arrayOf(Manifest.permission.POST_NOTIFICATIONS),
                        100
                    )
                } else {
                    showTestNotification()
                }
            }
        }

        layout.addView(title)
        layout.addView(description)
        layout.addView(arabic)
        layout.addView(translation)
        layout.addView(reference)
        layout.addView(counter)
        layout.addView(nextButton)
        layout.addView(testButton)

        setContentView(layout)
        displayAyah()
    }

    private fun showTestNotification() {
        val ayah = AyahData.ayahs.random()
        val channelId = "ayah_reminders"

        val manager = getSystemService(
            NOTIFICATION_SERVICE
        ) as NotificationManager

        if (Build.VERSION.SDK_INT >= 26) {
            val channel = NotificationChannel(
                channelId,
                "Ayah Reminders",
                NotificationManager.IMPORTANCE_DEFAULT
            )
            manager.createNotificationChannel(channel)
        }

        val notification = if (Build.VERSION.SDK_INT >= 26) {
            Notification.Builder(this, channelId)
        } else {
            Notification.Builder(this)
                .setPriority(Notification.PRIORITY_DEFAULT)
        }
            .setSmallIcon(android.R.drawable.ic_dialog_info)
            .setContentTitle("Ayah Reminder")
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

        manager.notify(1002, notification)
    }
}

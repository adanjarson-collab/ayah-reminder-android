package dev.adanjarson.ayahreminder

import android.Manifest
import android.app.Activity
import android.os.Build
import android.os.Bundle
import android.content.pm.PackageManager
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(40, 60, 40, 40)
            setBackgroundColor(0xFF102B24.toInt())
        }

        val title = TextView(this).apply {
            text = "Ayah Reminder"
            textSize = 28f
            setTextColor(0xFFC9A64B.toInt())
        }

        val description = TextView(this).apply {
            text = "\nA quiet moment with the words of Allah.\n\nEnable notifications to receive Quranic reminders when you unlock your phone."
            textSize = 17f
            setTextColor(0xFFFFFFFF.toInt())
        }

        val button = Button(this).apply {
            text = "Enable Notifications"
            setOnClickListener {
                if (Build.VERSION.SDK_INT >= 33 &&
                    checkSelfPermission(Manifest.permission.POST_NOTIFICATIONS)
                    != PackageManager.PERMISSION_GRANTED
                ) {
                    requestPermissions(
                        arrayOf(Manifest.permission.POST_NOTIFICATIONS),
                        100
                    )
                }
            }
        }

        layout.addView(title)
        layout.addView(description)
        layout.addView(button)

        setContentView(layout)
    }
}

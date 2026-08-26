package com.example.autoswiper

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.provider.Settings
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val title = TextView(this).apply {
            text = "Fruit Ninja Auto Swiper"
            textSize = 24f
            setPadding(32, 40, 32, 24)
        }

        val accessibility = Button(this).apply {
            text = "Open Accessibility Settings"
            setOnClickListener {
                startActivity(Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS))
            }
        }

        val overlay = Button(this).apply {
            text = "Allow Display Overlay"
            setOnClickListener {
                startActivity(Intent(Settings.ACTION_MANAGE_OVERLAY_PERMISSION))
            }
        }

        val info = TextView(this).apply {
            text = "Prototype: enables the permissions needed for automatic screen gesture control. The detector/gesture engine is kept separate so it can be tuned for your phone and game."
            textSize = 16f
            setPadding(32, 24, 32, 24)
        }

        setContentView(LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            addView(title)
            addView(accessibility)
            addView(overlay)
            addView(info)
        })
    }
}

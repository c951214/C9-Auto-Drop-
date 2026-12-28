package com.c9.autodrop

import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.provider.Settings
import android.view.Gravity
import android.widget.*

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER_HORIZONTAL
            setPadding(24, 36, 24, 24)
            setBackgroundColor(0xFF101820.toInt())
        }
        val title = TextView(this).apply {
            text = "C9 AUTO DROP"
            textSize = 26f
            setTextColor(0xFF20D6A0.toInt())
            gravity = Gravity.CENTER
        }
        val subtitle = TextView(this).apply {
            text = "Floating typing assistant"
            textSize = 14f
            setTextColor(0xFFE8EEF2.toInt())
            gravity = Gravity.CENTER
        }
        val info = TextView(this).apply {
            text = "Keeps your phone's original keyboard. Choose a mode in the panel, prepare up to 10 entries, then copy/paste them into the app yourself."
            textSize = 15f
            setTextColor(0xFFCBD5DF.toInt())
            setPadding(0, 24, 0, 24)
        }
        val permission = Button(this).apply {
            text = "Grant floating panel permission"
            setOnClickListener {
                if (!Settings.canDrawOverlays(this@MainActivity)) {
                    startActivity(Intent(Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
                        Uri.parse("package:$packageName")))
                } else {
                    Toast.makeText(this@MainActivity, "Permission already granted", Toast.LENGTH_SHORT).show()
                }
            }
        }
        val start = Button(this).apply {
            text = "Open C9 Auto Drop panel"
            setOnClickListener {
                if (Settings.canDrawOverlays(this@MainActivity)) {
                    startService(Intent(this@MainActivity, FloatingPanelService::class.java))
                    finish()
                } else {
                    Toast.makeText(this@MainActivity, "Grant floating permission first", Toast.LENGTH_LONG).show()
                }
            }
        }
        val links = TextView(this).apply {
            text = "YouTube: https://youtube.com/@c9team\\nTikTok: https://www.tiktok.com/@........error..1?_r=1\\nWhatsApp: +971521823120"
            textSize = 13f
            setTextColor(0xFF9BAAB7.toInt())
            setPadding(0, 28, 0, 0)
        }
        root.addView(title)
        root.addView(subtitle)
        root.addView(info)
        root.addView(permission, LinearLayout.LayoutParams(-1, -2))
        root.addView(start, LinearLayout.LayoutParams(-1, -2).apply { topMargin = 12 })
        root.addView(links)
        setContentView(root)
    }
}

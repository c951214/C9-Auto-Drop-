package com.c9.autodrop

import android.app.Service
import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.Intent
import android.graphics.PixelFormat
import android.os.IBinder
import android.view.Gravity
import android.view.WindowManager
import android.widget.*

class FloatingPanelService : Service() {
    private lateinit var wm: WindowManager
    private var panel: LinearLayout? = null
    private var params: WindowManager.LayoutParams? = null
    private val enabled = mutableMapOf(
        "Auto Nums" to false, "Auto Alpha" to false, "Auto Words" to false,
        "iPhone drop" to false, "Speed Based" to false
    )

    override fun onBind(intent: Intent?): IBinder? = null

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        if (panel == null) showPanel()
        return START_NOT_STICKY
    }

    private fun showPanel() {
        wm = getSystemService(WINDOW_SERVICE) as WindowManager
        val box = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(18, 18, 18, 18)
            setBackgroundColor(0xFF111A22.toInt())
        }
        val heading = TextView(this).apply {
            text = "C9  •  FASTER TYPING"
            textSize = 17f
            setTextColor(0xFF20D6A0.toInt())
            setPadding(4, 4, 4, 14)
        }
        box.addView(heading)

        enabled.keys.forEach { label ->
            val row = LinearLayout(this).apply {
                orientation = LinearLayout.HORIZONTAL
                gravity = Gravity.CENTER_VERTICAL
                setPadding(8, 5, 8, 5)
            }
            val name = TextView(this).apply {
                text = label
                textSize = 15f
                setTextColor(0xFFF4F7FA.toInt())
            }
            val sw = Switch(this).apply {
                isChecked = enabled[label] == true
                setOnCheckedChangeListener { _, checked -> enabled[label] = checked }
            }
            row.addView(name, LinearLayout.LayoutParams(0, -2, 1f))
            row.addView(sw)
            box.addView(row)
        }

        val entry = EditText(this).apply {
            hint = "Enter up to 10 words / numbers (comma separated)"
            setHintTextColor(0xFF9BAAB7.toInt())
            setTextColor(0xFFFFFFFF.toInt())
            textSize = 14f
            setSingleLine(false)
            minLines = 2
            setPadding(10, 12, 10, 12)
        }
        box.addView(entry)

        val position = Button(this).apply {
            text = "Set send position"
            setOnClickListener {
                Toast.makeText(this@FloatingPanelService,
                    "Position is a visual reminder only. Tap the target chat field yourself.",
                    Toast.LENGTH_LONG).show()
            }
        }
        box.addView(position)

        val copy = Button(this).apply {
            text = "Prepare / Copy up to 10 entries"
            setOnClickListener {
                val values = entry.text.toString().split(",", "\\n")
                    .map { it.trim() }.filter { it.isNotEmpty() }.take(10)
                if (values.isEmpty()) {
                    Toast.makeText(this@FloatingPanelService, "Enter at least one item", Toast.LENGTH_SHORT).show()
                } else {
                    val cm = getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
                    cm.setPrimaryClip(ClipData.newPlainText("C9 Auto Drop", values.joinToString(" ")))
                    Toast.makeText(this@FloatingPanelService,
                        "${values.size} entries copied. Paste with your original keyboard.",
                        Toast.LENGTH_LONG).show()
                }
            }
        }
        box.addView(copy)

        val actions = LinearLayout(this).apply { orientation = LinearLayout.HORIZONTAL }
        val hide = Button(this).apply {
            text = "Hide"
            setOnClickListener { wm.removeView(box); panel = null; stopSelf() }
        }
        val close = Button(this).apply {
            text = "Close"
            setOnClickListener { stopSelf() }
        }
        actions.addView(hide, LinearLayout.LayoutParams(0, -2, 1f))
        actions.addView(close, LinearLayout.LayoutParams(0, -2, 1f))
        box.addView(actions)

        val lp = WindowManager.LayoutParams(
            (resources.displayMetrics.widthPixels * 0.88f).toInt(),
            WindowManager.LayoutParams.WRAP_CONTENT,
            WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY,
            WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE or
                WindowManager.LayoutParams.FLAG_LAYOUT_IN_SCREEN,
            PixelFormat.TRANSLUCENT
        ).apply {
            gravity = Gravity.TOP or Gravity.CENTER_HORIZONTAL
            y = 120
        }
        panel = box
        params = lp
        wm.addView(box, lp)
    }

    override fun onDestroy() {
        panel?.let { try { wm.removeView(it) } catch (_: Exception) {} }
        panel = null
        super.onDestroy()
    }
}

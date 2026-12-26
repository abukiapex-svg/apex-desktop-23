
package com.apex.desktop

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {

    private lateinit var desktop: LinearLayout

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        window.statusBarColor = Color.rgb(15, 20, 35)
        window.navigationBarColor = Color.BLACK

        desktop = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setBackgroundColor(Color.rgb(20, 27, 45))
        }

        val topPanel = TextView(this).apply {
            text = "APEX DESKTOP     12:00     Wi-Fi  ●"
            textSize = 15f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
            setPadding(12, 18, 12, 18)
            setBackgroundColor(Color.rgb(12, 16, 29))
        }

        val workspace = TextView(this).apply {
            text = "\n\n\n\n\n\n\n\n\nAPEX DESKTOP 2.0\n\nYour desktop starts here."
            textSize = 24f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
            layoutParams = LinearLayout.LayoutParams(
                -1, 0, 1f
            )
        }

        val dock = TextView(this).apply {
            text = "  ⌂       📁       💻       ⚙       "
            textSize = 25f
            gravity = Gravity.CENTER
            setPadding(10, 15, 10, 15)
            setTextColor(Color.WHITE)
            setBackgroundColor(Color.rgb(10, 14, 25))
        }

        desktop.addView(topPanel)
        desktop.addView(workspace)
        desktop.addView(dock)

        setContentView(desktop)
    }
}

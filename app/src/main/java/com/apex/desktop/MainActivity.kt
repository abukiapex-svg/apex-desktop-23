
package com.apex.desktop

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.graphics.Typeface
import android.view.Gravity
import android.view.MotionEvent
import android.view.View
import android.widget.*
import android.widget.FrameLayout.LayoutParams

class MainActivity : Activity() {

    private lateinit var workspace: FrameLayout
    private lateinit var startMenu: LinearLayout

    private val blue = Color.rgb(35, 130, 230)
    private val white = Color.WHITE
    private val dark = Color.rgb(12, 19, 34)
    private val panel = Color.rgb(17, 27, 45)

    private fun dp(value: Int): Int =
        (value * resources.displayMetrics.density).toInt()

    private fun text(
        value: String,
        size: Float = 15f
    ) = TextView(this).apply {
        text = value
        textSize = size
        setTextColor(white)
        gravity = Gravity.CENTER
        setPadding(dp(10), dp(8), dp(10), dp(8))
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        window.statusBarColor = dark
        window.navigationBarColor = dark

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setBackgroundColor(dark)
        }

        // TOP STATUS PANEL
        val top = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER_VERTICAL
            setBackgroundColor(dark)
            setPadding(dp(8), dp(5), dp(8), dp(5))
        }

        val logo = text("◆ APEX", 17f)
        logo.setTextColor(Color.rgb(65, 165, 255))
        top.addView(logo)

        val clock = text("DESKTOP", 12f)
        top.addView(clock, LinearLayout.LayoutParams(
            0, dp(45), 1f
        ))

        top.addView(text("●  Wi-Fi  ◉  🔋", 12f))

        // DESKTOP WORKSPACE
        workspace = FrameLayout(this).apply {
            setBackgroundResource(R.drawable.apex_wallpaper)
        }

        // DESKTOP BRANDING
        val branding = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
        }

        branding.addView(text("APEX", 38f))
        branding.addView(text("DESKTOP 2.0", 18f))
        branding.addView(text("Your workspace. Your control.", 12f))

        workspace.addView(branding, LayoutParams(
            -1, -1
        ))

        // START MENU
        startMenu = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setBackgroundColor(Color.rgb(22, 33, 54))
            setPadding(dp(12), dp(12), dp(12), dp(12))
            visibility = View.GONE
            elevation = dp(20).toFloat()
        }

        val menuTitle = text("APEX APPLICATIONS", 17f)
        startMenu.addView(menuTitle)

        workspace.addView(startMenu, LayoutParams(
            dp(230), -2, Gravity.BOTTOM or Gravity.START
        ).apply {
            bottomMargin = dp(10)
            leftMargin = dp(8)
        })

        // BOTTOM APPLICATION DOCK
        val dock = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER
            setBackgroundColor(dark)
            setPadding(dp(3), dp(5), dp(3), dp(5))
        }

        fun addAppButton(
            name: String,
            symbol: String
        ) {
            val button = text(symbol + "\n" + name, 11f)
            button.setOnClickListener {
                openWindow(name)
            }
            dock.addView(button, LinearLayout.LayoutParams(
                0, dp(60), 1f
            ))
        }

        val start = text("◆\nSTART", 11f)
        start.setTextColor(Color.rgb(80, 175, 255))
        start.setOnClickListener {
            startMenu.visibility =
                if (startMenu.visibility == View.VISIBLE)
                    View.GONE else View.VISIBLE
        }

        dock.addView(start, LinearLayout.LayoutParams(
            0, dp(60), 1f
        ))

        addAppButton("Files", "📁")
        addAppButton("Terminal", "⌨")
        addAppButton("Code", "</>")
        addAppButton("Settings", "⚙")

        root.addView(top, LinearLayout.LayoutParams(
            -1, dp(48)
        ))
        root.addView(workspace, LinearLayout.LayoutParams(
            -1, 0, 1f
        ))
        root.addView(dock, LinearLayout.LayoutParams(
            -1, dp(68)
        ))

        setContentView(root)

        addMenuApps()
    }

    private fun addMenuApps() {
        val apps = listOf(
            "📁  File Manager",
            "⌨  Terminal",
            "</>  Code Editor",
            "⚙  Settings"
        )

        for (app in apps) {
            val name = app.substringAfter("  ")
            val item = text(app, 14f)

            item.setOnClickListener {
                startMenu.visibility = View.GONE
                openWindow(name)
            }

            startMenu.addView(item)
        }
    }

    private fun openWindow(app: String) {

        val windowView = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setBackgroundColor(Color.rgb(27, 39, 59))
            elevation = dp(15).toFloat()
        }

        // WINDOW HEADER
        val header = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER_VERTICAL
            setBackgroundColor(Color.rgb(20, 43, 72))
        }

        val title = text("◆ $app", 14f)
        header.addView(title, LinearLayout.LayoutParams(
            0, dp(43), 1f
        ))

        val maximize = text("□", 18f)
        val close = text("×", 21f)

        header.addView(maximize)
        header.addView(close)

        // WINDOW CONTENT
        val content = TextView(this).apply {
            text = when (app) {
                "File Manager" ->
                    "HOME\n\n📁 Documents\n📁 Downloads\n📁 Pictures\n📁 Music\n📁 Projects"

                "Terminal" ->
                    "APEX TERMINAL\n\nWelcome to APEX.\n\n$ Ready for commands..."

                "Code Editor" ->
                    "APEX CODE EDITOR\n\nmain.kt\n\nfun main() {\n    println(\"Hello APEX\")\n}"

                "Settings" ->
                    "APEX SETTINGS\n\nAppearance\nDark Theme\nLight Theme\nWallpaper\nDisplay"

                else -> "Welcome to $app"
            }

            setTextColor(white)
            textSize = 14f
            setPadding(dp(15), dp(15), dp(15), dp(15))
        }

        windowView.addView(header)
        windowView.addView(content, LinearLayout.LayoutParams(
            -1, dp(190)
        ))

        workspace.addView(windowView, LayoutParams(
            dp(310), -2, Gravity.TOP or Gravity.START
        ).apply {
            leftMargin = dp(15)
            topMargin = dp(65)
        })

        // CLOSE WINDOW
        close.setOnClickListener {
            workspace.removeView(windowView)
        }

        // MAXIMIZE / RESTORE
        var maximized = false

        maximize.setOnClickListener {
            maximized = !maximized

            val params = windowView.layoutParams as LayoutParams

            if (maximized) {
                params.width = -1
                params.height = -1
                params.leftMargin = 0
                params.topMargin = 0
            } else {
                params.width = dp(310)
                params.height = -2
                params.leftMargin = dp(15)
                params.topMargin = dp(65)
            }

            windowView.layoutParams = params
        }

        // DRAG WINDOW BY ITS HEADER
        var startX = 0f
        var startY = 0f
        var originalX = 0f
        var originalY = 0f

        header.setOnTouchListener { _, event ->
            when (event.action) {
                MotionEvent.ACTION_DOWN -> {
                    startX = event.rawX
                    startY = event.rawY
                    originalX = windowView.x
                    originalY = windowView.y
                    true
                }

                MotionEvent.ACTION_MOVE -> {
                    if (!maximized) {
                        windowView.x =
                            originalX + event.rawX - startX
                        windowView.y =
                            originalY + event.rawY - startY
                    }
                    true
                }

                else -> true
            }
        }

        windowView.bringToFront()
    }
}

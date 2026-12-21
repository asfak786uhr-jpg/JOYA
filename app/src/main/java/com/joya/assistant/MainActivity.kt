package com.joya.assistant

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.graphics.Typeface
import android.widget.*

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.gravity = Gravity.CENTER
        layout.setPadding(28, 30, 28, 30)
        layout.setBackgroundColor(Color.rgb(12, 10, 28))

        val title = TextView(this)
        title.text = "JOYA AI"
        title.textSize = 36f
        title.setTextColor(Color.rgb(190, 120, 255))
        title.typeface = Typeface.DEFAULT_BOLD
        title.gravity = Gravity.CENTER

        val subtitle = TextView(this)
        subtitle.text = "Your Personal AI Assistant"
        subtitle.textSize = 15f
        subtitle.setTextColor(Color.WHITE)
        subtitle.gravity = Gravity.CENTER

        val visualizer = TextView(this)
        visualizer.text = "◉"
        visualizer.textSize = 110f
        visualizer.setTextColor(Color.CYAN)
        visualizer.gravity = Gravity.CENTER

        val status = TextView(this)
        status.text = "नमस्ते! मैं JOYA हूँ।"
        status.textSize = 19f
        status.setTextColor(Color.WHITE)
        status.gravity = Gravity.CENTER

        val button = Button(this)
        button.text = "बोलने के लिए दबाएँ"
        button.setOnClickListener {
            status.text = "मैं आपकी बात सुनने के लिए तैयार हूँ।"
        }

        layout.addView(title)
        layout.addView(subtitle)
        layout.addView(visualizer)
        layout.addView(status)
        layout.addView(button)

        setContentView(layout)
    }
}

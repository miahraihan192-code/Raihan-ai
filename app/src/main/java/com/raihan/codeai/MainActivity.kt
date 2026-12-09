package com.raihan.codeai

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.graphics.Typeface
import android.view.Gravity
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val gold = Color.rgb(224, 184, 91)

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(24, 24, 24, 24)
            setBackgroundColor(Color.rgb(13, 16, 23))
        }

        val title = TextView(this).apply {
            text = "RAIHAN CODE AI"
            textSize = 28f
            setTextColor(gold)
            typeface = Typeface.DEFAULT_BOLD
            gravity = Gravity.CENTER
        }

        root.addView(title)
        val features = listOf(
            "Claude AI Chat",
            "Claude Code",
            "3D Cartoon Maker",
            "AI Video Maker",
            "Photo to 3D",
            "Code Editor",
            "GitHub Connect",
            "Cloud Rendering"
        )

        features.forEach {
            val item = TextView(this).apply {
                text = "✦  $it"
                textSize = 18f
                setTextColor(gold)
                setPadding(16, 16, 16, 16)
            }
            root.addView(item)
        }

        setContentView(ScrollView(this).apply {
            addView(root)
        })
    }
}

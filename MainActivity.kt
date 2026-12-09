package com.raihan.codeai

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.graphics.Typeface
import android.view.Gravity
import android.view.ViewGroup
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import android.widget.Toast

class MainActivity : Activity() {
    private val gold = Color.rgb(224, 184, 91)
    private val panel = Color.rgb(34, 38, 49)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = Color.rgb(13, 16, 23)
        window.navigationBarColor = Color.rgb(13, 16, 23)

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setBackgroundColor(Color.rgb(13, 16, 23))
            setPadding(22, 28, 22, 20)
        }
        val scroll = ScrollView(this)
        val content = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
        }

        val title = TextView(this).apply {
            text = "RAIHAN CODE AI"
            textSize = 27f
            setTextColor(gold)
            typeface = Typeface.DEFAULT_BOLD
            gravity = Gravity.CENTER
        }
        content.addView(title, matchWrap())
        val subtitle = TextView(this).apply {
            text = "YOUR ALL-IN-ONE AI CREATIVE STUDIO"
            textSize = 11f
            setTextColor(Color.LTGRAY)
            gravity = Gravity.CENTER
            setPadding(0, 8, 0, 26)
        }
        content.addView(subtitle, matchWrap())

        val features = listOf(
            "Claude AI Chat" to "Chat assistant — connect an authorized API to enable responses",
            "Claude Code" to "Code workspace — requires a secure backend and authorized access",
            "3D Cartoon Maker" to "Create and render 3D characters with the Blender cloud workflow",
            "AI Video Maker" to "Video creation workspace — connect a supported video generation service",
            "Photo to 3D" to "Photo-to-3D workspace — connect a compatible 3D generation service",
            "Code Editor" to "Project workspace for viewing and editing code",
            "GitHub Connect" to "Connect a repository through a secure sign-in flow",
            "Cloud Rendering" to "Run Blender renders through GitHub Actions"
        )
        features.forEach { (name, description) ->
            val card = LinearLayout(this).apply {
                orientation = LinearLayout.VERTICAL
                setBackgroundColor(panel)
                setPadding(18, 15, 18, 15)
                val heading = TextView(context).apply {
                    text = name
                    textSize = 18f
                    setTextColor(gold)
                    typeface = Typeface.DEFAULT_BOLD
                }
                val detail = TextView(context).apply {
                    text = description
                    textSize = 13f
                    setTextColor(Color.LTGRAY)
                    setPadding(0, 6, 0, 0)
                }
                addView(heading, matchWrap())
                addView(detail, matchWrap())
            }
            val params = LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
            ).apply { bottomMargin = 12 }
            content.addView(card, params)
        }
        val note = TextView(this).apply {
            text = "Starter app • Services are not connected yet"
            textSize = 12f
            setTextColor(Color.GRAY)
            gravity = Gravity.CENTER
            setPadding(0, 12, 0, 8)
        }
        content.addView(note, matchWrap())
        scroll.addView(content)
        root.addView(scroll, LinearLayout.LayoutParams(-1, 0, 1f))
        setContentView(root)
    }

    private fun matchWrap() = LinearLayout.LayoutParams(
        ViewGroup.LayoutParams.MATCH_PARENT,
        ViewGroup.LayoutParams.WRAP_CONTENT
    )
}

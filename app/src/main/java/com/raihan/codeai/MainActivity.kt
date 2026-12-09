
package com.raihan.codeai

import android.app.Activity
import android.os.Bundle
import android.content.Intent
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.view.Gravity
import android.view.View
import android.widget.*

class MainActivity : Activity() {

    private val gold = Color.rgb(224, 184, 91)
    private val bg = Color.rgb(12, 13, 17)
    private val card = Color.rgb(29, 30, 36)
    private lateinit var messages: LinearLayout
    private lateinit var scroll: ScrollView
    private lateinit var input: EditText
    private lateinit var welcome: LinearLayout

    private fun rounded(color: Int, radius: Float): GradientDrawable {
        return GradientDrawable().apply {
            setColor(color)
            cornerRadius = radius
        }
    }

    private fun text(
        value: String,
        size: Float,
        color: Int,
        bold: Boolean = false
    ) = TextView(this).apply {
        text = value
        textSize = size
        setTextColor(color)
        if (bold) typeface = Typeface.DEFAULT_BOLD
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setBackgroundColor(bg)
        }

        // Header
        val header = LinearLayout(this).apply {
            gravity = Gravity.CENTER_VERTICAL
            setPadding(18, 16, 18, 16)
        }

        val brand = text("✦ RAIHAN CODE AI", 20f, gold, true)
        header.addView(brand, LinearLayout.LayoutParams(0, -2, 1f))

        val newChat = Button(this).apply {
            text = "+ New"
            setTextColor(gold)
            background = rounded(card, 28f)
            setOnClickListener { newChat() }
        }
        header.addView(newChat)
        root.addView(header)

        val line = View(this).apply {
            setBackgroundColor(Color.rgb(55, 48, 34))
        }
        root.addView(line, LinearLayout.LayoutParams(-1, 1))

        // Chat area
        scroll = ScrollView(this)
        messages = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(18, 22, 18, 20)
        }
        scroll.addView(messages)

        welcome = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(20, 25, 20, 25)
        }

        val welcomeTitle = text("Hello, Creator ✨", 27f, Color.WHITE, true)
        welcomeTitle.gravity = Gravity.CENTER
        welcome.addView(welcomeTitle)

        val welcomeSub = text(
            "What can I help you create today?",
            15f, Color.LTGRAY
        )
        welcomeSub.gravity = Gravity.CENTER
        welcomeSub.setPadding(0, 10, 0, 28)
        welcome.addView(welcomeSub)

        val suggestions = listOf(
            "✦  Create an AI image",
            "▶  Edit my video",
            "⌘  Write some code",
            "◇  Create a 3D cartoon"
        )

        suggestions.forEach { suggestion ->
            val item = TextView(this).apply {
                text = suggestion
                textSize = 15f
                setTextColor(gold)
                setPadding(18, 16, 18, 16)
                background = rounded(card, 22f)
                setOnClickListener {
                    input.setText(suggestion.substring(3))
                    input.setSelection(input.text.length)
                }
            }
            val lp = LinearLayout.LayoutParams(-1, -2)
            lp.setMargins(0, 6, 0, 6)
            welcome.addView(item, lp)
        }

        messages.addView(welcome)

        root.addView(scroll, LinearLayout.LayoutParams(-1, 0, 1f))

        // Bottom composer
        val bottom = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(12, 10, 12, 8)
            setBackgroundColor(bg)
        }

        val composer = LinearLayout(this).apply {
            gravity = Gravity.CENTER_VERTICAL
            setPadding(8, 5, 8, 5)
            background = rounded(card, 32f)
        }

        val attach = Button(this).apply {
            text = "+"
            textSize = 23f
            setTextColor(gold)
            background = rounded(card, 50f)
            setOnClickListener { chooseFile() }
        }
        composer.addView(attach, LinearLayout.LayoutParams(48, 48))

        input = EditText(this).apply {
            hint = "Ask anything..."
            textSize = 15f
            setTextColor(Color.WHITE)
            setHintTextColor(Color.GRAY)
            setPadding(10, 8, 5, 8)
            background = null
            minLines = 1
            maxLines = 4
        }
        composer.addView(input, LinearLayout.LayoutParams(0, -2, 1f))

        val voice = Button(this).apply {
            text = "🎤"
            textSize = 17f
            background = null
            setOnClickListener {
                Toast.makeText(
                    this@MainActivity,
                    "Voice feature will be connected later",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }
        composer.addView(voice, LinearLayout.LayoutParams(45, 48))

        val send = Button(this).apply {
            text = "➤"
            textSize = 20f
            setTextColor(Color.BLACK)
            background = rounded(gold, 50f)
            setOnClickListener { sendMessage() }
        }
        composer.addView(send, LinearLayout.LayoutParams(48, 48))

        bottom.addView(composer)

        val footer = text(
            "RAIHAN CODE AI can make mistakes. Check important information.",
            10f, Color.GRAY
        )
        footer.gravity = Gravity.CENTER
        footer.setPadding(4, 9, 4, 3)
        bottom.addView(footer)

        root.addView(bottom)
        setContentView(root)
    }

    private fun addMessage(value: String, user: Boolean) {
        val bubble = TextView(this).apply {
            text = value
            textSize = 15f
            setTextColor(if (user) Color.BLACK else Color.WHITE)
            setPadding(16, 13, 16, 13)
            background = rounded(
                if (user) gold else card, 24f
            )
        }

        val row = LinearLayout(this).apply {
            gravity = if (user) Gravity.END else Gravity.START
            setPadding(0, 7, 0, 7)
            addView(bubble, LinearLayout.LayoutParams(
                (resources.displayMetrics.widthPixels * 0.82f).toInt(),
                -2
            ))
        }

        welcome.visibility = View.GONE
        messages.addView(row)
        scroll.post { scroll.fullScroll(View.FOCUS_DOWN) }
    }

    private fun sendMessage() {
        val message = input.text.toString().trim()
        if (message.isEmpty()) return

        addMessage(message, true)
        input.text.clear()

        addMessage(
            "आपका संदेश मिल गया है। असली AI जवाब के लिए Claude API और सुरक्षित Backend जोड़ना बाकी है।",
            false
        )
    }

    private fun newChat() {
        messages.removeAllViews()
        messages.addView(welcome)
        welcome.visibility = View.VISIBLE
        input.setText("")
    }

    private fun chooseFile() {
        val intent = Intent(Intent.ACTION_GET_CONTENT).apply {
            type = "*/*"
            putExtra(
                Intent.EXTRA_MIME_TYPES,
                arrayOf("image/*", "video/*", "application/pdf")
            )
            addCategory(Intent.CATEGORY_OPENABLE)
        }
        startActivityForResult(intent, 100)
    }

    @Deprecated("Deprecated in Android")
    override fun onActivityResult(
        requestCode: Int,
        resultCode: Int,
        data: Intent?
    ) {
        super.onActivityResult(requestCode, resultCode, data)

        if (requestCode == 100 && resultCode == RESULT_OK) {
            val uri = data?.data ?: return
            addMessage("📎 File selected: ${uri.lastPathSegment}", true)
        }
    }
}

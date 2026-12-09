
package com.raihan.codeai

import android.app.Activity
import android.os.Bundle
import android.content.Intent
import android.graphics.Color
import android.graphics.Typeface
import android.view.Gravity
import android.view.View
import android.widget.*

class MainActivity : Activity() {

    private val gold = Color.rgb(224, 184, 91)
    private val bg = Color.rgb(13, 16, 23)
    private val panel = Color.rgb(25, 29, 39)
    private lateinit var messages: LinearLayout
    private lateinit var input: EditText
    private lateinit var scroll: ScrollView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setBackgroundColor(bg)
        }

        val header = TextView(this).apply {
            text = "✦  RAIHAN CODE AI"
            textSize = 22f
            typeface = Typeface.DEFAULT_BOLD
            setTextColor(gold)
            gravity = Gravity.CENTER
            setPadding(12, 20, 12, 20)
        }
        root.addView(header)

        val subtitle = TextView(this).apply {
            text = "Claude AI • Creative Studio"
            textSize = 12f
            setTextColor(Color.LTGRAY)
            gravity = Gravity.CENTER
            setPadding(8, 0, 8, 14)
        }
        root.addView(subtitle)

        scroll = ScrollView(this)
        messages = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(14, 12, 14, 12)
        }

        scroll.addView(messages)
        root.addView(scroll, LinearLayout.LayoutParams(
            -1, 0, 1f
        ))

        addMessage(
            "नमस्ते! मैं RAIHAN CODE AI हूँ। 😊\n\n" +
            "आप मुझसे कोडिंग, फोटो, वीडियो एडिटिंग और 3D क्रिएशन के बारे में पूछ सकते हैं।\n\n" +
            "फोटो या वीडियो भेजने के लिए + बटन दबाएँ।",
            false
        )

        val tools = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER
            setPadding(8, 6, 8, 6)
        }

        val attach = Button(this).apply {
            text = "+"
            textSize = 22f
            setTextColor(gold)
            setBackgroundColor(panel)
            setOnClickListener { chooseFile() }
        }

        input = EditText(this).apply {
            hint = "Message RAIHAN CODE AI..."
            setHintTextColor(Color.GRAY)
            setTextColor(Color.WHITE)
            textSize = 15f
            setPadding(12, 8, 12, 8)
            setBackgroundColor(panel)
            minLines = 1
            maxLines = 4
        }

        val send = Button(this).apply {
            text = "➤"
            textSize = 20f
            setTextColor(Color.BLACK)
            setBackgroundColor(gold)
            setOnClickListener { sendMessage() }
        }

        tools.addView(attach, LinearLayout.LayoutParams(48, 52))
        tools.addView(input, LinearLayout.LayoutParams(
            0, 52, 1f
        ).apply {
            setMargins(6, 0, 6, 0)
        })
        tools.addView(send, LinearLayout.LayoutParams(58, 52))

        root.addView(tools)
        setContentView(root)
    }

    private fun addMessage(message: String, isUser: Boolean) {
        val bubble = TextView(this).apply {
            text = message
            textSize = 15f
            setTextColor(if (isUser) Color.BLACK else Color.WHITE)
            setPadding(15, 12, 15, 12)
            setBackgroundColor(if (isUser) gold else panel)
        }

        val row = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = if (isUser) Gravity.END else Gravity.START
            setPadding(0, 6, 0, 6)
            addView(bubble, LinearLayout.LayoutParams(
                (resources.displayMetrics.widthPixels * 0.82f).toInt(),
                -2
            ))
        }

        messages.addView(row)
        scroll.post { scroll.fullScroll(View.FOCUS_DOWN) }
    }

    private fun sendMessage() {
        val text = input.text.toString().trim()
        if (text.isEmpty()) return

        addMessage(text, true)
        input.text.clear()

        addMessage(
            "आपका संदेश प्राप्त हुआ। Claude AI API कनेक्ट होने के बाद मैं जवाब दे सकूँगा।",
            false
        )
    }

    private fun chooseFile() {
        val intent = Intent(Intent.ACTION_GET_CONTENT).apply {
            type = "*/*"
            putExtra(
                Intent.EXTRA_MIME_TYPES,
                arrayOf("image/*", "video/*")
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
            addMessage("📎 File selected: $uri", true)
        }
    }
}

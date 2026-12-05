package com.vikki.bhartiai

import android.app.Activity
import android.os.Bundle
import android.content.Intent
import android.speech.RecognizerIntent
import android.speech.tts.TextToSpeech
import android.view.Gravity
import android.widget.*
import java.text.SimpleDateFormat
import java.util.*

class MainActivity : Activity(), TextToSpeech.OnInitListener {
    private lateinit var speech: TextToSpeech
    private lateinit var answer: TextView
    private val purple = 0xFF7655E8.toInt()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        speech = TextToSpeech(this, this)
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(28, 32, 28, 24)
            setBackgroundColor(0xFF111629.toInt())
        }
        val title = TextView(this).apply {
            text = "BHARTI AI"
            textSize = 28f
            gravity = Gravity.CENTER
            setTextColor(0xFFFFFFFF.toInt())
        }
        val sub = TextView(this).apply {
            text = "Namaste! Main Bharti hoon. Aapki assistant."
            textSize = 16f
            gravity = Gravity.CENTER
            setTextColor(0xFFD8D8E8.toInt())
            setPadding(0, 20, 0, 24)
        }
        answer = TextView(this).apply {
            text = "Mic dabakar Hindi ya English mein boliye."
            textSize = 18f
            gravity = Gravity.CENTER
            setTextColor(0xFFFFFFFF.toInt())
            setPadding(10, 18, 10, 28)
        }
        val mic = Button(this).apply {
            text = "🎙  BOLIYE"
            textSize = 18f
            setTextColor(0xFFFFFFFF.toInt())
            setBackgroundColor(purple)
            setOnClickListener { listen() }
        }
        val help = Button(this).apply {
            text = "Commands / Madad"
            setOnClickListener { respond("help") }
        }
        root.addView(title)
        root.addView(sub)
        root.addView(answer)
        root.addView(mic, LinearLayout.LayoutParams(-1, 58))
        root.addView(help, LinearLayout.LayoutParams(-1, 52))
        setContentView(root)
    }

    override fun onInit(status: Int) {
        if (status == TextToSpeech.SUCCESS) {
            speech.language = Locale("hi", "IN")
        }
    }

    private fun listen() {
        try {
            val i = Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH)
            i.putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL, RecognizerIntent.LANGUAGE_MODEL_FREE_FORM)
            i.putExtra(RecognizerIntent.EXTRA_LANGUAGE, "hi-IN")
            i.putExtra(RecognizerIntent.EXTRA_PROMPT, "Bharti ko command dijiye")
            startActivityForResult(i, 10)
        } catch (e: Exception) {
            show("Voice recognition available nahi hai. Please phone speech service check karein.")
        }
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (requestCode == 10 && resultCode == RESULT_OK) {
            val words = data?.getStringArrayListExtra(RecognizerIntent.EXTRA_RESULTS)?.firstOrNull()
            if (!words.isNullOrBlank()) respond(words)
        }
    }

    private fun respond(command: String) {
        val q = command.lowercase(Locale.ROOT)
        val reply = when {
            "time" in q || "समय" in q || "टाइम" in q ->
                "Abhi samay hai " + SimpleDateFormat("hh:mm a", Locale.getDefault()).format(Date())
            "date" in q || "तारीख" in q || "दिनांक" in q ->
                "Aaj " + SimpleDateFormat("EEEE, dd MMMM yyyy", Locale("hi", "IN")).format(Date())
            "whatsapp" in q || "व्हाट्सएप" in q -> openApp("com.whatsapp", "WhatsApp")
            "youtube" in q || "यूट्यूब" in q -> openApp("com.google.android.youtube", "YouTube")
            "chrome" in q || "क्रोम" in q -> openApp("com.android.chrome", "Chrome")
            "settings" in q || "सेटिंग" in q -> {
                startActivity(Intent(android.provider.Settings.ACTION_SETTINGS)); "Settings khol rahi hoon."
            }
            "calculator" in q || "कैलकुलेटर" in q -> openCalculator()
            "help" in q || "मदद" in q || "कमांड" in q ->
                "Aap time batao, aaj ki date, WhatsApp kholo, YouTube kholo, Chrome kholo, Settings kholo ya Calculator kholo bol sakte hain."
            else -> "Abhi main ye command nahi samajh paayi. Help bolkar commands suniye."
        }
        show(reply)
    }

    private fun openApp(pkg: String, name: String): String {
        val i = packageManager.getLaunchIntentForPackage(pkg)
        if (i != null) { startActivity(i); return "$name khol rahi hoon." }
        return "$name aapke phone mein nahi mil raha."
    }

    private fun openCalculator(): String {
        val intent = packageManager.queryIntentActivities(Intent(Intent.ACTION_MAIN).addCategory(Intent.CATEGORY_APP_CALCULATOR), 0)
        if (intent.isNotEmpty()) {
            startActivity(Intent(Intent.ACTION_MAIN).addCategory(Intent.CATEGORY_APP_CALCULATOR))
            return "Calculator khol rahi hoon."
        }
        return "Calculator app nahi mil raha."
    }

    private fun show(text: String) {
        answer.text = text
        if (::speech.isInitialized) speech.speak(text, TextToSpeech.QUEUE_FLUSH, null, "bharti_reply")
    }

    override fun onDestroy() {
        if (::speech.isInitialized) speech.shutdown()
        super.onDestroy()
    }
}
package com.deepsea.autopay

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val textView = TextView(this).apply {
            text = "Welcome to Deepsea Autopay!"
            textSize = 24f
            setPadding(50, 100, 50, 50)
        }
        setContentView(textView)
    }
}

package com.example.helloworldapp   // keep your actual package name

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.TextView

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val text = findViewById<TextView>(R.id.myText)
        val btnChangeText = findViewById<Button>(R.id.buttonChangeText)

        btnChangeText.setOnClickListener {
            text.text = "Button clicked!"
        }
    }
}
-
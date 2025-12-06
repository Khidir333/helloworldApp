package com.example.helloworldapp

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.graphics.Color

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val text = findViewById<TextView>(R.id.myText)
        val btnChangeText = findViewById<Button>(R.id.buttonChangeText)
        val btnChangeColor = findViewById<Button>(R.id.buttonChangeColor)

        btnChangeText.setOnClickListener {
            text.text = "Button clicked!"
        }

        btnChangeColor.setOnClickListener {
            text.setTextColor(Color.RED)
        }
    }
}

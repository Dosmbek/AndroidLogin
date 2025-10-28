package com.androidprojects.activity_app

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.TextView

class MainActivity : AppCompatActivity() {

    private var count = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val incrementButton = findViewById<Button>(R.id.increment_button)
        val textView = findViewById<TextView>(R.id.textView)

        incrementButton.setOnClickListener {
            count = count + 1
            textView.text = count.toString()
        }
    }
}
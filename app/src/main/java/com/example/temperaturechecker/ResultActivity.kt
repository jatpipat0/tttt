package com.example.temperaturechecker

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.media.MediaPlayer
class ResultActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_result)

        val resultText = findViewById<TextView>(R.id.textResult)
        val backButton = findViewById<Button>(R.id.btnBack)

        val temperature = intent.getDoubleExtra("temperature",0.0)

        val result = when {
            temperature < 37.5 -> "อุณหภูมิปกติ"
            temperature < 38.5 -> "มีไข้เล็กน้อย"
            else -> "มีไข้สูง ควรพบแพทย์"
        }

        resultText.text = "อุณหภูมิ: $temperature °C\n$result"

        if (temperature >= 38.5) {
            val mediaPlayer = MediaPlayer.create(this, R.raw.alert)
            mediaPlayer.start()
        }

        resultText.text = "อุณหภูมิ: $temperature °C\n$result"

        backButton.setOnClickListener {
            finish()
        }
    }
}
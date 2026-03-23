package com.example.temperaturechecker

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import java.util.Locale
import android.content.res.Configuration
class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val tempInput = findViewById<EditText>(R.id.editTemperature)
        val checkButton = findViewById<Button>(R.id.btnCheck)
        val exitButton = findViewById<Button>(R.id.btnExit)

        checkButton.setOnClickListener {

            val tempText = tempInput.text.toString()

            if(tempText.isEmpty()){
                Toast.makeText(this,"กรุณากรอกอุณหภูมิ",Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val temperature = tempText.toDouble()

            Log.d("TempChecker","Temperature: $temperature")

            val intent = Intent(this, ResultActivity::class.java)
            intent.putExtra("temperature", temperature)

            startActivity(intent)
        }

        exitButton.setOnClickListener {
            finish()
        }
        val btnLang = findViewById<Button>(R.id.btnLang)

        btnLang.setOnClickListener {

            val currentLang = resources.configuration.locales[0].language

            val newLocale = if (currentLang == "th") {
                Locale("en")
            } else {
                Locale("th")
            }

            Locale.setDefault(newLocale)

            val config = Configuration(resources.configuration)
            config.setLocale(newLocale)

            resources.updateConfiguration(config, resources.displayMetrics)

            recreate()
        }
    }
}
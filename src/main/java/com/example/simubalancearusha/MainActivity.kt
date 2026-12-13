
package com.example.simubalancearusha

import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val btnPhoneUsage = findViewById<Button>(R.id.btnPhoneUsage)
        val btnDailyGoals = findViewById<Button>(R.id.btnDailyGoals)
        val btnReports = findViewById<Button>(R.id.btnReports)
        val btnProfile = findViewById<Button>(R.id.btnProfile)

        btnPhoneUsage.setOnClickListener {
            Toast.makeText(this, "Phone Usage", Toast.LENGTH_SHORT).show()
        }

        btnDailyGoals.setOnClickListener {
            Toast.makeText(this, "Daily Goals", Toast.LENGTH_SHORT).show()
        }

        btnReports.setOnClickListener {
            Toast.makeText(this, "Progress Reports", Toast.LENGTH_SHORT).show()
        }

        btnProfile.setOnClickListener {
            Toast.makeText(this, "User Profile", Toast.LENGTH_SHORT).show()
        }
    }
}

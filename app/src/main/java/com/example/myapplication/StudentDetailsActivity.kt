package com.example.myapplication

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class StudentDetailsActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_student_details)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val id = intent.getStringExtra("id") ?: "Unknown"
        val name = intent.getStringExtra("name") ?: "Unknown"
        val department = intent.getStringExtra("department") ?: "Unknown"
        val level = intent.getIntExtra("level", -1)
        val levelText = if (level == -1) "Unknown" else level.toString()
        findViewById<TextView>(R.id.detailsText).text =
            "Name: $name\n\nID: $id\n\nDepartment: $department\n\nLevel: $levelText"
        findViewById<Button>(R.id.backButton).setOnClickListener { finish() }
    }
}
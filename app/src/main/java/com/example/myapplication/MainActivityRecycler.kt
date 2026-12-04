package com.example.myapplication

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView


class MainActivityRecycler : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main_recycler)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val bars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(bars.left, bars.top, bars.right, bars.bottom)
            insets
        }
        val students = listOf(
            Student("202601", "Ahmed Ali", "Computer Science", 2),
            Student("202602", "Mariam Hassan", "Artificial Intelligence", 3),
            Student("202603", "Omar Mohamed", "Cybersecurity", 2),
            Student("202604", "Sara Adel", "Data Science", 1),
            Student("202605", "Youssef Khaled", "Computer Science", 4),
            Student("202606", "Nour Ahmed", "Artificial Intelligence", 2),
            Student("202607", "Hana Mostafa", "Data Science", 3),
            Student("202608", "Ali Samir", "Cybersecurity", 1),
            Student("202609", "Salma Tarek", "Computer Science", 2),
            Student("202610", "Ziad Mahmoud", "Artificial Intelligence", 4),
            Student("202611", "Farah Ashraf", "Data Science", 1),
            Student("202612", "Karim Adel", "Cybersecurity", 3)
        )
        val recycler = findViewById<RecyclerView>(R.id.studentRecycler)
        recycler.layoutManager = LinearLayoutManager(this)
        recycler.adapter = StudentAdapter(students) { student ->
            val intent = Intent(this, StudentDetailsActivity::class.java)
            intent.putExtra("id", student.id)
            intent.putExtra("name", student.name)
            intent.putExtra("department", student.department)
            intent.putExtra("level", student.level)
            startActivity(intent)
        }
    }
}
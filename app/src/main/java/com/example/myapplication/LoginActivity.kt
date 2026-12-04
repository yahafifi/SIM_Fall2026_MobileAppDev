package com.example.myapplication

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class LoginActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_login)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val userName = findViewById<EditText>(R.id.userName)
        val password = findViewById<EditText>(R.id.password)
        val login = findViewById<Button>(R.id.btnLogin)

        login.setOnClickListener {
            val uname = userName.text.toString().trim()
            val pwd = password.text.toString().trim()

            if(uname == "mohamed" && pwd == "123"){
                val intent = Intent(this, ProfileActivity::class.java)
                intent.putExtra("username", uname)
                startActivity(intent)
//                Toast.makeText(this, "يا هلا", Toast.LENGTH_LONG).show()
            }else{
                Toast.makeText(this, "يوجد خطا في اسم المستخدم او كلمة المرور", Toast.LENGTH_LONG).show()
            }
        }
    }
}
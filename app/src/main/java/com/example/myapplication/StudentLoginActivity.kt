package com.example.myapplication

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class StudentLoginActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_student_login)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val bars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(bars.left, bars.top, bars.right, bars.bottom)
            insets
        }
        val preferences = getSharedPreferences("StudentsPrefs", MODE_PRIVATE)
        val isLoggedIn = preferences.getBoolean("isLoggedIn", false)
        if(isLoggedIn){
            val username = preferences.getString("username", "")?:""
            if(username.isNotEmpty()){
                openWelcomeScreen(username)
                return
            }
        }

        val txtUsername = findViewById<EditText>(R.id.edtStuUsername)
        val txtPwd = findViewById<EditText>(R.id.edtStuPassword)
        val chRemember = findViewById<CheckBox>(R.id.chRememberMe)
        val btnLogin = findViewById<Button>(R.id.btnStuLogin)

        btnLogin.setOnClickListener {
            val user = txtUsername.text.toString()
            val pwd = txtPwd.text.toString()
            if(!validateCredentials(user, pwd)){
                Toast.makeText(this, "Invalid Username or Password", Toast.LENGTH_LONG).show()
            }else{
               if(chRemember.isChecked){
                   val editor = preferences.edit()

                   editor.putString("username", user)
                   editor.putBoolean("isLoggedIn", true)
                   editor.apply()

               }else{
                   preferences.edit().clear().apply()
               }

                openWelcomeScreen(user)

            }
        }


    }

    private fun validateCredentials(username: String, password: String): Boolean{
        if(username == "admin" && password == "admin"){
            return true
        }else{
            return false
        }
    }
    private fun openWelcomeScreen(username: String){
        val intent = Intent(this, StudentMainActivity::class.java)
        intent.putExtra("username", username)
        startActivity(intent)
        finish()
    }
}
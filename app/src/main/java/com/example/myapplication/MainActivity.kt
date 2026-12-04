package com.example.myapplication

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }


        val firstNumber = findViewById<EditText>(R.id.firstNumber)
        val secondNumber = findViewById<EditText>(R.id.secondNumber)

        val btnSum = findViewById<Button>(R.id.btnSum)
        val btnSub = findViewById<Button>(R.id.btnSub)
        val btnMul = findViewById<Button>(R.id.btnMul)
        val btnDiv = findViewById<Button>(R.id.btnDiv)

        val txtResult = findViewById<TextView>(R.id.txtResult)

        val btnClear = findViewById<Button>(R.id.btnClear)

        btnClear.setOnClickListener {
            firstNumber.text.clear()
            secondNumber.text.clear()
            txtResult.text = "Result: 0.0"
        }

        btnSum.setOnClickListener {
            val n1 = firstNumber.text.toString().toDoubleOrNull()
            val n2 = secondNumber.text.toString().toDoubleOrNull()

            if(n1 != null && n2 != null){
                txtResult.text = "Result: ${n1+n2}"
            }
        }

        btnSub.setOnClickListener {
            val n1 = firstNumber.text.toString().toDoubleOrNull()
            val n2 = secondNumber.text.toString().toDoubleOrNull()

            if(n1 != null && n2 != null){
                txtResult.text = "Result: ${n1-n2}"
            }
        }

        btnMul.setOnClickListener {
            val n1 = firstNumber.text.toString().toDoubleOrNull()
            val n2 = secondNumber.text.toString().toDoubleOrNull()

            if(n1 != null && n2 != null){
                txtResult.text = "Result: ${n1*n2}"
            }
        }

        btnDiv.setOnClickListener {
            val n1 = firstNumber.text.toString().toDoubleOrNull()
            val n2 = secondNumber.text.toString().toDoubleOrNull()

            if(n1 != null && n2 != null){
                txtResult.text = "Result: ${n1/n2}"
            }
        }
    }
}
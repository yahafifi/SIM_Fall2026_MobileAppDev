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

class BooksActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_books)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val db = DatabaseHelper(this)

        val etId = findViewById<EditText>(R.id.etId)
        val etTitle = findViewById<EditText>(R.id.etTitle)
        val etAuthor = findViewById<EditText>(R.id.etAuthor)

        val tvResult = findViewById<TextView>(R.id.tvResult)

        val btnAdd = findViewById<Button>(R.id.btnAdd)
        btnAdd.setOnClickListener {
            val title = etTitle.text.toString().trim()
            val author = etAuthor.text.toString().trim()

            if (title.isEmpty() || author.isEmpty()) {

                Toast.makeText(
                    this,
                    "Enter title and author",
                    Toast.LENGTH_SHORT
                ).show()

            }else{
                val result = db.addBook(title, author)
                if (result != -1L) {

                    Toast.makeText(
                        this,
                        "Book Added Successfully",
                        Toast.LENGTH_SHORT
                    ).show()

                } else {

                    Toast.makeText(
                        this,
                        "Failed to Add Book",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }
        }

        val btnView = findViewById<Button>(R.id.btnView)
        btnView.setOnClickListener {
            val books = db.getAllBooks()
            if(books.isEmpty()){
                tvResult.text = "No Books Found"
            }else{
                tvResult.text = books
            }
        }


        val btnUpdate = findViewById<Button>(R.id.btnUpdate)
        btnUpdate.setOnClickListener {
            val id = etId.text.toString().toIntOrNull()
            val title = etTitle.text.toString().trim()
            val author = etAuthor.text.toString().trim()
            if (id == null || title.isEmpty() ||
                author.isEmpty()) {

                Toast.makeText(
                    this,
                    "Enter valid ID, title and author",
                    Toast.LENGTH_SHORT
                ).show()

            }else{
                val result = db.updateBook(id, title, author)
                if(result > 0){
                    Toast.makeText(
                        this,
                        "Book Updated Successfully",
                        Toast.LENGTH_SHORT
                    ).show()
                }else{
                    Toast.makeText(
                        this,
                        "Book Not Found",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }
        }

        val btnDelete = findViewById<Button>(R.id.btnDelete)
        btnDelete.setOnClickListener {
            val id = etId.text.toString().toIntOrNull()
            if (id == null){
                Toast.makeText(
                    this,
                    "Enter valid ID",
                    Toast.LENGTH_SHORT
                ).show()

            }else{
                val result = db.deleteBook(id)
                if(result > 0){
                    Toast.makeText(
                        this,
                        "Book Deleted Successfully",
                        Toast.LENGTH_SHORT
                    ).show()
                }else{
                    Toast.makeText(
                        this,
                        "Book Not Found",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }
        }

    }
}
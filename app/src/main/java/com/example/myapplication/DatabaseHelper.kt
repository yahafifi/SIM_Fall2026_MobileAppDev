package com.example.myapplication

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class DatabaseHelper(context: Context):
    SQLiteOpenHelper(context, "Library.db", null, 1)  {
    override fun onCreate(db: SQLiteDatabase) {
        db.execSQL("""
            
            CREATE TABLE books (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                title TEXT NOT NULL,
                author TEXT NOT NULL
            )
        """.trimIndent())
    }

    override fun onUpgrade(
        db: SQLiteDatabase,
        oldVersion: Int,
        newVersion: Int
    ) {
        db.execSQL("DROP TABLE IF EXISTS books")
        onCreate(db)
    }


    fun addBook(title:String, author:String): Long{
        val db = writableDatabase

        val values = ContentValues()

        values.put("title", title)
        values.put("author", author)

        return db.insert("books", null, values)
    }

    fun getAllBooks(): String{
        val db = readableDatabase

        val cursor = db.rawQuery("SELECT * FROM books", null)

        val result = StringBuilder()

        while(cursor.moveToNext()){
            val id = cursor.getInt(0)
            val title = cursor.getString(1)
            val author = cursor.getString(2)

            result.append("ID: $id\n")
            result.append("Title: $title\n")
            result.append("Author: $author\n")
            result.append("--------------------\n")
        }
        cursor.close()
        return result.toString()
    }

    fun updateBook(id:Int, title:String, author:String): Int{
        val db = writableDatabase

        val values = ContentValues()

        values.put("title", title)
        values.put("author", author)

        return db.update("books", values, "id = ?", arrayOf(id.toString()))
    }

    fun deleteBook(id: Int): Int{
        val db = writableDatabase
        return db.delete("books", "id = ?", arrayOf(id.toString()))
    }
}
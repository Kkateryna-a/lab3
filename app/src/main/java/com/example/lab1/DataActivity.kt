package com.example.lab1

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import java.io.BufferedReader
import java.io.InputStreamReader

class DataActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_data)

        val tvStorageContent = findViewById<TextView>(R.id.tvStorageContent)
        val btnClearStorage = findViewById<Button>(R.id.btnClearStorage)

        val content = readFromFile()

        if (content.isEmpty()) {
            tvStorageContent.text = "Сховище пусте"
        } else {
            tvStorageContent.text = content
        }

        btnClearStorage.setOnClickListener {
            openFileOutput("lab3_storage.txt", MODE_PRIVATE).close()

            tvStorageContent.text = "Сховище пусте"

            Toast.makeText(this, "Дані успішно видалено", Toast.LENGTH_SHORT).show()
        }
    }

    private fun readFromFile(): String {
        return try {
            val fileInputStream = openFileInput("lab3_storage.txt")
            val inputStreamReader = InputStreamReader(fileInputStream)
            val bufferedReader = BufferedReader(inputStreamReader)
            val stringBuilder = StringBuilder()
            var text: String?

            while (bufferedReader.readLine().also { text = it } != null) {
                stringBuilder.append(text).append("\n")
            }
            fileInputStream.close()
            stringBuilder.toString().trim()
        } catch (e: Exception) {
            ""
        }
    }
}
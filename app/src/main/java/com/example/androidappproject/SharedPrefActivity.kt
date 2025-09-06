package com.example.androidappproject

import android.content.SharedPreferences
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class SharedPrefActivity : AppCompatActivity() {
    private lateinit var etName: EditText
    private lateinit var etRollNo: EditText
    private lateinit var btnSave: Button
    private lateinit var btnDelete: Button
    private lateinit var btnChangeMode: Button
   lateinit var SharedPreferences: SharedPreferences


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_shared_pref)
        etName = findViewById(R.id.etName)
        etRollNo = findViewById(R.id.etRollNo)
        btnSave = findViewById(R.id.btnSave)
        btnDelete = findViewById(R.id.btnDelete)
        btnChangeMode = findViewById(R.id.btnChangeMode)


        btnSave.setOnClickListener {
            val name = etName.text.toString()
            val rollNo = etRollNo.text.toString()
            Toast.makeText(this, "Saved: $name, Roll No: $rollNo", Toast.LENGTH_SHORT).show()
        }

        btnDelete.setOnClickListener {
            etName.text.clear()
            etRollNo.text.clear()
            Toast.makeText(this, "Details Deleted", Toast.LENGTH_SHORT).show()
        }

        btnChangeMode.setOnClickListener {
            Toast.makeText(this, "Change Mode Clicked", Toast.LENGTH_SHORT).show()
            // Implement your dark/light mode or view switch logic here
            

        }


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

    }
}
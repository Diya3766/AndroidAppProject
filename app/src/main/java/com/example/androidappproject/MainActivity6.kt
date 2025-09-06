package com.example.androidappproject

import android.os.Bundle
import android.view.LayoutInflater
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.bottomnavigation.BottomNavigationView
import androidx.fragment.app.Fragment
import com.google.firebase.firestore.FirebaseFirestore
import android.app.DatePickerDialog
import androidx.navigation.findNavController
import com.example.androidappproject.user.CategoriesFragment
import java.util.Calendar

class MainActivity6 : AppCompatActivity() {
    private lateinit var bottomNavigationView: BottomNavigationView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main6)

        bottomNavigationView = findViewById(R.id.bottomNavigation)

        // ✅ Get userType from Login (MainActivity3)
        val userType = intent.getStringExtra("userType")

        // ✅ Set default fragment based on userType
        if (userType == "admin") {
            supportFragmentManager.beginTransaction()
                .replace(R.id.nav_host_fragment_activity, CategoriesFragment())
                .commit()
        } else {
            supportFragmentManager.beginTransaction()
                .replace(R.id.nav_host_fragment_activity, HomeFragment())
                .commit()
        }

        // ✅ Bottom Navigation click handling
        bottomNavigationView.setOnItemSelectedListener {
            when (it.itemId) {
                R.id.nav_home -> {
                    if (userType == "admin") {
                        supportFragmentManager.beginTransaction()
                            .replace(R.id.nav_host_fragment_activity, adminhomeFragment())
                            .commit()
                    } else {
                        supportFragmentManager.beginTransaction()
                            .replace(R.id.nav_host_fragment_activity, HomeFragment())
                            .commit()
                    }
                    true
                }

                R.id.nav_bmi -> {
                    supportFragmentManager.beginTransaction()
                        .replace(R.id.nav_host_fragment_activity, BMICalculatorFragment())
                        .commit()
                    true
                }

                R.id.nav_remedies -> {
                    supportFragmentManager.beginTransaction()
                        .replace(R.id.nav_host_fragment_activity, RemediesFragment())
                        .commit()
                    true
                }

                R.id.nav_search -> {
                    supportFragmentManager.beginTransaction()
                        .replace(R.id.nav_host_fragment_activity, SearchFragment())
                        .commit()
                    true
                }

                R.id.nav_profile -> {
                    supportFragmentManager.beginTransaction()
                        .replace(R.id.nav_host_fragment_activity, ProfileFragment())
                        .commit()
                    true
                }

                else -> false
            }
        }
    }
}


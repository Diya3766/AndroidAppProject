package com.example.androidappproject

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.auth.FirebaseAuth

class SplashActivity : AppCompatActivity() {

    private lateinit var auth: FirebaseAuth
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main) // Your splash layout file

        auth = FirebaseAuth.getInstance()
        Handler(Looper.getMainLooper()).postDelayed({

            if(auth.currentUser != null) {

                val intent = Intent(this, MainActivity6::class.java)
                startActivity(intent)
                finish()

            } else {
                val intent = Intent(this, MainActivity5::class.java)
                startActivity(intent)
                finish()
            }

             // Finish splash so it doesn't come back on back press
        }, 2000) // 2000 milliseconds = 2 seconds
    }
}